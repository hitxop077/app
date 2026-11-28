package com.paytmbank.paymentsBank.biometricAuthWall;

import Ac.RFQ3AA8;
import G8.Gyx10a;
import G8.H8UuVVi;
import G8.O0DWnU;
import G8.QLaNltKD;
import G8.UjGBKKw;
import G8.YcaGN;
import Tm.Ulw.WLAGPlVMjw;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.biometric.LNd998w;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.Z;
import com.paytmbank.paymentsBank.biometricAuthWall.BiometricSettingsActivity;
import com.paytmbank.paymentsBank.passcode.BankPasscodeActivity;
import com.paytmbank.paymentsBank.utils.PBUtils;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;
import p497q7.AXWzg4r;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 92\u00020\u00012\u00020\u0002:\u0001:B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J)\u0010\u0011\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u0017J\u0017\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001e\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001b\u0010!J\u000f\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0005H\u0002¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010\u0004J\u0017\u0010\u001d\u001a\u00020\u00052\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b\u001d\u0010(J\u0017\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020&H\u0002¢\u0006\u0004\b\u001e\u0010(R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107¨\u0006;"}, d2 = {"Lcom/paytmbank/paymentsBank/biometricAuthWall/BiometricSettingsActivity;", "Lcom/paytmbank/paymentsBank/Z;", "Lcom/paytmbank/paymentsBank/biometricAuthWall/AAnYcst$MY3jR;", "<init>", "()V", "", "i", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "f", "", PaymentBankConstants.BIOMETRIC_XCODE, "b", "(Ljava/lang/String;)V", "errorCode", "errString", "flowType", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(ILjava/lang/String;Ljava/lang/String;)V", "d", "e", "ivString", "encyptedData", "(Ljava/lang/String;Ljava/lang/String;)V", "n", SFMiYa.CHANNELS_MERCHANT_TYPE, "k", "o", "", "isEnabled", "(Z)V", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "njNibPNp", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "checkChangeListener", "Landroid/widget/Switch;", "vo5p9AUA", "Landroid/widget/Switch;", "switchTouchId", "Landroidx/appcompat/widget/AppCompatImageView;", "gmzPK", "Landroidx/appcompat/widget/AppCompatImageView;", "ivBack", "Landroid/widget/TextView;", "zYD7SXW6", "Landroid/widget/TextView;", "tvNotifyUser", "xINpNt2d", "MY3jR", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BiometricSettingsActivity extends Z implements AAnYcst.MY3jR {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public AppCompatImageView ivBack;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public CompoundButton.OnCheckedChangeListener checkChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: I8.LNd998w
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            BiometricSettingsActivity.njNibPNp(this.njNibPNp, compoundButton, z10);
        }
    };

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Switch switchTouchId;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView tvNotifyUser;
    public static int fdmP9GD = 1234;

    private final void i() {
        this.switchTouchId = (Switch) findViewById(O0DWnU.switchTouchId);
        this.ivBack = (AppCompatImageView) findViewById(O0DWnU.ivBack);
        this.tvNotifyUser = (TextView) findViewById(O0DWnU.tv_notify_user);
    }

    public static final void j() {
        AXWzg4r.dUI84();
    }

    public static final void l() {
        AXWzg4r.dUI84();
    }

    public static final void ldrPnFf5(BiometricSettingsActivity biometricSettingsActivity, View view) {
        biometricSettingsActivity.onBackPressed();
    }

    public static final void nimiGA(BiometricSettingsActivity biometricSettingsActivity) {
        TextView textView = biometricSettingsActivity.tvNotifyUser;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNotifyUser");
            textView = null;
        }
        textView.setVisibility(8);
    }

    public static final void njNibPNp(BiometricSettingsActivity biometricSettingsActivity, CompoundButton compoundButton, boolean z10) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        if (z10) {
            biometricSettingsActivity.k();
        } else {
            biometricSettingsActivity.o();
        }
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void a(int errorCode, String errString, String flowType) {
        Intrinsics.checkNotNullParameter(errString, "errString");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        H8UuVVi.eszJ2B0a(this, "biometric_settings_setup", "biometric_validate_failure", errorCode + ": " + errString, "", WLAGPlVMjw.WduzWSFKhJh, RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
        if (errorCode == 7 || errorCode == 9) {
            AXWzg4r.rtsRj(this, getString(YcaGN.pb_auth_error), errString, new AXWzg4r.U080F() { // from class: I8.RFQ3AA8
                @Override // q7.AXWzg4r.U080F
                public final void onDialogDismissed() {
                    BiometricSettingsActivity.j();
                }
            });
            return;
        }
        Switch r10 = this.switchTouchId;
        if (r10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(lLImZ.pRGVzy);
            r10 = null;
        }
        r10.setChecked(false);
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void b(String xCode) {
        Intrinsics.checkNotNullParameter(xCode, "xCode");
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void d(String flowType) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        H8UuVVi.eszJ2B0a(this, "biometric_settings_setup", "biometric_validate_failure", "-1: onAuthenticationFailed", "", "/bank/biometric_settings_setup/validate_biometric", RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void e(String flowType) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
    }

    public final void k() {
        H8UuVVi.eszJ2B0a(this, "biometric_settings_setup", SFConstants.TOGGLE_ON, "", "", "/bank/biometric_settings_setup", RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
        if (PBUtils.haveBiometricAuthenticationCompatibility()) {
            BankPasscodeActivity.Companion companion = BankPasscodeActivity.INSTANCE;
            String string = getString(YcaGN.pb_verify_passcode);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            companion.zDWsfFRp(this, string, PaymentBankConstants.FLOW_BIOMETRIC, fdmP9GD);
            return;
        }
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        if (LNd998w.oZ7qYn(applicationContext).eszJ2B0a() != 11) {
            AXWzg4r.rtsRj(this, getString(YcaGN.pb_paytm_bank_authentication), getString(YcaGN.cb_generic_error), new AXWzg4r.U080F() { // from class: I8.N1vNRFSd
                @Override // q7.AXWzg4r.U080F
                public final void onDialogDismissed() {
                    BiometricSettingsActivity.l();
                }
            });
        } else {
            e(false);
            MY3jR.INSTANCE.eszJ2B0a().show(getSupportFragmentManager(), MY3jR.class.getName());
        }
    }

    public final void m() {
        AppCompatImageView appCompatImageView = this.ivBack;
        Switch r10 = null;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
            appCompatImageView = null;
        }
        appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: I8.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BiometricSettingsActivity.ldrPnFf5(this.njNibPNp, view);
            }
        });
        Switch r11 = this.switchTouchId;
        if (r11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchTouchId");
        } else {
            r10 = r11;
        }
        r10.setOnCheckedChangeListener(this.checkChangeListener);
    }

    public final void n() {
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        String strCheckBioMetricSettings = BankSharedPrefs.checkBioMetricSettings(applicationContext, PaymentBankConstants.BIOMETRIC_SETTING_NOT_SETTUPED_YET);
        Switch r10 = this.switchTouchId;
        if (r10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchTouchId");
            r10 = null;
        }
        r10.setChecked(Intrinsics.areEqual(strCheckBioMetricSettings, PaymentBankConstants.BIOMETRIC_SETTING_TURNED_ON) && PBUtils.haveBiometricAuthenticationCompatibility());
    }

    public final void o() {
        H8UuVVi.eszJ2B0a(this, "biometric_settings_setup", SFConstants.TOGGLE_OFF, "", "", "/bank/biometric_settings_setup", RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        BankSharedPrefs.clearPreviousBiometricCaches(applicationContext, PaymentBankConstants.BIOMETRIC_SETTING_WILL_DO_IT_LATER);
        d(false);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == fdmP9GD && resultCode == -1) {
            String stringExtra = data != null ? data.getStringExtra(PaymentBankConstants.BIOMETRIC_XCODE) : null;
            if (stringExtra != null && stringExtra.length() != 0) {
                Intrinsics.checkNotNull(data);
                String stringExtra2 = data.getStringExtra(PaymentBankConstants.BIOMETRIC_XCODE);
                AAnYcst.C1276AAnYcst c1276AAnYcst = AAnYcst.rjljd6i;
                String string = getString(YcaGN.pb_finger_print_signup_header);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = getString(YcaGN.pb_finger_print_signup_desc);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = getString(YcaGN.pb_cancel);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                AAnYcst aAnYcst = new AAnYcst(this, c1276AAnYcst.eszJ2B0a(string, "", string2, string3));
                Intrinsics.checkNotNull(stringExtra2);
                aAnYcst.uYRSwDm(this, stringExtra2);
            }
        }
        e(false);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        String strCheckBioMetricSettings = BankSharedPrefs.checkBioMetricSettings(applicationContext, PaymentBankConstants.BIOMETRIC_SETTING_NOT_SETTUPED_YET);
        Intent intent = new Intent();
        intent.putExtra(PaymentBankConstants.BIOMETRIC_SETTING, Intrinsics.areEqual(strCheckBioMetricSettings, PaymentBankConstants.BIOMETRIC_SETTING_TURNED_ON));
        setResult(-1, intent);
        super.onBackPressed();
    }

    @Override // com.paytmbank.paymentsBank.Z, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(QLaNltKD.activity_biometric_settings);
        Gyx10a.eszJ2B0a.aXYSYCVY(this, fc6oya3h.RFQ3AA8.eLbhX59K(this, UjGBKKw.app_theme_color), true);
        i();
        n();
        m();
    }

    public final void d(boolean isEnabled) {
        TextView textView = this.tvNotifyUser;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNotifyUser");
            textView = null;
        }
        textView.setText(isEnabled ? getString(YcaGN.pb_fingerprint_login) : getString(YcaGN.pb_finger_print_disabled));
        TextView textView3 = this.tvNotifyUser;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNotifyUser");
            textView3 = null;
        }
        textView3.setVisibility(0);
        TextView textView4 = this.tvNotifyUser;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNotifyUser");
        } else {
            textView2 = textView4;
        }
        textView2.postDelayed(new Runnable() { // from class: I8.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                BiometricSettingsActivity.nimiGA(this.njNibPNp);
            }
        }, 2000L);
        H8UuVVi.eszJ2B0a(this, "biometric_settings_setup", isEnabled ? "biometric_login_enable_success" : "biometric_login_disable_success", "", "", "/bank/biometric_settings_setup", RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
    }

    public final void e(boolean b10) {
        Switch r10 = this.switchTouchId;
        Switch r11 = null;
        if (r10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchTouchId");
            r10 = null;
        }
        r10.setOnCheckedChangeListener(null);
        Switch r12 = this.switchTouchId;
        if (r12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchTouchId");
            r12 = null;
        }
        r12.setChecked(b10);
        Switch r13 = this.switchTouchId;
        if (r13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchTouchId");
        } else {
            r11 = r13;
        }
        r11.setOnCheckedChangeListener(this.checkChangeListener);
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void a(String ivString, String encyptedData) {
        Intrinsics.checkNotNullParameter(ivString, "ivString");
        Intrinsics.checkNotNullParameter(encyptedData, "encyptedData");
        H8UuVVi.eszJ2B0a(this, "biometric_settings_setup", "biometric_validate_success", "", "", "/bank/biometric_settings_setup/validate_biometric", RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        BankSharedPrefs.saveEncryptedData(applicationContext, ivString, encyptedData, PaymentBankConstants.BIOMETRIC_SETTING_TURNED_ON);
        e(true);
        d(true);
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void f() {
    }
}
