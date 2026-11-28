package Mg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class Lx1jI extends JmXmcSi {
    public static final int $stable = 0;
    private final boolean show;

    public Lx1jI(boolean z10) {
        this.show = z10;
    }

    public static /* synthetic */ Lx1jI copy$default(Lx1jI lx1jI, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = lx1jI.show;
        }
        return lx1jI.copy(z10);
    }

    @Override // Mg.JmXmcSi
    public Object clone() {
        return super.clone();
    }

    public final boolean component1() {
        return this.show;
    }

    public final Lx1jI copy(boolean z10) {
        return new Lx1jI(z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Lx1jI) && this.show == ((Lx1jI) obj).show;
    }

    public final boolean getShow() {
        return this.show;
    }

    public int hashCode() {
        return Boolean.hashCode(this.show);
    }

    public String toString() {
        return "ShimmerItem(show=" + this.show + ")";
    }
}
