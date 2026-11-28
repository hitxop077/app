package Gr;

import kotlin.UByte;

/* JADX INFO: loaded from: classes5.dex */
public class Q5YIo implements org.bouncycastle.crypto.BgOcqi {
    public byte[] ivfTYNl;
    public byte[] zDWsfFRp;
    public byte eszJ2B0a = 0;
    public byte[] aXYSYCVY = null;
    public byte eLbhX59K = 0;

    public void eszJ2B0a(byte[] bArr, byte[] bArr2) {
        this.eLbhX59K = (byte) 0;
        this.aXYSYCVY = new byte[256];
        for (int i10 = 0; i10 < 256; i10++) {
            this.aXYSYCVY[i10] = (byte) i10;
        }
        for (int i11 = 0; i11 < 768; i11++) {
            byte[] bArr3 = this.aXYSYCVY;
            byte b10 = this.eLbhX59K;
            int i12 = i11 & 255;
            byte b11 = bArr3[i12];
            byte b12 = bArr3[(b10 + b11 + bArr[i11 % bArr.length]) & 255];
            this.eLbhX59K = b12;
            bArr3[i12] = bArr3[b12 & UByte.MAX_VALUE];
            bArr3[b12 & UByte.MAX_VALUE] = b11;
        }
        for (int i13 = 0; i13 < 768; i13++) {
            byte[] bArr4 = this.aXYSYCVY;
            byte b13 = this.eLbhX59K;
            int i14 = i13 & 255;
            byte b14 = bArr4[i14];
            byte b15 = bArr4[(b13 + b14 + bArr2[i13 % bArr2.length]) & 255];
            this.eLbhX59K = b15;
            bArr4[i14] = bArr4[b15 & UByte.MAX_VALUE];
            bArr4[b15 & UByte.MAX_VALUE] = b14;
        }
        this.eszJ2B0a = (byte) 0;
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public String getAlgorithmName() {
        return "VMPC";
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (!(jqavh instanceof Or.Db8eU7XV)) {
            throw new IllegalArgumentException("VMPC init parameters must include an IV");
        }
        Or.Db8eU7XV db8eU7XV = (Or.Db8eU7XV) jqavh;
        if (!(db8eU7XV.aXYSYCVY() instanceof Or.VX4rr)) {
            throw new IllegalArgumentException("VMPC init parameters must include a key");
        }
        Or.VX4rr vX4rr = (Or.VX4rr) db8eU7XV.aXYSYCVY();
        byte[] bArrEszJ2B0a = db8eU7XV.eszJ2B0a();
        this.zDWsfFRp = bArrEszJ2B0a;
        if (bArrEszJ2B0a == null || bArrEszJ2B0a.length < 1 || bArrEszJ2B0a.length > 768) {
            throw new IllegalArgumentException("VMPC requires 1 to 768 bytes of IV");
        }
        byte[] bArrAXYSYCVY = vX4rr.aXYSYCVY();
        this.ivfTYNl = bArrAXYSYCVY;
        eszJ2B0a(bArrAXYSYCVY, this.zDWsfFRp);
        String algorithmName = getAlgorithmName();
        byte[] bArr = this.ivfTYNl;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(algorithmName, bArr.length >= 32 ? 256 : bArr.length * 8, jqavh, TPlO3.eszJ2B0a(z10)));
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public byte ivfTYNl(byte b10) {
        byte[] bArr = this.aXYSYCVY;
        byte b11 = this.eLbhX59K;
        byte b12 = this.eszJ2B0a;
        byte b13 = bArr[(b11 + bArr[b12 & UByte.MAX_VALUE]) & 255];
        this.eLbhX59K = b13;
        byte b14 = bArr[(bArr[bArr[b13 & UByte.MAX_VALUE] & UByte.MAX_VALUE] + 1) & 255];
        byte b15 = bArr[b12 & UByte.MAX_VALUE];
        bArr[b12 & UByte.MAX_VALUE] = bArr[b13 & UByte.MAX_VALUE];
        bArr[b13 & UByte.MAX_VALUE] = b15;
        this.eszJ2B0a = (byte) ((b12 + 1) & 255);
        return (byte) (b10 ^ b14);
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
            byte[] bArr3 = this.aXYSYCVY;
            byte b10 = this.eLbhX59K;
            byte b11 = this.eszJ2B0a;
            byte b12 = bArr3[(b10 + bArr3[b11 & UByte.MAX_VALUE]) & 255];
            this.eLbhX59K = b12;
            byte b13 = bArr3[(bArr3[bArr3[b12 & UByte.MAX_VALUE] & UByte.MAX_VALUE] + 1) & 255];
            byte b14 = bArr3[b11 & UByte.MAX_VALUE];
            bArr3[b11 & UByte.MAX_VALUE] = bArr3[b12 & UByte.MAX_VALUE];
            bArr3[b12 & UByte.MAX_VALUE] = b14;
            this.eszJ2B0a = (byte) ((b11 + 1) & 255);
            bArr2[i13 + i12] = (byte) (bArr[i13 + i10] ^ b13);
        }
        return i11;
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public void reset() {
        eszJ2B0a(this.ivfTYNl, this.zDWsfFRp);
    }
}
