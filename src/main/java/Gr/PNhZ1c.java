package Gr;

import kotlin.UByte;

/* JADX INFO: loaded from: classes5.dex */
public class PNhZ1c extends KpPYc30 {
    public static final byte[] q1ORKN = {34, 47, 36, 42, 109, 64, 64, 64, 64, 64, 64, 64, 64, 82, 16, 48};
    public static final byte[] uTIfLNK0 = {34, 47, 37, 42, 109, 64, 64, 64, 64, 64, 64, 64, 64, 82, 16, 48};
    public static final byte[] uYRSwDm = {35, 47, 36, 42, 109, 64, 64, 64, 64, 64, 64, 64, 64, 82, 16, 48};
    public static final byte[] yxejkub = {35, 47, 37, 42, 109, 64, 64, 64, 64, 64, 64, 64, 64, 82, 16, 48};
    public byte[] qLLw0g;

    public PNhZ1c() {
        this.qLLw0g = q1ORKN;
    }

    public static int oyaOvpOs(byte b10, byte b11, byte b12, byte b13) {
        return ((b10 & UByte.MAX_VALUE) << 23) | ((b11 & UByte.MAX_VALUE) << 16) | ((b12 & UByte.MAX_VALUE) << 8) | (b13 & UByte.MAX_VALUE);
    }

    @Override // Gr.KpPYc30, wt.Lx1jI
    public wt.Lx1jI copy() {
        return new PNhZ1c(this);
    }

    @Override // Gr.KpPYc30, wt.Lx1jI
    public void eszJ2B0a(wt.Lx1jI lx1jI) {
        super.eszJ2B0a(lx1jI);
        this.qLLw0g = ((PNhZ1c) lx1jI).qLLw0g;
    }

    @Override // Gr.KpPYc30, org.bouncycastle.crypto.BgOcqi
    public String getAlgorithmName() {
        return "Zuc-256";
    }

    @Override // Gr.KpPYc30
    public void rtsRj(int[] iArr, byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length != 32) {
            throw new IllegalArgumentException("A key of 32 bytes is needed");
        }
        if (bArr2 == null || bArr2.length != 25) {
            throw new IllegalArgumentException("An IV of 25 bytes is needed");
        }
        iArr[0] = oyaOvpOs(bArr[0], this.qLLw0g[0], bArr[21], bArr[16]);
        iArr[1] = oyaOvpOs(bArr[1], this.qLLw0g[1], bArr[22], bArr[17]);
        iArr[2] = oyaOvpOs(bArr[2], this.qLLw0g[2], bArr[23], bArr[18]);
        iArr[3] = oyaOvpOs(bArr[3], this.qLLw0g[3], bArr[24], bArr[19]);
        iArr[4] = oyaOvpOs(bArr[4], this.qLLw0g[4], bArr[25], bArr[20]);
        iArr[5] = oyaOvpOs(bArr2[0], (byte) (this.qLLw0g[5] | (bArr2[17] & 63)), bArr[5], bArr[26]);
        iArr[6] = oyaOvpOs(bArr2[1], (byte) (this.qLLw0g[6] | (bArr2[18] & 63)), bArr[6], bArr[27]);
        iArr[7] = oyaOvpOs(bArr2[10], (byte) (this.qLLw0g[7] | (bArr2[19] & 63)), bArr[7], bArr2[2]);
        iArr[8] = oyaOvpOs(bArr[8], (byte) (this.qLLw0g[8] | (bArr2[20] & 63)), bArr2[3], bArr2[11]);
        iArr[9] = oyaOvpOs(bArr[9], (byte) ((bArr2[21] & 63) | this.qLLw0g[9]), bArr2[12], bArr2[4]);
        iArr[10] = oyaOvpOs(bArr2[5], (byte) (this.qLLw0g[10] | (bArr2[22] & 63)), bArr[10], bArr[28]);
        iArr[11] = oyaOvpOs(bArr[11], (byte) (this.qLLw0g[11] | (bArr2[23] & 63)), bArr2[6], bArr2[13]);
        iArr[12] = oyaOvpOs(bArr[12], (byte) (this.qLLw0g[12] | (bArr2[24] & 63)), bArr2[7], bArr2[14]);
        iArr[13] = oyaOvpOs(bArr[13], this.qLLw0g[13], bArr2[15], bArr2[8]);
        iArr[14] = oyaOvpOs(bArr[14], (byte) (this.qLLw0g[14] | ((bArr[31] >>> 4) & 15)), bArr2[16], bArr2[9]);
        iArr[15] = oyaOvpOs(bArr[15], (byte) (this.qLLw0g[15] | (bArr[31] & 15)), bArr[30], bArr[29]);
    }

    @Override // Gr.KpPYc30
    public int yxejkub() {
        return 625;
    }

    public PNhZ1c(int i10) {
        if (i10 == 32) {
            this.qLLw0g = uTIfLNK0;
            return;
        }
        if (i10 == 64) {
            this.qLLw0g = uYRSwDm;
        } else {
            if (i10 == 128) {
                this.qLLw0g = yxejkub;
                return;
            }
            throw new IllegalArgumentException("Unsupported length: " + i10);
        }
    }

    public PNhZ1c(PNhZ1c pNhZ1c) {
        super(pNhZ1c);
    }
}
