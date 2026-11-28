package androidx.work.impl.workers;

import androidx.work.H8UuVVi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.JQAVH;
import kotlinx.coroutines.flow.Lx1jI;
import weea2.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {
    public static final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.eLbhX59K(null, null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.workers.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0743MY3jR implements HicDZW {
        public final /* synthetic */ HicDZW njNibPNp;

        /* JADX INFO: renamed from: androidx.work.impl.workers.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0744MY3jR implements JQAVH {
            public final /* synthetic */ JQAVH njNibPNp;

            /* JADX INFO: renamed from: androidx.work.impl.workers.MY3jR$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0745MY3jR extends ContinuationImpl {
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                public C0745MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C0744MY3jR.this.emit(null, this);
                }
            }

            public C0744MY3jR(JQAVH jqavh) {
                this.njNibPNp = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C0745MY3jR c0745MY3jR;
                if (continuation instanceof C0745MY3jR) {
                    c0745MY3jR = (C0745MY3jR) continuation;
                    int i10 = c0745MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0745MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c0745MY3jR = new C0745MY3jR(continuation);
                    }
                } else {
                    c0745MY3jR = new C0745MY3jR(continuation);
                }
                Object obj2 = c0745MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c0745MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    JQAVH jqavh = this.njNibPNp;
                    if (obj instanceof androidx.work.impl.constraints.AAnYcst.C0733AAnYcst) {
                        c0745MY3jR.label = 1;
                        if (jqavh.emit(obj, c0745MY3jR) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public C0743MY3jR(HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new C0744MY3jR(jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ JmXmcSi $workSpec;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(JmXmcSi jmXmcSi, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$workSpec = jmXmcSi;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$workSpec, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.work.impl.constraints.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = MY3jR.eszJ2B0a;
            JmXmcSi jmXmcSi = this.$workSpec;
            H8UuVVi.ivfTYNl().eszJ2B0a(str, "Constraints changed for " + jmXmcSi);
            return Unit.INSTANCE;
        }
    }

    static {
        String strRjljd6i = H8UuVVi.rjljd6i("ConstraintTrkngWrkr");
        Intrinsics.checkNotNullExpressionValue(strRjljd6i, "tagWithPrefix(\"ConstraintTrkngWrkr\")");
        eszJ2B0a = strRjljd6i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object eLbhX59K(androidx.work.impl.constraints.HicDZW hicDZW, JmXmcSi jmXmcSi, Continuation continuation) {
        AAnYcst aAnYcst;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object objMK94T = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objMK94T);
            C0743MY3jR c0743MY3jR = new C0743MY3jR(Lx1jI.rrOpSI(hicDZW.aXYSYCVY(jmXmcSi), new RFQ3AA8(jmXmcSi, null)));
            aAnYcst.label = 1;
            objMK94T = Lx1jI.mK94T(c0743MY3jR, aAnYcst);
            if (objMK94T == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objMK94T);
        }
        return Boxing.boxInt(((androidx.work.impl.constraints.AAnYcst.C0733AAnYcst) objMK94T).eszJ2B0a());
    }
}
