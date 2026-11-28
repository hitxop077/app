package Gr;

/* JADX INFO: loaded from: classes5.dex */
public class XR9Xco implements org.bouncycastle.crypto.FsJiNjAN {
    public Jg4Z0Io9 eszJ2B0a = new Jg4Z0Io9();
    public Jr.XbU7b aXYSYCVY = new Jr.XbU7b();

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public byte[] aXYSYCVY(byte[] bArr, int i10, int i11) {
        int macSize = i11 - this.aXYSYCVY.getMacSize();
        byte[] bArr2 = new byte[macSize];
        this.eszJ2B0a.eLbhX59K(bArr, i10, bArr2, 0);
        this.eszJ2B0a.eLbhX59K(bArr, i10 + 8, bArr2, 8);
        this.eszJ2B0a.eLbhX59K(bArr, i10 + 16, bArr2, 16);
        this.eszJ2B0a.eLbhX59K(bArr, i10 + 24, bArr2, 24);
        byte[] bArr3 = new byte[this.aXYSYCVY.getMacSize()];
        this.aXYSYCVY.update(bArr2, 0, macSize);
        this.aXYSYCVY.doFinal(bArr3, 0);
        byte[] bArr4 = new byte[this.aXYSYCVY.getMacSize()];
        System.arraycopy(bArr, (i10 + i11) - 4, bArr4, 0, this.aXYSYCVY.getMacSize());
        if (wt.MY3jR.n84TFkA9(bArr3, bArr4)) {
            return bArr2;
        }
        throw new IllegalStateException("mac mismatch");
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public byte[] eszJ2B0a(byte[] bArr, int i10, int i11) {
        this.aXYSYCVY.update(bArr, i10, i11);
        byte[] bArr2 = new byte[this.aXYSYCVY.getMacSize() + i11];
        this.eszJ2B0a.eLbhX59K(bArr, i10, bArr2, 0);
        this.eszJ2B0a.eLbhX59K(bArr, i10 + 8, bArr2, 8);
        this.eszJ2B0a.eLbhX59K(bArr, i10 + 16, bArr2, 16);
        this.eszJ2B0a.eLbhX59K(bArr, i10 + 24, bArr2, 24);
        this.aXYSYCVY.doFinal(bArr2, i11);
        return bArr2;
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public String getAlgorithmName() {
        return "GOST28147Wrap";
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (jqavh instanceof Or.TPlO3) {
            jqavh = ((Or.TPlO3) jqavh).eszJ2B0a();
        }
        Or.CuakH3s9 cuakH3s9 = (Or.CuakH3s9) jqavh;
        this.eszJ2B0a.init(z10, cuakH3s9.eszJ2B0a());
        this.aXYSYCVY.init(new Or.Db8eU7XV(cuakH3s9.eszJ2B0a(), cuakH3s9.aXYSYCVY()));
    }
}
