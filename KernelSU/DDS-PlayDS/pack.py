from pathlib import Path
from hashlib import sha256
from zipfile import ZipFile, ZipInfo

root = Path(__file__).resolve().parent
out = root / "out"
out.mkdir(exist_ok=True)
archive = out / "DDS-PlayDS-v2.0.zip"
with ZipFile(archive, "w") as package:
    for name in ("module.prop", "customize.sh"):
        content = (root / "module" / name).read_text(encoding="utf-8")
        package.writestr(ZipInfo(name), content.encode())
digest = sha256(archive.read_bytes()).hexdigest()
archive.with_suffix(".zip.sha256").write_bytes(f"{digest}  {archive.name}\n".encode())
print(digest)
