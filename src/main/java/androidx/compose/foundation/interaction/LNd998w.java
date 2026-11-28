package androidx.compose.foundation.interaction;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.QwG7ExJ;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ FjjWA4N $isDragged;
        final /* synthetic */ Lx1jI $this_collectIsDraggedAsState;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.interaction.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0348MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ List njNibPNp;
            public final /* synthetic */ FjjWA4N vo5p9AUA;

            public C0348MY3jR(List list, FjjWA4N fjjWA4N) {
                this.njNibPNp = list;
                this.vo5p9AUA = fjjWA4N;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(JQAVH jqavh, Continuation continuation) {
                if (jqavh instanceof AAnYcst) {
                    this.njNibPNp.add(jqavh);
                } else if (jqavh instanceof RFQ3AA8) {
                    this.njNibPNp.remove(((RFQ3AA8) jqavh).eszJ2B0a());
                } else if (jqavh instanceof androidx.compose.foundation.interaction.MY3jR) {
                    this.njNibPNp.remove(((androidx.compose.foundation.interaction.MY3jR) jqavh).eszJ2B0a());
                }
                this.vo5p9AUA.setValue(Boxing.boxBoolean(!this.njNibPNp.isEmpty()));
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Lx1jI lx1jI, FjjWA4N fjjWA4N, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$this_collectIsDraggedAsState = lx1jI;
            this.$isDragged = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$this_collectIsDraggedAsState, this.$isDragged, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList arrayList = new ArrayList();
                kotlinx.coroutines.flow.HicDZW hicDZWELbhX59K = this.$this_collectIsDraggedAsState.eLbhX59K();
                C0348MY3jR c0348MY3jR = new C0348MY3jR(arrayList, this.$isDragged);
                this.label = 1;
                if (hicDZWELbhX59K.collect(c0348MY3jR, this) == coroutine_suspended) {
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

    public static final QwG7ExJ eszJ2B0a(Lx1jI lx1jI, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(101276833, i10, -1, "androidx.compose.foundation.interaction.collectIsDraggedAsState (DragInteraction.kt:79)");
        }
        Object objSgXstV = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
        int i11 = i10 & 14;
        boolean z10 = ((i11 ^ 6) > 4 && sFMiYa.mTWLV(lx1jI)) || (i10 & 6) == 4;
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (z10 || objSgXstV2 == mY3jR.eszJ2B0a()) {
            objSgXstV2 = new MY3jR(lx1jI, fjjWA4N, null);
            sFMiYa.z3luKc(objSgXstV2);
        }
        CWlPQz9u.dUI84(lx1jI, (Function2) objSgXstV2, sFMiYa, i11);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return fjjWA4N;
    }
}
