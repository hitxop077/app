package coil3.decode;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Jg4Z0Io9 implements O5Z56VT6 {
    public p090cr.UjGBKKw fdmP9GD;
    public final Object gmzPK = new Object();
    public final p090cr.Bv3FS njNibPNp;
    public final O5Z56VT6.MY3jR vo5p9AUA;
    public p090cr.W7Cnq5 xINpNt2d;
    public boolean zYD7SXW6;

    public Jg4Z0Io9(p090cr.W7Cnq5 w7Cnq5, p090cr.Bv3FS bv3FS, O5Z56VT6.MY3jR mY3jR) {
        this.njNibPNp = bv3FS;
        this.vo5p9AUA = mY3jR;
        this.xINpNt2d = w7Cnq5;
    }

    private final void eszJ2B0a() {
        if (this.zYD7SXW6) {
            throw new IllegalStateException("closed");
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.gmzPK) {
            try {
                this.zYD7SXW6 = true;
                p090cr.W7Cnq5 w7Cnq5 = this.xINpNt2d;
                if (w7Cnq5 != null) {
                    coil3.util.GMtmhHQ.oZ7qYn(w7Cnq5);
                }
                p090cr.UjGBKKw ujGBKKw = this.fdmP9GD;
                if (ujGBKKw != null) {
                    mTWLV().qLLw0g(ujGBKKw);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // coil3.decode.O5Z56VT6
    public O5Z56VT6.MY3jR eLbhX59K() {
        return this.vo5p9AUA;
    }

    @Override // coil3.decode.O5Z56VT6
    public p090cr.UjGBKKw fJF5ikJ() {
        p090cr.UjGBKKw ujGBKKw;
        synchronized (this.gmzPK) {
            eszJ2B0a();
            ujGBKKw = this.fdmP9GD;
        }
        return ujGBKKw;
    }

    @Override // coil3.decode.O5Z56VT6
    public p090cr.Bv3FS mTWLV() {
        return this.njNibPNp;
    }

    @Override // coil3.decode.O5Z56VT6
    public p090cr.W7Cnq5 source() {
        synchronized (this.gmzPK) {
            eszJ2B0a();
            p090cr.W7Cnq5 w7Cnq5 = this.xINpNt2d;
            if (w7Cnq5 != null) {
                return w7Cnq5;
            }
            p090cr.Bv3FS bv3FSMTWLV = mTWLV();
            p090cr.UjGBKKw ujGBKKw = this.fdmP9GD;
            Intrinsics.checkNotNull(ujGBKKw);
            p090cr.W7Cnq5 w7Cnq5ELbhX59K = p090cr.ZKBAd.eLbhX59K(bv3FSMTWLV.n84TFkA9(ujGBKKw));
            this.xINpNt2d = w7Cnq5ELbhX59K;
            return w7Cnq5ELbhX59K;
        }
    }
}
