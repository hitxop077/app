package p554s4;

import com.google.gson.annotations.SerializedName;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: s4.JQAVH, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b3\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0004\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b'\u0010&J\u0012\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010$J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010$J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010$J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010$J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010$J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010$J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010$J\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010$J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010$J\u0012\u00103\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b3\u0010)J\u0012\u00104\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b4\u00105J\u0012\u00106\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b6\u00105J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u0010$J\u0012\u00108\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b8\u0010&J\u0012\u00109\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b9\u0010&J\u0012\u0010:\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b:\u0010&J\u0012\u0010;\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b;\u0010&J\u0012\u0010<\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b<\u00105J\u0010\u0010=\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b=\u0010>J\u0012\u0010?\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b?\u0010$J\u0012\u0010@\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b@\u0010$J\u0012\u0010A\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\bA\u00105J\u0012\u0010B\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\bB\u00105JÐ\u0002\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u001c\u001a\u00020\u00042\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0004\bC\u0010DJ\u0010\u0010E\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bE\u0010$J\u0010\u0010F\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bF\u0010>J\u001a\u0010J\u001a\u00020I2\b\u0010H\u001a\u0004\u0018\u00010GHÖ\u0003¢\u0006\u0004\bJ\u0010KR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010L\u001a\u0004\bM\u0010$R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010N\u001a\u0004\bO\u0010&R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010N\u001a\u0004\bP\u0010&R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010Q\u001a\u0004\bR\u0010)R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010L\u001a\u0004\bS\u0010$R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010L\u001a\u0004\bT\u0010$R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010L\u001a\u0004\bU\u0010$R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010L\u001a\u0004\bV\u0010$R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010L\u001a\u0004\bW\u0010$R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010L\u001a\u0004\bX\u0010$R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010L\u001a\u0004\bY\u0010$R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010L\u001a\u0004\bZ\u0010$R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010L\u001a\u0004\b[\u0010$R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010Q\u001a\u0004\b\\\u0010)R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010]\u001a\u0004\b^\u00105R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010]\u001a\u0004\b_\u00105R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010L\u001a\u0004\b`\u0010$R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010N\u001a\u0004\ba\u0010&R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010N\u001a\u0004\bb\u0010&R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010N\u001a\u0004\bc\u0010&R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010N\u001a\u0004\bd\u0010&R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010]\u001a\u0004\be\u00105R\u001a\u0010\u001c\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010f\u001a\u0004\bg\u0010>R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010L\u001a\u0004\bh\u0010$R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010L\u001a\u0004\bi\u0010$R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010]\u001a\u0004\bj\u00105R\u001c\u0010 \u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010]\u001a\u0004\bk\u00105¨\u0006l"}, d2 = {"Ls4/JQAVH;", "Ls4/NUIvmoc;", "", "recPayId", "", "recurrenceDay", "recurrenceType", "", "amount", "payeeName", "payeeUserId", "payeeMobileNo", SDKConstants.PAYEE_VPA, "payeeAccountRefId", "payeeMid", "txnType", "ctas", "tags", "lastTxnAmount", "", "lastTxnTimeMillis", "markPaidAtMillis", "payeeLogoUrl", "status", "reminderType", ContactsConstant.SCORE, "sourceType", "expiryTime", "type", "contactUri", "contactUrl", "createdOn", "updatedOn", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "()Ljava/lang/Double;", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "()Ljava/lang/Long;", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "()I", "component24", "component25", "component26", "component27", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)Ls4/JQAVH;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getRecPayId", "Ljava/lang/Integer;", "getRecurrenceDay", "getRecurrenceType", "Ljava/lang/Double;", "getAmount", "getPayeeName", "getPayeeUserId", "getPayeeMobileNo", "getPayeeVpa", "getPayeeAccountRefId", "getPayeeMid", "getTxnType", "getCtas", "getTags", "getLastTxnAmount", "Ljava/lang/Long;", "getLastTxnTimeMillis", "getMarkPaidAtMillis", "getPayeeLogoUrl", "getStatus", "getReminderType", "getScore", "getSourceType", "getExpiryTime", "I", "getType", "getContactUri", "getContactUrl", "getCreatedOn", "getUpdatedOn", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReminderDetails implements NUIvmoc {
    public static final int $stable = 0;

    @SerializedName("amount")
    private final Double amount;

    @SerializedName("contactUri")
    private final String contactUri;

    @SerializedName("contactUrl")
    private final String contactUrl;

    @SerializedName("createdOn")
    private final Long createdOn;

    @SerializedName("ctas")
    private final String ctas;

    @SerializedName("expiryTime")
    private final Long expiryTime;

    @SerializedName("lastTxnAmount")
    private final Double lastTxnAmount;

    @SerializedName("lastTxnTime")
    private final Long lastTxnTimeMillis;

    @SerializedName("markPaidAt")
    private final Long markPaidAtMillis;

    @SerializedName("payeeAccountRefId")
    private final String payeeAccountRefId;

    @SerializedName("payeeLogoUrl")
    private final String payeeLogoUrl;

    @SerializedName("payeeMid")
    private final String payeeMid;

    @SerializedName("payeeMobileNo")
    private final String payeeMobileNo;

    @SerializedName("payeeName")
    private final String payeeName;

    @SerializedName("payeeUserId")
    private final String payeeUserId;

    @SerializedName(SDKConstants.PAYEE_VPA)
    private final String payeeVpa;

    @SerializedName("recPayId")
    private final String recPayId;

    @SerializedName("recurranceDay")
    private final Integer recurrenceDay;

    @SerializedName("recurranceType")
    private final Integer recurrenceType;

    @SerializedName("reminderType")
    private final Integer reminderType;

    @SerializedName(ContactsConstant.SCORE)
    private final Integer score;

    @SerializedName("sourceType")
    private final Integer sourceType;

    @SerializedName("status")
    private final Integer status;

    @SerializedName("tags")
    private final String tags;

    @SerializedName("txnType")
    private final String txnType;

    @SerializedName("type")
    private final int type;

    @SerializedName("updatedOn")
    private final Long updatedOn;

    public ReminderDetails(String recPayId, Integer num, Integer num2, Double d10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Double d11, Long l10, Long l11, String str10, Integer num3, Integer num4, Integer num5, Integer num6, Long l12, int i10, String str11, String str12, Long l13, Long l14) {
        Intrinsics.checkNotNullParameter(recPayId, "recPayId");
        this.recPayId = recPayId;
        this.recurrenceDay = num;
        this.recurrenceType = num2;
        this.amount = d10;
        this.payeeName = str;
        this.payeeUserId = str2;
        this.payeeMobileNo = str3;
        this.payeeVpa = str4;
        this.payeeAccountRefId = str5;
        this.payeeMid = str6;
        this.txnType = str7;
        this.ctas = str8;
        this.tags = str9;
        this.lastTxnAmount = d11;
        this.lastTxnTimeMillis = l10;
        this.markPaidAtMillis = l11;
        this.payeeLogoUrl = str10;
        this.status = num3;
        this.reminderType = num4;
        this.score = num5;
        this.sourceType = num6;
        this.expiryTime = l12;
        this.type = i10;
        this.contactUri = str11;
        this.contactUrl = str12;
        this.createdOn = l13;
        this.updatedOn = l14;
    }

    public static /* synthetic */ ReminderDetails copy$default(ReminderDetails reminderDetails, String str, Integer num, Integer num2, Double d10, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Double d11, Long l10, Long l11, String str11, Integer num3, Integer num4, Integer num5, Integer num6, Long l12, int i10, String str12, String str13, Long l13, Long l14, int i11, Object obj) {
        Long l15;
        Long l16;
        String str14 = (i11 & 1) != 0 ? reminderDetails.recPayId : str;
        Integer num7 = (i11 & 2) != 0 ? reminderDetails.recurrenceDay : num;
        Integer num8 = (i11 & 4) != 0 ? reminderDetails.recurrenceType : num2;
        Double d12 = (i11 & 8) != 0 ? reminderDetails.amount : d10;
        String str15 = (i11 & 16) != 0 ? reminderDetails.payeeName : str2;
        String str16 = (i11 & 32) != 0 ? reminderDetails.payeeUserId : str3;
        String str17 = (i11 & 64) != 0 ? reminderDetails.payeeMobileNo : str4;
        String str18 = (i11 & 128) != 0 ? reminderDetails.payeeVpa : str5;
        String str19 = (i11 & 256) != 0 ? reminderDetails.payeeAccountRefId : str6;
        String str20 = (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? reminderDetails.payeeMid : str7;
        String str21 = (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? reminderDetails.txnType : str8;
        String str22 = (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? reminderDetails.ctas : str9;
        String str23 = (i11 & 4096) != 0 ? reminderDetails.tags : str10;
        Double d13 = (i11 & 8192) != 0 ? reminderDetails.lastTxnAmount : d11;
        String str24 = str14;
        Long l17 = (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? reminderDetails.lastTxnTimeMillis : l10;
        Long l18 = (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? reminderDetails.markPaidAtMillis : l11;
        String str25 = (i11 & 65536) != 0 ? reminderDetails.payeeLogoUrl : str11;
        Integer num9 = (i11 & 131072) != 0 ? reminderDetails.status : num3;
        Integer num10 = (i11 & 262144) != 0 ? reminderDetails.reminderType : num4;
        Integer num11 = (i11 & 524288) != 0 ? reminderDetails.score : num5;
        Integer num12 = (i11 & 1048576) != 0 ? reminderDetails.sourceType : num6;
        Long l19 = (i11 & 2097152) != 0 ? reminderDetails.expiryTime : l12;
        int i12 = (i11 & 4194304) != 0 ? reminderDetails.type : i10;
        String str26 = (i11 & 8388608) != 0 ? reminderDetails.contactUri : str12;
        String str27 = (i11 & 16777216) != 0 ? reminderDetails.contactUrl : str13;
        Long l20 = (i11 & 33554432) != 0 ? reminderDetails.createdOn : l13;
        if ((i11 & 67108864) != 0) {
            l16 = l20;
            l15 = reminderDetails.updatedOn;
        } else {
            l15 = l14;
            l16 = l20;
        }
        return reminderDetails.copy(str24, num7, num8, d12, str15, str16, str17, str18, str19, str20, str21, str22, str23, d13, l17, l18, str25, num9, num10, num11, num12, l19, i12, str26, str27, l16, l15);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRecPayId() {
        return this.recPayId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPayeeMid() {
        return this.payeeMid;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTxnType() {
        return this.txnType;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCtas() {
        return this.ctas;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getTags() {
        return this.tags;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Double getLastTxnAmount() {
        return this.lastTxnAmount;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Long getLastTxnTimeMillis() {
        return this.lastTxnTimeMillis;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Long getMarkPaidAtMillis() {
        return this.markPaidAtMillis;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getPayeeLogoUrl() {
        return this.payeeLogoUrl;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Integer getReminderType() {
        return this.reminderType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getRecurrenceDay() {
        return this.recurrenceDay;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Integer getScore() {
        return this.score;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Integer getSourceType() {
        return this.sourceType;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Long getExpiryTime() {
        return this.expiryTime;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getContactUri() {
        return this.contactUri;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getContactUrl() {
        return this.contactUrl;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Long getCreatedOn() {
        return this.createdOn;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Long getUpdatedOn() {
        return this.updatedOn;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getRecurrenceType() {
        return this.recurrenceType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPayeeName() {
        return this.payeeName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPayeeUserId() {
        return this.payeeUserId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPayeeMobileNo() {
        return this.payeeMobileNo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPayeeVpa() {
        return this.payeeVpa;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPayeeAccountRefId() {
        return this.payeeAccountRefId;
    }

    public final ReminderDetails copy(String recPayId, Integer recurrenceDay, Integer recurrenceType, Double amount, String payeeName, String payeeUserId, String payeeMobileNo, String payeeVpa, String payeeAccountRefId, String payeeMid, String txnType, String ctas, String tags, Double lastTxnAmount, Long lastTxnTimeMillis, Long markPaidAtMillis, String payeeLogoUrl, Integer status, Integer reminderType, Integer score, Integer sourceType, Long expiryTime, int type, String contactUri, String contactUrl, Long createdOn, Long updatedOn) {
        Intrinsics.checkNotNullParameter(recPayId, "recPayId");
        return new ReminderDetails(recPayId, recurrenceDay, recurrenceType, amount, payeeName, payeeUserId, payeeMobileNo, payeeVpa, payeeAccountRefId, payeeMid, txnType, ctas, tags, lastTxnAmount, lastTxnTimeMillis, markPaidAtMillis, payeeLogoUrl, status, reminderType, score, sourceType, expiryTime, type, contactUri, contactUrl, createdOn, updatedOn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReminderDetails)) {
            return false;
        }
        ReminderDetails reminderDetails = (ReminderDetails) other;
        return Intrinsics.areEqual(this.recPayId, reminderDetails.recPayId) && Intrinsics.areEqual(this.recurrenceDay, reminderDetails.recurrenceDay) && Intrinsics.areEqual(this.recurrenceType, reminderDetails.recurrenceType) && Intrinsics.areEqual((Object) this.amount, (Object) reminderDetails.amount) && Intrinsics.areEqual(this.payeeName, reminderDetails.payeeName) && Intrinsics.areEqual(this.payeeUserId, reminderDetails.payeeUserId) && Intrinsics.areEqual(this.payeeMobileNo, reminderDetails.payeeMobileNo) && Intrinsics.areEqual(this.payeeVpa, reminderDetails.payeeVpa) && Intrinsics.areEqual(this.payeeAccountRefId, reminderDetails.payeeAccountRefId) && Intrinsics.areEqual(this.payeeMid, reminderDetails.payeeMid) && Intrinsics.areEqual(this.txnType, reminderDetails.txnType) && Intrinsics.areEqual(this.ctas, reminderDetails.ctas) && Intrinsics.areEqual(this.tags, reminderDetails.tags) && Intrinsics.areEqual((Object) this.lastTxnAmount, (Object) reminderDetails.lastTxnAmount) && Intrinsics.areEqual(this.lastTxnTimeMillis, reminderDetails.lastTxnTimeMillis) && Intrinsics.areEqual(this.markPaidAtMillis, reminderDetails.markPaidAtMillis) && Intrinsics.areEqual(this.payeeLogoUrl, reminderDetails.payeeLogoUrl) && Intrinsics.areEqual(this.status, reminderDetails.status) && Intrinsics.areEqual(this.reminderType, reminderDetails.reminderType) && Intrinsics.areEqual(this.score, reminderDetails.score) && Intrinsics.areEqual(this.sourceType, reminderDetails.sourceType) && Intrinsics.areEqual(this.expiryTime, reminderDetails.expiryTime) && this.type == reminderDetails.type && Intrinsics.areEqual(this.contactUri, reminderDetails.contactUri) && Intrinsics.areEqual(this.contactUrl, reminderDetails.contactUrl) && Intrinsics.areEqual(this.createdOn, reminderDetails.createdOn) && Intrinsics.areEqual(this.updatedOn, reminderDetails.updatedOn);
    }

    public final Double getAmount() {
        return this.amount;
    }

    public final String getContactUri() {
        return this.contactUri;
    }

    public final String getContactUrl() {
        return this.contactUrl;
    }

    public final Long getCreatedOn() {
        return this.createdOn;
    }

    public final String getCtas() {
        return this.ctas;
    }

    public final Long getExpiryTime() {
        return this.expiryTime;
    }

    public final Double getLastTxnAmount() {
        return this.lastTxnAmount;
    }

    public final Long getLastTxnTimeMillis() {
        return this.lastTxnTimeMillis;
    }

    public final Long getMarkPaidAtMillis() {
        return this.markPaidAtMillis;
    }

    public final String getPayeeAccountRefId() {
        return this.payeeAccountRefId;
    }

    public final String getPayeeLogoUrl() {
        return this.payeeLogoUrl;
    }

    public final String getPayeeMid() {
        return this.payeeMid;
    }

    public final String getPayeeMobileNo() {
        return this.payeeMobileNo;
    }

    public final String getPayeeName() {
        return this.payeeName;
    }

    public final String getPayeeUserId() {
        return this.payeeUserId;
    }

    public final String getPayeeVpa() {
        return this.payeeVpa;
    }

    public final String getRecPayId() {
        return this.recPayId;
    }

    public final Integer getRecurrenceDay() {
        return this.recurrenceDay;
    }

    public final Integer getRecurrenceType() {
        return this.recurrenceType;
    }

    public final Integer getReminderType() {
        return this.reminderType;
    }

    public final Integer getScore() {
        return this.score;
    }

    public final Integer getSourceType() {
        return this.sourceType;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getTags() {
        return this.tags;
    }

    public final String getTxnType() {
        return this.txnType;
    }

    public final int getType() {
        return this.type;
    }

    public final Long getUpdatedOn() {
        return this.updatedOn;
    }

    public int hashCode() {
        int iHashCode = this.recPayId.hashCode() * 31;
        Integer num = this.recurrenceDay;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.recurrenceType;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d10 = this.amount;
        int iHashCode4 = (iHashCode3 + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str = this.payeeName;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.payeeUserId;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.payeeMobileNo;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.payeeVpa;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.payeeAccountRefId;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.payeeMid;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.txnType;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.ctas;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.tags;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Double d11 = this.lastTxnAmount;
        int iHashCode14 = (iHashCode13 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Long l10 = this.lastTxnTimeMillis;
        int iHashCode15 = (iHashCode14 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.markPaidAtMillis;
        int iHashCode16 = (iHashCode15 + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str10 = this.payeeLogoUrl;
        int iHashCode17 = (iHashCode16 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num3 = this.status;
        int iHashCode18 = (iHashCode17 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.reminderType;
        int iHashCode19 = (iHashCode18 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.score;
        int iHashCode20 = (iHashCode19 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.sourceType;
        int iHashCode21 = (iHashCode20 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Long l12 = this.expiryTime;
        int iHashCode22 = (((iHashCode21 + (l12 == null ? 0 : l12.hashCode())) * 31) + Integer.hashCode(this.type)) * 31;
        String str11 = this.contactUri;
        int iHashCode23 = (iHashCode22 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.contactUrl;
        int iHashCode24 = (iHashCode23 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Long l13 = this.createdOn;
        int iHashCode25 = (iHashCode24 + (l13 == null ? 0 : l13.hashCode())) * 31;
        Long l14 = this.updatedOn;
        return iHashCode25 + (l14 != null ? l14.hashCode() : 0);
    }

    public String toString() {
        return "ReminderDetails(recPayId=" + this.recPayId + ", recurrenceDay=" + this.recurrenceDay + ", recurrenceType=" + this.recurrenceType + ", amount=" + this.amount + ", payeeName=" + this.payeeName + ", payeeUserId=" + this.payeeUserId + ", payeeMobileNo=" + this.payeeMobileNo + ", payeeVpa=" + this.payeeVpa + ", payeeAccountRefId=" + this.payeeAccountRefId + ", payeeMid=" + this.payeeMid + ", txnType=" + this.txnType + ", ctas=" + this.ctas + ", tags=" + this.tags + ", lastTxnAmount=" + this.lastTxnAmount + ", lastTxnTimeMillis=" + this.lastTxnTimeMillis + ", markPaidAtMillis=" + this.markPaidAtMillis + ", payeeLogoUrl=" + this.payeeLogoUrl + ", status=" + this.status + ", reminderType=" + this.reminderType + ", score=" + this.score + ", sourceType=" + this.sourceType + ", expiryTime=" + this.expiryTime + ", type=" + this.type + ", contactUri=" + this.contactUri + ", contactUrl=" + this.contactUrl + ", createdOn=" + this.createdOn + ", updatedOn=" + this.updatedOn + ")";
    }

    public /* synthetic */ ReminderDetails(String str, Integer num, Integer num2, Double d10, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Double d11, Long l10, Long l11, String str11, Integer num3, Integer num4, Integer num5, Integer num6, Long l12, int i10, String str12, String str13, Long l13, Long l14, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, num, num2, d10, str2, str3, str4, str5, str6, str7, str8, str9, str10, d11, l10, l11, str11, num3, num4, num5, num6, l12, (i11 & 4194304) != 0 ? 1 : i10, str12, str13, l13, l14);
    }
}
