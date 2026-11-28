package Bo;

import Hj.XbU7b;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\bF\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0095\u0003\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0018\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0002\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010%\u001a\u00020$\u0012\b\b\u0002\u0010&\u001a\u00020\u0002\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010)\u001a\u00020$\u0012\u0006\u0010*\u001a\u00020\u0002¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020$¢\u0006\u0004\b-\u0010.J\u0011\u0010/\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020$¢\u0006\u0004\b1\u0010.J\r\u00102\u001a\u00020\u0002¢\u0006\u0004\b2\u00100J\r\u00103\u001a\u00020$¢\u0006\u0004\b3\u0010.J\r\u00104\u001a\u00020$¢\u0006\u0004\b4\u0010.R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00105\u001a\u0004\b6\u00100R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u00105\u001a\u0004\b7\u00100\"\u0004\b8\u00109R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u00105\u001a\u0004\b:\u00100\"\u0004\b;\u00109R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00105\u001a\u0004\b<\u00100R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00105\u001a\u0004\b=\u00100R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00105\u001a\u0004\b>\u00100R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u00105\u001a\u0004\b?\u00100\"\u0004\b@\u00109R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\bA\u00100R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00105\u001a\u0004\bB\u00100R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\bC\u00100R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00105\u001a\u0004\bD\u00100R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00105\u001a\u0004\bE\u00100R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00105\u001a\u0004\bF\u00100R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00105\u001a\u0004\bG\u00100R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00105\u001a\u0004\bH\u00100R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00105\u001a\u0004\bI\u00100R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00105\u001a\u0004\bJ\u00100R$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00105\u001a\u0004\bP\u00100R$\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u00105\u001a\u0004\bQ\u00100\"\u0004\bR\u00109R\"\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010S\u001a\u0004\bT\u0010UR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u00105\u001a\u0004\b\u001a\u00100R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u00105\u001a\u0004\bV\u00100R$\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u00105\u001a\u0004\bW\u00100\"\u0004\bX\u00109R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u00105\u001a\u0004\bY\u00100R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u00105\u001a\u0004\bZ\u00100R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u00105\u001a\u0004\b\u001f\u00100R\u001c\u0010 \u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u00105\u001a\u0004\b[\u00100R$\u0010!\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u00105\u001a\u0004\b\\\u00100\"\u0004\b]\u00109R$\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u00105\u001a\u0004\b^\u00100\"\u0004\b_\u00109R$\u0010#\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u00105\u001a\u0004\b`\u00100\"\u0004\ba\u00109R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010b\u001a\u0004\b%\u0010.\"\u0004\bc\u0010dR\"\u0010&\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u00105\u001a\u0004\b&\u00100\"\u0004\be\u00109R\u001c\u0010'\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u00105\u001a\u0004\bf\u00100R\u001c\u0010(\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u00105\u001a\u0004\bg\u00100R\u001a\u0010)\u001a\u00020$8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010b\u001a\u0004\b)\u0010.R\u001a\u0010*\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u00105\u001a\u0004\bh\u00100R\u0011\u0010j\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bi\u00100R\u0011\u0010n\u001a\u00020k8F¢\u0006\u0006\u001a\u0004\bl\u0010m¨\u0006o"}, d2 = {"LBo/AAnYcst;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", SDKConstants.PAYEE_VPA, "payeeName", "amount", "startDate", "endDate", "mandateName", "comment", "amountRule", "recurrencePattern", "recurrenceRule", "recurrenceType", "transactionRefId", "mcc", "refUrl", "purpose", HicDZW.KEY_ACC_REF_ID, "umn", "LBo/MY3jR;", "extraIntentParams", SDKConstants.PAYER_VPA, "npciTrustValue", "", "operationsAllowed", "isIpoTxn", "impInfo", "logoUrl", "maxDebitAmount", "firstDebitAmount", "isAmountLimit", "category", "transactionId", "pauseStartDate", "pauseEndDate", "", "isQRScanRequest", "isRevocable", "qrData", "mandateSource", "isFromDeepLinkOrQR", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LBo/MY3jR;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "isDeferredTransaction", "()Z", "getDisplayAmount", "()Ljava/lang/String;", "isIPOTxn", "getTransactionalAmount", "getIsScanFlow", "getIsFromDeepLinkOrQR", "Ljava/lang/String;", "getPayeeVpa", "getPayeeName", "setPayeeName", "(Ljava/lang/String;)V", "getAmount", "setAmount", "getStartDate", "getEndDate", "getMandateName", "getComment", "setComment", "getAmountRule", "getRecurrencePattern", "getRecurrenceRule", "getRecurrenceType", "getTransactionRefId", "getMcc", "getRefUrl", "getPurpose", "getAccRefId", "getUmn", "LBo/MY3jR;", "getExtraIntentParams", "()LBo/MY3jR;", "setExtraIntentParams", "(LBo/MY3jR;)V", "getPayerVpa", "getNpciTrustValue", "setNpciTrustValue", "Ljava/util/List;", "getOperationsAllowed", "()Ljava/util/List;", "getImpInfo", "getLogoUrl", "setLogoUrl", "getMaxDebitAmount", "getFirstDebitAmount", "getCategory", "getTransactionId", "setTransactionId", "getPauseStartDate", "setPauseStartDate", "getPauseEndDate", "setPauseEndDate", "Z", "setQRScanRequest", "(Z)V", "setRevocable", "getQrData", "getMandateSource", "getType", "getBankFilterType", "bankFilterType", "LHj/XbU7b;", "getMandateTransactionType", "()LHj/XbU7b;", "mandateTransactionType", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AAnYcst extends SFMiYa {

    @SerializedName(HicDZW.KEY_ACC_REF_ID)
    private final String accRefId;

    @SerializedName("amount")
    private String amount;

    @SerializedName("amountRule")
    private final String amountRule;

    @SerializedName("category")
    private final String category;

    @SerializedName("tn")
    private String comment;

    @SerializedName("endDate")
    private final String endDate;

    @SerializedName("extraIntentParams")
    private MY3jR extraIntentParams;

    @SerializedName("mam")
    private final String firstDebitAmount;

    @SerializedName("impInfo")
    private final String impInfo;

    @SerializedName("isAmountLimit")
    private final String isAmountLimit;

    @SerializedName("isFromDeepLinkOrQR")
    private final boolean isFromDeepLinkOrQR;

    @SerializedName("isIpoTxn")
    private final String isIpoTxn;

    @SerializedName("isQRScanRequest")
    private boolean isQRScanRequest;

    @SerializedName("rev")
    private String isRevocable;

    @SerializedName("logoUrl")
    private String logoUrl;

    @SerializedName("mandateName")
    private final String mandateName;

    @SerializedName("mandateSource")
    private final String mandateSource;

    @SerializedName("maxDebitAmount")
    private final String maxDebitAmount;

    @SerializedName("mcc")
    private final String mcc;

    @SerializedName("npciTrustValue")
    private String npciTrustValue;

    @SerializedName("operationsAllowed")
    private final List<String> operationsAllowed;

    @SerializedName("pauseEndDate")
    private String pauseEndDate;

    @SerializedName("pauseStartDate")
    private String pauseStartDate;

    @SerializedName("payeeName")
    private String payeeName;

    @SerializedName(SDKConstants.PAYEE_VPA)
    private final String payeeVpa;

    @SerializedName(SDKConstants.PAYER_VPA)
    private final String payerVpa;

    @SerializedName("purpose")
    private final String purpose;

    @SerializedName("qrData")
    private final String qrData;

    @SerializedName("recur")
    private final String recurrencePattern;

    @SerializedName("recurvalue")
    private final String recurrenceRule;

    @SerializedName("recurtype")
    private final String recurrenceType;

    @SerializedName("refUrl")
    private final String refUrl;

    @SerializedName("startDate")
    private final String startDate;

    @SerializedName("transactionId")
    private String transactionId;

    @SerializedName("transactionRefId")
    private final String transactionRefId;

    @SerializedName("type")
    private final String type;

    @SerializedName("umn")
    private final String umn;

    public /* synthetic */ AAnYcst(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, MY3jR mY3jR, String str18, String str19, List list, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, boolean z10, String str30, String str31, String str32, boolean z11, String str33, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? "1" : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? "ON" : str11, str12, str13, str14, str15, (32768 & i10) != 0 ? null : str16, (65536 & i10) != 0 ? null : str17, (131072 & i10) != 0 ? null : mY3jR, (262144 & i10) != 0 ? null : str18, (524288 & i10) != 0 ? null : str19, (1048576 & i10) != 0 ? null : list, str20, str21, (8388608 & i10) != 0 ? null : str22, str23, str24, str25, (134217728 & i10) != 0 ? SDKConstants.P2M : str26, str27, str28, str29, (i10 & Integer.MIN_VALUE) != 0 ? false : z10, (i11 & 1) != 0 ? "Y" : str30, (i11 & 2) != 0 ? null : str31, (i11 & 4) != 0 ? null : str32, (i11 & 8) != 0 ? false : z11, str33);
    }

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getAmountRule() {
        return this.amountRule;
    }

    public final String getBankFilterType() {
        return getMandateTransactionType().getBankFilterType();
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getComment() {
        return this.comment;
    }

    public final String getDisplayAmount() {
        if (isIPOTxn()) {
            return VVpVRy.ceTXybVl(String.valueOf(UpiUtilsKT.eszJ2B0a.zlPyDfl(this.amount)));
        }
        UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
        return (upiUtilsKT.zlPyDfl(this.firstDebitAmount) != 0.0d && upiUtilsKT.zlPyDfl(this.firstDebitAmount) < upiUtilsKT.zlPyDfl(this.amount)) ? VVpVRy.ceTXybVl(String.valueOf(upiUtilsKT.zlPyDfl(this.firstDebitAmount))) : VVpVRy.ceTXybVl(String.valueOf(upiUtilsKT.zlPyDfl(this.amount)));
    }

    public final String getEndDate() {
        return this.endDate;
    }

    public final MY3jR getExtraIntentParams() {
        return this.extraIntentParams;
    }

    public final String getFirstDebitAmount() {
        return this.firstDebitAmount;
    }

    public final String getImpInfo() {
        return this.impInfo;
    }

    public final boolean getIsFromDeepLinkOrQR() {
        return this.isFromDeepLinkOrQR;
    }

    /* JADX INFO: renamed from: getIsScanFlow, reason: from getter */
    public final boolean getIsQRScanRequest() {
        return this.isQRScanRequest;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final String getMandateName() {
        return this.mandateName;
    }

    public final String getMandateSource() {
        return this.mandateSource;
    }

    public final XbU7b getMandateTransactionType() {
        return Oo.MY3jR.eszJ2B0a.rjljd6i(this.recurrencePattern, this.mcc, this.purpose);
    }

    public final String getMaxDebitAmount() {
        return this.maxDebitAmount;
    }

    public final String getMcc() {
        return this.mcc;
    }

    public final String getNpciTrustValue() {
        return this.npciTrustValue;
    }

    public final List<String> getOperationsAllowed() {
        return this.operationsAllowed;
    }

    public final String getPauseEndDate() {
        return this.pauseEndDate;
    }

    public final String getPauseStartDate() {
        return this.pauseStartDate;
    }

    public final String getPayeeName() {
        return this.payeeName;
    }

    public final String getPayeeVpa() {
        return this.payeeVpa;
    }

    public final String getPayerVpa() {
        return this.payerVpa;
    }

    public final String getPurpose() {
        return this.purpose;
    }

    public final String getQrData() {
        return this.qrData;
    }

    public final String getRecurrencePattern() {
        return this.recurrencePattern;
    }

    public final String getRecurrenceRule() {
        return this.recurrenceRule;
    }

    public final String getRecurrenceType() {
        return this.recurrenceType;
    }

    public final String getRefUrl() {
        return this.refUrl;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public final String getTransactionId() {
        return this.transactionId;
    }

    public final String getTransactionRefId() {
        return this.transactionRefId;
    }

    public final String getTransactionalAmount() {
        String str = this.maxDebitAmount;
        if (str != null && !StringsKt.isBlank(str)) {
            UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
            String str2 = this.maxDebitAmount;
            if (upiUtilsKT.zlPyDfl(str2 != null ? StringsKt.trim((CharSequence) str2).toString() : null) > 0.0d) {
                return String.valueOf(upiUtilsKT.zlPyDfl(this.maxDebitAmount));
            }
        }
        return String.valueOf(UpiUtilsKT.eszJ2B0a.zlPyDfl(this.amount));
    }

    public final String getType() {
        return this.type;
    }

    public final String getUmn() {
        return this.umn;
    }

    /* JADX INFO: renamed from: isAmountLimit, reason: from getter */
    public final String getIsAmountLimit() {
        return this.isAmountLimit;
    }

    public final boolean isDeferredTransaction() {
        if (isIPOTxn()) {
            return false;
        }
        return StringsKt.equals(this.isAmountLimit, "Y", true);
    }

    public final boolean isFromDeepLinkOrQR() {
        return this.isFromDeepLinkOrQR;
    }

    public final boolean isIPOTxn() {
        String str = this.isIpoTxn;
        return (str == null || StringsKt.isBlank(str) || !StringsKt.equals(this.isIpoTxn, "Y", true)) ? false : true;
    }

    /* JADX INFO: renamed from: isIpoTxn, reason: from getter */
    public final String getIsIpoTxn() {
        return this.isIpoTxn;
    }

    public final boolean isQRScanRequest() {
        return this.isQRScanRequest;
    }

    /* JADX INFO: renamed from: isRevocable, reason: from getter */
    public final String getIsRevocable() {
        return this.isRevocable;
    }

    public final void setAmount(String str) {
        this.amount = str;
    }

    public final void setComment(String str) {
        this.comment = str;
    }

    public final void setExtraIntentParams(MY3jR mY3jR) {
        this.extraIntentParams = mY3jR;
    }

    public final void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public final void setNpciTrustValue(String str) {
        this.npciTrustValue = str;
    }

    public final void setPauseEndDate(String str) {
        this.pauseEndDate = str;
    }

    public final void setPauseStartDate(String str) {
        this.pauseStartDate = str;
    }

    public final void setPayeeName(String str) {
        this.payeeName = str;
    }

    public final void setQRScanRequest(boolean z10) {
        this.isQRScanRequest = z10;
    }

    public final void setRevocable(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isRevocable = str;
    }

    public final void setTransactionId(String str) {
        this.transactionId = str;
    }

    public AAnYcst(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, MY3jR mY3jR, String str18, String str19, List<String> list, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, boolean z10, String isRevocable, String str30, String str31, boolean z11, String type) {
        Intrinsics.checkNotNullParameter(isRevocable, "isRevocable");
        Intrinsics.checkNotNullParameter(type, "type");
        this.payeeVpa = str;
        this.payeeName = str2;
        this.amount = str3;
        this.startDate = str4;
        this.endDate = str5;
        this.mandateName = str6;
        this.comment = str7;
        this.amountRule = str8;
        this.recurrencePattern = str9;
        this.recurrenceRule = str10;
        this.recurrenceType = str11;
        this.transactionRefId = str12;
        this.mcc = str13;
        this.refUrl = str14;
        this.purpose = str15;
        this.accRefId = str16;
        this.umn = str17;
        this.extraIntentParams = mY3jR;
        this.payerVpa = str18;
        this.npciTrustValue = str19;
        this.operationsAllowed = list;
        this.isIpoTxn = str20;
        this.impInfo = str21;
        this.logoUrl = str22;
        this.maxDebitAmount = str23;
        this.firstDebitAmount = str24;
        this.isAmountLimit = str25;
        this.category = str26;
        this.transactionId = str27;
        this.pauseStartDate = str28;
        this.pauseEndDate = str29;
        this.isQRScanRequest = z10;
        this.isRevocable = isRevocable;
        this.qrData = str30;
        this.mandateSource = str31;
        this.isFromDeepLinkOrQR = z11;
        this.type = type;
    }
}
