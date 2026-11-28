package bcbyb2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class GJMKnq extends W9gcuLk {
    public boolean eLbhX59K;

    public GJMKnq(YTT5ppK yTT5ppK) {
        super(yTT5ppK);
        this.aXYSYCVY.sgCXktTD();
    }

    public abstract boolean bsO5Vo();

    public final boolean n84TFkA9() {
        return this.eLbhX59K;
    }

    public final void oyaOvpOs() {
        if (this.eLbhX59K) {
            throw new IllegalStateException("Can't initialize twice");
        }
        bsO5Vo();
        this.aXYSYCVY.aB0u11();
        this.eLbhX59K = true;
    }

    public final void rtsRj() {
        if (!n84TFkA9()) {
            throw new IllegalStateException("Not initialized");
        }
    }
}
