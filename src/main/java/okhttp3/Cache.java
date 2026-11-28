package okhttp3;

import com.paytm.network.E2EEnvelopeEncryptor;
import com.paytm.network.utils.CJRNetworkConstants;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.SFConstants;
import p090cr.Bv3FS;
import p090cr.FsJiNjAN;
import p090cr.Kuh1mAB7;
import p090cr.U080F;
import p090cr.UjGBKKw;
import p090cr.ZKBAd;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010)\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 T2\u00020\u00012\u00020\u0002:\u0004UVWTB)\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fB!\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\rB\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u000e\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0018\u00010\u0010R\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010 \u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001c\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b!\u0010\"J\u001f\u0010(\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u0018H\u0000¢\u0006\u0004\b&\u0010'J\r\u0010)\u001a\u00020\u0013¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0013¢\u0006\u0004\b+\u0010*J\r\u0010,\u001a\u00020\u0013¢\u0006\u0004\b,\u0010*J\u0013\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-¢\u0006\u0004\b/\u00100J\r\u00102\u001a\u000201¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u000201¢\u0006\u0004\b4\u00103J\r\u00105\u001a\u00020\u0005¢\u0006\u0004\b5\u00106J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u00106J\u000f\u00107\u001a\u00020\u0013H\u0016¢\u0006\u0004\b7\u0010*J\u000f\u00108\u001a\u00020\u0013H\u0016¢\u0006\u0004\b8\u0010*J\u000f\u0010\u0004\u001a\u00020\u000eH\u0007¢\u0006\u0004\b9\u0010:J\u0017\u0010?\u001a\u00020\u00132\u0006\u0010<\u001a\u00020;H\u0000¢\u0006\u0004\b=\u0010>J\u000f\u0010A\u001a\u00020\u0013H\u0000¢\u0006\u0004\b@\u0010*J\r\u0010B\u001a\u000201¢\u0006\u0004\bB\u00103J\r\u0010C\u001a\u000201¢\u0006\u0004\bC\u00103J\r\u0010D\u001a\u000201¢\u0006\u0004\bD\u00103R\u001a\u0010E\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\"\u00104\u001a\u0002018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u0010I\u001a\u0004\bJ\u00103\"\u0004\bK\u0010LR\"\u00102\u001a\u0002018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u0010I\u001a\u0004\bM\u00103\"\u0004\bN\u0010LR\u0016\u0010B\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010IR\u0016\u0010C\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010IR\u0016\u0010D\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010IR\u0011\u0010P\u001a\u00020O8F¢\u0006\u0006\u001a\u0004\bP\u0010QR\u0011\u0010\u0004\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u0004\u0010:R\u0011\u0010R\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\bR\u0010S¨\u0006X"}, d2 = {"Lokhttp3/Cache;", "Ljava/io/Closeable;", "Ljava/io/Flushable;", "Lcr/UjGBKKw;", "directory", "", "maxSize", "Lcr/Bv3FS;", "fileSystem", "LKq/LNd998w;", "taskRunner", "<init>", "(Lcr/UjGBKKw;JLcr/Bv3FS;LKq/LNd998w;)V", "(Lcr/Bv3FS;Lcr/UjGBKKw;J)V", "Ljava/io/File;", "(Ljava/io/File;J)V", "LJq/XbU7b$AAnYcst;", "LJq/XbU7b;", "editor", "", "abortQuietly", "(LJq/XbU7b$AAnYcst;)V", "Lokhttp3/Request;", "request", "Lokhttp3/Response;", "get$okhttp", "(Lokhttp3/Request;)Lokhttp3/Response;", CJRConstants.KEY_ACTION_GET, "response", "LJq/RFQ3AA8;", "put$okhttp", "(Lokhttp3/Response;)LJq/RFQ3AA8;", "put", "remove$okhttp", "(Lokhttp3/Request;)V", "remove", "cached", "network", "update$okhttp", "(Lokhttp3/Response;Lokhttp3/Response;)V", SFMiYa.PARAM_TYPE_UPDATE, "initialize", "()V", SFConstants.DELETE_ITEM, "evictAll", "", "", "urls", "()Ljava/util/Iterator;", "", "writeAbortCount", "()I", "writeSuccessCount", "size", "()J", "flush", SFMiYa.CLOSE_ACTION, "-deprecated_directory", "()Ljava/io/File;", "LJq/LNd998w;", "cacheStrategy", "trackResponse$okhttp", "(LJq/LNd998w;)V", "trackResponse", "trackConditionalCacheHit$okhttp", "trackConditionalCacheHit", "networkCount", "hitCount", "requestCount", SFMiYa.ORDER_SUMMARY_IS_FROM_CACHE, "LJq/XbU7b;", "getCache$okhttp", "()LJq/XbU7b;", "I", "getWriteSuccessCount$okhttp", "setWriteSuccessCount$okhttp", "(I)V", "getWriteAbortCount$okhttp", "setWriteAbortCount$okhttp", "", "isClosed", "()Z", "directoryPath", "()Lcr/UjGBKKw;", "Companion", "RealCacheRequest", "Entry", "CacheResponseBody", CJRNetworkConstants.KEY_OKHTTP_STACK}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Cache implements Closeable, Flushable, AutoCloseable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int ENTRY_BODY = 1;
    private static final int ENTRY_COUNT = 2;
    private static final int ENTRY_METADATA = 0;
    private static final int VERSION = 201105;
    private final Jq.XbU7b cache;
    private int hitCount;
    private int networkCount;
    private int requestCount;
    private int writeAbortCount;
    private int writeSuccessCount;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B'\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u0006\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0006\u0010\u000bJ\u000f\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0007\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lokhttp3/Cache$CacheResponseBody;", "Lokhttp3/ResponseBody;", "LJq/XbU7b$LNd998w;", "LJq/XbU7b;", "snapshot", "", SFMiYa.WX_CONTENT_TYPE, "contentLength", "<init>", "(LJq/XbU7b$LNd998w;Ljava/lang/String;Ljava/lang/String;)V", "Lokhttp3/MediaType;", "()Lokhttp3/MediaType;", "", "()J", "Lcr/W7Cnq5;", "source", "()Lcr/W7Cnq5;", "LJq/XbU7b$LNd998w;", "getSnapshot", "()LJq/XbU7b$LNd998w;", "Ljava/lang/String;", "bodySource", "Lcr/W7Cnq5;", CJRNetworkConstants.KEY_OKHTTP_STACK}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CacheResponseBody extends ResponseBody {
        private final p090cr.W7Cnq5 bodySource;
        private final String contentLength;
        private final String contentType;
        private final Jq.XbU7b.LNd998w snapshot;

        public CacheResponseBody(Jq.XbU7b.LNd998w snapshot, String str, String str2) {
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            this.snapshot = snapshot;
            this.contentType = str;
            this.contentLength = str2;
            this.bodySource = ZKBAd.eLbhX59K(new U080F(snapshot.ivfTYNl(1)) { // from class: okhttp3.Cache.CacheResponseBody.1
                @Override // p090cr.U080F, p090cr.Kuh1mAB7, java.lang.AutoCloseable
                public void close() throws IOException {
                    this.getSnapshot().close();
                    super.close();
                }
            });
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: contentLength */
        public long get$contentLength() {
            String str = this.contentLength;
            if (str != null) {
                return Hq.GU39Hcg.wtGiK9b(str, -1L);
            }
            return -1L;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: contentType */
        public MediaType get$contentType() {
            String str = this.contentType;
            if (str != null) {
                return MediaType.INSTANCE.parse(str);
            }
            return null;
        }

        public final Jq.XbU7b.LNd998w getSnapshot() {
            return this.snapshot;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: source, reason: from getter */
        public p090cr.W7Cnq5 get$this_asResponseBody() {
            return this.bodySource;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010\u001f\u001a\u00020\u001c*\u00020\u0017¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010\u000b\u001a\u00020\u0004*\u00020\u0017¢\u0006\u0004\b\u000b\u0010!R\u0014\u0010\"\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010#R\u0014\u0010%\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010#R\u0014\u0010&\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010#¨\u0006'"}, d2 = {"Lokhttp3/Cache$Companion;", "", "<init>", "()V", "Lokhttp3/Headers;", "", "", "varyFields", "(Lokhttp3/Headers;)Ljava/util/Set;", "requestHeaders", "responseHeaders", "varyHeaders", "(Lokhttp3/Headers;Lokhttp3/Headers;)Lokhttp3/Headers;", "Lokhttp3/HttpUrl;", "url", "key", "(Lokhttp3/HttpUrl;)Ljava/lang/String;", "Lcr/W7Cnq5;", "source", "", "readInt$okhttp", "(Lcr/W7Cnq5;)I", "readInt", "Lokhttp3/Response;", "cachedResponse", "cachedRequest", "Lokhttp3/Request;", "newRequest", "", "varyMatches", "(Lokhttp3/Response;Lokhttp3/Headers;Lokhttp3/Request;)Z", "hasVaryAll", "(Lokhttp3/Response;)Z", "(Lokhttp3/Response;)Lokhttp3/Headers;", "VERSION", "I", "ENTRY_METADATA", "ENTRY_BODY", "ENTRY_COUNT", CJRNetworkConstants.KEY_OKHTTP_STACK}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Set<String> varyFields(Headers headers) {
            int size = headers.size();
            TreeSet treeSet = null;
            for (int i10 = 0; i10 < size; i10++) {
                if (StringsKt.equals("Vary", headers.name(i10), true)) {
                    String strValue = headers.value(i10);
                    if (treeSet == null) {
                        treeSet = new TreeSet(StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE));
                    }
                    Iterator it2 = StringsKt.split$default((CharSequence) strValue, new char[]{','}, false, 0, 6, (Object) null).iterator();
                    while (it2.hasNext()) {
                        treeSet.add(StringsKt.trim((CharSequence) it2.next()).toString());
                    }
                }
            }
            return treeSet == null ? SetsKt.emptySet() : treeSet;
        }

        public final boolean hasVaryAll(Response response) {
            Intrinsics.checkNotNullParameter(response, "<this>");
            return varyFields(response.headers()).contains(ku.XbU7b.ANY_MARKER);
        }

        @JvmStatic
        public final String key(HttpUrl url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return p090cr.GU39Hcg.Companion.zDWsfFRp(url.getUrl()).md5().hex();
        }

        public final int readInt$okhttp(p090cr.W7Cnq5 source) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            try {
                long jUGNMI = source.uGNMI();
                String strLAA5v0F = source.lAA5v0F();
                if (jUGNMI >= 0 && jUGNMI <= 2147483647L && strLAA5v0F.length() <= 0) {
                    return (int) jUGNMI;
                }
                throw new IOException("expected an int but was \"" + jUGNMI + strLAA5v0F + Typography.quote);
            } catch (NumberFormatException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        public final Headers varyHeaders(Response response) {
            Intrinsics.checkNotNullParameter(response, "<this>");
            Response responseNetworkResponse = response.networkResponse();
            Intrinsics.checkNotNull(responseNetworkResponse);
            return varyHeaders(responseNetworkResponse.request().headers(), response.headers());
        }

        public final boolean varyMatches(Response cachedResponse, Headers cachedRequest, Request newRequest) {
            Intrinsics.checkNotNullParameter(cachedResponse, "cachedResponse");
            Intrinsics.checkNotNullParameter(cachedRequest, "cachedRequest");
            Intrinsics.checkNotNullParameter(newRequest, "newRequest");
            Set<String> setVaryFields = varyFields(cachedResponse.headers());
            if ((setVaryFields instanceof Collection) && setVaryFields.isEmpty()) {
                return true;
            }
            for (String str : setVaryFields) {
                if (!Intrinsics.areEqual(cachedRequest.values(str), newRequest.headers(str))) {
                    return false;
                }
            }
            return true;
        }

        private Companion() {
        }

        private final Headers varyHeaders(Headers requestHeaders, Headers responseHeaders) {
            Set<String> setVaryFields = varyFields(responseHeaders);
            if (setVaryFields.isEmpty()) {
                return Headers.EMPTY;
            }
            Headers.Builder builder = new Headers.Builder();
            int size = requestHeaders.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strName = requestHeaders.name(i10);
                if (setVaryFields.contains(strName)) {
                    builder.add(strName, requestHeaders.value(i10));
                }
            }
            return builder.build();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\rR\u0014\u0010\u000e\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lokhttp3/Cache$RealCacheRequest;", "LJq/RFQ3AA8;", "LJq/XbU7b$AAnYcst;", "LJq/XbU7b;", "editor", "<init>", "(Lokhttp3/Cache;LJq/XbU7b$AAnYcst;)V", "", "abort", "()V", "Lcr/FsJiNjAN;", ScanNPayPaymentsConstants.BODY, "()Lcr/FsJiNjAN;", "LJq/XbU7b$AAnYcst;", "cacheOut", "Lcr/FsJiNjAN;", "", "done", "Z", "getDone", "()Z", "setDone", "(Z)V", CJRNetworkConstants.KEY_OKHTTP_STACK}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class RealCacheRequest implements Jq.RFQ3AA8 {
        private final FsJiNjAN body;
        private final FsJiNjAN cacheOut;
        private boolean done;
        private final Jq.XbU7b.AAnYcst editor;
        final /* synthetic */ Cache this$0;

        public RealCacheRequest(final Cache cache, Jq.XbU7b.AAnYcst editor) {
            Intrinsics.checkNotNullParameter(editor, "editor");
            this.this$0 = cache;
            this.editor = editor;
            FsJiNjAN fsJiNjANDUI84 = editor.dUI84(1);
            this.cacheOut = fsJiNjANDUI84;
            this.body = new p090cr.SFMiYa(fsJiNjANDUI84) { // from class: okhttp3.Cache.RealCacheRequest.1
                @Override // p090cr.SFMiYa, p090cr.FsJiNjAN, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    Cache cache2 = cache;
                    RealCacheRequest realCacheRequest = this;
                    synchronized (cache2) {
                        if (realCacheRequest.getDone()) {
                            return;
                        }
                        realCacheRequest.setDone(true);
                        cache2.setWriteSuccessCount$okhttp(cache2.getWriteSuccessCount() + 1);
                        super.close();
                        this.editor.eLbhX59K();
                    }
                }
            };
        }

        @Override // Jq.RFQ3AA8
        public void abort() {
            Cache cache = this.this$0;
            synchronized (cache) {
                if (this.done) {
                    return;
                }
                this.done = true;
                cache.setWriteAbortCount$okhttp(cache.getWriteAbortCount() + 1);
                Hq.GU39Hcg.osx7Pl0E(this.cacheOut);
                try {
                    this.editor.aXYSYCVY();
                } catch (IOException unused) {
                }
            }
        }

        @Override // Jq.RFQ3AA8
        /* JADX INFO: renamed from: body, reason: from getter */
        public FsJiNjAN getBody() {
            return this.body;
        }

        public final boolean getDone() {
            return this.done;
        }

        public final void setDone(boolean z10) {
            this.done = z10;
        }
    }

    /* JADX INFO: renamed from: okhttp3.Cache$urls$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0010)\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u001e\u0010\r\u001a\f\u0012\b\u0012\u00060\u000bR\u00020\f0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"okhttp3/Cache$urls$1", "", "", "", "hasNext", "()Z", "next", "()Ljava/lang/String;", "", "remove", "()V", "LJq/XbU7b$LNd998w;", "LJq/XbU7b;", "delegate", "Ljava/util/Iterator;", "nextUrl", "Ljava/lang/String;", "canRemove", "Z", CJRNetworkConstants.KEY_OKHTTP_STACK}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass1 implements Iterator<String>, KMutableIterator {
        private boolean canRemove;
        private final Iterator<Jq.XbU7b.LNd998w> delegate;
        private String nextUrl;

        public AnonymousClass1(Cache cache) {
            this.delegate = cache.getCache().ajI4U();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.nextUrl != null) {
                return true;
            }
            this.canRemove = false;
            while (this.delegate.hasNext()) {
                try {
                    Jq.XbU7b.LNd998w next = this.delegate.next();
                    try {
                        continue;
                        this.nextUrl = ZKBAd.eLbhX59K(next.ivfTYNl(0)).lAA5v0F();
                        CloseableKt.closeFinally(next, null);
                        return true;
                    } catch (Throwable th2) {
                        try {
                            continue;
                            throw th2;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(next, th2);
                            throw th3;
                        }
                    }
                } catch (IOException unused) {
                }
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.canRemove) {
                throw new IllegalStateException("remove() before next()");
            }
            this.delegate.remove();
        }

        @Override // java.util.Iterator
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.nextUrl;
            Intrinsics.checkNotNull(str);
            this.nextUrl = null;
            this.canRemove = true;
            return str;
        }
    }

    public Cache(UjGBKKw directory, long j10, Bv3FS fileSystem, Kq.LNd998w taskRunner) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        this.cache = new Jq.XbU7b(fileSystem, directory, VERSION, 2, j10, taskRunner);
    }

    private final void abortQuietly(Jq.XbU7b.AAnYcst editor) {
        if (editor != null) {
            try {
                editor.aXYSYCVY();
            } catch (IOException unused) {
            }
        }
    }

    @JvmStatic
    public static final String key(HttpUrl httpUrl) {
        return INSTANCE.key(httpUrl);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "directory", imports = {}))
    /* JADX INFO: renamed from: -deprecated_directory, reason: not valid java name */
    public final File m2128deprecated_directory() {
        return this.cache.bsO5Vo().jAM6dcNA();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.cache.close();
    }

    public final void delete() throws IOException {
        this.cache.yxejkub();
    }

    public final File directory() {
        return this.cache.bsO5Vo().jAM6dcNA();
    }

    public final UjGBKKw directoryPath() {
        return this.cache.bsO5Vo();
    }

    public final void evictAll() throws IOException {
        this.cache.rtsRj();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.cache.flush();
    }

    public final Response get$okhttp(Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            Jq.XbU7b.LNd998w lNd998wOyaOvpOs = this.cache.oyaOvpOs(INSTANCE.key(request.url()));
            if (lNd998wOyaOvpOs == null) {
                return null;
            }
            try {
                Entry entry = new Entry(lNd998wOyaOvpOs.ivfTYNl(0));
                Response response = entry.response(lNd998wOyaOvpOs);
                if (entry.matches(request, response)) {
                    return response;
                }
                Hq.GU39Hcg.osx7Pl0E(response.body());
                return null;
            } catch (IOException unused) {
                Hq.GU39Hcg.osx7Pl0E(lNd998wOyaOvpOs);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    /* JADX INFO: renamed from: getCache$okhttp, reason: from getter */
    public final Jq.XbU7b getCache() {
        return this.cache;
    }

    /* JADX INFO: renamed from: getWriteAbortCount$okhttp, reason: from getter */
    public final int getWriteAbortCount() {
        return this.writeAbortCount;
    }

    /* JADX INFO: renamed from: getWriteSuccessCount$okhttp, reason: from getter */
    public final int getWriteSuccessCount() {
        return this.writeSuccessCount;
    }

    public final synchronized int hitCount() {
        return this.hitCount;
    }

    public final void initialize() throws IOException {
        this.cache.z3luKc();
    }

    public final boolean isClosed() {
        return this.cache.isClosed();
    }

    public final long maxSize() {
        return this.cache.jdF33N();
    }

    public final synchronized int networkCount() {
        return this.networkCount;
    }

    public final Jq.RFQ3AA8 put$okhttp(Response response) {
        Jq.XbU7b.AAnYcst aAnYcstJAM6dcNA;
        Intrinsics.checkNotNullParameter(response, "response");
        String strMethod = response.request().method();
        if (Mq.W7Cnq5.eszJ2B0a(response.request().method())) {
            try {
                remove$okhttp(response.request());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!Intrinsics.areEqual(strMethod, "GET")) {
            return null;
        }
        Companion companion = INSTANCE;
        if (companion.hasVaryAll(response)) {
            return null;
        }
        Entry entry = new Entry(response);
        try {
            aAnYcstJAM6dcNA = Jq.XbU7b.jAM6dcNA(this.cache, companion.key(response.request().url()), 0L, 2, null);
            if (aAnYcstJAM6dcNA == null) {
                return null;
            }
            try {
                entry.writeTo(aAnYcstJAM6dcNA);
                return new RealCacheRequest(this, aAnYcstJAM6dcNA);
            } catch (IOException unused2) {
                abortQuietly(aAnYcstJAM6dcNA);
                return null;
            }
        } catch (IOException unused3) {
            aAnYcstJAM6dcNA = null;
        }
    }

    public final void remove$okhttp(Request request) throws IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        this.cache.gbFHS2(INSTANCE.key(request.url()));
    }

    public final synchronized int requestCount() {
        return this.requestCount;
    }

    public final void setWriteAbortCount$okhttp(int i10) {
        this.writeAbortCount = i10;
    }

    public final void setWriteSuccessCount$okhttp(int i10) {
        this.writeSuccessCount = i10;
    }

    public final long size() throws IOException {
        return this.cache.size();
    }

    public final synchronized void trackConditionalCacheHit$okhttp() {
        this.hitCount++;
    }

    public final synchronized void trackResponse$okhttp(Jq.LNd998w cacheStrategy) {
        try {
            Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
            this.requestCount++;
            if (cacheStrategy.aXYSYCVY() != null) {
                this.networkCount++;
            } else if (cacheStrategy.eszJ2B0a() != null) {
                this.hitCount++;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void update$okhttp(Response cached, Response network) {
        Jq.XbU7b.AAnYcst aAnYcstEszJ2B0a;
        Intrinsics.checkNotNullParameter(cached, "cached");
        Intrinsics.checkNotNullParameter(network, "network");
        Entry entry = new Entry(network);
        ResponseBody responseBodyBody = cached.body();
        Intrinsics.checkNotNull(responseBodyBody, "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
        try {
            aAnYcstEszJ2B0a = ((CacheResponseBody) responseBodyBody).getSnapshot().eszJ2B0a();
            if (aAnYcstEszJ2B0a == null) {
                return;
            }
            try {
                entry.writeTo(aAnYcstEszJ2B0a);
                aAnYcstEszJ2B0a.eLbhX59K();
            } catch (IOException unused) {
                abortQuietly(aAnYcstEszJ2B0a);
            }
        } catch (IOException unused2) {
            aAnYcstEszJ2B0a = null;
        }
    }

    public final Iterator<String> urls() throws IOException {
        return new AnonymousClass1(this);
    }

    public final synchronized int writeAbortCount() {
        return this.writeAbortCount;
    }

    public final synchronized int writeSuccessCount() {
        return this.writeSuccessCount;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Cache(Bv3FS fileSystem, UjGBKKw directory, long j10) {
        this(directory, j10, fileSystem, Kq.LNd998w.uTIfLNK0);
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(directory, "directory");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Cache(File directory, long j10) {
        this(Bv3FS.vo5p9AUA, UjGBKKw.MY3jR.zDWsfFRp(UjGBKKw.vo5p9AUA, directory, false, 1, null), j10);
        Intrinsics.checkNotNullParameter(directory, "directory");
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0002\u0018\u0000 :2\u00020\u0001:\u0001:B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00122\n\u0010\u0017\u001a\u00060\u0015R\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u0007\u001a\u00020\u00062\n\u0010 \u001a\u00060\u001fR\u00020\u0016¢\u0006\u0004\b\u0007\u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00101\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010*R\u0014\u00102\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010'R\u0016\u00104\u001a\u0004\u0018\u0001038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00108¨\u0006;"}, d2 = {"Lokhttp3/Cache$Entry;", "", "Lcr/Kuh1mAB7;", "rawSource", "<init>", "(Lcr/Kuh1mAB7;)V", "Lokhttp3/Response;", "response", "(Lokhttp3/Response;)V", "Lcr/W7Cnq5;", "source", "", "Ljava/security/cert/Certificate;", "readCertificateList", "(Lcr/W7Cnq5;)Ljava/util/List;", "Lcr/XbU7b;", "sink", "certificates", "", "writeCertList", "(Lcr/XbU7b;Ljava/util/List;)V", "LJq/XbU7b$AAnYcst;", "LJq/XbU7b;", "editor", "writeTo", "(LJq/XbU7b$AAnYcst;)V", "Lokhttp3/Request;", "request", "", "matches", "(Lokhttp3/Request;Lokhttp3/Response;)Z", "LJq/XbU7b$LNd998w;", "snapshot", "(LJq/XbU7b$LNd998w;)Lokhttp3/Response;", "Lokhttp3/HttpUrl;", "url", "Lokhttp3/HttpUrl;", "Lokhttp3/Headers;", "varyHeaders", "Lokhttp3/Headers;", "", E2EEnvelopeEncryptor.INNER_REQUEST_METHOD_KEY, "Ljava/lang/String;", "Lokhttp3/Protocol;", "protocol", "Lokhttp3/Protocol;", "", "code", "I", "message", "responseHeaders", "Lokhttp3/Handshake;", "handshake", "Lokhttp3/Handshake;", "", "sentRequestMillis", "J", "receivedResponseMillis", "Companion", CJRNetworkConstants.KEY_OKHTTP_STACK}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Entry {
        private static final String RECEIVED_MILLIS;
        private static final String SENT_MILLIS;
        private final int code;
        private final Handshake handshake;
        private final String message;
        private final Protocol protocol;
        private final long receivedResponseMillis;
        private final String requestMethod;
        private final Headers responseHeaders;
        private final long sentRequestMillis;
        private final HttpUrl url;
        private final Headers varyHeaders;

        static {
            StringBuilder sb2 = new StringBuilder();
            okhttp3.internal.platform.RFQ3AA8.MY3jR mY3jR = okhttp3.internal.platform.RFQ3AA8.eszJ2B0a;
            sb2.append(mY3jR.ivfTYNl().oZ7qYn());
            sb2.append("-Sent-Millis");
            SENT_MILLIS = sb2.toString();
            RECEIVED_MILLIS = mY3jR.ivfTYNl().oZ7qYn() + "-Received-Millis";
        }

        public Entry(Kuh1mAB7 rawSource) throws IOException {
            Intrinsics.checkNotNullParameter(rawSource, "rawSource");
            try {
                p090cr.W7Cnq5 w7Cnq5ELbhX59K = ZKBAd.eLbhX59K(rawSource);
                String strLAA5v0F = w7Cnq5ELbhX59K.lAA5v0F();
                HttpUrl httpUrl = HttpUrl.INSTANCE.parse(strLAA5v0F);
                if (httpUrl == null) {
                    IOException iOException = new IOException("Cache corruption for " + strLAA5v0F);
                    okhttp3.internal.platform.RFQ3AA8.eszJ2B0a.ivfTYNl().q1ORKN("cache corruption", 5, iOException);
                    throw iOException;
                }
                this.url = httpUrl;
                this.requestMethod = w7Cnq5ELbhX59K.lAA5v0F();
                Headers.Builder builder = new Headers.Builder();
                int int$okhttp = Cache.INSTANCE.readInt$okhttp(w7Cnq5ELbhX59K);
                for (int i10 = 0; i10 < int$okhttp; i10++) {
                    builder.addLenient$okhttp(w7Cnq5ELbhX59K.lAA5v0F());
                }
                this.varyHeaders = builder.build();
                Mq.Bv3FS bv3FSEszJ2B0a = Mq.Bv3FS.zDWsfFRp.eszJ2B0a(w7Cnq5ELbhX59K.lAA5v0F());
                this.protocol = bv3FSEszJ2B0a.eszJ2B0a;
                this.code = bv3FSEszJ2B0a.aXYSYCVY;
                this.message = bv3FSEszJ2B0a.eLbhX59K;
                Headers.Builder builder2 = new Headers.Builder();
                int int$okhttp2 = Cache.INSTANCE.readInt$okhttp(w7Cnq5ELbhX59K);
                for (int i11 = 0; i11 < int$okhttp2; i11++) {
                    builder2.addLenient$okhttp(w7Cnq5ELbhX59K.lAA5v0F());
                }
                String str = SENT_MILLIS;
                String str2 = builder2.get(str);
                String str3 = RECEIVED_MILLIS;
                String str4 = builder2.get(str3);
                builder2.removeAll(str);
                builder2.removeAll(str3);
                this.sentRequestMillis = str2 != null ? Long.parseLong(str2) : 0L;
                this.receivedResponseMillis = str4 != null ? Long.parseLong(str4) : 0L;
                this.responseHeaders = builder2.build();
                if (this.url.isHttps()) {
                    String strLAA5v0F2 = w7Cnq5ELbhX59K.lAA5v0F();
                    if (strLAA5v0F2.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strLAA5v0F2 + Typography.quote);
                    }
                    this.handshake = Handshake.INSTANCE.get(!w7Cnq5ELbhX59K.d3penA() ? TlsVersion.INSTANCE.forJavaName(w7Cnq5ELbhX59K.lAA5v0F()) : TlsVersion.SSL_3_0, CipherSuite.INSTANCE.forJavaName(w7Cnq5ELbhX59K.lAA5v0F()), readCertificateList(w7Cnq5ELbhX59K), readCertificateList(w7Cnq5ELbhX59K));
                } else {
                    this.handshake = null;
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(rawSource, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(rawSource, th2);
                    throw th3;
                }
            }
        }

        private final List<Certificate> readCertificateList(p090cr.W7Cnq5 source) throws IOException {
            int int$okhttp = Cache.INSTANCE.readInt$okhttp(source);
            if (int$okhttp == -1) {
                return CollectionsKt.emptyList();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(int$okhttp);
                for (int i10 = 0; i10 < int$okhttp; i10++) {
                    String strLAA5v0F = source.lAA5v0F();
                    p090cr.N1vNRFSd n1vNRFSd = new p090cr.N1vNRFSd();
                    p090cr.GU39Hcg gU39HcgEszJ2B0a = p090cr.GU39Hcg.Companion.eszJ2B0a(strLAA5v0F);
                    if (gU39HcgEszJ2B0a == null) {
                        throw new IOException("Corrupt certificate in cache entry");
                    }
                    n1vNRFSd.kuaYnerb(gU39HcgEszJ2B0a);
                    arrayList.add(certificateFactory.generateCertificate(n1vNRFSd.cSLNcU()));
                }
                return arrayList;
            } catch (CertificateException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        private final void writeCertList(p090cr.XbU7b sink, List<? extends Certificate> certificates) throws IOException {
            try {
                sink.cNOKsX(certificates.size()).bJd1xA(10);
                Iterator<? extends Certificate> it2 = certificates.iterator();
                while (it2.hasNext()) {
                    byte[] encoded = it2.next().getEncoded();
                    cr.GU39Hcg.MY3jR mY3jR = p090cr.GU39Hcg.Companion;
                    Intrinsics.checkNotNull(encoded);
                    sink.p5ixf7A(cr.GU39Hcg.MY3jR.oZ7qYn(mY3jR, encoded, 0, 0, 3, null).base64()).bJd1xA(10);
                }
            } catch (CertificateEncodingException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        public final boolean matches(Request request, Response response) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(response, "response");
            return Intrinsics.areEqual(this.url, request.url()) && Intrinsics.areEqual(this.requestMethod, request.method()) && Cache.INSTANCE.varyMatches(response, this.varyHeaders, request);
        }

        public final Response response(Jq.XbU7b.LNd998w snapshot) {
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            String str = this.responseHeaders.get("Content-Type");
            String str2 = this.responseHeaders.get("Content-Length");
            return new Response.Builder().request(new Request(this.url, this.varyHeaders, this.requestMethod, null, 8, null)).protocol(this.protocol).code(this.code).message(this.message).headers(this.responseHeaders).body(new CacheResponseBody(snapshot, str, str2)).handshake(this.handshake).sentRequestAtMillis(this.sentRequestMillis).receivedResponseAtMillis(this.receivedResponseMillis).build();
        }

        public final void writeTo(Jq.XbU7b.AAnYcst editor) throws IOException {
            Intrinsics.checkNotNullParameter(editor, "editor");
            p090cr.XbU7b xbU7bAXYSYCVY = ZKBAd.aXYSYCVY(editor.dUI84(0));
            try {
                xbU7bAXYSYCVY.p5ixf7A(this.url.getUrl()).bJd1xA(10);
                xbU7bAXYSYCVY.p5ixf7A(this.requestMethod).bJd1xA(10);
                xbU7bAXYSYCVY.cNOKsX(this.varyHeaders.size()).bJd1xA(10);
                int size = this.varyHeaders.size();
                for (int i10 = 0; i10 < size; i10++) {
                    xbU7bAXYSYCVY.p5ixf7A(this.varyHeaders.name(i10)).p5ixf7A(": ").p5ixf7A(this.varyHeaders.value(i10)).bJd1xA(10);
                }
                xbU7bAXYSYCVY.p5ixf7A(new Mq.Bv3FS(this.protocol, this.code, this.message).toString()).bJd1xA(10);
                xbU7bAXYSYCVY.cNOKsX(this.responseHeaders.size() + 2).bJd1xA(10);
                int size2 = this.responseHeaders.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    xbU7bAXYSYCVY.p5ixf7A(this.responseHeaders.name(i11)).p5ixf7A(": ").p5ixf7A(this.responseHeaders.value(i11)).bJd1xA(10);
                }
                xbU7bAXYSYCVY.p5ixf7A(SENT_MILLIS).p5ixf7A(": ").cNOKsX(this.sentRequestMillis).bJd1xA(10);
                xbU7bAXYSYCVY.p5ixf7A(RECEIVED_MILLIS).p5ixf7A(": ").cNOKsX(this.receivedResponseMillis).bJd1xA(10);
                if (this.url.isHttps()) {
                    xbU7bAXYSYCVY.bJd1xA(10);
                    Handshake handshake = this.handshake;
                    Intrinsics.checkNotNull(handshake);
                    xbU7bAXYSYCVY.p5ixf7A(handshake.cipherSuite().javaName()).bJd1xA(10);
                    writeCertList(xbU7bAXYSYCVY, this.handshake.peerCertificates());
                    writeCertList(xbU7bAXYSYCVY, this.handshake.localCertificates());
                    xbU7bAXYSYCVY.p5ixf7A(this.handshake.tlsVersion().javaName()).bJd1xA(10);
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(xbU7bAXYSYCVY, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(xbU7bAXYSYCVY, th2);
                    throw th3;
                }
            }
        }

        public Entry(Response response) {
            Intrinsics.checkNotNullParameter(response, "response");
            this.url = response.request().url();
            this.varyHeaders = Cache.INSTANCE.varyHeaders(response);
            this.requestMethod = response.request().method();
            this.protocol = response.protocol();
            this.code = response.code();
            this.message = response.message();
            this.responseHeaders = response.headers();
            this.handshake = response.handshake();
            this.sentRequestMillis = response.sentRequestAtMillis();
            this.receivedResponseMillis = response.receivedResponseAtMillis();
        }
    }
}
