package p756z;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LksRT6 extends ZKBAd.N1vNRFSd.LNd998w.XbU7b {
    public final List eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd.N1vNRFSd.LNd998w.XbU7b.MY3jR {
        public List eszJ2B0a;

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.XbU7b.MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.XbU7b.MY3jR aXYSYCVY(List list) {
            if (list == null) {
                throw new NullPointerException("Null rolloutAssignments");
            }
            this.eszJ2B0a = list;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.XbU7b.MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.XbU7b eszJ2B0a() {
            List list = this.eszJ2B0a;
            if (list != null) {
                return new LksRT6(list);
            }
            throw new IllegalStateException("Missing required properties: rolloutAssignments");
        }
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.XbU7b
    public List aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.N1vNRFSd.LNd998w.XbU7b) {
            return this.eszJ2B0a.equals(((ZKBAd.N1vNRFSd.LNd998w.XbU7b) obj).aXYSYCVY());
        }
        return false;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "RolloutsState{rolloutAssignments=" + this.eszJ2B0a + "}";
    }

    public LksRT6(List list) {
        this.eszJ2B0a = list;
    }
}
