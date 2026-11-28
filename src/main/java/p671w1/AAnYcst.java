package p671w1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public int aXYSYCVY = 0;
    public final byte[] eszJ2B0a;

    public AAnYcst(int i10) {
        this.eszJ2B0a = new byte[i10];
    }

    public byte[] aXYSYCVY(int i10) {
        int length = this.eszJ2B0a.length * i10;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            bArr[i11] = this.eszJ2B0a[i11 / i10];
        }
        return bArr;
    }

    public final void eLbhX59K(int i10, boolean z10) {
        this.eszJ2B0a[i10] = z10 ? (byte) 1 : (byte) 0;
    }

    public void eszJ2B0a(boolean z10, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = this.aXYSYCVY;
            this.aXYSYCVY = i12 + 1;
            eLbhX59K(i12, z10);
        }
    }
}
