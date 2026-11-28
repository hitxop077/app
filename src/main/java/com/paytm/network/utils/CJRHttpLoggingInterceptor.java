package com.paytm.network.utils;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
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
import ku.XbU7b;
import okhttp3.Connection;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p090cr.Kuh1mAB7;
import p090cr.N1vNRFSd;
import p090cr.NUIvmoc;
import p090cr.W7Cnq5;
import p090cr.ZKBAd;
import p346l8.IjfY.LwAUqfUpxBRxY;
import p497q7.SFMiYa;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002&'B\u001d\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0003J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bJ\r\u0010\r\u001a\u00020\u000bH\u0007¢\u0006\u0002\b\u0014J\u0018\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003H\u0002J \u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0003H\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J \u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\u0003H\u0002J\u0010\u0010$\u001a\u00020%2\u0006\u0010 \u001a\u00020!H\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b@GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\f\u0010\u000f¨\u0006("}, d2 = {"Lcom/paytm/network/utils/CJRHttpLoggingInterceptor;", "Lokhttp3/Interceptor;", "filterHost", "", "logger", "Lcom/paytm/network/utils/CJRHttpLoggingInterceptor$Logger;", "<init>", "(Ljava/lang/String;Lcom/paytm/network/utils/CJRHttpLoggingInterceptor$Logger;)V", "headersToRedact", "", "value", "Lcom/paytm/network/utils/CJRHttpLoggingInterceptor$Level;", "level", "getLevel", "()Lcom/paytm/network/utils/CJRHttpLoggingInterceptor$Level;", "(Lcom/paytm/network/utils/CJRHttpLoggingInterceptor$Level;)V", "redactHeader", "", "name", "setLevel", "-deprecated_level", "printLog", "loggerRequestID", "message", "splitAndPrintLog", "prependTag", "longMessage", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "logHeader", "headers", "Lokhttp3/Headers;", "i", "", "bodyHasUnknownEncoding", "", "Level", "Logger", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CJRHttpLoggingInterceptor implements Interceptor {
    private final String filterHost;
    private volatile Set<String> headersToRedact;
    private volatile Level level;
    private final Logger logger;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/network/utils/CJRHttpLoggingInterceptor$Level;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "BASIC", "HEADERS", "BODY", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Level {
        NONE,
        BASIC,
        HEADERS,
        BODY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Level> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/paytm/network/utils/CJRHttpLoggingInterceptor$Logger;", "", "log", "", "message", "", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Logger {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;
        public static final Logger DEFAULT = new Companion.DefaultLogger();

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0007"}, d2 = {"Lcom/paytm/network/utils/CJRHttpLoggingInterceptor$Logger$Companion;", "", "<init>", "()V", SFMiYa.BRAND_STORE_SEARCH_ACTIVITY_KEY, "Lcom/paytm/network/utils/CJRHttpLoggingInterceptor$Logger;", "DefaultLogger", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            /* JADX INFO: compiled from: Obfuscated */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/paytm/network/utils/CJRHttpLoggingInterceptor$Logger$Companion$DefaultLogger;", "Lcom/paytm/network/utils/CJRHttpLoggingInterceptor$Logger;", "<init>", "()V", "log", "", "message", "", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class DefaultLogger implements Logger {
                @Override // com.paytm.network.utils.CJRHttpLoggingInterceptor.Logger
                public void log(String message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    okhttp3.internal.platform.RFQ3AA8.uTIfLNK0(okhttp3.internal.platform.RFQ3AA8.eszJ2B0a.ivfTYNl(), message, 0, null, 6, null);
                }
            }

            private Companion() {
            }
        }

        void log(String message);
    }

    public CJRHttpLoggingInterceptor(String str) {
        this(str, null, 2, 0 == true ? 1 : 0);
    }

    private final boolean bodyHasUnknownEncoding(Headers headers) {
        String str = headers.get("Content-Encoding");
        return (str == null || StringsKt.equals(str, "identity", true) || StringsKt.equals(str, "gzip", true) || StringsKt.equals(str, "br", true)) ? false : true;
    }

    private final void logHeader(Headers headers, int i10, String loggerRequestID) {
        String strValue = this.headersToRedact.contains(headers.name(i10)) ? "██" : headers.value(i10);
        printLog(loggerRequestID, headers.name(i10) + ": " + strValue);
    }

    private final void printLog(String loggerRequestID, String message) {
        this.logger.log("ID: " + loggerRequestID + ", " + message);
    }

    private final void splitAndPrintLog(String prependTag, String loggerRequestID, String longMessage) {
        String str = prependTag + "-BEGIN-->" + longMessage + "<--" + prependTag + "-END";
        int length = str.length() / 2900;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            int i11 = i10 * 2900;
            int i12 = i10 + 1;
            int length2 = i12 * 2900;
            if (length2 > str.length()) {
                length2 = str.length();
            }
            Intrinsics.checkNotNullExpressionValue(str.substring(i11, length2), "substring(...)");
            if (i10 == length) {
                return;
            } else {
                i10 = i12;
            }
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to var", replaceWith = @ReplaceWith(expression = "level", imports = {}))
    /* JADX INFO: renamed from: -deprecated_level, reason: not valid java name and from getter */
    public final Level getLevel() {
        return this.level;
    }

    public final Level getLevel() {
        return this.level;
    }

    public final void level(Level level) {
        Intrinsics.checkNotNullParameter(level, "<set-?>");
        this.level = level;
    }

    public final void redactHeader(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        TreeSet treeSet = new TreeSet(StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE));
        CollectionsKt.addAll(treeSet, this.headersToRedact);
        treeSet.add(name);
        this.headersToRedact = treeSet;
    }

    public final CJRHttpLoggingInterceptor setLevel(Level level) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.level = level;
        return this;
    }

    public CJRHttpLoggingInterceptor(String str, Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.filterHost = str;
        this.logger = logger;
        this.headersToRedact = SetsKt.emptySet();
        this.level = Level.NONE;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws Exception {
        String str;
        String str2;
        String str3;
        boolean z10;
        String str4;
        String str5;
        String str6;
        N1vNRFSd n1vNRFSdZDWsfFRp;
        Long l10;
        Long l11;
        Charset UTF_8;
        String str7;
        Long lValueOf;
        Charset UTF_9;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Level level = this.level;
        Request request = chain.request();
        if (level == Level.NONE) {
            return chain.proceed(request);
        }
        String str8 = this.filterHost;
        if (str8 != null && str8.length() > 0 && !Intrinsics.areEqual(this.filterHost, XbU7b.ANY_MARKER) && !StringsKt.startsWith$default(request.url().getUrl(), this.filterHost, false, 2, (Object) null)) {
            return chain.proceed(request);
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strReplace$default = StringsKt.replace$default(string, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "", false, 4, (Object) null);
        boolean z11 = level == Level.BODY;
        boolean z12 = z11 || level == Level.HEADERS;
        RequestBody requestBodyBody = request.body();
        Connection connection = chain.connection();
        String str9 = "--> " + request.method() + " " + request.url() + (connection != null ? " " + connection.protocol() : "");
        if (!z12 && requestBodyBody != null) {
            str9 = str9 + " (" + requestBodyBody.contentLength() + "-byte body)";
        }
        printLog(strReplace$default, str9);
        String str10 = "-byte body omitted)";
        boolean z13 = z12;
        if (z13) {
            z10 = z11;
            Headers headers = request.headers();
            if (requestBodyBody != null) {
                str3 = " ";
                MediaType contentType = requestBodyBody.getContentType();
                if (contentType != null && headers.get("Content-Type") == null) {
                    this.logger.log(qYkcJkCHDCbfS.FJZAT + contentType);
                }
                if (requestBodyBody.contentLength() == -1 || headers.get("Content-Length") != null) {
                    str7 = "-gzipped-byte body)";
                } else {
                    Logger logger = this.logger;
                    long jContentLength = requestBodyBody.contentLength();
                    StringBuilder sb2 = new StringBuilder();
                    str7 = "-gzipped-byte body)";
                    sb2.append("Content-Length: ");
                    sb2.append(jContentLength);
                    logger.log(sb2.toString());
                }
            } else {
                request = request;
                str10 = "-byte body omitted)";
                str7 = "-gzipped-byte body)";
                str3 = " ";
            }
            int size = headers.size();
            for (int i10 = 0; i10 < size; i10++) {
                logHeader(headers, i10, strReplace$default);
            }
            if (!z10 || requestBodyBody == null) {
                str4 = "gzip";
                str = str10;
                str2 = str7;
                printLog(strReplace$default, "--> END " + request.method());
            } else {
                if (bodyHasUnknownEncoding(request.headers())) {
                    printLog(strReplace$default, "--> END " + request.method() + " (encoded body omitted)");
                } else if (requestBodyBody.isDuplex()) {
                    printLog(strReplace$default, "--> END " + request.method() + " (duplex request body omitted)");
                } else if (requestBodyBody.isOneShot()) {
                    printLog(strReplace$default, "--> END " + request.method() + " (one-shot body omitted)");
                } else {
                    N1vNRFSd n1vNRFSd = new N1vNRFSd();
                    requestBodyBody.writeTo(n1vNRFSd);
                    if (StringsKt.equals("gzip", headers.get("Content-Encoding"), true)) {
                        lValueOf = Long.valueOf(n1vNRFSd.size());
                        NUIvmoc nUIvmoc = new NUIvmoc(n1vNRFSd.clone());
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
                    str4 = "gzip";
                    MediaType contentType2 = requestBodyBody.getContentType();
                    if (contentType2 == null || (UTF_9 = contentType2.charset(StandardCharsets.UTF_8)) == null) {
                        UTF_9 = StandardCharsets.UTF_8;
                        Intrinsics.checkNotNullExpressionValue(UTF_9, "UTF_8");
                    }
                    if (CJRExtensionsKt.isProbablyUtf8(n1vNRFSd)) {
                        if (requestBodyBody.contentLength() != 0) {
                            this.logger.log("");
                            splitAndPrintLog("REQUEST-BODY", strReplace$default, n1vNRFSd.clone().k85yoboL(UTF_9));
                        }
                        if (lValueOf != null) {
                            String strMethod = request.method();
                            long size2 = n1vNRFSd.size();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("<-- END ");
                            sb3.append(strMethod);
                            sb3.append(" (");
                            sb3.append(size2);
                            sb3.append("-byte, ");
                            sb3.append(lValueOf);
                            str2 = str7;
                            sb3.append(str2);
                            printLog(strReplace$default, sb3.toString());
                        } else {
                            str2 = str7;
                            printLog(strReplace$default, "<-- END " + request.method() + " (" + n1vNRFSd.size() + "-byte body)");
                        }
                        str = str10;
                    } else {
                        str4 = str4;
                        str2 = str7;
                        this.logger.log("");
                        String strMethod2 = request.method();
                        long jContentLength2 = requestBodyBody.contentLength();
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("--> END ");
                        sb4.append(strMethod2);
                        sb4.append(" (binary ");
                        sb4.append(jContentLength2);
                        str = str10;
                        sb4.append(str);
                        printLog(strReplace$default, sb4.toString());
                    }
                }
                str4 = "gzip";
                str = str10;
                str2 = str7;
            }
        } else {
            request = request;
            str = "-byte body omitted)";
            str2 = "-gzipped-byte body)";
            str3 = " ";
            z10 = z11;
            str4 = "gzip";
        }
        long jNanoTime = System.nanoTime();
        try {
            Response responseProceed = chain.proceed(request);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            ResponseBody responseBodyBody = responseProceed.body();
            Long lValueOf2 = responseBodyBody != null ? Long.valueOf(responseBodyBody.get$contentLength()) : null;
            String str11 = (lValueOf2 == null || lValueOf2.longValue() == -1) ? "unknown-length" : lValueOf2 + "-byte";
            int iCode = responseProceed.code();
            if (responseProceed.message().length() == 0) {
                str6 = "";
                str5 = str3;
            } else {
                str5 = str3;
                str6 = str5 + responseProceed.message();
            }
            String str12 = str2;
            printLog(strReplace$default, "<-- " + iCode + str6 + str5 + responseProceed.request().url() + " (" + millis + LwAUqfUpxBRxY.lIBiOtOq + (z13 ? "" : ", " + str11 + " body") + ")");
            if (z13) {
                Headers headers2 = responseProceed.headers();
                int size3 = headers2.size();
                for (int i11 = 0; i11 < size3; i11++) {
                    logHeader(headers2, i11, strReplace$default);
                }
                if (z10 && Mq.XbU7b.aXYSYCVY(responseProceed)) {
                    if (bodyHasUnknownEncoding(responseProceed.headers())) {
                        printLog(strReplace$default, "<-- END HTTP (encoded body omitted)");
                        return responseProceed;
                    }
                    W7Cnq5 w7Cnq5 = responseBodyBody != 0 ? responseBodyBody.get$this_asResponseBody() : null;
                    if (w7Cnq5 != null) {
                        w7Cnq5.request(LongCompanionObject.MAX_VALUE);
                    }
                    if (w7Cnq5 == null || (n1vNRFSdZDWsfFRp = w7Cnq5.zDWsfFRp()) == null) {
                        printLog(strReplace$default, "Response Body Source Buffer is null");
                        return responseProceed;
                    }
                    if (StringsKt.equals(str4, headers2.get("Content-Encoding"), true)) {
                        Long lValueOf3 = Long.valueOf(n1vNRFSdZDWsfFRp.size());
                        NUIvmoc nUIvmoc2 = new NUIvmoc(n1vNRFSdZDWsfFRp.clone());
                        try {
                            n1vNRFSdZDWsfFRp = new N1vNRFSd();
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
                    } else if (StringsKt.equals("br", headers2.get("Content-Encoding"), true)) {
                        Long lValueOf4 = Long.valueOf(n1vNRFSdZDWsfFRp.size());
                        Kuh1mAB7 kuh1mAB7ZPJpxWz = ZKBAd.zPJpxWz(new Bt.AAnYcst(n1vNRFSdZDWsfFRp.clone().cSLNcU()));
                        try {
                            n1vNRFSdZDWsfFRp = new N1vNRFSd();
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
                    if (!CJRExtensionsKt.isProbablyUtf8(n1vNRFSdZDWsfFRp)) {
                        this.logger.log("");
                        printLog(strReplace$default, "<-- END HTTP (binary " + n1vNRFSdZDWsfFRp.size() + str);
                        return responseProceed;
                    }
                    if (lValueOf2 == 0 || lValueOf2.longValue() != 0) {
                        this.logger.log("");
                        splitAndPrintLog("RESPONSE-BODY", strReplace$default, n1vNRFSdZDWsfFRp.clone().k85yoboL(UTF_8).toString());
                    }
                    if (l11 != null) {
                        printLog(strReplace$default, "<-- END HTTP (" + n1vNRFSdZDWsfFRp.size() + "-byte, " + l11 + str12);
                        return responseProceed;
                    }
                    if (l10 == null) {
                        printLog(strReplace$default, "<-- END HTTP (" + n1vNRFSdZDWsfFRp.size() + "-byte body)");
                        return responseProceed;
                    }
                    printLog(strReplace$default, "<-- END HTTP (" + n1vNRFSdZDWsfFRp.size() + "-byte, " + l10 + "-brotliCompressed-byte body)");
                    return responseProceed;
                }
                printLog(strReplace$default, "<-- END HTTP");
            }
            return responseProceed;
        } catch (Exception e10) {
            printLog(strReplace$default, "<-- HTTP FAILED: " + e10);
            throw e10;
        }
    }

    public /* synthetic */ CJRHttpLoggingInterceptor(String str, Logger logger, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? Logger.DEFAULT : logger);
    }
}
