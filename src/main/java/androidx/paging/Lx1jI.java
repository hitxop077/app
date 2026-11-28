package androidx.paging;

import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI {
    public final kotlinx.coroutines.flow.HicDZW aXYSYCVY;
    public final kotlinx.coroutines.flow.ItX6BnZf eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

        /* JADX INFO: renamed from: androidx.paging.Lx1jI$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0653MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

            /* JADX INFO: renamed from: androidx.paging.Lx1jI$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0654MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C0654MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C0653MY3jR.this.emit(null, this);
                }
            }

            public C0653MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                this.njNibPNp = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C0654MY3jR c0654MY3jR;
                if (continuation instanceof C0654MY3jR) {
                    c0654MY3jR = (C0654MY3jR) continuation;
                    int i10 = c0654MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0654MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c0654MY3jR = new C0654MY3jR(continuation);
                    }
                } else {
                    c0654MY3jR = new C0654MY3jR(continuation);
                }
                Object obj2 = c0654MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c0654MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    Object second = ((Pair) obj).getSecond();
                    if (second != null) {
                        c0654MY3jR.label = 1;
                        if (jqavh.emit(second, c0654MY3jR) == coroutine_suspended) {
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

        public MY3jR(kotlinx.coroutines.flow.HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new C0653MY3jR(jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    public Lx1jI(Object obj) {
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZfEszJ2B0a = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(new Pair(Integer.MIN_VALUE, obj));
        this.eszJ2B0a = itX6BnZfEszJ2B0a;
        this.aXYSYCVY = new MY3jR(itX6BnZfEszJ2B0a);
    }

    public final void aXYSYCVY(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this.eszJ2B0a;
        itX6BnZf.setValue(new Pair(Integer.valueOf(((Number) ((Pair) itX6BnZf.getValue()).getFirst()).intValue() + 1), data));
    }

    public final kotlinx.coroutines.flow.HicDZW eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public /* synthetic */ Lx1jI(Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : obj);
    }
}
