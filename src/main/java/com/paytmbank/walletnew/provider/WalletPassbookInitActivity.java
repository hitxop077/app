package com.paytmbank.walletnew.provider;

import Ac.HicDZW;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.genericPassbook.activity.PassbookL2Activity;
import com.paytmbank.walletnew.passbook.giftVoucher.GiftVoucherRedeemActivity;
import com.paytmbank.walletnew.passbook.mapping.IPassbookListener;
import com.paytmbank.walletnew.passbook.spendanalytics.activities.SpendAnalyticsMainActivity;
import com.paytmbank.walletnew.passbook.statementDownload.activity.StatementDownloadActivity;
import com.paytmbank.walletnew.passbook.subWallet.PassbookDetailInfoActivity;
import com.paytmbank.walletnew.passbook.subWallet.PassbookSubwalletActivity;
import com.paytmbank.walletnew.passbook.subWallet.WalletLandingPageActivity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.passbook.utility.PassbookType;
import com.paytmbank.walletnew.utilitycommon.P2bListenerProvider;
import com.paytmbank.walletnew.walletwrapper.WalletBaseActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\u001c\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u000ej\u0002`\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/paytmbank/walletnew/provider/WalletPassbookInitActivity;", "Lcom/paytmbank/walletnew/walletwrapper/WalletBaseActivity;", "<init>", "()V", "isToWaitForFinish", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "checkForDeepLinkIntent", "context", "Landroid/content/Context;", "deepLinkData", "Lnet/one97/paytm/deeplink/DeepLinkData;", "Lcom/paytmbank/walletnew/walletlibalias/WalletDeepLinkData;", "setClearTop", SDKConstants.PUSH_FROM_INTENT, "Landroid/content/Intent;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WalletPassbookInitActivity extends WalletBaseActivity {
    private final boolean isToWaitForFinish;

    private final void setClearTop(Intent intent) {
        intent.setFlags(335544320);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            P2bListenerProvider.INSTANCE.getInstance();
            PassbookHelper.getInstance();
            DeepLinkData deepLinkData = (DeepLinkData) getIntent().getParcelableExtra("EXTRA_DEEP_LINK_DATA");
            if (deepLinkData != null) {
                checkForDeepLinkIntent(this, deepLinkData);
            }
            if (this.isToWaitForFinish) {
                return;
            }
            finish();
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            finish();
        }
    }

    private final void checkForDeepLinkIntent(Context context, DeepLinkData deepLinkData) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        Integer numValueOf;
        String queryParameter4;
        Integer numValueOf2;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        String mFeatureType = deepLinkData.getMFeatureType();
        String urlType = deepLinkData.getUrlType();
        if (StringsKt.equals("redeem_gv", urlType, true)) {
            Intent intent = new Intent(context, (Class<?>) GiftVoucherRedeemActivity.class);
            setClearTop(intent);
            startActivity(intent);
            return;
        }
        String queryParameter10 = null;
        if (StringsKt.equals("transaction_detail", urlType, true)) {
            Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri != null) {
                queryParameter9 = mDeepLinkUri.getQueryParameter("id");
            } else {
                queryParameter9 = null;
            }
            Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri2 != null) {
                queryParameter10 = mDeepLinkUri2.getQueryParameter("system");
            }
            if (StringsKt.equals("wallet", queryParameter10, true)) {
                Intent intent2 = new Intent(context, (Class<?>) PassbookDetailInfoActivity.class);
                intent2.putExtra("id", queryParameter9);
                setClearTop(intent2);
                context.startActivity(intent2);
                return;
            }
            return;
        }
        if (StringsKt.equals("passbook", urlType, true)) {
            if (StringsKt.equals(AddMoneyDeepLinkConstant.FEATURE_TYPE_STATEMENT, deepLinkData.getMFeatureType(), true) && deepLinkData.getMDeepLinkUri() != null) {
                Uri mDeepLinkUri3 = deepLinkData.getMDeepLinkUri();
                String str = unxpZGuGQEiNMG.gBvYiKGZVp;
                if (mDeepLinkUri3 != null) {
                    queryParameter8 = mDeepLinkUri3.getQueryParameter(str);
                } else {
                    queryParameter8 = null;
                }
                if (StringsKt.equals("fastag", queryParameter8, true)) {
                    Intent intent3 = new Intent(this, (Class<?>) StatementDownloadActivity.class);
                    intent3.putExtra("CallingFragment", StatementDownloadActivity.TRANSACTION_TOLL_PASSAGE_HISTORY_FRAGMENT);
                    setClearTop(intent3);
                    startActivity(intent3);
                    return;
                }
                Uri mDeepLinkUri4 = deepLinkData.getMDeepLinkUri();
                if (mDeepLinkUri4 != null) {
                    queryParameter10 = mDeepLinkUri4.getQueryParameter(str);
                }
                if (StringsKt.equals("wallet", queryParameter10, true)) {
                    Intent intent4 = new Intent(this, (Class<?>) StatementDownloadActivity.class);
                    intent4.putExtra("header_title", "Request Statement");
                    intent4.putExtra("CallingFragment", StatementDownloadActivity.PASSBOOK_WALLET_FRAGMENT);
                    startActivityForResult(intent4, 131);
                    return;
                }
                return;
            }
            if (StringsKt.equals(AddMoneyDeepLinkConstant.FEATURE_TYPE_SPEND_ANALYTICS, deepLinkData.getMFeatureType(), true)) {
                Intent intent5 = new Intent(this, (Class<?>) SpendAnalyticsMainActivity.class);
                setClearTop(intent5);
                startActivity(intent5);
                return;
            }
            return;
        }
        if (StringsKt.equals("cash_wallet", urlType, true) && StringsKt.equals("cash_ledger", mFeatureType, true)) {
            Uri mDeepLinkUri5 = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri5 != null) {
                queryParameter = mDeepLinkUri5.getQueryParameter("tab");
            } else {
                queryParameter = null;
            }
            if (StringsKt.equals(AddMoneyDeepLinkConstant.QUERY_PREPAID_WALLET, queryParameter, true)) {
                Intent intent6 = new Intent(context, (Class<?>) PassbookL2Activity.class);
                intent6.putExtra(CJRConstants.Passbook_TYPE, PassbookType.PAYTM_WALLET.getValue());
                setClearTop(intent6);
                startActivity(intent6);
                return;
            }
            if (StringsKt.equals("gift_voucher", queryParameter, true)) {
                Intent intent7 = new Intent(this, (Class<?>) PassbookSubwalletActivity.class);
                intent7.putExtra("sub_wallet_type", PassbookType.GIFT_VOUCHER.getValue());
                intent7.putExtra("display_name", getString(KOcix7AQ.uam_gv_gift_vouchere));
                setClearTop(intent7);
                startActivity(intent7);
                return;
            }
            if (StringsKt.equals("fastag", queryParameter, true)) {
                Intent intent8 = new Intent(this, (Class<?>) PassbookSubwalletActivity.class);
                intent8.putExtra("sub_wallet_type", PassbookType.TOLL.getValue());
                intent8.putExtra("display_name", getString(KOcix7AQ.wallet_passbook_fastag));
                setClearTop(intent8);
                startActivity(intent8);
                return;
            }
            if (StringsKt.equals("manage_fastag", queryParameter, true)) {
                String stringFromGTM = PassbookHelper.getImplListener().getStringFromGTM(CJRConstants.PASS_MANAGE_FASTAG_DEEPLINK_KEY);
                if (!TextUtils.isEmpty(stringFromGTM)) {
                    IPassbookListener implListener = PassbookHelper.getImplListener();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    implListener.fireDeeplink(stringFromGTM, (Activity) context);
                    return;
                }
                return;
            }
            if (StringsKt.equals(AddMoneyDeepLinkConstant.QUERY_SUB_WALLET, queryParameter, true)) {
                Uri mDeepLinkUri6 = deepLinkData.getMDeepLinkUri();
                if (mDeepLinkUri6 != null) {
                    queryParameter3 = mDeepLinkUri6.getQueryParameter("subWalletType");
                } else {
                    queryParameter3 = null;
                }
                if (!TextUtils.isEmpty(queryParameter3)) {
                    try {
                        Uri mDeepLinkUri7 = deepLinkData.getMDeepLinkUri();
                        if (mDeepLinkUri7 != null && (queryParameter7 = mDeepLinkUri7.getQueryParameter("subWalletType")) != null) {
                            numValueOf = Integer.valueOf(Integer.parseInt(queryParameter7));
                        } else {
                            numValueOf = null;
                        }
                        Intent intent9 = new Intent(context, (Class<?>) PassbookL2Activity.class);
                        intent9.putExtra(CJRConstants.Passbook_TYPE, numValueOf);
                        Uri mDeepLinkUri8 = deepLinkData.getMDeepLinkUri();
                        if (mDeepLinkUri8 != null) {
                            queryParameter4 = mDeepLinkUri8.getQueryParameter(AddMoneyDeepLinkConstant.QUERY_PARAMETER_WALLET_ID);
                        } else {
                            queryParameter4 = null;
                        }
                        if (!TextUtils.isEmpty(queryParameter4)) {
                            try {
                                Uri mDeepLinkUri9 = deepLinkData.getMDeepLinkUri();
                                if (mDeepLinkUri9 != null && (queryParameter5 = mDeepLinkUri9.getQueryParameter(AddMoneyDeepLinkConstant.QUERY_PARAMETER_WALLET_ID)) != null) {
                                    numValueOf2 = Integer.valueOf(Integer.parseInt(queryParameter5));
                                } else {
                                    numValueOf2 = null;
                                }
                                Intrinsics.checkNotNull(intent9.putExtra("clicked_wallet_id", numValueOf2));
                            } catch (Exception e10) {
                                HicDZW.zDWsfFRp(e10);
                            }
                        }
                        Uri mDeepLinkUri10 = deepLinkData.getMDeepLinkUri();
                        if (mDeepLinkUri10 != null) {
                            queryParameter6 = mDeepLinkUri10.getQueryParameter(AddMoneyDeepLinkConstant.QUERY_PARAMETER_ISSUER_ID);
                        } else {
                            queryParameter6 = null;
                        }
                        if (!TextUtils.isEmpty(queryParameter6)) {
                            Uri mDeepLinkUri11 = deepLinkData.getMDeepLinkUri();
                            if (mDeepLinkUri11 != null) {
                                queryParameter10 = mDeepLinkUri11.getQueryParameter(AddMoneyDeepLinkConstant.QUERY_PARAMETER_ISSUER_ID);
                            }
                            intent9.putExtra(CJRConstants.CLICKED_WALLET_ISSUER_ID, queryParameter10);
                        }
                        intent9.setFlags(603979776);
                        startActivity(intent9);
                        return;
                    } catch (Exception e11) {
                        HicDZW.zDWsfFRp(e11);
                        return;
                    }
                }
            }
            if (StringsKt.equals(AddMoneyDeepLinkConstant.QUERY_SUB_WALLET, queryParameter, true)) {
                Uri mDeepLinkUri12 = deepLinkData.getMDeepLinkUri();
                if (mDeepLinkUri12 != null) {
                    queryParameter2 = mDeepLinkUri12.getQueryParameter(AddMoneyDeepLinkConstant.QUERY_PARAMETER_CTA_TYPE);
                } else {
                    queryParameter2 = null;
                }
                if (!TextUtils.isEmpty(queryParameter2)) {
                    Uri mDeepLinkUri13 = deepLinkData.getMDeepLinkUri();
                    if (mDeepLinkUri13 != null) {
                        queryParameter10 = mDeepLinkUri13.getQueryParameter(AddMoneyDeepLinkConstant.QUERY_PARAMETER_CTA_TYPE);
                    }
                    if (StringsKt.equals(queryParameter10, "onhold", true)) {
                        startActivity(new Intent(this, (Class<?>) WalletLandingPageActivity.class));
                        return;
                    }
                    return;
                }
            }
            if (StringsKt.equals("slfd_from_passbook", queryParameter, true)) {
                Intent intent10 = new Intent();
                intent10.setAction("slfd_from_passbook");
                PassbookHelper.getImplListener().openActivityWithAction(this, intent10);
            }
        }
    }
}
