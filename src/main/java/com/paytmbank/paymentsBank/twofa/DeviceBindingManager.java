package com.paytmbank.paymentsBank.twofa;

import androidx.appcompat.app.AppCompatActivity;
import com.paytmbank.paymentsBank.listeners.IPaymentsBankListener;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\nJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/paytmbank/paymentsBank/twofa/DeviceBindingManager;", "", "deviceBindingConfig", "Lcom/paytmbank/paymentsBank/twofa/DeviceBindingConfig;", "<init>", "(Lcom/paytmbank/paymentsBank/twofa/DeviceBindingConfig;)V", "getDeviceBindingConfig", "()Lcom/paytmbank/paymentsBank/twofa/DeviceBindingConfig;", "setDeviceBindingConfig", "isDeviceBindingExist", "", "isBankDeviceBindingExist", "initiateDeviceBinding", "", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "pbCallBack", "Lcom/paytmbank/paymentsBank/twofa/PBServiceDelegate;", "initiateBankDeviceBinding", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceBindingManager {
    private DeviceBindingConfig deviceBindingConfig;

    public DeviceBindingManager(DeviceBindingConfig deviceBindingConfig) {
        this.deviceBindingConfig = deviceBindingConfig;
    }

    public final DeviceBindingConfig getDeviceBindingConfig() {
        return this.deviceBindingConfig;
    }

    public final void initiateBankDeviceBinding(AppCompatActivity activity, PBServiceDelegate pbCallBack) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pbCallBack, "pbCallBack");
        try {
            PaymentsBankHelper.getImplListener().checkAndInitiateDeviceBindingBankAuth(activity, this.deviceBindingConfig, pbCallBack);
        } catch (Exception e10) {
            e10.printStackTrace();
            e10.getMessage();
        }
    }

    public final void initiateDeviceBinding(AppCompatActivity activity, PBServiceDelegate pbCallBack) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pbCallBack, "pbCallBack");
        try {
            PaymentsBankHelper.getImplListener().checkAndInitiateDeviceBinding(activity, this.deviceBindingConfig, pbCallBack);
        } catch (Exception e10) {
            e10.printStackTrace();
            e10.getMessage();
        }
    }

    public final boolean isBankDeviceBindingExist() {
        String verticalName;
        IPaymentsBankListener implListener = PaymentsBankHelper.getImplListener();
        DeviceBindingConfig deviceBindingConfig = this.deviceBindingConfig;
        if (deviceBindingConfig == null || (verticalName = deviceBindingConfig.getVerticalName()) == null) {
            verticalName = "";
        }
        return implListener.isDeviceBindingExistBankAuth(verticalName);
    }

    public final boolean isDeviceBindingExist() {
        String verticalName;
        IPaymentsBankListener implListener = PaymentsBankHelper.getImplListener();
        DeviceBindingConfig deviceBindingConfig = this.deviceBindingConfig;
        if (deviceBindingConfig == null || (verticalName = deviceBindingConfig.getVerticalName()) == null) {
            verticalName = "";
        }
        return implListener.isDeviceBindingExist(verticalName);
    }

    public final void setDeviceBindingConfig(DeviceBindingConfig deviceBindingConfig) {
        this.deviceBindingConfig = deviceBindingConfig;
    }
}
