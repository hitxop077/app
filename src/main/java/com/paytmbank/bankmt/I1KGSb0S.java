package com.paytmbank.bankmt;

import X7.bmQ.LXsi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.paytm.android.chat.bean.jsonbean.TxNotifyData;
import com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface;
import com.paytmbank.bankmt.moneytransfer.ppsNew.MTCommManager;
import com.paytmbank.bankmt.mtwallet.models.DeviceBindingConfig;
import com.paytmbank.bankmt.mtwallet.models.PBServiceListener;
import com.paytmbank.bankmt.mtwallet.models.TwoFaPassCodeStatus;
import com.paytmbank.bankmt.mtwallet.models.TwoFaWalletAuthModel;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.common.model.SendMoneyV2;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.p2p.WalletPaymentCallbackListener;
import net.one97.paytm.controller.RiskInformationController;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class I1KGSb0S {
    public Activity aXYSYCVY;
    public Float dUI84;
    public Fragment eLbhX59K;
    public JyjRhy eszJ2B0a;
    public Long ivfTYNl;
    public boolean osx7Pl0E;
    public String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1213a;

        public AAnYcst(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return I1KGSb0S.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1213a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            I1KGSb0S i1KGSb0S = I1KGSb0S.this;
            BankMTInterface bankMTInterfaceEszJ2B0a = NUIvmoc.eszJ2B0a();
            boolean z10 = false;
            if (bankMTInterfaceEszJ2B0a != null && bankMTInterfaceEszJ2B0a.getBooleanFromGTM("bank_mt_p2p_wallet_show_success_animation", false)) {
                z10 = true;
            }
            i1KGSb0S.osx7Pl0E = z10;
            I1KGSb0S i1KGSb0S2 = I1KGSb0S.this;
            i1KGSb0S2.dUI84 = i1KGSb0S2.eszJ2B0a();
            boolean unused = I1KGSb0S.this.osx7Pl0E;
            Float unused2 = I1KGSb0S.this.dUI84;
            return Unit.INSTANCE;
        }
    }

    public I1KGSb0S(Activity activity, Fragment fragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.eszJ2B0a = new JyjRhy(PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
        this.aXYSYCVY = activity;
        this.eLbhX59K = fragment;
        this.dUI84 = Float.valueOf(0.22f);
    }

    public static final Unit zDWsfFRp(I1KGSb0S i1KGSb0S, WalletPaymentCallbackListener walletPaymentCallbackListener, O1 o10) {
        i1KGSb0S.q1ORKN(walletPaymentCallbackListener, o10, null);
        return Unit.INSTANCE;
    }

    public final String eLbhX59K(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1149187101) {
            return !str.equals("SUCCESS") ? "" : "TXN_SUCCESS";
        }
        if (iHashCode != -368591510) {
            return (iHashCode == 35394935 && str.equals("PENDING")) ? TxNotifyData.PAYMENT_STATUS_TXN_PENDING : "";
        }
        return !str.equals("FAILURE") ? "" : "TXN_FAILURE";
    }

    public final Float eszJ2B0a() {
        float fFloatValue;
        BankMTInterface bankMTInterfaceEszJ2B0a = NUIvmoc.eszJ2B0a();
        Float fValueOf = bankMTInterfaceEszJ2B0a != null ? Float.valueOf(bankMTInterfaceEszJ2B0a.getIntegerFromGTM("bank_mt_pps_show_full_screen_success_animation_percentage", 22)) : null;
        if (fValueOf == null) {
            return null;
        }
        if (Intrinsics.areEqual(fValueOf, 0.0f)) {
            fFloatValue = 0.22f;
        } else {
            if (fValueOf.floatValue() <= 1.0f) {
                return fValueOf;
            }
            fFloatValue = fValueOf.floatValue() * 0.01f;
        }
        return Float.valueOf(fFloatValue);
    }

    public final void ivfTYNl(Intent intent, int i10, O1 walletPaymentModel, WalletPaymentCallbackListener walletPaymentCallbackListener) {
        Activity activity;
        Context applicationContext;
        BankMTInterface mTCommunicator;
        Intrinsics.checkNotNullParameter(walletPaymentModel, "walletPaymentModel");
        Intrinsics.checkNotNullParameter(walletPaymentCallbackListener, "walletPaymentCallbackListener");
        if (i10 != -1) {
            this.eszJ2B0a.oyaOvpOs("screen_dismissed");
            return;
        }
        String stringExtra = intent != null ? intent.getStringExtra("passcode") : null;
        if (stringExtra == null && (activity = this.aXYSYCVY) != null && (applicationContext = activity.getApplicationContext()) != null && (mTCommunicator = MTCommManager.getMTCommunicator()) != null) {
            mTCommunicator.sendHawkeyeCustomMessage(applicationContext, "2-fa-wallet-bank-auth", "WalletPaymentHandler", "passcode is null", PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
        }
        this.eszJ2B0a.oyaOvpOs("success");
        q1ORKN(walletPaymentCallbackListener, walletPaymentModel, stringExtra);
    }

    public final void mTWLV() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new AAnYcst(null), 3, null);
    }

    public final void q1ORKN(WalletPaymentCallbackListener walletPaymentCallbackListener, O1 o10, String str) {
        Fragment fragment;
        Activity activity = this.aXYSYCVY;
        if (activity == null || this.eLbhX59K == null) {
            return;
        }
        if ((!activity.isFinishing()) && (fragment = this.eLbhX59K) != null && fragment.isAdded()) {
            String strZPJpxWz = o10.zPJpxWz();
            String str2 = strZPJpxWz == null ? "" : strZPJpxWz;
            String strJAM6dcNA = o10.jAM6dcNA();
            String str3 = strJAM6dcNA == null ? "" : strJAM6dcNA;
            String strEszJ2B0a = o10.eszJ2B0a();
            if (strEszJ2B0a == null) {
                strEszJ2B0a = "";
            }
            String strUYRSwDm = o10.uYRSwDm();
            if (strUYRSwDm == null) {
                strUYRSwDm = "";
            }
            Boolean boolZDWsfFRp = o10.zDWsfFRp();
            boolean zBooleanValue = boolZDWsfFRp != null ? boolZDWsfFRp.booleanValue() : false;
            String strOyaOvpOs = o10.oyaOvpOs();
            String str4 = strOyaOvpOs != null ? strOyaOvpOs : "";
            boolean z10 = zBooleanValue;
            U080F u080f = new U080F(FjpcyPCD.qLLw0g(o10), str, null);
            this.eszJ2B0a.c1pvtY(o10.eTQUrp());
            this.eszJ2B0a.uYRSwDm(FjpcyPCD.qLLw0g(o10));
            this.eszJ2B0a.n84TFkA9(o10.c1pvtY().c() == TwoFaPassCodeStatus.PASSCODE_EXIST);
            JyjRhy jyjRhy = this.eszJ2B0a;
            FjpcyPCD fjpcyPCD = FjpcyPCD.eszJ2B0a;
            jyjRhy.zDWsfFRp(fjpcyPCD.uTIfLNK0(o10));
            String str5 = str3;
            RiskInformationController.aXYSYCVY().oZ7qYn(this.aXYSYCVY, str4, str5, false, Bv3FS.P2P.b(), null, null);
            Activity activity2 = this.aXYSYCVY;
            if (activity2 != null) {
                fjpcyPCD.mTWLV(activity2);
            }
            this.eszJ2B0a.q1ORKN(str2, str5, null, strEszJ2B0a, strUYRSwDm, "0", "0", this.zDWsfFRp, this.ivfTYNl, u080f, o10.eTQUrp());
            MNBnd.eszJ2B0a().aXYSYCVY(Long.valueOf(System.currentTimeMillis()));
            this.eszJ2B0a.rJCQt16(z10, walletPaymentCallbackListener);
        }
    }

    public final void rJCQt16(O1 o10, WalletPaymentCallbackListener walletPaymentCallbackListener, FrameLayout frameLayout) {
        JyjRhy jyjRhy = this.eszJ2B0a;
        String str = this.zDWsfFRp;
        if (str == null) {
            str = "OTHERS";
        }
        jyjRhy.eImdmIyv(str);
        this.eszJ2B0a.c1pvtY(o10.eTQUrp());
        this.eszJ2B0a.eLbhX59K(this.aXYSYCVY, p497q7.SFMiYa.ORDER_SUMMARY_P2P_TRANSFER, new RFQ3AA8(walletPaymentCallbackListener, o10));
    }

    public final void rjljd6i(final O1 o10, final WalletPaymentCallbackListener walletPaymentCallbackListener) {
        if (!FjpcyPCD.qLLw0g(o10)) {
            uTIfLNK0(walletPaymentCallbackListener, new Function0() { // from class: com.paytmbank.bankmt.RNKsLmd
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return I1KGSb0S.zDWsfFRp(this.njNibPNp, walletPaymentCallbackListener, o10);
                }
            });
            return;
        }
        String strOyaOvpOs = o10.oyaOvpOs();
        String str = strOyaOvpOs == null ? "" : strOyaOvpOs;
        String strEszJ2B0a = o10.eszJ2B0a();
        String str2 = strEszJ2B0a == null ? "" : strEszJ2B0a;
        Activity activity = this.aXYSYCVY;
        TwoFaWalletAuthModel twoFaWalletAuthModelAXYSYCVY = activity != null ? FjpcyPCD.eszJ2B0a.aXYSYCVY(activity, o10.c1pvtY().c(), str, str2, C7hy1o.P2P, null, null) : null;
        this.eszJ2B0a.aXYSYCVY(System.currentTimeMillis());
        BankMTInterface mTCommunicator = MTCommManager.getMTCommunicator();
        if (mTCommunicator != null) {
            mTCommunicator.launch2FAWallet(this.aXYSYCVY, twoFaWalletAuthModelAXYSYCVY, null);
        }
    }

    public final void uTIfLNK0(WalletPaymentCallbackListener walletPaymentCallbackListener, Function0 function0) {
        DeviceBindingConfig deviceBindingConfig = new DeviceBindingConfig(GJpNs6.MONEYTRANSFER_P2P.b(), "mt", "PB_MONEY_TRANSFER");
        BankMTInterface bankMTInterfaceEszJ2B0a = NUIvmoc.eszJ2B0a();
        if (bankMTInterfaceEszJ2B0a != null) {
            bankMTInterfaceEszJ2B0a.initiateDeviceBinding(this.aXYSYCVY, deviceBindingConfig, new MY3jR(function0, walletPaymentCallbackListener));
        }
    }

    public final TEyEX yxejkub(SendMoneyV2 sendMoneyV2, O1 o10) {
        TEyEX tEyEX = new TEyEX();
        AWBQ0Hz aWBQ0Hz = new AWBQ0Hz();
        CkUmZ9 ckUmZ9 = new CkUmZ9();
        ckUmZ9.b(sendMoneyV2.getStatusMessage());
        ckUmZ9.a(sendMoneyV2.getStatusCode());
        ckUmZ9.c(sendMoneyV2.getStatus());
        aWBQ0Hz.a(ckUmZ9);
        Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9();
        jg4Z0Io9.a("INR");
        jg4Z0Io9.b(sendMoneyV2.getResponse().getBankTransactionId());
        String status = sendMoneyV2.getStatus();
        Intrinsics.checkNotNullExpressionValue(status, "getStatus(...)");
        jg4Z0Io9.d(eLbhX59K(status));
        jg4Z0Io9.g(sendMoneyV2.getResponse().getWalletSysTransactionID());
        jg4Z0Io9.f(String.valueOf(System.currentTimeMillis()));
        jg4Z0Io9.e(o10.eszJ2B0a());
        jg4Z0Io9.c("wallet");
        aWBQ0Hz.a(jg4Z0Io9);
        tEyEX.a(aWBQ0Hz);
        return tEyEX;
    }

    public final void zPJpxWz(O1 walletPaymentModel, WalletPaymentCallbackListener walletPaymentCallbackListener, FrameLayout frameLayout) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(walletPaymentModel, "walletPaymentModel");
        Intrinsics.checkNotNullParameter(walletPaymentCallbackListener, "walletPaymentCallbackListener");
        Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
        walletPaymentModel.q1ORKN();
        Activity activity = this.aXYSYCVY;
        if (activity == null || this.eLbhX59K == null || !(!activity.isFinishing()) || (fragment = this.eLbhX59K) == null || !fragment.isAdded()) {
            return;
        }
        this.ivfTYNl = Long.valueOf(System.currentTimeMillis());
        rJCQt16(walletPaymentModel, walletPaymentCallbackListener, frameLayout);
        if (TextUtils.isEmpty(walletPaymentModel.mK94T())) {
            return;
        }
        String strEszJ2B0a = walletPaymentModel.eszJ2B0a();
        if (strEszJ2B0a == null) {
            strEszJ2B0a = "";
        }
        if (TextUtils.isEmpty(strEszJ2B0a)) {
            return;
        }
        rjljd6i(walletPaymentModel, walletPaymentCallbackListener);
    }

    public final void qLLw0g(SendMoneyV2 sendMoneyV2, O1 o10) {
        Intent intentRJCQt16 = FjpcyPCD.eszJ2B0a.rJCQt16(this.aXYSYCVY);
        intentRJCQt16.putExtra("amount", o10.eszJ2B0a());
        intentRJCQt16.putExtra("paymentMode", "p2p");
        intentRJCQt16.putExtra(ScanNPayPaymentsConstants.KEY_PAYMENT_TYPE, "pay");
        String strUYRSwDm = o10.uYRSwDm();
        if (strUYRSwDm == null) {
            strUYRSwDm = "";
        }
        intentRJCQt16.putExtra("comment", strUYRSwDm);
        String strBsO5Vo = o10.bsO5Vo();
        if (strBsO5Vo == null) {
            strBsO5Vo = "";
        }
        intentRJCQt16.putExtra("merchant_logo", strBsO5Vo);
        intentRJCQt16.putExtra(LXsi.EVi, true);
        intentRJCQt16.putExtra(ScanNPayPaymentsConstants.KEY_IS_WALLET_TRANS, true);
        TEyEX tEyEXYxejkub = yxejkub(sendMoneyV2, o10);
        String strJAM6dcNA = o10.jAM6dcNA();
        if (strJAM6dcNA == null) {
            strJAM6dcNA = "";
        }
        intentRJCQt16.putExtra(ScanNPayPaymentsConstants.KEY_PHONE_NO, strJAM6dcNA);
        String strMTWLV = o10.mTWLV();
        if (strMTWLV == null) {
            strMTWLV = "";
        }
        intentRJCQt16.putExtra(p497q7.SFMiYa.CUST_ID, strMTWLV);
        intentRJCQt16.putExtra("key_display_color_hex", o10.dUI84());
        intentRJCQt16.putExtra(ScanNPayPaymentsConstants.KEY_BUNDLE, tEyEXYxejkub);
        Long timestamp = sendMoneyV2.getResponse().getTimestamp();
        Intrinsics.checkNotNullExpressionValue(timestamp, "getTimestamp(...)");
        intentRJCQt16.putExtra("timestamp", timestamp.longValue());
        String strOyaOvpOs = o10.oyaOvpOs();
        intentRJCQt16.putExtra("name", strOyaOvpOs != null ? strOyaOvpOs : "");
        Long txnStartTime = sendMoneyV2.getTxnStartTime();
        Intrinsics.checkNotNullExpressionValue(txnStartTime, "getTxnStartTime(...)");
        intentRJCQt16.putExtra("start_time", txnStartTime.longValue());
        intentRJCQt16.setFlags(67108864);
        if (StringsKt.equals(sendMoneyV2.getStatus(), "SUCCESS", true) && StringsKt.equals(sendMoneyV2.getStatusCode(), CJRWalletConstants.SEND_MONEY_STATUS_CODE_SUCCESS, true)) {
            intentRJCQt16.putExtra("key_status_message", sendMoneyV2.getmStatusMessage());
        } else {
            CuakH3s9 cuakH3s9 = CuakH3s9.eszJ2B0a;
            String statusCode = sendMoneyV2.getStatusCode();
            CuakH3s9.MY3jR mY3jR = CuakH3s9.MY3jR.SEND_MONEY;
            String statusMessage = sendMoneyV2.getStatusMessage();
            Intrinsics.checkNotNullExpressionValue(statusMessage, "getStatusMessage(...)");
            intentRJCQt16.putExtra("key_status_message", cuakH3s9.zDWsfFRp(statusCode, mY3jR, statusMessage));
        }
        intentRJCQt16.putExtra("ref_Id", sendMoneyV2.getResponse().getWalletSysTransactionID());
        Activity activity = this.aXYSYCVY;
        if (activity != null) {
            activity.startActivity(intentRJCQt16);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements EY5bX {
        public final /* synthetic */ WalletPaymentCallbackListener aXYSYCVY;
        public final /* synthetic */ O1 eLbhX59K;

        public RFQ3AA8(WalletPaymentCallbackListener walletPaymentCallbackListener, O1 o10) {
            this.aXYSYCVY = walletPaymentCallbackListener;
            this.eLbhX59K = o10;
        }

        @Override // com.paytmbank.bankmt.EY5bX
        public void a() {
            this.aXYSYCVY.onWalletPaymentDoneForInvokeFlow();
        }

        @Override // com.paytmbank.bankmt.EY5bX
        public void onMoneySent(PBNetworkDataModel pBNetworkDataModel) {
            RiskInformationController.aXYSYCVY().eszJ2B0a();
            if (pBNetworkDataModel == null) {
                I1KGSb0S.this.eszJ2B0a.sMxPLer("error_thrown");
                this.aXYSYCVY.onPaymentFailure();
            }
            if (pBNetworkDataModel instanceof SendMoneyV2) {
                I1KGSb0S.this.eszJ2B0a.sMxPLer("proceeded_next_screen");
                SendMoneyV2 sendMoneyV2 = (SendMoneyV2) pBNetworkDataModel;
                sendMoneyV2.getStatusMessage();
                if (sendMoneyV2.getResponse() == null) {
                    I1KGSb0S.this.eszJ2B0a.sMxPLer("error_thrown");
                    this.aXYSYCVY.onPaymentFailure();
                    Toast.makeText(I1KGSb0S.this.aXYSYCVY, "Invalid Response! Something went wrong..", 0).show();
                } else {
                    I1KGSb0S.this.qLLw0g(sendMoneyV2, this.eLbhX59K);
                    this.aXYSYCVY.onPaymentSuccess();
                    Activity activity = I1KGSb0S.this.aXYSYCVY;
                    if (activity != null) {
                        activity.finish();
                    }
                }
            }
        }

        @Override // com.paytmbank.bankmt.EY5bX
        public void onSendMoneyRequestComplete() {
        }

        @Override // com.paytmbank.bankmt.EY5bX
        public void onSendMoneyRequestStart() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PBServiceListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Function0 f1216b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ WalletPaymentCallbackListener f1217c;

        public MY3jR(Function0 function0, WalletPaymentCallbackListener walletPaymentCallbackListener) {
            this.f1216b = function0;
            this.f1217c = walletPaymentCallbackListener;
        }

        @Override // com.paytmbank.bankmt.mtwallet.models.PBServiceListener
        public void onDeviceBindingSuccess() {
            I1KGSb0S.this.eszJ2B0a.rjljd6i("success");
            this.f1216b.invoke();
        }

        @Override // com.paytmbank.bankmt.mtwallet.models.PBServiceListener
        public void onFailure(boolean z10, String str, PBNetworkCustomError pBNetworkCustomError) {
            if (pBNetworkCustomError != null) {
                pBNetworkCustomError.getMessage();
            }
            this.f1217c.onPaymentFailure();
            if (z10) {
                I1KGSb0S.this.eszJ2B0a.rjljd6i("screen_dismissed");
            }
            if (str == null && pBNetworkCustomError == null) {
                return;
            }
            I1KGSb0S.this.eszJ2B0a.rjljd6i("error_thrown");
        }

        @Override // com.paytmbank.bankmt.mtwallet.models.PBServiceListener
        public void onPasscodeSuccess(String str) {
        }
    }
}
