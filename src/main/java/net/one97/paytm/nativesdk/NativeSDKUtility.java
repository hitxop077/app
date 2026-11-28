package net.one97.paytm.nativesdk;

import Mj.UpiBankPspDetail;
import Mj.UpiCircleDetails;
import Mj.UpiCircleMetaDetails;
import Mj.UpiCircleSecondaryAccountDetail;
import Mj.UpiCredsAllowed;
import Mj.UpiLrnDetails;
import Mj.UpiSinglePspBankAccount;
import android.app.Activity;
import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.instruments.upi_wallet.model.CredsAllowed;
import net.one97.paytm.nativesdk.instruments.upi_wallet.model.LRNDetail;
import net.one97.paytm.nativesdk.instruments.upipush.model.ProfileData;
import net.one97.paytm.nativesdk.instruments.upipush.model.ResponseDetails;
import net.one97.paytm.nativesdk.instruments.upipush.model.SourceDetails;
import net.one97.paytm.nativesdk.instruments.upipush.model.SourceMeta;
import net.one97.paytm.nativesdk.instruments.upipush.model.UpiProfile;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.instruments.upipush.pojo.BankAccountDetails;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.upi.ppsmapper.CommonPayDataModel;
import net.one97.paytm.upi.ppsmapper.CreateMandateModel;
import net.one97.paytm.upi.ppsmapper.LitePayModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0010\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000ej\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u000f2\u0006\u0010\u0005\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010 \u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010 \u001a\u00020$H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020$2\u0006\u0010 \u001a\u00020(H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020$2\u0006\u0010 \u001a\u00020-H\u0007¢\u0006\u0004\b.\u0010/J+\u00106\u001a\u0002052\u0006\u00101\u001a\u0002002\b\u00102\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u00104\u001a\u000203H\u0007¢\u0006\u0004\b6\u00107J3\u00109\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000ej\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u000f2\u0006\u00108\u001a\u000203H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020;2\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\b<\u0010=J!\u0010?\u001a\u00020>2\u0006\u00101\u001a\u0002002\b\u00102\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u001a2\u0006\u0010A\u001a\u00020!H\u0007¢\u0006\u0004\bB\u0010CJ!\u0010I\u001a\u00020H2\u0006\u0010E\u001a\u00020D2\b\u0010G\u001a\u0004\u0018\u00010FH\u0002¢\u0006\u0004\bI\u0010JJ+\u0010O\u001a\u00020N2\b\u0010K\u001a\u0004\u0018\u00010\u00062\u0006\u0010L\u001a\u0002032\n\b\u0002\u0010M\u001a\u0004\u0018\u000103¢\u0006\u0004\bO\u0010PJ\u0015\u0010R\u001a\u00020H2\u0006\u0010Q\u001a\u00020\u0013¢\u0006\u0004\bR\u0010SJ\u0015\u0010T\u001a\u00020H2\u0006\u0010Q\u001a\u00020\u0013¢\u0006\u0004\bT\u0010SJ\u001d\u0010W\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010\u00122\u0006\u0010V\u001a\u00020U¢\u0006\u0004\bW\u0010X¨\u0006Y"}, d2 = {"Lnet/one97/paytm/nativesdk/NativeSDKUtility;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "getDeviceId", "(Landroid/content/Context;)Ljava/lang/String;", "clientId", PaymentBankConstants.ARG_BANK_CLIENT_SECRET, "getBankJWTAuthToken", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/app/Activity;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getPpblContextParams", "(Landroid/app/Activity;)Ljava/util/HashMap;", "", "LMj/AXWzg4r;", "singlePspBankAccounts", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/ResponseDetails;", "getResponseDetail", "(Ljava/util/List;)Lnet/one97/paytm/nativesdk/instruments/upipush/model/ResponseDetails;", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/UpiProfile;", "profile", "LMj/Bv3FS;", "upiLrnDetails", "lrnAccount", "", "getLRNDetail", "(Lnet/one97/paytm/nativesdk/instruments/upipush/model/UpiProfile;LMj/Bv3FS;LMj/AXWzg4r;)V", "it", "Lnet/one97/paytm/nativesdk/instruments/upi_wallet/model/LRNDetail;", "getLrnDetail", "(LMj/Bv3FS;LMj/AXWzg4r;)Lnet/one97/paytm/nativesdk/instruments/upi_wallet/model/LRNDetail;", "LMj/JQAVH;", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/CredsAllowed;", "mapCredsAllowed", "(LMj/JQAVH;)Lnet/one97/paytm/nativesdk/instruments/upipush/model/CredsAllowed;", "Lnet/one97/paytm/nativesdk/instruments/upi_wallet/model/CredsAllowed;", "mapLiteCredsAllowed", "(LMj/JQAVH;)Lnet/one97/paytm/nativesdk/instruments/upi_wallet/model/CredsAllowed;", "mapUpiLiteCredAllowed", "(Lnet/one97/paytm/nativesdk/instruments/upi_wallet/model/CredsAllowed;)LMj/JQAVH;", "Lnet/one97/paytm/nativesdk/instruments/upipush/pojo/BankAccountDetails$BankAccountCredentials;", "mapUpiCredsAllowed", "(Lnet/one97/paytm/nativesdk/instruments/upipush/pojo/BankAccountDetails$BankAccountCredentials;)LMj/JQAVH;", "Lorg/json/JSONObject;", "json", "integrityChecks", "", "isUpiCicle", "Lnet/one97/paytm/upi/ppsmapper/CommonPayDataModel;", "getCommonPayData", "(Lorg/json/JSONObject;Ljava/lang/String;Z)Lnet/one97/paytm/upi/ppsmapper/CommonPayDataModel;", "isConvFeeApplied", "getExtendedInfoWithConvFeeApplied", "(Z)Ljava/util/HashMap;", "Lnet/one97/paytm/upi/ppsmapper/CreateMandateModel;", "getMandateData", "(Lorg/json/JSONObject;)Lnet/one97/paytm/upi/ppsmapper/CreateMandateModel;", "Lnet/one97/paytm/upi/ppsmapper/LitePayModel;", "getLitePayModel", "(Lorg/json/JSONObject;Ljava/lang/String;)Lnet/one97/paytm/upi/ppsmapper/LitePayModel;", SDKConstants.UPI_LITE_LRN_DETAIL, "getUpiLrnDetail", "(Lnet/one97/paytm/nativesdk/instruments/upi_wallet/model/LRNDetail;)LMj/Bv3FS;", "LMj/XbU7b;", "sec", "LMj/N1vNRFSd;", "meta", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "mapCircleSecondaryAccountToVpaBankAccountDetail", "(LMj/XbU7b;LMj/N1vNRFSd;)Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "screenName", "isFromMerchantSdk", "suppressBioAuth", "Lnet/one97/paytm/pluginupi/AAnYcst;", "getMetaInfo", "(Ljava/lang/String;ZLjava/lang/Boolean;)Lnet/one97/paytm/pluginupi/AAnYcst;", "account", "mapToVpaBankAccountDetailLite", "(LMj/AXWzg4r;)Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "mapToVpaBankAccountDetail", "LMj/LNd998w;", p497q7.SFMiYa.KEY_DETAILS, "getCircleDetails", "(LMj/LNd998w;)Ljava/util/List;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeSDKUtility {
    public static final int $stable = 0;
    public static final NativeSDKUtility INSTANCE = new NativeSDKUtility();

    private NativeSDKUtility() {
    }

    @JvmStatic
    public static final String getBankJWTAuthToken(String clientId, String clientSecret) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(clientSecret, "clientSecret");
        HashMap map = new HashMap();
        map.put("typ", "JWT");
        map.put("alg", "HS256");
        HashMap map2 = new HashMap();
        String customerId = DirectPaymentBL.getInstance().getCustomerId();
        if (customerId == null) {
            customerId = p497q7.LNd998w.gOqrBax(CJRJarvisApplication.INSTANCE.aXYSYCVY());
        }
        map2.put(p497q7.SFMiYa.CUSTOMER_ID_KEY, customerId);
        map2.put("client-id", clientId);
        map2.put("iss", "bos");
        String strEszJ2B0a = net.one97.paytm.scanner.utils.NUIvmoc.eszJ2B0a(map, map2, "", clientSecret);
        return strEszJ2B0a != null ? strEszJ2B0a : "";
    }

    @JvmStatic
    public static final CommonPayDataModel getCommonPayData(JSONObject json, String integrityChecks, boolean isUpiCicle) {
        Intrinsics.checkNotNullParameter(json, "json");
        HashMap<String, String> extendedInfoWithConvFeeApplied = INSTANCE.getExtendedInfoWithConvFeeApplied(json.optBoolean("isConvFeeApplied"));
        extendedInfoWithConvFeeApplied.put("isPostpaidUser", String.valueOf(json.optBoolean("isPostpaidUser", false)));
        if (integrityChecks != null) {
            extendedInfoWithConvFeeApplied.put(ScanNPayPaymentsConstants.KEY_RISK_INFO, integrityChecks);
        }
        String strOptString = json.optString("channelCode");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String strOptString2 = json.optString("mPin");
        String strOptString3 = json.optString("txnId");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String strOptString4 = json.optString("riskDeviceId");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        String strOptString5 = json.optString("payerMobileNumber");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        String strOptString6 = json.optString("payeeVa");
        Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
        String strOptString7 = json.optString("payerVa");
        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
        String strOptString8 = json.optString("payeeName");
        Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
        String strOptString9 = json.optString("payerName");
        Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
        Object objOpt = json.opt("payeeMobileNo");
        String str = objOpt instanceof String ? (String) objOpt : null;
        String strOptString10 = json.optString("amount");
        Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
        Object objOpt2 = json.opt("note");
        String str2 = objOpt2 instanceof String ? (String) objOpt2 : null;
        String strOptString11 = json.optString("payeeMcc");
        String strOptString12 = json.optString(CJRQRScanResultModel.KEY_PAYEE_TYPE);
        Intrinsics.checkNotNullExpressionValue(strOptString12, "optString(...)");
        String strOptString13 = json.optString("refId");
        String strOptString14 = json.optString("txnType");
        Intrinsics.checkNotNullExpressionValue(strOptString14, "optString(...)");
        String strOptString15 = json.optString("initiationMode");
        Intrinsics.checkNotNullExpressionValue(strOptString15, "optString(...)");
        Object objOpt3 = json.opt("purpose");
        String str3 = str;
        String str4 = objOpt3 instanceof String ? (String) objOpt3 : null;
        String strOptString16 = json.optString("payerAccRefId");
        Intrinsics.checkNotNullExpressionValue(strOptString16, "optString(...)");
        Object objOpt4 = json.opt("data");
        String str5 = objOpt4 instanceof String ? (String) objOpt4 : null;
        Object objOpt5 = json.opt(SDKConstants.KEY_MERCHANT_ID);
        String str6 = objOpt5 instanceof String ? (String) objOpt5 : null;
        Object objOpt6 = json.opt("txnSubType");
        String str7 = objOpt6 instanceof String ? (String) objOpt6 : null;
        Object objOpt7 = json.opt("onusMerchant");
        return new CommonPayDataModel(strOptString, strOptString2, strOptString3, strOptString4, strOptString5, strOptString6, strOptString7, strOptString8, strOptString9, str3, strOptString10, str2, strOptString11, strOptString12, strOptString13, strOptString14, strOptString15, str4, extendedInfoWithConvFeeApplied, strOptString16, str5, str6, str7, objOpt7 instanceof String ? (String) objOpt7 : null, null, null, null, null, null, json.optString(SDKConstants.PG_BIO_AUTH_CRED), null, isUpiCicle ? json.optString("circleType") : null, null, null, 1593835520, 3, null);
    }

    public static /* synthetic */ CommonPayDataModel getCommonPayData$default(JSONObject jSONObject, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return getCommonPayData(jSONObject, str, z10);
    }

    @JvmStatic
    public static final String getDeviceId(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String strRrOpSI = p497q7.LNd998w.rrOpSI(context);
            Intrinsics.checkNotNullExpressionValue(strRrOpSI, "getUniqueDeviceId(...)");
            return strRrOpSI;
        } catch (Exception unused) {
            return "";
        }
    }

    private final HashMap<String, String> getExtendedInfoWithConvFeeApplied(boolean isConvFeeApplied) {
        HashMap<String, String> extendInfoForUpi = UpiUtils.getExtendInfoForUpi();
        if (isConvFeeApplied) {
            extendInfoForUpi.put("isConvFeeApplied", "true");
        }
        return extendInfoForUpi;
    }

    @JvmStatic
    public static final void getLRNDetail(UpiProfile profile, UpiLrnDetails upiLrnDetails, UpiSinglePspBankAccount lrnAccount) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(upiLrnDetails, "upiLrnDetails");
        Intrinsics.checkNotNullParameter(lrnAccount, "lrnAccount");
        profile.setLrnDetails(getLrnDetail(upiLrnDetails, lrnAccount));
    }

    @JvmStatic
    public static final LitePayModel getLitePayModel(JSONObject json, String integrityChecks) {
        Intrinsics.checkNotNullParameter(json, "json");
        HashMap<String, String> extendInfoForUpi = UpiUtils.getExtendInfoForUpi();
        if (integrityChecks != null) {
            extendInfoForUpi.put(ScanNPayPaymentsConstants.KEY_RISK_INFO, integrityChecks);
        }
        String strOptString = json.optString("txnId");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String strOptString2 = json.optString("amount");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String strOptString3 = json.optString("txnType");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String strOptString4 = json.optString("payMode");
        String strOptString5 = json.optString(SDKConstants.PAYER_VPA);
        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        String strOptString6 = json.optString("payerMobileNo");
        Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
        String strOptString7 = json.optString(PayUtility.LRN);
        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
        String strOptString8 = json.optString("payeeName");
        Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
        String strOptString9 = json.optString(SDKConstants.PAYEE_VPA);
        Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
        Object objOpt = json.opt("payeeMobileNo");
        String str = objOpt instanceof String ? (String) objOpt : null;
        String strOptString10 = json.optString(CJRQRScanResultModel.KEY_PAYEE_TYPE);
        Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
        String strOptString11 = json.optString("payeeMcc");
        String strOptString12 = json.optString("arqc");
        Intrinsics.checkNotNullExpressionValue(strOptString12, "optString(...)");
        Object objOpt2 = json.opt("note");
        String str2 = objOpt2 instanceof String ? (String) objOpt2 : null;
        String strOptString13 = json.optString("initiationMode");
        Object objOpt3 = json.opt("data");
        String str3 = objOpt3 instanceof String ? (String) objOpt3 : null;
        Object objOpt4 = json.opt("merchantTxnId");
        String str4 = objOpt4 instanceof String ? (String) objOpt4 : null;
        String strOptString14 = json.optString("merchantOrderId");
        String strOptString15 = json.optString(SDKConstants.KEY_MERCHANT_ID);
        String strOptString16 = json.optString("refId");
        Object objOpt5 = json.opt("liteBalance");
        String str5 = objOpt5 instanceof String ? (String) objOpt5 : null;
        Object objOpt6 = json.opt("purpose");
        return new LitePayModel(strOptString, strOptString2, strOptString3, strOptString4, strOptString5, strOptString6, strOptString7, strOptString8, strOptString9, str, strOptString10, strOptString11, strOptString12, str2, strOptString13, str3, str4, strOptString14, strOptString15, strOptString16, str5, objOpt6 instanceof String ? (String) objOpt6 : null, extendInfoForUpi, json.optString("onusMerchant"), json.optString("channelCode"));
    }

    @JvmStatic
    private static final LRNDetail getLrnDetail(UpiLrnDetails it2, UpiSinglePspBankAccount lrnAccount) {
        String lrn = it2.getLrn();
        String accRefId = it2.getAccRefId();
        String status = it2.getStatus();
        String perTxnLimit = it2.getPerTxnLimit();
        ArrayList<UpiCredsAllowed> upiCredsAllowed = it2.getUpiCredsAllowed();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(upiCredsAllowed, 10));
        Iterator<T> it3 = upiCredsAllowed.iterator();
        while (it3.hasNext()) {
            arrayList.add(INSTANCE.mapLiteCredsAllowed((UpiCredsAllowed) it3.next()));
        }
        return new LRNDetail(lrn, accRefId, status, perTxnLimit, arrayList, it2.getLogoUrl(), it2.getTitle(), it2.getSubTitle(), it2.getVpa(), INSTANCE.mapToVpaBankAccountDetailLite(lrnAccount));
    }

    @JvmStatic
    public static final CreateMandateModel getMandateData(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        String strOptString = json.optString(p524r4.HicDZW.KEY_ACC_REF_ID);
        String strOptString2 = json.optString("amount");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String strOptString3 = json.optString("amountRule");
        String strOptString4 = json.optString(CJRConstants.APP);
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        Object objOpt = json.opt("channelCode");
        String str = objOpt instanceof String ? (String) objOpt : null;
        String strOptString5 = json.optString("data");
        String strOptString6 = json.optString("deviceId");
        Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
        String strOptString7 = json.optString("frequencyPattern");
        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
        String strOptString8 = json.optString("frequencyRule");
        Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
        String strOptString9 = json.optString("frequencyType");
        Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
        String strOptString10 = json.optString("initiationMode");
        Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
        String strOptString11 = json.optString("mandateName");
        Object objOpt2 = json.opt("minimumAmount");
        String str2 = objOpt2 instanceof String ? (String) objOpt2 : null;
        Object objOpt3 = json.opt("mobileNo");
        String str3 = objOpt3 instanceof String ? (String) objOpt3 : null;
        String strOptString12 = json.optString("mpin");
        Intrinsics.checkNotNullExpressionValue(strOptString12, "optString(...)");
        Object objOpt4 = json.opt("note");
        String str4 = objOpt4 instanceof String ? (String) objOpt4 : null;
        String strOptString13 = json.optString("payeeMcc");
        Intrinsics.checkNotNullExpressionValue(strOptString13, "optString(...)");
        String str5 = str4;
        String strOptString14 = json.optString("payeeName");
        Intrinsics.checkNotNullExpressionValue(strOptString14, "optString(...)");
        String strOptString15 = json.optString("payeeVa");
        Intrinsics.checkNotNullExpressionValue(strOptString15, "optString(...)");
        String strOptString16 = json.optString("payerVa");
        Intrinsics.checkNotNullExpressionValue(strOptString16, "optString(...)");
        String strOptString17 = json.optString("purpose");
        Intrinsics.checkNotNullExpressionValue(strOptString17, "optString(...)");
        Object objOpt5 = json.opt("qrExpire");
        String str6 = objOpt5 instanceof String ? (String) objOpt5 : null;
        Object objOpt6 = json.opt("qrTs");
        String str7 = str6;
        String str8 = objOpt6 instanceof String ? (String) objOpt6 : null;
        Object objOpt7 = json.opt(p497q7.SFMiYa.INTENT_QUERY);
        String str9 = str8;
        String str10 = objOpt7 instanceof String ? (String) objOpt7 : null;
        Object objOpt8 = json.opt("refCategory");
        String str11 = str10;
        String str12 = objOpt8 instanceof String ? (String) objOpt8 : null;
        String strOptString18 = json.optString("refId");
        Object objOpt9 = json.opt("refUrl");
        String str13 = str12;
        String str14 = objOpt9 instanceof String ? (String) objOpt9 : null;
        String strOptString19 = json.optString(SDKConstants.SEQUENCE_NUMBER);
        Intrinsics.checkNotNullExpressionValue(strOptString19, "optString(...)");
        String strOptString20 = json.optString("validityEndDate");
        Intrinsics.checkNotNullExpressionValue(strOptString20, "optString(...)");
        return new CreateMandateModel(strOptString, strOptString2, strOptString3, strOptString4, strOptString5, strOptString6, strOptString7, strOptString8, strOptString9, strOptString10, strOptString11, str2, str3, strOptString12, str5, strOptString13, strOptString14, strOptString15, strOptString16, str7, str9, str11, str13, strOptString18, str14, strOptString19, strOptString17, strOptString20, json.optString("validityStartDate"), str);
    }

    public static /* synthetic */ net.one97.paytm.pluginupi.AAnYcst getMetaInfo$default(NativeSDKUtility nativeSDKUtility, String str, boolean z10, Boolean bool, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            bool = null;
        }
        return nativeSDKUtility.getMetaInfo(str, z10, bool);
    }

    @JvmStatic
    public static final HashMap<String, Object> getPpblContextParams(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HashMap<String, Object> map = new HashMap<>();
        map.put(SDKConstants.KEY_PPBL_PRIMARY_MID, MerchantBL.getMerchantInstance().getMid());
        map.put(SDKConstants.KEY_PPBL_INTERNAL_MID, MerchantBL.getMerchantInstance().getMid());
        if (Intrinsics.areEqual(PaymentCalcUtils.getFlowTypeWallet(), "ADDANDPAY")) {
            map.put("flowType", SDKConstants.PPBL_FLOW_TYPE_ADD_MONEY);
        } else {
            map.put("flowType", SDKConstants.PPBL_FLOW_TYPE_PAY_DIRECT);
        }
        String customerId = DirectPaymentBL.getInstance().getCustomerId();
        if (customerId == null) {
            customerId = p497q7.LNd998w.gOqrBax(CJRJarvisApplication.INSTANCE.aXYSYCVY());
        }
        map.put("custId", customerId);
        map.put(SDKConstants.KEY_DEVICE_ID_LONG, p497q7.Lx1jI.baBvqf(context, null));
        return map;
    }

    @JvmStatic
    public static final ResponseDetails getResponseDetail(List<UpiSinglePspBankAccount> singlePspBankAccounts) {
        ArrayList arrayList;
        Object next;
        ArrayList<String> bankAccountFeatureList;
        Intrinsics.checkNotNullParameter(singlePspBankAccounts, "singlePspBankAccounts");
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            arrayList = new ArrayList();
            boolean z10 = GTMLoader.pGHyP().mK94T("pg_enable_subs_tpap_upi_cc", false) && UpiUtils.getCcOnUpiAllowed(DirectPaymentBL.getInstance().getPaymentFlowAvailable());
            for (UpiSinglePspBankAccount upiSinglePspBankAccount : singlePspBankAccounts) {
                UpiBankPspDetail pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount();
                if (pspLinkedAccount != null && (bankAccountFeatureList = pspLinkedAccount.getBankAccountFeatureList()) != null && bankAccountFeatureList.contains("SUBSCRIPTION") && (z10 || !Intrinsics.areEqual(upiSinglePspBankAccount.getAccountType(), "CREDIT"))) {
                    if (Intrinsics.areEqual(upiSinglePspBankAccount.isUpiCreditLine(), Boolean.FALSE)) {
                        arrayList.add(INSTANCE.mapToVpaBankAccountDetail(upiSinglePspBankAccount));
                    }
                }
            }
        } else {
            arrayList = new ArrayList();
            boolean ccOnUpiAllowed = UpiUtils.getCcOnUpiAllowed(DirectPaymentBL.getInstance().getPaymentFlowAvailable());
            for (UpiSinglePspBankAccount upiSinglePspBankAccount2 : singlePspBankAccounts) {
                if (ccOnUpiAllowed || !Intrinsics.areEqual(upiSinglePspBankAccount2.getAccountType(), "CREDIT")) {
                    if (Intrinsics.areEqual(upiSinglePspBankAccount2.isUpiCreditLine(), Boolean.FALSE)) {
                        arrayList.add(INSTANCE.mapToVpaBankAccountDetail(upiSinglePspBankAccount2));
                    }
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((VpaBankAccountDetail) next).isPrimary(), Boolean.TRUE));
        VpaBankAccountDetail vpaBankAccountDetail = (VpaBankAccountDetail) next;
        if (vpaBankAccountDetail != null) {
            arrayList.remove(vpaBankAccountDetail);
            arrayList.add(0, vpaBankAccountDetail);
        }
        return new ResponseDetails(new ProfileData(arrayList), null);
    }

    @JvmStatic
    public static final UpiLrnDetails getUpiLrnDetail(LRNDetail lrnDetail) {
        Intrinsics.checkNotNullParameter(lrnDetail, "lrnDetail");
        ArrayList arrayList = new ArrayList();
        List<CredsAllowed> credsAllowed = lrnDetail.getCredsAllowed();
        if (credsAllowed != null) {
            for (CredsAllowed credsAllowed2 : credsAllowed) {
                if (credsAllowed2 != null) {
                    arrayList.add(INSTANCE.mapUpiLiteCredAllowed(credsAllowed2));
                }
            }
        }
        String lrn = lrnDetail.getLrn();
        String accRefId = lrnDetail.getAccRefId();
        String status = lrnDetail.getStatus();
        String perTxnLimit = lrnDetail.getPerTxnLimit();
        String logo = lrnDetail.getLogo();
        return new UpiLrnDetails(lrn, null, accRefId, lrnDetail.getVpa(), status, perTxnLimit, lrnDetail.getTitle(), lrnDetail.getSubTitle(), logo, arrayList, null, p497q7.SFMiYa.REQUEST_CODE_CONVERSATION_SETTING, null);
    }

    private final VpaBankAccountDetail mapCircleSecondaryAccountToVpaBankAccountDetail(UpiCircleSecondaryAccountDetail sec, UpiCircleMetaDetails meta) {
        SourceMeta sourceMeta = new SourceMeta(false, false, null, null, null, null, sec.getPrimaryVpa(), sec.getCircleId(), null, null, 831, null);
        return new VpaBankAccountDetail(null, null, null, null, null, null, null, sec.getDelegationType() + "_DELEGATION", null, SDKConstants.KEY_UPI_CIRCLE, null, null, null, null, sec.getSecondaryVpa(), sourceMeta, new SourceDetails(meta != null ? meta.getTitle() : null, null, null, 6, null), null, sec.getSecondaryPsp(), null, null, null, null, Double.valueOf(SDKUtility.parseDouble(meta != null ? meta.getPerTxnLimit() : null)), false, false, null, null, null, meta != null ? meta.getLogoUrl() : null, null, 1601846655, null);
    }

    private final net.one97.paytm.nativesdk.instruments.upipush.model.CredsAllowed mapCredsAllowed(UpiCredsAllowed it2) {
        net.one97.paytm.nativesdk.instruments.upipush.model.CredsAllowed credsAllowed = new net.one97.paytm.nativesdk.instruments.upipush.model.CredsAllowed(it2.getDLength(), it2.getCredsAllowedSubtype(), it2.getCredsAllowedType(), it2.getCredsAllowedDLength(), it2.getCredsAllowedDType());
        credsAllowed.setCredsAllowedDTypeNotSafe(it2.getCredsAllowedDTypeNotSafe());
        return credsAllowed;
    }

    private final CredsAllowed mapLiteCredsAllowed(UpiCredsAllowed it2) {
        CredsAllowed credsAllowed = new CredsAllowed(it2.getDLength(), it2.getCredsAllowedSubtype(), it2.getCredsAllowedType(), it2.getCredsAllowedDLength(), it2.getCredsAllowedDType());
        credsAllowed.setCredsAllowedDTypeNotSafe(it2.getCredsAllowedDTypeNotSafe());
        return credsAllowed;
    }

    @JvmStatic
    public static final UpiCredsAllowed mapUpiCredsAllowed(BankAccountDetails.BankAccountCredentials it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return new UpiCredsAllowed(it2.getCredsAllowedType(), it2.getCredsAllowedSubType(), it2.getCredsAllowedDTypeNotSafe(), it2.getCredsAllowedDLength(), it2.getDLength());
    }

    private final UpiCredsAllowed mapUpiLiteCredAllowed(CredsAllowed it2) {
        return new UpiCredsAllowed(it2.getCredsAllowedType(), it2.getCredsAllowedSubType(), it2.getCredsAllowedDTypeNotSafe(), it2.getCredsAllowedDLength(), it2.getDLength());
    }

    public final List<VpaBankAccountDetail> getCircleDetails(UpiCircleDetails details) {
        Intrinsics.checkNotNullParameter(details, "details");
        List<UpiCircleSecondaryAccountDetail> secondaryAccountDetails = details.getSecondaryAccountDetails();
        if (secondaryAccountDetails == null || secondaryAccountDetails.isEmpty()) {
            return null;
        }
        UpiCircleMetaDetails metaDetails = details.getMetaDetails();
        List<UpiCircleSecondaryAccountDetail> list = secondaryAccountDetails;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(INSTANCE.mapCircleSecondaryAccountToVpaBankAccountDetail((UpiCircleSecondaryAccountDetail) it2.next(), metaDetails));
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public final net.one97.paytm.pluginupi.AAnYcst getMetaInfo(String screenName, boolean isFromMerchantSdk, Boolean suppressBioAuth) {
        if (screenName == null) {
            screenName = "PG";
        }
        net.one97.paytm.pluginupi.AAnYcst aAnYcst = new net.one97.paytm.pluginupi.AAnYcst(screenName, "PG", CJRCommonNetworkCall.VerticalId.PAYMENTS.toString(), "Paytm_PG", Boolean.valueOf(isFromMerchantSdk), null, 32, null);
        aAnYcst.oZ7qYn(Intrinsics.areEqual(suppressBioAuth, Boolean.TRUE));
        return aAnYcst;
    }

    public final VpaBankAccountDetail mapToVpaBankAccountDetail(UpiSinglePspBankAccount account) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList<UpiCredsAllowed> upiCredsAllowed;
        Intrinsics.checkNotNullParameter(account, "account");
        try {
            UpiBankPspDetail pspLinkedAccount = account.getPspLinkedAccount();
            if (pspLinkedAccount == null || (upiCredsAllowed = pspLinkedAccount.getUpiCredsAllowed()) == null) {
                arrayList2 = null;
            } else {
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(upiCredsAllowed, 10));
                Iterator<T> it2 = upiCredsAllowed.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(INSTANCE.mapCredsAllowed((UpiCredsAllowed) it2.next()));
                }
            }
            arrayList = arrayList2;
        } catch (Exception e10) {
            e10.getMessage();
            arrayList = null;
        }
        String bank = account.getBank();
        String bank2 = account.getBank();
        Boolean boolIsPrimary = account.isPrimary();
        String ifsc = account.getIfsc();
        String derivedAccRefId = account.getDerivedAccRefId();
        String maskedAccountNumber = account.getMaskedAccountNumber();
        String accountType = account.getAccountType();
        String name = account.getName();
        UpiBankPspDetail pspLinkedAccount2 = account.getPspLinkedAccount();
        String mpinSet = pspLinkedAccount2 != null ? pspLinkedAccount2.getMpinSet() : null;
        String pgBankCode = account.getPgBankCode();
        UpiBankPspDetail pspLinkedAccount3 = account.getPspLinkedAccount();
        String pspName = pspLinkedAccount3 != null ? pspLinkedAccount3.getPspName() : null;
        UpiBankPspDetail pspLinkedAccount4 = account.getPspLinkedAccount();
        return new VpaBankAccountDetail(bank, bank2, boolIsPrimary, ifsc, derivedAccRefId, maskedAccountNumber, arrayList, accountType, null, null, name, mpinSet, null, pgBankCode, pspLinkedAccount4 != null ? pspLinkedAccount4.getVpa() : null, null, null, account.isUpiCreditLine(), pspName, null, null, null, null, null, false, false, null, null, null, account.getLogoUrl(), null, 1610187520, null);
    }

    public final VpaBankAccountDetail mapToVpaBankAccountDetailLite(UpiSinglePspBankAccount account) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList<UpiCredsAllowed> upiCredsAllowed;
        Intrinsics.checkNotNullParameter(account, "account");
        try {
            UpiBankPspDetail pspLinkedAccount = account.getPspLinkedAccount();
            if (pspLinkedAccount == null || (upiCredsAllowed = pspLinkedAccount.getUpiCredsAllowed()) == null) {
                arrayList2 = null;
            } else {
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(upiCredsAllowed, 10));
                Iterator<T> it2 = upiCredsAllowed.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(INSTANCE.mapCredsAllowed((UpiCredsAllowed) it2.next()));
                }
            }
            arrayList = arrayList2;
        } catch (Exception e10) {
            e10.getMessage();
            arrayList = null;
        }
        String bank = account.getBank();
        String bank2 = account.getBank();
        Boolean boolIsPrimary = account.isPrimary();
        String ifsc = account.getIfsc();
        String derivedAccRefId = account.getDerivedAccRefId();
        String maskedAccountNumber = account.getMaskedAccountNumber();
        String name = account.getName();
        UpiBankPspDetail pspLinkedAccount2 = account.getPspLinkedAccount();
        String mpinSet = pspLinkedAccount2 != null ? pspLinkedAccount2.getMpinSet() : null;
        String pgBankCode = account.getPgBankCode();
        UpiBankPspDetail pspLinkedAccount3 = account.getPspLinkedAccount();
        String pspName = pspLinkedAccount3 != null ? pspLinkedAccount3.getPspName() : null;
        UpiBankPspDetail pspLinkedAccount4 = account.getPspLinkedAccount();
        return new VpaBankAccountDetail(bank, bank2, boolIsPrimary, ifsc, derivedAccRefId, maskedAccountNumber, arrayList, SDKConstants.UPI_LITE_ACCOUNT_TYPE, "UPI", null, name, mpinSet, null, pgBankCode, pspLinkedAccount4 != null ? pspLinkedAccount4.getVpa() : null, null, null, account.isUpiCreditLine(), pspName, null, null, null, null, null, false, false, null, null, null, account.getLogoUrl(), null, 1610187264, null);
    }
}
