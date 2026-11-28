package coil.network;

import coil.util.Jg4Z0Io9;
import coil.util.Lx1jI;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.provider.ThreatDetectionStatus;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public final coil.network.MY3jR aXYSYCVY;
    public final Request eszJ2B0a;

    /* JADX INFO: renamed from: coil.network.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0808AAnYcst {
        public final coil.network.MY3jR aXYSYCVY;
        public Date dUI84;
        public Date eLbhX59K;
        public final Request eszJ2B0a;
        public Date ivfTYNl;
        public long oZ7qYn;
        public String osx7Pl0E;
        public int qLLw0g;
        public long rjljd6i;
        public String zDWsfFRp;
        public String zPJpxWz;

        public C0808AAnYcst(Request request, coil.network.MY3jR mY3jR) {
            this.eszJ2B0a = request;
            this.aXYSYCVY = mY3jR;
            this.qLLw0g = -1;
            if (mY3jR != null) {
                this.oZ7qYn = mY3jR.ivfTYNl();
                this.rjljd6i = mY3jR.eLbhX59K();
                Headers headersZDWsfFRp = mY3jR.zDWsfFRp();
                int size = headersZDWsfFRp.size();
                for (int i10 = 0; i10 < size; i10++) {
                    String strName = headersZDWsfFRp.name(i10);
                    if (StringsKt.equals(strName, "Date", true)) {
                        this.eLbhX59K = headersZDWsfFRp.getDate("Date");
                        this.zDWsfFRp = headersZDWsfFRp.value(i10);
                    } else if (StringsKt.equals(strName, "Expires", true)) {
                        this.dUI84 = headersZDWsfFRp.getDate("Expires");
                    } else if (StringsKt.equals(strName, "Last-Modified", true)) {
                        this.ivfTYNl = headersZDWsfFRp.getDate("Last-Modified");
                        this.osx7Pl0E = headersZDWsfFRp.value(i10);
                    } else if (StringsKt.equals(strName, "ETag", true)) {
                        this.zPJpxWz = headersZDWsfFRp.value(i10);
                    } else if (StringsKt.equals(strName, "Age", true)) {
                        this.qLLw0g = Lx1jI.eImdmIyv(headersZDWsfFRp.value(i10), -1);
                    }
                }
            }
        }

        public final AAnYcst aXYSYCVY() {
            String str;
            coil.network.MY3jR mY3jR = null;
            byte b10 = 0;
            byte b11 = 0;
            byte b12 = 0;
            byte b13 = 0;
            byte b14 = 0;
            byte b15 = 0;
            byte b16 = 0;
            byte b17 = 0;
            byte b18 = 0;
            byte b19 = 0;
            byte b20 = 0;
            byte b21 = 0;
            if (this.aXYSYCVY == null) {
                return new AAnYcst(this.eszJ2B0a, mY3jR, b21 == true ? 1 : 0);
            }
            if (this.eszJ2B0a.isHttps() && !this.aXYSYCVY.osx7Pl0E()) {
                return new AAnYcst(this.eszJ2B0a, b20 == true ? 1 : 0, b19 == true ? 1 : 0);
            }
            CacheControl cacheControlEszJ2B0a = this.aXYSYCVY.eszJ2B0a();
            if (!AAnYcst.eLbhX59K.aXYSYCVY(this.eszJ2B0a, this.aXYSYCVY)) {
                return new AAnYcst(this.eszJ2B0a, b18 == true ? 1 : 0, b17 == true ? 1 : 0);
            }
            CacheControl cacheControl = this.eszJ2B0a.cacheControl();
            if (cacheControl.noCache() || zDWsfFRp(this.eszJ2B0a)) {
                return new AAnYcst(this.eszJ2B0a, b11 == true ? 1 : 0, b10 == true ? 1 : 0);
            }
            long jEszJ2B0a = eszJ2B0a();
            long jELbhX59K = eLbhX59K();
            if (cacheControl.maxAgeSeconds() != -1) {
                jELbhX59K = Math.min(jELbhX59K, TimeUnit.SECONDS.toMillis(cacheControl.maxAgeSeconds()));
            }
            long millis = 0;
            long millis2 = cacheControl.minFreshSeconds() != -1 ? TimeUnit.SECONDS.toMillis(cacheControl.minFreshSeconds()) : 0L;
            if (!cacheControlEszJ2B0a.mustRevalidate() && cacheControl.maxStaleSeconds() != -1) {
                millis = TimeUnit.SECONDS.toMillis(cacheControl.maxStaleSeconds());
            }
            if (!cacheControlEszJ2B0a.noCache() && jEszJ2B0a + millis2 < jELbhX59K + millis) {
                return new AAnYcst(b16 == true ? 1 : 0, this.aXYSYCVY, b15 == true ? 1 : 0);
            }
            String str2 = this.zPJpxWz;
            if (str2 != null) {
                Intrinsics.checkNotNull(str2);
                str = "If-None-Match";
            } else {
                str = "If-Modified-Since";
                if (this.ivfTYNl != null) {
                    str2 = this.osx7Pl0E;
                    Intrinsics.checkNotNull(str2);
                } else {
                    if (this.eLbhX59K == null) {
                        return new AAnYcst(this.eszJ2B0a, b13 == true ? 1 : 0, b12 == true ? 1 : 0);
                    }
                    str2 = this.zDWsfFRp;
                    Intrinsics.checkNotNull(str2);
                }
            }
            return new AAnYcst(this.eszJ2B0a.newBuilder().addHeader(str, str2).build(), this.aXYSYCVY, b14 == true ? 1 : 0);
        }

        public final long eLbhX59K() {
            coil.network.MY3jR mY3jR = this.aXYSYCVY;
            Intrinsics.checkNotNull(mY3jR);
            CacheControl cacheControlEszJ2B0a = mY3jR.eszJ2B0a();
            if (cacheControlEszJ2B0a.maxAgeSeconds() != -1) {
                return TimeUnit.SECONDS.toMillis(cacheControlEszJ2B0a.maxAgeSeconds());
            }
            Date date = this.dUI84;
            if (date != null) {
                Date date2 = this.eLbhX59K;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.rjljd6i);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.ivfTYNl != null && this.eszJ2B0a.url().query() == null) {
                Date date3 = this.eLbhX59K;
                long time2 = date3 != null ? date3.getTime() : this.oZ7qYn;
                Date date4 = this.ivfTYNl;
                Intrinsics.checkNotNull(date4);
                long time3 = time2 - date4.getTime();
                if (time3 > 0) {
                    return time3 / ((long) 10);
                }
            }
            return 0L;
        }

        public final long eszJ2B0a() {
            Date date = this.eLbhX59K;
            long jMax = date != null ? Math.max(0L, this.rjljd6i - date.getTime()) : 0L;
            int i10 = this.qLLw0g;
            if (i10 != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i10));
            }
            return jMax + (this.rjljd6i - this.oZ7qYn) + (Jg4Z0Io9.eszJ2B0a.eszJ2B0a() - this.rjljd6i);
        }

        public final boolean zDWsfFRp(Request request) {
            return (request.header("If-Modified-Since") == null && request.header("If-None-Match") == null) ? false : true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY(Request request, coil.network.MY3jR mY3jR) {
            return (request.cacheControl().noStore() || mY3jR.eszJ2B0a().noStore() || Intrinsics.areEqual(mY3jR.zDWsfFRp().get("Vary"), ku.XbU7b.ANY_MARKER)) ? false : true;
        }

        public final boolean eLbhX59K(Request request, Response response) {
            return (request.cacheControl().noStore() || response.cacheControl().noStore() || Intrinsics.areEqual(response.headers().get("Vary"), ku.XbU7b.ANY_MARKER)) ? false : true;
        }

        public final Headers eszJ2B0a(Headers headers, Headers headers2) {
            Headers.Builder builder = new Headers.Builder();
            int size = headers.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strName = headers.name(i10);
                String strValue = headers.value(i10);
                if ((!StringsKt.equals(ThreatDetectionStatus.VULN_ACTION_WARNING, strName, true) || !StringsKt.startsWith$default(strValue, "1", false, 2, (Object) null)) && (zDWsfFRp(strName) || !ivfTYNl(strName) || headers2.get(strName) == null)) {
                    builder.add(strName, strValue);
                }
            }
            int size2 = headers2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                String strName2 = headers2.name(i11);
                if (!zDWsfFRp(strName2) && ivfTYNl(strName2)) {
                    builder.add(strName2, headers2.value(i11));
                }
            }
            return builder.build();
        }

        public final boolean ivfTYNl(String str) {
            return (StringsKt.equals("Connection", str, true) || StringsKt.equals("Keep-Alive", str, true) || StringsKt.equals("Proxy-Authenticate", str, true) || StringsKt.equals("Proxy-Authorization", str, true) || StringsKt.equals("TE", str, true) || StringsKt.equals("Trailers", str, true) || StringsKt.equals("Transfer-Encoding", str, true) || StringsKt.equals("Upgrade", str, true)) ? false : true;
        }

        public final boolean zDWsfFRp(String str) {
            return StringsKt.equals("Content-Length", str, true) || StringsKt.equals("Content-Encoding", str, true) || StringsKt.equals("Content-Type", str, true);
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ AAnYcst(Request request, coil.network.MY3jR mY3jR, DefaultConstructorMarker defaultConstructorMarker) {
        this(request, mY3jR);
    }

    public final Request aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final coil.network.MY3jR eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public AAnYcst(Request request, coil.network.MY3jR mY3jR) {
        this.eszJ2B0a = request;
        this.aXYSYCVY = mY3jR;
    }
}
