package net.one97.paytm.pluginupi.lite;

import Mj.UpiLrnDetails;
import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0014¨\u0006\b"}, d2 = {"net/one97/paytm/pluginupi/lite/UPILiteSDKInteractor$getCLRemoteResultReceiverForARQCWithRetry$1", "Landroid/os/ResultReceiver;", "onReceiveResult", "", SDKConstants.GA_KEY_RESULT_CODE, "", "resultData", "Landroid/os/Bundle;", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UPILiteSDKInteractor$getCLRemoteResultReceiverForARQCWithRetry$1 extends ResultReceiver {
    public final /* synthetic */ String dNE3s;
    public final /* synthetic */ String fdmP9GD;
    public final /* synthetic */ UpiLrnDetails gmzPK;
    public final /* synthetic */ String i2VlO;
    public final /* synthetic */ int njNibPNp;
    public final /* synthetic */ String pz7TsV;
    public final /* synthetic */ Activity vo5p9AUA;
    public final /* synthetic */ String vskcqLTQ;
    public final /* synthetic */ String xINpNt2d;
    public final /* synthetic */ p083ck.MY3jR zYD7SXW6;
    public final /* synthetic */ String zigsCJW;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UPILiteSDKInteractor$getCLRemoteResultReceiverForARQCWithRetry$1(int i10, Activity activity, UpiLrnDetails upiLrnDetails, p083ck.MY3jR mY3jR, String str, String str2, String str3, String str4, String str5, String str6, String str7, Handler handler) {
        super(handler);
        this.njNibPNp = i10;
        this.vo5p9AUA = activity;
        this.gmzPK = upiLrnDetails;
        this.zYD7SXW6 = mY3jR;
        this.xINpNt2d = str;
        this.fdmP9GD = str2;
        this.vskcqLTQ = str3;
        this.pz7TsV = str4;
        this.dNE3s = str5;
        this.i2VlO = str6;
        this.zigsCJW = str7;
    }

    public static final Unit aXYSYCVY(Activity activity, String str, String str2, UpiLrnDetails upiLrnDetails, String str3, String str4, String str5, String str6, int i10, p083ck.MY3jR mY3jR, String str7, boolean z10, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (z10) {
            UPILiteSDKInteractor.eszJ2B0a.kOOHmYh(activity, str, str2, upiLrnDetails, str3, str4, str5, str6, i10 - 1, mY3jR);
        } else {
            UPILiteSDKInteractor uPILiteSDKInteractor = UPILiteSDKInteractor.eszJ2B0a;
            p083ck.MY3jR.aXYSYCVY(mY3jR, uPILiteSDKInteractor.asrpyB("tried remote sync for arqc but failed -> " + (n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null), uPILiteSDKInteractor.pGHyP(str7)), false, 2, null);
        }
        return Unit.INSTANCE;
    }

    @Override // android.os.ResultReceiver
    public void onReceiveResult(int resultCode, Bundle resultData) {
        Intrinsics.checkNotNullParameter(resultData, "resultData");
        super.onReceiveResult(resultCode, resultData);
        final String string = resultData.getString(AddMoneyConstants.THIRD_PARTY_ERROR);
        if (string != null && string.length() != 0 && this.njNibPNp > 0 && string != null && StringsKt.contains((CharSequence) string, (CharSequence) XVd5q.AAnYcst.eszJ2B0a.uTIfLNK0(), true)) {
            UPILiteSDKInteractor uPILiteSDKInteractor = UPILiteSDKInteractor.eszJ2B0a;
            Activity activity = this.vo5p9AUA;
            String accRefId = this.gmzPK.getAccRefId();
            Intrinsics.checkNotNull(accRefId);
            String lrn = this.gmzPK.getLrn();
            Intrinsics.checkNotNull(lrn);
            String vpa = this.gmzPK.getVpa();
            final Activity activity2 = this.vo5p9AUA;
            final String str = this.fdmP9GD;
            final String str2 = this.vskcqLTQ;
            final UpiLrnDetails upiLrnDetails = this.gmzPK;
            final String str3 = this.pz7TsV;
            final String str4 = this.dNE3s;
            final String str5 = this.i2VlO;
            final String str6 = this.zigsCJW;
            final int i10 = this.njNibPNp;
            final p083ck.MY3jR mY3jR = this.zYD7SXW6;
            uPILiteSDKInteractor.r1Qlf(activity, accRefId, lrn, vpa, new Function2() { // from class: net.one97.paytm.pluginupi.lite.AfGFIA
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UPILiteSDKInteractor$getCLRemoteResultReceiverForARQCWithRetry$1.aXYSYCVY(activity2, str, str2, upiLrnDetails, str3, str4, str5, str6, i10, mY3jR, string, ((Boolean) obj).booleanValue(), (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                }
            });
            return;
        }
        if (string != null && string.length() != 0) {
            UPILiteSDKInteractor uPILiteSDKInteractor2 = UPILiteSDKInteractor.eszJ2B0a;
            uPILiteSDKInteractor2.ixFdeR("getARQC() - CL lib error -> " + string);
            p083ck.MY3jR.aXYSYCVY(this.zYD7SXW6, uPILiteSDKInteractor2.asrpyB("CL lib error", uPILiteSDKInteractor2.pGHyP(string)), false, 2, null);
            return;
        }
        String str7 = (String) net.one97.paytm.pluginupi.common.network.XbU7b.eszJ2B0a.mTWLV(resultData, this.xINpNt2d).getSecond();
        if (str7 == null || str7.length() == 0) {
            UPILiteSDKInteractor uPILiteSDKInteractor3 = UPILiteSDKInteractor.eszJ2B0a;
            uPILiteSDKInteractor3.ixFdeR("getARQC() - inside getToken api call -> success() -> arpc is null or empty");
            p083ck.MY3jR.aXYSYCVY(this.zYD7SXW6, uPILiteSDKInteractor3.asrpyB("arqc is null or empty", XVd5q.eszJ2B0a.pGHyP()), false, 2, null);
            return;
        }
        UPILiteSDKInteractor uPILiteSDKInteractor4 = UPILiteSDKInteractor.eszJ2B0a;
        uPILiteSDKInteractor4.ixFdeR("getARQC() -inside getToken api call -> success() -> arpc is successful");
        uPILiteSDKInteractor4.yeAakhkZ(this.gmzPK.getAccRefId());
        net.one97.paytm.pluginupi.common.utils.VVpVRy.rrOpSI(this.vo5p9AUA, Boolean.TRUE);
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().rtsRj(this.vo5p9AUA, "", "", "clsync", "ARQC generated");
        this.zYD7SXW6.onSuccess(str7);
        net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp.osx7Pl0E("arqc");
    }
}
