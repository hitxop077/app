package d14g6x;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VI3TfJlk implements Jg4Z0Io9 {
    public int fdmP9GD;
    public final Jg4Z0Io9 gmzPK;
    public final boolean njNibPNp;
    public final boolean vo5p9AUA;
    public boolean vskcqLTQ;
    public final wtq3v5k.XbU7b xINpNt2d;
    public final MY3jR zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface MY3jR {
        void zDWsfFRp(wtq3v5k.XbU7b xbU7b, VI3TfJlk vI3TfJlk);
    }

    public VI3TfJlk(Jg4Z0Io9 jg4Z0Io9, boolean z10, boolean z11, wtq3v5k.XbU7b xbU7b, MY3jR mY3jR) {
        this.gmzPK = (Jg4Z0Io9) wjvz9nzo.Lx1jI.zDWsfFRp(jg4Z0Io9);
        this.njNibPNp = z10;
        this.vo5p9AUA = z11;
        this.xINpNt2d = xbU7b;
        this.zYD7SXW6 = (MY3jR) wjvz9nzo.Lx1jI.zDWsfFRp(mY3jR);
    }

    @Override // d14g6x.Jg4Z0Io9
    public int aXYSYCVY() {
        return this.gmzPK.aXYSYCVY();
    }

    public void dUI84() {
        boolean z10;
        synchronized (this) {
            int i10 = this.fdmP9GD;
            if (i10 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z10 = true;
            int i11 = i10 - 1;
            this.fdmP9GD = i11;
            if (i11 != 0) {
                z10 = false;
            }
        }
        if (z10) {
            this.zYD7SXW6.zDWsfFRp(this.xINpNt2d, this);
        }
    }

    @Override // d14g6x.Jg4Z0Io9
    public Class eLbhX59K() {
        return this.gmzPK.eLbhX59K();
    }

    @Override // d14g6x.Jg4Z0Io9
    public synchronized void eszJ2B0a() {
        if (this.fdmP9GD > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.vskcqLTQ) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.vskcqLTQ = true;
        if (this.vo5p9AUA) {
            this.gmzPK.eszJ2B0a();
        }
    }

    @Override // d14g6x.Jg4Z0Io9
    public Object get() {
        return this.gmzPK.get();
    }

    public Jg4Z0Io9 ivfTYNl() {
        return this.gmzPK;
    }

    public boolean osx7Pl0E() {
        return this.njNibPNp;
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.njNibPNp + ", listener=" + this.zYD7SXW6 + ", key=" + this.xINpNt2d + ", acquired=" + this.fdmP9GD + ", isRecycled=" + this.vskcqLTQ + ", resource=" + this.gmzPK + '}';
    }

    public synchronized void zDWsfFRp() {
        if (this.vskcqLTQ) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.fdmP9GD++;
    }
}
