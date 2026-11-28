package p258ic;

import android.content.Context;
import android.text.TextUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.paymentsbank.CustProductList;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.KeEzd6Yp;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AAnYcst {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(CustProductList customerProductList, Context context, RFQ3AA8 bankUpdateListner) {
            Intrinsics.checkNotNullParameter(customerProductList, "customerProductList");
            Intrinsics.checkNotNullParameter(bankUpdateListner, "bankUpdateListner");
            CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
            if (LNd998w.iQPti(companion.aXYSYCVY()) && KeEzd6Yp.eLbhX59K() && GTMLoader.pGHyP().eLbhX59K() && !TextUtils.isEmpty(customerProductList.getIsaStatus())) {
                if (customerProductList.getIsaStatus().equals("NOT_APPLIED") || customerProductList.getIsaStatus().equals("LEAD")) {
                    p745yi.MY3jR.aXYSYCVY(context, "paytmmp://payment_bank?featuretype=open_acc_base&extraDefaultFrame=3");
                    p484pp.MY3jR.oZ7qYn(companion.aXYSYCVY(), net.one97.paytm.utils.MY3jR.NOT_APPLIED.getNumVal());
                    return;
                }
                if (customerProductList.getIsaStatus().equals("FAILED") || customerProductList.getIsaStatus().equals("IN_PROGRESS") || customerProductList.getIsaStatus().equals("INITIATED") || customerProductList.getIsaStatus().equals("PENDING")) {
                    p745yi.MY3jR.aXYSYCVY(context, "paytmmp://payment_bank?featuretype=open_acc_base&extraDefaultFrame=6");
                    p484pp.MY3jR.oZ7qYn(companion.aXYSYCVY(), net.one97.paytm.utils.MY3jR.PROCESSING.getNumVal());
                } else if (customerProductList.getIsaStatus().equals("ISSUED")) {
                    p484pp.MY3jR.oZ7qYn(companion.aXYSYCVY(), net.one97.paytm.utils.MY3jR.ISSUED.getNumVal());
                    bankUpdateListner.znIff();
                }
            }
        }

        public MY3jR() {
        }
    }
}
