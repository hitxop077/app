package Pk;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.ToNumberPolicy;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.model.lite.UpiPluginUPILiteDataModel;
import net.one97.paytm.pluginupi.common.model.transaction.GMtmhHQ;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginCommonPayRequestModelPlugin;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor;
import org.json.JSONObject;
import p497q7.SFMiYa;
import p497q7.ZQB7k;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class MY3jR {
    public static final String eszJ2B0a = ZTkvew3.rJCQt16();
    public static final String aXYSYCVY = ZTkvew3.jAM6dcNA();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static Map aXYSYCVY(Context context, UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin) {
            HashMap map = new HashMap();
            map.put(CJRConstants.APP, "net.one97.paytm");
            String mTxnId = upiPluginCommonPayRequestModelPlugin.getMTxnId();
            String refId = upiPluginCommonPayRequestModelPlugin.getRefId();
            map.put(SDKConstants.SEQUENCE_NUMBER, mTxnId);
            map.put("timestamp", String.valueOf(ZQB7k.eszJ2B0a.ivfTYNl()));
            map.put("amount", upiPluginCommonPayRequestModelPlugin.getMAmount());
            map.put(SDKConstants.PAYER_VPA, upiPluginCommonPayRequestModelPlugin.getPayerVa());
            map.put("mobileNo", ZTkvew3.fk0tr(context, Boolean.FALSE));
            if (!TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getPayerName())) {
                map.put("payerName", upiPluginCommonPayRequestModelPlugin.getPayerName());
            }
            map.put("payeeName", upiPluginCommonPayRequestModelPlugin.getPayeeName());
            map.put(SDKConstants.PAYEE_VPA, upiPluginCommonPayRequestModelPlugin.getPayeeVa());
            map.put("note", upiPluginCommonPayRequestModelPlugin.getMNote());
            if (!TextUtils.isEmpty(refId)) {
                mTxnId = refId;
            }
            if (!TextUtils.isEmpty(mTxnId)) {
                map.put("refId", mTxnId);
            }
            if (!TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getRefUrl())) {
                map.put("refUrl", upiPluginCommonPayRequestModelPlugin.getRefUrl());
            }
            if (!TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getPurpose())) {
                map.put("purpose", upiPluginCommonPayRequestModelPlugin.getPurpose());
            }
            if (!TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getDelegationType())) {
                map.put("circleType", upiPluginCommonPayRequestModelPlugin.getDelegationType());
            }
            if (!TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getUmn())) {
                map.put("umn", upiPluginCommonPayRequestModelPlugin.getUmn());
            }
            if (!TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getInitiationMode())) {
                map.put("initiationMode", upiPluginCommonPayRequestModelPlugin.getInitiationMode());
            }
            if (!TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getData())) {
                map.put("data", upiPluginCommonPayRequestModelPlugin.getData());
            }
            if (TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getMcc()) || "0000".equalsIgnoreCase(upiPluginCommonPayRequestModelPlugin.getMcc())) {
                map.put("payeeMcc", "0000");
                map.put(CJRQRScanResultModel.KEY_PAYEE_TYPE, p219h4.RFQ3AA8.TYPE_PERSON);
            } else {
                map.put("payeeMcc", upiPluginCommonPayRequestModelPlugin.getMcc());
                map.put(CJRQRScanResultModel.KEY_PAYEE_TYPE, "ENTITY");
            }
            map.toString();
            return map;
        }

        public static String eszJ2B0a(Context context) {
            return UpiGTMLoader.pv6OM().myMyVU();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public static String aXYSYCVY(Context context, boolean z10) {
            return UpiGTMLoader.pv6OM().ywA25jds();
        }

        public static HashMap eLbhX59K(Context context, String str, String str2) {
            HashMap map = new HashMap();
            List<String> listAsList = Arrays.asList("mpin", "mandateName", "validityStartDate", "validityEndDate", "amount", "minimumAmount", "amountRule", "refCategory", "refUrl", "note", "initiationMode", "payeeName", "payeeMcc", "refId", HicDZW.KEY_ACC_REF_ID, "frequencyPattern", "frequencyRule", "frequencyType", "qrExpire", "qrTs", SFMiYa.INTENT_QUERY, "data", "topupAmount", "balanceThreshold", "firstExecutionAmount", "mandateInitType", "purpose", "payerAccountIfsc", "revocable");
            try {
                map.putAll(net.one97.paytm.pluginupi.common.network.LNd998w.eLbhX59K(context));
                JsonObject jsonObject = (JsonObject) new GsonBuilder().setObjectToNumberStrategy(ToNumberPolicy.LONG_OR_DOUBLE).create().fromJson(str, JsonObject.class);
                if (jsonObject == null) {
                    return map;
                }
                for (String str3 : listAsList) {
                    VVpVRy.eLbhX59K(map, str3, jsonObject, str3);
                }
                VVpVRy.eLbhX59K(map, "payeeVa", jsonObject, SDKConstants.PAYEE_VPA);
                VVpVRy.eLbhX59K(map, "payerVa", jsonObject, SDKConstants.PAYER_VPA);
                VVpVRy.eLbhX59K(map, SDKConstants.SEQUENCE_NUMBER, jsonObject, "txnId");
                Double dValueOf = jsonObject.has("balanceThreshold") ? Double.valueOf(Double.parseDouble(jsonObject.get("balanceThreshold").getAsString())) : null;
                Double dValueOf2 = jsonObject.has("firstExecutionAmount") ? Double.valueOf(Double.parseDouble(jsonObject.get("firstExecutionAmount").getAsString())) : null;
                Double dValueOf3 = str2 != null ? Double.valueOf(Double.parseDouble(str2)) : null;
                String str4 = SDKConstants.FALSE;
                if (dValueOf3 == null || dValueOf == null || dValueOf2 == null) {
                    map.put("autoPayRequired", SDKConstants.FALSE);
                    map.put("considerTxnStatusForAutoPay", SDKConstants.FALSE);
                } else {
                    Pair pairSupclA = UpiPluginUPILiteInteractor.eszJ2B0a.supclA(false, dValueOf.doubleValue(), dValueOf3.doubleValue(), dValueOf2.doubleValue(), false);
                    map.put("autoPayRequired", ((Boolean) pairSupclA.getFirst()).booleanValue() ? "true" : SDKConstants.FALSE);
                    if (((Boolean) pairSupclA.getSecond()).booleanValue()) {
                        str4 = "true";
                    }
                    map.put("considerTxnStatusForAutoPay", str4);
                    if (((Boolean) pairSupclA.getFirst()).booleanValue()) {
                        Boolean bool = Boolean.TRUE;
                        VVpVRy.fIz14cTt(context, bool);
                        VVpVRy.ydGaB1bU(context, bool, "UpiTransactionRequestBuilder");
                    }
                }
                map.toString();
                return map;
            } catch (Exception unused) {
            }
        }

        public static Map eszJ2B0a(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z10, String str9) {
            String str10 = MY3jR.eszJ2B0a;
            if (z10) {
                str10 = "PAYTM_QR_MERCHANTS";
            }
            HashMap map = new HashMap();
            map.put("device-id", ZTkvew3.c1pvtY(context));
            map.put("mobile", ZTkvew3.fk0tr(context, Boolean.FALSE));
            map.put("seq-no", str);
            map.put("channel-code", str10);
            map.put("mpin", str2);
            map.put("bioAuthCred", str9);
            map.put("payee-va", str3);
            map.put("payer-va", str4);
            map.put("amount", str5);
            map.put("note", str6);
            map.put("pre-approved", "M");
            map.put("payee-name", str7);
            map.put("txnSubType", str8);
            map.put("uuid", UUID.randomUUID().toString());
            map.put("payerAccRefId", "");
            return map;
        }

        public static Map ivfTYNl(Context context, UpiPluginUPILiteDataModel upiPluginUPILiteDataModel, String str) {
            HashMap map = new HashMap();
            map.putAll(net.one97.paytm.pluginupi.common.network.LNd998w.eLbhX59K(context));
            map.put("accountRefId", upiPluginUPILiteDataModel.getAccRefId());
            map.put("vpa", upiPluginUPILiteDataModel.getPayeePayerVPA());
            map.put("amount", upiPluginUPILiteDataModel.getAmount());
            map.put("txnType", upiPluginUPILiteDataModel.getTopUpType());
            map.put("mobileNumber", upiPluginUPILiteDataModel.getSenderMobile());
            map.put("txnId", upiPluginUPILiteDataModel.getTxnId());
            map.put("mpin", upiPluginUPILiteDataModel.getMpin());
            map.put("bioAuthCred", upiPluginUPILiteDataModel.getBioAuthCred());
            map.put("arqc", upiPluginUPILiteDataModel.getArqc());
            map.put(PayUtility.LRN, upiPluginUPILiteDataModel.getLrn());
            if (TextUtils.isEmpty(str) || com.paytm.network.MY3jR.eszJ2B0a(str)) {
                str = "0";
            }
            map.put(PayUtility.AVAILABLE_BALANCE, str);
            map.put(CJRConstants.APP, "net.one97.paytm");
            map.toString();
            return map;
        }

        public static Map osx7Pl0E(Context context, UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin) {
            HashMap map = new HashMap();
            map.putAll(net.one97.paytm.pluginupi.common.network.LNd998w.eLbhX59K(context));
            map.putAll(eszJ2B0a(context, upiPluginCommonPayRequestModelPlugin.getMTxnId(), upiPluginCommonPayRequestModelPlugin.getMPin(), upiPluginCommonPayRequestModelPlugin.getPayeeVa(), upiPluginCommonPayRequestModelPlugin.getPayerVa(), upiPluginCommonPayRequestModelPlugin.getMAmount(), upiPluginCommonPayRequestModelPlugin.getMNote(), upiPluginCommonPayRequestModelPlugin.getPayeeName(), upiPluginCommonPayRequestModelPlugin.getTxnSubType(), upiPluginCommonPayRequestModelPlugin.isPaytmMerchant(), upiPluginCommonPayRequestModelPlugin.getBioCred()));
            map.put("payerAccRefId", upiPluginCommonPayRequestModelPlugin.getPayerAccRefId());
            if (TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getMcc()) || "0000".equalsIgnoreCase(upiPluginCommonPayRequestModelPlugin.getMcc())) {
                map.put("payee-mcc", "0000");
                map.put("payee-type", p219h4.RFQ3AA8.TYPE_PERSON);
                if (upiPluginCommonPayRequestModelPlugin.getPayeeVa() == null || !UpiUtilsKT.dUI84(upiPluginCommonPayRequestModelPlugin.getPayeeVa(), ".ifsc.npci")) {
                    map.put("txn-type", "payRequest");
                } else {
                    map.put("global-address-type", "ACCOUNTIFSC");
                    map.put("txn-type", "paytoGlobal");
                }
            } else {
                map.put("payee-mcc", upiPluginCommonPayRequestModelPlugin.getMcc());
                map.put("payee-type", "ENTITY");
                if (upiPluginCommonPayRequestModelPlugin.getPayeeVa() == null || !UpiUtilsKT.dUI84(upiPluginCommonPayRequestModelPlugin.getPayeeVa(), ".ifsc.npci")) {
                    map.put("txn-type", "payMerchantRequest");
                    map.put(PayUtility.CURRENCY, "INR");
                } else {
                    map.put("global-address-type", "ACCOUNTIFSC");
                    map.put("txn-type", "payMerchantGlobal");
                }
            }
            if (TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getMcc()) && !TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getReceiverType()) && upiPluginCommonPayRequestModelPlugin.getReceiverType().equalsIgnoreCase("VPAM")) {
                map.remove("payee-mcc");
                map.put("payee-type", "ENTITY");
                if (upiPluginCommonPayRequestModelPlugin.getPayeeVa() == null || !UpiUtilsKT.dUI84(upiPluginCommonPayRequestModelPlugin.getPayeeVa(), ".ifsc.npci")) {
                    map.put("txn-type", "payMerchantRequest");
                    map.put(PayUtility.CURRENCY, "INR");
                } else {
                    map.put("global-address-type", "ACCOUNTIFSC");
                    map.put("txn-type", "payMerchantGlobal");
                }
            }
            if (!TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getMinAmountDeeplink()) && VVpVRy.z3luKc(upiPluginCommonPayRequestModelPlugin.getMinAmountDeeplink())) {
                map.put("min-amount", upiPluginCommonPayRequestModelPlugin.getMinAmountDeeplink());
            }
            if (!TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getRefId())) {
                map.put("ref-id", upiPluginCommonPayRequestModelPlugin.getRefId());
            }
            if (!TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getRefUrl())) {
                map.put("ref-url", upiPluginCommonPayRequestModelPlugin.getRefUrl());
            }
            if (!TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getMobNoForCommonPay())) {
                map.put("payeeMobileNo", upiPluginCommonPayRequestModelPlugin.getMobNoForCommonPay());
            }
            if (upiPluginCommonPayRequestModelPlugin.isIntentRetryFlow() != null) {
                map.put("isRetryTxn", String.valueOf(upiPluginCommonPayRequestModelPlugin.isIntentRetryFlow()));
            }
            GMtmhHQ commonPayParams = upiPluginCommonPayRequestModelPlugin.getCommonPayParams();
            if (commonPayParams != null) {
                if (!TextUtils.isEmpty(commonPayParams.getMode())) {
                    map.put("initiation-mode", commonPayParams.getMode());
                }
                if (!TextUtils.isEmpty(commonPayParams.getRefCategory())) {
                    map.put("ref-category", commonPayParams.getRefCategory());
                }
                if (!TextUtils.isEmpty(commonPayParams.getPurpose())) {
                    map.put("purpose", commonPayParams.getPurpose());
                }
                try {
                    if (!TextUtils.isEmpty(commonPayParams.getSign()) && UpiGTMLoader.pv6OM().z4RQA()) {
                        map.put("external-merchant-id", Uri.parse(commonPayParams.getSign()).getQueryParameter("mid"));
                    } else if (!UpiGTMLoader.pv6OM().z4RQA() && !TextUtils.isEmpty(commonPayParams.getMid())) {
                        map.put("external-merchant-id", commonPayParams.getMid());
                    }
                } catch (Exception e10) {
                    net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(context, e10.getMessage(), "EAS", "");
                }
                if (!TextUtils.isEmpty(commonPayParams.getMid())) {
                    map.put(SDKConstants.KEY_MERCHANT_ID, commonPayParams.getMid());
                    map.put("payee-type", "ENTITY");
                    map.put("txn-type", "payMerchantRequest");
                }
                if (!TextUtils.isEmpty(commonPayParams.getSign())) {
                    map.put("data", commonPayParams.getSign());
                }
            } else {
                if (!TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getInitiationMode())) {
                    map.put("initiation-mode", upiPluginCommonPayRequestModelPlugin.getInitiationMode());
                }
                if (!TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getPurpose())) {
                    map.put("purpose", upiPluginCommonPayRequestModelPlugin.getPurpose());
                }
                try {
                    if (!TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getData()) && UpiGTMLoader.pv6OM().z4RQA()) {
                        map.put("external-merchant-id", Uri.parse(upiPluginCommonPayRequestModelPlugin.getData()).getQueryParameter("mid"));
                    } else if (!UpiGTMLoader.pv6OM().z4RQA() && !TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getData())) {
                        map.put("external-merchant-id", upiPluginCommonPayRequestModelPlugin.getData());
                    }
                } catch (Exception e11) {
                    net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(context, e11.getMessage(), "EAS", "");
                }
                if (!TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getMid())) {
                    map.put(SDKConstants.KEY_MERCHANT_ID, upiPluginCommonPayRequestModelPlugin.getMid());
                    map.put("payee-type", "ENTITY");
                    map.put("txn-type", "payMerchantRequest");
                }
                if (!TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getData())) {
                    map.put("data", upiPluginCommonPayRequestModelPlugin.getData());
                }
            }
            if (upiPluginCommonPayRequestModelPlugin.getCmId() != null && !upiPluginCommonPayRequestModelPlugin.getCmId().isEmpty()) {
                map.put("receiverCmId", upiPluginCommonPayRequestModelPlugin.getCmId());
            }
            if (upiPluginCommonPayRequestModelPlugin.isSelfTransfer() != null && upiPluginCommonPayRequestModelPlugin.isSelfTransfer().booleanValue()) {
                map.put("isSelfTransfer", String.valueOf(upiPluginCommonPayRequestModelPlugin.isSelfTransfer()));
                map.put("payeeAccRefId", String.valueOf(upiPluginCommonPayRequestModelPlugin.getPayeeAccRefId()));
            }
            map.put(CJRConstants.APP, "net.one97.paytm");
            if (upiPluginCommonPayRequestModelPlugin.getOnusMerchant() != null) {
                map.put("onusMerchant", upiPluginCommonPayRequestModelPlugin.getOnusMerchant().toString());
            }
            map.toString();
            return map;
        }

        public static Map zDWsfFRp(Context context, UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin) {
            HashMap map = new HashMap();
            map.put("txnId", upiPluginCommonPayRequestModelPlugin.getMTxnId());
            map.put("amount", upiPluginCommonPayRequestModelPlugin.getMAmount());
            map.put("payMode", upiPluginCommonPayRequestModelPlugin.getPayMode());
            map.put("payerMobileNo", upiPluginCommonPayRequestModelPlugin.getPayerMobileNo());
            map.put(SDKConstants.PAYER_VPA, upiPluginCommonPayRequestModelPlugin.getPayerVa());
            map.put(PayUtility.LRN, upiPluginCommonPayRequestModelPlugin.getLrn());
            map.put("payeeName", upiPluginCommonPayRequestModelPlugin.getPayeeName());
            map.put(SDKConstants.PAYEE_VPA, upiPluginCommonPayRequestModelPlugin.getPayeeVa());
            map.put("arqc", upiPluginCommonPayRequestModelPlugin.getArqc());
            map.put("payeeMobileNo", upiPluginCommonPayRequestModelPlugin.getPayeeMobileNo());
            map.put("note", upiPluginCommonPayRequestModelPlugin.getMNote());
            map.put("globalAddressType", "ACCOUNTIFSC");
            if (TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getMcc()) || "0000".equalsIgnoreCase(upiPluginCommonPayRequestModelPlugin.getMcc())) {
                map.put("payeeMcc", "0000");
                map.put(CJRQRScanResultModel.KEY_PAYEE_TYPE, p219h4.RFQ3AA8.TYPE_PERSON);
                if (upiPluginCommonPayRequestModelPlugin.getPayeeVa() == null || !UpiUtilsKT.dUI84(upiPluginCommonPayRequestModelPlugin.getPayeeVa(), ".ifsc.npci")) {
                    map.put("txnType", "payRequest");
                } else {
                    map.put("txnType", "paytoGlobal");
                }
            } else {
                map.put("payeeMcc", upiPluginCommonPayRequestModelPlugin.getMcc());
                map.put(CJRQRScanResultModel.KEY_PAYEE_TYPE, "ENTITY");
                if (upiPluginCommonPayRequestModelPlugin.getPayeeVa() == null || !UpiUtilsKT.dUI84(upiPluginCommonPayRequestModelPlugin.getPayeeVa(), ".ifsc.npci")) {
                    map.put("txnType", "payMerchantRequest");
                } else {
                    map.put("txnType", "payMerchantGlobal");
                }
            }
            if (upiPluginCommonPayRequestModelPlugin.getCommonPayParams() != null) {
                try {
                    if (!TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getCommonPayParams().getSign()) && UpiGTMLoader.pv6OM().z4RQA()) {
                        map.put("external-merchant-id", Uri.parse(upiPluginCommonPayRequestModelPlugin.getCommonPayParams().getSign()).getQueryParameter("mid"));
                    } else if (!UpiGTMLoader.pv6OM().z4RQA() && upiPluginCommonPayRequestModelPlugin.getCommonPayParams() != null && !TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getCommonPayParams().getMid())) {
                        map.put("external-merchant-id", upiPluginCommonPayRequestModelPlugin.getCommonPayParams().getMid());
                    }
                } catch (Exception e10) {
                    net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(context, e10.getMessage(), "EAS", "");
                }
                if (upiPluginCommonPayRequestModelPlugin.getCommonPayParams() != null && !TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getCommonPayParams().getMid())) {
                    map.put(SDKConstants.KEY_MERCHANT_ID, upiPluginCommonPayRequestModelPlugin.getCommonPayParams().getMid());
                    map.put(CJRQRScanResultModel.KEY_PAYEE_TYPE, "ENTITY");
                    map.put("txnType", "payMerchantRequest");
                }
                if (upiPluginCommonPayRequestModelPlugin.isIntentRetryFlow() != null) {
                    map.put("isRetryTxn", String.valueOf(upiPluginCommonPayRequestModelPlugin.isIntentRetryFlow()));
                }
                GMtmhHQ commonPayParams = upiPluginCommonPayRequestModelPlugin.getCommonPayParams();
                if (commonPayParams != null) {
                    if (!TextUtils.isEmpty(commonPayParams.getMode())) {
                        map.put("initiationMode", commonPayParams.getMode());
                    }
                    if (!TextUtils.isEmpty(commonPayParams.getPurpose())) {
                        map.put("purpose", commonPayParams.getPurpose());
                    }
                    if (!TextUtils.isEmpty(commonPayParams.getSign())) {
                        map.put("data", commonPayParams.getSign());
                    }
                }
            } else {
                try {
                    if (!TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getData()) && UpiGTMLoader.pv6OM().z4RQA()) {
                        map.put("external-merchant-id", Uri.parse(upiPluginCommonPayRequestModelPlugin.getData()).getQueryParameter("mid"));
                    } else if (!UpiGTMLoader.pv6OM().z4RQA() && !TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getMid())) {
                        map.put("external-merchant-id", upiPluginCommonPayRequestModelPlugin.getMid());
                    }
                } catch (Exception e11) {
                    net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(context, e11.getMessage(), "EAS", "");
                }
                if (!TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getMid())) {
                    map.put(SDKConstants.KEY_MERCHANT_ID, upiPluginCommonPayRequestModelPlugin.getMid());
                    map.put(CJRQRScanResultModel.KEY_PAYEE_TYPE, "ENTITY");
                    map.put("txnType", "payMerchantRequest");
                }
                if (upiPluginCommonPayRequestModelPlugin.isIntentRetryFlow() != null) {
                    map.put("isRetryTxn", String.valueOf(upiPluginCommonPayRequestModelPlugin.isIntentRetryFlow()));
                }
                if (!TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getInitiationMode())) {
                    map.put("initiationMode", upiPluginCommonPayRequestModelPlugin.getInitiationMode());
                }
                if (!TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getPurpose())) {
                    map.put("purpose", upiPluginCommonPayRequestModelPlugin.getPurpose());
                }
                if (!TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getData())) {
                    map.put("data", upiPluginCommonPayRequestModelPlugin.getData());
                }
            }
            map.put("refId", upiPluginCommonPayRequestModelPlugin.getRefId());
            map.put("refUrl", upiPluginCommonPayRequestModelPlugin.getRefUrl());
            map.put("refPayeeVpa", upiPluginCommonPayRequestModelPlugin.getRefPayeeVpa());
            map.put("receiverCmId", upiPluginCommonPayRequestModelPlugin.getCmId());
            if (upiPluginCommonPayRequestModelPlugin.isSelfTransfer() != null && upiPluginCommonPayRequestModelPlugin.isSelfTransfer().booleanValue()) {
                map.put("isSelfTransfer", String.valueOf(upiPluginCommonPayRequestModelPlugin.isSelfTransfer()));
                map.put("payeeAccRefId", upiPluginCommonPayRequestModelPlugin.getPayeeAccRefId());
            }
            map.put(CJRConstants.APP, "net.one97.paytm");
            if (upiPluginCommonPayRequestModelPlugin.getOnusMerchant() != null) {
                map.put("onusMerchant", upiPluginCommonPayRequestModelPlugin.getOnusMerchant().toString());
            }
            map.put("uuid", UUID.randomUUID().toString());
            map.toString();
            return map;
        }
    }

    /* JADX INFO: renamed from: Pk.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0158MY3jR {
        public static Map aXYSYCVY(Context context, String str) {
            HashMap map = new HashMap();
            map.putAll(net.one97.paytm.pluginupi.common.network.LNd998w.eLbhX59K(context));
            map.put("device-id", ZTkvew3.c1pvtY(context));
            map.put("mobile", ZTkvew3.fk0tr(context, Boolean.FALSE));
            map.put("seq-no", ZTkvew3.fIz14cTt());
            map.put("channel-code", MY3jR.eszJ2B0a);
            map.put("virtual-address", str);
            map.toString();
            return map;
        }

        public static String eszJ2B0a() {
            return UpiGTMLoader.pv6OM().mpAwBV();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
        public static Map aXYSYCVY(String str) {
            HashMap map = new HashMap();
            map.put("requestId", str);
            map.put("timestamp", String.valueOf(System.currentTimeMillis()));
            return map;
        }

        public static String eLbhX59K() {
            return UpiGTMLoader.pv6OM().i79wcYC();
        }

        public static JSONObject eszJ2B0a(Context context, Ej.N1vNRFSd n1vNRFSd, ItX6BnZf itX6BnZf, String str, String str2, String str3) {
            HashMap map = new HashMap(net.one97.paytm.pluginupi.common.network.LNd998w.eLbhX59K(context));
            map.put(HicDZW.KEY_ACC_REF_ID, itX6BnZf.getSelectedBankAccount().getDerivedAccRefId());
            map.put("deviceId", ZTkvew3.c1pvtY(context));
            map.put("mobile", ZTkvew3.fk0tr(context, Boolean.FALSE));
            map.put("vpa", itX6BnZf.getSelectedBankAccount().getPspLinkedAccount().getVpa());
            map.put("otp", n1vNRFSd.getOtp());
            map.put("mpin", n1vNRFSd.getMpin());
            map.put("format", str);
            if (str.equalsIgnoreCase("FORMAT1")) {
                map.put(SFMiYa.AUTOMATIC_EXPIRY_DATE, n1vNRFSd.getExpiryDate());
                map.put("cardDigits", n1vNRFSd.getCardDigits());
            } else if (str.equalsIgnoreCase("FORMAT2") || str.equalsIgnoreCase("ATM_REDIRECT")) {
                map.put(SFMiYa.AUTOMATIC_EXPIRY_DATE, n1vNRFSd.getExpiryDate());
                map.put("cardDigits", n1vNRFSd.getCardDigits());
                if (!TextUtils.isEmpty(n1vNRFSd.getAtmPin())) {
                    map.put("atmPin", n1vNRFSd.getAtmPin());
                }
            } else if (str.equalsIgnoreCase("FORMAT3")) {
                map.put("aotp", n1vNRFSd.getAotp());
                map.put("aotpRequestId", str3);
                map.put("aotpTimestamp", str2);
            }
            JSONObject jSONObject = new JSONObject(map);
            map.toString();
            return jSONObject;
        }

        public static String zDWsfFRp() {
            return UpiGTMLoader.pv6OM().x2wCHV();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public static Map aXYSYCVY(Context context, UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin) {
            HashMap map = new HashMap();
            map.putAll(net.one97.paytm.pluginupi.common.network.LNd998w.eLbhX59K(context));
            map.put("device-id", ZTkvew3.c1pvtY(context));
            map.put("mobile", ZTkvew3.fk0tr(context, Boolean.FALSE));
            map.put("payerAccRefId", upiPluginCommonPayRequestModelPlugin.getPayerAccRefId());
            map.put("seq-no", upiPluginCommonPayRequestModelPlugin.getMTxnId());
            map.put("channel-code", MY3jR.eszJ2B0a);
            map.put("mpin", upiPluginCommonPayRequestModelPlugin.getMPin());
            map.put("bioAuthCred", upiPluginCommonPayRequestModelPlugin.getBioCred());
            map.put("payee-va", upiPluginCommonPayRequestModelPlugin.getPayeeVa());
            map.put("payer-va", upiPluginCommonPayRequestModelPlugin.getPayerVa());
            map.put("requested-amount", upiPluginCommonPayRequestModelPlugin.getMAmount());
            if (!TextUtils.isEmpty(upiPluginCommonPayRequestModelPlugin.getMNote())) {
                map.put("note", upiPluginCommonPayRequestModelPlugin.getMNote());
            }
            map.put("payee-name", upiPluginCommonPayRequestModelPlugin.getPayeeName());
            map.put("approved-amount", upiPluginCommonPayRequestModelPlugin.getMAmount());
            map.put("upi-tranlog-id", upiPluginCommonPayRequestModelPlugin.getMTxnId());
            map.put("action", PaymentBankConstants.EXTRA_ALL_SLFD);
            map.put("pre-approved", "M");
            map.put("umn", upiPluginCommonPayRequestModelPlugin.getUmn());
            map.put("uuid", UUID.randomUUID().toString());
            map.put("txnSubType", upiPluginCommonPayRequestModelPlugin.getTxnSubType());
            map.toString();
            return map;
        }

        public static String eszJ2B0a(Boolean bool) {
            return bool.booleanValue() ? UpiGTMLoader.pv6OM().elpzZmY() : UpiGTMLoader.pv6OM().xtQACAHT();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b {
        public static String aXYSYCVY(Context context) {
            return UpiGTMLoader.pv6OM().bx8pGa();
        }

        public static Map eszJ2B0a(Context context) {
            HashMap map = new HashMap();
            map.putAll(net.one97.paytm.pluginupi.common.network.LNd998w.eLbhX59K(context));
            map.put("requestId", ZTkvew3.fIz14cTt());
            map.put("timestamp", String.valueOf(System.currentTimeMillis()));
            map.toString();
            return map;
        }
    }

    public static String aXYSYCVY(String str, String str2, String str3, String str4, String str5, Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("riskDeviceId", Build.MANUFACTURER + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + Build.MODEL);
            jSONObject.put("note", "NA");
            jSONObject.put("vpa", str2);
            jSONObject.put("amount", str3);
            jSONObject.put("mobileNumber", ZTkvew3.fk0tr(context, Boolean.FALSE));
            jSONObject.put("txnId", str);
            jSONObject.put(PayUtility.LRN, str4);
            jSONObject.put("arqc", str5);
            jSONObject.put(PayUtility.CURRENCY, "INR");
            if (str3 != null) {
                JSONObject jSONObject2 = new JSONObject();
                Pair pairRrOpSI = UpiUtilsKT.eszJ2B0a.rrOpSI(str3, str3, true);
                if (pairRrOpSI != null) {
                    jSONObject2.put("successBucket", pairRrOpSI.getFirst());
                    jSONObject2.put("failureBucket", pairRrOpSI.getSecond());
                    jSONObject.put("extendedInfo", jSONObject2);
                }
            }
        } catch (Exception e10) {
            ZKBAd.ivfTYNl(e10);
        }
        return jSONObject.toString();
    }

    public static String eLbhX59K() {
        return UpiGTMLoader.pv6OM().m9CVKvQy();
    }

    public static Map eszJ2B0a(Context context) {
        HashMap map = new HashMap();
        try {
            map.put("mobileNo", ZTkvew3.fk0tr(context, Boolean.FALSE));
            map.put("requestId", ZTkvew3.fIz14cTt());
            map.putAll(net.one97.paytm.pluginupi.common.network.LNd998w.eLbhX59K(context));
            return map;
        } catch (Exception e10) {
            ZKBAd.ivfTYNl(e10);
            return map;
        }
    }
}
