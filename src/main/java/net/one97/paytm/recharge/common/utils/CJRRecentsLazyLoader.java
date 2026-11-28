package net.one97.paytm.recharge.common.utils;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.taskpilot.JTask;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrderList;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/recharge/common/utils/CJRRecentsLazyLoader;", "Lcom/paytm/taskpilot/JTask;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/XR9Xco$MY3jR;", "eTQUrp", "()Landroidx/work/XR9Xco$MY3jR;", "", "onTimeout", "()V", "eszJ2B0a", "MY3jR", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRRecentsLazyLoader extends JTask {

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Ml.JQAVH {
        public final /* synthetic */ Ref.BooleanRef njNibPNp;

        public AAnYcst(Ref.BooleanRef booleanRef) {
            this.njNibPNp = booleanRef;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            CJRRechargeUtilities.INSTANCE.debugLog(CJRRecentsLazyLoader.class.getSimpleName() + " startWork() FAILED");
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (iJRPaytmDataModel instanceof CJRFrequentOrderList) {
                CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
                cJRRechargeUtilities.debugLog(CJRRecentsLazyLoader.class.getSimpleName() + " startWork() SUCCESS");
                cJRRechargeUtilities.setFrequentOrderList((CJRFrequentOrderList) iJRPaytmDataModel);
                this.njNibPNp.element = true;
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.recharge.common.utils.CJRRecentsLazyLoader$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(Context appContext) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            p437o7.MY3jR.C2138MY3jR c2138MY3jRUYRSwDm = new p437o7.MY3jR.C2138MY3jR(CJRRecentsLazyLoader.class).mTWLV(GTMLoader.eszJ2B0a.eImdmIyv(), TimeUnit.MILLISECONDS).uYRSwDm(new androidx.work.N1vNRFSd.MY3jR().aXYSYCVY(androidx.work.LksRT6.CONNECTED).eLbhX59K(true).eszJ2B0a());
            String name = CJRRecentsLazyLoader.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            com.paytm.taskpilot.JQAVH.eszJ2B0a.eszJ2B0a(appContext).osx7Pl0E(p376m7.MY3jR.RECHARGE_RECENTS, p345l7.MY3jR.KEEP, c2138MY3jRUYRSwDm.eszJ2B0a(name).aXYSYCVY());
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJRRecentsLazyLoader(Context appContext, WorkerParameters workerParams) {
        super(appContext, workerParams);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
    }

    @Override // com.paytm.taskpilot.JTask
    public androidx.work.XR9Xco.MY3jR eTQUrp() {
        androidx.work.XR9Xco.MY3jR mY3jREszJ2B0a;
        String str;
        CJRRechargeUtilities.INSTANCE.debugLog(CJRRecentsLazyLoader.class.getSimpleName() + " startWork()");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
        p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i != null) {
            lNd998wRjljd6i.zPJpxWz("FETCH_RECENTS");
        }
        p451om.LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i2 != null) {
            lNd998wRjljd6i2.q1ORKN("UNDEFINED");
        }
        Dl.AAnYcst.aXYSYCVY(applicationContext).eLbhX59K("frequent_api", new AAnYcst(booleanRef), aAnYcstRtsRj);
        if (booleanRef.element) {
            mY3jREszJ2B0a = androidx.work.XR9Xco.MY3jR.eLbhX59K();
            str = "success(...)";
        } else {
            mY3jREszJ2B0a = androidx.work.XR9Xco.MY3jR.eszJ2B0a();
            str = "failure(...)";
        }
        Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, str);
        return mY3jREszJ2B0a;
    }

    @Override // com.paytm.taskpilot.BaseTask
    public void onTimeout() {
    }
}
