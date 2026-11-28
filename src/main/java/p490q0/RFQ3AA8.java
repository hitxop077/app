package p490q0;

import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 extends N1vNRFSd {
    public final Set eszJ2B0a;

    public RFQ3AA8(Set set) {
        if (set == null) {
            throw new NullPointerException("Null rolloutAssignments");
        }
        this.eszJ2B0a = set;
    }

    @Override // p490q0.N1vNRFSd
    public Set aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof N1vNRFSd) {
            return this.eszJ2B0a.equals(((N1vNRFSd) obj).aXYSYCVY());
        }
        return false;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "RolloutsState{rolloutAssignments=" + this.eszJ2B0a + "}";
    }
}
