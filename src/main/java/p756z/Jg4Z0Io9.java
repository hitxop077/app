package p756z;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Jg4Z0Io9 extends ZKBAd.N1vNRFSd.LNd998w.AbstractC2374LNd998w {
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd.N1vNRFSd.LNd998w.AbstractC2374LNd998w.MY3jR {
        public String eszJ2B0a;

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.AbstractC2374LNd998w.MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.AbstractC2374LNd998w.MY3jR aXYSYCVY(String str) {
            if (str == null) {
                throw new NullPointerException("Null content");
            }
            this.eszJ2B0a = str;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.AbstractC2374LNd998w.MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.AbstractC2374LNd998w eszJ2B0a() {
            String str = this.eszJ2B0a;
            if (str != null) {
                return new Jg4Z0Io9(str);
            }
            throw new IllegalStateException("Missing required properties: content");
        }
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.AbstractC2374LNd998w
    public String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.N1vNRFSd.LNd998w.AbstractC2374LNd998w) {
            return this.eszJ2B0a.equals(((ZKBAd.N1vNRFSd.LNd998w.AbstractC2374LNd998w) obj).aXYSYCVY());
        }
        return false;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Log{content=" + this.eszJ2B0a + "}";
    }

    public Jg4Z0Io9(String str) {
        this.eszJ2B0a = str;
    }
}
