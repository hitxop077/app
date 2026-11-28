package osy4tr7p;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 extends Gyx10a {
    public final byte[] aXYSYCVY;
    public final byte[] eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst extends Gyx10a.MY3jR {
        public byte[] aXYSYCVY;
        public byte[] eszJ2B0a;

        @Override // osy4tr7p.Gyx10a.MY3jR
        public Gyx10a.MY3jR aXYSYCVY(byte[] bArr) {
            this.eszJ2B0a = bArr;
            return this;
        }

        @Override // osy4tr7p.Gyx10a.MY3jR
        public Gyx10a.MY3jR eLbhX59K(byte[] bArr) {
            this.aXYSYCVY = bArr;
            return this;
        }

        @Override // osy4tr7p.Gyx10a.MY3jR
        public Gyx10a eszJ2B0a() {
            return new W7Cnq5(this.eszJ2B0a, this.aXYSYCVY);
        }
    }

    @Override // osy4tr7p.Gyx10a
    public byte[] aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // osy4tr7p.Gyx10a
    public byte[] eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Gyx10a) {
            Gyx10a gyx10a = (Gyx10a) obj;
            boolean z10 = gyx10a instanceof W7Cnq5;
            if (Arrays.equals(this.eszJ2B0a, z10 ? ((W7Cnq5) gyx10a).eszJ2B0a : gyx10a.aXYSYCVY())) {
                if (Arrays.equals(this.aXYSYCVY, z10 ? ((W7Cnq5) gyx10a).aXYSYCVY : gyx10a.eLbhX59K())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((Arrays.hashCode(this.eszJ2B0a) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.eszJ2B0a) + ", encryptedBlob=" + Arrays.toString(this.aXYSYCVY) + "}";
    }

    public W7Cnq5(byte[] bArr, byte[] bArr2) {
        this.eszJ2B0a = bArr;
        this.aXYSYCVY = bArr2;
    }
}
