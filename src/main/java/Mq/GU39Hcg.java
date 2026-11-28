package Mq;

import Lq.SFMiYa;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class GU39Hcg implements Interceptor.Chain {
    public final List aXYSYCVY;
    public final int dUI84;
    public final int eLbhX59K;
    public final SFMiYa eszJ2B0a;
    public final Request ivfTYNl;
    public final int oZ7qYn;
    public final int osx7Pl0E;
    public int rjljd6i;
    public final Lq.GU39Hcg zDWsfFRp;

    public GU39Hcg(SFMiYa call, List interceptors, int i10, Lq.GU39Hcg gU39Hcg, Request request, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(request, "request");
        this.eszJ2B0a = call;
        this.aXYSYCVY = interceptors;
        this.eLbhX59K = i10;
        this.zDWsfFRp = gU39Hcg;
        this.ivfTYNl = request;
        this.osx7Pl0E = i11;
        this.dUI84 = i12;
        this.oZ7qYn = i13;
    }

    public static /* synthetic */ GU39Hcg aXYSYCVY(GU39Hcg gU39Hcg, int i10, Lq.GU39Hcg gU39Hcg2, Request request, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = gU39Hcg.eLbhX59K;
        }
        if ((i14 & 2) != 0) {
            gU39Hcg2 = gU39Hcg.zDWsfFRp;
        }
        if ((i14 & 4) != 0) {
            request = gU39Hcg.ivfTYNl;
        }
        if ((i14 & 8) != 0) {
            i11 = gU39Hcg.osx7Pl0E;
        }
        if ((i14 & 16) != 0) {
            i12 = gU39Hcg.dUI84;
        }
        if ((i14 & 32) != 0) {
            i13 = gU39Hcg.oZ7qYn;
        }
        int i15 = i12;
        int i16 = i13;
        return gU39Hcg.eszJ2B0a(i10, gU39Hcg2, request, i11, i15, i16);
    }

    @Override // okhttp3.Interceptor.Chain
    public Call call() {
        return this.eszJ2B0a;
    }

    @Override // okhttp3.Interceptor.Chain
    public int connectTimeoutMillis() {
        return this.osx7Pl0E;
    }

    @Override // okhttp3.Interceptor.Chain
    public Connection connection() {
        Lq.GU39Hcg gU39Hcg = this.zDWsfFRp;
        if (gU39Hcg != null) {
            return gU39Hcg.zPJpxWz();
        }
        return null;
    }

    public final Request dUI84() {
        return this.ivfTYNl;
    }

    public final SFMiYa eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final GU39Hcg eszJ2B0a(int i10, Lq.GU39Hcg gU39Hcg, Request request, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(request, "request");
        return new GU39Hcg(this.eszJ2B0a, this.aXYSYCVY, i10, gU39Hcg, request, i11, i12, i13);
    }

    public final Lq.GU39Hcg ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final int oZ7qYn() {
        return this.oZ7qYn;
    }

    public final int osx7Pl0E() {
        return this.dUI84;
    }

    @Override // okhttp3.Interceptor.Chain
    public Response proceed(Request request) throws IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.eLbhX59K >= this.aXYSYCVY.size()) {
            throw new IllegalStateException("Check failed.");
        }
        this.rjljd6i++;
        Lq.GU39Hcg gU39Hcg = this.zDWsfFRp;
        if (gU39Hcg != null) {
            if (!gU39Hcg.q1ORKN().aXYSYCVY().eLbhX59K(request.url())) {
                throw new IllegalStateException(("network interceptor " + this.aXYSYCVY.get(this.eLbhX59K - 1) + " must retain the same host and port").toString());
            }
            if (this.rjljd6i != 1) {
                throw new IllegalStateException(("network interceptor " + this.aXYSYCVY.get(this.eLbhX59K - 1) + " must call proceed() exactly once").toString());
            }
        }
        GU39Hcg gU39HcgAXYSYCVY = aXYSYCVY(this, this.eLbhX59K + 1, null, request, 0, 0, 0, 58, null);
        Interceptor interceptor = (Interceptor) this.aXYSYCVY.get(this.eLbhX59K);
        Response responseIntercept = interceptor.intercept(gU39HcgAXYSYCVY);
        if (responseIntercept == null) {
            throw new NullPointerException("interceptor " + interceptor + " returned null");
        }
        if (this.zDWsfFRp == null || this.eLbhX59K + 1 >= this.aXYSYCVY.size() || gU39HcgAXYSYCVY.rjljd6i == 1) {
            return responseIntercept;
        }
        throw new IllegalStateException(("network interceptor " + interceptor + " must call proceed() exactly once").toString());
    }

    @Override // okhttp3.Interceptor.Chain
    public int readTimeoutMillis() {
        return this.dUI84;
    }

    @Override // okhttp3.Interceptor.Chain
    public Request request() {
        return this.ivfTYNl;
    }

    @Override // okhttp3.Interceptor.Chain
    public Interceptor.Chain withConnectTimeout(int i10, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (this.zDWsfFRp == null) {
            return aXYSYCVY(this, 0, null, null, Hq.Lx1jI.dUI84("connectTimeout", i10, unit), 0, 0, 55, null);
        }
        throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor");
    }

    @Override // okhttp3.Interceptor.Chain
    public Interceptor.Chain withReadTimeout(int i10, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (this.zDWsfFRp == null) {
            return aXYSYCVY(this, 0, null, null, 0, Hq.Lx1jI.dUI84("readTimeout", i10, unit), 0, 47, null);
        }
        throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor");
    }

    @Override // okhttp3.Interceptor.Chain
    public Interceptor.Chain withWriteTimeout(int i10, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (this.zDWsfFRp == null) {
            return aXYSYCVY(this, 0, null, null, 0, 0, Hq.Lx1jI.dUI84("writeTimeout", i10, unit), 31, null);
        }
        throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor");
    }

    @Override // okhttp3.Interceptor.Chain
    public int writeTimeoutMillis() {
        return this.oZ7qYn;
    }

    public final int zDWsfFRp() {
        return this.osx7Pl0E;
    }
}
