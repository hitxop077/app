package net.one97.paytm.pluginupi.checkbalance;

import Ik.XbU7b;
import Mj.UpiSinglePspBankAccount;
import Oj.UpiPluginServiceActionResponse;
import Wj.AAnYcst;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.MY3jR;
import net.one97.paytm.pluginupi.checkbalance.UPICheckBalanceHelper$getBalanceCredentials$1$onServiceConnected$startCheckBalanceFlow$1;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import p746yj.LksRT6;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0014¨\u0006\b"}, d2 = {"net/one97/paytm/pluginupi/checkbalance/UPICheckBalanceHelper$getBalanceCredentials$1$onServiceConnected$startCheckBalanceFlow$1", "Landroid/os/ResultReceiver;", "onReceiveResult", "", SDKConstants.GA_KEY_RESULT_CODE, "", "resultData", "Landroid/os/Bundle;", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UPICheckBalanceHelper$getBalanceCredentials$1$onServiceConnected$startCheckBalanceFlow$1 extends ResultReceiver {
    public final /* synthetic */ String fdmP9GD;
    public final /* synthetic */ UpiSinglePspBankAccount gmzPK;
    public final /* synthetic */ Ref.BooleanRef njNibPNp;
    public final /* synthetic */ UPICheckBalanceHelper vo5p9AUA;
    public final /* synthetic */ String xINpNt2d;
    public final /* synthetic */ String zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UPICheckBalanceHelper$getBalanceCredentials$1$onServiceConnected$startCheckBalanceFlow$1(Ref.BooleanRef booleanRef, UPICheckBalanceHelper uPICheckBalanceHelper, UpiSinglePspBankAccount upiSinglePspBankAccount, String str, String str2, String str3, Handler handler) {
        super(handler);
        this.njNibPNp = booleanRef;
        this.vo5p9AUA = uPICheckBalanceHelper;
        this.gmzPK = upiSinglePspBankAccount;
        this.zYD7SXW6 = str;
        this.xINpNt2d = str2;
        this.fdmP9GD = str3;
    }

    public static final Unit aXYSYCVY(UpiPluginServiceActionResponse upiPluginServiceActionResponse, N1vNRFSd n1vNRFSd) {
        return Unit.INSTANCE;
    }

    @Override // android.os.ResultReceiver
    public void onReceiveResult(int resultCode, Bundle resultData) {
        Intrinsics.checkNotNullParameter(resultData, "resultData");
        super.onReceiveResult(resultCode, resultData);
        O0DWnU.eszJ2B0a("CL_LIB", "[CHECK_BALANCE] onReceiveResult : " + resultCode);
        String string = resultData.getString("errorCode");
        String string2 = resultData.getString(AddMoneyConstants.THIRD_PARTY_ERROR);
        String strAXYSYCVY = UpiGTMLoader.pv6OM().aXYSYCVY();
        Intrinsics.checkNotNullExpressionValue(strAXYSYCVY, "bioAuthErrorCodeToMpin(...)");
        List listSplit$default = StringsKt.split$default((CharSequence) strAXYSYCVY, new String[]{"||"}, false, 0, 6, (Object) null);
        String strZDWsfFRp = UpiGTMLoader.pv6OM().zDWsfFRp();
        Intrinsics.checkNotNullExpressionValue(strZDWsfFRp, "bioAuthErrorMsgToMpin(...)");
        List listSplit$default2 = StringsKt.split$default((CharSequence) strZDWsfFRp, new String[]{"||"}, false, 0, 6, (Object) null);
        if (StringsKt.equals$default(string2, SDKConstants.MPIN_BACK_PRESS_MESSAGE, false, 2, null) || (((string2 == null || StringsKt.isBlank(string2)) && (string == null || StringsKt.isBlank(string))) || CollectionsKt.contains(listSplit$default, string) || CollectionsKt.contains(listSplit$default2, string2) || !this.njNibPNp.element)) {
            if (resultCode != 3) {
                this.vo5p9AUA.egsKh(resultData, this.zYD7SXW6, this.gmzPK, this.xINpNt2d);
                return;
            }
            this.vo5p9AUA.gmzPK.onRequestEnd();
            AAnYcst aAnYcstIvfTYNl = MY3jR.eszJ2B0a.ivfTYNl();
            Context context = this.vo5p9AUA.vo5p9AUA;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            String derivedAccRefId = this.gmzPK.getDerivedAccRefId();
            aAnYcstIvfTYNl.ivfTYNl(activity, derivedAccRefId == null ? "" : derivedAccRefId, -1, true, true, this.vo5p9AUA.bBHqyf, SDKConstants.GA_CHECK_BALANCE_ACTION);
            return;
        }
        O0DWnU.eszJ2B0a("CL_LIB", "**** getBalanceCredentials() onReceiveResult : Err msg = " + string2 + " Err Code = " + string + " | BioAuth failed , switching to MPin flow ***");
        net.one97.paytm.pluginupi.common.utils.MY3jR mY3jR = net.one97.paytm.pluginupi.common.utils.MY3jR.eszJ2B0a;
        if (mY3jR.rJCQt16(this.vo5p9AUA.vo5p9AUA)) {
            new XbU7b().qLLw0g(this.vo5p9AUA.vo5p9AUA, true, true, null, null, "deregister_call_from_threshold_gtm", this.vo5p9AUA.vskcqLTQ, Oj.MY3jR.SYSTEM_CL_ERROR, new Function2() { // from class: Aj.MY3jR
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UPICheckBalanceHelper$getBalanceCredentials$1$onServiceConnected$startCheckBalanceFlow$1.aXYSYCVY((UpiPluginServiceActionResponse) obj, (N1vNRFSd) obj2);
                }
            });
        } else {
            mY3jR.oZ7qYn(this.vo5p9AUA.vo5p9AUA);
        }
        Qq2TyU2J.eszJ2B0a.osx7Pl0E(this.vo5p9AUA.vo5p9AUA, "check_bal", LksRT6.eszJ2B0a.qLLw0g(), CollectionsKt.arrayListOf(string == null ? "" : string, string2 != null ? string2 : ""), null, this.vo5p9AUA.vskcqLTQ, "TPAP_UPI");
        MY3jR.eszJ2B0a.eLbhX59K().f4bPf(this.vo5p9AUA.vo5p9AUA, "bio_auth", this.vo5p9AUA.vskcqLTQ, "bio_auth_error_bal", "bioErrorCode -> " + string, "TPAP_UPI", "bioErrorMsg -> " + string2);
        Ref.BooleanRef booleanRef = this.njNibPNp;
        booleanRef.element = false;
        UPICheckBalanceHelper$getBalanceCredentials$1.aXYSYCVY(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, booleanRef, this.fdmP9GD, this.xINpNt2d);
    }
}
