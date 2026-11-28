package com.paytm.sprint.sdk.analytics;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJN\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\u00182\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0012\u0010\rR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0013\u0010\rR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0019¨\u0006&"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/AnalyticsItemScope;", "", "itemIndex", "", p497q7.SFMiYa.EXTRA_INTENT_ITEM_COUNT, "ancestorItems", "", "Lkotlinx/serialization/json/JsonElement;", "parentItemIndex", "parentItemCount", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getItemIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getItemCount", "getAncestorItems", "()Ljava/util/List;", "getParentItemIndex", "getParentItemCount", "parentItem", "getParentItem", "()Lkotlinx/serialization/json/JsonElement;", "isEmpty", "", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/paytm/sprint/sdk/analytics/AnalyticsItemScope;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AnalyticsItemScope {
    public static final int $stable = 8;
    private final List<JsonElement> ancestorItems;
    private final Integer itemCount;
    private final Integer itemIndex;
    private final Integer parentItemCount;
    private final Integer parentItemIndex;

    public AnalyticsItemScope() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnalyticsItemScope copy$default(AnalyticsItemScope analyticsItemScope, Integer num, Integer num2, List list, Integer num3, Integer num4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = analyticsItemScope.itemIndex;
        }
        if ((i10 & 2) != 0) {
            num2 = analyticsItemScope.itemCount;
        }
        if ((i10 & 4) != 0) {
            list = analyticsItemScope.ancestorItems;
        }
        if ((i10 & 8) != 0) {
            num3 = analyticsItemScope.parentItemIndex;
        }
        if ((i10 & 16) != 0) {
            num4 = analyticsItemScope.parentItemCount;
        }
        Integer num5 = num4;
        List list2 = list;
        return analyticsItemScope.copy(num, num2, list2, num3, num5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getItemIndex() {
        return this.itemIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getItemCount() {
        return this.itemCount;
    }

    public final List<JsonElement> component3() {
        return this.ancestorItems;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getParentItemIndex() {
        return this.parentItemIndex;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getParentItemCount() {
        return this.parentItemCount;
    }

    public final AnalyticsItemScope copy(Integer itemIndex, Integer itemCount, List<? extends JsonElement> ancestorItems, Integer parentItemIndex, Integer parentItemCount) {
        Intrinsics.checkNotNullParameter(ancestorItems, "ancestorItems");
        return new AnalyticsItemScope(itemIndex, itemCount, ancestorItems, parentItemIndex, parentItemCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsItemScope)) {
            return false;
        }
        AnalyticsItemScope analyticsItemScope = (AnalyticsItemScope) other;
        return Intrinsics.areEqual(this.itemIndex, analyticsItemScope.itemIndex) && Intrinsics.areEqual(this.itemCount, analyticsItemScope.itemCount) && Intrinsics.areEqual(this.ancestorItems, analyticsItemScope.ancestorItems) && Intrinsics.areEqual(this.parentItemIndex, analyticsItemScope.parentItemIndex) && Intrinsics.areEqual(this.parentItemCount, analyticsItemScope.parentItemCount);
    }

    public final List<JsonElement> getAncestorItems() {
        return this.ancestorItems;
    }

    public final Integer getItemCount() {
        return this.itemCount;
    }

    public final Integer getItemIndex() {
        return this.itemIndex;
    }

    public final JsonElement getParentItem() {
        return (JsonElement) CollectionsKt.firstOrNull((List) this.ancestorItems);
    }

    public final Integer getParentItemCount() {
        return this.parentItemCount;
    }

    public final Integer getParentItemIndex() {
        return this.parentItemIndex;
    }

    public int hashCode() {
        Integer num = this.itemIndex;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.itemCount;
        int iHashCode2 = (((iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31) + this.ancestorItems.hashCode()) * 31;
        Integer num3 = this.parentItemIndex;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.parentItemCount;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    public final boolean isEmpty() {
        return this.itemIndex == null && this.itemCount == null && this.ancestorItems.isEmpty() && this.parentItemIndex == null && this.parentItemCount == null;
    }

    public String toString() {
        return "AnalyticsItemScope(itemIndex=" + this.itemIndex + ", itemCount=" + this.itemCount + ", ancestorItems=" + this.ancestorItems + ", parentItemIndex=" + this.parentItemIndex + ", parentItemCount=" + this.parentItemCount + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnalyticsItemScope(Integer num, Integer num2, List<? extends JsonElement> ancestorItems, Integer num3, Integer num4) {
        Intrinsics.checkNotNullParameter(ancestorItems, "ancestorItems");
        this.itemIndex = num;
        this.itemCount = num2;
        this.ancestorItems = ancestorItems;
        this.parentItemIndex = num3;
        this.parentItemCount = num4;
    }

    public /* synthetic */ AnalyticsItemScope(Integer num, Integer num2, List list, Integer num3, Integer num4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? CollectionsKt.emptyList() : list, (i10 & 8) != 0 ? null : num3, (i10 & 16) != 0 ? null : num4);
    }
}
