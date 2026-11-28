package Yq;

import Mq.XbU7b;
import java.nio.charset.Charset;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import okhttp3.Connection;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p090cr.N1vNRFSd;
import p090cr.NUIvmoc;
import p090cr.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class MY3jR implements Interceptor {
    public static final C0249MY3jR ivfTYNl = new C0249MY3jR(null);
    public volatile Set aXYSYCVY;
    public volatile Set eLbhX59K;
    public final RFQ3AA8 eszJ2B0a;
    public volatile AAnYcst zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        NONE,
        BASIC,
        HEADERS,
        BODY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: Yq.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0249MY3jR {
        public /* synthetic */ C0249MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0249MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        public static final C0250MY3jR eszJ2B0a = C0250MY3jR.eszJ2B0a;
        public static final RFQ3AA8 aXYSYCVY = new C0250MY3jR.C0251MY3jR();

        /* JADX INFO: renamed from: Yq.MY3jR$RFQ3AA8$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0250MY3jR {
            public static final /* synthetic */ C0250MY3jR eszJ2B0a = new C0250MY3jR();

            /* JADX INFO: renamed from: Yq.MY3jR$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0251MY3jR implements RFQ3AA8 {
                @Override // Yq.MY3jR.RFQ3AA8
                public void log(String message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    okhttp3.internal.platform.RFQ3AA8.uTIfLNK0(okhttp3.internal.platform.RFQ3AA8.eszJ2B0a.ivfTYNl(), message, 0, null, 6, null);
                }
            }
        }

        void log(String str);
    }

    public MY3jR(RFQ3AA8 logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.eszJ2B0a = logger;
        this.aXYSYCVY = SetsKt.emptySet();
        this.eLbhX59K = SetsKt.emptySet();
        this.zDWsfFRp = AAnYcst.NONE;
    }

    public final boolean aXYSYCVY(Response response) {
        MediaType mediaTypeContentType = response.body().get$contentType();
        return mediaTypeContentType != null && Intrinsics.areEqual(mediaTypeContentType.type(), "text") && Intrinsics.areEqual(mediaTypeContentType.subtype(), "event-stream");
    }

    public final MY3jR dUI84(AAnYcst level) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.zDWsfFRp = level;
        return this;
    }

    public final void eLbhX59K(AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<set-?>");
        this.zDWsfFRp = aAnYcst;
    }

    public final boolean eszJ2B0a(Headers headers) {
        String str = headers.get("Content-Encoding");
        return (str == null || StringsKt.equals(str, "identity", true) || StringsKt.equals(str, "gzip", true)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x010b A[LOOP:0: B:42:0x0109->B:43:0x010b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x0117  */
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws Exception {
        String string;
        Request request;
        long j10;
        Long l10;
        int size;
        int i10;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(chain, "chain");
        AAnYcst aAnYcst = this.zDWsfFRp;
        Request request2 = chain.request();
        if (aAnYcst == AAnYcst.NONE) {
            return chain.proceed(request2);
        }
        boolean z10 = aAnYcst == AAnYcst.BODY;
        boolean z11 = z10 || aAnYcst == AAnYcst.HEADERS;
        RequestBody requestBodyBody = request2.body();
        Connection connection = chain.connection();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("--> ");
        sb2.append(request2.method());
        sb2.append(' ');
        sb2.append(osx7Pl0E(request2.url()));
        if (connection != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(' ');
            sb3.append(connection.protocol());
            string = sb3.toString();
        } else {
            string = "";
        }
        sb2.append(string);
        String string2 = sb2.toString();
        if (!z11 && requestBodyBody != null) {
            string2 = string2 + " (" + requestBodyBody.contentLength() + "-byte body)";
        }
        this.eszJ2B0a.log(string2);
        if (z11) {
            j10 = -1;
            Headers headers = request2.headers();
            if (requestBodyBody != null) {
                MediaType contentType = requestBodyBody.getContentType();
                if (contentType != null && headers.get("Content-Type") == null) {
                    this.eszJ2B0a.log("Content-Type: " + contentType);
                }
                if (requestBodyBody.contentLength() != -1 && headers.get("Content-Length") == null) {
                    this.eszJ2B0a.log("Content-Length: " + requestBodyBody.contentLength());
                }
                size = headers.size();
                for (i10 = 0; i10 < size; i10++) {
                    zDWsfFRp(headers, i10);
                }
                if (z10 != 0 || requestBodyBody == null) {
                    request = request2;
                    this.eszJ2B0a.log("--> END " + request.method());
                } else {
                    if (eszJ2B0a(request2.headers())) {
                        this.eszJ2B0a.log("--> END " + request2.method() + " (encoded body omitted)");
                    } else if (requestBodyBody.isDuplex()) {
                        this.eszJ2B0a.log("--> END " + request2.method() + " (duplex request body omitted)");
                    } else if (requestBodyBody.isOneShot()) {
                        this.eszJ2B0a.log("--> END " + request2.method() + " (one-shot body omitted)");
                    } else {
                        N1vNRFSd n1vNRFSd = new N1vNRFSd();
                        requestBodyBody.writeTo(n1vNRFSd);
                        if (StringsKt.equals("gzip", headers.get("Content-Encoding"), true)) {
                            lValueOf = Long.valueOf(n1vNRFSd.size());
                            NUIvmoc nUIvmoc = new NUIvmoc(n1vNRFSd);
                            try {
                                n1vNRFSd = new N1vNRFSd();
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
                        Charset charsetEszJ2B0a = Hq.MY3jR.eszJ2B0a(requestBodyBody.getContentType());
                        this.eszJ2B0a.log("");
                        if (Zq.MY3jR.eszJ2B0a(n1vNRFSd)) {
                            request = request2;
                            if (lValueOf != null) {
                                this.eszJ2B0a.log("--> END " + request.method() + " (" + n1vNRFSd.size() + "-byte, " + lValueOf + "-gzipped-byte body)");
                            } else {
                                this.eszJ2B0a.log(n1vNRFSd.k85yoboL(charsetEszJ2B0a));
                                this.eszJ2B0a.log("--> END " + request.method() + " (" + requestBodyBody.contentLength() + "-byte body)");
                            }
                        } else {
                            RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append("--> END ");
                            sb4.append(request2.method());
                            sb4.append(" (binary ");
                            request = request2;
                            sb4.append(requestBodyBody.contentLength());
                            sb4.append("-byte body omitted)");
                            rfq3aa8.log(sb4.toString());
                        }
                    }
                    request = request2;
                }
            } else {
                z11 = z11;
            }
            size = headers.size();
            while (i10 < size) {
                zDWsfFRp(headers, i10);
            }
            if (z10 != 0) {
                request = request2;
                this.eszJ2B0a.log("--> END " + request.method());
            } else {
                request = request2;
                this.eszJ2B0a.log("--> END " + request.method());
            }
        } else {
            z11 = z11;
            request = request2;
            z10 = z10;
            j10 = -1;
        }
        long jNanoTime = System.nanoTime();
        try {
            Response responseProceed = chain.proceed(request);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            ResponseBody responseBodyBody = responseProceed.body();
            Intrinsics.checkNotNull(responseBodyBody);
            long jContentLength = responseBodyBody.get$contentLength();
            String str = jContentLength != j10 ? jContentLength + "-byte" : "unknown-length";
            RFQ3AA8 rfq3aa9 = this.eszJ2B0a;
            StringBuilder sb5 = new StringBuilder();
            sb5.append("<-- " + responseProceed.code());
            if (responseProceed.message().length() > 0) {
                sb5.append(' ' + responseProceed.message());
            }
            sb5.append(' ' + osx7Pl0E(responseProceed.request().url()) + " (" + millis + "ms");
            if (!z11) {
                sb5.append(", " + str + " body");
            }
            sb5.append(")");
            rfq3aa9.log(sb5.toString());
            if (z11) {
                Headers headers2 = responseProceed.headers();
                int size2 = headers2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    zDWsfFRp(headers2, i11);
                }
                if (z10 && XbU7b.aXYSYCVY(responseProceed)) {
                    if (eszJ2B0a(responseProceed.headers())) {
                        this.eszJ2B0a.log("<-- END HTTP (encoded body omitted)");
                        return responseProceed;
                    }
                    if (aXYSYCVY(responseProceed)) {
                        this.eszJ2B0a.log("<-- END HTTP (streaming)");
                        return responseProceed;
                    }
                    W7Cnq5 w7Cnq5Source = responseBodyBody.get$this_asResponseBody();
                    w7Cnq5Source.request(LongCompanionObject.MAX_VALUE);
                    long millis2 = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
                    N1vNRFSd n1vNRFSdZDWsfFRp = w7Cnq5Source.zDWsfFRp();
                    if (StringsKt.equals("gzip", headers2.get("Content-Encoding"), true)) {
                        Long lValueOf2 = Long.valueOf(n1vNRFSdZDWsfFRp.size());
                        NUIvmoc nUIvmoc2 = new NUIvmoc(n1vNRFSdZDWsfFRp.clone());
                        try {
                            n1vNRFSdZDWsfFRp = new N1vNRFSd();
                            n1vNRFSdZDWsfFRp.ywA25jds(nUIvmoc2);
                            CloseableKt.closeFinally(nUIvmoc2, null);
                            l10 = lValueOf2;
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                CloseableKt.closeFinally(nUIvmoc2, th4);
                                throw th5;
                            }
                        }
                    } else {
                        l10 = null;
                    }
                    Charset charsetEszJ2B0a2 = Hq.MY3jR.eszJ2B0a(responseBodyBody.get$contentType());
                    if (!Zq.MY3jR.eszJ2B0a(n1vNRFSdZDWsfFRp)) {
                        this.eszJ2B0a.log("");
                        this.eszJ2B0a.log("<-- END HTTP (" + millis2 + "ms, binary " + n1vNRFSdZDWsfFRp.size() + "-byte body omitted)");
                        return responseProceed;
                    }
                    if (jContentLength != 0) {
                        this.eszJ2B0a.log("");
                        this.eszJ2B0a.log(n1vNRFSdZDWsfFRp.clone().k85yoboL(charsetEszJ2B0a2));
                    }
                    RFQ3AA8 rfq3aa10 = this.eszJ2B0a;
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("<-- END HTTP (" + millis2 + "ms, " + n1vNRFSdZDWsfFRp.size() + "-byte");
                    if (l10 != null) {
                        sb6.append(", " + l10 + "-gzipped-byte");
                    }
                    sb6.append(" body)");
                    rfq3aa10.log(sb6.toString());
                    return responseProceed;
                }
                this.eszJ2B0a.log("<-- END HTTP");
            }
            return responseProceed;
        } catch (Exception e10) {
            this.eszJ2B0a.log("<-- HTTP FAILED: " + e10);
            throw e10;
        }
    }

    public final void ivfTYNl(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        TreeSet treeSet = new TreeSet(StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE));
        CollectionsKt.addAll(treeSet, this.aXYSYCVY);
        treeSet.add(name);
        this.aXYSYCVY = treeSet;
    }

    public final String osx7Pl0E(HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (this.eLbhX59K.isEmpty() || url.querySize() == 0) {
            return url.getUrl();
        }
        HttpUrl.Builder builderQuery = url.newBuilder().query(null);
        int iQuerySize = url.querySize();
        for (int i10 = 0; i10 < iQuerySize; i10++) {
            String strQueryParameterName = url.queryParameterName(i10);
            builderQuery.addEncodedQueryParameter(strQueryParameterName, this.eLbhX59K.contains(strQueryParameterName) ? "██" : url.queryParameterValue(i10));
        }
        return builderQuery.toString();
    }

    public final void zDWsfFRp(Headers headers, int i10) {
        String strValue = this.aXYSYCVY.contains(headers.name(i10)) ? "██" : headers.value(i10);
        this.eszJ2B0a.log(headers.name(i10) + ": " + strValue);
    }

    public /* synthetic */ MY3jR(RFQ3AA8 rfq3aa8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? RFQ3AA8.aXYSYCVY : rfq3aa8);
    }
}
