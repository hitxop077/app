package net.one97.paytm.storefront;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.paytm.taskpilot.Task;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/storefront/FireSignalOnFinishWork;", "Lcom/paytm/taskpilot/Task;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/XR9Xco$MY3jR;", "doTask", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "onTimeout", "()V", "eszJ2B0a", "Landroid/content/Context;", "getAppContext", "()Landroid/content/Context;", "setAppContext", "(Landroid/content/Context;)V", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FireSignalOnFinishWork extends Task {

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public Context appContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FireSignalOnFinishWork(Context appContext, WorkerParameters workerParams) {
        super(appContext, workerParams);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        this.appContext = appContext;
    }

    @Override // com.paytm.taskpilot.Task
    public Object doTask(Continuation continuation) {
        androidx.work.XbU7b inputData = getInputData();
        Intrinsics.checkNotNullExpressionValue(inputData, "getInputData(...)");
        HashMap map = new HashMap();
        for (String str : inputData.ivfTYNl().keySet()) {
            if (!Intrinsics.areEqual(str, "job_enqueue_time") && !Intrinsics.areEqual(str, "job_name") && !Intrinsics.areEqual(str, "allowed_execution_time")) {
                map.put(str, inputData.ivfTYNl().get(str));
            }
        }
        map.toString();
        net.one97.paytm.gtm.LNd998w.bJd1xA(map, CJRJarvisApplication.INSTANCE.aXYSYCVY());
        androidx.work.XR9Xco.MY3jR mY3jRELbhX59K = androidx.work.XR9Xco.MY3jR.eLbhX59K();
        Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K, "success(...)");
        return mY3jRELbhX59K;
    }

    @Override // com.paytm.taskpilot.BaseTask
    public void onTimeout() {
    }
}
