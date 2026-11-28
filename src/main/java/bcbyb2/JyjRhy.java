package bcbyb2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class JyjRhy extends LuF0Mbnr {
    public boolean aXYSYCVY;

    public JyjRhy(RwTuuqnz rwTuuqnz) {
        super(rwTuuqnz);
        this.eszJ2B0a.q1ORKN();
    }

    public final void bsO5Vo() {
        if (this.aXYSYCVY) {
            throw new IllegalStateException("Can't initialize twice");
        }
        sMxPLer();
        this.eszJ2B0a.fIz14cTt();
        this.aXYSYCVY = true;
    }

    public final boolean c1pvtY() {
        return this.aXYSYCVY;
    }

    public abstract boolean eImdmIyv();

    public final void n84TFkA9() {
        if (this.aXYSYCVY) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (eImdmIyv()) {
            return;
        }
        this.eszJ2B0a.fIz14cTt();
        this.aXYSYCVY = true;
    }

    public final void oyaOvpOs() {
        if (!c1pvtY()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public void sMxPLer() {
    }
}
