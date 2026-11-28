package p756z;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IMpOqqn extends ZKBAd.N1vNRFSd.XbU7b {
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd.N1vNRFSd.XbU7b.MY3jR {
        public String eszJ2B0a;

        @Override // z.ZKBAd.N1vNRFSd.XbU7b.MY3jR
        public ZKBAd.N1vNRFSd.XbU7b.MY3jR aXYSYCVY(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.eszJ2B0a = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.XbU7b.MY3jR
        public ZKBAd.N1vNRFSd.XbU7b eszJ2B0a() {
            String str = this.eszJ2B0a;
            if (str != null) {
                return new IMpOqqn(str);
            }
            throw new IllegalStateException("Missing required properties: identifier");
        }
    }

    @Override // z.ZKBAd.N1vNRFSd.XbU7b
    public String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.N1vNRFSd.XbU7b) {
            return this.eszJ2B0a.equals(((ZKBAd.N1vNRFSd.XbU7b) obj).aXYSYCVY());
        }
        return false;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "User{identifier=" + this.eszJ2B0a + "}";
    }

    public IMpOqqn(String str) {
        this.eszJ2B0a = str;
    }
}
