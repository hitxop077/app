package p184g0;

import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.OutputStream;
import p123e0.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst extends OutputStream implements AutoCloseable {
    public W7Cnq5 gmzPK;
    public final OutputStream njNibPNp;
    public final Timer vo5p9AUA;
    public long zYD7SXW6 = -1;

    public AAnYcst(OutputStream outputStream, W7Cnq5 w7Cnq5, Timer timer) {
        this.njNibPNp = outputStream;
        this.gmzPK = w7Cnq5;
        this.vo5p9AUA = timer;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        long j10 = this.zYD7SXW6;
        if (j10 != -1) {
            this.gmzPK.uTIfLNK0(j10);
        }
        this.gmzPK.rJCQt16(this.vo5p9AUA.eLbhX59K());
        try {
            this.njNibPNp.close();
        } catch (IOException e10) {
            this.gmzPK.jAM6dcNA(this.vo5p9AUA.eLbhX59K());
            GU39Hcg.zDWsfFRp(this.gmzPK);
            throw e10;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        try {
            this.njNibPNp.flush();
        } catch (IOException e10) {
            this.gmzPK.jAM6dcNA(this.vo5p9AUA.eLbhX59K());
            GU39Hcg.zDWsfFRp(this.gmzPK);
            throw e10;
        }
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        try {
            this.njNibPNp.write(i10);
            long j10 = this.zYD7SXW6 + 1;
            this.zYD7SXW6 = j10;
            this.gmzPK.uTIfLNK0(j10);
        } catch (IOException e10) {
            this.gmzPK.jAM6dcNA(this.vo5p9AUA.eLbhX59K());
            GU39Hcg.zDWsfFRp(this.gmzPK);
            throw e10;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        try {
            this.njNibPNp.write(bArr);
            long length = this.zYD7SXW6 + ((long) bArr.length);
            this.zYD7SXW6 = length;
            this.gmzPK.uTIfLNK0(length);
        } catch (IOException e10) {
            this.gmzPK.jAM6dcNA(this.vo5p9AUA.eLbhX59K());
            GU39Hcg.zDWsfFRp(this.gmzPK);
            throw e10;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        try {
            this.njNibPNp.write(bArr, i10, i11);
            long j10 = this.zYD7SXW6 + ((long) i11);
            this.zYD7SXW6 = j10;
            this.gmzPK.uTIfLNK0(j10);
        } catch (IOException e10) {
            this.gmzPK.jAM6dcNA(this.vo5p9AUA.eLbhX59K());
            GU39Hcg.zDWsfFRp(this.gmzPK);
            throw e10;
        }
    }
}
