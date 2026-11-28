package com.paytm.contactsSdk.workManager;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.XR9Xco;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.models.ApiFailureModel;
import com.paytm.contactsSdk.utils.SafeContinuation;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytm.taskpilot.Task;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import p497q7.N1vNRFSd;
import p497q7.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/contactsSdk/workManager/BaseWorker;", "Lcom/paytm/taskpilot/Task;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class BaseWorker extends Task {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final QLaNltKD coroutineScope;
    public final String tag;
    public XR9Xco.MY3jR workerResult;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseWorker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        XR9Xco.MY3jR mY3jREszJ2B0a = XR9Xco.MY3jR.eszJ2B0a();
        Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "failure(...)");
        this.workerResult = mY3jREszJ2B0a;
        this.coroutineScope = YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY());
        this.tag = "BaseWorker";
    }

    public final void cancelCoroutineJob() {
        try {
            QLaNltKD qLaNltKD = this.coroutineScope;
            if (qLaNltKD != null) {
                YcaGN.osx7Pl0E(qLaNltKD, null, 1, null);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final ApiFailureModel getSyncWorkerErrorResult(Integer num, NetworkCustomError networkCustomError) {
        NetworkResponse networkResponse;
        if (networkCustomError != null && (networkResponse = networkCustomError.networkResponse) != null) {
            num = Integer.valueOf(networkResponse.statusCode);
        }
        if (networkCustomError != null) {
            NetworkResponse networkResponse2 = networkCustomError.networkResponse;
        }
        XR9Xco.MY3jR mY3jREszJ2B0a = XR9Xco.MY3jR.eszJ2B0a();
        Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "failure(...)");
        ApiFailureModel.ErrorType errorType = ApiFailureModel.ErrorType.DEFAULT;
        if (num != null && num.intValue() == 410) {
            errorType = ApiFailureModel.ErrorType.AUTH_ERROR;
        } else {
            ServerSyncManager.syncTimestamp = 0L;
        }
        getRunAttemptCount();
        Objects.toString(mY3jREszJ2B0a);
        return new ApiFailureModel(mY3jREszJ2B0a, errorType);
    }

    public final void handleApiFailure(int i10, NetworkCustomError networkCustomError, final SafeContinuation safeContinuation) {
        ApiFailureModel syncWorkerErrorResult = getSyncWorkerErrorResult(Integer.valueOf(i10), networkCustomError);
        this.workerResult = syncWorkerErrorResult.getWorkerResult();
        if (ApiFailureModel.ErrorType.AUTH_ERROR == syncWorkerErrorResult.getErrorType()) {
            ContactsSdk.INSTANCE.getContactsSDKApplicationInterface$contacts_sdk_release().handleSessionTokenExpired(new XbU7b() { // from class: com.paytm.contactsSdk.workManager.BaseWorker.handleApiFailure.1
                @Override // p497q7.XbU7b
                public final void onFailure(N1vNRFSd data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    BaseWorker baseWorker = BaseWorker.this;
                    String str = baseWorker.tag;
                    XR9Xco.MY3jR mY3jREszJ2B0a = XR9Xco.MY3jR.eszJ2B0a();
                    Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "failure(...)");
                    baseWorker.getClass();
                    Intrinsics.checkNotNullParameter(mY3jREszJ2B0a, "<set-?>");
                    baseWorker.workerResult = mY3jREszJ2B0a;
                    ServerSyncManager.syncTimestamp = 0L;
                    SafeContinuation safeContinuation2 = safeContinuation;
                    if (safeContinuation2 != null) {
                        safeContinuation2.resumeSafely(BaseWorker.this.workerResult);
                    }
                }

                @Override // p497q7.XbU7b
                public final void onSuccess(boolean z10) {
                    BaseWorker baseWorker = BaseWorker.this;
                    String str = baseWorker.tag;
                    QLaNltKD qLaNltKD = baseWorker.coroutineScope;
                    if (qLaNltKD != null) {
                        Lx1jI.zDWsfFRp(qLaNltKD, null, null, new BaseWorker$handleApiFailure$1$onSuccess$1(baseWorker, safeContinuation, null), 3, null);
                    }
                }
            });
            return;
        }
        ServerSyncManager.syncTimestamp = 0L;
        if (safeContinuation != null) {
            safeContinuation.resumeSafely(this.workerResult);
        }
    }

    public abstract void retryApiCallOnTokenRefresh(SafeContinuation safeContinuation);
}
