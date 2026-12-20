from pathlib import Path
from zipfile import ZipFile, ZIP_DEFLATED
root=Path(__file__).resolve().parent
archive=root/'DDS-Color-v1.1.1.zip'
with ZipFile(archive,'w',ZIP_DEFLATED) as z:
    for p in sorted((root/'module').rglob('*')):
        if p.is_file() and p.suffix!='.idsig':
            z.write(p,p.relative_to(root/'module').as_posix())
with ZipFile(archive) as z:
    assert not z.testzip() and len(z.namelist())==8
    print(z.namelist())
