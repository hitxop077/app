package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/ParentContextValues;", "", TooltipItemAddressModel.TYPE_ITEM, "", "index", "", "count", "<init>", "(Ljava/lang/String;II)V", "getItem", "()Ljava/lang/String;", "getIndex", "()I", "getCount", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ParentContextValues {
    public static final int $stable = 0;
    private final int count;
    private final int index;
    private final String item;

    public ParentContextValues(String item, int i10, int i11) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.item = item;
        this.index = i10;
        this.count = i11;
    }

    public static /* synthetic */ ParentContextValues copy$default(ParentContextValues parentContextValues, String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = parentContextValues.item;
        }
        if ((i12 & 2) != 0) {
            i10 = parentContextValues.index;
        }
        if ((i12 & 4) != 0) {
            i11 = parentContextValues.count;
        }
        return parentContextValues.copy(str, i10, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItem() {
        return this.item;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    public final ParentContextValues copy(String item, int index, int count) {
        Intrinsics.checkNotNullParameter(item, "item");
        return new ParentContextValues(item, index, count);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParentContextValues)) {
            return false;
        }
        ParentContextValues parentContextValues = (ParentContextValues) other;
        return Intrinsics.areEqual(this.item, parentContextValues.item) && this.index == parentContextValues.index && this.count == parentContextValues.count;
    }

    public final int getCount() {
        return this.count;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getItem() {
        return this.item;
    }

    public int hashCode() {
        return (((this.item.hashCode() * 31) + Integer.hashCode(this.index)) * 31) + Integer.hashCode(this.count);
    }

    public String toString() {
        return "ParentContextValues(item=" + this.item + ", index=" + this.index + ", count=" + this.count + ")";
    }

    public /* synthetic */ ParentContextValues(String str, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? 1 : i11);
    }
}
