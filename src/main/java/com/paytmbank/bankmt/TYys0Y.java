package com.paytmbank.bankmt;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.google.gson.Gson;
import com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface;
import com.paytmbank.bankmt.moneytransfer.ppsNew.MTCommManager;
import com.paytmbank.bankmt.mtnetwork.SendMoneyErrorModel;
import com.paytmbank.bankmt.mtwallet.helper.AddMoneyHelperListener;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.utilitycommon.common.model.SendMoneyRequestModel;
import com.paytmbank.walletnew.utilitycommon.common.model.SendMoneyV2;
import com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import com.paytmbank.walletnew.walletforMT.WalletAPIManager;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.p2p.WalletPaymentCallbackListener;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class TYys0Y implements AddMoneyHelperListener {
    public static final MY3jR c1pvtY = new MY3jR(null);
    public EY5bX aXYSYCVY;
    public Activity eszJ2B0a;
    public p497q7.JmXmcSi ivfTYNl;
    public String jAM6dcNA;
    public String mTWLV;
    public Long n84TFkA9;
    public String oyaOvpOs;
    public String rJCQt16;
    public boolean rjljd6i;
    public String rtsRj;
    public boolean sMxPLer;
    public String uYRSwDm;
    public String yxejkub;
    public boolean zPJpxWz;
    public String eLbhX59K = zkhTrzmEWKTQ.CUJhkL;
    public final Bundle zDWsfFRp = new Bundle();
    public boolean osx7Pl0E = true;
    public long dUI84 = System.currentTimeMillis();
    public FOuNY oZ7qYn = FOuNY.BALANCE_SUFFICIENT;
    public PBCommonNetworkCall.VerticalId qLLw0g = PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER;
    public String q1ORKN = "0";
    public String uTIfLNK0 = "0";
    public U080F bsO5Vo = new U080F(false, null, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements WalletMTCallBack {
        public final /* synthetic */ boolean aXYSYCVY;
        public final /* synthetic */ WalletPaymentCallbackListener eLbhX59K;

        public AAnYcst(boolean z10, WalletPaymentCallbackListener walletPaymentCallbackListener) {
            this.aXYSYCVY = z10;
            this.eLbhX59K = walletPaymentCallbackListener;
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            TYys0Y.this.oZ7qYn(pBNetworkCustomError, this.eLbhX59K);
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            Intrinsics.checkNotNull(pBNetworkDataModel, "null cannot be cast to non-null type com.paytmbank.walletnew.utilitycommon.common.model.SendMoneyV2");
            TYys0Y.this.yxejkub(this.aXYSYCVY, (SendMoneyV2) pBNetworkDataModel, this.eLbhX59K);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public static final void ivfTYNl(TYys0Y tYys0Y, View view) {
        Activity activity;
        Activity activity2;
        Intent intent;
        p497q7.JmXmcSi jmXmcSi = tYys0Y.ivfTYNl;
        if (jmXmcSi != null) {
            jmXmcSi.dismiss();
        }
        Activity activity3 = tYys0Y.eszJ2B0a;
        if ((activity3 == null || (intent = activity3.getIntent()) == null || !intent.hasExtra(ScanNPayPaymentsConstants.PAYMENT_MODE)) && (activity = tYys0Y.eszJ2B0a) != null && (!activity.isFinishing()) && (activity2 = tYys0Y.eszJ2B0a) != null) {
            activity2.finish();
        }
    }

    public static final void osx7Pl0E(TYys0Y tYys0Y, WalletPaymentCallbackListener walletPaymentCallbackListener, View view) {
        p497q7.JmXmcSi jmXmcSi = tYys0Y.ivfTYNl;
        if (jmXmcSi != null) {
            jmXmcSi.dismiss();
        }
        tYys0Y.sMxPLer("error_thrown");
        walletPaymentCallbackListener.onPaymentFailure();
    }

    public static final void rtsRj(TYys0Y tYys0Y, View view) {
        p497q7.JmXmcSi jmXmcSi = tYys0Y.ivfTYNl;
        if (jmXmcSi != null) {
            jmXmcSi.dismiss();
        }
    }

    public static final void uTIfLNK0(p497q7.JmXmcSi jmXmcSi, View view) {
        jmXmcSi.dismiss();
    }

    public final void aXYSYCVY(long j10) {
        this.dUI84 = j10;
    }

    public final String bsO5Vo() {
        return this.rjljd6i ? "2fa_eligible" : "2fa_not_eligible";
    }

    public final void eLbhX59K(Activity activity, String operationType, EY5bX eY5bX) {
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        this.eszJ2B0a = activity;
        this.aXYSYCVY = eY5bX;
        if (TextUtils.isEmpty(operationType)) {
            return;
        }
        this.eLbhX59K = operationType;
    }

    public final String eszJ2B0a() {
        FOuNY fOuNY = this.oZ7qYn;
        if (fOuNY == FOuNY.BALANCE_SUFFICIENT) {
            return "balance_sufficient";
        }
        return fOuNY == FOuNY.BALANCE_IN_SUFFICIENT ? "balance_insufficient" : "NA";
    }

    public final String jAM6dcNA() {
        return this.zPJpxWz ? "user_password_set" : "user_password_not_set";
    }

    public final void mTWLV(boolean z10, String str, WalletPaymentCallbackListener walletPaymentCallbackListener) {
        Activity activity = this.eszJ2B0a;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            sMxPLer("error_thrown");
            walletPaymentCallbackListener.onPaymentFailure();
            BankMTInterface mTCommunicator = MTCommManager.getMTCommunicator();
            if (mTCommunicator != null) {
                mTCommunicator.showSessionTimeoutAlert(this.eszJ2B0a);
                return;
            }
            return;
        }
        WalletAPIManager walletAPIManager = WalletAPIManager.INSTANCE;
        Activity activity2 = this.eszJ2B0a;
        Intrinsics.checkNotNull(activity2);
        boolean zELbhX59K = this.bsO5Vo.eLbhX59K();
        String strAXYSYCVY = this.bsO5Vo.aXYSYCVY();
        String strEszJ2B0a = this.bsO5Vo.eszJ2B0a();
        String str2 = this.q1ORKN;
        String str3 = this.uTIfLNK0;
        String str4 = this.mTWLV;
        String str5 = this.yxejkub;
        String str6 = this.uYRSwDm;
        if (str6 == null) {
            str6 = "";
        }
        String str7 = this.rJCQt16;
        String str8 = str7 == null ? "" : str7;
        String str9 = this.jAM6dcNA;
        walletAPIManager.sendMoneyP2P(activity2, new SendMoneyRequestModel(str, zELbhX59K, strAXYSYCVY, strEszJ2B0a, str2, str3, str4, str5, str6, "", str8, str9 == null ? "" : str9, this.sMxPLer, "", this.qLLw0g), new AAnYcst(z10, walletPaymentCallbackListener), walletPaymentCallbackListener);
    }

    public final void n84TFkA9(boolean z10) {
        this.zPJpxWz = z10;
    }

    public final void oZ7qYn(PBNetworkCustomError pBNetworkCustomError, WalletPaymentCallbackListener walletPaymentCallbackListener) {
        Resources resources;
        Resources resources2;
        Resources resources3;
        Resources resources4;
        Resources resources5;
        Resources resources6;
        Resources resources7;
        Resources resources8;
        BankMTInterface mTCommunicator;
        Resources resources9;
        Resources resources10;
        Intrinsics.checkNotNullParameter(walletPaymentCallbackListener, "walletPaymentCallbackListener");
        Activity activity = this.eszJ2B0a;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        walletPaymentCallbackListener.onPaymentFailure();
        String string = null;
        try {
            if (pBNetworkCustomError == null) {
                Activity activity2 = this.eszJ2B0a;
                String str = ((activity2 == null || (resources2 = activity2.getResources()) == null) ? null : resources2.getString(Kuh1mAB7.bank_mt_network_error_message)) + " " + ((String) null);
                Activity activity3 = this.eszJ2B0a;
                if (activity3 != null && (resources = activity3.getResources()) != null) {
                    string = resources.getString(Kuh1mAB7.bank_mt_network_error_heading);
                }
                p497q7.Lx1jI.iu8f9oI(activity3, string, str);
                return;
            }
            if (PBNetworkCustomError.ErrorType.NoConnectionError == pBNetworkCustomError.getErrorType() || PBNetworkCustomError.ErrorType.TimeOutError == pBNetworkCustomError.getErrorType()) {
                EY5bX eY5bX = this.aXYSYCVY;
                if (eY5bX != null) {
                    eY5bX.onMoneySent(null);
                    PBNetworkResponse pBNetworkResponse = pBNetworkCustomError.networkResponse;
                    if ((pBNetworkResponse == null || pBNetworkResponse.statusCode != -1) && pBNetworkCustomError.getStatusCode() != -1) {
                        String alertMessage = pBNetworkCustomError.getAlertMessage();
                        if (alertMessage == null) {
                            Activity activity4 = this.eszJ2B0a;
                            alertMessage = (activity4 == null || (resources3 = activity4.getResources()) == null) ? null : resources3.getString(KOcix7AQ.network_error_message);
                        }
                        String alertTitle = pBNetworkCustomError.getAlertTitle();
                        if (alertTitle == null) {
                            alertTitle = "Something went wrong";
                        }
                        p497q7.Lx1jI.iu8f9oI(this.eszJ2B0a, alertTitle, alertMessage);
                    } else {
                        Activity activity5 = this.eszJ2B0a;
                        String string2 = (activity5 == null || (resources5 = activity5.getResources()) == null) ? null : resources5.getString(KOcix7AQ.network_error_message);
                        Activity activity6 = this.eszJ2B0a;
                        p497q7.Lx1jI.iu8f9oI(activity6, (activity6 == null || (resources4 = activity6.getResources()) == null) ? null : resources4.getString(KOcix7AQ.network_error_heading), string2);
                    }
                }
            }
            if (pBNetworkCustomError.getStatusCode() == 410 || pBNetworkCustomError.getStatusCode() == 401 || pBNetworkCustomError.getStatusCode() == 403) {
                p497q7.Lx1jI.iu8f9oI(this.eszJ2B0a, pBNetworkCustomError.getAlertTitle(), pBNetworkCustomError.getAlertMessage());
            }
            if (pBNetworkCustomError.getStatusCode() != 408) {
                if (pBNetworkCustomError.getMessage() == null || (mTCommunicator = MTCommManager.getMTCommunicator()) == null || !(!mTCommunicator.checkErrorCode(this.eszJ2B0a, pBNetworkCustomError))) {
                    return;
                }
                if (pBNetworkCustomError.getMessage() != null && StringsKt.equals(pBNetworkCustomError.getMessage(), "parsing_error", true)) {
                    Activity activity7 = this.eszJ2B0a;
                    String url = pBNetworkCustomError.getUrl();
                    int statusCode = pBNetworkCustomError.getStatusCode();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(statusCode);
                    p497q7.Lx1jI.dalcauvV(activity7, url, sb2.toString());
                    return;
                }
                Activity activity8 = this.eszJ2B0a;
                String string3 = (activity8 == null || (resources10 = activity8.getResources()) == null) ? null : resources10.getString(Kuh1mAB7.bank_mt_network_error_message);
                String str2 = string3 + " " + pBNetworkCustomError.getUrl();
                Activity activity9 = this.eszJ2B0a;
                if (activity9 != null && (resources9 = activity9.getResources()) != null) {
                    string = resources9.getString(Kuh1mAB7.bank_mt_network_error_heading);
                }
                p497q7.Lx1jI.iu8f9oI(activity9, string, str2);
                return;
            }
            try {
                byte[] bArr = pBNetworkCustomError.networkResponse.data;
                if (bArr == null) {
                    bArr = new byte[0];
                }
                Charset UTF_8 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                SendMoneyErrorModel sendMoneyErrorModel = (SendMoneyErrorModel) new Gson().fromJson(new String(bArr, UTF_8), SendMoneyErrorModel.class);
                if (sendMoneyErrorModel != null) {
                    String statusMessage = sendMoneyErrorModel.getStatusMessage();
                    String string4 = statusMessage != null ? StringsKt.trim((CharSequence) statusMessage).toString() : null;
                    if (string4 != null && string4.length() != 0) {
                        Activity activity10 = this.eszJ2B0a;
                        if (activity10 != null && (resources8 = activity10.getResources()) != null) {
                            string = resources8.getString(KOcix7AQ.network_error_heading);
                        }
                        p497q7.Lx1jI.iu8f9oI(activity10, string, sendMoneyErrorModel.getStatusMessage());
                        return;
                    }
                    Activity activity11 = this.eszJ2B0a;
                    String string5 = (activity11 == null || (resources7 = activity11.getResources()) == null) ? null : resources7.getString(KOcix7AQ.network_error_message);
                    Activity activity12 = this.eszJ2B0a;
                    if (activity12 != null && (resources6 = activity12.getResources()) != null) {
                        string = resources6.getString(KOcix7AQ.network_error_heading);
                    }
                    p497q7.Lx1jI.iu8f9oI(activity12, string, string5);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        } catch (Exception e11) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e11.toString();
            }
        }
    }

    @Override // com.paytmbank.bankmt.mtwallet.helper.AddMoneyHelperListener
    public void onAddMoneyInvalidAmountEntered(String error) {
        Activity activity;
        Intrinsics.checkNotNullParameter(error, "error");
        if (TextUtils.isEmpty(error) || (activity = this.eszJ2B0a) == null || !(!activity.isFinishing())) {
            return;
        }
        FjpcyPCD fjpcyPCD = FjpcyPCD.eszJ2B0a;
        Activity activity2 = this.eszJ2B0a;
        fjpcyPCD.oZ7qYn(activity2, activity2 != null ? activity2.getString(Kuh1mAB7.bank_mt_error) : null, error);
    }

    @Override // com.paytmbank.bankmt.mtwallet.helper.AddMoneyHelperListener
    public void onAddMoneyRequestComplete() {
        EY5bX eY5bX = this.aXYSYCVY;
        if (eY5bX != null) {
            eY5bX.onSendMoneyRequestComplete();
        }
    }

    @Override // com.paytmbank.bankmt.mtwallet.helper.AddMoneyHelperListener
    public void onAddMoneyRequestStart() {
        EY5bX eY5bX = this.aXYSYCVY;
        if (eY5bX != null) {
            eY5bX.onSendMoneyRequestStart();
        }
    }

    @Override // com.paytmbank.bankmt.mtwallet.helper.AddMoneyHelperListener
    public void onAddMoneyVerifyResponse(String appliedPromoCode) {
        Intrinsics.checkNotNullParameter(appliedPromoCode, "appliedPromoCode");
    }

    public final void oyaOvpOs(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.eszJ2B0a != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(type);
            BankMTInterface mTCommunicator = MTCommManager.getMTCommunicator();
            if (mTCommunicator != null) {
                mTCommunicator.sendNewCustomGTMEventsWithMultipleLabel(this.eszJ2B0a, "wallet_p2p", "oauth_token_status", arrayList, NUIvmoc.zDWsfFRp(this.dUI84), "mt amount", "PB_MONEY_TRANSFER");
            }
        }
    }

    public final void q1ORKN(String str, String str2, String str3, String str4, String str5, String mIsToVerify, String mIsLimitApplicable, String str6, Long l10, U080F twoFaWalletRequestModel, boolean z10) {
        Intrinsics.checkNotNullParameter(mIsToVerify, "mIsToVerify");
        Intrinsics.checkNotNullParameter(mIsLimitApplicable, "mIsLimitApplicable");
        Intrinsics.checkNotNullParameter(twoFaWalletRequestModel, "twoFaWalletRequestModel");
        this.uYRSwDm = str;
        this.yxejkub = str2;
        this.mTWLV = str3;
        this.rJCQt16 = str4;
        this.jAM6dcNA = str5;
        this.q1ORKN = mIsToVerify;
        this.uTIfLNK0 = mIsLimitApplicable;
        this.rtsRj = str6;
        this.oyaOvpOs = this.oyaOvpOs;
        this.n84TFkA9 = l10;
        this.bsO5Vo = twoFaWalletRequestModel;
        this.sMxPLer = z10;
    }

    public final void qLLw0g(String str, String str2, View.OnClickListener onClickListener) {
        Resources resources;
        p497q7.JmXmcSi jmXmcSi = new p497q7.JmXmcSi(this.eszJ2B0a);
        this.ivfTYNl = jmXmcSi;
        jmXmcSi.setTitle(str);
        p497q7.JmXmcSi jmXmcSi2 = this.ivfTYNl;
        if (jmXmcSi2 != null) {
            jmXmcSi2.zDWsfFRp(str2);
        }
        p497q7.JmXmcSi jmXmcSi3 = this.ivfTYNl;
        if (jmXmcSi3 != null) {
            Activity activity = this.eszJ2B0a;
            jmXmcSi3.eLbhX59K(-3, (activity == null || (resources = activity.getResources()) == null) ? null : resources.getString(Kuh1mAB7.f1269ok), onClickListener);
        }
        p497q7.JmXmcSi jmXmcSi4 = this.ivfTYNl;
        if (jmXmcSi4 != null) {
            jmXmcSi4.setCancelable(true);
        }
        p497q7.JmXmcSi jmXmcSi5 = this.ivfTYNl;
        if (jmXmcSi5 != null) {
            jmXmcSi5.show();
        }
    }

    public final void rJCQt16(boolean z10, WalletPaymentCallbackListener walletPaymentCallbackListener) {
        String bankToken;
        Intrinsics.checkNotNullParameter(walletPaymentCallbackListener, "walletPaymentCallbackListener");
        Activity activity = this.eszJ2B0a;
        if (activity == null || activity.isFinishing() || !p497q7.Lx1jI.eGN7m5(this.eszJ2B0a)) {
            return;
        }
        BankMTInterface mTCommunicator = MTCommManager.getMTCommunicator();
        if (mTCommunicator == null || (bankToken = mTCommunicator.getBankToken()) == null) {
            bankToken = "";
        }
        if (!TextUtils.isEmpty(bankToken)) {
            mTWLV(z10, bankToken, walletPaymentCallbackListener);
            return;
        }
        BankMTInterface mTCommunicator2 = MTCommManager.getMTCommunicator();
        if (mTCommunicator2 != null) {
            mTCommunicator2.showSessionTimeoutAlert(this.eszJ2B0a);
        }
    }

    public final void rjljd6i(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.eszJ2B0a != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(type);
            arrayList.add(bsO5Vo());
            BankMTInterface mTCommunicator = MTCommManager.getMTCommunicator();
            if (mTCommunicator != null) {
                mTCommunicator.sendNewCustomGTMEventsWithMultipleLabel(this.eszJ2B0a, "wallet_p2p", SDKConstants.DEVICE_BINDING_UI_LOGGER_EVENT, arrayList, null, "mt", "PB_MONEY_TRANSFER");
            }
        }
    }

    public final void sMxPLer(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.eszJ2B0a != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(type);
            arrayList.add(eszJ2B0a());
            arrayList.add(bsO5Vo());
            arrayList.add(jAM6dcNA());
            arrayList.add("");
            arrayList.add("");
            BankMTInterface mTCommunicator = MTCommManager.getMTCommunicator();
            if (mTCommunicator != null) {
                mTCommunicator.sendNewCustomGTMEventsWithMultipleLabel(this.eszJ2B0a, "wallet_p2p", "pay_cta_clicked_wallet_txn", arrayList, null, "mt", "PB_MONEY_TRANSFER");
            }
        }
    }

    public final void uYRSwDm(boolean z10) {
        this.rjljd6i = z10;
    }

    public final void yxejkub(boolean z10, SendMoneyV2 sendMoneyV2, final WalletPaymentCallbackListener walletPaymentCallbackListener) {
        Activity activity;
        Activity activity2 = this.eszJ2B0a;
        if (activity2 == null || activity2.isFinishing()) {
            return;
        }
        if ((sendMoneyV2 != null ? sendMoneyV2.getStatusCode() : null) != null) {
            String heading = (sendMoneyV2.getResponse() == null || sendMoneyV2.getResponse().getHeading() == null) ? "" : sendMoneyV2.getResponse().getHeading();
            String statusMessage = sendMoneyV2.getStatusMessage() != null ? sendMoneyV2.getStatusMessage() : "";
            String status = sendMoneyV2.getStatus() != null ? sendMoneyV2.getStatus() : "";
            String statusCode = sendMoneyV2.getStatusCode() != null ? sendMoneyV2.getStatusCode() : "";
            if (sendMoneyV2.getResponse() != null) {
                sendMoneyV2.getResponse().getState();
            }
            this.zDWsfFRp.putString(ScanNPayPaymentsConstants.UNI_P2P_LANDING_INTENT_EXTRA_THEME, this.oyaOvpOs);
            Long l10 = this.n84TFkA9;
            if (l10 != null) {
                Bundle bundle = this.zDWsfFRp;
                Intrinsics.checkNotNull(l10);
                bundle.putLong("uni_p2p_landing_intent_extra_time_taken", l10.longValue());
            }
            try {
                if (sendMoneyV2.getResponse() != null && sendMoneyV2.getResponse().getwalletSysTransactionID() != null) {
                    String str = sendMoneyV2.getResponse().getwalletSysTransactionID();
                    Intrinsics.checkNotNullExpressionValue(str, "getwalletSysTransactionID(...)");
                    this.zDWsfFRp.putString(ScanNPayPaymentsConstants.RESULT_DATA, str);
                }
                if (sendMoneyV2.getStatusMessage() != null) {
                    this.zDWsfFRp.putString(ScanNPayPaymentsConstants.RESULT_DATA_MESSAGE, sendMoneyV2.getStatusMessage());
                }
                if (sendMoneyV2.getResponse() != null && sendMoneyV2.getResponse().getHeading() != null) {
                    this.zDWsfFRp.putString(ScanNPayPaymentsConstants.RESULT_DATA__RESPONSE_TITLE, sendMoneyV2.getResponse().getHeading());
                }
            } catch (Exception e10) {
                e10.toString();
            }
            if (StringsKt.equals(status, "SUCCESS", true) && StringsKt.equals(statusCode, CJRWalletConstants.SEND_MONEY_STATUS_CODE_SUCCESS, true)) {
                if (sendMoneyV2.getmResponse() != null && sendMoneyV2.getmResponse() != null) {
                    EY5bX eY5bX = this.aXYSYCVY;
                    if (eY5bX != null) {
                        eY5bX.onMoneySent(sendMoneyV2);
                        return;
                    }
                    return;
                }
                if (z10) {
                    EY5bX eY5bX2 = this.aXYSYCVY;
                    if (eY5bX2 != null) {
                        eY5bX2.a();
                    }
                    this.zDWsfFRp.putSerializable(ScanNPayPaymentsConstants.POST_PAYMENT_SCREEN_DATA, sendMoneyV2);
                    return;
                }
                EY5bX eY5bX3 = this.aXYSYCVY;
                if (eY5bX3 != null) {
                    eY5bX3.onMoneySent(sendMoneyV2);
                    return;
                }
                return;
            }
            if (StringsKt.equals(status, "FAILURE", true)) {
                if (z10) {
                    EY5bX eY5bX4 = this.aXYSYCVY;
                    if (eY5bX4 != null) {
                        eY5bX4.a();
                    }
                    this.zDWsfFRp.putSerializable(ScanNPayPaymentsConstants.POST_PAYMENT_SCREEN_DATA, sendMoneyV2);
                    return;
                }
                EY5bX eY5bX5 = this.aXYSYCVY;
                if (eY5bX5 != null) {
                    eY5bX5.onMoneySent(sendMoneyV2);
                    return;
                }
                return;
            }
            if (!StringsKt.equals(status, "PENDING", true)) {
                if (StringsKt.equals(status, "CONSENT", true)) {
                    zPJpxWz(heading, statusMessage);
                    return;
                } else {
                    qLLw0g(heading, statusMessage, new View.OnClickListener() { // from class: com.paytmbank.bankmt.XHtY1tQ
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            TYys0Y.rtsRj(this.njNibPNp, view);
                        }
                    });
                    return;
                }
            }
            if (z10) {
                EY5bX eY5bX6 = this.aXYSYCVY;
                if (eY5bX6 != null) {
                    eY5bX6.a();
                }
                this.zDWsfFRp.putSerializable(ScanNPayPaymentsConstants.POST_PAYMENT_SCREEN_DATA, sendMoneyV2);
                return;
            }
            if (StringsKt.equals(statusCode, CJRWalletConstants.SEND_MONEY_STATUS_CODE_OTP, true)) {
                return;
            }
            if (StringsKt.equals(statusCode, CJRWalletConstants.SEND_MONEY_STATUS_CODE_CONSENT_SUCCESS, true)) {
                qLLw0g(heading, statusMessage, new View.OnClickListener() { // from class: com.paytmbank.bankmt.WEiZIW
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        TYys0Y.ivfTYNl(this.njNibPNp, view);
                    }
                });
                return;
            }
            BankMTInterface mTCommunicator = MTCommManager.getMTCommunicator();
            if (mTCommunicator == null || !mTCommunicator.instanceOfTransferToBank(this.eszJ2B0a) || (activity = this.eszJ2B0a) == null || !(!activity.isFinishing())) {
                qLLw0g(heading, statusMessage, new View.OnClickListener() { // from class: com.paytmbank.bankmt.JmDWKvbs
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        TYys0Y.osx7Pl0E(this.njNibPNp, walletPaymentCallbackListener, view);
                    }
                });
                return;
            }
            EY5bX eY5bX7 = this.aXYSYCVY;
            if (eY5bX7 != null) {
                eY5bX7.onMoneySent(sendMoneyV2);
            }
        }
    }

    public final void zDWsfFRp(FOuNY walletBalanceSufficientGA) {
        Intrinsics.checkNotNullParameter(walletBalanceSufficientGA, "walletBalanceSufficientGA");
        this.oZ7qYn = walletBalanceSufficientGA;
    }

    public final void zPJpxWz(String str, String str2) {
        Resources resources;
        Activity activity = this.eszJ2B0a;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        final p497q7.JmXmcSi jmXmcSi = new p497q7.JmXmcSi(this.eszJ2B0a);
        Activity activity2 = this.eszJ2B0a;
        String string = null;
        jmXmcSi.setTitle(activity2 != null ? activity2.getString(Kuh1mAB7.bank_mt_unverified_wallet_title) : null);
        Activity activity3 = this.eszJ2B0a;
        jmXmcSi.zDWsfFRp(activity3 != null ? activity3.getString(Kuh1mAB7.bank_mt_unverified_wallet_message) : null);
        Activity activity4 = this.eszJ2B0a;
        if (activity4 != null && (resources = activity4.getResources()) != null) {
            string = resources.getString(Kuh1mAB7.bank_mt_i_understand);
        }
        jmXmcSi.eLbhX59K(-3, string, new View.OnClickListener() { // from class: com.paytmbank.bankmt.ZwLPSrZ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TYys0Y.uTIfLNK0(jmXmcSi, view);
            }
        });
        jmXmcSi.setCancelable(true);
        jmXmcSi.show();
    }
}
