package p554s4;

import com.google.gson.annotations.SerializedName;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: s4.GU39Hcg, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b.\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001Bõ\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b%\u0010$J\u0012\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\"J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\"J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\"J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010\"J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010\"J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010\"J\u001e\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b.\u0010/J\u0018\u00100\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b4\u0010'J\u0012\u00105\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b5\u00103J\u0012\u00106\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b6\u0010$J\u0012\u00107\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b7\u0010$J\u0012\u00108\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b8\u0010$J\u0012\u00109\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b9\u0010$J\u0012\u0010:\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b:\u00103J\u0012\u0010;\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b;\u00103J\u0012\u0010<\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b<\u00103Jª\u0002\u0010=\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0004\b=\u0010>J\u0010\u0010?\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b?\u0010\"J\u0010\u0010@\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b@\u0010AJ\u001a\u0010D\u001a\u00020C2\b\u0010B\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\bD\u0010ER\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010F\u001a\u0004\bG\u0010\"R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010H\u001a\u0004\bI\u0010$R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010H\u001a\u0004\bJ\u0010$R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010K\u001a\u0004\bL\u0010'R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010F\u001a\u0004\bM\u0010\"R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010F\u001a\u0004\bN\u0010\"R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010F\u001a\u0004\bO\u0010\"R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010F\u001a\u0004\bP\u0010\"R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010F\u001a\u0004\bQ\u0010\"R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010F\u001a\u0004\bR\u0010\"R(\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010S\u001a\u0004\bT\u0010/R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010U\u001a\u0004\bV\u00101R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010W\u001a\u0004\bX\u00103R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010K\u001a\u0004\bY\u0010'R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010W\u001a\u0004\bZ\u00103R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010H\u001a\u0004\b[\u0010$R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010H\u001a\u0004\b\\\u0010$R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010H\u001a\u0004\b]\u0010$R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010H\u001a\u0004\b^\u0010$R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010W\u001a\u0004\b_\u00103R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010W\u001a\u0004\b`\u00103R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010W\u001a\u0004\ba\u00103¨\u0006b"}, d2 = {"Ls4/GU39Hcg;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "recPayId", "", "recurranceDay", "recurranceType", "", "amount", "payeeName", "payeeUserId", "payeeMobileNo", SDKConstants.PAYEE_VPA, "payeeAccountRefId", "payeeMid", "", "", "ctas", "", "tags", "", "lastTxnTime", "lastTxnAmount", "markPaidAt", "status", "reminderType", ContactsConstant.SCORE, "sourceType", "expiryTime", "createdOn", "updatedOn", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "()Ljava/lang/Double;", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "()Ljava/util/Map;", "component12", "()Ljava/util/List;", "component13", "()Ljava/lang/Long;", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Ls4/GU39Hcg;", "toString", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getRecPayId", "Ljava/lang/Integer;", "getRecurranceDay", "getRecurranceType", "Ljava/lang/Double;", "getAmount", "getPayeeName", "getPayeeUserId", "getPayeeMobileNo", "getPayeeVpa", "getPayeeAccountRefId", "getPayeeMid", "Ljava/util/Map;", "getCtas", "Ljava/util/List;", "getTags", "Ljava/lang/Long;", "getLastTxnTime", "getLastTxnAmount", "getMarkPaidAt", "getStatus", "getReminderType", "getScore", "getSourceType", "getExpiryTime", "getCreatedOn", "getUpdatedOn", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReminderApiData extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("amount")
    private final Double amount;

    @SerializedName("createdOn")
    private final Long createdOn;

    @SerializedName("ctas")
    private final Map<String, Object> ctas;

    @SerializedName("expiryTime")
    private final Long expiryTime;

    @SerializedName("lastTxnAmount")
    private final Double lastTxnAmount;

    @SerializedName("lastTxnTime")
    private final Long lastTxnTime;

    @SerializedName("markPaidAt")
    private final Long markPaidAt;

    @SerializedName("payeeAccountRefId")
    private final String payeeAccountRefId;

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
    private final Integer recurranceDay;

    @SerializedName("recurranceType")
    private final Integer recurranceType;

    @SerializedName("reminderType")
    private final Integer reminderType;

    @SerializedName(ContactsConstant.SCORE)
    private final Integer score;

    @SerializedName("sourceType")
    private final Integer sourceType;

    @SerializedName("status")
    private final Integer status;

    @SerializedName("tags")
    private final List<String> tags;

    @SerializedName("updatedOn")
    private final Long updatedOn;

    public ReminderApiData(String str, Integer num, Integer num2, Double d10, String str2, String str3, String str4, String str5, String str6, String str7, Map<String, Object> map, List<String> list, Long l10, Double d11, Long l11, Integer num3, Integer num4, Integer num5, Integer num6, Long l12, Long l13, Long l14) {
        this.recPayId = str;
        this.recurranceDay = num;
        this.recurranceType = num2;
        this.amount = d10;
        this.payeeName = str2;
        this.payeeUserId = str3;
        this.payeeMobileNo = str4;
        this.payeeVpa = str5;
        this.payeeAccountRefId = str6;
        this.payeeMid = str7;
        this.ctas = map;
        this.tags = list;
        this.lastTxnTime = l10;
        this.lastTxnAmount = d11;
        this.markPaidAt = l11;
        this.status = num3;
        this.reminderType = num4;
        this.score = num5;
        this.sourceType = num6;
        this.expiryTime = l12;
        this.createdOn = l13;
        this.updatedOn = l14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReminderApiData copy$default(ReminderApiData reminderApiData, String str, Integer num, Integer num2, Double d10, String str2, String str3, String str4, String str5, String str6, String str7, Map map, List list, Long l10, Double d11, Long l11, Integer num3, Integer num4, Integer num5, Integer num6, Long l12, Long l13, Long l14, int i10, Object obj) {
        Long l15;
        Long l16;
        String str8 = (i10 & 1) != 0 ? reminderApiData.recPayId : str;
        Integer num7 = (i10 & 2) != 0 ? reminderApiData.recurranceDay : num;
        Integer num8 = (i10 & 4) != 0 ? reminderApiData.recurranceType : num2;
        Double d12 = (i10 & 8) != 0 ? reminderApiData.amount : d10;
        String str9 = (i10 & 16) != 0 ? reminderApiData.payeeName : str2;
        String str10 = (i10 & 32) != 0 ? reminderApiData.payeeUserId : str3;
        String str11 = (i10 & 64) != 0 ? reminderApiData.payeeMobileNo : str4;
        String str12 = (i10 & 128) != 0 ? reminderApiData.payeeVpa : str5;
        String str13 = (i10 & 256) != 0 ? reminderApiData.payeeAccountRefId : str6;
        String str14 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? reminderApiData.payeeMid : str7;
        Map map2 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? reminderApiData.ctas : map;
        List list2 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? reminderApiData.tags : list;
        Long l17 = (i10 & 4096) != 0 ? reminderApiData.lastTxnTime : l10;
        Double d13 = (i10 & 8192) != 0 ? reminderApiData.lastTxnAmount : d11;
        String str15 = str8;
        Long l18 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? reminderApiData.markPaidAt : l11;
        Integer num9 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? reminderApiData.status : num3;
        Integer num10 = (i10 & 65536) != 0 ? reminderApiData.reminderType : num4;
        Integer num11 = (i10 & 131072) != 0 ? reminderApiData.score : num5;
        Integer num12 = (i10 & 262144) != 0 ? reminderApiData.sourceType : num6;
        Long l19 = (i10 & 524288) != 0 ? reminderApiData.expiryTime : l12;
        Long l20 = (i10 & 1048576) != 0 ? reminderApiData.createdOn : l13;
        if ((i10 & 2097152) != 0) {
            l16 = l20;
            l15 = reminderApiData.updatedOn;
        } else {
            l15 = l14;
            l16 = l20;
        }
        return reminderApiData.copy(str15, num7, num8, d12, str9, str10, str11, str12, str13, str14, map2, list2, l17, d13, l18, num9, num10, num11, num12, l19, l16, l15);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRecPayId() {
        return this.recPayId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPayeeMid() {
        return this.payeeMid;
    }

    public final Map<String, Object> component11() {
        return this.ctas;
    }

    public final List<String> component12() {
        return this.tags;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Long getLastTxnTime() {
        return this.lastTxnTime;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Double getLastTxnAmount() {
        return this.lastTxnAmount;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Long getMarkPaidAt() {
        return this.markPaidAt;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getReminderType() {
        return this.reminderType;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Integer getScore() {
        return this.score;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Integer getSourceType() {
        return this.sourceType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getRecurranceDay() {
        return this.recurranceDay;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Long getExpiryTime() {
        return this.expiryTime;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Long getCreatedOn() {
        return this.createdOn;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Long getUpdatedOn() {
        return this.updatedOn;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getRecurranceType() {
        return this.recurranceType;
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

    public final ReminderApiData copy(String recPayId, Integer recurranceDay, Integer recurranceType, Double amount, String payeeName, String payeeUserId, String payeeMobileNo, String payeeVpa, String payeeAccountRefId, String payeeMid, Map<String, Object> ctas, List<String> tags, Long lastTxnTime, Double lastTxnAmount, Long markPaidAt, Integer status, Integer reminderType, Integer score, Integer sourceType, Long expiryTime, Long createdOn, Long updatedOn) {
        return new ReminderApiData(recPayId, recurranceDay, recurranceType, amount, payeeName, payeeUserId, payeeMobileNo, payeeVpa, payeeAccountRefId, payeeMid, ctas, tags, lastTxnTime, lastTxnAmount, markPaidAt, status, reminderType, score, sourceType, expiryTime, createdOn, updatedOn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReminderApiData)) {
            return false;
        }
        ReminderApiData reminderApiData = (ReminderApiData) other;
        return Intrinsics.areEqual(this.recPayId, reminderApiData.recPayId) && Intrinsics.areEqual(this.recurranceDay, reminderApiData.recurranceDay) && Intrinsics.areEqual(this.recurranceType, reminderApiData.recurranceType) && Intrinsics.areEqual((Object) this.amount, (Object) reminderApiData.amount) && Intrinsics.areEqual(this.payeeName, reminderApiData.payeeName) && Intrinsics.areEqual(this.payeeUserId, reminderApiData.payeeUserId) && Intrinsics.areEqual(this.payeeMobileNo, reminderApiData.payeeMobileNo) && Intrinsics.areEqual(this.payeeVpa, reminderApiData.payeeVpa) && Intrinsics.areEqual(this.payeeAccountRefId, reminderApiData.payeeAccountRefId) && Intrinsics.areEqual(this.payeeMid, reminderApiData.payeeMid) && Intrinsics.areEqual(this.ctas, reminderApiData.ctas) && Intrinsics.areEqual(this.tags, reminderApiData.tags) && Intrinsics.areEqual(this.lastTxnTime, reminderApiData.lastTxnTime) && Intrinsics.areEqual((Object) this.lastTxnAmount, (Object) reminderApiData.lastTxnAmount) && Intrinsics.areEqual(this.markPaidAt, reminderApiData.markPaidAt) && Intrinsics.areEqual(this.status, reminderApiData.status) && Intrinsics.areEqual(this.reminderType, reminderApiData.reminderType) && Intrinsics.areEqual(this.score, reminderApiData.score) && Intrinsics.areEqual(this.sourceType, reminderApiData.sourceType) && Intrinsics.areEqual(this.expiryTime, reminderApiData.expiryTime) && Intrinsics.areEqual(this.createdOn, reminderApiData.createdOn) && Intrinsics.areEqual(this.updatedOn, reminderApiData.updatedOn);
    }

    public final Double getAmount() {
        return this.amount;
    }

    public final Long getCreatedOn() {
        return this.createdOn;
    }

    public final Map<String, Object> getCtas() {
        return this.ctas;
    }

    public final Long getExpiryTime() {
        return this.expiryTime;
    }

    public final Double getLastTxnAmount() {
        return this.lastTxnAmount;
    }

    public final Long getLastTxnTime() {
        return this.lastTxnTime;
    }

    public final Long getMarkPaidAt() {
        return this.markPaidAt;
    }

    public final String getPayeeAccountRefId() {
        return this.payeeAccountRefId;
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

    public final Integer getRecurranceDay() {
        return this.recurranceDay;
    }

    public final Integer getRecurranceType() {
        return this.recurranceType;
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

    public final List<String> getTags() {
        return this.tags;
    }

    public final Long getUpdatedOn() {
        return this.updatedOn;
    }

    public int hashCode() {
        String str = this.recPayId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.recurranceDay;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.recurranceType;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d10 = this.amount;
        int iHashCode4 = (iHashCode3 + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str2 = this.payeeName;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.payeeUserId;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.payeeMobileNo;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.payeeVpa;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.payeeAccountRefId;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.payeeMid;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Map<String, Object> map = this.ctas;
        int iHashCode11 = (iHashCode10 + (map == null ? 0 : map.hashCode())) * 31;
        List<String> list = this.tags;
        int iHashCode12 = (iHashCode11 + (list == null ? 0 : list.hashCode())) * 31;
        Long l10 = this.lastTxnTime;
        int iHashCode13 = (iHashCode12 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Double d11 = this.lastTxnAmount;
        int iHashCode14 = (iHashCode13 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Long l11 = this.markPaidAt;
        int iHashCode15 = (iHashCode14 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Integer num3 = this.status;
        int iHashCode16 = (iHashCode15 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.reminderType;
        int iHashCode17 = (iHashCode16 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.score;
        int iHashCode18 = (iHashCode17 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.sourceType;
        int iHashCode19 = (iHashCode18 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Long l12 = this.expiryTime;
        int iHashCode20 = (iHashCode19 + (l12 == null ? 0 : l12.hashCode())) * 31;
        Long l13 = this.createdOn;
        int iHashCode21 = (iHashCode20 + (l13 == null ? 0 : l13.hashCode())) * 31;
        Long l14 = this.updatedOn;
        return iHashCode21 + (l14 != null ? l14.hashCode() : 0);
    }

    public String toString() {
        return "ReminderApiData(recPayId=" + this.recPayId + ", recurranceDay=" + this.recurranceDay + ", recurranceType=" + this.recurranceType + ", amount=" + this.amount + ", payeeName=" + this.payeeName + ", payeeUserId=" + this.payeeUserId + ", payeeMobileNo=" + this.payeeMobileNo + ", payeeVpa=" + this.payeeVpa + ", payeeAccountRefId=" + this.payeeAccountRefId + ", payeeMid=" + this.payeeMid + ", ctas=" + this.ctas + ", tags=" + this.tags + ", lastTxnTime=" + this.lastTxnTime + ", lastTxnAmount=" + this.lastTxnAmount + ", markPaidAt=" + this.markPaidAt + ", status=" + this.status + ", reminderType=" + this.reminderType + ", score=" + this.score + ", sourceType=" + this.sourceType + ", expiryTime=" + this.expiryTime + ", createdOn=" + this.createdOn + ", updatedOn=" + this.updatedOn + ")";
    }
}
