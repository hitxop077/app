package com.paytmbank.contactDiscovery;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: com.paytmbank.contactDiscovery.Lx1jI, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\u0013R\"\u0010\u001a\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u0019R\"\u0010!\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u000f\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/paytmbank/contactDiscovery/Lx1jI;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytmbank/contactDiscovery/p2plibalias/P2PIJRDataModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Ljava/lang/String;", "getTitle", "setTitle", "(Ljava/lang/String;)V", "title", "b", "I", "getIconId", "setIconId", "(I)V", "iconId", "Lcom/paytmbank/contactDiscovery/O5Z56VT6$N1vNRFSd;", "c", "Lcom/paytmbank/contactDiscovery/O5Z56VT6$N1vNRFSd;", "()Lcom/paytmbank/contactDiscovery/O5Z56VT6$N1vNRFSd;", "setCtaID", "(Lcom/paytmbank/contactDiscovery/O5Z56VT6$N1vNRFSd;)V", "ctaID", "contactdiscovery_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CTABean extends PBNetworkDataModel implements IJRDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("title")
    private String title;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("iconId")
    private int iconId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("ctaID")
    private O5Z56VT6.N1vNRFSd ctaID;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final O5Z56VT6.N1vNRFSd getCtaID() {
        return this.ctaID;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CTABean)) {
            return false;
        }
        CTABean cTABean = (CTABean) other;
        return Intrinsics.areEqual(this.title, cTABean.title) && this.iconId == cTABean.iconId && this.ctaID == cTABean.ctaID;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + Integer.hashCode(this.iconId)) * 31) + this.ctaID.hashCode();
    }

    public String toString() {
        return "CTABean(title=" + this.title + ", iconId=" + this.iconId + ", ctaID=" + this.ctaID + ")";
    }
}
