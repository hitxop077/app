package net.one97.paytm.dynamic.module.paytm_money;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/dynamic/module/paytm_money/CredsAllowed;", "", "CredsAllowedDLength", "", "CredsAllowedDType", "CredsAllowedSubType", "CredsAllowedType", "dLength", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCredsAllowedDLength", "()Ljava/lang/String;", "getCredsAllowedDType", "getCredsAllowedSubType", "getCredsAllowedType", "getDLength", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CredsAllowed {
    public static final int $stable = 0;

    @SerializedName("CredsAllowedDLength")
    private final String CredsAllowedDLength;

    @SerializedName("CredsAllowedDType")
    private final String CredsAllowedDType;

    @SerializedName("CredsAllowedSubType")
    private final String CredsAllowedSubType;

    @SerializedName("CredsAllowedType")
    private final String CredsAllowedType;

    @SerializedName("dLength")
    private final String dLength;

    public CredsAllowed(String CredsAllowedDLength, String CredsAllowedDType, String CredsAllowedSubType, String CredsAllowedType, String dLength) {
        Intrinsics.checkNotNullParameter(CredsAllowedDLength, "CredsAllowedDLength");
        Intrinsics.checkNotNullParameter(CredsAllowedDType, "CredsAllowedDType");
        Intrinsics.checkNotNullParameter(CredsAllowedSubType, "CredsAllowedSubType");
        Intrinsics.checkNotNullParameter(CredsAllowedType, "CredsAllowedType");
        Intrinsics.checkNotNullParameter(dLength, "dLength");
        this.CredsAllowedDLength = CredsAllowedDLength;
        this.CredsAllowedDType = CredsAllowedDType;
        this.CredsAllowedSubType = CredsAllowedSubType;
        this.CredsAllowedType = CredsAllowedType;
        this.dLength = dLength;
    }

    public static /* synthetic */ CredsAllowed copy$default(CredsAllowed credsAllowed, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = credsAllowed.CredsAllowedDLength;
        }
        if ((i10 & 2) != 0) {
            str2 = credsAllowed.CredsAllowedDType;
        }
        if ((i10 & 4) != 0) {
            str3 = credsAllowed.CredsAllowedSubType;
        }
        if ((i10 & 8) != 0) {
            str4 = credsAllowed.CredsAllowedType;
        }
        if ((i10 & 16) != 0) {
            str5 = credsAllowed.dLength;
        }
        String str6 = str5;
        String str7 = str3;
        return credsAllowed.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCredsAllowedDLength() {
        return this.CredsAllowedDLength;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCredsAllowedDType() {
        return this.CredsAllowedDType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCredsAllowedSubType() {
        return this.CredsAllowedSubType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCredsAllowedType() {
        return this.CredsAllowedType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDLength() {
        return this.dLength;
    }

    public final CredsAllowed copy(String CredsAllowedDLength, String CredsAllowedDType, String CredsAllowedSubType, String CredsAllowedType, String dLength) {
        Intrinsics.checkNotNullParameter(CredsAllowedDLength, "CredsAllowedDLength");
        Intrinsics.checkNotNullParameter(CredsAllowedDType, "CredsAllowedDType");
        Intrinsics.checkNotNullParameter(CredsAllowedSubType, "CredsAllowedSubType");
        Intrinsics.checkNotNullParameter(CredsAllowedType, "CredsAllowedType");
        Intrinsics.checkNotNullParameter(dLength, "dLength");
        return new CredsAllowed(CredsAllowedDLength, CredsAllowedDType, CredsAllowedSubType, CredsAllowedType, dLength);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CredsAllowed)) {
            return false;
        }
        CredsAllowed credsAllowed = (CredsAllowed) other;
        return Intrinsics.areEqual(this.CredsAllowedDLength, credsAllowed.CredsAllowedDLength) && Intrinsics.areEqual(this.CredsAllowedDType, credsAllowed.CredsAllowedDType) && Intrinsics.areEqual(this.CredsAllowedSubType, credsAllowed.CredsAllowedSubType) && Intrinsics.areEqual(this.CredsAllowedType, credsAllowed.CredsAllowedType) && Intrinsics.areEqual(this.dLength, credsAllowed.dLength);
    }

    public final String getCredsAllowedDLength() {
        return this.CredsAllowedDLength;
    }

    public final String getCredsAllowedDType() {
        return this.CredsAllowedDType;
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
        return (((((((this.CredsAllowedDLength.hashCode() * 31) + this.CredsAllowedDType.hashCode()) * 31) + this.CredsAllowedSubType.hashCode()) * 31) + this.CredsAllowedType.hashCode()) * 31) + this.dLength.hashCode();
    }

    public String toString() {
        return "CredsAllowed(CredsAllowedDLength=" + this.CredsAllowedDLength + ", CredsAllowedDType=" + this.CredsAllowedDType + ", CredsAllowedSubType=" + this.CredsAllowedSubType + ", CredsAllowedType=" + this.CredsAllowedType + ", dLength=" + this.dLength + ")";
    }
}
