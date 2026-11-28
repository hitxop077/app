package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJb\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0011\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0012\u0010\rR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0013\u0010\rR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0014\u0010\r¨\u0006$"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/PaddingValues;", "", "all", "", "start", SFConstants.TOP, "end", "bottom", "horizontal", "vertical", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getAll", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStart", "getTop", "getEnd", "getBottom", "getHorizontal", "getVertical", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/paytm/sprint/sdk/sdui/engine/PaddingValues;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaddingValues {
    public static final int $stable = 0;
    private final Integer all;
    private final Integer bottom;
    private final Integer end;
    private final Integer horizontal;
    private final Integer start;
    private final Integer top;
    private final Integer vertical;

    public PaddingValues() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ PaddingValues copy$default(PaddingValues paddingValues, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = paddingValues.all;
        }
        if ((i10 & 2) != 0) {
            num2 = paddingValues.start;
        }
        if ((i10 & 4) != 0) {
            num3 = paddingValues.top;
        }
        if ((i10 & 8) != 0) {
            num4 = paddingValues.end;
        }
        if ((i10 & 16) != 0) {
            num5 = paddingValues.bottom;
        }
        if ((i10 & 32) != 0) {
            num6 = paddingValues.horizontal;
        }
        if ((i10 & 64) != 0) {
            num7 = paddingValues.vertical;
        }
        Integer num8 = num6;
        Integer num9 = num7;
        Integer num10 = num5;
        Integer num11 = num3;
        return paddingValues.copy(num, num2, num11, num4, num10, num8, num9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getAll() {
        return this.all;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getEnd() {
        return this.end;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getBottom() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getHorizontal() {
        return this.horizontal;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getVertical() {
        return this.vertical;
    }

    public final PaddingValues copy(Integer all, Integer start, Integer top, Integer end, Integer bottom, Integer horizontal, Integer vertical) {
        return new PaddingValues(all, start, top, end, bottom, horizontal, vertical);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaddingValues)) {
            return false;
        }
        PaddingValues paddingValues = (PaddingValues) other;
        return Intrinsics.areEqual(this.all, paddingValues.all) && Intrinsics.areEqual(this.start, paddingValues.start) && Intrinsics.areEqual(this.top, paddingValues.top) && Intrinsics.areEqual(this.end, paddingValues.end) && Intrinsics.areEqual(this.bottom, paddingValues.bottom) && Intrinsics.areEqual(this.horizontal, paddingValues.horizontal) && Intrinsics.areEqual(this.vertical, paddingValues.vertical);
    }

    public final Integer getAll() {
        return this.all;
    }

    public final Integer getBottom() {
        return this.bottom;
    }

    public final Integer getEnd() {
        return this.end;
    }

    public final Integer getHorizontal() {
        return this.horizontal;
    }

    public final Integer getStart() {
        return this.start;
    }

    public final Integer getTop() {
        return this.top;
    }

    public final Integer getVertical() {
        return this.vertical;
    }

    public int hashCode() {
        Integer num = this.all;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.start;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.top;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.end;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.bottom;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.horizontal;
        int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.vertical;
        return iHashCode6 + (num7 != null ? num7.hashCode() : 0);
    }

    public String toString() {
        return "PaddingValues(all=" + this.all + ", start=" + this.start + ", top=" + this.top + ", end=" + this.end + ", bottom=" + this.bottom + ", horizontal=" + this.horizontal + ", vertical=" + this.vertical + ")";
    }

    public PaddingValues(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7) {
        this.all = num;
        this.start = num2;
        this.top = num3;
        this.end = num4;
        this.bottom = num5;
        this.horizontal = num6;
        this.vertical = num7;
    }

    public /* synthetic */ PaddingValues(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : num3, (i10 & 8) != 0 ? null : num4, (i10 & 16) != 0 ? null : num5, (i10 & 32) != 0 ? null : num6, (i10 & 64) != 0 ? null : num7);
    }
}
