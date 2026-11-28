package btej7;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public int njNibPNp;

    public final void jAM6dcNA(int i10) {
        this.njNibPNp = i10;
    }

    public final boolean q1ORKN(int i10) {
        return (this.njNibPNp & i10) == i10;
    }

    public final void qLLw0g(int i10) {
        this.njNibPNp = (~i10) & this.njNibPNp;
    }

    public final boolean rJCQt16() {
        return q1ORKN(1);
    }

    public final void rjljd6i(int i10) {
        this.njNibPNp = i10 | this.njNibPNp;
    }

    public final boolean uTIfLNK0() {
        return q1ORKN(268435456);
    }

    public final boolean uYRSwDm() {
        return q1ORKN(Integer.MIN_VALUE);
    }

    public final boolean yxejkub() {
        return q1ORKN(4);
    }

    public void zPJpxWz() {
        this.njNibPNp = 0;
    }
}
