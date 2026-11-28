package com.paytmbank.payments.activity;

import G8.FOuNY;
import G8.Gyx10a;
import G8.MkXy0K3;
import G8.O0DWnU;
import G8.PI2oT3rO;
import G8.QLaNltKD;
import G8.UjGBKKw;
import G8.XR9Xco;
import G8.YcaGN;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ZKBAd;
import androidx.viewpager2.widget.ViewPager2;
import com.paytmbank.payments.activity.AJRWalletSetPasscode;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.utils.PBUtils;
import fc6oya3h.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\u0003J\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0003R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010\"\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\u0010R\u0016\u0010%\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010$R\u0016\u0010(\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/paytmbank/payments/activity/AJRWalletSetPasscode;", "Lcom/paytmbank/payments/activity/AJRSetPasscode;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "njNibPNp", "()I", "ytgMq", "", "passcode", "sMxPLer", "(Ljava/lang/String;)V", "ldrPnFf5", "", "c7YX1WU9", "(Ljava/lang/String;)Z", "sRtu3PUY", "onDestroy", "u", "jac3rpKK", "()Z", "unpHX", "xnFvJEz", "Ljava/lang/String;", "confirmPasscode", "cOkM2", "getFeatureType", "()Ljava/lang/String;", "setFeatureType", "featureType", "Landroid/widget/Button;", "Landroid/widget/Button;", "btnSetPasscode", "Landroid/widget/CheckBox;", "Landroid/widget/CheckBox;", "cbConsent", "Landroid/widget/TextView;", "lw3QOa", "Landroid/widget/TextView;", "bottomInfoTv", "Landroid/widget/LinearLayout;", "qLTwSRg", "Landroid/widget/LinearLayout;", "consentLyt", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AJRWalletSetPasscode extends AJRSetPasscode {

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public String featureType = "";

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public TextView bottomInfoTv;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public LinearLayout consentLyt;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public Button btnSetPasscode;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public String confirmPasscode;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public CheckBox cbConsent;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ZKBAd {
        public MY3jR() {
            super(true);
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackPressed() {
            AJRWalletSetPasscode.this.setResult(0, AJRWalletSetPasscode.this.getIntent());
            AJRWalletSetPasscode.this.finish();
        }
    }

    public static final void nhkrxQ(AJRWalletSetPasscode aJRWalletSetPasscode, CompoundButton compoundButton, boolean z10) {
        Intrinsics.checkNotNullParameter(compoundButton, "compoundButton");
        MkXy0K3.MY3jR mY3jR = MkXy0K3.eszJ2B0a;
        String str = aJRWalletSetPasscode.featureType;
        Intrinsics.checkNotNull(str);
        mY3jR.aXYSYCVY(aJRWalletSetPasscode, str, "pc_click_consent");
    }

    public static final void qLTwSRg(AJRWalletSetPasscode aJRWalletSetPasscode, View view) {
        if (aJRWalletSetPasscode.c7YX1WU9(aJRWalletSetPasscode.confirmPasscode)) {
            CheckBox checkBox = aJRWalletSetPasscode.cbConsent;
            if (checkBox != null && checkBox.getVisibility() == 0) {
                CheckBox checkBox2 = aJRWalletSetPasscode.cbConsent;
                if (checkBox2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cbConsent");
                    checkBox2 = null;
                }
                if (checkBox2.isChecked()) {
                    MkXy0K3.MY3jR mY3jR = MkXy0K3.eszJ2B0a;
                    String str = aJRWalletSetPasscode.featureType;
                    Intrinsics.checkNotNull(str);
                    mY3jR.aXYSYCVY(aJRWalletSetPasscode, str, "pc_click_set_passcode");
                }
            }
            aJRWalletSetPasscode.c1pvtY(aJRWalletSetPasscode.getEnteredPasscode(), aJRWalletSetPasscode.confirmPasscode);
        }
    }

    public final boolean c7YX1WU9(String passcode) {
        if (TextUtils.isEmpty(getEnteredPasscode()) || TextUtils.isEmpty(passcode)) {
            return false;
        }
        if (StringsKt.equals$default(getEnteredPasscode(), passcode, false, 2, null)) {
            PI2oT3rO mConfirmPasscodeFragment = getMConfirmPasscodeFragment();
            if (mConfirmPasscodeFragment != null) {
                mConfirmPasscodeFragment.a(false);
            }
            return true;
        }
        TextView mTvErrorMsg = getMTvErrorMsg();
        if (mTvErrorMsg != null) {
            mTvErrorMsg.setVisibility(0);
        }
        PI2oT3rO mConfirmPasscodeFragment2 = getMConfirmPasscodeFragment();
        if (mConfirmPasscodeFragment2 != null) {
            mConfirmPasscodeFragment2.a(true);
        }
        return false;
    }

    public final boolean jac3rpKK() {
        if (TextUtils.isEmpty(this.featureType)) {
            return false;
        }
        if (StringsKt.equals(this.featureType, "DEVICE_BINDING_PASSBOOK", true)) {
            return FOuNY.yxejkub();
        }
        if (StringsKt.equals(this.featureType, "DEVICE_BINDING_WALLET", true)) {
            return FOuNY.mTWLV();
        }
        return false;
    }

    @Override // com.paytmbank.payments.activity.AJRSetPasscode
    public void ldrPnFf5(String passcode) {
        Intrinsics.checkNotNullParameter(passcode, "passcode");
        this.confirmPasscode = passcode;
        if (c7YX1WU9(passcode)) {
            MkXy0K3.MY3jR mY3jR = MkXy0K3.eszJ2B0a;
            String str = this.featureType;
            Intrinsics.checkNotNull(str);
            mY3jR.aXYSYCVY(this, str, "pc_confirm_passcode");
        }
    }

    @Override // com.paytmbank.payments.activity.AJRSetPasscode
    public int njNibPNp() {
        return QLaNltKD.activity_set_passcode_v2;
    }

    @Override // com.paytmbank.payments.activity.AJRSetPasscode, com.paytmbank.paymentsBank.Z, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Gyx10a.eszJ2B0a.aXYSYCVY(this, RFQ3AA8.eLbhX59K(this, UjGBKKw.app_theme_color), true);
        unpHX();
        if (getIntent() != null && getIntent().hasExtra(PaymentBankConstants.EXTRA_FEATURE_SPECIFIC_VIEWS)) {
            this.featureType = getIntent().getStringExtra(PaymentBankConstants.EXTRA_FEATURE_SPECIFIC_VIEWS);
        }
        PBUtils pBUtils = PBUtils.INSTANCE;
        String simpleName = Reflection.getOrCreateKotlinClass(AJRWalletSetPasscode.class).getSimpleName();
        Intrinsics.checkNotNull(simpleName);
        pBUtils.setEvents("screen_opened", simpleName);
        u();
        Button button = this.btnSetPasscode;
        CheckBox checkBox = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSetPasscode");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: F8.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AJRWalletSetPasscode.qLTwSRg(this.njNibPNp, view);
            }
        });
        CheckBox checkBox2 = this.cbConsent;
        if (checkBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbConsent");
        } else {
            checkBox = checkBox2;
        }
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: F8.RFQ3AA8
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                AJRWalletSetPasscode.nhkrxQ(this.njNibPNp, compoundButton, z10);
            }
        });
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.paytmbank.payments.activity.AJRSetPasscode
    public void sMxPLer(String passcode) {
        MkXy0K3.MY3jR mY3jR = MkXy0K3.eszJ2B0a;
        String str = this.featureType;
        Intrinsics.checkNotNull(str);
        mY3jR.aXYSYCVY(this, str, "pc_set_passcode");
        eTQUrp(passcode);
        TextView mTitleTv = getMTitleTv();
        if (mTitleTv != null) {
            mTitleTv.setText(YcaGN.confirm_your_paytm_passcode);
        }
        PI2oT3rO mEnterPasscodeFragment = getMEnterPasscodeFragment();
        if (mEnterPasscodeFragment != null) {
            mEnterPasscodeFragment.b();
        }
        TextView textView = this.bottomInfoTv;
        LinearLayout linearLayout = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomInfoTv");
            textView = null;
        }
        XR9Xco.eszJ2B0a(textView);
        Button button = this.btnSetPasscode;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSetPasscode");
            button = null;
        }
        XR9Xco.aXYSYCVY(button);
        if (jac3rpKK()) {
            LinearLayout linearLayout2 = this.consentLyt;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentLyt");
            } else {
                linearLayout = linearLayout2;
            }
            XR9Xco.aXYSYCVY(linearLayout);
        } else {
            LinearLayout linearLayout3 = this.consentLyt;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentLyt");
            } else {
                linearLayout = linearLayout3;
            }
            XR9Xco.eszJ2B0a(linearLayout);
        }
        ViewPager2 mPasscodePager = getMPasscodePager();
        if (mPasscodePager != null) {
            mPasscodePager.setCurrentItem(1);
        }
    }

    @Override // com.paytmbank.payments.activity.AJRSetPasscode
    public void sRtu3PUY() {
        Intent intent = getIntent();
        CheckBox checkBox = this.cbConsent;
        if (checkBox != null && checkBox.getVisibility() == 0) {
            CheckBox checkBox2 = this.cbConsent;
            if (checkBox2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cbConsent");
                checkBox2 = null;
            }
            if (checkBox2.isChecked()) {
                intent.putExtra(PaymentBankConstants.SET_NOMINEE, true);
            }
        }
        setResult(-1, intent);
        finish();
    }

    public final void u() {
        this.btnSetPasscode = (Button) findViewById(O0DWnU.btn_set_passcode);
        this.cbConsent = (CheckBox) findViewById(O0DWnU.cb_consent);
        this.bottomInfoTv = (TextView) findViewById(O0DWnU.bottominfo_tv);
        this.consentLyt = (LinearLayout) findViewById(O0DWnU.consent_lyt);
    }

    public final void unpHX() {
        getOnBackPressedDispatcher().rjljd6i(this, new MY3jR());
    }

    @Override // com.paytmbank.payments.activity.AJRSetPasscode
    public void ytgMq() {
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(RFQ3AA8.eLbhX59K(this, UjGBKKw.white));
        }
    }
}
