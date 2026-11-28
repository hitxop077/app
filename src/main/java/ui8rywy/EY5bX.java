package ui8rywy;

import android.os.Handler;
import com.facebook.GraphRequest;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class EY5bX extends OutputStream implements AfGFIA {
    public GraphRequest gmzPK;
    public final Handler njNibPNp;
    public final Map vo5p9AUA = new HashMap();
    public int xINpNt2d;
    public RNKsLmd zYD7SXW6;

    public EY5bX(Handler handler) {
        this.njNibPNp = handler;
    }

    public final Map dUI84() {
        return this.vo5p9AUA;
    }

    @Override // ui8rywy.AfGFIA
    public void eszJ2B0a(GraphRequest graphRequest) {
        this.gmzPK = graphRequest;
        this.zYD7SXW6 = graphRequest != null ? (RNKsLmd) this.vo5p9AUA.get(graphRequest) : null;
    }

    public final void ivfTYNl(long j10) {
        GraphRequest graphRequest = this.gmzPK;
        if (graphRequest == null) {
            return;
        }
        if (this.zYD7SXW6 == null) {
            RNKsLmd rNKsLmd = new RNKsLmd(this.njNibPNp, graphRequest);
            this.zYD7SXW6 = rNKsLmd;
            this.vo5p9AUA.put(graphRequest, rNKsLmd);
        }
        RNKsLmd rNKsLmd2 = this.zYD7SXW6;
        if (rNKsLmd2 != null) {
            rNKsLmd2.aXYSYCVY(j10);
        }
        this.xINpNt2d += (int) j10;
    }

    public final int osx7Pl0E() {
        return this.xINpNt2d;
    }

    @Override // java.io.OutputStream
    public void write(byte[] buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        ivfTYNl(buffer.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] buffer, int i10, int i11) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        ivfTYNl(i11);
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        ivfTYNl(1L);
    }
}
