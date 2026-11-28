package p756z;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b extends ZKBAd.LNd998w {
    public final String aXYSYCVY;
    public final List eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst extends ZKBAd.LNd998w.MY3jR {
        public String aXYSYCVY;
        public List eszJ2B0a;

        @Override // z.ZKBAd.LNd998w.MY3jR
        public ZKBAd.LNd998w.MY3jR aXYSYCVY(List list) {
            if (list == null) {
                throw new NullPointerException("Null files");
            }
            this.eszJ2B0a = list;
            return this;
        }

        @Override // z.ZKBAd.LNd998w.MY3jR
        public ZKBAd.LNd998w.MY3jR eLbhX59K(String str) {
            this.aXYSYCVY = str;
            return this;
        }

        @Override // z.ZKBAd.LNd998w.MY3jR
        public ZKBAd.LNd998w eszJ2B0a() {
            List list = this.eszJ2B0a;
            if (list != null) {
                return new XbU7b(list, this.aXYSYCVY);
            }
            throw new IllegalStateException("Missing required properties: files");
        }
    }

    @Override // z.ZKBAd.LNd998w
    public List aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // z.ZKBAd.LNd998w
    public String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.LNd998w) {
            ZKBAd.LNd998w lNd998w = (ZKBAd.LNd998w) obj;
            if (this.eszJ2B0a.equals(lNd998w.aXYSYCVY()) && ((str = this.aXYSYCVY) != null ? str.equals(lNd998w.eLbhX59K()) : lNd998w.eLbhX59K() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.eszJ2B0a.hashCode() ^ 1000003) * 1000003;
        String str = this.aXYSYCVY;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "FilesPayload{files=" + this.eszJ2B0a + ", orgId=" + this.aXYSYCVY + "}";
    }

    public XbU7b(List list, String str) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = str;
    }
}
