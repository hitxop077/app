package net.one97.paytm.moneytransfer.eas.util;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.XR9Xco;
import androidx.work.XbU7b;
import com.paytm.taskpilot.JTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/util/ExpireWork;", "Lcom/paytm/taskpilot/JTask;", "Landroid/content/Context;", "pContext", "Landroidx/work/WorkerParameters;", "pWorkParameter", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/XR9Xco$MY3jR;", "eTQUrp", "()Landroidx/work/XR9Xco$MY3jR;", "", "onTimeout", "()V", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExpireWork extends JTask {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpireWork(Context pContext, WorkerParameters pWorkParameter) {
        super(pContext, pWorkParameter);
        Intrinsics.checkNotNullParameter(pContext, "pContext");
        Intrinsics.checkNotNullParameter(pWorkParameter, "pWorkParameter");
    }

    @Override // com.paytm.taskpilot.JTask
    public XR9Xco.MY3jR eTQUrp() {
        XR9Xco.MY3jR mY3jRZDWsfFRp = XR9Xco.MY3jR.zDWsfFRp(XbU7b.eLbhX59K);
        Intrinsics.checkNotNullExpressionValue(mY3jRZDWsfFRp, "success(...)");
        return mY3jRZDWsfFRp;
    }

    @Override // com.paytm.taskpilot.BaseTask
    public void onTimeout() {
    }
}
