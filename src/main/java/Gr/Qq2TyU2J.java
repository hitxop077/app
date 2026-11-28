package Gr;

import kotlin.UByte;

/* JADX INFO: loaded from: classes5.dex */
public class Qq2TyU2J implements org.bouncycastle.crypto.BgOcqi {
    public boolean ivfTYNl;
    public byte[] eszJ2B0a = null;
    public int aXYSYCVY = 0;
    public int eLbhX59K = 0;
    public byte[] zDWsfFRp = null;

    public Qq2TyU2J() {
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), 20));
    }

    private void eszJ2B0a(byte[] bArr) {
        this.zDWsfFRp = bArr;
        this.aXYSYCVY = 0;
        this.eLbhX59K = 0;
        if (this.eszJ2B0a == null) {
            this.eszJ2B0a = new byte[256];
        }
        for (int i10 = 0; i10 < 256; i10++) {
            this.eszJ2B0a[i10] = (byte) i10;
        }
        int length = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < 256; i12++) {
            int i13 = bArr[length] & UByte.MAX_VALUE;
            byte[] bArr2 = this.eszJ2B0a;
            byte b10 = bArr2[i12];
            i11 = (i13 + b10 + i11) & 255;
            bArr2[i12] = bArr2[i11];
            bArr2[i11] = b10;
            length = (length + 1) % bArr.length;
        }
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public String getAlgorithmName() {
        return "RC4";
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (!(jqavh instanceof Or.VX4rr)) {
            throw new IllegalArgumentException("invalid parameter passed to RC4 init - " + jqavh.getClass().getName());
        }
        byte[] bArrAXYSYCVY = ((Or.VX4rr) jqavh).aXYSYCVY();
        this.zDWsfFRp = bArrAXYSYCVY;
        this.ivfTYNl = z10;
        eszJ2B0a(bArrAXYSYCVY);
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), 20, jqavh, TPlO3.eszJ2B0a(z10)));
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public byte ivfTYNl(byte b10) {
        int i10 = (this.aXYSYCVY + 1) & 255;
        this.aXYSYCVY = i10;
        byte[] bArr = this.eszJ2B0a;
        byte b11 = bArr[i10];
        int i11 = (this.eLbhX59K + b11) & 255;
        this.eLbhX59K = i11;
        bArr[i10] = bArr[i11];
        bArr[i11] = b11;
        return (byte) (b10 ^ bArr[(bArr[i10] + b11) & 255]);
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (i10 + i11 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (i12 + i11 > bArr2.length) {
            throw new org.bouncycastle.crypto.AfGFIA("output buffer too short");
        }
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = (this.aXYSYCVY + 1) & 255;
            this.aXYSYCVY = i14;
            byte[] bArr3 = this.eszJ2B0a;
            byte b10 = bArr3[i14];
            int i15 = (this.eLbhX59K + b10) & 255;
            this.eLbhX59K = i15;
            bArr3[i14] = bArr3[i15];
            bArr3[i15] = b10;
            bArr2[i13 + i12] = (byte) (bArr3[(bArr3[i14] + b10) & 255] ^ bArr[i13 + i10]);
        }
        return i11;
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public void reset() {
        eszJ2B0a(this.zDWsfFRp);
    }
}
