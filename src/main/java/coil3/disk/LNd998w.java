package coil3.disk;

import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import p090cr.ECK8f;
import p090cr.FsJiNjAN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements FsJiNjAN {
    public boolean gmzPK;
    public final FsJiNjAN njNibPNp;
    public final Function1 vo5p9AUA;

    public LNd998w(FsJiNjAN fsJiNjAN, Function1 function1) {
        this.njNibPNp = fsJiNjAN;
        this.vo5p9AUA = function1;
    }

    @Override // p090cr.FsJiNjAN, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.njNibPNp.close();
        } catch (IOException e10) {
            this.gmzPK = true;
            this.vo5p9AUA.invoke(e10);
        }
    }

    @Override // p090cr.FsJiNjAN, java.io.Flushable
    public void flush() {
        try {
            this.njNibPNp.flush();
        } catch (IOException e10) {
            this.gmzPK = true;
            this.vo5p9AUA.invoke(e10);
        }
    }

    @Override // p090cr.FsJiNjAN
    public ECK8f timeout() {
        return this.njNibPNp.timeout();
    }

    @Override // p090cr.FsJiNjAN
    public void write(p090cr.N1vNRFSd n1vNRFSd, long j10) throws EOFException {
        if (this.gmzPK) {
            n1vNRFSd.skip(j10);
            return;
        }
        try {
            this.njNibPNp.write(n1vNRFSd, j10);
        } catch (IOException e10) {
            this.gmzPK = true;
            this.vo5p9AUA.invoke(e10);
        }
    }
}
