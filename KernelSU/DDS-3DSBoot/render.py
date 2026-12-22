from pathlib import Path
import ctypes as c,subprocess,numpy as np,gzip
d=Path('out/upstream/arm11')
s=(d/'gfx.c').read_text()
s=s[:s.index('static u32 cur')]+"""
static u8 buf[TOTAL_SIZE], bank[43031], glow[559937];
static void fill_region(u8 *start,u32 len,u32 v){__builtin_memset(start,0,len);}
"""+s[s.index('static inline u32 fb_index'):s.index('/* The v0.6')]
s=s.replace('u32 base,const','u8 *base,const').replace('THREE_BANK_BASE','bank').replace('OFFICIAL_GLOW_BASE','glow')
s+="""
__declspec(dllexport) void init(void*a,void*b){__builtin_memcpy(bank,a,sizeof bank);__builtin_memcpy(glow,b,sizeof glow);}
__declspec(dllexport) u8 *frame(int n){draw_logo(buf,&native_anim[n<60?n:60],n);return buf;}
"""
Path('out/host.c').write_text(s)
subprocess.run(['zig','cc','-O2','-shared','-I'+str(d),'-Iout/upstream/common','out/host.c',str(d/'assets.c'),str(d/'native_anim.c'),'-o','out/host.dll'],check=True)
lib=c.CDLL(str(Path('out/host.dll').resolve()))
lib.init((d/'three_bank.bin').read_bytes(),(d/'official_glow.bin').read_bytes())
lib.frame.restype=c.c_void_p
with gzip.open('module/frames.gz','wb',compresslevel=3) as out:
 for n in range(135):
  a=np.frombuffer(c.string_at(lib.frame(n),720*240*3),np.uint8).reshape(720,240,3)[:,::-1,::-1].transpose(1,0,2)
  for img in ([a[:,:400],a[:,400:]] if n<=16 else [a[:,:400]]):
   out.write(np.concatenate([img,np.full((*img.shape[:2],1),255,np.uint8)],2).tobytes())
