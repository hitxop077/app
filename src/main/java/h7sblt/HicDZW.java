package h7sblt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class HicDZW {
    public Object aXYSYCVY;
    public Object eszJ2B0a;

    public static boolean eszJ2B0a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public void aXYSYCVY(Object obj, Object obj2) {
        this.eszJ2B0a = obj;
        this.aXYSYCVY = obj2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof wodoxfe.N1vNRFSd)) {
            return false;
        }
        wodoxfe.N1vNRFSd n1vNRFSd = (wodoxfe.N1vNRFSd) obj;
        return eszJ2B0a(n1vNRFSd.eszJ2B0a, this.eszJ2B0a) && eszJ2B0a(n1vNRFSd.aXYSYCVY, this.aXYSYCVY);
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
