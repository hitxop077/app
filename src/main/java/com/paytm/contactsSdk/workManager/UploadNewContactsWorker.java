package com.paytm.contactsSdk.workManager;

import X7.bmQ.LXsi;
import android.app.Application;
import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.XR9Xco;
import com.google.gson.Gson;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.api.ContactsConsent;
import com.paytm.contactsSdk.api.ContactsProvider;
import com.paytm.contactsSdk.api.enumeration.AddApiSyncType;
import com.paytm.contactsSdk.api.enumeration.SyncStage;
import com.paytm.contactsSdk.api.model.Resource;
import com.paytm.contactsSdk.database.ContactsDatabase;
import com.paytm.contactsSdk.database.daos.ContactsDao;
import com.paytm.contactsSdk.manager.DatabaseManager;
import com.paytm.contactsSdk.models.Contact;
import com.paytm.contactsSdk.models.ContactWithPhones;
import com.paytm.contactsSdk.models.requests.PostContactRequest;
import com.paytm.contactsSdk.network.NetworkRequestHelper;
import com.paytm.contactsSdk.utils.ContactUtil;
import com.paytm.contactsSdk.utils.SafeContinuation;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.VI3TfJlk;
import kotlinx.coroutines.VX4rr;
import kotlinx.coroutines.flow.FsJiNjAN;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/contactsSdk/workManager/UploadNewContactsWorker;", "Lcom/paytm/contactsSdk/workManager/BaseWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class UploadNewContactsWorker extends BaseWorker {
    public static final /* synthetic */ int $r8$clinit = 0;
    public String queryType;
    public String verticalName;

    /* JADX INFO: renamed from: com.paytm.contactsSdk.workManager.UploadNewContactsWorker$doTask$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class AnonymousClass1 extends ContinuationImpl {
        public UploadNewContactsWorker L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UploadNewContactsWorker.this.doTask(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadNewContactsWorker(Context appContext, WorkerParameters workerParams) {
        super(appContext, workerParams);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0146  */
    /* JADX WARN: Code duplicated, block: B:67:0x014c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0154  */
    /* JADX WARN: Code duplicated, block: B:71:0x0159  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.paytm.taskpilot.Task
    public final Object doTask(Continuation continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        UploadNewContactsWorker uploadNewContactsWorker;
        String str;
        UploadNewContactsWorker uploadNewContactsWorker2;
        String str2;
        String str3;
        String str4;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass1.label;
        if (i11 != 0) {
            if (i11 == 1) {
                uploadNewContactsWorker = anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                uploadNewContactsWorker2 = anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            ContactsSdk.INSTANCE.setRemoteSyncInProgress$contacts_sdk_release(false);
            if (Intrinsics.areEqual(uploadNewContactsWorker2.workerResult, XR9Xco.MY3jR.eszJ2B0a())) {
                ContactUtil contactUtil = ContactUtil.INSTANCE;
                str2 = uploadNewContactsWorker2.verticalName;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("verticalName");
                    str2 = null;
                }
                str3 = uploadNewContactsWorker2.queryType;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(SFMiYa.KEY_CONTACT_QUERYTYPE);
                    str4 = null;
                } else {
                    str4 = str3;
                }
                contactUtil.executeFailureCallback$contacts_sdk_release(str2, str4);
                contactUtil.sendSyncStoppedMetaInfo$contacts_sdk_release();
            }
            uploadNewContactsWorker2.cancelCoroutineJob();
            return uploadNewContactsWorker2.workerResult;
        }
        ResultKt.throwOnFailure(obj);
        ContactsSdk contactsSdk = ContactsSdk.INSTANCE;
        Application applicationContext = contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext();
        if (!contactsSdk.isLoggedIn() || Lx1jI.j7Fl83(applicationContext)) {
            XR9Xco.MY3jR mY3jREszJ2B0a = XR9Xco.MY3jR.eszJ2B0a();
            Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "failure(...)");
            return mY3jREszJ2B0a;
        }
        String strOZ7qYn = getInputData().oZ7qYn("QueryTypeTag");
        if (strOZ7qYn == null) {
            strOZ7qYn = SFMiYa.BRAND_STORE_SEARCH_ACTIVITY_KEY;
        }
        this.queryType = strOZ7qYn;
        if (!ContactsConsent.INSTANCE.checkLocalConsent()) {
            ContactUtil contactUtil2 = ContactUtil.INSTANCE;
            String strOZ7qYn2 = getInputData().oZ7qYn("VerticalNameTag");
            String str5 = strOZ7qYn2 != null ? strOZ7qYn2 : "COMS";
            String str6 = this.queryType;
            if (str6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(SFMiYa.KEY_CONTACT_QUERYTYPE);
                str = null;
            } else {
                str = str6;
            }
            contactUtil2.executeConsentNotGivenCallback$contacts_sdk_release(str5, str);
            XR9Xco.MY3jR mY3jREszJ2B0a2 = XR9Xco.MY3jR.eszJ2B0a();
            Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a2, "failure(...)");
            return mY3jREszJ2B0a2;
        }
        if (!contactsSdk.isContactsSDKRemoteSyncEnabled$contacts_sdk_release()) {
            XR9Xco.MY3jR mY3jRELbhX59K = XR9Xco.MY3jR.eLbhX59K();
            Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K, "success(...)");
            return mY3jRELbhX59K;
        }
        contactsSdk.setRemoteSyncInProgress$contacts_sdk_release(true);
        ContactUtil contactUtil3 = ContactUtil.INSTANCE;
        SyncStage syncStage = SyncStage.REMOTE_SYNC;
        int totalSyncContacts$1 = getTotalSyncContacts$1();
        ContactsProvider contactsProvider = ContactsProvider.INSTANCE;
        if (contactsProvider.getTotalContactsToSync$contacts_sdk_release() == 0) {
            contactsProvider.setTotalContactsToSync$contacts_sdk_release(1);
        }
        double totalContactsToSync$contacts_sdk_release = contactsProvider.getTotalContactsToSync$contacts_sdk_release();
        contactUtil3.sendMetaInfo$contacts_sdk_release(syncStage, ((totalContactsToSync$contacts_sdk_release - ((double) totalSyncContacts$1)) / totalContactsToSync$contacts_sdk_release) * ((double) 100), getTotalSyncContacts$1());
        String strOZ7qYn3 = getInputData().oZ7qYn("VerticalNameTag");
        this.verticalName = strOZ7qYn3 != null ? strOZ7qYn3 : "COMS";
        if (contactsSdk.getSyncTypeForAddApi$contacts_sdk_release() == AddApiSyncType.FIRST_SYNC) {
            HealthApiWorker.reSyncForHealth = true;
        }
        anonymousClass1.L$0 = this;
        anonymousClass1.label = 1;
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(anonymousClass1), 1);
        vI3TfJlk.z3luKc();
        SafeContinuation safeContinuation = new SafeContinuation(vI3TfJlk);
        String str7 = this.verticalName;
        if (str7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("verticalName");
            str7 = null;
        }
        syncData(str7, safeContinuation);
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(anonymousClass1);
        }
        if (objSMxPLer != coroutine_suspended) {
            uploadNewContactsWorker = this;
        }
        return coroutine_suspended;
        anonymousClass1.L$0 = uploadNewContactsWorker;
        anonymousClass1.label = 2;
        if (VX4rr.aXYSYCVY(100L, anonymousClass1) != coroutine_suspended) {
            uploadNewContactsWorker2 = uploadNewContactsWorker;
            ContactsSdk.INSTANCE.setRemoteSyncInProgress$contacts_sdk_release(false);
            if (Intrinsics.areEqual(uploadNewContactsWorker2.workerResult, XR9Xco.MY3jR.eszJ2B0a())) {
                ContactUtil contactUtil4 = ContactUtil.INSTANCE;
                str2 = uploadNewContactsWorker2.verticalName;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("verticalName");
                    str2 = null;
                }
                str3 = uploadNewContactsWorker2.queryType;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(SFMiYa.KEY_CONTACT_QUERYTYPE);
                    str4 = null;
                } else {
                    str4 = str3;
                }
                contactUtil4.executeFailureCallback$contacts_sdk_release(str2, str4);
                contactUtil4.sendSyncStoppedMetaInfo$contacts_sdk_release();
            }
            uploadNewContactsWorker2.cancelCoroutineJob();
            return uploadNewContactsWorker2.workerResult;
        }
        return coroutine_suspended;
    }

    @Override // com.paytm.taskpilot.BaseTask
    public final void onTimeout() {
        cancelCoroutineJob();
    }

    @Override // com.paytm.contactsSdk.workManager.BaseWorker
    public final void retryApiCallOnTokenRefresh(SafeContinuation safeContinuation) {
        String str = this.verticalName;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("verticalName");
            str = null;
        }
        syncData(str, safeContinuation);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.paytm.contactsSdk.workManager.UploadNewContactsWorker$syncData$1] */
    public final void syncData(final String str, final SafeContinuation safeContinuation) {
        try {
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            ContactsDao contactsDao = ContactsDatabase.Companion.getInstance(applicationContext).contactsDao();
            int iOrdinal = Contact.SyncType.SYNC_ADD_UPDATE.ordinal();
            ContactsSdk contactsSdk = ContactsSdk.INSTANCE;
            final List contacts = contactsDao.getContacts(iOrdinal, contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().uploadBatchSize());
            if (contacts.isEmpty()) {
                contactsSdk.setSyncTypeForAddApi$contacts_sdk_release(AddApiSyncType.DELTA_SYNC);
                XR9Xco.MY3jR mY3jRELbhX59K = XR9Xco.MY3jR.eLbhX59K();
                Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K, "success(...)");
                Intrinsics.checkNotNullParameter(mY3jRELbhX59K, "<set-?>");
                this.workerResult = mY3jRELbhX59K;
                if (safeContinuation != null) {
                    safeContinuation.resumeSafely(mY3jRELbhX59K);
                    return;
                }
                return;
            }
            Gson gson = NetworkRequestHelper.gson;
            Context applicationContext2 = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            PostContactRequest postContactRequest = NetworkRequestHelper.getaddContactAPIRequest(applicationContext2, contacts);
            String.valueOf(contacts);
            Context applicationContext3 = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
            CJRCommonNetworkCall cJRCommonNetworkCallAddContactsNetworkCall = NetworkRequestHelper.addContactsNetworkCall(applicationContext3, postContactRequest, new PaytmCommonApiListener() { // from class: com.paytm.contactsSdk.workManager.UploadNewContactsWorker.syncData.1
                @Override // com.paytm.network.listener.PaytmCommonApiListener
                public final void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                    UploadNewContactsWorker.this.handleApiFailure(i10, networkCustomError, null);
                }

                @Override // com.paytm.network.listener.PaytmCommonApiListener
                public final void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                    HealthApiWorker.reSyncForHealth = false;
                    int i10 = UploadNewContactsWorker.$r8$clinit;
                    Context applicationContext4 = UploadNewContactsWorker.this.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext4, "getApplicationContext(...)");
                    List<ContactWithPhones> list = contacts;
                    ContactsDatabase companion = ContactsDatabase.Companion.getInstance(applicationContext4);
                    ContactUtil contactUtil = ContactUtil.INSTANCE;
                    companion.contactsDao().updateContacts(contactUtil.getContactsFromContactPhoneWithSync$contacts_sdk_release(list, Contact.SyncType.SYNC_NONE));
                    UploadNewContactsWorker.this.getClass();
                    SyncStage syncStage = SyncStage.REMOTE_SYNC;
                    int totalSyncContacts$1 = UploadNewContactsWorker.getTotalSyncContacts$1();
                    ContactsProvider contactsProvider = ContactsProvider.INSTANCE;
                    if (contactsProvider.getTotalContactsToSync$contacts_sdk_release() == 0) {
                        contactsProvider.setTotalContactsToSync$contacts_sdk_release(1);
                    }
                    double totalContactsToSync$contacts_sdk_release = contactsProvider.getTotalContactsToSync$contacts_sdk_release();
                    UploadNewContactsWorker.this.getClass();
                    contactUtil.sendMetaInfo$contacts_sdk_release(syncStage, ((totalContactsToSync$contacts_sdk_release - ((double) totalSyncContacts$1)) / totalContactsToSync$contacts_sdk_release) * ((double) 100), UploadNewContactsWorker.getTotalSyncContacts$1());
                    UploadNewContactsWorker.this.syncData(str, safeContinuation);
                }
            }, str);
            if (cJRCommonNetworkCallAddContactsNetworkCall != null) {
                cJRCommonNetworkCallAddContactsNetworkCall.performNetworkRequest();
            }
        } catch (Exception e10) {
            e10.getMessage();
            XR9Xco.MY3jR mY3jREszJ2B0a = XR9Xco.MY3jR.eszJ2B0a();
            Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "failure(...)");
            Intrinsics.checkNotNullParameter(mY3jREszJ2B0a, "<set-?>");
            this.workerResult = mY3jREszJ2B0a;
            if (safeContinuation != null) {
                safeContinuation.resumeSafely(mY3jREszJ2B0a);
            }
        }
    }

    public static int getTotalSyncContacts$1() {
        ContactsDatabase contactsDatabase = null;
        FsJiNjAN.eszJ2B0a(Resource.INSTANCE.loading(null));
        ContactsDatabase contactsDatabase2 = DatabaseManager.database;
        String str = LXsi.NrogaJwvOzkaS;
        if (contactsDatabase2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            contactsDatabase2 = null;
        }
        long contactsCount = contactsDatabase2.contactsDao().getContactsCount(Contact.SyncType.SYNC_NONE.ordinal());
        ContactsDatabase contactsDatabase3 = DatabaseManager.database;
        if (contactsDatabase3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        } else {
            contactsDatabase = contactsDatabase3;
        }
        return (int) (contactsDatabase.contactsDao().getContactsCount() - contactsCount);
    }
}
