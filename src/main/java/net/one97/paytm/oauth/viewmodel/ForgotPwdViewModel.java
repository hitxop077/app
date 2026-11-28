package net.one97.paytm.oauth.viewmodel;

import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p261ig.JmXmcSi;
import p475pg.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000bJ3\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R#\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0016R#\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001bR\"\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u0016R#\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00078\u0006¢\u0006\f\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001b¨\u0006'"}, d2 = {"Lnet/one97/paytm/oauth/viewmodel/ForgotPwdViewModel;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "", "mobile", "verificationType", "Landroidx/lifecycle/ZKBAd;", "Lig/JmXmcSi;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "mdZSo", "(Ljava/lang/String;Ljava/lang/String;)Landroidx/lifecycle/ZKBAd;", "otp", "stateToken", "n40GqHTQ", "password", "", "isLogOutAllDevices", "pRC4y", "(Ljava/lang/String;Ljava/lang/String;Z)Landroidx/lifecycle/ZKBAd;", "Landroidx/lifecycle/AfGFIA;", "njNibPNp", "Landroidx/lifecycle/AfGFIA;", "_forgotPasswordLiveData", "vo5p9AUA", "Landroidx/lifecycle/ZKBAd;", "ueK9oLv", "()Landroidx/lifecycle/ZKBAd;", "forgotPasswordLiveData", "gmzPK", "_validateOtpV4LiveData", "zYD7SXW6", "i8UtiT", "validateOtpV4LiveData", "xINpNt2d", "_setNewPasswordLiveData", "fdmP9GD", "vY04b", "setNewPasswordLiveData", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ForgotPwdViewModel extends Q5YIo {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final ZKBAd setNewPasswordLiveData;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public AfGFIA _validateOtpV4LiveData;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public AfGFIA _forgotPasswordLiveData;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final ZKBAd forgotPasswordLiveData;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public AfGFIA _setNewPasswordLiveData;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final ZKBAd validateOtpV4LiveData;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PaytmCommonApiListener {
        public AAnYcst() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            ForgotPwdViewModel.this._setNewPasswordLiveData.setValue(JmXmcSi.eszJ2B0a(new U080F(i10, iJRPaytmDataModel, networkCustomError), networkCustomError));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            ForgotPwdViewModel.this._setNewPasswordLiveData.setValue(JmXmcSi.ivfTYNl(model));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PaytmCommonApiListener {
        public MY3jR() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            ForgotPwdViewModel.this._forgotPasswordLiveData.setValue(JmXmcSi.eszJ2B0a(new U080F(i10, iJRPaytmDataModel, networkCustomError), networkCustomError));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            ForgotPwdViewModel.this._forgotPasswordLiveData.setValue(JmXmcSi.ivfTYNl(model));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements PaytmCommonApiListener {
        public RFQ3AA8() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            ForgotPwdViewModel.this._validateOtpV4LiveData.setValue(JmXmcSi.eszJ2B0a(new U080F(i10, iJRPaytmDataModel, networkCustomError), networkCustomError));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            ForgotPwdViewModel.this._validateOtpV4LiveData.setValue(JmXmcSi.ivfTYNl(model));
        }
    }

    public ForgotPwdViewModel() {
        AfGFIA afGFIA = new AfGFIA();
        this._forgotPasswordLiveData = afGFIA;
        this.forgotPasswordLiveData = afGFIA;
        AfGFIA afGFIA2 = new AfGFIA();
        this._validateOtpV4LiveData = afGFIA2;
        this.validateOtpV4LiveData = afGFIA2;
        AfGFIA afGFIA3 = new AfGFIA();
        this._setNewPasswordLiveData = afGFIA3;
        this.setNewPasswordLiveData = afGFIA3;
    }

    /* JADX INFO: renamed from: i8UtiT, reason: from getter */
    public final ZKBAd getValidateOtpV4LiveData() {
        return this.validateOtpV4LiveData;
    }

    public final ZKBAd mdZSo(String mobile, String verificationType) {
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Intrinsics.checkNotNullParameter(verificationType, "verificationType");
        p323kg.RFQ3AA8.ivfTYNl(new MY3jR(), mobile, verificationType);
        return this.forgotPasswordLiveData;
    }

    public final ZKBAd n40GqHTQ(String otp, String stateToken) {
        Intrinsics.checkNotNullParameter(otp, "otp");
        p323kg.RFQ3AA8.gA0EO(new RFQ3AA8(), otp, stateToken, null);
        return this.validateOtpV4LiveData;
    }

    public final ZKBAd pRC4y(String stateToken, String password, boolean isLogOutAllDevices) {
        Intrinsics.checkNotNullParameter(password, "password");
        p323kg.RFQ3AA8.wtGiK9b(new AAnYcst(), stateToken, password, Boolean.valueOf(isLogOutAllDevices));
        return this.setNewPasswordLiveData;
    }

    /* JADX INFO: renamed from: ueK9oLv, reason: from getter */
    public final ZKBAd getForgotPasswordLiveData() {
        return this.forgotPasswordLiveData;
    }

    /* JADX INFO: renamed from: vY04b, reason: from getter */
    public final ZKBAd getSetNewPasswordLiveData() {
        return this.setNewPasswordLiveData;
    }
}
