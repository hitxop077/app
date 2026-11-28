package androidx.compose.foundation.gestures;

import android.view.KeyEvent;
import androidx.compose.animation.ZQB7k;
import androidx.compose.foundation.TPlO3;
import androidx.compose.ui.node.CuakH3s9;
import androidx.compose.ui.node.IJQvNt;
import androidx.compose.ui.node.MCUSO;
import androidx.compose.ui.node.OhhnIqrf;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QChIE25g extends Gyx10a implements CuakH3s9, androidx.compose.ui.node.GU39Hcg, androidx.compose.ui.focus.JmXmcSi, ye1h9u.N1vNRFSd, OhhnIqrf {
    public TPlO3 c7YX1WU9;
    public final androidx.compose.ui.input.nestedscroll.AAnYcst egwiL;
    public ZKBAd gWHlGdCk;
    public final AfGFIA hPPIn;
    public Function2 iAc5tE;
    public final boolean jac3rpKK;
    public Function2 mmRtg;
    public final Lx1jI rNBr2J6;
    public final VVpVRy tEbMphw;
    public final UjGBKKw tsE7SX;
    public H8UuVVi unpHX;
    public final QLaNltKD vzUOf;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<Function1<? super U080F.AAnYcst, Unit>, Continuation<? super Unit>, Object> $forEachDelta;
        final /* synthetic */ QLaNltKD $this_with;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ PGzD6265 $$this$scroll;
            final /* synthetic */ QLaNltKD $this_with;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(PGzD6265 pGzD6265, QLaNltKD qLaNltKD) {
                super(1);
                this.$$this$scroll = pGzD6265;
                this.$this_with = qLaNltKD;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((U080F.AAnYcst) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(U080F.AAnYcst aAnYcst) {
                this.$$this$scroll.eszJ2B0a(this.$this_with.c1pvtY(aAnYcst.eszJ2B0a()), androidx.compose.ui.input.nestedscroll.XbU7b.eszJ2B0a.aXYSYCVY());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function2<? super Function1<? super U080F.AAnYcst, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, QLaNltKD qLaNltKD, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$forEachDelta = function2;
            this.$this_with = qLaNltKD;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$forEachDelta, this.$this_with, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PGzD6265 pGzD6265, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(pGzD6265, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PGzD6265 pGzD6265 = (PGzD6265) this.L$0;
                Function2<Function1<? super U080F.AAnYcst, Unit>, Continuation<? super Unit>, Object> function2 = this.$forEachDelta;
                MY3jR mY3jR = new MY3jR(pGzD6265, this.$this_with);
                this.label = 1;
                if (function2.invoke(mY3jR, this) == coroutine_suspended) {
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
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function0 {
        public GU39Hcg() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m72invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m72invoke() {
            QChIE25g.this.tEbMphw.osx7Pl0E(ZQB7k.eLbhX59K((fxz8mb.LNd998w) androidx.compose.ui.node.HicDZW.eszJ2B0a(QChIE25g.this, androidx.compose.ui.platform.CuakH3s9.ivfTYNl())));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ long $scrollAmount;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ long $scrollAmount;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(long j10, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$scrollAmount = j10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$scrollAmount, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(PGzD6265 pGzD6265, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(pGzD6265, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ((PGzD6265) this.L$0).aXYSYCVY(this.$scrollAmount, androidx.compose.ui.input.nestedscroll.XbU7b.eszJ2B0a.aXYSYCVY());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(long j10, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$scrollAmount = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return QChIE25g.this.new LNd998w(this.$scrollAmount, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                QLaNltKD qLaNltKD = QChIE25g.this.vzUOf;
                androidx.compose.foundation.ZQB7k zQB7k = androidx.compose.foundation.ZQB7k.UserInput;
                MY3jR mY3jR = new MY3jR(this.$scrollAmount, null);
                this.label = 1;
                if (qLaNltKD.bsO5Vo(zQB7k, mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.Jg4Z0Io9) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
            QChIE25g.this.rNBr2J6.pOWyalWZ(jg4Z0Io9);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ long $scrollAmount;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ long $scrollAmount;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(long j10, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$scrollAmount = j10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$scrollAmount, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(PGzD6265 pGzD6265, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(pGzD6265, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ((PGzD6265) this.L$0).aXYSYCVY(this.$scrollAmount, androidx.compose.ui.input.nestedscroll.XbU7b.eszJ2B0a.aXYSYCVY());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(long j10, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$scrollAmount = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return QChIE25g.this.new N1vNRFSd(this.$scrollAmount, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                QLaNltKD qLaNltKD = QChIE25g.this.vzUOf;
                androidx.compose.foundation.ZQB7k zQB7k = androidx.compose.foundation.ZQB7k.UserInput;
                MY3jR mY3jR = new MY3jR(this.$scrollAmount, null);
                this.label = 1;
                if (qLaNltKD.bsO5Vo(zQB7k, mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ long $velocity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(long j10, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$velocity = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return QChIE25g.this.new RFQ3AA8(this.$velocity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                QLaNltKD qLaNltKD = QChIE25g.this.vzUOf;
                long j10 = this.$velocity;
                this.label = 1;
                if (qLaNltKD.rJCQt16(j10, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        /* synthetic */ long J$0;
        int label;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            W7Cnq5 w7Cnq5 = QChIE25g.this.new W7Cnq5(continuation);
            w7Cnq5.J$0 = ((fu36n3.W7Cnq5) obj).bsO5Vo();
            return w7Cnq5;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m73invoke3MmeM6k(((fu36n3.W7Cnq5) obj).bsO5Vo(), (Continuation) obj2);
        }

        /* JADX INFO: renamed from: invoke-3MmeM6k, reason: not valid java name */
        public final Object m73invoke3MmeM6k(long j10, Continuation<? super fu36n3.W7Cnq5> continuation) {
            return ((W7Cnq5) create(fu36n3.W7Cnq5.zDWsfFRp(j10), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            long j10 = this.J$0;
            QLaNltKD qLaNltKD = QChIE25g.this.vzUOf;
            this.label = 1;
            Object objZPJpxWz = I1KGSb0S.zPJpxWz(qLaNltKD, j10, this);
            return objZPJpxWz == coroutine_suspended ? coroutine_suspended : objZPJpxWz;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function2 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ float $x;
            final /* synthetic */ float $y;
            int label;
            final /* synthetic */ QChIE25g this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(QChIE25g qChIE25g, float f10, float f11, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = qChIE25g;
                this.$x = f10;
                this.$y = f11;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$x, this.$y, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    QLaNltKD qLaNltKD = this.this$0.vzUOf;
                    long jEszJ2B0a = fu36n3.GU39Hcg.eszJ2B0a(this.$x, this.$y);
                    this.label = 1;
                    if (I1KGSb0S.zPJpxWz(qLaNltKD, jEszJ2B0a, this) == coroutine_suspended) {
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
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public XbU7b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
        }

        public final Boolean invoke(float f10, float f11) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(QChIE25g.this.lAA5v0F(), null, null, new MY3jR(QChIE25g.this, f10, f11, null), 3, null);
            return Boolean.TRUE;
        }
    }

    public QChIE25g(UvR31Td uvR31Td, TPlO3 tPlO3, H8UuVVi h8UuVVi, AliKj1I aliKj1I, boolean z10, boolean z11, androidx.compose.foundation.interaction.VVpVRy vVpVRy, HicDZW hicDZW) {
        super(I1KGSb0S.eszJ2B0a, z10, vVpVRy, aliKj1I);
        this.c7YX1WU9 = tPlO3;
        this.unpHX = h8UuVVi;
        androidx.compose.ui.input.nestedscroll.AAnYcst aAnYcst = new androidx.compose.ui.input.nestedscroll.AAnYcst();
        this.egwiL = aAnYcst;
        this.hPPIn = (AfGFIA) mbqfW(new AfGFIA(z10));
        VVpVRy vVpVRy2 = new VVpVRy(ZQB7k.eLbhX59K(I1KGSb0S.zDWsfFRp), null, 2, null);
        this.tEbMphw = vVpVRy2;
        TPlO3 tPlO4 = this.c7YX1WU9;
        H8UuVVi h8UuVVi2 = this.unpHX;
        QLaNltKD qLaNltKD = new QLaNltKD(uvR31Td, tPlO4, h8UuVVi2 == null ? vVpVRy2 : h8UuVVi2, aliKj1I, z11, aAnYcst);
        this.vzUOf = qLaNltKD;
        UjGBKKw ujGBKKw = new UjGBKKw(qLaNltKD, z10);
        this.tsE7SX = ujGBKKw;
        Lx1jI lx1jI = (Lx1jI) mbqfW(new Lx1jI(aliKj1I, qLaNltKD, z11, hicDZW));
        this.rNBr2J6 = lx1jI;
        mbqfW(androidx.compose.ui.input.nestedscroll.N1vNRFSd.eszJ2B0a(ujGBKKw, aAnYcst));
        mbqfW(androidx.compose.ui.focus.EY5bX.eszJ2B0a());
        mbqfW(new androidx.compose.foundation.relocation.HicDZW(lx1jI));
        mbqfW(new androidx.compose.foundation.I1KGSb0S(new MY3jR()));
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public boolean dQccS3() {
        return this.jac3rpKK;
    }

    public final void ewis9(androidx.compose.ui.input.pointer.U080F u080f, long j10) {
        List listELbhX59K = u080f.eLbhX59K();
        int size = listELbhX59K.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((androidx.compose.ui.input.pointer.IMpOqqn) listELbhX59K.get(i10)).mTWLV()) {
                return;
            }
        }
        ZKBAd zKBAd = this.gWHlGdCk;
        Intrinsics.checkNotNull(zKBAd);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new N1vNRFSd(zKBAd.eszJ2B0a(androidx.compose.ui.node.Lx1jI.rjljd6i(this), u080f, j10), null), 3, null);
        List listELbhX59K2 = u080f.eLbhX59K();
        int size2 = listELbhX59K2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((androidx.compose.ui.input.pointer.IMpOqqn) listELbhX59K2.get(i11)).eszJ2B0a();
        }
    }

    @Override // androidx.compose.ui.node.CuakH3s9
    public void g6RGH0() {
        um2Aw();
    }

    @Override // androidx.compose.foundation.gestures.Gyx10a, androidx.compose.ui.node.Wg91SLQ
    public void k85yoboL(androidx.compose.ui.input.pointer.U080F u080f, androidx.compose.ui.input.pointer.Gyx10a gyx10a, long j10) {
        List listELbhX59K = u080f.eLbhX59K();
        int size = listELbhX59K.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((Boolean) e6rmnLZn().invoke((androidx.compose.ui.input.pointer.IMpOqqn) listELbhX59K.get(i10))).booleanValue()) {
                super.k85yoboL(u080f, gyx10a, j10);
                break;
            }
        }
        if (gyx10a == androidx.compose.ui.input.pointer.Gyx10a.Main && androidx.compose.ui.input.pointer.O5Z56VT6.rjljd6i(u080f.osx7Pl0E(), androidx.compose.ui.input.pointer.O5Z56VT6.eszJ2B0a.osx7Pl0E())) {
            ewis9(u080f, j10);
        }
    }

    public final void l7N8t(UvR31Td uvR31Td, AliKj1I aliKj1I, TPlO3 tPlO3, boolean z10, boolean z11, H8UuVVi h8UuVVi, androidx.compose.foundation.interaction.VVpVRy vVpVRy, HicDZW hicDZW) {
        boolean z12;
        if (nMgzJAb() != z10) {
            this.tsE7SX.eszJ2B0a(z10);
            this.hPPIn.aJzbOa5L(z10);
            z12 = true;
        } else {
            z12 = false;
        }
        boolean z13 = z12;
        boolean zWtGiK9b = this.vzUOf.wtGiK9b(uvR31Td, aliKj1I, tPlO3, z11, h8UuVVi == null ? this.tEbMphw : h8UuVVi, this.egwiL);
        this.rNBr2J6.kD6QDVn(aliKj1I, z11, hicDZW);
        this.c7YX1WU9 = tPlO3;
        this.unpHX = h8UuVVi;
        c8t6q(I1KGSb0S.eszJ2B0a, z10, vVpVRy, this.vzUOf.mTWLV() ? AliKj1I.Vertical : AliKj1I.Horizontal, zWtGiK9b);
        if (z13) {
            mVdmkF();
            MCUSO.aXYSYCVY(this);
        }
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void m8rcW6() {
        um2Aw();
        this.gWHlGdCk = androidx.compose.foundation.gestures.W7Cnq5.eszJ2B0a(this);
    }

    @Override // androidx.compose.foundation.gestures.Gyx10a
    public boolean m9CVKvQy() {
        return this.vzUOf.sMxPLer();
    }

    public final void mVdmkF() {
        this.mmRtg = null;
        this.iAc5tE = null;
    }

    @Override // ye1h9u.N1vNRFSd
    public boolean oFBLnx7(KeyEvent keyEvent) {
        return false;
    }

    @Override // ye1h9u.N1vNRFSd
    public boolean owktvLvb(KeyEvent keyEvent) {
        long jEszJ2B0a;
        if (!nMgzJAb()) {
            return false;
        }
        long jEszJ2B0a2 = ye1h9u.LNd998w.eszJ2B0a(keyEvent);
        ye1h9u.MY3jR.C2362MY3jR c2362MY3jR = ye1h9u.MY3jR.aXYSYCVY;
        if ((!ye1h9u.MY3jR.mTWLV(jEszJ2B0a2, c2362MY3jR.zPJpxWz()) && !ye1h9u.MY3jR.mTWLV(ye1h9u.LNd998w.eszJ2B0a(keyEvent), c2362MY3jR.qLLw0g())) || !ye1h9u.RFQ3AA8.ivfTYNl(ye1h9u.LNd998w.aXYSYCVY(keyEvent), ye1h9u.RFQ3AA8.eszJ2B0a.eszJ2B0a()) || ye1h9u.LNd998w.ivfTYNl(keyEvent)) {
            return false;
        }
        if (this.vzUOf.mTWLV()) {
            int iOsx7Pl0E = fxz8mb.NUIvmoc.osx7Pl0E(this.rNBr2J6.e6rmnLZn());
            jEszJ2B0a = fu36n3.GU39Hcg.eszJ2B0a(0.0f, ye1h9u.MY3jR.mTWLV(ye1h9u.LNd998w.eszJ2B0a(keyEvent), c2362MY3jR.qLLw0g()) ? iOsx7Pl0E : -iOsx7Pl0E);
        } else {
            int iDUI84 = fxz8mb.NUIvmoc.dUI84(this.rNBr2J6.e6rmnLZn());
            jEszJ2B0a = fu36n3.GU39Hcg.eszJ2B0a(ye1h9u.MY3jR.mTWLV(ye1h9u.LNd998w.eszJ2B0a(keyEvent), c2362MY3jR.qLLw0g()) ? iDUI84 : -iDUI84, 0.0f);
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new LNd998w(jEszJ2B0a, null), 3, null);
        return true;
    }

    @Override // androidx.compose.foundation.gestures.Gyx10a
    public void pOWyalWZ(long j10) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.egwiL.ivfTYNl(), null, null, new RFQ3AA8(j10, null), 3, null);
    }

    @Override // androidx.compose.ui.node.OhhnIqrf
    public void pYrsb(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
        if (nMgzJAb() && (this.mmRtg == null || this.iAc5tE == null)) {
            sgsBv();
        }
        Function2 function2 = this.mmRtg;
        if (function2 != null) {
            androidx.compose.ui.semantics.AXWzg4r.hOK23P5(xR9Xco, null, function2, 1, null);
        }
        Function2 function3 = this.iAc5tE;
        if (function3 != null) {
            androidx.compose.ui.semantics.AXWzg4r.yiLiUsMh(xR9Xco, function3);
        }
    }

    @Override // androidx.compose.foundation.gestures.Gyx10a
    public Object roOlr(Function2 function2, Continuation continuation) {
        QLaNltKD qLaNltKD = this.vzUOf;
        Object objBsO5Vo = qLaNltKD.bsO5Vo(androidx.compose.foundation.ZQB7k.UserInput, new AAnYcst(function2, qLaNltKD, null), continuation);
        return objBsO5Vo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objBsO5Vo : Unit.INSTANCE;
    }

    public final void sgsBv() {
        this.mmRtg = new XbU7b();
        this.iAc5tE = new W7Cnq5(null);
    }

    @Override // androidx.compose.ui.focus.JmXmcSi
    public void tLvuDX9(androidx.compose.ui.focus.NUIvmoc nUIvmoc) {
        nUIvmoc.rtsRj(false);
    }

    public final void um2Aw() {
        IJQvNt.eszJ2B0a(this, new GU39Hcg());
    }

    @Override // androidx.compose.foundation.gestures.Gyx10a
    public void rjEcYLh(long j10) {
    }
}
