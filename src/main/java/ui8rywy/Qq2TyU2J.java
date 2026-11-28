package ui8rywy;

import com.facebook.GraphRequest;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Qq2TyU2J extends FilterOutputStream implements AfGFIA, AutoCloseable {
    public long fdmP9GD;
    public final long gmzPK;
    public final RkdvoZ njNibPNp;
    public final Map vo5p9AUA;
    public RNKsLmd vskcqLTQ;
    public long xINpNt2d;
    public final long zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Qq2TyU2J(OutputStream out, RkdvoZ requests, Map progressMap, long j10) {
        super(out);
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(requests, "requests");
        Intrinsics.checkNotNullParameter(progressMap, "progressMap");
        this.njNibPNp = requests;
        this.vo5p9AUA = progressMap;
        this.gmzPK = j10;
        this.zYD7SXW6 = O5Z56VT6.c1pvtY();
    }

    private final void ivfTYNl(long j10) {
        RNKsLmd rNKsLmd = this.vskcqLTQ;
        if (rNKsLmd != null) {
            rNKsLmd.eszJ2B0a(j10);
        }
        long j11 = this.xINpNt2d + j10;
        this.xINpNt2d = j11;
        if (j11 >= this.fdmP9GD + this.zYD7SXW6 || j11 >= this.gmzPK) {
            osx7Pl0E();
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        Iterator it2 = this.vo5p9AUA.values().iterator();
        while (it2.hasNext()) {
            ((RNKsLmd) it2.next()).eLbhX59K();
        }
        osx7Pl0E();
    }

    @Override // ui8rywy.AfGFIA
    public void eszJ2B0a(GraphRequest graphRequest) {
        this.vskcqLTQ = graphRequest != null ? (RNKsLmd) this.vo5p9AUA.get(graphRequest) : null;
    }

    public final void osx7Pl0E() {
        if (this.xINpNt2d > this.fdmP9GD) {
            for (RkdvoZ.MY3jR mY3jR : this.njNibPNp.eImdmIyv()) {
            }
            this.fdmP9GD = this.xINpNt2d;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] buffer) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        ((FilterOutputStream) this).out.write(buffer);
        ivfTYNl(buffer.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] buffer, int i10, int i11) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        ((FilterOutputStream) this).out.write(buffer, i10, i11);
        ivfTYNl(i11);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i10) throws IOException {
        ((FilterOutputStream) this).out.write(i10);
        ivfTYNl(1L);
    }
}
