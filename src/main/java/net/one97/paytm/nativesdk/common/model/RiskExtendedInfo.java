package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import easypay.manager.Constants;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\bC\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0007\"\u0004\b#\u0010\tR\u001c\u0010$\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0007\"\u0004\b&\u0010\tR\u001c\u0010'\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0007\"\u0004\b)\u0010\tR \u0010*\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0007\"\u0004\b,\u0010\tR\u001c\u0010-\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0007\"\u0004\b/\u0010\tR\u001c\u00100\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0007\"\u0004\b2\u0010\tR\u001c\u00103\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0007\"\u0004\b5\u0010\tR\u001c\u00106\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0007\"\u0004\b8\u0010\tR\u001c\u00109\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0007\"\u0004\b;\u0010\tR\u001c\u0010<\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0007\"\u0004\b>\u0010\tR\u001c\u0010?\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u0007\"\u0004\bA\u0010\tR\u001c\u0010B\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0007\"\u0004\bD\u0010\tR\u001c\u0010E\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u0007\"\u0004\bG\u0010\tR\u001c\u0010H\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\u0007\"\u0004\bJ\u0010\tR\u001c\u0010K\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\u0007\"\u0004\bM\u0010\tR\u001c\u0010N\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\u0007\"\u0004\bP\u0010\tR\u001e\u0010Q\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u0010\n\u0002\u0010V\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001c\u0010W\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010\u0007\"\u0004\bY\u0010\tR\u001c\u0010Z\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\u0007\"\u0004\b\\\u0010\tR \u0010]\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010\u0007\"\u0004\b_\u0010\t¨\u0006`"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/RiskExtendedInfo;", "", "<init>", "()V", Constants.RISK_TERMINAL_TYPE, "", "getTerminalType", "()Ljava/lang/String;", "setTerminalType", "(Ljava/lang/String;)V", PayUtility.PLATFORM, "getPlatform", "setPlatform", "userLBSLatitude", "getUserLBSLatitude", "setUserLBSLatitude", "userLBSLongitude", "getUserLBSLongitude", "setUserLBSLongitude", "appVersion", "getAppVersion", "setAppVersion", "language", "getLanguage", SFMiYa.EXTRA_SET_LANGUAGE, "deviceModel", "getDeviceModel", "setDeviceModel", "isRooted", "", "()Z", "setRooted", "(Z)V", "timeZone", "getTimeZone", "setTimeZone", "screenResolution", "getScreenResolution", "setScreenResolution", "routerMac", "getRouterMac", "setRouterMac", "iccidNumber", "getIccidNumber", "setIccidNumber", "osType", "getOsType", "setOsType", "gender", "getGender", "setGender", "osVersion", "getOsVersion", "setOsVersion", "deviceType", "getDeviceType", "setDeviceType", "businessFlow", "getBusinessFlow", "setBusinessFlow", "deviceManufacturer", "getDeviceManufacturer", "setDeviceManufacturer", "deviceId", "getDeviceId", "setDeviceId", "versionCode", "getVersionCode", "setVersionCode", "operationType", "getOperationType", "setOperationType", "requestType", "getRequestType", "setRequestType", "channelId", "getChannelId", "setChannelId", "hybridPlatform", "getHybridPlatform", "setHybridPlatform", "playstore", "getPlaystore", "()Ljava/lang/Boolean;", "setPlaystore", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "networkType", "getNetworkType", "setNetworkType", "simSubscriptionId", "getSimSubscriptionId", "setSimSubscriptionId", "xdebstatus", "getXdebstatus", "setXdebstatus", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RiskExtendedInfo {
    public static final int $stable = 8;
    private String appVersion;
    private String businessFlow;
    private String channelId;
    private String deviceId;
    private String deviceManufacturer;
    private String deviceModel;
    private String deviceType;
    private String gender;
    private String hybridPlatform;

    @SerializedName("ICCIDNumber")
    private String iccidNumber;
    private boolean isRooted;
    private String language;
    private String networkType;
    private String operationType;
    private String osType;
    private String osVersion;
    private String platform;
    private Boolean playstore;
    private String requestType;
    private String routerMac;
    private String screenResolution;
    private String simSubscriptionId;
    private String terminalType;
    private String timeZone;
    private String userLBSLatitude;
    private String userLBSLongitude;
    private String versionCode;

    @SerializedName("x-deb-status")
    private String xdebstatus;

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getBusinessFlow() {
        return this.businessFlow;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDeviceManufacturer() {
        return this.deviceManufacturer;
    }

    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final String getDeviceType() {
        return this.deviceType;
    }

    public final String getGender() {
        return this.gender;
    }

    public final String getHybridPlatform() {
        return this.hybridPlatform;
    }

    public final String getIccidNumber() {
        return this.iccidNumber;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getNetworkType() {
        return this.networkType;
    }

    public final String getOperationType() {
        return this.operationType;
    }

    public final String getOsType() {
        return this.osType;
    }

    public final String getOsVersion() {
        return this.osVersion;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final Boolean getPlaystore() {
        return this.playstore;
    }

    public final String getRequestType() {
        return this.requestType;
    }

    public final String getRouterMac() {
        return this.routerMac;
    }

    public final String getScreenResolution() {
        return this.screenResolution;
    }

    public final String getSimSubscriptionId() {
        return this.simSubscriptionId;
    }

    public final String getTerminalType() {
        return this.terminalType;
    }

    public final String getTimeZone() {
        return this.timeZone;
    }

    public final String getUserLBSLatitude() {
        return this.userLBSLatitude;
    }

    public final String getUserLBSLongitude() {
        return this.userLBSLongitude;
    }

    public final String getVersionCode() {
        return this.versionCode;
    }

    public final String getXdebstatus() {
        return this.xdebstatus;
    }

    /* JADX INFO: renamed from: isRooted, reason: from getter */
    public final boolean getIsRooted() {
        return this.isRooted;
    }

    public final void setAppVersion(String str) {
        this.appVersion = str;
    }

    public final void setBusinessFlow(String str) {
        this.businessFlow = str;
    }

    public final void setChannelId(String str) {
        this.channelId = str;
    }

    public final void setDeviceId(String str) {
        this.deviceId = str;
    }

    public final void setDeviceManufacturer(String str) {
        this.deviceManufacturer = str;
    }

    public final void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public final void setDeviceType(String str) {
        this.deviceType = str;
    }

    public final void setGender(String str) {
        this.gender = str;
    }

    public final void setHybridPlatform(String str) {
        this.hybridPlatform = str;
    }

    public final void setIccidNumber(String str) {
        this.iccidNumber = str;
    }

    public final void setLanguage(String str) {
        this.language = str;
    }

    public final void setNetworkType(String str) {
        this.networkType = str;
    }

    public final void setOperationType(String str) {
        this.operationType = str;
    }

    public final void setOsType(String str) {
        this.osType = str;
    }

    public final void setOsVersion(String str) {
        this.osVersion = str;
    }

    public final void setPlatform(String str) {
        this.platform = str;
    }

    public final void setPlaystore(Boolean bool) {
        this.playstore = bool;
    }

    public final void setRequestType(String str) {
        this.requestType = str;
    }

    public final void setRooted(boolean z10) {
        this.isRooted = z10;
    }

    public final void setRouterMac(String str) {
        this.routerMac = str;
    }

    public final void setScreenResolution(String str) {
        this.screenResolution = str;
    }

    public final void setSimSubscriptionId(String str) {
        this.simSubscriptionId = str;
    }

    public final void setTerminalType(String str) {
        this.terminalType = str;
    }

    public final void setTimeZone(String str) {
        this.timeZone = str;
    }

    public final void setUserLBSLatitude(String str) {
        this.userLBSLatitude = str;
    }

    public final void setUserLBSLongitude(String str) {
        this.userLBSLongitude = str;
    }

    public final void setVersionCode(String str) {
        this.versionCode = str;
    }

    public final void setXdebstatus(String str) {
        this.xdebstatus = str;
    }
}
