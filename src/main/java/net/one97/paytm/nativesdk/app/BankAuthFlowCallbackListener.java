package net.one97.paytm.nativesdk.app;

import android.app.Activity;
import android.os.Bundle;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.UIModel.FDUIModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\rJ\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J\"\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/app/BankAuthFlowCallbackListener;", "", "isDeviceBindingExist", "", "context", "Landroid/app/Activity;", "deviceBindingListener", "Lnet/one97/paytm/nativesdk/app/BankAuthFlowCallbackListener$DeviceBindingListener;", "openBankPasscodeScreen", SFMiYa.KEY_SEATS_INFO, "Landroid/os/Bundle;", "fdUIModel", "Lnet/one97/paytm/nativesdk/instruments/paytmPaymentsBank/UIModel/FDUIModel;", "DeviceBindingListener", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BankAuthFlowCallbackListener {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/app/BankAuthFlowCallbackListener$DeviceBindingListener;", "", "deviceBindingSuccess", "", "isDeviceBindingInitiated", "", "deviceBindingFailure", "doesUserInterrupt", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface DeviceBindingListener {
        void deviceBindingFailure(boolean doesUserInterrupt);

        void deviceBindingSuccess(boolean isDeviceBindingInitiated);
    }

    void isDeviceBindingExist(Activity context, DeviceBindingListener deviceBindingListener);

    void openBankPasscodeScreen(Activity context, Bundle info, FDUIModel fdUIModel);
}
