package p585t5;

import com.google.android.exoplayer2.WRf.SMGb;
import com.paytm.l.m.h.RBN;
import com.paytm.network.utils.ErrorUtility;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XbU7b {
    public static final ThreadLocal zDWsfFRp;
    public static final XbU7b eszJ2B0a = new XbU7b();
    public static T5.MY3jR aXYSYCVY = new RBN();
    public static final Map eLbhX59K = MapsKt.mapOf(TuplesKt.to("OAUTH", 0), TuplesKt.to(ErrorUtility.AUTH, 1), TuplesKt.to("TPAP_UPI", 2));

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final String dUI84;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final String ivfTYNl;
        public final long osx7Pl0E;
        public final String zDWsfFRp;

        public MY3jR(String kid, String ek2, String iv, String ct2, String at2, long j10, String str) {
            Intrinsics.checkNotNullParameter(kid, "kid");
            Intrinsics.checkNotNullParameter(ek2, "ek");
            Intrinsics.checkNotNullParameter(iv, "iv");
            Intrinsics.checkNotNullParameter(ct2, "ct");
            Intrinsics.checkNotNullParameter(at2, "at");
            this.eszJ2B0a = kid;
            this.aXYSYCVY = ek2;
            this.eLbhX59K = iv;
            this.zDWsfFRp = ct2;
            this.ivfTYNl = at2;
            this.osx7Pl0E = j10;
            this.dUI84 = str;
        }

        public final String aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final long dUI84() {
            return this.osx7Pl0E;
        }

        public final String eLbhX59K() {
            return this.dUI84;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl) && this.osx7Pl0E == mY3jR.osx7Pl0E && Intrinsics.areEqual(this.dUI84, mY3jR.dUI84);
        }

        public final String eszJ2B0a() {
            return this.ivfTYNl;
        }

        public int hashCode() {
            int iHashCode = (Long.hashCode(this.osx7Pl0E) + ((this.ivfTYNl.hashCode() + ((this.zDWsfFRp.hashCode() + ((this.eLbhX59K.hashCode() + ((this.aXYSYCVY.hashCode() + (this.eszJ2B0a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
            String str = this.dUI84;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String ivfTYNl() {
            return this.eLbhX59K;
        }

        public final String osx7Pl0E() {
            return this.eszJ2B0a;
        }

        public final String zDWsfFRp() {
            return this.aXYSYCVY;
        }

        public String toString() {
            return SMGb.GyEEDJEsxaHXX + this.eszJ2B0a + ", ek=" + this.aXYSYCVY + ", iv=" + this.eLbhX59K + ", ct=" + this.zDWsfFRp + ", at=" + this.ivfTYNl + ", sessionId=" + this.osx7Pl0E + ", debugAesKey=" + this.dUI84 + ")";
        }
    }

    static {
        final Supplier supplier = new Supplier() { // from class: t5.LNd998w
            @Override // java.util.function.Supplier
            public final Object get() {
                return XbU7b.ivfTYNl();
            }
        };
        zDWsfFRp = new ThreadLocal() { // from class: t5.N1vNRFSd
            @Override // java.lang.ThreadLocal
            public /* synthetic */ Object initialValue() {
                return supplier.get();
            }
        };
    }

    public static final Integer ivfTYNl() {
        return 0;
    }

    public final byte[] aXYSYCVY(long j10, String ct2, String iv, String at2) {
        byte[] bArrSendDEvent;
        Intrinsics.checkNotNullParameter(ct2, "ct");
        Intrinsics.checkNotNullParameter(iv, "iv");
        Intrinsics.checkNotNullParameter(at2, "at");
        ThreadLocal threadLocal = zDWsfFRp;
        threadLocal.set(0);
        if (!((RBN) aXYSYCVY).eszJ2B0a()) {
            threadLocal.set(90);
            return null;
        }
        try {
            bArrSendDEvent = aXYSYCVY.sendDEvent(j10, ct2, iv, at2);
        } catch (Throwable th2) {
            zDWsfFRp.set(94);
            th2.getMessage();
            bArrSendDEvent = null;
        }
        if (bArrSendDEvent != null) {
            new String(bArrSendDEvent, Charsets.UTF_8);
            return bArrSendDEvent;
        }
        ThreadLocal threadLocal2 = zDWsfFRp;
        Integer num = (Integer) threadLocal2.get();
        if (num == null || num.intValue() != 94) {
            threadLocal2.set(Integer.valueOf(dUI84()));
        }
        Objects.toString(threadLocal2.get());
        return null;
    }

    public final int dUI84() {
        try {
            return aXYSYCVY.eventStatus();
        } catch (Throwable unused) {
            return 94;
        }
    }

    public final MY3jR eLbhX59K(String audienceName, byte[] inner, String nonce) {
        String strSendEEvent;
        Intrinsics.checkNotNullParameter(audienceName, "audienceName");
        Intrinsics.checkNotNullParameter(inner, "inner");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        ThreadLocal threadLocal = zDWsfFRp;
        threadLocal.set(0);
        if (!((RBN) aXYSYCVY).eszJ2B0a()) {
            threadLocal.set(90);
            return null;
        }
        Integer num = (Integer) eLbhX59K.get(audienceName);
        if (num == null) {
            threadLocal.set(91);
            return null;
        }
        new String(inner, Charsets.UTF_8);
        try {
            strSendEEvent = aXYSYCVY.sendEEvent(num.intValue(), inner, nonce);
        } catch (Throwable th2) {
            zDWsfFRp.set(94);
            th2.getMessage();
            strSendEEvent = null;
        }
        if (strSendEEvent == null) {
            ThreadLocal threadLocal2 = zDWsfFRp;
            Integer num2 = (Integer) threadLocal2.get();
            if (num2 == null || num2.intValue() != 94) {
                threadLocal2.set(Integer.valueOf(dUI84()));
            }
            Objects.toString(threadLocal2.get());
            return null;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) strSendEEvent, new char[]{'\n'}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 6 && listSplit$default.size() != 7) {
            zDWsfFRp.set(92);
            listSplit$default.size();
            return null;
        }
        Long longOrNull = StringsKt.toLongOrNull((String) listSplit$default.get(5));
        if (longOrNull == null) {
            zDWsfFRp.set(93);
            return null;
        }
        zDWsfFRp.set(0);
        return new MY3jR((String) listSplit$default.get(0), (String) listSplit$default.get(1), (String) listSplit$default.get(2), (String) listSplit$default.get(3), (String) listSplit$default.get(4), longOrNull.longValue(), (String) CollectionsKt.getOrNull(listSplit$default, 6));
    }

    public final void oZ7qYn(long j10) {
        if (((RBN) aXYSYCVY).eszJ2B0a()) {
            try {
                aXYSYCVY.flushEvent(j10);
            } catch (Throwable th2) {
                th2.getMessage();
            }
        }
    }

    public final int osx7Pl0E() {
        Object obj = zDWsfFRp.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return ((Number) obj).intValue();
    }

    public final String zDWsfFRp() {
        try {
            ((RBN) aXYSYCVY).getClass();
            return RBN.eszJ2B0a ? aXYSYCVY.gateFailBlob() : "";
        } catch (Throwable unused) {
            return "";
        }
    }
}
