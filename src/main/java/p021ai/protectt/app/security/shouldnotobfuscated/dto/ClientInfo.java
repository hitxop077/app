package p021ai.protectt.app.security.shouldnotobfuscated.dto;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 72\u00020\u0001:\u00017B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u00103\u001a\u00020\u0016H\u0016J\u0018\u00104\u001a\u0002052\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00106\u001a\u00020\u0016H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\t\"\u0004\b\u001d\u0010\u000bR\u001a\u0010\u001e\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\u001c\u0010!\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\t\"\u0004\b#\u0010\u000bR\u001c\u0010$\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\t\"\u0004\b&\u0010\u000bR\u001c\u0010'\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\t\"\u0004\b)\u0010\u000bR\u001c\u0010*\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\t\"\u0004\b,\u0010\u000bR\u001c\u0010-\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\t\"\u0004\b/\u0010\u000bR\u001c\u00100\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\t\"\u0004\b2\u0010\u000b¨\u00068"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/ClientInfo;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "()V", "appGenId", "", "getAppGenId", "()Ljava/lang/String;", "setAppGenId", "(Ljava/lang/String;)V", "appName", "getAppName", "setAppName", "appVersionCode", "getAppVersionCode", "setAppVersionCode", "appVersionName", "getAppVersionName", "setAppVersionName", "channelId", "", "getChannelId", "()I", "setChannelId", "(I)V", "channelLicenseKey", "getChannelLicenseKey", "setChannelLicenseKey", "clientId", "getClientId", "setClientId", "custRefId", "getCustRefId", "setCustRefId", "deviceId", "getDeviceId", "setDeviceId", "deviceType", "getDeviceType", "setDeviceType", "mainAppVersionCode", "getMainAppVersionCode", "setMainAppVersionCode", "packageName", "getPackageName", "setPackageName", "password", "getPassword", "setPassword", "describeContents", "writeToParcel", "", "flags", "CREATOR", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ClientInfo implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String appGenId;
    private String appName;
    private String appVersionCode;
    private String appVersionName;
    private int channelId;
    private String channelLicenseKey;
    private int clientId;
    private String custRefId;
    private String deviceId;
    private String deviceType;
    private String mainAppVersionCode;
    private String packageName;
    private String password;

    /* JADX INFO: renamed from: ai.protectt.app.security.shouldnotobfuscated.dto.ClientInfo$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/ClientInfo$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lai/protectt/app/security/shouldnotobfuscated/dto/ClientInfo;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lai/protectt/app/security/shouldnotobfuscated/dto/ClientInfo;", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<ClientInfo> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ClientInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ClientInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ClientInfo[] newArray(int size) {
            return new ClientInfo[size];
        }
    }

    public ClientInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getAppGenId() {
        return this.appGenId;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getAppVersionCode() {
        return this.appVersionCode;
    }

    public final String getAppVersionName() {
        return this.appVersionName;
    }

    public final int getChannelId() {
        return this.channelId;
    }

    public final String getChannelLicenseKey() {
        return this.channelLicenseKey;
    }

    public final int getClientId() {
        return this.clientId;
    }

    public final String getCustRefId() {
        return this.custRefId;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDeviceType() {
        return this.deviceType;
    }

    public final String getMainAppVersionCode() {
        return this.mainAppVersionCode;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getPassword() {
        return this.password;
    }

    public final void setAppGenId(String str) {
        this.appGenId = str;
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setAppVersionCode(String str) {
        this.appVersionCode = str;
    }

    public final void setAppVersionName(String str) {
        this.appVersionName = str;
    }

    public final void setChannelId(int i10) {
        this.channelId = i10;
    }

    public final void setChannelLicenseKey(String str) {
        this.channelLicenseKey = str;
    }

    public final void setClientId(int i10) {
        this.clientId = i10;
    }

    public final void setCustRefId(String str) {
        this.custRefId = str;
    }

    public final void setDeviceId(String str) {
        this.deviceId = str;
    }

    public final void setDeviceType(String str) {
        this.deviceType = str;
    }

    public final void setMainAppVersionCode(String str) {
        this.mainAppVersionCode = str;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setPassword(String str) {
        this.password = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.deviceId);
        parcel.writeString(this.deviceType);
        parcel.writeString(this.appName);
        parcel.writeString(this.appVersionCode);
        parcel.writeString(this.appGenId);
        parcel.writeString(this.packageName);
        parcel.writeString(this.channelLicenseKey);
        parcel.writeInt(this.clientId);
        parcel.writeInt(this.channelId);
        parcel.writeString(this.password);
        parcel.writeString(this.mainAppVersionCode);
        parcel.writeString(this.appVersionName);
        parcel.writeString(this.custRefId);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ClientInfo(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.deviceId = parcel.readString();
        this.deviceType = parcel.readString();
        this.appName = parcel.readString();
        this.appVersionCode = parcel.readString();
        this.appGenId = parcel.readString();
        this.packageName = parcel.readString();
        this.channelLicenseKey = parcel.readString();
        this.clientId = parcel.readInt();
        this.channelId = parcel.readInt();
        this.password = parcel.readString();
        this.mainAppVersionCode = parcel.readString();
        this.appVersionName = parcel.readString();
        this.custRefId = parcel.readString();
    }
}
