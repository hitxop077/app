package net.one97.paytm.smssdk.workman;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.paytm.taskpilot.Task;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.smssdk.common.SmsSdkUtils;
import net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p116dn.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/smssdk/workman/SmsProcessWorker;", "Lcom/paytm/taskpilot/Task;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/XR9Xco$MY3jR;", "doTask", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "onTimeout", "()V", "", "eTQUrp", "()Z", "eszJ2B0a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "", "aXYSYCVY", "Ljava/lang/String;", RkpDetection.RKP_TAG, "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmsProcessWorker extends Task {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public final String TAG;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmsProcessWorker(Context context, WorkerParameters params) {
        super(context, params);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.context = context;
        this.TAG = "SmsProcessWorker";
    }

    @Override // com.paytm.taskpilot.Task
    public Object doTask(Continuation continuation) {
        SmsSdkUtils.Companion companion = SmsSdkUtils.eszJ2B0a;
        companion.d3penA(getApplicationContext().getPackageName());
        RFQ3AA8.N1vNRFSd n1vNRFSd = RFQ3AA8.N1vNRFSd.eLbhX59K;
        n1vNRFSd.eLbhX59K(MapsKt.hashMapOf(TuplesKt.to("isRealTime", Boxing.boxBoolean(eTQUrp())), TuplesKt.to("fromLaunch", Boxing.boxBoolean(companion.uYRSwDm())), TuplesKt.to("flowName", "sms_sdk_work_upload")));
        return new AAnYcst(n1vNRFSd).mTWLV(continuation);
    }

    public final boolean eTQUrp() {
        return getInputData().eLbhX59K("IS_IMMEDIATE_INGEST_TASK", false);
    }

    @Override // com.paytm.taskpilot.BaseTask
    public void onTimeout() {
    }
}
