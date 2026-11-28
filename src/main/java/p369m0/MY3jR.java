package p369m0;

import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends AAnYcst {
    public final Set eszJ2B0a;

    public MY3jR(Set set) {
        if (set == null) {
            throw new NullPointerException("Null updatedKeys");
        }
        this.eszJ2B0a = set;
    }

    @Override // p369m0.AAnYcst
    public Set aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AAnYcst) {
            return this.eszJ2B0a.equals(((AAnYcst) obj).aXYSYCVY());
        }
        return false;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ConfigUpdate{updatedKeys=" + this.eszJ2B0a + "}";
    }
}
