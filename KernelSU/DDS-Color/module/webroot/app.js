const $=id=>document.getElementById(id), lower=!!window.Panel, defaults=[255,255,255,100];
let v=lower?location.hash.slice(1).split(',').map(Number):defaults.slice(), token='',last=0, local=false, busy=false, queued=[], mode=0;
const params=new URLSearchParams(location.search);
let en=params.get('lang')==='en', opening=v.slice();
const t=(zh,english)=>en?english:zh;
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
 $('meters').innerHTML=v.map((x,i)=>'<span style="color:'+colors[i]+'">'+['R ','G ','B ',t('饱和度 ','Sat ')][i]+x+(i===3?'%':'')+'</span>').join('　');
 const hex='#'+v.slice(0,3).map(x=>x.toString(16).padStart(2,'0')).join('').toUpperCase();
 $('hex').textContent=hex;$('sample').style.background=hex;
 for(let id of ['levels','presets'])Array.from($(id).children).forEach((b,i)=>b.classList.toggle('active',id==='levels'?levels[i]===v[3]:String(presets[i])===String(v.slice(0,3))));
}
function change(a,op='apply'){
 if(Math.max(...a.slice(0,3))<64)a[v.findIndex(x=>x>=64)]=64;
 v=a;render();send(op)
}
function chart(next=1-mode){
 mode=next;
 document.querySelector('svg').hidden=!!mode;
 document.querySelector('svg').style.display=mode?'none':'block';
 $('gray').style.height=mode?'65%':'11%';$('colors').style.height=mode?'35%':'11%';
 $('chart').textContent=mode?t('风景图','Scene'):t('灰阶卡','Gray')
}
function send(op){
 if(lower){Panel.send(op+' '+v.join(' '));if(op==='chart')chart();return}
 if(op==='chart'){chart();return persist()}
 if(op==='zh'||op==='en'){en=op==='en';translate();return persist()}
 if(op==='restore'){change(opening.slice(),'save');if(token)flush().then(connect);return}
 if(op==='exit'){exitBoth();return}
 if(op==='apply'&&queued.at(-1)?.startsWith('apply'))queued.pop();
 queued.push(op==='restore'?op:op+' '+v.join(' '));flush()
}
function closePanel(){
 token='';status(t('下屏已关闭','Panel closed'));return exec('close')
}
async function exitBoth(){
 while(busy||queued.length)await new Promise(r=>setTimeout(r,50));await pending;await closePanel().catch(()=>{});
 if(typeof window.ksu.exit==='function'){
  try{window.ksu.exit();return}catch(e){}
 }
 try{await exec('back')}catch(e){status(t('请按上屏返回键','Press Back above'))}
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
   let result=await exec(cmd.replace(/^apply /,'save '));
   if(!queued.length){v=result.split(' ').map(Number);render();if(cmd==='restore')opening=v.slice();status(cmd==='restore'?t('已载入配置','Loaded'):t('已自动保存','Saved'))}
  }catch(e){status(t('应用失败 · ','Apply failed · ')+e.message)}
 }
 busy=false
}
async function poll(t){
 if(token!==t)return;
 try{
  for(const line of (await exec('read')).split('\n')){
  let [key,n,op,...args]=line.split(' ');
  if(t===token&&key===t&&+n>last&&/^(apply|save|restore|chart|exit|zh|en)$/.test(op)&&args.length===4&&args.every((s,i)=>/^\d{1,3}$/.test(s)&&+s<=(i===3?100:255))){
   last=+n;if(['apply','save'].includes(op)){v=args.map(Number);render()}send(op)
  }
  }
 }catch(e){status(en?'Reconnect panel':'请重连下屏')}
 if(token===t)setTimeout(()=>poll(t),85)
}
function layout(on){
 local=on;document.body.classList.toggle('local',on);$('controls').hidden=!on;
 $('dual').textContent=on?t('返回双屏','Dual'):t('重连下屏','Reconnect');$('chart').hidden=on&&!lower
}
async function connect(){

 await pending; layout(false);last=0;
 let t=token=Array.from(crypto.getRandomValues(new Uint8Array(16)),x=>x.toString(16).padStart(2,'0')).join('');
 try{await exec('panel '+t+' '+v.join(' '));if(token===t)poll(t)}
 catch(e){status(en?'Use local controls':'下屏不可用 · 可本屏调节');token=''}
}
$('dual').onclick=connect;$('single').onclick=()=>{closePanel();layout(true)};
$('chart').onclick=()=>{send('chart');if(token)connect()};$('quit').onclick=()=>exitKey('X');
$('save').onclick=()=>send('save');
$('reset').onclick=()=>change(defaults.slice(),'save');
$('undo').onclick=()=>send('restore');
for(let c of ['f54b46','ff992f','ffe141','48cb67','25c9ce','2876ff','814de5','ef68bc','814936','c7805d','ebb692','ffdfc5'])$('colors').innerHTML+='<b style="background:#'+c+'"></b>';
for(let i=0;i<=16;i++)$('gray').innerHTML+='<b style="background:hsl(0 0% '+i*6.25+'%)"></b>';
for(let i=0;i<46;i++){
 let x=i%2?i*4:800-i*4,y=180+Math.min(x,800-x)*.42,h=24+(i*37%69);
 $('trees').innerHTML+='<path fill="#102e3a" d="M'+x+' '+(y-h)+'l-17 '+h+'h34Z"/>'
}
let pending=Promise.resolve();
function persist(){
 const cmd='ui '+(en?'en':'zh')+' '+mode;
 pending=pending.then(()=>exec(cmd)).catch(()=>status(t('保存失败','Save failed')));
 return pending
}
function translate(){
 document.documentElement.lang=en?'en':'zh';
 const labels={lang:t('EN','中文'),single:t('本屏调节','Local'),quit:t('退出','Exit'),reset:t('恢复默认','Reset'),undo:t('还原本次','Undo session'),save:t('保存配置','Save'),tip:t('再按一次 B 退出双屏','Press B again to exit'),cancelExit:t('B　取消','B  Cancel'),acceptExit:t('A　退出','A  Exit'),hint:t('方向键调节 · A 选择 · 双按 B / X 退出 · 自动保存','D-pad adjust · A select · B twice / X exit · Auto-save')};
 for(const [id,text] of Object.entries(labels))$(id).textContent=text;
 $('confirmExit').querySelector('strong').textContent=t('退出双屏调色？','Exit DDS Color?');
 $('confirmExit').querySelector('p').textContent=t('调节已自动保存，下次打开时恢复。','Your adjustments are saved automatically.');
 [...$('presets').children].forEach((b,i)=>b.textContent=(en?['Neutral','Cool','Cooler','Icy','Soft','Warm']:['中性','轻冷','中冷','强冷','舒适','暖白'])[i]);
 document.querySelectorAll('label').forEach((b,i)=>b.textContent=(en?['Red','Green','Blue','Saturation']:['红 R','绿 G','蓝 B','饱和度'])[i]);
 layout(local);chart(mode);render()
}
$('lang').onclick=async()=>{
 en=!en;translate();
 if(lower)send(en?'en':'zh');
 else{status(t('已连接','Connected'));await persist();if(token)connect()}
};
function pad(k){
 if(['B','X'].includes(k)||$('confirmExit').open){exitKey(k);return}
 const nodes=[...document.querySelectorAll('header button,#presets button,input,#levels button,.actions button')].filter(b=>b.offsetWidth);
 let i=nodes.indexOf(document.activeElement);
 if(i<0){(lower?$('s0'):nodes[0]).focus();return}
 if(k==='A'){if(nodes[i].tagName==='BUTTON')exitKey(k);return}
 disarm();
 const b=nodes[i],d=k==='Up'||k==='Left'?-1:1;
 if(b.tagName==='INPUT'&&(k==='Left'||k==='Right')){b.value=+b.value+d;b.oninput();return}
 if(k==='Up'||k==='Down'){
  const rows=nodes.filter(n=>(n.offsetTop-b.offsetTop)*d>24);
  if(rows.length){
   const score=n=>Math.abs(n.offsetTop-b.offsetTop)*1000+Math.abs(n.offsetLeft+n.offsetWidth/2-b.offsetLeft-b.offsetWidth/2);
   rows.sort((a,b)=>score(a)-score(b))[0].focus();return
  }
 }
 nodes[(i+d+nodes.length)%nodes.length].focus()
}
async function start(){
 if(lower){document.body.className='lower';layout(true);$('quit').hidden=false;mode=Number(params.get('chart'))||0;translate();$('s0').focus();return}
 if(!window.ksu){layout(true);translate();status('Offline');return}
 const [language,chartMode]=(await exec('prefs')).split(' ');
 en=language==='en';mode=Number(chartMode)===1?1:0;translate();
 queued.push('restore');await flush();await connect();
 window.addEventListener('pagehide',()=>{if(token)closePanel()})
}
start().catch(()=>status(t('连接失败','Connection failed')))
