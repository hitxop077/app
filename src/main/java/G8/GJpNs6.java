package G8;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.paymentsBank.utils.PBUtils;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class GJpNs6 {
    public static final GJpNs6 eszJ2B0a = new GJpNs6();
    public static final String aXYSYCVY = GJpNs6.class.getSimpleName();

    public final IGWlX eszJ2B0a(Context context, AAnYcst listener, EzDLb ezDLb, PBCommonNetworkCall.VerticalId verticalId, PBCommonNetworkCall.UserFacing userFacing, HashMap map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        HashMap map2 = new HashMap();
        map2.put("User-Token", p497q7.VVpVRy.zDWsfFRp(context));
        map2.put("Client-Id", "ANDROID");
        Object systemService = context.getSystemService(p524r4.HicDZW.KEY_PHONE);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        map2.put("x-device-identifier", p497q7.Lx1jI.baBvqf(context, (TelephonyManager) systemService));
        map2.put("channel", PNhZ1c.eszJ2B0a.mTWLV());
        String strAXYSYCVY = p497q7.Lx1jI.aXYSYCVY(context, FOuNY.eszJ2B0a());
        PBUtils pBUtils = PBUtils.INSTANCE;
        Intrinsics.checkNotNull(strAXYSYCVY);
        return new AXWzg4r(context, pBUtils.getAccUrl(strAXYSYCVY), listener, ezDLb, new BankStatusModel(null, null, null, null, null, null, null, null, null, 511, null), null, map2, verticalId, userFacing, map);
    }
}
