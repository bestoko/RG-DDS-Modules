const $=id=>document.getElementById(id), lower=!!window.Panel, defaults=[255,255,255,100];
let v=lower?location.hash.slice(1).split(',').map(Number):defaults.slice(), token='',last=0, local=false, busy=false, queued=[], mode=0;
const status=s=>$('state').textContent=s;
function exec(args){
 return new Promise((resolve,reject)=>{
  const cb='dds_'+(++exec.seq);
  window[cb]=(code,out)=>{delete window[cb];code?reject(Error(code)):resolve(out.trim())};
  window.ksu.exec('sh /data/adb/modules/dds_color/color.sh '+args,'{}',cb);
 })
}
exec.seq=0;
function buttons(id,names,fn){
 names.forEach((n,i)=>{let b=document.createElement('button');b.textContent=n;b.onclick=()=>fn(i);$(id).append(b)})
}
const presets=[defaults.slice(0,3),[240,246,255],[224,236,255],[204,224,255],[189,210,244],[255,235,211]];
buttons('presets',['中性','轻冷','中冷','强冷','舒适','暖白'],i=>change([...presets[i],v[3]]));
const levels=[100,90,80,76,70];
buttons('levels',levels.map(x=>x+'%'),i=>change([...v.slice(0,3),levels[i]]));
const colors=['#ff8984','#86e6ad','#83baff','#deabff'];
['红 R','绿 G','蓝 B','饱和度'].forEach((name,i)=>{
 let row=document.createElement('div');row.className='row';row.style.setProperty('--c',colors[i]);
 row.innerHTML='<label style="color:var(--c)" for="s'+i+'">'+name+'</label><button>−</button><input id="s'+i+'" type="range" max="'+(i===3?100:255)+'"><button>+</button><output></output>';
 $('rows').append(row);
 const slider=$('s'+i);
 slider.oninput=()=>{let a=v.slice();a[i]=+slider.value;change(a)};
 row.querySelectorAll('button').forEach((b,j)=>b.onclick=()=>{slider.value=v[i]+(j?1:-1);slider.oninput()})
});
function render(){
 v.forEach((x,i)=>{$('s'+i).value=x;$('s'+i).parentNode.lastChild.value=x});
 $('meters').innerHTML=v.map((x,i)=>'<span style="color:'+colors[i]+'">'+['R ','G ','B ','饱和度 '][i]+x+(i===3?'%':'')+'</span>').join('　');
 const hex='#'+v.slice(0,3).map(x=>x.toString(16).padStart(2,'0')).join('').toUpperCase();
 $('hex').textContent=hex;$('sample').style.background=hex;
 for(let id of ['levels','presets'])Array.from($(id).children).forEach((b,i)=>b.classList.toggle('active',id==='levels'?levels[i]===v[3]:String(presets[i])===String(v.slice(0,3))));
}
function change(a,op='apply'){
 if(Math.max(...a.slice(0,3))<64)a[v.findIndex(x=>x>=64)]=64;
 v=a;render();send(op)
}
function chart(){
 mode=1-mode;
 document.querySelector('svg').hidden=!!mode;
 document.querySelector('svg').style.display=mode?'none':'block';
 $('gray').style.height=mode?'65%':'11%';$('colors').style.height=mode?'35%':'11%';
 $('chart').textContent=mode?'风景图':'灰阶卡'
}
function send(op){
 if(lower){Panel.send(op+' '+v.join(' '));if(op==='chart')chart();return}
 if(op==='chart')return chart();
 if(op==='exit'){exitBoth();return}
 if(op==='apply'&&queued.at(-1)?.startsWith('apply'))queued.pop();
 queued.push(op==='restore'?op:op+' '+v.join(' '));flush()
}
function closePanel(){
 token='';status('下屏已关闭');return exec('close')
}
async function exitBoth(){
 await closePanel().catch(()=>{});
 if(typeof window.ksu.exit==='function'){
  try{window.ksu.exit();return}catch(e){}
 }
 try{await exec('back')}catch(e){status('请按上屏返回键')}
}
let deadline=0,hideTimer;
function disarm(){
 deadline=0;clearTimeout(hideTimer);$('tip').hidden=true
}
function exitKey(key){
 const box=$('confirmExit');
 if(box.open){
  if(key==='B')box.close();
  if(key==='A'){box.close();send('exit')}
 }else if(key==='X'){
  disarm();box.showModal()
 }else if(key==='B'){
  if(performance.now()<deadline){disarm();send('exit');return}
  deadline=performance.now()+2000;$('tip').hidden=false;
  hideTimer=setTimeout(disarm,2000)
 }else if(key==='A'){disarm();document.activeElement?.click()}
}
document.addEventListener('pointerdown',disarm);
$('cancelExit').onclick=()=>exitKey('B');
$('acceptExit').onclick=()=>exitKey('A');
async function flush(){
 if(busy)return;
 busy=true;
 while(queued.length){
  const cmd=queued.shift();
  try{
   let result=await exec(cmd);
   if(!queued.length){v=result.split(' ').map(Number);render();status(cmd==='restore'?'已载入配置':cmd.startsWith('save')?'已保存 · 开机应用':'实时预览 · 未保存');if(cmd==='restore'&&token)connect()}
  }catch(e){status('应用失败 · '+e.message)}
 }
 busy=false
}
async function poll(t){
 if(token!==t)return;
 try{
  for(const line of (await exec('read')).split('\n')){
  let [key,n,op,...args]=line.split(' ');
  if(t===token&&key===t&&+n>last&&/^(apply|save|restore|chart|exit)$/.test(op)&&args.length===4&&args.every((s,i)=>/^\d{1,3}$/.test(s)&&+s<=(i===3?100:255))){
   last=+n;if(op!=="chart"&&op!=="exit"){v=args.map(Number);render()}send(op)
  }
  }
 }catch(e){status('请重连下屏')}
 if(token===t)setTimeout(()=>poll(t),85)
}
function layout(on){
 local=on;document.body.classList.toggle('local',on);$('controls').hidden=!on;
 $('dual').textContent=on?'返回双屏':'重连下屏';$('chart').hidden=on&&!lower
}
async function connect(){
 if(mode)chart();
 layout(false);last=0;
 let t=token=Array.from(crypto.getRandomValues(new Uint8Array(16)),x=>x.toString(16).padStart(2,'0')).join('');
 try{await exec('panel '+t+' '+v.join(' '));if($('state').textContent.includes('下屏'))status('下屏已连接');poll(t)}
 catch(e){status('下屏不可用 · 可本屏调节');token=''}
}
$('dual').onclick=connect;$('single').onclick=()=>{closePanel();layout(true)};
$('chart').onclick=()=>send('chart');$('quit').onclick=()=>exitKey('X');
$('save').onclick=()=>send('save');
$('reset').onclick=()=>change(defaults.slice(),'save');
$('undo').onclick=()=>send('restore');
for(let c of ['f54b46','ff992f','ffe141','48cb67','25c9ce','2876ff','814de5','ef68bc','814936','c7805d','ebb692','ffdfc5'])$('colors').innerHTML+='<b style="background:#'+c+'"></b>';
for(let i=0;i<=16;i++)$('gray').innerHTML+='<b style="background:hsl(0 0% '+i*6.25+'%)"></b>';
for(let i=0;i<46;i++){
 let x=i%2?i*4:800-i*4,y=180+Math.min(x,800-x)*.42,h=24+(i*37%69);
 $('trees').innerHTML+='<path fill="#102e3a" d="M'+x+' '+(y-h)+'l-17 '+h+'h34Z"/>'
}
render();
if(lower){document.body.className='lower';layout(true);$('quit').hidden=false}
else if(window.ksu){queued.push('restore');flush().then(connect);window.addEventListener('pagehide',()=>{if(token)closePanel()})}
else{layout(true);status('离线演示')}
