package Lq;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.EventListener;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p090cr.FsJiNjAN;
import p090cr.Kuh1mAB7;
import p090cr.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class GU39Hcg {
    public final EventListener aXYSYCVY;
    public final HicDZW eLbhX59K;
    public final SFMiYa eszJ2B0a;
    public boolean ivfTYNl;
    public boolean osx7Pl0E;
    public final Mq.LNd998w zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends p090cr.U080F {
        public final /* synthetic */ GU39Hcg fdmP9GD;
        public boolean gmzPK;
        public final long njNibPNp;
        public long vo5p9AUA;
        public boolean xINpNt2d;
        public boolean zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(GU39Hcg gU39Hcg, Kuh1mAB7 delegate, long j10) {
            super(delegate);
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.fdmP9GD = gU39Hcg;
            this.njNibPNp = j10;
            this.gmzPK = true;
            if (j10 == 0) {
                eszJ2B0a(null);
            }
        }

        @Override // p090cr.U080F, p090cr.Kuh1mAB7, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.xINpNt2d) {
                return;
            }
            this.xINpNt2d = true;
            try {
                super.close();
            } catch (IOException e10) {
                throw eszJ2B0a(e10);
            }
        }

        public final IOException eszJ2B0a(IOException iOException) {
            if (this.zYD7SXW6) {
                return iOException;
            }
            this.zYD7SXW6 = true;
            if (iOException == null && this.gmzPK) {
                this.gmzPK = false;
                this.fdmP9GD.qLLw0g().responseBodyStart(this.fdmP9GD.rjljd6i());
            }
            return GU39Hcg.eLbhX59K(this.fdmP9GD, this.vo5p9AUA, true, false, iOException, 4, null);
        }

        @Override // p090cr.U080F, p090cr.Kuh1mAB7
        public long read(p090cr.N1vNRFSd sink, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (this.xINpNt2d) {
                throw new IllegalStateException("closed");
            }
            try {
                long j11 = delegate().read(sink, j10);
                if (this.gmzPK) {
                    this.gmzPK = false;
                    this.fdmP9GD.qLLw0g().responseBodyStart(this.fdmP9GD.rjljd6i());
                }
                if (j11 == -1) {
                    eszJ2B0a(null);
                    return -1L;
                }
                long j12 = this.vo5p9AUA + j11;
                long j13 = this.njNibPNp;
                if (j13 != -1 && j12 > j13) {
                    throw new ProtocolException("expected " + this.njNibPNp + " bytes but received " + j12);
                }
                this.vo5p9AUA = j12;
                if (this.fdmP9GD.zDWsfFRp.dUI84()) {
                    eszJ2B0a(null);
                }
                return j11;
            } catch (IOException e10) {
                throw eszJ2B0a(e10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends p090cr.SFMiYa {
        public long gmzPK;
        public final long njNibPNp;
        public boolean vo5p9AUA;
        public final /* synthetic */ GU39Hcg xINpNt2d;
        public boolean zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(GU39Hcg gU39Hcg, FsJiNjAN delegate, long j10) {
            super(delegate);
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.xINpNt2d = gU39Hcg;
            this.njNibPNp = j10;
        }

        private final IOException eszJ2B0a(IOException iOException) {
            if (this.vo5p9AUA) {
                return iOException;
            }
            this.vo5p9AUA = true;
            return GU39Hcg.eLbhX59K(this.xINpNt2d, this.gmzPK, false, true, iOException, 2, null);
        }

        @Override // p090cr.SFMiYa, p090cr.FsJiNjAN, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.zYD7SXW6) {
                return;
            }
            this.zYD7SXW6 = true;
            long j10 = this.njNibPNp;
            if (j10 != -1 && this.gmzPK != j10) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
            } catch (IOException e10) {
                throw eszJ2B0a(e10);
            }
        }

        @Override // p090cr.SFMiYa, p090cr.FsJiNjAN, java.io.Flushable
        public void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e10) {
                throw eszJ2B0a(e10);
            }
        }

        @Override // p090cr.SFMiYa, p090cr.FsJiNjAN
        public void write(p090cr.N1vNRFSd source, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            if (this.zYD7SXW6) {
                throw new IllegalStateException("closed");
            }
            long j11 = this.njNibPNp;
            if (j11 == -1 || this.gmzPK + j10 <= j11) {
                try {
                    super.write(source, j10);
                    this.gmzPK += j10;
                    return;
                } catch (IOException e10) {
                    throw eszJ2B0a(e10);
                }
            }
            throw new ProtocolException("expected " + this.njNibPNp + " bytes but received " + (this.gmzPK + j10));
        }
    }

    public GU39Hcg(SFMiYa call, EventListener eventListener, HicDZW finder, Mq.LNd998w codec) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        Intrinsics.checkNotNullParameter(finder, "finder");
        Intrinsics.checkNotNullParameter(codec, "codec");
        this.eszJ2B0a = call;
        this.aXYSYCVY = eventListener;
        this.eLbhX59K = finder;
        this.zDWsfFRp = codec;
    }

    public static /* synthetic */ IOException eLbhX59K(GU39Hcg gU39Hcg, long j10, boolean z10, boolean z11, IOException iOException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = -1;
        }
        return gU39Hcg.aXYSYCVY(j10, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, iOException);
    }

    public final IOException aXYSYCVY(long j10, boolean z10, boolean z11, IOException iOException) {
        if (iOException != null) {
            sMxPLer(iOException);
        }
        if (z11) {
            if (iOException != null) {
                this.aXYSYCVY.requestFailed(this.eszJ2B0a, iOException);
            } else {
                this.aXYSYCVY.requestBodyEnd(this.eszJ2B0a, j10);
            }
        }
        if (z10) {
            if (iOException != null) {
                this.aXYSYCVY.responseFailed(this.eszJ2B0a, iOException);
            } else {
                this.aXYSYCVY.responseBodyEnd(this.eszJ2B0a, j10);
            }
        }
        return this.eszJ2B0a.n84TFkA9(this, z11, z10, iOException);
    }

    public final void bsO5Vo() {
        this.aXYSYCVY.responseHeadersStart(this.eszJ2B0a);
    }

    public final Headers c1pvtY() {
        return this.zDWsfFRp.zPJpxWz();
    }

    public final void dUI84() throws IOException {
        try {
            this.zDWsfFRp.zDWsfFRp();
        } catch (IOException e10) {
            this.aXYSYCVY.requestFailed(this.eszJ2B0a, e10);
            sMxPLer(e10);
            throw e10;
        }
    }

    public final void eImdmIyv() {
        eLbhX59K(this, 0L, true, true, null, 1, null);
    }

    public final FsJiNjAN ivfTYNl(Request request, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        this.ivfTYNl = z10;
        RequestBody requestBodyBody = request.body();
        Intrinsics.checkNotNull(requestBodyBody);
        long jContentLength = requestBodyBody.contentLength();
        this.aXYSYCVY.requestBodyStart(this.eszJ2B0a);
        return new MY3jR(this, this.zDWsfFRp.aXYSYCVY(request, jContentLength), jContentLength);
    }

    public final void jAM6dcNA() {
        SFMiYa.bsO5Vo(this.eszJ2B0a, this, true, false, null, 4, null);
    }

    public final void mK94T(Request request) throws IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            this.aXYSYCVY.requestHeadersStart(this.eszJ2B0a);
            this.zDWsfFRp.osx7Pl0E(request);
            this.aXYSYCVY.requestHeadersEnd(this.eszJ2B0a, request);
        } catch (IOException e10) {
            this.aXYSYCVY.requestFailed(this.eszJ2B0a, e10);
            sMxPLer(e10);
            throw e10;
        }
    }

    public final Xq.GU39Hcg.LNd998w mTWLV() {
        this.eszJ2B0a.eTQUrp();
        Mq.LNd998w.MY3jR mY3jRRjljd6i = this.zDWsfFRp.rjljd6i();
        Intrinsics.checkNotNull(mY3jRRjljd6i, "null cannot be cast to non-null type okhttp3.internal.connection.RealConnection");
        return ((U080F) mY3jRRjljd6i).jAM6dcNA(this);
    }

    public final void n84TFkA9(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.aXYSYCVY.responseHeadersEnd(this.eszJ2B0a, response);
    }

    public final void oZ7qYn() throws IOException {
        try {
            this.zDWsfFRp.eLbhX59K();
        } catch (IOException e10) {
            this.aXYSYCVY.requestFailed(this.eszJ2B0a, e10);
            sMxPLer(e10);
            throw e10;
        }
    }

    public final void osx7Pl0E() {
        this.zDWsfFRp.cancel();
        this.eszJ2B0a.n84TFkA9(this, true, true, null);
    }

    public final Response.Builder oyaOvpOs(boolean z10) throws IOException {
        try {
            Response.Builder builderOZ7qYn = this.zDWsfFRp.oZ7qYn(z10);
            if (builderOZ7qYn == null) {
                return builderOZ7qYn;
            }
            builderOZ7qYn.initExchange$okhttp(this);
            return builderOZ7qYn;
        } catch (IOException e10) {
            this.aXYSYCVY.responseFailed(this.eszJ2B0a, e10);
            sMxPLer(e10);
            throw e10;
        }
    }

    public final HicDZW q1ORKN() {
        return this.eLbhX59K;
    }

    public final EventListener qLLw0g() {
        return this.aXYSYCVY;
    }

    public final void rJCQt16() {
        this.zDWsfFRp.rjljd6i().zDWsfFRp();
    }

    public final SFMiYa rjljd6i() {
        return this.eszJ2B0a;
    }

    public final ResponseBody rtsRj(Response response) throws IOException {
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            String strHeader$default = Response.header$default(response, "Content-Type", null, 2, null);
            long jIvfTYNl = this.zDWsfFRp.ivfTYNl(response);
            return new Mq.HicDZW(strHeader$default, jIvfTYNl, ZKBAd.eLbhX59K(new AAnYcst(this, this.zDWsfFRp.eszJ2B0a(response), jIvfTYNl)));
        } catch (IOException e10) {
            this.aXYSYCVY.responseFailed(this.eszJ2B0a, e10);
            sMxPLer(e10);
            throw e10;
        }
    }

    public final void sMxPLer(IOException iOException) {
        this.osx7Pl0E = true;
        this.zDWsfFRp.rjljd6i().eLbhX59K(this.eszJ2B0a, iOException);
    }

    public final boolean uTIfLNK0() {
        return this.osx7Pl0E;
    }

    public final boolean uYRSwDm() {
        return !Intrinsics.areEqual(this.eLbhX59K.aXYSYCVY().zDWsfFRp().url().host(), this.zDWsfFRp.rjljd6i().osx7Pl0E().address().url().host());
    }

    public final boolean yxejkub() {
        return this.ivfTYNl;
    }

    public final void zDWsfFRp() {
        this.zDWsfFRp.cancel();
    }

    public final U080F zPJpxWz() {
        Mq.LNd998w.MY3jR mY3jRRjljd6i = this.zDWsfFRp.rjljd6i();
        U080F u080f = mY3jRRjljd6i instanceof U080F ? (U080F) mY3jRRjljd6i : null;
        if (u080f != null) {
            return u080f;
        }
        throw new IllegalStateException("no connection for CONNECT tunnels");
    }
}
