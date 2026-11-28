package net.one97.storefront.utils;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/one97/storefront/utils/SmartGrid2XNCardRow;", "", "subView", "Lnet/one97/storefront/modal/sfcommon/View;", "items", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "<init>", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/List;)V", "getSubView", "()Lnet/one97/storefront/modal/sfcommon/View;", "getItems", "()Ljava/util/List;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SmartGrid2XNCardRow {
    public static final int $stable = 8;
    private final List<Item> items;
    private final View subView;

    /* JADX WARN: Multi-variable type inference failed */
    public SmartGrid2XNCardRow(View subView, List<? extends Item> items) {
        Intrinsics.checkNotNullParameter(subView, "subView");
        Intrinsics.checkNotNullParameter(items, "items");
        this.subView = subView;
        this.items = items;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SmartGrid2XNCardRow copy$default(SmartGrid2XNCardRow smartGrid2XNCardRow, View view, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            view = smartGrid2XNCardRow.subView;
        }
        if ((i10 & 2) != 0) {
            list = smartGrid2XNCardRow.items;
        }
        return smartGrid2XNCardRow.copy(view, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final View getSubView() {
        return this.subView;
    }

    public final List<Item> component2() {
        return this.items;
    }

    public final SmartGrid2XNCardRow copy(View subView, List<? extends Item> items) {
        Intrinsics.checkNotNullParameter(subView, "subView");
        Intrinsics.checkNotNullParameter(items, "items");
        return new SmartGrid2XNCardRow(subView, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartGrid2XNCardRow)) {
            return false;
        }
        SmartGrid2XNCardRow smartGrid2XNCardRow = (SmartGrid2XNCardRow) other;
        return Intrinsics.areEqual(this.subView, smartGrid2XNCardRow.subView) && Intrinsics.areEqual(this.items, smartGrid2XNCardRow.items);
    }

    public final List<Item> getItems() {
        return this.items;
    }

    public final View getSubView() {
        return this.subView;
    }

    public int hashCode() {
        return (this.subView.hashCode() * 31) + this.items.hashCode();
    }

    public String toString() {
        return "SmartGrid2XNCardRow(subView=" + this.subView + ", items=" + this.items + ")";
    }
}
