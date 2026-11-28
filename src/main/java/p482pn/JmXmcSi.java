package p482pn;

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
import p176fn.XDu.zkhTrzmEWKTQ;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b/\n\u0002\u0010\u0000\n\u0002\b:\b\u0086\b\u0018\u00002\u00020\u0001Bõ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0012\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b&\u0010%J\u0012\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b'\u0010%J\u0012\u0010(\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010+J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010+J\u0012\u0010.\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b.\u0010)J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010+J\u0012\u00100\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b0\u0010)J\u0012\u00101\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b1\u0010)J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010+J\u0012\u00103\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u0010+J\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u0010+J\u0012\u00105\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b5\u0010+J\u0012\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b6\u0010%J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u0010+J\u0084\u0002\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b:\u0010)J\u0010\u0010;\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b;\u0010\"J\u001a\u0010>\u001a\u00020\u00042\b\u0010=\u001a\u0004\u0018\u00010<HÖ\u0003¢\u0006\u0004\b>\u0010?R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010@\u001a\u0004\bA\u0010\u001e\"\u0004\bB\u0010CR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010D\u001a\u0004\bE\u0010 \"\u0004\bF\u0010GR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010H\u001a\u0004\bI\u0010\"\"\u0004\bJ\u0010KR\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010H\u001a\u0004\bL\u0010\"\"\u0004\bM\u0010KR$\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010N\u001a\u0004\bO\u0010%\"\u0004\bP\u0010QR$\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010N\u001a\u0004\bR\u0010%\"\u0004\bS\u0010QR$\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010N\u001a\u0004\bT\u0010%\"\u0004\bU\u0010QR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010V\u001a\u0004\bW\u0010)\"\u0004\bX\u0010YR$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010Z\u001a\u0004\b[\u0010+\"\u0004\b\\\u0010]R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010Z\u001a\u0004\b^\u0010+\"\u0004\b_\u0010]R$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010Z\u001a\u0004\b`\u0010+\"\u0004\ba\u0010]R$\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010V\u001a\u0004\bb\u0010)\"\u0004\bc\u0010YR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010Z\u001a\u0004\bd\u0010+\"\u0004\be\u0010]R$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010V\u001a\u0004\bf\u0010)\"\u0004\bg\u0010YR$\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010V\u001a\u0004\bh\u0010)\"\u0004\bi\u0010YR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010Z\u001a\u0004\bj\u0010+\"\u0004\bk\u0010]R$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010Z\u001a\u0004\bl\u0010+\"\u0004\bm\u0010]R$\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010Z\u001a\u0004\bn\u0010+\"\u0004\bo\u0010]R$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010Z\u001a\u0004\bp\u0010+\"\u0004\bq\u0010]R$\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010N\u001a\u0004\br\u0010%\"\u0004\bs\u0010QR$\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010Z\u001a\u0004\bt\u0010+\"\u0004\bu\u0010]¨\u0006v"}, d2 = {"Lpn/JmXmcSi;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "lastSyncTime", "", "fromLaunch", "", "conflictSmsSize", "smsCount", "smsBatchLimit", "payloadSize", "apiStatusCode", "", "apiErrorMessage", "diffFromOldestSms", "diffFromNewestSms", "timeSinceLastWmWakeup", "flowName", "uploadFrequency", "customMessage2", "customMessage3", "customMetric1", "customMetric2", "customMetric3", "customMetric4", "uploadSmsDbSize", "lastDeletedSmsTime", "<init>", "(JZIILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Long;)V", "component1", "()J", "component2", "()Z", "component3", "()I", "component4", "component5", "()Ljava/lang/Integer;", "component6", "component7", "component8", "()Ljava/lang/String;", "component9", "()Ljava/lang/Long;", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(JZIILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Long;)Lpn/JmXmcSi;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "J", "getLastSyncTime", "setLastSyncTime", "(J)V", "Z", "getFromLaunch", "setFromLaunch", "(Z)V", "I", "getConflictSmsSize", "setConflictSmsSize", "(I)V", "getSmsCount", "setSmsCount", "Ljava/lang/Integer;", "getSmsBatchLimit", "setSmsBatchLimit", "(Ljava/lang/Integer;)V", "getPayloadSize", "setPayloadSize", "getApiStatusCode", "setApiStatusCode", "Ljava/lang/String;", "getApiErrorMessage", "setApiErrorMessage", "(Ljava/lang/String;)V", "Ljava/lang/Long;", "getDiffFromOldestSms", "setDiffFromOldestSms", "(Ljava/lang/Long;)V", "getDiffFromNewestSms", "setDiffFromNewestSms", "getTimeSinceLastWmWakeup", "setTimeSinceLastWmWakeup", "getFlowName", "setFlowName", "getUploadFrequency", "setUploadFrequency", "getCustomMessage2", "setCustomMessage2", "getCustomMessage3", "setCustomMessage3", "getCustomMetric1", "setCustomMetric1", "getCustomMetric2", "setCustomMetric2", "getCustomMetric3", "setCustomMetric3", "getCustomMetric4", "setCustomMetric4", "getUploadSmsDbSize", "setUploadSmsDbSize", "getLastDeletedSmsTime", "setLastDeletedSmsTime", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class JmXmcSi extends IJRPaytmDataModel {

    @SerializedName("apiErrorMessage")
    private String apiErrorMessage;

    @SerializedName("apiStatusCode")
    private Integer apiStatusCode;

    @SerializedName("conflictSmsSize")
    private int conflictSmsSize;

    @SerializedName("customMessage2")
    private String customMessage2;

    @SerializedName("customMessage3")
    private String customMessage3;

    @SerializedName("customMetric1")
    private Long customMetric1;

    @SerializedName("customMetric2")
    private Long customMetric2;

    @SerializedName("customMetric3")
    private Long customMetric3;

    @SerializedName("customMetric4")
    private Long customMetric4;

    @SerializedName("diffFromNewestSms")
    private Long diffFromNewestSms;

    @SerializedName("diffFromOldestSms")
    private Long diffFromOldestSms;

    @SerializedName("flowName")
    private String flowName;

    @SerializedName("fromLaunch")
    private boolean fromLaunch;

    @SerializedName("lastDeletedSmsTime")
    private Long lastDeletedSmsTime;

    @SerializedName("lastSyncTime")
    private long lastSyncTime;

    @SerializedName("payloadSize")
    private Integer payloadSize;

    @SerializedName("smsBatchLimit")
    private Integer smsBatchLimit;

    @SerializedName("smsCount")
    private int smsCount;

    @SerializedName("timeSinceLastWmWakeup")
    private Long timeSinceLastWmWakeup;

    @SerializedName("uploadFrequency")
    private Long uploadFrequency;

    @SerializedName("uploadSmsDbSize")
    private Integer uploadSmsDbSize;

    public /* synthetic */ JmXmcSi(long j10, boolean z10, int i10, int i11, Integer num, Integer num2, Integer num3, String str, Long l10, Long l11, Long l12, String str2, Long l13, String str3, String str4, Long l14, Long l15, Long l16, Long l17, Integer num4, Long l18, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, z10, (i12 & 4) != 0 ? 0 : i10, i11, (i12 & 16) != 0 ? null : num, (i12 & 32) != 0 ? null : num2, (i12 & 64) != 0 ? null : num3, (i12 & 128) != 0 ? null : str, (i12 & 256) != 0 ? null : l10, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : l11, (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : l12, (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str2, (i12 & 4096) != 0 ? null : l13, (i12 & 8192) != 0 ? null : str3, (i12 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str4, (32768 & i12) != 0 ? null : l14, (65536 & i12) != 0 ? null : l15, (131072 & i12) != 0 ? null : l16, (262144 & i12) != 0 ? null : l17, (524288 & i12) != 0 ? null : num4, (i12 & 1048576) != 0 ? null : l18);
    }

    public static /* synthetic */ JmXmcSi copy$default(JmXmcSi jmXmcSi, long j10, boolean z10, int i10, int i11, Integer num, Integer num2, Integer num3, String str, Long l10, Long l11, Long l12, String str2, Long l13, String str3, String str4, Long l14, Long l15, Long l16, Long l17, Integer num4, Long l18, int i12, Object obj) {
        Long l19;
        Integer num5;
        long j11 = (i12 & 1) != 0 ? jmXmcSi.lastSyncTime : j10;
        boolean z11 = (i12 & 2) != 0 ? jmXmcSi.fromLaunch : z10;
        int i13 = (i12 & 4) != 0 ? jmXmcSi.conflictSmsSize : i10;
        int i14 = (i12 & 8) != 0 ? jmXmcSi.smsCount : i11;
        Integer num6 = (i12 & 16) != 0 ? jmXmcSi.smsBatchLimit : num;
        Integer num7 = (i12 & 32) != 0 ? jmXmcSi.payloadSize : num2;
        Integer num8 = (i12 & 64) != 0 ? jmXmcSi.apiStatusCode : num3;
        String str5 = (i12 & 128) != 0 ? jmXmcSi.apiErrorMessage : str;
        Long l20 = (i12 & 256) != 0 ? jmXmcSi.diffFromOldestSms : l10;
        Long l21 = (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? jmXmcSi.diffFromNewestSms : l11;
        Long l22 = (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? jmXmcSi.timeSinceLastWmWakeup : l12;
        String str6 = (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? jmXmcSi.flowName : str2;
        Long l23 = (i12 & 4096) != 0 ? jmXmcSi.uploadFrequency : l13;
        long j12 = j11;
        String str7 = (i12 & 8192) != 0 ? jmXmcSi.customMessage2 : str3;
        String str8 = (i12 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? jmXmcSi.customMessage3 : str4;
        Long l24 = (i12 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? jmXmcSi.customMetric1 : l14;
        Long l25 = (i12 & 65536) != 0 ? jmXmcSi.customMetric2 : l15;
        Long l26 = (i12 & 131072) != 0 ? jmXmcSi.customMetric3 : l16;
        Long l27 = (i12 & 262144) != 0 ? jmXmcSi.customMetric4 : l17;
        Integer num9 = (i12 & 524288) != 0 ? jmXmcSi.uploadSmsDbSize : num4;
        if ((i12 & 1048576) != 0) {
            num5 = num9;
            l19 = jmXmcSi.lastDeletedSmsTime;
        } else {
            l19 = l18;
            num5 = num9;
        }
        return jmXmcSi.copy(j12, z11, i13, i14, num6, num7, num8, str5, l20, l21, l22, str6, l23, str7, str8, l24, l25, l26, l27, num5, l19);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getLastSyncTime() {
        return this.lastSyncTime;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getDiffFromNewestSms() {
        return this.diffFromNewestSms;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Long getTimeSinceLastWmWakeup() {
        return this.timeSinceLastWmWakeup;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getFlowName() {
        return this.flowName;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Long getUploadFrequency() {
        return this.uploadFrequency;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getCustomMessage2() {
        return this.customMessage2;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getCustomMessage3() {
        return this.customMessage3;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Long getCustomMetric1() {
        return this.customMetric1;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Long getCustomMetric2() {
        return this.customMetric2;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Long getCustomMetric3() {
        return this.customMetric3;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Long getCustomMetric4() {
        return this.customMetric4;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getFromLaunch() {
        return this.fromLaunch;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Integer getUploadSmsDbSize() {
        return this.uploadSmsDbSize;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Long getLastDeletedSmsTime() {
        return this.lastDeletedSmsTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getConflictSmsSize() {
        return this.conflictSmsSize;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSmsCount() {
        return this.smsCount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getSmsBatchLimit() {
        return this.smsBatchLimit;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getPayloadSize() {
        return this.payloadSize;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getApiStatusCode() {
        return this.apiStatusCode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getApiErrorMessage() {
        return this.apiErrorMessage;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getDiffFromOldestSms() {
        return this.diffFromOldestSms;
    }

    public final JmXmcSi copy(long lastSyncTime, boolean fromLaunch, int conflictSmsSize, int smsCount, Integer smsBatchLimit, Integer payloadSize, Integer apiStatusCode, String apiErrorMessage, Long diffFromOldestSms, Long diffFromNewestSms, Long timeSinceLastWmWakeup, String flowName, Long uploadFrequency, String customMessage2, String customMessage3, Long customMetric1, Long customMetric2, Long customMetric3, Long customMetric4, Integer uploadSmsDbSize, Long lastDeletedSmsTime) {
        return new JmXmcSi(lastSyncTime, fromLaunch, conflictSmsSize, smsCount, smsBatchLimit, payloadSize, apiStatusCode, apiErrorMessage, diffFromOldestSms, diffFromNewestSms, timeSinceLastWmWakeup, flowName, uploadFrequency, customMessage2, customMessage3, customMetric1, customMetric2, customMetric3, customMetric4, uploadSmsDbSize, lastDeletedSmsTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JmXmcSi)) {
            return false;
        }
        JmXmcSi jmXmcSi = (JmXmcSi) other;
        return this.lastSyncTime == jmXmcSi.lastSyncTime && this.fromLaunch == jmXmcSi.fromLaunch && this.conflictSmsSize == jmXmcSi.conflictSmsSize && this.smsCount == jmXmcSi.smsCount && Intrinsics.areEqual(this.smsBatchLimit, jmXmcSi.smsBatchLimit) && Intrinsics.areEqual(this.payloadSize, jmXmcSi.payloadSize) && Intrinsics.areEqual(this.apiStatusCode, jmXmcSi.apiStatusCode) && Intrinsics.areEqual(this.apiErrorMessage, jmXmcSi.apiErrorMessage) && Intrinsics.areEqual(this.diffFromOldestSms, jmXmcSi.diffFromOldestSms) && Intrinsics.areEqual(this.diffFromNewestSms, jmXmcSi.diffFromNewestSms) && Intrinsics.areEqual(this.timeSinceLastWmWakeup, jmXmcSi.timeSinceLastWmWakeup) && Intrinsics.areEqual(this.flowName, jmXmcSi.flowName) && Intrinsics.areEqual(this.uploadFrequency, jmXmcSi.uploadFrequency) && Intrinsics.areEqual(this.customMessage2, jmXmcSi.customMessage2) && Intrinsics.areEqual(this.customMessage3, jmXmcSi.customMessage3) && Intrinsics.areEqual(this.customMetric1, jmXmcSi.customMetric1) && Intrinsics.areEqual(this.customMetric2, jmXmcSi.customMetric2) && Intrinsics.areEqual(this.customMetric3, jmXmcSi.customMetric3) && Intrinsics.areEqual(this.customMetric4, jmXmcSi.customMetric4) && Intrinsics.areEqual(this.uploadSmsDbSize, jmXmcSi.uploadSmsDbSize) && Intrinsics.areEqual(this.lastDeletedSmsTime, jmXmcSi.lastDeletedSmsTime);
    }

    public final String getApiErrorMessage() {
        return this.apiErrorMessage;
    }

    public final Integer getApiStatusCode() {
        return this.apiStatusCode;
    }

    public final int getConflictSmsSize() {
        return this.conflictSmsSize;
    }

    public final String getCustomMessage2() {
        return this.customMessage2;
    }

    public final String getCustomMessage3() {
        return this.customMessage3;
    }

    public final Long getCustomMetric1() {
        return this.customMetric1;
    }

    public final Long getCustomMetric2() {
        return this.customMetric2;
    }

    public final Long getCustomMetric3() {
        return this.customMetric3;
    }

    public final Long getCustomMetric4() {
        return this.customMetric4;
    }

    public final Long getDiffFromNewestSms() {
        return this.diffFromNewestSms;
    }

    public final Long getDiffFromOldestSms() {
        return this.diffFromOldestSms;
    }

    public final String getFlowName() {
        return this.flowName;
    }

    public final boolean getFromLaunch() {
        return this.fromLaunch;
    }

    public final Long getLastDeletedSmsTime() {
        return this.lastDeletedSmsTime;
    }

    public final long getLastSyncTime() {
        return this.lastSyncTime;
    }

    public final Integer getPayloadSize() {
        return this.payloadSize;
    }

    public final Integer getSmsBatchLimit() {
        return this.smsBatchLimit;
    }

    public final int getSmsCount() {
        return this.smsCount;
    }

    public final Long getTimeSinceLastWmWakeup() {
        return this.timeSinceLastWmWakeup;
    }

    public final Long getUploadFrequency() {
        return this.uploadFrequency;
    }

    public final Integer getUploadSmsDbSize() {
        return this.uploadSmsDbSize;
    }

    public int hashCode() {
        int iHashCode = ((((((Long.hashCode(this.lastSyncTime) * 31) + Boolean.hashCode(this.fromLaunch)) * 31) + Integer.hashCode(this.conflictSmsSize)) * 31) + Integer.hashCode(this.smsCount)) * 31;
        Integer num = this.smsBatchLimit;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.payloadSize;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.apiStatusCode;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.apiErrorMessage;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Long l10 = this.diffFromOldestSms;
        int iHashCode6 = (iHashCode5 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.diffFromNewestSms;
        int iHashCode7 = (iHashCode6 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.timeSinceLastWmWakeup;
        int iHashCode8 = (iHashCode7 + (l12 == null ? 0 : l12.hashCode())) * 31;
        String str2 = this.flowName;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l13 = this.uploadFrequency;
        int iHashCode10 = (iHashCode9 + (l13 == null ? 0 : l13.hashCode())) * 31;
        String str3 = this.customMessage2;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.customMessage3;
        int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l14 = this.customMetric1;
        int iHashCode13 = (iHashCode12 + (l14 == null ? 0 : l14.hashCode())) * 31;
        Long l15 = this.customMetric2;
        int iHashCode14 = (iHashCode13 + (l15 == null ? 0 : l15.hashCode())) * 31;
        Long l16 = this.customMetric3;
        int iHashCode15 = (iHashCode14 + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.customMetric4;
        int iHashCode16 = (iHashCode15 + (l17 == null ? 0 : l17.hashCode())) * 31;
        Integer num4 = this.uploadSmsDbSize;
        int iHashCode17 = (iHashCode16 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Long l18 = this.lastDeletedSmsTime;
        return iHashCode17 + (l18 != null ? l18.hashCode() : 0);
    }

    public final void setApiErrorMessage(String str) {
        this.apiErrorMessage = str;
    }

    public final void setApiStatusCode(Integer num) {
        this.apiStatusCode = num;
    }

    public final void setConflictSmsSize(int i10) {
        this.conflictSmsSize = i10;
    }

    public final void setCustomMessage2(String str) {
        this.customMessage2 = str;
    }

    public final void setCustomMessage3(String str) {
        this.customMessage3 = str;
    }

    public final void setCustomMetric1(Long l10) {
        this.customMetric1 = l10;
    }

    public final void setCustomMetric2(Long l10) {
        this.customMetric2 = l10;
    }

    public final void setCustomMetric3(Long l10) {
        this.customMetric3 = l10;
    }

    public final void setCustomMetric4(Long l10) {
        this.customMetric4 = l10;
    }

    public final void setDiffFromNewestSms(Long l10) {
        this.diffFromNewestSms = l10;
    }

    public final void setDiffFromOldestSms(Long l10) {
        this.diffFromOldestSms = l10;
    }

    public final void setFlowName(String str) {
        this.flowName = str;
    }

    public final void setFromLaunch(boolean z10) {
        this.fromLaunch = z10;
    }

    public final void setLastDeletedSmsTime(Long l10) {
        this.lastDeletedSmsTime = l10;
    }

    public final void setLastSyncTime(long j10) {
        this.lastSyncTime = j10;
    }

    public final void setPayloadSize(Integer num) {
        this.payloadSize = num;
    }

    public final void setSmsBatchLimit(Integer num) {
        this.smsBatchLimit = num;
    }

    public final void setSmsCount(int i10) {
        this.smsCount = i10;
    }

    public final void setTimeSinceLastWmWakeup(Long l10) {
        this.timeSinceLastWmWakeup = l10;
    }

    public final void setUploadFrequency(Long l10) {
        this.uploadFrequency = l10;
    }

    public final void setUploadSmsDbSize(Integer num) {
        this.uploadSmsDbSize = num;
    }

    public JmXmcSi(long j10, boolean z10, int i10, int i11, Integer num, Integer num2, Integer num3, String str, Long l10, Long l11, Long l12, String str2, Long l13, String str3, String str4, Long l14, Long l15, Long l16, Long l17, Integer num4, Long l18) {
        this.lastSyncTime = j10;
        this.fromLaunch = z10;
        this.conflictSmsSize = i10;
        this.smsCount = i11;
        this.smsBatchLimit = num;
        this.payloadSize = num2;
        this.apiStatusCode = num3;
        this.apiErrorMessage = str;
        this.diffFromOldestSms = l10;
        this.diffFromNewestSms = l11;
        this.timeSinceLastWmWakeup = l12;
        this.flowName = str2;
        this.uploadFrequency = l13;
        this.customMessage2 = str3;
        this.customMessage3 = str4;
        this.customMetric1 = l14;
        this.customMetric2 = l15;
        this.customMetric3 = l16;
        this.customMetric4 = l17;
        this.uploadSmsDbSize = num4;
        this.lastDeletedSmsTime = l18;
    }

    public String toString() {
        return "SmsSdkModel(lastSyncTime=" + this.lastSyncTime + ", fromLaunch=" + this.fromLaunch + ", conflictSmsSize=" + this.conflictSmsSize + ", smsCount=" + this.smsCount + ", smsBatchLimit=" + this.smsBatchLimit + ", payloadSize=" + this.payloadSize + ", apiStatusCode=" + this.apiStatusCode + ", apiErrorMessage=" + this.apiErrorMessage + ", diffFromOldestSms=" + this.diffFromOldestSms + zkhTrzmEWKTQ.Dca + this.diffFromNewestSms + ", timeSinceLastWmWakeup=" + this.timeSinceLastWmWakeup + ", flowName=" + this.flowName + ", uploadFrequency=" + this.uploadFrequency + ", customMessage2=" + this.customMessage2 + ", customMessage3=" + this.customMessage3 + ", customMetric1=" + this.customMetric1 + ", customMetric2=" + this.customMetric2 + ", customMetric3=" + this.customMetric3 + ", customMetric4=" + this.customMetric4 + ", uploadSmsDbSize=" + this.uploadSmsDbSize + ", lastDeletedSmsTime=" + this.lastDeletedSmsTime + ")";
    }
}
