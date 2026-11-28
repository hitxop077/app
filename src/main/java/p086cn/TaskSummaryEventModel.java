package p086cn;

import Jq.nWf.npHpAFFKC;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: cn.XbU7b, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b0\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b7\b\u0086\b\u0018\u00002\u00020\u0001Bû\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0012\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010'J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010'J\u0010\u0010*\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b*\u0010%J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010'J\u0012\u0010,\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b,\u0010%J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010'J\u0012\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b.\u0010\"J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010'J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010'J\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010'J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010'J\u0012\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b3\u0010\"J\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u0010'J\u0012\u00105\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b5\u0010%J\u0084\u0002\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000e\u001a\u00020\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b8\u0010%J\u0010\u00109\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b9\u0010 J\u001a\u0010=\u001a\u00020<2\b\u0010;\u001a\u0004\u0018\u00010:HÖ\u0003¢\u0006\u0004\b=\u0010>R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010?\u001a\u0004\b@\u0010\u001d\"\u0004\bA\u0010BR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010?\u001a\u0004\bC\u0010\u001d\"\u0004\bD\u0010BR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010E\u001a\u0004\bF\u0010 \"\u0004\bG\u0010HR$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010I\u001a\u0004\bJ\u0010\"\"\u0004\bK\u0010LR$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010I\u001a\u0004\bM\u0010\"\"\u0004\bN\u0010LR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010O\u001a\u0004\bP\u0010%\"\u0004\bQ\u0010RR$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010S\u001a\u0004\bT\u0010'\"\u0004\bU\u0010VR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010S\u001a\u0004\bW\u0010'\"\u0004\bX\u0010VR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010S\u001a\u0004\bY\u0010'\"\u0004\bZ\u0010VR\"\u0010\u000e\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010O\u001a\u0004\b[\u0010%\"\u0004\b\\\u0010RR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010S\u001a\u0004\b]\u0010'\"\u0004\b^\u0010VR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010O\u001a\u0004\b_\u0010%\"\u0004\b`\u0010RR$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010S\u001a\u0004\ba\u0010'\"\u0004\bb\u0010VR$\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010I\u001a\u0004\bc\u0010\"\"\u0004\bd\u0010LR$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010S\u001a\u0004\be\u0010'\"\u0004\bf\u0010VR$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010S\u001a\u0004\bg\u0010'\"\u0004\bh\u0010VR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010S\u001a\u0004\bi\u0010'\"\u0004\bj\u0010VR$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010S\u001a\u0004\bk\u0010'\"\u0004\bl\u0010VR$\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010I\u001a\u0004\bm\u0010\"\"\u0004\bn\u0010LR$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010S\u001a\u0004\bo\u0010'\"\u0004\bp\u0010VR$\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010O\u001a\u0004\bq\u0010%\"\u0004\br\u0010R¨\u0006s"}, d2 = {"Lcn/XbU7b;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "dbScanTime", "dbReadTime", "", "smsCount", "smsBatchLimit", "totalSmsCount", "", "invocationSource", "avgSenderPosProcessTime", "avgSenderNegProcessTime", "timeSinceLastWmWakeup", "flowName", "uploadFrequency", "regexVersion", "avgTaskFilterProcessTime", "taskFilterRejectCount", "onResultProcessTime", "avgBodyNegProcessTime", "avgBodyPosProcessTime", "lastSyncTime", "uploadSmsDbSize", "lastDeletedSmsTime", "customMessage", "<init>", "(JJILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;)V", "component1", "()J", "component2", "component3", "()I", "component4", "()Ljava/lang/Integer;", "component5", "component6", "()Ljava/lang/String;", "component7", "()Ljava/lang/Long;", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(JJILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;)Lcn/XbU7b;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "J", "getDbScanTime", "setDbScanTime", "(J)V", "getDbReadTime", "setDbReadTime", "I", "getSmsCount", "setSmsCount", "(I)V", "Ljava/lang/Integer;", "getSmsBatchLimit", "setSmsBatchLimit", "(Ljava/lang/Integer;)V", "getTotalSmsCount", "setTotalSmsCount", "Ljava/lang/String;", "getInvocationSource", "setInvocationSource", "(Ljava/lang/String;)V", "Ljava/lang/Long;", "getAvgSenderPosProcessTime", "setAvgSenderPosProcessTime", "(Ljava/lang/Long;)V", "getAvgSenderNegProcessTime", "setAvgSenderNegProcessTime", "getTimeSinceLastWmWakeup", "setTimeSinceLastWmWakeup", "getFlowName", "setFlowName", "getUploadFrequency", "setUploadFrequency", "getRegexVersion", "setRegexVersion", "getAvgTaskFilterProcessTime", "setAvgTaskFilterProcessTime", "getTaskFilterRejectCount", "setTaskFilterRejectCount", "getOnResultProcessTime", "setOnResultProcessTime", "getAvgBodyNegProcessTime", "setAvgBodyNegProcessTime", "getAvgBodyPosProcessTime", "setAvgBodyPosProcessTime", "getLastSyncTime", "setLastSyncTime", "getUploadSmsDbSize", "setUploadSmsDbSize", "getLastDeletedSmsTime", "setLastDeletedSmsTime", "getCustomMessage", "setCustomMessage", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TaskSummaryEventModel extends IJRPaytmDataModel {

    @SerializedName("avgBodyNegProcessTime")
    private Long avgBodyNegProcessTime;

    @SerializedName("avgBodyPosProcessTime")
    private Long avgBodyPosProcessTime;

    @SerializedName("avgSenderNegProcessTime")
    private Long avgSenderNegProcessTime;

    @SerializedName("avgSenderPosProcessTime")
    private Long avgSenderPosProcessTime;

    @SerializedName("avgTaskFilterProcessTime")
    private Long avgTaskFilterProcessTime;

    @SerializedName("customMessage")
    private String customMessage;

    @SerializedName("dbReadTime")
    private long dbReadTime;

    @SerializedName("dbScanTime")
    private long dbScanTime;

    @SerializedName("flowName")
    private String flowName;

    @SerializedName("invocationSource")
    private String invocationSource;

    @SerializedName("lastDeletedSmsTime")
    private Long lastDeletedSmsTime;

    @SerializedName("lastSyncTime")
    private Long lastSyncTime;

    @SerializedName("onResultProcessTime")
    private Long onResultProcessTime;

    @SerializedName("regexVersion")
    private String regexVersion;

    @SerializedName("smsBatchLimit")
    private Integer smsBatchLimit;

    @SerializedName("smsCount")
    private int smsCount;

    @SerializedName("taskFilterRejectCount")
    private Integer taskFilterRejectCount;

    @SerializedName("timeSinceLastWmWakeup")
    private Long timeSinceLastWmWakeup;

    @SerializedName("totalSmsCount")
    private Integer totalSmsCount;

    @SerializedName("uploadFrequency")
    private Long uploadFrequency;

    @SerializedName("uploadSmsDbSize")
    private Integer uploadSmsDbSize;

    public TaskSummaryEventModel() {
        this(0L, 0L, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
    }

    public static /* synthetic */ TaskSummaryEventModel copy$default(TaskSummaryEventModel taskSummaryEventModel, long j10, long j11, int i10, Integer num, Integer num2, String str, Long l10, Long l11, Long l12, String str2, Long l13, String str3, Long l14, Integer num3, Long l15, Long l16, Long l17, Long l18, Integer num4, Long l19, String str4, int i11, Object obj) {
        String str5;
        Long l20;
        long j12 = (i11 & 1) != 0 ? taskSummaryEventModel.dbScanTime : j10;
        long j13 = (i11 & 2) != 0 ? taskSummaryEventModel.dbReadTime : j11;
        int i12 = (i11 & 4) != 0 ? taskSummaryEventModel.smsCount : i10;
        Integer num5 = (i11 & 8) != 0 ? taskSummaryEventModel.smsBatchLimit : num;
        Integer num6 = (i11 & 16) != 0 ? taskSummaryEventModel.totalSmsCount : num2;
        String str6 = (i11 & 32) != 0 ? taskSummaryEventModel.invocationSource : str;
        Long l21 = (i11 & 64) != 0 ? taskSummaryEventModel.avgSenderPosProcessTime : l10;
        Long l22 = (i11 & 128) != 0 ? taskSummaryEventModel.avgSenderNegProcessTime : l11;
        Long l23 = (i11 & 256) != 0 ? taskSummaryEventModel.timeSinceLastWmWakeup : l12;
        String str7 = (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? taskSummaryEventModel.flowName : str2;
        Long l24 = (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? taskSummaryEventModel.uploadFrequency : l13;
        String str8 = (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? taskSummaryEventModel.regexVersion : str3;
        long j14 = j12;
        Long l25 = (i11 & 4096) != 0 ? taskSummaryEventModel.avgTaskFilterProcessTime : l14;
        Integer num7 = (i11 & 8192) != 0 ? taskSummaryEventModel.taskFilterRejectCount : num3;
        Long l26 = l25;
        Long l27 = (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? taskSummaryEventModel.onResultProcessTime : l15;
        Long l28 = (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? taskSummaryEventModel.avgBodyNegProcessTime : l16;
        Long l29 = (i11 & 65536) != 0 ? taskSummaryEventModel.avgBodyPosProcessTime : l17;
        Long l30 = (i11 & 131072) != 0 ? taskSummaryEventModel.lastSyncTime : l18;
        Integer num8 = (i11 & 262144) != 0 ? taskSummaryEventModel.uploadSmsDbSize : num4;
        Long l31 = (i11 & 524288) != 0 ? taskSummaryEventModel.lastDeletedSmsTime : l19;
        if ((i11 & 1048576) != 0) {
            l20 = l31;
            str5 = taskSummaryEventModel.customMessage;
        } else {
            str5 = str4;
            l20 = l31;
        }
        return taskSummaryEventModel.copy(j14, j13, i12, num5, num6, str6, l21, l22, l23, str7, l24, str8, l26, num7, l27, l28, l29, l30, num8, l20, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getDbScanTime() {
        return this.dbScanTime;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getFlowName() {
        return this.flowName;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Long getUploadFrequency() {
        return this.uploadFrequency;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getRegexVersion() {
        return this.regexVersion;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Long getAvgTaskFilterProcessTime() {
        return this.avgTaskFilterProcessTime;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getTaskFilterRejectCount() {
        return this.taskFilterRejectCount;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Long getOnResultProcessTime() {
        return this.onResultProcessTime;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Long getAvgBodyNegProcessTime() {
        return this.avgBodyNegProcessTime;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Long getAvgBodyPosProcessTime() {
        return this.avgBodyPosProcessTime;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Long getLastSyncTime() {
        return this.lastSyncTime;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Integer getUploadSmsDbSize() {
        return this.uploadSmsDbSize;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getDbReadTime() {
        return this.dbReadTime;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Long getLastDeletedSmsTime() {
        return this.lastDeletedSmsTime;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getCustomMessage() {
        return this.customMessage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSmsCount() {
        return this.smsCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getSmsBatchLimit() {
        return this.smsBatchLimit;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getTotalSmsCount() {
        return this.totalSmsCount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getInvocationSource() {
        return this.invocationSource;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getAvgSenderPosProcessTime() {
        return this.avgSenderPosProcessTime;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getAvgSenderNegProcessTime() {
        return this.avgSenderNegProcessTime;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getTimeSinceLastWmWakeup() {
        return this.timeSinceLastWmWakeup;
    }

    public final TaskSummaryEventModel copy(long dbScanTime, long dbReadTime, int smsCount, Integer smsBatchLimit, Integer totalSmsCount, String invocationSource, Long avgSenderPosProcessTime, Long avgSenderNegProcessTime, Long timeSinceLastWmWakeup, String flowName, Long uploadFrequency, String regexVersion, Long avgTaskFilterProcessTime, Integer taskFilterRejectCount, Long onResultProcessTime, Long avgBodyNegProcessTime, Long avgBodyPosProcessTime, Long lastSyncTime, Integer uploadSmsDbSize, Long lastDeletedSmsTime, String customMessage) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        return new TaskSummaryEventModel(dbScanTime, dbReadTime, smsCount, smsBatchLimit, totalSmsCount, invocationSource, avgSenderPosProcessTime, avgSenderNegProcessTime, timeSinceLastWmWakeup, flowName, uploadFrequency, regexVersion, avgTaskFilterProcessTime, taskFilterRejectCount, onResultProcessTime, avgBodyNegProcessTime, avgBodyPosProcessTime, lastSyncTime, uploadSmsDbSize, lastDeletedSmsTime, customMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskSummaryEventModel)) {
            return false;
        }
        TaskSummaryEventModel taskSummaryEventModel = (TaskSummaryEventModel) other;
        return this.dbScanTime == taskSummaryEventModel.dbScanTime && this.dbReadTime == taskSummaryEventModel.dbReadTime && this.smsCount == taskSummaryEventModel.smsCount && Intrinsics.areEqual(this.smsBatchLimit, taskSummaryEventModel.smsBatchLimit) && Intrinsics.areEqual(this.totalSmsCount, taskSummaryEventModel.totalSmsCount) && Intrinsics.areEqual(this.invocationSource, taskSummaryEventModel.invocationSource) && Intrinsics.areEqual(this.avgSenderPosProcessTime, taskSummaryEventModel.avgSenderPosProcessTime) && Intrinsics.areEqual(this.avgSenderNegProcessTime, taskSummaryEventModel.avgSenderNegProcessTime) && Intrinsics.areEqual(this.timeSinceLastWmWakeup, taskSummaryEventModel.timeSinceLastWmWakeup) && Intrinsics.areEqual(this.flowName, taskSummaryEventModel.flowName) && Intrinsics.areEqual(this.uploadFrequency, taskSummaryEventModel.uploadFrequency) && Intrinsics.areEqual(this.regexVersion, taskSummaryEventModel.regexVersion) && Intrinsics.areEqual(this.avgTaskFilterProcessTime, taskSummaryEventModel.avgTaskFilterProcessTime) && Intrinsics.areEqual(this.taskFilterRejectCount, taskSummaryEventModel.taskFilterRejectCount) && Intrinsics.areEqual(this.onResultProcessTime, taskSummaryEventModel.onResultProcessTime) && Intrinsics.areEqual(this.avgBodyNegProcessTime, taskSummaryEventModel.avgBodyNegProcessTime) && Intrinsics.areEqual(this.avgBodyPosProcessTime, taskSummaryEventModel.avgBodyPosProcessTime) && Intrinsics.areEqual(this.lastSyncTime, taskSummaryEventModel.lastSyncTime) && Intrinsics.areEqual(this.uploadSmsDbSize, taskSummaryEventModel.uploadSmsDbSize) && Intrinsics.areEqual(this.lastDeletedSmsTime, taskSummaryEventModel.lastDeletedSmsTime) && Intrinsics.areEqual(this.customMessage, taskSummaryEventModel.customMessage);
    }

    public final Long getAvgBodyNegProcessTime() {
        return this.avgBodyNegProcessTime;
    }

    public final Long getAvgBodyPosProcessTime() {
        return this.avgBodyPosProcessTime;
    }

    public final Long getAvgSenderNegProcessTime() {
        return this.avgSenderNegProcessTime;
    }

    public final Long getAvgSenderPosProcessTime() {
        return this.avgSenderPosProcessTime;
    }

    public final Long getAvgTaskFilterProcessTime() {
        return this.avgTaskFilterProcessTime;
    }

    public final String getCustomMessage() {
        return this.customMessage;
    }

    public final long getDbReadTime() {
        return this.dbReadTime;
    }

    public final long getDbScanTime() {
        return this.dbScanTime;
    }

    public final String getFlowName() {
        return this.flowName;
    }

    public final String getInvocationSource() {
        return this.invocationSource;
    }

    public final Long getLastDeletedSmsTime() {
        return this.lastDeletedSmsTime;
    }

    public final Long getLastSyncTime() {
        return this.lastSyncTime;
    }

    public final Long getOnResultProcessTime() {
        return this.onResultProcessTime;
    }

    public final String getRegexVersion() {
        return this.regexVersion;
    }

    public final Integer getSmsBatchLimit() {
        return this.smsBatchLimit;
    }

    public final int getSmsCount() {
        return this.smsCount;
    }

    public final Integer getTaskFilterRejectCount() {
        return this.taskFilterRejectCount;
    }

    public final Long getTimeSinceLastWmWakeup() {
        return this.timeSinceLastWmWakeup;
    }

    public final Integer getTotalSmsCount() {
        return this.totalSmsCount;
    }

    public final Long getUploadFrequency() {
        return this.uploadFrequency;
    }

    public final Integer getUploadSmsDbSize() {
        return this.uploadSmsDbSize;
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.dbScanTime) * 31) + Long.hashCode(this.dbReadTime)) * 31) + Integer.hashCode(this.smsCount)) * 31;
        Integer num = this.smsBatchLimit;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.totalSmsCount;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.invocationSource;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Long l10 = this.avgSenderPosProcessTime;
        int iHashCode5 = (iHashCode4 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.avgSenderNegProcessTime;
        int iHashCode6 = (iHashCode5 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.timeSinceLastWmWakeup;
        int iHashCode7 = (((iHashCode6 + (l12 == null ? 0 : l12.hashCode())) * 31) + this.flowName.hashCode()) * 31;
        Long l13 = this.uploadFrequency;
        int iHashCode8 = (iHashCode7 + (l13 == null ? 0 : l13.hashCode())) * 31;
        String str2 = this.regexVersion;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l14 = this.avgTaskFilterProcessTime;
        int iHashCode10 = (iHashCode9 + (l14 == null ? 0 : l14.hashCode())) * 31;
        Integer num3 = this.taskFilterRejectCount;
        int iHashCode11 = (iHashCode10 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l15 = this.onResultProcessTime;
        int iHashCode12 = (iHashCode11 + (l15 == null ? 0 : l15.hashCode())) * 31;
        Long l16 = this.avgBodyNegProcessTime;
        int iHashCode13 = (iHashCode12 + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.avgBodyPosProcessTime;
        int iHashCode14 = (iHashCode13 + (l17 == null ? 0 : l17.hashCode())) * 31;
        Long l18 = this.lastSyncTime;
        int iHashCode15 = (iHashCode14 + (l18 == null ? 0 : l18.hashCode())) * 31;
        Integer num4 = this.uploadSmsDbSize;
        int iHashCode16 = (iHashCode15 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Long l19 = this.lastDeletedSmsTime;
        int iHashCode17 = (iHashCode16 + (l19 == null ? 0 : l19.hashCode())) * 31;
        String str3 = this.customMessage;
        return iHashCode17 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setAvgBodyNegProcessTime(Long l10) {
        this.avgBodyNegProcessTime = l10;
    }

    public final void setAvgBodyPosProcessTime(Long l10) {
        this.avgBodyPosProcessTime = l10;
    }

    public final void setAvgSenderNegProcessTime(Long l10) {
        this.avgSenderNegProcessTime = l10;
    }

    public final void setAvgSenderPosProcessTime(Long l10) {
        this.avgSenderPosProcessTime = l10;
    }

    public final void setAvgTaskFilterProcessTime(Long l10) {
        this.avgTaskFilterProcessTime = l10;
    }

    public final void setCustomMessage(String str) {
        this.customMessage = str;
    }

    public final void setDbReadTime(long j10) {
        this.dbReadTime = j10;
    }

    public final void setDbScanTime(long j10) {
        this.dbScanTime = j10;
    }

    public final void setInvocationSource(String str) {
        this.invocationSource = str;
    }

    public final void setLastDeletedSmsTime(Long l10) {
        this.lastDeletedSmsTime = l10;
    }

    public final void setLastSyncTime(Long l10) {
        this.lastSyncTime = l10;
    }

    public final void setOnResultProcessTime(Long l10) {
        this.onResultProcessTime = l10;
    }

    public final void setRegexVersion(String str) {
        this.regexVersion = str;
    }

    public final void setSmsBatchLimit(Integer num) {
        this.smsBatchLimit = num;
    }

    public final void setSmsCount(int i10) {
        this.smsCount = i10;
    }

    public final void setTaskFilterRejectCount(Integer num) {
        this.taskFilterRejectCount = num;
    }

    public final void setTimeSinceLastWmWakeup(Long l10) {
        this.timeSinceLastWmWakeup = l10;
    }

    public final void setTotalSmsCount(Integer num) {
        this.totalSmsCount = num;
    }

    public final void setUploadFrequency(Long l10) {
        this.uploadFrequency = l10;
    }

    public final void setUploadSmsDbSize(Integer num) {
        this.uploadSmsDbSize = num;
    }

    public String toString() {
        return "TaskSummaryEventModel(dbScanTime=" + this.dbScanTime + ", dbReadTime=" + this.dbReadTime + ", smsCount=" + this.smsCount + ", smsBatchLimit=" + this.smsBatchLimit + ", totalSmsCount=" + this.totalSmsCount + ", invocationSource=" + this.invocationSource + ", avgSenderPosProcessTime=" + this.avgSenderPosProcessTime + ", avgSenderNegProcessTime=" + this.avgSenderNegProcessTime + ", timeSinceLastWmWakeup=" + this.timeSinceLastWmWakeup + ", flowName=" + this.flowName + ", uploadFrequency=" + this.uploadFrequency + ", regexVersion=" + this.regexVersion + ", avgTaskFilterProcessTime=" + this.avgTaskFilterProcessTime + ", taskFilterRejectCount=" + this.taskFilterRejectCount + ", onResultProcessTime=" + this.onResultProcessTime + ", avgBodyNegProcessTime=" + this.avgBodyNegProcessTime + ", avgBodyPosProcessTime=" + this.avgBodyPosProcessTime + ", lastSyncTime=" + this.lastSyncTime + ", uploadSmsDbSize=" + this.uploadSmsDbSize + ", lastDeletedSmsTime=" + this.lastDeletedSmsTime + ", customMessage=" + this.customMessage + ")";
    }

    public /* synthetic */ TaskSummaryEventModel(long j10, long j11, int i10, Integer num, Integer num2, String str, Long l10, Long l11, Long l12, String str2, Long l13, String str3, Long l14, Integer num3, Long l15, Long l16, Long l17, Long l18, Integer num4, Long l19, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0L : j10, (i11 & 2) == 0 ? j11 : 0L, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? null : num, (i11 & 16) != 0 ? null : num2, (i11 & 32) != 0 ? null : str, (i11 & 64) != 0 ? null : l10, (i11 & 128) != 0 ? null : l11, (i11 & 256) != 0 ? null : l12, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? "Sms-Task-Summary" : str2, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : l13, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str3, (i11 & 4096) != 0 ? null : l14, (i11 & 8192) != 0 ? null : num3, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : l15, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : l16, (i11 & 65536) != 0 ? null : l17, (i11 & 131072) != 0 ? null : l18, (i11 & 262144) != 0 ? null : num4, (i11 & 524288) != 0 ? null : l19, (i11 & 1048576) != 0 ? null : str4);
    }

    public final void setFlowName(String str) {
        Intrinsics.checkNotNullParameter(str, npHpAFFKC.taRkaXSmCvZAZNM);
        this.flowName = str;
    }

    public TaskSummaryEventModel(long j10, long j11, int i10, Integer num, Integer num2, String str, Long l10, Long l11, Long l12, String flowName, Long l13, String str2, Long l14, Integer num3, Long l15, Long l16, Long l17, Long l18, Integer num4, Long l19, String str3) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        this.dbScanTime = j10;
        this.dbReadTime = j11;
        this.smsCount = i10;
        this.smsBatchLimit = num;
        this.totalSmsCount = num2;
        this.invocationSource = str;
        this.avgSenderPosProcessTime = l10;
        this.avgSenderNegProcessTime = l11;
        this.timeSinceLastWmWakeup = l12;
        this.flowName = flowName;
        this.uploadFrequency = l13;
        this.regexVersion = str2;
        this.avgTaskFilterProcessTime = l14;
        this.taskFilterRejectCount = num3;
        this.onResultProcessTime = l15;
        this.avgBodyNegProcessTime = l16;
        this.avgBodyPosProcessTime = l17;
        this.lastSyncTime = l18;
        this.uploadSmsDbSize = num4;
        this.lastDeletedSmsTime = l19;
        this.customMessage = str3;
    }
}
