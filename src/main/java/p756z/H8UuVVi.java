package p756z;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class H8UuVVi extends ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.AAnYcst {
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.AAnYcst.MY3jR {
        public String aXYSYCVY;
        public String eszJ2B0a;

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.AAnYcst.MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.AAnYcst.MY3jR aXYSYCVY(String str) {
            if (str == null) {
                throw new NullPointerException("Null rolloutId");
            }
            this.eszJ2B0a = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.AAnYcst.MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.AAnYcst.MY3jR eLbhX59K(String str) {
            if (str == null) {
                throw new NullPointerException("Null variantId");
            }
            this.aXYSYCVY = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.AAnYcst.MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.AAnYcst eszJ2B0a() {
            String str;
            String str2 = this.eszJ2B0a;
            if (str2 != null && (str = this.aXYSYCVY) != null) {
                return new H8UuVVi(str2, str);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.eszJ2B0a == null) {
                sb2.append(" rolloutId");
            }
            if (this.aXYSYCVY == null) {
                sb2.append(" variantId");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.AAnYcst
    public String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.AAnYcst
    public String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.AAnYcst) {
            ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.AAnYcst aAnYcst = (ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.AAnYcst) obj;
            if (this.eszJ2B0a.equals(aAnYcst.aXYSYCVY()) && this.aXYSYCVY.equals(aAnYcst.eLbhX59K())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "RolloutVariant{rolloutId=" + this.eszJ2B0a + ", variantId=" + this.aXYSYCVY + "}";
    }

    public H8UuVVi(String str, String str2) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
    }
}
