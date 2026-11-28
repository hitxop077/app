package com.paytmbank.bankmt;

import android.content.Context;
import com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.walletnew.utilitycommon.WalletEncryptedResult;
import com.paytmbank.walletnew.utilitycommon.WalletNetworkDataEncryption;
import com.paytmbank.walletnew.walletforMT.WalletAPIConstant;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class DfHk7 {
    public static final DfHk7 eszJ2B0a = new DfHk7();
    public static final String aXYSYCVY = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAvu0KHh5Fbmga1rREpBgFquM42vF4zXlmN18Vdv/uv8IWhOMLJxTW3I7plRflkCmR5ATAoB88H2XSIsSXnjA5PYlSFgd6z7EVOo6bye93vXXtibsDvp4DifLdjzxt3amB7Nc2Q8hC+qlrm2JIlr6sWiDrsB4wmCRnCOWsJgKLyPwgb7qSlMg1NwJYzQlKs00I94FKCKHAbw25Xpo3ToLxZRz1JjOdqQ0J6Hu4YjzY0KDKeC69Ttxmre3Teha0R90qr6ABXDNcvZ8bVeW2DF3T6Zit2wRni4CpAiS6/VPxfD4fK7T8xEeLCxzJCfoiNyafIbJbxkempCcgAIr2WOtdvwIDAQAB";

    public final ZKBAd eszJ2B0a(Context context, String str, String str2, String str3, String str4, String str5, String refId1) throws JSONException {
        String keyHex;
        String ivHex;
        String keyHex2;
        String ivHex2;
        String str6 = "";
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(refId1, "refId1");
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("ssotoken", p497q7.VVpVRy.zDWsfFRp(context));
        String strHdY4U1I = p497q7.Lx1jI.hdY4U1I();
        Intrinsics.checkNotNullExpressionValue(strHdY4U1I, "getTokenType(...)");
        String upperCase = strHdY4U1I.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        map.put("tokenType", upperCase);
        JSONObject jSONObject = new JSONObject();
        BankMTInterface bankMTInterfaceEszJ2B0a = NUIvmoc.eszJ2B0a();
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("requestType", bankMTInterfaceEszJ2B0a != null ? bankMTInterfaceEszJ2B0a.getStringFromGTM("bankCheckStatusP2PRequestType", p497q7.SFMiYa.INTENT_EXTRA_WALLET_TXN_ID) : null), TuplesKt.to("txnId", refId1));
        WalletNetworkDataEncryption walletNetworkDataEncryption = WalletNetworkDataEncryption.INSTANCE;
        WalletEncryptedResult walletEncryptedResultAesEncrypt$default = WalletNetworkDataEncryption.aesEncrypt$default(walletNetworkDataEncryption, mapMapOf, false, 2, null);
        try {
            WalletAPIConstant walletAPIConstant = WalletAPIConstant.INSTANCE;
            String x_key = walletAPIConstant.getX_KEY();
            if (walletEncryptedResultAesEncrypt$default == null || (keyHex2 = walletEncryptedResultAesEncrypt$default.getKeyHex()) == null) {
                keyHex2 = "";
            }
            String strEncryptRSA = walletNetworkDataEncryption.encryptRSA(keyHex2);
            if (strEncryptRSA == null) {
                strEncryptRSA = "";
            }
            map.put(x_key, strEncryptRSA);
            String init_vector = walletAPIConstant.getINIT_VECTOR();
            if (walletEncryptedResultAesEncrypt$default == null || (ivHex2 = walletEncryptedResultAesEncrypt$default.getIvHex()) == null) {
                ivHex2 = "";
            }
            String strEncryptRSA2 = walletNetworkDataEncryption.encryptRSA(ivHex2);
            if (strEncryptRSA2 == null) {
                strEncryptRSA2 = "";
            }
            map.put(init_vector, strEncryptRSA2);
        } catch (Exception unused) {
        }
        jSONObject.put("request", walletEncryptedResultAesEncrypt$default != null ? walletEncryptedResultAesEncrypt$default.getPayload() : null);
        jSONObject.put("operationType", "CHECK_TXN_STATUS");
        BankMTInterface bankMTInterfaceEszJ2B0a2 = NUIvmoc.eszJ2B0a();
        if (bankMTInterfaceEszJ2B0a2 != null && bankMTInterfaceEszJ2B0a2.isStagingEnvironment()) {
            WalletAPIConstant walletAPIConstant2 = WalletAPIConstant.INSTANCE;
            jSONObject.put("ipAddress", walletAPIConstant2.getVALUE_IPADDRESS());
            jSONObject.put("platformName", walletAPIConstant2.getVALUE_PLATFORM());
        }
        BankMTInterface bankMTInterfaceEszJ2B0a3 = NUIvmoc.eszJ2B0a();
        String strIvfTYNl = bankMTInterfaceEszJ2B0a3 != null ? NUIvmoc.ivfTYNl(bankMTInterfaceEszJ2B0a3, "bankMTTxnStatusP2P", "https://trust.paytmbank.com/wallet-web/v5/txnStatusList") : null;
        P2PCheckStatusResponseV2 p2PCheckStatusResponseV2 = new P2PCheckStatusResponseV2(null, null, null, null, null, null, null, null, 255, null);
        if (walletEncryptedResultAesEncrypt$default == null || (keyHex = walletEncryptedResultAesEncrypt$default.getKeyHex()) == null) {
            keyHex = "";
        }
        p2PCheckStatusResponseV2.b(keyHex);
        if (walletEncryptedResultAesEncrypt$default != null && (ivHex = walletEncryptedResultAesEncrypt$default.getIvHex()) != null) {
            str6 = ivHex;
        }
        p2PCheckStatusResponseV2.a(str6);
        FtRxP0tp ftRxP0tp = new FtRxP0tp(PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
        if (strIvfTYNl != null) {
            ftRxP0tp.ivfTYNl(strIvfTYNl);
        }
        ftRxP0tp.aXYSYCVY(p2PCheckStatusResponseV2);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ftRxP0tp.eLbhX59K(string);
        ftRxP0tp.zDWsfFRp(map);
        return ftRxP0tp.eszJ2B0a();
    }
}
