package p740yc;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.Map;
import net.one97.paytm.landingpage.utils.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class RFQ3AA8 {
    public static LNd998w aXYSYCVY;
    public static MY3jR eszJ2B0a;

    public static MY3jR aXYSYCVY() {
        MY3jR mY3jR = eszJ2B0a;
        if (mY3jR != null) {
            return mY3jR;
        }
        try {
            try {
                AfGFIA afGFIA = net.one97.paytm.landingpage.utils.RFQ3AA8.eLbhX59K;
                MY3jR mY3jR2 = (MY3jR) net.one97.paytm.landingpage.utils.RFQ3AA8.class.newInstance();
                eszJ2B0a = mY3jR2;
                return mY3jR2;
            } catch (IllegalAccessException e10) {
                e = e10;
                e.getMessage();
                return null;
            } catch (InstantiationException e11) {
                e = e11;
                e.getMessage();
                return null;
            }
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e12) {
            e = e12;
            e.getMessage();
            return null;
        }
    }

    public static LNd998w eLbhX59K() {
        LNd998w lNd998w = aXYSYCVY;
        if (lNd998w != null) {
            return lNd998w;
        }
        try {
            LNd998w lNd998w2 = (LNd998w) Bv3FS.class.newInstance();
            aXYSYCVY = lNd998w2;
            return lNd998w2;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e10) {
            e10.getMessage();
            return null;
        }
    }

    public static CJRCommonNetworkCall eszJ2B0a(Context context, String str, PaytmCommonApiListener paytmCommonApiListener, Map map, Map map2, CJRCommonNetworkCall.MethodType methodType, String str2, IJRPaytmDataModel iJRPaytmDataModel, CJRCommonNetworkCall.VerticalId verticalId, CJRCommonNetworkCall.UserFacing userFacing) {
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

    public static void zDWsfFRp(MY3jR mY3jR) {
        eszJ2B0a = mY3jR;
    }
}
