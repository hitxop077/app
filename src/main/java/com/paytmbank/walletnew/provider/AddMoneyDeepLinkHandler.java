package com.paytmbank.walletnew.provider;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.paytmbank.walletnew.gv.view.AddMoneyToGVActivity;
import com.paytmbank.walletnew.gv.view.AddMoneyToGVStatusActivity;
import com.paytmbank.walletnew.gv.view.AddMoneyToGvSelfStatusActivity;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.statementDownload.activity.StatementDownloadActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.IAddMoneyListener;
import com.paytmbank.walletnew.utilitycommon.NearbyPoints;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.view.NearByAddMoneyActivity;
import com.paytmbank.walletnew.walletaddmoney.toppb.view.AddMoneyToPPBActivity;
import com.paytmbank.walletnew.walletaddmoney.towallet.view.AddMoneyToWalletPostTxnActivity;
import com.paytmbank.walletnew.walletlanding.view.AddMoneyNewActivity;
import java.nio.charset.Charset;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.deeplink.DeepLinkData;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.LNd998w;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u00060\rj\u0002`\u000eJ\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u000e\u0010\f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000eJ\u001a\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0005H\u0002R\u001b\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/paytmbank/walletnew/provider/AddMoneyDeepLinkHandler;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "Ljava/lang/String;", "canHandleDeepLink", "", "deepLinkData", "Lnet/one97/paytm/deeplink/DeepLinkData;", "Lcom/paytmbank/walletnew/walletlibalias/WalletDeepLinkData;", "handleDeepLink", "Lcom/paytmbank/walletnew/provider/BankDeepLinkResult;", "context", "Landroid/content/Context;", "updateH5AAMDeepLink", "h5AAMDeepLink", SFMiYa.INTENT_QUERY, "getFormattedAmountValue", "", "deepLinkAmount", "Companion", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddMoneyDeepLinkHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static AddMoneyDeepLinkHandler addmoneyDeepLinkHandlerInstance;
    private final String TAG = AddMoneyDeepLinkHandler.class.getSimpleName();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/paytmbank/walletnew/provider/AddMoneyDeepLinkHandler$Companion;", "", "<init>", "()V", "addmoneyDeepLinkHandlerInstance", "Lcom/paytmbank/walletnew/provider/AddMoneyDeepLinkHandler;", "getInstance", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final AddMoneyDeepLinkHandler getInstance() {
            if (AddMoneyDeepLinkHandler.addmoneyDeepLinkHandlerInstance == null) {
                AddMoneyDeepLinkHandler.addmoneyDeepLinkHandlerInstance = new AddMoneyDeepLinkHandler();
            }
            return AddMoneyDeepLinkHandler.addmoneyDeepLinkHandlerInstance;
        }

        public Companion() {
        }
    }

    private final double getFormattedAmountValue(String deepLinkAmount) {
        if (TextUtils.isEmpty(deepLinkAmount)) {
            return 0.0d;
        }
        try {
            return Double.parseDouble(deepLinkAmount);
        } catch (Exception e10) {
            e10.getMessage();
            return 0.0d;
        }
    }

    @JvmStatic
    public static final AddMoneyDeepLinkHandler getInstance() {
        return INSTANCE.getInstance();
    }

    private final String updateH5AAMDeepLink(String h5AAMDeepLink, String query) {
        String str;
        Iterator it2 = StringsKt.split$default((CharSequence) h5AAMDeepLink, new String[]{"&"}, false, 0, 6, (Object) null).iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            if (StringsKt.startsWith$default(str2, "data=", false, 2, (Object) null)) {
                int length = str2.length();
                try {
                    String strSubstring = str2.substring(5, length);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    byte[] bArrDecode = Base64.decode(StringsKt.removeSuffix(StringsKt.removePrefix(strSubstring, (CharSequence) "\""), (CharSequence) "\""), 0);
                    Intrinsics.checkNotNull(bArrDecode);
                    Charset charsetForName = Charset.forName("UTF-8");
                    Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                    JSONObject jSONObject = new JSONObject(new String(bArrDecode, charsetForName));
                    String string = jSONObject.getString("params");
                    if (string == null || string.length() == 0) {
                        str = "?" + query;
                    } else {
                        str = string + "&" + query;
                    }
                    if (str.length() > 0) {
                        jSONObject.put("params", str);
                        String string2 = jSONObject.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        byte[] bytes = string2.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        String strEncodeToString = Base64.encodeToString(bytes, 2);
                        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) h5AAMDeepLink, "data=", 0, false, 6, (Object) null);
                        Intrinsics.checkNotNull(strEncodeToString);
                        return StringsKt.replaceRange((CharSequence) h5AAMDeepLink, iIndexOf$default + 5, iIndexOf$default + length, (CharSequence) strEncodeToString).toString();
                    }
                    continue;
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        }
        return "";
    }

    public final boolean canHandleDeepLink(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (StringsKt.equals$default(deepLinkData.getUrlType(), "cash_wallet", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "wallet-addmoney", false, 2, null)) {
            String mFeatureType = deepLinkData.getMFeatureType();
            if (!StringsKt.equals(mFeatureType, AddMoneyDeepLinkConstant.FEATURE_TYPE_TXN_DETAILS, true)) {
                AddMoneyDeepLinkConstant addMoneyDeepLinkConstant = AddMoneyDeepLinkConstant.INSTANCE;
                if (StringsKt.equals$default(mFeatureType, addMoneyDeepLinkConstant.getWALLET_FEATURE_TYPE_ADD_MONEY(), false, 2, null) || StringsKt.equals$default(mFeatureType, addMoneyDeepLinkConstant.getWALLET_FEATURE_TYPE_UNIVERSAL_ADD_MONEY(), false, 2, null) || StringsKt.equals$default(mFeatureType, addMoneyDeepLinkConstant.getWALLET_FEATURE_TYPE_BANK_LANDING(), false, 2, null) || StringsKt.equals(mFeatureType, AddMoneyDeepLinkConstant.FEATURE_TYPE_GV_TXN_DETAILS, true) || StringsKt.equals(mFeatureType, addMoneyDeepLinkConstant.getNEARBY_ADDMONEY_FEATURE_TYPE(), true) || StringsKt.equals(mFeatureType, addMoneyDeepLinkConstant.getADD_MONEY_WALLET_STATEMENT_FEATURE_TYPE(), true) || StringsKt.equals(mFeatureType, addMoneyDeepLinkConstant.getADD_MONEY_GIFT_PAYTM_CASH(), true)) {
                }
            }
            return true;
        }
        return false;
    }

    public final String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0211  */
    /* JADX WARN: Code duplicated, block: B:103:0x0216  */
    /* JADX WARN: Code duplicated, block: B:105:0x0219  */
    /* JADX WARN: Code duplicated, block: B:112:0x0231  */
    /* JADX WARN: Code duplicated, block: B:113:0x0236  */
    /* JADX WARN: Code duplicated, block: B:119:0x0246  */
    /* JADX WARN: Code duplicated, block: B:120:0x024b  */
    /* JADX WARN: Code duplicated, block: B:126:0x025c  */
    /* JADX WARN: Code duplicated, block: B:127:0x0265  */
    /* JADX WARN: Code duplicated, block: B:133:0x0279  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:86:0x01af  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b6  */
    public final BankDeepLinkResult handleDeepLink(Context context, DeepLinkData deepLinkData) {
        Uri mDeepLinkUri;
        String queryParameter;
        Intent gvOrAddMoneyIntent;
        Uri mDeepLinkUri2;
        String queryParameter2;
        Uri mDeepLinkUri3;
        String queryParameter3;
        Uri mDeepLinkUri4;
        String queryParameter4;
        Uri mDeepLinkUri5;
        Boolean boolValueOf;
        String queryParameter5;
        double formattedAmountValue;
        Intrinsics.checkNotNullParameter(context, "context");
        if (deepLinkData == null) {
            return new BankDeepLinkResult.Error("Deeplink data is null");
        }
        Intent intent = null;
        if (StringsKt.equals$default(deepLinkData.getMFeatureType(), "wallet-addmoney", false, 2, null)) {
            mDeepLinkUri = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri != null) {
                queryParameter = mDeepLinkUri.getQueryParameter("tab");
            } else {
                queryParameter = null;
            }
            if (queryParameter == null) {
            }
            gvOrAddMoneyIntent = AddMoneySdkHelper.INSTANCE.getGvOrAddMoneyIntent(context, queryParameter);
            mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri2 != null) {
                queryParameter2 = mDeepLinkUri2.getQueryParameter("amount");
            } else {
                queryParameter2 = null;
            }
            if (queryParameter2 != null) {
                formattedAmountValue = getFormattedAmountValue(queryParameter2);
                if (formattedAmountValue != 0.0d) {
                    gvOrAddMoneyIntent.putExtra("amount", formattedAmountValue);
                }
            }
            mDeepLinkUri3 = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri3 != null) {
                queryParameter3 = mDeepLinkUri3.getQueryParameter("blocker");
            } else {
                queryParameter3 = null;
            }
            if (queryParameter3 != null) {
                gvOrAddMoneyIntent.putExtra("blocker", queryParameter3);
            }
            mDeepLinkUri4 = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri4 != null) {
                queryParameter4 = mDeepLinkUri4.getQueryParameter("take_to_pg_page");
            } else {
                queryParameter4 = null;
            }
            if (queryParameter4 != null) {
                gvOrAddMoneyIntent.putExtra("take_to_pg_page", queryParameter4);
            }
            mDeepLinkUri5 = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri5 != null) {
                boolValueOf = Boolean.valueOf(mDeepLinkUri5.getBooleanQueryParameter(CJRWalletConstants.AM_KEY_WALLET_SKIP_LOGOUT, false));
            } else {
                boolValueOf = null;
            }
            if (boolValueOf != null) {
                gvOrAddMoneyIntent.putExtra(CJRWalletConstants.AM_KEY_WALLET_SKIP_LOGOUT, boolValueOf.booleanValue());
            }
            Uri mDeepLinkUri6 = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri6 != null) {
            }
            if (queryParameter5 != null) {
                gvOrAddMoneyIntent.putExtra("source", queryParameter5);
            }
            intent = gvOrAddMoneyIntent;
        } else {
            String mFeatureType = deepLinkData.getMFeatureType();
            AddMoneyDeepLinkConstant addMoneyDeepLinkConstant = AddMoneyDeepLinkConstant.INSTANCE;
            if (StringsKt.equals$default(mFeatureType, addMoneyDeepLinkConstant.getWALLET_FEATURE_TYPE_ADD_MONEY(), false, 2, null)) {
                mDeepLinkUri = deepLinkData.getMDeepLinkUri();
                if (mDeepLinkUri != null) {
                    queryParameter = mDeepLinkUri.getQueryParameter("tab");
                } else {
                    queryParameter = null;
                }
                if (queryParameter == null && Intrinsics.areEqual(queryParameter, AddMoneyDeepLinkConstant.TAB_AUTOMATIC_ADD_MONEY)) {
                    AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
                    IAddMoneyListener addMoneyListener = companion.getAddMoneyListener();
                    AddMoneyDeepLinkConstant addMoneyDeepLinkConstant2 = AddMoneyDeepLinkConstant.INSTANCE;
                    String stringfromGTM = addMoneyListener.getStringfromGTM(addMoneyDeepLinkConstant2.getAM_H5_AAM_DEEP_LINK(), addMoneyDeepLinkConstant2.getAM_H5_AAM_DEFAULT_DEEP_LINK());
                    Uri mDeepLinkUri7 = deepLinkData.getMDeepLinkUri();
                    String strUpdateH5AAMDeepLink = updateH5AAMDeepLink(stringfromGTM, mDeepLinkUri7 != null ? mDeepLinkUri7.getQuery() : null);
                    if (strUpdateH5AAMDeepLink.length() == 0) {
                        strUpdateH5AAMDeepLink = companion.getAddMoneyListener().getStringfromGTM(addMoneyDeepLinkConstant2.getAM_H5_AAM_ULTIMATE_DEEP_LINK(), addMoneyDeepLinkConstant2.getAM_H5_AAM_ULTIMATE_DEFAULT_DEEP_LINK());
                    }
                    companion.getAddMoneyListener().handleDeepLink(context, strUpdateH5AAMDeepLink, null);
                    return BankDeepLinkResult.Success.INSTANCE;
                }
                gvOrAddMoneyIntent = AddMoneySdkHelper.INSTANCE.getGvOrAddMoneyIntent(context, queryParameter);
                mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
                if (mDeepLinkUri2 != null) {
                    queryParameter2 = mDeepLinkUri2.getQueryParameter("amount");
                } else {
                    queryParameter2 = null;
                }
                if (queryParameter2 != null) {
                    formattedAmountValue = getFormattedAmountValue(queryParameter2);
                    if (formattedAmountValue != 0.0d && gvOrAddMoneyIntent != null) {
                        gvOrAddMoneyIntent.putExtra("amount", formattedAmountValue);
                    }
                }
                mDeepLinkUri3 = deepLinkData.getMDeepLinkUri();
                if (mDeepLinkUri3 != null) {
                    queryParameter3 = mDeepLinkUri3.getQueryParameter("blocker");
                } else {
                    queryParameter3 = null;
                }
                if (queryParameter3 != null && gvOrAddMoneyIntent != null) {
                    gvOrAddMoneyIntent.putExtra("blocker", queryParameter3);
                }
                mDeepLinkUri4 = deepLinkData.getMDeepLinkUri();
                if (mDeepLinkUri4 != null) {
                    queryParameter4 = mDeepLinkUri4.getQueryParameter("take_to_pg_page");
                } else {
                    queryParameter4 = null;
                }
                if (queryParameter4 != null && gvOrAddMoneyIntent != null) {
                    gvOrAddMoneyIntent.putExtra("take_to_pg_page", queryParameter4);
                }
                mDeepLinkUri5 = deepLinkData.getMDeepLinkUri();
                if (mDeepLinkUri5 != null) {
                    boolValueOf = Boolean.valueOf(mDeepLinkUri5.getBooleanQueryParameter(CJRWalletConstants.AM_KEY_WALLET_SKIP_LOGOUT, false));
                } else {
                    boolValueOf = null;
                }
                if (boolValueOf != null && gvOrAddMoneyIntent != null) {
                    gvOrAddMoneyIntent.putExtra(CJRWalletConstants.AM_KEY_WALLET_SKIP_LOGOUT, boolValueOf.booleanValue());
                }
                Uri mDeepLinkUri8 = deepLinkData.getMDeepLinkUri();
                queryParameter5 = mDeepLinkUri8 != null ? mDeepLinkUri8.getQueryParameter("source") : null;
                if (queryParameter5 != null && queryParameter5.length() != 0) {
                    gvOrAddMoneyIntent.putExtra("source", queryParameter5);
                }
            } else if (StringsKt.equals$default(deepLinkData.getMFeatureType(), addMoneyDeepLinkConstant.getWALLET_FEATURE_TYPE_UNIVERSAL_ADD_MONEY(), false, 2, null)) {
                intent = new Intent(context, (Class<?>) AddMoneyNewActivity.class);
            } else if (StringsKt.equals$default(deepLinkData.getMFeatureType(), addMoneyDeepLinkConstant.getWALLET_FEATURE_TYPE_BANK_LANDING(), false, 2, null)) {
                gvOrAddMoneyIntent = new Intent(context, (Class<?>) AddMoneyToPPBActivity.class);
                Uri mDeepLinkUri9 = deepLinkData.getMDeepLinkUri();
                String queryParameter6 = mDeepLinkUri9 != null ? mDeepLinkUri9.getQueryParameter("amount") : null;
                Uri mDeepLinkUri10 = deepLinkData.getMDeepLinkUri();
                String queryParameter7 = mDeepLinkUri10 != null ? mDeepLinkUri10.getQueryParameter("hide_isa_fd") : null;
                if (queryParameter7 != null) {
                    gvOrAddMoneyIntent.putExtra("hide_isa_fd", queryParameter7);
                }
                Uri mDeepLinkUri11 = deepLinkData.getMDeepLinkUri();
                String queryParameter8 = mDeepLinkUri11 != null ? mDeepLinkUri11.getQueryParameter(AddMoneyConstants.EXTRA_SLFD_STATUS) : null;
                if (queryParameter8 != null) {
                    gvOrAddMoneyIntent.putExtra(AddMoneyConstants.EXTRA_SLFD_STATUS, queryParameter8);
                }
                Uri mDeepLinkUri12 = deepLinkData.getMDeepLinkUri();
                String queryParameter9 = mDeepLinkUri12 != null ? mDeepLinkUri12.getQueryParameter(AddMoneyConstants.EXTRA_SLFD_BALANCE) : null;
                if (queryParameter9 != null) {
                    gvOrAddMoneyIntent.putExtra(AddMoneyConstants.EXTRA_SLFD_BALANCE, queryParameter9);
                }
                if (queryParameter6 != null) {
                    gvOrAddMoneyIntent.putExtra("amount", queryParameter6);
                }
            } else if (StringsKt.equals(deepLinkData.getMFeatureType(), AddMoneyDeepLinkConstant.FEATURE_TYPE_TXN_DETAILS, true)) {
                gvOrAddMoneyIntent = new Intent(context, (Class<?>) AddMoneyToWalletPostTxnActivity.class);
                Uri mDeepLinkUri13 = deepLinkData.getMDeepLinkUri();
                String queryParameter10 = mDeepLinkUri13 != null ? mDeepLinkUri13.getQueryParameter("orderId") : null;
                if (queryParameter10 != null) {
                    gvOrAddMoneyIntent.putExtra("order_id", queryParameter10);
                }
                gvOrAddMoneyIntent.putExtra("key_source", AddMoneyDeepLinkConstant.QUERY_PARAMETER_ORDER_DETAIL);
            } else if (StringsKt.equals(deepLinkData.getMFeatureType(), AddMoneyDeepLinkConstant.FEATURE_TYPE_GV_TXN_DETAILS, true)) {
                Uri mDeepLinkUri14 = deepLinkData.getMDeepLinkUri();
                String queryParameter11 = mDeepLinkUri14 != null ? mDeepLinkUri14.getQueryParameter(AddMoneyDeepLinkConstant.QUERY_PARAMETER_TARGET_MOBILE) : null;
                String strFk0tr = LNd998w.fk0tr(context);
                gvOrAddMoneyIntent = (TextUtils.isEmpty(queryParameter11) || TextUtils.isEmpty(strFk0tr) || StringsKt.equals(strFk0tr, queryParameter11, true)) ? new Intent(context, (Class<?>) AddMoneyToGvSelfStatusActivity.class) : new Intent(context, (Class<?>) AddMoneyToGVStatusActivity.class);
                Uri mDeepLinkUri15 = deepLinkData.getMDeepLinkUri();
                String queryParameter12 = mDeepLinkUri15 != null ? mDeepLinkUri15.getQueryParameter("orderId") : null;
                if (queryParameter12 != null) {
                    gvOrAddMoneyIntent.putExtra("order_id", queryParameter12);
                }
                gvOrAddMoneyIntent.putExtra("key_source", AddMoneyDeepLinkConstant.QUERY_PARAMETER_ORDER_DETAIL);
            } else if (StringsKt.equals(deepLinkData.getMFeatureType(), addMoneyDeepLinkConstant.getNEARBY_ADDMONEY_FEATURE_TYPE(), true)) {
                gvOrAddMoneyIntent = new Intent(context, (Class<?>) NearByAddMoneyActivity.class);
                Uri mDeepLinkUri16 = deepLinkData.getMDeepLinkUri();
                String queryParameter13 = mDeepLinkUri16 != null ? mDeepLinkUri16.getQueryParameter("destination") : null;
                if (StringsKt.equals$default(queryParameter13, AddMoneyDeepLinkConstant.DESTINATION_TO_WALLET, false, 2, null)) {
                    gvOrAddMoneyIntent.putExtra(AddMoneyConstants.EXTRA_NEARBY_POINTS, NearbyPoints.NEARBY_CASH_POINT.getIdentifier());
                } else if (StringsKt.equals$default(queryParameter13, AddMoneyDeepLinkConstant.DESTINATION_TO_BANK, false, 2, null)) {
                    gvOrAddMoneyIntent.putExtra(AddMoneyConstants.EXTRA_NEARBY_POINTS, NearbyPoints.NEARBY_BANKING_POINT.getIdentifier());
                }
            } else if (StringsKt.equals(addMoneyDeepLinkConstant.getADD_MONEY_WALLET_STATEMENT_FEATURE_TYPE(), deepLinkData.getMFeatureType(), true)) {
                intent = new Intent(context, (Class<?>) StatementDownloadActivity.class);
                intent.putExtra("header_title", "Request Statement");
            } else if (StringsKt.equals(addMoneyDeepLinkConstant.getADD_MONEY_GIFT_PAYTM_CASH(), deepLinkData.getMFeatureType(), true)) {
                intent = new Intent(context, (Class<?>) AddMoneyToGVActivity.class);
                intent.putExtra(AddMoneyDeepLinkConstant.IS_FOR_FRIENDS, true);
            }
            intent = gvOrAddMoneyIntent;
        }
        if (intent == null) {
            return new BankDeepLinkResult.Error("intent data is null");
        }
        PassbookHelper.getInstance();
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        return BankDeepLinkResult.Success.INSTANCE;
    }
}
