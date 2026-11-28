package Io;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: renamed from: Io.N1vNRFSd, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b<\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001Bó\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010!J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010!J\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010!J\u0010\u0010&\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b&\u0010!J\u0010\u0010'\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b'\u0010!J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010!J\u0010\u0010)\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b)\u0010!J\u0010\u0010*\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b*\u0010!J\u0010\u0010+\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b+\u0010!J\u0010\u0010,\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b,\u0010!J\u0010\u0010-\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b-\u0010!J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010!J\u0010\u0010/\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b/\u0010!J\u0010\u00100\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b0\u0010!J\u0010\u00101\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b1\u0010!J\u0010\u00102\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b2\u0010!J\u0010\u00103\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b3\u0010!J\u0010\u00104\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b4\u0010!J\u0010\u00105\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b5\u0010!J\u0012\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b6\u0010!J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u0010!J\u0012\u00108\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b8\u0010!J\u0012\u00109\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b9\u0010!J\u0012\u0010:\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b:\u0010!J\u0012\u0010;\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b;\u0010!J®\u0002\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b<\u0010=J\u0010\u0010>\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b>\u0010!J\u0010\u0010@\u001a\u00020?HÖ\u0001¢\u0006\u0004\b@\u0010AJ\u001a\u0010E\u001a\u00020D2\b\u0010C\u001a\u0004\u0018\u00010BHÖ\u0003¢\u0006\u0004\bE\u0010FR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010G\u001a\u0004\bH\u0010!R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010G\u001a\u0004\bI\u0010!R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010G\u001a\u0004\bJ\u0010!R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010G\u001a\u0004\bK\u0010!R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010G\u001a\u0004\bL\u0010!R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010G\u001a\u0004\bM\u0010!R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010G\u001a\u0004\bN\u0010!R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010G\u001a\u0004\bO\u0010!R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010G\u001a\u0004\bP\u0010!R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010G\u001a\u0004\bQ\u0010!R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010G\u001a\u0004\bR\u0010!R\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010G\u001a\u0004\bS\u0010!R\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010G\u001a\u0004\bT\u0010!R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010G\u001a\u0004\bU\u0010!R\u001a\u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010G\u001a\u0004\bV\u0010!R\u001a\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010G\u001a\u0004\bW\u0010!R\u001a\u0010\u0013\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010G\u001a\u0004\bX\u0010!R\u001a\u0010\u0014\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010G\u001a\u0004\bY\u0010!R\u001a\u0010\u0015\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010G\u001a\u0004\bZ\u0010!R\u001a\u0010\u0016\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010G\u001a\u0004\b[\u0010!R\u001a\u0010\u0017\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010G\u001a\u0004\b\\\u0010!R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010G\u001a\u0004\b]\u0010!R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010G\u001a\u0004\b^\u0010!R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010G\u001a\u0004\b_\u0010!R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010G\u001a\u0004\b`\u0010!R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010G\u001a\u0004\ba\u0010!R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010G\u001a\u0004\bb\u0010!¨\u0006c"}, d2 = {"LIo/N1vNRFSd;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", SDKConstants.SEQUENCE_NUMBER, "deviceId", "mpin", "payerVa", "payerAccountIfsc", "payerAccountNo", "payeeVa", "payeeName", "payeeMcc", "amount", "validityStartDate", "validityEndDate", "amountRule", "note", "frequencyType", "frequencyRule", "frequencyPattern", p524r4.HicDZW.KEY_ACC_REF_ID, "purpose", "initiationMode", p497q7.SFMiYa.SUBSCRIPTION_ID, "qrExpire", "qrTs", p497q7.SFMiYa.INTENT_QUERY, "minimumAmount", "revocable", "qrData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LIo/N1vNRFSd;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSeqNo", "getDeviceId", "getMpin", "getPayerVa", "getPayerAccountIfsc", "getPayerAccountNo", "getPayeeVa", "getPayeeName", "getPayeeMcc", "getAmount", "getValidityStartDate", "getValidityEndDate", "getAmountRule", "getNote", "getFrequencyType", "getFrequencyRule", "getFrequencyPattern", "getAccRefId", "getPurpose", "getInitiationMode", "getSubscriptionId", "getQrExpire", "getQrTs", "getQuery", "getMinimumAmount", "getRevocable", "getQrData", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CreateRecurringMandateRequestModelPlugin extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName(p524r4.HicDZW.KEY_ACC_REF_ID)
    private final String accRefId;

    @SerializedName("amount")
    private final String amount;

    @SerializedName("amountRule")
    private final String amountRule;

    @SerializedName("deviceId")
    private final String deviceId;

    @SerializedName("frequencyPattern")
    private final String frequencyPattern;

    @SerializedName("frequencyRule")
    private final String frequencyRule;

    @SerializedName("frequencyType")
    private final String frequencyType;

    @SerializedName("initiationMode")
    private final String initiationMode;

    @SerializedName("minimumAmount")
    private final String minimumAmount;

    @SerializedName("mpin")
    private final String mpin;

    @SerializedName("note")
    private final String note;

    @SerializedName("payeeMcc")
    private final String payeeMcc;

    @SerializedName("payeeName")
    private final String payeeName;

    @SerializedName("payeeVa")
    private final String payeeVa;

    @SerializedName("payerAccountIfsc")
    private final String payerAccountIfsc;

    @SerializedName("payerAccountNo")
    private final String payerAccountNo;

    @SerializedName("payerVa")
    private final String payerVa;

    @SerializedName("purpose")
    private final String purpose;

    @SerializedName("data")
    private final String qrData;

    @SerializedName("qrExpire")
    private final String qrExpire;

    @SerializedName("qrTs")
    private final String qrTs;

    @SerializedName(p497q7.SFMiYa.INTENT_QUERY)
    private final String query;

    @SerializedName("revocable")
    private final String revocable;

    @SerializedName(SDKConstants.SEQUENCE_NUMBER)
    private final String seqNo;

    @SerializedName("refId")
    private final String subscriptionId;

    @SerializedName("validityEndDate")
    private final String validityEndDate;

    @SerializedName("validityStartDate")
    private final String validityStartDate;

    public /* synthetic */ CreateRecurringMandateRequestModelPlugin(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, (i10 & 33554432) != 0 ? "Y" : str26, (i10 & 67108864) != 0 ? null : str27);
    }

    public static /* synthetic */ CreateRecurringMandateRequestModelPlugin copy$default(CreateRecurringMandateRequestModelPlugin createRecurringMandateRequestModelPlugin, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, int i10, Object obj) {
        String str28;
        String str29;
        String str30 = (i10 & 1) != 0 ? createRecurringMandateRequestModelPlugin.seqNo : str;
        String str31 = (i10 & 2) != 0 ? createRecurringMandateRequestModelPlugin.deviceId : str2;
        String str32 = (i10 & 4) != 0 ? createRecurringMandateRequestModelPlugin.mpin : str3;
        String str33 = (i10 & 8) != 0 ? createRecurringMandateRequestModelPlugin.payerVa : str4;
        String str34 = (i10 & 16) != 0 ? createRecurringMandateRequestModelPlugin.payerAccountIfsc : str5;
        String str35 = (i10 & 32) != 0 ? createRecurringMandateRequestModelPlugin.payerAccountNo : str6;
        String str36 = (i10 & 64) != 0 ? createRecurringMandateRequestModelPlugin.payeeVa : str7;
        String str37 = (i10 & 128) != 0 ? createRecurringMandateRequestModelPlugin.payeeName : str8;
        String str38 = (i10 & 256) != 0 ? createRecurringMandateRequestModelPlugin.payeeMcc : str9;
        String str39 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? createRecurringMandateRequestModelPlugin.amount : str10;
        String str40 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? createRecurringMandateRequestModelPlugin.validityStartDate : str11;
        String str41 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? createRecurringMandateRequestModelPlugin.validityEndDate : str12;
        String str42 = (i10 & 4096) != 0 ? createRecurringMandateRequestModelPlugin.amountRule : str13;
        String str43 = (i10 & 8192) != 0 ? createRecurringMandateRequestModelPlugin.note : str14;
        String str44 = str30;
        String str45 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? createRecurringMandateRequestModelPlugin.frequencyType : str15;
        String str46 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? createRecurringMandateRequestModelPlugin.frequencyRule : str16;
        String str47 = (i10 & 65536) != 0 ? createRecurringMandateRequestModelPlugin.frequencyPattern : str17;
        String str48 = (i10 & 131072) != 0 ? createRecurringMandateRequestModelPlugin.accRefId : str18;
        String str49 = (i10 & 262144) != 0 ? createRecurringMandateRequestModelPlugin.purpose : str19;
        String str50 = (i10 & 524288) != 0 ? createRecurringMandateRequestModelPlugin.initiationMode : str20;
        String str51 = (i10 & 1048576) != 0 ? createRecurringMandateRequestModelPlugin.subscriptionId : str21;
        String str52 = (i10 & 2097152) != 0 ? createRecurringMandateRequestModelPlugin.qrExpire : str22;
        String str53 = (i10 & 4194304) != 0 ? createRecurringMandateRequestModelPlugin.qrTs : str23;
        String str54 = (i10 & 8388608) != 0 ? createRecurringMandateRequestModelPlugin.query : str24;
        String str55 = (i10 & 16777216) != 0 ? createRecurringMandateRequestModelPlugin.minimumAmount : str25;
        String str56 = (i10 & 33554432) != 0 ? createRecurringMandateRequestModelPlugin.revocable : str26;
        if ((i10 & 67108864) != 0) {
            str29 = str56;
            str28 = createRecurringMandateRequestModelPlugin.qrData;
        } else {
            str28 = str27;
            str29 = str56;
        }
        return createRecurringMandateRequestModelPlugin.copy(str44, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str41, str42, str43, str45, str46, str47, str48, str49, str50, str51, str52, str53, str54, str55, str29, str28);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSeqNo() {
        return this.seqNo;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getValidityStartDate() {
        return this.validityStartDate;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getValidityEndDate() {
        return this.validityEndDate;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getAmountRule() {
        return this.amountRule;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getFrequencyType() {
        return this.frequencyType;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getFrequencyRule() {
        return this.frequencyRule;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getFrequencyPattern() {
        return this.frequencyPattern;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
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
    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getQrExpire() {
        return this.qrExpire;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getQrTs() {
        return this.qrTs;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getQuery() {
        return this.query;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getMinimumAmount() {
        return this.minimumAmount;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getRevocable() {
        return this.revocable;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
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
    public final String getPayerAccountNo() {
        return this.payerAccountNo;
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

    public final CreateRecurringMandateRequestModelPlugin copy(String seqNo, String deviceId, String mpin, String payerVa, String payerAccountIfsc, String payerAccountNo, String payeeVa, String payeeName, String payeeMcc, String amount, String validityStartDate, String validityEndDate, String amountRule, String note, String frequencyType, String frequencyRule, String frequencyPattern, String accRefId, String purpose, String initiationMode, String subscriptionId, String qrExpire, String qrTs, String query, String minimumAmount, String revocable, String qrData) {
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(mpin, "mpin");
        Intrinsics.checkNotNullParameter(payerVa, "payerVa");
        Intrinsics.checkNotNullParameter(payerAccountIfsc, "payerAccountIfsc");
        Intrinsics.checkNotNullParameter(payerAccountNo, "payerAccountNo");
        Intrinsics.checkNotNullParameter(payeeVa, "payeeVa");
        Intrinsics.checkNotNullParameter(payeeMcc, "payeeMcc");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(validityStartDate, "validityStartDate");
        Intrinsics.checkNotNullParameter(validityEndDate, "validityEndDate");
        Intrinsics.checkNotNullParameter(amountRule, "amountRule");
        Intrinsics.checkNotNullParameter(frequencyType, "frequencyType");
        Intrinsics.checkNotNullParameter(frequencyRule, "frequencyRule");
        Intrinsics.checkNotNullParameter(frequencyPattern, "frequencyPattern");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        Intrinsics.checkNotNullParameter(initiationMode, "initiationMode");
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        return new CreateRecurringMandateRequestModelPlugin(seqNo, deviceId, mpin, payerVa, payerAccountIfsc, payerAccountNo, payeeVa, payeeName, payeeMcc, amount, validityStartDate, validityEndDate, amountRule, note, frequencyType, frequencyRule, frequencyPattern, accRefId, purpose, initiationMode, subscriptionId, qrExpire, qrTs, query, minimumAmount, revocable, qrData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateRecurringMandateRequestModelPlugin)) {
            return false;
        }
        CreateRecurringMandateRequestModelPlugin createRecurringMandateRequestModelPlugin = (CreateRecurringMandateRequestModelPlugin) other;
        return Intrinsics.areEqual(this.seqNo, createRecurringMandateRequestModelPlugin.seqNo) && Intrinsics.areEqual(this.deviceId, createRecurringMandateRequestModelPlugin.deviceId) && Intrinsics.areEqual(this.mpin, createRecurringMandateRequestModelPlugin.mpin) && Intrinsics.areEqual(this.payerVa, createRecurringMandateRequestModelPlugin.payerVa) && Intrinsics.areEqual(this.payerAccountIfsc, createRecurringMandateRequestModelPlugin.payerAccountIfsc) && Intrinsics.areEqual(this.payerAccountNo, createRecurringMandateRequestModelPlugin.payerAccountNo) && Intrinsics.areEqual(this.payeeVa, createRecurringMandateRequestModelPlugin.payeeVa) && Intrinsics.areEqual(this.payeeName, createRecurringMandateRequestModelPlugin.payeeName) && Intrinsics.areEqual(this.payeeMcc, createRecurringMandateRequestModelPlugin.payeeMcc) && Intrinsics.areEqual(this.amount, createRecurringMandateRequestModelPlugin.amount) && Intrinsics.areEqual(this.validityStartDate, createRecurringMandateRequestModelPlugin.validityStartDate) && Intrinsics.areEqual(this.validityEndDate, createRecurringMandateRequestModelPlugin.validityEndDate) && Intrinsics.areEqual(this.amountRule, createRecurringMandateRequestModelPlugin.amountRule) && Intrinsics.areEqual(this.note, createRecurringMandateRequestModelPlugin.note) && Intrinsics.areEqual(this.frequencyType, createRecurringMandateRequestModelPlugin.frequencyType) && Intrinsics.areEqual(this.frequencyRule, createRecurringMandateRequestModelPlugin.frequencyRule) && Intrinsics.areEqual(this.frequencyPattern, createRecurringMandateRequestModelPlugin.frequencyPattern) && Intrinsics.areEqual(this.accRefId, createRecurringMandateRequestModelPlugin.accRefId) && Intrinsics.areEqual(this.purpose, createRecurringMandateRequestModelPlugin.purpose) && Intrinsics.areEqual(this.initiationMode, createRecurringMandateRequestModelPlugin.initiationMode) && Intrinsics.areEqual(this.subscriptionId, createRecurringMandateRequestModelPlugin.subscriptionId) && Intrinsics.areEqual(this.qrExpire, createRecurringMandateRequestModelPlugin.qrExpire) && Intrinsics.areEqual(this.qrTs, createRecurringMandateRequestModelPlugin.qrTs) && Intrinsics.areEqual(this.query, createRecurringMandateRequestModelPlugin.query) && Intrinsics.areEqual(this.minimumAmount, createRecurringMandateRequestModelPlugin.minimumAmount) && Intrinsics.areEqual(this.revocable, createRecurringMandateRequestModelPlugin.revocable) && Intrinsics.areEqual(this.qrData, createRecurringMandateRequestModelPlugin.qrData);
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

    public final String getFrequencyPattern() {
        return this.frequencyPattern;
    }

    public final String getFrequencyRule() {
        return this.frequencyRule;
    }

    public final String getFrequencyType() {
        return this.frequencyType;
    }

    public final String getInitiationMode() {
        return this.initiationMode;
    }

    public final String getMinimumAmount() {
        return this.minimumAmount;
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

    public final String getPayeeVa() {
        return this.payeeVa;
    }

    public final String getPayerAccountIfsc() {
        return this.payerAccountIfsc;
    }

    public final String getPayerAccountNo() {
        return this.payerAccountNo;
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

    public final String getQrExpire() {
        return this.qrExpire;
    }

    public final String getQrTs() {
        return this.qrTs;
    }

    public final String getQuery() {
        return this.query;
    }

    public final String getRevocable() {
        return this.revocable;
    }

    public final String getSeqNo() {
        return this.seqNo;
    }

    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    public final String getValidityEndDate() {
        return this.validityEndDate;
    }

    public final String getValidityStartDate() {
        return this.validityStartDate;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.seqNo.hashCode() * 31) + this.deviceId.hashCode()) * 31) + this.mpin.hashCode()) * 31) + this.payerVa.hashCode()) * 31) + this.payerAccountIfsc.hashCode()) * 31) + this.payerAccountNo.hashCode()) * 31) + this.payeeVa.hashCode()) * 31;
        String str = this.payeeName;
        int iHashCode2 = (((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.payeeMcc.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.validityStartDate.hashCode()) * 31) + this.validityEndDate.hashCode()) * 31) + this.amountRule.hashCode()) * 31;
        String str2 = this.note;
        int iHashCode3 = (((((((((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.frequencyType.hashCode()) * 31) + this.frequencyRule.hashCode()) * 31) + this.frequencyPattern.hashCode()) * 31) + this.accRefId.hashCode()) * 31) + this.purpose.hashCode()) * 31) + this.initiationMode.hashCode()) * 31) + this.subscriptionId.hashCode()) * 31;
        String str3 = this.qrExpire;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.qrTs;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.query;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.minimumAmount;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.revocable;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.qrData;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "CreateRecurringMandateRequestModelPlugin(seqNo=" + this.seqNo + ", deviceId=" + this.deviceId + ", mpin=" + this.mpin + ", payerVa=" + this.payerVa + ", payerAccountIfsc=" + this.payerAccountIfsc + ", payerAccountNo=" + this.payerAccountNo + ", payeeVa=" + this.payeeVa + ", payeeName=" + this.payeeName + ", payeeMcc=" + this.payeeMcc + ", amount=" + this.amount + ", validityStartDate=" + this.validityStartDate + ", validityEndDate=" + this.validityEndDate + ", amountRule=" + this.amountRule + ", note=" + this.note + ", frequencyType=" + this.frequencyType + ", frequencyRule=" + this.frequencyRule + ", frequencyPattern=" + this.frequencyPattern + ", accRefId=" + this.accRefId + ", purpose=" + this.purpose + ", initiationMode=" + this.initiationMode + ", subscriptionId=" + this.subscriptionId + ", qrExpire=" + this.qrExpire + ", qrTs=" + this.qrTs + ", query=" + this.query + ", minimumAmount=" + this.minimumAmount + ", revocable=" + this.revocable + ", qrData=" + this.qrData + ")";
    }

    public CreateRecurringMandateRequestModelPlugin(String seqNo, String deviceId, String mpin, String payerVa, String payerAccountIfsc, String payerAccountNo, String payeeVa, String str, String payeeMcc, String amount, String validityStartDate, String validityEndDate, String amountRule, String str2, String frequencyType, String frequencyRule, String frequencyPattern, String accRefId, String purpose, String initiationMode, String subscriptionId, String str3, String str4, String str5, String str6, String str7, String str8) {
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(mpin, "mpin");
        Intrinsics.checkNotNullParameter(payerVa, "payerVa");
        Intrinsics.checkNotNullParameter(payerAccountIfsc, "payerAccountIfsc");
        Intrinsics.checkNotNullParameter(payerAccountNo, "payerAccountNo");
        Intrinsics.checkNotNullParameter(payeeVa, "payeeVa");
        Intrinsics.checkNotNullParameter(payeeMcc, "payeeMcc");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(validityStartDate, "validityStartDate");
        Intrinsics.checkNotNullParameter(validityEndDate, "validityEndDate");
        Intrinsics.checkNotNullParameter(amountRule, "amountRule");
        Intrinsics.checkNotNullParameter(frequencyType, "frequencyType");
        Intrinsics.checkNotNullParameter(frequencyRule, "frequencyRule");
        Intrinsics.checkNotNullParameter(frequencyPattern, "frequencyPattern");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        Intrinsics.checkNotNullParameter(initiationMode, "initiationMode");
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        this.seqNo = seqNo;
        this.deviceId = deviceId;
        this.mpin = mpin;
        this.payerVa = payerVa;
        this.payerAccountIfsc = payerAccountIfsc;
        this.payerAccountNo = payerAccountNo;
        this.payeeVa = payeeVa;
        this.payeeName = str;
        this.payeeMcc = payeeMcc;
        this.amount = amount;
        this.validityStartDate = validityStartDate;
        this.validityEndDate = validityEndDate;
        this.amountRule = amountRule;
        this.note = str2;
        this.frequencyType = frequencyType;
        this.frequencyRule = frequencyRule;
        this.frequencyPattern = frequencyPattern;
        this.accRefId = accRefId;
        this.purpose = purpose;
        this.initiationMode = initiationMode;
        this.subscriptionId = subscriptionId;
        this.qrExpire = str3;
        this.qrTs = str4;
        this.query = str5;
        this.minimumAmount = str6;
        this.revocable = str7;
        this.qrData = str8;
    }
}
