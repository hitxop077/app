package com.paytmbank.paymentsBank.activity;

import android.content.Intent;
import android.os.Bundle;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.payments.activity.AJRWalletSetPasscode;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class PBWalletPassBookBridgeActivity extends PBEnteringFlowPasscodeActivity {
    public boolean zYD7SXW6 = false;
    public boolean xINpNt2d = false;

    public final void gmzPK(String str, int i10) {
        Intent intentXINpNt2d = xINpNt2d();
        intentXINpNt2d.putExtra(PaymentBankConstants.PASSCODE_CONSENT_KEY, str);
        setResult(i10, intentXINpNt2d);
        finish();
    }

    public final void i2VlO() {
        String strB;
        int i10;
        if (BankSharedPrefs.isUserPasscodeSet(this)) {
            s();
            i10 = -1;
            strB = this.zYD7SXW6 ? PaymentBankConstants.MY3jR.PASSCODE_SET_SUCCESS.b() : PaymentBankConstants.MY3jR.PASSCODE_ALREADY_EXIST.b();
        } else {
            strB = PaymentBankConstants.MY3jR.PASSCODE_SET_FAILURE.b();
            i10 = 0;
        }
        gmzPK(strB, i10);
    }

    @Override // com.paytmbank.paymentsBank.activity.PBEnteringFlowPasscodeActivity
    public void ldrPnFf5(int i10, int i11, Intent intent) {
        if (i10 == 102) {
            if (i11 != -1) {
                if (i11 == 0) {
                    i2VlO();
                }
            } else {
                this.zYD7SXW6 = true;
                if (intent.getBooleanExtra(PaymentBankConstants.SET_NOMINEE, false)) {
                    fdmP9GD();
                } else {
                    i2VlO();
                }
            }
        }
    }

    @Override // com.paytmbank.paymentsBank.activity.PBEnteringFlowPasscodeActivity
    public void o() {
        Intent intent = new Intent(this, (Class<?>) AJRWalletSetPasscode.class);
        intent.putExtras(getIntent());
        startActivityForResult(intent, 102);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        if (this.zYD7SXW6) {
            i2VlO();
        }
    }

    @Override // com.paytmbank.paymentsBank.activity.PBEnteringFlowPasscodeActivity, com.paytmbank.paymentsBank.Z, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent() == null || !getIntent().hasExtra(PaymentBankConstants.EXTRA_FEATURE_SPECIFIC_VIEWS)) {
            return;
        }
        getIntent().getStringExtra(PaymentBankConstants.EXTRA_FEATURE_SPECIFIC_VIEWS);
    }

    @Override // com.paytmbank.paymentsBank.activity.PBEnteringFlowPasscodeActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.zYD7SXW6 && BankSharedPrefs.isUserPasscodeSet(this)) {
            s();
        }
    }

    public void s() {
        try {
            if (PaymentsBankHelper.getImplListener() == null || this.xINpNt2d) {
                return;
            }
            this.xINpNt2d = true;
            PaymentsBankHelper.getImplListener().setPassCodeConsentSuccess();
        } catch (Exception unused) {
        }
    }

    public final Intent xINpNt2d() {
        return getIntent() != null ? getIntent() : new Intent();
    }

    public void fdmP9GD() {
    }
}
