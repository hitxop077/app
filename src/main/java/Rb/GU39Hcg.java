package Rb;

import android.content.Context;
import android.os.AsyncTask;
import android.os.SystemClock;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.paytm.network.CellularNetworkHelper;
import com.paytm.sprint.sdk.SprintConfig;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.appManager.sync.DataSyncManager;
import net.one97.paytm.appManager.utility.AppManagerHelper;
import net.one97.paytm.appManager.utility.AppManagerListener;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGTMConstants;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;
import p012a8.QSF.unxpZGuGQEiNMG;
import p369m0.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class GU39Hcg extends Vb.LNd998w {
    public volatile int mTWLV;
    public final Function0 q1ORKN;
    public final Map qLLw0g;
    public final String rJCQt16;
    public final Context rjljd6i;
    public final Function1 uTIfLNK0;
    public final String uYRSwDm;
    public volatile boolean yxejkub;
    public final p369m0.JQAVH zPJpxWz;
    public static final MY3jR jAM6dcNA = new MY3jR(null);
    public static final Lazy rtsRj = LazyKt.lazy(new Function0() { // from class: Rb.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GU39Hcg.gA0EO();
        }
    });
    public static final Lazy oyaOvpOs = LazyKt.lazy(new Function0() { // from class: Rb.XbU7b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GU39Hcg.ceTXybVl();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class AAnYcst implements p369m0.RFQ3AA8 {
        public AAnYcst() {
        }

        public static final void zDWsfFRp(GU39Hcg gU39Hcg, Set set, Task task) {
            GU39Hcg gU39Hcg2;
            Intrinsics.checkNotNullParameter(task, "task");
            if (task.jAM6dcNA()) {
                String unused = gU39Hcg.rJCQt16;
                Objects.toString(set);
                if (set.contains("app_manager_raw_data_version")) {
                    Long lOZ7qYn = gU39Hcg.oZ7qYn("app_manager_api_threshold_time");
                    long jLongValue = lOZ7qYn != null ? lOZ7qYn.longValue() : BonusExtensionDefaults.MILLIS_PER_HOUR;
                    Long lOZ7qYn2 = gU39Hcg.oZ7qYn("app_manager_raw_data_version");
                    long jLongValue2 = lOZ7qYn2 != null ? lOZ7qYn2.longValue() : 0L;
                    Long lOZ7qYn3 = gU39Hcg.oZ7qYn("appmanager_delta");
                    long jLongValue3 = lOZ7qYn3 != null ? lOZ7qYn3.longValue() : 200L;
                    Long lOZ7qYn4 = gU39Hcg.oZ7qYn("appmanager_page_size");
                    gU39Hcg2 = gU39Hcg;
                    gU39Hcg2.myMyVU(gU39Hcg.rjljd6i, false, jLongValue, jLongValue2, lOZ7qYn4 != null ? lOZ7qYn4.longValue() : 200L, jLongValue3);
                } else {
                    gU39Hcg2 = gU39Hcg;
                }
                gU39Hcg2.uTIfLNK0.invoke(set);
            }
        }

        @Override // p369m0.RFQ3AA8
        public void aXYSYCVY(p369m0.Bv3FS error) {
            Intrinsics.checkNotNullParameter(error, "error");
            String unused = GU39Hcg.this.rJCQt16;
            Objects.toString(error.getCode());
            AppManagerHelper.getImplListener().logFirebaseRealtimeRemoteConfigFetchCallEvent("", false, error.getCode().value());
        }

        @Override // p369m0.RFQ3AA8
        public void eszJ2B0a(p369m0.AAnYcst configUpdate) {
            Intrinsics.checkNotNullParameter(configUpdate, "configUpdate");
            String unused = GU39Hcg.this.rJCQt16;
            Objects.toString(configUpdate.aXYSYCVY());
            final Set setAXYSYCVY = configUpdate.aXYSYCVY();
            Intrinsics.checkNotNullExpressionValue(setAXYSYCVY, "getUpdatedKeys(...)");
            if (setAXYSYCVY.contains("realtime_update")) {
                String unused2 = GU39Hcg.this.rJCQt16;
                Task taskOsx7Pl0E = GU39Hcg.this.zPJpxWz.osx7Pl0E();
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                final GU39Hcg gU39Hcg = GU39Hcg.this;
                taskOsx7Pl0E.eLbhX59K(executorServiceNewSingleThreadExecutor, new OnCompleteListener() { // from class: Rb.HicDZW
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        GU39Hcg.AAnYcst.zDWsfFRp(gU39Hcg, setAXYSYCVY, task);
                    }
                });
            }
            AppManagerHelper.getImplListener().logFirebaseRealtimeRemoteConfigFetchCallEvent(configUpdate.aXYSYCVY().toString(), true, 0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Map oZ7qYn() {
            return (Map) GU39Hcg.rtsRj.getValue();
        }

        public final String q1ORKN() {
            return !yxejkub() ? "{\"iOSSignalEndPoint\": \"https://push-signal.paytm.com\", \"iOSSignalDispatchInterval\": \"10\", \"iOSSignalBatchSize\": \"30\", \"iOSSignalMaxBatchSize\": \"1000\", \"iOSPushRegistryEndPoint\": \"https://push-registry.paytm.com\", \"iOSInboxEndPoint\": \"https://push-inbox.paytm.com\", \"iOSFlashEndPoint\": \"https://push-inbox.paytm.com\", \"iOSInboxEnabled\": \"false\", \"iOSFlashEnabled\": \"false\", \"androidPushRegistryEndPoint\": \"https://push-registry.paytm.com\", \"androidEventEndPoint\": \"https://push-signal.paytm.com\", \"androidFlashEndPoint\": \"https://push-inbox.paytm.com\", \"androidInboxEndPoint\": \"https://push-inbox.paytm.com\", \"androidSignalBatchFrequency\": \"180\", \"androidIsInboxEnabled\": \"false\", \"androidIsFlashEnabled\": \"false\", \"androidIsPushEnabled\": \"true\", \"androidEventBatchSize\": \"10\", \"interactive_version\": \"2\", \"interactive_url\": \"https://push-interactive.s3.ap-south-1.amazonaws.com/push/iOS/paytm/interactives.json\", \"channels\": \"Recharge offers,Bill Payment offers,Travel offers,Movies & entertainment offers,Payment offers,Deals,Others\", \"flashMaxBackgroudElapsedTime\": \"20\", \"stickyPushEnable\":\"true\",\"bankPushEventEndPoint\":\"https://push-signal.paytmbank.com/v2/api/signals/batch\",\"bankPushEnabled\":\"true\"}" : "{\"iOSSignalEndPoint\":\"https://push-signal-staging.paytm.com\",\"iOSSignalDispatchInterval\":\"10\",\"iOSSignalBatchSize\":\"30\",\"iOSSignalMaxBatchSize\":\"1000\",\"iOSPushRegistryEndPoint\":\"https://prs-staging.paytm.com\",\"iOSInboxEndPoint\":\"https://pic-staging.paytm.com\",\"iOSFlashEndPoint\":\"https://pic-staging.paytm.com\",\"iOSInboxEnabled\":\"false\",\"iOSFlashEnabled\":\"false\",\"androidPushRegistryEndPoint\":\"https://prs-staging.paytm.com\",\"androidEventEndPoint\":\"https://sig-staging.paytm.com\",\"androidFlashEndPoint\":\"https://pic-staging.paytm.com\",\"androidInboxEndPoint\":\"https://pic-staging.paytm.com\",\"androidSignalBatchFrequency\":\"180\",\"androidIsInboxEnabled\":\"false\",\"androidIsFlashEnabled\":\"false\",\"androidIsPushEnabled\":\"true\",\"androidEventBatchSize\":\"10\",\"interactive_version\":\"2\",\"interactive_url\":\"https://push-interactive.s3.ap-south-1.amazonaws.com/push/iOS/paytm/interactives_stg.json\",\"channels\":\"Rechargeoffers,BillPaymentoffers,Traveloffers,Movies&entertainmentoffers,Paymentoffers,Deals,Others\"}";
        }

        public final Map qLLw0g() {
            return (Map) GU39Hcg.oyaOvpOs.getValue();
        }

        public final String rjljd6i() {
            return !yxejkub() ? "https://storefront.paytm.com/v2/h/flyout" : "https://storefront-staging.paytm.com/v2/h/stage-flyout";
        }

        public final String uTIfLNK0() {
            return !yxejkub() ? p497q7.SFMiYa.SMS_INGEST_URL : p497q7.SFMiYa.SMS_INGEST_URL_STAGE;
        }

        public final boolean yxejkub() {
            return AppManagerHelper.getImplListener().isStaging();
        }

        public final String zPJpxWz() {
            return !yxejkub() ? "https://storefront.paytm.com/v2/h/paytm-homepage" : "https://storefront-staging.paytm.com/v2/h/stage-paytm-homepage";
        }

        public MY3jR() {
        }

        public final String uYRSwDm() {
            return !yxejkub() ? "https://ups.paytm.com/ups/v1/user-preferences" : unxpZGuGQEiNMG.LJFV;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GU39Hcg(Context applicationContext, p369m0.JQAVH mFirebaseRemoteConfig, Map firebaseKeysMaps, Function0 firebaseConfigActivated, Function1 firebaseRealtimeCallback, String clientID) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(mFirebaseRemoteConfig, "mFirebaseRemoteConfig");
        Intrinsics.checkNotNullParameter(firebaseKeysMaps, "firebaseKeysMaps");
        Intrinsics.checkNotNullParameter(firebaseConfigActivated, "firebaseConfigActivated");
        Intrinsics.checkNotNullParameter(firebaseRealtimeCallback, "firebaseRealtimeCallback");
        Intrinsics.checkNotNullParameter(clientID, "clientID");
        MY3jR mY3jR = jAM6dcNA;
        super(applicationContext, mFirebaseRemoteConfig, mY3jR.oZ7qYn());
        this.rjljd6i = applicationContext;
        this.zPJpxWz = mFirebaseRemoteConfig;
        this.qLLw0g = firebaseKeysMaps;
        this.q1ORKN = firebaseConfigActivated;
        this.uTIfLNK0 = firebaseRealtimeCallback;
        this.uYRSwDm = clientID;
        this.rJCQt16 = "AppManager";
        mY3jR.qLLw0g().putAll(firebaseKeysMaps);
        mY3jR.oZ7qYn().putAll(mY3jR.qLLw0g());
        p015ac.AAnYcst.eszJ2B0a.ivfTYNl(clientID);
    }

    public static final HashMap ceTXybVl() {
        Pair pair = TuplesKt.to("location_night_mode_end_hour", 6);
        Boolean bool = Boolean.TRUE;
        Pair pair2 = TuplesKt.to("enableOauthCryptography", bool);
        Pair pair3 = TuplesKt.to("localisationDigitalproxyUrl", "https://digitalapiproxy.paytm.com/localisation/v1/getMessages?service=AndroidProd");
        Pair pair4 = TuplesKt.to("firebaseMinimumFetchIntervalInSeconds", 3600);
        Boolean bool2 = Boolean.FALSE;
        Pair pair5 = TuplesKt.to("is_promotion_enabled", bool2);
        Pair pair6 = TuplesKt.to(p497q7.SFMiYa.KEY_COMMON_REGEX_CLOUD_URL, p497q7.SFMiYa.DEFAULT_COMMON_REGEX_CLOUD_URL);
        Pair pair7 = TuplesKt.to(p497q7.SFMiYa.KEY_COMMON_REGEX_REQUEST_TIMEOUT, p497q7.SFMiYa.DEFAULT_COMMON_REGEX_REQUEST_TIMEOUT);
        Pair pair8 = TuplesKt.to(p497q7.SFMiYa.KEY_COMMON_REGEX_RETRY_COUNT, "0");
        Pair pair9 = TuplesKt.to(p497q7.SFMiYa.KEY_RECHARGE_SMS_FALLBACK_REGEX, p497q7.SFMiYa.DEFAULT_RECHARGE_SMS_REGEX);
        Pair pair10 = TuplesKt.to(p497q7.SFMiYa.KEY_DISABLE_CONSENT_DIALOG, bool);
        Pair pair11 = TuplesKt.to("noNetworkCache", bool2);
        Pair pair12 = TuplesKt.to(SFConstants.KEY_NEW_HOME_URL, "https://storefront.paytm.com/v2/h/paytm-homepage");
        Pair pair13 = TuplesKt.to("home_banner_url", "https://storefront.paytm.com/v2/h/flyout");
        Pair pair14 = TuplesKt.to("flyout_logout_url", "https://storefront.paytm.com/v2/h/logout_flyout");
        Pair pair15 = TuplesKt.to("flyout_merchant_url", "https://storefront.paytm.com/v2/h/merchant_flyout");
        Pair pair16 = TuplesKt.to("flyout_reseller_url", "https://storefront.paytm.com/v2/h/reseller_flyout");
        Pair pair17 = TuplesKt.to("hm_logout_v1", "https://storefront.paytm.com/v2/h/paytm-homepage-v1");
        Pair pair18 = TuplesKt.to(p497q7.SFMiYa.KEY_CONSENT_LIST, p497q7.SFMiYa.SMS_CONSENT_LIST);
        Pair pair19 = TuplesKt.to(p497q7.SFMiYa.KEY_APP_LIST, p497q7.SFMiYa.SMS_APP_LIST);
        Pair pair20 = TuplesKt.to("networkReservedThreadCount", 2);
        Pair pair21 = TuplesKt.to("ComsBaseURL", "https://coms.paytm.com");
        Pair pair22 = TuplesKt.to("oauthAppLockSkipList", "AJRNativePaymentActivity,AJRPGAppLinkLauncherActivity,AJRUserPhoneMatchActivity,AJRUserLoggedInCheckActivity,UpiMandateDeepLinkActivity,UPIDeeplinkActivity,MoneyTransferV3Activity,AppLockIntermediateActivity,ChatInitActivity");
        Pair pair23 = TuplesKt.to("oauthEnableAppLockThirdParty", bool2);
        Pair pair24 = TuplesKt.to("oauthThirdPartyPaymentActivityList", "AJRRechargePaymentActivity,MoneyTransferEnterAmountActivity,MandateConfirmationDetailActivity,APCChatActivity,ChatChannelSelectionActivity");
        Pair pair25 = TuplesKt.to("eventFluxLogEnabledUsers", p497q7.SFMiYa.SMS_CONSENT_LIST_V2);
        Pair pair26 = TuplesKt.to("oauthlaunchSetLockInterval", 7);
        Pair pair27 = TuplesKt.to("oauthLaunchSetDeviceLockInterval", 14);
        Pair pair28 = TuplesKt.to("oauthVerifyLockOnLogin", bool);
        Pair pair29 = TuplesKt.to("isSecurityShieldOptionalForNthLogin", bool);
        Pair pair30 = TuplesKt.to("oauthEnableAppLockPopup", "10.24.0");
        Pair pair31 = TuplesKt.to("oauthEnableAppLock", bool);
        Pair pair32 = TuplesKt.to("readMoreLinkVisible", bool2);
        Pair pair33 = TuplesKt.to("isSetPasswordMandatory", bool2);
        Pair pair34 = TuplesKt.to(AddMoneyGTMConstants.ADD_MONEY_AMOUNT_KEY, "");
        Pair pair35 = TuplesKt.to(ScanNPayPaymentsConstants.DEFAULT_WALLET_TIMEOUT, 60000);
        Pair pair36 = TuplesKt.to("getRecentPayments_v1", "https://trust.paytm.in/wallet-web/v1/getRecentPayments");
        Pair pair37 = TuplesKt.to("localeDataFetchDelayThreshold", 12);
        Pair pair38 = TuplesKt.to("api_network_timeout_enabled", bool);
        Pair pair39 = TuplesKt.to("{ \"immediate\": [], \"high\": [\"https://storefront.paytm.com/v2/h/paytm-homepage\", https://storefront.paytm.com/preconnect ], \"low\": [ \"https://accounts-analyticsapp.paytm.com/appdebuganalytics/triggers/save\" ], \"normal\": [] }", "{ \"immediate\": [], \"high\": [\"https://storefront.paytm.com/v2/h/paytm-homepage\", https://storefront.paytm.com/preconnect ], \"low\": [ \"https://accounts-analyticsapp.paytm.com/appdebuganalytics/triggers/save\" ], \"normal\": [] }");
        MY3jR mY3jR = jAM6dcNA;
        Pair pair40 = TuplesKt.to("pushConfig", mY3jR.q1ORKN());
        Pair pair41 = TuplesKt.to("firebaseMaxFetchCountPerSession", 4);
        Pair pair42 = TuplesKt.to("mt_gtm_enable_new_eas_2", bool);
        Pair pair43 = TuplesKt.to("mt_enable_new_eas_3", bool);
        Pair pair44 = TuplesKt.to("oauthChangePermissionOrder", bool2);
        Pair pair45 = TuplesKt.to("networkQaAutomationUrlKey", "https://network-interceptor.mypaytm.com");
        Pair pair46 = TuplesKt.to("oauthSetAppLockInterval", 90);
        Pair pair47 = TuplesKt.to("oauthSetAppLockSignUp", bool);
        Pair pair48 = TuplesKt.to("oauthSetAppLockLogin", bool);
        Pair pair49 = TuplesKt.to(p497q7.SFMiYa.TIME_TO_LEAVE_FOR_LAT_LONG_KEY, "31536000");
        Pair pair50 = TuplesKt.to("mt_h5_mandate_scan_enabled_firebase", bool2);
        Pair pair51 = TuplesKt.to("mt_h5_mandate_intent_enabled_firebase", bool2);
        Pair pair52 = TuplesKt.to("mt_ipo_h5_enabled_firebase", bool2);
        Pair pair53 = TuplesKt.to("mt_recurring_h5_enabled_firebase", bool2);
        Pair pair54 = TuplesKt.to("min_kyc_status_v3_url", "https://kyc.paytmbank.com/kyc/v3/status");
        Pair pair55 = TuplesKt.to("isPreconnectEnabled", bool);
        Pair pair56 = TuplesKt.to("preconnectUrl", "https://storefront.paytm.com/preconnect");
        Pair pair57 = TuplesKt.to("pds_priority_config_android", "{\"landingScreen\": {\"normal\": [\"AUTH_SET_PASSWORD\", \"SMS_CONSENT_NUDGE\", \"AUTH_SIM_CHANGE\", \"AUTH_SECURITY_SHIELD\", \"AUTH_SIGNUP_REMINDER\", \"DEFAULT\"],\"mandatory\": [\"PUSH_NOTIFICATION\", \"MANDATORY_SECURITY_SHIELD\"], \"overruled\":[\"SF_POWERED_INTERSTITIAL_WIDGET\"],\"cache_wait_time\":500,\"network_wait_time\":200}}");
        Pair pair58 = TuplesKt.to("pdsConfigAndroidV2", "{\"landingScreen\":{\"overruled\":[\"SF_POWERED_INTERSTITIAL_WIDGET\"],\"cache_wait_time\":300}}");
        Pair pair59 = TuplesKt.to("error_sdk_batch_size", 10);
        Pair pair60 = TuplesKt.to("temp_verification_enable", bool2);
        Pair pair61 = TuplesKt.to("blackListedJobs", p497q7.SFMiYa.SMS_CONSENT_LIST_V2);
        Pair pair62 = TuplesKt.to("build_verification", "[\"BF:66:AC:60:AA:49:24:BA:D4:34:B0:47:C3:A3:EF:25:D8:BB:D0:3C:F7:21:FC:28:84:85:BA:75:DA:12:72:91\", \"6C:C2:6C:FC:E7:EF:3E:83:91:02:D1:9D:A8:3B:E4:CA:A8:55:12:0B:35:1D:94:92:87:D0:5A:06:A2:EA:65:CA\"]");
        Pair pair63 = TuplesKt.to(p497q7.SFMiYa.ENABLE_CLONE_DETECTION, bool);
        Pair pair64 = TuplesKt.to(p497q7.SFMiYa.FORCE_EXIT_CLONE_ENV, bool2);
        Pair pair65 = TuplesKt.to("integrityConfigHttp3", "https://api.paytm.com/securegw/integrity/getIntegrity,https://api.paytm.com/securegw/integrity/verifyIntegrity,2,2000,30,4,10000");
        Pair pair66 = TuplesKt.to("sf_v2_h_paytm_homepage", bool2);
        Pair pair67 = TuplesKt.to("enabled_launcher_logging", bool2);
        Pair pair68 = TuplesKt.to("isHTTP3Enabled", bool2);
        Pair pair69 = TuplesKt.to("isDAPPrecon", bool2);
        Pair pair70 = TuplesKt.to("dapPreConUrl", "https://digitalapiproxy.paytm.com/preconnect.html");
        Pair pair71 = TuplesKt.to("ppsSignerSignTimeoutMs", 10000L);
        Pair pair72 = TuplesKt.to("ppsAPIWaitTimeoutMs", 20000L);
        Pair pair73 = TuplesKt.to("ppsSignerInitRetryBackoffMs", Long.valueOf(SprintConfig.DEFAULT_CACHE_TIMEOUT));
        Pair pair74 = TuplesKt.to("ppsSignerClearTimeoutMs", 1000L);
        Pair pair75 = TuplesKt.to("ppsSignerNonceUrl", "https://digitalapiproxy.paytm.com/bouncer/v1/nonce");
        Pair pair76 = TuplesKt.to("ppsSignerHandshakeUrl", "https://digitalapiproxy.paytm.com/bouncer/v1/handshake");
        Pair pair77 = TuplesKt.to("bottom_tab_url_v2", "https://storefront.paytm.com/v2/h/paytm-bottom-nav");
        Pair pair78 = TuplesKt.to("show_settled_txn_green", bool2);
        Pair pair79 = TuplesKt.to("isAppsflyerInitialisedInBg", bool);
        Pair pair80 = TuplesKt.to("oauthShowPermissionConsentDialog", bool2);
        Pair pair81 = TuplesKt.to("showMobilePrefillHint", bool);
        Pair pair82 = TuplesKt.to("oauthHideProceedAnywayCta", bool2);
        Pair pair83 = TuplesKt.to("oauthH5DeviceBindingOtpVersion", "13.0.0");
        Pair pair84 = TuplesKt.to("oauthH5LoginPageVersion", "13.0.0");
        Pair pair85 = TuplesKt.to("oauthH5SessionLoginVersion", "13.0.0");
        Pair pair86 = TuplesKt.to("customResolver", bool2);
        Pair pair87 = TuplesKt.to("customResolverList", "1.1.1.1");
        Pair pair88 = TuplesKt.to("oauthMigrateToUserSV1http3Url", bool);
        Pair pair89 = TuplesKt.to("fbcashbackAllOffersV4Url", "https://gateway.paytm.com/api/v4/promocard/supercash");
        Pair pair90 = TuplesKt.to(SFConstants.IMAGE_IMFORMAT_ENABLED, bool2);
        Pair pair91 = TuplesKt.to("isApiPreConnectEnabled", bool2);
        Pair pair92 = TuplesKt.to("apiPreConnectUrl", "https://api.paytm.com/securegw/preconnect.html");
        Pair pair93 = TuplesKt.to(p497q7.SFMiYa.KEY_RECHARGE_EXPRESS_CHECKOUT, p497q7.SFMiYa.DEFAULT_RECHARGE_EXPRESS_CHECKOUT);
        Pair pair94 = TuplesKt.to(p497q7.SFMiYa.KEY_RECHARGE_CLP_DATA_ADDON, p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON);
        Pair pair95 = TuplesKt.to("dnspflist_new", "{\"fg\":[\"storefront.paytm.com\",\"upi.paytm.com\",\"digitalapiproxy.paytm.com\"], \"bg\":[]}");
        Pair pair96 = TuplesKt.to("intexcl_dmns", "sig.paytm.com,hawkeye-api.paytm.com,storefront.paytm.com");
        Pair pair97 = TuplesKt.to("app_manager_raw_data_version", 0L);
        Pair pair98 = TuplesKt.to("app_manager_api_threshold_time", Long.valueOf(BonusExtensionDefaults.MILLIS_PER_HOUR));
        Pair pair99 = TuplesKt.to("stickyTimerPush", bool2);
        Pair pair100 = TuplesKt.to("should_log_home_meta", bool);
        Pair pair101 = TuplesKt.to("should_scan_for_fraud_apps", bool2);
        Pair pair102 = TuplesKt.to("deeplinkInvokeConfig", "{\"invoke\":[]}");
        Pair pair103 = TuplesKt.to("isGASDKEnabledAndroid", bool2);
        Pair pair104 = TuplesKt.to("nthAppLaunch", 0);
        Pair pair105 = TuplesKt.to("nthAppLogin", 0);
        Pair pair106 = TuplesKt.to("securityDialogDailyLimit", 0);
        Pair pair107 = TuplesKt.to("isSecurityShieldOptionalForNthAppLaunch", bool);
        Pair pair108 = TuplesKt.to("oauthVerifyLockOnAppLaunch", bool);
        Pair pair109 = TuplesKt.to(p497q7.SFMiYa.KEY_SMS_SDK_THROTTLE, Integer.valueOf(p497q7.SFMiYa.SMS_SDK_THROTTLE_LIMIT));
        Pair pair110 = TuplesKt.to(p497q7.SFMiYa.KEY_REGEX_BODY, p497q7.SFMiYa.SMS_BODY_REGEX);
        Pair pair111 = TuplesKt.to(p497q7.SFMiYa.KEY_IS_SMS_SDK_ON, bool);
        Pair pair112 = TuplesKt.to(p497q7.SFMiYa.KEY_INGEST_URL, mY3jR.uTIfLNK0());
        Pair pair113 = TuplesKt.to(p497q7.SFMiYa.KEY_UPS_URL, mY3jR.uYRSwDm());
        Pair pair114 = TuplesKt.to(p497q7.SFMiYa.KEY_UPLOAD_FREQUENCY, Integer.valueOf(p497q7.SFMiYa.SMS_UPLOAD_FREQUENCY));
        Pair pair115 = TuplesKt.to(p497q7.SFMiYa.KEY_REGEX, p497q7.SFMiYa.SMS_REGEX);
        Pair pair116 = TuplesKt.to(p497q7.SFMiYa.KEY_SMS_BATCH_REGEX_CONFIG, p497q7.SFMiYa.SMS_BATCH_REGEX_CONFIG_DEFAULT);
        Pair pair117 = TuplesKt.to("perfStatsOn", bool2);
        Pair pair118 = TuplesKt.to("perfStatsConfig", p497q7.SFMiYa.SMS_CONSENT_LIST_V2);
        Pair pair119 = TuplesKt.to("enableHomeSettleDeferLogic", bool);
        Pair pair120 = TuplesKt.to(p497q7.SFMiYa.KEY_CONSENT_LIST_V2, p497q7.SFMiYa.SMS_CONSENT_LIST_V2);
        Pair pair121 = TuplesKt.to(p497q7.SFMiYa.KEY_SMS_UPLOAD_BATCH_SIZE, 50);
        Pair pair122 = TuplesKt.to(p497q7.SFMiYa.TRUE_TIME_NTP_HOSTS_KEY, "[\"time.nplindia.org\",\"time.google.com\",\"time.apple.com\"]");
        Integer numValueOf = Integer.valueOf(ModuleDescriptor.MODULE_VERSION);
        return MapsKt.hashMapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, pair16, pair17, pair18, pair19, pair20, pair21, pair22, pair23, pair24, pair25, pair26, pair27, pair28, pair29, pair30, pair31, pair32, pair33, pair34, pair35, pair36, pair37, pair38, pair39, pair40, pair41, pair42, pair43, pair44, pair45, pair46, pair47, pair48, pair49, pair50, pair51, pair52, pair53, pair54, pair55, pair56, pair57, pair58, pair59, pair60, pair61, pair62, pair63, pair64, pair65, pair66, pair67, pair68, pair69, pair70, pair71, pair72, pair73, pair74, pair75, pair76, pair77, pair78, pair79, pair80, pair81, pair82, pair83, pair84, pair85, pair86, pair87, pair88, pair89, pair90, pair91, pair92, pair93, pair94, pair95, pair96, pair97, pair98, pair99, pair100, pair101, pair102, pair103, pair104, pair105, pair106, pair107, pair108, pair109, pair110, pair111, pair112, pair113, pair114, pair115, pair116, pair117, pair118, pair119, pair120, pair121, pair122, TuplesKt.to("trueTimeNtpConnectTimeOut", numValueOf), TuplesKt.to("trustTimeMaxErrorSec", 300), TuplesKt.to("trustTimeMaxSignalAgeSec", 0), TuplesKt.to(SFConstants.KEY_NEW_HOME_URL, mY3jR.zPJpxWz()), TuplesKt.to("home_banner_url", mY3jR.rjljd6i()), TuplesKt.to("flyout_logout_url", "https://storefront.paytm.com/v2/h/logout_flyout"), TuplesKt.to("flyout_merchant_url", "https://storefront.paytm.com/v2/h/merchant_flyout"), TuplesKt.to("flyout_reseller_url", "https://storefront.paytm.com/v2/h/reseller_flyout"), TuplesKt.to("allRemoteAppPackageList", "{ \"remote_apps\": [ { \"pckg_name\": \"com.anydesk.anydeskandroid\", \"Appname\": \"Anydesk\" }, { \"pckg_name\": \"com.anydesk.adcontrol.intel1\", \"Appname\": \"Anydesk\" }, { \"pckg_name\": \"com.anydesk.adcontrol.ugoos1\", \"Appname\": \"Anydesk\" }, { \"pckg_name\": \"com.anydesk.adcontrol.savortex1\", \"Appname\": \"Anydesk\" }, { \"pckg_name\": \"com.teamviewer.teamviewer.market.mobile\", \"Appname\": \"Team Viewer\" }, { \"pckg_name\": \"com.teamviewer.quicksupport.market\", \"Appname\": \"Quick Support\" }, { \"pckg_name\": \"com.teamviewer.quicksupport.addon.aosp7\", \"Appname\": \"Quick Support\" }, { \"pckg_name\": \"com.teamviewer.quicksupport.addon.allview\", \"Appname\": \"Quick Support\" }, { \"pckg_name\": \"com.teamviewer.meeting.market.mobile\", \"Appname\": \"Team Viewer\" }, { \"pckg_name\": \"com.teamviewer.host.market\", \"Appname\": \"Team Viewer\" }, { \"pckg_name\": \"com.teamviewer.quicksupport.samsung\", \"Appname\": \"Team Viewer\" }, { \"pckg_name\": \"com.anydesk.adcontrol\", \"Appname\": \"Anydesk\" }, { \"pckg_name\": \"com.teamviewer.teamviewer\", \"Appname\": \"Team Viewer\" }, { \"pckg_name\": \"com.teamviewer.quicksupport\", \"Appname\": \"Quick Support\" }, { \"pckg_name\": \"com.teamviewer.meeting\", \"Appname\": \"Team Viewer\" }, { \"pckg_name\": \"com.teamviewer.host\", \"Appname\": \"Team Viewer\" } ] }"), TuplesKt.to("whiteListedDeeplinkUrls", "[\"http://m.p-y.tm\",\"https://m.p-y.tm\",\"https://p-y.tm\",\"http://p-y.tm\",\"landing\",\"linkCard\",\"verification\",\"passbook\",\"tncDetail\",\"paytm.com/digitalgold\",\"https://gamepind.com\",\"https://spin.gamepind.com/iday\",\"https://www.paytmmoney.com\",\"paytmmp://paytm-postpaid?url=landing\",\"http://ptblive.gamepind.com\",\"http://trivialive.gamepind.com\",\"https://trivialive.gamepind.com\",\"https://ptb.gamepind.com\",\"paytmmp://\",\"https://bnc.lt\",\"http://pytm.my\",\"https://dg-static1.paytm.com\",\"addMoney\",\"paytmmp://paytm-postpaid?url=addMoney\",\"https://dg-static1.paytm.com/weex/creditScore.js\",\"mobilePrepaid\",\"mobileRecharge\",\"dthRecharge\",\"datacardRecharge\",\"landlineRecharge\",\"broadbandRecharge\",\"cableRecharge\",\"play.google\",\"homePageSplash\",\"lendermigration\",\"paytm.com/flight-ticket\",\"https://paytmstores.com\",\"https://beta.paytmstores.com\",\"https://mystore.paytmstores.com\"]"), TuplesKt.to(p497q7.SFMiYa.NATIVE_ROOT_PATH, "[\"/data/local/\",\"/data/local/bin/\",\"/data/local/xbin/\",\"/sbin/\",\"/su/bin/\",\"/system/bin/\",\"/system/bin/.ext/\",\"/system/bin/failsafe/\",\"/system/sd/xbin/\",\"/system/usr/we-need-root/\",\"/system/xbin/\",\"/cache/\",\"/data/\",\"/dev/\"]"), TuplesKt.to("nativeFridaPath", "/data/local/tmp/frida-server"), TuplesKt.to(p497q7.SFMiYa.ENABLE_PLAY_INTEGRITY, bool2), TuplesKt.to("coreOnlineFlowTimeout", 4000L), TuplesKt.to("internalWhiteListedWebViewDomain", p497q7.SFMiYa.INTERNAL_URL), TuplesKt.to("externalWhiteListedWebViewDomain", p497q7.SFMiYa.EXTERNAL_URL), TuplesKt.to("appCloneIntegrityErrorCode", "[-17,-7,-2]"), TuplesKt.to(p497q7.SFMiYa.KEY_SMS_SDK_GLOBAL_CONSENT_FREQ, 168), TuplesKt.to(p497q7.SFMiYa.SMS_UPS_URL_V2_KEY, p497q7.SFMiYa.SMS_UPS_URL_V2), TuplesKt.to(p497q7.SFMiYa.SMS_IS_COMBINED_CONSENT_KEY, bool), TuplesKt.to(p497q7.SFMiYa.KEY_FRAUD_SMS_DETECTION, 0), TuplesKt.to(p497q7.SFMiYa.KEY_FRAUD_SMS_DETECTION_CONFIG, p497q7.SFMiYa.FRAUD_SMS_DETECTION_CONFIG_VALUE), TuplesKt.to(p497q7.SFMiYa.KEY_RECHARGE_SMS_PROCESSOR, bool2), TuplesKt.to(p497q7.SFMiYa.KEY_RECHARGE_SMS_PROCESSOR_CONFIG, p497q7.SFMiYa.DEFAULT_RECHARGE_SMS_PROCESSOR_CONFIG_VALUE), TuplesKt.to(p497q7.SFMiYa.SMS_CONSENT_PREF_ARRAY_KEY, p497q7.SFMiYa.SMS_CONSENT_PREF_ARRAY), TuplesKt.to("networkThreadCount", 8), TuplesKt.to("serverLatencyApis", p497q7.SFMiYa.SMS_CONSENT_LIST_V2), TuplesKt.to("nwBnrType", 0), TuplesKt.to("nwSTBNRTime", Long.valueOf(p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY)), TuplesKt.to("home_show_no_network", bool), TuplesKt.to("enableOldGlideImpl", bool), TuplesKt.to("appLockBgThresholdTimeInSecs", 180), TuplesKt.to("tls13", bool2), TuplesKt.to("isHawkeyeFilterEnabled", bool2), TuplesKt.to("hawkeyeEngineRule", "{ \"whiteListedUsers\": [], \"rules\": [] }"), TuplesKt.to("enableEventFluxLogs", bool2), TuplesKt.to("is_true_time_enabled_new", bool), TuplesKt.to("barcodeScannerLibStatus", 0), TuplesKt.to("shouldDetectProfileQR", bool2), TuplesKt.to("coreRootCheckEnabled", bool), TuplesKt.to("fridaCheckEnabled", bool2), TuplesKt.to("forceExitOnRootDetection", bool), TuplesKt.to("forceExitFdDetection", bool2), TuplesKt.to("miniapps_native_dotsloader_flow", bool), TuplesKt.to("clear_corrupted_cache", bool2), TuplesKt.to("showDialogNativeRoot", bool2), TuplesKt.to("emu_known_geny_files", p497q7.SFMiYa.SMS_CONSENT_LIST_V2), TuplesKt.to("emu_known_numbers", p497q7.SFMiYa.SMS_CONSENT_LIST_V2), TuplesKt.to("emu_known_pipes", p497q7.SFMiYa.SMS_CONSENT_LIST_V2), TuplesKt.to("known_files", p497q7.SFMiYa.SMS_CONSENT_LIST_V2), TuplesKt.to("emu_known_qemu_drivers", p497q7.SFMiYa.SMS_CONSENT_LIST_V2), TuplesKt.to("emu_supported_aibs", "[\"armeabi-v7a\", \"arm64-v8a\"]"), TuplesKt.to("emu_supported_aibs_debug", "[\"x86\", \"armeabi-v7a\", \"arm64-v8a\",\"x86_64\"]"), TuplesKt.to("emu_andy_files", p497q7.SFMiYa.SMS_CONSENT_LIST_V2), TuplesKt.to("emu_nox_files", p497q7.SFMiYa.SMS_CONSENT_LIST_V2), TuplesKt.to("brotliEnabledApis", p497q7.SFMiYa.SMS_CONSENT_LIST_V2), TuplesKt.to("trueTimeCacheExpiry", 3600L), TuplesKt.to("api_priority_urls", "{ \"immediate\": [], \"high\": [\"https://storefront.paytm.com/v2/h/paytm-homepage\", https://storefront.paytm.com/preconnect ], \"low\": [ \"https://accounts-analyticsapp.paytm.com/appdebuganalytics/triggers/save\" ], \"normal\": [] }"), TuplesKt.to("networkEnableEagerInit_33", bool2), TuplesKt.to("oauthHideSkipButton", bool2), TuplesKt.to("signalSdkUrl", "https://sig.paytm.com"), TuplesKt.to("errorSdkUrl", "https://accounts-analyticsapp.paytm.com"), TuplesKt.to("fetchUpdateRecentPayments_v1", "https://trust.paytm.in/wallet-web/v1/updateRecentPayments"), TuplesKt.to("minCoreReqForBrotli", 0), TuplesKt.to("isCronetEnabled", bool), TuplesKt.to("reqStPer", bool2), TuplesKt.to("isCronetH3Enabled", bool), TuplesKt.to("TP_whitelist_config", "{\"sms-process-worker\":{\"frequency\":180},\"EnrichmentDataSyncWorker\":{\"chainOrParallelAllowed\":true},\"RemoteSyncContactsWorker\":{\"chainOrParallelAllowed\":true},\"inapp_config_event\":{\"chainOrParallelAllowed\":true},\"SAMPLE_JOB_TEST5\":{\"chainOrParallelAllowed\":true}}"), TuplesKt.to("hawkeyeMaskingConfiguration", "[{\"regEX\":\"(\\\\w+@[a-zA-Z]+)|(((([Rr][sS].?)|₹)\\\\s?)(-?\\\\d+(\\\\.\\\\d+)?))|((?<!(\\\\+))(\\\\d{12,}))|((?:(?:\\\\+|0{0,2})91[\\\\-\\\\s]?)?[6789]\\\\d{9})|([A-Z]{5}[0-9]{4}[A-Z])\",\"fields\":[\"customMessage1\",\"customMessage2\",\"deepLinkLogData\",\"qrData\",\"trace\"]}]"), TuplesKt.to("imQueryParam", 0), TuplesKt.to(SFGTMConstants.ENABLE_IM_QR, bool2), TuplesKt.to("flyout_wperc", 90), TuplesKt.to("home_retry_error", "404,505"), TuplesKt.to("ads_fg_launch", bool2), TuplesKt.to("upi_fg_launch", bool2), TuplesKt.to(p497q7.SFMiYa.NATIVE_ROOT_BINARY, "su,magisk"), TuplesKt.to("is_dark_mode_enabled", bool2), TuplesKt.to(ScanPayGtmKeys.IS_DARK_MODE_PULSE_ANIM_ENABLED, 3), TuplesKt.to(ScanPayGtmKeys.IS_SCANNER_NET_ANIM_ENABLED, 3), TuplesKt.to("darkHomeStorefrontUrl", "https://storefront.paytm.com/v2/h/paytm-dark-homepage"), TuplesKt.to("darkServiceLandingStorefrontUrl", "https://storefront.paytm.com/v2/h/paytm-dark-serviceslanding"), TuplesKt.to("darkServiceNoResultStorefrontUrl", "https://storefront.paytm.com/v2/h/paytm-dark-no-results"), TuplesKt.to("homeJStatsEnable", bool2), TuplesKt.to("appLaunchSessionTT", 120L), TuplesKt.to("appmanager_page_size", 200L), TuplesKt.to("appmanager_delta", 200L), TuplesKt.to("enable_sms_parser", 0), TuplesKt.to("sms_classifier_batch_size", 1), TuplesKt.to("Beckn_mapping", "{\"trv11.ondc\":\"dbda97e863d743db9ee78f6bdad749be\"}"), TuplesKt.to("classifierConfigUrl", "https://webappsstatic.paytm.com/oclassets/sms/ml/config.json"), TuplesKt.to("fbVerticleList", "Bus,Flight,Train"), TuplesKt.to(p497q7.SFMiYa.MERCHANT_ELIGIBLE_FLAG_KEY, bool2), TuplesKt.to("adsApiRepeatInterval", 24), TuplesKt.to("homeHawkeyeLogging", bool2), TuplesKt.to("appResetMs", 900000L), TuplesKt.to("isHybridStackEnabled", bool2), TuplesKt.to("dynamicUriMap", ""), TuplesKt.to("liteSyncTime", 30L), TuplesKt.to("liteAccRefId", ""), TuplesKt.to("sigFullUrl", ""), TuplesKt.to("enImgLog", bool2), TuplesKt.to("hmStlDly", 0L), TuplesKt.to("enbHmDef", bool2), TuplesKt.to("enbDfp", bool), TuplesKt.to("enbRootBeer", bool), TuplesKt.to("oauthSkipAppLockSeconds", 30), TuplesKt.to("oauthSkipAppLockTextCount", 10), TuplesKt.to("oauthSkipAppLockForThirdParty", bool), TuplesKt.to("oauthSkipAppLockOnAppLaunch", bool), TuplesKt.to("pay_notif_mute_hr", "[8,168]"), TuplesKt.to("hm_v1_cross_enable", bool), TuplesKt.to("qrOsLevel", "L"), TuplesKt.to("appIconChangeTP", 0), TuplesKt.to("appIconChangeTU", "day"), TuplesKt.to("maxChurnLaunchCount", 2), TuplesKt.to("loyaltyUrl", "https://loyalty-service.paytm.com/api/fund-service/fundproxy/public/loyaltypoints/v4/checkbalance"), TuplesKt.to("enableSplashAds", bool), TuplesKt.to("enableRuAlertingSystem", bool2), TuplesKt.to("scrBrt", 80), TuplesKt.to("ambLightThres", 200), TuplesKt.to("appmngrUrlV3", "https://appmanager.paytm.com/paytm/v3/getkeys?"), TuplesKt.to("appmngrUrlV3http3", ""), TuplesKt.to("UpiWhiteListedUserFor_lite_bal_warmup", ""), TuplesKt.to("UpiRolloutPercentageFor_lite_bal_warmup", -1), TuplesKt.to("UpiRolloutPercentageRangeFor_lite_bal_warmup", ""), TuplesKt.to("appmngrUrlV3http3", "https://api.paytm.com/appmanager/paytm/v3/getkeys?"), TuplesKt.to("sqlite_timeout", numValueOf), TuplesKt.to("cellularNetworkAcquireTimeoutMs", Integer.valueOf(CellularNetworkHelper.DEFAULT_TIMEOUT_MS)), TuplesKt.to("oc234_identifier_masking", bool), TuplesKt.to("networkNqeStaleTtlMs", 30000L), TuplesKt.to("networkCronetBandwidthSignals", bool));
    }

    public static final void egsKh(GU39Hcg gU39Hcg) {
        gU39Hcg.q1ORKN();
        Zb.MY3jR.eszJ2B0a.dUI84(false);
        p015ac.AAnYcst.eszJ2B0a.zDWsfFRp(AppManagerHelper.getImplListener().getBuildType());
        gU39Hcg.osx7Pl0E().uYRSwDm(gU39Hcg.rjljd6i);
        gU39Hcg.eTQUrp(false, null);
    }

    public static final void jdF33N(long j10, GU39Hcg gU39Hcg, boolean z10, Exception it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j10;
        String str = gU39Hcg.rJCQt16;
        it2.getMessage();
        AppManagerHelper.getImplListener().logFirebaseRemoteConfigFetchCallEvent(false, it2.toString(), jElapsedRealtime, z10);
        if (z10) {
            gU39Hcg.f4bPf();
        }
        gU39Hcg.yxejkub = false;
    }

    public static final void nyeBEo(long j10, final GU39Hcg gU39Hcg, boolean z10, final Ub.MY3jR mY3jR, Task it2) {
        boolean z11;
        Intrinsics.checkNotNullParameter(it2, "it");
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j10;
        if (it2.jAM6dcNA()) {
            String str = gU39Hcg.rJCQt16;
            z11 = z10;
            AppManagerHelper.getImplListener().logFirebaseRemoteConfigFetchCallEvent(true, null, jElapsedRealtime, z11);
            if (z11) {
                gU39Hcg.zPJpxWz.osx7Pl0E().addOnCompleteListener(new OnCompleteListener() { // from class: Rb.W7Cnq5
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        GU39Hcg.wtGiK9b(this.njNibPNp, mY3jR, task);
                    }
                });
            }
        } else {
            z11 = z10;
            String str2 = gU39Hcg.rJCQt16;
            Exception excUTIfLNK0 = it2.uTIfLNK0();
            if (excUTIfLNK0 != null) {
                excUTIfLNK0.getMessage();
            }
            AppManagerListener implListener = AppManagerHelper.getImplListener();
            Exception excUTIfLNK1 = it2.uTIfLNK0();
            implListener.logFirebaseRemoteConfigFetchCallEvent(false, excUTIfLNK1 != null ? excUTIfLNK1.toString() : null, jElapsedRealtime, z11);
        }
        if (z11) {
            gU39Hcg.f4bPf();
        }
        gU39Hcg.yxejkub = false;
    }

    public static final void wtGiK9b(GU39Hcg gU39Hcg, Ub.MY3jR mY3jR, Task it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2.jAM6dcNA()) {
            String str = gU39Hcg.rJCQt16;
            if (mY3jR != null) {
                mY3jR.eszJ2B0a();
            }
            AppManagerHelper.getImplListener().logFirebaseRemoteConfigActivateEvent(true, null);
            return;
        }
        AppManagerListener implListener = AppManagerHelper.getImplListener();
        Exception excUTIfLNK0 = it2.uTIfLNK0();
        implListener.logFirebaseRemoteConfigActivateEvent(false, excUTIfLNK0 != null ? excUTIfLNK0.toString() : null);
        String str2 = gU39Hcg.rJCQt16;
        Exception excUTIfLNK1 = it2.uTIfLNK0();
        if (excUTIfLNK1 != null) {
            excUTIfLNK1.getMessage();
        }
    }

    public static final void z3luKc(GU39Hcg gU39Hcg, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.jAM6dcNA()) {
            gU39Hcg.q1ORKN.invoke();
        }
    }

    public final void d3penA() {
        p369m0.JQAVH jqavhQ1ORKN = p369m0.JQAVH.q1ORKN();
        Intrinsics.checkNotNullExpressionValue(jqavhQ1ORKN, "getInstance(...)");
        VI3TfJlk vI3TfJlkELbhX59K = new VI3TfJlk.AAnYcst().ivfTYNl(0L).eLbhX59K();
        Intrinsics.checkNotNullExpressionValue(vI3TfJlkELbhX59K, "build(...)");
        jqavhQ1ORKN.rtsRj(vI3TfJlkELbhX59K);
    }

    public final void eTQUrp(final boolean z10, final Ub.MY3jR mY3jR) {
        if (this.yxejkub || this.mTWLV >= AppManagerHelper.getImplListener().getFirebaseRemoteConfigMaxFetchAllowedCount()) {
            return;
        }
        this.yxejkub = true;
        this.mTWLV++;
        if (z10) {
            d3penA();
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        Intrinsics.checkNotNull(this.zPJpxWz.oZ7qYn().addOnCompleteListener(new OnCompleteListener() { // from class: Rb.MY3jR
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                GU39Hcg.nyeBEo(jElapsedRealtime, this, z10, mY3jR, task);
            }
        }).ivfTYNl(new OnFailureListener() { // from class: Rb.AAnYcst
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                GU39Hcg.jdF33N(jElapsedRealtime, this, z10, exc);
            }
        }));
    }

    public final void f4bPf() {
        p369m0.JQAVH jqavhQ1ORKN = p369m0.JQAVH.q1ORKN();
        Intrinsics.checkNotNullExpressionValue(jqavhQ1ORKN, "getInstance(...)");
        VI3TfJlk vI3TfJlkELbhX59K = new VI3TfJlk.AAnYcst().ivfTYNl(AppManagerHelper.getImplListener().getFirebaseRemoteConfigMinimumFetchInterval()).eLbhX59K();
        Intrinsics.checkNotNullExpressionValue(vI3TfJlkELbhX59K, "build(...)");
        jqavhQ1ORKN.rtsRj(vI3TfJlkELbhX59K);
    }

    public final void fk0tr() {
        this.zPJpxWz.osx7Pl0E().addOnCompleteListener(new OnCompleteListener() { // from class: Rb.RFQ3AA8
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                GU39Hcg.z3luKc(this.njNibPNp, task);
            }
        });
        this.zPJpxWz.dUI84(new AAnYcst());
        AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() { // from class: Rb.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                GU39Hcg.egsKh(this.njNibPNp);
            }
        });
    }

    public final void myMyVU(Context applicationContext, boolean z10, long j10, long j11, long j12, long j13) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        DataSyncManager.INSTANCE.scheduleSyncJob(applicationContext, j10, j11, j12, j13, z10);
    }

    public static final HashMap gA0EO() {
        Pair pair = TuplesKt.to(SFConstants.KEY_HOME_URL, SFConstants.HOME_BASE_URL);
        Pair pair2 = TuplesKt.to("key_child_site_id", "1");
        Pair pair3 = TuplesKt.to("key_site_id", "1");
        Pair pair4 = TuplesKt.to("apiThrottleLimit", 100);
        Pair pair5 = TuplesKt.to("leadAPIOnAppLaunch", "https://cart.paytm.com/v1/lead/launch");
        Pair pair6 = TuplesKt.to("flyoutCatalogUrl_v2", "https://storefront.paytm.com/v2/mobile/flyouts");
        Boolean bool = Boolean.FALSE;
        Pair pair7 = TuplesKt.to("enable_branch_sdk", bool);
        Boolean bool2 = Boolean.TRUE;
        return MapsKt.hashMapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, TuplesKt.to("upi_enabled", bool2), TuplesKt.to("notification_sdk_enabled", bool2), TuplesKt.to("notification_sdk_mall_enabled", bool), TuplesKt.to("error_sdk_enabled", bool2), TuplesKt.to("paytm_ga_enabled", bool2), TuplesKt.to("paytm_ga_mall_enabled", bool), TuplesKt.to("paytm_location_enabled", bool2), TuplesKt.to("paytm_call_logs_enabled", bool), TuplesKt.to("homescreen_quick_action_514", "[{\"activityKey\":\"scan_pay\",\"title\":\"Scan & Pay\",\"imageName\":\"ScanAndPay3d\",\"deeplinkUrl\":\"paytmmp://pay-scanqr\"},{\"activityKey\":\"send_money\",\"title\":\"Send Money\",\"imageName\":\"SendMoney3d\",\"deeplinkUrl\":\"paytmmp://cash_wallet?featuretype=money_transfer\",\"subtitle\":\"Current Balance is Rs. %f\"},{\"activityKey\":\"recharge_pay_bill\",\"title\":\"Recharge & Pay Bill\",\"imageName\":\"Recharge&PayBill3d\",\"deeplinkUrl\":\"paytmmp://sflanding?url=https://storefront.paytm.com/v2/h/recharges-storefront&title=jr_recharge_sf_title&backbtn=true&vertical=rechargeAndUtilities\"},{\"activityKey\":\"cash_wallet\",\"title\":\"A/c Balance & History\",\"imageName\":\"Balance&History3d\",\"deeplinkUrl\":\"paytmmp://cash_wallet?featuretype=cash_ledger\",\"subtitle\":\"Current Balance is Rs. %f\"}]"), TuplesKt.to("offlineConfig", "https://accounts.paytm.com/offline/config"), TuplesKt.to("tag_threshold_number", 6), TuplesKt.to("crashOnDiffUtilInternalCrash", bool), TuplesKt.to("integrityConfig", lqJkkIVotwJU.OaIECDuRM));
    }
}
