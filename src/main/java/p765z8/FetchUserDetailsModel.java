package p765z8;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: z8.XbU7b, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000f\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"}, d2 = {"Lz8/XbU7b;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/oauth/networkmodule/OauthDataModel;", "", "userId", "Lz8/N1vNRFSd;", "defaultInfo", "<init>", "(Ljava/lang/String;Lz8/N1vNRFSd;)V", "component1", "()Ljava/lang/String;", "component2", "()Lz8/N1vNRFSd;", "copy", "(Ljava/lang/String;Lz8/N1vNRFSd;)Lz8/XbU7b;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUserId", "Lz8/N1vNRFSd;", "getDefaultInfo", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FetchUserDetailsModel extends PBNetworkDataModel {

    @SerializedName("defaultInfo")
    private final DefaultInfoModel defaultInfo;

    @SerializedName("userId")
    private final String userId;

    public FetchUserDetailsModel() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ FetchUserDetailsModel copy$default(FetchUserDetailsModel fetchUserDetailsModel, String str, DefaultInfoModel defaultInfoModel, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = fetchUserDetailsModel.userId;
        }
        if ((i10 & 2) != 0) {
            defaultInfoModel = fetchUserDetailsModel.defaultInfo;
        }
        return fetchUserDetailsModel.copy(str, defaultInfoModel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DefaultInfoModel getDefaultInfo() {
        return this.defaultInfo;
    }

    public final FetchUserDetailsModel copy(String userId, DefaultInfoModel defaultInfo) {
        return new FetchUserDetailsModel(userId, defaultInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchUserDetailsModel)) {
            return false;
        }
        FetchUserDetailsModel fetchUserDetailsModel = (FetchUserDetailsModel) other;
        return Intrinsics.areEqual(this.userId, fetchUserDetailsModel.userId) && Intrinsics.areEqual(this.defaultInfo, fetchUserDetailsModel.defaultInfo);
    }

    public final DefaultInfoModel getDefaultInfo() {
        return this.defaultInfo;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        String str = this.userId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        DefaultInfoModel defaultInfoModel = this.defaultInfo;
        return iHashCode + (defaultInfoModel != null ? defaultInfoModel.hashCode() : 0);
    }

    public String toString() {
        return "FetchUserDetailsModel(userId=" + this.userId + ", defaultInfo=" + this.defaultInfo + ")";
    }

    public /* synthetic */ FetchUserDetailsModel(String str, DefaultInfoModel defaultInfoModel, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : defaultInfoModel);
    }

    public FetchUserDetailsModel(String str, DefaultInfoModel defaultInfoModel) {
        this.userId = str;
        this.defaultInfo = defaultInfoModel;
    }
}
