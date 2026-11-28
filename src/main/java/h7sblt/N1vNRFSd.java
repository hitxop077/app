package h7sblt;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class N1vNRFSd {
    public static final N1vNRFSd eLbhX59K = new N1vNRFSd("COMPOSITION");
    public XbU7b aXYSYCVY;
    public final List eszJ2B0a;

    public N1vNRFSd(String... strArr) {
        this.eszJ2B0a = Arrays.asList(strArr);
    }

    public final boolean aXYSYCVY() {
        List list = this.eszJ2B0a;
        return ((String) list.get(list.size() - 1)).equals("**");
    }

    public boolean dUI84(String str, int i10) {
        if (osx7Pl0E(str)) {
            return true;
        }
        if (i10 >= this.eszJ2B0a.size()) {
            return false;
        }
        return ((String) this.eszJ2B0a.get(i10)).equals(str) || ((String) this.eszJ2B0a.get(i10)).equals("**") || ((String) this.eszJ2B0a.get(i10)).equals(ku.XbU7b.ANY_MARKER);
    }

    public boolean eLbhX59K(String str, int i10) {
        if (i10 >= this.eszJ2B0a.size()) {
            return false;
        }
        boolean z10 = i10 == this.eszJ2B0a.size() - 1;
        String str2 = (String) this.eszJ2B0a.get(i10);
        if (!str2.equals("**")) {
            return (z10 || (i10 == this.eszJ2B0a.size() + (-2) && aXYSYCVY())) && (str2.equals(str) || str2.equals(ku.XbU7b.ANY_MARKER));
        }
        if (!z10 && ((String) this.eszJ2B0a.get(i10 + 1)).equals(str)) {
            return i10 == this.eszJ2B0a.size() + (-2) || (i10 == this.eszJ2B0a.size() + (-3) && aXYSYCVY());
        }
        if (z10) {
            return true;
        }
        int i11 = i10 + 1;
        if (i11 < this.eszJ2B0a.size() - 1) {
            return false;
        }
        return ((String) this.eszJ2B0a.get(i11)).equals(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
            if (!this.eszJ2B0a.equals(n1vNRFSd.eszJ2B0a)) {
                return false;
            }
            XbU7b xbU7b = this.aXYSYCVY;
            XbU7b xbU7b2 = n1vNRFSd.aXYSYCVY;
            if (xbU7b != null) {
                return xbU7b.equals(xbU7b2);
            }
            if (xbU7b2 == null) {
                return true;
            }
        }
        return false;
    }

    public N1vNRFSd eszJ2B0a(String str) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd(this);
        n1vNRFSd.eszJ2B0a.add(str);
        return n1vNRFSd;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        XbU7b xbU7b = this.aXYSYCVY;
        return iHashCode + (xbU7b != null ? xbU7b.hashCode() : 0);
    }

    public int ivfTYNl(String str, int i10) {
        if (osx7Pl0E(str)) {
            return 0;
        }
        if (((String) this.eszJ2B0a.get(i10)).equals("**")) {
            return (i10 != this.eszJ2B0a.size() - 1 && ((String) this.eszJ2B0a.get(i10 + 1)).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public boolean oZ7qYn(String str, int i10) {
        return "__container".equals(str) || i10 < this.eszJ2B0a.size() - 1 || ((String) this.eszJ2B0a.get(i10)).equals("**");
    }

    public final boolean osx7Pl0E(String str) {
        return "__container".equals(str);
    }

    public N1vNRFSd rjljd6i(XbU7b xbU7b) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd(this);
        n1vNRFSd.aXYSYCVY = xbU7b;
        return n1vNRFSd;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("KeyPath{keys=");
        sb2.append(this.eszJ2B0a);
        sb2.append(",resolved=");
        sb2.append(this.aXYSYCVY != null);
        sb2.append('}');
        return sb2.toString();
    }

    public XbU7b zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public N1vNRFSd(N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = new ArrayList(n1vNRFSd.eszJ2B0a);
        this.aXYSYCVY = n1vNRFSd.aXYSYCVY;
    }
}
