package com.paytmbank.paymentsBank.activity;

import G8.BankStatusModel;
import G8.CPitRVD;
import G8.CadWAic;
import G8.EY5bX;
import G8.FtzTzIH2;
import G8.GJpNs6;
import G8.Gyx10a;
import G8.IGWlX;
import G8.O0DWnU;
import G8.QLaNltKD;
import G8.RkdvoZ;
import G8.UjGBKKw;
import G8.YcaGN;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.UvR31Td;
import bvyou.JQAVH;
import by9d0b1.AAnYcst;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.payments.activity.AJRSetPasscode;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.Z;
import com.paytmbank.paymentsBank.activity.BankStatusCheckingActivity;
import com.paytmbank.paymentsBank.utils.PBUtils;
import com.paytmbank.paymentsBank.utils.PDCSingletonHolder;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import fc6oya3h.RFQ3AA8;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import p497q7.AXWzg4r;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0019\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00020\u00052\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u0014\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e2\u000e\u0010\u0017\u001a\n\u0018\u00010\u0015j\u0004\u0018\u0001`\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J#\u0010 \u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b \u0010!J#\u0010$\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010\u001d2\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b$\u0010!J\u000f\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010\u0004J\u0019\u0010&\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b&\u0010'J!\u0010\u0010\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u0010\u0010)J\u000f\u0010*\u001a\u00020\u0005H\u0002¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\u0005H\u0002¢\u0006\u0004\b+\u0010\u0004R\u0018\u0010.\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u00107\u001a\b\u0012\u0004\u0012\u000204038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106¨\u00068"}, d2 = {"Lcom/paytmbank/paymentsBank/activity/BankStatusCheckingActivity;", "Lcom/paytmbank/paymentsBank/Z;", "LG8/CadWAic$MY3jR;", "<init>", "()V", "", "j", "c", "k", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/paymentsBank/pblibalias/BankIJRPaytmBankDataModel;", "response", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;)V", "", "status", "model", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/paymentsBank/pblibalias/BankNetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "onErrorResponse", "(ILcom/paytmbank/networkmodule/model/PBNetworkDataModel;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "onDestroy", "d", "i", "", "message", "title", "ldrPnFf5", "(Ljava/lang/String;Ljava/lang/String;)V", "isaStatus", "passcodeStatus", "c1pvtY", "l", "njNibPNp", "(Ljava/lang/String;)V", "extraDefaultFrame", "(ILjava/lang/String;)V", "n", SFMiYa.CHANNELS_MERCHANT_TYPE, "LG8/B7jyquGm;", "LG8/B7jyquGm;", "bankStatusModel", "Landroidx/fragment/app/Fragment;", "vo5p9AUA", "Landroidx/fragment/app/Fragment;", "fragment", "Lby9d0b1/AAnYcst;", "Landroid/content/Intent;", "gmzPK", "Lby9d0b1/AAnYcst;", "resultLauncher", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankStatusCheckingActivity extends Z implements CadWAic.MY3jR {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final AAnYcst resultLauncher = registerForActivityResult(new JQAVH(), new by9d0b1.MY3jR() { // from class: H8.AAnYcst
        @Override // by9d0b1.MY3jR
        public final void eszJ2B0a(Object obj) {
            BankStatusCheckingActivity.nimiGA(this.eszJ2B0a, (ActivityResult) obj);
        }
    });

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public BankStatusModel bankStatusModel;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Fragment fragment;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements AXWzg4r.U080F {
        public MY3jR() {
        }

        @Override // q7.AXWzg4r.U080F
        public void onDialogDismissed() {
            BankStatusCheckingActivity.this.finish();
        }
    }

    private final void c() {
        this.fragment = new EY5bX();
        UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
        int i10 = O0DWnU.container;
        Fragment fragment = this.fragment;
        Intrinsics.checkNotNull(fragment);
        uvR31TdRtsRj.oyaOvpOs(i10, fragment).qLLw0g();
    }

    private final void j() {
        c();
        PBUtils pBUtils = PBUtils.INSTANCE;
        String simpleName = Reflection.getOrCreateKotlinClass(BankStatusCheckingActivity.class).getSimpleName();
        Intrinsics.checkNotNull(simpleName);
        pBUtils.setEvents("screen_opened", simpleName);
        if (BankSharedPrefs.INSTANCE.isBankAccountIssued(this)) {
            Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext);
            if (BankSharedPrefs.isUserPasscodeSet(applicationContext)) {
                n();
                return;
            }
        }
        i();
    }

    private final void k() {
        this.resultLauncher.aXYSYCVY(new Intent(this, (Class<?>) AJRSetPasscode.class));
    }

    public static final void nimiGA(BankStatusCheckingActivity bankStatusCheckingActivity, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String() == -1) {
            bankStatusCheckingActivity.n();
        } else {
            bankStatusCheckingActivity.finish();
        }
    }

    @Override // com.paytmbank.paymentsBank.Z, G8.AAnYcst
    /* JADX INFO: renamed from: a */
    public void onResponse(PBNetworkDataModel response) {
        String errorMessage;
        Boolean boolValueOf;
        String accountType;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response instanceof BankStatusModel) {
            BankStatusModel bankStatusModel = response != null ? (BankStatusModel) response : null;
            this.bankStatusModel = bankStatusModel;
            if (bankStatusModel != null && TextUtils.isEmpty(bankStatusModel.getErrorMessage())) {
                BankStatusModel bankStatusModel2 = this.bankStatusModel;
                if (TextUtils.isEmpty(bankStatusModel2 != null ? bankStatusModel2.getErrorCode() : null)) {
                    BankStatusModel bankStatusModel3 = this.bankStatusModel;
                    if ((bankStatusModel3 != null ? bankStatusModel3.getAccountType() : null) != null) {
                        BankStatusModel bankStatusModel4 = this.bankStatusModel;
                        if (bankStatusModel4 == null || (accountType = bankStatusModel4.getAccountType()) == null) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(accountType.length() > 0);
                        }
                        Intrinsics.checkNotNull(boolValueOf);
                        if (boolValueOf.booleanValue()) {
                            BankSharedPrefs bankSharedPrefs = BankSharedPrefs.INSTANCE;
                            Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
                            Intrinsics.checkNotNull(applicationContext);
                            BankStatusModel bankStatusModel5 = this.bankStatusModel;
                            bankSharedPrefs.setBankTypeOnly(applicationContext, bankStatusModel5 != null ? bankStatusModel5.getAccountType() : null);
                        }
                    }
                    BankStatusModel bankStatusModel6 = this.bankStatusModel;
                    String accountStatus = bankStatusModel6 != null ? bankStatusModel6.getAccountStatus() : null;
                    BankStatusModel bankStatusModel7 = this.bankStatusModel;
                    c1pvtY(accountStatus, bankStatusModel7 != null ? bankStatusModel7.getPassCodeStatus() : null);
                    return;
                }
            }
            BankStatusModel bankStatusModel8 = this.bankStatusModel;
            if (bankStatusModel8 == null || TextUtils.isEmpty(bankStatusModel8.getErrorMessage())) {
                errorMessage = "";
            } else {
                BankStatusModel bankStatusModel9 = this.bankStatusModel;
                Intrinsics.checkNotNull(bankStatusModel9);
                errorMessage = bankStatusModel9.getErrorMessage();
                Intrinsics.checkNotNull(errorMessage);
            }
            ldrPnFf5(errorMessage, "");
        }
    }

    public final void c1pvtY(String isaStatus, String passcodeStatus) {
        String accountStatusErrorMessage;
        if (TextUtils.isEmpty(isaStatus)) {
            BankStatusModel bankStatusModel = this.bankStatusModel;
            if (bankStatusModel == null || (accountStatusErrorMessage = bankStatusModel.getAccountStatusErrorMessage()) == null) {
                accountStatusErrorMessage = "";
            }
            ldrPnFf5(accountStatusErrorMessage, "");
            return;
        }
        if (StringsKt.equals$default(isaStatus, "NOT_APPLIED", false, 2, null) || StringsKt.equals$default(isaStatus, "LEAD", false, 2, null)) {
            BankSharedPrefs bankSharedPrefs = BankSharedPrefs.INSTANCE;
            Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext);
            bankSharedPrefs.setBankAccStatus(applicationContext, CPitRVD.NOT_APPLIED.b());
            a(3, isaStatus);
            return;
        }
        if (StringsKt.equals$default(isaStatus, "FAILED", false, 2, null) || StringsKt.equals$default(isaStatus, "IN_PROGRESS", false, 2, null) || StringsKt.equals$default(isaStatus, "INITIATED", false, 2, null) || StringsKt.equals$default(isaStatus, "PENDING", false, 2, null)) {
            BankSharedPrefs bankSharedPrefs2 = BankSharedPrefs.INSTANCE;
            Context applicationContext2 = PaymentsBankHelper.getImplListener().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext2);
            bankSharedPrefs2.setBankAccStatus(applicationContext2, CPitRVD.PROCESSING.b());
            a(6, isaStatus);
            return;
        }
        if (StringsKt.equals$default(isaStatus, "ISSUED", false, 2, null)) {
            BankSharedPrefs bankSharedPrefs3 = BankSharedPrefs.INSTANCE;
            Context applicationContext3 = PaymentsBankHelper.getImplListener().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext3);
            bankSharedPrefs3.setBankAccStatus(applicationContext3, CPitRVD.ISSUED.b());
            njNibPNp(passcodeStatus);
        }
    }

    @Override // G8.CadWAic.MY3jR
    public void d() {
        if (this.fragment != null) {
            UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
            Fragment fragment = this.fragment;
            Intrinsics.checkNotNull(fragment);
            uvR31TdRtsRj.rtsRj(fragment).qLLw0g();
        }
        c();
        i();
    }

    public final void i() {
        HashMap map = new HashMap();
        map.put("screen_name", BankStatusCheckingActivity.class.getSimpleName());
        IGWlX iGWlXEszJ2B0a = GJpNs6.eszJ2B0a.eszJ2B0a(this, this, this, PBCommonNetworkCall.VerticalId.PB_CASA, PBCommonNetworkCall.UserFacing.SILENT, map);
        if (Lx1jI.eGN7m5(this)) {
            RkdvoZ.eszJ2B0a(getApplicationContext()).aXYSYCVY(iGWlXEszJ2B0a);
        } else {
            a(iGWlXEszJ2B0a);
        }
    }

    public final void l() {
        if (this.fragment != null) {
            UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
            Fragment fragment = this.fragment;
            Intrinsics.checkNotNull(fragment);
            uvR31TdRtsRj.rtsRj(fragment).qLLw0g();
        }
        String string = getString(YcaGN.some_went_wrong);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        BankStatusModel bankStatusModel = this.bankStatusModel;
        if (!TextUtils.isEmpty(bankStatusModel != null ? bankStatusModel.getPassCodeExistErrorMessage() : null)) {
            BankStatusModel bankStatusModel2 = this.bankStatusModel;
            string = bankStatusModel2 != null ? bankStatusModel2.getPassCodeExistErrorMessage() : null;
            Intrinsics.checkNotNull(string);
        }
        AXWzg4r.rtsRj(this, getString(YcaGN.error), string, new MY3jR());
    }

    public final void ldrPnFf5(String message, String title) {
        this.fragment = CadWAic.INSTANCE.eszJ2B0a(message, title);
        UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
        int i10 = O0DWnU.container;
        Fragment fragment = this.fragment;
        Intrinsics.checkNotNull(fragment);
        uvR31TdRtsRj.oyaOvpOs(i10, fragment).qLLw0g();
    }

    public final void m() {
        String source = PDCSingletonHolder.getInstance().getSource();
        Intrinsics.checkNotNullExpressionValue(source, "getSource(...)");
        FtzTzIH2.eszJ2B0a(this, "passcode_screen_error", "passcode ppbl", "login", "", source);
        Intent intent = new Intent();
        intent.putExtra("result", "FAILURE");
        setResult(0, intent);
        finish();
    }

    public final void n() {
        Intent intent = new Intent();
        intent.putExtra("result", "SUCCESS");
        setResult(-1, intent);
        finish();
    }

    public final void njNibPNp(String passcodeStatus) {
        if (TextUtils.isEmpty(passcodeStatus)) {
            l();
            return;
        }
        if (StringsKt.equals(passcodeStatus, "EXIST", true)) {
            BankSharedPrefs.setPasscodeSet(this, true);
            n();
        } else if (StringsKt.equals(passcodeStatus, "NOT_EXIST", true)) {
            k();
        } else {
            l();
        }
    }

    @Override // com.paytmbank.paymentsBank.Z, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(QLaNltKD.activity_bank_tab_acticity);
        Gyx10a.eszJ2B0a.aXYSYCVY(this, RFQ3AA8.eLbhX59K(this, UjGBKKw.app_theme_color), true);
        j();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (this.fragment != null && getSupportFragmentManager() != null) {
            UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
            Fragment fragment = this.fragment;
            Intrinsics.checkNotNull(fragment);
            uvR31TdRtsRj.rtsRj(fragment).qLLw0g();
        }
        super.onDestroy();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003b  */
    /* JADX WARN: Code duplicated, block: B:31:0x006f A[Catch: Exception -> 0x008d, TRY_ENTER, TryCatch #0 {Exception -> 0x008d, blocks: (B:27:0x0065, B:31:0x006f, B:39:0x0082, B:43:0x008a, B:34:0x0077), top: B:46:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0077 A[Catch: Exception -> 0x008d, TryCatch #0 {Exception -> 0x008d, blocks: (B:27:0x0065, B:31:0x006f, B:39:0x0082, B:43:0x008a, B:34:0x0077), top: B:46:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:36:0x007d  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0082 A[Catch: Exception -> 0x008d, TryCatch #0 {Exception -> 0x008d, blocks: (B:27:0x0065, B:31:0x006f, B:39:0x0082, B:43:0x008a, B:34:0x0077), top: B:46:0x000c }] */
    @Override // com.paytmbank.paymentsBank.Z, G8.EzDLb
    public void onErrorResponse(int status, PBNetworkDataModel model, PBNetworkCustomError error) {
        String message;
        String str;
        String message2;
        String alertMessage;
        String alertTitle;
        if (error != null) {
            try {
                message = error.getMessage();
            } catch (Exception unused) {
                return;
            }
        } else {
            message = null;
        }
        try {
            if (message == null) {
                if (error != null) {
                    str = "";
                    if (error != null) {
                        if (error != null) {
                        }
                        if (message2 == null) {
                            alertMessage = "";
                        } else {
                            alertMessage = message2;
                        }
                    } else {
                        if (error != null) {
                        }
                        if (message2 == null) {
                            alertMessage = "";
                        } else {
                            alertMessage = message2;
                        }
                    }
                    if (error != null) {
                        str = alertTitle;
                    }
                    ldrPnFf5(alertMessage, str);
                    return;
                }
                str = "";
                if (error != null) {
                    if (error != null) {
                    }
                    if (message2 == null) {
                        alertMessage = "";
                    } else {
                        alertMessage = message2;
                    }
                } else {
                    if (error != null) {
                    }
                    if (message2 == null) {
                        alertMessage = "";
                    } else {
                        alertMessage = message2;
                    }
                }
                if (error != null) {
                    str = alertTitle;
                }
                ldrPnFf5(alertMessage, str);
                return;
            }
            String message3 = error.getMessage();
            Intrinsics.checkNotNull(message3);
            if (!StringsKt.equals(message3, "401", true)) {
                String message4 = error.getMessage();
                Intrinsics.checkNotNull(message4);
                if (!StringsKt.equals(message4, "410", true) && !StringsKt.equals$default(error.getMessage(), "403", false, 2, null)) {
                    if ((error != null || error.getStatusCode() != 410) && ((error == null || error.getStatusCode() != 401) && (error == null || error.getStatusCode() != 403))) {
                        str = "";
                        if (error != null || (alertMessage = error.getAlertMessage()) == null) {
                            message2 = error != null ? error.getMessage() : null;
                            if (message2 == null) {
                                alertMessage = "";
                            } else {
                                alertMessage = message2;
                            }
                        }
                        if (error != null && (alertTitle = error.getAlertTitle()) != null) {
                            str = alertTitle;
                        }
                        ldrPnFf5(alertMessage, str);
                        return;
                    }
                }
            }
            PBUtils.showSessionTimeoutAlert$default(PBUtils.INSTANCE, this, null, null, error, false, 16, null);
        } catch (Exception unused2) {
        }
    }

    public final void a(int extraDefaultFrame, String isaStatus) {
        Intent intent = new Intent();
        intent.putExtra("result", "SUCCESS");
        intent.putExtra(PaymentBankConstants.PB_NEW_ACCOUNT_FLOW, true);
        intent.putExtra(PaymentBankConstants.PB_PAGE, extraDefaultFrame);
        if (isaStatus == null) {
            isaStatus = "NOT_APPLIED";
        }
        intent.putExtra(PaymentBankConstants.PB_ACCOUNT_STATUS, isaStatus);
        setResult(-1, intent);
        finish();
    }

    @Override // G8.CadWAic.MY3jR
    public void a() {
        m();
    }
}
