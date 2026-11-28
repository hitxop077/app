package p577ss;

import java.security.spec.AlgorithmParameterSpec;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class VI3TfJlk implements AlgorithmParameterSpec {
    public boolean fdmP9GD;
    public int gmzPK;
    public byte[] njNibPNp;
    public byte[] vo5p9AUA;
    public byte[] xINpNt2d;
    public int zYD7SXW6;

    public VI3TfJlk(byte[] bArr, byte[] bArr2, int i10) {
        this(bArr, bArr2, i10, -1, null, false);
    }

    public byte[] aXYSYCVY() {
        return MY3jR.oZ7qYn(this.njNibPNp);
    }

    public byte[] eLbhX59K() {
        return MY3jR.oZ7qYn(this.vo5p9AUA);
    }

    public int eszJ2B0a() {
        return this.zYD7SXW6;
    }

    public byte[] ivfTYNl() {
        return MY3jR.oZ7qYn(this.xINpNt2d);
    }

    public boolean osx7Pl0E() {
        return this.fdmP9GD;
    }

    public int zDWsfFRp() {
        return this.gmzPK;
    }

    public VI3TfJlk(byte[] bArr, byte[] bArr2, int i10, int i11, byte[] bArr3) {
        this(bArr, bArr2, i10, i11, bArr3, false);
    }

    public VI3TfJlk(byte[] bArr, byte[] bArr2, int i10, int i11, byte[] bArr3, boolean z10) {
        if (bArr != null) {
            byte[] bArr4 = new byte[bArr.length];
            this.njNibPNp = bArr4;
            System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
        } else {
            this.njNibPNp = null;
        }
        if (bArr2 != null) {
            byte[] bArr5 = new byte[bArr2.length];
            this.vo5p9AUA = bArr5;
            System.arraycopy(bArr2, 0, bArr5, 0, bArr2.length);
        } else {
            this.vo5p9AUA = null;
        }
        this.gmzPK = i10;
        this.zYD7SXW6 = i11;
        this.xINpNt2d = MY3jR.oZ7qYn(bArr3);
        this.fdmP9GD = z10;
    }
}
