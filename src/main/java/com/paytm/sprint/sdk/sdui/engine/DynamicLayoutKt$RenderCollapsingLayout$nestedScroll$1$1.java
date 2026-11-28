package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.network.CellularNetworkHelper;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u0010\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"com/paytm/sprint/sdk/sdui/engine/DynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1", "Landroidx/compose/ui/input/nestedscroll/MY3jR;", "Lfu36n3/W7Cnq5;", CellularNetworkHelper.OUTCOME_AVAILABLE, "Landroidx/compose/ui/input/nestedscroll/XbU7b;", "source", "onPreScroll-OzD1aCk", "(JI)J", "onPreScroll", "consumed", "onPostScroll-DzOQY0M", "(JJI)J", "onPostScroll", "Lfxz8mb/LksRT6;", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostFling", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1 implements androidx.compose.ui.input.nestedscroll.MY3jR {
    final /* synthetic */ String $behavior;
    final /* synthetic */ boolean $enableSnap;
    final /* synthetic */ float $expandedPx;
    final /* synthetic */ kotlinx.coroutines.QLaNltKD $flingScope;
    final /* synthetic */ androidx.compose.runtime.BcXKTU $heightPxState;
    final /* synthetic */ float $lowerPx;
    final /* synthetic */ androidx.compose.runtime.FjjWA4N $snapJobHolder;

    public DynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1(String str, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.BcXKTU bcXKTU, float f10, float f11, boolean z10, kotlinx.coroutines.QLaNltKD qLaNltKD) {
        this.$behavior = str;
        this.$snapJobHolder = fjjWA4N;
        this.$heightPxState = bcXKTU;
        this.$lowerPx = f10;
        this.$expandedPx = f11;
        this.$enableSnap = z10;
        this.$flingScope = qLaNltKD;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.ui.input.nestedscroll.MY3jR
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    public Object mo76onPostFlingRZ2iAVY(long j10, long j11, Continuation<? super fxz8mb.LksRT6> continuation) {
        DynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$1 dynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$1;
        float f10;
        if (continuation instanceof DynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$1) {
            dynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$1 = (DynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$1) continuation;
            int i10 = dynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$1.label = i10 - Integer.MIN_VALUE;
            } else {
                dynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$1 = new DynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$1(this, continuation);
            }
        } else {
            dynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$1 = new DynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$1(this, continuation);
        }
        Object obj = dynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = dynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$1.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.$enableSnap || Intrinsics.areEqual(this.$behavior, "pinned")) {
                return fxz8mb.LksRT6.aXYSYCVY(fxz8mb.LksRT6.aXYSYCVY.eszJ2B0a());
            }
            float fEszJ2B0a = this.$heightPxState.eszJ2B0a();
            if (fEszJ2B0a >= this.$expandedPx || fEszJ2B0a <= this.$lowerPx) {
                return fxz8mb.LksRT6.aXYSYCVY(fxz8mb.LksRT6.aXYSYCVY.eszJ2B0a());
            }
            float fRjljd6i = fxz8mb.LksRT6.rjljd6i(j10) + fxz8mb.LksRT6.rjljd6i(j11);
            if (fRjljd6i < -400.0f) {
                f10 = this.$lowerPx;
            } else if (fRjljd6i > 400.0f) {
                f10 = this.$expandedPx;
            } else {
                f10 = this.$expandedPx;
                float f11 = this.$lowerPx;
                if (fEszJ2B0a < (f10 + f11) / 2.0f) {
                    f10 = f11;
                }
            }
            kotlinx.coroutines.IDClkQ0 iDClkQ0 = (kotlinx.coroutines.IDClkQ0) this.$snapJobHolder.getValue();
            if (iDClkQ0 != null) {
                kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
            }
            kotlinx.coroutines.IDClkQ0 iDClkQ0ZDWsfFRp = kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$flingScope, null, null, new DynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$job$1(fEszJ2B0a, f10, this.$heightPxState, null), 3, null);
            this.$snapJobHolder.setValue(iDClkQ0ZDWsfFRp);
            dynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$1.label = 1;
            if (iDClkQ0ZDWsfFRp.rrOpSI(dynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return fxz8mb.LksRT6.aXYSYCVY(fxz8mb.LksRT6.aXYSYCVY.eszJ2B0a());
    }

    @Override // androidx.compose.ui.input.nestedscroll.MY3jR
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    public long mo77onPostScrollDzOQY0M(long consumed, long available, int source) {
        if (Intrinsics.areEqual(this.$behavior, "pinned") || Intrinsics.areEqual(this.$behavior, "enterAlways")) {
            return fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
        }
        float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(available);
        if (fUYRSwDm <= 0.0f) {
            return fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
        }
        float fEszJ2B0a = this.$heightPxState.eszJ2B0a();
        float fCoerceAtMost = RangesKt.coerceAtMost(fUYRSwDm + fEszJ2B0a, this.$expandedPx);
        float f10 = fCoerceAtMost - fEszJ2B0a;
        if (f10 == 0.0f) {
            return fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
        }
        this.$heightPxState.mTWLV(fCoerceAtMost);
        return fu36n3.GU39Hcg.eszJ2B0a(0.0f, f10);
    }

    @Override // androidx.compose.ui.input.nestedscroll.MY3jR
    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
    public /* bridge */ /* synthetic */ Object mo164onPreFlingQWom1Mo(long j10, Continuation continuation) {
        return super.mo164onPreFlingQWom1Mo(j10, continuation);
    }

    @Override // androidx.compose.ui.input.nestedscroll.MY3jR
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    public long mo96onPreScrollOzD1aCk(long available, int source) {
        if (Intrinsics.areEqual(this.$behavior, "pinned")) {
            return fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
        }
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = (kotlinx.coroutines.IDClkQ0) this.$snapJobHolder.getValue();
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(available);
        if (fUYRSwDm < 0.0f) {
            float fEszJ2B0a = this.$heightPxState.eszJ2B0a();
            float fCoerceAtLeast = RangesKt.coerceAtLeast(fUYRSwDm + fEszJ2B0a, this.$lowerPx);
            float f10 = fCoerceAtLeast - fEszJ2B0a;
            if (f10 == 0.0f) {
                return fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
            }
            this.$heightPxState.mTWLV(fCoerceAtLeast);
            return fu36n3.GU39Hcg.eszJ2B0a(0.0f, f10);
        }
        if (fUYRSwDm <= 0.0f || !Intrinsics.areEqual(this.$behavior, "enterAlways")) {
            return fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
        }
        float fEszJ2B0a2 = this.$heightPxState.eszJ2B0a();
        float fCoerceAtMost = RangesKt.coerceAtMost(fUYRSwDm + fEszJ2B0a2, this.$expandedPx);
        float f11 = fCoerceAtMost - fEszJ2B0a2;
        if (f11 == 0.0f) {
            return fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
        }
        this.$heightPxState.mTWLV(fCoerceAtMost);
        return fu36n3.GU39Hcg.eszJ2B0a(0.0f, f11);
    }
}
