package net.one97.paytm.nativesdk.walletOtp.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import com.android.volley.VolleyError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.walletOtp.model.WalletOtpResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0013\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017¨\u0006\""}, d2 = {"Lnet/one97/paytm/nativesdk/walletOtp/viewmodel/WalletOtpBsheetVM;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository;", "repository", "<init>", "(Landroid/app/Application;Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository;)V", "", "sendWalletOtp", "()V", "", "otp", "validateWalletOtp", "(Ljava/lang/String;)V", "Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository;", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/nativesdk/walletOtp/model/WalletOtpResponse;", "mWalletOtpResponse", "Landroidx/lifecycle/AfGFIA;", "getMWalletOtpResponse", "()Landroidx/lifecycle/AfGFIA;", "setMWalletOtpResponse", "(Landroidx/lifecycle/AfGFIA;)V", "", "hasWalletOtpSent", "Z", "getHasWalletOtpSent", "()Z", "setHasWalletOtpSent", "(Z)V", "mWalletValidateOtpResponse", "getMWalletValidateOtpResponse", "setMWalletValidateOtpResponse", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WalletOtpBsheetVM extends AndroidViewModel {
    public static final int $stable = 8;
    private boolean hasWalletOtpSent;
    private AfGFIA mWalletOtpResponse;
    private AfGFIA mWalletValidateOtpResponse;
    private final NativeSDKRepository repository;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WalletOtpBsheetVM(Application application, NativeSDKRepository repository) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
        this.mWalletOtpResponse = new AfGFIA();
        this.mWalletValidateOtpResponse = new AfGFIA();
    }

    public final boolean getHasWalletOtpSent() {
        return this.hasWalletOtpSent;
    }

    public final AfGFIA getMWalletOtpResponse() {
        return this.mWalletOtpResponse;
    }

    public final AfGFIA getMWalletValidateOtpResponse() {
        return this.mWalletValidateOtpResponse;
    }

    public final void sendWalletOtp() {
        this.repository.sendWalletOtpRequest(new NativeSDKRepository.Callback<WalletOtpResponse>() { // from class: net.one97.paytm.nativesdk.walletOtp.viewmodel.WalletOtpBsheetVM.sendWalletOtp.1
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, WalletOtpResponse errorInfo) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_SUBS_SEND_OTP_ERROR, "", ""));
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(WalletOtpResponse response) {
                if (response == null || response.getBody() == null || response.getBody().getResultInfo() == null || TextUtils.isEmpty(response.getBody().getResultInfo().getResultCode())) {
                    return;
                }
                WalletOtpBsheetVM.this.getMWalletOtpResponse().postValue(response);
            }
        });
    }

    public final void setHasWalletOtpSent(boolean z10) {
        this.hasWalletOtpSent = z10;
    }

    public final void setMWalletOtpResponse(AfGFIA afGFIA) {
        Intrinsics.checkNotNullParameter(afGFIA, "<set-?>");
        this.mWalletOtpResponse = afGFIA;
    }

    public final void setMWalletValidateOtpResponse(AfGFIA afGFIA) {
        Intrinsics.checkNotNullParameter(afGFIA, "<set-?>");
        this.mWalletValidateOtpResponse = afGFIA;
    }

    public final void validateWalletOtp(String otp) {
        this.repository.validateWalletOtpRequest(otp, new NativeSDKRepository.Callback<WalletOtpResponse>() { // from class: net.one97.paytm.nativesdk.walletOtp.viewmodel.WalletOtpBsheetVM.validateWalletOtp.1
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(WalletOtpResponse response) {
                if (response == null || response.getBody() == null || response.getBody().getResultInfo() == null || response.getBody().getResultInfo().getResultCode() == null) {
                    return;
                }
                WalletOtpBsheetVM.this.getMWalletValidateOtpResponse().postValue(response);
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, WalletOtpResponse errorInfo) {
            }
        });
    }
}
