package G8;

import android.content.Context;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Jg4Z0Io9 extends IGWlX {
    public PBCommonNetworkCall aXYSYCVY;
    public DuA2vx eLbhX59K;
    public PBNetworkDataModel zDWsfFRp;

    public Jg4Z0Io9(String str, AAnYcst aAnYcst, EzDLb ezDLb, PBNetworkDataModel pBNetworkDataModel, Map map, Map map2, String str2, PBCommonNetworkCall.MethodType httpRequestMethod, PBCommonNetworkCall.VerticalId verticalId, PBCommonNetworkCall.UserFacing userFacing, HashMap additionalParam) {
        Intrinsics.checkNotNullParameter(httpRequestMethod, "httpRequestMethod");
        Intrinsics.checkNotNullParameter(additionalParam, "additionalParam");
        DuA2vx duA2vx = new DuA2vx(aAnYcst, ezDLb);
        this.eLbhX59K = duA2vx;
        Intrinsics.checkNotNull(duA2vx);
        eLbhX59K(str, duA2vx, pBNetworkDataModel, map, map2, str2, null, verticalId, userFacing, additionalParam, httpRequestMethod);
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

    public final void eLbhX59K(String str, DuA2vx duA2vx, PBNetworkDataModel pBNetworkDataModel, Map map, Map map2, String str2, List list, PBCommonNetworkCall.VerticalId verticalId, PBCommonNetworkCall.UserFacing userFacing, HashMap map3, PBCommonNetworkCall.MethodType methodType) {
        if (str != null) {
            if (map2 != null && !map2.containsKey("Content-Type")) {
                map2.put("Content-Type", "application/json");
            }
            Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
            this.eLbhX59K = duA2vx;
            this.zDWsfFRp = pBNetworkDataModel;
            this.aXYSYCVY = eszJ2B0a(applicationContext, str, duA2vx, duA2vx, pBNetworkDataModel, map2, list).setRequestBody(str2).setVerticalId(verticalId).setScreenName((String) map3.get("screen_name")).setUserFacing(userFacing).setRequestQueryParamsMap(map).setType(methodType).build();
        }
    }
}
