package S2;

import Ac.RFQ3AA8;
import android.util.LruCache;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public String dUI84;
    public boolean qLLw0g;
    public int zPJpxWz;
    public final Set eszJ2B0a = new LinkedHashSet();
    public Map aXYSYCVY = new LinkedHashMap();
    public final Map eLbhX59K = new LinkedHashMap();
    public final LruCache zDWsfFRp = new LruCache(5);
    public final LruCache ivfTYNl = new LruCache(1);
    public final LruCache osx7Pl0E = new LruCache(1);
    public boolean oZ7qYn = true;
    public String rjljd6i = RFQ3AA8.GTM_EVENT_USER_TYPE_OLD;

    /* JADX INFO: renamed from: S2.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static abstract class AbstractC0177MY3jR {

        /* JADX INFO: renamed from: S2.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0178MY3jR extends AbstractC0177MY3jR {
            public final String aXYSYCVY;
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0178MY3jR(String txnId, String status) {
                super(null);
                Intrinsics.checkNotNullParameter(txnId, "txnId");
                Intrinsics.checkNotNullParameter(status, "status");
                this.eszJ2B0a = txnId;
                this.aXYSYCVY = status;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0178MY3jR)) {
                    return false;
                }
                C0178MY3jR c0178MY3jR = (C0178MY3jR) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, c0178MY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, c0178MY3jR.aXYSYCVY);
            }

            public int hashCode() {
                return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "TxnApiCalledFor(txnId=" + this.eszJ2B0a + ", status=" + this.aXYSYCVY + ")";
            }
        }

        public /* synthetic */ AbstractC0177MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC0177MY3jR() {
        }
    }

    public final Pair aXYSYCVY(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return (Pair) this.aXYSYCVY.get(str);
    }

    public final boolean dUI84(String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        return this.eLbhX59K.get(phoneNumber) != null;
    }

    public final int eLbhX59K() {
        return this.zPJpxWz;
    }

    public final LruCache eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public final LruCache ivfTYNl() {
        return this.ivfTYNl;
    }

    public final void mTWLV(boolean z10) {
        this.oZ7qYn = z10;
    }

    public final boolean oZ7qYn(AbstractC0177MY3jR task) {
        Intrinsics.checkNotNullParameter(task, "task");
        return this.eszJ2B0a.contains(task);
    }

    public final LruCache osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public final void q1ORKN(String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        this.eLbhX59K.put(phoneNumber, Unit.INSTANCE);
    }

    public final void qLLw0g(String str) {
        this.dUI84 = str;
    }

    public final void rJCQt16(AbstractC0177MY3jR task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.eszJ2B0a.add(task);
    }

    public final void rjljd6i() {
        this.eszJ2B0a.clear();
        this.zPJpxWz = 0;
    }

    public final void uTIfLNK0(String splitId, String channelUrl, String messageId) {
        Intrinsics.checkNotNullParameter(splitId, "splitId");
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        this.aXYSYCVY.clear();
        this.aXYSYCVY.put(splitId, new Pair(channelUrl, messageId));
    }

    public final void uYRSwDm(boolean z10) {
        this.rjljd6i = z10 ? RFQ3AA8.GTM_EVENT_USER_TYPE_NEW : RFQ3AA8.GTM_EVENT_USER_TYPE_OLD;
    }

    public final void yxejkub(boolean z10) {
        this.qLLw0g = z10;
    }

    public final boolean zDWsfFRp() {
        return this.qLLw0g;
    }

    public final void zPJpxWz() {
        this.zPJpxWz++;
    }
}
