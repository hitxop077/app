package net.one97.storefront.widgets.component.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lnet/one97/storefront/widgets/component/model/TooltipItemAddressModel;", "", "type", "", "index", "", "<init>", "(Ljava/lang/String;I)V", "getType", "()Ljava/lang/String;", "getIndex", "()I", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TooltipItemAddressModel {
    public static final int $stable = 0;
    public static final String TYPE_ITEM = "item";
    public static final String TYPE_SUBVIEW = "subview";
    public static final String TYPE_VIEW_ITEM = "view_item";
    private final int index;
    private final String type;

    public TooltipItemAddressModel(String type, int i10) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.index = i10;
    }

    public static /* synthetic */ TooltipItemAddressModel copy$default(TooltipItemAddressModel tooltipItemAddressModel, String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = tooltipItemAddressModel.type;
        }
        if ((i11 & 2) != 0) {
            i10 = tooltipItemAddressModel.index;
        }
        return tooltipItemAddressModel.copy(str, i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    public final TooltipItemAddressModel copy(String type, int index) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new TooltipItemAddressModel(type, index);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TooltipItemAddressModel)) {
            return false;
        }
        TooltipItemAddressModel tooltipItemAddressModel = (TooltipItemAddressModel) other;
        return Intrinsics.areEqual(this.type, tooltipItemAddressModel.type) && this.index == tooltipItemAddressModel.index;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + Integer.hashCode(this.index);
    }

    public String toString() {
        return "TooltipItemAddressModel(type=" + this.type + ", index=" + this.index + ")";
    }
}
