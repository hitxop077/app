package p482pn;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: pn.W7Cnq5, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, d2 = {"Lpn/W7Cnq5;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lpn/AAnYcst;", "basicInfo", "", "Lpn/XbU7b;", "preferences", "<init>", "(Lpn/AAnYcst;Ljava/util/List;)V", "component1", "()Lpn/AAnYcst;", "component2", "()Ljava/util/List;", "copy", "(Lpn/AAnYcst;Ljava/util/List;)Lpn/W7Cnq5;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lpn/AAnYcst;", "getBasicInfo", "Ljava/util/List;", "getPreferences", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ConsentStatusResponse extends IJRPaytmDataModel {

    @SerializedName("basicInfo")
    private final BasicInfo basicInfo;

    @SerializedName("preferences")
    private final List<XbU7b> preferences;

    public ConsentStatusResponse(BasicInfo basicInfo, List<XbU7b> preferences) {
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

    public final List<XbU7b> component2() {
        return this.preferences;
    }

    public final ConsentStatusResponse copy(BasicInfo basicInfo, List<XbU7b> preferences) {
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

    public final List<XbU7b> getPreferences() {
        return this.preferences;
    }

    public int hashCode() {
        return (this.basicInfo.hashCode() * 31) + this.preferences.hashCode();
    }

    public String toString() {
        return "ConsentStatusResponse(basicInfo=" + this.basicInfo + ", preferences=" + this.preferences + ")";
    }
}
