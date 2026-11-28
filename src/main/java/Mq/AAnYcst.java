package Mq;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.ExceptionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import p090cr.ZKBAd;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst implements Interceptor {
    public final boolean eszJ2B0a;

    public AAnYcst(boolean z10) {
        this.eszJ2B0a = z10;
    }

    public final boolean eszJ2B0a(int i10, Lq.GU39Hcg gU39Hcg) {
        if (i10 == 100) {
            return true;
        }
        return 102 <= i10 && i10 < 200;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, okhttp3.Response$Builder] */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v4, types: [okhttp3.Response$Builder] */
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        boolean z10;
        ?? r10;
        ?? OyaOvpOs;
        Response.Builder builder;
        Intrinsics.checkNotNullParameter(chain, "chain");
        GU39Hcg gU39Hcg = (GU39Hcg) chain;
        Lq.GU39Hcg gU39HcgIvfTYNl = gU39Hcg.ivfTYNl();
        Intrinsics.checkNotNull(gU39HcgIvfTYNl);
        Request requestDUI84 = gU39Hcg.dUI84();
        RequestBody requestBodyBody = requestDUI84.body();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            gU39HcgIvfTYNl.mK94T(requestDUI84);
            ?? AXYSYCVY = W7Cnq5.aXYSYCVY(requestDUI84.method());
            try {
                if (AXYSYCVY == 0 || requestBodyBody == null) {
                    gU39HcgIvfTYNl.jAM6dcNA();
                    z10 = true;
                    AXYSYCVY = 0;
                } else {
                    if (StringsKt.equals("100-continue", requestDUI84.header("Expect"), true)) {
                        gU39HcgIvfTYNl.oZ7qYn();
                        Response.Builder builderOyaOvpOs = gU39HcgIvfTYNl.oyaOvpOs(true);
                        try {
                            gU39HcgIvfTYNl.bsO5Vo();
                            z10 = false;
                            builder = builderOyaOvpOs;
                        } catch (IOException e10) {
                            e = e10;
                            z10 = true;
                            r10 = builderOyaOvpOs;
                            if (e instanceof Oq.MY3jR) {
                                throw e;
                            }
                            OyaOvpOs = r10;
                            if (!gU39HcgIvfTYNl.uTIfLNK0()) {
                                throw e;
                            }
                        }
                    } else {
                        z10 = true;
                        builder = null;
                    }
                    if (builder != null) {
                        gU39HcgIvfTYNl.jAM6dcNA();
                        AXYSYCVY = builder;
                        if (!gU39HcgIvfTYNl.zPJpxWz().mTWLV()) {
                            gU39HcgIvfTYNl.rJCQt16();
                            AXYSYCVY = builder;
                        }
                    } else if (requestBodyBody.isDuplex()) {
                        gU39HcgIvfTYNl.oZ7qYn();
                        requestBodyBody.writeTo(ZKBAd.aXYSYCVY(gU39HcgIvfTYNl.ivfTYNl(requestDUI84, true)));
                        AXYSYCVY = builder;
                    } else {
                        p090cr.XbU7b xbU7bAXYSYCVY = ZKBAd.aXYSYCVY(gU39HcgIvfTYNl.ivfTYNl(requestDUI84, false));
                        requestBodyBody.writeTo(xbU7bAXYSYCVY);
                        xbU7bAXYSYCVY.close();
                        AXYSYCVY = builder;
                    }
                }
                if (requestBodyBody == null || !requestBodyBody.isDuplex()) {
                    gU39HcgIvfTYNl.dUI84();
                }
                e = null;
                OyaOvpOs = AXYSYCVY;
            } catch (IOException e11) {
                e = e11;
                r10 = AXYSYCVY;
            }
        } catch (IOException e12) {
            e = e12;
            z10 = true;
            r10 = 0;
        }
        if (OyaOvpOs == 0) {
            try {
                OyaOvpOs = gU39HcgIvfTYNl.oyaOvpOs(false);
                Intrinsics.checkNotNull(OyaOvpOs);
                if (z10) {
                    gU39HcgIvfTYNl.bsO5Vo();
                    z10 = false;
                }
            } catch (IOException e13) {
                if (e == null) {
                    throw e13;
                }
                ExceptionsKt.addSuppressed(e, e13);
                throw e;
            }
        }
        Response responseBuild = OyaOvpOs.request(requestDUI84).handshake(gU39HcgIvfTYNl.zPJpxWz().handshake()).sentRequestAtMillis(jCurrentTimeMillis).receivedResponseAtMillis(System.currentTimeMillis()).build();
        int iCode = responseBuild.code();
        while (eszJ2B0a(iCode, gU39HcgIvfTYNl)) {
            Response.Builder builderOyaOvpOs2 = gU39HcgIvfTYNl.oyaOvpOs(false);
            Intrinsics.checkNotNull(builderOyaOvpOs2);
            if (z10) {
                gU39HcgIvfTYNl.bsO5Vo();
            }
            responseBuild = builderOyaOvpOs2.request(requestDUI84).handshake(gU39HcgIvfTYNl.zPJpxWz().handshake()).sentRequestAtMillis(jCurrentTimeMillis).receivedResponseAtMillis(System.currentTimeMillis()).build();
            iCode = responseBuild.code();
        }
        gU39HcgIvfTYNl.n84TFkA9(responseBuild);
        Response responseEszJ2B0a = (this.eszJ2B0a && iCode == 101) ? Hq.RFQ3AA8.eszJ2B0a(responseBuild) : responseBuild.newBuilder().body(gU39HcgIvfTYNl.rtsRj(responseBuild)).build();
        if (StringsKt.equals(SFMiYa.CLOSE_ACTION, responseEszJ2B0a.request().header("Connection"), true) || StringsKt.equals(SFMiYa.CLOSE_ACTION, Response.header$default(responseEszJ2B0a, "Connection", null, 2, null), true)) {
            gU39HcgIvfTYNl.rJCQt16();
        }
        if ((iCode != 204 && iCode != 205) || responseEszJ2B0a.body().get$contentLength() <= 0) {
            return responseEszJ2B0a;
        }
        throw new ProtocolException("HTTP " + iCode + " had non-zero Content-Length: " + responseEszJ2B0a.body().get$contentLength());
    }
}
