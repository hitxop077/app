package net.one97.paytm.pluginupi.lite;

import Mj.UpiLrnDetails;
import android.app.Activity;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"net/one97/paytm/pluginupi/lite/UPILiteSDKInteractor$getCLRemoteResultReceiverForARQC$1", "Landroid/os/ResultReceiver;", "", SDKConstants.GA_KEY_RESULT_CODE, "Landroid/os/Bundle;", "resultData", "", "onReceiveResult", "(ILandroid/os/Bundle;)V", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UPILiteSDKInteractor$getCLRemoteResultReceiverForARQC$1 extends ResultReceiver {
    public final /* synthetic */ UpiLrnDetails gmzPK;
    public final /* synthetic */ Function2 njNibPNp;
    public final /* synthetic */ String vo5p9AUA;
    public final /* synthetic */ Activity zYD7SXW6;

    @Override // android.os.ResultReceiver
    public void onReceiveResult(int resultCode, Bundle resultData) {
        Intrinsics.checkNotNullParameter(resultData, "resultData");
        super.onReceiveResult(resultCode, resultData);
        String string = resultData.getString(AddMoneyConstants.THIRD_PARTY_ERROR);
        if (string != null && string.length() != 0) {
            UPILiteSDKInteractor uPILiteSDKInteractor = UPILiteSDKInteractor.eszJ2B0a;
            uPILiteSDKInteractor.ixFdeR("getARQC() - CL lib error -> " + string);
            this.njNibPNp.invoke(null, uPILiteSDKInteractor.asrpyB("CL lib error", uPILiteSDKInteractor.pGHyP(string)));
            return;
        }
        String str = (String) net.one97.paytm.pluginupi.common.network.XbU7b.eszJ2B0a.mTWLV(resultData, this.vo5p9AUA).getSecond();
        if (str == null || str.length() == 0) {
            UPILiteSDKInteractor uPILiteSDKInteractor2 = UPILiteSDKInteractor.eszJ2B0a;
            uPILiteSDKInteractor2.ixFdeR("getARQC() - inside getToken api call -> success() -> arpc is null or empty");
            this.njNibPNp.invoke(null, uPILiteSDKInteractor2.asrpyB("arqc is null or empty", XVd5q.eszJ2B0a.pGHyP()));
            return;
        }
        UPILiteSDKInteractor uPILiteSDKInteractor3 = UPILiteSDKInteractor.eszJ2B0a;
        uPILiteSDKInteractor3.ixFdeR("getARQC() -inside getToken api call -> success() -> arpc is successful");
        uPILiteSDKInteractor3.yeAakhkZ(this.gmzPK.getAccRefId());
        net.one97.paytm.pluginupi.common.utils.VVpVRy.rrOpSI(this.zYD7SXW6, Boolean.TRUE);
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().rtsRj(this.zYD7SXW6, "", "", "clsync", "ARQC generated");
        this.njNibPNp.invoke(str, null);
        net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp.osx7Pl0E("arqc");
    }
}
