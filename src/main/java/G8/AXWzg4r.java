package G8;

import android.content.Context;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.PBCommonNetworkCallBuilder;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AXWzg4r extends IGWlX {
    public PBCommonNetworkCall aXYSYCVY;
    public DuA2vx eLbhX59K;
    public PBNetworkDataModel zDWsfFRp;

    public AXWzg4r(Context context, String str, AAnYcst aAnYcst, EzDLb ezDLb, PBNetworkDataModel pBNetworkDataModel, Map map, Map map2, PBCommonNetworkCall.VerticalId verticalId, PBCommonNetworkCall.UserFacing userFacing, HashMap map3) {
        eLbhX59K(str, new DuA2vx(aAnYcst, ezDLb), pBNetworkDataModel, map, map2, null, verticalId, userFacing, map3);
    }

    public final void aXYSYCVY() {
        if (!p497q7.Lx1jI.eGN7m5(PaymentsBankHelper.getImplListener().getApplicationContext())) {
            DuA2vx duA2vx = this.eLbhX59K;
            Intrinsics.checkNotNull(duA2vx);
            duA2vx.onErrorResponse(-1, this.zDWsfFRp, new PBNetworkCustomError());
        } else {
            PBCommonNetworkCall pBCommonNetworkCall = this.aXYSYCVY;
            if (pBCommonNetworkCall != null) {
                pBCommonNetworkCall.performNetworkRequest();
            }
        }
    }

    public final void eLbhX59K(String str, DuA2vx duA2vx, PBNetworkDataModel pBNetworkDataModel, Map map, Map map2, List list, PBCommonNetworkCall.VerticalId verticalId, PBCommonNetworkCall.UserFacing userFacing, HashMap map3) {
        if (str != null) {
            if (map2 != null && !map2.containsKey("Content-Type")) {
                map2.put("Content-Type", "application/json");
            }
            Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
            this.eLbhX59K = duA2vx;
            this.zDWsfFRp = pBNetworkDataModel;
            PBCommonNetworkCallBuilder verticalId2 = eszJ2B0a(applicationContext, str, duA2vx, duA2vx, pBNetworkDataModel, map2, list).setType(PBCommonNetworkCall.MethodType.GET).setVerticalId(verticalId);
            Intrinsics.checkNotNull(map3);
            this.aXYSYCVY = verticalId2.setScreenName((String) map3.get("screen_name")).setUserFacing(userFacing).setContext(applicationContext).setRequestQueryParamsMap(map).build();
        }
    }
}
