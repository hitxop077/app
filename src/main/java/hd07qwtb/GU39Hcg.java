package hd07qwtb;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg {
    public final byte[] aXYSYCVY;
    public final qszy7qz.RFQ3AA8 eszJ2B0a;

    public GU39Hcg(qszy7qz.RFQ3AA8 rfq3aa8, byte[] bArr) {
        if (rfq3aa8 == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.eszJ2B0a = rfq3aa8;
        this.aXYSYCVY = bArr;
    }

    public qszy7qz.RFQ3AA8 aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        if (this.eszJ2B0a.equals(gU39Hcg.eszJ2B0a)) {
            return Arrays.equals(this.aXYSYCVY, gU39Hcg.aXYSYCVY);
        }
        return false;
    }

    public byte[] eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return ((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.eszJ2B0a + ", bytes=[...]}";
    }
}
