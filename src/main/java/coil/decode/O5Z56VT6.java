package coil.decode;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p090cr.UjGBKKw;
import p090cr.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O5Z56VT6 extends VI3TfJlk {
    public p090cr.W7Cnq5 gmzPK;
    public final VI3TfJlk.MY3jR njNibPNp;
    public boolean vo5p9AUA;
    public UjGBKKw xINpNt2d;
    public Function0 zYD7SXW6;

    public O5Z56VT6(p090cr.W7Cnq5 w7Cnq5, Function0 function0, VI3TfJlk.MY3jR mY3jR) {
        super(null);
        this.njNibPNp = mY3jR;
        this.gmzPK = w7Cnq5;
        this.zYD7SXW6 = function0;
    }

    private final void ivfTYNl() {
        if (this.vo5p9AUA) {
            throw new IllegalStateException("closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            this.vo5p9AUA = true;
            p090cr.W7Cnq5 w7Cnq5 = this.gmzPK;
            if (w7Cnq5 != null) {
                coil.util.Lx1jI.zDWsfFRp(w7Cnq5);
            }
            UjGBKKw ujGBKKw = this.xINpNt2d;
            if (ujGBKKw != null) {
                mTWLV().qLLw0g(ujGBKKw);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // coil.decode.VI3TfJlk
    public VI3TfJlk.MY3jR eszJ2B0a() {
        return this.njNibPNp;
    }

    public p090cr.Bv3FS mTWLV() {
        return p090cr.Bv3FS.vo5p9AUA;
    }

    @Override // coil.decode.VI3TfJlk
    public synchronized p090cr.W7Cnq5 source() {
        ivfTYNl();
        p090cr.W7Cnq5 w7Cnq5 = this.gmzPK;
        if (w7Cnq5 != null) {
            return w7Cnq5;
        }
        p090cr.Bv3FS bv3FSMTWLV = mTWLV();
        UjGBKKw ujGBKKw = this.xINpNt2d;
        Intrinsics.checkNotNull(ujGBKKw);
        p090cr.W7Cnq5 w7Cnq5ELbhX59K = ZKBAd.eLbhX59K(bv3FSMTWLV.n84TFkA9(ujGBKKw));
        this.gmzPK = w7Cnq5ELbhX59K;
        return w7Cnq5ELbhX59K;
    }
}
