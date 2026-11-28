package com.paytm.sprint.sdk;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/CPitRVD;", "", "delta", "", "animateScrollBy", "(Landroidx/compose/foundation/CPitRVD;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SprintScreenStateHolderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Object animateScrollBy(androidx.compose.foundation.CPitRVD cPitRVD, float f10, Continuation<? super Unit> continuation) {
        Object objQ1ORKN = androidx.compose.foundation.CPitRVD.q1ORKN(cPitRVD, RangesKt.coerceIn(cPitRVD.yxejkub() + ((int) f10), 0, cPitRVD.uYRSwDm()), null, continuation, 2, null);
        return objQ1ORKN == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objQ1ORKN : Unit.INSTANCE;
    }
}
