package p021ai.protectt.app.security.api.shouldnotobfuscated.dto;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b;\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 K2\u00020\u0001:\u0001KB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010G\u001a\u00020\rH\u0016J\u0018\u0010H\u001a\u00020I2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010J\u001a\u00020\rH\u0016R \u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0007R\"\u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\u0007R \u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\n\"\u0004\b\u0018\u0010\u0007R \u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\u0007R \u0010\u001c\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\u0007R \u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\n\"\u0004\b!\u0010\u0007R \u0010\"\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\n\"\u0004\b$\u0010\u0007R \u0010%\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\n\"\u0004\b'\u0010\u0007R \u0010(\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\n\"\u0004\b*\u0010\u0007R \u0010+\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\n\"\u0004\b-\u0010\u0007R \u0010.\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\n\"\u0004\b0\u0010\u0007R \u00101\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\n\"\u0004\b3\u0010\u0007R \u00104\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\n\"\u0004\b6\u0010\u0007R \u00107\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\n\"\u0004\b9\u0010\u0007R \u0010:\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\n\"\u0004\b<\u0010\u0007R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\nR \u0010>\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\n\"\u0004\b@\u0010\u0007R \u0010A\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\n\"\u0004\bC\u0010\u0007R \u0010D\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\n\"\u0004\bF\u0010\u0007¨\u0006L"}, d2 = {"Lai/protectt/app/security/api/shouldnotobfuscated/dto/DeviceDetails;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "sdkVersionIdentifier", "", "(Ljava/lang/String;)V", "appGenId", "getAppGenId", "()Ljava/lang/String;", "setAppGenId", "appVersionCode", "", "getAppVersionCode", "()Ljava/lang/Integer;", "setAppVersionCode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "buildDateTime", "getBuildDateTime", "setBuildDateTime", "checkSum", "getCheckSum", "setCheckSum", "connectedNetWork", "getConnectedNetWork", "setConnectedNetWork", "deviceId", "getDeviceId", "setDeviceId", "deviceModel", "getDeviceModel", "setDeviceModel", "deviceSig", "getDeviceSig", "setDeviceSig", "deviceType", "getDeviceType", "setDeviceType", "geoCode", "getGeoCode", "setGeoCode", "os", "getOs", "setOs", "osCategory", "getOsCategory", "setOsCategory", "osVersion", "getOsVersion", "setOsVersion", "pbid", "getPbid", "setPbid", "rootStatus", "getRootStatus", "setRootStatus", "sdkVersionCode", "getSdkVersionCode", "setSdkVersionCode", "getSdkVersionIdentifier", "storedDeviceID", "getStoredDeviceID", "setStoredDeviceID", "trust", "getTrust", "setTrust", "wifiMac", "getWifiMac", "setWifiMac", "describeContents", "writeToParcel", "", "flags", "CREATOR", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DeviceDetails implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("appGenId")
    private String appGenId;

    @SerializedName("versionCode")
    private Integer appVersionCode;

    @SerializedName("buildDateTime")
    private String buildDateTime;

    @SerializedName("checkSum")
    @Expose
    private String checkSum;

    @SerializedName("connectedNetWork")
    @Expose
    private String connectedNetWork;

    @SerializedName("deviceId")
    @Expose
    private String deviceId;

    @SerializedName("deviceModel")
    @Expose
    private String deviceModel;

    @SerializedName("deviceSig")
    @Expose
    private String deviceSig;

    @SerializedName("deviceType")
    @Expose
    private String deviceType;

    @SerializedName("geoCode")
    @Expose
    private String geoCode;

    @SerializedName("deviceOs")
    @Expose
    private String os;

    @SerializedName("os")
    @Expose
    private String osCategory;

    @SerializedName("osVersion")
    @Expose
    private String osVersion;

    @SerializedName("pbid")
    @Expose
    private String pbid;

    @SerializedName("rootStatus")
    @Expose
    private String rootStatus;

    @SerializedName("sdkVersionCode")
    @Expose
    private String sdkVersionCode;

    @SerializedName("sdkVersionIdentifier")
    private final String sdkVersionIdentifier;

    @SerializedName("storedDeviceID")
    @Expose
    private String storedDeviceID;

    @SerializedName("trust")
    @Expose
    private String trust;

    @SerializedName("wifiMac")
    @Expose
    private String wifiMac;

    /* JADX INFO: renamed from: ai.protectt.app.security.api.shouldnotobfuscated.dto.DeviceDetails$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lai/protectt/app/security/api/shouldnotobfuscated/dto/DeviceDetails$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lai/protectt/app/security/api/shouldnotobfuscated/dto/DeviceDetails;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lai/protectt/app/security/api/shouldnotobfuscated/dto/DeviceDetails;", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<DeviceDetails> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceDetails createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DeviceDetails(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceDetails[] newArray(int size) {
            return new DeviceDetails[size];
        }
    }

    public DeviceDetails() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getAppGenId() {
        return this.appGenId;
    }

    public final Integer getAppVersionCode() {
        return this.appVersionCode;
    }

    public final String getBuildDateTime() {
        return this.buildDateTime;
    }

    public final String getCheckSum() {
        return this.checkSum;
    }

    public final String getConnectedNetWork() {
        return this.connectedNetWork;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final String getDeviceSig() {
        return this.deviceSig;
    }

    public final String getDeviceType() {
        return this.deviceType;
    }

    public final String getGeoCode() {
        return this.geoCode;
    }

    public final String getOs() {
        return this.os;
    }

    public final String getOsCategory() {
        return this.osCategory;
    }

    public final String getOsVersion() {
        return this.osVersion;
    }

    public final String getPbid() {
        return this.pbid;
    }

    public final String getRootStatus() {
        return this.rootStatus;
    }

    public final String getSdkVersionCode() {
        return this.sdkVersionCode;
    }

    public final String getSdkVersionIdentifier() {
        return this.sdkVersionIdentifier;
    }

    public final String getStoredDeviceID() {
        return this.storedDeviceID;
    }

    public final String getTrust() {
        return this.trust;
    }

    public final String getWifiMac() {
        return this.wifiMac;
    }

    public final void setAppGenId(String str) {
        this.appGenId = str;
    }

    public final void setAppVersionCode(Integer num) {
        this.appVersionCode = num;
    }

    public final void setBuildDateTime(String str) {
        this.buildDateTime = str;
    }

    public final void setCheckSum(String str) {
        this.checkSum = str;
    }

    public final void setConnectedNetWork(String str) {
        this.connectedNetWork = str;
    }

    public final void setDeviceId(String str) {
        this.deviceId = str;
    }

    public final void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public final void setDeviceSig(String str) {
        this.deviceSig = str;
    }

    public final void setDeviceType(String str) {
        this.deviceType = str;
    }

    public final void setGeoCode(String str) {
        this.geoCode = str;
    }

    public final void setOs(String str) {
        this.os = str;
    }

    public final void setOsCategory(String str) {
        this.osCategory = str;
    }

    public final void setOsVersion(String str) {
        this.osVersion = str;
    }

    public final void setPbid(String str) {
        this.pbid = str;
    }

    public final void setRootStatus(String str) {
        this.rootStatus = str;
    }

    public final void setSdkVersionCode(String str) {
        this.sdkVersionCode = str;
    }

    public final void setStoredDeviceID(String str) {
        this.storedDeviceID = str;
    }

    public final void setTrust(String str) {
        this.trust = str;
    }

    public final void setWifiMac(String str) {
        this.wifiMac = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeValue(this.appVersionCode);
        parcel.writeString(this.deviceId);
        parcel.writeString(this.geoCode);
        parcel.writeString(this.os);
        parcel.writeString(this.deviceType);
        parcel.writeString(this.wifiMac);
        parcel.writeString(this.appGenId);
        parcel.writeString(this.trust);
        parcel.writeString(this.deviceModel);
        parcel.writeString(this.osVersion);
        parcel.writeString(this.sdkVersionCode);
        parcel.writeString(this.buildDateTime);
        parcel.writeString(this.connectedNetWork);
        parcel.writeString(this.checkSum);
        parcel.writeString(this.rootStatus);
        parcel.writeString(this.storedDeviceID);
        parcel.writeString(this.deviceSig);
        parcel.writeString(this.pbid);
    }

    public DeviceDetails(String sdkVersionIdentifier) {
        Intrinsics.checkNotNullParameter(sdkVersionIdentifier, "sdkVersionIdentifier");
        this.sdkVersionIdentifier = sdkVersionIdentifier;
        this.appVersionCode = 0;
    }

    public /* synthetic */ DeviceDetails(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "4029003" : str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DeviceDetails(Parcel parcel) {
        this(0 == true ? 1 : 0, 1, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Object value = parcel.readValue(Integer.TYPE.getClassLoader());
        this.appVersionCode = value instanceof Integer ? (Integer) value : null;
        this.deviceId = parcel.readString();
        this.geoCode = parcel.readString();
        this.os = parcel.readString();
        this.deviceType = parcel.readString();
        this.wifiMac = parcel.readString();
        this.appGenId = parcel.readString();
        this.trust = parcel.readString();
        this.deviceModel = parcel.readString();
        this.osVersion = parcel.readString();
        this.sdkVersionCode = parcel.readString();
        this.buildDateTime = parcel.readString();
        this.connectedNetWork = parcel.readString();
        this.checkSum = parcel.readString();
        this.rootStatus = parcel.readString();
        this.storedDeviceID = parcel.readString();
        this.deviceSig = parcel.readString();
        this.pbid = parcel.readString();
    }
}
