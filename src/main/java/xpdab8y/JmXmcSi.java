package xpdab8y;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JmXmcSi {
    public boolean aXYSYCVY;
    public boolean eLbhX59K;
    public final int eszJ2B0a;
    public int ivfTYNl;
    public byte[] zDWsfFRp;

    public JmXmcSi(int i10, int i11) {
        this.eszJ2B0a = i10;
        byte[] bArr = new byte[i11 + 3];
        this.zDWsfFRp = bArr;
        bArr[2] = 1;
    }

    public boolean aXYSYCVY(int i10) {
        if (!this.aXYSYCVY) {
            return false;
        }
        this.ivfTYNl -= i10;
        this.aXYSYCVY = false;
        this.eLbhX59K = true;
        return true;
    }

    public boolean eLbhX59K() {
        return this.eLbhX59K;
    }

    public void eszJ2B0a(byte[] bArr, int i10, int i11) {
        if (this.aXYSYCVY) {
            int i12 = i11 - i10;
            byte[] bArr2 = this.zDWsfFRp;
            int length = bArr2.length;
            int i13 = this.ivfTYNl;
            if (length < i13 + i12) {
                this.zDWsfFRp = Arrays.copyOf(bArr2, (i13 + i12) * 2);
            }
            System.arraycopy(bArr, i10, this.zDWsfFRp, this.ivfTYNl, i12);
            this.ivfTYNl += i12;
        }
    }

    public void ivfTYNl(int i10) {
        t3jmd7k.MY3jR.osx7Pl0E(!this.aXYSYCVY);
        boolean z10 = i10 == this.eszJ2B0a;
        this.aXYSYCVY = z10;
        if (z10) {
            this.ivfTYNl = 3;
            this.eLbhX59K = false;
        }
    }

    public void zDWsfFRp() {
        this.aXYSYCVY = false;
        this.eLbhX59K = false;
    }
}
