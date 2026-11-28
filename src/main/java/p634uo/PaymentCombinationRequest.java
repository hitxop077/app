package p634uo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.pluginupi.common.model.transaction.CampaignInfo;
import net.one97.paytm.upi.transaction.common.combinationV2.models.AmountSerializer;
import net.one97.paytm.upi.transaction.common.combinationV2.models.StringSerializer;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: uo.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001BÅ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0018J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0018J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0018J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0018J\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0018J\u0012\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u0018J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u0018J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u0018J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u0018J\u0012\u0010)\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b)\u0010*JÎ\u0001\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b-\u0010\u0018J\u0010\u0010/\u001a\u00020.HÖ\u0001¢\u0006\u0004\b/\u00100J\u001a\u00103\u001a\u00020\u000e2\b\u00102\u001a\u0004\u0018\u000101HÖ\u0003¢\u0006\u0004\b3\u00104R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00105\u001a\u0004\b6\u0010\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00105\u001a\u0004\b7\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00105\u001a\u0004\b8\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00105\u001a\u0004\b9\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00105\u001a\u0004\b:\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00105\u001a\u0004\b;\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00105\u001a\u0004\b<\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b=\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00105\u001a\u0004\b>\u0010\u0018R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010?\u001a\u0004\b@\u0010\"R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010A\u001a\u0004\b\u000f\u0010$R$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u00105\u001a\u0004\bB\u0010\u0018\"\u0004\bC\u0010DR$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u00105\u001a\u0004\bE\u0010\u0018\"\u0004\bF\u0010DR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00105\u001a\u0004\bG\u0010\u0018R$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u00105\u001a\u0004\bH\u0010\u0018\"\u0004\bI\u0010DR$\u0010\u0014\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010J\u001a\u0004\b\u0014\u0010*\"\u0004\bK\u0010LR$\u0010M\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bM\u00105\u001a\u0004\bN\u0010\u0018\"\u0004\bO\u0010DR$\u0010P\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bP\u00105\u001a\u0004\bQ\u0010\u0018\"\u0004\bR\u0010DR$\u0010S\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bS\u00105\u001a\u0004\bT\u0010\u0018\"\u0004\bU\u0010DR$\u0010V\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bV\u00105\u001a\u0004\bW\u0010\u0018\"\u0004\bX\u0010DR$\u0010Y\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bY\u00105\u001a\u0004\bZ\u0010\u0018\"\u0004\b[\u0010DR4\u0010^\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010]\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\\8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010c¨\u0006d"}, d2 = {"Luo/MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "receiverVpa", "receiverAccountNo", "receiverIfsc", "txnAmount", "receiverCustId", "receiverPhoneNo", "receiverUpiAccRefId", "receiverAccRefId", "qrCodeString", "Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentBaseClass;", "paymentBaseClass", "", "isBankFlow", "userType", "receiverPhoneNoCountryCode", "senderVpa", "source", "isVPAEnteredFlow", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentBaseClass;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "()Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentBaseClass;", "component11", "()Z", "component12", "component13", "component14", "component15", "component16", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentBaseClass;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Luo/MY3jR;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getReceiverVpa", "getReceiverAccountNo", "getReceiverIfsc", "getTxnAmount", "getReceiverCustId", "getReceiverPhoneNo", "getReceiverUpiAccRefId", "getReceiverAccRefId", "getQrCodeString", "Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentBaseClass;", "getPaymentBaseClass", "Z", "getUserType", "setUserType", "(Ljava/lang/String;)V", "getReceiverPhoneNoCountryCode", "setReceiverPhoneNoCountryCode", "getSenderVpa", "getSource", "setSource", "Ljava/lang/Boolean;", "setVPAEnteredFlow", "(Ljava/lang/Boolean;)V", "qrCodeId", "getQrCodeId", "setQrCodeId", "mid", "getMid", "setMid", "mVpa", "getMVpa", "setMVpa", "orderId", "getOrderId", "setOrderId", "pulseCategory", "getPulseCategory", "setPulseCategory", "Lkotlin/Pair;", "Lnet/one97/paytm/pluginupi/common/model/transaction/CampaignInfo;", "campaignIdLastActionPair", "Lkotlin/Pair;", "getCampaignIdLastActionPair", "()Lkotlin/Pair;", "setCampaignIdLastActionPair", "(Lkotlin/Pair;)V", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaymentCombinationRequest extends IJRPaytmDataModel {
    private transient Pair<CampaignInfo, String> campaignIdLastActionPair;
    private final transient boolean isBankFlow;
    private transient Boolean isVPAEnteredFlow;

    @SerializedName("mVpa")
    private String mVpa;

    @SerializedName("mid")
    private String mid;

    @SerializedName("orderId")
    private String orderId;
    private final transient PaymentBaseClass paymentBaseClass;

    @SerializedName("pulseCategory")
    private String pulseCategory;

    @SerializedName("qrCodeId")
    private String qrCodeId;

    @SerializedName("qrCodeString")
    @JsonAdapter(StringSerializer.class)
    private final String qrCodeString;

    @SerializedName("receiverAccRefId")
    @JsonAdapter(StringSerializer.class)
    private final transient String receiverAccRefId;

    @SerializedName("receiverAccountNumber")
    @JsonAdapter(StringSerializer.class)
    private final String receiverAccountNo;

    @SerializedName("receiverCustId")
    @JsonAdapter(StringSerializer.class)
    private final String receiverCustId;

    @SerializedName("receiverIfsc")
    @JsonAdapter(StringSerializer.class)
    private final String receiverIfsc;

    @SerializedName("receiverPhoneNo")
    @JsonAdapter(StringSerializer.class)
    private final String receiverPhoneNo;

    @SerializedName("receiverPhoneNoCountryCode")
    private String receiverPhoneNoCountryCode;

    @SerializedName("receiverUpiAccRefId")
    @JsonAdapter(StringSerializer.class)
    private final String receiverUpiAccRefId;

    @SerializedName("receiverVpa")
    @JsonAdapter(StringSerializer.class)
    private final String receiverVpa;

    @SerializedName("senderVpa")
    @JsonAdapter(StringSerializer.class)
    private final String senderVpa;
    private transient String source;

    @SerializedName("txnAmount")
    @JsonAdapter(AmountSerializer.class)
    private final String txnAmount;
    private transient String userType;

    public PaymentCombinationRequest() {
        this(null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 65535, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReceiverVpa() {
        return this.receiverVpa;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final PaymentBaseClass getPaymentBaseClass() {
        return this.paymentBaseClass;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsBankFlow() {
        return this.isBankFlow;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getUserType() {
        return this.userType;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getReceiverPhoneNoCountryCode() {
        return this.receiverPhoneNoCountryCode;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSenderVpa() {
        return this.senderVpa;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Boolean getIsVPAEnteredFlow() {
        return this.isVPAEnteredFlow;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReceiverAccountNo() {
        return this.receiverAccountNo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReceiverIfsc() {
        return this.receiverIfsc;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTxnAmount() {
        return this.txnAmount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getReceiverCustId() {
        return this.receiverCustId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getReceiverPhoneNo() {
        return this.receiverPhoneNo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getReceiverUpiAccRefId() {
        return this.receiverUpiAccRefId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getReceiverAccRefId() {
        return this.receiverAccRefId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getQrCodeString() {
        return this.qrCodeString;
    }

    public final PaymentCombinationRequest copy(String receiverVpa, String receiverAccountNo, String receiverIfsc, String txnAmount, String receiverCustId, String receiverPhoneNo, String receiverUpiAccRefId, String receiverAccRefId, String qrCodeString, PaymentBaseClass paymentBaseClass, boolean isBankFlow, String userType, String receiverPhoneNoCountryCode, String senderVpa, String source, Boolean isVPAEnteredFlow) {
        return new PaymentCombinationRequest(receiverVpa, receiverAccountNo, receiverIfsc, txnAmount, receiverCustId, receiverPhoneNo, receiverUpiAccRefId, receiverAccRefId, qrCodeString, paymentBaseClass, isBankFlow, userType, receiverPhoneNoCountryCode, senderVpa, source, isVPAEnteredFlow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentCombinationRequest)) {
            return false;
        }
        PaymentCombinationRequest paymentCombinationRequest = (PaymentCombinationRequest) other;
        return Intrinsics.areEqual(this.receiverVpa, paymentCombinationRequest.receiverVpa) && Intrinsics.areEqual(this.receiverAccountNo, paymentCombinationRequest.receiverAccountNo) && Intrinsics.areEqual(this.receiverIfsc, paymentCombinationRequest.receiverIfsc) && Intrinsics.areEqual(this.txnAmount, paymentCombinationRequest.txnAmount) && Intrinsics.areEqual(this.receiverCustId, paymentCombinationRequest.receiverCustId) && Intrinsics.areEqual(this.receiverPhoneNo, paymentCombinationRequest.receiverPhoneNo) && Intrinsics.areEqual(this.receiverUpiAccRefId, paymentCombinationRequest.receiverUpiAccRefId) && Intrinsics.areEqual(this.receiverAccRefId, paymentCombinationRequest.receiverAccRefId) && Intrinsics.areEqual(this.qrCodeString, paymentCombinationRequest.qrCodeString) && Intrinsics.areEqual(this.paymentBaseClass, paymentCombinationRequest.paymentBaseClass) && this.isBankFlow == paymentCombinationRequest.isBankFlow && Intrinsics.areEqual(this.userType, paymentCombinationRequest.userType) && Intrinsics.areEqual(this.receiverPhoneNoCountryCode, paymentCombinationRequest.receiverPhoneNoCountryCode) && Intrinsics.areEqual(this.senderVpa, paymentCombinationRequest.senderVpa) && Intrinsics.areEqual(this.source, paymentCombinationRequest.source) && Intrinsics.areEqual(this.isVPAEnteredFlow, paymentCombinationRequest.isVPAEnteredFlow);
    }

    public final Pair<CampaignInfo, String> getCampaignIdLastActionPair() {
        return this.campaignIdLastActionPair;
    }

    public final String getMVpa() {
        return this.mVpa;
    }

    public final String getMid() {
        return this.mid;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final PaymentBaseClass getPaymentBaseClass() {
        return this.paymentBaseClass;
    }

    public final String getPulseCategory() {
        return this.pulseCategory;
    }

    public final String getQrCodeId() {
        return this.qrCodeId;
    }

    public final String getQrCodeString() {
        return this.qrCodeString;
    }

    public final String getReceiverAccRefId() {
        return this.receiverAccRefId;
    }

    public final String getReceiverAccountNo() {
        return this.receiverAccountNo;
    }

    public final String getReceiverCustId() {
        return this.receiverCustId;
    }

    public final String getReceiverIfsc() {
        return this.receiverIfsc;
    }

    public final String getReceiverPhoneNo() {
        return this.receiverPhoneNo;
    }

    public final String getReceiverPhoneNoCountryCode() {
        return this.receiverPhoneNoCountryCode;
    }

    public final String getReceiverUpiAccRefId() {
        return this.receiverUpiAccRefId;
    }

    public final String getReceiverVpa() {
        return this.receiverVpa;
    }

    public final String getSenderVpa() {
        return this.senderVpa;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getTxnAmount() {
        return this.txnAmount;
    }

    public final String getUserType() {
        return this.userType;
    }

    public int hashCode() {
        String str = this.receiverVpa;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.receiverAccountNo;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.receiverIfsc;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.txnAmount;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.receiverCustId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.receiverPhoneNo;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.receiverUpiAccRefId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.receiverAccRefId;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.qrCodeString;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        PaymentBaseClass paymentBaseClass = this.paymentBaseClass;
        int iHashCode10 = (((iHashCode9 + (paymentBaseClass == null ? 0 : paymentBaseClass.hashCode())) * 31) + Boolean.hashCode(this.isBankFlow)) * 31;
        String str10 = this.userType;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.receiverPhoneNoCountryCode;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.senderVpa;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.source;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Boolean bool = this.isVPAEnteredFlow;
        return iHashCode14 + (bool != null ? bool.hashCode() : 0);
    }

    public final boolean isBankFlow() {
        return this.isBankFlow;
    }

    public final Boolean isVPAEnteredFlow() {
        return this.isVPAEnteredFlow;
    }

    public final void setCampaignIdLastActionPair(Pair<CampaignInfo, String> pair) {
        this.campaignIdLastActionPair = pair;
    }

    public final void setMVpa(String str) {
        this.mVpa = str;
    }

    public final void setMid(String str) {
        this.mid = str;
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }

    public final void setPulseCategory(String str) {
        this.pulseCategory = str;
    }

    public final void setQrCodeId(String str) {
        this.qrCodeId = str;
    }

    public final void setReceiverPhoneNoCountryCode(String str) {
        this.receiverPhoneNoCountryCode = str;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setUserType(String str) {
        this.userType = str;
    }

    public final void setVPAEnteredFlow(Boolean bool) {
        this.isVPAEnteredFlow = bool;
    }

    public String toString() {
        return "PaymentCombinationRequest(receiverVpa=" + this.receiverVpa + ", receiverAccountNo=" + this.receiverAccountNo + ", receiverIfsc=" + this.receiverIfsc + ", txnAmount=" + this.txnAmount + ", receiverCustId=" + this.receiverCustId + ", receiverPhoneNo=" + this.receiverPhoneNo + ", receiverUpiAccRefId=" + this.receiverUpiAccRefId + ", receiverAccRefId=" + this.receiverAccRefId + ", qrCodeString=" + this.qrCodeString + ", paymentBaseClass=" + this.paymentBaseClass + ", isBankFlow=" + this.isBankFlow + ", userType=" + this.userType + ", receiverPhoneNoCountryCode=" + this.receiverPhoneNoCountryCode + ", senderVpa=" + this.senderVpa + ", source=" + this.source + ", isVPAEnteredFlow=" + this.isVPAEnteredFlow + ")";
    }

    public /* synthetic */ PaymentCombinationRequest(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, PaymentBaseClass paymentBaseClass, boolean z10, String str10, String str11, String str12, String str13, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : paymentBaseClass, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str10, (i10 & 4096) != 0 ? null : str11, (i10 & 8192) != 0 ? null : str12, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str13, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : bool);
    }

    public PaymentCombinationRequest(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, PaymentBaseClass paymentBaseClass, boolean z10, String str10, String str11, String str12, String str13, Boolean bool) {
        this.receiverVpa = str;
        this.receiverAccountNo = str2;
        this.receiverIfsc = str3;
        this.txnAmount = str4;
        this.receiverCustId = str5;
        this.receiverPhoneNo = str6;
        this.receiverUpiAccRefId = str7;
        this.receiverAccRefId = str8;
        this.qrCodeString = str9;
        this.paymentBaseClass = paymentBaseClass;
        this.isBankFlow = z10;
        this.userType = str10;
        this.receiverPhoneNoCountryCode = str11;
        this.senderVpa = str12;
        this.source = str13;
        this.isVPAEnteredFlow = bool;
    }
}
