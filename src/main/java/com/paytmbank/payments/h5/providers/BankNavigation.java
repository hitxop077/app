package com.paytmbank.payments.h5.providers;

import G8.FOuNY;
import G8.FtRxP0tp;
import G8.FtzTzIH2;
import G8.YcaGN;
import aedbszp.MY3jR;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.HicDZW;
import com.paytmbank.paymentsBank.RFQ3AA8;
import com.paytmbank.paymentsBank.VerifyPasscodeM;
import com.paytmbank.paymentsBank.activity.BankFlowActivity;
import com.paytmbank.paymentsBank.activity.PBH5LoginActivity;
import com.paytmbank.paymentsBank.biometricAuthWall.BiometricSettingsActivity;
import com.paytmbank.paymentsBank.customView.BankDebitCardViewHandler;
import com.paytmbank.paymentsBank.customView.DebitCardState;
import com.paytmbank.paymentsBank.passcode.BankPasscodeActivity;
import com.paytmbank.paymentsBank.twofa.PB2FAWidgetModel;
import com.paytmbank.paymentsBank.twofa.PBAuthServiceV2;
import com.paytmbank.paymentsBank.twofa.PBAuthStore;
import com.paytmbank.paymentsBank.twofa.PBFailure;
import com.paytmbank.paymentsBank.twofa.PBServiceDelegate;
import com.paytmbank.paymentsBank.twofa.PBSucess;
import com.paytmbank.paymentsBank.twofa.PasscodeSetStatus;
import com.paytmbank.paymentsBank.utils.DeeplinkManager;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.uthdetails.TransactionDetailsV2Fragment;
import net.one97.paytm.phoenix.ui.PhoenixActivity;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0016\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ_\u0010+\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u000fH\u0000¢\u0006\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/paytmbank/payments/h5/providers/BankNavigation;", "", "<init>", "()V", "Lcom/paytmbank/paymentsBank/twofa/PBAuthServiceV2;", "pbAuthServiceV2", "Lcom/paytmbank/paymentsBank/twofa/PBServiceDelegate;", "pbServiceDelegate", "Landroid/app/Activity;", "activity", "", "send2faCallback", "(Lcom/paytmbank/paymentsBank/twofa/PBAuthServiceV2;Lcom/paytmbank/paymentsBank/twofa/PBServiceDelegate;Landroid/app/Activity;)V", "reInitiateBankFlow", "(Landroid/app/Activity;)V", "", "target", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "", "clearBackStack", "finishThis", "isHandledByBank", "(Landroid/app/Activity;Ljava/lang/String;Landroid/os/Bundle;ZZ)Z", "Lcom/paytmbank/paymentsBank/M0;", "verifyPasscodeM", "", "bankOpenPassCodeRc", "openBankPasscodeActivity$paymentsbank_consumerAppRelease", "(Landroid/app/Activity;Lcom/paytmbank/paymentsBank/M0;I)V", "openBankPasscodeActivity", "title", "subTitle", "source", "bankscope", PaymentBankConstants.ARG_BANK_SCOPE_VALUE, "clientId", PaymentBankConstants.ARG_BANK_CLIENT_SECRET, PaymentBankConstants.ARG_BANK_IS_SINGLE_USE_TOKEN, "flowType", "flow", "createModelToProceed$paymentsbank_consumerAppRelease", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lcom/paytmbank/paymentsBank/M0;", "createModelToProceed", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankNavigation {
    public static final BankNavigation INSTANCE = new BankNavigation();

    private BankNavigation() {
    }

    private final void reInitiateBankFlow(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) BankFlowActivity.class);
        intent.setFlags(33554432);
        activity.startActivity(intent);
        activity.finish();
    }

    private final void send2faCallback(PBAuthServiceV2 pbAuthServiceV2, PBServiceDelegate pbServiceDelegate, Activity activity) {
        if (pbServiceDelegate != null) {
            PBSucess pBSucess = PBSucess.VALIDATE_PASSCODE_SUCCESS;
            pBSucess.setToken(pbAuthServiceV2 != null ? pbAuthServiceV2.getUserToken() : null);
            pBSucess.setLogIdToken(null);
            pBSucess.setLogIdTokenExpires(null);
            pbServiceDelegate.onSuccess(pBSucess);
        }
        Intent intent = new Intent();
        intent.putExtra("passcode", pbAuthServiceV2 != null ? pbAuthServiceV2.getUserToken() : null);
        activity.setResult(-1, intent);
    }

    public final VerifyPasscodeM createModelToProceed$paymentsbank_consumerAppRelease(String title, String subTitle, String source, boolean bankscope, String bankscopeValue, String clientId, String clientSecret, boolean isSingleUseToken, String flowType, String flow) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(bankscopeValue, "bankscopeValue");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(clientSecret, "clientSecret");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(flow, "flow");
        return new VerifyPasscodeM(title, subTitle, flow, source, bankscope, bankscopeValue, (clientId.length() == 0 || clientSecret.length() == 0) ? false : true, clientId, clientSecret, isSingleUseToken, flowType);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final boolean isHandledByBank(Activity activity, String target, Bundle bundle, boolean clearBackStack, boolean finishThis) {
        PBAuthServiceV2 pBAuthServiceV2;
        PBAuthServiceV2.PBUIService uiService;
        PBAuthServiceV2.PBUIService uiService2;
        PBAuthServiceV2.PBUIService uiService3;
        PBAuthServiceV2.PBUIService uiService4;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        switch (target.hashCode()) {
            case -1849900330:
                if (target.equals("openRemittanceFlow")) {
                    String string = bundle.getString("remittanceData");
                    String string2 = bundle.getString("remittanceUrl");
                    if (string != null && string.length() != 0) {
                        HicDZW.eszJ2B0a.ivfTYNl(activity, new Bundle(), string, string2);
                    }
                    return true;
                }
                return false;
            case -1632856956:
                if (target.equals("bankChangeLanguage")) {
                    PaymentsBankHelper.getImplListener().openLanguageChangeActivity(activity);
                    return true;
                }
                return false;
            case -1093384004:
                if (target.equals("bankOpenHomeNeedHelp")) {
                    PaymentsBankHelper.getImplListener().openHelpAndSupport(activity, true);
                    return true;
                }
                return false;
            case -942465232:
                String str = null;
                if (target.equals("bankOpenDbt")) {
                    String string3 = bundle.getString("deeplink", null);
                    Intrinsics.checkNotNull(string3);
                    if (!StringsKt.isBlank(string3)) {
                        str = string3;
                    }
                    RFQ3AA8.eszJ2B0a.eLbhX59K(activity, str);
                    return true;
                }
                return false;
            case -942456618:
                if (target.equals("bankOpenMap")) {
                    try {
                        Uri uri = Uri.parse("google.navigation:q=" + bundle.getDouble(SDKConstants.LATITUDE) + "," + bundle.getDouble("long"));
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                        Intent intent = new Intent("android.intent.action.VIEW", uri);
                        intent.setPackage(TransactionDetailsV2Fragment.GOOGLE_MAP_PKG);
                        activity.startActivity(intent);
                        break;
                    } catch (Exception unused) {
                    }
                    return true;
                }
                return false;
            case -870387830:
                if (target.equals("bankPassbookNavigation")) {
                    PaymentsBankHelper.getImplListener().openSavingPassbookWithBalance(activity, bundle.getString("passbookAccBalance"), bundle.getString("accountNumber"));
                    return true;
                }
                return false;
            case -771167780:
                if (target.equals("bankBiometric")) {
                    PhoenixActivity phoenixActivity = (PhoenixActivity) activity;
                    phoenixActivity.fl0uGCpi(1205, "paytmNavigateTo");
                    phoenixActivity.startActivityForResult(new Intent(activity, (Class<?>) BiometricSettingsActivity.class), 1205);
                    return true;
                }
                return false;
            case -500580802:
                if (target.equals("bankOpenDebitCst")) {
                    PaymentsBankHelper.getImplListener().openCstWithBundle(activity, bundle);
                    return true;
                }
                return false;
            case -408430676:
                if (target.equals("bankOpenDeeplink")) {
                    PaymentsBankHelper.getImplListener().checkDeepLink(activity, bundle.getString("deeplink", null));
                    return true;
                }
                return false;
            case -269491481:
                if (target.equals("breakFDPasscodeScreen")) {
                    ((PhoenixActivity) activity).fl0uGCpi(6143, "paytmNavigateTo");
                    String string4 = bundle.getString("amount", "");
                    String string5 = bundle.getString("interestEarned", "");
                    boolean z10 = bundle.getBoolean("bankscopetoken", false);
                    String string6 = bundle.getString(PaymentBankConstants.ARG_BANK_SCOPE_VALUE, FtRxP0tp.BANK_TRANSACTION.b());
                    BankPasscodeActivity.Companion companion = BankPasscodeActivity.INSTANCE;
                    String string7 = activity.getString(YcaGN.pb_redeem_fd_passcode_title);
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    Intrinsics.checkNotNull(string4);
                    Intrinsics.checkNotNull(string5);
                    companion.eLbhX59K(activity, string7, 6143, string4, string5, PaymentBankConstants.FLOW_H5, z10, companion.sMxPLer(), string6, FOuNY.rJCQt16());
                    return true;
                }
                return false;
            case -117151002:
                if (target.equals("bankLogout")) {
                    BankDebitCardViewHandler.setCurrentCardState(DebitCardState.MASKED_CARD);
                    BankDebitCardViewHandler.cancelTimer();
                    MY3jR.aXYSYCVY(activity).zDWsfFRp(new Intent(PaymentBankConstants.TEMP_LOGOUT));
                    return true;
                }
                return false;
            case -31257609:
                if (target.equals("bankOpenSavingsTxnDetailpage")) {
                    String string8 = bundle.getString("accountNumber");
                    long j10 = bundle.getLong("txnDateEpoch");
                    long j11 = bundle.getLong("dateTimeEpoch");
                    String string9 = bundle.getString("txnId");
                    PaymentsBankHelper.getImplListener().checkDeepLink(activity, DeeplinkManager.deeplinkSchemaName() + "cash_wallet?featuretype=cash_ledger&tab=payment_history&type=ppbl&id=" + string9 + "&accNum=" + string8 + "&tranDateEpoch=" + j10 + "&dateTimeEpoch=" + j11);
                    return true;
                }
                return false;
            case 36646976:
                if (target.equals("sendBankDataToNative")) {
                    String string10 = bundle.getString("params", "");
                    if (!TextUtils.isEmpty(string10)) {
                        JSONObject jSONObject = new JSONObject(string10);
                        String strOptString = jSONObject.optString("featuretype", "");
                        String strOptString2 = jSONObject.optString("open_screen", "");
                        String strOptString3 = jSONObject.optString("oauth_flow", "");
                        if (StringsKt.equals(strOptString, PaymentBankConstants.FEATURE_WITHOUT_PASS, true) && strOptString2.equals("oauth_sdk") && strOptString3.equals(PaymentBankConstants.ACTION_SET_PASSCODE)) {
                            boolean z11 = bundle.getBoolean("isSuccess", false);
                            PBAuthStore pBAuthStore = PBAuthStore.INSTANCE;
                            PBServiceDelegate pbServiceDelegate = pBAuthStore.getPbServiceDelegate();
                            if (z11) {
                                BankSharedPrefs.INSTANCE.set2FAPasscodeStatus(activity, PasscodeSetStatus.PASSCODE_SET.getPasscodeStatus());
                                PBAuthServiceV2 pbAuthService = pBAuthStore.getPbAuthService();
                                if (pbAuthService != null) {
                                    pbAuthService.setBankAuthDeb(FOuNY.rJCQt16());
                                    pBAuthServiceV2 = pbAuthService;
                                } else {
                                    pBAuthServiceV2 = null;
                                }
                                FtzTzIH2.aXYSYCVY(activity, "passcode_h5_call_native_set_success", "passcode ppbl", pBAuthServiceV2 != null ? pBAuthServiceV2.getPulseMap() : null, pBAuthServiceV2 != null ? pBAuthServiceV2.getFlowType() : null, pBAuthServiceV2 != null ? pBAuthServiceV2.getScope() : null);
                                if (pBAuthServiceV2 == null || !pBAuthServiceV2.getSkipPasscodeValidationForSetPasscode()) {
                                    BankPasscodeActivity.Companion companion2 = BankPasscodeActivity.INSTANCE;
                                    String title = (pBAuthServiceV2 == null || (uiService4 = pBAuthServiceV2.getUiService()) == null) ? null : uiService4.getTitle();
                                    String descp = (pBAuthServiceV2 == null || (uiService3 = pBAuthServiceV2.getUiService()) == null) ? null : uiService3.getDescp();
                                    Boolean boolValueOf = (pBAuthServiceV2 == null || (uiService2 = pBAuthServiceV2.getUiService()) == null) ? null : Boolean.valueOf(uiService2.getIsBiometricRequired());
                                    Boolean boolValueOf2 = (pBAuthServiceV2 == null || (uiService = pBAuthServiceV2.getUiService()) == null) ? null : Boolean.valueOf(uiService.getIsForgetPasscodeFlowRequired());
                                    String scope = pBAuthServiceV2 != null ? pBAuthServiceV2.getScope() : null;
                                    String clientId = pBAuthServiceV2 != null ? pBAuthServiceV2.getClientId() : null;
                                    String userToken = pBAuthServiceV2 != null ? pBAuthServiceV2.getUserToken() : null;
                                    String jwToken = pBAuthServiceV2 != null ? pBAuthServiceV2.getJwToken() : null;
                                    String flowType = pBAuthServiceV2 != null ? pBAuthServiceV2.getFlowType() : null;
                                    Boolean boolValueOf3 = pBAuthServiceV2 != null ? Boolean.valueOf(pBAuthServiceV2.getIsSingleUseToken()) : null;
                                    Integer numValueOf = pBAuthServiceV2 != null ? Integer.valueOf(pBAuthServiceV2.getRequestId()) : null;
                                    Intrinsics.checkNotNull(numValueOf);
                                    int iIntValue = numValueOf.intValue();
                                    Boolean boolValueOf4 = null;
                                    String strC1pvtY = companion2.c1pvtY();
                                    HashMap<String, String> pulseMap = pBAuthServiceV2 != null ? pBAuthServiceV2.getPulseMap() : null;
                                    PB2FAWidgetModel widgetModel = pBAuthServiceV2 != null ? pBAuthServiceV2.getWidgetModel() : null;
                                    String contextId = pBAuthServiceV2 != null ? pBAuthServiceV2.getContextId() : null;
                                    HashMap<String, Object> contextMetaData = pBAuthServiceV2 != null ? pBAuthServiceV2.getContextMetaData() : null;
                                    if (pBAuthServiceV2 != null) {
                                        boolValueOf4 = Boolean.valueOf(pBAuthServiceV2.getIsLogIdToken());
                                    }
                                    Boolean bool = boolValueOf4;
                                    PBAuthServiceV2 pBAuthServiceV3 = pBAuthServiceV2;
                                    companion2.ivfTYNl(activity, title, descp, boolValueOf, boolValueOf2, scope, clientId, userToken, jwToken, flowType, boolValueOf3, iIntValue, strC1pvtY, false, pulseMap, widgetModel, contextId, contextMetaData, bool, pBAuthServiceV3 != null ? pBAuthServiceV3.getIsBankAuthDeb() : FOuNY.rJCQt16(), pBAuthServiceV3 != null ? pBAuthServiceV3.getIsSessionTimedOut() : false, (2097152 & 2097152) != 0 ? false : false, (2097152 & 4194304) != 0 ? null : null);
                                    activity.finish();
                                } else {
                                    send2faCallback(pBAuthServiceV2, pbServiceDelegate, activity);
                                    activity.finish();
                                }
                            } else {
                                PBAuthServiceV2 pbAuthService2 = pBAuthStore.getPbAuthService();
                                FtzTzIH2.aXYSYCVY(activity, "passcode_h5_call_native_set_failure", "passcode ppbl", pbAuthService2 != null ? pbAuthService2.getPulseMap() : null, pbAuthService2 != null ? pbAuthService2.getFlowType() : null, pbAuthService2 != null ? pbAuthService2.getScope() : null);
                                String strOptString4 = new JSONObject(bundle.getString(AddMoneyConstants.THIRD_PARTY_ERROR, "")).optString("errMsg", "");
                                PBNetworkCustomError pBNetworkCustomError = new PBNetworkCustomError();
                                pBNetworkCustomError.setAlertMessage(strOptString4);
                                PBFailure pBFailure = PBFailure.SET_PASSCODE_FAILURE;
                                pBFailure.setNetworkCustomError(pBNetworkCustomError);
                                if (pbServiceDelegate != null) {
                                    pbServiceDelegate.onError(false, pBFailure);
                                }
                            }
                            return true;
                        }
                    }
                    return true;
                }
                return false;
            case 178725444:
                if (target.equals("bankOpenPasscode")) {
                    String string11 = bundle.getString("title", "");
                    String string12 = bundle.getString("subTitle", "");
                    String string13 = bundle.getString("source", "");
                    boolean z12 = bundle.getBoolean("bankscopetoken", false);
                    String string14 = bundle.getString(PaymentBankConstants.ARG_BANK_SCOPE_VALUE, FtRxP0tp.BANK_TRANSACTION.b());
                    String string15 = bundle.getString("clientId", "");
                    String string16 = bundle.getString(PaymentBankConstants.ARG_BANK_CLIENT_SECRET, "");
                    boolean z13 = bundle.getBoolean(PaymentBankConstants.ARG_BANK_IS_SINGLE_USE_TOKEN, true);
                    String string17 = bundle.getString("flowType", "");
                    ((PhoenixActivity) activity).fl0uGCpi(6130, "paytmNavigateTo");
                    Intrinsics.checkNotNull(string11);
                    Intrinsics.checkNotNull(string12);
                    Intrinsics.checkNotNull(string13);
                    Intrinsics.checkNotNull(string14);
                    Intrinsics.checkNotNull(string15);
                    Intrinsics.checkNotNull(string16);
                    Intrinsics.checkNotNull(string17);
                    openBankPasscodeActivity$paymentsbank_consumerAppRelease(activity, createModelToProceed$paymentsbank_consumerAppRelease(string11, string12, string13, z12, string14, string15, string16, z13, string17, PaymentBankConstants.FLOW_H5), 6130);
                    return true;
                }
                return false;
            case 813737967:
                if (target.equals("bankMoneyTransfer")) {
                    Intent intent2 = new Intent(activity, PaymentsBankHelper.getImplListener().getMoneyTransferActivityV3Class());
                    intent2.putExtra("From", 100);
                    activity.startActivity(intent2);
                    return true;
                }
                return false;
            case 1035387258:
                target.equals("bankOpenSetPasscode");
                return false;
            case 1430377138:
                if (target.equals("bankOpenSavingsHome")) {
                    PaymentsBankHelper.getImplListener().openInnerSavingAccPasscodeActivity(activity, bundle.getString(SFConstants.UPI_LITE_BALANCE), bundle.getString("accountNumber"), bundle.getString("totalBalance"), bundle.getString("accType"));
                    return true;
                }
                return false;
            case 1601064281:
                if (target.equals("bankLoginScreen")) {
                    PhoenixActivity phoenixActivity2 = (PhoenixActivity) activity;
                    phoenixActivity2.fl0uGCpi(6132, "paytmNavigateTo");
                    Intent intent3 = new Intent(activity, (Class<?>) PBH5LoginActivity.class);
                    intent3.putExtra("isFromH5", true);
                    phoenixActivity2.startActivityForResult(intent3, 6132);
                    return true;
                }
                return false;
            case 1715235080:
                if (target.equals("bankOpenAddMoneyWithoutCallback")) {
                    String string18 = bundle.getString(AddMoneyConstants.EXTRA_SLFD_STATUS);
                    String string19 = bundle.getString(AddMoneyConstants.EXTRA_SLFD_BALANCE);
                    String string20 = bundle.getString("amount");
                    Intent intent4 = new Intent(activity, PaymentsBankHelper.getImplListener().getAddMoneyToPPBActivityClass());
                    intent4.putExtra(PaymentBankConstants.ADD_MONEY_SRC, PaymentBankConstants.ADD_MONEY_PPB);
                    if (string19 != null && string19.length() != 0) {
                        intent4.putExtra(AddMoneyConstants.EXTRA_SLFD_BALANCE, string19);
                    }
                    if (string18 != null && string18.length() != 0) {
                        intent4.putExtra(AddMoneyConstants.EXTRA_SLFD_STATUS, string18);
                    }
                    if (string20 != null && string20.length() != 0) {
                        intent4.putExtra("amount", string20);
                    }
                    activity.startActivity(intent4);
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    public final void openBankPasscodeActivity$paymentsbank_consumerAppRelease(Activity activity, VerifyPasscodeM verifyPasscodeM, int bankOpenPassCodeRc) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(verifyPasscodeM, "verifyPasscodeM");
        BankPasscodeActivity.INSTANCE.aXYSYCVY(activity, verifyPasscodeM, bankOpenPassCodeRc);
    }
}
