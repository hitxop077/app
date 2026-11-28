package com.paytmbank.walletnew.utilitycommon;

import Ac.HicDZW;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.PBCommonNetworkCallBuilder;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.CLofV;
import com.paytmbank.walletnew.DbVfpSJ;
import com.paytmbank.walletnew.GNtmR;
import com.paytmbank.walletnew.GU39Hcg;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.KUMoJVd;
import com.paytmbank.walletnew.Ln4GY;
import com.paytmbank.walletnew.NTSBUX;
import com.paytmbank.walletnew.R19Com;
import com.paytmbank.walletnew.TeLT1;
import com.paytmbank.walletnew.Wgo6ZTRg;
import com.paytmbank.walletnew.coreModel.PBPGTokenList;
import com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener;
import com.paytmbank.walletnew.p2b.listener.P2bHelperListener;
import com.paytmbank.walletnew.p2b.listener.TwoFADeviceBindingListener;
import com.paytmbank.walletnew.p2b.view.activity.SendMoneyToBankActivity;
import easypay.manager.Constants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.wallet.TwoFADetails;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.AliKj1I;
import p497q7.Bv3FS;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p497q7.VVpVRy;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 U2\u00020\u0001:\u0001UB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u00062\n\u0010\u000b\u001a\u00060\tj\u0002`\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\bJw\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0081\u0001\u0010$\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u00042\b\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010#\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u001d¢\u0006\u0004\b'\u0010(J#\u0010+\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010\u00042\b\u0010*\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b+\u0010,J\u0019\u0010.\u001a\u00020\u00062\b\u0010-\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b.\u0010\bJ\u000f\u0010/\u001a\u00020\u0006H\u0014¢\u0006\u0004\b/\u0010\u0003J\u001f\u00103\u001a\u00020\u00062\u000e\u00102\u001a\n\u0018\u000100j\u0004\u0018\u0001`1H\u0014¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0006H\u0014¢\u0006\u0004\b5\u0010\u0003J\u001f\u00109\u001a\u00020\u00062\u000e\u00108\u001a\n\u0018\u000106j\u0004\u0018\u0001`7H\u0016¢\u0006\u0004\b9\u0010:R\u0018\u0010;\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010=\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010<R\u0018\u0010>\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010<R\u0018\u0010B\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010<R\u0018\u0010C\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010<R\u0018\u0010D\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010<R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010ER\u0016\u0010F\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010ER\u001c\u0010H\u001a\n G*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010<R\u0016\u0010I\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010<R\u0018\u0010J\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010<R\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010P\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bR\u0010S¨\u0006V"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/P2BHelper;", "Lcom/paytmbank/walletnew/utilitycommon/RFQ3AA8;", "<init>", "()V", "", "walletSsoToken", "", "sendMoneyToBankApiCall", "(Ljava/lang/String;)V", "Lcom/paytmbank/walletnew/coreModel/PBPGTokenList;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRPGTokenList;", "tokenList", "handlePGTokenRequest", "(Lcom/paytmbank/walletnew/coreModel/PBPGTokenList;)V", "bankAccount", "sendMoneyImpsCallV2", SDKConstants.PASSCODE_TOKEN, "handlePasscodeSuccess", "Landroidx/fragment/app/FragmentActivity;", "activity", "nickName", "senderName", Constants.EVENTS_BANK_NAME, "ifscCode", "bankAccountNo", "contactNo", "amount", "comment", "netComission", "", "isWalletSelected", "sendMoney", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", SFMiYa.EXTRA_INTENT_ORDER_ID, "netCommission", "paymentCancelled", "sendMoneyOnPaymentSuccess", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "doAdd", "doAddBeneficiaryForIMPS", "(Z)V", "title", "message", "showInsufficientBalanceDialog", "(Ljava/lang/String;Ljava/lang/String;)V", "addmoneyTxnId", "onAddMoneyPaymentSuccess", "addMoney", "Lcom/paytmbank/walletnew/Ln4GY;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRSendMoney;", "sendMoneyObj", "openAddBeneficiary", "(Lcom/paytmbank/walletnew/Ln4GY;)V", "onConsentGiven", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "dataModel", "onResponse", "(Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;)V", "mNickName", "Ljava/lang/String;", "mSenderName", "mBankName", "mIfscCode", "mBankAccountNo", "mContactNo", "mSendMoneyAmount", "mComment", "mNetComission", "Z", "mDoAddBeneficiary", "kotlin.jvm.PlatformType", RkpDetection.RKP_TAG, UtilsConstants.WALLET_BALANCE, "walletSSOToken", "Lcom/paytmbank/walletnew/TeLT1;", "p2B2FARequestModel", "Lcom/paytmbank/walletnew/TeLT1;", "getCustomerProductList", "()Lkotlin/Unit;", "customerProductList", "Landroid/os/Bundle;", "getDeviceBindingConfigDetails", "()Landroid/os/Bundle;", "deviceBindingConfigDetails", "Companion", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class P2BHelper extends com.paytmbank.walletnew.utilitycommon.RFQ3AA8 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean isWalletSelected;
    private String mBankAccountNo;
    private String mBankName;
    private String mComment;
    private String mContactNo;
    private String mIfscCode;
    private String mNetComission;
    private String mNickName;
    private String mSendMoneyAmount;
    private String mSenderName;
    private TeLT1 p2B2FARequestModel;
    private String walletSSOToken;
    private boolean mDoAddBeneficiary = true;
    private final String TAG = P2BHelper.class.getName();
    private String walletBalance = "";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/P2BHelper$Companion;", "", "<init>", "()V", "getWalletStyleProgressDialog", "Landroid/app/Dialog;", "activity", "Landroid/app/Activity;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Dialog getWalletStyleProgressDialog(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return com.paytmbank.walletnew.utilitycommon.RFQ3AA8.Companion.eszJ2B0a(activity);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements PBNetworkCommonApiListener {
        public LNd998w() {
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            P2BHelper.this.onErrorResponse(pBNetworkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel response) {
            Intrinsics.checkNotNullParameter(response, "response");
            P2BHelper.this.onResponse(response);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PBNetworkCommonApiListener {
        public MY3jR() {
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            P2BHelper.this.onErrorResponse(pBNetworkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel response) {
            Intrinsics.checkNotNullParameter(response, "response");
            P2BHelper.this.onResponse(response);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements PBNetworkCommonApiListener {
        public N1vNRFSd() {
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            P2BHelper.this.onErrorResponse(pBNetworkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel response) {
            Intrinsics.checkNotNullParameter(response, "response");
            P2BHelper.this.onResponse(response);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements PBNetworkCommonApiListener {
        public final /* synthetic */ boolean vo5p9AUA;

        public RFQ3AA8(boolean z10) {
            this.vo5p9AUA = z10;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            P2BHelper.this.onVolleyError(pBNetworkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel response) {
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                if (P2BHelper.this.getMActivity() != null) {
                    Activity mActivity = P2BHelper.this.getMActivity();
                    Intrinsics.checkNotNull(mActivity);
                    if (mActivity.isFinishing()) {
                        return;
                    }
                    NTSBUX ntsbux = (NTSBUX) response;
                    if (ntsbux.a() != null) {
                        boolean z10 = true;
                        if (StringsKt.equals(ntsbux.b(), "SUCCESS", true)) {
                            Wgo6ZTRg wgo6ZTRg = Wgo6ZTRg.eszJ2B0a;
                            R19Com r19ComA = ntsbux.a();
                            Intrinsics.checkNotNullExpressionValue(r19ComA, "getResponse(...)");
                            Double dAXYSYCVY = wgo6ZTRg.aXYSYCVY(r19ComA);
                            double d10 = 0.0d;
                            double dDoubleValue = dAXYSYCVY != null ? dAXYSYCVY.doubleValue() : 0.0d;
                            P2BHelper.this.walletBalance = Double.toString(dDoubleValue);
                            String str = P2BHelper.this.mSendMoneyAmount;
                            Intrinsics.checkNotNull(str);
                            double d11 = Double.parseDouble(str);
                            P2BHelper.this.p2B2FARequestModel = new TeLT1(null, false, null, false, false, 31, null);
                            TwoFADetails twoFADetailsC = ntsbux.a().c();
                            Intrinsics.checkNotNullExpressionValue(twoFADetailsC, "getTwoFaDetails(...)");
                            TeLT1 teLT1 = P2BHelper.this.p2B2FARequestModel;
                            if (teLT1 != null) {
                                teLT1.osx7Pl0E(twoFADetailsC.isPassCodeExist() == Boolean.TRUE);
                            }
                            TeLT1 teLT2 = P2BHelper.this.p2B2FARequestModel;
                            if (teLT2 != null) {
                                teLT2.dUI84(twoFADetailsC.getTwoFaEnabled() == Boolean.TRUE);
                            }
                            try {
                                String amount = twoFADetailsC.getAmount();
                                if (amount != null) {
                                    d10 = Double.parseDouble(amount);
                                }
                            } catch (Exception e10) {
                                HicDZW.zDWsfFRp(e10);
                            }
                            TeLT1 teLT3 = P2BHelper.this.p2B2FARequestModel;
                            if (teLT3 != null) {
                                if (twoFADetailsC.getTwoFaEnabled() != Boolean.TRUE || Double.compare(d11, d10) <= 0) {
                                    z10 = false;
                                }
                                teLT3.eLbhX59K(z10);
                            }
                            if (TextUtils.isEmpty(P2BHelper.this.walletBalance)) {
                                P2BHelper.this.getWalletSSotoken();
                                return;
                            }
                            if (d11 <= dDoubleValue || !this.vo5p9AUA) {
                                P2BHelper.this.getWalletSSotoken();
                                return;
                            }
                            TeLT1 teLT4 = P2BHelper.this.p2B2FARequestModel;
                            if (teLT4 != null) {
                                teLT4.eLbhX59K(false);
                            }
                            P2BHelper p2BHelper = P2BHelper.this;
                            Activity mActivity2 = p2BHelper.getMActivity();
                            Intrinsics.checkNotNull(mActivity2);
                            String string = mActivity2.getResources().getString(KOcix7AQ.p2b_insufficient_balance_error_title);
                            Activity mActivity3 = P2BHelper.this.getMActivity();
                            Intrinsics.checkNotNull(mActivity3);
                            p2BHelper.showInsufficientBalanceDialog(string, mActivity3.getResources().getString(KOcix7AQ.p2b_insufficient_balance_error_message));
                            if (P2BHelper.this.getMP2bHelperListener() != null) {
                                P2bHelperListener mP2bHelperListener = P2BHelper.this.getMP2bHelperListener();
                                Intrinsics.checkNotNull(mP2bHelperListener);
                                mP2bHelperListener.onSendMoneyRequestComplete();
                                return;
                            }
                            return;
                        }
                    }
                    P2BHelper.this.p2B2FARequestModel = null;
                    P2BHelper.this.onRequestComplete();
                }
            } catch (Exception e11) {
                HicDZW.zDWsfFRp(e11);
                P2BHelper.this.p2B2FARequestModel = null;
                P2BHelper.this.onRequestComplete();
            }
        }
    }

    private final Unit getCustomerProductList() {
        HashMap map = new HashMap();
        Activity mActivity = getMActivity();
        Intrinsics.checkNotNull(mActivity);
        map.put("screen_name", mActivity.getClass().getSimpleName());
        HashMap map2 = new HashMap();
        map2.put("User-Token", VVpVRy.zDWsfFRp(getMActivity()));
        map2.put("Content-Type", "application/json");
        map2.put("channel", "B2C_ANDROID");
        String stringfromGTM = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getStringfromGTM("ppb_get_fin_product");
        PBCommonNetworkCallBuilder userFacing = new GNtmR().eszJ2B0a(new MY3jR()).setContext(getMActivity()).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setType(PBCommonNetworkCall.MethodType.POST).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT);
        Activity mActivity2 = getMActivity();
        Intrinsics.checkNotNull(mActivity2);
        PBCommonNetworkCall pBCommonNetworkCallBuild = userFacing.setScreenName(AddMoneyConstants.BANK_WALLET + mActivity2.getClass().getSimpleName()).setRequestHeaders(map2).setRequestQueryParamsMap(map).setUrl(stringfromGTM).setModel(new KUMoJVd()).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        if (Lx1jI.eGN7m5(getMActivity())) {
            onRequestStart();
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
        return Unit.INSTANCE;
    }

    private final Bundle getDeviceBindingConfigDetails() {
        String stringfromGTM = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet");
        Bundle bundle = new Bundle();
        bundle.putString("AUTH_FLOW_NAME", "P2B");
        bundle.putString("EVENT_KEY_SCREEN_NAME", "p2b");
        bundle.putString("AUTH_FLOW_VERTICAL_NAME", stringfromGTM);
        return bundle;
    }

    private final void handlePGTokenRequest(PBPGTokenList tokenList) {
        if (getMActivity() != null) {
            Activity mActivity = getMActivity();
            Intrinsics.checkNotNull(mActivity);
            if (mActivity.isFinishing()) {
                return;
            }
            P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
            String pgToken = companion.getP2bInteractionListener().getPgToken(tokenList);
            this.walletSSOToken = pgToken;
            if (TextUtils.isEmpty(pgToken) || !this.isWalletSelected) {
                if (!this.isWalletSelected) {
                    getCustomerProductList();
                    return;
                }
                P2bHelperListener mP2bHelperListener = getMP2bHelperListener();
                Intrinsics.checkNotNull(mP2bHelperListener);
                mP2bHelperListener.onSessionTimeOut();
                return;
            }
            TeLT1 teLT1 = this.p2B2FARequestModel;
            if (teLT1 != null && teLT1.oZ7qYn()) {
                P2bHelperListener mP2bHelperListener2 = getMP2bHelperListener();
                Intrinsics.checkNotNull(mP2bHelperListener2);
                TeLT1 teLT2 = this.p2B2FARequestModel;
                mP2bHelperListener2.openPbAuthFlow(teLT2 != null ? teLT2.rjljd6i() : false, this.mSendMoneyAmount, getDeviceBindingConfigDetails());
                return;
            }
            IP2bInteractionListener p2bInteractionListener = companion.getP2bInteractionListener();
            Boolean P2B_IS_DEVICE_BINDING_ENABLED_CONFIG = DbVfpSJ.z3luKc;
            Intrinsics.checkNotNullExpressionValue(P2B_IS_DEVICE_BINDING_ENABLED_CONFIG, "P2B_IS_DEVICE_BINDING_ENABLED_CONFIG");
            if (!p2bInteractionListener.getBooleanFromGtm("isDeviceBindingEnabled", P2B_IS_DEVICE_BINDING_ENABLED_CONFIG.booleanValue())) {
                sendMoneyToBankApiCall(this.walletSSOToken);
                return;
            }
            P2bHelperListener mP2bHelperListener3 = getMP2bHelperListener();
            Intrinsics.checkNotNull(mP2bHelperListener3);
            mP2bHelperListener3.openPbDeviceBindingFlow(getMActivity(), getDeviceBindingConfigDetails(), new AAnYcst());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendMoneyToBankApiCall(String walletSsoToken) {
        if (getMActivity() != null) {
            Activity mActivity = getMActivity();
            Intrinsics.checkNotNull(mActivity);
            if (mActivity.isFinishing()) {
                return;
            }
            if (!CLofV.jAM6dcNA(getMActivity())) {
                onNetworkError();
                return;
            }
            onRequestStart();
            i iVar = i.eszJ2B0a;
            Activity mActivity2 = getMActivity();
            Intrinsics.checkNotNull(mActivity2);
            iVar.uTIfLNK0(mActivity2, this.mNickName, this.mSenderName, this.mBankName, this.mIfscCode, this.mBankAccountNo, this.mContactNo, this.mSendMoneyAmount, this.mComment, walletSsoToken, this.mNetComission, this.TAG, this.p2B2FARequestModel, new N1vNRFSd());
        }
    }

    @Override // com.paytmbank.walletnew.utilitycommon.RFQ3AA8
    public void addMoney() {
        String strMK94T = CLofV.mK94T(this.walletBalance, this.mSendMoneyAmount);
        StringBuilder sb2 = new StringBuilder("P2B_");
        if (!TextUtils.isEmpty(XbU7b.eszJ2B0a())) {
            sb2.append(XbU7b.eszJ2B0a());
        }
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        companion.getP2bInteractionListener().addMoneyForInsufficientBalanceError(strMK94T, true, sb2.toString());
        companion.getP2bInteractionListener().sendGTMEvents(getMActivity(), "P2B", "Add_money_screen_triggered", null, SendMoneyToBankActivity.INSTANCE.getSource(), null, "p2b", companion.getP2bInteractionListener().getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet"));
    }

    public final void doAddBeneficiaryForIMPS(boolean doAdd) {
        this.mDoAddBeneficiary = doAdd;
    }

    public final void handlePasscodeSuccess(String passCodeToken) {
        TeLT1 teLT1;
        Intrinsics.checkNotNullParameter(passCodeToken, "passCodeToken");
        if (getMActivity() != null) {
            Activity mActivity = getMActivity();
            Intrinsics.checkNotNull(mActivity);
            if (!mActivity.isFinishing() && !TextUtils.isEmpty(this.walletSSOToken) && this.isWalletSelected && !TextUtils.isEmpty(passCodeToken) && (teLT1 = this.p2B2FARequestModel) != null) {
                teLT1.ivfTYNl(passCodeToken);
                sendMoneyToBankApiCall(this.walletSSOToken);
                return;
            }
        }
        onRequestComplete();
    }

    @Override // com.paytmbank.walletnew.utilitycommon.RFQ3AA8
    public void onAddMoneyPaymentSuccess(String addmoneyTxnId) {
        TeLT1 teLT1;
        if (this.p2B2FARequestModel != null && !TextUtils.isEmpty(addmoneyTxnId) && (teLT1 = this.p2B2FARequestModel) != null) {
            teLT1.aXYSYCVY(addmoneyTxnId);
        }
        getWalletSSotoken();
    }

    @Override // com.paytmbank.walletnew.utilitycommon.RFQ3AA8
    public void onResponse(PBNetworkDataModel dataModel) {
        super.onResponse(dataModel);
        if (dataModel instanceof PBPGTokenList) {
            handlePGTokenRequest((PBPGTokenList) dataModel);
            return;
        }
        if (!(dataModel instanceof KUMoJVd)) {
            if (dataModel instanceof GU39Hcg) {
                onRequestComplete();
                return;
            }
            return;
        }
        onRequestComplete();
        KUMoJVd kUMoJVd = (KUMoJVd) dataModel;
        if (TextUtils.isEmpty(kUMoJVd.c()) || !kUMoJVd.c().equals("ISSUED")) {
            return;
        }
        String strA = kUMoJVd.a();
        Intrinsics.checkNotNullExpressionValue(strA, "getIsaAccNum(...)");
        sendMoneyImpsCallV2(strA);
    }

    public final void sendMoney(FragmentActivity activity, String nickName, String senderName, String bankName, String ifscCode, String bankAccountNo, String contactNo, String amount, String comment, String netComission, boolean isWalletSelected) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (getMActivity() != null) {
            Activity mActivity = getMActivity();
            Intrinsics.checkNotNull(mActivity);
            if (mActivity.isFinishing()) {
                return;
            }
            this.mNickName = nickName;
            this.mSenderName = senderName;
            this.mBankName = bankName;
            this.mIfscCode = ifscCode;
            this.mBankAccountNo = bankAccountNo;
            this.mContactNo = contactNo;
            this.mSendMoneyAmount = amount;
            this.mComment = comment;
            this.mNetComission = netComission;
            this.isWalletSelected = isWalletSelected;
            this.walletSSOToken = "";
            if (!isWalletSelected) {
                getCustomerProductList();
            } else {
                onRequestStart();
                i.eszJ2B0a.rJCQt16(getMActivity(), new RFQ3AA8(isWalletSelected), this.TAG);
            }
        }
    }

    public final void sendMoneyOnPaymentSuccess(String orderID, String nickName, String senderName, String bankName, String ifscCode, String bankAccountNo, String contactNo, String amount, String comment, String netCommission, boolean paymentCancelled, boolean isWalletSelected) {
        this.mNickName = nickName;
        this.mSenderName = senderName;
        this.mBankName = bankName;
        this.mIfscCode = ifscCode;
        this.mBankAccountNo = bankAccountNo;
        this.mContactNo = contactNo;
        this.mSendMoneyAmount = amount;
        this.mComment = comment;
        this.mNetComission = netCommission;
        if (paymentCancelled) {
            onAddMoneyPaymentCancelled();
        } else if (TextUtils.isEmpty(orderID)) {
            onAddMoneyPaymentFailed();
        } else {
            checkPaymentStatus(orderID);
        }
    }

    @Override // com.paytmbank.walletnew.utilitycommon.RFQ3AA8
    public void showInsufficientBalanceDialog(String title, String message) {
        if (getMActivity() != null) {
            Activity mActivity = getMActivity();
            Intrinsics.checkNotNull(mActivity);
            if (mActivity.isFinishing()) {
                return;
            }
            addMoney();
        }
    }

    private final void sendMoneyImpsCallV2(String bankAccount) {
        if (getMActivity() != null) {
            Activity mActivity = getMActivity();
            Intrinsics.checkNotNull(mActivity);
            if (mActivity.isFinishing()) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("amount", this.mSendMoneyAmount);
                jSONObject.put("benAccNo", this.mBankAccountNo);
                jSONObject.put("benBankName", this.mBankName);
                jSONObject.put("benIfsc", this.mIfscCode);
                jSONObject.put("benName", this.mSenderName);
                jSONObject.put("channel", "MOB");
                jSONObject.put("client", "androidapp");
                jSONObject.put("remAccNo", bankAccount);
                jSONObject.put(TxnTagBottomSheetV3.TRANSACTION_TYPE, "IMPS_OUTWARD");
                jSONObject.put("isAddBeneficiary", this.mDoAddBeneficiary);
                jSONObject.put("txnReqId", Lx1jI.egsKh());
                JSONObject jSONObjectOZ7qYn = Bv3FS.oZ7qYn(getMActivity());
                Intrinsics.checkNotNullExpressionValue(jSONObjectOZ7qYn, "getFundTransferBody(...)");
                if (AliKj1I.eszJ2B0a()) {
                    JSONObject jSONObject2 = jSONObjectOZ7qYn.getJSONObject("deviceInfo");
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                    jSONObject2.put("appName", "ppb-app");
                }
                jSONObject.put("properties", jSONObjectOZ7qYn);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            String stringfromGTM = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getStringfromGTM(ScanPayGtmKeys.KEY_PPB_FUND_TRANSFER);
            HashMap map = new HashMap();
            map.put(pJAFbdR.jWcqIbJapqiVyim, "application/json");
            map.put("channel", "MOB");
            map.put("User-Agent", "B2C_ANDROID");
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("userToken", VVpVRy.zDWsfFRp(getMActivity()));
            } catch (JSONException unused) {
            }
            map.put("authorization", jSONObject3.toString());
            HashMap map2 = new HashMap();
            Activity mActivity2 = getMActivity();
            Intrinsics.checkNotNull(mActivity2);
            map2.put("screen_name", mActivity2.getClass().getSimpleName());
            PBCommonNetworkCallBuilder userFacing = new GNtmR().eszJ2B0a(new LNd998w()).setContext(getMActivity()).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setType(PBCommonNetworkCall.MethodType.POST).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT);
            Activity mActivity3 = getMActivity();
            Intrinsics.checkNotNull(mActivity3);
            PBCommonNetworkCall pBCommonNetworkCallBuild = userFacing.setScreenName(AddMoneyConstants.BANK_WALLET + mActivity3.getClass().getSimpleName()).setRequestHeaders(map).setUrl(stringfromGTM).setModel(new GU39Hcg()).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            if (!Lx1jI.eGN7m5(getMActivity())) {
                onNetworkError();
            } else {
                onRequestStart();
                pBCommonNetworkCallBuild.performNetworkRequest();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements TwoFADeviceBindingListener {
        public AAnYcst() {
        }

        @Override // com.paytmbank.walletnew.p2b.listener.TwoFADeviceBindingListener
        public void deviceBindingSuccess() {
            P2BHelper p2BHelper = P2BHelper.this;
            p2BHelper.sendMoneyToBankApiCall(p2BHelper.walletSSOToken);
        }

        @Override // com.paytmbank.walletnew.p2b.listener.TwoFADeviceBindingListener
        public void deviceBindingFailure() {
        }
    }

    public void onConsentGiven() {
    }

    public void openAddBeneficiary(Ln4GY sendMoneyObj) {
    }
}
