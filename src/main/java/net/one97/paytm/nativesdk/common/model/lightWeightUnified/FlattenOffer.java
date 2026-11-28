package net.one97.paytm.nativesdk.common.model.lightWeightUnified;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/FlattenOffer;", "", "offerTitle", "", "offerText", "offerDescription", "tnc", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOfferTitle", "()Ljava/lang/String;", "getOfferText", "getOfferDescription", "getTnc", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FlattenOffer {
    public static final int $stable = 0;
    private final String offerDescription;
    private final String offerText;
    private final String offerTitle;
    private final String tnc;

    public FlattenOffer(String offerTitle, String offerText, String offerDescription, String tnc) {
        Intrinsics.checkNotNullParameter(offerTitle, "offerTitle");
        Intrinsics.checkNotNullParameter(offerText, "offerText");
        Intrinsics.checkNotNullParameter(offerDescription, "offerDescription");
        Intrinsics.checkNotNullParameter(tnc, "tnc");
        this.offerTitle = offerTitle;
        this.offerText = offerText;
        this.offerDescription = offerDescription;
        this.tnc = tnc;
    }

    public static /* synthetic */ FlattenOffer copy$default(FlattenOffer flattenOffer, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = flattenOffer.offerTitle;
        }
        if ((i10 & 2) != 0) {
            str2 = flattenOffer.offerText;
        }
        if ((i10 & 4) != 0) {
            str3 = flattenOffer.offerDescription;
        }
        if ((i10 & 8) != 0) {
            str4 = flattenOffer.tnc;
        }
        return flattenOffer.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOfferTitle() {
        return this.offerTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOfferText() {
        return this.offerText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOfferDescription() {
        return this.offerDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTnc() {
        return this.tnc;
    }

    public final FlattenOffer copy(String offerTitle, String offerText, String offerDescription, String tnc) {
        Intrinsics.checkNotNullParameter(offerTitle, "offerTitle");
        Intrinsics.checkNotNullParameter(offerText, "offerText");
        Intrinsics.checkNotNullParameter(offerDescription, "offerDescription");
        Intrinsics.checkNotNullParameter(tnc, "tnc");
        return new FlattenOffer(offerTitle, offerText, offerDescription, tnc);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlattenOffer)) {
            return false;
        }
        FlattenOffer flattenOffer = (FlattenOffer) other;
        return Intrinsics.areEqual(this.offerTitle, flattenOffer.offerTitle) && Intrinsics.areEqual(this.offerText, flattenOffer.offerText) && Intrinsics.areEqual(this.offerDescription, flattenOffer.offerDescription) && Intrinsics.areEqual(this.tnc, flattenOffer.tnc);
    }

    public final String getOfferDescription() {
        return this.offerDescription;
    }

    public final String getOfferText() {
        return this.offerText;
    }

    public final String getOfferTitle() {
        return this.offerTitle;
    }

    public final String getTnc() {
        return this.tnc;
    }

    public int hashCode() {
        return (((((this.offerTitle.hashCode() * 31) + this.offerText.hashCode()) * 31) + this.offerDescription.hashCode()) * 31) + this.tnc.hashCode();
    }

    public String toString() {
        return "FlattenOffer(offerTitle=" + this.offerTitle + ", offerText=" + this.offerText + ", offerDescription=" + this.offerDescription + ", tnc=" + this.tnc + ")";
    }
}
