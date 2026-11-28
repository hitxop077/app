package p497q7;

import Z1.RXa.UMYqOM;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'PPB_ICA' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class U080F {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ U080F[] $VALUES;
    public static final U080F CB_CACHE_PREF;
    public static final MY3jR Companion;
    public static final U080F FAST_TAG_PREF_KEY;
    public static final U080F FD_FIRST_TIME_TRACK;
    public static final U080F FEED;
    public static final U080F IN_APP_UPDATE;
    public static final U080F KYC_SHARED_PREF;
    public static final U080F LAUNCH;
    public static final U080F METRO_PREF;
    public static final U080F ML_PARSER_PERSISTENT;
    public static final U080F NCMC_PREF_KEY;
    public static final U080F OLD_APP_PREF;
    public static final U080F PAYTM_MONEY_PREF_KEY;
    public static final U080F PPB_ICA;
    public static final U080F PREFERENCE_FILE_KEY;
    public static final U080F PREF_APP_MANAGER;
    public static final U080F PREF_KEY_USER_NOT_VERIFIED;
    public static final U080F PREF_NAME;
    public static final U080F PREF_NEARBY_CITY_STORE_FRONT;
    public static final U080F SMS_SDK_PREF;
    public static final U080F TASK_PILOT_PREF_KEY;
    public static final U080F TRAIN_HOME_PNR_NO_PREF;
    public static final U080F TRAIN_LS_HOME_RECENT_SEARCHED_PREF;
    public static final U080F TRAIN_LS_RECENT_SEARCHED_LIST_PREF;
    public static final U080F TRAIN_MOST_PREF_KEY;
    public static final U080F TRAIN_PNR_RECENT_SEARCHED_LIST_PREF;
    public static final U080F TRAIN_SEARCH_MOST_PREF_KEY;
    public static final U080F TRAIN_SEARCH_NOTIFICATION_SHARED;
    public static final U080F WALLET_KYC_PREF_KEY;
    private final String prefname;
    private final CJRCommonNetworkCall.VerticalId verticalID;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final U080F eszJ2B0a(String prefName) {
            Intrinsics.checkNotNullParameter(prefName, "prefName");
            for (U080F u080f : U080F.values()) {
                if (Intrinsics.areEqual(u080f.getPrefname(), prefName)) {
                    return u080f;
                }
            }
            return null;
        }

        public MY3jR() {
        }
    }

    private static final /* synthetic */ U080F[] $values() {
        return new U080F[]{PPB_ICA, PREF_NEARBY_CITY_STORE_FRONT, FD_FIRST_TIME_TRACK, CB_CACHE_PREF, PREF_APP_MANAGER, METRO_PREF, KYC_SHARED_PREF, SMS_SDK_PREF, FEED, PREF_NAME, IN_APP_UPDATE, PREFERENCE_FILE_KEY, PREF_KEY_USER_NOT_VERIFIED, OLD_APP_PREF, LAUNCH, TRAIN_LS_HOME_RECENT_SEARCHED_PREF, TRAIN_SEARCH_NOTIFICATION_SHARED, TRAIN_HOME_PNR_NO_PREF, TRAIN_PNR_RECENT_SEARCHED_LIST_PREF, TRAIN_MOST_PREF_KEY, TRAIN_LS_RECENT_SEARCHED_LIST_PREF, TRAIN_SEARCH_MOST_PREF_KEY, PAYTM_MONEY_PREF_KEY, FAST_TAG_PREF_KEY, NCMC_PREF_KEY, WALLET_KYC_PREF_KEY, TASK_PILOT_PREF_KEY, ML_PARSER_PERSISTENT};
    }

    private U080F(String str, int i10, CJRCommonNetworkCall.VerticalId verticalId, String str2) {
        super(str, i10);
        this.verticalID = verticalId;
        this.prefname = str2;
    }

    public static EnumEntries<U080F> getEntries() {
        return $ENTRIES;
    }

    public static U080F valueOf(String str) {
        return (U080F) Enum.valueOf(U080F.class, str);
    }

    public static U080F[] values() {
        return (U080F[]) $VALUES.clone();
    }

    public final String getPrefname() {
        return this.prefname;
    }

    public final CJRCommonNetworkCall.VerticalId getVerticalID() {
        return this.verticalID;
    }

    static {
        CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.PAYMENTSBANK;
        PPB_ICA = new U080F("PPB_ICA", 0, verticalId, "ppb_ica");
        PREF_NEARBY_CITY_STORE_FRONT = new U080F("PREF_NEARBY_CITY_STORE_FRONT", 1, verticalId, SFMiYa.PREF_NEARBY_CITY_STORE_FRONT);
        FD_FIRST_TIME_TRACK = new U080F("FD_FIRST_TIME_TRACK", 2, verticalId, "fd_first_time_track_file");
        CB_CACHE_PREF = new U080F("CB_CACHE_PREF", 3, verticalId, "CB_CACHE_PREF");
        PREF_APP_MANAGER = new U080F("PREF_APP_MANAGER", 4, CJRCommonNetworkCall.VerticalId.APP_MANAGER, "appManager");
        METRO_PREF = new U080F("METRO_PREF", 5, CJRCommonNetworkCall.VerticalId.RECHARGES, "metro_prefs");
        KYC_SHARED_PREF = new U080F("KYC_SHARED_PREF", 6, CJRCommonNetworkCall.VerticalId.KYC, "kycSharedPref");
        SMS_SDK_PREF = new U080F("SMS_SDK_PREF", 7, CJRCommonNetworkCall.VerticalId.SMS, "smssdk_pref");
        FEED = new U080F(UMYqOM.SPVrS, 8, CJRCommonNetworkCall.VerticalId.CHAT, "feed");
        CJRCommonNetworkCall.VerticalId verticalId2 = CJRCommonNetworkCall.VerticalId.HOME;
        PREF_NAME = new U080F("PREF_NAME", 9, verticalId2, "RateThisApp");
        IN_APP_UPDATE = new U080F("IN_APP_UPDATE", 10, verticalId2, "inAppUpdate");
        PREFERENCE_FILE_KEY = new U080F("PREFERENCE_FILE_KEY", 11, verticalId2, "com.paytm.easypay.PREFERENCE_FILE_KEY");
        PREF_KEY_USER_NOT_VERIFIED = new U080F("PREF_KEY_USER_NOT_VERIFIED", 12, verticalId2, SFMiYa.PREF_KEY_USER_NOT_VERIFIED);
        OLD_APP_PREF = new U080F("OLD_APP_PREF", 13, verticalId2, "app_pref");
        LAUNCH = new U080F("LAUNCH", 14, verticalId2, "launch_pref");
        CJRCommonNetworkCall.VerticalId verticalId3 = CJRCommonNetworkCall.VerticalId.TRAVEL_HOME;
        TRAIN_LS_HOME_RECENT_SEARCHED_PREF = new U080F("TRAIN_LS_HOME_RECENT_SEARCHED_PREF", 15, verticalId3, "train_ls_home_recent_searched_pref");
        TRAIN_SEARCH_NOTIFICATION_SHARED = new U080F("TRAIN_SEARCH_NOTIFICATION_SHARED", 16, verticalId3, "train_search_notification_shared");
        TRAIN_HOME_PNR_NO_PREF = new U080F("TRAIN_HOME_PNR_NO_PREF", 17, verticalId3, "train_home_pnr_no_pref");
        TRAIN_PNR_RECENT_SEARCHED_LIST_PREF = new U080F("TRAIN_PNR_RECENT_SEARCHED_LIST_PREF", 18, verticalId3, "train_pnr_recent_searched_pref");
        TRAIN_MOST_PREF_KEY = new U080F("TRAIN_MOST_PREF_KEY", 19, verticalId3, "train_most_visited");
        TRAIN_LS_RECENT_SEARCHED_LIST_PREF = new U080F("TRAIN_LS_RECENT_SEARCHED_LIST_PREF", 20, verticalId3, "train_ls_recent_searched_pref");
        TRAIN_SEARCH_MOST_PREF_KEY = new U080F("TRAIN_SEARCH_MOST_PREF_KEY", 21, verticalId3, "search_train_most_visited");
        PAYTM_MONEY_PREF_KEY = new U080F("PAYTM_MONEY_PREF_KEY", 22, CJRCommonNetworkCall.VerticalId.PAYTM_MONEY, "paytm_money_pref");
        FAST_TAG_PREF_KEY = new U080F("FAST_TAG_PREF_KEY", 23, CJRCommonNetworkCall.VerticalId.FAST_TAG, "fast_tag_pref");
        NCMC_PREF_KEY = new U080F("NCMC_PREF_KEY", 24, CJRCommonNetworkCall.VerticalId.NCMC, "ncmc_pref");
        WALLET_KYC_PREF_KEY = new U080F("WALLET_KYC_PREF_KEY", 25, CJRCommonNetworkCall.VerticalId.WALLET, "wallet_kyc_pref");
        TASK_PILOT_PREF_KEY = new U080F("TASK_PILOT_PREF_KEY", 26, CJRCommonNetworkCall.VerticalId.TASK_PILOT, "periodic_task_execution_pref");
        ML_PARSER_PERSISTENT = new U080F("ML_PARSER_PERSISTENT", 27, CJRCommonNetworkCall.VerticalId.JARVIS, "persistent_ml_parser_pref");
        U080F[] u080fArr$values = $values();
        $VALUES = u080fArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(u080fArr$values);
        Companion = new MY3jR(null);
    }
}
