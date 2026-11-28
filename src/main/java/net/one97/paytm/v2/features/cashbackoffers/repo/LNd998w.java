package net.one97.paytm.v2.features.cashbackoffers.repo;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.CashbackMergeCardBase;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class LNd998w implements N1vNRFSd {
    public final Context eszJ2B0a;

    public LNd998w(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.eszJ2B0a = appContext;
    }

    @Override // net.one97.paytm.v2.features.cashbackoffers.repo.N1vNRFSd
    public ZKBAd eszJ2B0a(String str, String str2, String str3, HashMap map) {
        AfGFIA afGFIA = new AfGFIA();
        String strR5PETn = Tp.N1vNRFSd.eszJ2B0a.r5PETn();
        if (!TextUtils.isEmpty(strR5PETn)) {
            String str4 = strR5PETn + "?";
            String str5 = "";
            String str6 = (str == null || str.length() == 0) ? "" : "excludedIds=" + str + "&";
            String str7 = (str2 == null || str2.length() == 0) ? "" : "beforeTime=" + str2 + "&";
            if (str3 != null && str3.length() != 0) {
                str5 = "remainingTypes=" + str3;
            }
            String str8 = str4 + str6 + str7 + str5;
            if (map != null && map.size() > 0) {
                for (Map.Entry entry : map.entrySet()) {
                    str8 = str8 + "&" + entry.getKey() + SFMiYa.EQUAL_TO + entry.getValue();
                }
            }
            CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.GET, str8, CommonMethods.eszJ2B0a.gOqrBax(), new CashbackMergeCardBase(), null, afGFIA, "CashbackLanding", CJRCommonNetworkCall.UserFacing.USER_FACING, 3, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        }
        return afGFIA;
    }
}
