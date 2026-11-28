package coil3.decode;

import kotlin.Unit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class NUIvmoc implements O5Z56VT6 {
    public final Object fdmP9GD = new Object();
    public final String gmzPK;
    public final p090cr.UjGBKKw njNibPNp;
    public p090cr.W7Cnq5 pz7TsV;
    public final p090cr.Bv3FS vo5p9AUA;
    public boolean vskcqLTQ;
    public final O5Z56VT6.MY3jR xINpNt2d;
    public final AutoCloseable zYD7SXW6;

    public NUIvmoc(p090cr.UjGBKKw ujGBKKw, p090cr.Bv3FS bv3FS, String str, AutoCloseable autoCloseable, O5Z56VT6.MY3jR mY3jR) {
        this.njNibPNp = ujGBKKw;
        this.vo5p9AUA = bv3FS;
        this.gmzPK = str;
        this.zYD7SXW6 = autoCloseable;
        this.xINpNt2d = mY3jR;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.fdmP9GD) {
            try {
                this.vskcqLTQ = true;
                p090cr.W7Cnq5 w7Cnq5 = this.pz7TsV;
                if (w7Cnq5 != null) {
                    coil3.util.GMtmhHQ.oZ7qYn(w7Cnq5);
                }
                AutoCloseable autoCloseable = this.zYD7SXW6;
                if (autoCloseable != null) {
                    coil3.util.GMtmhHQ.rjljd6i(autoCloseable);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // coil3.decode.O5Z56VT6
    public O5Z56VT6.MY3jR eLbhX59K() {
        return this.xINpNt2d;
    }

    public final void eszJ2B0a() {
        if (this.vskcqLTQ) {
            throw new IllegalStateException("closed");
        }
    }

    @Override // coil3.decode.O5Z56VT6
    public p090cr.UjGBKKw fJF5ikJ() {
        return ivfTYNl();
    }

    public p090cr.UjGBKKw ivfTYNl() {
        p090cr.UjGBKKw ujGBKKw;
        synchronized (this.fdmP9GD) {
            eszJ2B0a();
            ujGBKKw = this.njNibPNp;
        }
        return ujGBKKw;
    }

    @Override // coil3.decode.O5Z56VT6
    public p090cr.Bv3FS mTWLV() {
        return this.vo5p9AUA;
    }

    public final String osx7Pl0E() {
        return this.gmzPK;
    }

    @Override // coil3.decode.O5Z56VT6
    public p090cr.W7Cnq5 source() {
        synchronized (this.fdmP9GD) {
            eszJ2B0a();
            p090cr.W7Cnq5 w7Cnq5 = this.pz7TsV;
            if (w7Cnq5 != null) {
                return w7Cnq5;
            }
            p090cr.W7Cnq5 w7Cnq5ELbhX59K = p090cr.ZKBAd.eLbhX59K(mTWLV().n84TFkA9(this.njNibPNp));
            this.pz7TsV = w7Cnq5ELbhX59K;
            return w7Cnq5ELbhX59K;
        }
    }
}
