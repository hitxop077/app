package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.compose.ui.node.CpUzy;
import androidx.compose.ui.node.MCUSO;
import androidx.compose.ui.node.OhhnIqrf;
import androidx.compose.ui.node.Wg91SLQ;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR extends androidx.compose.ui.node.VVpVRy implements Wg91SLQ, ye1h9u.N1vNRFSd, androidx.compose.ui.focus.W7Cnq5, OhhnIqrf, CpUzy {
    public static final C0326MY3jR gWHlGdCk = new C0326MY3jR(null);
    public static final int mmRtg = 8;
    public final GMtmhHQ aunfN;
    public androidx.compose.ui.input.pointer.Kuh1mAB7 c7YX1WU9;
    public androidx.compose.foundation.interaction.GU39Hcg egwiL;
    public final boolean gzG2nSGx;
    public final Map hPPIn;
    public androidx.compose.foundation.interaction.U080F.AAnYcst jac3rpKK;
    public boolean kEFka3;
    public String lw3QOa;
    public final EY5bX lxTJQA;
    public Function0 nhkrxQ;
    public androidx.compose.ui.semantics.W7Cnq5 qLTwSRg;
    public final Object rNBr2J6;
    public androidx.compose.foundation.interaction.VVpVRy sRtu3PUY;
    public long tEbMphw;
    public boolean tsE7SX;
    public androidx.compose.ui.node.JQAVH unpHX;
    public androidx.compose.foundation.interaction.VVpVRy vzUOf;
    public Kuh1mAB7 ytgMq;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        public AAnYcst() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            MY3jR.this.rjEcYLh().invoke();
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        int label;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new GU39Hcg(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MY3jR.this.e6rmnLZn();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        int label;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new HicDZW(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MY3jR.this.nMgzJAb();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            JQAVH jqavh = MY3jR.this.new JQAVH(continuation);
            jqavh.L$0 = obj;
            return jqavh;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = (androidx.compose.ui.input.pointer.RNKsLmd) this.L$0;
                MY3jR mY3jR = MY3jR.this;
                this.label = 1;
                if (mY3jR.jG8vLKI(rNKsLmd, this) == coroutine_suspended) {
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
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.foundation.interaction.HicDZW $interaction;
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(androidx.compose.foundation.interaction.VVpVRy vVpVRy, androidx.compose.foundation.interaction.HicDZW hicDZW, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$interactionSource = vVpVRy;
            this.$interaction = hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$interactionSource, this.$interaction, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.$interactionSource;
                androidx.compose.foundation.interaction.HicDZW hicDZW = this.$interaction;
                this.label = 1;
                if (vVpVRy.aXYSYCVY(hicDZW, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: androidx.compose.foundation.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0326MY3jR {
        public /* synthetic */ C0326MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0326MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
        final /* synthetic */ long $offset;
        final /* synthetic */ androidx.compose.foundation.gestures.ItX6BnZf $this_handlePressInteraction;
        private /* synthetic */ Object L$0;
        boolean Z$0;
        int label;
        final /* synthetic */ MY3jR this$0;

        /* JADX INFO: renamed from: androidx.compose.foundation.MY3jR$N1vNRFSd$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0327MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
            final /* synthetic */ long $offset;
            Object L$0;
            int label;
            final /* synthetic */ MY3jR this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0327MY3jR(MY3jR mY3jR, long j10, androidx.compose.foundation.interaction.VVpVRy vVpVRy, Continuation<? super C0327MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = mY3jR;
                this.$offset = j10;
                this.$interactionSource = vVpVRy;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0327MY3jR(this.this$0, this.$offset, this.$interactionSource, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.this$0.yFlnvGrD()) {
                        long jEszJ2B0a = VI3TfJlk.eszJ2B0a();
                        this.label = 1;
                        if (kotlinx.coroutines.VX4rr.aXYSYCVY(jEszJ2B0a, this) != coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i10 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aAnYcst = (androidx.compose.foundation.interaction.U080F.AAnYcst) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.jac3rpKK = aAnYcst;
                return Unit.INSTANCE;
                androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst2 = new androidx.compose.foundation.interaction.U080F.AAnYcst(this.$offset, null);
                androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.$interactionSource;
                this.L$0 = aAnYcst2;
                this.label = 2;
                if (vVpVRy.aXYSYCVY(aAnYcst2, this) != coroutine_suspended) {
                    aAnYcst = aAnYcst2;
                    this.this$0.jac3rpKK = aAnYcst;
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C0327MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(androidx.compose.foundation.gestures.ItX6BnZf itX6BnZf, long j10, androidx.compose.foundation.interaction.VVpVRy vVpVRy, MY3jR mY3jR, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$this_handlePressInteraction = itX6BnZf;
            this.$offset = j10;
            this.$interactionSource = vVpVRy;
            this.this$0 = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(this.$this_handlePressInteraction, this.$offset, this.$interactionSource, this.this$0, continuation);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0087  */
        /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00ab, code lost:
        
            if (r3.aXYSYCVY(r2, r16) == r1) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00cd, code lost:
        
            if (r4.aXYSYCVY(r5, r16) == r1) goto L41;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 216
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.MY3jR.N1vNRFSd.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.foundation.interaction.GU39Hcg $interaction;
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(androidx.compose.foundation.interaction.VVpVRy vVpVRy, androidx.compose.foundation.interaction.GU39Hcg gU39Hcg, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$interactionSource = vVpVRy;
            this.$interaction = gU39Hcg;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$interactionSource, this.$interaction, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.$interactionSource;
                androidx.compose.foundation.interaction.GU39Hcg gU39Hcg = this.$interaction;
                this.label = 1;
                if (vVpVRy.aXYSYCVY(gU39Hcg, this) == coroutine_suspended) {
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
        final /* synthetic */ androidx.compose.foundation.interaction.U080F.AAnYcst $it;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$it = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new W7Cnq5(this.$it, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.foundation.interaction.VVpVRy vVpVRy = MY3jR.this.sRtu3PUY;
                if (vVpVRy != null) {
                    androidx.compose.foundation.interaction.U080F.RFQ3AA8 rfq3aa8 = new androidx.compose.foundation.interaction.U080F.RFQ3AA8(this.$it);
                    this.label = 1;
                    if (vVpVRy.aXYSYCVY(rfq3aa8, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.foundation.interaction.U080F.AAnYcst $press;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$press = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new XbU7b(this.$press, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.foundation.interaction.VVpVRy vVpVRy = MY3jR.this.sRtu3PUY;
                if (vVpVRy != null) {
                    androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst = this.$press;
                    this.label = 1;
                    if (vVpVRy.aXYSYCVY(aAnYcst, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ MY3jR(androidx.compose.foundation.interaction.VVpVRy vVpVRy, Kuh1mAB7 kuh1mAB7, boolean z10, String str, androidx.compose.ui.semantics.W7Cnq5 w7Cnq5, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(vVpVRy, kuh1mAB7, z10, str, w7Cnq5, function0);
    }

    @Override // androidx.compose.ui.node.Wg91SLQ
    public final void ax4dV() {
        androidx.compose.foundation.interaction.GU39Hcg gU39Hcg;
        androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.sRtu3PUY;
        if (vVpVRy != null && (gU39Hcg = this.egwiL) != null) {
            vVpVRy.eszJ2B0a(new androidx.compose.foundation.interaction.HicDZW(gU39Hcg));
        }
        this.egwiL = null;
        androidx.compose.ui.input.pointer.Kuh1mAB7 kuh1mAB7 = this.c7YX1WU9;
        if (kuh1mAB7 != null) {
            kuh1mAB7.ax4dV();
        }
    }

    @Override // androidx.compose.ui.node.OhhnIqrf
    public final boolean bJd1xA() {
        return true;
    }

    public final void cSLNcU() {
        Kuh1mAB7 kuh1mAB7;
        if (this.unpHX == null && (kuh1mAB7 = this.ytgMq) != null) {
            if (this.sRtu3PUY == null) {
                this.sRtu3PUY = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
            }
            this.lxTJQA.xtQACAHT(this.sRtu3PUY);
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.sRtu3PUY;
            Intrinsics.checkNotNull(vVpVRy);
            androidx.compose.ui.node.JQAVH jqavhCreate = kuh1mAB7.create(vVpVRy);
            mbqfW(jqavhCreate);
            this.unpHX = jqavhCreate;
        }
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public final boolean dQccS3() {
        return this.gzG2nSGx;
    }

    public final void e6rmnLZn() {
        if (this.egwiL == null) {
            androidx.compose.foundation.interaction.GU39Hcg gU39Hcg = new androidx.compose.foundation.interaction.GU39Hcg();
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.sRtu3PUY;
            if (vVpVRy != null) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new RFQ3AA8(vVpVRy, gU39Hcg, null), 3, null);
            }
            this.egwiL = gU39Hcg;
        }
    }

    public final Unit hLnhOuCL() {
        androidx.compose.ui.input.pointer.Kuh1mAB7 kuh1mAB7 = this.c7YX1WU9;
        if (kuh1mAB7 == null) {
            return null;
        }
        kuh1mAB7.iQJlO();
        return Unit.INSTANCE;
    }

    public abstract Object jG8vLKI(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation continuation);

    @Override // androidx.compose.ui.node.Wg91SLQ
    public final void k85yoboL(androidx.compose.ui.input.pointer.U080F u080f, androidx.compose.ui.input.pointer.Gyx10a gyx10a, long j10) {
        long jAXYSYCVY = fxz8mb.O5Z56VT6.aXYSYCVY(j10);
        this.tEbMphw = fu36n3.GU39Hcg.eszJ2B0a(fxz8mb.SFMiYa.zPJpxWz(jAXYSYCVY), fxz8mb.SFMiYa.qLLw0g(jAXYSYCVY));
        cSLNcU();
        if (this.kEFka3 && gyx10a == androidx.compose.ui.input.pointer.Gyx10a.Main) {
            int iOsx7Pl0E = u080f.osx7Pl0E();
            androidx.compose.ui.input.pointer.O5Z56VT6.MY3jR mY3jR = androidx.compose.ui.input.pointer.O5Z56VT6.eszJ2B0a;
            if (androidx.compose.ui.input.pointer.O5Z56VT6.rjljd6i(iOsx7Pl0E, mY3jR.eszJ2B0a())) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new GU39Hcg(null), 3, null);
            } else if (androidx.compose.ui.input.pointer.O5Z56VT6.rjljd6i(iOsx7Pl0E, mY3jR.aXYSYCVY())) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new HicDZW(null), 3, null);
            }
        }
        if (this.c7YX1WU9 == null) {
            this.c7YX1WU9 = (androidx.compose.ui.input.pointer.Kuh1mAB7) mbqfW(androidx.compose.ui.input.pointer.BgOcqi.eszJ2B0a(new JQAVH(null)));
        }
        androidx.compose.ui.input.pointer.Kuh1mAB7 kuh1mAB7 = this.c7YX1WU9;
        if (kuh1mAB7 != null) {
            kuh1mAB7.k85yoboL(u080f, gyx10a, j10);
        }
    }

    public final boolean kD6QDVn() {
        return this.vzUOf == null && this.ytgMq != null;
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public final void lJEvO() {
        roOlr();
        if (this.vzUOf == null) {
            this.sRtu3PUY = null;
        }
        androidx.compose.ui.node.JQAVH jqavh = this.unpHX;
        if (jqavh != null) {
            mpAwBV(jqavh);
        }
        this.unpHX = null;
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public final void m8rcW6() {
        if (!this.tsE7SX) {
            cSLNcU();
        }
        if (this.kEFka3) {
            mbqfW(this.aunfN);
            mbqfW(this.lxTJQA);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    public final void m9CVKvQy(androidx.compose.foundation.interaction.VVpVRy vVpVRy, Kuh1mAB7 kuh1mAB7, boolean z10, String str, androidx.compose.ui.semantics.W7Cnq5 w7Cnq5, Function0 function0) {
        boolean z11;
        boolean z12;
        androidx.compose.ui.node.JQAVH jqavh;
        if (Intrinsics.areEqual(this.vzUOf, vVpVRy)) {
            z11 = false;
        } else {
            roOlr();
            this.vzUOf = vVpVRy;
            this.sRtu3PUY = vVpVRy;
            z11 = true;
        }
        if (!Intrinsics.areEqual(this.ytgMq, kuh1mAB7)) {
            this.ytgMq = kuh1mAB7;
            z11 = true;
        }
        if (this.kEFka3 != z10) {
            if (z10) {
                mbqfW(this.aunfN);
                mbqfW(this.lxTJQA);
            } else {
                mpAwBV(this.aunfN);
                mpAwBV(this.lxTJQA);
                roOlr();
            }
            MCUSO.aXYSYCVY(this);
            this.kEFka3 = z10;
        }
        if (!Intrinsics.areEqual(this.lw3QOa, str)) {
            this.lw3QOa = str;
            MCUSO.aXYSYCVY(this);
        }
        if (!Intrinsics.areEqual(this.qLTwSRg, w7Cnq5)) {
            this.qLTwSRg = w7Cnq5;
            MCUSO.aXYSYCVY(this);
        }
        this.nhkrxQ = function0;
        if (this.tsE7SX != kD6QDVn()) {
            boolean zKD6QDVn = kD6QDVn();
            this.tsE7SX = zKD6QDVn;
            z12 = (zKD6QDVn || this.unpHX != null) ? z11 : true;
        }
        if (z12 && ((jqavh = this.unpHX) != null || !this.tsE7SX)) {
            if (jqavh != null) {
                mpAwBV(jqavh);
            }
            this.unpHX = null;
            cSLNcU();
        }
        this.lxTJQA.xtQACAHT(this.sRtu3PUY);
    }

    public final void nMgzJAb() {
        androidx.compose.foundation.interaction.GU39Hcg gU39Hcg = this.egwiL;
        if (gU39Hcg != null) {
            androidx.compose.foundation.interaction.HicDZW hicDZW = new androidx.compose.foundation.interaction.HicDZW(gU39Hcg);
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.sRtu3PUY;
            if (vVpVRy != null) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new LNd998w(vVpVRy, hicDZW, null), 3, null);
            }
            this.egwiL = null;
        }
    }

    @Override // androidx.compose.ui.focus.W7Cnq5
    public final void o2Yc6s8(androidx.compose.ui.focus.ItX6BnZf itX6BnZf) {
        if (itX6BnZf.isFocused()) {
            cSLNcU();
        }
        if (this.kEFka3) {
            this.lxTJQA.o2Yc6s8(itX6BnZf);
        }
    }

    @Override // ye1h9u.N1vNRFSd
    public final boolean oFBLnx7(KeyEvent keyEvent) {
        return false;
    }

    @Override // ye1h9u.N1vNRFSd
    public final boolean owktvLvb(KeyEvent keyEvent) {
        cSLNcU();
        if (this.kEFka3 && VI3TfJlk.osx7Pl0E(keyEvent)) {
            if (this.hPPIn.containsKey(ye1h9u.MY3jR.uTIfLNK0(ye1h9u.LNd998w.eszJ2B0a(keyEvent)))) {
                return false;
            }
            androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst = new androidx.compose.foundation.interaction.U080F.AAnYcst(this.tEbMphw, null);
            this.hPPIn.put(ye1h9u.MY3jR.uTIfLNK0(ye1h9u.LNd998w.eszJ2B0a(keyEvent)), aAnYcst);
            if (this.sRtu3PUY != null) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new XbU7b(aAnYcst, null), 3, null);
            }
            return true;
        }
        if (!this.kEFka3 || !VI3TfJlk.aXYSYCVY(keyEvent)) {
            return false;
        }
        androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst2 = (androidx.compose.foundation.interaction.U080F.AAnYcst) this.hPPIn.remove(ye1h9u.MY3jR.uTIfLNK0(ye1h9u.LNd998w.eszJ2B0a(keyEvent)));
        if (aAnYcst2 != null && this.sRtu3PUY != null) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new W7Cnq5(aAnYcst2, null), 3, null);
        }
        this.nhkrxQ.invoke();
        return true;
    }

    public final Object pOWyalWZ(androidx.compose.foundation.gestures.ItX6BnZf itX6BnZf, long j10, Continuation continuation) {
        Object objDUI84;
        androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.sRtu3PUY;
        return (vVpVRy == null || (objDUI84 = kotlinx.coroutines.YcaGN.dUI84(new N1vNRFSd(itX6BnZf, j10, vVpVRy, this, null), continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objDUI84;
    }

    @Override // androidx.compose.ui.node.OhhnIqrf
    public final void pYrsb(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
        androidx.compose.ui.semantics.W7Cnq5 w7Cnq5 = this.qLTwSRg;
        if (w7Cnq5 != null) {
            Intrinsics.checkNotNull(w7Cnq5);
            androidx.compose.ui.semantics.AXWzg4r.cn2fu(xR9Xco, w7Cnq5.uYRSwDm());
        }
        androidx.compose.ui.semantics.AXWzg4r.eImdmIyv(xR9Xco, this.lw3QOa, new AAnYcst());
        if (this.kEFka3) {
            this.lxTJQA.pYrsb(xR9Xco);
        } else {
            androidx.compose.ui.semantics.AXWzg4r.qLLw0g(xR9Xco);
        }
        xh7Miikf(xR9Xco);
    }

    public final Function0 rjEcYLh() {
        return this.nhkrxQ;
    }

    public final void roOlr() {
        androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.sRtu3PUY;
        if (vVpVRy != null) {
            androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst = this.jac3rpKK;
            if (aAnYcst != null) {
                vVpVRy.eszJ2B0a(new androidx.compose.foundation.interaction.U080F.MY3jR(aAnYcst));
            }
            androidx.compose.foundation.interaction.GU39Hcg gU39Hcg = this.egwiL;
            if (gU39Hcg != null) {
                vVpVRy.eszJ2B0a(new androidx.compose.foundation.interaction.HicDZW(gU39Hcg));
            }
            Iterator it2 = this.hPPIn.values().iterator();
            while (it2.hasNext()) {
                vVpVRy.eszJ2B0a(new androidx.compose.foundation.interaction.U080F.MY3jR((androidx.compose.foundation.interaction.U080F.AAnYcst) it2.next()));
            }
        }
        this.jac3rpKK = null;
        this.egwiL = null;
        this.hPPIn.clear();
    }

    public final boolean wbdsoq() {
        return this.kEFka3;
    }

    @Override // androidx.compose.ui.node.CpUzy
    public Object xAepMXB() {
        return this.rNBr2J6;
    }

    public final boolean yFlnvGrD() {
        return SFMiYa.dUI84(this) || VI3TfJlk.eLbhX59K(this);
    }

    public MY3jR(androidx.compose.foundation.interaction.VVpVRy vVpVRy, Kuh1mAB7 kuh1mAB7, boolean z10, String str, androidx.compose.ui.semantics.W7Cnq5 w7Cnq5, Function0 function0) {
        this.sRtu3PUY = vVpVRy;
        this.ytgMq = kuh1mAB7;
        this.lw3QOa = str;
        this.qLTwSRg = w7Cnq5;
        this.kEFka3 = z10;
        this.nhkrxQ = function0;
        this.aunfN = new GMtmhHQ();
        this.lxTJQA = new EY5bX(this.sRtu3PUY);
        this.hPPIn = new LinkedHashMap();
        this.tEbMphw = fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
        this.vzUOf = this.sRtu3PUY;
        this.tsE7SX = kD6QDVn();
        this.rNBr2J6 = gWHlGdCk;
    }

    public void xh7Miikf(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
    }
}
