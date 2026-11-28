package androidx.compose.material.ripple;

import androidx.collection.I1KGSb0S;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IDClkQ0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 extends U080F {
    public final I1KGSb0S c7YX1WU9;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.foundation.interaction.U080F.AAnYcst $interaction;
        final /* synthetic */ GU39Hcg $rippleAnimation;
        int label;
        final /* synthetic */ RFQ3AA8 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(GU39Hcg gU39Hcg, RFQ3AA8 rfq3aa8, androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$rippleAnimation = gU39Hcg;
            this.this$0 = rfq3aa8;
            this.$interaction = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$rippleAnimation, this.this$0, this.$interaction, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    GU39Hcg gU39Hcg = this.$rippleAnimation;
                    this.label = 1;
                    if (gU39Hcg.zDWsfFRp(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.c7YX1WU9.mTWLV(this.$interaction);
                androidx.compose.ui.node.O5Z56VT6.eszJ2B0a(this.this$0);
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                this.this$0.c7YX1WU9.mTWLV(this.$interaction);
                androidx.compose.ui.node.O5Z56VT6.eszJ2B0a(this.this$0);
                throw th2;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ RFQ3AA8(androidx.compose.foundation.interaction.Lx1jI lx1jI, boolean z10, float f10, IDClkQ0 iDClkQ0, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(lx1jI, z10, f10, iDClkQ0, function0);
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void lJEvO() {
        this.c7YX1WU9.rjljd6i();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x004e A[LOOP:0: B:5:0x0013->B:15:0x004e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0051 A[EDGE_INSN: B:23:0x0051->B:16:0x0051 BREAK  A[LOOP:0: B:5:0x0013->B:15:0x004e], SYNTHETIC] */
    @Override // androidx.compose.material.ripple.U080F
    public void mtvoSHYx(androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst, long j10, float f10) {
        I1KGSb0S i1KGSb0S = this.c7YX1WU9;
        Object[] objArr = i1KGSb0S.aXYSYCVY;
        Object[] objArr2 = i1KGSb0S.eLbhX59K;
        long[] jArr = i1KGSb0S.eszJ2B0a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j11 = jArr[i10];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i10 != length) {
                        break;
                        break;
                    }
                    i10++;
                } else {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j11) < 128) {
                            int i13 = (i10 << 3) + i12;
                            ((GU39Hcg) objArr2[i13]).oZ7qYn();
                        }
                        j11 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    } else if (i10 != length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        GU39Hcg gU39Hcg = new GU39Hcg(j7Fl83() ? fu36n3.W7Cnq5.zDWsfFRp(aAnYcst.eszJ2B0a()) : null, f10, j7Fl83(), null);
        this.c7YX1WU9.rtsRj(aAnYcst, gU39Hcg);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new MY3jR(gU39Hcg, this, aAnYcst, null), 3, null);
        androidx.compose.ui.node.O5Z56VT6.eszJ2B0a(this);
    }

    @Override // androidx.compose.material.ripple.U080F
    public void xh7Miikf(androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst) {
        GU39Hcg gU39Hcg = (GU39Hcg) this.c7YX1WU9.eLbhX59K(aAnYcst);
        if (gU39Hcg != null) {
            gU39Hcg.oZ7qYn();
        }
    }

    @Override // androidx.compose.material.ripple.U080F
    public void xtQACAHT(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
        float f10;
        int i10;
        int i11;
        float fZDWsfFRp = ((W7Cnq5) ywA25jds().invoke()).zDWsfFRp();
        if (fZDWsfFRp == 0.0f) {
            return;
        }
        I1KGSb0S i1KGSb0S = this.c7YX1WU9;
        Object[] objArr = i1KGSb0S.aXYSYCVY;
        Object[] objArr2 = i1KGSb0S.eLbhX59K;
        long[] jArr = i1KGSb0S.eszJ2B0a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i12 = 0;
        while (true) {
            long j10 = jArr[i12];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i13 = 8;
                int i14 = 8 - ((~(i12 - length)) >>> 31);
                long j11 = j10;
                int i15 = 0;
                while (i15 < i14) {
                    if ((j11 & 255) < 128) {
                        int i16 = (i12 << 3) + i15;
                        i10 = i15;
                        i11 = i14;
                        ((GU39Hcg) objArr2[i16]).ivfTYNl(xbU7b, ANa7XE.uTIfLNK0(rFPiQv6(), fZDWsfFRp, 0.0f, 0.0f, 0.0f, 14, null));
                    } else {
                        i10 = i15;
                        i11 = i14;
                    }
                    j11 >>= i13;
                    i15 = i10 + 1;
                    fZDWsfFRp = fZDWsfFRp;
                    i14 = i11;
                    i13 = i13;
                }
                int i17 = i14;
                f10 = fZDWsfFRp;
                if (i17 != i13) {
                    return;
                }
            } else {
                f10 = fZDWsfFRp;
            }
            if (i12 == length) {
                return;
            }
            i12++;
            fZDWsfFRp = f10;
        }
    }

    public RFQ3AA8(androidx.compose.foundation.interaction.Lx1jI lx1jI, boolean z10, float f10, IDClkQ0 iDClkQ0, Function0 function0) {
        super(lx1jI, z10, f10, iDClkQ0, function0, null);
        this.c7YX1WU9 = new I1KGSb0S(0, 1, null);
    }
}
