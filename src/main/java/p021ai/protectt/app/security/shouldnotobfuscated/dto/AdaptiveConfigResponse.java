package p021ai.protectt.app.security.shouldnotobfuscated.dto;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 $2\u00020\u0001:\u0001$B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\u001f\u001a\u00020\u0013H\u0016J\u0018\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0013H\u0016R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR \u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR\"\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R \u0010\u001c\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\t\"\u0004\b\u001e\u0010\u000b¨\u0006%"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/AdaptiveConfigResponse;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "()V", "conditionalmsg", "", "getConditionalmsg", "()Ljava/lang/String;", "setConditionalmsg", "(Ljava/lang/String;)V", "conditionaltitle", "getConditionaltitle", "setConditionaltitle", "nomessage", "getNomessage", "setNomessage", "ruleId", "", "getRuleId", "()Ljava/lang/Integer;", "setRuleId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "timeperiod", "getTimeperiod", "setTimeperiod", "yesmessage", "getYesmessage", "setYesmessage", "describeContents", "writeToParcel", "", "p0", "p1", "CREATOR", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AdaptiveConfigResponse implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("conditionalmsg")
    private String conditionalmsg;

    @SerializedName("conditionaltitle")
    private String conditionaltitle;

    @SerializedName("nomessage")
    private String nomessage;

    @SerializedName("ruleid")
    private Integer ruleId;

    @SerializedName("timeperiod")
    private Integer timeperiod;

    @SerializedName("yesmessage")
    private String yesmessage;

    /* JADX INFO: renamed from: ai.protectt.app.security.shouldnotobfuscated.dto.AdaptiveConfigResponse$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/AdaptiveConfigResponse$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lai/protectt/app/security/shouldnotobfuscated/dto/AdaptiveConfigResponse;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lai/protectt/app/security/shouldnotobfuscated/dto/AdaptiveConfigResponse;", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<AdaptiveConfigResponse> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdaptiveConfigResponse createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AdaptiveConfigResponse(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdaptiveConfigResponse[] newArray(int size) {
            return new AdaptiveConfigResponse[size];
        }
    }

    public AdaptiveConfigResponse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getConditionalmsg() {
        return this.conditionalmsg;
    }

    public final String getConditionaltitle() {
        return this.conditionaltitle;
    }

    public final String getNomessage() {
        return this.nomessage;
    }

    public final Integer getRuleId() {
        return this.ruleId;
    }

    public final Integer getTimeperiod() {
        return this.timeperiod;
    }

    public final String getYesmessage() {
        return this.yesmessage;
    }

    public final void setConditionalmsg(String str) {
        this.conditionalmsg = str;
    }

    public final void setConditionaltitle(String str) {
        this.conditionaltitle = str;
    }

    public final void setNomessage(String str) {
        this.nomessage = str;
    }

    public final void setRuleId(Integer num) {
        this.ruleId = num;
    }

    public final void setTimeperiod(Integer num) {
        this.timeperiod = num;
    }

    public final void setYesmessage(String str) {
        this.yesmessage = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel p10, int p11) {
        Intrinsics.checkNotNullParameter(p10, "p0");
        p10.writeString(this.conditionaltitle);
        p10.writeString(this.yesmessage);
        p10.writeString(this.nomessage);
        p10.writeValue(this.timeperiod);
        p10.writeString(this.conditionalmsg);
        Integer num = this.ruleId;
        Intrinsics.checkNotNull(num);
        p10.writeInt(num.intValue());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdaptiveConfigResponse(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.conditionaltitle = parcel.readString();
        this.yesmessage = parcel.readString();
        this.nomessage = parcel.readString();
        Object value = parcel.readValue(Integer.TYPE.getClassLoader());
        this.timeperiod = value instanceof Integer ? (Integer) value : null;
        this.conditionalmsg = parcel.readString();
        this.ruleId = Integer.valueOf(parcel.readInt());
    }
}
