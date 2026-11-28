package com.paytmbank.paymentsBank;

import G8.GMtmhHQ;
import G8.Kuh1mAB7;
import G8.YcaGN;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.utils.PBUtils;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR extends net.one97.paytm.phoenix.core.AAnYcst implements com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR {
    public Fi.RFQ3AA8 gmzPK;
    public H5Event njNibPNp;
    public FragmentActivity vo5p9AUA;

    public MY3jR() {
        super("bankOpenBiometricPopup");
    }

    public static final void jAM6dcNA(MY3jR mY3jR, FragmentActivity fragmentActivity, E e10) {
        mY3jR.rJCQt16(fragmentActivity, e10);
    }

    public static final void mTWLV(FragmentActivity fragmentActivity, MY3jR mY3jR, Kuh1mAB7 it2) throws JSONException {
        Intrinsics.checkNotNullParameter(it2, "it");
        G8.MY3jR mY3jR2 = (G8.MY3jR) it2.eszJ2B0a();
        if (fragmentActivity == null || mY3jR2 == null || !Intrinsics.areEqual("Proceed FingerPrint", mY3jR2.eszJ2B0a()) || mY3jR2.aXYSYCVY() == null) {
            if (mY3jR2 == null || !Intrinsics.areEqual(mY3jR2.eszJ2B0a(), "Will do it later")) {
                return;
            }
            Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext);
            BankSharedPrefs.updateBiometricSettings(applicationContext, PaymentBankConstants.BIOMETRIC_SETTING_WILL_DO_IT_LATER);
            mY3jR.c1pvtY(PaymentBankConstants.BIOMETRIC_SETTING_WILL_DO_IT_LATER);
            return;
        }
        com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.C1276AAnYcst c1276AAnYcst = com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.rjljd6i;
        String string = fragmentActivity.getString(YcaGN.pb_finger_print_signup_header);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = fragmentActivity.getString(YcaGN.pb_finger_print_signup_desc);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = fragmentActivity.getString(YcaGN.pb_cancel);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst aAnYcst = new com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst(mY3jR, c1276AAnYcst.eszJ2B0a(string, "", string2, string3));
        String strAXYSYCVY = mY3jR2.aXYSYCVY();
        Intrinsics.checkNotNull(strAXYSYCVY);
        aAnYcst.uYRSwDm(fragmentActivity, strAXYSYCVY);
    }

    public static /* synthetic */ void rtsRj(MY3jR mY3jR, String str, int i10, Object obj) throws JSONException {
        if ((i10 & 1) != 0) {
            str = null;
        }
        mY3jR.c1pvtY(str);
    }

    private final void yxejkub(int i10, String str) {
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        BankSharedPrefs.updateBiometricSettings(applicationContext, PaymentBankConstants.BIOMETRIC_SETTING_WILL_DO_IT_LATER);
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void a(int i10, String errString, String flowType) {
        Intrinsics.checkNotNullParameter(errString, "errString");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        yxejkub(i10, errString);
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void b(String xCode) {
        Intrinsics.checkNotNullParameter(xCode, "xCode");
    }

    public final boolean bsO5Vo() {
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        return (Intrinsics.areEqual(BankSharedPrefs.checkBioMetricSettings(applicationContext, PaymentBankConstants.BIOMETRIC_SETTING_NOT_SETTUPED_YET), PaymentBankConstants.BIOMETRIC_SETTING_NOT_SETTUPED_YET) && PBUtils.haveBiometricAuthenticationCompatibility()) ? false : true;
    }

    public final void c1pvtY(String str) throws JSONException {
        String string;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", SDKConstants.FALSE);
        FragmentActivity fragmentActivity = this.vo5p9AUA;
        if (fragmentActivity == null || (string = fragmentActivity.getString(YcaGN.error)) == null) {
            string = "Error";
        }
        H5Event h5Event = null;
        if (str == null) {
            FragmentActivity fragmentActivity2 = this.vo5p9AUA;
            str = fragmentActivity2 != null ? fragmentActivity2.getString(YcaGN.pb_something_wrong_try_again) : null;
        }
        jSONObject.put(string, str);
        Fi.RFQ3AA8 rfq3aa8 = this.gmzPK;
        if (rfq3aa8 != null) {
            H5Event h5Event2 = this.njNibPNp;
            if (h5Event2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ev");
            } else {
                h5Event = h5Event2;
            }
            rfq3aa8.zDWsfFRp(h5Event, jSONObject);
        }
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void d(String flowType) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        yxejkub(-1, "onAuthenticationFailed");
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void e(String flowType) throws JSONException {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        BankSharedPrefs.clearPreviousBiometricCaches(applicationContext, PaymentBankConstants.BIOMETRIC_SETTING_WILL_DO_IT_LATER);
        rtsRj(this, null, 1, null);
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidEvent(event, bridgeContext)) {
            return false;
        }
        String strEszJ2B0a = GMtmhHQ.eszJ2B0a.eszJ2B0a();
        this.gmzPK = bridgeContext;
        this.njNibPNp = event;
        if (bsO5Vo() || strEszJ2B0a == null) {
            c1pvtY("already invoked once");
            return true;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) event.getActivity();
        this.vo5p9AUA = fragmentActivity;
        if (fragmentActivity == null) {
            return true;
        }
        FragmentActivity fragmentActivity2 = this.vo5p9AUA;
        Intrinsics.checkNotNull(fragmentActivity2);
        oyaOvpOs((E) new KpPYc30(fragmentActivity2).eszJ2B0a(E.class));
        n84TFkA9(strEszJ2B0a);
        return true;
    }

    public final void n84TFkA9(String str) {
        if (this.vo5p9AUA == null) {
            return;
        }
        XbU7b xbU7bEszJ2B0a = XbU7b.INSTANCE.eszJ2B0a(str);
        FragmentActivity fragmentActivity = this.vo5p9AUA;
        if (fragmentActivity != null) {
            Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            xbU7bEszJ2B0a.show(fragmentActivity.getSupportFragmentManager(), XbU7b.class.getName());
        }
    }

    public final void oyaOvpOs(final E e10) {
        final FragmentActivity fragmentActivity = this.vo5p9AUA;
        Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        fragmentActivity.runOnUiThread(new Runnable() { // from class: G8.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                com.paytmbank.paymentsBank.MY3jR.jAM6dcNA(this.njNibPNp, fragmentActivity, e10);
            }
        });
    }

    public final void rJCQt16(final FragmentActivity fragmentActivity, E e10) {
        if (this.vo5p9AUA == null) {
            return;
        }
        AfGFIA afGFIAHdY4U1I = e10.hdY4U1I();
        FragmentActivity fragmentActivity2 = this.vo5p9AUA;
        Intrinsics.checkNotNull(fragmentActivity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        afGFIAHdY4U1I.observe(fragmentActivity2, new RNKsLmd() { // from class: G8.XbU7b
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) throws JSONException {
                com.paytmbank.paymentsBank.MY3jR.mTWLV(fragmentActivity, this, (Kuh1mAB7) obj);
            }
        });
    }

    public final void sMxPLer() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", "true");
        Fi.RFQ3AA8 rfq3aa8 = this.gmzPK;
        if (rfq3aa8 != null) {
            H5Event h5Event = this.njNibPNp;
            if (h5Event == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ev");
                h5Event = null;
            }
            rfq3aa8.zDWsfFRp(h5Event, jSONObject);
        }
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void a(String ivString, String encyptedData) throws JSONException {
        Intrinsics.checkNotNullParameter(ivString, "ivString");
        Intrinsics.checkNotNullParameter(encyptedData, "encyptedData");
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        BankSharedPrefs.saveEncryptedData(applicationContext, ivString, encyptedData, PaymentBankConstants.BIOMETRIC_SETTING_TURNED_ON);
        sMxPLer();
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void f() {
    }
}
