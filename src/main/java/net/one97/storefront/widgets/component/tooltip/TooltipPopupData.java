package net.one97.storefront.widgets.component.tooltip;

import android.view.View;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0000H\u0096\u0002J\u0013\u0010!\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\"H\u0096\u0002J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J\u001b\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003Ja\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\t\u0010+\u001a\u00020\u0007HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u001bR#\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013¨\u0006-"}, d2 = {"Lnet/one97/storefront/widgets/component/tooltip/TooltipPopupData;", "", "id", "", "anchor", "Landroid/view/View;", "viewPosition", "", "itemPosition", "isShown", "", "tooltipMap", "", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/Item;", "viewId", "<init>", "(Ljava/lang/String;Landroid/view/View;IIZLjava/util/Map;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getAnchor", "()Landroid/view/View;", "getViewPosition", "()I", "setViewPosition", "(I)V", "getItemPosition", "()Z", "getTooltipMap", "()Ljava/util/Map;", "getViewId", "compareTo", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "hashCode", "toString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TooltipPopupData implements Comparable<TooltipPopupData> {
    public static final int $stable = 8;
    private final View anchor;
    private final String id;
    private final boolean isShown;
    private final int itemPosition;
    private final Map<String, ArrayList<Item>> tooltipMap;
    private final String viewId;
    private int viewPosition;

    /* JADX WARN: Multi-variable type inference failed */
    public TooltipPopupData(String id2, View anchor, int i10, int i11, boolean z10, Map<String, ? extends ArrayList<Item>> tooltipMap, String viewId) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(tooltipMap, "tooltipMap");
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        this.id = id2;
        this.anchor = anchor;
        this.viewPosition = i10;
        this.itemPosition = i11;
        this.isShown = z10;
        this.tooltipMap = tooltipMap;
        this.viewId = viewId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TooltipPopupData copy$default(TooltipPopupData tooltipPopupData, String str, View view, int i10, int i11, boolean z10, Map map, String str2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = tooltipPopupData.id;
        }
        if ((i12 & 2) != 0) {
            view = tooltipPopupData.anchor;
        }
        if ((i12 & 4) != 0) {
            i10 = tooltipPopupData.viewPosition;
        }
        if ((i12 & 8) != 0) {
            i11 = tooltipPopupData.itemPosition;
        }
        if ((i12 & 16) != 0) {
            z10 = tooltipPopupData.isShown;
        }
        if ((i12 & 32) != 0) {
            map = tooltipPopupData.tooltipMap;
        }
        if ((i12 & 64) != 0) {
            str2 = tooltipPopupData.viewId;
        }
        Map map2 = map;
        String str3 = str2;
        boolean z11 = z10;
        int i13 = i10;
        return tooltipPopupData.copy(str, view, i13, i11, z11, map2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final View getAnchor() {
        return this.anchor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getViewPosition() {
        return this.viewPosition;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getItemPosition() {
        return this.itemPosition;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsShown() {
        return this.isShown;
    }

    public final Map<String, ArrayList<Item>> component6() {
        return this.tooltipMap;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getViewId() {
        return this.viewId;
    }

    public final TooltipPopupData copy(String id2, View anchor, int viewPosition, int itemPosition, boolean isShown, Map<String, ? extends ArrayList<Item>> tooltipMap, String viewId) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(tooltipMap, "tooltipMap");
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        return new TooltipPopupData(id2, anchor, viewPosition, itemPosition, isShown, tooltipMap, viewId);
    }

    public boolean equals(Object other) {
        return (other instanceof TooltipPopupData) && this.id.equals(((TooltipPopupData) other).id);
    }

    public final View getAnchor() {
        return this.anchor;
    }

    public final String getId() {
        return this.id;
    }

    public final int getItemPosition() {
        return this.itemPosition;
    }

    public final Map<String, ArrayList<Item>> getTooltipMap() {
        return this.tooltipMap;
    }

    public final String getViewId() {
        return this.viewId;
    }

    public final int getViewPosition() {
        return this.viewPosition;
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.anchor.hashCode()) * 31) + Integer.hashCode(this.viewPosition)) * 31) + Integer.hashCode(this.itemPosition)) * 31) + Boolean.hashCode(this.isShown)) * 31) + this.tooltipMap.hashCode()) * 31) + this.viewId.hashCode();
    }

    public final boolean isShown() {
        return this.isShown;
    }

    public final void setViewPosition(int i10) {
        this.viewPosition = i10;
    }

    public String toString() {
        return "TooltipPopupData(id=" + this.id + ", anchor=" + this.anchor + ", viewPosition=" + this.viewPosition + ", itemPosition=" + this.itemPosition + ", isShown=" + this.isShown + ", tooltipMap=" + this.tooltipMap + ", viewId=" + this.viewId + ")";
    }

    @Override // java.lang.Comparable
    public int compareTo(TooltipPopupData other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int i10 = this.viewPosition;
        int i11 = other.viewPosition;
        return i10 != i11 ? i10 - i11 : this.itemPosition - other.itemPosition;
    }
}
