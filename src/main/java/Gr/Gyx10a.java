package Gr;

/* JADX INFO: loaded from: classes5.dex */
public class Gyx10a extends U080F implements org.bouncycastle.crypto.N1vNRFSd {
    public boolean rJCQt16;
    public int[] uYRSwDm = null;
    public int[] yxejkub = null;
    public int[] mTWLV = null;

    public Gyx10a() {
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), dUI84()));
    }

    private int dUI84() {
        int[] iArr = this.uYRSwDm;
        return (iArr == null || iArr != this.mTWLV) ? 112 : 80;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[] iArr = this.uYRSwDm;
        if (iArr == null) {
            throw new IllegalStateException("DESede engine not initialised");
        }
        if (i10 + 8 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (i11 + 8 > bArr2.length) {
            throw new org.bouncycastle.crypto.AfGFIA("output buffer too short");
        }
        byte[] bArr3 = new byte[8];
        if (this.rJCQt16) {
            ivfTYNl(iArr, bArr, i10, bArr3, 0);
            ivfTYNl(this.yxejkub, bArr3, 0, bArr3, 0);
            ivfTYNl(this.mTWLV, bArr3, 0, bArr2, i11);
        } else {
            ivfTYNl(this.mTWLV, bArr, i10, bArr3, 0);
            ivfTYNl(this.yxejkub, bArr3, 0, bArr3, 0);
            ivfTYNl(this.uYRSwDm, bArr3, 0, bArr2, i11);
        }
        return 8;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return 8;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return "DESede";
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (!(jqavh instanceof Or.VX4rr)) {
            throw new IllegalArgumentException("invalid parameter passed to DESede init - " + jqavh.getClass().getName());
        }
        byte[] bArrAXYSYCVY = ((Or.VX4rr) jqavh).aXYSYCVY();
        if (bArrAXYSYCVY.length != 24 && bArrAXYSYCVY.length != 16) {
            throw new IllegalArgumentException("key size must be 16 or 24 bytes.");
        }
        this.rJCQt16 = z10;
        byte[] bArr = new byte[8];
        System.arraycopy(bArrAXYSYCVY, 0, bArr, 0, 8);
        this.uYRSwDm = osx7Pl0E(z10, bArr);
        byte[] bArr2 = new byte[8];
        System.arraycopy(bArrAXYSYCVY, 8, bArr2, 0, 8);
        this.yxejkub = osx7Pl0E(!z10, bArr2);
        if (bArrAXYSYCVY.length == 24) {
            byte[] bArr3 = new byte[8];
            System.arraycopy(bArrAXYSYCVY, 16, bArr3, 0, 8);
            this.mTWLV = osx7Pl0E(z10, bArr3);
        } else {
            this.mTWLV = this.uYRSwDm;
        }
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), dUI84(), jqavh, TPlO3.eszJ2B0a(this.rJCQt16)));
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
    }
}
