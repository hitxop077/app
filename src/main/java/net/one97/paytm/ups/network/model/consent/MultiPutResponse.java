package net.one97.paytm.ups.network.model.consent;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/ups/network/model/consent/MultiPutResponse;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "preferences", "", "Lnet/one97/paytm/ups/network/model/consent/ConsentUpdatePreference;", "<init>", "(Ljava/util/List;)V", "getPreferences", "()Ljava/util/List;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MultiPutResponse extends IJRPaytmDataModel {

    @SerializedName("preferences")
    private final List<ConsentUpdatePreference> preferences;

    public MultiPutResponse(List<ConsentUpdatePreference> preferences) {
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        this.preferences = preferences;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MultiPutResponse copy$default(MultiPutResponse multiPutResponse, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = multiPutResponse.preferences;
        }
        return multiPutResponse.copy(list);
    }

    public final List<ConsentUpdatePreference> component1() {
        return this.preferences;
    }

    public final MultiPutResponse copy(List<ConsentUpdatePreference> preferences) {
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        return new MultiPutResponse(preferences);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MultiPutResponse) && Intrinsics.areEqual(this.preferences, ((MultiPutResponse) other).preferences);
    }

    public final List<ConsentUpdatePreference> getPreferences() {
        return this.preferences;
    }

    public int hashCode() {
        return this.preferences.hashCode();
    }

    public String toString() {
        return "MultiPutResponse(preferences=" + this.preferences + ")";
    }
}
