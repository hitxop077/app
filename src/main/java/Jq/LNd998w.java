package Jq;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.provider.ThreatDetectionStatus;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public final Response aXYSYCVY;
    public final Request eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final Request aXYSYCVY;
        public String dUI84;
        public final Response eLbhX59K;
        public final long eszJ2B0a;
        public String ivfTYNl;
        public Date oZ7qYn;
        public Date osx7Pl0E;
        public int q1ORKN;
        public String qLLw0g;
        public long rjljd6i;
        public Date zDWsfFRp;
        public long zPJpxWz;

        public AAnYcst(long j10, Request request, Response response) {
            Intrinsics.checkNotNullParameter(request, "request");
            this.eszJ2B0a = j10;
            this.aXYSYCVY = request;
            this.eLbhX59K = response;
            this.q1ORKN = -1;
            if (response != null) {
                this.rjljd6i = response.sentRequestAtMillis();
                this.zPJpxWz = response.receivedResponseAtMillis();
                Headers headers = response.headers();
                int size = headers.size();
                for (int i10 = 0; i10 < size; i10++) {
                    String strName = headers.name(i10);
                    String strValue = headers.value(i10);
                    if (StringsKt.equals(strName, "Date", true)) {
                        this.zDWsfFRp = Mq.RFQ3AA8.eszJ2B0a(strValue);
                        this.ivfTYNl = strValue;
                    } else if (StringsKt.equals(strName, "Expires", true)) {
                        this.oZ7qYn = Mq.RFQ3AA8.eszJ2B0a(strValue);
                    } else if (StringsKt.equals(strName, "Last-Modified", true)) {
                        this.osx7Pl0E = Mq.RFQ3AA8.eszJ2B0a(strValue);
                        this.dUI84 = strValue;
                    } else if (StringsKt.equals(strName, "ETag", true)) {
                        this.qLLw0g = strValue;
                    } else if (StringsKt.equals(strName, "Age", true)) {
                        this.q1ORKN = Hq.GU39Hcg.jdF33N(strValue, -1);
                    }
                }
            }
        }

        public final LNd998w aXYSYCVY() {
            LNd998w lNd998wELbhX59K = eLbhX59K();
            return (lNd998wELbhX59K.aXYSYCVY() == null || !this.aXYSYCVY.cacheControl().onlyIfCached()) ? lNd998wELbhX59K : new LNd998w(null, null);
        }

        public final LNd998w eLbhX59K() {
            String str;
            if (this.eLbhX59K == null) {
                return new LNd998w(this.aXYSYCVY, null);
            }
            if (this.aXYSYCVY.isHttps() && this.eLbhX59K.handshake() == null) {
                return new LNd998w(this.aXYSYCVY, null);
            }
            if (!LNd998w.eLbhX59K.eszJ2B0a(this.eLbhX59K, this.aXYSYCVY)) {
                return new LNd998w(this.aXYSYCVY, null);
            }
            CacheControl cacheControl = this.aXYSYCVY.cacheControl();
            if (cacheControl.noCache() || ivfTYNl(this.aXYSYCVY)) {
                return new LNd998w(this.aXYSYCVY, null);
            }
            CacheControl cacheControl2 = this.eLbhX59K.cacheControl();
            long jEszJ2B0a = eszJ2B0a();
            long jZDWsfFRp = zDWsfFRp();
            if (cacheControl.maxAgeSeconds() != -1) {
                jZDWsfFRp = Math.min(jZDWsfFRp, TimeUnit.SECONDS.toMillis(cacheControl.maxAgeSeconds()));
            }
            long millis = 0;
            long millis2 = cacheControl.minFreshSeconds() != -1 ? TimeUnit.SECONDS.toMillis(cacheControl.minFreshSeconds()) : 0L;
            if (!cacheControl2.mustRevalidate() && cacheControl.maxStaleSeconds() != -1) {
                millis = TimeUnit.SECONDS.toMillis(cacheControl.maxStaleSeconds());
            }
            if (!cacheControl2.noCache()) {
                long j10 = millis2 + jEszJ2B0a;
                if (j10 < millis + jZDWsfFRp) {
                    Response.Builder builderNewBuilder = this.eLbhX59K.newBuilder();
                    if (j10 >= jZDWsfFRp) {
                        builderNewBuilder.addHeader(ThreatDetectionStatus.VULN_ACTION_WARNING, "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jEszJ2B0a > BonusExtensionDefaults.MILLIS_PER_DAY && osx7Pl0E()) {
                        builderNewBuilder.addHeader(ThreatDetectionStatus.VULN_ACTION_WARNING, "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new LNd998w(null, builderNewBuilder.build());
                }
            }
            String str2 = this.qLLw0g;
            if (str2 != null) {
                str = "If-None-Match";
            } else {
                if (this.osx7Pl0E != null) {
                    str2 = this.dUI84;
                } else {
                    if (this.zDWsfFRp == null) {
                        return new LNd998w(this.aXYSYCVY, null);
                    }
                    str2 = this.ivfTYNl;
                }
                str = "If-Modified-Since";
            }
            Headers.Builder builderNewBuilder2 = this.aXYSYCVY.headers().newBuilder();
            Intrinsics.checkNotNull(str2);
            builderNewBuilder2.addLenient$okhttp(str, str2);
            return new LNd998w(this.aXYSYCVY.newBuilder().headers(builderNewBuilder2.build()).build(), this.eLbhX59K);
        }

        public final long eszJ2B0a() {
            Date date = this.zDWsfFRp;
            long jMax = date != null ? Math.max(0L, this.zPJpxWz - date.getTime()) : 0L;
            int i10 = this.q1ORKN;
            if (i10 != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i10));
            }
            return jMax + Math.max(0L, this.zPJpxWz - this.rjljd6i) + Math.max(0L, this.eszJ2B0a - this.zPJpxWz);
        }

        public final boolean ivfTYNl(Request request) {
            return (request.header("If-Modified-Since") == null && request.header("If-None-Match") == null) ? false : true;
        }

        public final boolean osx7Pl0E() {
            Response response = this.eLbhX59K;
            Intrinsics.checkNotNull(response);
            return response.cacheControl().maxAgeSeconds() == -1 && this.oZ7qYn == null;
        }

        public final long zDWsfFRp() {
            Response response = this.eLbhX59K;
            Intrinsics.checkNotNull(response);
            CacheControl cacheControl = response.cacheControl();
            if (cacheControl.maxAgeSeconds() != -1) {
                return TimeUnit.SECONDS.toMillis(cacheControl.maxAgeSeconds());
            }
            Date date = this.oZ7qYn;
            if (date != null) {
                Date date2 = this.zDWsfFRp;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.zPJpxWz);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.osx7Pl0E != null && this.eLbhX59K.request().url().query() == null) {
                Date date3 = this.zDWsfFRp;
                long time2 = date3 != null ? date3.getTime() : this.rjljd6i;
                Date date4 = this.osx7Pl0E;
                Intrinsics.checkNotNull(date4);
                long time3 = time2 - date4.getTime();
                if (time3 > 0) {
                    return time3 / ((long) 10);
                }
            }
            return 0L;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:24:0x003d  */
        public final boolean eszJ2B0a(Response response, Request request) {
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(request, "request");
            int iCode = response.code();
            if (iCode != 200 && iCode != 410 && iCode != 414 && iCode != 501 && iCode != 203 && iCode != 204) {
                if (iCode == 307) {
                    if (Response.header$default(response, "Expires", null, 2, null) == null && response.cacheControl().maxAgeSeconds() == -1 && !response.cacheControl().getIsPublic() && !response.cacheControl().getIsPrivate()) {
                        return false;
                    }
                } else if (iCode != 308 && iCode != 404 && iCode != 405) {
                    switch (iCode) {
                        case 300:
                        case 301:
                            break;
                        case 302:
                            if (Response.header$default(response, "Expires", null, 2, null) == null) {
                                return false;
                            }
                            break;
                        default:
                            return false;
                    }
                }
            }
            return (response.cacheControl().noStore() || request.cacheControl().noStore()) ? false : true;
        }

        public MY3jR() {
        }
    }

    public LNd998w(Request request, Response response) {
        this.eszJ2B0a = request;
        this.aXYSYCVY = response;
    }

    public final Request aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final Response eszJ2B0a() {
        return this.aXYSYCVY;
    }
}
