package Mj;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Mj.JQAVH, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJL\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u001eR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001f\u0010\u000b\"\u0004\b \u0010\u001eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b!\u0010\u000b\"\u0004\b\"\u0010\u001eR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b#\u0010\u000b\"\u0004\b$\u0010\u001eR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b%\u0010\u000b\"\u0004\b&\u0010\u001eR\u0011\u0010(\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b'\u0010\u000bR\u0011\u0010*\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b)\u0010\u000b¨\u0006+"}, d2 = {"LMj/JQAVH;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "credsAllowedType", "credsAllowedSubtype", "credsAllowedDTypeNotSafe", "credsAllowedDLength", "dLength", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LMj/JQAVH;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCredsAllowedType", "setCredsAllowedType", "(Ljava/lang/String;)V", "getCredsAllowedSubtype", "setCredsAllowedSubtype", "getCredsAllowedDTypeNotSafe", "setCredsAllowedDTypeNotSafe", "getCredsAllowedDLength", "setCredsAllowedDLength", "getDLength", "setDLength", "getCredsAllowedDType", "credsAllowedDType", "getCredsAllowedDTypeForAlpha", "credsAllowedDTypeForAlpha", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiCredsAllowed extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;

    @SerializedName("CredsAllowedDLength")
    private String credsAllowedDLength;

    @SerializedName("CredsAllowedDType")
    private String credsAllowedDTypeNotSafe;

    @SerializedName("CredsAllowedSubType")
    private String credsAllowedSubtype;

    @SerializedName("CredsAllowedType")
    private String credsAllowedType;

    @SerializedName("dLength")
    private String dLength;

    public UpiCredsAllowed() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ UpiCredsAllowed copy$default(UpiCredsAllowed upiCredsAllowed, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiCredsAllowed.credsAllowedType;
        }
        if ((i10 & 2) != 0) {
            str2 = upiCredsAllowed.credsAllowedSubtype;
        }
        if ((i10 & 4) != 0) {
            str3 = upiCredsAllowed.credsAllowedDTypeNotSafe;
        }
        if ((i10 & 8) != 0) {
            str4 = upiCredsAllowed.credsAllowedDLength;
        }
        if ((i10 & 16) != 0) {
            str5 = upiCredsAllowed.dLength;
        }
        String str6 = str5;
        String str7 = str3;
        return upiCredsAllowed.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCredsAllowedType() {
        return this.credsAllowedType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCredsAllowedSubtype() {
        return this.credsAllowedSubtype;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCredsAllowedDTypeNotSafe() {
        return this.credsAllowedDTypeNotSafe;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCredsAllowedDLength() {
        return this.credsAllowedDLength;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDLength() {
        return this.dLength;
    }

    public final UpiCredsAllowed copy(String credsAllowedType, String credsAllowedSubtype, String credsAllowedDTypeNotSafe, String credsAllowedDLength, String dLength) {
        return new UpiCredsAllowed(credsAllowedType, credsAllowedSubtype, credsAllowedDTypeNotSafe, credsAllowedDLength, dLength);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiCredsAllowed)) {
            return false;
        }
        UpiCredsAllowed upiCredsAllowed = (UpiCredsAllowed) other;
        return Intrinsics.areEqual(this.credsAllowedType, upiCredsAllowed.credsAllowedType) && Intrinsics.areEqual(this.credsAllowedSubtype, upiCredsAllowed.credsAllowedSubtype) && Intrinsics.areEqual(this.credsAllowedDTypeNotSafe, upiCredsAllowed.credsAllowedDTypeNotSafe) && Intrinsics.areEqual(this.credsAllowedDLength, upiCredsAllowed.credsAllowedDLength) && Intrinsics.areEqual(this.dLength, upiCredsAllowed.dLength);
    }

    public final String getCredsAllowedDLength() {
        return this.credsAllowedDLength;
    }

    public final String getCredsAllowedDType() {
        return StringsKt.equals("Numeric", this.credsAllowedDTypeNotSafe, true) ? "NUM" : "NUM | ALPH";
    }

    public final String getCredsAllowedDTypeForAlpha() {
        return StringsKt.equals("Numeric", this.credsAllowedDTypeNotSafe, true) ? "NUM" : "ALPH";
    }

    public final String getCredsAllowedDTypeNotSafe() {
        return this.credsAllowedDTypeNotSafe;
    }

    public final String getCredsAllowedSubtype() {
        return this.credsAllowedSubtype;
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
        String str2 = this.credsAllowedSubtype;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.credsAllowedDTypeNotSafe;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.credsAllowedDLength;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.dLength;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setCredsAllowedDLength(String str) {
        this.credsAllowedDLength = str;
    }

    public final void setCredsAllowedDTypeNotSafe(String str) {
        this.credsAllowedDTypeNotSafe = str;
    }

    public final void setCredsAllowedSubtype(String str) {
        this.credsAllowedSubtype = str;
    }

    public final void setCredsAllowedType(String str) {
        this.credsAllowedType = str;
    }

    public final void setDLength(String str) {
        this.dLength = str;
    }

    public String toString() {
        return "UpiCredsAllowed(credsAllowedType=" + this.credsAllowedType + ", credsAllowedSubtype=" + this.credsAllowedSubtype + ", credsAllowedDTypeNotSafe=" + this.credsAllowedDTypeNotSafe + ", credsAllowedDLength=" + this.credsAllowedDLength + ", dLength=" + this.dLength + ")";
    }

    public /* synthetic */ UpiCredsAllowed(String str, String str2, String str3, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5);
    }

    public UpiCredsAllowed(String str, String str2, String str3, String str4, String str5) {
        this.credsAllowedType = str;
        this.credsAllowedSubtype = str2;
        this.credsAllowedDTypeNotSafe = str3;
        this.credsAllowedDLength = str4;
        this.dLength = str5;
    }
}
