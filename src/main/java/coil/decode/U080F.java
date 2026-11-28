package coil.decode;

import java.io.Closeable;
import p090cr.UjGBKKw;
import p090cr.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class U080F extends VI3TfJlk {
    public boolean fdmP9GD;
    public final String gmzPK;
    public final UjGBKKw njNibPNp;
    public final p090cr.Bv3FS vo5p9AUA;
    public p090cr.W7Cnq5 vskcqLTQ;
    public final VI3TfJlk.MY3jR xINpNt2d;
    public final Closeable zYD7SXW6;

    public U080F(UjGBKKw ujGBKKw, p090cr.Bv3FS bv3FS, String str, Closeable closeable, VI3TfJlk.MY3jR mY3jR) {
        super(null);
        this.njNibPNp = ujGBKKw;
        this.vo5p9AUA = bv3FS;
        this.gmzPK = str;
        this.zYD7SXW6 = closeable;
        this.xINpNt2d = mY3jR;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            this.fdmP9GD = true;
            p090cr.W7Cnq5 w7Cnq5 = this.vskcqLTQ;
            if (w7Cnq5 != null) {
                coil.util.Lx1jI.zDWsfFRp(w7Cnq5);
            }
            Closeable closeable = this.zYD7SXW6;
            if (closeable != null) {
                coil.util.Lx1jI.zDWsfFRp(closeable);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // coil.decode.VI3TfJlk
    public VI3TfJlk.MY3jR eszJ2B0a() {
        return this.xINpNt2d;
    }

    public final void ivfTYNl() {
        if (this.fdmP9GD) {
            throw new IllegalStateException("closed");
        }
    }

    public p090cr.Bv3FS mTWLV() {
        return this.vo5p9AUA;
    }

    public final String osx7Pl0E() {
        return this.gmzPK;
    }

    @Override // coil.decode.VI3TfJlk
    public synchronized p090cr.W7Cnq5 source() {
        ivfTYNl();
        p090cr.W7Cnq5 w7Cnq5 = this.vskcqLTQ;
        if (w7Cnq5 != null) {
            return w7Cnq5;
        }
        p090cr.W7Cnq5 w7Cnq5ELbhX59K = ZKBAd.eLbhX59K(mTWLV().n84TFkA9(this.njNibPNp));
        this.vskcqLTQ = w7Cnq5ELbhX59K;
        return w7Cnq5ELbhX59K;
    }
}
