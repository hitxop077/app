package wodoxfe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class N1vNRFSd {
    public final Object aXYSYCVY;
    public final Object eszJ2B0a;

    public N1vNRFSd(Object obj, Object obj2) {
        this.eszJ2B0a = obj;
        this.aXYSYCVY = obj2;
    }

    public static N1vNRFSd eszJ2B0a(Object obj, Object obj2) {
        return new N1vNRFSd(obj, obj2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return LNd998w.eszJ2B0a(n1vNRFSd.eszJ2B0a, this.eszJ2B0a) && LNd998w.eszJ2B0a(n1vNRFSd.aXYSYCVY, this.aXYSYCVY);
    }

    public int hashCode() {
        Object obj = this.eszJ2B0a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.aXYSYCVY;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.eszJ2B0a + " " + this.aXYSYCVY + "}";
    }
}
