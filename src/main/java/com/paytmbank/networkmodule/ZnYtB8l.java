package com.paytmbank.networkmodule;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import okhttp3.Connection;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class ZnYtB8l implements Interceptor {
    public final AL02fFI aXYSYCVY;
    public volatile Set eLbhX59K;
    public final String eszJ2B0a;
    public volatile ZTkvew3 zDWsfFRp;

    public ZnYtB8l(String str, AL02fFI logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.eszJ2B0a = str;
        this.aXYSYCVY = logger;
        this.eLbhX59K = SetsKt.emptySet();
        this.zDWsfFRp = ZTkvew3.NONE;
    }

    public static void aXYSYCVY(String str, String str2, String str3) {
        String str4 = str + "-BEGIN-->" + str3 + "<--" + str + "-END";
        int length = str4.length() / 2900;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            int i11 = i10 * 2900;
            int i12 = i10 + 1;
            int length2 = i12 * 2900;
            if (length2 > str4.length()) {
                length2 = str4.length();
            }
            Intrinsics.checkNotNullExpressionValue(str4.substring(i11, length2), "substring(...)");
            if (i10 == length) {
                return;
            } else {
                i10 = i12;
            }
        }
    }

    public final void eLbhX59K(Headers headers, int i10, String str) {
        String strValue = this.eLbhX59K.contains(headers.name(i10)) ? "██" : headers.value(i10);
        eszJ2B0a(str, headers.name(i10) + ": " + strValue);
    }

    public final void eszJ2B0a(String str, String str2) {
        this.aXYSYCVY.a("ID: " + str + ", " + str2);
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws Exception {
        Request request;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String string;
        p090cr.N1vNRFSd n1vNRFSdZDWsfFRp;
        Long l10;
        Long l11;
        Charset UTF_8;
        String str9;
        Long lValueOf;
        Charset UTF_9;
        Intrinsics.checkNotNullParameter(chain, "chain");
        ZTkvew3 zTkvew3 = this.zDWsfFRp;
        Request request2 = chain.request();
        if (zTkvew3 == ZTkvew3.NONE) {
            return chain.proceed(request2);
        }
        String str10 = this.eszJ2B0a;
        if (str10 != null && str10.length() > 0 && !Intrinsics.areEqual(this.eszJ2B0a, ku.XbU7b.ANY_MARKER) && !StringsKt.startsWith$default(request2.url().getUrl(), this.eszJ2B0a, false, 2, (Object) null)) {
            return chain.proceed(request2);
        }
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        String strReplace$default = StringsKt.replace$default(string2, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "", false, 4, (Object) null);
        boolean z10 = zTkvew3 == ZTkvew3.BODY;
        boolean z11 = z10 || zTkvew3 == ZTkvew3.f1906b;
        RequestBody requestBodyBody = request2.body();
        Connection connection = chain.connection();
        String str11 = "--> " + request2.method() + " " + request2.url() + (connection != null ? " " + connection.protocol() : "");
        String str12 = "-byte body)";
        if (!z11 && requestBodyBody != null) {
            str11 = str11 + " (" + requestBodyBody.contentLength() + "-byte body)";
        }
        eszJ2B0a(strReplace$default, str11);
        String str13 = "-byte body omitted)";
        String str14 = "-gzipped-byte body)";
        boolean z12 = z11;
        boolean z13 = z10;
        if (z12) {
            Headers headers = request2.headers();
            request = request2;
            if (requestBodyBody != null) {
                MediaType contentType = requestBodyBody.getContentType();
                str9 = "-byte body omitted)";
                if (contentType != null && headers.get("Content-Type") == null) {
                    this.aXYSYCVY.a("Content-Type: " + contentType);
                }
                if (requestBodyBody.contentLength() != -1 && headers.get("Content-Length") == null) {
                    this.aXYSYCVY.a("Content-Length: " + requestBodyBody.contentLength());
                }
            } else {
                str9 = "-byte body omitted)";
                str14 = "-gzipped-byte body)";
                str12 = "-byte body)";
            }
            int size = headers.size();
            for (int i10 = 0; i10 < size; i10++) {
                eLbhX59K(headers, i10, strReplace$default);
            }
            if (!z13 || requestBodyBody == null) {
                String str15 = str12;
                str4 = "Content-Encoding";
                str5 = str15;
                str3 = "identity";
                str13 = str9;
                str = str14;
                str2 = r8;
                eszJ2B0a(strReplace$default, "--> END " + request.method());
            } else {
                String str16 = request.headers().get("Content-Encoding");
                if (str16 != null && !StringsKt.equals(str16, "identity", true) && !StringsKt.equals(str16, "gzip", true) && !StringsKt.equals(str16, "br", true)) {
                    eszJ2B0a(strReplace$default, "--> END " + request.method() + " (encoded body omitted)");
                } else if (requestBodyBody.isDuplex()) {
                    eszJ2B0a(strReplace$default, "--> END " + request.method() + " (duplex request body omitted)");
                } else if (requestBodyBody.isOneShot()) {
                    eszJ2B0a(strReplace$default, "--> END " + request.method() + " (one-shot body omitted)");
                } else {
                    p090cr.N1vNRFSd n1vNRFSd = new p090cr.N1vNRFSd();
                    requestBodyBody.writeTo(n1vNRFSd);
                    if (StringsKt.equals("gzip", headers.get("Content-Encoding"), true)) {
                        lValueOf = Long.valueOf(n1vNRFSd.size());
                        p090cr.NUIvmoc nUIvmoc = new p090cr.NUIvmoc(n1vNRFSd.clone());
                        try {
                            n1vNRFSd = new p090cr.N1vNRFSd();
                            n1vNRFSd.ywA25jds(nUIvmoc);
                            CloseableKt.closeFinally(nUIvmoc, null);
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(nUIvmoc, th2);
                                throw th3;
                            }
                        }
                    } else {
                        lValueOf = null;
                    }
                    str3 = "identity";
                    MediaType contentType2 = requestBodyBody.getContentType();
                    if (contentType2 == null || (UTF_9 = contentType2.charset(StandardCharsets.UTF_8)) == null) {
                        UTF_9 = StandardCharsets.UTF_8;
                        Intrinsics.checkNotNullExpressionValue(UTF_9, "UTF_8");
                    }
                    if (Gyx10a.eszJ2B0a(n1vNRFSd)) {
                        if (requestBodyBody.contentLength() != 0) {
                            this.aXYSYCVY.a("");
                            aXYSYCVY("REQUEST-BODY", strReplace$default, n1vNRFSd.clone().k85yoboL(UTF_9));
                        }
                        if (lValueOf != null) {
                            String strMethod = request.method();
                            long size2 = n1vNRFSd.size();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("<-- END ");
                            sb2.append(strMethod);
                            sb2.append(" (");
                            sb2.append(size2);
                            str2 = r8;
                            sb2.append(str2);
                            sb2.append(lValueOf);
                            str = str14;
                            sb2.append(str);
                            eszJ2B0a(strReplace$default, sb2.toString());
                            String str17 = str12;
                            str4 = "Content-Encoding";
                            str5 = str17;
                        } else {
                            str = str14;
                            str2 = r8;
                            String strMethod2 = request.method();
                            long size3 = n1vNRFSd.size();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("<-- END ");
                            sb3.append(strMethod2);
                            sb3.append(" (");
                            sb3.append(size3);
                            str5 = str12;
                            sb3.append(str5);
                            eszJ2B0a(strReplace$default, sb3.toString());
                            str4 = "Content-Encoding";
                        }
                        str13 = str9;
                    } else {
                        str5 = str12;
                        str = str14;
                        str2 = r8;
                        this.aXYSYCVY.a("");
                        String strMethod3 = request.method();
                        long jContentLength = requestBodyBody.contentLength();
                        str4 = "Content-Encoding";
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("--> END ");
                        sb4.append(strMethod3);
                        sb4.append(" (binary ");
                        sb4.append(jContentLength);
                        str13 = str9;
                        sb4.append(str13);
                        eszJ2B0a(strReplace$default, sb4.toString());
                    }
                }
                String str18 = str12;
                str4 = "Content-Encoding";
                str5 = str18;
                str3 = "identity";
                str13 = str9;
                str = str14;
                str2 = "-byte, ";
            }
        } else {
            request = request2;
            str = "-gzipped-byte body)";
            str2 = "-byte, ";
            str3 = "identity";
            str4 = "Content-Encoding";
            str5 = "-byte body)";
        }
        long jNanoTime = System.nanoTime();
        try {
            Response responseProceed = chain.proceed(request);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            ResponseBody responseBodyBody = responseProceed.body();
            Long lValueOf2 = responseBodyBody != null ? Long.valueOf(responseBodyBody.get$contentLength()) : null;
            String str19 = (lValueOf2 == null || lValueOf2.longValue() == -1) ? "unknown-length" : lValueOf2 + "-byte";
            int iCode = responseProceed.code();
            if (responseProceed.message().length() == 0) {
                str7 = "";
                str6 = " ";
            } else {
                str6 = " ";
                str7 = str6 + responseProceed.message();
            }
            HttpUrl httpUrlUrl = responseProceed.request().url();
            String str20 = str13;
            if (z12) {
                str8 = "";
                string = str8;
            } else {
                StringBuilder sb5 = new StringBuilder();
                str8 = "";
                sb5.append(", ");
                sb5.append(str19);
                sb5.append(aOrlEQzSQza.jWVGAqtLbeoPHZa);
                string = sb5.toString();
            }
            eszJ2B0a(strReplace$default, "<-- " + iCode + str7 + str6 + httpUrlUrl + " (" + millis + "ms" + string + ")");
            if (z12) {
                Headers headers2 = responseProceed.headers();
                int size4 = headers2.size();
                for (int i11 = 0; i11 < size4; i11++) {
                    eLbhX59K(headers2, i11, strReplace$default);
                }
                if (z13 && Mq.XbU7b.aXYSYCVY(responseProceed)) {
                    String str21 = str4;
                    String str22 = responseProceed.headers().get(str21);
                    if (str22 != null && !StringsKt.equals(str22, str3, true) && !StringsKt.equals(str22, "gzip", true) && !StringsKt.equals(str22, "br", true)) {
                        eszJ2B0a(strReplace$default, "<-- END HTTP (encoded body omitted)");
                        return responseProceed;
                    }
                    p090cr.W7Cnq5 w7Cnq5 = responseBodyBody != null ? responseBodyBody.get$this_asResponseBody() : null;
                    if (w7Cnq5 != null) {
                        w7Cnq5.request(LongCompanionObject.MAX_VALUE);
                    }
                    if (w7Cnq5 == null || (n1vNRFSdZDWsfFRp = w7Cnq5.zDWsfFRp()) == null) {
                        eszJ2B0a(strReplace$default, "Response Body Source Buffer is null");
                        return responseProceed;
                    }
                    if (StringsKt.equals("gzip", headers2.get(str21), true)) {
                        Long lValueOf3 = Long.valueOf(n1vNRFSdZDWsfFRp.size());
                        p090cr.NUIvmoc nUIvmoc2 = new p090cr.NUIvmoc(n1vNRFSdZDWsfFRp.clone());
                        try {
                            n1vNRFSdZDWsfFRp = new p090cr.N1vNRFSd();
                            n1vNRFSdZDWsfFRp.ywA25jds(nUIvmoc2);
                            CloseableKt.closeFinally(nUIvmoc2, null);
                            l11 = lValueOf3;
                            l10 = null;
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                CloseableKt.closeFinally(nUIvmoc2, th4);
                                throw th5;
                            }
                        }
                    } else if (StringsKt.equals("br", headers2.get(str21), true)) {
                        Long lValueOf4 = Long.valueOf(n1vNRFSdZDWsfFRp.size());
                        p090cr.Kuh1mAB7 kuh1mAB7ZPJpxWz = p090cr.ZKBAd.zPJpxWz(new Bt.AAnYcst(n1vNRFSdZDWsfFRp.clone().cSLNcU()));
                        try {
                            n1vNRFSdZDWsfFRp = new p090cr.N1vNRFSd();
                            n1vNRFSdZDWsfFRp.ywA25jds(kuh1mAB7ZPJpxWz);
                            CloseableKt.closeFinally(kuh1mAB7ZPJpxWz, null);
                            l11 = null;
                            l10 = lValueOf4;
                        } catch (Throwable th6) {
                            try {
                                throw th6;
                            } catch (Throwable th7) {
                                CloseableKt.closeFinally(kuh1mAB7ZPJpxWz, th6);
                                throw th7;
                            }
                        }
                    } else {
                        l10 = null;
                        l11 = null;
                    }
                    MediaType mediaType = responseBodyBody.get$contentType();
                    if (mediaType == null || (UTF_8 = mediaType.charset(StandardCharsets.UTF_8)) == null) {
                        UTF_8 = StandardCharsets.UTF_8;
                        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                    }
                    if (!Gyx10a.eszJ2B0a(n1vNRFSdZDWsfFRp)) {
                        this.aXYSYCVY.a(str8);
                        eszJ2B0a(strReplace$default, "<-- END HTTP (binary " + n1vNRFSdZDWsfFRp.size() + str20);
                        return responseProceed;
                    }
                    String str23 = str8;
                    if (lValueOf2 == 0 || lValueOf2.longValue() != 0) {
                        this.aXYSYCVY.a(str23);
                        aXYSYCVY("RESPONSE-BODY", strReplace$default, n1vNRFSdZDWsfFRp.clone().k85yoboL(UTF_8).toString());
                    }
                    if (l11 != null) {
                        eszJ2B0a(strReplace$default, "<-- END HTTP (" + n1vNRFSdZDWsfFRp.size() + str2 + l11 + str);
                        return responseProceed;
                    }
                    String str24 = str2;
                    if (l10 == null) {
                        eszJ2B0a(strReplace$default, "<-- END HTTP (" + n1vNRFSdZDWsfFRp.size() + str5);
                        return responseProceed;
                    }
                    eszJ2B0a(strReplace$default, "<-- END HTTP (" + n1vNRFSdZDWsfFRp.size() + str24 + l10 + "-brotliCompressed-byte body)");
                    return responseProceed;
                }
                eszJ2B0a(strReplace$default, "<-- END HTTP");
            }
            return responseProceed;
        } catch (Exception e10) {
            eszJ2B0a(strReplace$default, "<-- HTTP FAILED: " + e10);
            throw e10;
        }
    }
}
