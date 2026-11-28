package p376m7;

import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.ppssdk.fileDownload.BankPPSFileDownloadUtils;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'APP_MANAGER' uses external variables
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
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MY3jR[] $VALUES;
    public static final MY3jR ACCEPT_PAYMENT_MEDIA_DOWNLOADER;
    public static final MY3jR ADS_SDK_SESSION_JOB;
    public static final MY3jR APP_ICON_UPDATE;
    public static final MY3jR APP_MANAGER;
    public static final MY3jR AUTH_ENCRYPTED_TOKEN_WORKER;
    public static final MY3jR CHAT_DB_CLEANUP;
    public static final MY3jR CONTACTS_SYNC_WORKER_COMS;
    public static final C1559MY3jR Companion;
    public static final MY3jR ENRICH_CONTACTS_WORKER_COMS;
    public static final MY3jR ERROR_SDK_SYNC_EVENT_JOB;
    public static final MY3jR FILE_DOWNLOAD;
    public static final MY3jR FIRE_SIGNAL_ON_FINISH;
    public static final MY3jR GET_LOCATION;
    public static final MY3jR HEALTH_API_SYNC_WORKER_COMS;
    public static final MY3jR HOME_DROP_NOTIFICATION;
    public static final MY3jR INAPP_CONFIG_EVENT;
    public static final MY3jR INAPP_CONFIG_REFRESH;
    public static final MY3jR ML_FILE_DOWNLOAD_WORKER;
    public static final MY3jR MP_TOPIC_WORKER;
    public static final MY3jR MT_COLLECT_SCHEDULER;
    public static final MY3jR NOTIFICATION_CAROUSEL_WORKER;
    public static final MY3jR NOTIFICATION_WORKER;
    public static final MY3jR PASSBOOK_SYNC_MANAGER;
    public static final MY3jR POST_TXN_COLLECT_SCHEDULER;
    public static final MY3jR POST_TXN_SCHEDULER;
    public static final MY3jR PUSH_FETCH_FLASH_MSG;
    public static final MY3jR PUSH_FETCH_REMOTE_CONFIG;
    public static final MY3jR PUSH_FLASH_MSG_STATUS;
    public static final MY3jR PUSH_GET_FCM_TOKEN;
    public static final MY3jR PUSH_LOGIN_JOB;
    public static final MY3jR PUSH_LOGOUT_JOB;
    public static final MY3jR PUSH_SIGNAL_SYNC;
    public static final MY3jR RECHARGE_RECENTS;
    public static final MY3jR REMOTE_SYNC_CONTACTS_WORKER_COMS;
    public static final MY3jR REMOVE_EXPIRED_ITEM;
    public static final MY3jR SAMPLE_JOB_TEST3;
    public static final MY3jR SAMPLE_JOB_TEST3_PERIODIC;
    public static final MY3jR SAMPLE_JOB_TEST4;
    public static final MY3jR SAMPLE_JOB_TEST4_PERIODIC;
    public static final MY3jR SAMPLE_JOB_TEST5;
    public static final MY3jR SIGNAL_SYNC;
    public static final MY3jR SILENT_DEB_WORKER_AUTH;
    public static final MY3jR SMS_SDK_PERIODIC;
    public static final MY3jR TOKENIZATION_REPLINISHMENT;
    private String uniqueName;
    private CJRCommonNetworkCall.VerticalId verticalId;
    private f7.MY3jR.AAnYcst workerType;

    /* JADX INFO: renamed from: m7.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1559MY3jR {
        public /* synthetic */ C1559MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a(String uniqueName) {
            Intrinsics.checkNotNullParameter(uniqueName, "uniqueName");
            for (MY3jR mY3jR : MY3jR.values()) {
                if (Intrinsics.areEqual(mY3jR.getUniqueName(), uniqueName)) {
                    return mY3jR;
                }
            }
            return null;
        }

        public C1559MY3jR() {
        }
    }

    private static final /* synthetic */ MY3jR[] $values() {
        return new MY3jR[]{APP_MANAGER, SMS_SDK_PERIODIC, CHAT_DB_CLEANUP, REMOVE_EXPIRED_ITEM, ERROR_SDK_SYNC_EVENT_JOB, TOKENIZATION_REPLINISHMENT, AUTH_ENCRYPTED_TOKEN_WORKER, RECHARGE_RECENTS, ACCEPT_PAYMENT_MEDIA_DOWNLOADER, MP_TOPIC_WORKER, FILE_DOWNLOAD, POST_TXN_COLLECT_SCHEDULER, MT_COLLECT_SCHEDULER, POST_TXN_SCHEDULER, PUSH_SIGNAL_SYNC, SIGNAL_SYNC, PUSH_LOGOUT_JOB, PUSH_LOGIN_JOB, PUSH_GET_FCM_TOKEN, PUSH_FETCH_REMOTE_CONFIG, GET_LOCATION, PUSH_FLASH_MSG_STATUS, PUSH_FETCH_FLASH_MSG, CONTACTS_SYNC_WORKER_COMS, HEALTH_API_SYNC_WORKER_COMS, REMOTE_SYNC_CONTACTS_WORKER_COMS, ENRICH_CONTACTS_WORKER_COMS, ADS_SDK_SESSION_JOB, INAPP_CONFIG_REFRESH, INAPP_CONFIG_EVENT, PASSBOOK_SYNC_MANAGER, SILENT_DEB_WORKER_AUTH, ML_FILE_DOWNLOAD_WORKER, FIRE_SIGNAL_ON_FINISH, NOTIFICATION_WORKER, NOTIFICATION_CAROUSEL_WORKER, HOME_DROP_NOTIFICATION, APP_ICON_UPDATE, SAMPLE_JOB_TEST3, SAMPLE_JOB_TEST3_PERIODIC, SAMPLE_JOB_TEST4, SAMPLE_JOB_TEST4_PERIODIC, SAMPLE_JOB_TEST5};
    }

    static {
        CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.JARVIS;
        f7.MY3jR.AAnYcst aAnYcst = f7.MY3jR.AAnYcst.ONETIME;
        APP_MANAGER = new MY3jR("APP_MANAGER", 0, "SyncAndSaveWork", verticalId, aAnYcst);
        CJRCommonNetworkCall.VerticalId verticalId2 = CJRCommonNetworkCall.VerticalId.SMS;
        f7.MY3jR.AAnYcst aAnYcst2 = f7.MY3jR.AAnYcst.PERIODIC;
        SMS_SDK_PERIODIC = new MY3jR("SMS_SDK_PERIODIC", 1, "sms-process-worker", verticalId2, aAnYcst2);
        CHAT_DB_CLEANUP = new MY3jR("CHAT_DB_CLEANUP", 2, "DbCleanUpWorker", CJRCommonNetworkCall.VerticalId.CHAT, aAnYcst2);
        CJRCommonNetworkCall.VerticalId verticalId3 = CJRCommonNetworkCall.VerticalId.HOME;
        REMOVE_EXPIRED_ITEM = new MY3jR("REMOVE_EXPIRED_ITEM", 3, "remove_expired_item", verticalId3, aAnYcst2);
        ERROR_SDK_SYNC_EVENT_JOB = new MY3jR("ERROR_SDK_SYNC_EVENT_JOB", 4, "sync_error_sdk_events_tag", CJRCommonNetworkCall.VerticalId.ERROR_SDK, aAnYcst);
        TOKENIZATION_REPLINISHMENT = new MY3jR("TOKENIZATION_REPLINISHMENT", 5, "ReplenishWorker", CJRCommonNetworkCall.VerticalId.TOKENIZATION, aAnYcst2);
        CJRCommonNetworkCall.VerticalId verticalId4 = CJRCommonNetworkCall.VerticalId.AUTH;
        AUTH_ENCRYPTED_TOKEN_WORKER = new MY3jR("AUTH_ENCRYPTED_TOKEN_WORKER", 6, "EncryptedTokenWorker", verticalId4, aAnYcst);
        RECHARGE_RECENTS = new MY3jR("RECHARGE_RECENTS", 7, "recharge-recents-loader-worker", CJRCommonNetworkCall.VerticalId.RECHARGES, aAnYcst);
        CJRCommonNetworkCall.VerticalId verticalId5 = CJRCommonNetworkCall.VerticalId.ACCEPTPAYMENT;
        ACCEPT_PAYMENT_MEDIA_DOWNLOADER = new MY3jR("ACCEPT_PAYMENT_MEDIA_DOWNLOADER", 8, "MediaFilesDownloadWorker", verticalId5, aAnYcst);
        MP_TOPIC_WORKER = new MY3jR("MP_TOPIC_WORKER", 9, "MPTopicWorker", verticalId5, aAnYcst);
        CJRCommonNetworkCall.VerticalId verticalId6 = CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER;
        FILE_DOWNLOAD = new MY3jR("FILE_DOWNLOAD", 10, BankPPSFileDownloadUtils.TAG, verticalId6, aAnYcst);
        POST_TXN_COLLECT_SCHEDULER = new MY3jR("POST_TXN_COLLECT_SCHEDULER", 11, "PostTxnCollectScheduler", verticalId6, aAnYcst);
        MT_COLLECT_SCHEDULER = new MY3jR("MT_COLLECT_SCHEDULER", 12, "MTCollectScheduler", verticalId6, aAnYcst);
        POST_TXN_SCHEDULER = new MY3jR("POST_TXN_SCHEDULER", 13, "PostTxnScheduler", verticalId6, aAnYcst);
        CJRCommonNetworkCall.VerticalId verticalId7 = CJRCommonNetworkCall.VerticalId.NOTIFICATION_SDK;
        PUSH_SIGNAL_SYNC = new MY3jR("PUSH_SIGNAL_SYNC", 14, "push_signal_sync_events_tag", verticalId7, aAnYcst);
        SIGNAL_SYNC = new MY3jR("SIGNAL_SYNC", 15, "signal_sync_events_tag", verticalId7, aAnYcst);
        PUSH_LOGOUT_JOB = new MY3jR("PUSH_LOGOUT_JOB", 16, "push_logout_job", verticalId7, aAnYcst);
        PUSH_LOGIN_JOB = new MY3jR("PUSH_LOGIN_JOB", 17, "push_login_job", verticalId7, aAnYcst);
        PUSH_GET_FCM_TOKEN = new MY3jR("PUSH_GET_FCM_TOKEN", 18, "push_get_fcm_token", verticalId7, aAnYcst);
        PUSH_FETCH_REMOTE_CONFIG = new MY3jR("PUSH_FETCH_REMOTE_CONFIG", 19, "push_fetch_remote_config", verticalId7, aAnYcst);
        GET_LOCATION = new MY3jR("GET_LOCATION", 20, "get_location_tag", verticalId7, aAnYcst);
        PUSH_FLASH_MSG_STATUS = new MY3jR("PUSH_FLASH_MSG_STATUS", 21, "push_flash_msg_status", verticalId7, aAnYcst);
        PUSH_FETCH_FLASH_MSG = new MY3jR("PUSH_FETCH_FLASH_MSG", 22, "push_fetch_flash_msg", verticalId7, aAnYcst);
        CJRCommonNetworkCall.VerticalId verticalId8 = CJRCommonNetworkCall.VerticalId.COMS;
        CONTACTS_SYNC_WORKER_COMS = new MY3jR("CONTACTS_SYNC_WORKER_COMS", 23, ContactsConstant.CONTACT_SYNC_WORKER_TAG, verticalId8, aAnYcst2);
        HEALTH_API_SYNC_WORKER_COMS = new MY3jR("HEALTH_API_SYNC_WORKER_COMS", 24, "HealthApiWorker", verticalId8, aAnYcst2);
        REMOTE_SYNC_CONTACTS_WORKER_COMS = new MY3jR("REMOTE_SYNC_CONTACTS_WORKER_COMS", 25, "RemoteSyncContactsWorker", verticalId8, aAnYcst);
        ENRICH_CONTACTS_WORKER_COMS = new MY3jR("ENRICH_CONTACTS_WORKER_COMS", 26, "EnrichmentDataSyncWorker", verticalId8, aAnYcst);
        ADS_SDK_SESSION_JOB = new MY3jR("ADS_SDK_SESSION_JOB", 27, "paytm_ads_session", CJRCommonNetworkCall.VerticalId.ADS, aAnYcst);
        INAPP_CONFIG_REFRESH = new MY3jR("INAPP_CONFIG_REFRESH", 28, "inapp_config_refresh", verticalId3, aAnYcst);
        INAPP_CONFIG_EVENT = new MY3jR("INAPP_CONFIG_EVENT", 29, "inapp_config_event", verticalId3, aAnYcst);
        PASSBOOK_SYNC_MANAGER = new MY3jR("PASSBOOK_SYNC_MANAGER", 30, "passbook_sync_manager_v2", CJRCommonNetworkCall.VerticalId.TPAP_PASSBOOK, aAnYcst2);
        SILENT_DEB_WORKER_AUTH = new MY3jR("SILENT_DEB_WORKER_AUTH", 31, "SilentDebPollingWorker", verticalId4, aAnYcst);
        ML_FILE_DOWNLOAD_WORKER = new MY3jR("ML_FILE_DOWNLOAD_WORKER", 32, "ml_file_download", verticalId2, aAnYcst);
        FIRE_SIGNAL_ON_FINISH = new MY3jR("FIRE_SIGNAL_ON_FINISH", 33, "fire_signal_on_finish", verticalId3, aAnYcst);
        NOTIFICATION_WORKER = new MY3jR("NOTIFICATION_WORKER", 34, "NotificationWorker", verticalId7, aAnYcst);
        NOTIFICATION_CAROUSEL_WORKER = new MY3jR("NOTIFICATION_CAROUSEL_WORKER", 35, "NotificationCarouselWorker", verticalId7, aAnYcst);
        HOME_DROP_NOTIFICATION = new MY3jR("HOME_DROP_NOTIFICATION", 36, "home_drop_notification", verticalId3, aAnYcst);
        APP_ICON_UPDATE = new MY3jR("APP_ICON_UPDATE", 37, "appIconUpdateWorker", verticalId3, aAnYcst);
        SAMPLE_JOB_TEST3 = new MY3jR("SAMPLE_JOB_TEST3", 38, "SAMPLE_JOB_TEST3", verticalId2, aAnYcst);
        SAMPLE_JOB_TEST3_PERIODIC = new MY3jR("SAMPLE_JOB_TEST3_PERIODIC", 39, "SAMPLE_JOB_TEST3_PERIODIC", verticalId2, aAnYcst2);
        CJRCommonNetworkCall.VerticalId verticalId9 = CJRCommonNetworkCall.VerticalId.PAYMENTSBANK;
        SAMPLE_JOB_TEST4 = new MY3jR("SAMPLE_JOB_TEST4", 40, "SAMPLE_JOB_TEST4", verticalId9, aAnYcst);
        SAMPLE_JOB_TEST4_PERIODIC = new MY3jR("SAMPLE_JOB_TEST4_PERIODIC", 41, "SAMPLE_JOB_TEST4_PERIODIC", verticalId9, aAnYcst2);
        SAMPLE_JOB_TEST5 = new MY3jR("SAMPLE_JOB_TEST5", 42, "SAMPLE_JOB_TEST5", verticalId, aAnYcst);
        MY3jR[] mY3jRArr$values = $values();
        $VALUES = mY3jRArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(mY3jRArr$values);
        Companion = new C1559MY3jR(null);
    }

    private MY3jR(String str, int i10, String str2, CJRCommonNetworkCall.VerticalId verticalId, f7.MY3jR.AAnYcst aAnYcst) {
        super(str, i10);
        this.uniqueName = str2;
        this.verticalId = verticalId;
        this.workerType = aAnYcst;
    }

    public static EnumEntries<MY3jR> getEntries() {
        return $ENTRIES;
    }

    public static MY3jR valueOf(String str) {
        return (MY3jR) Enum.valueOf(MY3jR.class, str);
    }

    public static MY3jR[] values() {
        return (MY3jR[]) $VALUES.clone();
    }

    public final String getUniqueName() {
        return this.uniqueName;
    }

    public final CJRCommonNetworkCall.VerticalId getVerticalId() {
        return this.verticalId;
    }

    public final f7.MY3jR.AAnYcst getWorkerType() {
        return this.workerType;
    }

    public final void setUniqueName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uniqueName = str;
    }

    public final void setVerticalId(CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(verticalId, "<set-?>");
        this.verticalId = verticalId;
    }

    public final void setWorkerType(f7.MY3jR.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<set-?>");
        this.workerType = aAnYcst;
    }
}
