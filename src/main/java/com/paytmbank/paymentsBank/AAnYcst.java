package com.paytmbank.paymentsBank;

import G8.FtRxP0tp;
import G8.FtzTzIH2;
import G8.GMtmhHQ;
import G8.H8UuVVi;
import G8.O5Z56VT6;
import G8.YcaGN;
import android.app.Application;
import android.app.ProgressDialog;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import com.paytmbank.bankCommon.data.bankscope.BankTokenManager;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.bankCommon.utils.PasscodeEncryption;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.passcode.BankPasscodeActivity;
import com.paytmbank.paymentsBank.utils.PBUtils;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst extends net.one97.paytm.phoenix.core.AAnYcst implements com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR {
    public ProgressDialog fdmP9GD;
    public Fi.RFQ3AA8 gmzPK;
    public H5Event njNibPNp;
    public String pz7TsV;
    public FragmentActivity vo5p9AUA;
    public boolean vskcqLTQ;
    public PasscodeEncryption xINpNt2d;
    public o0 zYD7SXW6;

    public AAnYcst() {
        super("verifyBiomatric");
        this.pz7TsV = FtRxP0tp.BANK_TRANSACTION.b();
    }

    public static final void bsO5Vo(com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst aAnYcst, AAnYcst aAnYcst2) {
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        String iv = BankSharedPrefs.getIv(applicationContext);
        Intrinsics.checkNotNull(iv);
        Context applicationContext2 = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext2);
        String encryptedXCode = BankSharedPrefs.getEncryptedXCode(applicationContext2);
        Intrinsics.checkNotNull(encryptedXCode);
        aAnYcst.dUI84(null, iv, encryptedXCode, aAnYcst2.vo5p9AUA);
    }

    private final void c1pvtY(String str, boolean z10) {
        H8UuVVi.eszJ2B0a(this.vo5p9AUA, "biometric_settings_setup", "passcode_input", "", "", "/bank/biometric_settings_setup/validate_passcode", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
        o0 o0Var = this.zYD7SXW6;
        if (o0Var != null) {
            Intrinsics.checkNotNull(str);
            o0Var.pRC4y(str);
        }
        o0 o0Var2 = this.zYD7SXW6;
        if (o0Var2 != null) {
            o0Var2.i8UtiT(z10);
        }
        FragmentActivity fragmentActivity = this.vo5p9AUA;
        mTWLV(fragmentActivity, fragmentActivity != null ? fragmentActivity.getString(YcaGN.please_wait_progress_msg) : null);
        String encryptedString = PasscodeEncryption.INSTANCE.getEncryptedString(str);
        o0 o0Var3 = this.zYD7SXW6;
        if (o0Var3 != null) {
            String name = BankPasscodeActivity.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            o0Var3.ueK9oLv(encryptedString, name, this.pz7TsV);
        }
    }

    public static final void jAM6dcNA(AAnYcst aAnYcst) throws JSONException {
        n84TFkA9(aAnYcst, null, false, false, null, null, 24, null);
    }

    public static final void jdF33N(AAnYcst aAnYcst) throws JSONException {
        n84TFkA9(aAnYcst, null, false, false, null, null, 24, null);
    }

    public static /* synthetic */ void n84TFkA9(AAnYcst aAnYcst, String str, boolean z10, boolean z11, String str2, Integer num, int i10, Object obj) throws JSONException {
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        if ((i10 & 16) != 0) {
            num = null;
        }
        aAnYcst.eImdmIyv(str, z10, z11, str2, num);
    }

    public static final void nyeBEo(AAnYcst aAnYcst) throws JSONException {
        n84TFkA9(aAnYcst, null, false, false, null, null, 24, null);
    }

    public static final void oyaOvpOs(AAnYcst aAnYcst, U080F u080f) throws JSONException {
        if (u080f != null) {
            aAnYcst.eTQUrp();
            if (u080f.eLbhX59K() == G8.U080F.SUCCESS) {
                Object objEszJ2B0a = u080f.eszJ2B0a();
                Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type com.paytmbank.bankCommon.data.bankscope.mode.tokengeneration.TokenData");
                String accessToken = ((O5Z56VT6) objEszJ2B0a).getAccessToken();
                o0 o0Var = aAnYcst.zYD7SXW6;
                if (o0Var != null && !o0Var.pYrsb() && accessToken != null) {
                    BankTokenManager.INSTANCE.setToken(accessToken);
                }
                H8UuVVi.eszJ2B0a(aAnYcst.vo5p9AUA, "biometric_settings_setup", "passcode_input_sucess", "", "", "/bank/biometric_settings_setup/validate_passcode", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
                FtzTzIH2.eszJ2B0a(aAnYcst.vo5p9AUA, "passcode_right", "passcode ppbl", "", "", CJRConstants.APP);
                if (TextUtils.isEmpty(accessToken)) {
                    n84TFkA9(aAnYcst, null, true, false, null, null, 24, null);
                    return;
                } else {
                    n84TFkA9(aAnYcst, accessToken, true, true, null, null, 24, null);
                    return;
                }
            }
            if (u080f.eLbhX59K() == G8.U080F.ERROR) {
                Throwable thAXYSYCVY = u080f.aXYSYCVY();
                Intrinsics.checkNotNull(thAXYSYCVY, "null cannot be cast to non-null type com.paytmbank.networkmodule.model.PBNetworkCustomError");
                PBNetworkCustomError pBNetworkCustomError = (PBNetworkCustomError) thAXYSYCVY;
                FtzTzIH2.eszJ2B0a(aAnYcst.vo5p9AUA, "passcode_wrong", "passcode ppbl", "source", "", CJRConstants.APP);
                H8UuVVi.eszJ2B0a(aAnYcst.vo5p9AUA, "biometric_settings_setup", "passcode_input_failure", pBNetworkCustomError.getAlertMessage(), "", "/bank/biometric_settings_setup/validate_passcode", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
                String alertMessage = pBNetworkCustomError.getAlertMessage();
                String alertMessage2 = null;
                if (alertMessage != null && alertMessage.length() != 0) {
                    if (pBNetworkCustomError.getStatusCode() == 1103) {
                        FragmentActivity fragmentActivity = aAnYcst.vo5p9AUA;
                        alertMessage2 = fragmentActivity != null ? fragmentActivity.getString(YcaGN.pb_passcode_changed) : null;
                        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
                        Intrinsics.checkNotNull(applicationContext);
                        BankSharedPrefs.clearPreviousBiometricCaches(applicationContext, PaymentBankConstants.BIOMETRIC_SETTING_NOT_SETTUPED_YET);
                    } else {
                        alertMessage2 = pBNetworkCustomError.getAlertMessage();
                    }
                }
                aAnYcst.eImdmIyv(null, true, false, alertMessage2, 1);
            }
        }
    }

    public static final void rtsRj(AAnYcst aAnYcst, FragmentActivity fragmentActivity) {
        aAnYcst.rJCQt16(fragmentActivity);
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void a(int i10, String errString, String flowType) throws JSONException {
        Intrinsics.checkNotNullParameter(errString, "errString");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        eImdmIyv(null, true, false, errString, Integer.valueOf(i10));
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void b(String xCode) {
        Intrinsics.checkNotNullParameter(xCode, "xCode");
        c1pvtY(xCode, true);
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void d(String flowType) throws JSONException {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        n84TFkA9(this, null, true, false, null, null, 24, null);
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void e(String flowType) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        BankSharedPrefs.clearPreviousBiometricCaches(applicationContext, PaymentBankConstants.BIOMETRIC_SETTING_WILL_DO_IT_LATER);
    }

    public final void eImdmIyv(String str, boolean z10, boolean z11, String str2, Integer num) throws JSONException {
        o0 o0Var = this.zYD7SXW6;
        if (o0Var != null) {
            o0Var.t6NhO2();
        }
        eTQUrp();
        H5Event h5Event = null;
        if (!z10) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", "true");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("isBiomatricActive", z10);
            jSONObject.put("data", jSONObject2);
            Fi.RFQ3AA8 rfq3aa8 = this.gmzPK;
            if (rfq3aa8 != null) {
                H5Event h5Event2 = this.njNibPNp;
                if (h5Event2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ev");
                } else {
                    h5Event = h5Event2;
                }
                rfq3aa8.zDWsfFRp(h5Event, jSONObject);
                return;
            }
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("success", "true");
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("isBiomatricActive", z10);
        if (!TextUtils.isEmpty(str)) {
            jSONObject4.put("bankAccessToken", str);
        }
        jSONObject4.put("isBiomatricValid", z11);
        if (!TextUtils.isEmpty(str2)) {
            jSONObject4.put(AddMoneyConstants.THIRD_PARTY_ERROR, str2);
        }
        if (num != null && num.intValue() != -1) {
            jSONObject4.put("errorCode", num.intValue());
        }
        jSONObject3.put("data", jSONObject4);
        Fi.RFQ3AA8 rfq3aa9 = this.gmzPK;
        if (rfq3aa9 != null) {
            H5Event h5Event3 = this.njNibPNp;
            if (h5Event3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ev");
            } else {
                h5Event = h5Event3;
            }
            rfq3aa9.zDWsfFRp(h5Event, jSONObject3);
        }
    }

    public final void eTQUrp() {
        try {
            ProgressDialog progressDialog = this.fdmP9GD;
            if (progressDialog != null) {
                Intrinsics.checkNotNull(progressDialog);
                if (progressDialog.isShowing()) {
                    FragmentActivity fragmentActivity = this.vo5p9AUA;
                    Intrinsics.checkNotNull(fragmentActivity);
                    if (fragmentActivity.isFinishing()) {
                        return;
                    }
                    ProgressDialog progressDialog2 = this.fdmP9GD;
                    Intrinsics.checkNotNull(progressDialog2);
                    progressDialog2.dismiss();
                    this.fdmP9GD = null;
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void fk0tr() {
        final FragmentActivity fragmentActivity = this.vo5p9AUA;
        Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        fragmentActivity.runOnUiThread(new Runnable() { // from class: G8.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                com.paytmbank.paymentsBank.AAnYcst.rtsRj(this.njNibPNp, fragmentActivity);
            }
        });
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        return mK94T(event, bridgeContext);
    }

    public final boolean mK94T(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        if (!isValidEvent(event, bridgeContext)) {
            return false;
        }
        GMtmhHQ.eszJ2B0a.eszJ2B0a();
        this.xINpNt2d = new PasscodeEncryption();
        this.njNibPNp = event;
        this.gmzPK = bridgeContext;
        try {
            JSONObject params = event.getParams();
            this.vskcqLTQ = params != null ? params.getBoolean("bankscopetoken") : false;
            JSONObject params2 = event.getParams();
            Boolean boolValueOf = params2 != null ? Boolean.valueOf(params2.has(PaymentBankConstants.ARG_BANK_SCOPE_VALUE)) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                JSONObject params3 = event.getParams();
                String string = params3 != null ? params3.getString(PaymentBankConstants.ARG_BANK_SCOPE_VALUE) : null;
                Intrinsics.checkNotNull(string);
                this.pz7TsV = string;
            }
            this.vo5p9AUA = (FragmentActivity) event.getActivity();
            fk0tr();
            if (PBUtils.haveBiometricAuthenticationCompatibility()) {
                z3luKc();
                return true;
            }
            wtGiK9b();
            return true;
        } catch (Exception e10) {
            wtGiK9b();
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            sMxPLer(message, this.vo5p9AUA);
            return true;
        }
    }

    public final void mTWLV(Context context, String str) {
        if (context == null) {
            FragmentActivity fragmentActivity = this.vo5p9AUA;
            Intrinsics.checkNotNull(fragmentActivity);
            if (!fragmentActivity.isFinishing()) {
                return;
            }
        }
        ProgressDialog progressDialog = this.fdmP9GD;
        if (progressDialog != null) {
            Intrinsics.checkNotNull(progressDialog);
            if (progressDialog.isShowing()) {
                return;
            }
        }
        ProgressDialog progressDialog2 = new ProgressDialog(context);
        this.fdmP9GD = progressDialog2;
        try {
            progressDialog2.setProgressStyle(0);
            ProgressDialog progressDialog3 = this.fdmP9GD;
            if (progressDialog3 != null) {
                progressDialog3.setMessage(str);
            }
            ProgressDialog progressDialog4 = this.fdmP9GD;
            if (progressDialog4 != null) {
                progressDialog4.setCancelable(false);
            }
            ProgressDialog progressDialog5 = this.fdmP9GD;
            if (progressDialog5 != null) {
                progressDialog5.setCanceledOnTouchOutside(false);
            }
            ProgressDialog progressDialog6 = this.fdmP9GD;
            if (progressDialog6 != null) {
                progressDialog6.show();
            }
        } catch (IllegalArgumentException e10) {
            e10.getMessage();
        } catch (Exception unused) {
        }
    }

    public final void rJCQt16(FragmentActivity fragmentActivity) {
        ZKBAd zKBAdVZ7b2;
        FragmentActivity fragmentActivity2 = this.vo5p9AUA;
        Intrinsics.checkNotNull(fragmentActivity2);
        GU39Hcg.MY3jR mY3jR = GU39Hcg.eLbhX59K;
        FragmentActivity fragmentActivity3 = this.vo5p9AUA;
        Intrinsics.checkNotNull(fragmentActivity3);
        Application application = fragmentActivity3.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        o0 o0Var = (o0) new KpPYc30(fragmentActivity2, mY3jR.aXYSYCVY(application)).eszJ2B0a(o0.class);
        this.zYD7SXW6 = o0Var;
        if (o0Var == null || (zKBAdVZ7b2 = o0Var.vZ7b2()) == null) {
            return;
        }
        FragmentActivity fragmentActivity4 = this.vo5p9AUA;
        Intrinsics.checkNotNull(fragmentActivity4);
        zKBAdVZ7b2.observe(fragmentActivity4, new RNKsLmd() { // from class: G8.VVpVRy
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) throws JSONException {
                com.paytmbank.paymentsBank.AAnYcst.oyaOvpOs(this.njNibPNp, (com.paytmbank.paymentsBank.U080F) obj);
            }
        });
    }

    public final void sMxPLer(String excMsg, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(excMsg, "excMsg");
        PaymentsBankHelper.getImplListener().logHawkEyeEventForRootedDeviceCheck(fragmentActivity, "BiometricVerifyPlugin", "BioMetric_Logs", "", excMsg);
    }

    public final void wtGiK9b() {
        FragmentActivity fragmentActivity = this.vo5p9AUA;
        if (fragmentActivity != null) {
            fragmentActivity.runOnUiThread(new Runnable() { // from class: G8.GU39Hcg
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    com.paytmbank.paymentsBank.AAnYcst.nyeBEo(this.njNibPNp);
                }
            });
        }
    }

    public final void yxejkub() {
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        if (BankSharedPrefs.getEncryptedXCode(applicationContext) != null) {
            Context applicationContext2 = PaymentsBankHelper.getImplListener().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext2);
            String encryptedXCode = BankSharedPrefs.getEncryptedXCode(applicationContext2);
            Intrinsics.checkNotNull(encryptedXCode);
            if (encryptedXCode.length() != 0) {
                com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.C1276AAnYcst c1276AAnYcst = com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.rjljd6i;
                FragmentActivity fragmentActivity = this.vo5p9AUA;
                String string = fragmentActivity != null ? fragmentActivity.getString(YcaGN.pb_finger_print_login_header) : null;
                Intrinsics.checkNotNull(string);
                FragmentActivity fragmentActivity2 = this.vo5p9AUA;
                String string2 = fragmentActivity2 != null ? fragmentActivity2.getString(YcaGN.pb_finger_print_login_desc) : null;
                Intrinsics.checkNotNull(string2);
                FragmentActivity fragmentActivity3 = this.vo5p9AUA;
                String string3 = fragmentActivity3 != null ? fragmentActivity3.getString(YcaGN.pb_use_passcode) : null;
                Intrinsics.checkNotNull(string3);
                final com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst aAnYcst = new com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst(this, c1276AAnYcst.eszJ2B0a(string, "", string2, string3));
                FragmentActivity fragmentActivity4 = this.vo5p9AUA;
                if (fragmentActivity4 != null) {
                    fragmentActivity4.runOnUiThread(new Runnable() { // from class: G8.Lx1jI
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.paytmbank.paymentsBank.AAnYcst.bsO5Vo(aAnYcst, this);
                        }
                    });
                    return;
                }
                return;
            }
        }
        FragmentActivity fragmentActivity5 = this.vo5p9AUA;
        if (fragmentActivity5 != null) {
            fragmentActivity5.runOnUiThread(new Runnable() { // from class: G8.Bv3FS
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    com.paytmbank.paymentsBank.AAnYcst.jAM6dcNA(this.njNibPNp);
                }
            });
        }
    }

    public final void z3luKc() {
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        if (Intrinsics.areEqual(BankSharedPrefs.checkBioMetricSettings(applicationContext, PaymentBankConstants.BIOMETRIC_SETTING_NOT_SETTUPED_YET), PaymentBankConstants.BIOMETRIC_SETTING_TURNED_ON)) {
            yxejkub();
            return;
        }
        FragmentActivity fragmentActivity = this.vo5p9AUA;
        if (fragmentActivity != null) {
            fragmentActivity.runOnUiThread(new Runnable() { // from class: G8.JQAVH
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    com.paytmbank.paymentsBank.AAnYcst.jdF33N(this.njNibPNp);
                }
            });
        }
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void a(String ivString, String encyptedData) {
        Intrinsics.checkNotNullParameter(ivString, "ivString");
        Intrinsics.checkNotNullParameter(encyptedData, "encyptedData");
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        BankSharedPrefs.saveEncryptedData(applicationContext, ivString, encyptedData, PaymentBankConstants.BIOMETRIC_SETTING_TURNED_ON);
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void f() {
    }
}
