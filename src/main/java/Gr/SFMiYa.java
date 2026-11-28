package Gr;

/* JADX INFO: loaded from: classes5.dex */
public class SFMiYa extends XR9Xco {
    public static boolean eLbhX59K(byte b10, int i10) {
        return (b10 & (1 << i10)) != 0;
    }

    public static byte[] zDWsfFRp(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        for (int i10 = 0; i10 != 8; i10++) {
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 0; i13 != 8; i13++) {
                int iUTIfLNK0 = wt.SFMiYa.uTIfLNK0(bArr, i13 * 4);
                if (eLbhX59K(bArr2[i10], i13)) {
                    i11 += iUTIfLNK0;
                } else {
                    i12 += iUTIfLNK0;
                }
            }
            byte[] bArr4 = new byte[8];
            wt.SFMiYa.zPJpxWz(i11, bArr4, 0);
            wt.SFMiYa.zPJpxWz(i12, bArr4, 4);
            Kr.Gyx10a gyx10a = new Kr.Gyx10a(new Jg4Z0Io9());
            gyx10a.init(true, new Or.Db8eU7XV(new Or.Q5YIo(new Or.VX4rr(bArr), bArr3), bArr4));
            gyx10a.eLbhX59K(bArr, 0, bArr, 0);
            gyx10a.eLbhX59K(bArr, 8, bArr, 8);
            gyx10a.eLbhX59K(bArr, 16, bArr, 16);
            gyx10a.eLbhX59K(bArr, 24, bArr, 24);
        }
        return bArr;
    }

    @Override // Gr.XR9Xco, org.bouncycastle.crypto.FsJiNjAN
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        Or.VX4rr vX4rr;
        byte[] bArrAXYSYCVY;
        if (jqavh instanceof Or.TPlO3) {
            jqavh = ((Or.TPlO3) jqavh).eszJ2B0a();
        }
        Or.CuakH3s9 cuakH3s9 = (Or.CuakH3s9) jqavh;
        if (cuakH3s9.eszJ2B0a() instanceof Or.Q5YIo) {
            vX4rr = (Or.VX4rr) ((Or.Q5YIo) cuakH3s9.eszJ2B0a()).eszJ2B0a();
            bArrAXYSYCVY = ((Or.Q5YIo) cuakH3s9.eszJ2B0a()).aXYSYCVY();
        } else {
            vX4rr = (Or.VX4rr) cuakH3s9.eszJ2B0a();
            bArrAXYSYCVY = null;
        }
        Or.VX4rr vX4rr2 = new Or.VX4rr(zDWsfFRp(vX4rr.aXYSYCVY(), cuakH3s9.aXYSYCVY(), bArrAXYSYCVY));
        super.init(z10, bArrAXYSYCVY != null ? new Or.CuakH3s9(new Or.Q5YIo(vX4rr2, bArrAXYSYCVY), cuakH3s9.aXYSYCVY()) : new Or.CuakH3s9(vX4rr2, cuakH3s9.aXYSYCVY()));
    }
}
