package bcbyb2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class IoNC2g6m extends KOcix7AQ {
    public boolean aXYSYCVY;

    public IoNC2g6m(RwTuuqnz rwTuuqnz) {
        super(rwTuuqnz);
        this.eszJ2B0a.q1ORKN();
    }

    public abstract boolean jAM6dcNA();

    public final void mTWLV() {
        if (this.aXYSYCVY) {
            throw new IllegalStateException("Can't initialize twice");
        }
        uTIfLNK0();
        this.eszJ2B0a.fIz14cTt();
        this.aXYSYCVY = true;
    }

    public final boolean rJCQt16() {
        return this.aXYSYCVY;
    }

    public final void uYRSwDm() {
        if (!rJCQt16()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void yxejkub() {
        if (this.aXYSYCVY) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (jAM6dcNA()) {
            return;
        }
        this.eszJ2B0a.fIz14cTt();
        this.aXYSYCVY = true;
    }

    public void uTIfLNK0() {
    }
}
