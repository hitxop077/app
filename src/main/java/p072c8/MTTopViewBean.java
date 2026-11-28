package p072c8;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: c8.SFMiYa, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0013\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016\"\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, d2 = {"Lc8/SFMiYa;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytmbank/contactDiscovery/p2plibalias/P2PIJRDataModel;", "", "isAdded", "showSettingOption", "<init>", "(ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Z", "b", "()Z", "(Z)V", "setShowSettingOption", "contactdiscovery_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MTTopViewBean extends PBNetworkDataModel implements IJRDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("isAdded")
    private boolean isAdded;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("showSettingOption")
    private boolean showSettingOption;

    public MTTopViewBean(boolean z10, boolean z11) {
        this.isAdded = z10;
        this.showSettingOption = z11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getShowSettingOption() {
        return this.showSettingOption;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsAdded() {
        return this.isAdded;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MTTopViewBean)) {
            return false;
        }
        MTTopViewBean mTTopViewBean = (MTTopViewBean) other;
        return this.isAdded == mTTopViewBean.isAdded && this.showSettingOption == mTTopViewBean.showSettingOption;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isAdded) * 31) + Boolean.hashCode(this.showSettingOption);
    }

    public String toString() {
        return "MTTopViewBean(isAdded=" + this.isAdded + ", showSettingOption=" + this.showSettingOption + ")";
    }

    public final void a(boolean z10) {
        this.isAdded = z10;
    }
}
