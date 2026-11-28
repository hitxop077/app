package coil.compose;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.B7jyquGm;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.layout.Lx1jI;
import azd8af.U080F;
import fu36n3.VVpVRy;
import kotlin.Function;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst extends androidx.compose.ui.graphics.painter.LNd998w implements B7jyquGm {
    public androidx.compose.ui.graphics.painter.LNd998w bBHqyf;
    public Function1 cOkM2;
    public RFQ3AA8 ca3iT;
    public final FjjWA4N kEFka3;
    public boolean lw3QOa;
    public final FjjWA4N nhkrxQ;
    public final FjjWA4N qLTwSRg;
    public Lx1jI sRtu3PUY;
    public QLaNltKD vskcqLTQ;
    public Function1 xnFvJEz;
    public int ytgMq;
    public static final C0794AAnYcst gzG2nSGx = new C0794AAnYcst(null);
    public static final Function1 aunfN = MY3jR.INSTANCE;
    public final ItX6BnZf pz7TsV = FsJiNjAN.eszJ2B0a(VVpVRy.eLbhX59K(VVpVRy.aXYSYCVY.aXYSYCVY()));
    public final FjjWA4N dNE3s = AWBQ0Hz.ivfTYNl(null, null, 2, null);
    public final FjjWA4N i2VlO = AWBQ0Hz.ivfTYNl(Float.valueOf(1.0f), null, 2, null);
    public final FjjWA4N zigsCJW = AWBQ0Hz.ivfTYNl(null, null, 2, null);

    /* JADX INFO: renamed from: coil.compose.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0794AAnYcst {
        public /* synthetic */ C0794AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Function1 eszJ2B0a() {
            return AAnYcst.aunfN;
        }

        public C0794AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: coil.compose.AAnYcst$LNd998w$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0795AAnYcst extends SuspendLambda implements Function2 {
            Object L$0;
            int label;
            final /* synthetic */ AAnYcst this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0795AAnYcst(AAnYcst aAnYcst, Continuation<? super C0795AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = aAnYcst;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0795AAnYcst(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(azd8af.W7Cnq5 w7Cnq5, Continuation<? super RFQ3AA8> continuation) {
                return ((C0795AAnYcst) create(w7Cnq5, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                AAnYcst aAnYcst;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    AAnYcst aAnYcst2 = this.this$0;
                    coil.N1vNRFSd n1vNRFSdOyaOvpOs = aAnYcst2.oyaOvpOs();
                    AAnYcst aAnYcst3 = this.this$0;
                    azd8af.W7Cnq5 w7Cnq5SgXstV = aAnYcst3.sgXstV(aAnYcst3.bsO5Vo());
                    this.L$0 = aAnYcst2;
                    this.label = 1;
                    Object objZDWsfFRp = n1vNRFSdOyaOvpOs.zDWsfFRp(w7Cnq5SgXstV, this);
                    if (objZDWsfFRp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    aAnYcst = aAnYcst2;
                    obj = objZDWsfFRp;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aAnYcst = (AAnYcst) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                return aAnYcst.myMyVU((azd8af.GU39Hcg) obj);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ AAnYcst this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(AAnYcst aAnYcst) {
                super(0);
                this.this$0 = aAnYcst;
            }

            @Override // kotlin.jvm.functions.Function0
            public final azd8af.W7Cnq5 invoke() {
                return this.this$0.bsO5Vo();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class RFQ3AA8 implements kotlinx.coroutines.flow.JQAVH, FunctionAdapter {
            public final /* synthetic */ AAnYcst njNibPNp;

            public RFQ3AA8(AAnYcst aAnYcst) {
                this.njNibPNp = aAnYcst;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof kotlinx.coroutines.flow.JQAVH) && (obj instanceof FunctionAdapter)) {
                    return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(RFQ3AA8 rfq3aa8, Continuation continuation) {
                Object objInvokeSuspend$updateState = LNd998w.invokeSuspend$updateState(this.njNibPNp, rfq3aa8, continuation);
                return objInvokeSuspend$updateState == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvokeSuspend$updateState : Unit.INSTANCE;
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function getFunctionDelegate() {
                return new AdaptedFunctionReference(2, this.njNibPNp, AAnYcst.class, "updateState", "updateState(Lcoil/compose/AsyncImagePainter$State;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ Object invokeSuspend$updateState(AAnYcst aAnYcst, RFQ3AA8 rfq3aa8, Continuation continuation) {
            aAnYcst.ydGaB1bU(rfq3aa8);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWANB31q = kotlinx.coroutines.flow.Lx1jI.aNB31q(SvaBAkIt.rtsRj(new MY3jR(AAnYcst.this)), new C0795AAnYcst(AAnYcst.this, null));
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(AAnYcst.this);
                this.label = 1;
                if (hicDZWANB31q.collect(rfq3aa8, this) == coroutine_suspended) {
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
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 {

        /* JADX INFO: renamed from: coil.compose.AAnYcst$RFQ3AA8$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0796AAnYcst extends RFQ3AA8 {
            public final azd8af.N1vNRFSd aXYSYCVY;
            public final androidx.compose.ui.graphics.painter.LNd998w eszJ2B0a;

            public C0796AAnYcst(androidx.compose.ui.graphics.painter.LNd998w lNd998w, azd8af.N1vNRFSd n1vNRFSd) {
                super(null);
                this.eszJ2B0a = lNd998w;
                this.aXYSYCVY = n1vNRFSd;
            }

            public final azd8af.N1vNRFSd aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0796AAnYcst)) {
                    return false;
                }
                C0796AAnYcst c0796AAnYcst = (C0796AAnYcst) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, c0796AAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, c0796AAnYcst.aXYSYCVY);
            }

            @Override // coil.compose.AAnYcst.RFQ3AA8
            public androidx.compose.ui.graphics.painter.LNd998w eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                androidx.compose.ui.graphics.painter.LNd998w lNd998w = this.eszJ2B0a;
                return ((lNd998w == null ? 0 : lNd998w.hashCode()) * 31) + this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "Error(painter=" + this.eszJ2B0a + ", result=" + this.aXYSYCVY + ')';
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends RFQ3AA8 {
            public final U080F aXYSYCVY;
            public final androidx.compose.ui.graphics.painter.LNd998w eszJ2B0a;

            public LNd998w(androidx.compose.ui.graphics.painter.LNd998w lNd998w, U080F u080f) {
                super(null);
                this.eszJ2B0a = lNd998w;
                this.aXYSYCVY = u080f;
            }

            public final U080F aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof LNd998w)) {
                    return false;
                }
                LNd998w lNd998w = (LNd998w) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY);
            }

            @Override // coil.compose.AAnYcst.RFQ3AA8
            public androidx.compose.ui.graphics.painter.LNd998w eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "Success(painter=" + this.eszJ2B0a + ", result=" + this.aXYSYCVY + ')';
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends RFQ3AA8 {
            public static final MY3jR eszJ2B0a = new MY3jR();

            public MY3jR() {
                super(null);
            }

            @Override // coil.compose.AAnYcst.RFQ3AA8
            public androidx.compose.ui.graphics.painter.LNd998w eszJ2B0a() {
                return null;
            }
        }

        /* JADX INFO: renamed from: coil.compose.AAnYcst$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0797RFQ3AA8 extends RFQ3AA8 {
            public final androidx.compose.ui.graphics.painter.LNd998w eszJ2B0a;

            public C0797RFQ3AA8(androidx.compose.ui.graphics.painter.LNd998w lNd998w) {
                super(null);
                this.eszJ2B0a = lNd998w;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0797RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((C0797RFQ3AA8) obj).eszJ2B0a);
            }

            @Override // coil.compose.AAnYcst.RFQ3AA8
            public androidx.compose.ui.graphics.painter.LNd998w eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                androidx.compose.ui.graphics.painter.LNd998w lNd998w = this.eszJ2B0a;
                if (lNd998w == null) {
                    return 0;
                }
                return lNd998w.hashCode();
            }

            public String toString() {
                return "Loading(painter=" + this.eszJ2B0a + ')';
            }
        }

        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract androidx.compose.ui.graphics.painter.LNd998w eszJ2B0a();

        public RFQ3AA8() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements l2hxr7s.HicDZW {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.HicDZW {
            public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

            /* JADX INFO: renamed from: coil.compose.AAnYcst$XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0798MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

                /* JADX INFO: renamed from: coil.compose.AAnYcst$XbU7b$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0799MY3jR extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public C0799MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C0798MY3jR.this.emit(null, this);
                    }
                }

                public C0798MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                    this.njNibPNp = jqavh;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C0799MY3jR c0799MY3jR;
                    if (continuation instanceof C0799MY3jR) {
                        c0799MY3jR = (C0799MY3jR) continuation;
                        int i10 = c0799MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0799MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c0799MY3jR = new C0799MY3jR(continuation);
                        }
                    } else {
                        c0799MY3jR = new C0799MY3jR(continuation);
                    }
                    Object obj2 = c0799MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c0799MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                        l2hxr7s.GU39Hcg gU39HcgIvfTYNl = coil.compose.RFQ3AA8.ivfTYNl(((VVpVRy) obj).uTIfLNK0());
                        if (gU39HcgIvfTYNl != null) {
                            c0799MY3jR.label = 1;
                            if (jqavh.emit(gU39HcgIvfTYNl, c0799MY3jR) == coroutine_suspended) {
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
                Object objCollect = this.njNibPNp.collect(new C0798MY3jR(jqavh), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        public XbU7b() {
        }

        @Override // l2hxr7s.HicDZW
        public final Object zDWsfFRp(Continuation continuation) {
            return kotlinx.coroutines.flow.Lx1jI.mK94T(new MY3jR(AAnYcst.this.pz7TsV), continuation);
        }
    }

    public AAnYcst(azd8af.W7Cnq5 w7Cnq5, coil.N1vNRFSd n1vNRFSd) {
        RFQ3AA8.MY3jR mY3jR = RFQ3AA8.MY3jR.eszJ2B0a;
        this.ca3iT = mY3jR;
        this.xnFvJEz = aunfN;
        this.sRtu3PUY = Lx1jI.eszJ2B0a.ivfTYNl();
        this.ytgMq = androidx.compose.ui.graphics.drawscope.XbU7b.osx7Pl0E.aXYSYCVY();
        this.qLTwSRg = AWBQ0Hz.ivfTYNl(mY3jR, null, 2, null);
        this.kEFka3 = AWBQ0Hz.ivfTYNl(w7Cnq5, null, 2, null);
        this.nhkrxQ = AWBQ0Hz.ivfTYNl(n1vNRFSd, null, 2, null);
    }

    private final void c1pvtY(float f10) {
        this.i2VlO.setValue(Float.valueOf(f10));
    }

    private final void eImdmIyv(CpUzy cpUzy) {
        this.zigsCJW.setValue(cpUzy);
    }

    private final float jAM6dcNA() {
        return ((Number) this.i2VlO.getValue()).floatValue();
    }

    private final void jdF33N(androidx.compose.ui.graphics.painter.LNd998w lNd998w) {
        this.dNE3s.setValue(lNd998w);
    }

    private final androidx.compose.ui.graphics.painter.LNd998w n84TFkA9() {
        return (androidx.compose.ui.graphics.painter.LNd998w) this.dNE3s.getValue();
    }

    private final void rJCQt16() {
        QLaNltKD qLaNltKD = this.vskcqLTQ;
        if (qLaNltKD != null) {
            YcaGN.osx7Pl0E(qLaNltKD, null, 1, null);
        }
        this.vskcqLTQ = null;
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public boolean aXYSYCVY(CpUzy cpUzy) {
        eImdmIyv(cpUzy);
        return true;
    }

    public final azd8af.W7Cnq5 bsO5Vo() {
        return (azd8af.W7Cnq5) this.kEFka3.getValue();
    }

    public final void ceTXybVl(androidx.compose.ui.graphics.painter.LNd998w lNd998w) {
        this.bBHqyf = lNd998w;
        jdF33N(lNd998w);
    }

    public final void d3penA(RFQ3AA8 rfq3aa8) {
        this.ca3iT = rfq3aa8;
        z3luKc(rfq3aa8);
    }

    public final void eTQUrp(int i10) {
        this.ytgMq = i10;
    }

    public final void egsKh(Function1 function1) {
        this.xnFvJEz = function1;
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public boolean eszJ2B0a(float f10) {
        c1pvtY(f10);
        return true;
    }

    public final androidx.compose.ui.graphics.painter.LNd998w f4bPf(Drawable drawable) {
        return drawable instanceof BitmapDrawable ? androidx.compose.ui.graphics.painter.AAnYcst.aXYSYCVY(androidx.compose.ui.graphics.YcaGN.eLbhX59K(((BitmapDrawable) drawable).getBitmap()), 0L, 0L, this.ytgMq, 6, null) : new dy3of.AAnYcst(drawable.mutate());
    }

    public final void fk0tr(azd8af.W7Cnq5 w7Cnq5) {
        this.kEFka3.setValue(w7Cnq5);
    }

    public final void gA0EO(boolean z10) {
        this.lw3QOa = z10;
    }

    public final void mK94T(Lx1jI lx1jI) {
        this.sRtu3PUY = lx1jI;
    }

    public final RFQ3AA8 myMyVU(azd8af.GU39Hcg gU39Hcg) {
        if (gU39Hcg instanceof U080F) {
            U080F u080f = (U080F) gU39Hcg;
            return new RFQ3AA8.LNd998w(f4bPf(u080f.eszJ2B0a()), u080f);
        }
        if (!(gU39Hcg instanceof azd8af.N1vNRFSd)) {
            throw new NoWhenBranchMatchedException();
        }
        Drawable drawableEszJ2B0a = gU39Hcg.eszJ2B0a();
        return new RFQ3AA8.C0796AAnYcst(drawableEszJ2B0a != null ? f4bPf(drawableEszJ2B0a) : null, (azd8af.N1vNRFSd) gU39Hcg);
    }

    public final void nyeBEo(coil.N1vNRFSd n1vNRFSd) {
        this.nhkrxQ.setValue(n1vNRFSd);
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public long oZ7qYn() {
        androidx.compose.ui.graphics.painter.LNd998w lNd998wN84TFkA9 = n84TFkA9();
        return lNd998wN84TFkA9 != null ? lNd998wN84TFkA9.oZ7qYn() : VVpVRy.aXYSYCVY.eszJ2B0a();
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onAbandoned() {
        rJCQt16();
        Object obj = this.bBHqyf;
        B7jyquGm b7jyquGm = obj instanceof B7jyquGm ? (B7jyquGm) obj : null;
        if (b7jyquGm != null) {
            b7jyquGm.onAbandoned();
        }
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onForgotten() {
        rJCQt16();
        Object obj = this.bBHqyf;
        B7jyquGm b7jyquGm = obj instanceof B7jyquGm ? (B7jyquGm) obj : null;
        if (b7jyquGm != null) {
            b7jyquGm.onForgotten();
        }
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onRemembered() {
        if (this.vskcqLTQ != null) {
            return;
        }
        QLaNltKD qLaNltKDEszJ2B0a = YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(Q5YIo.eLbhX59K().cn2fu()));
        this.vskcqLTQ = qLaNltKDEszJ2B0a;
        Object obj = this.bBHqyf;
        B7jyquGm b7jyquGm = obj instanceof B7jyquGm ? (B7jyquGm) obj : null;
        if (b7jyquGm != null) {
            b7jyquGm.onRemembered();
        }
        if (!this.lw3QOa) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKDEszJ2B0a, null, null, new LNd998w(null), 3, null);
        } else {
            Drawable drawableFk0tr = azd8af.W7Cnq5.m7KrVcu(bsO5Vo(), null, 1, null).zDWsfFRp(oyaOvpOs().aXYSYCVY()).eszJ2B0a().fk0tr();
            ydGaB1bU(new RFQ3AA8.C0797RFQ3AA8(drawableFk0tr != null ? f4bPf(drawableFk0tr) : null));
        }
    }

    public final coil.N1vNRFSd oyaOvpOs() {
        return (coil.N1vNRFSd) this.nhkrxQ.getValue();
    }

    public final CpUzy rtsRj() {
        return (CpUzy) this.zigsCJW.getValue();
    }

    public final coil.compose.XbU7b sMxPLer(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
        azd8af.GU39Hcg gU39HcgAXYSYCVY;
        if (!(rfq3aa9 instanceof RFQ3AA8.LNd998w)) {
            if (rfq3aa9 instanceof RFQ3AA8.C0796AAnYcst) {
                gU39HcgAXYSYCVY = ((RFQ3AA8.C0796AAnYcst) rfq3aa9).aXYSYCVY();
            }
            return null;
        }
        gU39HcgAXYSYCVY = ((RFQ3AA8.LNd998w) rfq3aa9).aXYSYCVY();
        gU39HcgAXYSYCVY.aXYSYCVY().fIz14cTt().eszJ2B0a(coil.compose.RFQ3AA8.eszJ2B0a, gU39HcgAXYSYCVY);
        return null;
    }

    public final azd8af.W7Cnq5 sgXstV(azd8af.W7Cnq5 w7Cnq5) {
        azd8af.W7Cnq5.MY3jR mY3jRUTIfLNK0 = azd8af.W7Cnq5.m7KrVcu(w7Cnq5, null, 1, null).uTIfLNK0(new N1vNRFSd());
        if (w7Cnq5.rJCQt16().uTIfLNK0() == null) {
            mY3jRUTIfLNK0.q1ORKN(new XbU7b());
        }
        if (w7Cnq5.rJCQt16().q1ORKN() == null) {
            mY3jRUTIfLNK0.qLLw0g(JQAVH.osx7Pl0E(this.sRtu3PUY));
        }
        if (w7Cnq5.rJCQt16().qLLw0g() != l2hxr7s.N1vNRFSd.EXACT) {
            mY3jRUTIfLNK0.ivfTYNl(l2hxr7s.N1vNRFSd.INEXACT);
        }
        return mY3jRUTIfLNK0.eszJ2B0a();
    }

    public final void wtGiK9b(Function1 function1) {
        this.cOkM2 = function1;
    }

    public final void ydGaB1bU(RFQ3AA8 rfq3aa8) {
        RFQ3AA8 rfq3aa9 = this.ca3iT;
        RFQ3AA8 rfq3aa10 = (RFQ3AA8) this.xnFvJEz.invoke(rfq3aa8);
        d3penA(rfq3aa10);
        sMxPLer(rfq3aa9, rfq3aa10);
        ceTXybVl(rfq3aa10.eszJ2B0a());
        if (this.vskcqLTQ != null && rfq3aa9.eszJ2B0a() != rfq3aa10.eszJ2B0a()) {
            Object objEszJ2B0a = rfq3aa9.eszJ2B0a();
            B7jyquGm b7jyquGm = objEszJ2B0a instanceof B7jyquGm ? (B7jyquGm) objEszJ2B0a : null;
            if (b7jyquGm != null) {
                b7jyquGm.onForgotten();
            }
            Object objEszJ2B0a2 = rfq3aa10.eszJ2B0a();
            B7jyquGm b7jyquGm2 = objEszJ2B0a2 instanceof B7jyquGm ? (B7jyquGm) objEszJ2B0a2 : null;
            if (b7jyquGm2 != null) {
                b7jyquGm2.onRemembered();
            }
        }
        Function1 function1 = this.cOkM2;
        if (function1 != null) {
            function1.invoke(rfq3aa10);
        }
    }

    public final void z3luKc(RFQ3AA8 rfq3aa8) {
        this.qLTwSRg.setValue(rfq3aa8);
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public void zPJpxWz(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
        this.pz7TsV.setValue(VVpVRy.eLbhX59K(xbU7b.eszJ2B0a()));
        androidx.compose.ui.graphics.painter.LNd998w lNd998wN84TFkA9 = n84TFkA9();
        if (lNd998wN84TFkA9 != null) {
            lNd998wN84TFkA9.dUI84(xbU7b, xbU7b.eszJ2B0a(), jAM6dcNA(), rtsRj());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final RFQ3AA8 invoke(RFQ3AA8 rfq3aa8) {
            return rfq3aa8;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements fpqzll.MY3jR {
        public N1vNRFSd() {
        }

        @Override // fpqzll.MY3jR
        public void aXYSYCVY(Drawable drawable) {
            AAnYcst.this.ydGaB1bU(new RFQ3AA8.C0797RFQ3AA8(drawable != null ? AAnYcst.this.f4bPf(drawable) : null));
        }

        @Override // fpqzll.MY3jR
        public void eLbhX59K(Drawable drawable) {
        }

        @Override // fpqzll.MY3jR
        public void eszJ2B0a(Drawable drawable) {
        }
    }
}
