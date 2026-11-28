package Ef;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Ef.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0018\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJF\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\u000bR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006!"}, d2 = {"LEf/RFQ3AA8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "errorMsg", "ctaLabel", "ctaAction", "", "errorCodes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/Set;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)LEf/RFQ3AA8;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getErrorMsg", "getCtaLabel", "getCtaAction", "Ljava/util/Set;", "getErrorCodes", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ErrorMessageConfigModel extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("ctaAction")
    private final String ctaAction;

    @SerializedName("ctaLabel")
    private final String ctaLabel;

    @SerializedName("errorCodes")
    private final Set<String> errorCodes;

    @SerializedName("errorMsg")
    private final String errorMsg;

    public ErrorMessageConfigModel() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ErrorMessageConfigModel copy$default(ErrorMessageConfigModel errorMessageConfigModel, String str, String str2, String str3, Set set, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = errorMessageConfigModel.errorMsg;
        }
        if ((i10 & 2) != 0) {
            str2 = errorMessageConfigModel.ctaLabel;
        }
        if ((i10 & 4) != 0) {
            str3 = errorMessageConfigModel.ctaAction;
        }
        if ((i10 & 8) != 0) {
            set = errorMessageConfigModel.errorCodes;
        }
        return errorMessageConfigModel.copy(str, str2, str3, set);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCtaAction() {
        return this.ctaAction;
    }

    public final Set<String> component4() {
        return this.errorCodes;
    }

    public final ErrorMessageConfigModel copy(String errorMsg, String ctaLabel, String ctaAction, Set<String> errorCodes) {
        return new ErrorMessageConfigModel(errorMsg, ctaLabel, ctaAction, errorCodes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorMessageConfigModel)) {
            return false;
        }
        ErrorMessageConfigModel errorMessageConfigModel = (ErrorMessageConfigModel) other;
        return Intrinsics.areEqual(this.errorMsg, errorMessageConfigModel.errorMsg) && Intrinsics.areEqual(this.ctaLabel, errorMessageConfigModel.ctaLabel) && Intrinsics.areEqual(this.ctaAction, errorMessageConfigModel.ctaAction) && Intrinsics.areEqual(this.errorCodes, errorMessageConfigModel.errorCodes);
    }

    public final String getCtaAction() {
        return this.ctaAction;
    }

    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    public final Set<String> getErrorCodes() {
        return this.errorCodes;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public int hashCode() {
        String str = this.errorMsg;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ctaLabel;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ctaAction;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Set<String> set = this.errorCodes;
        return iHashCode3 + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        return "ErrorMessageConfigModel(errorMsg=" + this.errorMsg + ", ctaLabel=" + this.ctaLabel + ", ctaAction=" + this.ctaAction + ", errorCodes=" + this.errorCodes + ")";
    }

    public /* synthetic */ ErrorMessageConfigModel(String str, String str2, String str3, Set set, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : set);
    }

    public ErrorMessageConfigModel(String str, String str2, String str3, Set<String> set) {
        this.errorMsg = str;
        this.ctaLabel = str2;
        this.ctaAction = str3;
        this.errorCodes = set;
    }
}
