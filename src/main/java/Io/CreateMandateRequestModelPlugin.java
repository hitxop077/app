package Io;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: renamed from: Io.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b0\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001B·\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001bJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001bJ\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001bJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001bJ\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001bJ\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001bJ\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u001bJ\u0010\u0010&\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u001bJ\u0010\u0010'\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u001bJ\u0010\u0010(\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001bJ\u0010\u0010)\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u001bJ\u0010\u0010*\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u001bJ\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010\u001bJ\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010\u001bJ\u0010\u0010-\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b-\u0010\u001bJ\u0010\u0010.\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010\u001bJ\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010\u001bJê\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b2\u0010\u001bJ\u0010\u00104\u001a\u000203HÖ\u0001¢\u0006\u0004\b4\u00105J\u001a\u00109\u001a\u0002082\b\u00107\u001a\u0004\u0018\u000106HÖ\u0003¢\u0006\u0004\b9\u0010:R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010;\u001a\u0004\b<\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010;\u001a\u0004\b=\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010;\u001a\u0004\b>\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010;\u001a\u0004\b?\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010;\u001a\u0004\b@\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010;\u001a\u0004\bA\u0010\u001bR\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010;\u001a\u0004\bB\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010;\u001a\u0004\bC\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010;\u001a\u0004\bD\u0010\u001bR\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010;\u001a\u0004\bE\u0010\u001bR\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010;\u001a\u0004\bF\u0010\u001bR\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010;\u001a\u0004\bG\u0010\u001bR\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010;\u001a\u0004\bH\u0010\u001bR\u001a\u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010;\u001a\u0004\bI\u0010\u001bR\u001a\u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010;\u001a\u0004\bJ\u0010\u001bR\u001a\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010;\u001a\u0004\bK\u0010\u001bR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010;\u001a\u0004\bL\u0010\u001bR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010;\u001a\u0004\bM\u0010\u001bR\u001a\u0010\u0015\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010;\u001a\u0004\bN\u0010\u001bR\u001a\u0010\u0016\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010;\u001a\u0004\bO\u0010\u001bR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010;\u001a\u0004\bP\u0010\u001b¨\u0006Q"}, d2 = {"LIo/LNd998w;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", SDKConstants.SEQUENCE_NUMBER, "deviceId", "mpin", "payerVa", "payerAccountIfsc", p524r4.HicDZW.KEY_ACC_REF_ID, "payeeVa", "payeeName", "payeeMcc", CJRQRScanResultModel.KEY_PAYEE_TYPE, "shareToPayee", "amount", "revocable", "validityStartDate", "validityEndDate", "amountRule", "note", "refId", "purpose", "initiationMode", "qrData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LIo/LNd998w;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSeqNo", "getDeviceId", "getMpin", "getPayerVa", "getPayerAccountIfsc", "getAccRefId", "getPayeeVa", "getPayeeName", "getPayeeMcc", "getPayeeType", "getShareToPayee", "getAmount", "getRevocable", "getValidityStartDate", "getValidityEndDate", "getAmountRule", "getNote", "getRefId", "getPurpose", "getInitiationMode", "getQrData", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CreateMandateRequestModelPlugin extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName(p524r4.HicDZW.KEY_ACC_REF_ID)
    private final String accRefId;

    @SerializedName("amount")
    private final String amount;

    @SerializedName("amountRule")
    private final String amountRule;

    @SerializedName("deviceId")
    private final String deviceId;

    @SerializedName("initiationMode")
    private final String initiationMode;

    @SerializedName("mpin")
    private final String mpin;

    @SerializedName("note")
    private final String note;

    @SerializedName("payeeMcc")
    private final String payeeMcc;

    @SerializedName("payeeName")
    private final String payeeName;

    @SerializedName(CJRQRScanResultModel.KEY_PAYEE_TYPE)
    private final String payeeType;

    @SerializedName("payeeVa")
    private final String payeeVa;

    @SerializedName("payerAccountIfsc")
    private final String payerAccountIfsc;

    @SerializedName("payerVa")
    private final String payerVa;

    @SerializedName("purpose")
    private final String purpose;

    @SerializedName("data")
    private final String qrData;

    @SerializedName("refId")
    private final String refId;

    @SerializedName("revocable")
    private final String revocable;

    @SerializedName(SDKConstants.SEQUENCE_NUMBER)
    private final String seqNo;

    @SerializedName("shareToPayee")
    private final String shareToPayee;

    @SerializedName("validityEndDate")
    private final String validityEndDate;

    @SerializedName("validityStartDate")
    private final String validityStartDate;

    public CreateMandateRequestModelPlugin(String seqNo, String deviceId, String mpin, String payerVa, String payerAccountIfsc, String accRefId, String payeeVa, String str, String payeeMcc, String payeeType, String shareToPayee, String amount, String revocable, String validityStartDate, String validityEndDate, String amountRule, String str2, String str3, String purpose, String initiationMode, String str4) {
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(mpin, "mpin");
        Intrinsics.checkNotNullParameter(payerVa, "payerVa");
        Intrinsics.checkNotNullParameter(payerAccountIfsc, "payerAccountIfsc");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(payeeVa, "payeeVa");
        Intrinsics.checkNotNullParameter(payeeMcc, "payeeMcc");
        Intrinsics.checkNotNullParameter(payeeType, "payeeType");
        Intrinsics.checkNotNullParameter(shareToPayee, "shareToPayee");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(revocable, "revocable");
        Intrinsics.checkNotNullParameter(validityStartDate, "validityStartDate");
        Intrinsics.checkNotNullParameter(validityEndDate, "validityEndDate");
        Intrinsics.checkNotNullParameter(amountRule, "amountRule");
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        Intrinsics.checkNotNullParameter(initiationMode, "initiationMode");
        this.seqNo = seqNo;
        this.deviceId = deviceId;
        this.mpin = mpin;
        this.payerVa = payerVa;
        this.payerAccountIfsc = payerAccountIfsc;
        this.accRefId = accRefId;
        this.payeeVa = payeeVa;
        this.payeeName = str;
        this.payeeMcc = payeeMcc;
        this.payeeType = payeeType;
        this.shareToPayee = shareToPayee;
        this.amount = amount;
        this.revocable = revocable;
        this.validityStartDate = validityStartDate;
        this.validityEndDate = validityEndDate;
        this.amountRule = amountRule;
        this.note = str2;
        this.refId = str3;
        this.purpose = purpose;
        this.initiationMode = initiationMode;
        this.qrData = str4;
    }

    public static /* synthetic */ CreateMandateRequestModelPlugin copy$default(CreateMandateRequestModelPlugin createMandateRequestModelPlugin, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, int i10, Object obj) {
        String str22;
        String str23;
        String str24 = (i10 & 1) != 0 ? createMandateRequestModelPlugin.seqNo : str;
        String str25 = (i10 & 2) != 0 ? createMandateRequestModelPlugin.deviceId : str2;
        String str26 = (i10 & 4) != 0 ? createMandateRequestModelPlugin.mpin : str3;
        String str27 = (i10 & 8) != 0 ? createMandateRequestModelPlugin.payerVa : str4;
        String str28 = (i10 & 16) != 0 ? createMandateRequestModelPlugin.payerAccountIfsc : str5;
        String str29 = (i10 & 32) != 0 ? createMandateRequestModelPlugin.accRefId : str6;
        String str30 = (i10 & 64) != 0 ? createMandateRequestModelPlugin.payeeVa : str7;
        String str31 = (i10 & 128) != 0 ? createMandateRequestModelPlugin.payeeName : str8;
        String str32 = (i10 & 256) != 0 ? createMandateRequestModelPlugin.payeeMcc : str9;
        String str33 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? createMandateRequestModelPlugin.payeeType : str10;
        String str34 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? createMandateRequestModelPlugin.shareToPayee : str11;
        String str35 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? createMandateRequestModelPlugin.amount : str12;
        String str36 = (i10 & 4096) != 0 ? createMandateRequestModelPlugin.revocable : str13;
        String str37 = (i10 & 8192) != 0 ? createMandateRequestModelPlugin.validityStartDate : str14;
        String str38 = str24;
        String str39 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? createMandateRequestModelPlugin.validityEndDate : str15;
        String str40 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? createMandateRequestModelPlugin.amountRule : str16;
        String str41 = (i10 & 65536) != 0 ? createMandateRequestModelPlugin.note : str17;
        String str42 = (i10 & 131072) != 0 ? createMandateRequestModelPlugin.refId : str18;
        String str43 = (i10 & 262144) != 0 ? createMandateRequestModelPlugin.purpose : str19;
        String str44 = (i10 & 524288) != 0 ? createMandateRequestModelPlugin.initiationMode : str20;
        if ((i10 & 1048576) != 0) {
            str23 = str44;
            str22 = createMandateRequestModelPlugin.qrData;
        } else {
            str22 = str21;
            str23 = str44;
        }
        return createMandateRequestModelPlugin.copy(str38, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, str39, str40, str41, str42, str43, str23, str22);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSeqNo() {
        return this.seqNo;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPayeeType() {
        return this.payeeType;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getShareToPayee() {
        return this.shareToPayee;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getRevocable() {
        return this.revocable;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getValidityStartDate() {
        return this.validityStartDate;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getValidityEndDate() {
        return this.validityEndDate;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getAmountRule() {
        return this.amountRule;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getRefId() {
        return this.refId;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getPurpose() {
        return this.purpose;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getInitiationMode() {
        return this.initiationMode;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getQrData() {
        return this.qrData;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMpin() {
        return this.mpin;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPayerVa() {
        return this.payerVa;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPayerAccountIfsc() {
        return this.payerAccountIfsc;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPayeeVa() {
        return this.payeeVa;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPayeeName() {
        return this.payeeName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPayeeMcc() {
        return this.payeeMcc;
    }

    public final CreateMandateRequestModelPlugin copy(String seqNo, String deviceId, String mpin, String payerVa, String payerAccountIfsc, String accRefId, String payeeVa, String payeeName, String payeeMcc, String payeeType, String shareToPayee, String amount, String revocable, String validityStartDate, String validityEndDate, String amountRule, String note, String refId, String purpose, String initiationMode, String qrData) {
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(mpin, "mpin");
        Intrinsics.checkNotNullParameter(payerVa, "payerVa");
        Intrinsics.checkNotNullParameter(payerAccountIfsc, "payerAccountIfsc");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(payeeVa, "payeeVa");
        Intrinsics.checkNotNullParameter(payeeMcc, "payeeMcc");
        Intrinsics.checkNotNullParameter(payeeType, "payeeType");
        Intrinsics.checkNotNullParameter(shareToPayee, "shareToPayee");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(revocable, "revocable");
        Intrinsics.checkNotNullParameter(validityStartDate, "validityStartDate");
        Intrinsics.checkNotNullParameter(validityEndDate, "validityEndDate");
        Intrinsics.checkNotNullParameter(amountRule, "amountRule");
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        Intrinsics.checkNotNullParameter(initiationMode, "initiationMode");
        return new CreateMandateRequestModelPlugin(seqNo, deviceId, mpin, payerVa, payerAccountIfsc, accRefId, payeeVa, payeeName, payeeMcc, payeeType, shareToPayee, amount, revocable, validityStartDate, validityEndDate, amountRule, note, refId, purpose, initiationMode, qrData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateMandateRequestModelPlugin)) {
            return false;
        }
        CreateMandateRequestModelPlugin createMandateRequestModelPlugin = (CreateMandateRequestModelPlugin) other;
        return Intrinsics.areEqual(this.seqNo, createMandateRequestModelPlugin.seqNo) && Intrinsics.areEqual(this.deviceId, createMandateRequestModelPlugin.deviceId) && Intrinsics.areEqual(this.mpin, createMandateRequestModelPlugin.mpin) && Intrinsics.areEqual(this.payerVa, createMandateRequestModelPlugin.payerVa) && Intrinsics.areEqual(this.payerAccountIfsc, createMandateRequestModelPlugin.payerAccountIfsc) && Intrinsics.areEqual(this.accRefId, createMandateRequestModelPlugin.accRefId) && Intrinsics.areEqual(this.payeeVa, createMandateRequestModelPlugin.payeeVa) && Intrinsics.areEqual(this.payeeName, createMandateRequestModelPlugin.payeeName) && Intrinsics.areEqual(this.payeeMcc, createMandateRequestModelPlugin.payeeMcc) && Intrinsics.areEqual(this.payeeType, createMandateRequestModelPlugin.payeeType) && Intrinsics.areEqual(this.shareToPayee, createMandateRequestModelPlugin.shareToPayee) && Intrinsics.areEqual(this.amount, createMandateRequestModelPlugin.amount) && Intrinsics.areEqual(this.revocable, createMandateRequestModelPlugin.revocable) && Intrinsics.areEqual(this.validityStartDate, createMandateRequestModelPlugin.validityStartDate) && Intrinsics.areEqual(this.validityEndDate, createMandateRequestModelPlugin.validityEndDate) && Intrinsics.areEqual(this.amountRule, createMandateRequestModelPlugin.amountRule) && Intrinsics.areEqual(this.note, createMandateRequestModelPlugin.note) && Intrinsics.areEqual(this.refId, createMandateRequestModelPlugin.refId) && Intrinsics.areEqual(this.purpose, createMandateRequestModelPlugin.purpose) && Intrinsics.areEqual(this.initiationMode, createMandateRequestModelPlugin.initiationMode) && Intrinsics.areEqual(this.qrData, createMandateRequestModelPlugin.qrData);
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

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getInitiationMode() {
        return this.initiationMode;
    }

    public final String getMpin() {
        return this.mpin;
    }

    public final String getNote() {
        return this.note;
    }

    public final String getPayeeMcc() {
        return this.payeeMcc;
    }

    public final String getPayeeName() {
        return this.payeeName;
    }

    public final String getPayeeType() {
        return this.payeeType;
    }

    public final String getPayeeVa() {
        return this.payeeVa;
    }

    public final String getPayerAccountIfsc() {
        return this.payerAccountIfsc;
    }

    public final String getPayerVa() {
        return this.payerVa;
    }

    public final String getPurpose() {
        return this.purpose;
    }

    public final String getQrData() {
        return this.qrData;
    }

    public final String getRefId() {
        return this.refId;
    }

    public final String getRevocable() {
        return this.revocable;
    }

    public final String getSeqNo() {
        return this.seqNo;
    }

    public final String getShareToPayee() {
        return this.shareToPayee;
    }

    public final String getValidityEndDate() {
        return this.validityEndDate;
    }

    public final String getValidityStartDate() {
        return this.validityStartDate;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.seqNo.hashCode() * 31) + this.deviceId.hashCode()) * 31) + this.mpin.hashCode()) * 31) + this.payerVa.hashCode()) * 31) + this.payerAccountIfsc.hashCode()) * 31) + this.accRefId.hashCode()) * 31) + this.payeeVa.hashCode()) * 31;
        String str = this.payeeName;
        int iHashCode2 = (((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.payeeMcc.hashCode()) * 31) + this.payeeType.hashCode()) * 31) + this.shareToPayee.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.revocable.hashCode()) * 31) + this.validityStartDate.hashCode()) * 31) + this.validityEndDate.hashCode()) * 31) + this.amountRule.hashCode()) * 31;
        String str2 = this.note;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.refId;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.purpose.hashCode()) * 31) + this.initiationMode.hashCode()) * 31;
        String str4 = this.qrData;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "CreateMandateRequestModelPlugin(seqNo=" + this.seqNo + ", deviceId=" + this.deviceId + ", mpin=" + this.mpin + ", payerVa=" + this.payerVa + ", payerAccountIfsc=" + this.payerAccountIfsc + ", accRefId=" + this.accRefId + ", payeeVa=" + this.payeeVa + ", payeeName=" + this.payeeName + ", payeeMcc=" + this.payeeMcc + ", payeeType=" + this.payeeType + ", shareToPayee=" + this.shareToPayee + ", amount=" + this.amount + ", revocable=" + this.revocable + ", validityStartDate=" + this.validityStartDate + ", validityEndDate=" + this.validityEndDate + ", amountRule=" + this.amountRule + ", note=" + this.note + ", refId=" + this.refId + ", purpose=" + this.purpose + ", initiationMode=" + this.initiationMode + ", qrData=" + this.qrData + ")";
    }
}
