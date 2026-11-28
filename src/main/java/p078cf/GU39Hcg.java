package p078cf;

import Ac.RFQ3AA8;
import Mj.UpiCredsAllowed;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.moneytransfer.eas.model.BeneficiaryContactPaymentModel;
import net.one97.paytm.moneytransfer.eas.model.VVpVRy;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginCommonPayRequestModelPlugin;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginInternationalTxnReqDetails;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginInvoiceDetails;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.upi.transaction.common.models.InstrumentMetaDetails;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.MTCredsAllowed;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;
import net.one97.paytm.upi.transaction.common.models.payment.ReceiverData;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.deeplink.DeeplinkPaymentModel;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass;
import org.json.JSONArray;
import org.json.JSONObject;
import p497q7.SFMiYa;
import p555s5.AAnYcst;
import p634uo.PaymentCombinationRequest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class GU39Hcg {
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();

    public final float aXYSYCVY(float f10) {
        return f10 * Resources.getSystem().getDisplayMetrics().density;
    }

    public final Bitmap bsO5Vo(Bitmap bitmap, int i10, int i11) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width <= i10 && height <= i11) {
                return bitmap;
            }
            float f10 = width / height;
            if (f10 > 1.0f) {
                i11 = (int) (i10 / f10);
            } else {
                i10 = (int) (i11 * f10);
            }
            return Bitmap.createScaledBitmap(bitmap, i10, i11, true);
        } catch (Exception unused) {
            return null;
        }
    }

    public final String dUI84(PaymentCombinationRequest paymentCombinationRequest, boolean z10) {
        String mid;
        String qrCodeId;
        String receiverAccountNo;
        String receiverIfsc;
        String mid2;
        String qrCodeId2;
        String receiverAccountNo2;
        String receiverIfsc2;
        Intrinsics.checkNotNullParameter(paymentCombinationRequest, "paymentCombinationRequest");
        PaymentBaseClass paymentBaseClass = paymentCombinationRequest.getPaymentBaseClass();
        if (paymentBaseClass != null && paymentBaseClass.ceTXybVl()) {
            return "self";
        }
        PaymentBaseClass paymentBaseClass2 = paymentCombinationRequest.getPaymentBaseClass();
        if (paymentBaseClass2 instanceof DeeplinkPaymentModel) {
            String receiverVpa = paymentCombinationRequest.getReceiverVpa();
            return (receiverVpa == null || StringsKt.isBlank(receiverVpa)) ? "deeplink_novpa" : "deeplink_vpa";
        }
        if (paymentBaseClass2 instanceof ScanPaymentModelClass) {
            PaymentBaseClass paymentBaseClass3 = paymentCombinationRequest.getPaymentBaseClass();
            ScanPaymentModelClass scanPaymentModelClass = paymentBaseClass3 instanceof ScanPaymentModelClass ? (ScanPaymentModelClass) paymentBaseClass3 : null;
            return (scanPaymentModelClass == null || !scanPaymentModelClass.getIsGlobalQRScan()) ? SFMiYa.URL_TYPE_SCAN : "international";
        }
        if (paymentBaseClass2 instanceof CollectPaymentModelClass) {
            return SDKConstants.PUSH_FROM_COLLECT;
        }
        if (paymentBaseClass2 instanceof IntentPaymentModelClass) {
            return SDKConstants.PUSH_FROM_INTENT;
        }
        if (!(paymentBaseClass2 instanceof BeneficiaryContactPaymentModel)) {
            if (z10) {
                return "preload_custid";
            }
            String mVpa = paymentCombinationRequest.getMVpa();
            if ((mVpa != null && !StringsKt.isBlank(mVpa)) || (((mid = paymentCombinationRequest.getMid()) != null && !StringsKt.isBlank(mid)) || ((qrCodeId = paymentCombinationRequest.getQrCodeId()) != null && !StringsKt.isBlank(qrCodeId)))) {
                return "preload_mid";
            }
            String receiverVpa2 = paymentCombinationRequest.getReceiverVpa();
            if ((receiverVpa2 != null && !StringsKt.isBlank(receiverVpa2)) || (((receiverAccountNo = paymentCombinationRequest.getReceiverAccountNo()) != null && !StringsKt.isBlank(receiverAccountNo)) || ((receiverIfsc = paymentCombinationRequest.getReceiverIfsc()) != null && !StringsKt.isBlank(receiverIfsc)))) {
                return "preload_vpa";
            }
            String receiverCustId = paymentCombinationRequest.getReceiverCustId();
            if (receiverCustId != null && !StringsKt.isBlank(receiverCustId)) {
                return "preload_custid";
            }
            String receiverAccRefId = paymentCombinationRequest.getReceiverAccRefId();
            if (receiverAccRefId != null && !StringsKt.isBlank(receiverAccRefId)) {
                return "preload_accref";
            }
            String receiverPhoneNo = paymentCombinationRequest.getReceiverPhoneNo();
            return (receiverPhoneNo == null || StringsKt.isBlank(receiverPhoneNo)) ? "preload_vpa" : "preload_mobile";
        }
        PaymentBaseClass paymentBaseClass4 = paymentCombinationRequest.getPaymentBaseClass();
        BeneficiaryContactPaymentModel beneficiaryContactPaymentModel = paymentBaseClass4 instanceof BeneficiaryContactPaymentModel ? (BeneficiaryContactPaymentModel) paymentBaseClass4 : null;
        if ((beneficiaryContactPaymentModel != null ? beneficiaryContactPaymentModel.getEnterAmountFlow() : null) instanceof net.one97.paytm.upi.transaction.common.models.GU39Hcg.LNd998w) {
            return ScanNPayPaymentsConstants.ADD_BEN_SUCCESS_EBD;
        }
        String mVpa2 = paymentCombinationRequest.getMVpa();
        if ((mVpa2 != null && !StringsKt.isBlank(mVpa2)) || (((mid2 = paymentCombinationRequest.getMid()) != null && !StringsKt.isBlank(mid2)) || ((qrCodeId2 = paymentCombinationRequest.getQrCodeId()) != null && !StringsKt.isBlank(qrCodeId2)))) {
            return "preload_mid";
        }
        String receiverVpa3 = paymentCombinationRequest.getReceiverVpa();
        if ((receiverVpa3 != null && !StringsKt.isBlank(receiverVpa3)) || (((receiverAccountNo2 = paymentCombinationRequest.getReceiverAccountNo()) != null && !StringsKt.isBlank(receiverAccountNo2)) || ((receiverIfsc2 = paymentCombinationRequest.getReceiverIfsc()) != null && !StringsKt.isBlank(receiverIfsc2)))) {
            return "preload_vpa";
        }
        String receiverCustId2 = paymentCombinationRequest.getReceiverCustId();
        if (receiverCustId2 != null && !StringsKt.isBlank(receiverCustId2)) {
            return "preload_custid";
        }
        String receiverAccRefId2 = paymentCombinationRequest.getReceiverAccRefId();
        if (receiverAccRefId2 != null && !StringsKt.isBlank(receiverAccRefId2)) {
            return "preload_accref";
        }
        String receiverPhoneNo2 = paymentCombinationRequest.getReceiverPhoneNo();
        return (receiverPhoneNo2 == null || StringsKt.isBlank(receiverPhoneNo2)) ? "preload_mid" : "preload_mobile";
    }

    public final ArrayList eLbhX59K(PaymentInstrumentItem paymentInstrumentItem) {
        ArrayList<MTCredsAllowed> credsAllowed;
        ArrayList arrayList = new ArrayList();
        if (paymentInstrumentItem != null && (credsAllowed = paymentInstrumentItem.getCredsAllowed()) != null) {
            Iterator<MTCredsAllowed> it2 = credsAllowed.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                MTCredsAllowed next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                MTCredsAllowed mTCredsAllowed = next;
                UpiCredsAllowed upiCredsAllowed = new UpiCredsAllowed(null, null, null, null, null, 31, null);
                upiCredsAllowed.setCredsAllowedDLength(mTCredsAllowed.getCredsAllowedDLength());
                upiCredsAllowed.setCredsAllowedType(mTCredsAllowed.getCredsAllowedType());
                upiCredsAllowed.setCredsAllowedDTypeNotSafe(mTCredsAllowed.getCredsAllowedDType());
                upiCredsAllowed.setCredsAllowedSubtype(mTCredsAllowed.getCredsAllowedSubType());
                arrayList.add(upiCredsAllowed);
            }
        }
        return arrayList;
    }

    public final Map eszJ2B0a(String jsonString, Context context) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            JSONArray jSONArray = new JSONObject(jsonString).getJSONArray("maxTxnLimits");
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                double d10 = jSONObject.getDouble(SFMiYa.WX_MAX_LIMIT);
                JSONArray jSONArray2 = jSONObject.getJSONArray("list");
                int length2 = jSONArray2.length();
                for (int i11 = 0; i11 < length2; i11++) {
                    JSONObject jSONObject2 = jSONArray2.getJSONObject(i11);
                    linkedHashMap.put(jSONObject2.getString("mcc") + RFQ3AA8.GTM_CONSTANTS_SEPERATER + (jSONObject2.has("purpose") ? jSONObject2.getString("purpose") : -1), Double.valueOf(d10));
                }
            }
        } catch (Exception e10) {
            if (context != null) {
                net.one97.paytm.moneytransfer.base.helper.RFQ3AA8.MY3jR.aXYSYCVY(SvaBAkIt.aXYSYCVY.eLbhX59K(), context, "Error in parsing MCC purpose JSON - " + e10.getMessage(), SDKConstants.GA_ENTER_AMOUNT_SCREEN, "Eas Fallback", null, 16, null);
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:222:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:39:0x0076  */
    public final UpiPluginCommonPayRequestModelPlugin ivfTYNl(PaymentBaseClass paymentBaseClass) {
        String receiverVPA;
        InstrumentData instrumentData;
        String str;
        InstrumentData instrumentData2;
        String senderVPA;
        String lowerCase;
        String str2;
        String strQLLw0g;
        ReceiverData receiverData;
        ReceiverData receiverData2;
        String url;
        String accountType;
        InstrumentData instrumentData3;
        PaymentInstrumentItem selectedSenderInstrument;
        InstrumentMetaDetails metaDetails;
        InstrumentData instrumentData4;
        PaymentInstrumentItem selectedSenderInstrument2;
        Uri uriPwNLHN6;
        InstrumentData instrumentData5;
        InstrumentData instrumentData6;
        InstrumentData instrumentData7;
        PaymentInstrumentItem selectedSenderInstrument3;
        InstrumentData instrumentData8;
        ReceiverData receiverData3;
        InstrumentData instrumentData9;
        PaymentInstrumentItem selectedSenderInstrument4;
        PaymentData paymentData;
        PaymentData paymentData2;
        ReceiverData receiverData4;
        PaymentData paymentData3;
        ReceiverData receiverData5;
        ReceiverData receiverData6;
        InstrumentData instrumentData10;
        PaymentData paymentData4;
        PaymentData paymentData5;
        PaymentData paymentData6;
        PaymentData paymentData7;
        PaymentData paymentData8;
        InstrumentData instrumentData11;
        if (paymentBaseClass == null || (instrumentData11 = paymentBaseClass.getInstrumentData()) == null || (receiverVPA = instrumentData11.getReceiverPayeeAddress()) == null) {
            receiverVPA = (paymentBaseClass == null || (instrumentData = paymentBaseClass.getInstrumentData()) == null) ? null : instrumentData.getReceiverVPA();
        }
        String txnId = (paymentBaseClass == null || (paymentData8 = paymentBaseClass.getPaymentData()) == null) ? null : paymentData8.getTxnId();
        String mPin = (paymentBaseClass == null || (paymentData7 = paymentBaseClass.getPaymentData()) == null) ? null : paymentData7.getMPin();
        String bioAuthCred = (paymentBaseClass == null || (paymentData6 = paymentBaseClass.getPaymentData()) == null) ? null : paymentData6.getBioAuthCred();
        boolean z10 = paymentBaseClass instanceof CollectPaymentModelClass;
        if (z10) {
            str = receiverVPA;
        } else if (receiverVPA != null) {
            Locale ENGLISH = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            receiverVPA = receiverVPA.toLowerCase(ENGLISH);
            Intrinsics.checkNotNullExpressionValue(receiverVPA, "toLowerCase(...)");
            str = receiverVPA;
        } else {
            str = null;
        }
        if (z10) {
            InstrumentData instrumentData12 = ((CollectPaymentModelClass) paymentBaseClass).getInstrumentData();
            if (instrumentData12 != null) {
                lowerCase = instrumentData12.getSenderVPA();
                str2 = lowerCase;
            } else {
                str2 = null;
            }
        } else if (paymentBaseClass == null || (instrumentData2 = paymentBaseClass.getInstrumentData()) == null || (senderVPA = instrumentData2.getSenderVPA()) == null) {
            str2 = null;
        } else {
            Locale ENGLISH2 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH2, "ENGLISH");
            lowerCase = senderVPA.toLowerCase(ENGLISH2);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            str2 = lowerCase;
        }
        String amountInString = (paymentBaseClass == null || (paymentData5 = paymentBaseClass.getPaymentData()) == null) ? null : paymentData5.getAmountInString();
        String notes = (paymentBaseClass == null || (paymentData4 = paymentBaseClass.getPaymentData()) == null) ? null : paymentData4.getNotes();
        if ((paymentBaseClass == null || (instrumentData10 = paymentBaseClass.getInstrumentData()) == null) ? false : instrumentData10.oyaOvpOs()) {
            strQLLw0g = eszJ2B0a.zPJpxWz((paymentBaseClass == null || (receiverData6 = paymentBaseClass.getReceiverData()) == null) ? null : receiverData6.getName(), (paymentBaseClass == null || (receiverData5 = paymentBaseClass.getReceiverData()) == null) ? null : receiverData5.getUserVerifiedName());
        } else {
            strQLLw0g = eszJ2B0a.qLLw0g((paymentBaseClass == null || (receiverData2 = paymentBaseClass.getReceiverData()) == null) ? null : receiverData2.getUserVerifiedName(), (paymentBaseClass == null || (receiverData = paymentBaseClass.getReceiverData()) == null) ? null : receiverData.getName());
        }
        String str3 = strQLLw0g;
        String mcc = (paymentBaseClass == null || (paymentData3 = paymentBaseClass.getPaymentData()) == null) ? null : paymentData3.getMcc();
        String phoneNumber = (paymentBaseClass == null || (receiverData4 = paymentBaseClass.getReceiverData()) == null) ? null : receiverData4.getPhoneNumber();
        boolean z11 = paymentBaseClass instanceof IntentPaymentModelClass;
        IntentPaymentModelClass intentPaymentModelClass = z11 ? (IntentPaymentModelClass) paymentBaseClass : null;
        String refId = intentPaymentModelClass != null ? intentPaymentModelClass.getRefId() : null;
        IntentPaymentModelClass intentPaymentModelClass2 = z11 ? (IntentPaymentModelClass) paymentBaseClass : null;
        if (intentPaymentModelClass2 == null || (url = intentPaymentModelClass2.getUrl()) == null) {
            url = "";
        }
        String str4 = url;
        boolean z12 = paymentBaseClass != null && (paymentBaseClass instanceof IntentPaymentModelClass);
        IntentPaymentModelClass intentPaymentModelClass3 = z11 ? (IntentPaymentModelClass) paymentBaseClass : null;
        String minAmount = intentPaymentModelClass3 != null ? intentPaymentModelClass3.getMinAmount() : null;
        HashMap extendedInfo = paymentBaseClass != null ? paymentBaseClass.getExtendedInfo() : null;
        BeneficiaryContactPaymentModel beneficiaryContactPaymentModel = paymentBaseClass instanceof BeneficiaryContactPaymentModel ? (BeneficiaryContactPaymentModel) paymentBaseClass : null;
        String strPGHyP = beneficiaryContactPaymentModel != null ? beneficiaryContactPaymentModel.getCmId() : null;
        String txnSubType = (paymentBaseClass == null || (paymentData2 = paymentBaseClass.getPaymentData()) == null) ? null : paymentData2.getTxnSubType();
        UpiPluginInternationalTxnReqDetails intlTxnReqDetails = (paymentBaseClass == null || (paymentData = paymentBaseClass.getPaymentData()) == null) ? null : paymentData.getIntlTxnReqDetails();
        ScanPaymentModelClass scanPaymentModelClass = paymentBaseClass instanceof ScanPaymentModelClass ? (ScanPaymentModelClass) paymentBaseClass : null;
        UpiPluginInvoiceDetails upiPluginInvoiceDetails = scanPaymentModelClass != null ? new UpiPluginInvoiceDetails(scanPaymentModelClass.getInvoiceDate(), scanPaymentModelClass.getInvoiceNum(), scanPaymentModelClass.getInvoiceName()) : null;
        String accRefId = (paymentBaseClass == null || (instrumentData9 = paymentBaseClass.getInstrumentData()) == null || (selectedSenderInstrument4 = instrumentData9.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument4.getAccRefId();
        boolean zAreEqual = (paymentBaseClass == null || (receiverData3 = paymentBaseClass.getReceiverData()) == null) ? false : Intrinsics.areEqual(receiverData3.getIsSelfTransfer(), Boolean.TRUE);
        String receiverAccountRefId = (paymentBaseClass == null || (instrumentData8 = paymentBaseClass.getInstrumentData()) == null) ? null : instrumentData8.getReceiverAccountRefId();
        String pspName = (paymentBaseClass == null || (instrumentData7 = paymentBaseClass.getInstrumentData()) == null || (selectedSenderInstrument3 = instrumentData7.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument3.getPspName();
        CollectPaymentModelClass collectPaymentModelClass = z10 ? (CollectPaymentModelClass) paymentBaseClass : null;
        boolean zAreEqual2 = collectPaymentModelClass != null ? Intrinsics.areEqual(collectPaymentModelClass.getIsMandateAFA(), Boolean.TRUE) : false;
        boolean zOyaOvpOs = (paymentBaseClass == null || (instrumentData6 = paymentBaseClass.getInstrumentData()) == null) ? false : instrumentData6.oyaOvpOs();
        String receiverMid = (paymentBaseClass == null || (instrumentData5 = paymentBaseClass.getInstrumentData()) == null) ? null : instrumentData5.getReceiverMid();
        String strN84TFkA9 = n84TFkA9(paymentBaseClass);
        IntentPaymentModelClass intentPaymentModelClass4 = z11 ? (IntentPaymentModelClass) paymentBaseClass : null;
        String initiationMode = intentPaymentModelClass4 != null ? intentPaymentModelClass4.getInitiationMode() : null;
        IntentPaymentModelClass intentPaymentModelClass5 = z11 ? (IntentPaymentModelClass) paymentBaseClass : null;
        String string = (intentPaymentModelClass5 == null || (uriPwNLHN6 = intentPaymentModelClass5.pwNLHN6()) == null) ? null : uriPwNLHN6.toString();
        if (paymentBaseClass == null || (instrumentData4 = paymentBaseClass.getInstrumentData()) == null || (selectedSenderInstrument2 = instrumentData4.getSelectedSenderInstrument()) == null) {
            accountType = null;
        } else {
            String paymentMode = selectedSenderInstrument2.getPaymentMode();
            if (!(paymentMode != null && StringsKt.equals(paymentMode, SDKConstants.KEY_UPI_CIRCLE, true))) {
                selectedSenderInstrument2 = null;
            }
            if (selectedSenderInstrument2 != null) {
                accountType = selectedSenderInstrument2.getAccountType();
            } else {
                accountType = null;
            }
        }
        return new UpiPluginCommonPayRequestModelPlugin(txnId, accRefId, mPin, bioAuthCred, str, str2, amountInString, notes, str3, mcc, null, phoneNumber, refId, str4, minAmount, z12, null, null, extendedInfo, (paymentBaseClass == null || (instrumentData3 = paymentBaseClass.getInstrumentData()) == null || (selectedSenderInstrument = instrumentData3.getSelectedSenderInstrument()) == null || (metaDetails = selectedSenderInstrument.getMetaDetails()) == null) ? null : metaDetails.getUmn(), strPGHyP, null, null, null, null, null, null, null, null, null, initiationMode, string, null, null, null, null, null, null, null, txnSubType, intlTxnReqDetails, upiPluginInvoiceDetails, Boolean.valueOf(zAreEqual), receiverAccountRefId, null, pspName, zOyaOvpOs, null, zAreEqual2, strN84TFkA9, receiverMid, null, accountType, 1071842304, 561247, null);
    }

    public final boolean jAM6dcNA(String str, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final boolean mTWLV(double d10, double d11, Double d12, String operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        switch (operation.hashCode()) {
            case -1583968932:
                return operation.equals("LESS_THAN_EQUAL") && d10 <= d11;
            case -1112834937:
                return operation.equals("LESS_THAN") && d10 < d11;
            case 360410235:
                return operation.equals("GREATER_THAN_EQUAL") && d10 >= d11;
            case 501348328:
                if (operation.equals("BETWEEN") && d12 != null) {
                    double dDoubleValue = d12.doubleValue();
                    if (d11 <= d10 && d10 <= dDoubleValue) {
                        return true;
                    }
                }
                return false;
            case 972152550:
                return operation.equals("GREATER_THAN") && d10 > d11;
            default:
                return false;
        }
    }

    public final String n84TFkA9(PaymentBaseClass paymentBaseClass) {
        PaymentData paymentData;
        String paymentMode;
        String purposeCode;
        InstrumentData instrumentData;
        PaymentInstrumentItem selectedSenderInstrument = (paymentBaseClass == null || (instrumentData = paymentBaseClass.getInstrumentData()) == null) ? null : instrumentData.getSelectedSenderInstrument();
        if (selectedSenderInstrument == null || (paymentMode = selectedSenderInstrument.getPaymentMode()) == null || !StringsKt.equals(paymentMode, SDKConstants.KEY_UPI_CIRCLE, true)) {
            if (paymentBaseClass == null || (paymentData = paymentBaseClass.getPaymentData()) == null) {
                return null;
            }
            return paymentData.getPurpose();
        }
        InstrumentMetaDetails metaDetails = selectedSenderInstrument.getMetaDetails();
        if (metaDetails == null || (purposeCode = metaDetails.getPurposeCode()) == null || StringsKt.isBlank(purposeCode)) {
            return null;
        }
        return purposeCode;
    }

    public final AAnYcst oZ7qYn(int i10) {
        if (i10 == 0) {
            return AAnYcst.IMPACT_LIGHT;
        }
        if (i10 != 1) {
            return i10 != 2 ? AAnYcst.IMPACT_MEDIUM : AAnYcst.IMPACT_HEAVY;
        }
        return AAnYcst.IMPACT_MEDIUM;
    }

    public final String osx7Pl0E(String str) {
        if (str == null) {
            return str;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{" "}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 2) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        for (Object obj : listSplit$default) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str2 = (String) obj;
            if (i10 == 0) {
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String upperCase = str2.toUpperCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                sb2.append(upperCase);
            } else {
                sb2.append(" ");
                sb2.append(str2);
            }
            i10 = i11;
        }
        return sb2.toString();
    }

    public final String oyaOvpOs(String str) {
        if (str != null) {
            int length = str.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.compare((int) str.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            if (str.subSequence(i10, length + 1).toString().length() != 0) {
                int length2 = str.length() - 1;
                int i11 = 0;
                boolean z12 = false;
                while (i11 <= length2) {
                    boolean z13 = Intrinsics.compare((int) str.charAt(!z12 ? i11 : length2), 32) <= 0;
                    if (z12) {
                        if (!z13) {
                            break;
                        }
                        length2--;
                    } else if (z13) {
                        i11++;
                    } else {
                        z12 = true;
                    }
                }
                String string = str.subSequence(i11, length2 + 1).toString();
                if (StringsKt.startsWith$default(string, "\"", false, 2, (Object) null) && StringsKt.endsWith$default(string, "\"", false, 2, (Object) null)) {
                    try {
                        String strReplace = new Regex("^[\"']+|[\"']+$").replace(string, "");
                        int length3 = strReplace.length() - 1;
                        int i12 = 0;
                        boolean z14 = false;
                        while (i12 <= length3) {
                            boolean z15 = Intrinsics.compare((int) strReplace.charAt(!z14 ? i12 : length3), 32) <= 0;
                            if (z14) {
                                if (!z15) {
                                    break;
                                }
                                length3--;
                            } else if (z15) {
                                i12++;
                            } else {
                                z14 = true;
                            }
                        }
                        return strReplace.subSequence(i12, length3 + 1).toString();
                    } catch (Exception e10) {
                        ZKBAd.zDWsfFRp(e10);
                    }
                }
                return string;
            }
        }
        return null;
    }

    public final String q1ORKN(boolean z10, String str, String str2) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return (str == null || str.length() == 0) ? ZKBAd.dUI84(str2) : ZKBAd.dUI84(str);
        }
        return z10 ? ZKBAd.dUI84(str) : ZKBAd.dUI84(str2);
    }

    public final String qLLw0g(String str, String str2) {
        if (str == null || StringsKt.isBlank(str)) {
            return str2 == null ? "" : str2;
        }
        return str;
    }

    public final boolean rJCQt16(double d10, String minMax, String operation) {
        Intrinsics.checkNotNullParameter(minMax, "minMax");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (StringsKt.isBlank(operation)) {
            return false;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) minMax, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.toDoubleOrNull((String) it2.next()));
        }
        Double d11 = (Double) CollectionsKt.getOrNull(arrayList, 0);
        Double d12 = (Double) CollectionsKt.getOrNull(arrayList, 1);
        if (arrayList.isEmpty() || d11 == null) {
            return false;
        }
        return mTWLV(d10, d11.doubleValue(), d12, operation);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        if (r4.equals("RECEIVER_RISK_BLOCKED") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        if (r4.equals("ERROR") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
    
        if (r4.equals("RECEIVER_BANK_HEALTH_RED") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0045, code lost:
    
        if (r4.equals("SENDER_BANK_HEALTH_RED") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        return Yc.XbU7b.eszJ2B0a.eszJ2B0a(r5, net.one97.paytm.moneytransfer.U080F.textNoticeStrong, r5.getColor(net.one97.paytm.moneytransfer.VI3TfJlk.color_ffa400));
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int uTIfLNK0(java.lang.String r4, android.content.Context r5) {
        /*
            r3 = this;
            if (r5 == 0) goto L66
            if (r4 == 0) goto L57
            int r0 = r4.hashCode()
            switch(r0) {
                case -1026258969: goto L3f;
                case 36216737: goto L36;
                case 66247144: goto L2d;
                case 1741923500: goto L24;
                case 1842428796: goto Lc;
                default: goto Lb;
            }
        Lb:
            goto L57
        Lc:
            java.lang.String r0 = "WARNING"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L15
            goto L57
        L15:
            Yc.XbU7b r4 = Yc.XbU7b.eszJ2B0a
            int r0 = net.one97.paytm.moneytransfer.U080F.textNoticeStrong
            int r1 = net.one97.paytm.moneytransfer.VI3TfJlk.color_ffa400
            int r1 = r5.getColor(r1)
            int r4 = r4.eszJ2B0a(r5, r0, r1)
            return r4
        L24:
            java.lang.String r0 = "RECEIVER_RISK_BLOCKED"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L57
            goto L48
        L2d:
            java.lang.String r0 = "ERROR"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L48
            goto L57
        L36:
            java.lang.String r0 = "RECEIVER_BANK_HEALTH_RED"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L48
            goto L57
        L3f:
            java.lang.String r0 = "SENDER_BANK_HEALTH_RED"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L48
            goto L57
        L48:
            Yc.XbU7b r4 = Yc.XbU7b.eszJ2B0a
            int r0 = net.one97.paytm.moneytransfer.U080F.textNoticeStrong
            int r1 = net.one97.paytm.moneytransfer.VI3TfJlk.color_ffa400
            int r1 = r5.getColor(r1)
            int r4 = r4.eszJ2B0a(r5, r0, r1)
            return r4
        L57:
            Yc.XbU7b r4 = Yc.XbU7b.eszJ2B0a
            int r0 = net.one97.paytm.moneytransfer.U080F.textNeutralStrong
            int r1 = net.one97.paytm.moneytransfer.VI3TfJlk.color_text_black
            int r1 = r5.getColor(r1)
            int r4 = r4.eszJ2B0a(r5, r0, r1)
            return r4
        L66:
            Yc.XbU7b r4 = Yc.XbU7b.eszJ2B0a     // Catch: java.lang.Exception -> L87
            net.one97.paytm.moneytransfer.base.helper.SvaBAkIt$MY3jR r5 = net.one97.paytm.moneytransfer.base.helper.SvaBAkIt.aXYSYCVY     // Catch: java.lang.Exception -> L87
            net.one97.paytm.moneytransfer.base.helper.RFQ3AA8 r0 = r5.eLbhX59K()     // Catch: java.lang.Exception -> L87
            android.content.Context r0 = r0.getApplicationContext()     // Catch: java.lang.Exception -> L87
            int r1 = net.one97.paytm.moneytransfer.U080F.textNeutralStrong     // Catch: java.lang.Exception -> L87
            net.one97.paytm.moneytransfer.base.helper.RFQ3AA8 r5 = r5.eLbhX59K()     // Catch: java.lang.Exception -> L87
            android.content.Context r5 = r5.getApplicationContext()     // Catch: java.lang.Exception -> L87
            int r2 = net.one97.paytm.moneytransfer.VI3TfJlk.color_text_black     // Catch: java.lang.Exception -> L87
            int r5 = r5.getColor(r2)     // Catch: java.lang.Exception -> L87
            int r4 = r4.eszJ2B0a(r0, r1, r5)     // Catch: java.lang.Exception -> L87
            goto L89
        L87:
            int r4 = net.one97.paytm.moneytransfer.VI3TfJlk.color_text_black
        L89:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p078cf.GU39Hcg.uTIfLNK0(java.lang.String, android.content.Context):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        if (r3.equals("RECEIVER_RISK_BLOCKED") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        if (r3.equals("ERROR") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        if (r3.equals("RECEIVER_BANK_HEALTH_RED") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        if (r3.equals("SENDER_BANK_HEALTH_RED") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        return Yc.XbU7b.eszJ2B0a.eszJ2B0a(r4, net.one97.paytm.moneytransfer.U080F.textNoticeStrong, r4.getColor(net.one97.paytm.moneytransfer.VI3TfJlk.color_ffa400));
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int uYRSwDm(java.lang.String r3, android.content.Context r4) {
        /*
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            if (r3 == 0) goto L5a
            int r0 = r3.hashCode()
            switch(r0) {
                case -1026258969: goto L42;
                case 36216737: goto L39;
                case 66247144: goto L30;
                case 1741923500: goto L27;
                case 1842428796: goto Lf;
                default: goto Le;
            }
        Le:
            goto L5a
        Lf:
            java.lang.String r0 = "WARNING"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L18
            goto L5a
        L18:
            Yc.XbU7b r3 = Yc.XbU7b.eszJ2B0a
            int r0 = net.one97.paytm.moneytransfer.U080F.textNoticeStrong
            int r1 = net.one97.paytm.moneytransfer.VI3TfJlk.color_ffa400
            int r1 = r4.getColor(r1)
            int r3 = r3.eszJ2B0a(r4, r0, r1)
            return r3
        L27:
            java.lang.String r0 = "RECEIVER_RISK_BLOCKED"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L5a
            goto L4b
        L30:
            java.lang.String r0 = "ERROR"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L4b
            goto L5a
        L39:
            java.lang.String r0 = "RECEIVER_BANK_HEALTH_RED"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L4b
            goto L5a
        L42:
            java.lang.String r0 = "SENDER_BANK_HEALTH_RED"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L4b
            goto L5a
        L4b:
            Yc.XbU7b r3 = Yc.XbU7b.eszJ2B0a
            int r0 = net.one97.paytm.moneytransfer.U080F.textNoticeStrong
            int r1 = net.one97.paytm.moneytransfer.VI3TfJlk.color_ffa400
            int r1 = r4.getColor(r1)
            int r3 = r3.eszJ2B0a(r4, r0, r1)
            return r3
        L5a:
            Yc.XbU7b r3 = Yc.XbU7b.eszJ2B0a
            int r0 = net.one97.paytm.moneytransfer.U080F.textNeutralMedium
            int r1 = net.one97.paytm.moneytransfer.VI3TfJlk.mono_600
            int r1 = r4.getColor(r1)
            int r3 = r3.eszJ2B0a(r4, r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p078cf.GU39Hcg.uYRSwDm(java.lang.String, android.content.Context):int");
    }

    public final String yxejkub(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (StringsKt.contains$default((CharSequence) input, (CharSequence) "@", false, 2, (Object) null)) {
            input = "upi id " + input;
        }
        String str = input;
        return StringsKt.contains$default((CharSequence) str, (CharSequence) RFQ3AA8.GTM_CONSTANTS_SEPERATER, false, 2, (Object) null) ? StringsKt.replace$default(str, RFQ3AA8.GTM_CONSTANTS_SEPERATER, " ending with ", false, 4, (Object) null) : str;
    }

    public final String zDWsfFRp(net.one97.paytm.upi.transaction.common.models.GU39Hcg gU39Hcg) {
        if (gU39Hcg instanceof net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH) {
            return "Scan";
        }
        if ((gU39Hcg instanceof net.one97.paytm.upi.transaction.common.models.GU39Hcg.N1vNRFSd) || Intrinsics.areEqual(gU39Hcg, net.one97.paytm.upi.transaction.common.models.GU39Hcg.XbU7b.INSTANCE)) {
            return "Intent";
        }
        if (gU39Hcg instanceof net.one97.paytm.upi.transaction.common.models.GU39Hcg.AAnYcst) {
            return "Collect";
        }
        if (gU39Hcg instanceof net.one97.paytm.upi.transaction.common.models.GU39Hcg.VVpVRy) {
            return "Self";
        }
        if ((gU39Hcg instanceof net.one97.paytm.upi.transaction.common.models.GU39Hcg.RFQ3AA8) || Intrinsics.areEqual(gU39Hcg, net.one97.paytm.upi.transaction.common.models.GU39Hcg.Bv3FS.INSTANCE)) {
            return "Deeplink";
        }
        if ((gU39Hcg instanceof net.one97.paytm.upi.transaction.common.models.GU39Hcg.W7Cnq5) || Intrinsics.areEqual(gU39Hcg, net.one97.paytm.upi.transaction.common.models.GU39Hcg.MY3jR.INSTANCE) || Intrinsics.areEqual(gU39Hcg, net.one97.paytm.upi.transaction.common.models.GU39Hcg.Lx1jI.INSTANCE) || Intrinsics.areEqual(gU39Hcg, net.one97.paytm.upi.transaction.common.models.GU39Hcg.C2064GU39Hcg.INSTANCE)) {
            return "Beneficiary";
        }
        return gU39Hcg instanceof net.one97.paytm.upi.transaction.common.models.GU39Hcg.HicDZW ? AddMoneyConstants.POST_TRANSACTION_CATEGORY : "Default";
    }

    public final String zPJpxWz(String str, String str2) {
        if (str == null || StringsKt.isBlank(str)) {
            return str2 == null ? "" : str2;
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    public final UpiPluginCommonPayRequestModelPlugin rjljd6i(String str, PaymentBaseClass paymentBaseClass, String payerMobile) {
        String receiverVPA;
        InstrumentData instrumentData;
        InstrumentData instrumentData2;
        String senderVPA;
        String lowerCase;
        String str2;
        String strQLLw0g;
        ReceiverData receiverData;
        ReceiverData receiverData2;
        String url;
        Uri uriPwNLHN6;
        PaymentData paymentData;
        InstrumentData instrumentData3;
        InstrumentData instrumentData4;
        InstrumentData instrumentData5;
        PaymentInstrumentItem selectedSenderInstrument;
        InstrumentData instrumentData6;
        ReceiverData receiverData3;
        InstrumentData instrumentData7;
        PaymentInstrumentItem selectedSenderInstrument2;
        PaymentData paymentData2;
        PaymentData paymentData3;
        PaymentData paymentData4;
        PaymentData paymentData5;
        ReceiverData receiverData4;
        ReceiverData receiverData5;
        ReceiverData receiverData6;
        InstrumentData instrumentData8;
        InstrumentData instrumentData9;
        PaymentInstrumentItem selectedSenderInstrument3;
        PaymentData paymentData6;
        PaymentData paymentData7;
        InstrumentData instrumentData10;
        Intrinsics.checkNotNullParameter(payerMobile, "payerMobile");
        if (paymentBaseClass == null || (instrumentData10 = paymentBaseClass.getInstrumentData()) == null || (receiverVPA = instrumentData10.getReceiverPayeeAddress()) == null) {
            receiverVPA = (paymentBaseClass == null || (instrumentData = paymentBaseClass.getInstrumentData()) == null) ? null : instrumentData.getReceiverVPA();
        }
        boolean z10 = paymentBaseClass instanceof CollectPaymentModelClass;
        if (z10) {
            InstrumentData instrumentData11 = ((CollectPaymentModelClass) paymentBaseClass).getInstrumentData();
            if (instrumentData11 != null) {
                lowerCase = instrumentData11.getSenderVPA();
                str2 = lowerCase;
            } else {
                str2 = null;
            }
        } else if (paymentBaseClass == null || (instrumentData2 = paymentBaseClass.getInstrumentData()) == null || (senderVPA = instrumentData2.getSenderVPA()) == null) {
            str2 = null;
        } else {
            Locale ENGLISH = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            lowerCase = senderVPA.toLowerCase(ENGLISH);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            str2 = lowerCase;
        }
        String txnId = (paymentBaseClass == null || (paymentData7 = paymentBaseClass.getPaymentData()) == null) ? null : paymentData7.getTxnId();
        String amountInString = (paymentBaseClass == null || (paymentData6 = paymentBaseClass.getPaymentData()) == null) ? null : paymentData6.getAmountInString();
        String lrn = (paymentBaseClass == null || (instrumentData9 = paymentBaseClass.getInstrumentData()) == null || (selectedSenderInstrument3 = instrumentData9.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument3.getLrn();
        boolean zOyaOvpOs = false;
        if ((paymentBaseClass == null || (instrumentData8 = paymentBaseClass.getInstrumentData()) == null) ? false : instrumentData8.oyaOvpOs()) {
            strQLLw0g = zPJpxWz((paymentBaseClass == null || (receiverData6 = paymentBaseClass.getReceiverData()) == null) ? null : receiverData6.getName(), (paymentBaseClass == null || (receiverData5 = paymentBaseClass.getReceiverData()) == null) ? null : receiverData5.getUserVerifiedName());
        } else {
            strQLLw0g = eszJ2B0a.qLLw0g((paymentBaseClass == null || (receiverData2 = paymentBaseClass.getReceiverData()) == null) ? null : receiverData2.getUserVerifiedName(), (paymentBaseClass == null || (receiverData = paymentBaseClass.getReceiverData()) == null) ? null : receiverData.getName());
        }
        if (!z10) {
            if (receiverVPA != null) {
                Locale ENGLISH2 = Locale.ENGLISH;
                Intrinsics.checkNotNullExpressionValue(ENGLISH2, "ENGLISH");
                receiverVPA = receiverVPA.toLowerCase(ENGLISH2);
                Intrinsics.checkNotNullExpressionValue(receiverVPA, "toLowerCase(...)");
            } else {
                receiverVPA = null;
            }
        }
        String phoneNumber = (paymentBaseClass == null || (receiverData4 = paymentBaseClass.getReceiverData()) == null) ? null : receiverData4.getPhoneNumber();
        String arqc = (paymentBaseClass == null || (paymentData5 = paymentBaseClass.getPaymentData()) == null) ? null : paymentData5.getArqc();
        String notes = (paymentBaseClass == null || (paymentData4 = paymentBaseClass.getPaymentData()) == null) ? null : paymentData4.getNotes();
        HashMap extendedInfo = paymentBaseClass != null ? paymentBaseClass.getExtendedInfo() : null;
        String globalAddressType = (paymentBaseClass == null || (paymentData3 = paymentBaseClass.getPaymentData()) == null) ? null : paymentData3.getGlobalAddressType();
        boolean z11 = paymentBaseClass instanceof IntentPaymentModelClass;
        IntentPaymentModelClass intentPaymentModelClass = z11 ? (IntentPaymentModelClass) paymentBaseClass : null;
        String refId = intentPaymentModelClass != null ? intentPaymentModelClass.getRefId() : null;
        IntentPaymentModelClass intentPaymentModelClass2 = z11 ? (IntentPaymentModelClass) paymentBaseClass : null;
        if (intentPaymentModelClass2 == null || (url = intentPaymentModelClass2.getUrl()) == null) {
            url = fsCaRAQgJwKsm.WvotXQSMBXRlTIt;
        }
        String str3 = url;
        String mcc = (paymentBaseClass == null || (paymentData2 = paymentBaseClass.getPaymentData()) == null) ? null : paymentData2.getMcc();
        BeneficiaryContactPaymentModel beneficiaryContactPaymentModel = paymentBaseClass instanceof BeneficiaryContactPaymentModel ? (BeneficiaryContactPaymentModel) paymentBaseClass : null;
        String strPGHyP = beneficiaryContactPaymentModel != null ? beneficiaryContactPaymentModel.getCmId() : null;
        String accRefId = (paymentBaseClass == null || (instrumentData7 = paymentBaseClass.getInstrumentData()) == null || (selectedSenderInstrument2 = instrumentData7.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument2.getAccRefId();
        boolean zAreEqual = (paymentBaseClass == null || (receiverData3 = paymentBaseClass.getReceiverData()) == null) ? false : Intrinsics.areEqual(receiverData3.getIsSelfTransfer(), Boolean.TRUE);
        String receiverAccountRefId = (paymentBaseClass == null || (instrumentData6 = paymentBaseClass.getInstrumentData()) == null) ? null : instrumentData6.getReceiverAccountRefId();
        String pspName = (paymentBaseClass == null || (instrumentData5 = paymentBaseClass.getInstrumentData()) == null || (selectedSenderInstrument = instrumentData5.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument.getPspName();
        if (paymentBaseClass != null && (instrumentData4 = paymentBaseClass.getInstrumentData()) != null) {
            zOyaOvpOs = instrumentData4.oyaOvpOs();
        }
        boolean z12 = zOyaOvpOs;
        String receiverMid = (paymentBaseClass == null || (instrumentData3 = paymentBaseClass.getInstrumentData()) == null) ? null : instrumentData3.getReceiverMid();
        String purpose = (paymentBaseClass == null || (paymentData = paymentBaseClass.getPaymentData()) == null) ? null : paymentData.getPurpose();
        IntentPaymentModelClass intentPaymentModelClass3 = z11 ? (IntentPaymentModelClass) paymentBaseClass : null;
        String initiationMode = intentPaymentModelClass3 != null ? intentPaymentModelClass3.getInitiationMode() : null;
        IntentPaymentModelClass intentPaymentModelClass4 = z11 ? (IntentPaymentModelClass) paymentBaseClass : null;
        return new UpiPluginCommonPayRequestModelPlugin(txnId, accRefId, null, null, receiverVPA, str2, amountInString, notes, strQLLw0g, mcc, null, null, refId, str3, null, false, null, null, extendedInfo, null, strPGHyP, null, "ONLINE", payerMobile, lrn, phoneNumber, null, arqc, null, null, initiationMode, (intentPaymentModelClass4 == null || (uriPwNLHN6 = intentPaymentModelClass4.pwNLHN6()) == null) ? null : uriPwNLHN6.toString(), globalAddressType, null, null, null, null, null, null, null, null, null, Boolean.valueOf(zAreEqual), receiverAccountRefId, null, pspName, z12, str, false, purpose, receiverMid, null, null, 875285516, 1643518, null);
    }

    public final String rtsRj(VVpVRy payDeeplink, Boolean bool) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(payDeeplink, "payDeeplink");
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("paytmmp").authority("pay");
        String strRjljd6i = payDeeplink.rjljd6i();
        if (strRjljd6i != null && !StringsKt.isBlank(strRjljd6i)) {
            builder.appendQueryParameter("pa", payDeeplink.rjljd6i());
        }
        String strEszJ2B0a = payDeeplink.eszJ2B0a();
        if (strEszJ2B0a != null && !StringsKt.isBlank(strEszJ2B0a)) {
            builder.appendQueryParameter("am", payDeeplink.eszJ2B0a());
        }
        String strAXYSYCVY = payDeeplink.aXYSYCVY();
        if (strAXYSYCVY != null && !StringsKt.isBlank(strAXYSYCVY)) {
            builder.appendQueryParameter(DxFIWmn.PlQufnvoIgiiieh, payDeeplink.aXYSYCVY());
        }
        String strELbhX59K = payDeeplink.eLbhX59K();
        if (strELbhX59K != null && !StringsKt.isBlank(strELbhX59K)) {
            builder.appendQueryParameter("imgUrl", payDeeplink.eLbhX59K());
        }
        String strZDWsfFRp = payDeeplink.zDWsfFRp();
        if (strZDWsfFRp != null && !StringsKt.isBlank(strZDWsfFRp)) {
            builder.appendQueryParameter("pn", payDeeplink.zDWsfFRp());
        }
        String strIvfTYNl = payDeeplink.ivfTYNl();
        if (strIvfTYNl != null && !StringsKt.isBlank(strIvfTYNl)) {
            builder.appendQueryParameter(UpiGTMLoader.pv6OM().z4RQA() ? "pyMid" : "mid", payDeeplink.ivfTYNl());
        }
        String strDUI84 = payDeeplink.dUI84();
        if (strDUI84 != null && !StringsKt.isBlank(strDUI84)) {
            builder.appendQueryParameter(SFMiYa.QR_KEY_IN_UPI_DL, payDeeplink.dUI84());
        }
        String strOZ7qYn = payDeeplink.oZ7qYn();
        if (strOZ7qYn != null && !StringsKt.isBlank(strOZ7qYn)) {
            builder.appendQueryParameter("utm_medium", payDeeplink.oZ7qYn());
        }
        String strOsx7Pl0E = payDeeplink.osx7Pl0E();
        if (strOsx7Pl0E != null && !StringsKt.isBlank(strOsx7Pl0E)) {
            builder.appendQueryParameter("pyPh", payDeeplink.osx7Pl0E());
        }
        builder.appendQueryParameter("paytmEt", payDeeplink.zPJpxWz() ? "Y" : "N");
        builder.appendQueryParameter("paytmCEt", payDeeplink.qLLw0g() ? "Y" : "N");
        builder.appendQueryParameter("paytmIsM", Intrinsics.areEqual(bool, Boolean.TRUE) ? "Y" : "N");
        String strDecode = URLDecoder.decode(builder.build().toString(), "UTF-8");
        Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
        return strDecode;
    }
}
