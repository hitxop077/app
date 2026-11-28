package net.one97.paytm.deeplink;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.twofa.PBAuthServiceV2;
import com.paytmbank.paymentsBank.twofa.PBAuthStore;
import com.paytmbank.paymentsBank.twofa.PBServiceDelegate;
import com.paytmbank.paymentsBank.utils.PDCSingletonHolder;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.AJREmbedWebView;
import net.one97.paytm.dynamic.module.bank.BankInitActivity;
import net.one97.paytm.scanner.activity.PaySendActivityV2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AL02fFI {
    public static MY3jR aXYSYCVY;
    public static final AL02fFI eszJ2B0a = new AL02fFI();
    public static Bundle eLbhX59K = new Bundle();
    public static String[] zDWsfFRp = {PaymentBankConstants.FEATURE_BLOCK_PDC_PERMANENTLY, PaymentBankConstants.FEATURE_REQUEST_AGAIN_ATM, PaymentBankConstants.FEATURE_CHANGE_ATM_PIN, "manage_debit", PaymentBankConstants.ACTION_ENTER_PASSCODE, PaymentBankConstants.ACTION_SET_PASSCODE, PaymentBankConstants.BANK_BASE, "add_money_bank", PaymentBankConstants.SAVING_ACC_INFO, PaymentBankConstants.SAVING_ACC, CJRWalletConstants.BANK_TYPE_ACC_OPEN, "bank_landing", "activate_pdc", PaymentBankConstants.FEATURE_FGT_PSCD_CLICKED, PaymentBankConstants.FEATURE_ALTER_NOMINEE, PaymentBankConstants.FEATURE_FGT_ATM_PIN, PaymentBankConstants.FEATURE_NACH_MANDATE, PaymentBankConstants.FEATURE_BANK_ACC_REQUESTED, PaymentBankConstants.FEATURE_BANK_ACC_OPENED, PaymentBankConstants.FEATURE_ADD_PAN, PaymentBankConstants.FEATURE_ADD_AADHAR, PaymentBankConstants.FEATURE_UPGRADE_KYC, "request_atm", "track_atm_order", "redeem_fd", PaymentBankConstants.FEATURE_FD_PREOJECTION, PaymentBankConstants.FEATURE_FD_INTEREST_CERT, PaymentBankConstants.FEATURE_TDS_CERTIFICATE, PaymentBankConstants.FEATURE_FORM_15, PaymentBankConstants.FEATURE_FD_INTEREST_TABLE, PaymentBankConstants.FEATURE_FD_PASSBOOK, PaymentBankConstants.FEATURE_FD_BENEFITS, PaymentBankConstants.FEATURE_AUTOMATIC_PAYMENTS, PaymentBankConstants.FEATURE_CB_MENU, PaymentBankConstants.FEATURE_SAVING_ACCOUNT_PASSBOOK, PaymentBankConstants.FEATURE_CREATE_CIF, PaymentBankConstants.FEATURE_CREATE_FD, "open_ica", "fixed_deposit", PaymentBankConstants.FEATURE_FD_BREAK, PaymentBankConstants.FEATURE_WITHDRAW_CASH_NEARBY, PaymentBankConstants.FEATURE_ACTIVATE_DORMANT_ACCOUNT, PaymentBankConstants.FEATURE_DBT, PaymentBankConstants.FEATURE_ADD_MONEY_PPBL, PaymentBankConstants.FEATURE_PREPAID_CARD, PaymentBankConstants.FEATURE_BNK_CHANGE_PASSCODE, PaymentBankConstants.FEATURE_WITHOUT_PASS, PaymentBankConstants.FEATURE_OUTWARD_REMITTANCE, PaymentBankConstants.FEATURE_DC_PAYMENT_SETTINGS};
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public interface MY3jR {
        void logoutBank();

        void resetBankLogin(boolean z10);

        void setDeepLink(String str);

        void setFDId(String str);

        void setGoToScreen(String str);

        void setOrderId(String str);

        void setQrCodeId(String str);
    }

    public static /* synthetic */ void qLLw0g(AL02fFI aL02fFI, Activity activity, PBAuthServiceV2 pBAuthServiceV2, PBServiceDelegate pBServiceDelegate, PBCommonNetworkCall.VerticalId verticalId, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            verticalId = null;
        }
        aL02fFI.zPJpxWz(activity, pBAuthServiceV2, pBServiceDelegate, verticalId);
    }

    public final Bundle aXYSYCVY() {
        return eLbhX59K;
    }

    public final JmXmcSi dUI84(Context context, DeepLinkData deepLinkData) {
        Intent intent = new Intent();
        intent.setClass(context, BankInitActivity.class);
        intent.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
        try {
            if (context instanceof AJREmbedWebView) {
                intent.putExtra(PaymentBankConstants.EXTRA_CAN_SKIP_PASSCODE, true);
            }
            rtsRj(intent, context);
        } catch (Exception unused) {
        }
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final MY3jR eLbhX59K() {
        return aXYSYCVY;
    }

    public final boolean eszJ2B0a(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (StringsKt.equals$default(deepLinkData.getUrlType(), "payment_bank", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "common_bank", false, 2, null)) {
            String mFeatureType = deepLinkData.getMFeatureType();
            for (String str : zDWsfFRp) {
                if (StringsKt.equals(str, mFeatureType, true)) {
                    return true;
                }
            }
        }
        return StringsKt.equals$default(deepLinkData.getUrlType(), "paymentbank", false, 2, null) && StringsKt.equals(PaymentBankConstants.FEATURE_DC_PAYMENT_SETTINGS, deepLinkData.getMFeatureType(), true);
    }

    public final boolean ivfTYNl(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return eszJ2B0a(deepLinkData);
    }

    public final JmXmcSi jAM6dcNA(Context context, String str, DeepLinkData deepLinkData) {
        MY3jR mY3jR = aXYSYCVY;
        if (mY3jR == null || str == null) {
            eLbhX59K.putString("goto", str);
        } else if (mY3jR != null) {
            mY3jR.setGoToScreen(str);
        }
        return oZ7qYn(context, deepLinkData);
    }

    public final Unit mTWLV(String str) {
        MY3jR mY3jR = aXYSYCVY;
        if (mY3jR == null) {
            eLbhX59K.putString("deeplink", str);
            return Unit.INSTANCE;
        }
        if (mY3jR == null) {
            return null;
        }
        mY3jR.setDeepLink(str);
        return Unit.INSTANCE;
    }

    public final JmXmcSi oZ7qYn(Context context, DeepLinkData deepLinkData) {
        return dUI84(context, deepLinkData);
    }

    public final void osx7Pl0E(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.setPackage("com.paytmbank");
        intent.setClass(context, BankInitActivity.class);
        try {
            rtsRj(intent, context);
        } catch (Exception unused) {
        }
    }

    public final void q1ORKN(MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        aXYSYCVY = listener;
    }

    public final void rJCQt16(PBServiceDelegate pBServiceDelegate) {
        try {
            PBAuthStore pBAuthStore = PBAuthStore.INSTANCE;
            if (pBAuthStore != null) {
                pBAuthStore.setPbServiceDelegate(pBServiceDelegate);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void rjljd6i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) PaySendActivityV2.class);
        intent.putExtra("scan_only", true);
        intent.putExtra("barcode_only", false);
        rtsRj(intent, context);
    }

    public final void rtsRj(Intent intent, Context context) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(context, "context");
        intent.putExtra("isResetBankLogin", PDCSingletonHolder.getInstance().isResetBankLogin());
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        context.startActivity(intent);
    }

    public final Intent uTIfLNK0(Activity context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.setPackage("com.paytmbank");
        intent.putExtra("isResetBankLogin", PDCSingletonHolder.getInstance().isResetBankLogin());
        intent.setClass(context, BankInitActivity.class);
        return intent;
    }

    public final void uYRSwDm(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<set-?>");
        eLbhX59K = bundle;
    }

    public final void yxejkub(DeepLinkData deepLinkData) {
        String mDeepLinkUrl = deepLinkData.getMDeepLinkUrl();
        if (mDeepLinkUrl != null) {
            eszJ2B0a.mTWLV(mDeepLinkUrl);
        }
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0287  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d1  */
    public final JmXmcSi zDWsfFRp(Context context, DeepLinkData deepLinkData) {
        String queryParameter;
        String string;
        MY3jR mY3jR;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        String mFeatureType = deepLinkData.getMFeatureType();
        if (deepLinkData.getMDeepLinkUri() == null) {
            return new JmXmcSi.MY3jR("deeplink url  is null");
        }
        if (mFeatureType == null) {
            return new JmXmcSi.MY3jR("feature type is null");
        }
        eLbhX59K = new Bundle();
        yxejkub(deepLinkData);
        boolean z10 = !TextUtils.isEmpty(mFeatureType);
        if (z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_ACTIVATE_DORMANT_ACCOUNT, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.ACTION_SET_PASSCODE, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_BNK_CHANGE_PASSCODE, true) || z10 == StringsKt.equals(mFeatureType, "add_money_bank", true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.ACTION_ENTER_PASSCODE, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.SAVING_ACC_INFO, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.SAVING_ACC, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.BANK_BASE, true)) {
            dUI84(context, deepLinkData);
        } else {
            if (z10 == StringsKt.equals(mFeatureType, "bank_landing", true)) {
                if (deepLinkData.getMDeepLinkUri() == null) {
                    dUI84(context, deepLinkData);
                } else {
                    Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
                    if ((mDeepLinkUri != null ? mDeepLinkUri.getQueryParameter("open_screen") : null) != null) {
                        Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
                        jAM6dcNA(context, mDeepLinkUri2 != null ? mDeepLinkUri2.getQueryParameter("open_screen") : null, deepLinkData);
                    } else {
                        dUI84(context, deepLinkData);
                    }
                }
            } else if (z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_ADD_MONEY_PPBL, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_CB_MENU, true)) {
                jAM6dcNA(context, mFeatureType, deepLinkData);
            } else if (z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_FGT_PSCD_CLICKED, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_BANK_ACC_REQUESTED, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_BANK_ACC_OPENED, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_ADD_PAN, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_ADD_AADHAR, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_UPGRADE_KYC, true) || z10 == StringsKt.equals(mFeatureType, "redeem_fd", true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_FD_BREAK, true)) {
                dUI84(context, deepLinkData);
            } else if (z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_DBT, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_DC_PAYMENT_SETTINGS, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_ALTER_NOMINEE, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_FGT_ATM_PIN, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_NACH_MANDATE, true) || z10 == StringsKt.equals(mFeatureType, "manage_debit", true)) {
                jAM6dcNA(context, mFeatureType, deepLinkData);
            } else if (z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_PREPAID_CARD, true)) {
                if (deepLinkData.getMBundle() != null) {
                    Bundle mBundle = deepLinkData.getMBundle();
                    if ((mBundle != null ? mBundle.getString("qrCodeId") : null) != null) {
                        if (aXYSYCVY != null) {
                            Bundle mBundle2 = deepLinkData.getMBundle();
                            if (mBundle2 != null && (string = mBundle2.getString("qrCodeId")) != null && (mY3jR = aXYSYCVY) != null) {
                                mY3jR.setQrCodeId(string);
                            }
                        } else {
                            Bundle bundle = eLbhX59K;
                            Bundle mBundle3 = deepLinkData.getMBundle();
                            Intrinsics.checkNotNull(mBundle3);
                            bundle.putString("qrCodeId", mBundle3.getString("qrCodeId"));
                        }
                    }
                }
                oZ7qYn(context, deepLinkData);
            } else if (z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_WITHOUT_PASS, true)) {
                if (deepLinkData.getMBundle() != null) {
                    Bundle mBundle4 = deepLinkData.getMBundle();
                    Intrinsics.checkNotNull(mBundle4);
                    if (mBundle4.getString("qrCodeId") != null) {
                        MY3jR mY3jR2 = aXYSYCVY;
                        if (mY3jR2 == null) {
                            Bundle bundle2 = eLbhX59K;
                            Bundle mBundle5 = deepLinkData.getMBundle();
                            Intrinsics.checkNotNull(mBundle5);
                            bundle2.putString("qrCodeId", mBundle5.getString("qrCodeId"));
                        } else if (mY3jR2 != null) {
                            Bundle mBundle6 = deepLinkData.getMBundle();
                            Intrinsics.checkNotNull(mBundle6);
                            String string2 = mBundle6.getString("qrCodeId");
                            Intrinsics.checkNotNull(string2);
                            mY3jR2.setQrCodeId(string2);
                        }
                    }
                }
                oZ7qYn(context, deepLinkData);
            } else if (z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_OUTWARD_REMITTANCE, true)) {
                dUI84(context, deepLinkData);
            } else if (z10 == StringsKt.equals(mFeatureType, "request_atm", true)) {
                jAM6dcNA(context, mFeatureType, deepLinkData);
            } else if (z10 == StringsKt.equals(mFeatureType, "track_atm_order", true)) {
                if (deepLinkData.getMDeepLinkUri() != null) {
                    Uri mDeepLinkUri3 = deepLinkData.getMDeepLinkUri();
                    Intrinsics.checkNotNull(mDeepLinkUri3);
                    if (mDeepLinkUri3.getQueryParameter("id") != null) {
                        Uri mDeepLinkUri4 = deepLinkData.getMDeepLinkUri();
                        Intrinsics.checkNotNull(mDeepLinkUri4);
                        queryParameter = mDeepLinkUri4.getQueryParameter("id");
                        Intrinsics.checkNotNull(queryParameter);
                    } else {
                        queryParameter = "";
                    }
                } else {
                    queryParameter = "";
                }
                MY3jR mY3jR3 = aXYSYCVY;
                if (mY3jR3 == null) {
                    eLbhX59K.putString("orderId", queryParameter);
                } else if (mY3jR3 != null) {
                    mY3jR3.setOrderId(queryParameter);
                }
                jAM6dcNA(context, mFeatureType, deepLinkData);
            } else if (z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_FD_PREOJECTION, true)) {
                if (deepLinkData.getMDeepLinkUri() != null) {
                    Uri mDeepLinkUri5 = deepLinkData.getMDeepLinkUri();
                    Intrinsics.checkNotNull(mDeepLinkUri5);
                    if (mDeepLinkUri5.getQueryParameter("fd_id") != null) {
                        MY3jR mY3jR4 = aXYSYCVY;
                        if (mY3jR4 != null) {
                            if (mY3jR4 != null) {
                                Uri mDeepLinkUri6 = deepLinkData.getMDeepLinkUri();
                                Intrinsics.checkNotNull(mDeepLinkUri6);
                                String queryParameter2 = mDeepLinkUri6.getQueryParameter("fd_id");
                                Intrinsics.checkNotNull(queryParameter2);
                                mY3jR4.setFDId(queryParameter2);
                            }
                            MY3jR mY3jR5 = aXYSYCVY;
                            if (mY3jR5 != null) {
                                mY3jR5.setGoToScreen(PaymentBankConstants.FEATURE_FD_PREOJECTION);
                            }
                        } else {
                            Bundle bundle3 = eLbhX59K;
                            Uri mDeepLinkUri7 = deepLinkData.getMDeepLinkUri();
                            Intrinsics.checkNotNull(mDeepLinkUri7);
                            bundle3.putString("fd_id", mDeepLinkUri7.getQueryParameter("fd_id"));
                            eLbhX59K.putString("goto", PaymentBankConstants.FEATURE_FD_PREOJECTION);
                        }
                        oZ7qYn(context, deepLinkData);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } else if (z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_FD_INTEREST_CERT, true) || z10 == StringsKt.equals(mFeatureType, "fixed_deposit", true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_TDS_CERTIFICATE, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_FORM_15, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_FD_INTEREST_TABLE, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_FD_PASSBOOK, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_FD_BENEFITS, true)) {
                jAM6dcNA(context, mFeatureType, deepLinkData);
            } else if (z10 == StringsKt.equals(mFeatureType, "activate_pdc", true)) {
                MY3jR mY3jR6 = aXYSYCVY;
                if (mY3jR6 == null) {
                    eLbhX59K.putString("goto", CJRWalletConstants.PDC_VERIFY_PASS_AND_ACTIVATE_PIN);
                } else if (mY3jR6 != null) {
                    mY3jR6.setGoToScreen(CJRWalletConstants.PDC_VERIFY_PASS_AND_ACTIVATE_PIN);
                }
                if (deepLinkData.getMBundle() != null) {
                    Bundle mBundle7 = deepLinkData.getMBundle();
                    Intrinsics.checkNotNull(mBundle7);
                    if (mBundle7.getString("qrCodeId") != null) {
                        MY3jR mY3jR7 = aXYSYCVY;
                        if (mY3jR7 == null) {
                            Bundle bundle4 = eLbhX59K;
                            Bundle mBundle8 = deepLinkData.getMBundle();
                            Intrinsics.checkNotNull(mBundle8);
                            bundle4.putString("qrCodeId", mBundle8.getString("qrCodeId"));
                        } else if (mY3jR7 != null) {
                            Bundle mBundle9 = deepLinkData.getMBundle();
                            Intrinsics.checkNotNull(mBundle9);
                            String string3 = mBundle9.getString("qrCodeId");
                            Intrinsics.checkNotNull(string3);
                            mY3jR7.setQrCodeId(string3);
                        }
                    }
                }
                oZ7qYn(context, deepLinkData);
            } else if (z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_AUTOMATIC_PAYMENTS, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_BLOCK_PDC_PERMANENTLY, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_REQUEST_AGAIN_ATM, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_CHANGE_ATM_PIN, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_SAVING_ACCOUNT_PASSBOOK, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_CREATE_FD, true) || z10 == StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_CREATE_CIF, true)) {
                jAM6dcNA(context, mFeatureType, deepLinkData);
            } else if (z10 == StringsKt.equals(mFeatureType, "open_ica", true)) {
                Intent intent = new Intent();
                intent.setAction("open_ica_isa_opening");
                osx7Pl0E(context, intent);
                JmXmcSi.AAnYcst aAnYcst = JmXmcSi.AAnYcst.eszJ2B0a;
            } else {
                if (z10 != StringsKt.equals(mFeatureType, PaymentBankConstants.FEATURE_WITHDRAW_CASH_NEARBY, true)) {
                    return new JmXmcSi.MY3jR("feature type not found");
                }
                jAM6dcNA(context, mFeatureType, deepLinkData);
            }
        }
        return new JmXmcSi.MY3jR("feature type is empty");
    }

    public final void zPJpxWz(Activity activity, PBAuthServiceV2 pbAuth, PBServiceDelegate pBServiceDelegate, PBCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pbAuth, "pbAuth");
        rJCQt16(pBServiceDelegate);
        try {
            DeepLinkData deepLinkData = new DeepLinkData();
            deepLinkData.setMDeepLinkUrl("paytmmp://payment_bank?featuretype=bank_landing");
            deepLinkData.setMFeatureType("bank_landing");
            deepLinkData.setMFormattedUrlType("payment_bank");
            Intent intent = new Intent();
            intent.setPackage("com.paytmbank");
            intent.setAction(PaymentBankConstants.ACTION_TWO_FA_FLOW_PHASE_TWO);
            intent.setClass(activity, BankInitActivity.class);
            intent.putExtra("bank_auth_cred_v2", pbAuth);
            intent.putExtra(PaymentBankConstants.ARG_PASSCODE_REQUESTING_VERTICAL_ID, verticalId != null ? verticalId.name() : null);
            activity.startActivityForResult(intent, pbAuth.getRequestId());
        } catch (Exception e10) {
            e10.getMessage();
        }
    }
}
