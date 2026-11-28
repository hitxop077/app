package androidx.compose.animation.core;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.I8loLBkM;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ROakya {
    public final ROakya aXYSYCVY;
    public final androidx.compose.runtime.Wg91SLQ dUI84;
    public final String eLbhX59K;
    public final BcXKTU eszJ2B0a;
    public final androidx.compose.runtime.FjjWA4N ivfTYNl;
    public final androidx.compose.runtime.FjjWA4N oZ7qYn;
    public final androidx.compose.runtime.Wg91SLQ osx7Pl0E;
    public long q1ORKN;
    public final androidx.compose.runtime.FjjWA4N qLLw0g;
    public final androidx.compose.runtime.snapshots.Jg4Z0Io9 rjljd6i;
    public final QwG7ExJ uTIfLNK0;
    public final androidx.compose.runtime.FjjWA4N zDWsfFRp;
    public final androidx.compose.runtime.snapshots.Jg4Z0Io9 zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        Object aXYSYCVY();

        default boolean eszJ2B0a(Object obj, Object obj2) {
            return Intrinsics.areEqual(obj, zDWsfFRp()) && Intrinsics.areEqual(obj2, aXYSYCVY());
        }

        Object zDWsfFRp();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w implements QwG7ExJ {
        public final androidx.compose.runtime.Wg91SLQ bBHqyf;
        public final EY5bX cOkM2;
        public Gyx10a ca3iT;
        public final androidx.compose.runtime.BcXKTU dNE3s;
        public final androidx.compose.runtime.FjjWA4N fdmP9GD;
        public final androidx.compose.runtime.FjjWA4N gmzPK;
        public boolean i2VlO;
        public final Wg91SLQ njNibPNp;
        public final androidx.compose.runtime.FjjWA4N pz7TsV;
        public final String vo5p9AUA;
        public VaiTyLF vskcqLTQ;
        public final androidx.compose.runtime.FjjWA4N xINpNt2d;
        public boolean xnFvJEz;
        public final CuakH3s9 zYD7SXW6;
        public final androidx.compose.runtime.FjjWA4N zigsCJW;

        public LNd998w(Object obj, Gyx10a gyx10a, Wg91SLQ wg91SLQ, String str) {
            Object objInvoke;
            this.njNibPNp = wg91SLQ;
            this.vo5p9AUA = str;
            this.gmzPK = AWBQ0Hz.ivfTYNl(obj, null, 2, null);
            CuakH3s9 cuakH3s9Q1ORKN = JQAVH.q1ORKN(0.0f, 0.0f, null, 7, null);
            this.zYD7SXW6 = cuakH3s9Q1ORKN;
            this.xINpNt2d = AWBQ0Hz.ivfTYNl(cuakH3s9Q1ORKN, null, 2, null);
            this.fdmP9GD = AWBQ0Hz.ivfTYNl(new VaiTyLF(yxejkub(), wg91SLQ, obj, fk0tr(), gyx10a), null, 2, null);
            this.pz7TsV = AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
            this.dNE3s = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(-1.0f);
            this.zigsCJW = AWBQ0Hz.ivfTYNl(obj, null, 2, null);
            this.ca3iT = gyx10a;
            this.bBHqyf = I8loLBkM.eszJ2B0a(q1ORKN().eLbhX59K());
            Float f10 = (Float) GJpNs6.oZ7qYn().get(wg91SLQ);
            if (f10 != null) {
                float fFloatValue = f10.floatValue();
                Gyx10a gyx10a2 = (Gyx10a) wg91SLQ.eszJ2B0a().invoke(obj);
                int iAXYSYCVY = gyx10a2.aXYSYCVY();
                for (int i10 = 0; i10 < iAXYSYCVY; i10++) {
                    gyx10a2.ivfTYNl(i10, fFloatValue);
                }
                objInvoke = this.njNibPNp.aXYSYCVY().invoke(gyx10a2);
            } else {
                objInvoke = null;
            }
            this.cOkM2 = JQAVH.q1ORKN(0.0f, 0.0f, objInvoke, 3, null);
        }

        public static /* synthetic */ void rrOpSI(LNd998w lNd998w, Object obj, boolean z10, int i10, Object obj2) {
            if ((i10 & 1) != 0) {
                obj = lNd998w.getValue();
            }
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            lNd998w.m7KrVcu(obj, z10);
        }

        public final void aNB31q(float f10) {
            this.dNE3s.mTWLV(f10);
        }

        public final void ceTXybVl() {
            aNB31q(-2.0f);
        }

        public final void d3penA(long j10) {
            if (gA0EO() == -1.0f) {
                this.xnFvJEz = true;
                if (Intrinsics.areEqual(q1ORKN().osx7Pl0E(), q1ORKN().rjljd6i())) {
                    sVizei(q1ORKN().osx7Pl0E());
                } else {
                    sVizei(q1ORKN().ivfTYNl(j10));
                    this.ca3iT = q1ORKN().dUI84(j10);
                }
            }
        }

        public final void egsKh(long j10, boolean z10) {
            if (z10) {
                j10 = q1ORKN().eLbhX59K();
            }
            sVizei(q1ORKN().ivfTYNl(j10));
            this.ca3iT = q1ORKN().dUI84(j10);
            if (q1ORKN().aXYSYCVY(j10)) {
                ydGaB1bU(true);
            }
        }

        public final void f4bPf(VaiTyLF vaiTyLF) {
            this.fdmP9GD.setValue(vaiTyLF);
        }

        public final void fIz14cTt(Object obj) {
            this.gmzPK.setValue(obj);
        }

        public final Object fk0tr() {
            return this.gmzPK.getValue();
        }

        public final float gA0EO() {
            return this.dNE3s.eszJ2B0a();
        }

        @Override // androidx.compose.runtime.QwG7ExJ
        public Object getValue() {
            return this.zigsCJW.getValue();
        }

        public final void hOK23P5(Object obj, Object obj2, EY5bX eY5bX) {
            fIz14cTt(obj2);
            myMyVU(eY5bX);
            if (Intrinsics.areEqual(q1ORKN().rjljd6i(), obj) && Intrinsics.areEqual(q1ORKN().osx7Pl0E(), obj2)) {
                return;
            }
            rrOpSI(this, obj, false, 2, null);
        }

        public final DrXCNOo9.MY3jR jdF33N() {
            return null;
        }

        public final void m7KrVcu(Object obj, boolean z10) {
            VaiTyLF vaiTyLF = this.vskcqLTQ;
            if (Intrinsics.areEqual(vaiTyLF != null ? vaiTyLF.osx7Pl0E() : null, fk0tr())) {
                f4bPf(new VaiTyLF(this.cOkM2, this.njNibPNp, obj, obj, NUIvmoc.dUI84(this.ca3iT)));
                this.i2VlO = true;
                sgXstV(q1ORKN().eLbhX59K());
                return;
            }
            HicDZW hicDZWYxejkub = (!z10 || this.xnFvJEz || (yxejkub() instanceof CuakH3s9)) ? yxejkub() : this.cOkM2;
            if (ROakya.this.uTIfLNK0() > 0) {
                hicDZWYxejkub = JQAVH.eLbhX59K(hicDZWYxejkub, ROakya.this.uTIfLNK0());
            }
            f4bPf(new VaiTyLF(hicDZWYxejkub, this.njNibPNp, obj, fk0tr(), this.ca3iT));
            sgXstV(q1ORKN().eLbhX59K());
            this.i2VlO = false;
            ROakya.this.sMxPLer();
        }

        public final void myMyVU(EY5bX eY5bX) {
            this.xINpNt2d.setValue(eY5bX);
        }

        public final VaiTyLF q1ORKN() {
            return (VaiTyLF) this.fdmP9GD.getValue();
        }

        public final long sMxPLer() {
            return this.bBHqyf.ivfTYNl();
        }

        public void sVizei(Object obj) {
            this.zigsCJW.setValue(obj);
        }

        public final void sgXstV(long j10) {
            this.bBHqyf.nyeBEo(j10);
        }

        public String toString() {
            return "current value: " + getValue() + ", target: " + fk0tr() + ", spec: " + yxejkub();
        }

        public final void ydGaB1bU(boolean z10) {
            this.pz7TsV.setValue(Boolean.valueOf(z10));
        }

        public final void yiLiUsMh(Object obj, EY5bX eY5bX) {
            if (this.i2VlO) {
                VaiTyLF vaiTyLF = this.vskcqLTQ;
                if (Intrinsics.areEqual(obj, vaiTyLF != null ? vaiTyLF.osx7Pl0E() : null)) {
                    return;
                }
            }
            if (Intrinsics.areEqual(fk0tr(), obj) && gA0EO() == -1.0f) {
                return;
            }
            fIz14cTt(obj);
            myMyVU(eY5bX);
            m7KrVcu(gA0EO() == -3.0f ? obj : getValue(), !z3luKc());
            ydGaB1bU(gA0EO() == -3.0f);
            if (gA0EO() >= 0.0f) {
                sVizei(q1ORKN().ivfTYNl((long) (q1ORKN().eLbhX59K() * gA0EO())));
            } else if (gA0EO() == -3.0f) {
                sVizei(obj);
            }
            this.i2VlO = false;
            aNB31q(-1.0f);
        }

        public final EY5bX yxejkub() {
            return (EY5bX) this.xINpNt2d.getValue();
        }

        public final boolean z3luKc() {
            return ((Boolean) this.pz7TsV.getValue()).booleanValue();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR {
        public final String aXYSYCVY;
        public final androidx.compose.runtime.FjjWA4N eLbhX59K = AWBQ0Hz.ivfTYNl(null, null, 2, null);
        public final Wg91SLQ eszJ2B0a;

        /* JADX INFO: renamed from: androidx.compose.animation.core.ROakya$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public final class C0319MY3jR implements QwG7ExJ {
            public Function1 gmzPK;
            public final LNd998w njNibPNp;
            public Function1 vo5p9AUA;

            public C0319MY3jR(LNd998w lNd998w, Function1 function1, Function1 function2) {
                this.njNibPNp = lNd998w;
                this.vo5p9AUA = function1;
                this.gmzPK = function2;
            }

            public final void fk0tr(AAnYcst aAnYcst) {
                Object objInvoke = this.gmzPK.invoke(aAnYcst.aXYSYCVY());
                if (!ROakya.this.bsO5Vo()) {
                    this.njNibPNp.yiLiUsMh(objInvoke, (EY5bX) this.vo5p9AUA.invoke(aAnYcst));
                } else {
                    this.njNibPNp.hOK23P5(this.gmzPK.invoke(aAnYcst.zDWsfFRp()), objInvoke, (EY5bX) this.vo5p9AUA.invoke(aAnYcst));
                }
            }

            public final void gA0EO(Function1 function1) {
                this.vo5p9AUA = function1;
            }

            @Override // androidx.compose.runtime.QwG7ExJ
            public Object getValue() {
                fk0tr(ROakya.this.uYRSwDm());
                return this.njNibPNp.getValue();
            }

            public final void jdF33N(Function1 function1) {
                this.gmzPK = function1;
            }

            public final LNd998w q1ORKN() {
                return this.njNibPNp;
            }

            public final Function1 sMxPLer() {
                return this.vo5p9AUA;
            }

            public final Function1 yxejkub() {
                return this.gmzPK;
            }
        }

        public MY3jR(Wg91SLQ wg91SLQ, String str) {
            this.eszJ2B0a = wg91SLQ;
            this.aXYSYCVY = str;
        }

        public final C0319MY3jR aXYSYCVY() {
            return (C0319MY3jR) this.eLbhX59K.getValue();
        }

        public final void eLbhX59K(C0319MY3jR c0319MY3jR) {
            this.eLbhX59K.setValue(c0319MY3jR);
        }

        public final QwG7ExJ eszJ2B0a(Function1 function1, Function1 function2) {
            C0319MY3jR c0319MY3jRAXYSYCVY = aXYSYCVY();
            if (c0319MY3jRAXYSYCVY == null) {
                ROakya rOakya = ROakya.this;
                c0319MY3jRAXYSYCVY = new C0319MY3jR(rOakya.new LNd998w(function2.invoke(rOakya.oZ7qYn()), Bv3FS.rjljd6i(this.eszJ2B0a, function2.invoke(ROakya.this.oZ7qYn())), this.eszJ2B0a, this.aXYSYCVY), function1, function2);
                ROakya rOakya2 = ROakya.this;
                eLbhX59K(c0319MY3jRAXYSYCVY);
                rOakya2.eLbhX59K(c0319MY3jRAXYSYCVY.q1ORKN());
            }
            ROakya rOakya3 = ROakya.this;
            c0319MY3jRAXYSYCVY.jdF33N(function2);
            c0319MY3jRAXYSYCVY.gA0EO(function1);
            c0319MY3jRAXYSYCVY.fk0tr(rOakya3.uYRSwDm());
            return c0319MY3jRAXYSYCVY;
        }

        public final void zDWsfFRp() {
            C0319MY3jR c0319MY3jRAXYSYCVY = aXYSYCVY();
            if (c0319MY3jRAXYSYCVY != null) {
                ROakya rOakya = ROakya.this;
                c0319MY3jRAXYSYCVY.q1ORKN().hOK23P5(c0319MY3jRAXYSYCVY.yxejkub().invoke(rOakya.uYRSwDm().zDWsfFRp()), c0319MY3jRAXYSYCVY.yxejkub().invoke(rOakya.uYRSwDm().aXYSYCVY()), (EY5bX) c0319MY3jRAXYSYCVY.sMxPLer().invoke(rOakya.uYRSwDm()));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        final /* synthetic */ kotlinx.coroutines.QLaNltKD $coroutineScope;
        final /* synthetic */ ROakya this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            float F$0;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ROakya this$0;

            /* JADX INFO: renamed from: androidx.compose.animation.core.ROakya$N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0320MY3jR extends Lambda implements Function1 {
                final /* synthetic */ float $durationScale;
                final /* synthetic */ ROakya this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0320MY3jR(ROakya rOakya, float f10) {
                    super(1);
                    this.this$0 = rOakya;
                    this.$durationScale = f10;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Number) obj).longValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(long j10) {
                    if (this.this$0.bsO5Vo()) {
                        return;
                    }
                    this.this$0.eImdmIyv(j10, this.$durationScale);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(ROakya rOakya, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = rOakya;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                float fUYRSwDm;
                kotlinx.coroutines.QLaNltKD qLaNltKD;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.QLaNltKD qLaNltKD2 = (kotlinx.coroutines.QLaNltKD) this.L$0;
                    fUYRSwDm = PNhZ1c.uYRSwDm(qLaNltKD2.getCoroutineContext());
                    qLaNltKD = qLaNltKD2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fUYRSwDm = this.F$0;
                    qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                while (kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
                    C0320MY3jR c0320MY3jR = new C0320MY3jR(this.this$0, fUYRSwDm);
                    this.L$0 = qLaNltKD;
                    this.F$0 = fUYRSwDm;
                    this.label = 1;
                    if (androidx.compose.runtime.FtRxP0tp.eLbhX59K(c0320MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(kotlinx.coroutines.QLaNltKD qLaNltKD, ROakya rOakya) {
            super(1);
            this.$coroutineScope = qLaNltKD;
            this.this$0 = rOakya;
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.runtime.UvR31Td invoke(androidx.compose.runtime.O0DWnU o0DWnU) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$coroutineScope, null, kotlinx.coroutines.CWlPQz9u.UNDISPATCHED, new MY3jR(this.this$0, null), 1, null);
            return new AAnYcst();
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements androidx.compose.runtime.UvR31Td {
            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements AAnYcst {
        public final Object aXYSYCVY;
        public final Object eszJ2B0a;

        public RFQ3AA8(Object obj, Object obj2) {
            this.eszJ2B0a = obj;
            this.aXYSYCVY = obj2;
        }

        @Override // androidx.compose.animation.core.ROakya.AAnYcst
        public Object aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(zDWsfFRp(), aAnYcst.zDWsfFRp()) && Intrinsics.areEqual(aXYSYCVY(), aAnYcst.aXYSYCVY());
        }

        public int hashCode() {
            Object objZDWsfFRp = zDWsfFRp();
            int iHashCode = (objZDWsfFRp != null ? objZDWsfFRp.hashCode() : 0) * 31;
            Object objAXYSYCVY = aXYSYCVY();
            return iHashCode + (objAXYSYCVY != null ? objAXYSYCVY.hashCode() : 0);
        }

        @Override // androidx.compose.animation.core.ROakya.AAnYcst
        public Object zDWsfFRp() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function0 {
        public W7Cnq5() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(ROakya.this.osx7Pl0E());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ Object $targetState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Object obj, int i10) {
            super(2);
            this.$targetState = obj;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            ROakya.this.ivfTYNl(this.$targetState, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    public ROakya(BcXKTU bcXKTU, ROakya rOakya, String str) {
        this.eszJ2B0a = bcXKTU;
        this.aXYSYCVY = rOakya;
        this.eLbhX59K = str;
        this.zDWsfFRp = AWBQ0Hz.ivfTYNl(oZ7qYn(), null, 2, null);
        this.ivfTYNl = AWBQ0Hz.ivfTYNl(new RFQ3AA8(oZ7qYn(), oZ7qYn()), null, 2, null);
        this.osx7Pl0E = I8loLBkM.eszJ2B0a(0L);
        this.dUI84 = I8loLBkM.eszJ2B0a(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        this.oZ7qYn = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.rjljd6i = SvaBAkIt.osx7Pl0E();
        this.zPJpxWz = SvaBAkIt.osx7Pl0E();
        this.qLLw0g = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.uTIfLNK0 = SvaBAkIt.ivfTYNl(new W7Cnq5());
        bcXKTU.osx7Pl0E(this);
    }

    public final void aNB31q(Object obj) {
        if (Intrinsics.areEqual(mTWLV(), obj)) {
            return;
        }
        d3penA(new RFQ3AA8(mTWLV(), obj));
        if (!Intrinsics.areEqual(oZ7qYn(), mTWLV())) {
            this.eszJ2B0a.zDWsfFRp(mTWLV());
        }
        myMyVU(obj);
        if (!n84TFkA9()) {
            sgXstV(true);
        }
        fk0tr();
    }

    public final boolean bsO5Vo() {
        return ((Boolean) this.qLLw0g.getValue()).booleanValue();
    }

    public final void c1pvtY() {
        eTQUrp();
        this.eszJ2B0a.dUI84();
    }

    public final void ceTXybVl(boolean z10) {
        this.qLLw0g.setValue(Boolean.valueOf(z10));
    }

    public final void d3penA(AAnYcst aAnYcst) {
        this.ivfTYNl.setValue(aAnYcst);
    }

    public final List dUI84() {
        return this.rjljd6i;
    }

    public final void eImdmIyv(long j10, float f10) {
        if (yxejkub() == Long.MIN_VALUE) {
            nyeBEo(j10);
        }
        long jYxejkub = j10 - yxejkub();
        if (f10 != 0.0f) {
            jYxejkub = MathKt.roundToLong(jYxejkub / ((double) f10));
        }
        egsKh(jYxejkub);
        mK94T(jYxejkub, f10 == 0.0f);
    }

    public final boolean eLbhX59K(LNd998w lNd998w) {
        return this.rjljd6i.add(lNd998w);
    }

    public final void eTQUrp() {
        f4bPf(Long.MIN_VALUE);
        BcXKTU bcXKTU = this.eszJ2B0a;
        if (bcXKTU instanceof Kuh1mAB7) {
            bcXKTU.zDWsfFRp(mTWLV());
        }
        egsKh(0L);
        this.eszJ2B0a.ivfTYNl(false);
        androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9 = this.zPJpxWz;
        int size = jg4Z0Io9.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((ROakya) jg4Z0Io9.get(i10)).eTQUrp();
        }
    }

    public final void egsKh(long j10) {
        if (this.aXYSYCVY == null) {
            ydGaB1bU(j10);
        }
    }

    public final void f4bPf(long j10) {
        this.dUI84.nyeBEo(j10);
    }

    public final void fk0tr() {
        androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9 = this.rjljd6i;
        int size = jg4Z0Io9.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((LNd998w) jg4Z0Io9.get(i10)).ceTXybVl();
        }
        androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io10 = this.zPJpxWz;
        int size2 = jg4Z0Io10.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((ROakya) jg4Z0Io10.get(i11)).fk0tr();
        }
    }

    public final boolean gA0EO(ROakya rOakya) {
        return this.zPJpxWz.remove(rOakya);
    }

    public final void ivfTYNl(Object obj, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1493585151);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? sFMiYaMK94T.mTWLV(obj) : sFMiYaMK94T.aNB31q(obj) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(this) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1493585151, i11, -1, "androidx.compose.animation.core.Transition.animateTo (Transition.kt:1211)");
            }
            if (bsO5Vo()) {
                sFMiYaMK94T.rJCQt16(1823992347);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(1822507602);
                aNB31q(obj);
                if (!Intrinsics.areEqual(obj, oZ7qYn()) || n84TFkA9() || rtsRj()) {
                    sFMiYaMK94T.rJCQt16(1822738893);
                    Object objSgXstV = sFMiYaMK94T.sgXstV();
                    androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I);
                        objSgXstV = aliKj1I;
                    }
                    kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
                    int i12 = i11 & 112;
                    boolean zANB31q = (i12 == 32) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a);
                    Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new N1vNRFSd(qLaNltKDEszJ2B0a, this);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    androidx.compose.runtime.CWlPQz9u.aXYSYCVY(qLaNltKDEszJ2B0a, this, (Function1) objSgXstV2, sFMiYaMK94T, i12);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(1823982427);
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new XbU7b(obj, i10));
        }
    }

    public final List jAM6dcNA() {
        return this.zPJpxWz;
    }

    public final void jdF33N(LNd998w lNd998w) {
        this.rjljd6i.remove(lNd998w);
    }

    public final void mK94T(long j10, boolean z10) {
        boolean z11 = true;
        if (yxejkub() == Long.MIN_VALUE) {
            nyeBEo(j10);
        } else if (!this.eszJ2B0a.eLbhX59K()) {
            this.eszJ2B0a.ivfTYNl(true);
        }
        sgXstV(false);
        androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9 = this.rjljd6i;
        int size = jg4Z0Io9.size();
        for (int i10 = 0; i10 < size; i10++) {
            LNd998w lNd998w = (LNd998w) jg4Z0Io9.get(i10);
            if (!lNd998w.z3luKc()) {
                lNd998w.egsKh(j10, z10);
            }
            if (!lNd998w.z3luKc()) {
                z11 = false;
            }
        }
        androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io10 = this.zPJpxWz;
        int size2 = jg4Z0Io10.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ROakya rOakya = (ROakya) jg4Z0Io10.get(i11);
            if (!Intrinsics.areEqual(rOakya.mTWLV(), rOakya.oZ7qYn())) {
                rOakya.mK94T(j10, z10);
            }
            if (!Intrinsics.areEqual(rOakya.mTWLV(), rOakya.oZ7qYn())) {
                z11 = false;
            }
        }
        if (z11) {
            eTQUrp();
        }
    }

    public final Object mTWLV() {
        return this.zDWsfFRp.getValue();
    }

    public final void myMyVU(Object obj) {
        this.zDWsfFRp.setValue(obj);
    }

    public final boolean n84TFkA9() {
        return yxejkub() != Long.MIN_VALUE;
    }

    public final void nyeBEo(long j10) {
        f4bPf(j10);
        this.eszJ2B0a.ivfTYNl(true);
    }

    public final Object oZ7qYn() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    public final long osx7Pl0E() {
        androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9 = this.rjljd6i;
        int size = jg4Z0Io9.size();
        long jMax = 0;
        for (int i10 = 0; i10 < size; i10++) {
            jMax = Math.max(jMax, ((LNd998w) jg4Z0Io9.get(i10)).sMxPLer());
        }
        androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io10 = this.zPJpxWz;
        int size2 = jg4Z0Io10.size();
        for (int i11 = 0; i11 < size2; i11++) {
            jMax = Math.max(jMax, ((ROakya) jg4Z0Io10.get(i11)).osx7Pl0E());
        }
        return jMax;
    }

    public final long oyaOvpOs() {
        return this.osx7Pl0E.ivfTYNl();
    }

    public final ROakya q1ORKN() {
        return this.aXYSYCVY;
    }

    public final long qLLw0g() {
        return this.q1ORKN;
    }

    public final long rJCQt16() {
        return ((Number) this.uTIfLNK0.getValue()).longValue();
    }

    public final boolean rjljd6i() {
        androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9 = this.rjljd6i;
        int size = jg4Z0Io9.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((LNd998w) jg4Z0Io9.get(i10)).jdF33N();
        }
        androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io10 = this.zPJpxWz;
        int size2 = jg4Z0Io10.size();
        for (int i11 = 0; i11 < size2; i11++) {
            if (((ROakya) jg4Z0Io10.get(i11)).rjljd6i()) {
                return true;
            }
        }
        return false;
    }

    public final boolean rtsRj() {
        return ((Boolean) this.oZ7qYn.getValue()).booleanValue();
    }

    public final void sMxPLer() {
        sgXstV(true);
        if (bsO5Vo()) {
            androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9 = this.rjljd6i;
            int size = jg4Z0Io9.size();
            long jMax = 0;
            for (int i10 = 0; i10 < size; i10++) {
                LNd998w lNd998w = (LNd998w) jg4Z0Io9.get(i10);
                jMax = Math.max(jMax, lNd998w.sMxPLer());
                lNd998w.d3penA(this.q1ORKN);
            }
            sgXstV(false);
        }
    }

    public final void sgXstV(boolean z10) {
        this.oZ7qYn.setValue(Boolean.valueOf(z10));
    }

    public String toString() {
        List listDUI84 = dUI84();
        int size = listDUI84.size();
        String str = "Transition animation values: ";
        for (int i10 = 0; i10 < size; i10++) {
            str = str + ((LNd998w) listDUI84.get(i10)) + ", ";
        }
        return str;
    }

    public final long uTIfLNK0() {
        ROakya rOakya = this.aXYSYCVY;
        return rOakya != null ? rOakya.uTIfLNK0() : oyaOvpOs();
    }

    public final AAnYcst uYRSwDm() {
        return (AAnYcst) this.ivfTYNl.getValue();
    }

    public final void wtGiK9b(MY3jR mY3jR) {
        LNd998w lNd998wQ1ORKN;
        MY3jR.C0319MY3jR c0319MY3jRAXYSYCVY = mY3jR.aXYSYCVY();
        if (c0319MY3jRAXYSYCVY == null || (lNd998wQ1ORKN = c0319MY3jRAXYSYCVY.q1ORKN()) == null) {
            return;
        }
        jdF33N(lNd998wQ1ORKN);
    }

    public final void ydGaB1bU(long j10) {
        this.osx7Pl0E.nyeBEo(j10);
    }

    public final long yxejkub() {
        return this.dUI84.ivfTYNl();
    }

    public final void z3luKc(Object obj, Object obj2, long j10) {
        f4bPf(Long.MIN_VALUE);
        this.eszJ2B0a.ivfTYNl(false);
        if (!bsO5Vo() || !Intrinsics.areEqual(oZ7qYn(), obj) || !Intrinsics.areEqual(mTWLV(), obj2)) {
            if (!Intrinsics.areEqual(oZ7qYn(), obj)) {
                BcXKTU bcXKTU = this.eszJ2B0a;
                if (bcXKTU instanceof Kuh1mAB7) {
                    bcXKTU.zDWsfFRp(obj);
                }
            }
            myMyVU(obj2);
            ceTXybVl(true);
            d3penA(new RFQ3AA8(obj, obj2));
        }
        androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9 = this.zPJpxWz;
        int size = jg4Z0Io9.size();
        for (int i10 = 0; i10 < size; i10++) {
            ROakya rOakya = (ROakya) jg4Z0Io9.get(i10);
            Intrinsics.checkNotNull(rOakya, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if (rOakya.bsO5Vo()) {
                rOakya.z3luKc(rOakya.oZ7qYn(), rOakya.mTWLV(), j10);
            }
        }
        androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io10 = this.rjljd6i;
        int size2 = jg4Z0Io10.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((LNd998w) jg4Z0Io10.get(i11)).d3penA(j10);
        }
        this.q1ORKN = j10;
    }

    public final boolean zDWsfFRp(ROakya rOakya) {
        return this.zPJpxWz.add(rOakya);
    }

    public final String zPJpxWz() {
        return this.eLbhX59K;
    }

    public ROakya(BcXKTU bcXKTU, String str) {
        this(bcXKTU, null, str);
    }

    public ROakya(Object obj, String str) {
        this(new Kuh1mAB7(obj), null, str);
    }
}
