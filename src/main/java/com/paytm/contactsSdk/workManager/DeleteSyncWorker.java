package com.paytm.contactsSdk.workManager;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.XR9Xco;
import com.google.gson.Gson;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.api.ContactsConsent;
import com.paytm.contactsSdk.api.ContactsProvider;
import com.paytm.contactsSdk.api.enumeration.SyncStage;
import com.paytm.contactsSdk.api.model.Resource;
import com.paytm.contactsSdk.database.ContactsDatabase;
import com.paytm.contactsSdk.manager.DatabaseManager;
import com.paytm.contactsSdk.models.Contact;
import com.paytm.contactsSdk.models.network.DeleteContactRequest;
import com.paytm.contactsSdk.models.network.DeleteContactResponse;
import com.paytm.contactsSdk.models.network.DeleteStatusInfo;
import com.paytm.contactsSdk.network.NetworkRequestHelper;
import com.paytm.contactsSdk.repo.ContactsRepo;
import com.paytm.contactsSdk.utils.ContactUtil;
import com.paytm.contactsSdk.utils.SafeContinuation;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.VI3TfJlk;
import kotlinx.coroutines.flow.FsJiNjAN;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/contactsSdk/workManager/DeleteSyncWorker;", "Lcom/paytm/contactsSdk/workManager/BaseWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DeleteSyncWorker extends BaseWorker {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final ContactsRepo contactsRepo;
    public final Context context;
    public List deletedContacts;
    public String queryType;
    public String verticalName;

    /* JADX INFO: renamed from: com.paytm.contactsSdk.workManager.DeleteSyncWorker$doTask$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class AnonymousClass1 extends ContinuationImpl {
        public DeleteSyncWorker L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeleteSyncWorker.this.doTask(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteSyncWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        this.context = context;
        this.deletedContacts = new ArrayList();
        this.contactsRepo = new ContactsRepo();
    }

    public static int getTotalSyncContacts() {
        ContactsDatabase contactsDatabase = null;
        FsJiNjAN.eszJ2B0a(Resource.INSTANCE.loading(null));
        ContactsDatabase contactsDatabase2 = DatabaseManager.database;
        if (contactsDatabase2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("database");
            contactsDatabase2 = null;
        }
        long contactsCount = contactsDatabase2.contactsDao().getContactsCount(Contact.SyncType.SYNC_NONE.ordinal());
        ContactsDatabase contactsDatabase3 = DatabaseManager.database;
        if (contactsDatabase3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("database");
        } else {
            contactsDatabase = contactsDatabase3;
        }
        return (int) (contactsDatabase.contactsDao().getContactsCount() - contactsCount);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.paytm.taskpilot.Task
    public final Object doTask(Continuation continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        DeleteSyncWorker deleteSyncWorker;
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
        String str = null;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            ContactsSdk contactsSdk = ContactsSdk.INSTANCE;
            if (!contactsSdk.isLoggedIn() || Lx1jI.j7Fl83(contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext())) {
                ContactsProvider.INSTANCE.setContactObserverChanges$contacts_sdk_release(false);
                XR9Xco.MY3jR mY3jREszJ2B0a = XR9Xco.MY3jR.eszJ2B0a();
                Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "failure(...)");
                return mY3jREszJ2B0a;
            }
            String strOZ7qYn = getInputData().oZ7qYn("QueryTypeTag");
            if (strOZ7qYn == null) {
                strOZ7qYn = SFMiYa.BRAND_STORE_SEARCH_ACTIVITY_KEY;
            }
            this.queryType = strOZ7qYn;
            String str2 = "COMS";
            if (!ContactsConsent.INSTANCE.checkLocalConsent()) {
                ContactsProvider.INSTANCE.setContactObserverChanges$contacts_sdk_release(false);
                ContactUtil contactUtil = ContactUtil.INSTANCE;
                String strOZ7qYn2 = getInputData().oZ7qYn("VerticalNameTag");
                str2 = strOZ7qYn2 != null ? strOZ7qYn2 : "COMS";
                String str3 = this.queryType;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(SFMiYa.KEY_CONTACT_QUERYTYPE);
                } else {
                    str = str3;
                }
                contactUtil.executeConsentNotGivenCallback$contacts_sdk_release(str2, str);
                XR9Xco.MY3jR mY3jREszJ2B0a2 = XR9Xco.MY3jR.eszJ2B0a();
                Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a2, "failure(...)");
                return mY3jREszJ2B0a2;
            }
            if (!contactsSdk.isContactsSDKRemoteSyncEnabled$contacts_sdk_release()) {
                ContactsProvider.INSTANCE.setContactObserverChanges$contacts_sdk_release(false);
                XR9Xco.MY3jR mY3jRELbhX59K = XR9Xco.MY3jR.eLbhX59K();
                Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K, "success(...)");
                return mY3jRELbhX59K;
            }
            contactsSdk.setRemoteSyncInProgress$contacts_sdk_release(true);
            ContactsRepo contactsRepo = this.contactsRepo;
            int iUploadBatchSize = contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().uploadBatchSize();
            contactsRepo.getClass();
            ContactsDatabase contactsDatabase = DatabaseManager.database;
            if (contactsDatabase == null) {
                Intrinsics.throwUninitializedPropertyAccessException("database");
                contactsDatabase = null;
            }
            List contactIds = contactsDatabase.contactsDao().getContactIds(Contact.SyncType.SYNC_DELETE.ordinal(), iUploadBatchSize);
            Intrinsics.checkNotNull(contactIds, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Int>");
            this.deletedContacts = TypeIntrinsics.asMutableList(contactIds);
            ContactsProvider contactsProvider = ContactsProvider.INSTANCE;
            this.contactsRepo.getClass();
            ContactsDatabase contactsDatabase2 = DatabaseManager.database;
            if (contactsDatabase2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("database");
                contactsDatabase2 = null;
            }
            long contactsCount = contactsDatabase2.contactsDao().getContactsCount(Contact.SyncType.SYNC_NONE.ordinal());
            ContactsDatabase contactsDatabase3 = DatabaseManager.database;
            if (contactsDatabase3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("database");
                contactsDatabase3 = null;
            }
            contactsProvider.setTotalContactsToSync$contacts_sdk_release((int) (contactsDatabase3.contactsDao().getContactsCount() - contactsCount));
            if (this.deletedContacts.isEmpty()) {
                contactsSdk.setRemoteSyncInProgress$contacts_sdk_release(false);
                XR9Xco.MY3jR mY3jRELbhX59K2 = XR9Xco.MY3jR.eLbhX59K();
                Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K2, "success(...)");
                return mY3jRELbhX59K2;
            }
            try {
                Objects.toString(this.deletedContacts);
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 1;
                VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(anonymousClass1), 1);
                vI3TfJlk.z3luKc();
                SafeContinuation safeContinuation = new SafeContinuation(vI3TfJlk);
                ContactUtil contactUtil2 = ContactUtil.INSTANCE;
                SyncStage syncStage = SyncStage.REMOTE_SYNC;
                int totalSyncContacts = getTotalSyncContacts();
                if (contactsProvider.getTotalContactsToSync$contacts_sdk_release() == 0) {
                    contactsProvider.setTotalContactsToSync$contacts_sdk_release(1);
                }
                double totalContactsToSync$contacts_sdk_release = contactsProvider.getTotalContactsToSync$contacts_sdk_release();
                contactUtil2.sendMetaInfo$contacts_sdk_release(syncStage, ((totalContactsToSync$contacts_sdk_release - ((double) totalSyncContacts)) / totalContactsToSync$contacts_sdk_release) * ((double) 100), getTotalSyncContacts());
                String strOZ7qYn3 = getInputData().oZ7qYn("VerticalNameTag");
                if (strOZ7qYn3 != null) {
                    str2 = strOZ7qYn3;
                }
                this.verticalName = str2;
                updateDeletedContacts(str2, safeContinuation);
                Object objSMxPLer = vI3TfJlk.sMxPLer();
                if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(anonymousClass1);
                }
                if (objSMxPLer == coroutine_suspended) {
                    return coroutine_suspended;
                }
                deleteSyncWorker = this;
            } catch (Exception e10) {
                e = e10;
                deleteSyncWorker = this;
                e.getMessage();
                return deleteSyncWorker.getSyncWorkerErrorResult(null, null).getWorkerResult();
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            deleteSyncWorker = anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception e11) {
                e = e11;
                e.getMessage();
                return deleteSyncWorker.getSyncWorkerErrorResult(null, null).getWorkerResult();
            }
        }
        ContactsSdk.INSTANCE.setRemoteSyncInProgress$contacts_sdk_release(false);
        if (Intrinsics.areEqual(deleteSyncWorker.workerResult, XR9Xco.MY3jR.eszJ2B0a())) {
            ContactUtil contactUtil3 = ContactUtil.INSTANCE;
            contactUtil3.sendSyncStoppedMetaInfo$contacts_sdk_release();
            String str4 = deleteSyncWorker.verticalName;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("verticalName");
                str4 = null;
            }
            String str5 = deleteSyncWorker.queryType;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(SFMiYa.KEY_CONTACT_QUERYTYPE);
            } else {
                str = str5;
            }
            contactUtil3.executeFailureCallback$contacts_sdk_release(str4, str);
        }
        deleteSyncWorker.cancelCoroutineJob();
        return deleteSyncWorker.workerResult;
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
        updateDeletedContacts(str, safeContinuation);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.paytm.contactsSdk.workManager.DeleteSyncWorker$updateDeletedContacts$1] */
    public final void updateDeletedContacts(final String str, final SafeContinuation safeContinuation) {
        DeleteContactRequest deleteContactRequest = new DeleteContactRequest(ContactsSdk.INSTANCE.getContactsSDKApplicationInterface$contacts_sdk_release().getDeviceId(), null, this.deletedContacts, 2, null);
        Gson gson = NetworkRequestHelper.gson;
        Context context = this.context;
        ?? r10 = new PaytmCommonApiListener() { // from class: com.paytm.contactsSdk.workManager.DeleteSyncWorker.updateDeletedContacts.1
            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public final void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                DeleteSyncWorker.this.handleApiFailure(i10, networkCustomError, safeContinuation);
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public final void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                DeleteStatusInfo statusInfo;
                ContactsDatabase contactsDatabase = null;
                if ((iJRPaytmDataModel instanceof DeleteContactResponse) && (statusInfo = ((DeleteContactResponse) iJRPaytmDataModel).getStatusInfo()) != null) {
                    DeleteSyncWorker deleteSyncWorker = DeleteSyncWorker.this;
                    String str2 = str;
                    SafeContinuation safeContinuation2 = safeContinuation;
                    if (Intrinsics.areEqual(statusInfo.getStatus(), "SUCCESS")) {
                        int i10 = DeleteSyncWorker.$r8$clinit;
                        Objects.toString(deleteSyncWorker.deletedContacts);
                        ContactsRepo contactsRepo = deleteSyncWorker.contactsRepo;
                        List list = deleteSyncWorker.deletedContacts;
                        contactsRepo.getClass();
                        ContactsRepo.deleteDeletedContactsAfterServerSync$contacts_sdk_release(list);
                        deleteSyncWorker.deletedContacts.clear();
                        ContactsRepo contactsRepo2 = deleteSyncWorker.contactsRepo;
                        int iUploadBatchSize = ContactsSdk.INSTANCE.getContactsSDKApplicationInterface$contacts_sdk_release().uploadBatchSize();
                        contactsRepo2.getClass();
                        ContactsDatabase contactsDatabase2 = DatabaseManager.database;
                        if (contactsDatabase2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("database");
                        } else {
                            contactsDatabase = contactsDatabase2;
                        }
                        List contactIds = contactsDatabase.contactsDao().getContactIds(Contact.SyncType.SYNC_DELETE.ordinal(), iUploadBatchSize);
                        Intrinsics.checkNotNull(contactIds, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Int>");
                        List listAsMutableList = TypeIntrinsics.asMutableList(contactIds);
                        Intrinsics.checkNotNullParameter(listAsMutableList, "<set-?>");
                        deleteSyncWorker.deletedContacts = listAsMutableList;
                        if (listAsMutableList.isEmpty()) {
                            XR9Xco.MY3jR mY3jRELbhX59K = XR9Xco.MY3jR.eLbhX59K();
                            Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K, "success(...)");
                            Intrinsics.checkNotNullParameter(mY3jRELbhX59K, "<set-?>");
                            deleteSyncWorker.workerResult = mY3jRELbhX59K;
                            if (safeContinuation2 != null) {
                                safeContinuation2.resumeSafely(mY3jRELbhX59K);
                                return;
                            }
                            return;
                        }
                        ContactUtil contactUtil = ContactUtil.INSTANCE;
                        SyncStage syncStage = SyncStage.REMOTE_SYNC;
                        int totalSyncContacts = DeleteSyncWorker.getTotalSyncContacts();
                        ContactsProvider contactsProvider = ContactsProvider.INSTANCE;
                        if (contactsProvider.getTotalContactsToSync$contacts_sdk_release() == 0) {
                            contactsProvider.setTotalContactsToSync$contacts_sdk_release(1);
                        }
                        double totalContactsToSync$contacts_sdk_release = contactsProvider.getTotalContactsToSync$contacts_sdk_release();
                        contactUtil.sendMetaInfo$contacts_sdk_release(syncStage, ((totalContactsToSync$contacts_sdk_release - ((double) totalSyncContacts)) / totalContactsToSync$contacts_sdk_release) * ((double) 100), DeleteSyncWorker.getTotalSyncContacts());
                        deleteSyncWorker.updateDeletedContacts(str2, safeContinuation2);
                        return;
                    }
                }
                DeleteSyncWorker deleteSyncWorker2 = DeleteSyncWorker.this;
                int i11 = BaseWorker.$r8$clinit;
                XR9Xco.MY3jR workerResult = deleteSyncWorker2.getSyncWorkerErrorResult(null, null).getWorkerResult();
                Intrinsics.checkNotNullParameter(workerResult, "<set-?>");
                deleteSyncWorker2.workerResult = workerResult;
                SafeContinuation safeContinuation3 = safeContinuation;
                if (safeContinuation3 != null) {
                    safeContinuation3.resumeSafely(DeleteSyncWorker.this.workerResult);
                }
            }
        };
        String str2 = this.verticalName;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("verticalName");
            str2 = null;
        }
        NetworkRequestHelper.deleteContactsNetworkCall(context, deleteContactRequest, r10, str2);
    }
}
