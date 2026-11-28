package net.one97.paytm.notification;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.XR9Xco;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.paytm.taskpilot.JQAVH;
import com.paytm.taskpilot.Task;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/notification/HomeInAppNotificationWorker;", "Lcom/paytm/taskpilot/Task;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/XR9Xco$MY3jR;", "doTask", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "onTimeout", "()V", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HomeInAppNotificationWorker extends Task {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeInAppNotificationWorker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00da  */
    @Override // com.paytm.taskpilot.Task
    public Object doTask(Continuation continuation) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("flowName", "drop_notification");
        jsonObject.addProperty("customMessage", "HomeInAppNotificationWorker doTask");
        CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
        jsonObject.addProperty("customMessage1", Boxing.boxBoolean(companion.eLbhX59K().qLLw0g()));
        N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
        n1vNRFSd.zDWsfFRp(jsonObject.toString(), SDKConstants.EventType.LocalError);
        long[] jArrDUI84 = getInputData().dUI84("intervals");
        int iZDWsfFRp = getInputData().zDWsfFRp("currentIndex", 0);
        int iZDWsfFRp2 = getInputData().zDWsfFRp("count", 0);
        int iZDWsfFRp3 = getInputData().zDWsfFRp("expire_count", 0);
        String strOZ7qYn = getInputData().oZ7qYn("view_id");
        String strOZ7qYn2 = getInputData().oZ7qYn("interval_array");
        String strOZ7qYn3 = getInputData().oZ7qYn("vertical_name");
        String strOZ7qYn4 = getInputData().oZ7qYn("items");
        int length = (iZDWsfFRp + 1) % (jArrDUI84 != null ? jArrDUI84.length : 0);
        p437o7.MY3jR.C2138MY3jR c2138MY3jRAXYSYCVY = null;
        Long lBoxLong = jArrDUI84 != null ? Boxing.boxLong(jArrDUI84[length]) : null;
        Item[] itemArr = strOZ7qYn4 != null ? (Item[]) new Gson().fromJson(strOZ7qYn4, Item[].class) : null;
        if (itemArr != null) {
            companion.eLbhX59K().qLLw0g();
            if (companion.eLbhX59K().qLLw0g()) {
                Item[] itemArr2 = itemArr;
                Context applicationContext = getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                n1vNRFSd.oZ7qYn(applicationContext, itemArr2[iZDWsfFRp], strOZ7qYn, strOZ7qYn2, strOZ7qYn3);
            }
        }
        int i10 = iZDWsfFRp2 + 1;
        androidx.work.XbU7b xbU7bEszJ2B0a = jArrDUI84 != null ? new androidx.work.XbU7b.MY3jR().rjljd6i("currentIndex", length).rjljd6i("count", i10).rjljd6i("expire_count", iZDWsfFRp3).q1ORKN("items", strOZ7qYn4).qLLw0g("intervals", jArrDUI84).eszJ2B0a() : null;
        if (xbU7bEszJ2B0a != null && lBoxLong != null) {
            c2138MY3jRAXYSYCVY = new p437o7.MY3jR.C2138MY3jR(HomeInAppNotificationWorker.class).rJCQt16(xbU7bEszJ2B0a).mTWLV(lBoxLong.longValue(), TimeUnit.MINUTES).eszJ2B0a("dropoff_notification").aXYSYCVY();
        }
        p437o7.MY3jR.C2138MY3jR c2138MY3jR = c2138MY3jRAXYSYCVY;
        if (i10 > iZDWsfFRp3) {
            n1vNRFSd.eszJ2B0a();
        } else if (c2138MY3jR != null) {
            JQAVH.MY3jR mY3jR = JQAVH.eszJ2B0a;
            Context applicationContext2 = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            mY3jR.eszJ2B0a(applicationContext2).osx7Pl0E(p376m7.MY3jR.HOME_DROP_NOTIFICATION, p345l7.MY3jR.REPLACE, c2138MY3jR);
        }
        XR9Xco.MY3jR mY3jRELbhX59K = XR9Xco.MY3jR.eLbhX59K();
        Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K, "success(...)");
        return mY3jRELbhX59K;
    }

    @Override // com.paytm.taskpilot.BaseTask
    public void onTimeout() {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }
}
