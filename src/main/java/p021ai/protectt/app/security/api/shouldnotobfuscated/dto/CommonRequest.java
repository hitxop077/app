package p021ai.protectt.app.security.api.shouldnotobfuscated.dto;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AnalyticsData;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ClientInfo;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.InstalledAppMetaData;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.SessionDetails;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 Ç\u00012\u00020\u0001:\u0002Ç\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0005¢\u0006\u0002\u0010\u0005J\t\u0010Ã\u0001\u001a\u00020%H\u0016J\u001b\u0010Ä\u0001\u001a\u00030Å\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0007\u0010Æ\u0001\u001a\u00020%H\u0016R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R \u0010\u0018\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011R \u0010\u001b\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R \u0010\u001e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u0011R\u001e\u0010!\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010\u0011R\u001e\u0010$\u001a\u00020%8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R \u0010*\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u000f\"\u0004\b,\u0010\u0011R\u001e\u0010-\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u000f\"\u0004\b/\u0010\u0011R \u00100\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u000f\"\u0004\b2\u0010\u0011R\u001e\u00103\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u000f\"\u0004\b5\u0010\u0011R \u00106\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u000f\"\u0004\b8\u0010\u0011R\u001e\u00109\u001a\u00020%8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010'\"\u0004\b;\u0010)R \u0010<\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR \u0010B\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u000f\"\u0004\bD\u0010\u0011R\u001e\u0010E\u001a\u00020%8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010'\"\u0004\bG\u0010)R \u0010H\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR \u0010N\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\u000f\"\u0004\bP\u0010\u0011R \u0010Q\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010\u000f\"\u0004\bS\u0010\u0011R \u0010T\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010\u000f\"\u0004\bV\u0010\u0011R\u001e\u0010W\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010\u000f\"\u0004\bY\u0010\u0011R\u001e\u0010Z\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\u000f\"\u0004\b\\\u0010\u0011R \u0010]\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010\u000f\"\u0004\b_\u0010\u0011R \u0010`\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010\u000f\"\u0004\bb\u0010\u0011R\u001e\u0010c\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010\u000f\"\u0004\be\u0010\u0011R&\u0010f\u001a\n\u0012\u0004\u0012\u00020h\u0018\u00010g8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR \u0010m\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010\u000f\"\u0004\bo\u0010\u0011R \u0010p\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010\u000f\"\u0004\br\u0010\u0011R \u0010s\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010\u000f\"\u0004\bu\u0010\u0011R\u001e\u0010v\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010\u000f\"\u0004\bx\u0010\u0011R \u0010y\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010\u000f\"\u0004\b{\u0010\u0011R \u0010|\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b}\u0010\u000f\"\u0004\b~\u0010\u0011R\"\u0010\u007f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u0010\u000f\"\u0005\b\u0081\u0001\u0010\u0011R*\u0010\u0082\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0083\u0001\u0018\u00010g8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u0010j\"\u0005\b\u0085\u0001\u0010lR#\u0010\u0086\u0001\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0001\u0010\u000f\"\u0005\b\u0088\u0001\u0010\u0011R!\u0010\u0089\u0001\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0001\u0010\u000f\"\u0005\b\u008b\u0001\u0010\u0011R!\u0010\u008c\u0001\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008d\u0001\u0010\u000f\"\u0005\b\u008e\u0001\u0010\u0011R&\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R#\u0010\u0095\u0001\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0001\u0010\u000f\"\u0005\b\u0097\u0001\u0010\u0011R*\u0010\u0098\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0099\u0001\u0018\u00010g8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009a\u0001\u0010j\"\u0005\b\u009b\u0001\u0010lR&\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R!\u0010¡\u0001\u001a\u00020%8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¢\u0001\u0010'\"\u0005\b£\u0001\u0010)R&\u0010¤\u0001\u001a\u0005\u0018\u00010¥\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R!\u0010ª\u0001\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b«\u0001\u0010\u000f\"\u0005\b¬\u0001\u0010\u0011R#\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b®\u0001\u0010\u000f\"\u0005\b¯\u0001\u0010\u0011R&\u0010°\u0001\u001a\u0005\u0018\u00010±\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R*\u0010¶\u0001\u001a\u000b\u0012\u0005\u0012\u00030·\u0001\u0018\u00010g8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¸\u0001\u0010j\"\u0005\b¹\u0001\u0010lR!\u0010º\u0001\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b»\u0001\u0010\u000f\"\u0005\b¼\u0001\u0010\u0011R!\u0010½\u0001\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¾\u0001\u0010\u000f\"\u0005\b¿\u0001\u0010\u0011R#\u0010À\u0001\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÁ\u0001\u0010\u000f\"\u0005\bÂ\u0001\u0010\u0011¨\u0006È\u0001"}, d2 = {"Lai/protectt/app/security/api/shouldnotobfuscated/dto/CommonRequest;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "()V", "JwtRequest", "Lai/protectt/app/security/api/shouldnotobfuscated/dto/JTokenRequest;", "getJwtRequest", "()Lai/protectt/app/security/api/shouldnotobfuscated/dto/JTokenRequest;", "setJwtRequest", "(Lai/protectt/app/security/api/shouldnotobfuscated/dto/JTokenRequest;)V", "actionType", "", "getActionType", "()Ljava/lang/String;", "setActionType", "(Ljava/lang/String;)V", "analyticsData", "Lai/protectt/app/security/shouldnotobfuscated/dto/AnalyticsData;", "getAnalyticsData", "()Lai/protectt/app/security/shouldnotobfuscated/dto/AnalyticsData;", "setAnalyticsData", "(Lai/protectt/app/security/shouldnotobfuscated/dto/AnalyticsData;)V", "androidId", "getAndroidId", "setAndroidId", "appId", "getAppId", "setAppId", "appName", "getAppName", "setAppName", "appVersion", "getAppVersion", "setAppVersion", "appVersionCode", "", "getAppVersionCode", "()I", "setAppVersionCode", "(I)V", "appVersionName", "getAppVersionName", "setAppVersionName", "architecture", "getArchitecture", "setArchitecture", "bluetoothMac", "getBluetoothMac", "setBluetoothMac", "buildTime", "getBuildTime", "setBuildTime", "capabaility", "getCapabaility", "setCapabaility", "channelId", "getChannelId", "setChannelId", "clientInfoHandshake", "Lai/protectt/app/security/shouldnotobfuscated/dto/ClientInfo;", "getClientInfoHandshake", "()Lai/protectt/app/security/shouldnotobfuscated/dto/ClientInfo;", "setClientInfoHandshake", "(Lai/protectt/app/security/shouldnotobfuscated/dto/ClientInfo;)V", "clientType", "getClientType", "setClientType", "custId", "getCustId", "setCustId", "deviceDetails", "Lai/protectt/app/security/api/shouldnotobfuscated/dto/DeviceDetails;", "getDeviceDetails", "()Lai/protectt/app/security/api/shouldnotobfuscated/dto/DeviceDetails;", "setDeviceDetails", "(Lai/protectt/app/security/api/shouldnotobfuscated/dto/DeviceDetails;)V", "deviceId", "getDeviceId", "setDeviceId", "deviceType", "getDeviceType", "setDeviceType", "geoCode", "getGeoCode", "setGeoCode", "harmfulListLastRuleModify", "getHarmfulListLastRuleModify", "setHarmfulListLastRuleModify", "hashTrust", "getHashTrust", "setHashTrust", "imeiOne", "getImeiOne", "setImeiOne", "imeiTwo", "getImeiTwo", "setImeiTwo", "installationDetails", "getInstallationDetails", "setInstallationDetails", "installedApps", "", "Lai/protectt/app/security/shouldnotobfuscated/dto/InstalledAppMetaData;", "getInstalledApps", "()Ljava/util/List;", "setInstalledApps", "(Ljava/util/List;)V", "intentUrl", "getIntentUrl", "setIntentUrl", ContactsConstant.IP, "getIp", "setIp", "jwsSafetynetResponse", "getJwsSafetynetResponse", "setJwsSafetynetResponse", "lastCommit", "getLastCommit", "setLastCommit", "lastRuleModify", "getLastRuleModify", "setLastRuleModify", "lastRuleModifyMobReq", "getLastRuleModifyMobReq", "setLastRuleModifyMobReq", "location", "getLocation", "setLocation", "mobileSessionDetails", "Lai/protectt/app/security/shouldnotobfuscated/dto/SessionDetails;", "getMobileSessionDetails", "setMobileSessionDetails", "os", "getOs", "setOs", "paramId", "getParamId", "setParamId", "props", "getProps", "setProps", "requestInfo", "Lai/protectt/app/security/api/shouldnotobfuscated/dto/RequestInfo;", "getRequestInfo", "()Lai/protectt/app/security/api/shouldnotobfuscated/dto/RequestInfo;", "setRequestInfo", "(Lai/protectt/app/security/api/shouldnotobfuscated/dto/RequestInfo;)V", "requestType", "getRequestType", "setRequestType", "ruleConfigDTO", "Lai/protectt/app/security/shouldnotobfuscated/dto/Rule;", "getRuleConfigDTO", "setRuleConfigDTO", "ruleInfo", "getRuleInfo", "()Lai/protectt/app/security/shouldnotobfuscated/dto/Rule;", "setRuleInfo", "(Lai/protectt/app/security/shouldnotobfuscated/dto/Rule;)V", "rulechain", "getRulechain", "setRulechain", "safetyNetDTO", "Lai/protectt/app/security/api/shouldnotobfuscated/dto/PlayIntegrityDTO;", "getSafetyNetDTO", "()Lai/protectt/app/security/api/shouldnotobfuscated/dto/PlayIntegrityDTO;", "setSafetyNetDTO", "(Lai/protectt/app/security/api/shouldnotobfuscated/dto/PlayIntegrityDTO;)V", "sdkVersion", "getSdkVersion", "setSdkVersion", "serverToken", "getServerToken", "setServerToken", "signalDto", "Lai/protectt/app/security/api/shouldnotobfuscated/dto/SignalDto;", "getSignalDto", "()Lai/protectt/app/security/api/shouldnotobfuscated/dto/SignalDto;", "setSignalDto", "(Lai/protectt/app/security/api/shouldnotobfuscated/dto/SignalDto;)V", "systemAppInfoList", "Lai/protectt/app/security/api/shouldnotobfuscated/dto/SystemAppInfo;", "getSystemAppInfoList", "setSystemAppInfoList", "testTrust", "getTestTrust", "setTestTrust", "vbsFlag", "getVbsFlag", "setVbsFlag", "wifiMac", "getWifiMac", "setWifiMac", "describeContents", "writeToParcel", "", "flags", "CREATOR", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CommonRequest implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("jwtRequest")
    private JTokenRequest JwtRequest;

    @SerializedName("action_type")
    private String actionType;

    @SerializedName("analyticsData")
    private AnalyticsData analyticsData;

    @SerializedName("androidId")
    @Expose
    private String androidId;

    @SerializedName("appId")
    private String appId;

    @SerializedName(CJRConstants.APP)
    @Expose
    private String appName;

    @SerializedName("appVersion")
    private String appVersion;

    @SerializedName("versionCode")
    private int appVersionCode;

    @SerializedName("appVersionName")
    private String appVersionName;

    @SerializedName("architecture")
    private String architecture;

    @SerializedName("bluetoothMac")
    @Expose
    private String bluetoothMac;

    @SerializedName("buildTime")
    private String buildTime;

    @SerializedName("capability")
    private String capabaility;

    @SerializedName("channelId")
    private int channelId;

    @SerializedName("clientInfo")
    private ClientInfo clientInfoHandshake;

    @SerializedName("clientType")
    private String clientType;

    @SerializedName("custId")
    private int custId;

    @SerializedName("deviceInfo")
    private DeviceDetails deviceDetails;

    @SerializedName("dId")
    @Expose
    private String deviceId;

    @SerializedName("deviceType")
    @Expose
    private String deviceType;

    @SerializedName("geocode")
    @Expose
    private String geoCode;

    @SerializedName("harmfulListLastRuleModify")
    private String harmfulListLastRuleModify;

    @SerializedName("hashTrust")
    private String hashTrust;

    @SerializedName("imeiOne")
    private String imeiOne;

    @SerializedName("imeiTwo")
    private String imeiTwo;

    @SerializedName("installationDetails")
    private String installationDetails;

    @SerializedName("installedApps")
    private List<InstalledAppMetaData> installedApps;

    @SerializedName("intent_url")
    private String intentUrl;

    @SerializedName(ContactsConstant.IP)
    @Expose
    private String ip;

    @SerializedName("device_digest_message")
    private String jwsSafetynetResponse;

    @SerializedName("lastCommit")
    private String lastCommit;

    @SerializedName("lastRuleModify")
    private String lastRuleModify;

    @SerializedName("lastRuleModifyMobReq")
    private String lastRuleModifyMobReq;

    @SerializedName("location")
    @Expose
    private String location;

    @SerializedName("mobileSessionDtls")
    private List<SessionDetails> mobileSessionDetails;

    @SerializedName("os")
    @Expose
    private String os;

    @SerializedName("paramId")
    private String paramId;

    @SerializedName("props")
    private String props;

    @SerializedName("requestInfo")
    private RequestInfo requestInfo;

    @SerializedName("requestType")
    private String requestType;

    @SerializedName("ruleConfigDTO")
    private List<Rule> ruleConfigDTO;

    @SerializedName("ruleInfo")
    private Rule ruleInfo;

    @SerializedName("rulechain")
    private int rulechain;

    @SerializedName("safetyNetDTO")
    private PlayIntegrityDTO safetyNetDTO;

    @SerializedName("sdkVersion")
    private String sdkVersion;

    @SerializedName("server_token")
    private String serverToken;

    @SerializedName("signalDto")
    private SignalDto signalDto;

    @SerializedName("applist")
    private List<SystemAppInfo> systemAppInfoList;

    @SerializedName("testTrust")
    private String testTrust;

    @SerializedName("vbsFlag")
    private String vbsFlag;

    @SerializedName("wifiMac")
    @Expose
    private String wifiMac;

    /* JADX INFO: renamed from: ai.protectt.app.security.api.shouldnotobfuscated.dto.CommonRequest$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lai/protectt/app/security/api/shouldnotobfuscated/dto/CommonRequest$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lai/protectt/app/security/api/shouldnotobfuscated/dto/CommonRequest;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lai/protectt/app/security/api/shouldnotobfuscated/dto/CommonRequest;", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<CommonRequest> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CommonRequest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CommonRequest(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CommonRequest[] newArray(int size) {
            return new CommonRequest[size];
        }
    }

    public CommonRequest() {
        this.lastCommit = "";
        this.buildTime = "";
        this.sdkVersion = "";
        this.hashTrust = "";
        this.installationDetails = "";
        this.appVersion = "";
        this.architecture = "";
        this.testTrust = "";
        this.vbsFlag = "";
        this.props = "";
        this.paramId = "0";
        this.harmfulListLastRuleModify = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    public final String getAndroidId() {
        return this.androidId;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final int getAppVersionCode() {
        return this.appVersionCode;
    }

    public final String getAppVersionName() {
        return this.appVersionName;
    }

    public final String getArchitecture() {
        return this.architecture;
    }

    public final String getBluetoothMac() {
        return this.bluetoothMac;
    }

    public final String getBuildTime() {
        return this.buildTime;
    }

    public final String getCapabaility() {
        return this.capabaility;
    }

    public final int getChannelId() {
        return this.channelId;
    }

    public final ClientInfo getClientInfoHandshake() {
        return this.clientInfoHandshake;
    }

    public final String getClientType() {
        return this.clientType;
    }

    public final int getCustId() {
        return this.custId;
    }

    public final DeviceDetails getDeviceDetails() {
        return this.deviceDetails;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDeviceType() {
        return this.deviceType;
    }

    public final String getGeoCode() {
        return this.geoCode;
    }

    public final String getHarmfulListLastRuleModify() {
        return this.harmfulListLastRuleModify;
    }

    public final String getHashTrust() {
        return this.hashTrust;
    }

    public final String getImeiOne() {
        return this.imeiOne;
    }

    public final String getImeiTwo() {
        return this.imeiTwo;
    }

    public final String getInstallationDetails() {
        return this.installationDetails;
    }

    public final List<InstalledAppMetaData> getInstalledApps() {
        return this.installedApps;
    }

    public final String getIntentUrl() {
        return this.intentUrl;
    }

    public final String getIp() {
        return this.ip;
    }

    public final String getJwsSafetynetResponse() {
        return this.jwsSafetynetResponse;
    }

    public final JTokenRequest getJwtRequest() {
        return this.JwtRequest;
    }

    public final String getLastCommit() {
        return this.lastCommit;
    }

    public final String getLastRuleModify() {
        return this.lastRuleModify;
    }

    public final String getLastRuleModifyMobReq() {
        return this.lastRuleModifyMobReq;
    }

    public final String getLocation() {
        return this.location;
    }

    public final List<SessionDetails> getMobileSessionDetails() {
        return this.mobileSessionDetails;
    }

    public final String getOs() {
        return this.os;
    }

    public final String getParamId() {
        return this.paramId;
    }

    public final String getProps() {
        return this.props;
    }

    public final RequestInfo getRequestInfo() {
        return this.requestInfo;
    }

    public final String getRequestType() {
        return this.requestType;
    }

    public final List<Rule> getRuleConfigDTO() {
        return this.ruleConfigDTO;
    }

    public final Rule getRuleInfo() {
        return this.ruleInfo;
    }

    public final int getRulechain() {
        return this.rulechain;
    }

    public final PlayIntegrityDTO getSafetyNetDTO() {
        return this.safetyNetDTO;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final String getServerToken() {
        return this.serverToken;
    }

    public final SignalDto getSignalDto() {
        return this.signalDto;
    }

    public final List<SystemAppInfo> getSystemAppInfoList() {
        return this.systemAppInfoList;
    }

    public final String getTestTrust() {
        return this.testTrust;
    }

    public final String getVbsFlag() {
        return this.vbsFlag;
    }

    public final String getWifiMac() {
        return this.wifiMac;
    }

    public final void setActionType(String str) {
        this.actionType = str;
    }

    public final void setAnalyticsData(AnalyticsData analyticsData) {
        this.analyticsData = analyticsData;
    }

    public final void setAndroidId(String str) {
        this.androidId = str;
    }

    public final void setAppId(String str) {
        this.appId = str;
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setAppVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appVersion = str;
    }

    public final void setAppVersionCode(int i10) {
        this.appVersionCode = i10;
    }

    public final void setAppVersionName(String str) {
        this.appVersionName = str;
    }

    public final void setArchitecture(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.architecture = str;
    }

    public final void setBluetoothMac(String str) {
        this.bluetoothMac = str;
    }

    public final void setBuildTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.buildTime = str;
    }

    public final void setCapabaility(String str) {
        this.capabaility = str;
    }

    public final void setChannelId(int i10) {
        this.channelId = i10;
    }

    public final void setClientInfoHandshake(ClientInfo clientInfo) {
        this.clientInfoHandshake = clientInfo;
    }

    public final void setClientType(String str) {
        this.clientType = str;
    }

    public final void setCustId(int i10) {
        this.custId = i10;
    }

    public final void setDeviceDetails(DeviceDetails deviceDetails) {
        this.deviceDetails = deviceDetails;
    }

    public final void setDeviceId(String str) {
        this.deviceId = str;
    }

    public final void setDeviceType(String str) {
        this.deviceType = str;
    }

    public final void setGeoCode(String str) {
        this.geoCode = str;
    }

    public final void setHarmfulListLastRuleModify(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.harmfulListLastRuleModify = str;
    }

    public final void setHashTrust(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hashTrust = str;
    }

    public final void setImeiOne(String str) {
        this.imeiOne = str;
    }

    public final void setImeiTwo(String str) {
        this.imeiTwo = str;
    }

    public final void setInstallationDetails(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.installationDetails = str;
    }

    public final void setInstalledApps(List<InstalledAppMetaData> list) {
        this.installedApps = list;
    }

    public final void setIntentUrl(String str) {
        this.intentUrl = str;
    }

    public final void setIp(String str) {
        this.ip = str;
    }

    public final void setJwsSafetynetResponse(String str) {
        this.jwsSafetynetResponse = str;
    }

    public final void setJwtRequest(JTokenRequest jTokenRequest) {
        this.JwtRequest = jTokenRequest;
    }

    public final void setLastCommit(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastCommit = str;
    }

    public final void setLastRuleModify(String str) {
        this.lastRuleModify = str;
    }

    public final void setLastRuleModifyMobReq(String str) {
        this.lastRuleModifyMobReq = str;
    }

    public final void setLocation(String str) {
        this.location = str;
    }

    public final void setMobileSessionDetails(List<SessionDetails> list) {
        this.mobileSessionDetails = list;
    }

    public final void setOs(String str) {
        this.os = str;
    }

    public final void setParamId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.paramId = str;
    }

    public final void setProps(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.props = str;
    }

    public final void setRequestInfo(RequestInfo requestInfo) {
        this.requestInfo = requestInfo;
    }

    public final void setRequestType(String str) {
        this.requestType = str;
    }

    public final void setRuleConfigDTO(List<Rule> list) {
        this.ruleConfigDTO = list;
    }

    public final void setRuleInfo(Rule rule) {
        this.ruleInfo = rule;
    }

    public final void setRulechain(int i10) {
        this.rulechain = i10;
    }

    public final void setSafetyNetDTO(PlayIntegrityDTO playIntegrityDTO) {
        this.safetyNetDTO = playIntegrityDTO;
    }

    public final void setSdkVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sdkVersion = str;
    }

    public final void setServerToken(String str) {
        this.serverToken = str;
    }

    public final void setSignalDto(SignalDto signalDto) {
        this.signalDto = signalDto;
    }

    public final void setSystemAppInfoList(List<SystemAppInfo> list) {
        this.systemAppInfoList = list;
    }

    public final void setTestTrust(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.testTrust = str;
    }

    public final void setVbsFlag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vbsFlag = str;
    }

    public final void setWifiMac(String str) {
        this.wifiMac = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeParcelable(this.clientInfoHandshake, flags);
        parcel.writeParcelable(this.requestInfo, flags);
        parcel.writeParcelable(this.deviceDetails, flags);
        parcel.writeTypedList(this.systemAppInfoList);
        parcel.writeTypedList(this.ruleConfigDTO);
        parcel.writeString(this.requestType);
        parcel.writeString(this.jwsSafetynetResponse);
        parcel.writeInt(this.appVersionCode);
        parcel.writeInt(this.custId);
        parcel.writeString(this.serverToken);
        parcel.writeString(this.imeiOne);
        parcel.writeString(this.imeiTwo);
        parcel.writeString(this.capabaility);
        parcel.writeString(this.appId);
        parcel.writeString(this.clientType);
        parcel.writeString(this.appVersionName);
        parcel.writeString(this.deviceId);
        parcel.writeString(this.geoCode);
        parcel.writeString(this.location);
        parcel.writeString(this.ip);
        parcel.writeString(this.os);
        parcel.writeString(this.deviceType);
        parcel.writeString(this.appName);
        parcel.writeString(this.androidId);
        parcel.writeString(this.bluetoothMac);
        parcel.writeString(this.wifiMac);
        parcel.writeString(this.actionType);
        parcel.writeString(this.intentUrl);
        parcel.writeString(this.lastRuleModify);
        parcel.writeString(this.lastRuleModifyMobReq);
        parcel.writeInt(this.channelId);
        parcel.writeString(this.lastCommit);
        parcel.writeString(this.buildTime);
        parcel.writeString(this.sdkVersion);
        parcel.writeString(this.hashTrust);
        parcel.writeString(this.appVersion);
        parcel.writeString(this.architecture);
        parcel.writeString(this.testTrust);
        parcel.writeString(this.vbsFlag);
        parcel.writeString(this.props);
        parcel.writeString(this.paramId);
        parcel.writeString(this.harmfulListLastRuleModify);
        parcel.writeParcelable(this.analyticsData, flags);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommonRequest(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.clientInfoHandshake = (ClientInfo) parcel.readParcelable(ClientInfo.class.getClassLoader());
        this.requestInfo = (RequestInfo) parcel.readParcelable(RequestInfo.class.getClassLoader());
        this.deviceDetails = (DeviceDetails) parcel.readParcelable(DeviceDetails.class.getClassLoader());
        this.systemAppInfoList = parcel.createTypedArrayList(SystemAppInfo.INSTANCE);
        this.ruleConfigDTO = parcel.createTypedArrayList(Rule.INSTANCE);
        this.requestType = parcel.readString();
        this.jwsSafetynetResponse = parcel.readString();
        this.appVersionCode = parcel.readInt();
        this.custId = parcel.readInt();
        this.serverToken = parcel.readString();
        this.imeiOne = parcel.readString();
        this.imeiTwo = parcel.readString();
        this.capabaility = parcel.readString();
        this.appId = parcel.readString();
        this.clientType = parcel.readString();
        this.appVersionName = parcel.readString();
        this.deviceId = parcel.readString();
        this.geoCode = parcel.readString();
        this.location = parcel.readString();
        this.ip = parcel.readString();
        this.os = parcel.readString();
        this.deviceType = parcel.readString();
        this.appName = parcel.readString();
        this.androidId = parcel.readString();
        this.bluetoothMac = parcel.readString();
        this.wifiMac = parcel.readString();
        this.actionType = parcel.readString();
        this.intentUrl = parcel.readString();
        this.channelId = parcel.readInt();
        String string = parcel.readString();
        Intrinsics.checkNotNull(string);
        this.lastCommit = string;
        String string2 = parcel.readString();
        Intrinsics.checkNotNull(string2);
        this.buildTime = string2;
        String string3 = parcel.readString();
        Intrinsics.checkNotNull(string3);
        this.sdkVersion = string3;
        String string4 = parcel.readString();
        Intrinsics.checkNotNull(string4);
        this.hashTrust = string4;
        String string5 = parcel.readString();
        Intrinsics.checkNotNull(string5);
        this.appVersion = string5;
        String string6 = parcel.readString();
        Intrinsics.checkNotNull(string6);
        this.architecture = string6;
        String string7 = parcel.readString();
        Intrinsics.checkNotNull(string7);
        this.testTrust = string7;
        String string8 = parcel.readString();
        Intrinsics.checkNotNull(string8);
        this.vbsFlag = string8;
        String string9 = parcel.readString();
        Intrinsics.checkNotNull(string9);
        this.props = string9;
        String string10 = parcel.readString();
        Intrinsics.checkNotNull(string10);
        this.paramId = string10;
        String string11 = parcel.readString();
        Intrinsics.checkNotNull(string11);
        this.harmfulListLastRuleModify = string11;
        this.analyticsData = (AnalyticsData) parcel.readParcelable(AnalyticsData.class.getClassLoader());
    }
}
