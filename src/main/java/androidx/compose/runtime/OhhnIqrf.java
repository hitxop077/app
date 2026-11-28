package androidx.compose.runtime;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class OhhnIqrf implements XbU7b {
    public final int aXYSYCVY;
    public int eLbhX59K;
    public final XbU7b eszJ2B0a;

    public OhhnIqrf(XbU7b xbU7b, int i10) {
        this.eszJ2B0a = xbU7b;
        this.aXYSYCVY = i10;
    }

    @Override // androidx.compose.runtime.XbU7b
    public Object aXYSYCVY() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    @Override // androidx.compose.runtime.XbU7b
    public void clear() {
        Gyx10a.rtsRj("Clear is not valid on OffsetApplier");
    }

    @Override // androidx.compose.runtime.XbU7b
    public void dUI84(int i10, Object obj) {
        this.eszJ2B0a.dUI84(i10 + (this.eLbhX59K == 0 ? this.aXYSYCVY : 0), obj);
    }

    @Override // androidx.compose.runtime.XbU7b
    public void eszJ2B0a(int i10, int i11) {
        this.eszJ2B0a.eszJ2B0a(i10 + (this.eLbhX59K == 0 ? this.aXYSYCVY : 0), i11);
    }

    @Override // androidx.compose.runtime.XbU7b
    public void ivfTYNl(int i10, int i11, int i12) {
        int i13 = this.eLbhX59K == 0 ? this.aXYSYCVY : 0;
        this.eszJ2B0a.ivfTYNl(i10 + i13, i11 + i13, i12);
    }

    @Override // androidx.compose.runtime.XbU7b
    public void oZ7qYn(Object obj) {
        this.eLbhX59K++;
        this.eszJ2B0a.oZ7qYn(obj);
    }

    @Override // androidx.compose.runtime.XbU7b
    public void osx7Pl0E(int i10, Object obj) {
        this.eszJ2B0a.osx7Pl0E(i10 + (this.eLbhX59K == 0 ? this.aXYSYCVY : 0), obj);
    }

    @Override // androidx.compose.runtime.XbU7b
    public void rjljd6i() {
        if (!(this.eLbhX59K > 0)) {
            Gyx10a.rtsRj("OffsetApplier up called with no corresponding down");
        }
        this.eLbhX59K--;
        this.eszJ2B0a.rjljd6i();
    }
}
