package com.paytmbank.paymentsBank.activity;

import G8.Db8eU7XV;
import G8.EY5bX;
import G8.EzDLb;
import G8.Gyx10a;
import G8.I1KGSb0S;
import G8.IGWlX;
import G8.IJQvNt;
import G8.O0DWnU;
import G8.QLaNltKD;
import G8.RNKsLmd;
import G8.RkdvoZ;
import G8.UjGBKKw;
import G8.YcaGN;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.UvR31Td;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.bankCommon.utils.MY3jR;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.payments.activity.AJRSetPasscode;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.HicDZW;
import com.paytmbank.paymentsBank.K0;
import com.paytmbank.paymentsBank.Z;
import com.paytmbank.paymentsBank.activity.PBEnteringFlowPasscodeActivity;
import com.paytmbank.paymentsBank.utils.PBUtils;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import com.paytmbank.paymentsBank.w;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.AXWzg4r;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0001*B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\u0004J)\u0010\u0011\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0013\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u001f\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010\u0004R\u0018\u0010#\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u001e¨\u0006+"}, d2 = {"Lcom/paytmbank/paymentsBank/activity/PBEnteringFlowPasscodeActivity;", "Lcom/paytmbank/paymentsBank/Z;", "LG8/I1KGSb0S;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", SFMiYa.CHANNELS_MERCHANT_TYPE, "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "ldrPnFf5", "o", "", "fromCache", "showGrantLocView", "ivfTYNl", "(ZZ)V", "b", "c", "k", "njNibPNp", "()Z", "j", "n", "Landroidx/fragment/app/Fragment;", "Landroidx/fragment/app/Fragment;", "fragment", "LG8/Db8eU7XV;", "vo5p9AUA", "LG8/Db8eU7XV;", "locationUtils", "isLocationPermissionRemoved", "gmzPK", "MY3jR", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class PBEnteringFlowPasscodeActivity extends Z implements I1KGSb0S {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Fragment fragment;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Db8eU7XV locationUtils;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements G8.AAnYcst {
        public AAnYcst() {
        }

        public static final void aXYSYCVY(PBEnteringFlowPasscodeActivity pBEnteringFlowPasscodeActivity) {
            pBEnteringFlowPasscodeActivity.finish();
        }

        @Override // G8.AAnYcst
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onResponse(PBNetworkDataModel response) {
            Intrinsics.checkNotNullParameter(response, "response");
            K0 k10 = (K0) response;
            if (k10.getResponseCode() == 1100) {
                BankSharedPrefs.setPasscodeSet(PBEnteringFlowPasscodeActivity.this, true);
                PBEnteringFlowPasscodeActivity.this.m();
                return;
            }
            if (k10.getResponseCode() == 1101) {
                PBEnteringFlowPasscodeActivity.this.o();
                return;
            }
            if (PBEnteringFlowPasscodeActivity.this.fragment != null) {
                UvR31Td uvR31TdRtsRj = PBEnteringFlowPasscodeActivity.this.getSupportFragmentManager().rtsRj();
                Fragment fragment = PBEnteringFlowPasscodeActivity.this.fragment;
                Intrinsics.checkNotNull(fragment);
                uvR31TdRtsRj.rtsRj(fragment).qLLw0g();
            }
            PBEnteringFlowPasscodeActivity pBEnteringFlowPasscodeActivity = PBEnteringFlowPasscodeActivity.this;
            String string = pBEnteringFlowPasscodeActivity.getString(YcaGN.error);
            String string2 = TextUtils.isEmpty(k10.getMessage()) ? PBEnteringFlowPasscodeActivity.this.getString(YcaGN.some_went_wrong) : k10.getMessage();
            final PBEnteringFlowPasscodeActivity pBEnteringFlowPasscodeActivity2 = PBEnteringFlowPasscodeActivity.this;
            AXWzg4r.rtsRj(pBEnteringFlowPasscodeActivity, string, string2, new AXWzg4r.U080F() { // from class: H8.HicDZW
                @Override // q7.AXWzg4r.U080F
                public final void onDialogDismissed() {
                    PBEnteringFlowPasscodeActivity.AAnYcst.aXYSYCVY(pBEnteringFlowPasscodeActivity2);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements EzDLb {
        public RFQ3AA8() {
        }

        @Override // G8.EzDLb
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            if (PBEnteringFlowPasscodeActivity.this.fragment != null) {
                UvR31Td uvR31TdRtsRj = PBEnteringFlowPasscodeActivity.this.getSupportFragmentManager().rtsRj();
                Fragment fragment = PBEnteringFlowPasscodeActivity.this.fragment;
                Intrinsics.checkNotNull(fragment);
                uvR31TdRtsRj.rtsRj(fragment).qLLw0g();
            }
            PBUtils.INSTANCE.handleErrorV2(PBEnteringFlowPasscodeActivity.this, pBNetworkCustomError, i10);
        }
    }

    @Override // G8.I1KGSb0S
    public void b() {
        n();
    }

    @Override // G8.I1KGSb0S
    public void ivfTYNl(boolean fromCache, boolean showGrantLocView) {
        k();
        String strH50zL1N = Lx1jI.h50zL1N(this);
        Intrinsics.checkNotNullExpressionValue(strH50zL1N, "getLatitudeFromPref(...)");
        String strSxIF4R1 = Lx1jI.sxIF4R1(this);
        Intrinsics.checkNotNullExpressionValue(strSxIF4R1, "getLongitudeFromPref(...)");
        if (!(TextUtils.isEmpty(strH50zL1N) && TextUtils.isEmpty(strSxIF4R1)) && ((fromCache || !vo5p9AUA()) && !showGrantLocView)) {
            n();
        } else {
            getSupportFragmentManager().rtsRj().n84TFkA9(O0DWnU.container, RNKsLmd.INSTANCE.eszJ2B0a(), Db8eU7XV.sRtu3PUY.eszJ2B0a()).qLLw0g();
        }
    }

    public final void j() {
        MY3jR mY3jR = MY3jR.eszJ2B0a;
        AAnYcst aAnYcst = new AAnYcst();
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        PBCommonNetworkCall.VerticalId verticalId = PBCommonNetworkCall.VerticalId.PB_CASA;
        PBCommonNetworkCall.UserFacing userFacing = PBCommonNetworkCall.UserFacing.USER_FACING;
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        IGWlX iGWlXEszJ2B0a = mY3jR.eszJ2B0a(this, aAnYcst, rfq3aa8, verticalId, userFacing, simpleName, (64 & 64) != 0 ? SDKConstants.WALLET_FLOW_TYPE_BANK_AUTH : null);
        if (iGWlXEszJ2B0a != null) {
            if (Lx1jI.eGN7m5(this)) {
                RkdvoZ.eszJ2B0a(getApplicationContext()).aXYSYCVY(iGWlXEszJ2B0a);
            } else {
                IJQvNt.eszJ2B0a.eszJ2B0a(iGWlXEszJ2B0a, this);
            }
        }
    }

    public final void k() {
        if (this.fragment != null) {
            UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
            Fragment fragment = this.fragment;
            Intrinsics.checkNotNull(fragment);
            uvR31TdRtsRj.rtsRj(fragment).qLLw0g();
        }
    }

    public void ldrPnFf5(int requestCode, int resultCode, Intent data) {
        if (requestCode == 7 && resultCode == -1) {
            HicDZW.eszJ2B0a.zPJpxWz(this, new Bundle(), PaymentBankConstants.DEFAULT_FLOW_TYPE_FORGOT_PASSCODE);
            startActivity(getIntent());
            return;
        }
        if (requestCode == 102) {
            if (resultCode == -1) {
                m();
                return;
            } else {
                finish();
                return;
            }
        }
        if (requestCode == 1) {
            RNKsLmd rNKsLmd = (RNKsLmd) getSupportFragmentManager().iQPti(Db8eU7XV.sRtu3PUY.eszJ2B0a());
            if (rNKsLmd != null && rNKsLmd.k1LND7E1() != null) {
                rNKsLmd.k1LND7E1().zDWsfFRp(requestCode, resultCode, data);
                return;
            }
            Db8eU7XV db8eU7XV = this.locationUtils;
            Intrinsics.checkNotNull(db8eU7XV);
            db8eU7XV.zDWsfFRp(requestCode, resultCode, data);
            this.fragment = new EY5bX();
            UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
            int i10 = O0DWnU.container;
            Fragment fragment = this.fragment;
            Intrinsics.checkNotNull(fragment);
            uvR31TdRtsRj.oyaOvpOs(i10, fragment).qLLw0g();
        }
    }

    public final void m() {
        w wVar = new w();
        Bundle extras = getIntent().getExtras();
        if (!p497q7.IJQvNt.aXYSYCVY(getIntent().getAction())) {
            if (extras == null) {
                extras = new Bundle();
            }
            extras.putString("action", getIntent().getAction());
        }
        wVar.setArguments(extras);
        getSupportFragmentManager().rtsRj().oyaOvpOs(O0DWnU.container, wVar).qLLw0g();
    }

    public final void n() {
        if (BankSharedPrefs.isUserPasscodeSet(this)) {
            m();
            return;
        }
        this.fragment = new EY5bX();
        UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
        int i10 = O0DWnU.container;
        Fragment fragment = this.fragment;
        Intrinsics.checkNotNull(fragment);
        uvR31TdRtsRj.oyaOvpOs(i10, fragment).qLLw0g();
        j();
    }

    public final boolean njNibPNp() {
        return fc6oya3h.RFQ3AA8.eszJ2B0a(this, "android.permission.ACCESS_FINE_LOCATION") == 0 || fc6oya3h.RFQ3AA8.eszJ2B0a(this, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    public void o() {
        Intent intent = new Intent(this, (Class<?>) AJRSetPasscode.class);
        intent.putExtras(getIntent());
        startActivityForResult(intent, 102);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        ldrPnFf5(requestCode, resultCode, data);
    }

    @Override // com.paytmbank.paymentsBank.Z, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        PBUtils pBUtils = PBUtils.INSTANCE;
        pBUtils.checkAndDisableScreenRecording(this);
        super.onCreate(savedInstanceState);
        setContentView(QLaNltKD.activity_pb_entering_flow_passcode);
        Gyx10a.eszJ2B0a.aXYSYCVY(this, fc6oya3h.RFQ3AA8.eLbhX59K(this, UjGBKKw.app_theme_color), true);
        String simpleName = PBEnteringFlowPasscodeActivity.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        pBUtils.setEvents("screen_opened", simpleName);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        this.locationUtils = new Db8eU7XV(this, Boolean.TRUE);
        boolean booleanExtra = getIntent().getBooleanExtra("isLocationPermissionReq", false);
        if (!PaymentsBankHelper.getImplListener().getBooleanFromGTM("bankLocationFromUTH", true) || !booleanExtra) {
            n();
            return;
        }
        if (!njNibPNp() || this.locationUtils == null || !Db8eU7XV.sRtu3PUY.zDWsfFRp(this)) {
            ivfTYNl(false, true);
            return;
        }
        Db8eU7XV db8eU7XV = this.locationUtils;
        Intrinsics.checkNotNull(db8eU7XV);
        db8eU7XV.sMxPLer();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (this.fragment != null) {
            UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
            Fragment fragment = this.fragment;
            Intrinsics.checkNotNull(fragment);
            uvR31TdRtsRj.rtsRj(fragment).qLLw0g();
        }
        super.onDestroy();
    }

    public final boolean vo5p9AUA() {
        return (fc6oya3h.RFQ3AA8.eszJ2B0a(this, "android.permission.ACCESS_FINE_LOCATION") == 0 && fc6oya3h.RFQ3AA8.eszJ2B0a(this, "android.permission.ACCESS_COARSE_LOCATION") == 0) ? false : true;
    }

    @Override // G8.I1KGSb0S
    public void c() {
    }
}
