package retrofit2;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.util.Objects;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p090cr.Kuh1mAB7;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class Jg4Z0Io9 implements LNd998w {
    public boolean dNE3s;
    public volatile boolean fdmP9GD;
    public final Object[] gmzPK;
    public final GMtmhHQ njNibPNp;
    public Throwable pz7TsV;
    public final Object vo5p9AUA;
    public Call vskcqLTQ;
    public final GU39Hcg xINpNt2d;
    public final Call.Factory zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ResponseBody {
        public IOException gmzPK;
        public final ResponseBody njNibPNp;
        public final p090cr.W7Cnq5 vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends p090cr.U080F {
            public MY3jR(Kuh1mAB7 kuh1mAB7) {
                super(kuh1mAB7);
            }

            @Override // p090cr.U080F, p090cr.Kuh1mAB7
            public long read(p090cr.N1vNRFSd n1vNRFSd, long j10) throws IOException {
                try {
                    return super.read(n1vNRFSd, j10);
                } catch (IOException e10) {
                    AAnYcst.this.gmzPK = e10;
                    throw e10;
                }
            }
        }

        public AAnYcst(ResponseBody responseBody) {
            this.njNibPNp = responseBody;
            this.vo5p9AUA = p090cr.ZKBAd.eLbhX59K(new MY3jR(responseBody.get$this_asResponseBody()));
        }

        @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable, p090cr.Kuh1mAB7
        public void close() {
            this.njNibPNp.close();
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: contentLength */
        public long get$contentLength() {
            return this.njNibPNp.get$contentLength();
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: contentType */
        public MediaType get$contentType() {
            return this.njNibPNp.get$contentType();
        }

        public void eszJ2B0a() throws IOException {
            IOException iOException = this.gmzPK;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: source */
        public p090cr.W7Cnq5 get$this_asResponseBody() {
            return this.vo5p9AUA;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Callback {
        public final /* synthetic */ XbU7b njNibPNp;

        public MY3jR(XbU7b xbU7b) {
            this.njNibPNp = xbU7b;
        }

        public final void eszJ2B0a(Throwable th2) {
            try {
                this.njNibPNp.aXYSYCVY(Jg4Z0Io9.this, th2);
            } catch (Throwable th3) {
                I1KGSb0S.oyaOvpOs(th3);
                th3.printStackTrace();
            }
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            eszJ2B0a(iOException);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            try {
                try {
                    this.njNibPNp.eLbhX59K(Jg4Z0Io9.this, Jg4Z0Io9.this.zDWsfFRp(response));
                } catch (Throwable th2) {
                    I1KGSb0S.oyaOvpOs(th2);
                    th2.printStackTrace();
                }
            } catch (Throwable th3) {
                I1KGSb0S.oyaOvpOs(th3);
                eszJ2B0a(th3);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ResponseBody {
        public final MediaType njNibPNp;
        public final long vo5p9AUA;

        public RFQ3AA8(MediaType mediaType, long j10) {
            this.njNibPNp = mediaType;
            this.vo5p9AUA = j10;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: contentLength */
        public long get$contentLength() {
            return this.vo5p9AUA;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: contentType */
        public MediaType get$contentType() {
            return this.njNibPNp;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: source */
        public p090cr.W7Cnq5 get$this_asResponseBody() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    public Jg4Z0Io9(GMtmhHQ gMtmhHQ, Object obj, Object[] objArr, Call.Factory factory, GU39Hcg gU39Hcg) {
        this.njNibPNp = gMtmhHQ;
        this.vo5p9AUA = obj;
        this.gmzPK = objArr;
        this.zYD7SXW6 = factory;
        this.xINpNt2d = gU39Hcg;
    }

    public final Call aXYSYCVY() {
        Call callNewCall = this.zYD7SXW6.newCall(this.njNibPNp.eszJ2B0a(this.vo5p9AUA, this.gmzPK));
        if (callNewCall != null) {
            return callNewCall;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    @Override // retrofit2.LNd998w
    public void cancel() {
        Call call;
        this.fdmP9GD = true;
        synchronized (this) {
            call = this.vskcqLTQ;
        }
        if (call != null) {
            call.cancel();
        }
    }

    public final Call eLbhX59K() throws IOException {
        Call call = this.vskcqLTQ;
        if (call != null) {
            return call;
        }
        Throwable th2 = this.pz7TsV;
        if (th2 != null) {
            if (th2 instanceof IOException) {
                throw ((IOException) th2);
            }
            if (th2 instanceof RuntimeException) {
                throw ((RuntimeException) th2);
            }
            throw ((Error) th2);
        }
        try {
            Call callAXYSYCVY = aXYSYCVY();
            this.vskcqLTQ = callAXYSYCVY;
            return callAXYSYCVY;
        } catch (IOException | Error | RuntimeException e10) {
            I1KGSb0S.oyaOvpOs(e10);
            this.pz7TsV = e10;
            throw e10;
        }
    }

    @Override // retrofit2.LNd998w
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public Jg4Z0Io9 clone() {
        return new Jg4Z0Io9(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d);
    }

    @Override // retrofit2.LNd998w
    public ZKBAd execute() {
        Call callELbhX59K;
        synchronized (this) {
            if (this.dNE3s) {
                throw new IllegalStateException("Already executed.");
            }
            this.dNE3s = true;
            callELbhX59K = eLbhX59K();
        }
        if (this.fdmP9GD) {
            callELbhX59K.cancel();
        }
        return zDWsfFRp(FirebasePerfOkHttpClient.execute(callELbhX59K));
    }

    @Override // retrofit2.LNd998w
    public boolean isCanceled() {
        boolean z10 = true;
        if (this.fdmP9GD) {
            return true;
        }
        synchronized (this) {
            try {
                Call call = this.vskcqLTQ;
                if (call == null || !call.isCanceled()) {
                    z10 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // retrofit2.LNd998w
    public synchronized Request request() {
        try {
        } catch (IOException e10) {
            throw new RuntimeException("Unable to create request.", e10);
        }
        return eLbhX59K().request();
    }

    public ZKBAd zDWsfFRp(Response response) throws IOException {
        ResponseBody responseBodyBody = response.body();
        Response responseBuild = response.newBuilder().body(new RFQ3AA8(responseBodyBody.get$contentType(), responseBodyBody.get$contentLength())).build();
        int iCode = responseBuild.code();
        if (iCode < 200 || iCode >= 300) {
            try {
                return ZKBAd.eLbhX59K(I1KGSb0S.eszJ2B0a(responseBodyBody), responseBuild);
            } finally {
                responseBodyBody.close();
            }
        }
        if (iCode == 204 || iCode == 205) {
            responseBodyBody.close();
            return ZKBAd.osx7Pl0E(null, responseBuild);
        }
        AAnYcst aAnYcst = new AAnYcst(responseBodyBody);
        try {
            return ZKBAd.osx7Pl0E(this.xINpNt2d.eszJ2B0a(aAnYcst), responseBuild);
        } catch (RuntimeException e10) {
            aAnYcst.eszJ2B0a();
            throw e10;
        }
    }

    @Override // retrofit2.LNd998w
    public void zlPyDfl(XbU7b xbU7b) {
        Call call;
        Throwable th2;
        Objects.requireNonNull(xbU7b, "callback == null");
        synchronized (this) {
            try {
                if (this.dNE3s) {
                    throw new IllegalStateException("Already executed.");
                }
                this.dNE3s = true;
                call = this.vskcqLTQ;
                th2 = this.pz7TsV;
                if (call == null && th2 == null) {
                    try {
                        Call callAXYSYCVY = aXYSYCVY();
                        this.vskcqLTQ = callAXYSYCVY;
                        call = callAXYSYCVY;
                    } catch (Throwable th3) {
                        th2 = th3;
                        I1KGSb0S.oyaOvpOs(th2);
                        this.pz7TsV = th2;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (th2 != null) {
            xbU7b.aXYSYCVY(this, th2);
            return;
        }
        if (this.fdmP9GD) {
            call.cancel();
        }
        FirebasePerfOkHttpClient.enqueue(call, new MY3jR(xbU7b));
    }
}
