package p021ai.protectt.app.security.api.shouldnotobfuscated.dto;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0013H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001b"}, d2 = {"Lai/protectt/app/security/api/shouldnotobfuscated/dto/DeviceRecognitionVerdict;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "()V", "basicIntegrity", "", "getBasicIntegrity", "()Ljava/lang/String;", "setBasicIntegrity", "(Ljava/lang/String;)V", "deviceIntegrity", "getDeviceIntegrity", "setDeviceIntegrity", "strongIntegrity", "getStrongIntegrity", "setStrongIntegrity", "describeContents", "", "isEmpty", "", "isValid", "writeToParcel", "", "flags", "CREATOR", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DeviceRecognitionVerdict implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String basicIntegrity;
    private String deviceIntegrity;
    private String strongIntegrity;

    /* JADX INFO: renamed from: ai.protectt.app.security.api.shouldnotobfuscated.dto.DeviceRecognitionVerdict$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lai/protectt/app/security/api/shouldnotobfuscated/dto/DeviceRecognitionVerdict$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lai/protectt/app/security/api/shouldnotobfuscated/dto/DeviceRecognitionVerdict;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lai/protectt/app/security/api/shouldnotobfuscated/dto/DeviceRecognitionVerdict;", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<DeviceRecognitionVerdict> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceRecognitionVerdict createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DeviceRecognitionVerdict(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceRecognitionVerdict[] newArray(int size) {
            return new DeviceRecognitionVerdict[size];
        }
    }

    public DeviceRecognitionVerdict() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getBasicIntegrity() {
        return this.basicIntegrity;
    }

    public final String getDeviceIntegrity() {
        return this.deviceIntegrity;
    }

    public final String getStrongIntegrity() {
        return this.strongIntegrity;
    }

    public final boolean isEmpty() {
        String str = this.deviceIntegrity;
        if (str != null && str.length() != 0) {
            return false;
        }
        String str2 = this.basicIntegrity;
        if (str2 != null && str2.length() != 0) {
            return false;
        }
        String str3 = this.strongIntegrity;
        return str3 == null || str3.length() == 0;
    }

    public final boolean isValid() {
        return !isEmpty();
    }

    public final void setBasicIntegrity(String str) {
        this.basicIntegrity = str;
    }

    public final void setDeviceIntegrity(String str) {
        this.deviceIntegrity = str;
    }

    public final void setStrongIntegrity(String str) {
        this.strongIntegrity = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.deviceIntegrity);
        parcel.writeString(this.basicIntegrity);
        parcel.writeString(this.strongIntegrity);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DeviceRecognitionVerdict(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.deviceIntegrity = parcel.readString();
        this.basicIntegrity = parcel.readString();
        this.strongIntegrity = parcel.readString();
    }
}
