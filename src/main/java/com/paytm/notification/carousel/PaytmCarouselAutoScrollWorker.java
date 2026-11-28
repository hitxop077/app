package com.paytm.notification.carousel;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.XR9Xco;
import com.paytm.notification.models.PushMessage;
import com.paytm.taskpilot.Task;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/paytm/notification/carousel/PaytmCarouselAutoScrollWorker;", "Lcom/paytm/taskpilot/Task;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/XR9Xco$MY3jR;", "doTask", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "onTimeout", "()V", "eszJ2B0a", "Landroid/content/Context;", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmCarouselAutoScrollWorker extends Task {

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public final Context appContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmCarouselAutoScrollWorker(Context appContext, WorkerParameters params) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
        this.appContext = appContext;
    }

    @Override // com.paytm.taskpilot.Task
    public Object doTask(Continuation continuation) {
        try {
            int iZDWsfFRp = getInputData().zDWsfFRp("notification_id", -1);
            int iZDWsfFRp2 = getInputData().zDWsfFRp("next_index", -1);
            int iZDWsfFRp3 = getInputData().zDWsfFRp("total_images", -1);
            int iZDWsfFRp4 = getInputData().zDWsfFRp("current_round", 0);
            if (iZDWsfFRp != -1 && iZDWsfFRp2 != -1 && iZDWsfFRp3 != -1) {
                if (XbU7b.eszJ2B0a.eszJ2B0a(iZDWsfFRp)) {
                    return new XR9Xco.MY3jR.RFQ3AA8();
                }
                PushMessage pushMessageEszJ2B0a = RFQ3AA8.eszJ2B0a.eszJ2B0a(iZDWsfFRp);
                N1vNRFSd.eszJ2B0a.dUI84(this.appContext, pushMessageEszJ2B0a, iZDWsfFRp, iZDWsfFRp2, iZDWsfFRp3, (448 & 32) != 0, (448 & 64) != 0 ? false : false, (448 & 128) != 0 ? false : false, (448 & 256) != 0 ? false : false);
                if (pushMessageEszJ2B0a != null) {
                    MY3jR.eszJ2B0a.eLbhX59K(this.appContext, pushMessageEszJ2B0a, iZDWsfFRp, iZDWsfFRp2, iZDWsfFRp3, iZDWsfFRp4);
                }
                return new XR9Xco.MY3jR.RFQ3AA8();
            }
            return new XR9Xco.MY3jR.C0729MY3jR();
        } catch (Exception e10) {
            e10.getMessage();
            return new XR9Xco.MY3jR.C0729MY3jR();
        }
    }

    @Override // com.paytm.taskpilot.BaseTask
    public void onTimeout() {
    }
}
