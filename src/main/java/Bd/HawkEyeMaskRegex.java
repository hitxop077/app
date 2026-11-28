package Bd;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Bd.XbU7b, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u000bJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, d2 = {"LBd/XbU7b;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "bodyMaskRegex", "", "bodyMaskPercent", "<init>", "(Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "()I", "copy", "(Ljava/lang/String;I)LBd/XbU7b;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBodyMaskRegex", "I", "getBodyMaskPercent", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HawkEyeMaskRegex extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName("bodyMaskPercent")
    private final int bodyMaskPercent;

    @SerializedName("bodyMaskRegex")
    private final String bodyMaskRegex;

    public HawkEyeMaskRegex() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ HawkEyeMaskRegex copy$default(HawkEyeMaskRegex hawkEyeMaskRegex, String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = hawkEyeMaskRegex.bodyMaskRegex;
        }
        if ((i11 & 2) != 0) {
            i10 = hawkEyeMaskRegex.bodyMaskPercent;
        }
        return hawkEyeMaskRegex.copy(str, i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBodyMaskRegex() {
        return this.bodyMaskRegex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBodyMaskPercent() {
        return this.bodyMaskPercent;
    }

    public final HawkEyeMaskRegex copy(String bodyMaskRegex, int bodyMaskPercent) {
        return new HawkEyeMaskRegex(bodyMaskRegex, bodyMaskPercent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkEyeMaskRegex)) {
            return false;
        }
        HawkEyeMaskRegex hawkEyeMaskRegex = (HawkEyeMaskRegex) other;
        return Intrinsics.areEqual(this.bodyMaskRegex, hawkEyeMaskRegex.bodyMaskRegex) && this.bodyMaskPercent == hawkEyeMaskRegex.bodyMaskPercent;
    }

    public final int getBodyMaskPercent() {
        return this.bodyMaskPercent;
    }

    public final String getBodyMaskRegex() {
        return this.bodyMaskRegex;
    }

    public int hashCode() {
        String str = this.bodyMaskRegex;
        return ((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.bodyMaskPercent);
    }

    public String toString() {
        return "HawkEyeMaskRegex(bodyMaskRegex=" + this.bodyMaskRegex + ", bodyMaskPercent=" + this.bodyMaskPercent + ")";
    }

    public /* synthetic */ HawkEyeMaskRegex(String str, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? 80 : i10);
    }

    public HawkEyeMaskRegex(String str, int i10) {
        this.bodyMaskRegex = str;
        this.bodyMaskPercent = i10;
    }
}
