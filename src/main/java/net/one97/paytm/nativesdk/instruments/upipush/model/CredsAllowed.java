package net.one97.paytm.nativesdk.instruments.upipush.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\rR \u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000b\"\u0004\b\u0018\u0010\r¨\u0006&"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upipush/model/CredsAllowed;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "dLength", "", "CredsAllowedSubType", "CredsAllowedType", "CredsAllowedDLength", "CredsAllowedDType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDLength", "()Ljava/lang/String;", "setDLength", "(Ljava/lang/String;)V", "getCredsAllowedSubType", "setCredsAllowedSubType", "getCredsAllowedType", "setCredsAllowedType", "getCredsAllowedDLength", "setCredsAllowedDLength", "getCredsAllowedDType", "setCredsAllowedDType", "CredsAllowedDTypeNotSafe", "getCredsAllowedDTypeNotSafe", "setCredsAllowedDTypeNotSafe", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CredsAllowed extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("CredsAllowedDLength")
    private String CredsAllowedDLength;

    @SerializedName("CredsAllowedDType")
    private String CredsAllowedDType;

    @SerializedName("CredsAllowedDTypeNotSafe")
    private String CredsAllowedDTypeNotSafe;

    @SerializedName("CredsAllowedSubType")
    private String CredsAllowedSubType;

    @SerializedName("CredsAllowedType")
    private String CredsAllowedType;

    @SerializedName("dLength")
    private String dLength;

    public CredsAllowed(String str, String str2, String str3, String str4, String str5) {
        this.dLength = str;
        this.CredsAllowedSubType = str2;
        this.CredsAllowedType = str3;
        this.CredsAllowedDLength = str4;
        this.CredsAllowedDType = str5;
    }

    public static /* synthetic */ CredsAllowed copy$default(CredsAllowed credsAllowed, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = credsAllowed.dLength;
        }
        if ((i10 & 2) != 0) {
            str2 = credsAllowed.CredsAllowedSubType;
        }
        if ((i10 & 4) != 0) {
            str3 = credsAllowed.CredsAllowedType;
        }
        if ((i10 & 8) != 0) {
            str4 = credsAllowed.CredsAllowedDLength;
        }
        if ((i10 & 16) != 0) {
            str5 = credsAllowed.CredsAllowedDType;
        }
        String str6 = str5;
        String str7 = str3;
        return credsAllowed.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDLength() {
        return this.dLength;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCredsAllowedSubType() {
        return this.CredsAllowedSubType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCredsAllowedType() {
        return this.CredsAllowedType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCredsAllowedDLength() {
        return this.CredsAllowedDLength;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCredsAllowedDType() {
        return this.CredsAllowedDType;
    }

    public final CredsAllowed copy(String dLength, String CredsAllowedSubType, String CredsAllowedType, String CredsAllowedDLength, String CredsAllowedDType) {
        return new CredsAllowed(dLength, CredsAllowedSubType, CredsAllowedType, CredsAllowedDLength, CredsAllowedDType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CredsAllowed)) {
            return false;
        }
        CredsAllowed credsAllowed = (CredsAllowed) other;
        return Intrinsics.areEqual(this.dLength, credsAllowed.dLength) && Intrinsics.areEqual(this.CredsAllowedSubType, credsAllowed.CredsAllowedSubType) && Intrinsics.areEqual(this.CredsAllowedType, credsAllowed.CredsAllowedType) && Intrinsics.areEqual(this.CredsAllowedDLength, credsAllowed.CredsAllowedDLength) && Intrinsics.areEqual(this.CredsAllowedDType, credsAllowed.CredsAllowedDType);
    }

    public final String getCredsAllowedDLength() {
        return this.CredsAllowedDLength;
    }

    public final String getCredsAllowedDType() {
        return this.CredsAllowedDType;
    }

    public final String getCredsAllowedDTypeNotSafe() {
        return this.CredsAllowedDTypeNotSafe;
    }

    public final String getCredsAllowedSubType() {
        return this.CredsAllowedSubType;
    }

    public final String getCredsAllowedType() {
        return this.CredsAllowedType;
    }

    public final String getDLength() {
        return this.dLength;
    }

    public int hashCode() {
        String str = this.dLength;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.CredsAllowedSubType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.CredsAllowedType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.CredsAllowedDLength;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.CredsAllowedDType;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setCredsAllowedDLength(String str) {
        this.CredsAllowedDLength = str;
    }

    public final void setCredsAllowedDType(String str) {
        this.CredsAllowedDType = str;
    }

    public final void setCredsAllowedDTypeNotSafe(String str) {
        this.CredsAllowedDTypeNotSafe = str;
    }

    public final void setCredsAllowedSubType(String str) {
        this.CredsAllowedSubType = str;
    }

    public final void setCredsAllowedType(String str) {
        this.CredsAllowedType = str;
    }

    public final void setDLength(String str) {
        this.dLength = str;
    }

    public String toString() {
        return "CredsAllowed(dLength=" + this.dLength + ", CredsAllowedSubType=" + this.CredsAllowedSubType + ", CredsAllowedType=" + this.CredsAllowedType + ", CredsAllowedDLength=" + this.CredsAllowedDLength + ", CredsAllowedDType=" + this.CredsAllowedDType + ")";
    }
}
