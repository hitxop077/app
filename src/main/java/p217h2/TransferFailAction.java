package p217h2;

import N2.MY3jR;
import com.google.gson.annotations.SerializedName;
import com.paytm.android.chat.utils.Jg4Z0Io9;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: h2.B7egvu, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0015J^\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0015J\u0010\u0010 \u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010\u0018R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b-\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b.\u0010\u0015¨\u0006/"}, d2 = {"Lh2/B7egvu;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "ctaDeeplink", "ctaTitle", "", "displayType", "", "err", "rollout", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;)V", "", "canShowTransferFailAction", "()Z", "errorType", "showOnAllCardWithErrorType", "(Ljava/lang/String;)Z", "showOnLastCardWithErrorType", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Integer;", "component4", "()Ljava/util/List;", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;)Lh2/B7egvu;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCtaDeeplink", "getCtaTitle", "Ljava/lang/Integer;", "getDisplayType", "Ljava/util/List;", "getErr", "getRollout", "getTitle", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TransferFailAction implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("cta_deeplink")
    private final String ctaDeeplink;

    @SerializedName("cta_title")
    private final String ctaTitle;

    @SerializedName("displayType")
    private final Integer displayType;

    @SerializedName("err")
    private final List<String> err;

    @SerializedName("rollout")
    private final Integer rollout;

    @SerializedName("title")
    private final String title;

    public TransferFailAction(String str, String str2, Integer num, List<String> list, Integer num2, String str3) {
        this.ctaDeeplink = str;
        this.ctaTitle = str2;
        this.displayType = num;
        this.err = list;
        this.rollout = num2;
        this.title = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TransferFailAction copy$default(TransferFailAction transferFailAction, String str, String str2, Integer num, List list, Integer num2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = transferFailAction.ctaDeeplink;
        }
        if ((i10 & 2) != 0) {
            str2 = transferFailAction.ctaTitle;
        }
        if ((i10 & 4) != 0) {
            num = transferFailAction.displayType;
        }
        if ((i10 & 8) != 0) {
            list = transferFailAction.err;
        }
        if ((i10 & 16) != 0) {
            num2 = transferFailAction.rollout;
        }
        if ((i10 & 32) != 0) {
            str3 = transferFailAction.title;
        }
        Integer num3 = num2;
        String str4 = str3;
        return transferFailAction.copy(str, str2, num, list, num3, str4);
    }

    public final boolean canShowTransferFailAction() {
        return Jg4Z0Io9.eszJ2B0a.eszJ2B0a(this.rollout, MY3jR.eszJ2B0a().mK94T().eImdmIyv());
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCtaDeeplink() {
        return this.ctaDeeplink;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCtaTitle() {
        return this.ctaTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getDisplayType() {
        return this.displayType;
    }

    public final List<String> component4() {
        return this.err;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getRollout() {
        return this.rollout;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final TransferFailAction copy(String ctaDeeplink, String ctaTitle, Integer displayType, List<String> err, Integer rollout, String title) {
        return new TransferFailAction(ctaDeeplink, ctaTitle, displayType, err, rollout, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferFailAction)) {
            return false;
        }
        TransferFailAction transferFailAction = (TransferFailAction) other;
        return Intrinsics.areEqual(this.ctaDeeplink, transferFailAction.ctaDeeplink) && Intrinsics.areEqual(this.ctaTitle, transferFailAction.ctaTitle) && Intrinsics.areEqual(this.displayType, transferFailAction.displayType) && Intrinsics.areEqual(this.err, transferFailAction.err) && Intrinsics.areEqual(this.rollout, transferFailAction.rollout) && Intrinsics.areEqual(this.title, transferFailAction.title);
    }

    public final String getCtaDeeplink() {
        return this.ctaDeeplink;
    }

    public final String getCtaTitle() {
        return this.ctaTitle;
    }

    public final Integer getDisplayType() {
        return this.displayType;
    }

    public final List<String> getErr() {
        return this.err;
    }

    public final Integer getRollout() {
        return this.rollout;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.ctaDeeplink;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ctaTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.displayType;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<String> list = this.err;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.rollout;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.title;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final boolean showOnAllCardWithErrorType(String errorType) {
        List<String> list;
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Integer num = this.displayType;
        return num != null && num.intValue() == 1 && (list = this.err) != null && list.contains(errorType);
    }

    public final boolean showOnLastCardWithErrorType(String errorType) {
        List<String> list;
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Integer num = this.displayType;
        return num != null && num.intValue() == 2 && (list = this.err) != null && list.contains(errorType);
    }

    public String toString() {
        return "TransferFailAction(ctaDeeplink=" + this.ctaDeeplink + ", ctaTitle=" + this.ctaTitle + ", displayType=" + this.displayType + ", err=" + this.err + ", rollout=" + this.rollout + ", title=" + this.title + ")";
    }
}
