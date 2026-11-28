package Gr;

import com.paytm.network.utils.RedirectTrail;
import kotlin.UByte;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: classes5.dex */
public class PGzD6265 implements org.bouncycastle.crypto.BgOcqi {
    public byte[] ivfTYNl;
    public boolean osx7Pl0E;
    public byte[] zDWsfFRp;
    public int[] eszJ2B0a = new int[RedirectTrail.MAX_SERIALIZED_LEN];
    public int[] aXYSYCVY = new int[RedirectTrail.MAX_SERIALIZED_LEN];
    public int eLbhX59K = 0;
    public byte[] dUI84 = new byte[4];
    public int oZ7qYn = 0;

    private void aXYSYCVY() {
        byte[] bArr = this.zDWsfFRp;
        if (bArr.length != 32 && bArr.length != 16) {
            throw new IllegalArgumentException("The key must be 128/256 bits long");
        }
        if (this.ivfTYNl.length < 16) {
            throw new IllegalArgumentException("The IV must be at least 128 bits long");
        }
        if (bArr.length != 32) {
            byte[] bArr2 = new byte[32];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            byte[] bArr3 = this.zDWsfFRp;
            System.arraycopy(bArr3, 0, bArr2, 16, bArr3.length);
            this.zDWsfFRp = bArr2;
        }
        byte[] bArr4 = this.ivfTYNl;
        if (bArr4.length < 32) {
            byte[] bArr5 = new byte[32];
            System.arraycopy(bArr4, 0, bArr5, 0, bArr4.length);
            byte[] bArr6 = this.ivfTYNl;
            System.arraycopy(bArr6, 0, bArr5, bArr6.length, 32 - bArr6.length);
            this.ivfTYNl = bArr5;
        }
        this.oZ7qYn = 0;
        this.eLbhX59K = 0;
        int[] iArr = new int[2560];
        for (int i10 = 0; i10 < 32; i10++) {
            int i11 = i10 >> 2;
            iArr[i11] = iArr[i11] | ((this.zDWsfFRp[i10] & UByte.MAX_VALUE) << ((i10 & 3) * 8));
        }
        for (int i12 = 0; i12 < 32; i12++) {
            int i13 = (i12 >> 2) + 8;
            iArr[i13] = iArr[i13] | ((this.ivfTYNl[i12] & UByte.MAX_VALUE) << ((i12 & 3) * 8));
        }
        for (int i14 = 16; i14 < 2560; i14++) {
            int i15 = iArr[i14 - 2];
            int i16 = iArr[i14 - 15];
            iArr[i14] = ((i15 >>> 10) ^ (eLbhX59K(i15, 17) ^ eLbhX59K(i15, 19))) + iArr[i14 - 7] + ((i16 >>> 3) ^ (eLbhX59K(i16, 7) ^ eLbhX59K(i16, 18))) + iArr[i14 - 16] + i14;
        }
        System.arraycopy(iArr, ConstantsKt.MINIMUM_BLOCK_SIZE, this.eszJ2B0a, 0, RedirectTrail.MAX_SERIALIZED_LEN);
        System.arraycopy(iArr, 1536, this.aXYSYCVY, 0, RedirectTrail.MAX_SERIALIZED_LEN);
        for (int i17 = 0; i17 < 4096; i17++) {
            zDWsfFRp();
        }
        this.eLbhX59K = 0;
    }

    private static int eLbhX59K(int i10, int i11) {
        return (i10 << (-i11)) | (i10 >>> i11);
    }

    private byte eszJ2B0a() {
        if (this.oZ7qYn == 0) {
            int iZDWsfFRp = zDWsfFRp();
            byte[] bArr = this.dUI84;
            bArr[0] = (byte) (iZDWsfFRp & 255);
            bArr[1] = (byte) ((iZDWsfFRp >> 8) & 255);
            bArr[2] = (byte) ((iZDWsfFRp >> 16) & 255);
            bArr[3] = (byte) ((iZDWsfFRp >> 24) & 255);
        }
        byte[] bArr2 = this.dUI84;
        int i10 = this.oZ7qYn;
        byte b10 = bArr2[i10];
        this.oZ7qYn = 3 & (i10 + 1);
        return b10;
    }

    private int zDWsfFRp() {
        int i10;
        int i11;
        int i12 = this.eLbhX59K;
        int i13 = i12 & 1023;
        if (i12 < 1024) {
            int[] iArr = this.eszJ2B0a;
            int i14 = iArr[(i13 - 3) & 1023];
            int i15 = iArr[(i13 - 1023) & 1023];
            int i16 = iArr[i13];
            int iELbhX59K = iArr[(i13 - 10) & 1023] + (eLbhX59K(i15, 23) ^ eLbhX59K(i14, 10));
            int[] iArr2 = this.aXYSYCVY;
            iArr[i13] = i16 + iELbhX59K + iArr2[(i14 ^ i15) & 1023];
            int[] iArr3 = this.eszJ2B0a;
            int i17 = iArr3[(i13 - 12) & 1023];
            i10 = iArr2[i17 & 255] + iArr2[((i17 >> 8) & 255) + 256] + iArr2[((i17 >> 16) & 255) + ConstantsKt.MINIMUM_BLOCK_SIZE] + iArr2[((i17 >> 24) & 255) + 768];
            i11 = iArr3[i13];
        } else {
            int[] iArr4 = this.aXYSYCVY;
            int i18 = iArr4[(i13 - 3) & 1023];
            int i19 = iArr4[(i13 - 1023) & 1023];
            int i20 = iArr4[i13];
            int iELbhX59K2 = iArr4[(i13 - 10) & 1023] + (eLbhX59K(i19, 23) ^ eLbhX59K(i18, 10));
            int[] iArr5 = this.eszJ2B0a;
            iArr4[i13] = i20 + iELbhX59K2 + iArr5[(i18 ^ i19) & 1023];
            int[] iArr6 = this.aXYSYCVY;
            int i21 = iArr6[(i13 - 12) & 1023];
            i10 = iArr5[i21 & 255] + iArr5[((i21 >> 8) & 255) + 256] + iArr5[((i21 >> 16) & 255) + ConstantsKt.MINIMUM_BLOCK_SIZE] + iArr5[((i21 >> 24) & 255) + 768];
            i11 = iArr6[i13];
        }
        int i22 = i11 ^ i10;
        this.eLbhX59K = (this.eLbhX59K + 1) & 2047;
        return i22;
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public String getAlgorithmName() {
        return "HC-256";
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        org.bouncycastle.crypto.JQAVH jqavhAXYSYCVY;
        if (jqavh instanceof Or.Db8eU7XV) {
            Or.Db8eU7XV db8eU7XV = (Or.Db8eU7XV) jqavh;
            this.ivfTYNl = db8eU7XV.eszJ2B0a();
            jqavhAXYSYCVY = db8eU7XV.aXYSYCVY();
        } else {
            this.ivfTYNl = new byte[0];
            jqavhAXYSYCVY = jqavh;
        }
        if (!(jqavhAXYSYCVY instanceof Or.VX4rr)) {
            throw new IllegalArgumentException("Invalid parameter passed to HC256 init - " + jqavh.getClass().getName());
        }
        this.zDWsfFRp = ((Or.VX4rr) jqavhAXYSYCVY).aXYSYCVY();
        aXYSYCVY();
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), this.zDWsfFRp.length * 8, jqavh, TPlO3.eszJ2B0a(z10)));
        this.osx7Pl0E = true;
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public byte ivfTYNl(byte b10) {
        return (byte) (b10 ^ eszJ2B0a());
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (!this.osx7Pl0E) {
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        }
        if (i10 + i11 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (i12 + i11 > bArr2.length) {
            throw new org.bouncycastle.crypto.AfGFIA("output buffer too short");
        }
        for (int i13 = 0; i13 < i11; i13++) {
            bArr2[i12 + i13] = (byte) (bArr[i10 + i13] ^ eszJ2B0a());
        }
        return i11;
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public void reset() {
        aXYSYCVY();
    }
}
