package Ef;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginInternationalTxnReqDetails;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class GU39Hcg {
    public static final Bv3FS eszJ2B0a(Context context, String str, String str2, String str3, String str4, String str5, int i10, String str6, String str7, Integer num, String str8, Ae.AAnYcst.MY3jR mY3jR, String str9, String str10, String str11, boolean z10, boolean z11, Integer num2, boolean z12, String str12, boolean z13, String str13, String str14, String str15, String str16, UpiPluginInternationalTxnReqDetails upiPluginInternationalTxnReqDetails, boolean z14, String str17, String str18, String str19, String str20, String str21, String str22, String str23) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strOsx7Pl0E = z14 ? p078cf.GU39Hcg.eszJ2B0a.osx7Pl0E(str) : ZKBAd.dUI84(str);
        String strDUI84 = ZKBAd.dUI84(str2);
        String strCeTXybVl = net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(str4);
        Intrinsics.checkNotNullExpressionValue(strCeTXybVl, "priceToString(...)");
        return new Bv3FS(strOsx7Pl0E, strDUI84, strCeTXybVl, i10, XbU7b.qLLw0g(), str7, num, str6, str8, str5, ZKBAd.dUI84(str3), mY3jR, str9, str10, str11, z10, z11, num2, z12, z13, str13, str14, upiPluginInternationalTxnReqDetails != null ? upiPluginInternationalTxnReqDetails.getForeignCurrency() : null, upiPluginInternationalTxnReqDetails != null ? upiPluginInternationalTxnReqDetails.getForeignAmount() : null, null, z14, str18);
    }
}
