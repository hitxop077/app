package net.one97.paytm.nativesdk.common.helpers;

import com.android.volley.NetworkResponse;
import com.android.volley.VolleyError;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.model.AccountBalance;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.PayModeSubTypeConsultDetail;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.model.PcfDetailsResponse;
import net.one97.paytm.nativesdk.common.model.ResultInfo;
import net.one97.paytm.nativesdk.common.model.UPISubPayModeConvFee;
import net.one97.paytm.nativesdk.common.model.VerticalFeeDisplayModel;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u001a\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001c\u0010\u0012\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J:\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J$\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J \u0010!\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u000fH\u0002J4\u0010#\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0016\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\"\u0010$\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020 2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\"\u001a\u00020\u000fH\u0002J4\u0010&\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0016\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020%2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J4\u0010(\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0016\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020%2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J2\u0010)\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\"\u001a\u00020\u000fH\u0002J\u0018\u0010*\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u001eH\u0002J\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u000fH\u0002J\b\u0010.\u001a\u00020\u000fH\u0016J\u001c\u0010/\u001a\u00020\u00052\b\u00100\u001a\u0004\u0018\u0001012\b\u00102\u001a\u0004\u0018\u000103H\u0016J$\u00104\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u00105\u001a\u00020,H\u0002J\u0010\u00106\u001a\u00020\u00052\u0006\u00107\u001a\u000208H\u0002J \u00109\u001a\u00020\u00052\u0006\u00107\u001a\u0002082\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\u000fH\u0002¨\u0006<"}, d2 = {"Lnet/one97/paytm/nativesdk/common/helpers/PCFHelperAIO;", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient;", "<init>", "()V", "doCheckout", "", "callbackData", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$CallbackData;", "onCheckoutResponse", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$OnCheckoutResponse;", "applyAnotherOffer", "applyAnotherOfferListener", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ApplyAnotherOfferListener;", "onOtherPayModeSelected", "isOrderCreated", "", "listener", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$OtherPayOptionsListener;", "verifyCart", "onVerifyResponse", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$OnVerifyResponse;", "handleVerifyResponse", "response", "Lnet/one97/paytm/nativesdk/common/model/PcfDetailsResponse;", "paymentMode", "", CJRConstants.PASS_ACCT_TYPE, EMIConstants.PAYMENT_INTENT, "Lnet/one97/paytm/nativesdk/common/model/PaymentIntent;", "createConvenienceFeeResponse", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ConvFeeResponse;", "consultDetail", "Lnet/one97/paytm/nativesdk/common/model/PcfDetailsResponse$ConsultDetail;", "handleEmptySubTypeDetails", "isPFCFSplitEnabled", "handleSubTypeDetails", "createUpiConvFeeSubMode", "Lnet/one97/paytm/nativesdk/common/model/UPISubPayModeConvFee;", "handleSplitEnabledCase", "upiSubPayModeConvFee", "handleSplitDisabledCase", "createVerticalFeeModel", "setCommonValues", "getFeeRateValueJSON", "Lorg/json/JSONObject;", "isPrepaidCard", "isConvFeeEnabled", "createOrderInfoFragment", "showOrderInfoFragment", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ShowOrderInfoFragment;", "verifyModel", "", "handleUPISubPaymentMode", SDKConstants.PAY_METHOD, "addAllUPISubTypes", "jsonArray", "Lorg/json/JSONArray;", "addSpecificUPISubType", PayUtility.IS_UPI_CREDIT_LINE, "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PCFHelperAIO implements PaytmSDKRequestClient {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static PCFHelperAIO INSTANCE = null;
    private static final String TAG = "PCFHelperAIO";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\u0007H\u0007J\b\u0010\t\u001a\u00020\nH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/nativesdk/common/helpers/PCFHelperAIO$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "INSTANCE", "Lnet/one97/paytm/nativesdk/common/helpers/PCFHelperAIO;", "getInstance", "destroyInstance", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void destroyInstance() {
            PCFHelperAIO.INSTANCE = null;
        }

        @JvmStatic
        public final PCFHelperAIO getInstance() {
            if (PCFHelperAIO.INSTANCE == null) {
                PCFHelperAIO.INSTANCE = new PCFHelperAIO();
            }
            PCFHelperAIO pCFHelperAIO = PCFHelperAIO.INSTANCE;
            Intrinsics.checkNotNull(pCFHelperAIO);
            return pCFHelperAIO;
        }

        private Companion() {
        }
    }

    private final void addAllUPISubTypes(JSONArray jsonArray) {
        jsonArray.put(SDKConstants.UPI_CREDIT_CARD);
        jsonArray.put(SDKConstants.UPI_PPIWALLET);
        jsonArray.put(SDKConstants.UPI_CREDITLINE);
    }

    private final void addSpecificUPISubType(JSONArray jsonArray, String accountType, boolean isUpiCreditLine) {
        if (isUpiCreditLine) {
            jsonArray.put(SDKConstants.UPI_CREDITLINE);
        }
        if (Intrinsics.areEqual(accountType, "CREDIT")) {
            jsonArray.put(SDKConstants.UPI_CREDIT_CARD);
        }
    }

    private final PaytmSDKRequestClient.ConvFeeResponse createConvenienceFeeResponse(PcfDetailsResponse.ConsultDetail consultDetail, String accountType, PaymentIntent paymentIntent) {
        PcfDetailsResponse.ConsultDetail consultDetail2;
        PaytmSDKRequestClient.ConvFeeResponse convFeeResponse = new PaytmSDKRequestClient.ConvFeeResponse();
        boolean z10 = GTMLoader.getBoolean(SDKConstants.KEY_IS_PF_CF_SPLIT_ENABLED, false);
        List<PayModeSubTypeConsultDetail> payModeSubTypeConsultDetails = consultDetail.getPayModeSubTypeConsultDetails();
        if (payModeSubTypeConsultDetails == null || payModeSubTypeConsultDetails.isEmpty()) {
            consultDetail2 = consultDetail;
            handleEmptySubTypeDetails(consultDetail2, convFeeResponse, z10);
        } else {
            consultDetail2 = consultDetail;
            handleSubTypeDetails(consultDetail2, accountType, convFeeResponse, z10, paymentIntent);
        }
        setCommonValues(consultDetail2, convFeeResponse);
        return convFeeResponse;
    }

    private final UPISubPayModeConvFee createUpiConvFeeSubMode(PcfDetailsResponse.ConsultDetail consultDetail, String accountType, boolean isPFCFSplitEnabled) {
        boolean z10;
        UPISubPayModeConvFee uPISubPayModeConvFee = new UPISubPayModeConvFee(null, null, null, null, null, 31, null);
        List<PayModeSubTypeConsultDetail> payModeSubTypeConsultDetails = consultDetail.getPayModeSubTypeConsultDetails();
        if (payModeSubTypeConsultDetails != null) {
            z10 = false;
            for (PayModeSubTypeConsultDetail payModeSubTypeConsultDetail : payModeSubTypeConsultDetails) {
                String value = isPFCFSplitEnabled ? payModeSubTypeConsultDetail.getConvenienceCharges().getValue() : payModeSubTypeConsultDetail.getTotalConvenienceCharges().getValue();
                if (PaymentCalcUtils.checkAmountIsNonZero(value)) {
                    z10 = true;
                }
                String payModeSubType = payModeSubTypeConsultDetail.getPayModeSubType();
                int iHashCode = payModeSubType.hashCode();
                if (iHashCode != -1184005403) {
                    if (iHashCode != -177300930) {
                        if (iHashCode == 789687697 && payModeSubType.equals(SDKConstants.UPI_PPIWALLET)) {
                            uPISubPayModeConvFee.setConvenienceUPIPPIFee(value);
                        }
                    } else if (payModeSubType.equals(SDKConstants.UPI_CREDITLINE)) {
                        uPISubPayModeConvFee.setConvenienceUPICreditLineFee(value);
                    }
                } else if (payModeSubType.equals(SDKConstants.UPI_CREDIT_CARD)) {
                    uPISubPayModeConvFee.setConvenienceUPICCFee(value);
                }
            }
        } else {
            z10 = false;
        }
        uPISubPayModeConvFee.setUpiSubModeFeeEnable(Boolean.valueOf(Intrinsics.areEqual(accountType, SDKConstants.UPI_INTENT) && z10));
        return uPISubPayModeConvFee;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    /* JADX WARN: Multi-variable type inference failed */
    private final void createVerticalFeeModel(PcfDetailsResponse.ConsultDetail consultDetail, UPISubPayModeConvFee upiSubPayModeConvFee, String accountType, boolean isPFCFSplitEnabled) {
        List<PayModeSubTypeConsultDetail> payModeSubTypeConsultDetails;
        Object obj;
        PayModeSubTypeConsultDetail payModeSubTypeConsultDetail;
        AccountBalance platformCharges;
        String value;
        String value2;
        Object objValueOf = null;
        Object objValueOf2 = Double.valueOf(0.0d);
        if (isPFCFSplitEnabled) {
            AccountBalance platformCharges2 = consultDetail.getPlatformCharges();
            Double dValueOf = (platformCharges2 == null || (value2 = platformCharges2.getValue()) == null) ? null : Double.valueOf(Double.parseDouble(value2));
            if (dValueOf != null) {
                double dDoubleValue = dValueOf.doubleValue();
                obj = dValueOf;
                if (dDoubleValue <= 0.0d) {
                    payModeSubTypeConsultDetails = consultDetail.getPayModeSubTypeConsultDetails();
                    if (payModeSubTypeConsultDetails != null && (payModeSubTypeConsultDetail = payModeSubTypeConsultDetails.get(0)) != null && (platformCharges = payModeSubTypeConsultDetail.getPlatformCharges()) != null && (value = platformCharges.getValue()) != null) {
                        objValueOf = Double.valueOf(Double.parseDouble(value));
                    }
                    obj = objValueOf;
                }
            } else {
                payModeSubTypeConsultDetails = consultDetail.getPayModeSubTypeConsultDetails();
                if (payModeSubTypeConsultDetails != null) {
                    objValueOf = Double.valueOf(Double.parseDouble(value));
                }
                obj = objValueOf;
            }
            objValueOf = consultDetail.getPlatformFeeText();
            objValueOf2 = obj;
        }
        MerchantBL.getMerchantInstance().setVerticalFeeDisplayModel(new VerticalFeeDisplayModel(objValueOf2, null, objValueOf, null, consultDetail.getConvenienceFeeText(), null, upiSubPayModeConvFee));
    }

    public static /* synthetic */ void createVerticalFeeModel$default(PCFHelperAIO pCFHelperAIO, PcfDetailsResponse.ConsultDetail consultDetail, UPISubPayModeConvFee uPISubPayModeConvFee, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            uPISubPayModeConvFee = null;
        }
        if ((i10 & 4) != 0) {
            str = null;
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        pCFHelperAIO.createVerticalFeeModel(consultDetail, uPISubPayModeConvFee, str, z10);
    }

    @JvmStatic
    public static final void destroyInstance() {
        INSTANCE.destroyInstance();
    }

    private final JSONObject getFeeRateValueJSON(boolean isPrepaidCard) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (isPrepaidCard) {
            jSONObject.put(SDKConstants.FEE_RATE_PREPAID_CARD_CHECK, true);
            return jSONObject;
        }
        jSONObject.put(SDKConstants.FEE_RATE_CORPORATE_CARD_CHECK, true);
        return jSONObject;
    }

    @JvmStatic
    public static final PCFHelperAIO getInstance() {
        return INSTANCE.getInstance();
    }

    private final void handleEmptySubTypeDetails(PcfDetailsResponse.ConsultDetail consultDetail, PaytmSDKRequestClient.ConvFeeResponse response, boolean isPFCFSplitEnabled) {
        if (!isPFCFSplitEnabled) {
            AccountBalance totalConvenienceCharges = consultDetail.getTotalConvenienceCharges();
            response.setAggregatePGConvFee(totalConvenienceCharges != null ? totalConvenienceCharges.getValue() : null);
            createVerticalFeeModel$default(this, consultDetail, null, null, false, 6, null);
        } else {
            AccountBalance convenienceCharges = consultDetail.getConvenienceCharges();
            response.setAggregatePGConvFee(convenienceCharges != null ? convenienceCharges.getValue() : null);
            response.setPlatFormFeeText(consultDetail.getPlatformFeeText());
            createVerticalFeeModel$default(this, consultDetail, null, null, true, 6, null);
        }
    }

    private final void handleSplitDisabledCase(PcfDetailsResponse.ConsultDetail consultDetail, String accountType, PaytmSDKRequestClient.ConvFeeResponse response, UPISubPayModeConvFee upiSubPayModeConvFee, PaymentIntent paymentIntent) {
        String value;
        if (paymentIntent != null && paymentIntent.isUpiCreditLine()) {
            value = upiSubPayModeConvFee.getConvenienceUPICreditLineFee();
        } else if (Intrinsics.areEqual(accountType, "CREDIT")) {
            value = upiSubPayModeConvFee.getConvenienceUPICCFee();
        } else {
            AccountBalance totalConvenienceCharges = consultDetail.getTotalConvenienceCharges();
            value = totalConvenienceCharges != null ? totalConvenienceCharges.getValue() : null;
        }
        response.setAggregatePGConvFee(value);
        AccountBalance totalConvenienceCharges2 = consultDetail.getTotalConvenienceCharges();
        upiSubPayModeConvFee.setUpiSavingAccFee(totalConvenienceCharges2 != null ? totalConvenienceCharges2.getValue() : null);
        if (Intrinsics.areEqual(SDKConstants.UPI_INTENT, accountType)) {
            MerchantBL.getMerchantInstance().setVerticalFeeDisplayModel(new VerticalFeeDisplayModel(null, null, null, null, null, null, upiSubPayModeConvFee));
        }
    }

    private final void handleSplitEnabledCase(PcfDetailsResponse.ConsultDetail consultDetail, String accountType, PaytmSDKRequestClient.ConvFeeResponse response, UPISubPayModeConvFee upiSubPayModeConvFee, PaymentIntent paymentIntent) {
        String value;
        if (!Intrinsics.areEqual(accountType, SDKConstants.UPI_INTENT)) {
            if (paymentIntent != null && paymentIntent.isUpiCreditLine()) {
                value = upiSubPayModeConvFee.getConvenienceUPICreditLineFee();
            } else if (Intrinsics.areEqual(accountType, "CREDIT")) {
                value = upiSubPayModeConvFee.getConvenienceUPICCFee();
            } else {
                AccountBalance convenienceCharges = consultDetail.getConvenienceCharges();
                value = convenienceCharges != null ? convenienceCharges.getValue() : null;
            }
            response.setAggregatePGConvFee(value);
        }
        AccountBalance convenienceCharges2 = consultDetail.getConvenienceCharges();
        upiSubPayModeConvFee.setUpiSavingAccFee(convenienceCharges2 != null ? convenienceCharges2.getValue() : null);
        response.setPlatFormFeeText(consultDetail.getPlatformFeeText());
        createVerticalFeeModel(consultDetail, upiSubPayModeConvFee, accountType, true);
    }

    private final void handleSubTypeDetails(PcfDetailsResponse.ConsultDetail consultDetail, String accountType, PaytmSDKRequestClient.ConvFeeResponse response, boolean isPFCFSplitEnabled, PaymentIntent paymentIntent) {
        PaytmSDKRequestClient.ConvFeeResponse convFeeResponse;
        UPISubPayModeConvFee uPISubPayModeConvFeeCreateUpiConvFeeSubMode = createUpiConvFeeSubMode(consultDetail, accountType, isPFCFSplitEnabled);
        if (isPFCFSplitEnabled) {
            convFeeResponse = response;
            handleSplitEnabledCase(consultDetail, accountType, convFeeResponse, uPISubPayModeConvFeeCreateUpiConvFeeSubMode, paymentIntent);
        } else {
            convFeeResponse = response;
            handleSplitDisabledCase(consultDetail, accountType, convFeeResponse, uPISubPayModeConvFeeCreateUpiConvFeeSubMode, paymentIntent);
        }
        convFeeResponse.setUpiConvFeeSubMode(uPISubPayModeConvFeeCreateUpiConvFeeSubMode);
    }

    private final void handleUPISubPaymentMode(PaymentIntent paymentIntent, String accountType, JSONObject payMethod) throws JSONException {
        if (Intrinsics.areEqual(paymentIntent != null ? paymentIntent.getMode() : null, "UPI")) {
            JSONArray jSONArray = new JSONArray();
            if (Intrinsics.areEqual(paymentIntent.getPayOption(), SDKConstants.UPI_INTENT)) {
                payMethod.put(SDKConstants.PG_PAY_OPTION, SDKConstants.UPI_INTENT);
                addAllUPISubTypes(jSONArray);
            } else if (accountType != null) {
                payMethod.put(SDKConstants.PG_PAY_OPTION, SDKConstants.UPI_INTENT);
                addSpecificUPISubType(jSONArray, accountType, paymentIntent.isUpiCreditLine());
            }
            payMethod.put(SDKConstants.PG_UPI_MODE_SUB_TYPES, jSONArray);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleVerifyResponse(PcfDetailsResponse response, String paymentMode, String accountType, PaytmSDKRequestClient.OnVerifyResponse onVerifyResponse, PaymentIntent paymentIntent) {
        PcfDetailsResponse.PcfBody body;
        Map<String, PcfDetailsResponse.ConsultDetail> consultDetails;
        PcfDetailsResponse.ConsultDetail consultDetail;
        PaytmSDKRequestClient.VerifyResponseData verifyResponseData = new PaytmSDKRequestClient.VerifyResponseData();
        if (response != null && (body = response.getBody()) != null && (consultDetails = body.getConsultDetails()) != null && (consultDetail = consultDetails.get(paymentMode)) != null) {
            verifyResponseData.setConvFeeResponse(createConvenienceFeeResponse(consultDetail, accountType, paymentIntent));
        }
        if (onVerifyResponse != null) {
            onVerifyResponse.onVerifySuccess(verifyResponseData);
        }
    }

    private final void setCommonValues(PcfDetailsResponse.ConsultDetail consultDetail, PaytmSDKRequestClient.ConvFeeResponse response) {
        response.setConvFeeLabel(consultDetail.getText());
        AccountBalance totalTransactionAmount = consultDetail.getTotalTransactionAmount();
        response.setTotalAmtIncConvFee(totalTransactionAmount != null ? totalTransactionAmount.getValue() : null);
        AccountBalance baseTransactionAmount = consultDetail.getBaseTransactionAmount();
        response.setTotalAmtExConvFee(baseTransactionAmount != null ? baseTransactionAmount.getValue() : null);
        response.setConvenienceFeeText(consultDetail.getConvenienceFeeText());
        response.setPlatFormFeeText(consultDetail.getPlatformFeeText());
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public boolean isConvFeeEnabled() {
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        Body body = cjPayMethodResponse != null ? cjPayMethodResponse.getBody() : null;
        if (body == null || !body.isPcfEnabled()) {
            return false;
        }
        String paymentFlow = body.getPaymentFlow();
        return ((paymentFlow == null || paymentFlow.equals("HYBRID")) && DirectPaymentBL.getInstance().isPaytmWalletChecked()) ? false : true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x0163  */
    /* JADX WARN: Code duplicated, block: B:106:0x0178  */
    /* JADX WARN: Code duplicated, block: B:118:0x019f  */
    /* JADX WARN: Code duplicated, block: B:119:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:132:0x01d4 A[Catch: Exception -> 0x01a2, TryCatch #0 {Exception -> 0x01a2, blocks: (B:116:0x0199, B:122:0x01a4, B:124:0x01b1, B:126:0x01b7, B:128:0x01bf, B:130:0x01c5, B:132:0x01d4, B:133:0x01d9), top: B:143:0x0199 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0199 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:78:0x0102  */
    /* JADX WARN: Code duplicated, block: B:81:0x0109  */
    /* JADX WARN: Code duplicated, block: B:86:0x0115  */
    /* JADX WARN: Code duplicated, block: B:89:0x012b  */
    /* JADX WARN: Code duplicated, block: B:97:0x014a  */
    /* JADX WARN: Failed to find 'out' block for switch in B:40:0x0090. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, java.lang.String] */
    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public void verifyCart(PaytmSDKRequestClient.CallbackData callbackData, final PaytmSDKRequestClient.OnVerifyResponse onVerifyResponse) throws JSONException {
        ArrayList<PaymentIntent> arrayList;
        boolean z10;
        boolean z11;
        boolean z12;
        String str;
        JSONObject jSONObject;
        String mode;
        String mode2;
        ArrayList<String> channels;
        String str2;
        JSONObject feeRateValueJSON;
        boolean z13;
        ArrayList<String> banks;
        ArrayList<String> channels2;
        ArrayList<String> banks2;
        JSONArray jSONArray = new JSONArray();
        final String accountType = null;
        ArrayList<PaymentIntent> paymentIntents = callbackData != null ? callbackData.getPaymentIntents() : null;
        boolean z14 = false;
        PaymentIntent paymentIntent = paymentIntents != null ? paymentIntents.get(0) : null;
        if (paymentIntent != null) {
            accountType = paymentIntent.getAccountType();
        }
        boolean z15 = true;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = paymentIntent != null ? paymentIntent.getMode() : accountType;
        if (PaymentCalcUtils.isHybridCase() && DirectPaymentBL.getInstance().isPaytmWalletChecked()) {
            objectRef.element = PaymentModeUtils.getWalletPaymodeKey().name();
        }
        if (paymentIntents != null && !paymentIntents.isEmpty()) {
            int size = SDKUtility.isAddMoneyPcfFlow() ? paymentIntents.size() : 1;
            int i10 = 0;
            while (i10 < size) {
                PaymentIntent paymentIntent2 = paymentIntents.get(i10);
                JSONObject jSONObject2 = new JSONObject();
                String mode3 = paymentIntent2 != null ? paymentIntent2.getMode() : accountType;
                String str3 = "";
                if (mode3 != null) {
                    z10 = z15;
                    switch (mode3.hashCode()) {
                        case -1741862919:
                            arrayList = paymentIntents;
                            z11 = false;
                            if (mode3.equals("WALLET")) {
                                objectRef.element = "WALLET";
                            }
                            break;
                        case -1204498809:
                            if (!mode3.equals(SDKConstants.EMI_CARDLESS)) {
                                arrayList = paymentIntents;
                                z11 = false;
                            } else {
                                channels = paymentIntent2.getChannels();
                                if (channels != null || channels.isEmpty() || (str2 = channels.get(0)) == null) {
                                    str2 = "";
                                }
                                if (!paymentIntent2.isPrepaidCard() || paymentIntent2.isCorporateCard()) {
                                    feeRateValueJSON = getFeeRateValueJSON(paymentIntent2.isPrepaidCard());
                                    z13 = z10;
                                } else {
                                    feeRateValueJSON = jSONObject2;
                                    z13 = false;
                                }
                                arrayList = paymentIntents;
                                if (!Intrinsics.areEqual("EMI", paymentIntent2.getMode()) || Intrinsics.areEqual(SDKConstants.EMI_DC, paymentIntent2.getMode()) || Intrinsics.areEqual(SDKConstants.EMI_CARDLESS, paymentIntent2.getMode())) {
                                    banks = paymentIntent2.getBanks();
                                    if (banks != null && !banks.isEmpty()) {
                                        feeRateValueJSON.put(SDKConstants.KEY_ISSUER_BANK, banks.get(0));
                                        z13 = z10;
                                    }
                                    z12 = z13;
                                    channels2 = paymentIntent2.getChannels();
                                    if (channels2 != null || channels2.isEmpty()) {
                                        z11 = false;
                                    } else {
                                        z11 = false;
                                        feeRateValueJSON.put(SDKConstants.KEY_CARD_NETWORK, channels2.get(0));
                                        z12 = z10;
                                    }
                                    str = str2;
                                    jSONObject2 = feeRateValueJSON;
                                } else {
                                    z12 = z13;
                                    str = str2;
                                    jSONObject2 = feeRateValueJSON;
                                    z11 = false;
                                }
                            }
                            break;
                        case 68769:
                            if (!mode3.equals("EMI")) {
                                arrayList = paymentIntents;
                                z11 = false;
                            } else {
                                channels = paymentIntent2.getChannels();
                                if (channels != null) {
                                    str2 = "";
                                } else {
                                    str2 = "";
                                }
                                if (paymentIntent2.isPrepaidCard()) {
                                    feeRateValueJSON = getFeeRateValueJSON(paymentIntent2.isPrepaidCard());
                                    z13 = z10;
                                } else {
                                    feeRateValueJSON = getFeeRateValueJSON(paymentIntent2.isPrepaidCard());
                                    z13 = z10;
                                }
                                arrayList = paymentIntents;
                                if (!Intrinsics.areEqual("EMI", paymentIntent2.getMode())) {
                                }
                                banks = paymentIntent2.getBanks();
                                if (banks != null) {
                                    feeRateValueJSON.put(SDKConstants.KEY_ISSUER_BANK, banks.get(0));
                                    z13 = z10;
                                }
                                z12 = z13;
                                channels2 = paymentIntent2.getChannels();
                                if (channels2 != null) {
                                    z11 = false;
                                } else {
                                    z11 = false;
                                }
                                str = str2;
                                jSONObject2 = feeRateValueJSON;
                            }
                            break;
                        case 1106982965:
                            if (mode3.equals(BaseViewModel.PaymentType.WALLETTP)) {
                                banks2 = paymentIntent2.getBanks();
                                if (banks2 != null) {
                                    if (banks2.isEmpty() || (str = banks2.get(0)) == null) {
                                        str = "";
                                    }
                                    arrayList = paymentIntents;
                                    z12 = false;
                                    z11 = false;
                                }
                            }
                            arrayList = paymentIntents;
                            z11 = false;
                            break;
                        case 1280945827:
                            if (!mode3.equals("DEBIT_CARD")) {
                                arrayList = paymentIntents;
                                z11 = false;
                            } else {
                                channels = paymentIntent2.getChannels();
                                if (channels != null) {
                                    str2 = "";
                                } else {
                                    str2 = "";
                                }
                                if (paymentIntent2.isPrepaidCard()) {
                                    feeRateValueJSON = getFeeRateValueJSON(paymentIntent2.isPrepaidCard());
                                    z13 = z10;
                                } else {
                                    feeRateValueJSON = getFeeRateValueJSON(paymentIntent2.isPrepaidCard());
                                    z13 = z10;
                                }
                                arrayList = paymentIntents;
                                if (!Intrinsics.areEqual("EMI", paymentIntent2.getMode())) {
                                }
                                banks = paymentIntent2.getBanks();
                                if (banks != null) {
                                    feeRateValueJSON.put(SDKConstants.KEY_ISSUER_BANK, banks.get(0));
                                    z13 = z10;
                                }
                                z12 = z13;
                                channels2 = paymentIntent2.getChannels();
                                if (channels2 != null) {
                                    z11 = false;
                                } else {
                                    z11 = false;
                                }
                                str = str2;
                                jSONObject2 = feeRateValueJSON;
                            }
                            break;
                        case 1878720662:
                            if (!mode3.equals("CREDIT_CARD")) {
                                arrayList = paymentIntents;
                                z11 = false;
                            } else {
                                channels = paymentIntent2.getChannels();
                                if (channels != null) {
                                    str2 = "";
                                } else {
                                    str2 = "";
                                }
                                if (paymentIntent2.isPrepaidCard()) {
                                    feeRateValueJSON = getFeeRateValueJSON(paymentIntent2.isPrepaidCard());
                                    z13 = z10;
                                } else {
                                    feeRateValueJSON = getFeeRateValueJSON(paymentIntent2.isPrepaidCard());
                                    z13 = z10;
                                }
                                arrayList = paymentIntents;
                                if (!Intrinsics.areEqual("EMI", paymentIntent2.getMode())) {
                                }
                                banks = paymentIntent2.getBanks();
                                if (banks != null) {
                                    feeRateValueJSON.put(SDKConstants.KEY_ISSUER_BANK, banks.get(0));
                                    z13 = z10;
                                }
                                z12 = z13;
                                channels2 = paymentIntent2.getChannels();
                                if (channels2 != null) {
                                    z11 = false;
                                } else {
                                    z11 = false;
                                }
                                str = str2;
                                jSONObject2 = feeRateValueJSON;
                            }
                            break;
                        case 2048790749:
                            if (!mode3.equals(SDKConstants.EMI_DC)) {
                                arrayList = paymentIntents;
                                z11 = false;
                            } else {
                                channels = paymentIntent2.getChannels();
                                if (channels != null) {
                                    str2 = "";
                                } else {
                                    str2 = "";
                                }
                                if (paymentIntent2.isPrepaidCard()) {
                                    feeRateValueJSON = getFeeRateValueJSON(paymentIntent2.isPrepaidCard());
                                    z13 = z10;
                                } else {
                                    feeRateValueJSON = getFeeRateValueJSON(paymentIntent2.isPrepaidCard());
                                    z13 = z10;
                                }
                                arrayList = paymentIntents;
                                if (!Intrinsics.areEqual("EMI", paymentIntent2.getMode())) {
                                }
                                banks = paymentIntent2.getBanks();
                                if (banks != null) {
                                    feeRateValueJSON.put(SDKConstants.KEY_ISSUER_BANK, banks.get(0));
                                    z13 = z10;
                                }
                                z12 = z13;
                                channels2 = paymentIntent2.getChannels();
                                if (channels2 != null) {
                                    z11 = false;
                                } else {
                                    z11 = false;
                                }
                                str = str2;
                                jSONObject2 = feeRateValueJSON;
                            }
                            break;
                        case 2134027076:
                            if (mode3.equals("NET_BANKING")) {
                                banks2 = paymentIntent2.getBanks();
                                if (banks2 != null) {
                                    if (banks2.isEmpty()) {
                                        str = "";
                                    } else {
                                        str = "";
                                    }
                                    arrayList = paymentIntents;
                                    z12 = false;
                                    z11 = false;
                                }
                            }
                            arrayList = paymentIntents;
                            z11 = false;
                            break;
                        default:
                            arrayList = paymentIntents;
                            z11 = false;
                            break;
                    }
                    jSONObject = new JSONObject();
                    if (paymentIntent2 != null) {
                        try {
                            mode = paymentIntent2.getMode();
                            if (mode == null) {
                                str3 = mode;
                            }
                        } catch (Exception e10) {
                            LogUtility.printStackTrace(TAG, e10);
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                    jSONObject.put(SDKConstants.PAY_METHOD, str3);
                    handleUPISubPaymentMode(paymentIntent2, accountType, jSONObject);
                    jSONObject.put(SDKConstants.INSTRUMENT_ID, str);
                    if (paymentIntent2 != null && (mode2 = paymentIntent2.getMode()) != null && !mode2.equals("BALANCE") && SDKUtility.isAddMoneyPcfFlow()) {
                        jSONObject.put(SDKConstants.ADD_MONEY_AMOUNT, DirectPaymentBL.getInstance().getDifferentialAmount());
                    }
                    if (z12) {
                        jSONObject.put(SDKConstants.FEE_RATE_FACTORS, jSONObject2);
                    }
                    jSONArray.put(jSONObject);
                    i10++;
                    z14 = z11;
                    z15 = z10;
                    paymentIntents = arrayList;
                    accountType = null;
                } else {
                    arrayList = paymentIntents;
                    z10 = z15;
                    z11 = z14;
                }
                z12 = z11;
                str = "";
                jSONObject = new JSONObject();
                if (paymentIntent2 != null) {
                    mode = paymentIntent2.getMode();
                    if (mode == null) {
                        str3 = mode;
                    }
                }
                jSONObject.put(SDKConstants.PAY_METHOD, str3);
                handleUPISubPaymentMode(paymentIntent2, accountType, jSONObject);
                jSONObject.put(SDKConstants.INSTRUMENT_ID, str);
                if (paymentIntent2 != null) {
                    jSONObject.put(SDKConstants.ADD_MONEY_AMOUNT, DirectPaymentBL.getInstance().getDifferentialAmount());
                }
                if (z12) {
                    jSONObject.put(SDKConstants.FEE_RATE_FACTORS, jSONObject2);
                }
                jSONArray.put(jSONObject);
                i10++;
                z14 = z11;
                z15 = z10;
                paymentIntents = arrayList;
                accountType = null;
            }
        }
        final PaymentIntent paymentIntent3 = paymentIntent;
        NativeSDKRepository.INSTANCE.getInstance().fetchPcfDetails(jSONArray, callbackData != null ? callbackData.getFta() : null, new NativeSDKRepository.Callback<PcfDetailsResponse>() { // from class: net.one97.paytm.nativesdk.common.helpers.PCFHelperAIO.verifyCart.5
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, PcfDetailsResponse errorInfo) {
                String resultMsg;
                NetworkResponse networkResponse;
                PcfDetailsResponse.PcfBody body;
                ResultInfo resultInfo;
                PaytmSDKRequestClient.ApiResponseError apiResponseError = new PaytmSDKRequestClient.ApiResponseError();
                if (errorInfo == null || (body = errorInfo.getBody()) == null || (resultInfo = body.getResultInfo()) == null || (resultMsg = resultInfo.getResultMsg()) == null) {
                    resultMsg = "F";
                }
                apiResponseError.setErrorMsg(resultMsg);
                apiResponseError.setStatusCode((error == null || (networkResponse = error.networkResponse) == null) ? 0 : networkResponse.statusCode);
                PaytmSDKRequestClient.OnVerifyResponse onVerifyResponse2 = onVerifyResponse;
                if (onVerifyResponse2 != null) {
                    onVerifyResponse2.onVerifyError(apiResponseError);
                }
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(PcfDetailsResponse response) {
                PCFHelperAIO.this.handleVerifyResponse(response, objectRef.element, accountType, onVerifyResponse, paymentIntent3);
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public void applyAnotherOffer(PaytmSDKRequestClient.ApplyAnotherOfferListener applyAnotherOfferListener) {
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public void createOrderInfoFragment(PaytmSDKRequestClient.ShowOrderInfoFragment showOrderInfoFragment, Object verifyModel) {
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public void doCheckout(PaytmSDKRequestClient.CallbackData callbackData, PaytmSDKRequestClient.OnCheckoutResponse onCheckoutResponse) {
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public void onOtherPayModeSelected(boolean isOrderCreated, PaytmSDKRequestClient.OtherPayOptionsListener listener) {
    }
}
