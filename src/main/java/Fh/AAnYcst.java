package Fh;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst extends MY3jR {
    public final boolean eszJ2B0a;

    public AAnYcst(boolean z10) {
        super(null);
        this.eszJ2B0a = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AAnYcst) && this.eszJ2B0a == ((AAnYcst) obj).eszJ2B0a;
    }

    public int hashCode() {
        return Boolean.hashCode(this.eszJ2B0a);
    }

    public String toString() {
        return "ChipClearFilter(clearAll=" + this.eszJ2B0a + ")";
    }
}
