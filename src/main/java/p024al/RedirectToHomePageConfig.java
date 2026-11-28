package p024al;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: al.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lal/AAnYcst;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "deeplink", "", "redirectionTimeSec", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lal/AAnYcst;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDeeplink", "setDeeplink", "(Ljava/lang/String;)V", "Ljava/lang/Integer;", "getRedirectionTimeSec", "setRedirectionTimeSec", "(Ljava/lang/Integer;)V", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RedirectToHomePageConfig implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("deeplink")
    private String deeplink;

    @SerializedName("redirection_time")
    private Integer redirectionTimeSec;

    public RedirectToHomePageConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ RedirectToHomePageConfig copy$default(RedirectToHomePageConfig redirectToHomePageConfig, String str, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = redirectToHomePageConfig.deeplink;
        }
        if ((i10 & 2) != 0) {
            num = redirectToHomePageConfig.redirectionTimeSec;
        }
        return redirectToHomePageConfig.copy(str, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getRedirectionTimeSec() {
        return this.redirectionTimeSec;
    }

    public final RedirectToHomePageConfig copy(String deeplink, Integer redirectionTimeSec) {
        return new RedirectToHomePageConfig(deeplink, redirectionTimeSec);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RedirectToHomePageConfig)) {
            return false;
        }
        RedirectToHomePageConfig redirectToHomePageConfig = (RedirectToHomePageConfig) other;
        return Intrinsics.areEqual(this.deeplink, redirectToHomePageConfig.deeplink) && Intrinsics.areEqual(this.redirectionTimeSec, redirectToHomePageConfig.redirectionTimeSec);
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final Integer getRedirectionTimeSec() {
        return this.redirectionTimeSec;
    }

    public int hashCode() {
        String str = this.deeplink;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.redirectionTimeSec;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final void setDeeplink(String str) {
        this.deeplink = str;
    }

    public final void setRedirectionTimeSec(Integer num) {
        this.redirectionTimeSec = num;
    }

    public String toString() {
        return "RedirectToHomePageConfig(deeplink=" + this.deeplink + ", redirectionTimeSec=" + this.redirectionTimeSec + ")";
    }

    public RedirectToHomePageConfig(String str, Integer num) {
        this.deeplink = str;
        this.redirectionTimeSec = num;
    }

    public /* synthetic */ RedirectToHomePageConfig(String str, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : num);
    }
}
