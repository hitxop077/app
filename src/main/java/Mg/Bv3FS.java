package Mg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class Bv3FS extends JmXmcSi {
    public static final int $stable = 0;
    private final boolean show;

    public Bv3FS(boolean z10) {
        this.show = z10;
    }

    public static /* synthetic */ Bv3FS copy$default(Bv3FS bv3FS, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = bv3FS.show;
        }
        return bv3FS.copy(z10);
    }

    @Override // Mg.JmXmcSi
    public Object clone() {
        return super.clone();
    }

    public final boolean component1() {
        return this.show;
    }

    public final Bv3FS copy(boolean z10) {
        return new Bv3FS(z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Bv3FS) && this.show == ((Bv3FS) obj).show;
    }

    public final boolean getShow() {
        return this.show;
    }

    public int hashCode() {
        return Boolean.hashCode(this.show);
    }

    public String toString() {
        return "ShowMoreItem(show=" + this.show + ")";
    }
}
