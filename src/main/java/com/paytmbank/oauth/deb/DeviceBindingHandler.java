package com.paytmbank.oauth.deb;

import C8.RFQ3AA8;
import C8.W7Cnq5;
import android.app.Activity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.UvR31Td;
import com.paytm.network.CellularNetworkHelper;
import com.paytmbank.oauth.OauthModule;
import com.paytmbank.oauth.interfaces.DeviceBindingCallback;
import com.paytmbank.oauth.models.DeviceBindingError;
import com.paytmbank.oauth.utils.OAuthPreferenceHelper;
import com.paytmbank.oauth.utils.OAuthUtils;
import java.util.Locale;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p498q8.MY3jR;
import p528r8.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J*\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\"\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/paytmbank/oauth/deb/DeviceBindingHandler;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "isDebExist", "", "checkAndInitiateDeviceBinding", "", "activity", "Landroid/app/Activity;", "mobileNumber", "deviceBindingConfig", "Lcom/paytmbank/oauth/deb/DeviceBindingClientConfig;", "callback", "Lcom/paytmbank/oauth/interfaces/DeviceBindingCallback;", "initiateDeviceBinding", ScanNPayPaymentsConstants.KEY_BUNDLE, "Landroid/os/Bundle;", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceBindingHandler {
    public static final DeviceBindingHandler INSTANCE = new DeviceBindingHandler();
    private static final String TAG = "OAUTH_DEB";

    private DeviceBindingHandler() {
    }

    private final void initiateDeviceBinding(Activity activity, Bundle bundle, DeviceBindingCallback callback) throws Exception {
        if (activity instanceof AppCompatActivity) {
            UvR31Td uvR31TdRtsRj = ((AppCompatActivity) activity).getSupportFragmentManager().rtsRj();
            Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
            uvR31TdRtsRj.ivfTYNl(GU39Hcg.INSTANCE.eLbhX59K(bundle, callback), GU39Hcg.class.getName());
            uvR31TdRtsRj.qLLw0g();
            return;
        }
        if (!MY3jR.eszJ2B0a) {
            Objects.toString(activity);
            return;
        }
        throw new Exception("Activity " + activity + " not allowed to init device binding, expected AppCompatActivity");
    }

    public final void checkAndInitiateDeviceBinding(Activity activity, String mobileNumber, DeviceBindingClientConfig deviceBindingConfig, DeviceBindingCallback callback) throws Exception {
        String debInitReason;
        String debInitSubReason;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mobileNumber, "mobileNumber");
        if (deviceBindingConfig == null || (debInitReason = deviceBindingConfig.getDebInitReason()) == null) {
            debInitReason = "";
        }
        Locale locale = Locale.ROOT;
        String lowerCase = debInitReason.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (deviceBindingConfig == null || (debInitSubReason = deviceBindingConfig.getDebInitSubReason()) == null) {
            debInitSubReason = "";
        }
        String lowerCase2 = debInitSubReason.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
        if (deviceBindingConfig == null || (string = deviceBindingConfig.toString()) == null) {
            string = "deviceBindingConfig is null";
        }
        RFQ3AA8.aXYSYCVY(rfq3aa8, string, "debInitReason [" + lowerCase + "] | debInitSubReason [" + lowerCase2 + "] | mobile " + (mobileNumber.length() > 0 ? CellularNetworkHelper.OUTCOME_AVAILABLE : "not available"), null, "DeviceBindingHandler | startDeviceBinding", 4, null);
        if (callback == null) {
            RFQ3AA8.aXYSYCVY(rfq3aa8, (deviceBindingConfig == null || (string2 = deviceBindingConfig.toString()) == null) ? "deviceBindingConfig is null" : string2, "DeviceBindingCallback is null", null, "DeviceBindingHandler | startDeviceBinding", 4, null);
        } else {
            if (mobileNumber.length() == 0) {
                callback.onFailure(false, "", DeviceBindingError.NO_MOBILE_NUMBER);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("login_mobile", mobileNumber);
            initiateDeviceBinding(activity, bundle, callback);
        }
    }

    public final boolean isDebExist() {
        return OAuthPreferenceHelper.INSTANCE.isDebExist() && W7Cnq5.eszJ2B0a.eszJ2B0a(OauthModule.getOathDataProvider().getApplicationContext(), false) && !OAuthUtils.eszJ2B0a.aXYSYCVY().isEmpty();
    }
}
