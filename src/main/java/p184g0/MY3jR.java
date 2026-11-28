package p184g0;

import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.InputStream;
import p123e0.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends InputStream implements AutoCloseable {
    public final Timer gmzPK;
    public final InputStream njNibPNp;
    public final W7Cnq5 vo5p9AUA;
    public long xINpNt2d;
    public long zYD7SXW6 = -1;
    public long fdmP9GD = -1;

    public MY3jR(InputStream inputStream, W7Cnq5 w7Cnq5, Timer timer) {
        this.gmzPK = timer;
        this.njNibPNp = inputStream;
        this.vo5p9AUA = w7Cnq5;
        this.xINpNt2d = w7Cnq5.ivfTYNl();
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        try {
            return this.njNibPNp.available();
        } catch (IOException e10) {
            this.vo5p9AUA.jAM6dcNA(this.gmzPK.eLbhX59K());
            GU39Hcg.zDWsfFRp(this.vo5p9AUA);
            throw e10;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        long jELbhX59K = this.gmzPK.eLbhX59K();
        if (this.fdmP9GD == -1) {
            this.fdmP9GD = jELbhX59K;
        }
        try {
            this.njNibPNp.close();
            long j10 = this.zYD7SXW6;
            if (j10 != -1) {
                this.vo5p9AUA.mTWLV(j10);
            }
            long j11 = this.xINpNt2d;
            if (j11 != -1) {
                this.vo5p9AUA.rtsRj(j11);
            }
            this.vo5p9AUA.jAM6dcNA(this.fdmP9GD);
            this.vo5p9AUA.aXYSYCVY();
        } catch (IOException e10) {
            this.vo5p9AUA.jAM6dcNA(this.gmzPK.eLbhX59K());
            GU39Hcg.zDWsfFRp(this.vo5p9AUA);
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        this.njNibPNp.mark(i10);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.njNibPNp.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            int i10 = this.njNibPNp.read();
            long jELbhX59K = this.gmzPK.eLbhX59K();
            if (this.xINpNt2d == -1) {
                this.xINpNt2d = jELbhX59K;
            }
            if (i10 == -1 && this.fdmP9GD == -1) {
                this.fdmP9GD = jELbhX59K;
                this.vo5p9AUA.jAM6dcNA(jELbhX59K);
                this.vo5p9AUA.aXYSYCVY();
                return i10;
            }
            long j10 = this.zYD7SXW6 + 1;
            this.zYD7SXW6 = j10;
            this.vo5p9AUA.mTWLV(j10);
            return i10;
        } catch (IOException e10) {
            this.vo5p9AUA.jAM6dcNA(this.gmzPK.eLbhX59K());
            GU39Hcg.zDWsfFRp(this.vo5p9AUA);
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        try {
            this.njNibPNp.reset();
        } catch (IOException e10) {
            this.vo5p9AUA.jAM6dcNA(this.gmzPK.eLbhX59K());
            GU39Hcg.zDWsfFRp(this.vo5p9AUA);
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        try {
            long jSkip = this.njNibPNp.skip(j10);
            long jELbhX59K = this.gmzPK.eLbhX59K();
            if (this.xINpNt2d == -1) {
                this.xINpNt2d = jELbhX59K;
            }
            if (jSkip == -1 && this.fdmP9GD == -1) {
                this.fdmP9GD = jELbhX59K;
                this.vo5p9AUA.jAM6dcNA(jELbhX59K);
                return jSkip;
            }
            long j11 = this.zYD7SXW6 + jSkip;
            this.zYD7SXW6 = j11;
            this.vo5p9AUA.mTWLV(j11);
            return jSkip;
        } catch (IOException e10) {
            this.vo5p9AUA.jAM6dcNA(this.gmzPK.eLbhX59K());
            GU39Hcg.zDWsfFRp(this.vo5p9AUA);
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        try {
            int i12 = this.njNibPNp.read(bArr, i10, i11);
            long jELbhX59K = this.gmzPK.eLbhX59K();
            if (this.xINpNt2d == -1) {
                this.xINpNt2d = jELbhX59K;
            }
            if (i12 == -1 && this.fdmP9GD == -1) {
                this.fdmP9GD = jELbhX59K;
                this.vo5p9AUA.jAM6dcNA(jELbhX59K);
                this.vo5p9AUA.aXYSYCVY();
                return i12;
            }
            long j10 = this.zYD7SXW6 + ((long) i12);
            this.zYD7SXW6 = j10;
            this.vo5p9AUA.mTWLV(j10);
            return i12;
        } catch (IOException e10) {
            this.vo5p9AUA.jAM6dcNA(this.gmzPK.eLbhX59K());
            GU39Hcg.zDWsfFRp(this.vo5p9AUA);
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            int i10 = this.njNibPNp.read(bArr);
            long jELbhX59K = this.gmzPK.eLbhX59K();
            if (this.xINpNt2d == -1) {
                this.xINpNt2d = jELbhX59K;
            }
            if (i10 == -1 && this.fdmP9GD == -1) {
                this.fdmP9GD = jELbhX59K;
                this.vo5p9AUA.jAM6dcNA(jELbhX59K);
                this.vo5p9AUA.aXYSYCVY();
                return i10;
            }
            long j10 = this.zYD7SXW6 + ((long) i10);
            this.zYD7SXW6 = j10;
            this.vo5p9AUA.mTWLV(j10);
            return i10;
        } catch (IOException e10) {
            this.vo5p9AUA.jAM6dcNA(this.gmzPK.eLbhX59K());
            GU39Hcg.zDWsfFRp(this.vo5p9AUA);
            throw e10;
        }
    }
}
