package net.one97.paytm.ups.network.model.consent;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/ups/network/model/consent/ConsentStatusResponse;", "", "basicInfo", "Lnet/one97/paytm/ups/network/model/consent/BasicInfo;", "preferences", "", "Lnet/one97/paytm/ups/network/model/consent/ConsentStatusPreference;", "<init>", "(Lnet/one97/paytm/ups/network/model/consent/BasicInfo;Ljava/util/List;)V", "getBasicInfo", "()Lnet/one97/paytm/ups/network/model/consent/BasicInfo;", "getPreferences", "()Ljava/util/List;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ConsentStatusResponse {
    private final BasicInfo basicInfo;
    private final List<ConsentStatusPreference> preferences;

    public ConsentStatusResponse(BasicInfo basicInfo, List<ConsentStatusPreference> preferences) {
        Intrinsics.checkNotNullParameter(basicInfo, "basicInfo");
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        this.basicInfo = basicInfo;
        this.preferences = preferences;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConsentStatusResponse copy$default(ConsentStatusResponse consentStatusResponse, BasicInfo basicInfo, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            basicInfo = consentStatusResponse.basicInfo;
        }
        if ((i10 & 2) != 0) {
            list = consentStatusResponse.preferences;
        }
        return consentStatusResponse.copy(basicInfo, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BasicInfo getBasicInfo() {
        return this.basicInfo;
    }

    public final List<ConsentStatusPreference> component2() {
        return this.preferences;
    }

    public final ConsentStatusResponse copy(BasicInfo basicInfo, List<ConsentStatusPreference> preferences) {
        Intrinsics.checkNotNullParameter(basicInfo, "basicInfo");
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        return new ConsentStatusResponse(basicInfo, preferences);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConsentStatusResponse)) {
            return false;
        }
        ConsentStatusResponse consentStatusResponse = (ConsentStatusResponse) other;
        return Intrinsics.areEqual(this.basicInfo, consentStatusResponse.basicInfo) && Intrinsics.areEqual(this.preferences, consentStatusResponse.preferences);
    }

    public final BasicInfo getBasicInfo() {
        return this.basicInfo;
    }

    public final List<ConsentStatusPreference> getPreferences() {
        return this.preferences;
    }

    public int hashCode() {
        return (this.basicInfo.hashCode() * 31) + this.preferences.hashCode();
    }

    public String toString() {
        return "ConsentStatusResponse(basicInfo=" + this.basicInfo + ", preferences=" + this.preferences + ")";
    }
}
