package com.paytmbank.oauth.activity;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.activity.ZKBAd;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.textfield.TextInputEditText;
import com.paytmbank.oauth.activity.EnterMobileActivity;
import com.paytmbank.oauth.deb.DeviceBindingClientConfig;
import com.paytmbank.oauth.deb.DeviceBindingHandler;
import com.paytmbank.oauth.interfaces.DeviceBindingCallback;
import com.paytmbank.oauth.models.DeviceBindingError;
import com.paytmbank.oauth.utils.DeviceBindingUtils;
import com.paytmbank.oauth.utils.OAuthUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.Lx1jI;
import p498q8.JQAVH;
import p619u8.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\n\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/paytmbank/oauth/activity/EnterMobileActivity;", "Lcom/paytmbank/oauth/activity/PPBLOauthBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "njNibPNp", "vo5p9AUA", "i2VlO", "handleBackPress", "", "mobile", "fdmP9GD", "(Ljava/lang/String;)V", "Lu8/MY3jR;", "Lu8/MY3jR;", "binding", "gmzPK", "Ljava/lang/String;", "enteredMobileNo", "zYD7SXW6", "MY3jR", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnterMobileActivity extends PPBLOauthBaseActivity {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String enteredMobileNo = "";

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public MY3jR binding;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ZKBAd {
        public LNd998w() {
            super(true);
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackPressed() {
            EnterMobileActivity.this.handleBackPress();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements DeviceBindingCallback {
        public RFQ3AA8() {
        }

        @Override // com.paytmbank.oauth.interfaces.DeviceBindingCallback
        public void onFailure(boolean z10, String previousScreen, DeviceBindingError errorType) {
            Intrinsics.checkNotNullParameter(previousScreen, "previousScreen");
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "errorType " + errorType.name(), "isUserCancelled [" + z10 + "] | onScreen [" + previousScreen + "]", null, "DeviceBindingCallback | onFailure", 4, null);
            DeviceBindingUtils.INSTANCE.setDebExist(false);
        }

        @Override // com.paytmbank.oauth.interfaces.DeviceBindingCallback
        public void onSuccess(Bundle metaInfo) {
            Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
            String string = metaInfo.getString("key_extra_deb_success_msg");
            C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "msg [" + ((string == null || string.length() == 0) ? "not available" : string) + "]", null, null, "DeviceBindingCallback | onSuccess", 6, null);
            if (string != null && string.length() != 0) {
                Lx1jI.jeZdGEk(EnterMobileActivity.this, string);
            }
            DeviceBindingUtils.INSTANCE.setDebExist(true);
            EnterMobileActivity.this.setResult(-1);
            EnterMobileActivity.this.finish();
        }
    }

    public static final void gmzPK(EnterMobileActivity enterMobileActivity, MY3jR mY3jR, View view) throws Exception {
        String strValueOf = String.valueOf(mY3jR.zYD7SXW6.getText());
        enterMobileActivity.enteredMobileNo = strValueOf;
        boolean zOZ7qYn = OAuthUtils.eszJ2B0a.oZ7qYn(strValueOf);
        C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "regexValidation [" + zOZ7qYn + "]", null, null, "EnterMobileActivity | onProceed", 6, null);
        if (zOZ7qYn) {
            mY3jR.zYD7SXW6.clearFocus();
            enterMobileActivity.fdmP9GD(enterMobileActivity.enteredMobileNo);
        } else {
            mY3jR.zYD7SXW6.setError(null);
            mY3jR.xINpNt2d.setError(enterMobileActivity.getString(JQAVH.invalid_mobile_number));
        }
    }

    public static final void xINpNt2d(EnterMobileActivity enterMobileActivity, View view) {
        enterMobileActivity.handleBackPress();
    }

    public final void fdmP9GD(String mobile) throws Exception {
        DeviceBindingClientConfig deviceBindingClientConfigBuild = new DeviceBindingClientConfig.DeviceBindingClientConfigBuilder(SDKConstants.DEVICE_BINDING_UI_LOGGER_EVENT, "BankOauth", "/enter_mobile", false, false, false, false, false, null, null, "", "", 1016, null).build();
        C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, deviceBindingClientConfigBuild.toString(), mobile.length() == 0 ? "mobile not available" : "mobile available", null, "EnterMobileActivity | initiateDeb", 4, null);
        DeviceBindingHandler.INSTANCE.checkAndInitiateDeviceBinding(this, mobile, deviceBindingClientConfigBuild, new RFQ3AA8());
    }

    public final void handleBackPress() {
        C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "User press back on EnterMobileActivity", "errorType [USER_BACK_PRESSED] | deb_user_canceled [true]", null, "EnterMobileActivity | handleBackPress", 4, null);
        getIntent().putExtra("deb_user_canceled", true);
        getIntent().putExtra("deb_error_type", "USER_BACK_PRESSED");
        setResult(0, getIntent());
        finish();
    }

    public final void i2VlO() {
        getOnBackPressedDispatcher().oZ7qYn(new LNd998w());
    }

    public final void njNibPNp() throws Exception {
        String string;
        Bundle extras = getIntent().getExtras();
        String str = "";
        if (extras == null || (string = extras.getString("mobile")) == null) {
            string = "";
        }
        this.enteredMobileNo = string;
        Bundle extras2 = getIntent().getExtras();
        boolean z10 = extras2 != null ? extras2.getBoolean("autoDebInit") : false;
        C8.RFQ3AA8 rfq3aa8 = C8.RFQ3AA8.eszJ2B0a;
        String str2 = "autoInitDeb [" + z10 + "]";
        if (z10) {
            str = this.enteredMobileNo.length() == 0 ? "mobile not available" : "mobile available";
        }
        C8.RFQ3AA8.aXYSYCVY(rfq3aa8, str2, str, null, "EnterMobileActivity | checkBundleParams", 4, null);
        if (this.enteredMobileNo.length() > 0) {
            MY3jR mY3jR = this.binding;
            MY3jR mY3jR2 = null;
            if (mY3jR == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                mY3jR = null;
            }
            mY3jR.zYD7SXW6.setText(this.enteredMobileNo);
            if (z10) {
                MY3jR mY3jR3 = this.binding;
                if (mY3jR3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    mY3jR2 = mY3jR3;
                }
                mY3jR2.zYD7SXW6.setEnabled(false);
                fdmP9GD(this.enteredMobileNo);
            }
        }
    }

    @Override // com.paytmbank.oauth.activity.PPBLOauthBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Exception {
        super.onCreate(savedInstanceState);
        MY3jR mY3jRELbhX59K = MY3jR.eLbhX59K(getLayoutInflater());
        this.binding = mY3jRELbhX59K;
        if (mY3jRELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            mY3jRELbhX59K = null;
        }
        setContentView(mY3jRELbhX59K.getRoot());
        C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "Open Enter mobile screen in DeB", null, null, "EnterMobileActivity | onCreate", 6, null);
        vo5p9AUA();
        njNibPNp();
    }

    public final void vo5p9AUA() {
        final MY3jR mY3jR = this.binding;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            mY3jR = null;
        }
        i2VlO();
        AppCompatTextView btProceed = mY3jR.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(btProceed, "btProceed");
        C8.AAnYcst.eszJ2B0a(btProceed);
        mY3jR.zYD7SXW6.setError(null);
        TextInputEditText etMobile = mY3jR.zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(etMobile, "etMobile");
        etMobile.addTextChangedListener(new AAnYcst(mY3jR));
        mY3jR.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: r8.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Exception {
                EnterMobileActivity.gmzPK(this.njNibPNp, mY3jR, view);
            }
        });
        mY3jR.fdmP9GD.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: r8.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnterMobileActivity.xINpNt2d(this.njNibPNp, view);
            }
        });
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements TextWatcher {
        public final /* synthetic */ MY3jR njNibPNp;

        public AAnYcst(MY3jR mY3jR) {
            this.njNibPNp = mY3jR;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            this.njNibPNp.xINpNt2d.setErrorEnabled(false);
            if ((charSequence != null ? charSequence.length() : 0) == 10) {
                AppCompatTextView btProceed = this.njNibPNp.vo5p9AUA;
                Intrinsics.checkNotNullExpressionValue(btProceed, "btProceed");
                C8.AAnYcst.eLbhX59K(btProceed);
            } else {
                AppCompatTextView btProceed2 = this.njNibPNp.vo5p9AUA;
                Intrinsics.checkNotNullExpressionValue(btProceed2, "btProceed");
                C8.AAnYcst.eszJ2B0a(btProceed2);
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
