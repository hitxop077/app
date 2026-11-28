package com.paytm.notification.schedulers.jobs;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.XR9Xco;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.notification.GU39Hcg;
import com.paytm.notification.models.response.PushNotificationResponse;
import com.paytm.notification.schedulers.tasks.LNd998w;
import com.paytm.paicommon.JmXmcSi;
import com.paytm.taskpilot.Task;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ3\u0010\u0012\u001a\u00020\u000b2\"\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000ej\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f`\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/paytm/notification/schedulers/jobs/NotificationWorker;", "Lcom/paytm/taskpilot/Task;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/XR9Xco$MY3jR;", "doTask", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "onTimeout", "()V", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "paramsMap", "wtGiK9b", "(Ljava/util/HashMap;)V", "eszJ2B0a", "Landroid/content/Context;", "nyeBEo", "()Landroid/content/Context;", "aXYSYCVY", "MY3jR", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NotificationWorker extends Task {

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ SFMiYa gmzPK;
        public final /* synthetic */ HashMap njNibPNp;
        public final /* synthetic */ NotificationWorker vo5p9AUA;

        public AAnYcst(HashMap map, NotificationWorker notificationWorker, SFMiYa sFMiYa) {
            this.njNibPNp = map;
            this.vo5p9AUA = notificationWorker;
            this.gmzPK = sFMiYa;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type com.paytm.notification.models.response.PushNotificationResponse");
            PushNotificationResponse pushNotificationResponse = (PushNotificationResponse) iJRPaytmDataModel;
            Objects.toString(networkCustomError);
            HashMap map = this.njNibPNp;
            String errorMessage = pushNotificationResponse.getErrorMessage();
            if (errorMessage == null) {
                errorMessage = networkCustomError != null ? networkCustomError.getAlertMessage() : null;
                if (errorMessage == null) {
                    errorMessage = "Api Failure";
                }
            }
            map.put("event_label", errorMessage);
            HashMap map2 = this.njNibPNp;
            String statusCode = pushNotificationResponse.getStatusCode();
            if (statusCode == null) {
                statusCode = String.valueOf(networkCustomError != null ? Integer.valueOf(networkCustomError.getStatusCode()) : null);
            }
            map2.put("event_label2", statusCode);
            this.vo5p9AUA.wtGiK9b(this.njNibPNp);
            if (this.gmzPK.isActive()) {
                if (this.vo5p9AUA.getRunAttemptCount() < 2) {
                    SFMiYa sFMiYa = this.gmzPK;
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(new XR9Xco.MY3jR.AAnYcst()));
                } else {
                    SFMiYa sFMiYa2 = this.gmzPK;
                    Result.Companion companion2 = Result.INSTANCE;
                    sFMiYa2.resumeWith(Result.m429constructorimpl(XR9Xco.MY3jR.eszJ2B0a()));
                }
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type com.paytm.notification.models.response.PushNotificationResponse");
            PushNotificationResponse pushNotificationResponse = (PushNotificationResponse) iJRPaytmDataModel;
            pushNotificationResponse.getStatusCode();
            HashMap map = this.njNibPNp;
            String displayMessage = pushNotificationResponse.getDisplayMessage();
            if (displayMessage == null) {
                displayMessage = "Api Success";
            }
            map.put("event_label", displayMessage);
            HashMap map2 = this.njNibPNp;
            String statusCode = pushNotificationResponse.getStatusCode();
            if (statusCode == null) {
                statusCode = "200";
            }
            map2.put("event_label2", statusCode);
            this.vo5p9AUA.wtGiK9b(this.njNibPNp);
            if (this.gmzPK.isActive()) {
                SFMiYa sFMiYa = this.gmzPK;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(new XR9Xco.MY3jR.RFQ3AA8()));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        this.context = context;
    }

    public static final void jdF33N(HashMap map) {
        map.put("event_category", "pushNotificationApiCall");
        String lowerCase = "VERTICAL_NAME".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        map.put(lowerCase, CJRCommonNetworkCall.VerticalId.JARVIS.value);
        GU39Hcg.aXYSYCVY.uYRSwDm().eszJ2B0a().wtGiK9b(map);
    }

    @Override // com.paytm.taskpilot.Task
    public Object doTask(Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        getRunAttemptCount();
        String strOZ7qYn = getInputData().oZ7qYn("arg_http_request");
        if (strOZ7qYn != null) {
            Map mapIvfTYNl = getInputData().ivfTYNl();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapIvfTYNl.entrySet()) {
                if (!Intrinsics.areEqual(entry.getKey(), "arg_http_request")) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                linkedHashMap2.put(entry2.getKey(), String.valueOf(entry2.getValue()));
            }
            if (Lx1jI.ywA25jds(getContext())) {
                LNd998w.eszJ2B0a.eszJ2B0a(getContext(), strOZ7qYn, new AAnYcst(linkedHashMap2, this, vI3TfJlk));
            } else {
                linkedHashMap2.put("event_label", "User not Authenticated");
                wtGiK9b(linkedHashMap2);
                if (vI3TfJlk.isActive()) {
                    Result.Companion companion = Result.INSTANCE;
                    vI3TfJlk.resumeWith(Result.m429constructorimpl(new XR9Xco.MY3jR.C0729MY3jR()));
                }
            }
        } else if (vI3TfJlk.isActive()) {
            Result.Companion companion2 = Result.INSTANCE;
            vI3TfJlk.resumeWith(Result.m429constructorimpl(new XR9Xco.MY3jR.C0729MY3jR()));
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    /* JADX INFO: renamed from: nyeBEo, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    public final void wtGiK9b(final HashMap paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        JmXmcSi.eszJ2B0a.eszJ2B0a(new Runnable() { // from class: com.paytm.notification.schedulers.jobs.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                NotificationWorker.jdF33N(paramsMap);
            }
        });
    }

    @Override // com.paytm.taskpilot.BaseTask
    public void onTimeout() {
    }
}
