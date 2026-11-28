package p482pn;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: pn.VI3TfJlk, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b+\n\u0002\u0010\u0000\n\u0002\b#\b\u0086\b\u0018\u00002\u00020\u0001BÛ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e\u0012\u0006\u0010\u0013\u001a\u00020\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001e\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u0007\u0012\u0006\u0010 \u001a\u00020\u0007\u0012\u0006\u0010!\u001a\u00020\u0002\u0012\u0006\u0010\"\u001a\u00020\u001c¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b'\u0010&J\u0010\u0010(\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b(\u0010&J\u0010\u0010)\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b)\u0010&J\u0010\u0010*\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b,\u0010&J\u0010\u0010-\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b-\u0010&J\u0010\u0010.\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010&J\u0010\u0010/\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b/\u0010&J\u0010\u00100\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b0\u0010&J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003¢\u0006\u0004\b1\u00102J\u0016\u00103\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eHÆ\u0003¢\u0006\u0004\b3\u00102J\u0010\u00104\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b4\u0010+J\u0010\u00105\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b5\u0010&J\u0010\u00106\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b6\u0010&J\u0010\u00107\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0018HÆ\u0003¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u0018HÆ\u0003¢\u0006\u0004\b;\u0010:J\u0010\u0010<\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\b<\u00108J\u0010\u0010=\u001a\u00020\u001cHÆ\u0003¢\u0006\u0004\b=\u0010>J\u0010\u0010?\u001a\u00020\u001cHÆ\u0003¢\u0006\u0004\b?\u0010>J\u0010\u0010@\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b@\u0010+J\u0010\u0010A\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\bA\u0010+J\u0010\u0010B\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bB\u0010&J\u0010\u0010C\u001a\u00020\u001cHÆ\u0003¢\u0006\u0004\bC\u0010>J\u0096\u0002\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u00072\b\b\u0002\u0010 \u001a\u00020\u00072\b\b\u0002\u0010!\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020\u001cHÆ\u0001¢\u0006\u0004\bD\u0010EJ\u0010\u0010F\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bF\u0010&J\u0010\u0010G\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\bG\u00108J\u001a\u0010J\u001a\u00020\u001c2\b\u0010I\u001a\u0004\u0018\u00010HHÖ\u0003¢\u0006\u0004\bJ\u0010KR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010L\u001a\u0004\bM\u0010&R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010L\u001a\u0004\bN\u0010&R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010L\u001a\u0004\bO\u0010&R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010L\u001a\u0004\bP\u0010&R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010Q\u001a\u0004\bR\u0010+R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010L\u001a\u0004\bS\u0010&R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010L\u001a\u0004\bT\u0010&R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010L\u001a\u0004\bU\u0010&R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010L\u001a\u0004\bV\u0010&R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010L\u001a\u0004\bW\u0010&R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010X\u001a\u0004\bY\u00102R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010X\u001a\u0004\bZ\u00102R\u001a\u0010\u0013\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010Q\u001a\u0004\b[\u0010+R\u001a\u0010\u0014\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010L\u001a\u0004\b\\\u0010&R\u001a\u0010\u0015\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010L\u001a\u0004\b]\u0010&R\u001a\u0010\u0017\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010^\u001a\u0004\b_\u00108R\u001a\u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010`\u001a\u0004\ba\u0010:R\u001a\u0010\u001a\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010`\u001a\u0004\bb\u0010:R\u001a\u0010\u001b\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010^\u001a\u0004\bc\u00108R\u001a\u0010\u001d\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010d\u001a\u0004\be\u0010>R\u001a\u0010\u001e\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010d\u001a\u0004\bf\u0010>R\u001a\u0010\u001f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010Q\u001a\u0004\bg\u0010+R\u001a\u0010 \u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010Q\u001a\u0004\bh\u0010+R\u001a\u0010!\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010L\u001a\u0004\bi\u0010&R\u001a\u0010\"\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010d\u001a\u0004\bj\u0010>¨\u0006k"}, d2 = {"Lpn/VI3TfJlk;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "appVersion", "brand", "cId", "clientId", "", "deviceDateTime", "eventType", "mId", "model", "osType", "osVersion", "", "Lpn/JQAVH;", "payload", "Lpn/Bv3FS;", "preference", "uploadTime", SFMiYa.KEY_EVENT_NAME, "netWorkType", "", "batteryPercentage", "", "latitude", "longitude", "appCount", "", "newUser", "realTime", "wakeUpTimeInterval", "uploadFrequency", "deviceId", "consent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;JLjava/lang/String;Ljava/lang/String;IDDIZZJJLjava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()J", "component6", "component7", "component8", "component9", "component10", "component11", "()Ljava/util/List;", "component12", "component13", "component14", "component15", "component16", "()I", "component17", "()D", "component18", "component19", "component20", "()Z", "component21", "component22", "component23", "component24", "component25", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;JLjava/lang/String;Ljava/lang/String;IDDIZZJJLjava/lang/String;Z)Lpn/VI3TfJlk;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAppVersion", "getBrand", "getCId", "getClientId", "J", "getDeviceDateTime", "getEventType", "getMId", "getModel", "getOsType", "getOsVersion", "Ljava/util/List;", "getPayload", "getPreference", "getUploadTime", "getEvent_name", "getNetWorkType", "I", "getBatteryPercentage", SFMiYa.DEBIT_BANK, "getLatitude", "getLongitude", "getAppCount", "Z", "getNewUser", "getRealTime", "getWakeUpTimeInterval", "getUploadFrequency", "getDeviceId", "getConsent", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SmsPayload extends IJRPaytmDataModel {

    @SerializedName("appCount")
    private final int appCount;

    @SerializedName("appVersion")
    private final String appVersion;

    @SerializedName("batteryPercentage")
    private final int batteryPercentage;

    @SerializedName("brand")
    private final String brand;

    @SerializedName("cId")
    private final String cId;

    @SerializedName("clientId")
    private final String clientId;

    @SerializedName("consent")
    private final boolean consent;

    @SerializedName("deviceDateTime")
    private final long deviceDateTime;

    @SerializedName("deviceId")
    private final String deviceId;

    @SerializedName("eventType")
    private final String eventType;

    @SerializedName(SFMiYa.KEY_EVENT_NAME)
    private final String event_name;

    @SerializedName("latitude")
    private final double latitude;

    @SerializedName("longitude")
    private final double longitude;

    @SerializedName("mId")
    private final String mId;

    @SerializedName("model")
    private final String model;

    @SerializedName("netWorkType")
    private final String netWorkType;

    @SerializedName("newUser")
    private final boolean newUser;

    @SerializedName("osType")
    private final String osType;

    @SerializedName("osVersion")
    private final String osVersion;

    @SerializedName("payload")
    private final List<JQAVH> payload;

    @SerializedName("preference")
    private final List<Preference> preference;

    @SerializedName("realTime")
    private final boolean realTime;

    @SerializedName("uploadFrequency")
    private final long uploadFrequency;

    @SerializedName("uploadTime")
    private final long uploadTime;

    @SerializedName("wakeUpTimeInterval")
    private final long wakeUpTimeInterval;

    /* JADX WARN: Multi-variable type inference failed */
    public SmsPayload(String appVersion, String brand, String cId, String clientId, long j10, String eventType, String mId, String model, String osType, String osVersion, List<? extends JQAVH> payload, List<Preference> preference, long j11, String event_name, String netWorkType, int i10, double d10, double d11, int i11, boolean z10, boolean z11, long j12, long j13, String deviceId, boolean z12) {
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(cId, "cId");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(mId, "mId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(osType, "osType");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(preference, "preference");
        Intrinsics.checkNotNullParameter(event_name, "event_name");
        Intrinsics.checkNotNullParameter(netWorkType, "netWorkType");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        this.appVersion = appVersion;
        this.brand = brand;
        this.cId = cId;
        this.clientId = clientId;
        this.deviceDateTime = j10;
        this.eventType = eventType;
        this.mId = mId;
        this.model = model;
        this.osType = osType;
        this.osVersion = osVersion;
        this.payload = payload;
        this.preference = preference;
        this.uploadTime = j11;
        this.event_name = event_name;
        this.netWorkType = netWorkType;
        this.batteryPercentage = i10;
        this.latitude = d10;
        this.longitude = d11;
        this.appCount = i11;
        this.newUser = z10;
        this.realTime = z11;
        this.wakeUpTimeInterval = j12;
        this.uploadFrequency = j13;
        this.deviceId = deviceId;
        this.consent = z12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SmsPayload copy$default(SmsPayload smsPayload, String str, String str2, String str3, String str4, long j10, String str5, String str6, String str7, String str8, String str9, List list, List list2, long j11, String str10, String str11, int i10, double d10, double d11, int i11, boolean z10, boolean z11, long j12, long j13, String str12, boolean z12, int i12, Object obj) {
        String str13 = (i12 & 1) != 0 ? smsPayload.appVersion : str;
        String str14 = (i12 & 2) != 0 ? smsPayload.brand : str2;
        String str15 = (i12 & 4) != 0 ? smsPayload.cId : str3;
        String str16 = (i12 & 8) != 0 ? smsPayload.clientId : str4;
        long j14 = (i12 & 16) != 0 ? smsPayload.deviceDateTime : j10;
        String str17 = (i12 & 32) != 0 ? smsPayload.eventType : str5;
        String str18 = (i12 & 64) != 0 ? smsPayload.mId : str6;
        String str19 = (i12 & 128) != 0 ? smsPayload.model : str7;
        String str20 = (i12 & 256) != 0 ? smsPayload.osType : str8;
        String str21 = (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? smsPayload.osVersion : str9;
        List list3 = (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? smsPayload.payload : list;
        List list4 = (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? smsPayload.preference : list2;
        String str22 = str13;
        String str23 = str14;
        long j15 = (i12 & 4096) != 0 ? smsPayload.uploadTime : j11;
        String str24 = (i12 & 8192) != 0 ? smsPayload.event_name : str10;
        long j16 = j15;
        String str25 = (i12 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? smsPayload.netWorkType : str11;
        return smsPayload.copy(str22, str23, str15, str16, j14, str17, str18, str19, str20, str21, list3, list4, j16, str24, str25, (32768 & i12) != 0 ? smsPayload.batteryPercentage : i10, (i12 & 65536) != 0 ? smsPayload.latitude : d10, (i12 & 131072) != 0 ? smsPayload.longitude : d11, (i12 & 262144) != 0 ? smsPayload.appCount : i11, (i12 & 524288) != 0 ? smsPayload.newUser : z10, (i12 & 1048576) != 0 ? smsPayload.realTime : z11, (i12 & 2097152) != 0 ? smsPayload.wakeUpTimeInterval : j12, (i12 & 4194304) != 0 ? smsPayload.uploadFrequency : j13, (i12 & 8388608) != 0 ? smsPayload.deviceId : str12, (i12 & 16777216) != 0 ? smsPayload.consent : z12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getOsVersion() {
        return this.osVersion;
    }

    public final List<JQAVH> component11() {
        return this.payload;
    }

    public final List<Preference> component12() {
        return this.preference;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final long getUploadTime() {
        return this.uploadTime;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getEvent_name() {
        return this.event_name;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getNetWorkType() {
        return this.netWorkType;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getBatteryPercentage() {
        return this.batteryPercentage;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getAppCount() {
        return this.appCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getNewUser() {
        return this.newUser;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getRealTime() {
        return this.realTime;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final long getWakeUpTimeInterval() {
        return this.wakeUpTimeInterval;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final long getUploadFrequency() {
        return this.uploadFrequency;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final boolean getConsent() {
        return this.consent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCId() {
        return this.cId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getDeviceDateTime() {
        return this.deviceDateTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMId() {
        return this.mId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOsType() {
        return this.osType;
    }

    public final SmsPayload copy(String appVersion, String brand, String cId, String clientId, long deviceDateTime, String eventType, String mId, String model, String osType, String osVersion, List<? extends JQAVH> payload, List<Preference> preference, long uploadTime, String event_name, String netWorkType, int batteryPercentage, double latitude, double longitude, int appCount, boolean newUser, boolean realTime, long wakeUpTimeInterval, long uploadFrequency, String deviceId, boolean consent) {
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(cId, "cId");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(mId, "mId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(osType, "osType");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(preference, "preference");
        Intrinsics.checkNotNullParameter(event_name, "event_name");
        Intrinsics.checkNotNullParameter(netWorkType, "netWorkType");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        return new SmsPayload(appVersion, brand, cId, clientId, deviceDateTime, eventType, mId, model, osType, osVersion, payload, preference, uploadTime, event_name, netWorkType, batteryPercentage, latitude, longitude, appCount, newUser, realTime, wakeUpTimeInterval, uploadFrequency, deviceId, consent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmsPayload)) {
            return false;
        }
        SmsPayload smsPayload = (SmsPayload) other;
        return Intrinsics.areEqual(this.appVersion, smsPayload.appVersion) && Intrinsics.areEqual(this.brand, smsPayload.brand) && Intrinsics.areEqual(this.cId, smsPayload.cId) && Intrinsics.areEqual(this.clientId, smsPayload.clientId) && this.deviceDateTime == smsPayload.deviceDateTime && Intrinsics.areEqual(this.eventType, smsPayload.eventType) && Intrinsics.areEqual(this.mId, smsPayload.mId) && Intrinsics.areEqual(this.model, smsPayload.model) && Intrinsics.areEqual(this.osType, smsPayload.osType) && Intrinsics.areEqual(this.osVersion, smsPayload.osVersion) && Intrinsics.areEqual(this.payload, smsPayload.payload) && Intrinsics.areEqual(this.preference, smsPayload.preference) && this.uploadTime == smsPayload.uploadTime && Intrinsics.areEqual(this.event_name, smsPayload.event_name) && Intrinsics.areEqual(this.netWorkType, smsPayload.netWorkType) && this.batteryPercentage == smsPayload.batteryPercentage && Double.compare(this.latitude, smsPayload.latitude) == 0 && Double.compare(this.longitude, smsPayload.longitude) == 0 && this.appCount == smsPayload.appCount && this.newUser == smsPayload.newUser && this.realTime == smsPayload.realTime && this.wakeUpTimeInterval == smsPayload.wakeUpTimeInterval && this.uploadFrequency == smsPayload.uploadFrequency && Intrinsics.areEqual(this.deviceId, smsPayload.deviceId) && this.consent == smsPayload.consent;
    }

    public final int getAppCount() {
        return this.appCount;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final int getBatteryPercentage() {
        return this.batteryPercentage;
    }

    public final String getBrand() {
        return this.brand;
    }

    public final String getCId() {
        return this.cId;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final boolean getConsent() {
        return this.consent;
    }

    public final long getDeviceDateTime() {
        return this.deviceDateTime;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final String getEvent_name() {
        return this.event_name;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final String getMId() {
        return this.mId;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getNetWorkType() {
        return this.netWorkType;
    }

    public final boolean getNewUser() {
        return this.newUser;
    }

    public final String getOsType() {
        return this.osType;
    }

    public final String getOsVersion() {
        return this.osVersion;
    }

    public final List<JQAVH> getPayload() {
        return this.payload;
    }

    public final List<Preference> getPreference() {
        return this.preference;
    }

    public final boolean getRealTime() {
        return this.realTime;
    }

    public final long getUploadFrequency() {
        return this.uploadFrequency;
    }

    public final long getUploadTime() {
        return this.uploadTime;
    }

    public final long getWakeUpTimeInterval() {
        return this.wakeUpTimeInterval;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((this.appVersion.hashCode() * 31) + this.brand.hashCode()) * 31) + this.cId.hashCode()) * 31) + this.clientId.hashCode()) * 31) + Long.hashCode(this.deviceDateTime)) * 31) + this.eventType.hashCode()) * 31) + this.mId.hashCode()) * 31) + this.model.hashCode()) * 31) + this.osType.hashCode()) * 31) + this.osVersion.hashCode()) * 31) + this.payload.hashCode()) * 31) + this.preference.hashCode()) * 31) + Long.hashCode(this.uploadTime)) * 31) + this.event_name.hashCode()) * 31) + this.netWorkType.hashCode()) * 31) + Integer.hashCode(this.batteryPercentage)) * 31) + Double.hashCode(this.latitude)) * 31) + Double.hashCode(this.longitude)) * 31) + Integer.hashCode(this.appCount)) * 31) + Boolean.hashCode(this.newUser)) * 31) + Boolean.hashCode(this.realTime)) * 31) + Long.hashCode(this.wakeUpTimeInterval)) * 31) + Long.hashCode(this.uploadFrequency)) * 31) + this.deviceId.hashCode()) * 31) + Boolean.hashCode(this.consent);
    }

    public String toString() {
        return "SmsPayload(appVersion=" + this.appVersion + ", brand=" + this.brand + ", cId=" + this.cId + ", clientId=" + this.clientId + ", deviceDateTime=" + this.deviceDateTime + ", eventType=" + this.eventType + ", mId=" + this.mId + ", model=" + this.model + ", osType=" + this.osType + ", osVersion=" + this.osVersion + ", payload=" + this.payload + ", preference=" + this.preference + ", uploadTime=" + this.uploadTime + ", event_name=" + this.event_name + ", netWorkType=" + this.netWorkType + ", batteryPercentage=" + this.batteryPercentage + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", appCount=" + this.appCount + ", newUser=" + this.newUser + ", realTime=" + this.realTime + ", wakeUpTimeInterval=" + this.wakeUpTimeInterval + ", uploadFrequency=" + this.uploadFrequency + ", deviceId=" + this.deviceId + ", consent=" + this.consent + ")";
    }
}
