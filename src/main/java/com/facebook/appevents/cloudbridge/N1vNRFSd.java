package com.facebook.appevents.cloudbridge;

import dwu4u.Gyx10a;
import dwu4u.RkdvoZ;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ExceptionsKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ui8rywy.ItX6BnZf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd {
    public static final Map aXYSYCVY;
    public static final Map eLbhX59K;
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final Map zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public HicDZW aXYSYCVY;
        public Lx1jI eszJ2B0a;

        public AAnYcst(Lx1jI lx1jI, HicDZW field) {
            Intrinsics.checkNotNullParameter(field, "field");
            this.eszJ2B0a = lx1jI;
            this.aXYSYCVY = field;
        }

        public final Lx1jI aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return this.eszJ2B0a == aAnYcst.eszJ2B0a && this.aXYSYCVY == aAnYcst.aXYSYCVY;
        }

        public final HicDZW eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            Lx1jI lx1jI = this.eszJ2B0a;
            return ((lx1jI == null ? 0 : lx1jI.hashCode()) * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "SectionCustomEventFieldMapping(section=" + this.eszJ2B0a + ", field=" + this.aXYSYCVY + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum LNd998w {
        ARRAY,
        BOOL,
        INT;

        public static final MY3jR Companion = new MY3jR(null);

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final LNd998w eszJ2B0a(String rawValue) {
                Intrinsics.checkNotNullParameter(rawValue, "rawValue");
                if (Intrinsics.areEqual(rawValue, com.facebook.appevents.cloudbridge.AAnYcst.EXT_INFO.getRawValue())) {
                    return LNd998w.ARRAY;
                }
                if (Intrinsics.areEqual(rawValue, com.facebook.appevents.cloudbridge.AAnYcst.URL_SCHEMES.getRawValue())) {
                    return LNd998w.ARRAY;
                }
                if (Intrinsics.areEqual(rawValue, VVpVRy.CONTENT_IDS.getRawValue())) {
                    return LNd998w.ARRAY;
                }
                if (Intrinsics.areEqual(rawValue, VVpVRy.CONTENTS.getRawValue())) {
                    return LNd998w.ARRAY;
                }
                if (Intrinsics.areEqual(rawValue, MY3jR.OPTIONS.getRawValue())) {
                    return LNd998w.ARRAY;
                }
                if (Intrinsics.areEqual(rawValue, com.facebook.appevents.cloudbridge.AAnYcst.ADV_TE.getRawValue())) {
                    return LNd998w.BOOL;
                }
                if (Intrinsics.areEqual(rawValue, com.facebook.appevents.cloudbridge.AAnYcst.APP_TE.getRawValue())) {
                    return LNd998w.BOOL;
                }
                if (Intrinsics.areEqual(rawValue, VVpVRy.EVENT_TIME.getRawValue())) {
                    return LNd998w.INT;
                }
                return null;
            }

            public MY3jR() {
            }
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static LNd998w[] valuesCustom() {
            LNd998w[] lNd998wArrValuesCustom = values();
            return (LNd998w[]) Arrays.copyOf(lNd998wArrValuesCustom, lNd998wArrValuesCustom.length);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        OPTIONS("data_processing_options"),
        COUNTRY("data_processing_options_country"),
        STATE("data_processing_options_state");

        public static final C0837MY3jR Companion = new C0837MY3jR(null);
        private final String rawValue;

        /* JADX INFO: renamed from: com.facebook.appevents.cloudbridge.N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0837MY3jR {
            public /* synthetic */ C0837MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final MY3jR eszJ2B0a(String rawValue) {
                Intrinsics.checkNotNullParameter(rawValue, "rawValue");
                for (MY3jR mY3jR : MY3jR.valuesCustom()) {
                    if (Intrinsics.areEqual(mY3jR.getRawValue(), rawValue)) {
                        return mY3jR;
                    }
                }
                return null;
            }

            public C0837MY3jR() {
            }
        }

        MY3jR(String str) {
            this.rawValue = str;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static MY3jR[] valuesCustom() {
            MY3jR[] mY3jRArrValuesCustom = values();
            return (MY3jR[]) Arrays.copyOf(mY3jRArrValuesCustom, mY3jRArrValuesCustom.length);
        }

        public final String getRawValue() {
            return this.rawValue;
        }
    }

    /* JADX INFO: renamed from: com.facebook.appevents.cloudbridge.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C0838N1vNRFSd {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eLbhX59K;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[LNd998w.valuesCustom().length];
            iArr[LNd998w.ARRAY.ordinal()] = 1;
            iArr[LNd998w.BOOL.ordinal()] = 2;
            iArr[LNd998w.INT.ordinal()] = 3;
            eszJ2B0a = iArr;
            int[] iArr2 = new int[Lx1jI.valuesCustom().length];
            iArr2[Lx1jI.APP_DATA.ordinal()] = 1;
            iArr2[Lx1jI.USER_DATA.ordinal()] = 2;
            aXYSYCVY = iArr2;
            int[] iArr3 = new int[com.facebook.appevents.cloudbridge.MY3jR.valuesCustom().length];
            iArr3[com.facebook.appevents.cloudbridge.MY3jR.MOBILE_APP_INSTALL.ordinal()] = 1;
            iArr3[com.facebook.appevents.cloudbridge.MY3jR.CUSTOM.ordinal()] = 2;
            eLbhX59K = iArr3;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public Bv3FS aXYSYCVY;
        public Lx1jI eszJ2B0a;

        public RFQ3AA8(Lx1jI section, Bv3FS bv3FS) {
            Intrinsics.checkNotNullParameter(section, "section");
            this.eszJ2B0a = section;
            this.aXYSYCVY = bv3FS;
        }

        public final Lx1jI aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return this.eszJ2B0a == rfq3aa8.eszJ2B0a && this.aXYSYCVY == rfq3aa8.aXYSYCVY;
        }

        public final Bv3FS eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            Bv3FS bv3FS = this.aXYSYCVY;
            return iHashCode + (bv3FS == null ? 0 : bv3FS.hashCode());
        }

        public String toString() {
            return "SectionFieldMapping(section=" + this.eszJ2B0a + ", field=" + this.aXYSYCVY + ')';
        }
    }

    static {
        com.facebook.appevents.cloudbridge.AAnYcst aAnYcst = com.facebook.appevents.cloudbridge.AAnYcst.ANON_ID;
        Lx1jI lx1jI = Lx1jI.USER_DATA;
        Pair pair = TuplesKt.to(aAnYcst, new RFQ3AA8(lx1jI, Bv3FS.ANON_ID));
        Pair pair2 = TuplesKt.to(com.facebook.appevents.cloudbridge.AAnYcst.APP_USER_ID, new RFQ3AA8(lx1jI, Bv3FS.FB_LOGIN_ID));
        Pair pair3 = TuplesKt.to(com.facebook.appevents.cloudbridge.AAnYcst.ADVERTISER_ID, new RFQ3AA8(lx1jI, Bv3FS.MAD_ID));
        Pair pair4 = TuplesKt.to(com.facebook.appevents.cloudbridge.AAnYcst.PAGE_ID, new RFQ3AA8(lx1jI, Bv3FS.PAGE_ID));
        Pair pair5 = TuplesKt.to(com.facebook.appevents.cloudbridge.AAnYcst.PAGE_SCOPED_USER_ID, new RFQ3AA8(lx1jI, Bv3FS.PAGE_SCOPED_USER_ID));
        com.facebook.appevents.cloudbridge.AAnYcst aAnYcst2 = com.facebook.appevents.cloudbridge.AAnYcst.ADV_TE;
        Lx1jI lx1jI2 = Lx1jI.APP_DATA;
        aXYSYCVY = MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, TuplesKt.to(aAnYcst2, new RFQ3AA8(lx1jI2, Bv3FS.ADV_TE)), TuplesKt.to(com.facebook.appevents.cloudbridge.AAnYcst.APP_TE, new RFQ3AA8(lx1jI2, Bv3FS.APP_TE)), TuplesKt.to(com.facebook.appevents.cloudbridge.AAnYcst.CONSIDER_VIEWS, new RFQ3AA8(lx1jI2, Bv3FS.CONSIDER_VIEWS)), TuplesKt.to(com.facebook.appevents.cloudbridge.AAnYcst.DEVICE_TOKEN, new RFQ3AA8(lx1jI2, Bv3FS.DEVICE_TOKEN)), TuplesKt.to(com.facebook.appevents.cloudbridge.AAnYcst.EXT_INFO, new RFQ3AA8(lx1jI2, Bv3FS.EXT_INFO)), TuplesKt.to(com.facebook.appevents.cloudbridge.AAnYcst.INCLUDE_DWELL_DATA, new RFQ3AA8(lx1jI2, Bv3FS.INCLUDE_DWELL_DATA)), TuplesKt.to(com.facebook.appevents.cloudbridge.AAnYcst.INCLUDE_VIDEO_DATA, new RFQ3AA8(lx1jI2, Bv3FS.INCLUDE_VIDEO_DATA)), TuplesKt.to(com.facebook.appevents.cloudbridge.AAnYcst.INSTALL_REFERRER, new RFQ3AA8(lx1jI2, Bv3FS.INSTALL_REFERRER)), TuplesKt.to(com.facebook.appevents.cloudbridge.AAnYcst.INSTALLER_PACKAGE, new RFQ3AA8(lx1jI2, Bv3FS.INSTALLER_PACKAGE)), TuplesKt.to(com.facebook.appevents.cloudbridge.AAnYcst.RECEIPT_DATA, new RFQ3AA8(lx1jI2, Bv3FS.RECEIPT_DATA)), TuplesKt.to(com.facebook.appevents.cloudbridge.AAnYcst.URL_SCHEMES, new RFQ3AA8(lx1jI2, Bv3FS.URL_SCHEMES)), TuplesKt.to(com.facebook.appevents.cloudbridge.AAnYcst.USER_DATA, new RFQ3AA8(lx1jI, null)));
        Pair pair6 = TuplesKt.to(VVpVRy.EVENT_TIME, new AAnYcst(null, HicDZW.EVENT_TIME));
        Pair pair7 = TuplesKt.to(VVpVRy.EVENT_NAME, new AAnYcst(null, HicDZW.EVENT_NAME));
        VVpVRy vVpVRy = VVpVRy.VALUE_TO_SUM;
        Lx1jI lx1jI3 = Lx1jI.CUSTOM_DATA;
        eLbhX59K = MapsKt.mapOf(pair6, pair7, TuplesKt.to(vVpVRy, new AAnYcst(lx1jI3, HicDZW.VALUE_TO_SUM)), TuplesKt.to(VVpVRy.CONTENT_IDS, new AAnYcst(lx1jI3, HicDZW.CONTENT_IDS)), TuplesKt.to(VVpVRy.CONTENTS, new AAnYcst(lx1jI3, HicDZW.CONTENTS)), TuplesKt.to(VVpVRy.CONTENT_TYPE, new AAnYcst(lx1jI3, HicDZW.CONTENT_TYPE)), TuplesKt.to(VVpVRy.CURRENCY, new AAnYcst(lx1jI3, HicDZW.CURRENCY)), TuplesKt.to(VVpVRy.DESCRIPTION, new AAnYcst(lx1jI3, HicDZW.DESCRIPTION)), TuplesKt.to(VVpVRy.LEVEL, new AAnYcst(lx1jI3, HicDZW.LEVEL)), TuplesKt.to(VVpVRy.MAX_RATING_VALUE, new AAnYcst(lx1jI3, HicDZW.MAX_RATING_VALUE)), TuplesKt.to(VVpVRy.NUM_ITEMS, new AAnYcst(lx1jI3, HicDZW.NUM_ITEMS)), TuplesKt.to(VVpVRy.PAYMENT_INFO_AVAILABLE, new AAnYcst(lx1jI3, HicDZW.PAYMENT_INFO_AVAILABLE)), TuplesKt.to(VVpVRy.REGISTRATION_METHOD, new AAnYcst(lx1jI3, HicDZW.REGISTRATION_METHOD)), TuplesKt.to(VVpVRy.SEARCH_STRING, new AAnYcst(lx1jI3, HicDZW.SEARCH_STRING)), TuplesKt.to(VVpVRy.SUCCESS, new AAnYcst(lx1jI3, HicDZW.SUCCESS)), TuplesKt.to(VVpVRy.ORDER_ID, new AAnYcst(lx1jI3, HicDZW.ORDER_ID)), TuplesKt.to(VVpVRy.AD_TYPE, new AAnYcst(lx1jI3, HicDZW.AD_TYPE)));
        zDWsfFRp = MapsKt.mapOf(TuplesKt.to("fb_mobile_achievement_unlocked", JQAVH.UNLOCKED_ACHIEVEMENT), TuplesKt.to("fb_mobile_activate_app", JQAVH.ACTIVATED_APP), TuplesKt.to("fb_mobile_add_payment_info", JQAVH.ADDED_PAYMENT_INFO), TuplesKt.to("fb_mobile_add_to_cart", JQAVH.ADDED_TO_CART), TuplesKt.to("fb_mobile_add_to_wishlist", JQAVH.ADDED_TO_WISHLIST), TuplesKt.to("fb_mobile_complete_registration", JQAVH.COMPLETED_REGISTRATION), TuplesKt.to("fb_mobile_content_view", JQAVH.VIEWED_CONTENT), TuplesKt.to("fb_mobile_initiated_checkout", JQAVH.INITIATED_CHECKOUT), TuplesKt.to("fb_mobile_level_achieved", JQAVH.ACHIEVED_LEVEL), TuplesKt.to("fb_mobile_purchase", JQAVH.PURCHASED), TuplesKt.to("fb_mobile_rate", JQAVH.RATED), TuplesKt.to("fb_mobile_search", JQAVH.SEARCHED), TuplesKt.to("fb_mobile_spent_credits", JQAVH.SPENT_CREDITS), TuplesKt.to("fb_mobile_tutorial_completion", JQAVH.COMPLETED_TUTORIAL));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.Map] */
    public static final Object q1ORKN(String field, Object value) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(value, "value");
        LNd998w lNd998wEszJ2B0a = LNd998w.Companion.eszJ2B0a(field);
        String str = value instanceof String ? (String) value : null;
        if (lNd998wEszJ2B0a == null || str == null) {
            return value;
        }
        int i10 = C0838N1vNRFSd.eszJ2B0a[lNd998wEszJ2B0a.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    return StringsKt.toIntOrNull(value.toString());
                }
                throw new NoWhenBranchMatchedException();
            }
            Integer intOrNull = StringsKt.toIntOrNull(str.toString());
            if (intOrNull != null) {
                return Boolean.valueOf(intOrNull.intValue() != 0);
            }
            return null;
        }
        try {
            RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
            List<??> listUTIfLNK0 = RkdvoZ.uTIfLNK0(new JSONArray(str));
            ArrayList arrayList = new ArrayList();
            for (?? UTIfLNK0 : listUTIfLNK0) {
                try {
                    try {
                        RkdvoZ rkdvoZ2 = RkdvoZ.eszJ2B0a;
                        UTIfLNK0 = RkdvoZ.uYRSwDm(new JSONObject((String) UTIfLNK0));
                    } catch (JSONException unused) {
                        RkdvoZ rkdvoZ3 = RkdvoZ.eszJ2B0a;
                        UTIfLNK0 = RkdvoZ.uTIfLNK0(new JSONArray((String) UTIfLNK0));
                    }
                } catch (JSONException unused2) {
                }
                arrayList.add(UTIfLNK0);
            }
            return arrayList;
        } catch (JSONException e10) {
            Gyx10a.ivfTYNl.eLbhX59K(ItX6BnZf.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", value, e10);
            return Unit.INSTANCE;
        }
    }

    public static final ArrayList qLLw0g(String appEvents) {
        Intrinsics.checkNotNullParameter(appEvents, "appEvents");
        ArrayList<Map> arrayList = new ArrayList();
        try {
            RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
            for (String str : RkdvoZ.uTIfLNK0(new JSONArray(appEvents))) {
                RkdvoZ rkdvoZ2 = RkdvoZ.eszJ2B0a;
                arrayList.add(RkdvoZ.uYRSwDm(new JSONObject(str)));
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Map map : arrayList) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (String str2 : map.keySet()) {
                    VVpVRy vVpVRyEszJ2B0a = VVpVRy.Companion.eszJ2B0a(str2);
                    AAnYcst aAnYcst = (AAnYcst) eLbhX59K.get(vVpVRyEszJ2B0a);
                    if (vVpVRyEszJ2B0a != null && aAnYcst != null) {
                        Lx1jI lx1jIAXYSYCVY = aAnYcst.aXYSYCVY();
                        if (lx1jIAXYSYCVY == null) {
                            try {
                                String rawValue = aAnYcst.eszJ2B0a().getRawValue();
                                if (vVpVRyEszJ2B0a == VVpVRy.EVENT_NAME && ((String) map.get(str2)) != null) {
                                    N1vNRFSd n1vNRFSd = eszJ2B0a;
                                    Object obj = map.get(str2);
                                    if (obj == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                    }
                                    linkedHashMap2.put(rawValue, n1vNRFSd.zPJpxWz((String) obj));
                                } else if (vVpVRyEszJ2B0a == VVpVRy.EVENT_TIME && ((Integer) map.get(str2)) != null) {
                                    Object obj2 = map.get(str2);
                                    if (obj2 == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
                                    }
                                    Object objQ1ORKN = q1ORKN(str2, obj2);
                                    if (objQ1ORKN == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
                                    }
                                    linkedHashMap2.put(rawValue, objQ1ORKN);
                                }
                            } catch (ClassCastException e10) {
                                Gyx10a.ivfTYNl.eLbhX59K(ItX6BnZf.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents ClassCastException: \n %s ", ExceptionsKt.stackTraceToString(e10));
                            }
                        } else if (lx1jIAXYSYCVY == Lx1jI.CUSTOM_DATA) {
                            String rawValue2 = aAnYcst.eszJ2B0a().getRawValue();
                            Object obj3 = map.get(str2);
                            if (obj3 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
                            }
                            Object objQ1ORKN2 = q1ORKN(str2, obj3);
                            if (objQ1ORKN2 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
                            }
                            linkedHashMap.put(rawValue2, objQ1ORKN2);
                        } else {
                            continue;
                        }
                    }
                }
                if (!linkedHashMap.isEmpty()) {
                    linkedHashMap2.put(Lx1jI.CUSTOM_DATA.getRawValue(), linkedHashMap);
                }
                arrayList2.add(linkedHashMap2);
            }
            return arrayList2;
        } catch (JSONException e11) {
            Gyx10a.ivfTYNl.eLbhX59K(ItX6BnZf.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", appEvents, e11);
            return null;
        }
    }

    public final List aXYSYCVY(Map map, List list) {
        if (list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Map map2 = (Map) it2.next();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(map);
            linkedHashMap.putAll(map2);
            arrayList.add(linkedHashMap);
        }
        return arrayList;
    }

    public final void dUI84(Map userData, Map appData, com.facebook.appevents.cloudbridge.AAnYcst field, Object value) {
        Intrinsics.checkNotNullParameter(userData, "userData");
        Intrinsics.checkNotNullParameter(appData, "appData");
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(value, "value");
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) aXYSYCVY.get(field);
        if (rfq3aa8 == null) {
            return;
        }
        int i10 = C0838N1vNRFSd.aXYSYCVY[rfq3aa8.aXYSYCVY().ordinal()];
        if (i10 == 1) {
            oZ7qYn(appData, field, value);
        } else {
            if (i10 != 2) {
                return;
            }
            rjljd6i(userData, field, value);
        }
    }

    public final List eLbhX59K(Map map, Object obj) {
        if (obj == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        linkedHashMap.put(HicDZW.EVENT_NAME.getRawValue(), SFMiYa.MOBILE_APP_INSTALL.getRawValue());
        linkedHashMap.put(HicDZW.EVENT_TIME.getRawValue(), obj);
        return CollectionsKt.listOf(linkedHashMap);
    }

    public final List eszJ2B0a(com.facebook.appevents.cloudbridge.MY3jR eventType, Map userData, Map appData, Map restOfData, List customEvents, Object obj) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(userData, "userData");
        Intrinsics.checkNotNullParameter(appData, "appData");
        Intrinsics.checkNotNullParameter(restOfData, "restOfData");
        Intrinsics.checkNotNullParameter(customEvents, "customEvents");
        Map mapZDWsfFRp = zDWsfFRp(userData, appData, restOfData);
        int i10 = C0838N1vNRFSd.eLbhX59K[eventType.ordinal()];
        if (i10 == 1) {
            return eLbhX59K(mapZDWsfFRp, obj);
        }
        if (i10 != 2) {
            return null;
        }
        return aXYSYCVY(mapZDWsfFRp, customEvents);
    }

    public final List ivfTYNl(Map parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        com.facebook.appevents.cloudbridge.MY3jR mY3jROsx7Pl0E = osx7Pl0E(parameters, linkedHashMap, linkedHashMap2, arrayList, linkedHashMap3);
        if (mY3jROsx7Pl0E == com.facebook.appevents.cloudbridge.MY3jR.OTHER) {
            return null;
        }
        return eszJ2B0a(mY3jROsx7Pl0E, linkedHashMap, linkedHashMap2, linkedHashMap3, arrayList, parameters.get(SFMiYa.INSTALL_EVENT_TIME.getRawValue()));
    }

    public final void oZ7qYn(Map map, com.facebook.appevents.cloudbridge.AAnYcst aAnYcst, Object obj) {
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) aXYSYCVY.get(aAnYcst);
        Bv3FS bv3FSEszJ2B0a = rfq3aa8 == null ? null : rfq3aa8.eszJ2B0a();
        if (bv3FSEszJ2B0a == null) {
            return;
        }
        map.put(bv3FSEszJ2B0a.getRawValue(), obj);
    }

    public final com.facebook.appevents.cloudbridge.MY3jR osx7Pl0E(Map map, Map map2, Map map3, ArrayList arrayList, Map map4) {
        Object obj = map.get(SFMiYa.EVENT.getRawValue());
        com.facebook.appevents.cloudbridge.MY3jR.C0836MY3jR c0836MY3jR = com.facebook.appevents.cloudbridge.MY3jR.Companion;
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        com.facebook.appevents.cloudbridge.MY3jR mY3jREszJ2B0a = c0836MY3jR.eszJ2B0a((String) obj);
        if (mY3jREszJ2B0a != com.facebook.appevents.cloudbridge.MY3jR.OTHER) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                com.facebook.appevents.cloudbridge.AAnYcst aAnYcstEszJ2B0a = com.facebook.appevents.cloudbridge.AAnYcst.Companion.eszJ2B0a(str);
                if (aAnYcstEszJ2B0a != null) {
                    eszJ2B0a.dUI84(map2, map3, aAnYcstEszJ2B0a, value);
                } else {
                    boolean zAreEqual = Intrinsics.areEqual(str, Lx1jI.CUSTOM_EVENTS.getRawValue());
                    boolean z10 = value instanceof String;
                    if (mY3jREszJ2B0a == com.facebook.appevents.cloudbridge.MY3jR.CUSTOM && zAreEqual && z10) {
                        ArrayList arrayListQLLw0g = qLLw0g((String) value);
                        if (arrayListQLLw0g != null) {
                            arrayList.addAll(arrayListQLLw0g);
                        }
                    } else if (MY3jR.Companion.eszJ2B0a(str) != null) {
                        map4.put(str, value);
                    }
                }
            }
        }
        return mY3jREszJ2B0a;
    }

    public final void rjljd6i(Map map, com.facebook.appevents.cloudbridge.AAnYcst aAnYcst, Object obj) {
        if (aAnYcst == com.facebook.appevents.cloudbridge.AAnYcst.USER_DATA) {
            try {
                RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
                map.putAll(RkdvoZ.uYRSwDm(new JSONObject((String) obj)));
                return;
            } catch (JSONException e10) {
                Gyx10a.ivfTYNl.eLbhX59K(ItX6BnZf.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", obj, e10);
                return;
            }
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) aXYSYCVY.get(aAnYcst);
        Bv3FS bv3FSEszJ2B0a = rfq3aa8 == null ? null : rfq3aa8.eszJ2B0a();
        if (bv3FSEszJ2B0a == null) {
            return;
        }
        map.put(bv3FSEszJ2B0a.getRawValue(), obj);
    }

    public final Map zDWsfFRp(Map userData, Map appData, Map restOfData) {
        Intrinsics.checkNotNullParameter(userData, "userData");
        Intrinsics.checkNotNullParameter(appData, "appData");
        Intrinsics.checkNotNullParameter(restOfData, "restOfData");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(SFMiYa.ACTION_SOURCE.getRawValue(), SFMiYa.APP.getRawValue());
        linkedHashMap.put(Lx1jI.USER_DATA.getRawValue(), userData);
        linkedHashMap.put(Lx1jI.APP_DATA.getRawValue(), appData);
        linkedHashMap.putAll(restOfData);
        return linkedHashMap;
    }

    public final String zPJpxWz(String str) {
        Map map = zDWsfFRp;
        if (!map.containsKey(str)) {
            return str;
        }
        JQAVH jqavh = (JQAVH) map.get(str);
        return jqavh == null ? "" : jqavh.getRawValue();
    }
}
