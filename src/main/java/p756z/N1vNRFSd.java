package p756z;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd extends ZKBAd.RFQ3AA8 {
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd.RFQ3AA8.MY3jR {
        public String aXYSYCVY;
        public String eszJ2B0a;

        @Override // z.ZKBAd.RFQ3AA8.MY3jR
        public ZKBAd.RFQ3AA8.MY3jR aXYSYCVY(String str) {
            if (str == null) {
                throw new NullPointerException("Null key");
            }
            this.eszJ2B0a = str;
            return this;
        }

        @Override // z.ZKBAd.RFQ3AA8.MY3jR
        public ZKBAd.RFQ3AA8.MY3jR eLbhX59K(String str) {
            if (str == null) {
                throw new NullPointerException("Null value");
            }
            this.aXYSYCVY = str;
            return this;
        }

        @Override // z.ZKBAd.RFQ3AA8.MY3jR
        public ZKBAd.RFQ3AA8 eszJ2B0a() {
            String str;
            String str2 = this.eszJ2B0a;
            if (str2 != null && (str = this.aXYSYCVY) != null) {
                return new N1vNRFSd(str2, str);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.eszJ2B0a == null) {
                sb2.append(" key");
            }
            if (this.aXYSYCVY == null) {
                sb2.append(" value");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }
    }

    @Override // z.ZKBAd.RFQ3AA8
    public String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // z.ZKBAd.RFQ3AA8
    public String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.RFQ3AA8) {
            ZKBAd.RFQ3AA8 rfq3aa8 = (ZKBAd.RFQ3AA8) obj;
            if (this.eszJ2B0a.equals(rfq3aa8.aXYSYCVY()) && this.aXYSYCVY.equals(rfq3aa8.eLbhX59K())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "CustomAttribute{key=" + this.eszJ2B0a + ", value=" + this.aXYSYCVY + "}";
    }

    public N1vNRFSd(String str, String str2) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
    }
}
