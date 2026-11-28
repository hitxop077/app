package coil.memory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements MemoryCache {
    public final GU39Hcg aXYSYCVY;
    public final W7Cnq5 eszJ2B0a;

    public LNd998w(W7Cnq5 w7Cnq5, GU39Hcg gU39Hcg) {
        this.eszJ2B0a = w7Cnq5;
        this.aXYSYCVY = gU39Hcg;
    }

    @Override // coil.memory.MemoryCache
    public MemoryCache.AAnYcst aXYSYCVY(MemoryCache.Key key) {
        MemoryCache.AAnYcst aAnYcstAXYSYCVY = this.eszJ2B0a.aXYSYCVY(key);
        return aAnYcstAXYSYCVY == null ? this.aXYSYCVY.aXYSYCVY(key) : aAnYcstAXYSYCVY;
    }

    @Override // coil.memory.MemoryCache
    public void eLbhX59K(MemoryCache.Key key, MemoryCache.AAnYcst aAnYcst) {
        this.eszJ2B0a.eLbhX59K(MemoryCache.Key.aXYSYCVY(key, null, coil.util.RFQ3AA8.aXYSYCVY(key.getExtras()), 1, null), aAnYcst.eszJ2B0a(), coil.util.RFQ3AA8.aXYSYCVY(aAnYcst.aXYSYCVY()));
    }

    @Override // coil.memory.MemoryCache
    public void eszJ2B0a(int i10) {
        this.eszJ2B0a.eszJ2B0a(i10);
        this.aXYSYCVY.eszJ2B0a(i10);
    }
}
