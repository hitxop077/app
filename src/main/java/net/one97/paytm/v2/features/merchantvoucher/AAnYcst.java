package net.one97.paytm.v2.features.merchantvoucher;

import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.CashBackBaseTNCModal;
import net.one97.paytm.common.entity.vipcashback.VoucherTermsResponse;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.utils.CommonMethods;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AAnYcst implements MY3jR {
    @Override // net.one97.paytm.v2.features.merchantvoucher.MY3jR
    public ZKBAd aXYSYCVY(String url, String screenName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        AfGFIA afGFIA = new AfGFIA();
        CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.GET, url, CommonMethods.eszJ2B0a.gOqrBax(), new VoucherTermsResponse(), null, afGFIA, screenName, CJRCommonNetworkCall.UserFacing.USER_FACING, 0, null, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        return afGFIA;
    }

    @Override // net.one97.paytm.v2.features.merchantvoucher.MY3jR
    public ZKBAd eszJ2B0a(String url, String screenName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        AfGFIA afGFIA = new AfGFIA();
        CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.GET, url, CommonMethods.eszJ2B0a.gOqrBax(), new CashBackBaseTNCModal(), null, afGFIA, screenName, CJRCommonNetworkCall.UserFacing.USER_FACING, 0, null, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        return afGFIA;
    }
}
