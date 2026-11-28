package net.one97.paytm;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public enum JyjRhy {
    WALLET("wallet"),
    GOLD("gold"),
    GOLD_DELIVERY("goldDelivery"),
    PAYTM_FIRST("paytmFirst"),
    INSURANCE(p497q7.SFMiYa.URL_TYPE_INSURANCE),
    CARDS("cards"),
    DEALS("deals"),
    SHOPPING(p497q7.SFMiYa.ORDER_TYPE_SHOPPING),
    IN_STORE("inStore"),
    BILL_PAYMENTS("billPayments"),
    RECHARGE("recharge"),
    BUS("bus"),
    FLIGHTS("flights"),
    TRAINS(p497q7.SFMiYa.CST_HELPLINE_LABEL_TRAINS),
    HOTELS("hotels"),
    TRAVEL_PASS("travelPass"),
    AP("ap"),
    ENTERTAINMENT("entertainment"),
    EVENTS("events"),
    MOVIES("movies"),
    KYC("kyc"),
    FASTTAG("fastTag"),
    CITY_BUS("cityBus"),
    NCMC("ncmc"),
    UNKNOWN("");

    private final String categoryName;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final MY3jR Companion = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[JyjRhy.values().length];
            try {
                iArr[JyjRhy.SHOPPING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JyjRhy eszJ2B0a(String category) {
            Intrinsics.checkNotNullParameter(category, "category");
            for (JyjRhy jyjRhy : JyjRhy.values()) {
                if (StringsKt.contentEquals(jyjRhy.getCategoryName(), category, true)) {
                    return jyjRhy;
                }
            }
            return JyjRhy.UNKNOWN;
        }

        public MY3jR() {
        }
    }

    JyjRhy(String str) {
        this.categoryName = str;
    }

    public static /* synthetic */ String getDeeplink$default(JyjRhy jyjRhy, String str, String str2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDeeplink");
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return jyjRhy.getDeeplink(str, str2);
    }

    public static EnumEntries<JyjRhy> getEntries() {
        return $ENTRIES;
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final String getDeeplink(String orderId, String str) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        if (AAnYcst.eszJ2B0a[ordinal()] != 1) {
            return null;
        }
        if (str != null) {
            return "paytmmall://itemdetails?url=https://cart.paytm.com/v2/myOrders/" + orderId + "/detail?actions=1&item_tracking=1&single_card=true&item_id=" + str;
        }
        return "paytmmp://order_summary?url=https://cart.paytm.com/v1/myorders/" + orderId + "?order_id=" + orderId + "&from=h5";
    }
}
