package com.paytmbank.walletnew;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.beans.PBCJRLedgerV2;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.passbook.utility.PassbookType;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.WalletEncryptedResult;
import com.paytmbank.walletnew.utilitycommon.WalletNetworkDataEncryption;
import com.paytmbank.walletnew.walletforMT.WalletAPIConstant;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import javax.crypto.NoSuchPaddingException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AQlgAz {
    public static boolean aXYSYCVY;
    public static final AQlgAz eszJ2B0a = new AQlgAz();

    public final void aXYSYCVY(Context context, int i10, String subwalletName, String selectedFilter, HQRREN txnSuccessListener, SKLHgO6 errorResponseHandler, int i11) throws JSONException {
        String strRjljd6i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(subwalletName, "subwalletName");
        Intrinsics.checkNotNullParameter(selectedFilter, "selectedFilter");
        Intrinsics.checkNotNullParameter(txnSuccessListener, "txnSuccessListener");
        Intrinsics.checkNotNullParameter(errorResponseHandler, "errorResponseHandler");
        if (aXYSYCVY) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("request", eszJ2B0a(i10, subwalletName, selectedFilter, i11));
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strQLLw0g = NaInibRC.rjljd6i().qLLw0g();
        if (strQLLw0g == null || !URLUtil.isValidUrl(strQLLw0g)) {
            return;
        }
        String strAXYSYCVY = p497q7.Lx1jI.aXYSYCVY(context, strQLLw0g);
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("Accept-Encoding", "gzip");
        SSyfW.MY3jR mY3jR = SSyfW.eszJ2B0a;
        map.putAll(mY3jR.aXYSYCVY());
        String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        HTkVBZ3.eszJ2B0a(context).aXYSYCVY(new MwFCYRl(strAXYSYCVY, txnSuccessListener, errorResponseHandler, new QpOuCt(), mY3jR.aXYSYCVY(), map, string, PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.USER_FACING, AQlgAz.class.getSimpleName()));
    }

    public final void eLbhX59K(Context context, HQRREN successListener, SKLHgO6 errorListener) {
        Intrinsics.checkNotNullParameter(successListener, "successListener");
        Intrinsics.checkNotNullParameter(errorListener, "errorListener");
        String stringFromGTM = PassbookHelper.getImplListener().getStringFromGTM(Mjg9EEu.eszJ2B0a.zDWsfFRp());
        if (TextUtils.isEmpty(stringFromGTM)) {
            return;
        }
        HashMap map = new HashMap();
        String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(context);
        if (strZDWsfFRp == null) {
            strZDWsfFRp = "";
        }
        map.put("ssotoken", strZDWsfFRp);
        map.put("Accept-Encoding", "gzip");
        map.put("Content-Type", "application/json");
        HTkVBZ3.eszJ2B0a(context).aXYSYCVY(new MwFCYRl(stringFromGTM, successListener, errorListener, new UserCheckSubscriptionStatus(null, null, null, null, 15, null), null, map, null, PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.USER_FACING, AQlgAz.class.getSimpleName()));
    }

    public final JSONObject eszJ2B0a(int i10, String str, String str2, int i11) throws JSONException {
        new JSONObject();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("userGuid", "");
        jSONObject.put("startLimit", i11);
        jSONObject.put("lastLimit", 20);
        JSONObject jSONObject2 = new JSONObject();
        ArrayList arrayList = new ArrayList();
        if (i10 == PassbookType.TOLL.getValue()) {
            arrayList.add("TOLL");
            jSONObject2.put("subWalletType", new JSONArray((Collection) arrayList));
            jSONObject.put("subWalletParams", jSONObject2);
            jSONObject.put("walletTransactiontype", "ALL");
        } else if (i10 == PassbookType.GIFT_VOUCHER.getValue()) {
            arrayList.add(AddMoneyConstants.ADD_MONEY_DESTINATION_GV);
            jSONObject2.put("subWalletType", new JSONArray((Collection) arrayList));
            jSONObject.put("subWalletParams", jSONObject2);
            jSONObject.put("walletTransactiontype", "ALL");
        } else if (i10 == PassbookType.LOYALTY_WALLET_TYPE_7.getValue()) {
            arrayList.add("CLOSED_LOOP_WALLET");
            jSONObject2.put("subWalletType", new JSONArray((Collection) arrayList));
            jSONObject.put("subWalletParams", jSONObject2);
            jSONObject.put("walletTransactiontype", "ALL");
        } else if (i10 == PassbookType.LOYALTY_WALLET.getValue()) {
            arrayList.add("CASHBACK");
            jSONObject2.put("subWalletType", new JSONArray((Collection) arrayList));
            jSONObject.put("subWalletParams", jSONObject2);
            jSONObject.put("walletTransactiontype", "ALL");
        } else if (i10 == PassbookType.ALLOWALANCE_WALLET.getValue()) {
            arrayList.add("CLOSED_LOOP_SUB_WALLET");
            jSONObject2.put("subWalletType", new JSONArray((Collection) arrayList));
            jSONObject.put("subWalletParams", jSONObject2);
            jSONObject.put("walletTransactiontype", "ALL");
        } else if (i10 == PassbookType.FOOD_WALLET.getValue()) {
            arrayList.add(SFConstants.FOOD);
            jSONObject2.put("subWalletType", new JSONArray((Collection) arrayList));
            jSONObject.put("subWalletParams", jSONObject2);
            jSONObject.put("walletTransactiontype", "ALL");
        } else {
            if (str == null || p497q7.IJQvNt.aXYSYCVY(str) || StringsKt.equals("MAIN", str, true)) {
                arrayList.add("PAYTM WALLET");
            } else {
                arrayList.add(str);
            }
            jSONObject2.put("subWalletType", new JSONArray((Collection) arrayList));
            jSONObject.put("subWalletParams", jSONObject2);
            jSONObject.put("walletTransactiontype", "ALL");
        }
        jSONObject2.put("subWalletType", new JSONArray((Collection) arrayList));
        jSONObject.put("subWalletParams", jSONObject2);
        if (TextUtils.isEmpty(str2)) {
            jSONObject.put("walletTransactiontype", "ALL");
            return jSONObject;
        }
        jSONObject.put("walletTransactiontype", str2);
        return jSONObject;
    }

    public final void ivfTYNl(Context context, HQRREN successListener, SKLHgO6 errorListener) {
        String strRjljd6i;
        Intrinsics.checkNotNullParameter(successListener, "successListener");
        Intrinsics.checkNotNullParameter(errorListener, "errorListener");
        String strDUI84 = NaInibRC.rjljd6i().dUI84();
        if (TextUtils.isEmpty(strDUI84)) {
            return;
        }
        HashMap map = new HashMap();
        String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        map.put("Content-Type", "application/json");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ppiType", AddMoneyConstants.ADD_MONEY_DESTINATION_GV);
            jSONObject2.put("ppiStatus", "UNCLAIMED");
            jSONObject.put("request", jSONObject2);
            jSONObject.put("operationType", "SALES_TO_USER_CREDIT");
        } catch (JSONException unused) {
        }
        HTkVBZ3.eszJ2B0a(context).aXYSYCVY(new MwFCYRl(strDUI84, successListener, errorListener, new ZTg5voY(), null, map, jSONObject.toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.USER_FACING, AQlgAz.class.getSimpleName()));
    }

    public final void osx7Pl0E(Context context, HQRREN listener, SKLHgO6 errorListener) {
        String strRjljd6i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(errorListener, "errorListener");
        String strZDWsfFRp = NaInibRC.rjljd6i().zDWsfFRp();
        try {
            new JSONObject().put("request", new JSONObject().put("isDetailInfo", "YES"));
        } catch (JSONException unused) {
        }
        HashMap map = new HashMap();
        p497q7.VVpVRy.zDWsfFRp(context);
        String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        map.put("Accept-Encoding", "gzip");
        map.put("Content-Type", "application/json");
        HTkVBZ3.eszJ2B0a(context).aXYSYCVY(new JWMyM(strZDWsfFRp, listener, errorListener, new FgkUs1(), map, null, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.USER_FACING, AQlgAz.class.getSimpleName(), Boolean.FALSE));
    }

    public final void zDWsfFRp(Context context, int i10, String subwalletName, String selectedFilter, HQRREN txnSuccessListener, SKLHgO6 errorResponseHandler, int i11) throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String strRjljd6i;
        String strRjljd6i2;
        String keyHex;
        String ivHex;
        String keyHex2;
        String ivHex2;
        String str = "";
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(subwalletName, "subwalletName");
        Intrinsics.checkNotNullParameter(selectedFilter, "selectedFilter");
        Intrinsics.checkNotNullParameter(txnSuccessListener, "txnSuccessListener");
        Intrinsics.checkNotNullParameter(errorResponseHandler, "errorResponseHandler");
        if (aXYSYCVY) {
            return;
        }
        JSONObject jSONObjectEszJ2B0a = eszJ2B0a(i10, subwalletName, selectedFilter, i11);
        jSONObjectEszJ2B0a.put(CJRConstants.SPAYREQUEST, false);
        WalletNetworkDataEncryption walletNetworkDataEncryption = WalletNetworkDataEncryption.INSTANCE;
        WalletEncryptedResult walletEncryptedResultAesEncrypt = walletNetworkDataEncryption.aesEncrypt(jSONObjectEszJ2B0a, true);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("request", walletEncryptedResultAesEncrypt != null ? walletEncryptedResultAesEncrypt.getPayload() : null);
        WalletAPIConstant walletAPIConstant = WalletAPIConstant.INSTANCE;
        jSONObject.put("ipAddress", walletAPIConstant.getVALUE_IPADDRESS());
        jSONObject.put("platformName", walletAPIConstant.getVALUE_PLATFORM());
        jSONObject.put("operationType", walletAPIConstant.getFILTERED_USER_TXN_HISTORY());
        String strQ1ORKN = NaInibRC.rjljd6i().q1ORKN();
        if (strQ1ORKN == null || !URLUtil.isValidUrl(strQ1ORKN)) {
            return;
        }
        String strAXYSYCVY = p497q7.Lx1jI.aXYSYCVY(context, strQ1ORKN);
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("Accept-Encoding", "gzip");
        map.putAll(SSyfW.eszJ2B0a.aXYSYCVY());
        String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        try {
            String x_key = walletAPIConstant.getX_KEY();
            if (walletEncryptedResultAesEncrypt == null || (keyHex2 = walletEncryptedResultAesEncrypt.getKeyHex()) == null) {
                keyHex2 = "";
            }
            String strEncryptRSA = walletNetworkDataEncryption.encryptRSA(keyHex2);
            if (strEncryptRSA == null) {
                strEncryptRSA = "";
            }
            map.put(x_key, strEncryptRSA);
            String init_vector = walletAPIConstant.getINIT_VECTOR();
            if (walletEncryptedResultAesEncrypt == null || (ivHex2 = walletEncryptedResultAesEncrypt.getIvHex()) == null) {
                ivHex2 = "";
            }
            String strEncryptRSA2 = walletNetworkDataEncryption.encryptRSA(ivHex2);
            if (strEncryptRSA2 == null) {
                strEncryptRSA2 = "";
            }
            map.put(init_vector, strEncryptRSA2);
        } catch (Exception unused) {
        }
        String bankSSOToken2 = PassbookHelper.getImplListener().getBankSSOToken();
        if (bankSSOToken2 == null || (strRjljd6i2 = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken2)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i2);
        PBCJRLedgerV2 pBCJRLedgerV2 = new PBCJRLedgerV2();
        if (walletEncryptedResultAesEncrypt == null || (keyHex = walletEncryptedResultAesEncrypt.getKeyHex()) == null) {
            keyHex = "";
        }
        pBCJRLedgerV2.setKey(keyHex);
        if (walletEncryptedResultAesEncrypt != null && (ivHex = walletEncryptedResultAesEncrypt.getIvHex()) != null) {
            str = ivHex;
        }
        pBCJRLedgerV2.setIv(str);
        HTkVBZ3.eszJ2B0a(context).aXYSYCVY(new MwFCYRl(strAXYSYCVY, txnSuccessListener, errorResponseHandler, pBCJRLedgerV2, SSyfW.eszJ2B0a.aXYSYCVY(), map, jSONObject.toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.USER_FACING, AQlgAz.class.getSimpleName()));
    }
}
