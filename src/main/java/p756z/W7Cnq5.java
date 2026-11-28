package p756z;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 extends ZKBAd.LNd998w.AAnYcst {
    public final byte[] aXYSYCVY;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst extends ZKBAd.LNd998w.AAnYcst.MY3jR {
        public byte[] aXYSYCVY;
        public String eszJ2B0a;

        @Override // z.ZKBAd.LNd998w.AAnYcst.MY3jR
        public ZKBAd.LNd998w.AAnYcst.MY3jR aXYSYCVY(byte[] bArr) {
            if (bArr == null) {
                throw new NullPointerException("Null contents");
            }
            this.aXYSYCVY = bArr;
            return this;
        }

        @Override // z.ZKBAd.LNd998w.AAnYcst.MY3jR
        public ZKBAd.LNd998w.AAnYcst.MY3jR eLbhX59K(String str) {
            if (str == null) {
                throw new NullPointerException("Null filename");
            }
            this.eszJ2B0a = str;
            return this;
        }

        @Override // z.ZKBAd.LNd998w.AAnYcst.MY3jR
        public ZKBAd.LNd998w.AAnYcst eszJ2B0a() {
            byte[] bArr;
            String str = this.eszJ2B0a;
            if (str != null && (bArr = this.aXYSYCVY) != null) {
                return new W7Cnq5(str, bArr);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.eszJ2B0a == null) {
                sb2.append(" filename");
            }
            if (this.aXYSYCVY == null) {
                sb2.append(" contents");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }
    }

    @Override // z.ZKBAd.LNd998w.AAnYcst
    public byte[] aXYSYCVY() {
        return this.aXYSYCVY;
    }

    @Override // z.ZKBAd.LNd998w.AAnYcst
    public String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.LNd998w.AAnYcst) {
            ZKBAd.LNd998w.AAnYcst aAnYcst = (ZKBAd.LNd998w.AAnYcst) obj;
            if (this.eszJ2B0a.equals(aAnYcst.eLbhX59K())) {
                if (Arrays.equals(this.aXYSYCVY, aAnYcst instanceof W7Cnq5 ? ((W7Cnq5) aAnYcst).aXYSYCVY : aAnYcst.aXYSYCVY())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "File{filename=" + this.eszJ2B0a + ", contents=" + Arrays.toString(this.aXYSYCVY) + "}";
    }

    public W7Cnq5(String str, byte[] bArr) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = bArr;
    }
}
