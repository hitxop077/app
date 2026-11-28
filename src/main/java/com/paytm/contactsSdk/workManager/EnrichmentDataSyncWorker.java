package com.paytm.contactsSdk.workManager;

import aedbszp.MY3jR;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import androidx.work.WorkerParameters;
import androidx.work.XR9Xco;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.api.ContactsConsent;
import com.paytm.contactsSdk.api.ContactsProvider;
import com.paytm.contactsSdk.api.ContactsProviderHelper;
import com.paytm.contactsSdk.api.enumeration.FetchFields;
import com.paytm.contactsSdk.api.enumeration.SyncStage;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.contactsSdk.database.ContactsDatabase;
import com.paytm.contactsSdk.manager.DatabaseManager;
import com.paytm.contactsSdk.models.Contact;
import com.paytm.contactsSdk.network.ContactEnrichmentManager;
import com.paytm.contactsSdk.utils.ContactUtil;
import com.paytm.contactsSdk.utils.SafeContinuation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.VI3TfJlk;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/contactsSdk/workManager/EnrichmentDataSyncWorker;", "Lcom/paytm/contactsSdk/workManager/BaseWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EnrichmentDataSyncWorker extends BaseWorker {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final Lazy contactIntent$delegate;
    public final Lazy localBroadcastManager$delegate;
    public String queryType;
    public Long startTime;
    public String verticalName;

    /* JADX INFO: renamed from: com.paytm.contactsSdk.workManager.EnrichmentDataSyncWorker$doTask$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class AnonymousClass1 extends ContinuationImpl {
        public EnrichmentDataSyncWorker L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EnrichmentDataSyncWorker.this.doTask(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnrichmentDataSyncWorker(Context appContext, WorkerParameters workerParams) {
        super(appContext, workerParams);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        this.localBroadcastManager$delegate = LazyKt.lazy(new Function0() { // from class: com.paytm.contactsSdk.workManager.EnrichmentDataSyncWorker$localBroadcastManager$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MY3jR.aXYSYCVY(this.this$0.getApplicationContext());
            }
        });
        this.contactIntent$delegate = LazyKt.lazy(new Function0() { // from class: com.paytm.contactsSdk.workManager.EnrichmentDataSyncWorker$contactIntent$2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return new Intent(ContactsConstant.CONTACT_CHANGE_OBSERVER);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.taskpilot.Task
    public final Object doTask(Continuation continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        EnrichmentDataSyncWorker enrichmentDataSyncWorker;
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
                ContactUtil contactUtil = ContactUtil.INSTANCE;
                String strOZ7qYn2 = getInputData().oZ7qYn("VerticalNameTag");
                String str2 = strOZ7qYn2 != null ? strOZ7qYn2 : "COMS";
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
                XR9Xco.MY3jR mY3jRELbhX59K = XR9Xco.MY3jR.eLbhX59K();
                Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K, "success(...)");
                return mY3jRELbhX59K;
            }
            if (!contactsSdk.isContactsSDKLocalSyncEnabled$contacts_sdk_release()) {
                XR9Xco.MY3jR mY3jRELbhX59K2 = XR9Xco.MY3jR.eLbhX59K();
                Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K2, "success(...)");
                return mY3jRELbhX59K2;
            }
            this.startTime = Boxing.boxLong(System.currentTimeMillis());
            contactsSdk.setRemoteSyncInProgress$contacts_sdk_release(true);
            ContactUtil.INSTANCE.sendMetaInfo$contacts_sdk_release(SyncStage.ENRICHMENT_SYNC, 0.0d, 0);
            String strOZ7qYn3 = getInputData().oZ7qYn("VerticalNameTag");
            this.verticalName = strOZ7qYn3 != null ? strOZ7qYn3 : "COMS";
            ContactsDatabase.Companion companion = ContactsDatabase.Companion;
            Context applicationContext2 = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            companion.getInstance(applicationContext2).contactsPhonesDao().getContactsCount();
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(anonymousClass1), 1);
            vI3TfJlk.z3luKc();
            SafeContinuation safeContinuation = new SafeContinuation(vI3TfJlk);
            Context context = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(context, "getApplicationContext(...)");
            EnrichmentDataSyncWorker$getEnrichmentDataSyncListener$1 enrichmentDataSyncWorker$getEnrichmentDataSyncListener$1 = new EnrichmentDataSyncWorker$getEnrichmentDataSyncListener$1(this, safeContinuation);
            String verticalName = this.verticalName;
            if (verticalName == null) {
                Intrinsics.throwUninitializedPropertyAccessException("verticalName");
                verticalName = null;
            }
            String queryType = this.queryType;
            if (queryType == null) {
                Intrinsics.throwUninitializedPropertyAccessException(SFMiYa.KEY_CONTACT_QUERYTYPE);
                queryType = null;
            }
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(verticalName, "verticalName");
            Intrinsics.checkNotNullParameter(queryType, "queryType");
            ContactEnrichmentManager.listener = enrichmentDataSyncWorker$getEnrichmentDataSyncListener$1;
            ContactEnrichmentManager.getEnrichmentDataFromProfile(context, FetchFields.ALL, verticalName, queryType);
            Object objSMxPLer = vI3TfJlk.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(anonymousClass1);
            }
            if (objSMxPLer == coroutine_suspended) {
                return coroutine_suspended;
            }
            enrichmentDataSyncWorker = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            enrichmentDataSyncWorker = anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        ContactsSdk contactsSdk2 = ContactsSdk.INSTANCE;
        contactsSdk2.setRemoteSyncInProgress$contacts_sdk_release(false);
        if (Intrinsics.areEqual(enrichmentDataSyncWorker.workerResult, XR9Xco.MY3jR.aXYSYCVY())) {
            contactsSdk2.setRemoteSyncInProgress$contacts_sdk_release(true);
        } else {
            contactsSdk2.setRemoteSyncInProgress$contacts_sdk_release(false);
            ContactUtil.INSTANCE.sendSyncStoppedMetaInfo$contacts_sdk_release();
        }
        if (Intrinsics.areEqual(enrichmentDataSyncWorker.workerResult, XR9Xco.MY3jR.eszJ2B0a())) {
            Contact.SyncType syncType = Contact.SyncType.SYNC_NONE;
            ContactsDatabase contactsDatabase = DatabaseManager.database;
            if (contactsDatabase == null) {
                Intrinsics.throwUninitializedPropertyAccessException("database");
                contactsDatabase = null;
            }
            contactsDatabase.contactsPhonesDao().updateAllProfileSyncType(syncType.ordinal());
            ContactsProviderHelper.INSTANCE.setFirstSync$contacts_sdk_release(false);
            ContactUtil contactUtil2 = ContactUtil.INSTANCE;
            String str4 = enrichmentDataSyncWorker.verticalName;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("verticalName");
                str4 = null;
            }
            String str5 = enrichmentDataSyncWorker.queryType;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(SFMiYa.KEY_CONTACT_QUERYTYPE);
            } else {
                str = str5;
            }
            contactUtil2.executeFailureCallback$contacts_sdk_release(str4, str);
            ((Intent) enrichmentDataSyncWorker.contactIntent$delegate.getValue()).putExtra(ContactsConstant.CONTACT_SYNC_STATUS, "failure");
        } else if (Intrinsics.areEqual(enrichmentDataSyncWorker.workerResult, XR9Xco.MY3jR.eLbhX59K())) {
            ((Intent) enrichmentDataSyncWorker.contactIntent$delegate.getValue()).putExtra(ContactsConstant.CONTACT_SYNC_STATUS, "success");
        }
        if (ContactsProvider.INSTANCE.isContactObserverChanges$contacts_sdk_release()) {
            ((MY3jR) enrichmentDataSyncWorker.localBroadcastManager$delegate.getValue()).zDWsfFRp((Intent) enrichmentDataSyncWorker.contactIntent$delegate.getValue());
        }
        enrichmentDataSyncWorker.cancelCoroutineJob();
        return enrichmentDataSyncWorker.workerResult;
    }

    @Override // com.paytm.taskpilot.BaseTask
    public final void onTimeout() {
        cancelCoroutineJob();
    }

    @Override // com.paytm.contactsSdk.workManager.BaseWorker
    public final void retryApiCallOnTokenRefresh(SafeContinuation safeContinuation) {
        Context context = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(context, "getApplicationContext(...)");
        EnrichmentDataSyncWorker$getEnrichmentDataSyncListener$1 enrichmentDataSyncWorker$getEnrichmentDataSyncListener$1 = new EnrichmentDataSyncWorker$getEnrichmentDataSyncListener$1(this, safeContinuation);
        String verticalName = this.verticalName;
        String queryType = null;
        if (verticalName == null) {
            Intrinsics.throwUninitializedPropertyAccessException("verticalName");
            verticalName = null;
        }
        String str = this.queryType;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException(SFMiYa.KEY_CONTACT_QUERYTYPE);
        } else {
            queryType = str;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        ContactEnrichmentManager.listener = enrichmentDataSyncWorker$getEnrichmentDataSyncListener$1;
        ContactEnrichmentManager.getEnrichmentDataFromProfile(context, FetchFields.ALL, verticalName, queryType);
    }
}
