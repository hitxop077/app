package p601tl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import java.util.ArrayList;
import java.util.Map;
import net.one97.paytm.common.entity.CJRUserInfoV2;
import net.one97.paytm.common.entity.wallet.RecentSendMoney;
import net.one97.paytm.deeplink.AL02fFI;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.OhhnIqrf;
import net.one97.paytm.utils.PGzD6265;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class LNd998w {
    public static Rk.MY3jR eszJ2B0a = new Rk.MY3jR() { // from class: tl.RFQ3AA8
    };

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ p352le.MY3jR njNibPNp;

        public MY3jR(p352le.MY3jR mY3jR) {
            this.njNibPNp = mY3jR;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            this.njNibPNp.mTWLV(networkCustomError);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            this.njNibPNp.onResponse(iJRPaytmDataModel);
        }
    }

    public static CJRCommonNetworkCall aXYSYCVY(Context context, String str, PaytmCommonApiListener paytmCommonApiListener, Map map, Map map2, CJRCommonNetworkCall.MethodType methodType, String str2, IJRPaytmDataModel iJRPaytmDataModel, CJRCommonNetworkCall.VerticalId verticalId, CJRCommonNetworkCall.UserFacing userFacing) {
        CJRCommonNetworkCallBuilder paytmCommonApiListener2 = new CJRCommonNetworkCallBuilder().setContext(context).setVerticalId(verticalId).setType(methodType).setUserFacing(userFacing).setScreenName(context.getClass().getSimpleName()).setUrl(str).setModel(iJRPaytmDataModel).setPaytmCommonApiListener(paytmCommonApiListener);
        if (map != null) {
            paytmCommonApiListener2.setRequestHeaders(map);
        }
        if (!TextUtils.isEmpty(str2)) {
            paytmCommonApiListener2.setRequestBody(str2);
        }
        if (map2 != null && map2.size() > 0) {
            paytmCommonApiListener2.setRequestQueryParamsMap(map2);
        }
        return paytmCommonApiListener2.build();
    }

    public static void dUI84(Context context, RecentSendMoney recentSendMoney) {
        Intent intent = new Intent();
        intent.putExtra("NAME", recentSendMoney.getName());
        intent.putExtra("PHONE_NUMBER", recentSendMoney.getName());
        intent.putExtra("MODE", "RECENT_SCAN");
        p454op.MY3jR.fk0tr(intent, (Activity) context);
    }

    public static void eLbhX59K(Activity activity, String str, p352le.MY3jR mY3jR) {
        p364lq.MY3jR.eszJ2B0a(activity, str, new MY3jR(mY3jR));
    }

    public static void eszJ2B0a(Context context, FragmentManager fragmentManager) {
        OhhnIqrf.eszJ2B0a(LNd998w.class, "checkAnShowBankAccOpenPopup");
        if (GTMLoader.pGHyP().xAepMXB() != 0) {
            if (p484pp.MY3jR.eLbhX59K(context).getNumVal() == net.one97.paytm.utils.MY3jR.ISSUED.getNumVal()) {
                p484pp.MY3jR.ivfTYNl(context);
            } else {
                p484pp.MY3jR.aXYSYCVY(context);
                oZ7qYn(context, fragmentManager);
            }
        }
    }

    public static boolean ivfTYNl(String str) {
        return p454op.MY3jR.nyeBEo(str);
    }

    public static void oZ7qYn(Context context, FragmentManager fragmentManager) {
        OhhnIqrf.eszJ2B0a(LNd998w.class, "openBankAccountPopup");
        if (p484pp.MY3jR.zDWsfFRp() != null) {
            p484pp.MY3jR.zDWsfFRp().show(fragmentManager, "bottomSheetDialogFragment");
        }
    }

    public static void osx7Pl0E(Activity activity, int i10) {
        Intent intent = new Intent();
        intent.setAction(PaymentBankConstants.ACTION_SET_PASSCODE);
        AL02fFI.eszJ2B0a.osx7Pl0E(activity, intent);
    }

    public static void qLLw0g(CJRUserInfoV2 cJRUserInfoV2, Context context) {
        ArrayList<String> userTypes = cJRUserInfoV2.getUserTypes();
        if (userTypes == null || userTypes.size() <= 0) {
            PGzD6265.ceTXybVl(context, false);
            PGzD6265.egsKh(context, false);
            return;
        }
        if (userTypes.contains(SFMiYa.PAYTM_PRIME_USER)) {
            PGzD6265.ceTXybVl(context, true);
        } else {
            PGzD6265.ceTXybVl(context, false);
        }
        if (userTypes.contains(SFMiYa.PAYTM_POST_PAID_USER)) {
            PGzD6265.egsKh(context, true);
        } else {
            PGzD6265.egsKh(context, false);
        }
    }

    public static void rjljd6i(Intent intent, Activity activity) {
        p454op.MY3jR.fk0tr(intent, activity);
    }

    public static void zPJpxWz(Context context, String str, String str2, ArrayList arrayList, String str3, String str4, String str5) {
        net.one97.paytm.gtm.LNd998w.iH2Sq1o7(context, str, str2, arrayList, str3, str4, str5);
    }

    public static void zDWsfFRp(Activity activity, PaytmCommonApiListener paytmCommonApiListener) {
    }
}
