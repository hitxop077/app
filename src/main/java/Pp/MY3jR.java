package Pp;

import Tp.N1vNRFSd;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.ZKBAd;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.CashBackBaseMyOfferModalV4;
import net.one97.paytm.common.entity.vipcashback.CashBackTxnOrderStatus;
import net.one97.paytm.common.entity.vipcashback.CashbackAdsScratchCardStatus;
import net.one97.paytm.common.entity.vipcashback.CashbackAllCards;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR implements AAnYcst {
    public final Context eszJ2B0a;

    public MY3jR(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    @Override // Pp.AAnYcst
    public ZKBAd aXYSYCVY() {
        AfGFIA afGFIA = new AfGFIA();
        String strC1pvtY = N1vNRFSd.eszJ2B0a.c1pvtY();
        if (strC1pvtY == null) {
            strC1pvtY = "";
        }
        String str = strC1pvtY;
        if (!TextUtils.isEmpty(str)) {
            CommonUtility commonUtility = CommonUtility.eszJ2B0a;
            CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.GET;
            HashMap mapGOqrBax = CommonMethods.eszJ2B0a.gOqrBax();
            mapGOqrBax.put("X-USER-ID", Lx1jI.mdZSo(this.eszJ2B0a));
            Unit unit = Unit.INSTANCE;
            commonUtility.yxejkub(methodType, str, mapGOqrBax, new CashbackAdsScratchCardStatus(), null, afGFIA, "HomeAdsScratchCard", CJRCommonNetworkCall.UserFacing.SILENT, 0, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        }
        return afGFIA;
    }

    @Override // Pp.AAnYcst
    public ZKBAd eLbhX59K(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        AfGFIA afGFIA = new AfGFIA();
        String strRJCQt16 = N1vNRFSd.eszJ2B0a.rJCQt16();
        if (strRJCQt16 == null) {
            strRJCQt16 = "";
        }
        String str = strRJCQt16;
        if (TextUtils.isEmpty(str)) {
            return afGFIA;
        }
        CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.POST, str, CommonMethods.eszJ2B0a.gOqrBax(), new CashBackBaseMyOfferModalV4(), data, afGFIA, "PostTxnCashback", CJRCommonNetworkCall.UserFacing.USER_FACING, 3, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : ModuleDescriptor.MODULE_VERSION, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        return afGFIA;
    }

    @Override // Pp.AAnYcst
    public ZKBAd eszJ2B0a(int i10, int i11, String str, int i12) {
        AfGFIA afGFIA = new AfGFIA();
        String str2 = N1vNRFSd.eszJ2B0a.sxIF4R1() + str;
        if (!TextUtils.isEmpty(str2)) {
            CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.GET, str2 + "&retry_attempt=" + i11 + "&sync=" + (i11 == i12 ? "true" : SDKConstants.FALSE), CommonMethods.eszJ2B0a.bzHsCEa(), new CashBackTxnOrderStatus(), null, afGFIA, "PostTxnCashback", CJRCommonNetworkCall.UserFacing.USER_FACING, 5, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : i10, (7168 & 4096) != 0 ? null : null);
        }
        return afGFIA;
    }

    @Override // Pp.AAnYcst
    public ZKBAd ivfTYNl(int i10, int i11, String str, String str2, String str3) {
        String str4;
        AfGFIA afGFIA = new AfGFIA();
        String strDUI84 = N1vNRFSd.eszJ2B0a.dUI84();
        if (!TextUtils.isEmpty(str)) {
            str4 = strDUI84 + "?txn_id=" + str;
            if (!TextUtils.isEmpty(str3)) {
                str4 = str4 + str3;
            }
        } else if (TextUtils.isEmpty(str2)) {
            str4 = null;
        } else {
            str4 = strDUI84 + "?order_id=" + str2;
            if (!TextUtils.isEmpty(str3)) {
                str4 = str4 + str3;
            }
        }
        if (!TextUtils.isEmpty(str4)) {
            CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.GET, str4 + "&retryAttempt=" + i11, CommonMethods.eszJ2B0a.gOqrBax(), new CashBackBaseMyOfferModalV4(), null, afGFIA, "PostTxnCashback", CJRCommonNetworkCall.UserFacing.USER_FACING, 5, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : i10, (7168 & 4096) != 0 ? null : null);
        }
        return afGFIA;
    }

    @Override // Pp.AAnYcst
    public ZKBAd zDWsfFRp(String scratchCardIds) {
        Intrinsics.checkNotNullParameter(scratchCardIds, "scratchCardIds");
        AfGFIA afGFIA = new AfGFIA();
        String strFJF5ikJ = N1vNRFSd.eszJ2B0a.fJF5ikJ();
        if (TextUtils.isEmpty(strFJF5ikJ)) {
            return afGFIA;
        }
        CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.GET, strFJF5ikJ + scratchCardIds, CommonMethods.eszJ2B0a.gOqrBax(), new CashbackAllCards(), null, afGFIA, "PostTxnCashback", CJRCommonNetworkCall.UserFacing.USER_FACING, 2, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        return afGFIA;
    }
}
