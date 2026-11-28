package com.paytm.contactsSdk.workManager;

import android.app.Application;
import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.XR9Xco;
import com.google.gson.Gson;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.api.ContactsConsent;
import com.paytm.contactsSdk.api.ContactsProvider;
import com.paytm.contactsSdk.api.enumeration.AddApiSyncType;
import com.paytm.contactsSdk.api.enumeration.HealthActionType;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.contactsSdk.database.ContactsDatabase;
import com.paytm.contactsSdk.models.requests.HealthContactDetailReq;
import com.paytm.contactsSdk.models.requests.HealthRequest;
import com.paytm.contactsSdk.models.responses.HealthResponse;
import com.paytm.contactsSdk.models.responses.Response;
import com.paytm.contactsSdk.network.NetworkRequestHelper;
import com.paytm.contactsSdk.utils.ContactPrefUtils;
import com.paytm.contactsSdk.utils.SafeContinuation;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.taskpilot.JQAVH;
import java.util.Calendar;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VI3TfJlk;
import net.one97.paytm.ups.UpsSdk;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/contactsSdk/workManager/HealthApiWorker;", "Lcom/paytm/contactsSdk/workManager/BaseWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class HealthApiWorker extends BaseWorker {
    public static boolean reSyncForHealth;
    public final Context context;
    public final WorkerParameters workerParams;

    /* JADX INFO: renamed from: com.paytm.contactsSdk.workManager.HealthApiWorker$doTask$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class AnonymousClass1 extends ContinuationImpl {
        public HealthApiWorker L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthApiWorker.this.doTask(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HealthApiWorker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        this.context = context;
        this.workerParams = workerParams;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.taskpilot.Task
    public final Object doTask(Continuation continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        HealthApiWorker healthApiWorker;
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
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Set setOZ7qYn = this.workerParams.oZ7qYn();
            Intrinsics.checkNotNullExpressionValue(setOZ7qYn, "getTags(...)");
            Objects.toString(setOZ7qYn);
            UpsSdk upsSdk = UpsSdk.INSTANCE;
            ContactsSdk contactsSdk = ContactsSdk.INSTANCE;
            upsSdk.initSDK(contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release());
            Application applicationContext = contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext();
            if (!contactsSdk.isLoggedIn() || Lx1jI.j7Fl83(applicationContext)) {
                XR9Xco.MY3jR mY3jREszJ2B0a = XR9Xco.MY3jR.eszJ2B0a();
                Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "failure(...)");
                return mY3jREszJ2B0a;
            }
            if (!ContactsConsent.INSTANCE.checkLocalConsent()) {
                XR9Xco.MY3jR mY3jRELbhX59K = XR9Xco.MY3jR.eLbhX59K();
                Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K, "success(...)");
                return mY3jRELbhX59K;
            }
            if (!contactsSdk.isContactsSDKRemoteSyncEnabled$contacts_sdk_release()) {
                XR9Xco.MY3jR mY3jRELbhX59K2 = XR9Xco.MY3jR.eLbhX59K();
                Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K2, "success(...)");
                return mY3jRELbhX59K2;
            }
            Context context = this.context;
            long timeInMillis = Calendar.getInstance().getTimeInMillis();
            ContactPrefUtils contactPrefUtils = ContactPrefUtils.INSTANCE;
            long lastHealthApiTimestamp$contacts_sdk_release = contactPrefUtils.getLastHealthApiTimestamp$contacts_sdk_release(context);
            if (lastHealthApiTimestamp$contacts_sdk_release <= 0) {
                contactPrefUtils.saveHealthApiTimestamp$contacts_sdk_release(context, timeInMillis);
            } else if (timeInMillis - lastHealthApiTimestamp$contacts_sdk_release >= contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().healthApiInterval() * ((long) 60) * ((long) 1000)) {
                try {
                    anonymousClass1.L$0 = this;
                    anonymousClass1.label = 1;
                    VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(anonymousClass1), 1);
                    vI3TfJlk.z3luKc();
                    healthApi(new SafeContinuation(vI3TfJlk));
                    Object objSMxPLer = vI3TfJlk.sMxPLer();
                    if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(anonymousClass1);
                    }
                    if (objSMxPLer == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    healthApiWorker = this;
                } catch (Exception e10) {
                    e = e10;
                    healthApiWorker = this;
                    e.getMessage();
                    XR9Xco.MY3jR workerResult = healthApiWorker.getSyncWorkerErrorResult(null, null).getWorkerResult();
                    Intrinsics.checkNotNullParameter(workerResult, "<set-?>");
                    healthApiWorker.workerResult = workerResult;
                }
            }
            XR9Xco.MY3jR mY3jRELbhX59K3 = XR9Xco.MY3jR.eLbhX59K();
            Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K3, "success(...)");
            Intrinsics.checkNotNullParameter(mY3jRELbhX59K3, "<set-?>");
            this.workerResult = mY3jRELbhX59K3;
            return mY3jRELbhX59K3;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        healthApiWorker = anonymousClass1.L$0;
        try {
            ResultKt.throwOnFailure(obj);
        } catch (Exception e11) {
            e = e11;
            e.getMessage();
            XR9Xco.MY3jR workerResult2 = healthApiWorker.getSyncWorkerErrorResult(null, null).getWorkerResult();
            Intrinsics.checkNotNullParameter(workerResult2, "<set-?>");
            healthApiWorker.workerResult = workerResult2;
        }
        healthApiWorker.cancelCoroutineJob();
        return healthApiWorker.workerResult;
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [com.paytm.contactsSdk.workManager.HealthApiWorker$healthApi$1] */
    public final void healthApi(final SafeContinuation safeContinuation) {
        String strDhljW = Lx1jI.dhljW(this.context);
        ContactsDatabase.Companion companion = ContactsDatabase.Companion;
        HealthContactDetailReq healthContactDetailReq = new HealthContactDetailReq(ContactsConstant.CONTACT_TYPE_VALUE, (int) companion.getInstance(this.context).contactsDao().getContactsCount(), (int) companion.getInstance(this.context).enrichmentDao().getEnrichmentCount(), ContactPrefUtils.INSTANCE.getLastLocalAddUpdateContactSyncedTime$contacts_sdk_release(this.context));
        Intrinsics.checkNotNull(strDhljW);
        HealthRequest healthRequest = new HealthRequest(strDhljW, healthContactDetailReq);
        Gson gson = NetworkRequestHelper.gson;
        CJRCommonNetworkCall cJRCommonNetworkCallHealthAPINetworkCall = NetworkRequestHelper.healthAPINetworkCall(this.context, healthRequest, new PaytmCommonApiListener() { // from class: com.paytm.contactsSdk.workManager.HealthApiWorker.healthApi.1

            /* JADX INFO: renamed from: com.paytm.contactsSdk.workManager.HealthApiWorker$healthApi$1$WhenMappings */
            /* JADX INFO: compiled from: Obfuscated */
            public abstract /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[HealthActionType.values().length];
                    try {
                        iArr[HealthActionType.DELTA.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[HealthActionType.RE_SYNC.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public final void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                HealthApiWorker.this.handleApiFailure(i10, networkCustomError, safeContinuation);
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public final void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type com.paytm.contactsSdk.models.responses.HealthResponse");
                HealthResponse healthResponse = (HealthResponse) iJRPaytmDataModel;
                Response response = healthResponse.getResponse();
                if ((response != null ? response.getContactDetail() : null) == null) {
                    HealthApiWorker healthApiWorker = HealthApiWorker.this;
                    int i10 = BaseWorker.$r8$clinit;
                    XR9Xco.MY3jR workerResult = healthApiWorker.getSyncWorkerErrorResult(null, null).getWorkerResult();
                    Intrinsics.checkNotNullParameter(workerResult, "<set-?>");
                    healthApiWorker.workerResult = workerResult;
                    SafeContinuation safeContinuation2 = safeContinuation;
                    if (safeContinuation2 != null) {
                        safeContinuation2.resumeSafely(HealthApiWorker.this.workerResult);
                        return;
                    }
                    return;
                }
                ContactPrefUtils contactPrefUtils = ContactPrefUtils.INSTANCE;
                contactPrefUtils.saveHealthApiTimestamp$contacts_sdk_release(HealthApiWorker.this.context, Calendar.getInstance().getTimeInMillis());
                HealthActionType action = HealthActionType.INSTANCE.getAction(healthResponse.getResponse().getContactDetail().getAction());
                Objects.toString(action);
                int i11 = action == null ? -1 : WhenMappings.$EnumSwitchMapping$0[action.ordinal()];
                if (i11 == 1) {
                    ContactsProvider.INSTANCE.syncContacts$contacts_sdk_release("DELTA");
                } else {
                    if (i11 != 2) {
                        SafeContinuation safeContinuation3 = safeContinuation;
                        if (safeContinuation3 != null) {
                            safeContinuation3.resumeSafely(HealthApiWorker.this.workerResult);
                            return;
                        }
                        return;
                    }
                    HealthApiWorker.reSyncForHealth = true;
                    ContactsSdk contactsSdk = ContactsSdk.INSTANCE;
                    contactsSdk.setSyncTypeForAddApi$contacts_sdk_release(AddApiSyncType.RE_SYNC);
                    contactPrefUtils.resetAllTimestamps$contacts_sdk_release(HealthApiWorker.this.context);
                    Context context = HealthApiWorker.this.context;
                    Intrinsics.checkNotNullParameter(context, "context");
                    JQAVH jqavhEszJ2B0a = JQAVH.eszJ2B0a.eszJ2B0a(context);
                    if (contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().enableAddAndDeleteApisSupport()) {
                        int i12 = DeleteSyncWorker.$r8$clinit;
                        Intrinsics.checkNotNullExpressionValue("DeleteSyncWorker", "<get-TAG>(...)");
                        jqavhEszJ2B0a.eLbhX59K("DeleteSyncWorker");
                        int i13 = UploadNewContactsWorker.$r8$clinit;
                        Intrinsics.checkNotNullExpressionValue("UploadNewContactsWorker", "<get-TAG>(...)");
                        jqavhEszJ2B0a.eLbhX59K("UploadNewContactsWorker");
                    }
                    int i14 = EnrichmentDataSyncWorker.$r8$clinit;
                    Intrinsics.checkNotNullExpressionValue("EnrichmentDataSyncWorker", "<get-TAG>(...)");
                    jqavhEszJ2B0a.eLbhX59K("EnrichmentDataSyncWorker");
                    if (contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().enableRemoteSyncOptimisation()) {
                        jqavhEszJ2B0a.eLbhX59K(ContactsConstant.CONTACT_SYNC_WORKER_TAG);
                    }
                    QLaNltKD qLaNltKD = HealthApiWorker.this.coroutineScope;
                    if (qLaNltKD != null) {
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, Q5YIo.aXYSYCVY(), null, new HealthApiWorker$healthApi$1$onApiSuccess$1(null), 2, null);
                    }
                }
                HealthApiWorker healthApiWorker2 = HealthApiWorker.this;
                XR9Xco.MY3jR mY3jRELbhX59K = XR9Xco.MY3jR.eLbhX59K();
                Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K, "success(...)");
                healthApiWorker2.getClass();
                Intrinsics.checkNotNullParameter(mY3jRELbhX59K, "<set-?>");
                healthApiWorker2.workerResult = mY3jRELbhX59K;
                SafeContinuation safeContinuation4 = safeContinuation;
                if (safeContinuation4 != null) {
                    safeContinuation4.resumeSafely(HealthApiWorker.this.workerResult);
                }
            }
        });
        if (cJRCommonNetworkCallHealthAPINetworkCall != null) {
            cJRCommonNetworkCallHealthAPINetworkCall.performNetworkRequest();
        }
    }

    @Override // com.paytm.taskpilot.BaseTask
    public final void onTimeout() {
        cancelCoroutineJob();
    }

    @Override // com.paytm.contactsSdk.workManager.BaseWorker
    public final void retryApiCallOnTokenRefresh(SafeContinuation safeContinuation) {
        healthApi(safeContinuation);
    }
}
