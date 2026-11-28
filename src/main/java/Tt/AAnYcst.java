package Tt;

import java.io.InputStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends InputStream {
    public int fdmP9GD;
    public int gmzPK;
    public byte[] njNibPNp;
    public int vo5p9AUA;
    public int vskcqLTQ = 0;
    public int xINpNt2d;
    public byte[] zYD7SXW6;

    public AAnYcst(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13) {
        this.njNibPNp = bArr;
        this.zYD7SXW6 = bArr2;
        this.vo5p9AUA = i10;
        this.xINpNt2d = i12;
        this.gmzPK = i11;
        this.fdmP9GD = i13;
    }

    @Override // java.io.InputStream
    public int read() {
        int i10;
        int i11 = this.vskcqLTQ;
        int i12 = this.gmzPK;
        if (i11 < i12) {
            i10 = this.njNibPNp[this.vo5p9AUA + i11];
        } else {
            if (i11 >= this.fdmP9GD + i12) {
                return -1;
            }
            i10 = this.zYD7SXW6[(this.xINpNt2d + i11) - i12];
        }
        if (i10 < 0) {
            i10 += 256;
        }
        this.vskcqLTQ = i11 + 1;
        return i10;
    }
}
