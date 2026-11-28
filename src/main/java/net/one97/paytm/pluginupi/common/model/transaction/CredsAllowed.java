package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.transaction.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJL\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u001fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\u001fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u001fR$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b$\u0010\f\"\u0004\b%\u0010\u001fR$\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001c\u001a\u0004\b&\u0010\f\"\u0004\b'\u0010\u001f¨\u0006("}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/LNd998w;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "", "credsAllowedType", "credsAllowedDType", "credsAllowedSubType", "credsAllowedDLength", "dLength", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/pluginupi/common/model/transaction/LNd998w;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCredsAllowedType", "setCredsAllowedType", "(Ljava/lang/String;)V", "getCredsAllowedDType", "setCredsAllowedDType", "getCredsAllowedSubType", "setCredsAllowedSubType", "getCredsAllowedDLength", "setCredsAllowedDLength", "getDLength", "setDLength", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CredsAllowed extends net.one97.paytm.pluginupi.common.model.SFMiYa implements Cloneable {
    public static final int $stable = 8;

    @SerializedName("CredsAllowedDLength")
    private String credsAllowedDLength;

    @SerializedName("CredsAllowedDType")
    private String credsAllowedDType;

    @SerializedName("CredsAllowedSubType")
    private String credsAllowedSubType;

    @SerializedName("CredsAllowedType")
    private String credsAllowedType;

    @SerializedName("dLength")
    private String dLength;

    public CredsAllowed() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ CredsAllowed copy$default(CredsAllowed credsAllowed, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = credsAllowed.credsAllowedType;
        }
        if ((i10 & 2) != 0) {
            str2 = credsAllowed.credsAllowedDType;
        }
        if ((i10 & 4) != 0) {
            str3 = credsAllowed.credsAllowedSubType;
        }
        if ((i10 & 8) != 0) {
            str4 = credsAllowed.credsAllowedDLength;
        }
        if ((i10 & 16) != 0) {
            str5 = credsAllowed.dLength;
        }
        String str6 = str5;
        String str7 = str3;
        return credsAllowed.copy(str, str2, str7, str4, str6);
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCredsAllowedType() {
        return this.credsAllowedType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCredsAllowedDType() {
        return this.credsAllowedDType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCredsAllowedSubType() {
        return this.credsAllowedSubType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCredsAllowedDLength() {
        return this.credsAllowedDLength;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDLength() {
        return this.dLength;
    }

    public final CredsAllowed copy(String credsAllowedType, String credsAllowedDType, String credsAllowedSubType, String credsAllowedDLength, String dLength) {
        return new CredsAllowed(credsAllowedType, credsAllowedDType, credsAllowedSubType, credsAllowedDLength, dLength);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CredsAllowed)) {
            return false;
        }
        CredsAllowed credsAllowed = (CredsAllowed) other;
        return Intrinsics.areEqual(this.credsAllowedType, credsAllowed.credsAllowedType) && Intrinsics.areEqual(this.credsAllowedDType, credsAllowed.credsAllowedDType) && Intrinsics.areEqual(this.credsAllowedSubType, credsAllowed.credsAllowedSubType) && Intrinsics.areEqual(this.credsAllowedDLength, credsAllowed.credsAllowedDLength) && Intrinsics.areEqual(this.dLength, credsAllowed.dLength);
    }

    public final String getCredsAllowedDLength() {
        return this.credsAllowedDLength;
    }

    public final String getCredsAllowedDType() {
        return this.credsAllowedDType;
    }

    public final String getCredsAllowedSubType() {
        return this.credsAllowedSubType;
    }

    public final String getCredsAllowedType() {
        return this.credsAllowedType;
    }

    public final String getDLength() {
        return this.dLength;
    }

    public int hashCode() {
        String str = this.credsAllowedType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.credsAllowedDType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.credsAllowedSubType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.credsAllowedDLength;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.dLength;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setCredsAllowedDLength(String str) {
        this.credsAllowedDLength = str;
    }

    public final void setCredsAllowedDType(String str) {
        this.credsAllowedDType = str;
    }

    public final void setCredsAllowedSubType(String str) {
        this.credsAllowedSubType = str;
    }

    public final void setCredsAllowedType(String str) {
        this.credsAllowedType = str;
    }

    public final void setDLength(String str) {
        this.dLength = str;
    }

    public String toString() {
        return "CredsAllowed(credsAllowedType=" + this.credsAllowedType + ", credsAllowedDType=" + this.credsAllowedDType + ", credsAllowedSubType=" + this.credsAllowedSubType + ", credsAllowedDLength=" + this.credsAllowedDLength + ", dLength=" + this.dLength + ")";
    }

    public /* synthetic */ CredsAllowed(String str, String str2, String str3, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5);
    }

    public CredsAllowed(String str, String str2, String str3, String str4, String str5) {
        this.credsAllowedType = str;
        this.credsAllowedDType = str2;
        this.credsAllowedSubType = str3;
        this.credsAllowedDLength = str4;
        this.dLength = str5;
    }
}
