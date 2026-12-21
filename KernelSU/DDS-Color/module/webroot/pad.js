// WebView may expose a controller as keyboard events or a standard gamepad.
let keyboardAt=-1000, held='';
document.addEventListener('keydown',e=>{
 const key=({Enter:'A',Escape:'B',Backspace:'B',GamepadA:'A',GamepadB:'B',GamepadY:'Y',y:'Y',GamepadX:'X',x:'X',b:'B',a:'A'})[e.key]||
  (e.key.startsWith('Arrow')?e.key.slice(5):'');
 if(!key)return;
 e.preventDefault();keyboardAt=performance.now();
 if(!e.repeat || key.length>1)pad(key)
});
function pollPad(){
 if(!document.hidden && navigator.getGamepads){
  const g=Array.from(navigator.getGamepads()).find(Boolean);
  const pressed=i=>g?.buttons[i]?.pressed;
  const k=pressed(0)?'A':pressed(1)?'B':pressed(2)?'X':pressed(3)?'Y':pressed(12)||g?.axes[1]<-.65?'Up':pressed(13)||g?.axes[1]>.65?'Down':pressed(14)||g?.axes[0]<-.65?'Left':pressed(15)||g?.axes[0]>.65?'Right':'';
  if(k && k!==held && performance.now()-keyboardAt>250)pad(k);
  held=k
 }
}
if(!window.Panel)setInterval(pollPad,60);
