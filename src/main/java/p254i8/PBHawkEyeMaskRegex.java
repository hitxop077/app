package p254i8;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: i8.Gyx10a, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\n¨\u0006\f"}, d2 = {"Li8/Gyx10a;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "bodyMaskRegex", "", "I", "()I", "bodyMaskPercent", "PaytmBankErrorAnalytics_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PBHawkEyeMaskRegex extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("bodyMaskRegex")
    private final String bodyMaskRegex = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("bodyMaskPercent")
    private final int bodyMaskPercent = 80;

    public PBHawkEyeMaskRegex() {
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getBodyMaskPercent() {
        return this.bodyMaskPercent;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBodyMaskRegex() {
        return this.bodyMaskRegex;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PBHawkEyeMaskRegex)) {
            return false;
        }
        PBHawkEyeMaskRegex pBHawkEyeMaskRegex = (PBHawkEyeMaskRegex) obj;
        return Intrinsics.areEqual(this.bodyMaskRegex, pBHawkEyeMaskRegex.bodyMaskRegex) && this.bodyMaskPercent == pBHawkEyeMaskRegex.bodyMaskPercent;
    }

    public final int hashCode() {
        String str = this.bodyMaskRegex;
        return Integer.hashCode(this.bodyMaskPercent) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "PBHawkEyeMaskRegex(bodyMaskRegex=" + this.bodyMaskRegex + ", bodyMaskPercent=" + this.bodyMaskPercent + ")";
    }

    public PBHawkEyeMaskRegex(int i10) {
    }
}
