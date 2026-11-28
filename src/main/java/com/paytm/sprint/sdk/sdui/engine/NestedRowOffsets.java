package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/NestedRowOffsets;", "", "heightsPx", "", "spacingPx", "", "<init>", "([II)V", "offsets", "count", "getCount", "()I", "total", "getTotal", SFConstants.TOP, "index", "height", "indexAt", "y", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class NestedRowOffsets {
    private final int count;
    private final int[] heightsPx;
    private final int[] offsets;

    public NestedRowOffsets(int[] heightsPx, int i10) {
        Intrinsics.checkNotNullParameter(heightsPx, "heightsPx");
        this.heightsPx = heightsPx;
        int[] iArr = new int[heightsPx.length + 1];
        int length = heightsPx.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = i11;
            i11 += this.heightsPx[i12] + i10;
        }
        int[] iArr2 = this.heightsPx;
        iArr[iArr2.length] = iArr2.length != 0 ? i11 - i10 : 0;
        this.offsets = iArr;
        this.count = iArr2.length;
    }

    public final int getCount() {
        return this.count;
    }

    public final int getTotal() {
        return this.offsets[this.count];
    }

    public final int height(int index) {
        return this.heightsPx[index];
    }

    public final int indexAt(int y10) {
        int i10 = this.count;
        int i11 = 0;
        if (i10 == 0) {
            return 0;
        }
        int i12 = i10 - 1;
        while (i11 < i12) {
            int i13 = ((i11 + i12) + 1) >>> 1;
            if (this.offsets[i13] <= y10) {
                i11 = i13;
            } else {
                i12 = i13 - 1;
            }
        }
        return i11;
    }

    public final int top(int index) {
        return this.offsets[index];
    }
}
