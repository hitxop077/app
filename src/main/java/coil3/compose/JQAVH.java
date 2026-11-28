package coil3.compose;

import androidx.compose.ui.layout.AliKj1I;
import androidx.compose.ui.layout.CuakH3s9;
import androidx.compose.ui.layout.O0DWnU;
import androidx.compose.ui.layout.QChIE25g;
import androidx.compose.ui.layout.QLaNltKD;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH implements bk1xwvoq.GU39Hcg, AliKj1I {
    public long zDWsfFRp = hz7t3r41.Lx1jI.ivfTYNl();
    public List ivfTYNl = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JQAVH.this.zDWsfFRp(this);
        }
    }

    public static final Unit uTIfLNK0(CuakH3s9 cuakH3s9, CuakH3s9.MY3jR mY3jR) {
        CuakH3s9.MY3jR.rjljd6i(mY3jR, cuakH3s9, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.layout.AliKj1I
    public O0DWnU osx7Pl0E(QLaNltKD qLaNltKD, QChIE25g qChIE25g, long j10) {
        uYRSwDm(j10);
        final CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(j10);
        return QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1(), null, new Function1() { // from class: coil3.compose.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JQAVH.uTIfLNK0(cuakH3s9PIeOLUO0, (CuakH3s9.MY3jR) obj);
            }
        }, 4, null);
    }

    public final void uYRSwDm(long j10) {
        this.zDWsfFRp = j10;
        if (fxz8mb.AAnYcst.mTWLV(j10)) {
            return;
        }
        List<Continuation> list = this.ivfTYNl;
        if (list.isEmpty()) {
            return;
        }
        this.ivfTYNl = new ArrayList();
        for (Continuation continuation : list) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object, kotlinx.coroutines.VI3TfJlk] */
    @Override // bk1xwvoq.GU39Hcg
    public Object zDWsfFRp(Continuation continuation) throws Throwable {
        MY3jR mY3jR;
        Ref.ObjectRef objectRef;
        Throwable th2;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object obj = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (fxz8mb.AAnYcst.mTWLV(this.zDWsfFRp)) {
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                try {
                    mY3jR.L$0 = objectRef2;
                    mY3jR.label = 1;
                    ?? vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(mY3jR), 1);
                    vI3TfJlk.z3luKc();
                    objectRef2.element = vI3TfJlk;
                    this.ivfTYNl.add(vI3TfJlk);
                    Object objSMxPLer = vI3TfJlk.sMxPLer();
                    if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(mY3jR);
                    }
                    if (objSMxPLer == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef = objectRef2;
                    List list = this.ivfTYNl;
                    TypeIntrinsics.asMutableCollection(list).remove(objectRef.element);
                } catch (Throwable th3) {
                    objectRef = objectRef2;
                    th2 = th3;
                    List list2 = this.ivfTYNl;
                    TypeIntrinsics.asMutableCollection(list2).remove(objectRef.element);
                    throw th2;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) mY3jR.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                List list3 = this.ivfTYNl;
                TypeIntrinsics.asMutableCollection(list3).remove(objectRef.element);
            } catch (Throwable th4) {
                th2 = th4;
                List list4 = this.ivfTYNl;
                TypeIntrinsics.asMutableCollection(list4).remove(objectRef.element);
                throw th2;
            }
        }
        return hz7t3r41.Lx1jI.uTIfLNK0(this.zDWsfFRp);
    }
}
