package com.paytm.contactsSdk;

import N7.MY3jR;
import android.content.Context;
import android.net.Uri;
import android.provider.ContactsContract;
import androidx.work.LksRT6;
import androidx.work.N1vNRFSd;
import com.paytm.contactsSdk.api.ContactsProvider;
import com.paytm.contactsSdk.api.ContactsProviderHelper;
import com.paytm.contactsSdk.api.enumeration.AddApiSyncType;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.contactsSdk.database.ContactChangeObserver;
import com.paytm.contactsSdk.database.ContactsDatabase;
import com.paytm.contactsSdk.manager.DatabaseManager;
import com.paytm.contactsSdk.utils.ContactPrefUtils;
import com.paytm.contactsSdk.utils.ContactUtil;
import com.paytm.contactsSdk.workManager.ContactsSyncWorker;
import com.paytm.contactsSdk.workManager.DeleteSyncWorker;
import com.paytm.contactsSdk.workManager.EnrichmentDataSyncWorker;
import com.paytm.contactsSdk.workManager.HealthApiWorker;
import com.paytm.contactsSdk.workManager.ServerSyncManager;
import com.paytm.contactsSdk.workManager.ServerSyncManager$startContactSyncRemote$1;
import com.paytm.contactsSdk.workManager.UploadNewContactsWorker;
import com.paytm.taskpilot.JQAVH;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.contactsdk.ContactSDKInterfaceImpl;
import net.one97.paytm.ups.UpsSdk;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p345l7.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0019\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0018\u0010\u0014J\u000f\u0010\u001b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001a\u0010\u0014J\u000f\u0010\u001d\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001c\u0010\u0014J\u000f\u0010\u001f\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010!\u001a\u00020\u0006H\u0000¢\u0006\u0004\b \u0010\u0014J\u000f\u0010#\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\"\u0010\u0014J\r\u0010$\u001a\u00020\t¢\u0006\u0004\b$\u0010\u0003J\r\u0010%\u001a\u00020\u0006¢\u0006\u0004\b%\u0010\u0014J\u000f\u0010'\u001a\u00020\tH\u0000¢\u0006\u0004\b&\u0010\u0003J\r\u0010(\u001a\u00020\t¢\u0006\u0004\b(\u0010\u0003J\u0013\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060)¢\u0006\u0004\b*\u0010+J\u0017\u0010/\u001a\u00020\t2\u0006\u0010,\u001a\u00020\u0006H\u0000¢\u0006\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\"\u00108\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b8\u00107\u001a\u0004\b9\u0010\u0014\"\u0004\b:\u0010.R\"\u0010;\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b;\u00107\u001a\u0004\b<\u0010\u0014\"\u0004\b=\u0010.R\"\u0010>\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b>\u00107\u001a\u0004\b?\u0010\u0014\"\u0004\b@\u0010.R\"\u0010A\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bA\u00107\u001a\u0004\bB\u0010\u0014\"\u0004\bC\u0010.R\"\u0010E\u001a\u00020D8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010K\u001a\u00020\u00048\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0014\u0010Q\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\bQ\u0010RR\"\u0010S\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bS\u00107\u001a\u0004\bT\u0010\u0014\"\u0004\bU\u0010.R\"\u0010V\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bV\u00107\u001a\u0004\bW\u0010\u0014\"\u0004\bX\u0010.R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010Z¨\u0006["}, d2 = {"Lcom/paytm/contactsSdk/ContactsSdk;", "", "<init>", "()V", "Lcom/paytm/contactsSdk/ContactsSDKApplicationInterface;", "provider", "", "init", "(Lcom/paytm/contactsSdk/ContactsSDKApplicationInterface;)Z", "", "startWorkerSync", "", "getBaseURL$contacts_sdk_release", "()Ljava/lang/String;", "getBaseURL", "", "getWorkManagerRetryInterval$contacts_sdk_release", "()I", "getWorkManagerRetryInterval", "isDbSyncInProgress$contacts_sdk_release", "()Z", "isDbSyncInProgress", "isDeltaSyncInProgress$contacts_sdk_release", "isDeltaSyncInProgress", "isDeltaSyncCalled$contacts_sdk_release", "isDeltaSyncCalled", "isSyncInProgress$contacts_sdk_release", "isSyncInProgress", "updateSyncInProgress$contacts_sdk_release", "updateSyncInProgress", "resetSyncInProgress$contacts_sdk_release", "resetSyncInProgress", "isContactsSDKRemoteSyncEnabled$contacts_sdk_release", "isContactsSDKRemoteSyncEnabled", "isContactsSDKLocalSyncEnabled$contacts_sdk_release", "isContactsSDKLocalSyncEnabled", "onLogout", "isLoggedIn", "registerContactObserver$contacts_sdk_release", "registerContactObserver", "unRegisterContactObserver", "Lkotlinx/coroutines/flow/CWlPQz9u;", "isComsQueryInProgress", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "isQueryInProgress", "updateComsQueryProgress$contacts_sdk_release", "(Z)V", "updateComsQueryProgress", "Lcom/paytm/contactsSdk/database/ContactChangeObserver;", "contentObserver", "Lcom/paytm/contactsSdk/database/ContactChangeObserver;", "Landroid/content/Context;", "appContext", "Landroid/content/Context;", "isInitDone", "Z", "dbSyncInProgress", "getDbSyncInProgress$contacts_sdk_release", "setDbSyncInProgress$contacts_sdk_release", "deltaSyncInProgress", "getDeltaSyncInProgress$contacts_sdk_release", "setDeltaSyncInProgress$contacts_sdk_release", "remoteSyncInProgress", "getRemoteSyncInProgress$contacts_sdk_release", "setRemoteSyncInProgress$contacts_sdk_release", "syncInProgress", "getSyncInProgress$contacts_sdk_release", "setSyncInProgress$contacts_sdk_release", "Lcom/paytm/contactsSdk/api/enumeration/AddApiSyncType;", "syncTypeForAddApi", "Lcom/paytm/contactsSdk/api/enumeration/AddApiSyncType;", "getSyncTypeForAddApi$contacts_sdk_release", "()Lcom/paytm/contactsSdk/api/enumeration/AddApiSyncType;", "setSyncTypeForAddApi$contacts_sdk_release", "(Lcom/paytm/contactsSdk/api/enumeration/AddApiSyncType;)V", "contactsSDKApplicationInterface", "Lcom/paytm/contactsSdk/ContactsSDKApplicationInterface;", "getContactsSDKApplicationInterface$contacts_sdk_release", "()Lcom/paytm/contactsSdk/ContactsSDKApplicationInterface;", "setContactsSDKApplicationInterface$contacts_sdk_release", "(Lcom/paytm/contactsSdk/ContactsSDKApplicationInterface;)V", RkpDetection.RKP_TAG, "Ljava/lang/String;", "deltaSyncCalled", "getDeltaSyncCalled$contacts_sdk_release", "setDeltaSyncCalled$contacts_sdk_release", "reSyncForNewUser", "getReSyncForNewUser$contacts_sdk_release", "setReSyncForNewUser$contacts_sdk_release", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lkotlinx/coroutines/flow/ItX6BnZf;", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ContactsSdk {
    public static final ContactsSdk INSTANCE;
    private static final String TAG = "ContactsSdk";
    private static Context appContext;
    public static ContactsSDKApplicationInterface contactsSDKApplicationInterface;
    private static ContactChangeObserver contentObserver;
    private static boolean dbSyncInProgress;
    private static boolean deltaSyncCalled;
    private static boolean deltaSyncInProgress;
    private static boolean isInitDone;
    private static final ItX6BnZf isQueryInProgress;
    private static boolean reSyncForNewUser;
    private static boolean remoteSyncInProgress;
    private static boolean syncInProgress;
    private static volatile AddApiSyncType syncTypeForAddApi;

    static {
        ContactsSdk contactsSdk = new ContactsSdk();
        INSTANCE = contactsSdk;
        syncTypeForAddApi = AddApiSyncType.DELTA_SYNC;
        isQueryInProgress = FsJiNjAN.eszJ2B0a(Boolean.FALSE);
        try {
            try {
                ContactSDKInterfaceImpl contactSDKInterfaceImpl = ContactSDKInterfaceImpl.INSTANCE;
                Object obj = ContactSDKInterfaceImpl.class.getField("INSTANCE").get(ContactSDKInterfaceImpl.class);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.paytm.contactsSdk.ContactsSDKApplicationInterface");
                contactsSdk.setContactsSDKApplicationInterface$contacts_sdk_release((ContactsSDKApplicationInterface) obj);
                contactsSdk.init(contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release());
            } catch (ClassNotFoundException unused) {
                Class<?> cls = Class.forName("com.example.contactsapp.ContactSDKApplicationInterfaceImpl");
                Field field = cls.getField("INSTANCE");
                ContactsSdk contactsSdk2 = INSTANCE;
                Object obj2 = field.get(cls);
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.paytm.contactsSdk.ContactsSDKApplicationInterface");
                contactsSdk2.setContactsSDKApplicationInterface$contacts_sdk_release((ContactsSDKApplicationInterface) obj2);
                contactsSdk2.init(contactsSdk2.getContactsSDKApplicationInterface$contacts_sdk_release());
            }
        } catch (ClassNotFoundException unused2) {
            INSTANCE.getClass();
        }
    }

    private ContactsSdk() {
    }

    public final String getBaseURL$contacts_sdk_release() {
        return getContactsSDKApplicationInterface$contacts_sdk_release().getContactsSdkBaseURL();
    }

    public final ContactsSDKApplicationInterface getContactsSDKApplicationInterface$contacts_sdk_release() {
        ContactsSDKApplicationInterface contactsSDKApplicationInterface2 = contactsSDKApplicationInterface;
        if (contactsSDKApplicationInterface2 != null) {
            return contactsSDKApplicationInterface2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contactsSDKApplicationInterface");
        return null;
    }

    public final boolean getDbSyncInProgress$contacts_sdk_release() {
        return dbSyncInProgress;
    }

    public final boolean getDeltaSyncCalled$contacts_sdk_release() {
        return deltaSyncCalled;
    }

    public final boolean getDeltaSyncInProgress$contacts_sdk_release() {
        return deltaSyncInProgress;
    }

    public final boolean getReSyncForNewUser$contacts_sdk_release() {
        return reSyncForNewUser;
    }

    public final boolean getRemoteSyncInProgress$contacts_sdk_release() {
        return remoteSyncInProgress;
    }

    public final boolean getSyncInProgress$contacts_sdk_release() {
        return syncInProgress;
    }

    public final AddApiSyncType getSyncTypeForAddApi$contacts_sdk_release() {
        return syncTypeForAddApi;
    }

    public final int getWorkManagerRetryInterval$contacts_sdk_release() {
        return getContactsSDKApplicationInterface$contacts_sdk_release().getWorkManagerRetryInterval();
    }

    public final boolean init(ContactsSDKApplicationInterface provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        boolean z10 = isInitDone;
        if (z10) {
            return z10;
        }
        appContext = provider.getApplicationContext();
        setContactsSDKApplicationInterface$contacts_sdk_release(provider);
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        if (!DatabaseManager.initDone) {
            DatabaseManager.initDone = true;
            DatabaseManager.database = ContactsDatabase.Companion.getInstance(context);
        }
        isInitDone = true;
        return isInitDone;
    }

    public final CWlPQz9u isComsQueryInProgress() {
        return Lx1jI.aXYSYCVY(isQueryInProgress);
    }

    public final boolean isContactsSDKLocalSyncEnabled$contacts_sdk_release() {
        return getContactsSDKApplicationInterface$contacts_sdk_release().isContactsSDKLocalSyncEnabled();
    }

    public final boolean isContactsSDKRemoteSyncEnabled$contacts_sdk_release() {
        return getContactsSDKApplicationInterface$contacts_sdk_release().isContactsSDKRemoteSyncEnabled();
    }

    public final synchronized boolean isDbSyncInProgress$contacts_sdk_release() {
        return dbSyncInProgress;
    }

    public final synchronized boolean isDeltaSyncCalled$contacts_sdk_release() {
        return deltaSyncCalled;
    }

    public final synchronized boolean isDeltaSyncInProgress$contacts_sdk_release() {
        return deltaSyncInProgress;
    }

    public final boolean isLoggedIn() {
        return UpsSdk.INSTANCE.isLoggedIn();
    }

    public final synchronized boolean isSyncInProgress$contacts_sdk_release() {
        return syncInProgress;
    }

    public final void onLogout() {
        unRegisterContactObserver();
        ContactsProviderHelper contactsProviderHelper = ContactsProviderHelper.INSTANCE;
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        contactsProviderHelper.stopAllWork$contacts_sdk_release(context);
        ServerSyncManager.syncTimestamp = 0L;
        if (isInitDone) {
            UpsSdk.INSTANCE.onLogout();
        }
    }

    public final void registerContactObserver$contacts_sdk_release() {
        if (contentObserver == null) {
            MY3jR mY3jR = MY3jR.eszJ2B0a;
            Context context = appContext;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appContext");
                context = null;
            }
            if (mY3jR.eszJ2B0a(context, new String[]{"android.permission.READ_CONTACTS"})) {
                ContactChangeObserver contactChangeObserver = new ContactChangeObserver();
                contentObserver = contactChangeObserver;
                Uri uri = ContactsContract.Contacts.CONTENT_URI;
                Context context3 = appContext;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appContext");
                } else {
                    context2 = context3;
                }
                context2.getContentResolver().registerContentObserver(uri, false, contactChangeObserver);
                INSTANCE.getClass();
            }
        }
    }

    public final synchronized void resetSyncInProgress$contacts_sdk_release() {
        syncInProgress = false;
    }

    public final void setContactsSDKApplicationInterface$contacts_sdk_release(ContactsSDKApplicationInterface contactsSDKApplicationInterface2) {
        Intrinsics.checkNotNullParameter(contactsSDKApplicationInterface2, "<set-?>");
        contactsSDKApplicationInterface = contactsSDKApplicationInterface2;
    }

    public final void setDbSyncInProgress$contacts_sdk_release(boolean z10) {
        dbSyncInProgress = z10;
    }

    public final void setDeltaSyncCalled$contacts_sdk_release(boolean z10) {
        deltaSyncCalled = z10;
    }

    public final void setDeltaSyncInProgress$contacts_sdk_release(boolean z10) {
        deltaSyncInProgress = z10;
    }

    public final void setReSyncForNewUser$contacts_sdk_release(boolean z10) {
        reSyncForNewUser = z10;
    }

    public final void setRemoteSyncInProgress$contacts_sdk_release(boolean z10) {
        remoteSyncInProgress = z10;
    }

    public final void setSyncInProgress$contacts_sdk_release(boolean z10) {
        syncInProgress = z10;
    }

    public final void setSyncTypeForAddApi$contacts_sdk_release(AddApiSyncType addApiSyncType) {
        Intrinsics.checkNotNullParameter(addApiSyncType, "<set-?>");
        syncTypeForAddApi = addApiSyncType;
    }

    public final void startWorkerSync() {
        ContactUtil.INSTANCE.setFirstCheckPermission$contacts_sdk_release(true);
        registerContactObserver$contacts_sdk_release();
        ContactPrefUtils contactPrefUtils = ContactPrefUtils.INSTANCE;
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        if (contactPrefUtils.getSearchTimeStamp(context) <= 0) {
            HealthApiWorker.reSyncForHealth = true;
            syncTypeForAddApi = AddApiSyncType.FIRST_SYNC;
        }
        Context context2 = appContext;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context2 = null;
        }
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(context2, "context");
        JQAVH.MY3jR mY3jR = JQAVH.eszJ2B0a;
        JQAVH jqavhEszJ2B0a = mY3jR.eszJ2B0a(context2);
        ContactsSdk contactsSdk = INSTANCE;
        if (contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().enableAddAndDeleteApisSupport()) {
            int i10 = DeleteSyncWorker.$r8$clinit;
            Intrinsics.checkNotNullExpressionValue("DeleteSyncWorker", "<get-TAG>(...)");
            jqavhEszJ2B0a.eLbhX59K("DeleteSyncWorker");
            int i11 = UploadNewContactsWorker.$r8$clinit;
            Intrinsics.checkNotNullExpressionValue("UploadNewContactsWorker", "<get-TAG>(...)");
            jqavhEszJ2B0a.eLbhX59K("UploadNewContactsWorker");
        }
        int i12 = EnrichmentDataSyncWorker.$r8$clinit;
        Intrinsics.checkNotNullExpressionValue("EnrichmentDataSyncWorker", "<get-TAG>(...)");
        jqavhEszJ2B0a.eLbhX59K("EnrichmentDataSyncWorker");
        if (contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().enableRemoteSyncOptimisation()) {
            jqavhEszJ2B0a.eLbhX59K(ContactsConstant.CONTACT_SYNC_WORKER_TAG);
        }
        ContactsProvider contactsProvider = ContactsProvider.INSTANCE;
        contactsProvider.reSyncNewUser$contacts_sdk_release();
        JQAVH jqavhEszJ2B0a2 = mY3jR.eszJ2B0a(context2);
        if (contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().enableRemoteSyncOptimisation()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new ServerSyncManager$startContactSyncRemote$1(context2, null), 3, null);
        } else {
            jqavhEszJ2B0a2.dUI84(p376m7.MY3jR.CONTACTS_SYNC_WORKER_COMS, AAnYcst.KEEP, new o7.AAnYcst.MY3jR(ContactsSyncWorker.class, contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().contactsSyncInterval() <= 15 ? 360L : contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().contactsSyncInterval()).eszJ2B0a(ContactsConstant.CONTACT_SYNC_WORKER_TAG).yxejkub(new N1vNRFSd.MY3jR().aXYSYCVY(LksRT6.CONNECTED).eszJ2B0a()).aXYSYCVY());
        }
        jqavhEszJ2B0a2.dUI84(p376m7.MY3jR.HEALTH_API_SYNC_WORKER_COMS, AAnYcst.KEEP, new o7.AAnYcst.MY3jR(HealthApiWorker.class, contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().healthApiInterval()).eszJ2B0a("HealthApiWorker").yxejkub(new N1vNRFSd.MY3jR().aXYSYCVY(LksRT6.CONNECTED).eszJ2B0a()).aXYSYCVY());
        if (getContactsSDKApplicationInterface$contacts_sdk_release().enableRemoteSyncOptimisation() || isDbSyncInProgress$contacts_sdk_release()) {
            return;
        }
        contactsProvider.syncLocally$contacts_sdk_release();
    }

    public final void unRegisterContactObserver() {
        ContactChangeObserver contactChangeObserver = contentObserver;
        if (contactChangeObserver != null) {
            Context context = appContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appContext");
                context = null;
            }
            context.getContentResolver().unregisterContentObserver(contactChangeObserver);
            contentObserver = null;
            INSTANCE.getClass();
        }
    }

    public final void updateComsQueryProgress$contacts_sdk_release(boolean isQueryInProgress2) {
        isQueryInProgress.setValue(Boolean.valueOf(isQueryInProgress2));
    }

    public final synchronized boolean updateSyncInProgress$contacts_sdk_release() {
        if (syncInProgress) {
            return false;
        }
        syncInProgress = true;
        return true;
    }
}
