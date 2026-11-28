package net.one97.storefront.widgets.component.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lnet/one97/storefront/widgets/component/model/TooltipViewAddressModel;", "", "viewIndex", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "tooltipItemAddressModel", "Lnet/one97/storefront/widgets/component/model/TooltipItemAddressModel;", "<init>", "(ILnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/widgets/component/model/TooltipItemAddressModel;)V", "getViewIndex", "()I", "setViewIndex", "(I)V", "getView", "()Lnet/one97/storefront/modal/sfcommon/View;", "getTooltipItemAddressModel", "()Lnet/one97/storefront/widgets/component/model/TooltipItemAddressModel;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TooltipViewAddressModel {
    public static final int $stable = 8;
    private final TooltipItemAddressModel tooltipItemAddressModel;
    private final View view;
    private int viewIndex;

    public TooltipViewAddressModel(int i10, View view, TooltipItemAddressModel tooltipItemAddressModel) {
        this.viewIndex = i10;
        this.view = view;
        this.tooltipItemAddressModel = tooltipItemAddressModel;
    }

    public static /* synthetic */ TooltipViewAddressModel copy$default(TooltipViewAddressModel tooltipViewAddressModel, int i10, View view, TooltipItemAddressModel tooltipItemAddressModel, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = tooltipViewAddressModel.viewIndex;
        }
        if ((i11 & 2) != 0) {
            view = tooltipViewAddressModel.view;
        }
        if ((i11 & 4) != 0) {
            tooltipItemAddressModel = tooltipViewAddressModel.tooltipItemAddressModel;
        }
        return tooltipViewAddressModel.copy(i10, view, tooltipItemAddressModel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getViewIndex() {
        return this.viewIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final View getView() {
        return this.view;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TooltipItemAddressModel getTooltipItemAddressModel() {
        return this.tooltipItemAddressModel;
    }

    public final TooltipViewAddressModel copy(int viewIndex, View view, TooltipItemAddressModel tooltipItemAddressModel) {
        return new TooltipViewAddressModel(viewIndex, view, tooltipItemAddressModel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TooltipViewAddressModel)) {
            return false;
        }
        TooltipViewAddressModel tooltipViewAddressModel = (TooltipViewAddressModel) other;
        return this.viewIndex == tooltipViewAddressModel.viewIndex && Intrinsics.areEqual(this.view, tooltipViewAddressModel.view) && Intrinsics.areEqual(this.tooltipItemAddressModel, tooltipViewAddressModel.tooltipItemAddressModel);
    }

    public final TooltipItemAddressModel getTooltipItemAddressModel() {
        return this.tooltipItemAddressModel;
    }

    public final View getView() {
        return this.view;
    }

    public final int getViewIndex() {
        return this.viewIndex;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.viewIndex) * 31;
        View view = this.view;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        TooltipItemAddressModel tooltipItemAddressModel = this.tooltipItemAddressModel;
        return iHashCode2 + (tooltipItemAddressModel != null ? tooltipItemAddressModel.hashCode() : 0);
    }

    public final void setViewIndex(int i10) {
        this.viewIndex = i10;
    }

    public String toString() {
        return "TooltipViewAddressModel(viewIndex=" + this.viewIndex + ", view=" + this.view + ", tooltipItemAddressModel=" + this.tooltipItemAddressModel + ")";
    }

    public /* synthetic */ TooltipViewAddressModel(int i10, View view, TooltipItemAddressModel tooltipItemAddressModel, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, view, (i11 & 4) != 0 ? null : tooltipItemAddressModel);
    }
}
