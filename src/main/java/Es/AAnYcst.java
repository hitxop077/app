package Es;

import p754yr.EY5bX;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AAnYcst {
    public VVpVRy aXYSYCVY;
    public char[] eszJ2B0a;

    public AAnYcst(char[] cArr, VVpVRy vVpVRy) {
        this.eszJ2B0a = cArr;
        this.aXYSYCVY = vVpVRy;
    }

    public byte[] aXYSYCVY(int i10, EY5bX eY5bX) {
        return VI3TfJlk.aXYSYCVY(this.aXYSYCVY, i10, eY5bX, this.eszJ2B0a);
    }

    public abstract byte[] eLbhX59K(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, int i11, int i12);

    public Bv3FS eszJ2B0a(int i10) {
        return this.aXYSYCVY.get(i10);
    }
}
