package net.one97.storefront.modal;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lnet/one97/storefront/modal/PageDataModel;", "", "separatorHeight", "", "separatorColor", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "getSeparatorHeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSeparatorColor", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/String;)Lnet/one97/storefront/modal/PageDataModel;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PageDataModel {
    public static final int $stable = 0;
    private final String separatorColor;
    private final Integer separatorHeight;

    public PageDataModel() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ PageDataModel copy$default(PageDataModel pageDataModel, Integer num, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = pageDataModel.separatorHeight;
        }
        if ((i10 & 2) != 0) {
            str = pageDataModel.separatorColor;
        }
        return pageDataModel.copy(num, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getSeparatorHeight() {
        return this.separatorHeight;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSeparatorColor() {
        return this.separatorColor;
    }

    public final PageDataModel copy(Integer separatorHeight, String separatorColor) {
        return new PageDataModel(separatorHeight, separatorColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageDataModel)) {
            return false;
        }
        PageDataModel pageDataModel = (PageDataModel) other;
        return Intrinsics.areEqual(this.separatorHeight, pageDataModel.separatorHeight) && Intrinsics.areEqual(this.separatorColor, pageDataModel.separatorColor);
    }

    public final String getSeparatorColor() {
        return this.separatorColor;
    }

    public final Integer getSeparatorHeight() {
        return this.separatorHeight;
    }

    public int hashCode() {
        Integer num = this.separatorHeight;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.separatorColor;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "PageDataModel(separatorHeight=" + this.separatorHeight + ", separatorColor=" + this.separatorColor + ")";
    }

    public PageDataModel(Integer num, String str) {
        this.separatorHeight = num;
        this.separatorColor = str;
    }

    public /* synthetic */ PageDataModel(Integer num, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : str);
    }
}
