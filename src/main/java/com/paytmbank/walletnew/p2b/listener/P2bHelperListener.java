package com.paytmbank.walletnew.p2b.listener;

import android.app.Activity;
import android.os.Bundle;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010\u0005\u001a\u00020\u00032\u000e\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bH&J\b\u0010\t\u001a\u00020\u0003H&J$\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&J&\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H&¨\u0006\u0016"}, d2 = {"Lcom/paytmbank/walletnew/p2b/listener/P2bHelperListener;", "", "onSendMoneyRequestStart", "", "onSendMoneyRequestComplete", "onMoneySent", "var1", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRDataModel;", "onSessionTimeOut", "openPbAuthFlow", SDKConstants.AUTH_PASS_CODE_EXIST, "", "amount", "", SFMiYa.KEY_SEATS_INFO, "Landroid/os/Bundle;", "openPbDeviceBindingFlow", "context", "Landroid/app/Activity;", "deviceBindingListener", "Lcom/paytmbank/walletnew/p2b/listener/TwoFADeviceBindingListener;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface P2bHelperListener {
    void onMoneySent(PBNetworkDataModel var1);

    void onSendMoneyRequestComplete();

    void onSendMoneyRequestStart();

    void onSessionTimeOut();

    void openPbAuthFlow(boolean isPasscodeExist, String amount, Bundle info);

    void openPbDeviceBindingFlow(Activity context, Bundle info, TwoFADeviceBindingListener deviceBindingListener);
}
