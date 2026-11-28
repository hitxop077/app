package coil.compose;

import androidx.compose.ui.layout.AliKj1I;
import androidx.compose.ui.layout.CuakH3s9;
import androidx.compose.ui.layout.O0DWnU;
import androidx.compose.ui.layout.QChIE25g;
import androidx.compose.ui.layout.QLaNltKD;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements l2hxr7s.HicDZW, AliKj1I {
    public final ItX6BnZf zDWsfFRp = FsJiNjAN.eszJ2B0a(fxz8mb.AAnYcst.eszJ2B0a(JQAVH.eLbhX59K()));

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

            /* JADX INFO: renamed from: coil.compose.LNd998w$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0800MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C0800MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                this.njNibPNp = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C0800MY3jR c0800MY3jR;
                if (continuation instanceof C0800MY3jR) {
                    c0800MY3jR = (C0800MY3jR) continuation;
                    int i10 = c0800MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0800MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c0800MY3jR = new C0800MY3jR(continuation);
                    }
                } else {
                    c0800MY3jR = new C0800MY3jR(continuation);
                }
                Object obj2 = c0800MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c0800MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    l2hxr7s.GU39Hcg gU39HcgIvfTYNl = coil.compose.MY3jR.ivfTYNl(((fxz8mb.AAnYcst) obj).jAM6dcNA());
                    if (gU39HcgIvfTYNl != null) {
                        c0800MY3jR.label = 1;
                        if (jqavh.emit(gU39HcgIvfTYNl, c0800MY3jR) == coroutine_suspended) {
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

        public AAnYcst(kotlinx.coroutines.flow.HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ CuakH3s9 $placeable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(CuakH3s9 cuakH3s9) {
            super(1);
            this.$placeable = cuakH3s9;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CuakH3s9.MY3jR mY3jR) {
            CuakH3s9.MY3jR.rjljd6i(mY3jR, this.$placeable, 0, 0, 0.0f, 4, null);
        }
    }

    @Override // androidx.compose.ui.layout.AliKj1I
    public O0DWnU osx7Pl0E(QLaNltKD qLaNltKD, QChIE25g qChIE25g, long j10) {
        this.zDWsfFRp.setValue(fxz8mb.AAnYcst.eszJ2B0a(j10));
        CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(j10);
        return QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1(), null, new MY3jR(cuakH3s9PIeOLUO0), 4, null);
    }

    @Override // l2hxr7s.HicDZW
    public Object zDWsfFRp(Continuation continuation) {
        return Lx1jI.mK94T(new AAnYcst(this.zDWsfFRp), continuation);
    }
}
