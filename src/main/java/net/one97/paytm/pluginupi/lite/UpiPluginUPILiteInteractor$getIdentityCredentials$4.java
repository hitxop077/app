package net.one97.paytm.pluginupi.lite;

import android.os.Bundle;
import android.os.ResultReceiver;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"net/one97/paytm/pluginupi/lite/UpiPluginUPILiteInteractor$getIdentityCredentials$4", "Landroid/os/ResultReceiver;", "", SDKConstants.GA_KEY_RESULT_CODE, "Landroid/os/Bundle;", "resultData", "", "onReceiveResult", "(ILandroid/os/Bundle;)V", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiPluginUPILiteInteractor$getIdentityCredentials$4 extends ResultReceiver {
    public final /* synthetic */ Function2 njNibPNp;

    @Override // android.os.ResultReceiver
    public void onReceiveResult(int resultCode, Bundle resultData) throws JSONException {
        Intrinsics.checkNotNullParameter(resultData, "resultData");
        super.onReceiveResult(resultCode, resultData);
        UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
        net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(upiPluginUPILiteInteractor.wzitIAJ8(), "identity->parse data");
        upiPluginUPILiteInteractor.t6NhO2(resultData, this.njNibPNp);
    }
}
