# Build against the RG DDS bionic ABI without an NDK.
set -eu
clang --target=aarch64-linux-android31 -fuse-ld=lld -fPIE -pie -nostdlib -O2 -Wall -Werror -Wl,-e,start,-z,max-page-size=16384,--dynamic-linker=/system/bin/linker64 keys.c out/libc.so -o module/keys