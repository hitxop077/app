package Jf;

import Vn.Bak36;
import Vn.PYiNAdIe;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class PGzD6265 {
    public static final PGzD6265 eszJ2B0a = new PGzD6265();

    public final MY3jR aXYSYCVY(AfGFIA.AAnYcst snap, Long l10) {
        Intrinsics.checkNotNullParameter(snap, "snap");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put(2, snap.oyaOvpOs());
        mapCreateMapBuilder.put(4, eszJ2B0a.zDWsfFRp(snap));
        String strZDWsfFRp = snap.zDWsfFRp();
        if (strZDWsfFRp != null) {
            if (StringsKt.isBlank(strZDWsfFRp)) {
                strZDWsfFRp = null;
            }
            if (strZDWsfFRp != null) {
                mapCreateMapBuilder.put(6, strZDWsfFRp);
            }
        }
        return new MY3jR(MapsKt.build(mapCreateMapBuilder), l10 != null ? l10.toString() : null, null, null, 12, null);
    }

    public final List dUI84(AfGFIA.AAnYcst aAnYcst) {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (!aAnYcst.yxejkub()) {
            listCreateListBuilder.add("sse_not_received");
        }
        if (!aAnYcst.oZ7qYn()) {
            listCreateListBuilder.add("checkstatus_not_received");
        }
        if (aAnYcst.zPJpxWz() == null) {
            listCreateListBuilder.add("full_not_received");
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    public final MY3jR eLbhX59K(AfGFIA.AAnYcst snap, Long l10, Long l11, String sseAlreadyDelivered) {
        Intrinsics.checkNotNullParameter(snap, "snap");
        Intrinsics.checkNotNullParameter(sseAlreadyDelivered, "sseAlreadyDelivered");
        String strN84TFkA9 = snap.n84TFkA9();
        if (strN84TFkA9 == null) {
            strN84TFkA9 = "";
        }
        Pair pair = TuplesKt.to(2, strN84TFkA9);
        Pair pair2 = TuplesKt.to(3, snap.oyaOvpOs());
        Pair pair3 = TuplesKt.to(4, zDWsfFRp(snap));
        Pair pair4 = TuplesKt.to(5, String.valueOf(snap.osx7Pl0E()));
        String strZDWsfFRp = snap.zDWsfFRp();
        return new MY3jR(MapsKt.mapOf(pair, pair2, pair3, pair4, TuplesKt.to(6, strZDWsfFRp != null ? strZDWsfFRp : "")), l10 != null ? l10.toString() : null, l11 != null ? l11.toString() : null, sseAlreadyDelivered);
    }

    public final AnalyticsEventBuilder eszJ2B0a(AnalyticsEventBuilder builder, MY3jR slots) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(slots, "slots");
        for (Map.Entry entry : slots.eszJ2B0a().entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            String str = (String) entry.getValue();
            if (!StringsKt.isBlank(str)) {
                builder = builder.label(iIntValue, str);
            }
        }
        String strAXYSYCVY = slots.aXYSYCVY();
        if (strAXYSYCVY != null) {
            if (StringsKt.isBlank(strAXYSYCVY)) {
                strAXYSYCVY = null;
            }
            if (strAXYSYCVY != null) {
                builder = builder.value(strAXYSYCVY);
            }
        }
        String strELbhX59K = slots.eLbhX59K();
        if (strELbhX59K != null) {
            if (StringsKt.isBlank(strELbhX59K)) {
                strELbhX59K = null;
            }
            if (strELbhX59K != null) {
                builder = builder.addEvent(Bak36.eszJ2B0a.rtsRj(), strELbhX59K);
            }
        }
        String strZDWsfFRp = slots.zDWsfFRp();
        if (strZDWsfFRp == null) {
            return builder;
        }
        String str2 = StringsKt.isBlank(strZDWsfFRp) ? null : strZDWsfFRp;
        return str2 != null ? builder.addEvent(Bak36.eszJ2B0a.oyaOvpOs(), str2) : builder;
    }

    public final String ivfTYNl(AfGFIA.AAnYcst aAnYcst) {
        return IMpOqqn.eszJ2B0a.eszJ2B0a(aAnYcst.bsO5Vo());
    }

    public final MY3jR oZ7qYn(AfGFIA.AAnYcst snap) {
        Intrinsics.checkNotNullParameter(snap, "snap");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put(1, IMpOqqn.eszJ2B0a.aXYSYCVY(snap.sMxPLer()));
        mapCreateMapBuilder.put(2, snap.oyaOvpOs());
        mapCreateMapBuilder.put(3, eszJ2B0a.zDWsfFRp(snap));
        String strZDWsfFRp = snap.zDWsfFRp();
        if (strZDWsfFRp != null) {
            if (StringsKt.isBlank(strZDWsfFRp)) {
                strZDWsfFRp = null;
            }
            if (strZDWsfFRp != null) {
                mapCreateMapBuilder.put(4, strZDWsfFRp);
            }
        }
        return new MY3jR(MapsKt.build(mapCreateMapBuilder), null, null, null, 14, null);
    }

    public final String osx7Pl0E(Long l10, Long l11) {
        if (l10 == null || l11 == null) {
            return null;
        }
        return String.valueOf(RangesKt.coerceAtLeast(l10.longValue() - l11.longValue(), 0L));
    }

    public final MY3jR q1ORKN(AfGFIA.AAnYcst snap, String str, String str2) {
        Intrinsics.checkNotNullParameter(snap, "snap");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        if (str == null) {
            str = "";
        }
        mapCreateMapBuilder.put(1, str);
        mapCreateMapBuilder.put(2, snap.oyaOvpOs());
        String strZDWsfFRp = snap.zDWsfFRp();
        if (strZDWsfFRp != null) {
            if (StringsKt.isBlank(strZDWsfFRp)) {
                strZDWsfFRp = null;
            }
            if (strZDWsfFRp != null) {
            }
        }
        mapCreateMapBuilder.put(4, eszJ2B0a.zDWsfFRp(snap));
        return new MY3jR(MapsKt.build(mapCreateMapBuilder), null, (str2 == null || StringsKt.isBlank(str2)) ? null : str2, null, 10, null);
    }

    public final MY3jR qLLw0g(AfGFIA.AAnYcst snap, Long l10, Long l11) {
        Intrinsics.checkNotNullParameter(snap, "snap");
        String strN84TFkA9 = snap.n84TFkA9();
        if (strN84TFkA9 == null) {
            strN84TFkA9 = "";
        }
        Pair pair = TuplesKt.to(1, strN84TFkA9);
        Pair pair2 = TuplesKt.to(2, ivfTYNl(snap));
        Pair pair3 = TuplesKt.to(3, zDWsfFRp(snap));
        String strZDWsfFRp = snap.zDWsfFRp();
        return new MY3jR(MapsKt.mapOf(pair, pair2, pair3, TuplesKt.to(4, strZDWsfFRp != null ? strZDWsfFRp : "")), l10 != null ? l10.toString() : null, l11 != null ? l11.toString() : null, null, 8, null);
    }

    public final MY3jR rjljd6i(AfGFIA.AAnYcst snap) {
        Intrinsics.checkNotNullParameter(snap, "snap");
        Integer numSMxPLer = snap.sMxPLer();
        if (numSMxPLer == null) {
            throw new IllegalStateException("sse_event_enrich requires within_animation_window to be set before emit");
        }
        int iIntValue = numSMxPLer.intValue();
        Pair pair = TuplesKt.to(1, snap.oyaOvpOs());
        Pair pair2 = TuplesKt.to(3, zDWsfFRp(snap));
        String strZDWsfFRp = snap.zDWsfFRp();
        if (strZDWsfFRp == null) {
            strZDWsfFRp = "";
        }
        return new MY3jR(MapsKt.mapOf(pair, pair2, TuplesKt.to(4, strZDWsfFRp)), null, null, String.valueOf(iIntValue), 6, null);
    }

    public final MY3jR uTIfLNK0(AfGFIA.AAnYcst snap) {
        Intrinsics.checkNotNullParameter(snap, "snap");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put(1, snap.oyaOvpOs());
        mapCreateMapBuilder.put(2, eszJ2B0a.zDWsfFRp(snap));
        String strZDWsfFRp = snap.zDWsfFRp();
        if (strZDWsfFRp != null) {
            if (StringsKt.isBlank(strZDWsfFRp)) {
                strZDWsfFRp = null;
            }
            if (strZDWsfFRp != null) {
                mapCreateMapBuilder.put(3, strZDWsfFRp);
            }
        }
        return new MY3jR(MapsKt.build(mapCreateMapBuilder), null, null, null, 14, null);
    }

    public final MY3jR uYRSwDm(AfGFIA.AAnYcst snap) {
        Intrinsics.checkNotNullParameter(snap, "snap");
        String strBsO5Vo = snap.bsO5Vo();
        PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
        boolean zAreEqual = Intrinsics.areEqual(strBsO5Vo, pYiNAdIe.nIFKgj6());
        boolean zAreEqual2 = Intrinsics.areEqual(snap.bsO5Vo(), pYiNAdIe.qUyc9v());
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        String strBsO5Vo2 = snap.bsO5Vo();
        if (strBsO5Vo2 == null) {
            strBsO5Vo2 = "";
        }
        mapCreateMapBuilder.put(1, strBsO5Vo2);
        String strN84TFkA9 = snap.n84TFkA9();
        mapCreateMapBuilder.put(2, strN84TFkA9 != null ? strN84TFkA9 : "");
        mapCreateMapBuilder.put(3, snap.oyaOvpOs());
        String strZDWsfFRp = snap.zDWsfFRp();
        if (strZDWsfFRp != null) {
            if (StringsKt.isBlank(strZDWsfFRp)) {
                strZDWsfFRp = null;
            }
            if (strZDWsfFRp != null) {
            }
        }
        mapCreateMapBuilder.put(5, IMpOqqn.eszJ2B0a.aXYSYCVY(snap.sMxPLer()));
        List listDUI84 = eszJ2B0a.dUI84(snap);
        if (listDUI84.isEmpty()) {
            listDUI84 = null;
        }
        if (listDUI84 != null) {
            mapCreateMapBuilder.put(6, CollectionsKt.joinToString$default(listDUI84, ",", null, null, 0, null, null, 62, null));
        }
        return new MY3jR(MapsKt.build(mapCreateMapBuilder), zAreEqual ? osx7Pl0E(snap.dUI84(), snap.uYRSwDm()) : null, osx7Pl0E(snap.zPJpxWz(), snap.uYRSwDm()), zAreEqual2 ? osx7Pl0E(snap.uYRSwDm(), snap.dUI84()) : null);
    }

    public final MY3jR yxejkub(AfGFIA.AAnYcst snap) {
        Intrinsics.checkNotNullParameter(snap, "snap");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put(1, snap.oyaOvpOs());
        mapCreateMapBuilder.put(2, eszJ2B0a.zDWsfFRp(snap));
        String strZDWsfFRp = snap.zDWsfFRp();
        if (strZDWsfFRp != null) {
            if (StringsKt.isBlank(strZDWsfFRp)) {
                strZDWsfFRp = null;
            }
            if (strZDWsfFRp != null) {
                mapCreateMapBuilder.put(3, strZDWsfFRp);
            }
        }
        return new MY3jR(MapsKt.build(mapCreateMapBuilder), null, null, null, 14, null);
    }

    public final String zDWsfFRp(AfGFIA.AAnYcst aAnYcst) {
        return aAnYcst.eszJ2B0a() ? PYiNAdIe.eszJ2B0a.fXes1Jl() : PYiNAdIe.eszJ2B0a.x9HKE();
    }

    public final MY3jR zPJpxWz(AfGFIA.AAnYcst snap) {
        Intrinsics.checkNotNullParameter(snap, "snap");
        String strN84TFkA9 = snap.n84TFkA9();
        if (strN84TFkA9 == null) {
            strN84TFkA9 = "";
        }
        return new MY3jR(MapsKt.mapOf(TuplesKt.to(1, strN84TFkA9), TuplesKt.to(2, snap.oyaOvpOs()), TuplesKt.to(4, zDWsfFRp(snap))), null, null, null, 14, null);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final Map eszJ2B0a;
        public final String zDWsfFRp;

        public MY3jR(Map labels, String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(labels, "labels");
            this.eszJ2B0a = labels;
            this.aXYSYCVY = str;
            this.eLbhX59K = str2;
            this.zDWsfFRp = str3;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final String eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp);
        }

        public final Map eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            String str = this.aXYSYCVY;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.eLbhX59K;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.zDWsfFRp;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "Slots(labels=" + this.eszJ2B0a + ", value1=" + this.aXYSYCVY + ", value2=" + this.eLbhX59K + ", value3=" + this.zDWsfFRp + ")";
        }

        public final String zDWsfFRp() {
            return this.zDWsfFRp;
        }

        public /* synthetic */ MY3jR(Map map, String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? MapsKt.emptyMap() : map, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3);
        }
    }
}
