package p289jd;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: jd.U080F, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\u0016R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0012\u0010\n\"\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u001b¨\u0006\u001c"}, d2 = {"Ljd/U080F;", "", "", "metaData", "errorCode", "Ljd/VI3TfJlk;", "uthInstrumentType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljd/VI3TfJlk;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "getMetaData", "setMetaData", "(Ljava/lang/String;)V", "aXYSYCVY", "setErrorCode", "eLbhX59K", "Ljd/VI3TfJlk;", "()Ljd/VI3TfJlk;", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UTHInstrument {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("errorCode")
    private String errorCode;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    public final VI3TfJlk uthInstrumentType;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("metaData")
    private String metaData;

    public UTHInstrument(String str, String str2, VI3TfJlk uthInstrumentType) {
        Intrinsics.checkNotNullParameter(uthInstrumentType, "uthInstrumentType");
        this.metaData = str;
        this.errorCode = str2;
        this.uthInstrumentType = uthInstrumentType;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final VI3TfJlk getUthInstrumentType() {
        return this.uthInstrumentType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UTHInstrument)) {
            return false;
        }
        UTHInstrument uTHInstrument = (UTHInstrument) other;
        return Intrinsics.areEqual(this.metaData, uTHInstrument.metaData) && Intrinsics.areEqual(this.errorCode, uTHInstrument.errorCode) && Intrinsics.areEqual(this.uthInstrumentType, uTHInstrument.uthInstrumentType);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    public int hashCode() {
        String str = this.metaData;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorCode;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.uthInstrumentType.hashCode();
    }

    public String toString() {
        return "UTHInstrument(metaData=" + this.metaData + ", errorCode=" + this.errorCode + ", uthInstrumentType=" + this.uthInstrumentType + ")";
    }

    public /* synthetic */ UTHInstrument(String str, String str2, VI3TfJlk vI3TfJlk, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, vI3TfJlk);
    }
}
