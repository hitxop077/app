package net.one97.paytm.moneytransfer.eas.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas.model.JQAVH, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b\"\u0004\b\u0018\u0010\u0006¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/model/JQAVH;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "Lnet/one97/paytm/moneytransfer/eas/model/GU39Hcg;", "easSurfaceErrors", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lnet/one97/paytm/moneytransfer/eas/model/JQAVH;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getEasSurfaceErrors", "setEasSurfaceErrors", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ErrorOnEasGTM implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("eas_surface_errors")
    private List<EasSurfaceErrors> easSurfaceErrors;

    public ErrorOnEasGTM() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ErrorOnEasGTM copy$default(ErrorOnEasGTM errorOnEasGTM, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = errorOnEasGTM.easSurfaceErrors;
        }
        return errorOnEasGTM.copy(list);
    }

    public final List<EasSurfaceErrors> component1() {
        return this.easSurfaceErrors;
    }

    public final ErrorOnEasGTM copy(List<EasSurfaceErrors> easSurfaceErrors) {
        return new ErrorOnEasGTM(easSurfaceErrors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ErrorOnEasGTM) && Intrinsics.areEqual(this.easSurfaceErrors, ((ErrorOnEasGTM) other).easSurfaceErrors);
    }

    public final List<EasSurfaceErrors> getEasSurfaceErrors() {
        return this.easSurfaceErrors;
    }

    public int hashCode() {
        List<EasSurfaceErrors> list = this.easSurfaceErrors;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final void setEasSurfaceErrors(List<EasSurfaceErrors> list) {
        this.easSurfaceErrors = list;
    }

    public String toString() {
        return "ErrorOnEasGTM(easSurfaceErrors=" + this.easSurfaceErrors + ")";
    }

    public ErrorOnEasGTM(List<EasSurfaceErrors> list) {
        this.easSurfaceErrors = list;
    }

    public /* synthetic */ ErrorOnEasGTM(List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list);
    }
}
