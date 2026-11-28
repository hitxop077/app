package p021ai.protectt.app.security.shouldnotobfuscated.dto;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 )2\u00020\u0001:\u0001)B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010%\u001a\u00020\u0013H\u0016J\u0018\u0010&\u001a\u00020'2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0013H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001f\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001a\u0010\"\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0015\"\u0004\b$\u0010\u0017¨\u0006*"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/Params;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "()V", "addpar1", "", "getAddpar1", "()Ljava/lang/String;", "setAddpar1", "(Ljava/lang/String;)V", "addpar2", "getAddpar2", "setAddpar2", "addpar3", "getAddpar3", "setAddpar3", "hashflag", "", "getHashflag", "()I", "setHashflag", "(I)V", "isactive", "", "getIsactive", "()Ljava/lang/Boolean;", "setIsactive", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "paramid", "getParamid", "setParamid", "ruleId", "getRuleId", "setRuleId", "describeContents", "writeToParcel", "", "flags", "CREATOR", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Params implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String addpar1;
    private String addpar2;
    private String addpar3;
    private int hashflag;
    private Boolean isactive;
    private int paramid;
    private int ruleId;

    /* JADX INFO: renamed from: ai.protectt.app.security.shouldnotobfuscated.dto.Params$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/Params$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lai/protectt/app/security/shouldnotobfuscated/dto/Params;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lai/protectt/app/security/shouldnotobfuscated/dto/Params;", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<Params> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Params createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Params(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Params[] newArray(int size) {
            return new Params[size];
        }
    }

    public Params() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getAddpar1() {
        return this.addpar1;
    }

    public final String getAddpar2() {
        return this.addpar2;
    }

    public final String getAddpar3() {
        return this.addpar3;
    }

    public final int getHashflag() {
        return this.hashflag;
    }

    public final Boolean getIsactive() {
        return this.isactive;
    }

    public final int getParamid() {
        return this.paramid;
    }

    public final int getRuleId() {
        return this.ruleId;
    }

    public final void setAddpar1(String str) {
        this.addpar1 = str;
    }

    public final void setAddpar2(String str) {
        this.addpar2 = str;
    }

    public final void setAddpar3(String str) {
        this.addpar3 = str;
    }

    public final void setHashflag(int i10) {
        this.hashflag = i10;
    }

    public final void setIsactive(Boolean bool) {
        this.isactive = bool;
    }

    public final void setParamid(int i10) {
        this.paramid = i10;
    }

    public final void setRuleId(int i10) {
        this.ruleId = i10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.ruleId);
        parcel.writeInt(this.paramid);
        parcel.writeInt(this.hashflag);
        parcel.writeString(this.addpar1);
        parcel.writeString(this.addpar2);
        parcel.writeString(this.addpar3);
        parcel.writeValue(this.isactive);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Params(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.ruleId = parcel.readInt();
        this.paramid = parcel.readInt();
        this.hashflag = parcel.readInt();
        this.addpar1 = parcel.readString();
        this.addpar2 = parcel.readString();
        this.addpar3 = parcel.readString();
        Object value = parcel.readValue(Boolean.TYPE.getClassLoader());
        this.isactive = value instanceof Boolean ? (Boolean) value : null;
    }
}
