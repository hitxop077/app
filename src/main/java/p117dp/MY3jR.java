package p117dp;

import Vn.PYiNAdIe;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import com.paytm.network.model.IJRPaytmDataModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.transaction.QChIE25g;
import net.one97.paytm.pluginupi.common.model.transaction.UjGBKKw;
import net.one97.paytm.upi.transaction.requestmoney.view.UpiRequestMoneyPagerActivity;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class MY3jR {
    public static final AfGFIA qLLw0g = new AfGFIA();
    public static MY3jR rjljd6i;
    public static ArrayList zPJpxWz;
    public int eszJ2B0a = 123321;
    public int aXYSYCVY = 123322;
    public int eLbhX59K = 123323;
    public String zDWsfFRp = "UpiRequestMoneyPendingHelper";
    public long ivfTYNl = 0;
    public final String osx7Pl0E = SFMiYa.TYPE_DIGITAL_GOLD_RECEIVED_UPPER;
    public final String dUI84 = "pendingRequestModelArrayList";
    public final String oZ7qYn = "directJourney";

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w extends Serializable {
        void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd);

        void onSuccess();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
        void eszJ2B0a(List list);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        PAY,
        BLOCK,
        DISMISS
    }

    public static MY3jR oZ7qYn() {
        MY3jR mY3jR = rjljd6i;
        return mY3jR == null ? new MY3jR() : mY3jR;
    }

    public void dUI84(Context context, String str, RkdvoZ rkdvoZ, boolean z10, N1vNRFSd n1vNRFSd) {
        if (str == null || str.isEmpty() || !zDWsfFRp()) {
            return;
        }
        Rn.MY3jR.zDWsfFRp(context).eszJ2B0a(new C1323MY3jR(rkdvoZ, z10, n1vNRFSd, context), "", 0, str);
    }

    public void eLbhX59K(Context context, QChIE25g qChIE25g, String str, LNd998w lNd998w) {
        Intent intent = new Intent(context, (Class<?>) UpiRequestMoneyPagerActivity.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(qChIE25g);
        intent.putExtra("pendingRequestModelArrayList", arrayList);
        intent.putExtra("directJourney", PYiNAdIe.eszJ2B0a.tWvQZCn());
        ((Activity) context).startActivityForResult(intent, this.aXYSYCVY);
    }

    public void ivfTYNl(Context context, String str, RkdvoZ rkdvoZ, boolean z10, N1vNRFSd n1vNRFSd) {
        if (str == null || str.isEmpty() || !zDWsfFRp()) {
            return;
        }
        Rn.MY3jR.eLbhX59K(context).eLbhX59K(new AAnYcst(z10, n1vNRFSd, rkdvoZ, context), str, this.zDWsfFRp, context.getClass().getSimpleName());
    }

    public QChIE25g osx7Pl0E(String str) {
        ArrayList arrayList;
        if (!TextUtils.isEmpty(str) && (arrayList = zPJpxWz) != null && !arrayList.isEmpty()) {
            for (QChIE25g qChIE25g : zPJpxWz) {
                UjGBKKw mandateDetails = qChIE25g.getMandateDetails();
                String umn = mandateDetails != null ? mandateDetails.getUmn() : null;
                if (umn != null && umn.equalsIgnoreCase(str)) {
                    return qChIE25g;
                }
            }
        }
        return null;
    }

    public void rjljd6i(Context context, QChIE25g qChIE25g, String str) {
        Intent intent = new Intent(context, (Class<?>) UpiRequestMoneyPagerActivity.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(qChIE25g);
        intent.putExtra("pendingRequestModelArrayList", arrayList);
        intent.putExtra("directJourney", PYiNAdIe.eszJ2B0a.jmqgT());
        ((Activity) context).startActivityForResult(intent, this.eszJ2B0a);
    }

    public final boolean zDWsfFRp() {
        long jPRC4y = UpiGTMLoader.pv6OM().pRC4y();
        if (jPRC4y != 0) {
            if (SystemClock.elapsedRealtime() - this.ivfTYNl < jPRC4y) {
                return false;
            }
            this.ivfTYNl = SystemClock.elapsedRealtime();
        }
        return true;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements net.one97.paytm.pluginupi.common.network.RFQ3AA8 {
        public final /* synthetic */ N1vNRFSd aXYSYCVY;
        public final /* synthetic */ RkdvoZ eLbhX59K;
        public final /* synthetic */ boolean eszJ2B0a;
        public final /* synthetic */ Context zDWsfFRp;

        public AAnYcst(boolean z10, N1vNRFSd n1vNRFSd, RkdvoZ rkdvoZ, Context context) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = n1vNRFSd;
            this.eLbhX59K = rkdvoZ;
            this.zDWsfFRp = context;
        }

        @Override // net.one97.paytm.pluginupi.common.network.RFQ3AA8
        public void eszJ2B0a(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof p780zo.MY3jR) {
                p780zo.MY3jR mY3jR = (p780zo.MY3jR) iJRPaytmDataModel;
                MY3jR.zPJpxWz = new ArrayList();
                if (mY3jR.getmPendingRequests() != null) {
                    ArrayList<QChIE25g> arrayList = mY3jR.getmPendingRequests();
                    int i10 = 0;
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        if (arrayList.get(i11).getDirection().equalsIgnoreCase(SFMiYa.TYPE_DIGITAL_GOLD_RECEIVED_UPPER)) {
                            MY3jR.zPJpxWz.add(arrayList.get(i11));
                            i10++;
                        }
                        if (i10 == 5) {
                            break;
                        }
                    }
                    if (MY3jR.zPJpxWz.size() > 0) {
                        if (this.eszJ2B0a) {
                            this.aXYSYCVY.eszJ2B0a(MY3jR.zPJpxWz);
                            return;
                        }
                        RkdvoZ rkdvoZ = this.eLbhX59K;
                        if (rkdvoZ == null || !rkdvoZ.getLifecycle().aXYSYCVY().isAtLeast(VI3TfJlk.AAnYcst.STARTED)) {
                            return;
                        }
                        Intent intent = new Intent(this.zDWsfFRp, (Class<?>) UpiRequestMoneyPagerActivity.class);
                        intent.putExtra("pendingRequestModelArrayList", MY3jR.zPJpxWz);
                        this.zDWsfFRp.startActivity(intent);
                    }
                }
            }
        }

        @Override // net.one97.paytm.pluginupi.common.network.RFQ3AA8
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        }
    }

    /* JADX INFO: renamed from: dp.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1323MY3jR implements p148ep.MY3jR.InterfaceC1351MY3jR {
        public final /* synthetic */ boolean aXYSYCVY;
        public final /* synthetic */ N1vNRFSd eLbhX59K;
        public final /* synthetic */ RkdvoZ eszJ2B0a;
        public final /* synthetic */ Context zDWsfFRp;

        public C1323MY3jR(RkdvoZ rkdvoZ, boolean z10, N1vNRFSd n1vNRFSd, Context context) {
            this.eszJ2B0a = rkdvoZ;
            this.aXYSYCVY = z10;
            this.eLbhX59K = n1vNRFSd;
            this.zDWsfFRp = context;
        }

        @Override // p148ep.MY3jR.InterfaceC1351MY3jR
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            RkdvoZ rkdvoZ;
            if (sFMiYa instanceof p780zo.AAnYcst) {
                p780zo.AAnYcst aAnYcst = (p780zo.AAnYcst) sFMiYa;
                if (aAnYcst.getRespCode().equalsIgnoreCase("0")) {
                    MY3jR.zPJpxWz = new ArrayList();
                    ArrayList<QChIE25g> pendingRequests = aAnYcst.getPendingRequests();
                    int i10 = 0;
                    for (int i11 = 0; i11 < pendingRequests.size(); i11++) {
                        if (pendingRequests.get(i11).getDirection().equalsIgnoreCase(SFMiYa.TYPE_DIGITAL_GOLD_RECEIVED_UPPER)) {
                            MY3jR.zPJpxWz.add(pendingRequests.get(i11));
                            i10++;
                        }
                        if (i10 == 5) {
                            break;
                        }
                    }
                    if (MY3jR.zPJpxWz.size() <= 0 || (rkdvoZ = this.eszJ2B0a) == null || !rkdvoZ.getLifecycle().aXYSYCVY().isAtLeast(VI3TfJlk.AAnYcst.STARTED)) {
                        return;
                    }
                    if (this.aXYSYCVY) {
                        this.eLbhX59K.eszJ2B0a(MY3jR.zPJpxWz);
                        return;
                    }
                    Intent intent = new Intent(this.zDWsfFRp, (Class<?>) UpiRequestMoneyPagerActivity.class);
                    intent.putExtra("pendingRequestModelArrayList", MY3jR.zPJpxWz);
                    this.zDWsfFRp.startActivity(intent);
                }
            }
        }

        @Override // p148ep.MY3jR.InterfaceC1351MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        }
    }
}
