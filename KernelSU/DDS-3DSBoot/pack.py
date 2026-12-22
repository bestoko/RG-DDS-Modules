from pathlib import Path
from zipfile import ZipFile
import hashlib

target = Path("out/DDS-3DSBoot-v1.0.zip")
with ZipFile(target,"w") as z:
    for name in ("module.prop","service.sh","rearm.sh","LICENSE","NOTICE","frames.gz","probe.jar"):
        data = (Path("out" if name=="probe.jar" else "module")/name).read_bytes()
        if name not in ("probe.jar","frames.gz"):
            data=data.replace(b"\r\n",b"\n")
        z.writestr(name,data)
digest=hashlib.sha256(target.read_bytes()).hexdigest()
target.with_suffix(".zip.sha256").write_bytes(f"{digest}  {target.name}\n".encode())
print(target,digest)
