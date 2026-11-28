package Mq;

import Lq.SFMiYa;
import Lq.U080F;
import com.paytm.network.HttpStatusCodes;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.Collection;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.Route;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Lx1jI implements Interceptor {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public final OkHttpClient eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public Lx1jI(OkHttpClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.eszJ2B0a = client;
    }

    public final Request aXYSYCVY(Response response, Lq.GU39Hcg gU39Hcg) throws ProtocolException {
        U080F u080fZPJpxWz;
        Route route = (gU39Hcg == null || (u080fZPJpxWz = gU39Hcg.zPJpxWz()) == null) ? null : u080fZPJpxWz.route();
        int iCode = response.code();
        String strMethod = response.request().method();
        if (iCode != 307 && iCode != 308) {
            if (iCode == 401) {
                return this.eszJ2B0a.authenticator().authenticate(route, response);
            }
            if (iCode == 421) {
                RequestBody requestBodyBody = response.request().body();
                if ((requestBodyBody != null && requestBodyBody.isOneShot()) || gU39Hcg == null || !gU39Hcg.uYRSwDm()) {
                    return null;
                }
                gU39Hcg.zPJpxWz().rtsRj();
                return response.request();
            }
            if (iCode == 503) {
                Response responsePriorResponse = response.priorResponse();
                if ((responsePriorResponse == null || responsePriorResponse.code() != 503) && osx7Pl0E(response, IntCompanionObject.MAX_VALUE) == 0) {
                    return response.request();
                }
                return null;
            }
            if (iCode == 407) {
                Intrinsics.checkNotNull(route);
                if (route.proxy().type() == Proxy.Type.HTTP) {
                    return this.eszJ2B0a.proxyAuthenticator().authenticate(route, response);
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            }
            if (iCode == 408) {
                if (!this.eszJ2B0a.retryOnConnectionFailure()) {
                    return null;
                }
                RequestBody requestBodyBody2 = response.request().body();
                if (requestBodyBody2 != null && requestBodyBody2.isOneShot()) {
                    return null;
                }
                Response responsePriorResponse2 = response.priorResponse();
                if ((responsePriorResponse2 == null || responsePriorResponse2.code() != 408) && osx7Pl0E(response, 0) <= 0) {
                    return response.request();
                }
                return null;
            }
            switch (iCode) {
                case 300:
                case 301:
                case 302:
                case HttpStatusCodes.STATUS_CODE_SEE_OTHER /* 303 */:
                    break;
                default:
                    return null;
            }
        }
        return eszJ2B0a(response, strMethod);
    }

    public final boolean eLbhX59K(IOException iOException, boolean z10) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            return (iOException instanceof SocketTimeoutException) && !z10;
        }
        return (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    public final Request eszJ2B0a(Response response, String str) {
        String strHeader$default;
        HttpUrl httpUrlResolve;
        if (!this.eszJ2B0a.followRedirects() || (strHeader$default = Response.header$default(response, "Location", null, 2, null)) == null || (httpUrlResolve = response.request().url().resolve(strHeader$default)) == null) {
            return null;
        }
        if (!Intrinsics.areEqual(httpUrlResolve.scheme(), response.request().url().scheme()) && !this.eszJ2B0a.followSslRedirects()) {
            return null;
        }
        Request.Builder builderNewBuilder = response.request().newBuilder();
        if (W7Cnq5.aXYSYCVY(str)) {
            int iCode = response.code();
            W7Cnq5 w7Cnq5 = W7Cnq5.eszJ2B0a;
            boolean z10 = w7Cnq5.zDWsfFRp(str) || iCode == 308 || iCode == 307;
            if (!w7Cnq5.eLbhX59K(str) || iCode == 308 || iCode == 307) {
                builderNewBuilder.method(str, z10 ? response.request().body() : null);
            } else {
                builderNewBuilder.method("GET", null);
            }
            if (!z10) {
                builderNewBuilder.removeHeader("Transfer-Encoding");
                builderNewBuilder.removeHeader("Content-Length");
                builderNewBuilder.removeHeader("Content-Type");
            }
        }
        if (!Hq.Lx1jI.osx7Pl0E(response.request().url(), httpUrlResolve)) {
            builderNewBuilder.removeHeader("Authorization");
        }
        return builderNewBuilder.url(httpUrlResolve).build();
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws Throwable {
        Intrinsics.checkNotNullParameter(chain, "chain");
        GU39Hcg gU39Hcg = (GU39Hcg) chain;
        Request requestDUI84 = gU39Hcg.dUI84();
        SFMiYa sFMiYaELbhX59K = gU39Hcg.eLbhX59K();
        List listEmptyList = CollectionsKt.emptyList();
        boolean z10 = false;
        int i10 = 0;
        Response responseBuild = null;
        while (true) {
            boolean z11 = true;
            while (true) {
                sFMiYaELbhX59K.osx7Pl0E(requestDUI84, z11, gU39Hcg);
                try {
                    if (sFMiYaELbhX59K.isCanceled()) {
                        throw new IOException("Canceled");
                    }
                    try {
                    } catch (IOException e10) {
                        boolean zZDWsfFRp = zDWsfFRp(e10, sFMiYaELbhX59K, requestDUI84);
                        sFMiYaELbhX59K.uTIfLNK0().retryDecision(sFMiYaELbhX59K, e10, zZDWsfFRp);
                        if (!zZDWsfFRp) {
                            throw Hq.GU39Hcg.z3luKc(e10, listEmptyList);
                        }
                        listEmptyList = CollectionsKt.plus((Collection<? extends IOException>) listEmptyList, e10);
                        sFMiYaELbhX59K.oZ7qYn(true);
                        z11 = false;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z10 = true;
                }
                sFMiYaELbhX59K.oZ7qYn(z10);
                throw th;
            }
            responseBuild = gU39Hcg.proceed(requestDUI84).newBuilder().request(requestDUI84).priorResponse(responseBuild != null ? Hq.RFQ3AA8.eszJ2B0a(responseBuild) : null).build();
            Lq.GU39Hcg gU39HcgMTWLV = sFMiYaELbhX59K.mTWLV();
            Request requestAXYSYCVY = aXYSYCVY(responseBuild, gU39HcgMTWLV);
            try {
                if (requestAXYSYCVY == null) {
                    if (gU39HcgMTWLV != null && gU39HcgMTWLV.yxejkub()) {
                        sFMiYaELbhX59K.eTQUrp();
                    }
                    sFMiYaELbhX59K.uTIfLNK0().followUpDecision(sFMiYaELbhX59K, responseBuild, null);
                    sFMiYaELbhX59K.oZ7qYn(false);
                    return responseBuild;
                }
                RequestBody requestBodyBody = requestAXYSYCVY.body();
                if (requestBodyBody != null && requestBodyBody.isOneShot()) {
                    sFMiYaELbhX59K.uTIfLNK0().followUpDecision(sFMiYaELbhX59K, responseBuild, null);
                    sFMiYaELbhX59K.oZ7qYn(false);
                    return responseBuild;
                }
                Hq.GU39Hcg.osx7Pl0E(responseBuild.body());
                i10++;
                if (i10 > 20) {
                    sFMiYaELbhX59K.uTIfLNK0().followUpDecision(sFMiYaELbhX59K, responseBuild, null);
                    throw new ProtocolException("Too many follow-up requests: " + i10);
                }
                sFMiYaELbhX59K.uTIfLNK0().followUpDecision(sFMiYaELbhX59K, responseBuild, requestAXYSYCVY);
                sFMiYaELbhX59K.oZ7qYn(true);
                requestDUI84 = requestAXYSYCVY;
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public final boolean ivfTYNl(IOException iOException, Request request) {
        RequestBody requestBodyBody = request.body();
        return (requestBodyBody != null && requestBodyBody.isOneShot()) || (iOException instanceof FileNotFoundException);
    }

    public final int osx7Pl0E(Response response, int i10) {
        String strHeader$default = Response.header$default(response, "Retry-After", null, 2, null);
        if (strHeader$default == null) {
            return i10;
        }
        if (!new Regex("\\d+").matches(strHeader$default)) {
            return IntCompanionObject.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strHeader$default);
        Intrinsics.checkNotNullExpressionValue(numValueOf, "valueOf(...)");
        return numValueOf.intValue();
    }

    public final boolean zDWsfFRp(IOException iOException, SFMiYa sFMiYa, Request request) {
        boolean z10 = iOException instanceof Oq.MY3jR;
        boolean z11 = !z10;
        if (this.eszJ2B0a.retryOnConnectionFailure()) {
            return (z10 || !ivfTYNl(iOException, request)) && eLbhX59K(iOException, z11) && sFMiYa.mK94T();
        }
        return false;
    }
}
