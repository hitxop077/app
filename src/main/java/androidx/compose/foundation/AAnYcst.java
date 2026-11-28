package androidx.compose.foundation;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.platform.Ctz0A;
import androidx.compose.ui.platform.MCUSO;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst implements TPlO3 {
    public final ItX6BnZf aXYSYCVY;
    public androidx.compose.ui.input.pointer.RkdvoZ dUI84;
    public final FjjWA4N eLbhX59K;
    public fu36n3.W7Cnq5 eszJ2B0a;
    public boolean ivfTYNl;
    public final androidx.compose.ui.JQAVH oZ7qYn;
    public long osx7Pl0E;
    public boolean zDWsfFRp;

    /* JADX INFO: renamed from: androidx.compose.foundation.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0322AAnYcst extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.AAnYcst$AAnYcst$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends RestrictedSuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AAnYcst this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(AAnYcst aAnYcst, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = aAnYcst;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.ui.input.pointer.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:26:0x009b  */
            /* JADX WARN: Code duplicated, block: B:29:0x00b1 A[LOOP:1: B:25:0x0099->B:29:0x00b1, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:44:0x00b5 A[EDGE_INSN: B:44:0x00b5->B:31:0x00b5 BREAK  A[LOOP:1: B:25:0x0099->B:29:0x00b1], SYNTHETIC] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0066 -> B:18:0x0069). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                /*
                    Method dump skipped, instruction units count: 234
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AAnYcst.C0322AAnYcst.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public C0322AAnYcst(Continuation<? super C0322AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0322AAnYcst c0322AAnYcst = AAnYcst.this.new C0322AAnYcst(continuation);
            c0322AAnYcst.L$0 = obj;
            return c0322AAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
            return ((C0322AAnYcst) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = (androidx.compose.ui.input.pointer.RNKsLmd) this.L$0;
                MY3jR mY3jR = new MY3jR(AAnYcst.this, null);
                this.label = 1;
                if (androidx.compose.foundation.gestures.LksRT6.zDWsfFRp(rNKsLmd, mY3jR, this) == coroutine_suspended) {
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
    public static final class LNd998w extends Lambda implements Function1 {
        public LNd998w() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            invoke((MCUSO) null);
            return Unit.INSTANCE;
        }

        public final void invoke(MCUSO mcuso) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        long J$0;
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
            return AAnYcst.this.zDWsfFRp(0L, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        public RFQ3AA8() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            invoke((MCUSO) null);
            return Unit.INSTANCE;
        }

        public final void invoke(MCUSO mcuso) {
            throw null;
        }
    }

    public AAnYcst(Context context, B7egvu b7egvu) {
        androidx.compose.ui.JQAVH jg4Z0Io9;
        ItX6BnZf itX6BnZf = new ItX6BnZf(context, IvVqPzQ.qLLw0g(b7egvu.aXYSYCVY()));
        this.aXYSYCVY = itX6BnZf;
        Unit unit = Unit.INSTANCE;
        this.eLbhX59K = SvaBAkIt.rjljd6i(unit, SvaBAkIt.qLLw0g());
        this.zDWsfFRp = true;
        this.osx7Pl0E = fu36n3.VVpVRy.aXYSYCVY.aXYSYCVY();
        androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, unit, new C0322AAnYcst(null));
        if (Build.VERSION.SDK_INT >= 31) {
            jg4Z0Io9 = new PGzD6265(this, itX6BnZf, Ctz0A.aXYSYCVY() ? new RFQ3AA8() : Ctz0A.eszJ2B0a());
        } else {
            jg4Z0Io9 = new Jg4Z0Io9(this, itX6BnZf, b7egvu, Ctz0A.aXYSYCVY() ? new LNd998w() : Ctz0A.eszJ2B0a());
        }
        this.oZ7qYn = jqavhZDWsfFRp.ivfTYNl(jg4Z0Io9);
    }

    @Override // androidx.compose.foundation.TPlO3
    public androidx.compose.ui.JQAVH aXYSYCVY() {
        return this.oZ7qYn;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0107  */
    /* JADX WARN: Code duplicated, block: B:52:0x010c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0114  */
    /* JADX WARN: Code duplicated, block: B:55:0x0118  */
    /* JADX WARN: Code duplicated, block: B:57:0x011b A[ADDED_TO_REGION] */
    @Override // androidx.compose.foundation.TPlO3
    public long eLbhX59K(long j10, int i10, Function1 function1) {
        float fQ1ORKN;
        boolean z10;
        boolean z11;
        if (fu36n3.VVpVRy.qLLw0g(this.osx7Pl0E)) {
            return ((fu36n3.W7Cnq5) function1.invoke(fu36n3.W7Cnq5.zDWsfFRp(j10))).bsO5Vo();
        }
        boolean z12 = true;
        if (!this.ivfTYNl) {
            rJCQt16();
            this.ivfTYNl = true;
        }
        float fUYRSwDm = 0.0f;
        if (fu36n3.W7Cnq5.uYRSwDm(j10) == 0.0f) {
            fQ1ORKN = 0.0f;
        } else if (this.aXYSYCVY.eTQUrp()) {
            fQ1ORKN = yxejkub(j10);
            if (!this.aXYSYCVY.eTQUrp()) {
                this.aXYSYCVY.q1ORKN().onRelease();
            }
        } else if (this.aXYSYCVY.rJCQt16()) {
            fQ1ORKN = q1ORKN(j10);
            if (!this.aXYSYCVY.rJCQt16()) {
                this.aXYSYCVY.osx7Pl0E().onRelease();
            }
        } else {
            fQ1ORKN = 0.0f;
        }
        if (fu36n3.W7Cnq5.uTIfLNK0(j10) != 0.0f) {
            if (this.aXYSYCVY.oyaOvpOs()) {
                fUYRSwDm = uTIfLNK0(j10);
                if (!this.aXYSYCVY.oyaOvpOs()) {
                    this.aXYSYCVY.oZ7qYn().onRelease();
                }
            } else if (this.aXYSYCVY.sMxPLer()) {
                fUYRSwDm = uYRSwDm(j10);
                if (!this.aXYSYCVY.sMxPLer()) {
                    this.aXYSYCVY.zPJpxWz().onRelease();
                }
            }
        }
        long jEszJ2B0a = fu36n3.GU39Hcg.eszJ2B0a(fUYRSwDm, fQ1ORKN);
        if (!fu36n3.W7Cnq5.zPJpxWz(jEszJ2B0a, fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K())) {
            qLLw0g();
        }
        long jRJCQt16 = fu36n3.W7Cnq5.rJCQt16(j10, jEszJ2B0a);
        long jBsO5Vo = ((fu36n3.W7Cnq5) function1.invoke(fu36n3.W7Cnq5.zDWsfFRp(jRJCQt16))).bsO5Vo();
        long jRJCQt17 = fu36n3.W7Cnq5.rJCQt16(jRJCQt16, jBsO5Vo);
        boolean z13 = false;
        if (androidx.compose.ui.input.nestedscroll.XbU7b.zDWsfFRp(i10, androidx.compose.ui.input.nestedscroll.XbU7b.eszJ2B0a.aXYSYCVY())) {
            if (fu36n3.W7Cnq5.uTIfLNK0(jRJCQt17) > 0.5f) {
                uTIfLNK0(jRJCQt17);
            } else {
                if (fu36n3.W7Cnq5.uTIfLNK0(jRJCQt17) < -0.5f) {
                    uYRSwDm(jRJCQt17);
                } else {
                    z10 = false;
                }
                if (fu36n3.W7Cnq5.uYRSwDm(jRJCQt17) > 0.5f) {
                    yxejkub(jRJCQt17);
                } else {
                    if (fu36n3.W7Cnq5.uYRSwDm(jRJCQt17) < -0.5f) {
                        q1ORKN(jRJCQt17);
                    } else {
                        z11 = false;
                    }
                    if (!z10 && !z11) {
                        z12 = false;
                    }
                    z13 = z12;
                }
                z11 = true;
                if (!z10) {
                    z12 = false;
                }
                z13 = z12;
            }
            z10 = true;
            if (fu36n3.W7Cnq5.uYRSwDm(jRJCQt17) > 0.5f) {
                yxejkub(jRJCQt17);
            } else {
                if (fu36n3.W7Cnq5.uYRSwDm(jRJCQt17) < -0.5f) {
                    q1ORKN(jRJCQt17);
                } else {
                    z11 = false;
                }
                if (!z10) {
                    z12 = false;
                }
                z13 = z12;
            }
            z11 = true;
            if (!z10) {
                z12 = false;
            }
            z13 = z12;
        }
        if (mTWLV(j10) || z13) {
            qLLw0g();
        }
        return fu36n3.W7Cnq5.jAM6dcNA(jEszJ2B0a, jBsO5Vo);
    }

    @Override // androidx.compose.foundation.TPlO3
    public boolean eszJ2B0a() {
        ItX6BnZf itX6BnZf = this.aXYSYCVY;
        EdgeEffect edgeEffect = itX6BnZf.zDWsfFRp;
        if (edgeEffect != null && AliKj1I.eszJ2B0a.aXYSYCVY(edgeEffect) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect2 = itX6BnZf.ivfTYNl;
        if (edgeEffect2 != null && AliKj1I.eszJ2B0a.aXYSYCVY(edgeEffect2) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect3 = itX6BnZf.osx7Pl0E;
        if (edgeEffect3 != null && AliKj1I.eszJ2B0a.aXYSYCVY(edgeEffect3) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect4 = itX6BnZf.dUI84;
        return (edgeEffect4 == null || AliKj1I.eszJ2B0a.aXYSYCVY(edgeEffect4) == 0.0f) ? false : true;
    }

    public final void jAM6dcNA(long j10) {
        boolean zOsx7Pl0E = fu36n3.VVpVRy.osx7Pl0E(this.osx7Pl0E, fu36n3.VVpVRy.aXYSYCVY.aXYSYCVY());
        boolean zOsx7Pl0E2 = fu36n3.VVpVRy.osx7Pl0E(j10, this.osx7Pl0E);
        this.osx7Pl0E = j10;
        if (!zOsx7Pl0E2) {
            this.aXYSYCVY.nyeBEo(fxz8mb.O5Z56VT6.eszJ2B0a(MathKt.roundToInt(fu36n3.VVpVRy.rjljd6i(j10)), MathKt.roundToInt(fu36n3.VVpVRy.dUI84(j10))));
        }
        if (zOsx7Pl0E || zOsx7Pl0E2) {
            return;
        }
        qLLw0g();
        oZ7qYn();
    }

    public final boolean mTWLV(long j10) {
        boolean z10;
        if (!this.aXYSYCVY.jAM6dcNA() || fu36n3.W7Cnq5.uTIfLNK0(j10) >= 0.0f) {
            z10 = false;
        } else {
            AliKj1I.eszJ2B0a.ivfTYNl(this.aXYSYCVY.oZ7qYn(), fu36n3.W7Cnq5.uTIfLNK0(j10));
            z10 = !this.aXYSYCVY.jAM6dcNA();
        }
        if (this.aXYSYCVY.n84TFkA9() && fu36n3.W7Cnq5.uTIfLNK0(j10) > 0.0f) {
            AliKj1I.eszJ2B0a.ivfTYNl(this.aXYSYCVY.zPJpxWz(), fu36n3.W7Cnq5.uTIfLNK0(j10));
            z10 = z10 || !this.aXYSYCVY.n84TFkA9();
        }
        if (this.aXYSYCVY.eImdmIyv() && fu36n3.W7Cnq5.uYRSwDm(j10) < 0.0f) {
            AliKj1I.eszJ2B0a.ivfTYNl(this.aXYSYCVY.q1ORKN(), fu36n3.W7Cnq5.uYRSwDm(j10));
            z10 = z10 || !this.aXYSYCVY.eImdmIyv();
        }
        if (!this.aXYSYCVY.yxejkub() || fu36n3.W7Cnq5.uYRSwDm(j10) <= 0.0f) {
            return z10;
        }
        AliKj1I.eszJ2B0a.ivfTYNl(this.aXYSYCVY.osx7Pl0E(), fu36n3.W7Cnq5.uYRSwDm(j10));
        return z10 || !this.aXYSYCVY.yxejkub();
    }

    public final void oZ7qYn() {
        boolean zIsFinished;
        ItX6BnZf itX6BnZf = this.aXYSYCVY;
        EdgeEffect edgeEffect = itX6BnZf.zDWsfFRp;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = edgeEffect.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = itX6BnZf.ivfTYNl;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished = edgeEffect2.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect3 = itX6BnZf.osx7Pl0E;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished = edgeEffect3.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect4 = itX6BnZf.dUI84;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished = edgeEffect4.isFinished() || zIsFinished;
        }
        if (zIsFinished) {
            qLLw0g();
        }
    }

    public final float q1ORKN(long j10) {
        float fUTIfLNK0 = fu36n3.W7Cnq5.uTIfLNK0(rjljd6i());
        float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(j10) / fu36n3.VVpVRy.dUI84(this.osx7Pl0E);
        EdgeEffect edgeEffectOsx7Pl0E = this.aXYSYCVY.osx7Pl0E();
        AliKj1I aliKj1I = AliKj1I.eszJ2B0a;
        return aliKj1I.aXYSYCVY(edgeEffectOsx7Pl0E) == 0.0f ? (-aliKj1I.zDWsfFRp(edgeEffectOsx7Pl0E, -fUYRSwDm, 1 - fUTIfLNK0)) * fu36n3.VVpVRy.dUI84(this.osx7Pl0E) : fu36n3.W7Cnq5.uYRSwDm(j10);
    }

    public final void qLLw0g() {
        if (this.zDWsfFRp) {
            this.eLbhX59K.setValue(Unit.INSTANCE);
        }
    }

    public final boolean rJCQt16() {
        boolean z10;
        if (this.aXYSYCVY.oyaOvpOs()) {
            uTIfLNK0(fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K());
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.aXYSYCVY.sMxPLer()) {
            uYRSwDm(fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K());
            z10 = true;
        }
        if (this.aXYSYCVY.eTQUrp()) {
            yxejkub(fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K());
            z10 = true;
        }
        if (!this.aXYSYCVY.rJCQt16()) {
            return z10;
        }
        q1ORKN(fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K());
        return true;
    }

    public final long rjljd6i() {
        fu36n3.W7Cnq5 w7Cnq5 = this.eszJ2B0a;
        long jBsO5Vo = w7Cnq5 != null ? w7Cnq5.bsO5Vo() : fu36n3.SFMiYa.aXYSYCVY(this.osx7Pl0E);
        return fu36n3.GU39Hcg.eszJ2B0a(fu36n3.W7Cnq5.uTIfLNK0(jBsO5Vo) / fu36n3.VVpVRy.rjljd6i(this.osx7Pl0E), fu36n3.W7Cnq5.uYRSwDm(jBsO5Vo) / fu36n3.VVpVRy.dUI84(this.osx7Pl0E));
    }

    public final float uTIfLNK0(long j10) {
        float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(rjljd6i());
        float fUTIfLNK0 = fu36n3.W7Cnq5.uTIfLNK0(j10) / fu36n3.VVpVRy.rjljd6i(this.osx7Pl0E);
        EdgeEffect edgeEffectOZ7qYn = this.aXYSYCVY.oZ7qYn();
        AliKj1I aliKj1I = AliKj1I.eszJ2B0a;
        return aliKj1I.aXYSYCVY(edgeEffectOZ7qYn) == 0.0f ? aliKj1I.zDWsfFRp(edgeEffectOZ7qYn, fUTIfLNK0, 1 - fUYRSwDm) * fu36n3.VVpVRy.rjljd6i(this.osx7Pl0E) : fu36n3.W7Cnq5.uTIfLNK0(j10);
    }

    public final float uYRSwDm(long j10) {
        float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(rjljd6i());
        float fUTIfLNK0 = fu36n3.W7Cnq5.uTIfLNK0(j10) / fu36n3.VVpVRy.rjljd6i(this.osx7Pl0E);
        EdgeEffect edgeEffectZPJpxWz = this.aXYSYCVY.zPJpxWz();
        AliKj1I aliKj1I = AliKj1I.eszJ2B0a;
        return aliKj1I.aXYSYCVY(edgeEffectZPJpxWz) == 0.0f ? (-aliKj1I.zDWsfFRp(edgeEffectZPJpxWz, -fUTIfLNK0, fUYRSwDm)) * fu36n3.VVpVRy.rjljd6i(this.osx7Pl0E) : fu36n3.W7Cnq5.uTIfLNK0(j10);
    }

    public final float yxejkub(long j10) {
        float fUTIfLNK0 = fu36n3.W7Cnq5.uTIfLNK0(rjljd6i());
        float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(j10) / fu36n3.VVpVRy.dUI84(this.osx7Pl0E);
        EdgeEffect edgeEffectQ1ORKN = this.aXYSYCVY.q1ORKN();
        AliKj1I aliKj1I = AliKj1I.eszJ2B0a;
        return aliKj1I.aXYSYCVY(edgeEffectQ1ORKN) == 0.0f ? aliKj1I.zDWsfFRp(edgeEffectQ1ORKN, fUYRSwDm, fUTIfLNK0) * fu36n3.VVpVRy.dUI84(this.osx7Pl0E) : fu36n3.W7Cnq5.uYRSwDm(j10);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x013e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0152  */
    /* JADX WARN: Code duplicated, block: B:57:0x015a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0176  */
    /* JADX WARN: Code duplicated, block: B:61:0x018a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0192  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
    
        if (r13.invoke(r11, r0) == r1) goto L50;
     */
    @Override // androidx.compose.foundation.TPlO3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object zDWsfFRp(long r11, kotlin.jvm.functions.Function2 r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instruction units count: 443
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AAnYcst.zDWsfFRp(long, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final FjjWA4N zPJpxWz() {
        return this.eLbhX59K;
    }
}
