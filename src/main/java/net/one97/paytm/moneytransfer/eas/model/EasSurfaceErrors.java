package net.one97.paytm.moneytransfer.eas.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas.model.GU39Hcg, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ@\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001dR*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010!R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\"\u0010\r\"\u0004\b#\u0010!¨\u0006$"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/model/GU39Hcg;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "errorCode", "", "Lnet/one97/paytm/moneytransfer/eas/model/HicDZW;", "ctaListSingle", "ctaListMultiple", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lnet/one97/paytm/moneytransfer/eas/model/GU39Hcg;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getErrorCode", "setErrorCode", "(Ljava/lang/String;)V", "Ljava/util/List;", "getCtaListSingle", "setCtaListSingle", "(Ljava/util/List;)V", "getCtaListMultiple", "setCtaListMultiple", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EasSurfaceErrors implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("cta_list_multiple")
    private List<ErrorActionType> ctaListMultiple;

    @SerializedName("cta_list_single")
    private List<ErrorActionType> ctaListSingle;

    @SerializedName("error_code")
    private String errorCode;

    public EasSurfaceErrors() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EasSurfaceErrors copy$default(EasSurfaceErrors easSurfaceErrors, String str, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = easSurfaceErrors.errorCode;
        }
        if ((i10 & 2) != 0) {
            list = easSurfaceErrors.ctaListSingle;
        }
        if ((i10 & 4) != 0) {
            list2 = easSurfaceErrors.ctaListMultiple;
        }
        return easSurfaceErrors.copy(str, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    public final List<ErrorActionType> component2() {
        return this.ctaListSingle;
    }

    public final List<ErrorActionType> component3() {
        return this.ctaListMultiple;
    }

    public final EasSurfaceErrors copy(String errorCode, List<ErrorActionType> ctaListSingle, List<ErrorActionType> ctaListMultiple) {
        return new EasSurfaceErrors(errorCode, ctaListSingle, ctaListMultiple);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EasSurfaceErrors)) {
            return false;
        }
        EasSurfaceErrors easSurfaceErrors = (EasSurfaceErrors) other;
        return Intrinsics.areEqual(this.errorCode, easSurfaceErrors.errorCode) && Intrinsics.areEqual(this.ctaListSingle, easSurfaceErrors.ctaListSingle) && Intrinsics.areEqual(this.ctaListMultiple, easSurfaceErrors.ctaListMultiple);
    }

    public final List<ErrorActionType> getCtaListMultiple() {
        return this.ctaListMultiple;
    }

    public final List<ErrorActionType> getCtaListSingle() {
        return this.ctaListSingle;
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public int hashCode() {
        String str = this.errorCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ErrorActionType> list = this.ctaListSingle;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<ErrorActionType> list2 = this.ctaListMultiple;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setCtaListMultiple(List<ErrorActionType> list) {
        this.ctaListMultiple = list;
    }

    public final void setCtaListSingle(List<ErrorActionType> list) {
        this.ctaListSingle = list;
    }

    public final void setErrorCode(String str) {
        this.errorCode = str;
    }

    public String toString() {
        return "EasSurfaceErrors(errorCode=" + this.errorCode + ", ctaListSingle=" + this.ctaListSingle + ", ctaListMultiple=" + this.ctaListMultiple + ")";
    }

    public EasSurfaceErrors(String str, List<ErrorActionType> list, List<ErrorActionType> list2) {
        this.errorCode = str;
        this.ctaListSingle = list;
        this.ctaListMultiple = list2;
    }

    public /* synthetic */ EasSurfaceErrors(String str, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : list2);
    }
}
