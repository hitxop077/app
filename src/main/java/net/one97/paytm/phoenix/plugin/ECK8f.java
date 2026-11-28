package net.one97.paytm.phoenix.plugin;

import com.google.gson.Gson;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrderList;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class ECK8f extends net.one97.paytm.phoenix.core.AAnYcst {
    public static final MY3jR gmzPK = new MY3jR(null);
    public static final int zYD7SXW6 = 8;
    public Fi.RFQ3AA8 njNibPNp;
    public H5Event vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public enum AAnYcst {
        DEFAULT("default"),
        CACHE("cache_only"),
        NETWORK("network_only"),
        CACHE_AND_REFRESH("cache_and_refresh");

        private final String str;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        public static final MY3jR Companion = new MY3jR(null);

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final AAnYcst eszJ2B0a(String str) {
                if (str != null && str.length() != 0) {
                    for (AAnYcst aAnYcst : AAnYcst.values()) {
                        if (StringsKt.equals(aAnYcst.name(), str, true) || StringsKt.equals(aAnYcst.getStr(), str, true)) {
                            return aAnYcst;
                        }
                    }
                }
                return null;
            }

            public MY3jR() {
            }
        }

        AAnYcst(String str) {
            this.str = str;
        }

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }

        @JvmStatic
        public static final AAnYcst getEnum(String str) {
            return Companion.eszJ2B0a(str);
        }

        public final String getStr() {
            return this.str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class LNd998w implements net.one97.paytm.recharge.AAnYcst.MY3jR {
        public LNd998w() {
        }

        @Override // net.one97.paytm.recharge.AAnYcst.MY3jR
        public void aXYSYCVY(String authErrorResponse) {
            Intrinsics.checkNotNullParameter(authErrorResponse, "authErrorResponse");
            H5Event h5Event = ECK8f.this.vo5p9AUA;
            if (h5Event != null) {
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(ECK8f.this, h5Event, new JSONObject(authErrorResponse), false, 4, null);
            }
        }

        @Override // net.one97.paytm.recharge.AAnYcst.MY3jR
        public void eszJ2B0a(CJRFrequentOrderList list) {
            Intrinsics.checkNotNullParameter(list, "list");
            H5Event h5Event = ECK8f.this.vo5p9AUA;
            if (h5Event != null) {
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(ECK8f.this, h5Event, new JSONObject(new Gson().toJson(list)), false, 4, null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class N1vNRFSd implements net.one97.paytm.recharge.AAnYcst.MY3jR {
        public N1vNRFSd() {
        }

        @Override // net.one97.paytm.recharge.AAnYcst.MY3jR
        public void aXYSYCVY(String authErrorResponse) {
            Intrinsics.checkNotNullParameter(authErrorResponse, "authErrorResponse");
            H5Event h5Event = ECK8f.this.vo5p9AUA;
            if (h5Event != null) {
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(ECK8f.this, h5Event, new JSONObject(authErrorResponse), false, 4, null);
            }
        }

        @Override // net.one97.paytm.recharge.AAnYcst.MY3jR
        public void eszJ2B0a(CJRFrequentOrderList list) {
            Intrinsics.checkNotNullParameter(list, "list");
            H5Event h5Event = ECK8f.this.vo5p9AUA;
            if (h5Event != null) {
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(ECK8f.this, h5Event, new JSONObject(new Gson().toJson(list)), false, 4, null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AAnYcst.values().length];
            try {
                iArr[AAnYcst.CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AAnYcst.DEFAULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AAnYcst.NETWORK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AAnYcst.CACHE_AND_REFRESH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    public ECK8f() {
        super("paytmFetchAllRecents", "paytmFetchRecents");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006d  */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        String strOptString;
        AAnYcst aAnYcstEszJ2B0a;
        String strOptString2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidEvent(event, bridgeContext)) {
            this.njNibPNp = bridgeContext;
            this.vo5p9AUA = event;
            JSONObject params = event.getParams();
            String strOptString3 = "";
            if (params == null || !params.has("verticalName")) {
                strOptString = "";
            } else {
                JSONObject params2 = event.getParams();
                strOptString = params2 != null ? params2.optString("verticalName") : null;
            }
            JSONObject params3 = event.getParams();
            if (params3 != null && params3.has(p497q7.SFMiYa.PAYTYPE_KEY_INSURANCE)) {
                JSONObject params4 = event.getParams();
                strOptString3 = params4 != null ? params4.optString(p497q7.SFMiYa.PAYTYPE_KEY_INSURANCE) : null;
            }
            JSONObject params5 = event.getParams();
            if (params5 == null || (strOptString2 = params5.optString("source")) == null) {
                aAnYcstEszJ2B0a = AAnYcst.DEFAULT;
            } else {
                aAnYcstEszJ2B0a = AAnYcst.Companion.eszJ2B0a(strOptString2);
                if (aAnYcstEszJ2B0a == null) {
                    aAnYcstEszJ2B0a = AAnYcst.DEFAULT;
                }
                if (aAnYcstEszJ2B0a == null) {
                    aAnYcstEszJ2B0a = AAnYcst.DEFAULT;
                }
            }
            JSONObject params6 = event.getParams();
            boolean zOptBoolean = params6 != null ? params6.optBoolean("isRawResponseRequired") : false;
            if (event.getActivity() != null) {
                String bridgeName = event.getBridgeName();
                if (Intrinsics.areEqual(bridgeName, "paytmFetchAllRecents")) {
                    CJRFrequentOrderList cJRFrequentOrderListAXYSYCVY = net.one97.paytm.recharge.AAnYcst.aXYSYCVY(strOptString, strOptString3, zOptBoolean);
                    H5Event h5Event = this.vo5p9AUA;
                    if (h5Event != null) {
                        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, new JSONObject(new Gson().toJson(cJRFrequentOrderListAXYSYCVY)), false, 4, null);
                    }
                } else if (Intrinsics.areEqual(bridgeName, "paytmFetchRecents")) {
                    int i10 = RFQ3AA8.eszJ2B0a[aAnYcstEszJ2B0a.ordinal()];
                    if (i10 == 1) {
                        CJRFrequentOrderList cJRFrequentOrderListAXYSYCVY2 = net.one97.paytm.recharge.AAnYcst.aXYSYCVY(strOptString, strOptString3, zOptBoolean);
                        H5Event h5Event2 = this.vo5p9AUA;
                        if (h5Event2 != null) {
                            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event2, new JSONObject(new Gson().toJson(cJRFrequentOrderListAXYSYCVY2)), false, 4, null);
                        }
                    } else if (i10 == 2) {
                        net.one97.paytm.recharge.AAnYcst.eszJ2B0a(strOptString, strOptString3, new LNd998w(), zOptBoolean);
                    } else if (i10 == 3) {
                        net.one97.paytm.recharge.AAnYcst.zDWsfFRp(strOptString, strOptString3, new N1vNRFSd(), zOptBoolean);
                    } else {
                        if (i10 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        CJRFrequentOrderList cJRFrequentOrderListELbhX59K = net.one97.paytm.recharge.AAnYcst.eLbhX59K(strOptString, strOptString3, zOptBoolean);
                        H5Event h5Event3 = this.vo5p9AUA;
                        if (h5Event3 != null) {
                            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event3, new JSONObject(new Gson().toJson(cJRFrequentOrderListELbhX59K)), false, 4, null);
                        }
                    }
                }
            }
        }
        return true;
    }
}
