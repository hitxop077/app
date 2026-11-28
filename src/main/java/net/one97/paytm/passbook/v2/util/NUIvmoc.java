package net.one97.paytm.passbook.v2.util;

import androidx.compose.foundation.CPitRVD;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class NUIvmoc {
    public final QLaNltKD aXYSYCVY;
    public Integer eLbhX59K;
    public final CPitRVD eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ int $calculatedOffset;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(int i10, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$calculatedOffset = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NUIvmoc.this.new MY3jR(this.$calculatedOffset, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                CPitRVD cPitRVD = NUIvmoc.this.eszJ2B0a;
                int i11 = this.$calculatedOffset;
                androidx.compose.animation.core.HicDZW hicDZW = U080F.aXYSYCVY;
                this.label = 1;
                if (cPitRVD.qLLw0g(i11, hicDZW, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public NUIvmoc(CPitRVD scrollState, QLaNltKD coroutineScope) {
        Intrinsics.checkNotNullParameter(scrollState, "scrollState");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.eszJ2B0a = scrollState;
        this.aXYSYCVY = coroutineScope;
    }

    public final int aXYSYCVY(O5Z56VT6 o5z56vt6, fxz8mb.LNd998w lNd998w, int i10, List list) {
        int iE0iijGfH = lNd998w.e0iijGfH(((O5Z56VT6) CollectionsKt.last(list)).aXYSYCVY()) + i10;
        int iUYRSwDm = iE0iijGfH - this.eszJ2B0a.uYRSwDm();
        return RangesKt.coerceIn(lNd998w.e0iijGfH(o5z56vt6.eszJ2B0a()) - ((iUYRSwDm / 2) - (lNd998w.e0iijGfH(o5z56vt6.eLbhX59K()) / 2)), 0, RangesKt.coerceAtLeast(iE0iijGfH - iUYRSwDm, 0));
    }

    public final void eLbhX59K(fxz8mb.LNd998w density, int i10, List tabPositions, int i11) {
        int iAXYSYCVY;
        Intrinsics.checkNotNullParameter(density, "density");
        Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
        Integer num = this.eLbhX59K;
        if (num != null && num.intValue() == i11) {
            return;
        }
        this.eLbhX59K = Integer.valueOf(i11);
        O5Z56VT6 o5z56vt6 = (O5Z56VT6) CollectionsKt.getOrNull(tabPositions, i11);
        if (o5z56vt6 == null || this.eszJ2B0a.yxejkub() == (iAXYSYCVY = aXYSYCVY(o5z56vt6, density, i10, tabPositions))) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.aXYSYCVY, null, null, new MY3jR(iAXYSYCVY, null), 3, null);
    }
}
