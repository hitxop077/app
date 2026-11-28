package net.one97.paytm.moneytransfer.eas_revamp.components;

import com.paytm.network.utils.RedirectTrail;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class O0DWnU {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $lastScalingDirection$delegate;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $layoutTrigger$delegate;
        final /* synthetic */ androidx.compose.runtime.BcXKTU $scaling$delegate;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $scalingStabilityCounter$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.compose.runtime.BcXKTU bcXKTU, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, androidx.compose.runtime.FjjWA4N fjjWA4N3, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$scaling$delegate = bcXKTU;
            this.$layoutTrigger$delegate = fjjWA4N;
            this.$lastScalingDirection$delegate = fjjWA4N2;
            this.$scalingStabilityCounter$delegate = fjjWA4N3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$scaling$delegate, this.$layoutTrigger$delegate, this.$lastScalingDirection$delegate, this.$scalingStabilityCounter$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            O0DWnU.qLLw0g(this.$scaling$delegate, 1.0f);
            androidx.compose.runtime.FjjWA4N fjjWA4N = this.$layoutTrigger$delegate;
            O0DWnU.uTIfLNK0(fjjWA4N, O0DWnU.q1ORKN(fjjWA4N) + 1);
            O0DWnU.yxejkub(this.$lastScalingDirection$delegate, "none");
            O0DWnU.rJCQt16(this.$scalingStabilityCounter$delegate, 0);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ String $currentText;
        final /* synthetic */ String $oldText;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $oldTextState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String str, String str2, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$currentText = str;
            this.$oldText = str2;
            this.$oldTextState = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$currentText, this.$oldText, this.$oldTextState, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!Intrinsics.areEqual(this.$currentText, this.$oldText)) {
                this.$oldTextState.setValue(this.$oldText);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.ui.focus.LksRT6 $focusRequester;
        final /* synthetic */ androidx.compose.ui.platform.KPH7ZX6 $keyboardController;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.ui.platform.KPH7ZX6 kph7zx6, androidx.compose.ui.focus.LksRT6 lksRT6, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$keyboardController = kph7zx6;
            this.$focusRequester = lksRT6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$keyboardController, this.$focusRequester, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            androidx.compose.ui.platform.KPH7ZX6 kph7zx6 = this.$keyboardController;
            if (kph7zx6 != null) {
                kph7zx6.hide();
            }
            this.$focusRequester.dUI84();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ String $currentText;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $deletedChar;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $deletedCharIndex;
        final /* synthetic */ boolean $isIncrementing;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $newCharIndices;
        final /* synthetic */ String $oldText;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $showDeletedChar;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10, String str, String str2, androidx.compose.runtime.FjjWA4N fjjWA4N2, androidx.compose.runtime.FjjWA4N fjjWA4N3, androidx.compose.runtime.FjjWA4N fjjWA4N4, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$newCharIndices = fjjWA4N;
            this.$isIncrementing = z10;
            this.$oldText = str;
            this.$currentText = str2;
            this.$showDeletedChar = fjjWA4N2;
            this.$deletedChar = fjjWA4N3;
            this.$deletedCharIndex = fjjWA4N4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(this.$newCharIndices, this.$isIncrementing, this.$oldText, this.$currentText, this.$showDeletedChar, this.$deletedChar, this.$deletedCharIndex, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x008b, code lost:
        
            if (kotlinx.coroutines.VX4rr.aXYSYCVY(350, r9) == r0) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00d3, code lost:
        
            if (kotlinx.coroutines.VX4rr.aXYSYCVY(350, r9) == r0) goto L33;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 226
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.moneytransfer.eas_revamp.components.O0DWnU.N1vNRFSd.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $layoutTrigger$delegate;
        final /* synthetic */ androidx.compose.runtime.BcXKTU $scaling$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.BcXKTU bcXKTU, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$layoutTrigger$delegate = fjjWA4N;
            this.$scaling$delegate = bcXKTU;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$layoutTrigger$delegate, this.$scaling$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            O0DWnU.q1ORKN(this.$layoutTrigger$delegate);
            O0DWnU.jdF33N(this.$scaling$delegate);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.animation.core.MY3jR $alpha;
        final /* synthetic */ androidx.compose.animation.core.MY3jR $offsetY;
        final /* synthetic */ androidx.compose.animation.core.MY3jR $scale;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.animation.core.MY3jR $offsetY;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(androidx.compose.animation.core.MY3jR mY3jR, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$offsetY = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.$offsetY, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.animation.core.MY3jR mY3jR = this.$offsetY;
                    Float fBoxFloat = Boxing.boxFloat(-70.0f);
                    androidx.compose.animation.core.AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(350, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null);
                    this.label = 1;
                    if (androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, fBoxFloat, ajKBkUYRSwDm, null, null, this, 12, null) == coroutine_suspended) {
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
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.animation.core.MY3jR $alpha;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.compose.animation.core.MY3jR mY3jR, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$alpha = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$alpha, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.animation.core.MY3jR mY3jR = this.$alpha;
                    Float fBoxFloat = Boxing.boxFloat(0.0f);
                    androidx.compose.animation.core.AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(300, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null);
                    this.label = 1;
                    if (androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, fBoxFloat, ajKBkUYRSwDm, null, null, this, 12, null) == coroutine_suspended) {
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

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.animation.core.MY3jR $scale;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(androidx.compose.animation.core.MY3jR mY3jR, Continuation<? super RFQ3AA8> continuation) {
                super(2, continuation);
                this.$scale = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new RFQ3AA8(this.$scale, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.animation.core.MY3jR mY3jR = this.$scale;
                    Float fBoxFloat = Boxing.boxFloat(1.15f);
                    androidx.compose.animation.core.AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null);
                    this.label = 1;
                    if (androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, fBoxFloat, ajKBkUYRSwDm, null, null, this, 12, null) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(androidx.compose.animation.core.MY3jR mY3jR, androidx.compose.animation.core.MY3jR mY3jR2, androidx.compose.animation.core.MY3jR mY3jR3, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$alpha = mY3jR;
            this.$offsetY = mY3jR2;
            this.$scale = mY3jR3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            W7Cnq5 w7Cnq5 = new W7Cnq5(this.$alpha, this.$offsetY, this.$scale, continuation);
            w7Cnq5.L$0 = obj;
            return w7Cnq5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new MY3jR(this.$alpha, null), 3, null);
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new AAnYcst(this.$offsetY, null), 3, null);
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new RFQ3AA8(this.$scale, null), 3, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.animation.core.MY3jR $alpha;
        final /* synthetic */ androidx.compose.animation.core.MY3jR $offsetY;
        final /* synthetic */ float $startOffset;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.animation.core.MY3jR $alpha;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(androidx.compose.animation.core.MY3jR mY3jR, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$alpha = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.$alpha, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.animation.core.MY3jR mY3jR = this.$alpha;
                    Float fBoxFloat = Boxing.boxFloat(1.0f);
                    androidx.compose.animation.core.AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(350, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null);
                    this.label = 1;
                    if (androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, fBoxFloat, ajKBkUYRSwDm, null, null, this, 12, null) == coroutine_suspended) {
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
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.animation.core.MY3jR $offsetY;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.compose.animation.core.MY3jR mY3jR, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$offsetY = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$offsetY, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.animation.core.MY3jR mY3jR = this.$offsetY;
                    Float fBoxFloat = Boxing.boxFloat(0.0f);
                    androidx.compose.animation.core.AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(400, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null);
                    this.label = 1;
                    if (androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, fBoxFloat, ajKBkUYRSwDm, null, null, this, 12, null) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(androidx.compose.animation.core.MY3jR mY3jR, float f10, androidx.compose.animation.core.MY3jR mY3jR2, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$offsetY = mY3jR;
            this.$startOffset = f10;
            this.$alpha = mY3jR2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            XbU7b xbU7b = new XbU7b(this.$offsetY, this.$startOffset, this.$alpha, continuation);
            xbU7b.L$0 = obj;
            return xbU7b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.QLaNltKD qLaNltKD;
            kotlinx.coroutines.QLaNltKD qLaNltKD2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                androidx.compose.animation.core.MY3jR mY3jR = this.$offsetY;
                Float fBoxFloat = Boxing.boxFloat(this.$startOffset);
                this.L$0 = qLaNltKD;
                this.label = 1;
                if (mY3jR.n84TFkA9(fBoxFloat, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i10 == 1) {
                kotlinx.coroutines.QLaNltKD qLaNltKD3 = (kotlinx.coroutines.QLaNltKD) this.L$0;
                ResultKt.throwOnFailure(obj);
                qLaNltKD = qLaNltKD3;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlinx.coroutines.QLaNltKD qLaNltKD4 = (kotlinx.coroutines.QLaNltKD) this.L$0;
                ResultKt.throwOnFailure(obj);
                qLaNltKD2 = qLaNltKD4;
            }
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD2, null, null, new MY3jR(this.$offsetY, null), 3, null);
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD2, null, null, new AAnYcst(this.$alpha, null), 3, null);
            return Unit.INSTANCE;
            androidx.compose.animation.core.MY3jR mY3jR2 = this.$alpha;
            Float fBoxFloat2 = Boxing.boxFloat(0.0f);
            this.L$0 = qLaNltKD;
            this.label = 2;
            if (mY3jR2.n84TFkA9(fBoxFloat2, this) != coroutine_suspended) {
                qLaNltKD2 = qLaNltKD;
                kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD2, null, null, new MY3jR(this.$offsetY, null), 3, null);
                kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD2, null, null, new AAnYcst(this.$alpha, null), 3, null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final List aNB31q(String oldText, String newText) throws IOException {
        Intrinsics.checkNotNullParameter(oldText, "oldText");
        Intrinsics.checkNotNullParameter(newText, "newText");
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < oldText.length(); i10++) {
            char cCharAt = oldText.charAt(i10);
            if (!fIz14cTt(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        String string = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        for (int i11 = 0; i11 < newText.length(); i11++) {
            char cCharAt2 = newText.charAt(i11);
            if (!fIz14cTt(cCharAt2)) {
                sb3.append(cCharAt2);
            }
        }
        String string2 = sb3.toString();
        if (Intrinsics.areEqual(string2, string) || string2.length() < string.length()) {
            ArrayList arrayList = new ArrayList(newText.length());
            for (int i12 = 0; i12 < newText.length(); i12++) {
                arrayList.add(TuplesKt.to(String.valueOf(newText.charAt(i12)), Boolean.FALSE));
            }
            return arrayList;
        }
        int i13 = 0;
        while (i13 < string.length() && i13 < string2.length() && string.charAt(i13) == string2.charAt(i13)) {
            i13++;
        }
        ArrayList arrayList2 = new ArrayList();
        int i14 = 0;
        for (int i15 = 0; i15 < newText.length(); i15++) {
            char cCharAt3 = newText.charAt(i15);
            if (fIz14cTt(cCharAt3)) {
                arrayList2.add(TuplesKt.to(String.valueOf(cCharAt3), Boolean.FALSE));
            } else {
                arrayList2.add(TuplesKt.to(String.valueOf(cCharAt3), Boolean.valueOf(i14 >= i13)));
                i14++;
            }
        }
        return arrayList2;
    }

    public static final Unit bsO5Vo(boolean z10) {
        return Unit.INSTANCE;
    }

    public static final Unit c1pvtY(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "currency-text");
        return Unit.INSTANCE;
    }

    public static final Unit eImdmIyv(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "amount-input-box");
        return Unit.INSTANCE;
    }

    public static final Unit eTQUrp(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "amount-text-with-enter-animation");
        return Unit.INSTANCE;
    }

    public static final boolean fIz14cTt(char c10) {
        return c10 == ',' || c10 == '.';
    }

    public static final Unit gOqrBax(V1NyTkH v1NyTkH, Object obj) {
        v1NyTkH.aXYSYCVY(obj);
        return Unit.INSTANCE;
    }

    public static final boolean hOK23P5(char c10) {
        return c10 == ',' || c10 == '.';
    }

    public static final boolean jAM6dcNA(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final float jdF33N(androidx.compose.runtime.BcXKTU bcXKTU) {
        return bcXKTU.eszJ2B0a();
    }

    public static final String m7KrVcu(String str) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != ',' && cCharAt != '.') {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    public static final Unit mK94T(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "amount-text-no-animation");
        return Unit.INSTANCE;
    }

    public static final int mTWLV(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Number) fjjWA4N.getValue()).intValue();
    }

    public static final void n84TFkA9(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final Unit nyeBEo(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "deleted-char-animation");
        return Unit.INSTANCE;
    }

    public static final boolean oyaOvpOs(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final int q1ORKN(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Number) fjjWA4N.getValue()).intValue();
    }

    public static final void qLLw0g(androidx.compose.runtime.BcXKTU bcXKTU, float f10) {
        bcXKTU.mTWLV(f10);
    }

    public static final void rJCQt16(androidx.compose.runtime.FjjWA4N fjjWA4N, int i10) {
        fjjWA4N.setValue(Integer.valueOf(i10));
    }

    public static final androidx.compose.ui.text.LNd998w rrOpSI(String str, androidx.compose.ui.text.ZTkvew3 zTkvew3, androidx.compose.ui.text.font.ZKBAd zKBAd, long j10, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-1025343966);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1025343966, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.getStyledAmountText (AmountInput.kt:121)");
        }
        androidx.compose.ui.text.LNd998w.MY3jR mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, '.', 0, false, 6, (Object) null);
        sFMiYa.rJCQt16(1390127041);
        if (iIndexOf$default >= 0) {
            String strSubstring = str.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            mY3jR.zPJpxWz(strSubstring);
            int iMTWLV = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(0L, j10, zKBAd, (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).uYRSwDm().q1ORKN(), (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (androidx.compose.ui.graphics.IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65497, (DefaultConstructorMarker) null));
            try {
                String strSubstring2 = str.substring(iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                mY3jR.zPJpxWz(strSubstring2);
                Unit unit = Unit.INSTANCE;
                mY3jR.uTIfLNK0(iMTWLV);
            } catch (Throwable th2) {
                mY3jR.uTIfLNK0(iMTWLV);
                throw th2;
            }
        } else {
            mY3jR.zPJpxWz(str);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.ui.text.LNd998w lNd998wRJCQt16 = mY3jR.rJCQt16();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return lNd998wRJCQt16;
    }

    public static final void rtsRj(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final Unit sMxPLer(androidx.compose.runtime.BcXKTU bcXKTU, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, androidx.compose.runtime.FjjWA4N fjjWA4N3, androidx.compose.ui.text.QLaNltKD textLayoutResult) {
        float f10;
        Intrinsics.checkNotNullParameter(textLayoutResult, "textLayoutResult");
        if (textLayoutResult.rjljd6i()) {
            if (jdF33N(bcXKTU) > 0.7f) {
                f10 = 0.1f;
            } else {
                f10 = jdF33N(bcXKTU) > 0.4f ? 0.05f : 0.02f;
            }
            float fMax = Math.max(jdF33N(bcXKTU) - f10, 0.2f);
            if (fMax != jdF33N(bcXKTU)) {
                qLLw0g(bcXKTU, fMax);
                yxejkub(fjjWA4N, "down");
                rJCQt16(fjjWA4N2, 0);
                uTIfLNK0(fjjWA4N3, q1ORKN(fjjWA4N3) + 1);
                jdF33N(bcXKTU);
                q1ORKN(fjjWA4N3);
            }
        } else if (jdF33N(bcXKTU) < 1.0f && !textLayoutResult.rjljd6i()) {
            if (!Intrinsics.areEqual(uYRSwDm(fjjWA4N), "down") || mTWLV(fjjWA4N2) >= 3) {
                float fMin = Math.min(jdF33N(bcXKTU) + 0.03f, 1.0f);
                if (fMin != jdF33N(bcXKTU)) {
                    qLLw0g(bcXKTU, fMin);
                    yxejkub(fjjWA4N, "up");
                    rJCQt16(fjjWA4N2, 0);
                    uTIfLNK0(fjjWA4N3, q1ORKN(fjjWA4N3) + 1);
                    jdF33N(bcXKTU);
                    q1ORKN(fjjWA4N3);
                }
            } else {
                rJCQt16(fjjWA4N2, mTWLV(fjjWA4N2) + 1);
                mTWLV(fjjWA4N2);
                jdF33N(bcXKTU);
            }
        }
        return Unit.INSTANCE;
    }

    public static final PGzD6265 sVizei(int i10) {
        Triple triple;
        switch (i10) {
            case 1:
                triple = new Triple(fxz8mb.Jg4Z0Io9.aXYSYCVY(fxz8mb.XR9Xco.rjljd6i(100)), 500, fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(13)));
                break;
            case 2:
                triple = new Triple(fxz8mb.Jg4Z0Io9.aXYSYCVY(fxz8mb.XR9Xco.rjljd6i(90)), 500, fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(11)));
                break;
            case 3:
                triple = new Triple(fxz8mb.Jg4Z0Io9.aXYSYCVY(fxz8mb.XR9Xco.rjljd6i(80)), 550, fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(10)));
                break;
            case 4:
                triple = new Triple(fxz8mb.Jg4Z0Io9.aXYSYCVY(fxz8mb.XR9Xco.rjljd6i(75)), Integer.valueOf(p497q7.SFMiYa.REQUEST_CODE_SEND_FEEDBACK), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(9)));
                break;
            case 5:
                triple = new Triple(fxz8mb.Jg4Z0Io9.aXYSYCVY(fxz8mb.XR9Xco.rjljd6i(70)), Integer.valueOf(p497q7.SFMiYa.REQUEST_CODE_TRAVELLER_DETAILS), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(8)));
                break;
            case 6:
                triple = new Triple(fxz8mb.Jg4Z0Io9.aXYSYCVY(fxz8mb.XR9Xco.rjljd6i(60)), 700, fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(7)));
                break;
            default:
                triple = new Triple(fxz8mb.Jg4Z0Io9.aXYSYCVY(fxz8mb.XR9Xco.rjljd6i(55)), 700, fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(6)));
                break;
        }
        return new PGzD6265(((fxz8mb.Jg4Z0Io9) triple.component1()).qLLw0g(), ((Number) triple.component2()).intValue(), ((fxz8mb.GU39Hcg) triple.component3()).rJCQt16(), null);
    }

    public static final String sgXstV(String input) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        StringBuilder sb2 = new StringBuilder();
        int length = input.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = input.charAt(i10);
            if (Character.isDigit(cCharAt) || cCharAt == '.') {
                sb2.append(cCharAt);
            }
        }
        String string = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        int length2 = string.length();
        boolean z10 = false;
        for (int i11 = 0; i11 < length2; i11++) {
            char cCharAt2 = string.charAt(i11);
            if (cCharAt2 != '.') {
                sb3.append(cCharAt2);
            } else if (!z10) {
                sb3.append(cCharAt2);
                z10 = true;
            }
        }
        String strYxejkub = Je.GU39Hcg.yxejkub(sb3.toString());
        Intrinsics.checkNotNullExpressionValue(strYxejkub, "getFormattedStringWithoutFloor(...)");
        return strYxejkub;
    }

    public static final void uTIfLNK0(androidx.compose.runtime.FjjWA4N fjjWA4N, int i10) {
        fjjWA4N.setValue(Integer.valueOf(i10));
    }

    public static final String uYRSwDm(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (String) fjjWA4N.getValue();
    }

    public static final Unit wtGiK9b(androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, Function1 function1, String str, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10, boolean z15, Function1 function2, int i11, int i12, int i13, androidx.compose.runtime.SFMiYa sFMiYa, int i14) {
        zPJpxWz(jqavh, cWlPQz9u, function1, str, z10, z11, z12, z13, z14, i10, z15, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i12), i13);
        return Unit.INSTANCE;
    }

    public static final Pair ydGaB1bU(String oldText, String newText) throws IOException {
        Intrinsics.checkNotNullParameter(oldText, "oldText");
        Intrinsics.checkNotNullParameter(newText, "newText");
        String strM7KrVcu = m7KrVcu(oldText);
        String strM7KrVcu2 = m7KrVcu(newText);
        if (strM7KrVcu2.length() >= strM7KrVcu.length()) {
            return TuplesKt.to("", -1);
        }
        int iMin = Math.min(strM7KrVcu.length(), strM7KrVcu2.length());
        int i10 = 0;
        while (i10 < iMin && strM7KrVcu.charAt(i10) == strM7KrVcu2.charAt(i10)) {
            i10++;
        }
        int length = oldText.length();
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            char cCharAt = oldText.charAt(i13);
            if (i11 == i10) {
                break;
            }
            if (!hOK23P5(cCharAt)) {
                i11++;
            }
            i12++;
        }
        return i10 < strM7KrVcu.length() ? TuplesKt.to(String.valueOf(strM7KrVcu.charAt(i10)), Integer.valueOf(i12)) : TuplesKt.to("", -1);
    }

    public static final Object yiLiUsMh(final Object obj, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-919461104);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-919461104, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.rememberPrevious (AmountInput.kt:74)");
        }
        sFMiYa.rJCQt16(1575924632);
        Object objSgXstV = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            objSgXstV = new V1NyTkH();
            sFMiYa.z3luKc(objSgXstV);
        }
        final V1NyTkH v1NyTkH = (V1NyTkH) objSgXstV;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(1575925861);
        boolean zANB31q = ((((i10 & 14) ^ 6) > 4 && sFMiYa.aNB31q(obj)) || (i10 & 6) == 4) | sFMiYa.aNB31q(v1NyTkH);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
            objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.UvR31Td
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return O0DWnU.gOqrBax(v1NyTkH, obj);
                }
            };
            sFMiYa.z3luKc(objSgXstV2);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.runtime.CWlPQz9u.rjljd6i((Function0) objSgXstV2, sFMiYa, 0);
        Object objEszJ2B0a = v1NyTkH.eszJ2B0a();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return objEszJ2B0a;
    }

    public static final void yxejkub(androidx.compose.runtime.FjjWA4N fjjWA4N, String str) {
        fjjWA4N.setValue(str);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x013c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0142  */
    /* JADX WARN: Code duplicated, block: B:103:0x0145  */
    /* JADX WARN: Code duplicated, block: B:106:0x014b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0152  */
    /* JADX WARN: Code duplicated, block: B:111:0x0156  */
    /* JADX WARN: Code duplicated, block: B:114:0x015d  */
    /* JADX WARN: Code duplicated, block: B:116:0x0162  */
    /* JADX WARN: Code duplicated, block: B:119:0x0168  */
    /* JADX WARN: Code duplicated, block: B:121:0x016f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0173  */
    /* JADX WARN: Code duplicated, block: B:125:0x017d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0180  */
    /* JADX WARN: Code duplicated, block: B:128:0x0185  */
    /* JADX WARN: Code duplicated, block: B:131:0x0194  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x01af  */
    /* JADX WARN: Code duplicated, block: B:139:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:145:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:152:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:155:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:159:0x0202  */
    /* JADX WARN: Code duplicated, block: B:161:0x020c  */
    /* JADX WARN: Code duplicated, block: B:165:0x0229  */
    /* JADX WARN: Code duplicated, block: B:168:0x0248  */
    /* JADX WARN: Code duplicated, block: B:171:0x026c  */
    /* JADX WARN: Code duplicated, block: B:174:0x028d  */
    /* JADX WARN: Code duplicated, block: B:177:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:181:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:184:0x0352  */
    /* JADX WARN: Code duplicated, block: B:186:0x0387  */
    /* JADX WARN: Code duplicated, block: B:188:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:190:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:193:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:196:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:199:0x040f  */
    /* JADX WARN: Code duplicated, block: B:200:0x041d  */
    /* JADX WARN: Code duplicated, block: B:203:0x0439  */
    /* JADX WARN: Code duplicated, block: B:206:0x0459  */
    /* JADX WARN: Code duplicated, block: B:209:0x047b  */
    /* JADX WARN: Code duplicated, block: B:210:0x048a  */
    /* JADX WARN: Code duplicated, block: B:213:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:216:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:219:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:221:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:224:0x0516  */
    /* JADX WARN: Code duplicated, block: B:225:0x052f  */
    /* JADX WARN: Code duplicated, block: B:228:0x055c  */
    /* JADX WARN: Code duplicated, block: B:229:0x0566  */
    /* JADX WARN: Code duplicated, block: B:232:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:235:0x05af  */
    /* JADX WARN: Code duplicated, block: B:236:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:239:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:241:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:244:0x0606  */
    /* JADX WARN: Code duplicated, block: B:247:0x061d  */
    /* JADX WARN: Code duplicated, block: B:249:0x0623  */
    /* JADX WARN: Code duplicated, block: B:252:0x0645  */
    /* JADX WARN: Code duplicated, block: B:255:0x0683  */
    /* JADX WARN: Code duplicated, block: B:257:0x068a  */
    /* JADX WARN: Code duplicated, block: B:260:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:261:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:264:0x0714  */
    /* JADX WARN: Code duplicated, block: B:267:0x079d  */
    /* JADX WARN: Code duplicated, block: B:270:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:273:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:274:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:277:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:279:0x0806  */
    /* JADX WARN: Code duplicated, block: B:282:0x0823 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:440:0x103c A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:443:0x106e  */
    /* JADX WARN: Code duplicated, block: B:447:0x1101  */
    /* JADX WARN: Code duplicated, block: B:451:0x1110  */
    /* JADX WARN: Code duplicated, block: B:455:0x020e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:459:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00d1 A[PHI: r23
  0x00d1: PHI (r23v9 int) = (r23v0 int), (r23v3 int), (r23v4 int) binds: [B:56:0x00cf, B:63:0x00e1, B:62:0x00de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00de  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e8 A[PHI: r21
  0x00e8: PHI (r21v6 int) = (r21v0 int), (r21v3 int), (r21v4 int) binds: [B:65:0x00e6, B:72:0x00f8, B:71:0x00f5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:76:0x0101  */
    /* JADX WARN: Code duplicated, block: B:78:0x0105  */
    /* JADX WARN: Code duplicated, block: B:80:0x010b  */
    /* JADX WARN: Code duplicated, block: B:81:0x010e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0115  */
    /* JADX WARN: Code duplicated, block: B:87:0x011a  */
    /* JADX WARN: Code duplicated, block: B:89:0x011e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0126  */
    /* JADX WARN: Code duplicated, block: B:92:0x0129  */
    /* JADX WARN: Code duplicated, block: B:96:0x0131 A[PHI: r16
  0x0131: PHI (r16v21 int) = (r16v0 int), (r16v3 int), (r16v4 int) binds: [B:95:0x012f, B:103:0x0145, B:102:0x0142] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:98:0x0136  */
    public static final void zPJpxWz(androidx.compose.ui.JQAVH jqavh, final androidx.compose.ui.text.input.CWlPQz9u value, final Function1 onValueChange, final String currencySymbol, final boolean z10, final boolean z11, final boolean z12, final boolean z13, boolean z14, int i10, final boolean z15, Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12, final int i13) {
        androidx.compose.ui.JQAVH jqavh2;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z16;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        androidx.compose.ui.JQAVH jqavh3;
        boolean z17;
        int i25;
        Function1 function2;
        String strOZ7qYn;
        int i26;
        int i27;
        PGzD6265 pGzD6265SVizei;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        final androidx.compose.runtime.BcXKTU bcXKTU;
        Object objSgXstV2;
        final androidx.compose.runtime.FjjWA4N fjjWA4N;
        Object objSgXstV3;
        final androidx.compose.runtime.FjjWA4N fjjWA4N2;
        Object objSgXstV4;
        final androidx.compose.runtime.FjjWA4N fjjWA4N3;
        long jUYRSwDm;
        androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl;
        long jQ1ORKN;
        long j10;
        androidx.compose.ui.text.font.ZKBAd zKBAd;
        androidx.compose.ui.text.font.ZKBAd zKBAd2;
        Object objSgXstV5;
        androidx.compose.ui.focus.LksRT6 lksRT6;
        Object objSgXstV6;
        androidx.compose.ui.platform.KPH7ZX6 kph7zx6;
        Object objSgXstV7;
        androidx.compose.runtime.FjjWA4N fjjWA4N4;
        Object objSgXstV8;
        Object objSgXstV9;
        Object objSgXstV10;
        androidx.compose.runtime.KeEzd6Yp keEzd6Yp;
        int i28;
        Object objSgXstV11;
        androidx.compose.runtime.FjjWA4N fjjWA4N5;
        Object objSgXstV12;
        boolean zMTWLV;
        Object objSgXstV13;
        Object objSgXstV14;
        Object objSgXstV15;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        String strOZ7qYn2;
        String str;
        boolean zMTWLV2;
        Object objSgXstV16;
        Object objSgXstV17;
        Function1 function3;
        long jRjljd6i;
        androidx.compose.ui.JQAVH.MY3jR mY3jR2;
        float fQLLw0g;
        Object objSgXstV18;
        long j11;
        Object objSgXstV19;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        String str2;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final Function1 function4;
        final boolean z18;
        final int i29;
        final androidx.compose.ui.JQAVH jqavh4;
        Object objSgXstV20;
        androidx.compose.runtime.FjjWA4N fjjWA4N6;
        String str3;
        String str4;
        float f10;
        int i30;
        float fQLLw0g2;
        Object obj;
        Object objSgXstV21;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        int i31 = 805306368;
        int i32 = 1572864;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(currencySymbol, "currencySymbol");
        int i33 = 196608;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(547742577);
        int i34 = i13 & 1;
        if (i34 != 0) {
            jqavh2 = jqavh;
            i15 = i11 | 6;
            i14 = 2;
        } else {
            jqavh2 = jqavh;
            if ((i11 & 6) == 0) {
                i14 = 2;
                i15 = i11 | (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2);
            } else {
                i14 = 2;
                i15 = i11;
            }
        }
        if ((i13 & 2) != 0) {
            i15 |= 48;
        } else if ((i11 & 48) == 0) {
            i15 |= sFMiYaMK94T.mTWLV(value) ? 32 : 16;
        }
        int i35 = i15;
        if ((i13 & 4) != 0) {
            i35 |= 384;
        } else if ((i11 & 384) == 0) {
            i35 |= sFMiYaMK94T.aNB31q(onValueChange) ? 256 : 128;
        }
        if ((i13 & 8) != 0) {
            i35 |= 3072;
        } else if ((i11 & 3072) == 0) {
            i35 |= sFMiYaMK94T.mTWLV(currencySymbol) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i13 & 16) == 0) {
            if ((i11 & 24576) == 0) {
                i35 |= sFMiYaMK94T.rtsRj(z10) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
            }
            if ((i13 & 32) == 0) {
                i35 |= i33;
            } else if ((i11 & 196608) == 0) {
                if (sFMiYaMK94T.rtsRj(z11)) {
                    i33 = 131072;
                } else {
                    i33 = 65536;
                }
                i35 |= i33;
            }
            if ((i13 & 64) == 0) {
                i35 |= i32;
            } else if ((i11 & 1572864) == 0) {
                if (sFMiYaMK94T.rtsRj(z12)) {
                    i32 = 1048576;
                } else {
                    i32 = 524288;
                }
                i35 |= i32;
            }
            if ((128 & i13) != 0) {
                i35 |= 12582912;
            } else if ((i11 & 12582912) == 0) {
                if (sFMiYaMK94T.rtsRj(z13)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i35 |= i16;
            }
            i17 = i13 & 256;
            if (i17 != 0) {
                if ((i11 & 100663296) == 0) {
                    z16 = z14;
                    if (sFMiYaMK94T.rtsRj(z16)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i35 |= i18;
                }
                i19 = i13 & ConstantsKt.MINIMUM_BLOCK_SIZE;
                if (i19 == 0) {
                    i35 |= i31;
                } else if ((i11 & 805306368) == 0) {
                    if (sFMiYaMK94T.n84TFkA9(i10)) {
                        i31 = 536870912;
                    } else {
                        i31 = 268435456;
                    }
                    i35 |= i31;
                }
                if ((1024 & i13) != 0) {
                    if ((i12 & 6) == 0) {
                        i21 = i12 | (sFMiYaMK94T.rtsRj(z15) ? 4 : i14);
                    } else {
                        i20 = i12;
                    }
                    i22 = 2048 & i13;
                    if (i22 != 0) {
                        i20 |= 48;
                    } else if ((i12 & 48) != 0) {
                        if (sFMiYaMK94T.aNB31q(function1)) {
                            i23 = 32;
                        } else {
                            i23 = 16;
                        }
                        i20 |= i23;
                    }
                    i24 = i20;
                    if ((i35 & 306783379) != 306783378 && (i24 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
                        sFMiYaMK94T.qLLw0g();
                        i29 = i10;
                        jqavh4 = jqavh2;
                        z18 = z16;
                        sFMiYa2 = sFMiYaMK94T;
                        function4 = function1;
                    } else {
                        if (i34 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i17 != 0) {
                            z17 = false;
                        } else {
                            z17 = z16;
                        }
                        if (i19 != 0) {
                            i25 = 0;
                        } else {
                            i25 = i10;
                        }
                        if (i22 != 0) {
                            sFMiYaMK94T.rJCQt16(1666065030);
                            objSgXstV21 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV21 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV21 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZKBAd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return O0DWnU.bsO5Vo(((Boolean) obj2).booleanValue());
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV21);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function2 = (Function1) objSgXstV21;
                        } else {
                            function2 = function1;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(547742577, i35, i24, "net.one97.paytm.moneytransfer.eas_revamp.components.AmountField (AmountInput.kt:162)");
                        }
                        strOZ7qYn = value.oZ7qYn();
                        i27 = 0;
                        for (i26 = 0; i26 < strOZ7qYn.length(); i26++) {
                            if (Character.isDigit(strOZ7qYn.charAt(i26))) {
                                i27++;
                            }
                        }
                        pGzD6265SVizei = sVizei(i27);
                        sFMiYaMK94T.rJCQt16(1666072042);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(1.0f);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        bcXKTU = (androidx.compose.runtime.BcXKTU) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(1666074082);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, i14, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(1666076103);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                            objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("none", null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(1666079138);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                            objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                        sFMiYaMK94T.uYRSwDm();
                        if (!Intrinsics.areEqual(value.oZ7qYn(), "0") || value.oZ7qYn().length() == 0) {
                            sFMiYaMK94T.rJCQt16(108977726);
                            jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            sFMiYaMK94T.rJCQt16(109047228);
                            jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0);
                            sFMiYaMK94T.uYRSwDm();
                        }
                        long jUYRSwDm2 = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0);
                        String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_amount_field, sFMiYaMK94T, 0);
                        androidx.compose.ui.text.ZTkvew3 zTkvew3UTIfLNK0 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uTIfLNK0();
                        long jAXYSYCVY = pGzD6265SVizei.aXYSYCVY();
                        float fJdF33N = jdF33N(bcXKTU);
                        fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY);
                        zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3UTIfLNK0, 0L, fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY) * fJdF33N), new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K()), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                        if (z13) {
                            long jAXYSYCVY2 = pGzD6265SVizei.aXYSYCVY();
                            fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY2);
                            long jQ1ORKN2 = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY2), (float) (((double) fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY2)) * 0.66d));
                            float fJdF33N2 = jdF33N(bcXKTU);
                            fxz8mb.XR9Xco.aXYSYCVY(jQ1ORKN2);
                            jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jQ1ORKN2), fxz8mb.Jg4Z0Io9.oZ7qYn(jQ1ORKN2) * fJdF33N2);
                        } else {
                            long jAXYSYCVY3 = pGzD6265SVizei.aXYSYCVY();
                            float fJdF33N3 = jdF33N(bcXKTU);
                            fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY3);
                            jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY3), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY3) * fJdF33N3);
                        }
                        j10 = jQ1ORKN;
                        if (z13) {
                            zKBAd = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                        } else {
                            zKBAd = new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K());
                        }
                        zKBAd2 = zKBAd;
                        sFMiYaMK94T.rJCQt16(1666117569);
                        objSgXstV5 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                            objSgXstV5 = new androidx.compose.ui.focus.LksRT6();
                            sFMiYaMK94T.z3luKc(objSgXstV5);
                        }
                        lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV5;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(1666119206);
                        objSgXstV6 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                            objSgXstV6 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV6);
                        }
                        androidx.compose.runtime.FjjWA4N fjjWA4N7 = (androidx.compose.runtime.FjjWA4N) objSgXstV6;
                        sFMiYaMK94T.uYRSwDm();
                        kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                        sFMiYaMK94T.rJCQt16(1666125510);
                        objSgXstV7 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                            objSgXstV7 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV7);
                        }
                        fjjWA4N4 = (androidx.compose.runtime.FjjWA4N) objSgXstV7;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(1666128579);
                        objSgXstV8 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                            objSgXstV8 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV8);
                        }
                        androidx.compose.runtime.FjjWA4N fjjWA4N8 = (androidx.compose.runtime.FjjWA4N) objSgXstV8;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(1666130438);
                        objSgXstV9 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                            objSgXstV9 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV9);
                        }
                        androidx.compose.runtime.FjjWA4N fjjWA4N9 = (androidx.compose.runtime.FjjWA4N) objSgXstV9;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(1666132419);
                        objSgXstV10 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV10 == mY3jR.eszJ2B0a()) {
                            keEzd6Yp = null;
                            i28 = 2;
                            objSgXstV10 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(-1, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV10);
                        } else {
                            keEzd6Yp = null;
                            i28 = 2;
                        }
                        androidx.compose.runtime.FjjWA4N fjjWA4N10 = (androidx.compose.runtime.FjjWA4N) objSgXstV10;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(1666134179);
                        objSgXstV11 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV11 == mY3jR.eszJ2B0a()) {
                            objSgXstV11 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", keEzd6Yp, i28, keEzd6Yp);
                            sFMiYaMK94T.z3luKc(objSgXstV11);
                        }
                        fjjWA4N5 = (androidx.compose.runtime.FjjWA4N) objSgXstV11;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(1666137229);
                        objSgXstV12 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV12 == mY3jR.eszJ2B0a()) {
                            objSgXstV12 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(SetsKt.emptySet(), null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV12);
                        }
                        androidx.compose.runtime.FjjWA4N fjjWA4N11 = (androidx.compose.runtime.FjjWA4N) objSgXstV12;
                        sFMiYaMK94T.uYRSwDm();
                        Integer numValueOf = Integer.valueOf(i25);
                        sFMiYaMK94T.rJCQt16(1666139892);
                        zMTWLV = sFMiYaMK94T.mTWLV(kph7zx6);
                        objSgXstV13 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV || objSgXstV13 == mY3jR.eszJ2B0a()) {
                            objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                            sFMiYaMK94T.z3luKc(objSgXstV13);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf, (Function2) objSgXstV13, sFMiYaMK94T, (i35 >> 27) & 14);
                        Integer numValueOf2 = Integer.valueOf(i27);
                        sFMiYaMK94T.rJCQt16(1666146311);
                        objSgXstV14 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                            objSgXstV14 = new AAnYcst(bcXKTU, fjjWA4N, fjjWA4N2, fjjWA4N3, null);
                            sFMiYaMK94T.z3luKc(objSgXstV14);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf2, (Function2) objSgXstV14, sFMiYaMK94T, 0);
                        Integer numValueOf3 = Integer.valueOf(q1ORKN(fjjWA4N));
                        sFMiYaMK94T.rJCQt16(1666154846);
                        objSgXstV15 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV15 == mY3jR.eszJ2B0a()) {
                            objSgXstV15 = new RFQ3AA8(fjjWA4N, bcXKTU, null);
                            sFMiYaMK94T.z3luKc(objSgXstV15);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf3, (Function2) objSgXstV15, sFMiYaMK94T, 0);
                        androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                        androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                        androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY = n1vNRFSd.aXYSYCVY();
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bAXYSYCVY, mY3jR3.rjljd6i(), sFMiYaMK94T, 54);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR4.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR4.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
                        function2AXYSYCVY = mY3jR4.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU2 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        strOZ7qYn2 = value.oZ7qYn();
                        str = (String) yiLiUsMh(strOZ7qYn2, sFMiYaMK94T, 0);
                        if (str == null) {
                            str = "";
                        }
                        sFMiYaMK94T.rJCQt16(89367475);
                        zMTWLV2 = sFMiYaMK94T.mTWLV(strOZ7qYn2) | sFMiYaMK94T.mTWLV(str);
                        objSgXstV16 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV2 || objSgXstV16 == mY3jR.eszJ2B0a()) {
                            objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                            sFMiYaMK94T.z3luKc(objSgXstV16);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.runtime.CWlPQz9u.dUI84(strOZ7qYn2, (Function2) objSgXstV16, sFMiYaMK94T, 0);
                        sFMiYaMK94T.rJCQt16(89377928);
                        objSgXstV17 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV17 == mY3jR.eszJ2B0a()) {
                            objSgXstV17 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.EY5bX
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return O0DWnU.sMxPLer(bcXKTU, fjjWA4N2, fjjWA4N3, fjjWA4N, (androidx.compose.ui.text.QLaNltKD) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV17);
                        }
                        function3 = (Function1) objSgXstV17;
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.foundation.text.selection.RNKsLmd rNKsLmd = new androidx.compose.foundation.text.selection.RNKsLmd(jUYRSwDm2, androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(jUYRSwDm2, 0.1f, 0.0f, 0.0f, 0.0f, 14, null), null);
                        androidx.compose.ui.text.ZTkvew3 zTkvew3Q1ORKN = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).q1ORKN();
                        if (z11) {
                            jRjljd6i = fxz8mb.XR9Xco.rjljd6i(16);
                        } else {
                            jRjljd6i = fxz8mb.XR9Xco.rjljd6i(32);
                        }
                        androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl2 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3Q1ORKN, 0L, jRjljd6i, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                        mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhELbhX59K = bcXKTU2.eLbhX59K(mY3jR2, mY3jR3.q1ORKN());
                        float fEszJ2B0a = pGzD6265SVizei.eszJ2B0a();
                        if (z11) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(5);
                        } else {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(2);
                        }
                        androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhELbhX59K, 0.0f, fEszJ2B0a, fQLLw0g, 0.0f, 9, null);
                        sFMiYaMK94T.rJCQt16(89469376);
                        objSgXstV18 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV18 == mY3jR.eszJ2B0a()) {
                            objSgXstV18 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Qq2TyU2J
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return O0DWnU.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV18);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        String str5 = str;
                        j11 = jUYRSwDm;
                        androidx.compose.material3.IvVqPzQ.aXYSYCVY(currencySymbol, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUYRSwDm, false, (Function1) objSgXstV18, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl2, sFMiYaMK94T, (i35 >> 9) & 14, 0, 65528);
                        androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl = mY3jR3.ivfTYNl();
                        sFMiYaMK94T.rJCQt16(89473185);
                        objSgXstV19 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV19 == mY3jR.eszJ2B0a()) {
                            objSgXstV19 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.AfGFIA
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return O0DWnU.eImdmIyv((androidx.compose.ui.semantics.XR9Xco) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV19);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV19, 1, null);
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl, false);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
                        function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR4.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                        function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        if (oyaOvpOs(fjjWA4N4) || !z12 || z15 || StringsKt.endsWith$default(strOZ7qYn2, ".", false, 2, (Object) null)) {
                            str2 = strOZ7qYn2;
                            sFMiYaMK94T.rJCQt16(2063629182);
                            n84TFkA9(fjjWA4N4, true);
                            sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                            sFMiYaMK94T.rJCQt16(897859368);
                            objSgXstV20 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                                objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV20);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.gOqrBax();
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYaMK94T.rJCQt16(2064630513);
                            boolean z19 = (Intrinsics.areEqual(str5, "0") && strOZ7qYn2.length() > 0 && !Intrinsics.areEqual(strOZ7qYn2, "0")) || m7KrVcu(strOZ7qYn2).length() > m7KrVcu(str5).length();
                            sFMiYaMK94T.rJCQt16(897892108);
                            boolean zRtsRj = sFMiYaMK94T.rtsRj(z19) | sFMiYaMK94T.mTWLV(str5) | sFMiYaMK94T.mTWLV(strOZ7qYn2);
                            Object objSgXstV22 = sFMiYaMK94T.sgXstV();
                            if (zRtsRj || objSgXstV22 == mY3jR.eszJ2B0a()) {
                                objSgXstV22 = new N1vNRFSd(fjjWA4N11, z19, str5, strOZ7qYn2, fjjWA4N9, fjjWA4N8, fjjWA4N10, null);
                                fjjWA4N6 = fjjWA4N11;
                                str3 = str5;
                                str4 = strOZ7qYn2;
                                sFMiYaMK94T.z3luKc(objSgXstV22);
                            } else {
                                str3 = str5;
                                str4 = strOZ7qYn2;
                                fjjWA4N6 = fjjWA4N11;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            androidx.compose.runtime.CWlPQz9u.dUI84(str4, (Function2) objSgXstV22, sFMiYaMK94T, 0);
                            List listANB31q = aNB31q(str3, str4);
                            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.ivfTYNl(), false);
                            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                            int i36 = 1;
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR2);
                            Function0 function0EszJ2B0a3 = mY3jR4.eszJ2B0a();
                            if (sFMiYaMK94T.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYaMK94T.rjljd6i();
                            if (sFMiYaMK94T.eImdmIyv()) {
                                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                            } else {
                                sFMiYaMK94T.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn2, mY3jR4.ivfTYNl());
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
                            Function2 function2AXYSYCVY3 = mY3jR4.aXYSYCVY();
                            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                            }
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
                            sFMiYaMK94T.sVizei(-1212867533, sFMiYaMK94T.wtGiK9b(str4, Integer.valueOf(q1ORKN(fjjWA4N))));
                            androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str4, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.draw.MY3jR.eszJ2B0a(mY3jR2, 0.0f), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 48, 1575936, 57336);
                            sFMiYaMK94T.gOqrBax();
                            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.aXYSYCVY(), mY3jR3.rjljd6i(), sFMiYaMK94T, 54);
                            int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR2);
                            Function0 function0EszJ2B0a4 = mY3jR4.eszJ2B0a();
                            if (sFMiYaMK94T.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYaMK94T.rjljd6i();
                            if (sFMiYaMK94T.eImdmIyv()) {
                                sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                            } else {
                                sFMiYaMK94T.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdAXYSYCVY2, mY3jR4.ivfTYNl());
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR4.dUI84());
                            Function2 function2AXYSYCVY4 = mY3jR4.aXYSYCVY();
                            if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                            }
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR4.osx7Pl0E());
                            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str4, '.', 0, false, 6, (Object) null);
                            sFMiYaMK94T.rJCQt16(2098962514);
                            Iterator it2 = listANB31q.iterator();
                            int i37 = 0;
                            while (it2.hasNext()) {
                                Object next = it2.next();
                                int i38 = i37 + 1;
                                if (i37 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                String str6 = (String) ((Pair) next).component1();
                                sFMiYaMK94T.sVizei(-1806834126, str4 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + i37 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + str6);
                                boolean zContains = ((Set) fjjWA4N6.getValue()).contains(Integer.valueOf(i37));
                                androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl3 = (iIndexOf$default < 0 || i37 < iIndexOf$default) ? androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3IvfTYNl, 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252927, null) : androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3IvfTYNl, 0L, j10, zKBAd2, null, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uYRSwDm().q1ORKN(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252889, null);
                                if (zContains) {
                                    sFMiYaMK94T.rJCQt16(-176265326);
                                    String str7 = str4 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + i37;
                                    sFMiYaMK94T.rJCQt16(-1806789263);
                                    boolean zMTWLV3 = sFMiYaMK94T.mTWLV(str7);
                                    Object objSgXstV23 = sFMiYaMK94T.sgXstV();
                                    if (zMTWLV3 || objSgXstV23 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                        androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY = androidx.compose.animation.core.AAnYcst.aXYSYCVY(-60.0f, 0.0f, 2, null);
                                        sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY);
                                        objSgXstV23 = mY3jRAXYSYCVY;
                                    }
                                    androidx.compose.animation.core.MY3jR mY3jR5 = (androidx.compose.animation.core.MY3jR) objSgXstV23;
                                    sFMiYaMK94T.uYRSwDm();
                                    sFMiYaMK94T.rJCQt16(-1806786104);
                                    boolean zMTWLV4 = sFMiYaMK94T.mTWLV(str7);
                                    Object objSgXstV24 = sFMiYaMK94T.sgXstV();
                                    if (zMTWLV4 || objSgXstV24 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                        androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY2 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                                        sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY2);
                                        objSgXstV24 = mY3jRAXYSYCVY2;
                                    }
                                    androidx.compose.animation.core.MY3jR mY3jR6 = (androidx.compose.animation.core.MY3jR) objSgXstV24;
                                    sFMiYaMK94T.uYRSwDm();
                                    sFMiYaMK94T.rJCQt16(-1806778445);
                                    boolean zANB31q = sFMiYaMK94T.aNB31q(mY3jR5) | sFMiYaMK94T.oyaOvpOs(-60.0f) | sFMiYaMK94T.aNB31q(mY3jR6);
                                    Object objSgXstV25 = sFMiYaMK94T.sgXstV();
                                    if (zANB31q || objSgXstV25 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                        obj = null;
                                        objSgXstV25 = new XbU7b(mY3jR5, -60.0f, mY3jR6, null);
                                        sFMiYaMK94T.z3luKc(objSgXstV25);
                                    } else {
                                        obj = null;
                                    }
                                    sFMiYaMK94T.uYRSwDm();
                                    androidx.compose.runtime.CWlPQz9u.dUI84(str7, (Function2) objSgXstV25, sFMiYaMK94T, 0);
                                    androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.MY3jR.eszJ2B0a(androidx.compose.foundation.layout.VX4rr.eLbhX59K(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, fxz8mb.GU39Hcg.qLLw0g(((Number) mY3jR5.uYRSwDm()).floatValue()), i36, obj), ((Number) mY3jR6.uYRSwDm()).floatValue());
                                    sFMiYaMK94T.rJCQt16(-1806702261);
                                    Object objSgXstV26 = sFMiYaMK94T.sgXstV();
                                    if (objSgXstV26 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                        objSgXstV26 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.I1KGSb0S
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj2) {
                                                return O0DWnU.eTQUrp((androidx.compose.ui.semantics.XR9Xco) obj2);
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV26);
                                    }
                                    sFMiYaMK94T.uYRSwDm();
                                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(str6, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a, false, (Function1) objSgXstV26, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, zTkvew3IvfTYNl3, sFMiYaMK94T, 0, 3072, 57336);
                                    sFMiYaMK94T.uYRSwDm();
                                } else {
                                    sFMiYaMK94T.rJCQt16(-172967174);
                                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(str6, bcXKTU2.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a, androidx.compose.ui.layout.AAnYcst.eszJ2B0a()), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, zTkvew3IvfTYNl3, sFMiYaMK94T, 0, 3072, 57336);
                                    sFMiYaMK94T.uYRSwDm();
                                }
                                sFMiYaMK94T.gOqrBax();
                                iIndexOf$default = iIndexOf$default;
                                it2 = it2;
                                i37 = i38;
                                zKBAd2 = zKBAd2;
                                j10 = j10;
                                i36 = 1;
                            }
                            long j12 = j10;
                            androidx.compose.ui.text.font.ZKBAd zKBAd3 = zKBAd2;
                            sFMiYaMK94T.uYRSwDm();
                            sFMiYaMK94T.dUI84();
                            sFMiYaMK94T.dUI84();
                            if (((Boolean) fjjWA4N9.getValue()).booleanValue() && ((CharSequence) fjjWA4N8.getValue()).length() > 0 && ((Number) fjjWA4N10.getValue()).intValue() >= 0) {
                                String str8 = (String) fjjWA4N8.getValue();
                                int iIntValue = ((Number) fjjWA4N10.getValue()).intValue();
                                sFMiYaMK94T.rJCQt16(898157128);
                                boolean zMTWLV5 = sFMiYaMK94T.mTWLV(str8) | sFMiYaMK94T.n84TFkA9(iIntValue);
                                Object objSgXstV27 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV5 || objSgXstV27 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV27 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                                    sFMiYaMK94T.z3luKc(objSgXstV27);
                                }
                                androidx.compose.animation.core.MY3jR mY3jR7 = (androidx.compose.animation.core.MY3jR) objSgXstV27;
                                sFMiYaMK94T.uYRSwDm();
                                String str9 = (String) fjjWA4N8.getValue();
                                int iIntValue2 = ((Number) fjjWA4N10.getValue()).intValue();
                                sFMiYaMK94T.rJCQt16(898160424);
                                boolean zMTWLV6 = sFMiYaMK94T.mTWLV(str9) | sFMiYaMK94T.n84TFkA9(iIntValue2);
                                Object objSgXstV28 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV6 || objSgXstV28 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    f10 = 1.0f;
                                    androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY3 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(1.0f, 0.0f, 2, null);
                                    sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY3);
                                    objSgXstV28 = mY3jRAXYSYCVY3;
                                } else {
                                    f10 = 1.0f;
                                }
                                androidx.compose.animation.core.MY3jR mY3jR8 = (androidx.compose.animation.core.MY3jR) objSgXstV28;
                                sFMiYaMK94T.uYRSwDm();
                                String str10 = (String) fjjWA4N8.getValue();
                                int iIntValue3 = ((Number) fjjWA4N10.getValue()).intValue();
                                sFMiYaMK94T.rJCQt16(898163720);
                                boolean zMTWLV7 = sFMiYaMK94T.mTWLV(str10) | sFMiYaMK94T.n84TFkA9(iIntValue3);
                                Object objSgXstV29 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV7 || objSgXstV29 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY4 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f10, 0.0f, 2, null);
                                    sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY4);
                                    objSgXstV29 = mY3jRAXYSYCVY4;
                                }
                                androidx.compose.animation.core.MY3jR mY3jR9 = (androidx.compose.animation.core.MY3jR) objSgXstV29;
                                sFMiYaMK94T.uYRSwDm();
                                Object value2 = fjjWA4N8.getValue();
                                Object value3 = fjjWA4N10.getValue();
                                sFMiYaMK94T.rJCQt16(898171630);
                                boolean zANB31q2 = sFMiYaMK94T.aNB31q(mY3jR8) | sFMiYaMK94T.aNB31q(mY3jR7) | sFMiYaMK94T.aNB31q(mY3jR9);
                                Object objSgXstV30 = sFMiYaMK94T.sgXstV();
                                if (zANB31q2 || objSgXstV30 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV30 = new W7Cnq5(mY3jR8, mY3jR7, mY3jR9, null);
                                    sFMiYaMK94T.z3luKc(objSgXstV30);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                androidx.compose.runtime.CWlPQz9u.osx7Pl0E(value2, value3, (Function2) objSgXstV30, sFMiYaMK94T, 0);
                                androidx.compose.ui.JQAVH.MY3jR mY3jR10 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                androidx.compose.ui.JQAVH jqavhZPJpxWz = bv3FS.zPJpxWz(mY3jR10);
                                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11.ivfTYNl(), false);
                                int iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR12 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                Function0 function0EszJ2B0a5 = mY3jR12.eszJ2B0a();
                                if (sFMiYaMK94T.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYaMK94T.rjljd6i();
                                if (sFMiYaMK94T.eImdmIyv()) {
                                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a5);
                                } else {
                                    sFMiYaMK94T.ivfTYNl();
                                }
                                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a5 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdOZ7qYn3, mY3jR12.ivfTYNl());
                                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp5, mY3jR12.dUI84());
                                Function2 function2AXYSYCVY5 = mY3jR12.aXYSYCVY();
                                if (sFMiYaEszJ2B0a5.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a5.sgXstV(), Integer.valueOf(iEszJ2B0a5))) {
                                    sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                                    sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
                                }
                                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E5, mY3jR12.osx7Pl0E());
                                androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                                if (((Number) fjjWA4N10.getValue()).intValue() == ((String) fjjWA4N5.getValue()).length() - 1) {
                                    fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g((((String) fjjWA4N5.getValue()).length() * 10) + 35);
                                    i30 = 2;
                                } else {
                                    i30 = 2;
                                    fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g((((Number) fjjWA4N10.getValue()).intValue() - (((String) fjjWA4N5.getValue()).length() / 2)) * 10);
                                }
                                androidx.compose.ui.JQAVH jqavhELbhX59K2 = androidx.compose.foundation.layout.VX4rr.eLbhX59K(mY3jR10, fQLLw0g2, 0.0f, i30, null);
                                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11.yxejkub(), false);
                                int iEszJ2B0a6 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K2);
                                Function0 function0EszJ2B0a6 = mY3jR12.eszJ2B0a();
                                if (sFMiYaMK94T.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYaMK94T.rjljd6i();
                                if (sFMiYaMK94T.eImdmIyv()) {
                                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a6);
                                } else {
                                    sFMiYaMK94T.ivfTYNl();
                                }
                                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a6 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, uvR31TdOZ7qYn4, mY3jR12.ivfTYNl());
                                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, rkdvoZZDWsfFRp6, mY3jR12.dUI84());
                                Function2 function2AXYSYCVY6 = mY3jR12.aXYSYCVY();
                                if (sFMiYaEszJ2B0a6.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a6.sgXstV(), Integer.valueOf(iEszJ2B0a6))) {
                                    sFMiYaEszJ2B0a6.z3luKc(Integer.valueOf(iEszJ2B0a6));
                                    sFMiYaEszJ2B0a6.eLbhX59K(Integer.valueOf(iEszJ2B0a6), function2AXYSYCVY6);
                                }
                                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, jqavhOsx7Pl0E6, mY3jR12.osx7Pl0E());
                                int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str4, '.', 0, false, 6, (Object) null);
                                boolean z20 = iIndexOf$default2 >= 0 && ((Number) fjjWA4N10.getValue()).intValue() >= iIndexOf$default2;
                                sFMiYaMK94T.rJCQt16(2099231526);
                                androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl4 = z20 ? androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3IvfTYNl, 0L, j12, zKBAd3, null, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uYRSwDm().q1ORKN(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252889, null) : androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3IvfTYNl, 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252927, null);
                                sFMiYaMK94T.uYRSwDm();
                                String str11 = (String) fjjWA4N8.getValue();
                                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.draw.NUIvmoc.eszJ2B0a(androidx.compose.foundation.layout.VX4rr.eLbhX59K(androidx.compose.ui.draw.MY3jR.eszJ2B0a(mY3jR10, ((Number) mY3jR8.uYRSwDm()).floatValue()), 0.0f, fxz8mb.GU39Hcg.qLLw0g(((Number) mY3jR7.uYRSwDm()).floatValue()), 1, null), ((Number) mY3jR9.uYRSwDm()).floatValue());
                                sFMiYaMK94T.rJCQt16(2099267238);
                                Object objSgXstV31 = sFMiYaMK94T.sgXstV();
                                if (objSgXstV31 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV31 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.UjGBKKw
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return O0DWnU.nyeBEo((androidx.compose.ui.semantics.XR9Xco) obj2);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV31);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                androidx.compose.material3.IvVqPzQ.aXYSYCVY(str11, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a2, false, (Function1) objSgXstV31, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, zTkvew3IvfTYNl4, sFMiYaMK94T, 0, 3072, 57336);
                                sFMiYaMK94T.dUI84();
                                sFMiYaMK94T.dUI84();
                            }
                            sFMiYaMK94T.uYRSwDm();
                            sFMiYa2 = sFMiYaMK94T;
                        }
                        boolean z21 = z17;
                        Function1 function5 = function2;
                        OTtpwH.aXYSYCVY(false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1099458168, true, new GU39Hcg(rNKsLmd, bv3FS, lksRT6, strAXYSYCVY, value, function5, kph7zx6, zTkvew3IvfTYNl, z10, jUYRSwDm2, onValueChange, z21, fjjWA4N7), sFMiYa2, 54), sFMiYa2, 48, 1);
                        sFMiYa2.dUI84();
                        sFMiYa2.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function4 = function5;
                        z18 = z21;
                        i29 = i25;
                        jqavh4 = jqavh5;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.QChIE25g
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return O0DWnU.wtGiK9b(jqavh4, value, onValueChange, currencySymbol, z10, z11, z12, z13, z18, i29, z15, function4, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i21 = i12 | 6;
                i20 = i21;
                i22 = 2048 & i13;
                if (i22 != 0) {
                    i20 |= 48;
                } else if ((i12 & 48) != 0) {
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i23 = 32;
                    } else {
                        i23 = 16;
                    }
                    i20 |= i23;
                }
                i24 = i20;
                if ((i35 & 306783379) != 306783378) {
                    if (i34 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i17 != 0) {
                        z17 = false;
                    } else {
                        z17 = z16;
                    }
                    if (i19 != 0) {
                        i25 = 0;
                    } else {
                        i25 = i10;
                    }
                    if (i22 != 0) {
                        sFMiYaMK94T.rJCQt16(1666065030);
                        objSgXstV21 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV21 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV21 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZKBAd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return O0DWnU.bsO5Vo(((Boolean) obj2).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV21);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function1) objSgXstV21;
                    } else {
                        function2 = function1;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(547742577, i35, i24, "net.one97.paytm.moneytransfer.eas_revamp.components.AmountField (AmountInput.kt:162)");
                    }
                    strOZ7qYn = value.oZ7qYn();
                    i27 = 0;
                    while (i26 < strOZ7qYn.length()) {
                        if (Character.isDigit(strOZ7qYn.charAt(i26))) {
                            i27++;
                        }
                    }
                    pGzD6265SVizei = sVizei(i27);
                    sFMiYaMK94T.rJCQt16(1666072042);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(1.0f);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    bcXKTU = (androidx.compose.runtime.BcXKTU) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666074082);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, i14, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666076103);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("none", null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666079138);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                    if (Intrinsics.areEqual(value.oZ7qYn(), "0")) {
                        sFMiYaMK94T.rJCQt16(108977726);
                        jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(108977726);
                        jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    }
                    long jUYRSwDm3 = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0);
                    String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_amount_field, sFMiYaMK94T, 0);
                    androidx.compose.ui.text.ZTkvew3 zTkvew3UTIfLNK1 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uTIfLNK0();
                    long jAXYSYCVY4 = pGzD6265SVizei.aXYSYCVY();
                    float fJdF33N4 = jdF33N(bcXKTU);
                    fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY4);
                    zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3UTIfLNK1, 0L, fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY4), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY4) * fJdF33N4), new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K()), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                    if (z13) {
                        long jAXYSYCVY5 = pGzD6265SVizei.aXYSYCVY();
                        fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY5);
                        long jQ1ORKN3 = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY5), (float) (((double) fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY5)) * 0.66d));
                        float fJdF33N5 = jdF33N(bcXKTU);
                        fxz8mb.XR9Xco.aXYSYCVY(jQ1ORKN3);
                        jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jQ1ORKN3), fxz8mb.Jg4Z0Io9.oZ7qYn(jQ1ORKN3) * fJdF33N5);
                    } else {
                        long jAXYSYCVY6 = pGzD6265SVizei.aXYSYCVY();
                        float fJdF33N6 = jdF33N(bcXKTU);
                        fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY6);
                        jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY6), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY6) * fJdF33N6);
                    }
                    j10 = jQ1ORKN;
                    if (z13) {
                        zKBAd = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                    } else {
                        zKBAd = new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K());
                    }
                    zKBAd2 = zKBAd;
                    sFMiYaMK94T.rJCQt16(1666117569);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                        objSgXstV5 = new androidx.compose.ui.focus.LksRT6();
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV5;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666119206);
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                        objSgXstV6 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N12 = (androidx.compose.runtime.FjjWA4N) objSgXstV6;
                    sFMiYaMK94T.uYRSwDm();
                    kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                    sFMiYaMK94T.rJCQt16(1666125510);
                    objSgXstV7 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                        objSgXstV7 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    }
                    fjjWA4N4 = (androidx.compose.runtime.FjjWA4N) objSgXstV7;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666128579);
                    objSgXstV8 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                        objSgXstV8 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV8);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N13 = (androidx.compose.runtime.FjjWA4N) objSgXstV8;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666130438);
                    objSgXstV9 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                        objSgXstV9 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV9);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N14 = (androidx.compose.runtime.FjjWA4N) objSgXstV9;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666132419);
                    objSgXstV10 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV10 == mY3jR.eszJ2B0a()) {
                        keEzd6Yp = null;
                        i28 = 2;
                        objSgXstV10 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(-1, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV10);
                    } else {
                        keEzd6Yp = null;
                        i28 = 2;
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N15 = (androidx.compose.runtime.FjjWA4N) objSgXstV10;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666134179);
                    objSgXstV11 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV11 == mY3jR.eszJ2B0a()) {
                        objSgXstV11 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", keEzd6Yp, i28, keEzd6Yp);
                        sFMiYaMK94T.z3luKc(objSgXstV11);
                    }
                    fjjWA4N5 = (androidx.compose.runtime.FjjWA4N) objSgXstV11;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666137229);
                    objSgXstV12 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV12 == mY3jR.eszJ2B0a()) {
                        objSgXstV12 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(SetsKt.emptySet(), null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV12);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N16 = (androidx.compose.runtime.FjjWA4N) objSgXstV12;
                    sFMiYaMK94T.uYRSwDm();
                    Integer numValueOf4 = Integer.valueOf(i25);
                    sFMiYaMK94T.rJCQt16(1666139892);
                    zMTWLV = sFMiYaMK94T.mTWLV(kph7zx6);
                    objSgXstV13 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                        sFMiYaMK94T.z3luKc(objSgXstV13);
                    } else {
                        objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                        sFMiYaMK94T.z3luKc(objSgXstV13);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf4, (Function2) objSgXstV13, sFMiYaMK94T, (i35 >> 27) & 14);
                    Integer numValueOf5 = Integer.valueOf(i27);
                    sFMiYaMK94T.rJCQt16(1666146311);
                    objSgXstV14 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                        objSgXstV14 = new AAnYcst(bcXKTU, fjjWA4N, fjjWA4N2, fjjWA4N3, null);
                        sFMiYaMK94T.z3luKc(objSgXstV14);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf5, (Function2) objSgXstV14, sFMiYaMK94T, 0);
                    Integer numValueOf6 = Integer.valueOf(q1ORKN(fjjWA4N));
                    sFMiYaMK94T.rJCQt16(1666154846);
                    objSgXstV15 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV15 == mY3jR.eszJ2B0a()) {
                        objSgXstV15 = new RFQ3AA8(fjjWA4N, bcXKTU, null);
                        sFMiYaMK94T.z3luKc(objSgXstV15);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf6, (Function2) objSgXstV15, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhOZ7qYn2 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY2 = n1vNRFSd2.aXYSYCVY();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR13 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bAXYSYCVY2, mY3jR13.rjljd6i(), sFMiYaMK94T, 54);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn2);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR14 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR14.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.ui.JQAVH jqavh6 = jqavh3;
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY3, mY3jR14.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR14.dUI84());
                    function2AXYSYCVY = mY3jR14.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR14.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU3 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    strOZ7qYn2 = value.oZ7qYn();
                    str = (String) yiLiUsMh(strOZ7qYn2, sFMiYaMK94T, 0);
                    if (str == null) {
                        str = "";
                    }
                    sFMiYaMK94T.rJCQt16(89367475);
                    zMTWLV2 = sFMiYaMK94T.mTWLV(strOZ7qYn2) | sFMiYaMK94T.mTWLV(str);
                    objSgXstV16 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV2) {
                        objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                        sFMiYaMK94T.z3luKc(objSgXstV16);
                    } else {
                        objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                        sFMiYaMK94T.z3luKc(objSgXstV16);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(strOZ7qYn2, (Function2) objSgXstV16, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(89377928);
                    objSgXstV17 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV17 == mY3jR.eszJ2B0a()) {
                        objSgXstV17 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.EY5bX
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.sMxPLer(bcXKTU, fjjWA4N2, fjjWA4N3, fjjWA4N, (androidx.compose.ui.text.QLaNltKD) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV17);
                    }
                    function3 = (Function1) objSgXstV17;
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.text.selection.RNKsLmd rNKsLmd2 = new androidx.compose.foundation.text.selection.RNKsLmd(jUYRSwDm3, androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(jUYRSwDm3, 0.1f, 0.0f, 0.0f, 0.0f, 14, null), null);
                    androidx.compose.ui.text.ZTkvew3 zTkvew3Q1ORKN2 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).q1ORKN();
                    if (z11) {
                        jRjljd6i = fxz8mb.XR9Xco.rjljd6i(16);
                    } else {
                        jRjljd6i = fxz8mb.XR9Xco.rjljd6i(32);
                    }
                    androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl5 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3Q1ORKN2, 0L, jRjljd6i, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                    mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhELbhX59K3 = bcXKTU3.eLbhX59K(mY3jR2, mY3jR13.q1ORKN());
                    float fEszJ2B0a2 = pGzD6265SVizei.eszJ2B0a();
                    if (z11) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(5);
                    } else {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(2);
                    }
                    androidx.compose.ui.JQAVH jqavhUYRSwDm2 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhELbhX59K3, 0.0f, fEszJ2B0a2, fQLLw0g, 0.0f, 9, null);
                    sFMiYaMK94T.rJCQt16(89469376);
                    objSgXstV18 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV18 == mY3jR.eszJ2B0a()) {
                        objSgXstV18 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Qq2TyU2J
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV18);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    String str12 = str;
                    j11 = jUYRSwDm;
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(currencySymbol, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUYRSwDm2, false, (Function1) objSgXstV18, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl5, sFMiYaMK94T, (i35 >> 9) & 14, 0, 65528);
                    androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl2 = mY3jR13.ivfTYNl();
                    sFMiYaMK94T.rJCQt16(89473185);
                    objSgXstV19 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV19 == mY3jR.eszJ2B0a()) {
                        objSgXstV19 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.AfGFIA
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.eImdmIyv((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV19);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV19, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl2, false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp2);
                    function0EszJ2B0a2 = mY3jR14.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn5, mY3jR14.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp8, mY3jR14.dUI84());
                    function2AXYSYCVY2 = mY3jR14.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E8, mY3jR14.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    if (oyaOvpOs(fjjWA4N4)) {
                        str2 = strOZ7qYn2;
                        sFMiYaMK94T.rJCQt16(2063629182);
                        n84TFkA9(fjjWA4N4, true);
                        sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                        sFMiYaMK94T.rJCQt16(897859368);
                        objSgXstV20 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                            objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV20);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.gOqrBax();
                        sFMiYa2.uYRSwDm();
                    } else {
                        str2 = strOZ7qYn2;
                        sFMiYaMK94T.rJCQt16(2063629182);
                        n84TFkA9(fjjWA4N4, true);
                        sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                        sFMiYaMK94T.rJCQt16(897859368);
                        objSgXstV20 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                            objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV20);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.gOqrBax();
                        sFMiYa2.uYRSwDm();
                    }
                    boolean z22 = z17;
                    Function1 function6 = function2;
                    OTtpwH.aXYSYCVY(false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1099458168, true, new GU39Hcg(rNKsLmd2, bv3FS3, lksRT6, strAXYSYCVY2, value, function6, kph7zx6, zTkvew3IvfTYNl, z10, jUYRSwDm3, onValueChange, z22, fjjWA4N12), sFMiYa2, 54), sFMiYa2, 48, 1);
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function6;
                    z18 = z22;
                    i29 = i25;
                    jqavh4 = jqavh6;
                } else {
                    if (i34 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i17 != 0) {
                        z17 = false;
                    } else {
                        z17 = z16;
                    }
                    if (i19 != 0) {
                        i25 = 0;
                    } else {
                        i25 = i10;
                    }
                    if (i22 != 0) {
                        sFMiYaMK94T.rJCQt16(1666065030);
                        objSgXstV21 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV21 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV21 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZKBAd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return O0DWnU.bsO5Vo(((Boolean) obj2).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV21);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function1) objSgXstV21;
                    } else {
                        function2 = function1;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(547742577, i35, i24, "net.one97.paytm.moneytransfer.eas_revamp.components.AmountField (AmountInput.kt:162)");
                    }
                    strOZ7qYn = value.oZ7qYn();
                    i27 = 0;
                    while (i26 < strOZ7qYn.length()) {
                        if (Character.isDigit(strOZ7qYn.charAt(i26))) {
                            i27++;
                        }
                    }
                    pGzD6265SVizei = sVizei(i27);
                    sFMiYaMK94T.rJCQt16(1666072042);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(1.0f);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    bcXKTU = (androidx.compose.runtime.BcXKTU) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666074082);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, i14, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666076103);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("none", null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666079138);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                    if (Intrinsics.areEqual(value.oZ7qYn(), "0")) {
                        sFMiYaMK94T.rJCQt16(108977726);
                        jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(108977726);
                        jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    }
                    long jUYRSwDm4 = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0);
                    String strAXYSYCVY3 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_amount_field, sFMiYaMK94T, 0);
                    androidx.compose.ui.text.ZTkvew3 zTkvew3UTIfLNK2 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uTIfLNK0();
                    long jAXYSYCVY7 = pGzD6265SVizei.aXYSYCVY();
                    float fJdF33N7 = jdF33N(bcXKTU);
                    fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY7);
                    zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3UTIfLNK2, 0L, fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY7), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY7) * fJdF33N7), new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K()), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                    if (z13) {
                        long jAXYSYCVY8 = pGzD6265SVizei.aXYSYCVY();
                        fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY8);
                        long jQ1ORKN4 = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY8), (float) (((double) fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY8)) * 0.66d));
                        float fJdF33N8 = jdF33N(bcXKTU);
                        fxz8mb.XR9Xco.aXYSYCVY(jQ1ORKN4);
                        jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jQ1ORKN4), fxz8mb.Jg4Z0Io9.oZ7qYn(jQ1ORKN4) * fJdF33N8);
                    } else {
                        long jAXYSYCVY9 = pGzD6265SVizei.aXYSYCVY();
                        float fJdF33N9 = jdF33N(bcXKTU);
                        fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY9);
                        jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY9), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY9) * fJdF33N9);
                    }
                    j10 = jQ1ORKN;
                    if (z13) {
                        zKBAd = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                    } else {
                        zKBAd = new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K());
                    }
                    zKBAd2 = zKBAd;
                    sFMiYaMK94T.rJCQt16(1666117569);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                        objSgXstV5 = new androidx.compose.ui.focus.LksRT6();
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV5;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666119206);
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                        objSgXstV6 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N17 = (androidx.compose.runtime.FjjWA4N) objSgXstV6;
                    sFMiYaMK94T.uYRSwDm();
                    kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                    sFMiYaMK94T.rJCQt16(1666125510);
                    objSgXstV7 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                        objSgXstV7 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    }
                    fjjWA4N4 = (androidx.compose.runtime.FjjWA4N) objSgXstV7;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666128579);
                    objSgXstV8 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                        objSgXstV8 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV8);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N18 = (androidx.compose.runtime.FjjWA4N) objSgXstV8;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666130438);
                    objSgXstV9 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                        objSgXstV9 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV9);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N19 = (androidx.compose.runtime.FjjWA4N) objSgXstV9;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666132419);
                    objSgXstV10 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV10 == mY3jR.eszJ2B0a()) {
                        keEzd6Yp = null;
                        i28 = 2;
                        objSgXstV10 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(-1, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV10);
                    } else {
                        keEzd6Yp = null;
                        i28 = 2;
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N110 = (androidx.compose.runtime.FjjWA4N) objSgXstV10;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666134179);
                    objSgXstV11 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV11 == mY3jR.eszJ2B0a()) {
                        objSgXstV11 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", keEzd6Yp, i28, keEzd6Yp);
                        sFMiYaMK94T.z3luKc(objSgXstV11);
                    }
                    fjjWA4N5 = (androidx.compose.runtime.FjjWA4N) objSgXstV11;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666137229);
                    objSgXstV12 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV12 == mY3jR.eszJ2B0a()) {
                        objSgXstV12 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(SetsKt.emptySet(), null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV12);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N111 = (androidx.compose.runtime.FjjWA4N) objSgXstV12;
                    sFMiYaMK94T.uYRSwDm();
                    Integer numValueOf7 = Integer.valueOf(i25);
                    sFMiYaMK94T.rJCQt16(1666139892);
                    zMTWLV = sFMiYaMK94T.mTWLV(kph7zx6);
                    objSgXstV13 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                        sFMiYaMK94T.z3luKc(objSgXstV13);
                    } else {
                        objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                        sFMiYaMK94T.z3luKc(objSgXstV13);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf7, (Function2) objSgXstV13, sFMiYaMK94T, (i35 >> 27) & 14);
                    Integer numValueOf8 = Integer.valueOf(i27);
                    sFMiYaMK94T.rJCQt16(1666146311);
                    objSgXstV14 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                        objSgXstV14 = new AAnYcst(bcXKTU, fjjWA4N, fjjWA4N2, fjjWA4N3, null);
                        sFMiYaMK94T.z3luKc(objSgXstV14);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf8, (Function2) objSgXstV14, sFMiYaMK94T, 0);
                    Integer numValueOf9 = Integer.valueOf(q1ORKN(fjjWA4N));
                    sFMiYaMK94T.rJCQt16(1666154846);
                    objSgXstV15 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV15 == mY3jR.eszJ2B0a()) {
                        objSgXstV15 = new RFQ3AA8(fjjWA4N, bcXKTU, null);
                        sFMiYaMK94T.z3luKc(objSgXstV15);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf9, (Function2) objSgXstV15, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhOZ7qYn3 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY3 = n1vNRFSd3.aXYSYCVY();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR15 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY4 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bAXYSYCVY3, mY3jR15.rjljd6i(), sFMiYaMK94T, 54);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn3);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR16 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR16.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.ui.JQAVH jqavh7 = jqavh3;
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY4, mY3jR16.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp9, mY3jR16.dUI84());
                    function2AXYSYCVY = mY3jR16.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E9, mY3jR16.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU4 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    strOZ7qYn2 = value.oZ7qYn();
                    str = (String) yiLiUsMh(strOZ7qYn2, sFMiYaMK94T, 0);
                    if (str == null) {
                        str = "";
                    }
                    sFMiYaMK94T.rJCQt16(89367475);
                    zMTWLV2 = sFMiYaMK94T.mTWLV(strOZ7qYn2) | sFMiYaMK94T.mTWLV(str);
                    objSgXstV16 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV2) {
                        objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                        sFMiYaMK94T.z3luKc(objSgXstV16);
                    } else {
                        objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                        sFMiYaMK94T.z3luKc(objSgXstV16);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(strOZ7qYn2, (Function2) objSgXstV16, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(89377928);
                    objSgXstV17 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV17 == mY3jR.eszJ2B0a()) {
                        objSgXstV17 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.EY5bX
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.sMxPLer(bcXKTU, fjjWA4N2, fjjWA4N3, fjjWA4N, (androidx.compose.ui.text.QLaNltKD) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV17);
                    }
                    function3 = (Function1) objSgXstV17;
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.text.selection.RNKsLmd rNKsLmd3 = new androidx.compose.foundation.text.selection.RNKsLmd(jUYRSwDm4, androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(jUYRSwDm4, 0.1f, 0.0f, 0.0f, 0.0f, 14, null), null);
                    androidx.compose.ui.text.ZTkvew3 zTkvew3Q1ORKN3 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).q1ORKN();
                    if (z11) {
                        jRjljd6i = fxz8mb.XR9Xco.rjljd6i(16);
                    } else {
                        jRjljd6i = fxz8mb.XR9Xco.rjljd6i(32);
                    }
                    androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl6 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3Q1ORKN3, 0L, jRjljd6i, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                    mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhELbhX59K4 = bcXKTU4.eLbhX59K(mY3jR2, mY3jR15.q1ORKN());
                    float fEszJ2B0a3 = pGzD6265SVizei.eszJ2B0a();
                    if (z11) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(5);
                    } else {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(2);
                    }
                    androidx.compose.ui.JQAVH jqavhUYRSwDm3 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhELbhX59K4, 0.0f, fEszJ2B0a3, fQLLw0g, 0.0f, 9, null);
                    sFMiYaMK94T.rJCQt16(89469376);
                    objSgXstV18 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV18 == mY3jR.eszJ2B0a()) {
                        objSgXstV18 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Qq2TyU2J
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV18);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    String str13 = str;
                    j11 = jUYRSwDm;
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(currencySymbol, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUYRSwDm3, false, (Function1) objSgXstV18, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl6, sFMiYaMK94T, (i35 >> 9) & 14, 0, 65528);
                    androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl3 = mY3jR15.ivfTYNl();
                    sFMiYaMK94T.rJCQt16(89473185);
                    objSgXstV19 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV19 == mY3jR.eszJ2B0a()) {
                        objSgXstV19 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.AfGFIA
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.eImdmIyv((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV19);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV19, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl3, false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp3);
                    function0EszJ2B0a2 = mY3jR16.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn6, mY3jR16.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp10, mY3jR16.dUI84());
                    function2AXYSYCVY2 = mY3jR16.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E10, mY3jR16.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS4 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    if (oyaOvpOs(fjjWA4N4)) {
                        str2 = strOZ7qYn2;
                        sFMiYaMK94T.rJCQt16(2063629182);
                        n84TFkA9(fjjWA4N4, true);
                        sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                        sFMiYaMK94T.rJCQt16(897859368);
                        objSgXstV20 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                            objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV20);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.gOqrBax();
                        sFMiYa2.uYRSwDm();
                    } else {
                        str2 = strOZ7qYn2;
                        sFMiYaMK94T.rJCQt16(2063629182);
                        n84TFkA9(fjjWA4N4, true);
                        sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                        sFMiYaMK94T.rJCQt16(897859368);
                        objSgXstV20 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                            objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV20);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.gOqrBax();
                        sFMiYa2.uYRSwDm();
                    }
                    boolean z23 = z17;
                    Function1 function7 = function2;
                    OTtpwH.aXYSYCVY(false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1099458168, true, new GU39Hcg(rNKsLmd3, bv3FS4, lksRT6, strAXYSYCVY3, value, function7, kph7zx6, zTkvew3IvfTYNl, z10, jUYRSwDm4, onValueChange, z23, fjjWA4N17), sFMiYa2, 54), sFMiYa2, 48, 1);
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function7;
                    z18 = z23;
                    i29 = i25;
                    jqavh4 = jqavh7;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.QChIE25g
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return O0DWnU.wtGiK9b(jqavh4, value, onValueChange, currencySymbol, z10, z11, z12, z13, z18, i29, z15, function4, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i35 |= 100663296;
            z16 = z14;
            i19 = i13 & ConstantsKt.MINIMUM_BLOCK_SIZE;
            if (i19 == 0) {
                i35 |= i31;
            } else if ((i11 & 805306368) == 0) {
                if (sFMiYaMK94T.n84TFkA9(i10)) {
                    i31 = 536870912;
                } else {
                    i31 = 268435456;
                }
                i35 |= i31;
            }
            if ((1024 & i13) != 0) {
                if ((i12 & 6) == 0) {
                    i21 = i12 | (sFMiYaMK94T.rtsRj(z15) ? 4 : i14);
                } else {
                    i20 = i12;
                }
                i22 = 2048 & i13;
                if (i22 != 0) {
                    i20 |= 48;
                } else if ((i12 & 48) != 0) {
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i23 = 32;
                    } else {
                        i23 = 16;
                    }
                    i20 |= i23;
                }
                i24 = i20;
                if ((i35 & 306783379) != 306783378) {
                    if (i34 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i17 != 0) {
                        z17 = false;
                    } else {
                        z17 = z16;
                    }
                    if (i19 != 0) {
                        i25 = 0;
                    } else {
                        i25 = i10;
                    }
                    if (i22 != 0) {
                        sFMiYaMK94T.rJCQt16(1666065030);
                        objSgXstV21 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV21 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV21 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZKBAd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return O0DWnU.bsO5Vo(((Boolean) obj2).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV21);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function1) objSgXstV21;
                    } else {
                        function2 = function1;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(547742577, i35, i24, "net.one97.paytm.moneytransfer.eas_revamp.components.AmountField (AmountInput.kt:162)");
                    }
                    strOZ7qYn = value.oZ7qYn();
                    i27 = 0;
                    while (i26 < strOZ7qYn.length()) {
                        if (Character.isDigit(strOZ7qYn.charAt(i26))) {
                            i27++;
                        }
                    }
                    pGzD6265SVizei = sVizei(i27);
                    sFMiYaMK94T.rJCQt16(1666072042);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(1.0f);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    bcXKTU = (androidx.compose.runtime.BcXKTU) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666074082);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, i14, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666076103);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("none", null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666079138);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                    if (Intrinsics.areEqual(value.oZ7qYn(), "0")) {
                        sFMiYaMK94T.rJCQt16(108977726);
                        jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(108977726);
                        jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    }
                    long jUYRSwDm5 = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0);
                    String strAXYSYCVY4 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_amount_field, sFMiYaMK94T, 0);
                    androidx.compose.ui.text.ZTkvew3 zTkvew3UTIfLNK3 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uTIfLNK0();
                    long jAXYSYCVY10 = pGzD6265SVizei.aXYSYCVY();
                    float fJdF33N10 = jdF33N(bcXKTU);
                    fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY10);
                    zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3UTIfLNK3, 0L, fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY10), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY10) * fJdF33N10), new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K()), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                    if (z13) {
                        long jAXYSYCVY11 = pGzD6265SVizei.aXYSYCVY();
                        fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY11);
                        long jQ1ORKN5 = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY11), (float) (((double) fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY11)) * 0.66d));
                        float fJdF33N11 = jdF33N(bcXKTU);
                        fxz8mb.XR9Xco.aXYSYCVY(jQ1ORKN5);
                        jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jQ1ORKN5), fxz8mb.Jg4Z0Io9.oZ7qYn(jQ1ORKN5) * fJdF33N11);
                    } else {
                        long jAXYSYCVY12 = pGzD6265SVizei.aXYSYCVY();
                        float fJdF33N12 = jdF33N(bcXKTU);
                        fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY12);
                        jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY12), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY12) * fJdF33N12);
                    }
                    j10 = jQ1ORKN;
                    if (z13) {
                        zKBAd = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                    } else {
                        zKBAd = new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K());
                    }
                    zKBAd2 = zKBAd;
                    sFMiYaMK94T.rJCQt16(1666117569);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                        objSgXstV5 = new androidx.compose.ui.focus.LksRT6();
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV5;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666119206);
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                        objSgXstV6 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N112 = (androidx.compose.runtime.FjjWA4N) objSgXstV6;
                    sFMiYaMK94T.uYRSwDm();
                    kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                    sFMiYaMK94T.rJCQt16(1666125510);
                    objSgXstV7 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                        objSgXstV7 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    }
                    fjjWA4N4 = (androidx.compose.runtime.FjjWA4N) objSgXstV7;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666128579);
                    objSgXstV8 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                        objSgXstV8 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV8);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N113 = (androidx.compose.runtime.FjjWA4N) objSgXstV8;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666130438);
                    objSgXstV9 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                        objSgXstV9 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV9);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N114 = (androidx.compose.runtime.FjjWA4N) objSgXstV9;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666132419);
                    objSgXstV10 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV10 == mY3jR.eszJ2B0a()) {
                        keEzd6Yp = null;
                        i28 = 2;
                        objSgXstV10 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(-1, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV10);
                    } else {
                        keEzd6Yp = null;
                        i28 = 2;
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N115 = (androidx.compose.runtime.FjjWA4N) objSgXstV10;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666134179);
                    objSgXstV11 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV11 == mY3jR.eszJ2B0a()) {
                        objSgXstV11 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", keEzd6Yp, i28, keEzd6Yp);
                        sFMiYaMK94T.z3luKc(objSgXstV11);
                    }
                    fjjWA4N5 = (androidx.compose.runtime.FjjWA4N) objSgXstV11;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666137229);
                    objSgXstV12 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV12 == mY3jR.eszJ2B0a()) {
                        objSgXstV12 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(SetsKt.emptySet(), null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV12);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N116 = (androidx.compose.runtime.FjjWA4N) objSgXstV12;
                    sFMiYaMK94T.uYRSwDm();
                    Integer numValueOf10 = Integer.valueOf(i25);
                    sFMiYaMK94T.rJCQt16(1666139892);
                    zMTWLV = sFMiYaMK94T.mTWLV(kph7zx6);
                    objSgXstV13 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                        sFMiYaMK94T.z3luKc(objSgXstV13);
                    } else {
                        objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                        sFMiYaMK94T.z3luKc(objSgXstV13);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf10, (Function2) objSgXstV13, sFMiYaMK94T, (i35 >> 27) & 14);
                    Integer numValueOf11 = Integer.valueOf(i27);
                    sFMiYaMK94T.rJCQt16(1666146311);
                    objSgXstV14 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                        objSgXstV14 = new AAnYcst(bcXKTU, fjjWA4N, fjjWA4N2, fjjWA4N3, null);
                        sFMiYaMK94T.z3luKc(objSgXstV14);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf11, (Function2) objSgXstV14, sFMiYaMK94T, 0);
                    Integer numValueOf12 = Integer.valueOf(q1ORKN(fjjWA4N));
                    sFMiYaMK94T.rJCQt16(1666154846);
                    objSgXstV15 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV15 == mY3jR.eszJ2B0a()) {
                        objSgXstV15 = new RFQ3AA8(fjjWA4N, bcXKTU, null);
                        sFMiYaMK94T.z3luKc(objSgXstV15);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf12, (Function2) objSgXstV15, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhOZ7qYn4 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd4 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY4 = n1vNRFSd4.aXYSYCVY();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR17 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY5 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bAXYSYCVY4, mY3jR17.rjljd6i(), sFMiYaMK94T, 54);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn4);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR18 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR18.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.ui.JQAVH jqavh8 = jqavh3;
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY5, mY3jR18.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11, mY3jR18.dUI84());
                    function2AXYSYCVY = mY3jR18.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11, mY3jR18.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU5 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    strOZ7qYn2 = value.oZ7qYn();
                    str = (String) yiLiUsMh(strOZ7qYn2, sFMiYaMK94T, 0);
                    if (str == null) {
                        str = "";
                    }
                    sFMiYaMK94T.rJCQt16(89367475);
                    zMTWLV2 = sFMiYaMK94T.mTWLV(strOZ7qYn2) | sFMiYaMK94T.mTWLV(str);
                    objSgXstV16 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV2) {
                        objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                        sFMiYaMK94T.z3luKc(objSgXstV16);
                    } else {
                        objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                        sFMiYaMK94T.z3luKc(objSgXstV16);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(strOZ7qYn2, (Function2) objSgXstV16, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(89377928);
                    objSgXstV17 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV17 == mY3jR.eszJ2B0a()) {
                        objSgXstV17 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.EY5bX
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.sMxPLer(bcXKTU, fjjWA4N2, fjjWA4N3, fjjWA4N, (androidx.compose.ui.text.QLaNltKD) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV17);
                    }
                    function3 = (Function1) objSgXstV17;
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.text.selection.RNKsLmd rNKsLmd4 = new androidx.compose.foundation.text.selection.RNKsLmd(jUYRSwDm5, androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(jUYRSwDm5, 0.1f, 0.0f, 0.0f, 0.0f, 14, null), null);
                    androidx.compose.ui.text.ZTkvew3 zTkvew3Q1ORKN4 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).q1ORKN();
                    if (z11) {
                        jRjljd6i = fxz8mb.XR9Xco.rjljd6i(16);
                    } else {
                        jRjljd6i = fxz8mb.XR9Xco.rjljd6i(32);
                    }
                    androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl7 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3Q1ORKN4, 0L, jRjljd6i, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                    mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhELbhX59K5 = bcXKTU5.eLbhX59K(mY3jR2, mY3jR17.q1ORKN());
                    float fEszJ2B0a4 = pGzD6265SVizei.eszJ2B0a();
                    if (z11) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(5);
                    } else {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(2);
                    }
                    androidx.compose.ui.JQAVH jqavhUYRSwDm4 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhELbhX59K5, 0.0f, fEszJ2B0a4, fQLLw0g, 0.0f, 9, null);
                    sFMiYaMK94T.rJCQt16(89469376);
                    objSgXstV18 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV18 == mY3jR.eszJ2B0a()) {
                        objSgXstV18 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Qq2TyU2J
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV18);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    String str14 = str;
                    j11 = jUYRSwDm;
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(currencySymbol, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUYRSwDm4, false, (Function1) objSgXstV18, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl7, sFMiYaMK94T, (i35 >> 9) & 14, 0, 65528);
                    androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl4 = mY3jR17.ivfTYNl();
                    sFMiYaMK94T.rJCQt16(89473185);
                    objSgXstV19 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV19 == mY3jR.eszJ2B0a()) {
                        objSgXstV19 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.AfGFIA
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.eImdmIyv((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV19);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp4 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV19, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl4, false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp4);
                    function0EszJ2B0a2 = mY3jR18.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn7, mY3jR18.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp12, mY3jR18.dUI84());
                    function2AXYSYCVY2 = mY3jR18.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E12, mY3jR18.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS5 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    if (oyaOvpOs(fjjWA4N4)) {
                        str2 = strOZ7qYn2;
                        sFMiYaMK94T.rJCQt16(2063629182);
                        n84TFkA9(fjjWA4N4, true);
                        sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                        sFMiYaMK94T.rJCQt16(897859368);
                        objSgXstV20 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                            objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV20);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.gOqrBax();
                        sFMiYa2.uYRSwDm();
                    } else {
                        str2 = strOZ7qYn2;
                        sFMiYaMK94T.rJCQt16(2063629182);
                        n84TFkA9(fjjWA4N4, true);
                        sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                        sFMiYaMK94T.rJCQt16(897859368);
                        objSgXstV20 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                            objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV20);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.gOqrBax();
                        sFMiYa2.uYRSwDm();
                    }
                    boolean z24 = z17;
                    Function1 function8 = function2;
                    OTtpwH.aXYSYCVY(false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1099458168, true, new GU39Hcg(rNKsLmd4, bv3FS5, lksRT6, strAXYSYCVY4, value, function8, kph7zx6, zTkvew3IvfTYNl, z10, jUYRSwDm5, onValueChange, z24, fjjWA4N112), sFMiYa2, 54), sFMiYa2, 48, 1);
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function8;
                    z18 = z24;
                    i29 = i25;
                    jqavh4 = jqavh8;
                } else {
                    if (i34 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i17 != 0) {
                        z17 = false;
                    } else {
                        z17 = z16;
                    }
                    if (i19 != 0) {
                        i25 = 0;
                    } else {
                        i25 = i10;
                    }
                    if (i22 != 0) {
                        sFMiYaMK94T.rJCQt16(1666065030);
                        objSgXstV21 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV21 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV21 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZKBAd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return O0DWnU.bsO5Vo(((Boolean) obj2).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV21);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function1) objSgXstV21;
                    } else {
                        function2 = function1;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(547742577, i35, i24, "net.one97.paytm.moneytransfer.eas_revamp.components.AmountField (AmountInput.kt:162)");
                    }
                    strOZ7qYn = value.oZ7qYn();
                    i27 = 0;
                    while (i26 < strOZ7qYn.length()) {
                        if (Character.isDigit(strOZ7qYn.charAt(i26))) {
                            i27++;
                        }
                    }
                    pGzD6265SVizei = sVizei(i27);
                    sFMiYaMK94T.rJCQt16(1666072042);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(1.0f);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    bcXKTU = (androidx.compose.runtime.BcXKTU) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666074082);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, i14, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666076103);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("none", null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666079138);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                    if (Intrinsics.areEqual(value.oZ7qYn(), "0")) {
                        sFMiYaMK94T.rJCQt16(108977726);
                        jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(108977726);
                        jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    }
                    long jUYRSwDm6 = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0);
                    String strAXYSYCVY5 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_amount_field, sFMiYaMK94T, 0);
                    androidx.compose.ui.text.ZTkvew3 zTkvew3UTIfLNK4 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uTIfLNK0();
                    long jAXYSYCVY13 = pGzD6265SVizei.aXYSYCVY();
                    float fJdF33N13 = jdF33N(bcXKTU);
                    fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY13);
                    zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3UTIfLNK4, 0L, fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY13), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY13) * fJdF33N13), new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K()), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                    if (z13) {
                        long jAXYSYCVY14 = pGzD6265SVizei.aXYSYCVY();
                        fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY14);
                        long jQ1ORKN6 = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY14), (float) (((double) fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY14)) * 0.66d));
                        float fJdF33N14 = jdF33N(bcXKTU);
                        fxz8mb.XR9Xco.aXYSYCVY(jQ1ORKN6);
                        jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jQ1ORKN6), fxz8mb.Jg4Z0Io9.oZ7qYn(jQ1ORKN6) * fJdF33N14);
                    } else {
                        long jAXYSYCVY15 = pGzD6265SVizei.aXYSYCVY();
                        float fJdF33N15 = jdF33N(bcXKTU);
                        fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY15);
                        jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY15), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY15) * fJdF33N15);
                    }
                    j10 = jQ1ORKN;
                    if (z13) {
                        zKBAd = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                    } else {
                        zKBAd = new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K());
                    }
                    zKBAd2 = zKBAd;
                    sFMiYaMK94T.rJCQt16(1666117569);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                        objSgXstV5 = new androidx.compose.ui.focus.LksRT6();
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV5;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666119206);
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                        objSgXstV6 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N117 = (androidx.compose.runtime.FjjWA4N) objSgXstV6;
                    sFMiYaMK94T.uYRSwDm();
                    kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                    sFMiYaMK94T.rJCQt16(1666125510);
                    objSgXstV7 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                        objSgXstV7 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    }
                    fjjWA4N4 = (androidx.compose.runtime.FjjWA4N) objSgXstV7;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666128579);
                    objSgXstV8 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                        objSgXstV8 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV8);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N118 = (androidx.compose.runtime.FjjWA4N) objSgXstV8;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666130438);
                    objSgXstV9 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                        objSgXstV9 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV9);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N119 = (androidx.compose.runtime.FjjWA4N) objSgXstV9;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666132419);
                    objSgXstV10 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV10 == mY3jR.eszJ2B0a()) {
                        keEzd6Yp = null;
                        i28 = 2;
                        objSgXstV10 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(-1, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV10);
                    } else {
                        keEzd6Yp = null;
                        i28 = 2;
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N1110 = (androidx.compose.runtime.FjjWA4N) objSgXstV10;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666134179);
                    objSgXstV11 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV11 == mY3jR.eszJ2B0a()) {
                        objSgXstV11 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", keEzd6Yp, i28, keEzd6Yp);
                        sFMiYaMK94T.z3luKc(objSgXstV11);
                    }
                    fjjWA4N5 = (androidx.compose.runtime.FjjWA4N) objSgXstV11;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666137229);
                    objSgXstV12 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV12 == mY3jR.eszJ2B0a()) {
                        objSgXstV12 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(SetsKt.emptySet(), null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV12);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N1111 = (androidx.compose.runtime.FjjWA4N) objSgXstV12;
                    sFMiYaMK94T.uYRSwDm();
                    Integer numValueOf13 = Integer.valueOf(i25);
                    sFMiYaMK94T.rJCQt16(1666139892);
                    zMTWLV = sFMiYaMK94T.mTWLV(kph7zx6);
                    objSgXstV13 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                        sFMiYaMK94T.z3luKc(objSgXstV13);
                    } else {
                        objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                        sFMiYaMK94T.z3luKc(objSgXstV13);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf13, (Function2) objSgXstV13, sFMiYaMK94T, (i35 >> 27) & 14);
                    Integer numValueOf14 = Integer.valueOf(i27);
                    sFMiYaMK94T.rJCQt16(1666146311);
                    objSgXstV14 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                        objSgXstV14 = new AAnYcst(bcXKTU, fjjWA4N, fjjWA4N2, fjjWA4N3, null);
                        sFMiYaMK94T.z3luKc(objSgXstV14);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf14, (Function2) objSgXstV14, sFMiYaMK94T, 0);
                    Integer numValueOf15 = Integer.valueOf(q1ORKN(fjjWA4N));
                    sFMiYaMK94T.rJCQt16(1666154846);
                    objSgXstV15 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV15 == mY3jR.eszJ2B0a()) {
                        objSgXstV15 = new RFQ3AA8(fjjWA4N, bcXKTU, null);
                        sFMiYaMK94T.z3luKc(objSgXstV15);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf15, (Function2) objSgXstV15, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhOZ7qYn5 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd5 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY5 = n1vNRFSd5.aXYSYCVY();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR19 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY6 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bAXYSYCVY5, mY3jR19.rjljd6i(), sFMiYaMK94T, 54);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn5);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR110 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR110.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.ui.JQAVH jqavh9 = jqavh3;
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY6, mY3jR110.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR110.dUI84());
                    function2AXYSYCVY = mY3jR110.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR110.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU6 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    strOZ7qYn2 = value.oZ7qYn();
                    str = (String) yiLiUsMh(strOZ7qYn2, sFMiYaMK94T, 0);
                    if (str == null) {
                        str = "";
                    }
                    sFMiYaMK94T.rJCQt16(89367475);
                    zMTWLV2 = sFMiYaMK94T.mTWLV(strOZ7qYn2) | sFMiYaMK94T.mTWLV(str);
                    objSgXstV16 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV2) {
                        objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                        sFMiYaMK94T.z3luKc(objSgXstV16);
                    } else {
                        objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                        sFMiYaMK94T.z3luKc(objSgXstV16);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(strOZ7qYn2, (Function2) objSgXstV16, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(89377928);
                    objSgXstV17 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV17 == mY3jR.eszJ2B0a()) {
                        objSgXstV17 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.EY5bX
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.sMxPLer(bcXKTU, fjjWA4N2, fjjWA4N3, fjjWA4N, (androidx.compose.ui.text.QLaNltKD) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV17);
                    }
                    function3 = (Function1) objSgXstV17;
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.text.selection.RNKsLmd rNKsLmd5 = new androidx.compose.foundation.text.selection.RNKsLmd(jUYRSwDm6, androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(jUYRSwDm6, 0.1f, 0.0f, 0.0f, 0.0f, 14, null), null);
                    androidx.compose.ui.text.ZTkvew3 zTkvew3Q1ORKN5 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).q1ORKN();
                    if (z11) {
                        jRjljd6i = fxz8mb.XR9Xco.rjljd6i(16);
                    } else {
                        jRjljd6i = fxz8mb.XR9Xco.rjljd6i(32);
                    }
                    androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl8 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3Q1ORKN5, 0L, jRjljd6i, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                    mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhELbhX59K6 = bcXKTU6.eLbhX59K(mY3jR2, mY3jR19.q1ORKN());
                    float fEszJ2B0a5 = pGzD6265SVizei.eszJ2B0a();
                    if (z11) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(5);
                    } else {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(2);
                    }
                    androidx.compose.ui.JQAVH jqavhUYRSwDm5 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhELbhX59K6, 0.0f, fEszJ2B0a5, fQLLw0g, 0.0f, 9, null);
                    sFMiYaMK94T.rJCQt16(89469376);
                    objSgXstV18 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV18 == mY3jR.eszJ2B0a()) {
                        objSgXstV18 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Qq2TyU2J
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV18);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    String str15 = str;
                    j11 = jUYRSwDm;
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(currencySymbol, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUYRSwDm5, false, (Function1) objSgXstV18, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl8, sFMiYaMK94T, (i35 >> 9) & 14, 0, 65528);
                    androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl5 = mY3jR19.ivfTYNl();
                    sFMiYaMK94T.rJCQt16(89473185);
                    objSgXstV19 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV19 == mY3jR.eszJ2B0a()) {
                        objSgXstV19 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.AfGFIA
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.eImdmIyv((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV19);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp5 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV19, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn8 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl5, false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp5);
                    function0EszJ2B0a2 = mY3jR110.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn8, mY3jR110.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp14, mY3jR110.dUI84());
                    function2AXYSYCVY2 = mY3jR110.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E14, mY3jR110.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS6 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    if (oyaOvpOs(fjjWA4N4)) {
                        str2 = strOZ7qYn2;
                        sFMiYaMK94T.rJCQt16(2063629182);
                        n84TFkA9(fjjWA4N4, true);
                        sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                        sFMiYaMK94T.rJCQt16(897859368);
                        objSgXstV20 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                            objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV20);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.gOqrBax();
                        sFMiYa2.uYRSwDm();
                    } else {
                        str2 = strOZ7qYn2;
                        sFMiYaMK94T.rJCQt16(2063629182);
                        n84TFkA9(fjjWA4N4, true);
                        sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                        sFMiYaMK94T.rJCQt16(897859368);
                        objSgXstV20 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                            objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV20);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.gOqrBax();
                        sFMiYa2.uYRSwDm();
                    }
                    boolean z25 = z17;
                    Function1 function9 = function2;
                    OTtpwH.aXYSYCVY(false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1099458168, true, new GU39Hcg(rNKsLmd5, bv3FS6, lksRT6, strAXYSYCVY5, value, function9, kph7zx6, zTkvew3IvfTYNl, z10, jUYRSwDm6, onValueChange, z25, fjjWA4N117), sFMiYa2, 54), sFMiYa2, 48, 1);
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function9;
                    z18 = z25;
                    i29 = i25;
                    jqavh4 = jqavh9;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.QChIE25g
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return O0DWnU.wtGiK9b(jqavh4, value, onValueChange, currencySymbol, z10, z11, z12, z13, z18, i29, z15, function4, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i21 = i12 | 6;
            i20 = i21;
            i22 = 2048 & i13;
            if (i22 != 0) {
                i20 |= 48;
            } else if ((i12 & 48) != 0) {
                if (sFMiYaMK94T.aNB31q(function1)) {
                    i23 = 32;
                } else {
                    i23 = 16;
                }
                i20 |= i23;
            }
            i24 = i20;
            if ((i35 & 306783379) != 306783378) {
                if (i34 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i17 != 0) {
                    z17 = false;
                } else {
                    z17 = z16;
                }
                if (i19 != 0) {
                    i25 = 0;
                } else {
                    i25 = i10;
                }
                if (i22 != 0) {
                    sFMiYaMK94T.rJCQt16(1666065030);
                    objSgXstV21 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV21 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV21 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZKBAd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.bsO5Vo(((Boolean) obj2).booleanValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV21);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function2 = (Function1) objSgXstV21;
                } else {
                    function2 = function1;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(547742577, i35, i24, "net.one97.paytm.moneytransfer.eas_revamp.components.AmountField (AmountInput.kt:162)");
                }
                strOZ7qYn = value.oZ7qYn();
                i27 = 0;
                while (i26 < strOZ7qYn.length()) {
                    if (Character.isDigit(strOZ7qYn.charAt(i26))) {
                        i27++;
                    }
                }
                pGzD6265SVizei = sVizei(i27);
                sFMiYaMK94T.rJCQt16(1666072042);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(1.0f);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                bcXKTU = (androidx.compose.runtime.BcXKTU) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666074082);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, i14, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666076103);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("none", null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666079138);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                if (Intrinsics.areEqual(value.oZ7qYn(), "0")) {
                    sFMiYaMK94T.rJCQt16(108977726);
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(108977726);
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                }
                long jUYRSwDm7 = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0);
                String strAXYSYCVY6 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_amount_field, sFMiYaMK94T, 0);
                androidx.compose.ui.text.ZTkvew3 zTkvew3UTIfLNK5 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uTIfLNK0();
                long jAXYSYCVY16 = pGzD6265SVizei.aXYSYCVY();
                float fJdF33N16 = jdF33N(bcXKTU);
                fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY16);
                zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3UTIfLNK5, 0L, fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY16), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY16) * fJdF33N16), new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K()), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                if (z13) {
                    long jAXYSYCVY17 = pGzD6265SVizei.aXYSYCVY();
                    fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY17);
                    long jQ1ORKN7 = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY17), (float) (((double) fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY17)) * 0.66d));
                    float fJdF33N17 = jdF33N(bcXKTU);
                    fxz8mb.XR9Xco.aXYSYCVY(jQ1ORKN7);
                    jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jQ1ORKN7), fxz8mb.Jg4Z0Io9.oZ7qYn(jQ1ORKN7) * fJdF33N17);
                } else {
                    long jAXYSYCVY18 = pGzD6265SVizei.aXYSYCVY();
                    float fJdF33N18 = jdF33N(bcXKTU);
                    fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY18);
                    jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY18), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY18) * fJdF33N18);
                }
                j10 = jQ1ORKN;
                if (z13) {
                    zKBAd = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                } else {
                    zKBAd = new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K());
                }
                zKBAd2 = zKBAd;
                sFMiYaMK94T.rJCQt16(1666117569);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                    objSgXstV5 = new androidx.compose.ui.focus.LksRT6();
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV5;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666119206);
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                    objSgXstV6 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N1112 = (androidx.compose.runtime.FjjWA4N) objSgXstV6;
                sFMiYaMK94T.uYRSwDm();
                kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                sFMiYaMK94T.rJCQt16(1666125510);
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                    objSgXstV7 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                fjjWA4N4 = (androidx.compose.runtime.FjjWA4N) objSgXstV7;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666128579);
                objSgXstV8 = sFMiYaMK94T.sgXstV();
                if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                    objSgXstV8 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N1113 = (androidx.compose.runtime.FjjWA4N) objSgXstV8;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666130438);
                objSgXstV9 = sFMiYaMK94T.sgXstV();
                if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                    objSgXstV9 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV9);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N1114 = (androidx.compose.runtime.FjjWA4N) objSgXstV9;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666132419);
                objSgXstV10 = sFMiYaMK94T.sgXstV();
                if (objSgXstV10 == mY3jR.eszJ2B0a()) {
                    keEzd6Yp = null;
                    i28 = 2;
                    objSgXstV10 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(-1, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV10);
                } else {
                    keEzd6Yp = null;
                    i28 = 2;
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N1115 = (androidx.compose.runtime.FjjWA4N) objSgXstV10;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666134179);
                objSgXstV11 = sFMiYaMK94T.sgXstV();
                if (objSgXstV11 == mY3jR.eszJ2B0a()) {
                    objSgXstV11 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", keEzd6Yp, i28, keEzd6Yp);
                    sFMiYaMK94T.z3luKc(objSgXstV11);
                }
                fjjWA4N5 = (androidx.compose.runtime.FjjWA4N) objSgXstV11;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666137229);
                objSgXstV12 = sFMiYaMK94T.sgXstV();
                if (objSgXstV12 == mY3jR.eszJ2B0a()) {
                    objSgXstV12 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(SetsKt.emptySet(), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV12);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N1116 = (androidx.compose.runtime.FjjWA4N) objSgXstV12;
                sFMiYaMK94T.uYRSwDm();
                Integer numValueOf16 = Integer.valueOf(i25);
                sFMiYaMK94T.rJCQt16(1666139892);
                zMTWLV = sFMiYaMK94T.mTWLV(kph7zx6);
                objSgXstV13 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                    sFMiYaMK94T.z3luKc(objSgXstV13);
                } else {
                    objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                    sFMiYaMK94T.z3luKc(objSgXstV13);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf16, (Function2) objSgXstV13, sFMiYaMK94T, (i35 >> 27) & 14);
                Integer numValueOf17 = Integer.valueOf(i27);
                sFMiYaMK94T.rJCQt16(1666146311);
                objSgXstV14 = sFMiYaMK94T.sgXstV();
                if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                    objSgXstV14 = new AAnYcst(bcXKTU, fjjWA4N, fjjWA4N2, fjjWA4N3, null);
                    sFMiYaMK94T.z3luKc(objSgXstV14);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf17, (Function2) objSgXstV14, sFMiYaMK94T, 0);
                Integer numValueOf18 = Integer.valueOf(q1ORKN(fjjWA4N));
                sFMiYaMK94T.rJCQt16(1666154846);
                objSgXstV15 = sFMiYaMK94T.sgXstV();
                if (objSgXstV15 == mY3jR.eszJ2B0a()) {
                    objSgXstV15 = new RFQ3AA8(fjjWA4N, bcXKTU, null);
                    sFMiYaMK94T.z3luKc(objSgXstV15);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf18, (Function2) objSgXstV15, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhOZ7qYn6 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd6 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY6 = n1vNRFSd6.aXYSYCVY();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY7 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bAXYSYCVY6, mY3jR111.rjljd6i(), sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp15 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E15 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn6);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR112 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR112.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.ui.JQAVH jqavh10 = jqavh3;
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY7, mY3jR112.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp15, mY3jR112.dUI84());
                function2AXYSYCVY = mY3jR112.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E15, mY3jR112.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU7 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                strOZ7qYn2 = value.oZ7qYn();
                str = (String) yiLiUsMh(strOZ7qYn2, sFMiYaMK94T, 0);
                if (str == null) {
                    str = "";
                }
                sFMiYaMK94T.rJCQt16(89367475);
                zMTWLV2 = sFMiYaMK94T.mTWLV(strOZ7qYn2) | sFMiYaMK94T.mTWLV(str);
                objSgXstV16 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2) {
                    objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                    sFMiYaMK94T.z3luKc(objSgXstV16);
                } else {
                    objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                    sFMiYaMK94T.z3luKc(objSgXstV16);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(strOZ7qYn2, (Function2) objSgXstV16, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(89377928);
                objSgXstV17 = sFMiYaMK94T.sgXstV();
                if (objSgXstV17 == mY3jR.eszJ2B0a()) {
                    objSgXstV17 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.EY5bX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.sMxPLer(bcXKTU, fjjWA4N2, fjjWA4N3, fjjWA4N, (androidx.compose.ui.text.QLaNltKD) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV17);
                }
                function3 = (Function1) objSgXstV17;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.text.selection.RNKsLmd rNKsLmd6 = new androidx.compose.foundation.text.selection.RNKsLmd(jUYRSwDm7, androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(jUYRSwDm7, 0.1f, 0.0f, 0.0f, 0.0f, 14, null), null);
                androidx.compose.ui.text.ZTkvew3 zTkvew3Q1ORKN6 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).q1ORKN();
                if (z11) {
                    jRjljd6i = fxz8mb.XR9Xco.rjljd6i(16);
                } else {
                    jRjljd6i = fxz8mb.XR9Xco.rjljd6i(32);
                }
                androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl9 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3Q1ORKN6, 0L, jRjljd6i, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhELbhX59K7 = bcXKTU7.eLbhX59K(mY3jR2, mY3jR111.q1ORKN());
                float fEszJ2B0a6 = pGzD6265SVizei.eszJ2B0a();
                if (z11) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(5);
                } else {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(2);
                }
                androidx.compose.ui.JQAVH jqavhUYRSwDm6 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhELbhX59K7, 0.0f, fEszJ2B0a6, fQLLw0g, 0.0f, 9, null);
                sFMiYaMK94T.rJCQt16(89469376);
                objSgXstV18 = sFMiYaMK94T.sgXstV();
                if (objSgXstV18 == mY3jR.eszJ2B0a()) {
                    objSgXstV18 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Qq2TyU2J
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV18);
                }
                sFMiYaMK94T.uYRSwDm();
                String str16 = str;
                j11 = jUYRSwDm;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(currencySymbol, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUYRSwDm6, false, (Function1) objSgXstV18, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl9, sFMiYaMK94T, (i35 >> 9) & 14, 0, 65528);
                androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl6 = mY3jR111.ivfTYNl();
                sFMiYaMK94T.rJCQt16(89473185);
                objSgXstV19 = sFMiYaMK94T.sgXstV();
                if (objSgXstV19 == mY3jR.eszJ2B0a()) {
                    objSgXstV19 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.AfGFIA
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.eImdmIyv((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV19);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp6 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV19, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn9 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl6, false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp16 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E16 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp6);
                function0EszJ2B0a2 = mY3jR112.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn9, mY3jR112.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp16, mY3jR112.dUI84());
                function2AXYSYCVY2 = mY3jR112.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E16, mY3jR112.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS7 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                if (oyaOvpOs(fjjWA4N4)) {
                    str2 = strOZ7qYn2;
                    sFMiYaMK94T.rJCQt16(2063629182);
                    n84TFkA9(fjjWA4N4, true);
                    sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                    sFMiYaMK94T.rJCQt16(897859368);
                    objSgXstV20 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                        objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV20);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.gOqrBax();
                    sFMiYa2.uYRSwDm();
                } else {
                    str2 = strOZ7qYn2;
                    sFMiYaMK94T.rJCQt16(2063629182);
                    n84TFkA9(fjjWA4N4, true);
                    sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                    sFMiYaMK94T.rJCQt16(897859368);
                    objSgXstV20 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                        objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV20);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.gOqrBax();
                    sFMiYa2.uYRSwDm();
                }
                boolean z26 = z17;
                Function1 function10 = function2;
                OTtpwH.aXYSYCVY(false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1099458168, true, new GU39Hcg(rNKsLmd6, bv3FS7, lksRT6, strAXYSYCVY6, value, function10, kph7zx6, zTkvew3IvfTYNl, z10, jUYRSwDm7, onValueChange, z26, fjjWA4N1112), sFMiYa2, 54), sFMiYa2, 48, 1);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function10;
                z18 = z26;
                i29 = i25;
                jqavh4 = jqavh10;
            } else {
                if (i34 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i17 != 0) {
                    z17 = false;
                } else {
                    z17 = z16;
                }
                if (i19 != 0) {
                    i25 = 0;
                } else {
                    i25 = i10;
                }
                if (i22 != 0) {
                    sFMiYaMK94T.rJCQt16(1666065030);
                    objSgXstV21 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV21 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV21 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZKBAd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.bsO5Vo(((Boolean) obj2).booleanValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV21);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function2 = (Function1) objSgXstV21;
                } else {
                    function2 = function1;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(547742577, i35, i24, "net.one97.paytm.moneytransfer.eas_revamp.components.AmountField (AmountInput.kt:162)");
                }
                strOZ7qYn = value.oZ7qYn();
                i27 = 0;
                while (i26 < strOZ7qYn.length()) {
                    if (Character.isDigit(strOZ7qYn.charAt(i26))) {
                        i27++;
                    }
                }
                pGzD6265SVizei = sVizei(i27);
                sFMiYaMK94T.rJCQt16(1666072042);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(1.0f);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                bcXKTU = (androidx.compose.runtime.BcXKTU) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666074082);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, i14, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666076103);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("none", null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666079138);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                if (Intrinsics.areEqual(value.oZ7qYn(), "0")) {
                    sFMiYaMK94T.rJCQt16(108977726);
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(108977726);
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                }
                long jUYRSwDm8 = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0);
                String strAXYSYCVY7 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_amount_field, sFMiYaMK94T, 0);
                androidx.compose.ui.text.ZTkvew3 zTkvew3UTIfLNK6 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uTIfLNK0();
                long jAXYSYCVY19 = pGzD6265SVizei.aXYSYCVY();
                float fJdF33N19 = jdF33N(bcXKTU);
                fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY19);
                zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3UTIfLNK6, 0L, fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY19), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY19) * fJdF33N19), new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K()), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                if (z13) {
                    long jAXYSYCVY110 = pGzD6265SVizei.aXYSYCVY();
                    fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY110);
                    long jQ1ORKN8 = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY110), (float) (((double) fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY110)) * 0.66d));
                    float fJdF33N110 = jdF33N(bcXKTU);
                    fxz8mb.XR9Xco.aXYSYCVY(jQ1ORKN8);
                    jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jQ1ORKN8), fxz8mb.Jg4Z0Io9.oZ7qYn(jQ1ORKN8) * fJdF33N110);
                } else {
                    long jAXYSYCVY111 = pGzD6265SVizei.aXYSYCVY();
                    float fJdF33N111 = jdF33N(bcXKTU);
                    fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY111);
                    jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY111), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY111) * fJdF33N111);
                }
                j10 = jQ1ORKN;
                if (z13) {
                    zKBAd = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                } else {
                    zKBAd = new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K());
                }
                zKBAd2 = zKBAd;
                sFMiYaMK94T.rJCQt16(1666117569);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                    objSgXstV5 = new androidx.compose.ui.focus.LksRT6();
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV5;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666119206);
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                    objSgXstV6 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N1117 = (androidx.compose.runtime.FjjWA4N) objSgXstV6;
                sFMiYaMK94T.uYRSwDm();
                kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                sFMiYaMK94T.rJCQt16(1666125510);
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                    objSgXstV7 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                fjjWA4N4 = (androidx.compose.runtime.FjjWA4N) objSgXstV7;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666128579);
                objSgXstV8 = sFMiYaMK94T.sgXstV();
                if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                    objSgXstV8 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N1118 = (androidx.compose.runtime.FjjWA4N) objSgXstV8;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666130438);
                objSgXstV9 = sFMiYaMK94T.sgXstV();
                if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                    objSgXstV9 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV9);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N1119 = (androidx.compose.runtime.FjjWA4N) objSgXstV9;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666132419);
                objSgXstV10 = sFMiYaMK94T.sgXstV();
                if (objSgXstV10 == mY3jR.eszJ2B0a()) {
                    keEzd6Yp = null;
                    i28 = 2;
                    objSgXstV10 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(-1, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV10);
                } else {
                    keEzd6Yp = null;
                    i28 = 2;
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N11110 = (androidx.compose.runtime.FjjWA4N) objSgXstV10;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666134179);
                objSgXstV11 = sFMiYaMK94T.sgXstV();
                if (objSgXstV11 == mY3jR.eszJ2B0a()) {
                    objSgXstV11 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", keEzd6Yp, i28, keEzd6Yp);
                    sFMiYaMK94T.z3luKc(objSgXstV11);
                }
                fjjWA4N5 = (androidx.compose.runtime.FjjWA4N) objSgXstV11;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666137229);
                objSgXstV12 = sFMiYaMK94T.sgXstV();
                if (objSgXstV12 == mY3jR.eszJ2B0a()) {
                    objSgXstV12 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(SetsKt.emptySet(), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV12);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N11111 = (androidx.compose.runtime.FjjWA4N) objSgXstV12;
                sFMiYaMK94T.uYRSwDm();
                Integer numValueOf19 = Integer.valueOf(i25);
                sFMiYaMK94T.rJCQt16(1666139892);
                zMTWLV = sFMiYaMK94T.mTWLV(kph7zx6);
                objSgXstV13 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                    sFMiYaMK94T.z3luKc(objSgXstV13);
                } else {
                    objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                    sFMiYaMK94T.z3luKc(objSgXstV13);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf19, (Function2) objSgXstV13, sFMiYaMK94T, (i35 >> 27) & 14);
                Integer numValueOf110 = Integer.valueOf(i27);
                sFMiYaMK94T.rJCQt16(1666146311);
                objSgXstV14 = sFMiYaMK94T.sgXstV();
                if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                    objSgXstV14 = new AAnYcst(bcXKTU, fjjWA4N, fjjWA4N2, fjjWA4N3, null);
                    sFMiYaMK94T.z3luKc(objSgXstV14);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf110, (Function2) objSgXstV14, sFMiYaMK94T, 0);
                Integer numValueOf111 = Integer.valueOf(q1ORKN(fjjWA4N));
                sFMiYaMK94T.rJCQt16(1666154846);
                objSgXstV15 = sFMiYaMK94T.sgXstV();
                if (objSgXstV15 == mY3jR.eszJ2B0a()) {
                    objSgXstV15 = new RFQ3AA8(fjjWA4N, bcXKTU, null);
                    sFMiYaMK94T.z3luKc(objSgXstV15);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf111, (Function2) objSgXstV15, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhOZ7qYn7 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd7 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY7 = n1vNRFSd7.aXYSYCVY();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR113 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY8 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bAXYSYCVY7, mY3jR113.rjljd6i(), sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp17 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E17 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn7);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR114 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR114.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.ui.JQAVH jqavh11 = jqavh3;
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY8, mY3jR114.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp17, mY3jR114.dUI84());
                function2AXYSYCVY = mY3jR114.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E17, mY3jR114.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU8 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                strOZ7qYn2 = value.oZ7qYn();
                str = (String) yiLiUsMh(strOZ7qYn2, sFMiYaMK94T, 0);
                if (str == null) {
                    str = "";
                }
                sFMiYaMK94T.rJCQt16(89367475);
                zMTWLV2 = sFMiYaMK94T.mTWLV(strOZ7qYn2) | sFMiYaMK94T.mTWLV(str);
                objSgXstV16 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2) {
                    objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                    sFMiYaMK94T.z3luKc(objSgXstV16);
                } else {
                    objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                    sFMiYaMK94T.z3luKc(objSgXstV16);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(strOZ7qYn2, (Function2) objSgXstV16, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(89377928);
                objSgXstV17 = sFMiYaMK94T.sgXstV();
                if (objSgXstV17 == mY3jR.eszJ2B0a()) {
                    objSgXstV17 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.EY5bX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.sMxPLer(bcXKTU, fjjWA4N2, fjjWA4N3, fjjWA4N, (androidx.compose.ui.text.QLaNltKD) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV17);
                }
                function3 = (Function1) objSgXstV17;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.text.selection.RNKsLmd rNKsLmd7 = new androidx.compose.foundation.text.selection.RNKsLmd(jUYRSwDm8, androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(jUYRSwDm8, 0.1f, 0.0f, 0.0f, 0.0f, 14, null), null);
                androidx.compose.ui.text.ZTkvew3 zTkvew3Q1ORKN7 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).q1ORKN();
                if (z11) {
                    jRjljd6i = fxz8mb.XR9Xco.rjljd6i(16);
                } else {
                    jRjljd6i = fxz8mb.XR9Xco.rjljd6i(32);
                }
                androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl10 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3Q1ORKN7, 0L, jRjljd6i, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhELbhX59K8 = bcXKTU8.eLbhX59K(mY3jR2, mY3jR113.q1ORKN());
                float fEszJ2B0a7 = pGzD6265SVizei.eszJ2B0a();
                if (z11) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(5);
                } else {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(2);
                }
                androidx.compose.ui.JQAVH jqavhUYRSwDm7 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhELbhX59K8, 0.0f, fEszJ2B0a7, fQLLw0g, 0.0f, 9, null);
                sFMiYaMK94T.rJCQt16(89469376);
                objSgXstV18 = sFMiYaMK94T.sgXstV();
                if (objSgXstV18 == mY3jR.eszJ2B0a()) {
                    objSgXstV18 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Qq2TyU2J
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV18);
                }
                sFMiYaMK94T.uYRSwDm();
                String str17 = str;
                j11 = jUYRSwDm;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(currencySymbol, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUYRSwDm7, false, (Function1) objSgXstV18, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl10, sFMiYaMK94T, (i35 >> 9) & 14, 0, 65528);
                androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl7 = mY3jR113.ivfTYNl();
                sFMiYaMK94T.rJCQt16(89473185);
                objSgXstV19 = sFMiYaMK94T.sgXstV();
                if (objSgXstV19 == mY3jR.eszJ2B0a()) {
                    objSgXstV19 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.AfGFIA
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.eImdmIyv((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV19);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp7 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV19, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn10 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl7, false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp18 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E18 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp7);
                function0EszJ2B0a2 = mY3jR114.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn10, mY3jR114.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp18, mY3jR114.dUI84());
                function2AXYSYCVY2 = mY3jR114.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E18, mY3jR114.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS8 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                if (oyaOvpOs(fjjWA4N4)) {
                    str2 = strOZ7qYn2;
                    sFMiYaMK94T.rJCQt16(2063629182);
                    n84TFkA9(fjjWA4N4, true);
                    sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                    sFMiYaMK94T.rJCQt16(897859368);
                    objSgXstV20 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                        objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV20);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.gOqrBax();
                    sFMiYa2.uYRSwDm();
                } else {
                    str2 = strOZ7qYn2;
                    sFMiYaMK94T.rJCQt16(2063629182);
                    n84TFkA9(fjjWA4N4, true);
                    sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                    sFMiYaMK94T.rJCQt16(897859368);
                    objSgXstV20 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                        objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV20);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.gOqrBax();
                    sFMiYa2.uYRSwDm();
                }
                boolean z27 = z17;
                Function1 function11 = function2;
                OTtpwH.aXYSYCVY(false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1099458168, true, new GU39Hcg(rNKsLmd7, bv3FS8, lksRT6, strAXYSYCVY7, value, function11, kph7zx6, zTkvew3IvfTYNl, z10, jUYRSwDm8, onValueChange, z27, fjjWA4N1117), sFMiYa2, 54), sFMiYa2, 48, 1);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function11;
                z18 = z27;
                i29 = i25;
                jqavh4 = jqavh11;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.QChIE25g
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return O0DWnU.wtGiK9b(jqavh4, value, onValueChange, currencySymbol, z10, z11, z12, z13, z18, i29, z15, function4, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i35 |= 24576;
        if ((i13 & 32) == 0) {
            i35 |= i33;
        } else if ((i11 & 196608) == 0) {
            if (sFMiYaMK94T.rtsRj(z11)) {
                i33 = 131072;
            } else {
                i33 = 65536;
            }
            i35 |= i33;
        }
        if ((i13 & 64) == 0) {
            i35 |= i32;
        } else if ((i11 & 1572864) == 0) {
            if (sFMiYaMK94T.rtsRj(z12)) {
                i32 = 1048576;
            } else {
                i32 = 524288;
            }
            i35 |= i32;
        }
        if ((128 & i13) != 0) {
            i35 |= 12582912;
        } else if ((i11 & 12582912) == 0) {
            if (sFMiYaMK94T.rtsRj(z13)) {
                i16 = 8388608;
            } else {
                i16 = 4194304;
            }
            i35 |= i16;
        }
        i17 = i13 & 256;
        if (i17 != 0) {
            if ((i11 & 100663296) == 0) {
                z16 = z14;
                if (sFMiYaMK94T.rtsRj(z16)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i35 |= i18;
            }
            i19 = i13 & ConstantsKt.MINIMUM_BLOCK_SIZE;
            if (i19 == 0) {
                i35 |= i31;
            } else if ((i11 & 805306368) == 0) {
                if (sFMiYaMK94T.n84TFkA9(i10)) {
                    i31 = 536870912;
                } else {
                    i31 = 268435456;
                }
                i35 |= i31;
            }
            if ((1024 & i13) != 0) {
                if ((i12 & 6) == 0) {
                    i21 = i12 | (sFMiYaMK94T.rtsRj(z15) ? 4 : i14);
                } else {
                    i20 = i12;
                }
                i22 = 2048 & i13;
                if (i22 != 0) {
                    i20 |= 48;
                } else if ((i12 & 48) != 0) {
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i23 = 32;
                    } else {
                        i23 = 16;
                    }
                    i20 |= i23;
                }
                i24 = i20;
                if ((i35 & 306783379) != 306783378) {
                    if (i34 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i17 != 0) {
                        z17 = false;
                    } else {
                        z17 = z16;
                    }
                    if (i19 != 0) {
                        i25 = 0;
                    } else {
                        i25 = i10;
                    }
                    if (i22 != 0) {
                        sFMiYaMK94T.rJCQt16(1666065030);
                        objSgXstV21 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV21 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV21 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZKBAd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return O0DWnU.bsO5Vo(((Boolean) obj2).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV21);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function1) objSgXstV21;
                    } else {
                        function2 = function1;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(547742577, i35, i24, "net.one97.paytm.moneytransfer.eas_revamp.components.AmountField (AmountInput.kt:162)");
                    }
                    strOZ7qYn = value.oZ7qYn();
                    i27 = 0;
                    while (i26 < strOZ7qYn.length()) {
                        if (Character.isDigit(strOZ7qYn.charAt(i26))) {
                            i27++;
                        }
                    }
                    pGzD6265SVizei = sVizei(i27);
                    sFMiYaMK94T.rJCQt16(1666072042);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(1.0f);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    bcXKTU = (androidx.compose.runtime.BcXKTU) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666074082);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, i14, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666076103);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("none", null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666079138);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                    if (Intrinsics.areEqual(value.oZ7qYn(), "0")) {
                        sFMiYaMK94T.rJCQt16(108977726);
                        jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(108977726);
                        jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    }
                    long jUYRSwDm9 = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0);
                    String strAXYSYCVY8 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_amount_field, sFMiYaMK94T, 0);
                    androidx.compose.ui.text.ZTkvew3 zTkvew3UTIfLNK7 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uTIfLNK0();
                    long jAXYSYCVY112 = pGzD6265SVizei.aXYSYCVY();
                    float fJdF33N112 = jdF33N(bcXKTU);
                    fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY112);
                    zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3UTIfLNK7, 0L, fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY112), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY112) * fJdF33N112), new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K()), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                    if (z13) {
                        long jAXYSYCVY113 = pGzD6265SVizei.aXYSYCVY();
                        fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY113);
                        long jQ1ORKN9 = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY113), (float) (((double) fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY113)) * 0.66d));
                        float fJdF33N113 = jdF33N(bcXKTU);
                        fxz8mb.XR9Xco.aXYSYCVY(jQ1ORKN9);
                        jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jQ1ORKN9), fxz8mb.Jg4Z0Io9.oZ7qYn(jQ1ORKN9) * fJdF33N113);
                    } else {
                        long jAXYSYCVY114 = pGzD6265SVizei.aXYSYCVY();
                        float fJdF33N114 = jdF33N(bcXKTU);
                        fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY114);
                        jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY114), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY114) * fJdF33N114);
                    }
                    j10 = jQ1ORKN;
                    if (z13) {
                        zKBAd = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                    } else {
                        zKBAd = new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K());
                    }
                    zKBAd2 = zKBAd;
                    sFMiYaMK94T.rJCQt16(1666117569);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                        objSgXstV5 = new androidx.compose.ui.focus.LksRT6();
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV5;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666119206);
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                        objSgXstV6 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N11112 = (androidx.compose.runtime.FjjWA4N) objSgXstV6;
                    sFMiYaMK94T.uYRSwDm();
                    kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                    sFMiYaMK94T.rJCQt16(1666125510);
                    objSgXstV7 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                        objSgXstV7 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    }
                    fjjWA4N4 = (androidx.compose.runtime.FjjWA4N) objSgXstV7;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666128579);
                    objSgXstV8 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                        objSgXstV8 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV8);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N11113 = (androidx.compose.runtime.FjjWA4N) objSgXstV8;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666130438);
                    objSgXstV9 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                        objSgXstV9 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV9);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N11114 = (androidx.compose.runtime.FjjWA4N) objSgXstV9;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666132419);
                    objSgXstV10 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV10 == mY3jR.eszJ2B0a()) {
                        keEzd6Yp = null;
                        i28 = 2;
                        objSgXstV10 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(-1, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV10);
                    } else {
                        keEzd6Yp = null;
                        i28 = 2;
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N11115 = (androidx.compose.runtime.FjjWA4N) objSgXstV10;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666134179);
                    objSgXstV11 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV11 == mY3jR.eszJ2B0a()) {
                        objSgXstV11 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", keEzd6Yp, i28, keEzd6Yp);
                        sFMiYaMK94T.z3luKc(objSgXstV11);
                    }
                    fjjWA4N5 = (androidx.compose.runtime.FjjWA4N) objSgXstV11;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666137229);
                    objSgXstV12 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV12 == mY3jR.eszJ2B0a()) {
                        objSgXstV12 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(SetsKt.emptySet(), null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV12);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N11116 = (androidx.compose.runtime.FjjWA4N) objSgXstV12;
                    sFMiYaMK94T.uYRSwDm();
                    Integer numValueOf112 = Integer.valueOf(i25);
                    sFMiYaMK94T.rJCQt16(1666139892);
                    zMTWLV = sFMiYaMK94T.mTWLV(kph7zx6);
                    objSgXstV13 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                        sFMiYaMK94T.z3luKc(objSgXstV13);
                    } else {
                        objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                        sFMiYaMK94T.z3luKc(objSgXstV13);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf112, (Function2) objSgXstV13, sFMiYaMK94T, (i35 >> 27) & 14);
                    Integer numValueOf113 = Integer.valueOf(i27);
                    sFMiYaMK94T.rJCQt16(1666146311);
                    objSgXstV14 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                        objSgXstV14 = new AAnYcst(bcXKTU, fjjWA4N, fjjWA4N2, fjjWA4N3, null);
                        sFMiYaMK94T.z3luKc(objSgXstV14);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf113, (Function2) objSgXstV14, sFMiYaMK94T, 0);
                    Integer numValueOf114 = Integer.valueOf(q1ORKN(fjjWA4N));
                    sFMiYaMK94T.rJCQt16(1666154846);
                    objSgXstV15 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV15 == mY3jR.eszJ2B0a()) {
                        objSgXstV15 = new RFQ3AA8(fjjWA4N, bcXKTU, null);
                        sFMiYaMK94T.z3luKc(objSgXstV15);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf114, (Function2) objSgXstV15, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhOZ7qYn8 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd8 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY8 = n1vNRFSd8.aXYSYCVY();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR115 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY9 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bAXYSYCVY8, mY3jR115.rjljd6i(), sFMiYaMK94T, 54);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp19 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E19 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn8);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR116 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR116.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.ui.JQAVH jqavh12 = jqavh3;
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY9, mY3jR116.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp19, mY3jR116.dUI84());
                    function2AXYSYCVY = mY3jR116.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E19, mY3jR116.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU9 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    strOZ7qYn2 = value.oZ7qYn();
                    str = (String) yiLiUsMh(strOZ7qYn2, sFMiYaMK94T, 0);
                    if (str == null) {
                        str = "";
                    }
                    sFMiYaMK94T.rJCQt16(89367475);
                    zMTWLV2 = sFMiYaMK94T.mTWLV(strOZ7qYn2) | sFMiYaMK94T.mTWLV(str);
                    objSgXstV16 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV2) {
                        objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                        sFMiYaMK94T.z3luKc(objSgXstV16);
                    } else {
                        objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                        sFMiYaMK94T.z3luKc(objSgXstV16);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(strOZ7qYn2, (Function2) objSgXstV16, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(89377928);
                    objSgXstV17 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV17 == mY3jR.eszJ2B0a()) {
                        objSgXstV17 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.EY5bX
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.sMxPLer(bcXKTU, fjjWA4N2, fjjWA4N3, fjjWA4N, (androidx.compose.ui.text.QLaNltKD) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV17);
                    }
                    function3 = (Function1) objSgXstV17;
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.text.selection.RNKsLmd rNKsLmd8 = new androidx.compose.foundation.text.selection.RNKsLmd(jUYRSwDm9, androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(jUYRSwDm9, 0.1f, 0.0f, 0.0f, 0.0f, 14, null), null);
                    androidx.compose.ui.text.ZTkvew3 zTkvew3Q1ORKN8 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).q1ORKN();
                    if (z11) {
                        jRjljd6i = fxz8mb.XR9Xco.rjljd6i(16);
                    } else {
                        jRjljd6i = fxz8mb.XR9Xco.rjljd6i(32);
                    }
                    androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl11 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3Q1ORKN8, 0L, jRjljd6i, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                    mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhELbhX59K9 = bcXKTU9.eLbhX59K(mY3jR2, mY3jR115.q1ORKN());
                    float fEszJ2B0a8 = pGzD6265SVizei.eszJ2B0a();
                    if (z11) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(5);
                    } else {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(2);
                    }
                    androidx.compose.ui.JQAVH jqavhUYRSwDm8 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhELbhX59K9, 0.0f, fEszJ2B0a8, fQLLw0g, 0.0f, 9, null);
                    sFMiYaMK94T.rJCQt16(89469376);
                    objSgXstV18 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV18 == mY3jR.eszJ2B0a()) {
                        objSgXstV18 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Qq2TyU2J
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV18);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    String str18 = str;
                    j11 = jUYRSwDm;
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(currencySymbol, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUYRSwDm8, false, (Function1) objSgXstV18, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl11, sFMiYaMK94T, (i35 >> 9) & 14, 0, 65528);
                    androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl8 = mY3jR115.ivfTYNl();
                    sFMiYaMK94T.rJCQt16(89473185);
                    objSgXstV19 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV19 == mY3jR.eszJ2B0a()) {
                        objSgXstV19 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.AfGFIA
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.eImdmIyv((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV19);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp8 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV19, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn11 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl8, false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp110 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp8);
                    function0EszJ2B0a2 = mY3jR116.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn11, mY3jR116.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp110, mY3jR116.dUI84());
                    function2AXYSYCVY2 = mY3jR116.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E110, mY3jR116.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS9 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    if (oyaOvpOs(fjjWA4N4)) {
                        str2 = strOZ7qYn2;
                        sFMiYaMK94T.rJCQt16(2063629182);
                        n84TFkA9(fjjWA4N4, true);
                        sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                        sFMiYaMK94T.rJCQt16(897859368);
                        objSgXstV20 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                            objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV20);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.gOqrBax();
                        sFMiYa2.uYRSwDm();
                    } else {
                        str2 = strOZ7qYn2;
                        sFMiYaMK94T.rJCQt16(2063629182);
                        n84TFkA9(fjjWA4N4, true);
                        sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                        sFMiYaMK94T.rJCQt16(897859368);
                        objSgXstV20 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                            objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV20);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.gOqrBax();
                        sFMiYa2.uYRSwDm();
                    }
                    boolean z28 = z17;
                    Function1 function12 = function2;
                    OTtpwH.aXYSYCVY(false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1099458168, true, new GU39Hcg(rNKsLmd8, bv3FS9, lksRT6, strAXYSYCVY8, value, function12, kph7zx6, zTkvew3IvfTYNl, z10, jUYRSwDm9, onValueChange, z28, fjjWA4N11112), sFMiYa2, 54), sFMiYa2, 48, 1);
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function12;
                    z18 = z28;
                    i29 = i25;
                    jqavh4 = jqavh12;
                } else {
                    if (i34 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i17 != 0) {
                        z17 = false;
                    } else {
                        z17 = z16;
                    }
                    if (i19 != 0) {
                        i25 = 0;
                    } else {
                        i25 = i10;
                    }
                    if (i22 != 0) {
                        sFMiYaMK94T.rJCQt16(1666065030);
                        objSgXstV21 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV21 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV21 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZKBAd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return O0DWnU.bsO5Vo(((Boolean) obj2).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV21);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function1) objSgXstV21;
                    } else {
                        function2 = function1;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(547742577, i35, i24, "net.one97.paytm.moneytransfer.eas_revamp.components.AmountField (AmountInput.kt:162)");
                    }
                    strOZ7qYn = value.oZ7qYn();
                    i27 = 0;
                    while (i26 < strOZ7qYn.length()) {
                        if (Character.isDigit(strOZ7qYn.charAt(i26))) {
                            i27++;
                        }
                    }
                    pGzD6265SVizei = sVizei(i27);
                    sFMiYaMK94T.rJCQt16(1666072042);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(1.0f);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    bcXKTU = (androidx.compose.runtime.BcXKTU) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666074082);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, i14, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666076103);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("none", null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666079138);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                    if (Intrinsics.areEqual(value.oZ7qYn(), "0")) {
                        sFMiYaMK94T.rJCQt16(108977726);
                        jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(108977726);
                        jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    }
                    long jUYRSwDm10 = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0);
                    String strAXYSYCVY9 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_amount_field, sFMiYaMK94T, 0);
                    androidx.compose.ui.text.ZTkvew3 zTkvew3UTIfLNK8 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uTIfLNK0();
                    long jAXYSYCVY115 = pGzD6265SVizei.aXYSYCVY();
                    float fJdF33N115 = jdF33N(bcXKTU);
                    fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY115);
                    zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3UTIfLNK8, 0L, fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY115), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY115) * fJdF33N115), new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K()), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                    if (z13) {
                        long jAXYSYCVY116 = pGzD6265SVizei.aXYSYCVY();
                        fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY116);
                        long jQ1ORKN10 = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY116), (float) (((double) fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY116)) * 0.66d));
                        float fJdF33N116 = jdF33N(bcXKTU);
                        fxz8mb.XR9Xco.aXYSYCVY(jQ1ORKN10);
                        jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jQ1ORKN10), fxz8mb.Jg4Z0Io9.oZ7qYn(jQ1ORKN10) * fJdF33N116);
                    } else {
                        long jAXYSYCVY117 = pGzD6265SVizei.aXYSYCVY();
                        float fJdF33N117 = jdF33N(bcXKTU);
                        fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY117);
                        jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY117), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY117) * fJdF33N117);
                    }
                    j10 = jQ1ORKN;
                    if (z13) {
                        zKBAd = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                    } else {
                        zKBAd = new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K());
                    }
                    zKBAd2 = zKBAd;
                    sFMiYaMK94T.rJCQt16(1666117569);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                        objSgXstV5 = new androidx.compose.ui.focus.LksRT6();
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV5;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666119206);
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                        objSgXstV6 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N11117 = (androidx.compose.runtime.FjjWA4N) objSgXstV6;
                    sFMiYaMK94T.uYRSwDm();
                    kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                    sFMiYaMK94T.rJCQt16(1666125510);
                    objSgXstV7 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                        objSgXstV7 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    }
                    fjjWA4N4 = (androidx.compose.runtime.FjjWA4N) objSgXstV7;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666128579);
                    objSgXstV8 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                        objSgXstV8 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV8);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N11118 = (androidx.compose.runtime.FjjWA4N) objSgXstV8;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666130438);
                    objSgXstV9 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                        objSgXstV9 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV9);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N11119 = (androidx.compose.runtime.FjjWA4N) objSgXstV9;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666132419);
                    objSgXstV10 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV10 == mY3jR.eszJ2B0a()) {
                        keEzd6Yp = null;
                        i28 = 2;
                        objSgXstV10 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(-1, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV10);
                    } else {
                        keEzd6Yp = null;
                        i28 = 2;
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N111110 = (androidx.compose.runtime.FjjWA4N) objSgXstV10;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666134179);
                    objSgXstV11 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV11 == mY3jR.eszJ2B0a()) {
                        objSgXstV11 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", keEzd6Yp, i28, keEzd6Yp);
                        sFMiYaMK94T.z3luKc(objSgXstV11);
                    }
                    fjjWA4N5 = (androidx.compose.runtime.FjjWA4N) objSgXstV11;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1666137229);
                    objSgXstV12 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV12 == mY3jR.eszJ2B0a()) {
                        objSgXstV12 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(SetsKt.emptySet(), null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV12);
                    }
                    androidx.compose.runtime.FjjWA4N fjjWA4N111111 = (androidx.compose.runtime.FjjWA4N) objSgXstV12;
                    sFMiYaMK94T.uYRSwDm();
                    Integer numValueOf115 = Integer.valueOf(i25);
                    sFMiYaMK94T.rJCQt16(1666139892);
                    zMTWLV = sFMiYaMK94T.mTWLV(kph7zx6);
                    objSgXstV13 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                        sFMiYaMK94T.z3luKc(objSgXstV13);
                    } else {
                        objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                        sFMiYaMK94T.z3luKc(objSgXstV13);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf115, (Function2) objSgXstV13, sFMiYaMK94T, (i35 >> 27) & 14);
                    Integer numValueOf116 = Integer.valueOf(i27);
                    sFMiYaMK94T.rJCQt16(1666146311);
                    objSgXstV14 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                        objSgXstV14 = new AAnYcst(bcXKTU, fjjWA4N, fjjWA4N2, fjjWA4N3, null);
                        sFMiYaMK94T.z3luKc(objSgXstV14);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf116, (Function2) objSgXstV14, sFMiYaMK94T, 0);
                    Integer numValueOf117 = Integer.valueOf(q1ORKN(fjjWA4N));
                    sFMiYaMK94T.rJCQt16(1666154846);
                    objSgXstV15 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV15 == mY3jR.eszJ2B0a()) {
                        objSgXstV15 = new RFQ3AA8(fjjWA4N, bcXKTU, null);
                        sFMiYaMK94T.z3luKc(objSgXstV15);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf117, (Function2) objSgXstV15, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhOZ7qYn9 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd9 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY9 = n1vNRFSd9.aXYSYCVY();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR117 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY10 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bAXYSYCVY9, mY3jR117.rjljd6i(), sFMiYaMK94T, 54);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn9);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR118 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR118.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.ui.JQAVH jqavh13 = jqavh3;
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY10, mY3jR118.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111, mY3jR118.dUI84());
                    function2AXYSYCVY = mY3jR118.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111, mY3jR118.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU10 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    strOZ7qYn2 = value.oZ7qYn();
                    str = (String) yiLiUsMh(strOZ7qYn2, sFMiYaMK94T, 0);
                    if (str == null) {
                        str = "";
                    }
                    sFMiYaMK94T.rJCQt16(89367475);
                    zMTWLV2 = sFMiYaMK94T.mTWLV(strOZ7qYn2) | sFMiYaMK94T.mTWLV(str);
                    objSgXstV16 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV2) {
                        objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                        sFMiYaMK94T.z3luKc(objSgXstV16);
                    } else {
                        objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                        sFMiYaMK94T.z3luKc(objSgXstV16);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(strOZ7qYn2, (Function2) objSgXstV16, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(89377928);
                    objSgXstV17 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV17 == mY3jR.eszJ2B0a()) {
                        objSgXstV17 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.EY5bX
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.sMxPLer(bcXKTU, fjjWA4N2, fjjWA4N3, fjjWA4N, (androidx.compose.ui.text.QLaNltKD) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV17);
                    }
                    function3 = (Function1) objSgXstV17;
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.text.selection.RNKsLmd rNKsLmd9 = new androidx.compose.foundation.text.selection.RNKsLmd(jUYRSwDm10, androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(jUYRSwDm10, 0.1f, 0.0f, 0.0f, 0.0f, 14, null), null);
                    androidx.compose.ui.text.ZTkvew3 zTkvew3Q1ORKN9 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).q1ORKN();
                    if (z11) {
                        jRjljd6i = fxz8mb.XR9Xco.rjljd6i(16);
                    } else {
                        jRjljd6i = fxz8mb.XR9Xco.rjljd6i(32);
                    }
                    androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl12 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3Q1ORKN9, 0L, jRjljd6i, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                    mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhELbhX59K10 = bcXKTU10.eLbhX59K(mY3jR2, mY3jR117.q1ORKN());
                    float fEszJ2B0a9 = pGzD6265SVizei.eszJ2B0a();
                    if (z11) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(5);
                    } else {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(2);
                    }
                    androidx.compose.ui.JQAVH jqavhUYRSwDm9 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhELbhX59K10, 0.0f, fEszJ2B0a9, fQLLw0g, 0.0f, 9, null);
                    sFMiYaMK94T.rJCQt16(89469376);
                    objSgXstV18 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV18 == mY3jR.eszJ2B0a()) {
                        objSgXstV18 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Qq2TyU2J
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV18);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    String str19 = str;
                    j11 = jUYRSwDm;
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(currencySymbol, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUYRSwDm9, false, (Function1) objSgXstV18, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl12, sFMiYaMK94T, (i35 >> 9) & 14, 0, 65528);
                    androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl9 = mY3jR117.ivfTYNl();
                    sFMiYaMK94T.rJCQt16(89473185);
                    objSgXstV19 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV19 == mY3jR.eszJ2B0a()) {
                        objSgXstV19 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.AfGFIA
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.eImdmIyv((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV19);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp9 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV19, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn12 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl9, false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp112 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp9);
                    function0EszJ2B0a2 = mY3jR118.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn12, mY3jR118.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp112, mY3jR118.dUI84());
                    function2AXYSYCVY2 = mY3jR118.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E112, mY3jR118.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS10 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    if (oyaOvpOs(fjjWA4N4)) {
                        str2 = strOZ7qYn2;
                        sFMiYaMK94T.rJCQt16(2063629182);
                        n84TFkA9(fjjWA4N4, true);
                        sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                        sFMiYaMK94T.rJCQt16(897859368);
                        objSgXstV20 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                            objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV20);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.gOqrBax();
                        sFMiYa2.uYRSwDm();
                    } else {
                        str2 = strOZ7qYn2;
                        sFMiYaMK94T.rJCQt16(2063629182);
                        n84TFkA9(fjjWA4N4, true);
                        sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                        sFMiYaMK94T.rJCQt16(897859368);
                        objSgXstV20 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                            objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV20);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.gOqrBax();
                        sFMiYa2.uYRSwDm();
                    }
                    boolean z29 = z17;
                    Function1 function13 = function2;
                    OTtpwH.aXYSYCVY(false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1099458168, true, new GU39Hcg(rNKsLmd9, bv3FS10, lksRT6, strAXYSYCVY9, value, function13, kph7zx6, zTkvew3IvfTYNl, z10, jUYRSwDm10, onValueChange, z29, fjjWA4N11117), sFMiYa2, 54), sFMiYa2, 48, 1);
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function13;
                    z18 = z29;
                    i29 = i25;
                    jqavh4 = jqavh13;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.QChIE25g
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return O0DWnU.wtGiK9b(jqavh4, value, onValueChange, currencySymbol, z10, z11, z12, z13, z18, i29, z15, function4, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i21 = i12 | 6;
            i20 = i21;
            i22 = 2048 & i13;
            if (i22 != 0) {
                i20 |= 48;
            } else if ((i12 & 48) != 0) {
                if (sFMiYaMK94T.aNB31q(function1)) {
                    i23 = 32;
                } else {
                    i23 = 16;
                }
                i20 |= i23;
            }
            i24 = i20;
            if ((i35 & 306783379) != 306783378) {
                if (i34 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i17 != 0) {
                    z17 = false;
                } else {
                    z17 = z16;
                }
                if (i19 != 0) {
                    i25 = 0;
                } else {
                    i25 = i10;
                }
                if (i22 != 0) {
                    sFMiYaMK94T.rJCQt16(1666065030);
                    objSgXstV21 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV21 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV21 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZKBAd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.bsO5Vo(((Boolean) obj2).booleanValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV21);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function2 = (Function1) objSgXstV21;
                } else {
                    function2 = function1;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(547742577, i35, i24, "net.one97.paytm.moneytransfer.eas_revamp.components.AmountField (AmountInput.kt:162)");
                }
                strOZ7qYn = value.oZ7qYn();
                i27 = 0;
                while (i26 < strOZ7qYn.length()) {
                    if (Character.isDigit(strOZ7qYn.charAt(i26))) {
                        i27++;
                    }
                }
                pGzD6265SVizei = sVizei(i27);
                sFMiYaMK94T.rJCQt16(1666072042);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(1.0f);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                bcXKTU = (androidx.compose.runtime.BcXKTU) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666074082);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, i14, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666076103);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("none", null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666079138);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                if (Intrinsics.areEqual(value.oZ7qYn(), "0")) {
                    sFMiYaMK94T.rJCQt16(108977726);
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(108977726);
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                }
                long jUYRSwDm11 = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0);
                String strAXYSYCVY10 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_amount_field, sFMiYaMK94T, 0);
                androidx.compose.ui.text.ZTkvew3 zTkvew3UTIfLNK9 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uTIfLNK0();
                long jAXYSYCVY118 = pGzD6265SVizei.aXYSYCVY();
                float fJdF33N118 = jdF33N(bcXKTU);
                fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY118);
                zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3UTIfLNK9, 0L, fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY118), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY118) * fJdF33N118), new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K()), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                if (z13) {
                    long jAXYSYCVY119 = pGzD6265SVizei.aXYSYCVY();
                    fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY119);
                    long jQ1ORKN11 = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY119), (float) (((double) fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY119)) * 0.66d));
                    float fJdF33N119 = jdF33N(bcXKTU);
                    fxz8mb.XR9Xco.aXYSYCVY(jQ1ORKN11);
                    jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jQ1ORKN11), fxz8mb.Jg4Z0Io9.oZ7qYn(jQ1ORKN11) * fJdF33N119);
                } else {
                    long jAXYSYCVY1110 = pGzD6265SVizei.aXYSYCVY();
                    float fJdF33N1110 = jdF33N(bcXKTU);
                    fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY1110);
                    jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY1110), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY1110) * fJdF33N1110);
                }
                j10 = jQ1ORKN;
                if (z13) {
                    zKBAd = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                } else {
                    zKBAd = new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K());
                }
                zKBAd2 = zKBAd;
                sFMiYaMK94T.rJCQt16(1666117569);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                    objSgXstV5 = new androidx.compose.ui.focus.LksRT6();
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV5;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666119206);
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                    objSgXstV6 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N111112 = (androidx.compose.runtime.FjjWA4N) objSgXstV6;
                sFMiYaMK94T.uYRSwDm();
                kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                sFMiYaMK94T.rJCQt16(1666125510);
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                    objSgXstV7 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                fjjWA4N4 = (androidx.compose.runtime.FjjWA4N) objSgXstV7;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666128579);
                objSgXstV8 = sFMiYaMK94T.sgXstV();
                if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                    objSgXstV8 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N111113 = (androidx.compose.runtime.FjjWA4N) objSgXstV8;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666130438);
                objSgXstV9 = sFMiYaMK94T.sgXstV();
                if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                    objSgXstV9 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV9);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N111114 = (androidx.compose.runtime.FjjWA4N) objSgXstV9;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666132419);
                objSgXstV10 = sFMiYaMK94T.sgXstV();
                if (objSgXstV10 == mY3jR.eszJ2B0a()) {
                    keEzd6Yp = null;
                    i28 = 2;
                    objSgXstV10 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(-1, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV10);
                } else {
                    keEzd6Yp = null;
                    i28 = 2;
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N111115 = (androidx.compose.runtime.FjjWA4N) objSgXstV10;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666134179);
                objSgXstV11 = sFMiYaMK94T.sgXstV();
                if (objSgXstV11 == mY3jR.eszJ2B0a()) {
                    objSgXstV11 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", keEzd6Yp, i28, keEzd6Yp);
                    sFMiYaMK94T.z3luKc(objSgXstV11);
                }
                fjjWA4N5 = (androidx.compose.runtime.FjjWA4N) objSgXstV11;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666137229);
                objSgXstV12 = sFMiYaMK94T.sgXstV();
                if (objSgXstV12 == mY3jR.eszJ2B0a()) {
                    objSgXstV12 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(SetsKt.emptySet(), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV12);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N111116 = (androidx.compose.runtime.FjjWA4N) objSgXstV12;
                sFMiYaMK94T.uYRSwDm();
                Integer numValueOf118 = Integer.valueOf(i25);
                sFMiYaMK94T.rJCQt16(1666139892);
                zMTWLV = sFMiYaMK94T.mTWLV(kph7zx6);
                objSgXstV13 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                    sFMiYaMK94T.z3luKc(objSgXstV13);
                } else {
                    objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                    sFMiYaMK94T.z3luKc(objSgXstV13);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf118, (Function2) objSgXstV13, sFMiYaMK94T, (i35 >> 27) & 14);
                Integer numValueOf119 = Integer.valueOf(i27);
                sFMiYaMK94T.rJCQt16(1666146311);
                objSgXstV14 = sFMiYaMK94T.sgXstV();
                if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                    objSgXstV14 = new AAnYcst(bcXKTU, fjjWA4N, fjjWA4N2, fjjWA4N3, null);
                    sFMiYaMK94T.z3luKc(objSgXstV14);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf119, (Function2) objSgXstV14, sFMiYaMK94T, 0);
                Integer numValueOf1110 = Integer.valueOf(q1ORKN(fjjWA4N));
                sFMiYaMK94T.rJCQt16(1666154846);
                objSgXstV15 = sFMiYaMK94T.sgXstV();
                if (objSgXstV15 == mY3jR.eszJ2B0a()) {
                    objSgXstV15 = new RFQ3AA8(fjjWA4N, bcXKTU, null);
                    sFMiYaMK94T.z3luKc(objSgXstV15);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf1110, (Function2) objSgXstV15, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhOZ7qYn10 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd10 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY10 = n1vNRFSd10.aXYSYCVY();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR119 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY11 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bAXYSYCVY10, mY3jR119.rjljd6i(), sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp113 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E113 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn10);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1110 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR1110.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.ui.JQAVH jqavh14 = jqavh3;
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY11, mY3jR1110.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp113, mY3jR1110.dUI84());
                function2AXYSYCVY = mY3jR1110.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E113, mY3jR1110.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU11 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                strOZ7qYn2 = value.oZ7qYn();
                str = (String) yiLiUsMh(strOZ7qYn2, sFMiYaMK94T, 0);
                if (str == null) {
                    str = "";
                }
                sFMiYaMK94T.rJCQt16(89367475);
                zMTWLV2 = sFMiYaMK94T.mTWLV(strOZ7qYn2) | sFMiYaMK94T.mTWLV(str);
                objSgXstV16 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2) {
                    objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                    sFMiYaMK94T.z3luKc(objSgXstV16);
                } else {
                    objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                    sFMiYaMK94T.z3luKc(objSgXstV16);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(strOZ7qYn2, (Function2) objSgXstV16, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(89377928);
                objSgXstV17 = sFMiYaMK94T.sgXstV();
                if (objSgXstV17 == mY3jR.eszJ2B0a()) {
                    objSgXstV17 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.EY5bX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.sMxPLer(bcXKTU, fjjWA4N2, fjjWA4N3, fjjWA4N, (androidx.compose.ui.text.QLaNltKD) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV17);
                }
                function3 = (Function1) objSgXstV17;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.text.selection.RNKsLmd rNKsLmd10 = new androidx.compose.foundation.text.selection.RNKsLmd(jUYRSwDm11, androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(jUYRSwDm11, 0.1f, 0.0f, 0.0f, 0.0f, 14, null), null);
                androidx.compose.ui.text.ZTkvew3 zTkvew3Q1ORKN10 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).q1ORKN();
                if (z11) {
                    jRjljd6i = fxz8mb.XR9Xco.rjljd6i(16);
                } else {
                    jRjljd6i = fxz8mb.XR9Xco.rjljd6i(32);
                }
                androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl13 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3Q1ORKN10, 0L, jRjljd6i, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhELbhX59K11 = bcXKTU11.eLbhX59K(mY3jR2, mY3jR119.q1ORKN());
                float fEszJ2B0a10 = pGzD6265SVizei.eszJ2B0a();
                if (z11) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(5);
                } else {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(2);
                }
                androidx.compose.ui.JQAVH jqavhUYRSwDm10 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhELbhX59K11, 0.0f, fEszJ2B0a10, fQLLw0g, 0.0f, 9, null);
                sFMiYaMK94T.rJCQt16(89469376);
                objSgXstV18 = sFMiYaMK94T.sgXstV();
                if (objSgXstV18 == mY3jR.eszJ2B0a()) {
                    objSgXstV18 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Qq2TyU2J
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV18);
                }
                sFMiYaMK94T.uYRSwDm();
                String str110 = str;
                j11 = jUYRSwDm;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(currencySymbol, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUYRSwDm10, false, (Function1) objSgXstV18, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl13, sFMiYaMK94T, (i35 >> 9) & 14, 0, 65528);
                androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl10 = mY3jR119.ivfTYNl();
                sFMiYaMK94T.rJCQt16(89473185);
                objSgXstV19 = sFMiYaMK94T.sgXstV();
                if (objSgXstV19 == mY3jR.eszJ2B0a()) {
                    objSgXstV19 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.AfGFIA
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.eImdmIyv((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV19);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp10 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV19, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn13 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl10, false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp114 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp10);
                function0EszJ2B0a2 = mY3jR1110.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn13, mY3jR1110.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp114, mY3jR1110.dUI84());
                function2AXYSYCVY2 = mY3jR1110.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E114, mY3jR1110.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS11 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                if (oyaOvpOs(fjjWA4N4)) {
                    str2 = strOZ7qYn2;
                    sFMiYaMK94T.rJCQt16(2063629182);
                    n84TFkA9(fjjWA4N4, true);
                    sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                    sFMiYaMK94T.rJCQt16(897859368);
                    objSgXstV20 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                        objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV20);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.gOqrBax();
                    sFMiYa2.uYRSwDm();
                } else {
                    str2 = strOZ7qYn2;
                    sFMiYaMK94T.rJCQt16(2063629182);
                    n84TFkA9(fjjWA4N4, true);
                    sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                    sFMiYaMK94T.rJCQt16(897859368);
                    objSgXstV20 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                        objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV20);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.gOqrBax();
                    sFMiYa2.uYRSwDm();
                }
                boolean z210 = z17;
                Function1 function14 = function2;
                OTtpwH.aXYSYCVY(false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1099458168, true, new GU39Hcg(rNKsLmd10, bv3FS11, lksRT6, strAXYSYCVY10, value, function14, kph7zx6, zTkvew3IvfTYNl, z10, jUYRSwDm11, onValueChange, z210, fjjWA4N111112), sFMiYa2, 54), sFMiYa2, 48, 1);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function14;
                z18 = z210;
                i29 = i25;
                jqavh4 = jqavh14;
            } else {
                if (i34 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i17 != 0) {
                    z17 = false;
                } else {
                    z17 = z16;
                }
                if (i19 != 0) {
                    i25 = 0;
                } else {
                    i25 = i10;
                }
                if (i22 != 0) {
                    sFMiYaMK94T.rJCQt16(1666065030);
                    objSgXstV21 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV21 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV21 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZKBAd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.bsO5Vo(((Boolean) obj2).booleanValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV21);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function2 = (Function1) objSgXstV21;
                } else {
                    function2 = function1;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(547742577, i35, i24, "net.one97.paytm.moneytransfer.eas_revamp.components.AmountField (AmountInput.kt:162)");
                }
                strOZ7qYn = value.oZ7qYn();
                i27 = 0;
                while (i26 < strOZ7qYn.length()) {
                    if (Character.isDigit(strOZ7qYn.charAt(i26))) {
                        i27++;
                    }
                }
                pGzD6265SVizei = sVizei(i27);
                sFMiYaMK94T.rJCQt16(1666072042);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(1.0f);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                bcXKTU = (androidx.compose.runtime.BcXKTU) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666074082);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, i14, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666076103);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("none", null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666079138);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                if (Intrinsics.areEqual(value.oZ7qYn(), "0")) {
                    sFMiYaMK94T.rJCQt16(108977726);
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(108977726);
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                }
                long jUYRSwDm12 = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0);
                String strAXYSYCVY11 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_amount_field, sFMiYaMK94T, 0);
                androidx.compose.ui.text.ZTkvew3 zTkvew3UTIfLNK10 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uTIfLNK0();
                long jAXYSYCVY1111 = pGzD6265SVizei.aXYSYCVY();
                float fJdF33N1111 = jdF33N(bcXKTU);
                fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY1111);
                zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3UTIfLNK10, 0L, fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY1111), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY1111) * fJdF33N1111), new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K()), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                if (z13) {
                    long jAXYSYCVY1112 = pGzD6265SVizei.aXYSYCVY();
                    fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY1112);
                    long jQ1ORKN12 = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY1112), (float) (((double) fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY1112)) * 0.66d));
                    float fJdF33N1112 = jdF33N(bcXKTU);
                    fxz8mb.XR9Xco.aXYSYCVY(jQ1ORKN12);
                    jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jQ1ORKN12), fxz8mb.Jg4Z0Io9.oZ7qYn(jQ1ORKN12) * fJdF33N1112);
                } else {
                    long jAXYSYCVY1113 = pGzD6265SVizei.aXYSYCVY();
                    float fJdF33N1113 = jdF33N(bcXKTU);
                    fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY1113);
                    jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY1113), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY1113) * fJdF33N1113);
                }
                j10 = jQ1ORKN;
                if (z13) {
                    zKBAd = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                } else {
                    zKBAd = new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K());
                }
                zKBAd2 = zKBAd;
                sFMiYaMK94T.rJCQt16(1666117569);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                    objSgXstV5 = new androidx.compose.ui.focus.LksRT6();
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV5;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666119206);
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                    objSgXstV6 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N111117 = (androidx.compose.runtime.FjjWA4N) objSgXstV6;
                sFMiYaMK94T.uYRSwDm();
                kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                sFMiYaMK94T.rJCQt16(1666125510);
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                    objSgXstV7 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                fjjWA4N4 = (androidx.compose.runtime.FjjWA4N) objSgXstV7;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666128579);
                objSgXstV8 = sFMiYaMK94T.sgXstV();
                if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                    objSgXstV8 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N111118 = (androidx.compose.runtime.FjjWA4N) objSgXstV8;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666130438);
                objSgXstV9 = sFMiYaMK94T.sgXstV();
                if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                    objSgXstV9 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV9);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N111119 = (androidx.compose.runtime.FjjWA4N) objSgXstV9;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666132419);
                objSgXstV10 = sFMiYaMK94T.sgXstV();
                if (objSgXstV10 == mY3jR.eszJ2B0a()) {
                    keEzd6Yp = null;
                    i28 = 2;
                    objSgXstV10 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(-1, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV10);
                } else {
                    keEzd6Yp = null;
                    i28 = 2;
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N1111110 = (androidx.compose.runtime.FjjWA4N) objSgXstV10;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666134179);
                objSgXstV11 = sFMiYaMK94T.sgXstV();
                if (objSgXstV11 == mY3jR.eszJ2B0a()) {
                    objSgXstV11 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", keEzd6Yp, i28, keEzd6Yp);
                    sFMiYaMK94T.z3luKc(objSgXstV11);
                }
                fjjWA4N5 = (androidx.compose.runtime.FjjWA4N) objSgXstV11;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666137229);
                objSgXstV12 = sFMiYaMK94T.sgXstV();
                if (objSgXstV12 == mY3jR.eszJ2B0a()) {
                    objSgXstV12 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(SetsKt.emptySet(), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV12);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N1111111 = (androidx.compose.runtime.FjjWA4N) objSgXstV12;
                sFMiYaMK94T.uYRSwDm();
                Integer numValueOf1111 = Integer.valueOf(i25);
                sFMiYaMK94T.rJCQt16(1666139892);
                zMTWLV = sFMiYaMK94T.mTWLV(kph7zx6);
                objSgXstV13 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                    sFMiYaMK94T.z3luKc(objSgXstV13);
                } else {
                    objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                    sFMiYaMK94T.z3luKc(objSgXstV13);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf1111, (Function2) objSgXstV13, sFMiYaMK94T, (i35 >> 27) & 14);
                Integer numValueOf1112 = Integer.valueOf(i27);
                sFMiYaMK94T.rJCQt16(1666146311);
                objSgXstV14 = sFMiYaMK94T.sgXstV();
                if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                    objSgXstV14 = new AAnYcst(bcXKTU, fjjWA4N, fjjWA4N2, fjjWA4N3, null);
                    sFMiYaMK94T.z3luKc(objSgXstV14);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf1112, (Function2) objSgXstV14, sFMiYaMK94T, 0);
                Integer numValueOf1113 = Integer.valueOf(q1ORKN(fjjWA4N));
                sFMiYaMK94T.rJCQt16(1666154846);
                objSgXstV15 = sFMiYaMK94T.sgXstV();
                if (objSgXstV15 == mY3jR.eszJ2B0a()) {
                    objSgXstV15 = new RFQ3AA8(fjjWA4N, bcXKTU, null);
                    sFMiYaMK94T.z3luKc(objSgXstV15);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf1113, (Function2) objSgXstV15, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhOZ7qYn11 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd11 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY11 = n1vNRFSd11.aXYSYCVY();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1111 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY12 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bAXYSYCVY11, mY3jR1111.rjljd6i(), sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp115 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn11);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1112 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR1112.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.ui.JQAVH jqavh15 = jqavh3;
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY12, mY3jR1112.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp115, mY3jR1112.dUI84());
                function2AXYSYCVY = mY3jR1112.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E115, mY3jR1112.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU12 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                strOZ7qYn2 = value.oZ7qYn();
                str = (String) yiLiUsMh(strOZ7qYn2, sFMiYaMK94T, 0);
                if (str == null) {
                    str = "";
                }
                sFMiYaMK94T.rJCQt16(89367475);
                zMTWLV2 = sFMiYaMK94T.mTWLV(strOZ7qYn2) | sFMiYaMK94T.mTWLV(str);
                objSgXstV16 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2) {
                    objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                    sFMiYaMK94T.z3luKc(objSgXstV16);
                } else {
                    objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                    sFMiYaMK94T.z3luKc(objSgXstV16);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(strOZ7qYn2, (Function2) objSgXstV16, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(89377928);
                objSgXstV17 = sFMiYaMK94T.sgXstV();
                if (objSgXstV17 == mY3jR.eszJ2B0a()) {
                    objSgXstV17 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.EY5bX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.sMxPLer(bcXKTU, fjjWA4N2, fjjWA4N3, fjjWA4N, (androidx.compose.ui.text.QLaNltKD) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV17);
                }
                function3 = (Function1) objSgXstV17;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.text.selection.RNKsLmd rNKsLmd11 = new androidx.compose.foundation.text.selection.RNKsLmd(jUYRSwDm12, androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(jUYRSwDm12, 0.1f, 0.0f, 0.0f, 0.0f, 14, null), null);
                androidx.compose.ui.text.ZTkvew3 zTkvew3Q1ORKN11 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).q1ORKN();
                if (z11) {
                    jRjljd6i = fxz8mb.XR9Xco.rjljd6i(16);
                } else {
                    jRjljd6i = fxz8mb.XR9Xco.rjljd6i(32);
                }
                androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl14 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3Q1ORKN11, 0L, jRjljd6i, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhELbhX59K12 = bcXKTU12.eLbhX59K(mY3jR2, mY3jR1111.q1ORKN());
                float fEszJ2B0a11 = pGzD6265SVizei.eszJ2B0a();
                if (z11) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(5);
                } else {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(2);
                }
                androidx.compose.ui.JQAVH jqavhUYRSwDm11 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhELbhX59K12, 0.0f, fEszJ2B0a11, fQLLw0g, 0.0f, 9, null);
                sFMiYaMK94T.rJCQt16(89469376);
                objSgXstV18 = sFMiYaMK94T.sgXstV();
                if (objSgXstV18 == mY3jR.eszJ2B0a()) {
                    objSgXstV18 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Qq2TyU2J
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV18);
                }
                sFMiYaMK94T.uYRSwDm();
                String str111 = str;
                j11 = jUYRSwDm;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(currencySymbol, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUYRSwDm11, false, (Function1) objSgXstV18, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl14, sFMiYaMK94T, (i35 >> 9) & 14, 0, 65528);
                androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl11 = mY3jR1111.ivfTYNl();
                sFMiYaMK94T.rJCQt16(89473185);
                objSgXstV19 = sFMiYaMK94T.sgXstV();
                if (objSgXstV19 == mY3jR.eszJ2B0a()) {
                    objSgXstV19 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.AfGFIA
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.eImdmIyv((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV19);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp11 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV19, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn14 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl11, false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp116 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp11);
                function0EszJ2B0a2 = mY3jR1112.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn14, mY3jR1112.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp116, mY3jR1112.dUI84());
                function2AXYSYCVY2 = mY3jR1112.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E116, mY3jR1112.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS12 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                if (oyaOvpOs(fjjWA4N4)) {
                    str2 = strOZ7qYn2;
                    sFMiYaMK94T.rJCQt16(2063629182);
                    n84TFkA9(fjjWA4N4, true);
                    sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                    sFMiYaMK94T.rJCQt16(897859368);
                    objSgXstV20 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                        objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV20);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.gOqrBax();
                    sFMiYa2.uYRSwDm();
                } else {
                    str2 = strOZ7qYn2;
                    sFMiYaMK94T.rJCQt16(2063629182);
                    n84TFkA9(fjjWA4N4, true);
                    sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                    sFMiYaMK94T.rJCQt16(897859368);
                    objSgXstV20 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                        objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV20);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.gOqrBax();
                    sFMiYa2.uYRSwDm();
                }
                boolean z211 = z17;
                Function1 function15 = function2;
                OTtpwH.aXYSYCVY(false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1099458168, true, new GU39Hcg(rNKsLmd11, bv3FS12, lksRT6, strAXYSYCVY11, value, function15, kph7zx6, zTkvew3IvfTYNl, z10, jUYRSwDm12, onValueChange, z211, fjjWA4N111117), sFMiYa2, 54), sFMiYa2, 48, 1);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function15;
                z18 = z211;
                i29 = i25;
                jqavh4 = jqavh15;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.QChIE25g
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return O0DWnU.wtGiK9b(jqavh4, value, onValueChange, currencySymbol, z10, z11, z12, z13, z18, i29, z15, function4, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i35 |= 100663296;
        z16 = z14;
        i19 = i13 & ConstantsKt.MINIMUM_BLOCK_SIZE;
        if (i19 == 0) {
            i35 |= i31;
        } else if ((i11 & 805306368) == 0) {
            if (sFMiYaMK94T.n84TFkA9(i10)) {
                i31 = 536870912;
            } else {
                i31 = 268435456;
            }
            i35 |= i31;
        }
        if ((1024 & i13) != 0) {
            if ((i12 & 6) == 0) {
                i21 = i12 | (sFMiYaMK94T.rtsRj(z15) ? 4 : i14);
            } else {
                i20 = i12;
            }
            i22 = 2048 & i13;
            if (i22 != 0) {
                i20 |= 48;
            } else if ((i12 & 48) != 0) {
                if (sFMiYaMK94T.aNB31q(function1)) {
                    i23 = 32;
                } else {
                    i23 = 16;
                }
                i20 |= i23;
            }
            i24 = i20;
            if ((i35 & 306783379) != 306783378) {
                if (i34 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i17 != 0) {
                    z17 = false;
                } else {
                    z17 = z16;
                }
                if (i19 != 0) {
                    i25 = 0;
                } else {
                    i25 = i10;
                }
                if (i22 != 0) {
                    sFMiYaMK94T.rJCQt16(1666065030);
                    objSgXstV21 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV21 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV21 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZKBAd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.bsO5Vo(((Boolean) obj2).booleanValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV21);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function2 = (Function1) objSgXstV21;
                } else {
                    function2 = function1;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(547742577, i35, i24, "net.one97.paytm.moneytransfer.eas_revamp.components.AmountField (AmountInput.kt:162)");
                }
                strOZ7qYn = value.oZ7qYn();
                i27 = 0;
                while (i26 < strOZ7qYn.length()) {
                    if (Character.isDigit(strOZ7qYn.charAt(i26))) {
                        i27++;
                    }
                }
                pGzD6265SVizei = sVizei(i27);
                sFMiYaMK94T.rJCQt16(1666072042);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(1.0f);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                bcXKTU = (androidx.compose.runtime.BcXKTU) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666074082);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, i14, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666076103);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("none", null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666079138);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                if (Intrinsics.areEqual(value.oZ7qYn(), "0")) {
                    sFMiYaMK94T.rJCQt16(108977726);
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(108977726);
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                }
                long jUYRSwDm13 = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0);
                String strAXYSYCVY12 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_amount_field, sFMiYaMK94T, 0);
                androidx.compose.ui.text.ZTkvew3 zTkvew3UTIfLNK11 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uTIfLNK0();
                long jAXYSYCVY1114 = pGzD6265SVizei.aXYSYCVY();
                float fJdF33N1114 = jdF33N(bcXKTU);
                fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY1114);
                zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3UTIfLNK11, 0L, fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY1114), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY1114) * fJdF33N1114), new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K()), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                if (z13) {
                    long jAXYSYCVY1115 = pGzD6265SVizei.aXYSYCVY();
                    fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY1115);
                    long jQ1ORKN13 = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY1115), (float) (((double) fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY1115)) * 0.66d));
                    float fJdF33N1115 = jdF33N(bcXKTU);
                    fxz8mb.XR9Xco.aXYSYCVY(jQ1ORKN13);
                    jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jQ1ORKN13), fxz8mb.Jg4Z0Io9.oZ7qYn(jQ1ORKN13) * fJdF33N1115);
                } else {
                    long jAXYSYCVY1116 = pGzD6265SVizei.aXYSYCVY();
                    float fJdF33N1116 = jdF33N(bcXKTU);
                    fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY1116);
                    jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY1116), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY1116) * fJdF33N1116);
                }
                j10 = jQ1ORKN;
                if (z13) {
                    zKBAd = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                } else {
                    zKBAd = new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K());
                }
                zKBAd2 = zKBAd;
                sFMiYaMK94T.rJCQt16(1666117569);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                    objSgXstV5 = new androidx.compose.ui.focus.LksRT6();
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV5;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666119206);
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                    objSgXstV6 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N1111112 = (androidx.compose.runtime.FjjWA4N) objSgXstV6;
                sFMiYaMK94T.uYRSwDm();
                kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                sFMiYaMK94T.rJCQt16(1666125510);
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                    objSgXstV7 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                fjjWA4N4 = (androidx.compose.runtime.FjjWA4N) objSgXstV7;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666128579);
                objSgXstV8 = sFMiYaMK94T.sgXstV();
                if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                    objSgXstV8 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N1111113 = (androidx.compose.runtime.FjjWA4N) objSgXstV8;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666130438);
                objSgXstV9 = sFMiYaMK94T.sgXstV();
                if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                    objSgXstV9 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV9);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N1111114 = (androidx.compose.runtime.FjjWA4N) objSgXstV9;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666132419);
                objSgXstV10 = sFMiYaMK94T.sgXstV();
                if (objSgXstV10 == mY3jR.eszJ2B0a()) {
                    keEzd6Yp = null;
                    i28 = 2;
                    objSgXstV10 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(-1, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV10);
                } else {
                    keEzd6Yp = null;
                    i28 = 2;
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N1111115 = (androidx.compose.runtime.FjjWA4N) objSgXstV10;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666134179);
                objSgXstV11 = sFMiYaMK94T.sgXstV();
                if (objSgXstV11 == mY3jR.eszJ2B0a()) {
                    objSgXstV11 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", keEzd6Yp, i28, keEzd6Yp);
                    sFMiYaMK94T.z3luKc(objSgXstV11);
                }
                fjjWA4N5 = (androidx.compose.runtime.FjjWA4N) objSgXstV11;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666137229);
                objSgXstV12 = sFMiYaMK94T.sgXstV();
                if (objSgXstV12 == mY3jR.eszJ2B0a()) {
                    objSgXstV12 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(SetsKt.emptySet(), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV12);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N1111116 = (androidx.compose.runtime.FjjWA4N) objSgXstV12;
                sFMiYaMK94T.uYRSwDm();
                Integer numValueOf1114 = Integer.valueOf(i25);
                sFMiYaMK94T.rJCQt16(1666139892);
                zMTWLV = sFMiYaMK94T.mTWLV(kph7zx6);
                objSgXstV13 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                    sFMiYaMK94T.z3luKc(objSgXstV13);
                } else {
                    objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                    sFMiYaMK94T.z3luKc(objSgXstV13);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf1114, (Function2) objSgXstV13, sFMiYaMK94T, (i35 >> 27) & 14);
                Integer numValueOf1115 = Integer.valueOf(i27);
                sFMiYaMK94T.rJCQt16(1666146311);
                objSgXstV14 = sFMiYaMK94T.sgXstV();
                if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                    objSgXstV14 = new AAnYcst(bcXKTU, fjjWA4N, fjjWA4N2, fjjWA4N3, null);
                    sFMiYaMK94T.z3luKc(objSgXstV14);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf1115, (Function2) objSgXstV14, sFMiYaMK94T, 0);
                Integer numValueOf1116 = Integer.valueOf(q1ORKN(fjjWA4N));
                sFMiYaMK94T.rJCQt16(1666154846);
                objSgXstV15 = sFMiYaMK94T.sgXstV();
                if (objSgXstV15 == mY3jR.eszJ2B0a()) {
                    objSgXstV15 = new RFQ3AA8(fjjWA4N, bcXKTU, null);
                    sFMiYaMK94T.z3luKc(objSgXstV15);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf1116, (Function2) objSgXstV15, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhOZ7qYn12 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd12 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY12 = n1vNRFSd12.aXYSYCVY();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1113 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY13 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bAXYSYCVY12, mY3jR1113.rjljd6i(), sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp117 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn12);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1114 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR1114.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.ui.JQAVH jqavh16 = jqavh3;
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY13, mY3jR1114.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp117, mY3jR1114.dUI84());
                function2AXYSYCVY = mY3jR1114.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E117, mY3jR1114.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU13 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                strOZ7qYn2 = value.oZ7qYn();
                str = (String) yiLiUsMh(strOZ7qYn2, sFMiYaMK94T, 0);
                if (str == null) {
                    str = "";
                }
                sFMiYaMK94T.rJCQt16(89367475);
                zMTWLV2 = sFMiYaMK94T.mTWLV(strOZ7qYn2) | sFMiYaMK94T.mTWLV(str);
                objSgXstV16 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2) {
                    objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                    sFMiYaMK94T.z3luKc(objSgXstV16);
                } else {
                    objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                    sFMiYaMK94T.z3luKc(objSgXstV16);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(strOZ7qYn2, (Function2) objSgXstV16, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(89377928);
                objSgXstV17 = sFMiYaMK94T.sgXstV();
                if (objSgXstV17 == mY3jR.eszJ2B0a()) {
                    objSgXstV17 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.EY5bX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.sMxPLer(bcXKTU, fjjWA4N2, fjjWA4N3, fjjWA4N, (androidx.compose.ui.text.QLaNltKD) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV17);
                }
                function3 = (Function1) objSgXstV17;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.text.selection.RNKsLmd rNKsLmd12 = new androidx.compose.foundation.text.selection.RNKsLmd(jUYRSwDm13, androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(jUYRSwDm13, 0.1f, 0.0f, 0.0f, 0.0f, 14, null), null);
                androidx.compose.ui.text.ZTkvew3 zTkvew3Q1ORKN12 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).q1ORKN();
                if (z11) {
                    jRjljd6i = fxz8mb.XR9Xco.rjljd6i(16);
                } else {
                    jRjljd6i = fxz8mb.XR9Xco.rjljd6i(32);
                }
                androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl15 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3Q1ORKN12, 0L, jRjljd6i, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhELbhX59K13 = bcXKTU13.eLbhX59K(mY3jR2, mY3jR1113.q1ORKN());
                float fEszJ2B0a12 = pGzD6265SVizei.eszJ2B0a();
                if (z11) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(5);
                } else {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(2);
                }
                androidx.compose.ui.JQAVH jqavhUYRSwDm12 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhELbhX59K13, 0.0f, fEszJ2B0a12, fQLLw0g, 0.0f, 9, null);
                sFMiYaMK94T.rJCQt16(89469376);
                objSgXstV18 = sFMiYaMK94T.sgXstV();
                if (objSgXstV18 == mY3jR.eszJ2B0a()) {
                    objSgXstV18 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Qq2TyU2J
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV18);
                }
                sFMiYaMK94T.uYRSwDm();
                String str112 = str;
                j11 = jUYRSwDm;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(currencySymbol, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUYRSwDm12, false, (Function1) objSgXstV18, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl15, sFMiYaMK94T, (i35 >> 9) & 14, 0, 65528);
                androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl12 = mY3jR1113.ivfTYNl();
                sFMiYaMK94T.rJCQt16(89473185);
                objSgXstV19 = sFMiYaMK94T.sgXstV();
                if (objSgXstV19 == mY3jR.eszJ2B0a()) {
                    objSgXstV19 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.AfGFIA
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.eImdmIyv((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV19);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp12 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV19, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn15 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl12, false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp118 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E118 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp12);
                function0EszJ2B0a2 = mY3jR1114.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn15, mY3jR1114.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp118, mY3jR1114.dUI84());
                function2AXYSYCVY2 = mY3jR1114.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E118, mY3jR1114.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS13 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                if (oyaOvpOs(fjjWA4N4)) {
                    str2 = strOZ7qYn2;
                    sFMiYaMK94T.rJCQt16(2063629182);
                    n84TFkA9(fjjWA4N4, true);
                    sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                    sFMiYaMK94T.rJCQt16(897859368);
                    objSgXstV20 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                        objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV20);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.gOqrBax();
                    sFMiYa2.uYRSwDm();
                } else {
                    str2 = strOZ7qYn2;
                    sFMiYaMK94T.rJCQt16(2063629182);
                    n84TFkA9(fjjWA4N4, true);
                    sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                    sFMiYaMK94T.rJCQt16(897859368);
                    objSgXstV20 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                        objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV20);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.gOqrBax();
                    sFMiYa2.uYRSwDm();
                }
                boolean z212 = z17;
                Function1 function16 = function2;
                OTtpwH.aXYSYCVY(false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1099458168, true, new GU39Hcg(rNKsLmd12, bv3FS13, lksRT6, strAXYSYCVY12, value, function16, kph7zx6, zTkvew3IvfTYNl, z10, jUYRSwDm13, onValueChange, z212, fjjWA4N1111112), sFMiYa2, 54), sFMiYa2, 48, 1);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function16;
                z18 = z212;
                i29 = i25;
                jqavh4 = jqavh16;
            } else {
                if (i34 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i17 != 0) {
                    z17 = false;
                } else {
                    z17 = z16;
                }
                if (i19 != 0) {
                    i25 = 0;
                } else {
                    i25 = i10;
                }
                if (i22 != 0) {
                    sFMiYaMK94T.rJCQt16(1666065030);
                    objSgXstV21 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV21 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV21 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZKBAd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.bsO5Vo(((Boolean) obj2).booleanValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV21);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function2 = (Function1) objSgXstV21;
                } else {
                    function2 = function1;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(547742577, i35, i24, "net.one97.paytm.moneytransfer.eas_revamp.components.AmountField (AmountInput.kt:162)");
                }
                strOZ7qYn = value.oZ7qYn();
                i27 = 0;
                while (i26 < strOZ7qYn.length()) {
                    if (Character.isDigit(strOZ7qYn.charAt(i26))) {
                        i27++;
                    }
                }
                pGzD6265SVizei = sVizei(i27);
                sFMiYaMK94T.rJCQt16(1666072042);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(1.0f);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                bcXKTU = (androidx.compose.runtime.BcXKTU) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666074082);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, i14, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666076103);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("none", null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666079138);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                if (Intrinsics.areEqual(value.oZ7qYn(), "0")) {
                    sFMiYaMK94T.rJCQt16(108977726);
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(108977726);
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                }
                long jUYRSwDm14 = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0);
                String strAXYSYCVY13 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_amount_field, sFMiYaMK94T, 0);
                androidx.compose.ui.text.ZTkvew3 zTkvew3UTIfLNK12 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uTIfLNK0();
                long jAXYSYCVY1117 = pGzD6265SVizei.aXYSYCVY();
                float fJdF33N1117 = jdF33N(bcXKTU);
                fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY1117);
                zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3UTIfLNK12, 0L, fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY1117), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY1117) * fJdF33N1117), new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K()), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                if (z13) {
                    long jAXYSYCVY1118 = pGzD6265SVizei.aXYSYCVY();
                    fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY1118);
                    long jQ1ORKN14 = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY1118), (float) (((double) fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY1118)) * 0.66d));
                    float fJdF33N1118 = jdF33N(bcXKTU);
                    fxz8mb.XR9Xco.aXYSYCVY(jQ1ORKN14);
                    jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jQ1ORKN14), fxz8mb.Jg4Z0Io9.oZ7qYn(jQ1ORKN14) * fJdF33N1118);
                } else {
                    long jAXYSYCVY1119 = pGzD6265SVizei.aXYSYCVY();
                    float fJdF33N1119 = jdF33N(bcXKTU);
                    fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY1119);
                    jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY1119), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY1119) * fJdF33N1119);
                }
                j10 = jQ1ORKN;
                if (z13) {
                    zKBAd = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                } else {
                    zKBAd = new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K());
                }
                zKBAd2 = zKBAd;
                sFMiYaMK94T.rJCQt16(1666117569);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                    objSgXstV5 = new androidx.compose.ui.focus.LksRT6();
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV5;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666119206);
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                    objSgXstV6 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N1111117 = (androidx.compose.runtime.FjjWA4N) objSgXstV6;
                sFMiYaMK94T.uYRSwDm();
                kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                sFMiYaMK94T.rJCQt16(1666125510);
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                    objSgXstV7 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                fjjWA4N4 = (androidx.compose.runtime.FjjWA4N) objSgXstV7;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666128579);
                objSgXstV8 = sFMiYaMK94T.sgXstV();
                if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                    objSgXstV8 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N1111118 = (androidx.compose.runtime.FjjWA4N) objSgXstV8;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666130438);
                objSgXstV9 = sFMiYaMK94T.sgXstV();
                if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                    objSgXstV9 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV9);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N1111119 = (androidx.compose.runtime.FjjWA4N) objSgXstV9;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666132419);
                objSgXstV10 = sFMiYaMK94T.sgXstV();
                if (objSgXstV10 == mY3jR.eszJ2B0a()) {
                    keEzd6Yp = null;
                    i28 = 2;
                    objSgXstV10 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(-1, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV10);
                } else {
                    keEzd6Yp = null;
                    i28 = 2;
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N11111110 = (androidx.compose.runtime.FjjWA4N) objSgXstV10;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666134179);
                objSgXstV11 = sFMiYaMK94T.sgXstV();
                if (objSgXstV11 == mY3jR.eszJ2B0a()) {
                    objSgXstV11 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", keEzd6Yp, i28, keEzd6Yp);
                    sFMiYaMK94T.z3luKc(objSgXstV11);
                }
                fjjWA4N5 = (androidx.compose.runtime.FjjWA4N) objSgXstV11;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1666137229);
                objSgXstV12 = sFMiYaMK94T.sgXstV();
                if (objSgXstV12 == mY3jR.eszJ2B0a()) {
                    objSgXstV12 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(SetsKt.emptySet(), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV12);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N11111111 = (androidx.compose.runtime.FjjWA4N) objSgXstV12;
                sFMiYaMK94T.uYRSwDm();
                Integer numValueOf1117 = Integer.valueOf(i25);
                sFMiYaMK94T.rJCQt16(1666139892);
                zMTWLV = sFMiYaMK94T.mTWLV(kph7zx6);
                objSgXstV13 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                    sFMiYaMK94T.z3luKc(objSgXstV13);
                } else {
                    objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                    sFMiYaMK94T.z3luKc(objSgXstV13);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf1117, (Function2) objSgXstV13, sFMiYaMK94T, (i35 >> 27) & 14);
                Integer numValueOf1118 = Integer.valueOf(i27);
                sFMiYaMK94T.rJCQt16(1666146311);
                objSgXstV14 = sFMiYaMK94T.sgXstV();
                if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                    objSgXstV14 = new AAnYcst(bcXKTU, fjjWA4N, fjjWA4N2, fjjWA4N3, null);
                    sFMiYaMK94T.z3luKc(objSgXstV14);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf1118, (Function2) objSgXstV14, sFMiYaMK94T, 0);
                Integer numValueOf1119 = Integer.valueOf(q1ORKN(fjjWA4N));
                sFMiYaMK94T.rJCQt16(1666154846);
                objSgXstV15 = sFMiYaMK94T.sgXstV();
                if (objSgXstV15 == mY3jR.eszJ2B0a()) {
                    objSgXstV15 = new RFQ3AA8(fjjWA4N, bcXKTU, null);
                    sFMiYaMK94T.z3luKc(objSgXstV15);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf1119, (Function2) objSgXstV15, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhOZ7qYn13 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd13 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY13 = n1vNRFSd13.aXYSYCVY();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1115 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY14 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bAXYSYCVY13, mY3jR1115.rjljd6i(), sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp119 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn13);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1116 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR1116.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.ui.JQAVH jqavh17 = jqavh3;
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY14, mY3jR1116.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp119, mY3jR1116.dUI84());
                function2AXYSYCVY = mY3jR1116.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E119, mY3jR1116.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU14 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                strOZ7qYn2 = value.oZ7qYn();
                str = (String) yiLiUsMh(strOZ7qYn2, sFMiYaMK94T, 0);
                if (str == null) {
                    str = "";
                }
                sFMiYaMK94T.rJCQt16(89367475);
                zMTWLV2 = sFMiYaMK94T.mTWLV(strOZ7qYn2) | sFMiYaMK94T.mTWLV(str);
                objSgXstV16 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2) {
                    objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                    sFMiYaMK94T.z3luKc(objSgXstV16);
                } else {
                    objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                    sFMiYaMK94T.z3luKc(objSgXstV16);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(strOZ7qYn2, (Function2) objSgXstV16, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(89377928);
                objSgXstV17 = sFMiYaMK94T.sgXstV();
                if (objSgXstV17 == mY3jR.eszJ2B0a()) {
                    objSgXstV17 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.EY5bX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.sMxPLer(bcXKTU, fjjWA4N2, fjjWA4N3, fjjWA4N, (androidx.compose.ui.text.QLaNltKD) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV17);
                }
                function3 = (Function1) objSgXstV17;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.text.selection.RNKsLmd rNKsLmd13 = new androidx.compose.foundation.text.selection.RNKsLmd(jUYRSwDm14, androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(jUYRSwDm14, 0.1f, 0.0f, 0.0f, 0.0f, 14, null), null);
                androidx.compose.ui.text.ZTkvew3 zTkvew3Q1ORKN13 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).q1ORKN();
                if (z11) {
                    jRjljd6i = fxz8mb.XR9Xco.rjljd6i(16);
                } else {
                    jRjljd6i = fxz8mb.XR9Xco.rjljd6i(32);
                }
                androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl16 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3Q1ORKN13, 0L, jRjljd6i, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
                mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhELbhX59K14 = bcXKTU14.eLbhX59K(mY3jR2, mY3jR1115.q1ORKN());
                float fEszJ2B0a13 = pGzD6265SVizei.eszJ2B0a();
                if (z11) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(5);
                } else {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(2);
                }
                androidx.compose.ui.JQAVH jqavhUYRSwDm13 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhELbhX59K14, 0.0f, fEszJ2B0a13, fQLLw0g, 0.0f, 9, null);
                sFMiYaMK94T.rJCQt16(89469376);
                objSgXstV18 = sFMiYaMK94T.sgXstV();
                if (objSgXstV18 == mY3jR.eszJ2B0a()) {
                    objSgXstV18 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Qq2TyU2J
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV18);
                }
                sFMiYaMK94T.uYRSwDm();
                String str113 = str;
                j11 = jUYRSwDm;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(currencySymbol, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUYRSwDm13, false, (Function1) objSgXstV18, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl16, sFMiYaMK94T, (i35 >> 9) & 14, 0, 65528);
                androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl13 = mY3jR1115.ivfTYNl();
                sFMiYaMK94T.rJCQt16(89473185);
                objSgXstV19 = sFMiYaMK94T.sgXstV();
                if (objSgXstV19 == mY3jR.eszJ2B0a()) {
                    objSgXstV19 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.AfGFIA
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.eImdmIyv((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV19);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp13 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV19, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn16 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl13, false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1110 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E1110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp13);
                function0EszJ2B0a2 = mY3jR1116.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn16, mY3jR1116.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1110, mY3jR1116.dUI84());
                function2AXYSYCVY2 = mY3jR1116.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1110, mY3jR1116.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS14 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                if (oyaOvpOs(fjjWA4N4)) {
                    str2 = strOZ7qYn2;
                    sFMiYaMK94T.rJCQt16(2063629182);
                    n84TFkA9(fjjWA4N4, true);
                    sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                    sFMiYaMK94T.rJCQt16(897859368);
                    objSgXstV20 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                        objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV20);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.gOqrBax();
                    sFMiYa2.uYRSwDm();
                } else {
                    str2 = strOZ7qYn2;
                    sFMiYaMK94T.rJCQt16(2063629182);
                    n84TFkA9(fjjWA4N4, true);
                    sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                    sFMiYaMK94T.rJCQt16(897859368);
                    objSgXstV20 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                        objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV20);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.gOqrBax();
                    sFMiYa2.uYRSwDm();
                }
                boolean z213 = z17;
                Function1 function17 = function2;
                OTtpwH.aXYSYCVY(false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1099458168, true, new GU39Hcg(rNKsLmd13, bv3FS14, lksRT6, strAXYSYCVY13, value, function17, kph7zx6, zTkvew3IvfTYNl, z10, jUYRSwDm14, onValueChange, z213, fjjWA4N1111117), sFMiYa2, 54), sFMiYa2, 48, 1);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function17;
                z18 = z213;
                i29 = i25;
                jqavh4 = jqavh17;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.QChIE25g
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return O0DWnU.wtGiK9b(jqavh4, value, onValueChange, currencySymbol, z10, z11, z12, z13, z18, i29, z15, function4, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i21 = i12 | 6;
        i20 = i21;
        i22 = 2048 & i13;
        if (i22 != 0) {
            i20 |= 48;
        } else if ((i12 & 48) != 0) {
            if (sFMiYaMK94T.aNB31q(function1)) {
                i23 = 32;
            } else {
                i23 = 16;
            }
            i20 |= i23;
        }
        i24 = i20;
        if ((i35 & 306783379) != 306783378) {
            if (i34 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i17 != 0) {
                z17 = false;
            } else {
                z17 = z16;
            }
            if (i19 != 0) {
                i25 = 0;
            } else {
                i25 = i10;
            }
            if (i22 != 0) {
                sFMiYaMK94T.rJCQt16(1666065030);
                objSgXstV21 = sFMiYaMK94T.sgXstV();
                if (objSgXstV21 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV21 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZKBAd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.bsO5Vo(((Boolean) obj2).booleanValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV21);
                }
                sFMiYaMK94T.uYRSwDm();
                function2 = (Function1) objSgXstV21;
            } else {
                function2 = function1;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(547742577, i35, i24, "net.one97.paytm.moneytransfer.eas_revamp.components.AmountField (AmountInput.kt:162)");
            }
            strOZ7qYn = value.oZ7qYn();
            i27 = 0;
            while (i26 < strOZ7qYn.length()) {
                if (Character.isDigit(strOZ7qYn.charAt(i26))) {
                    i27++;
                }
            }
            pGzD6265SVizei = sVizei(i27);
            sFMiYaMK94T.rJCQt16(1666072042);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(1.0f);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            bcXKTU = (androidx.compose.runtime.BcXKTU) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1666074082);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, i14, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1666076103);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("none", null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1666079138);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            if (Intrinsics.areEqual(value.oZ7qYn(), "0")) {
                sFMiYaMK94T.rJCQt16(108977726);
                jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(108977726);
                jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            }
            long jUYRSwDm15 = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0);
            String strAXYSYCVY14 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_amount_field, sFMiYaMK94T, 0);
            androidx.compose.ui.text.ZTkvew3 zTkvew3UTIfLNK13 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uTIfLNK0();
            long jAXYSYCVY11110 = pGzD6265SVizei.aXYSYCVY();
            float fJdF33N11110 = jdF33N(bcXKTU);
            fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY11110);
            zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3UTIfLNK13, 0L, fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY11110), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY11110) * fJdF33N11110), new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K()), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
            if (z13) {
                long jAXYSYCVY11111 = pGzD6265SVizei.aXYSYCVY();
                fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY11111);
                long jQ1ORKN15 = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY11111), (float) (((double) fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY11111)) * 0.66d));
                float fJdF33N11111 = jdF33N(bcXKTU);
                fxz8mb.XR9Xco.aXYSYCVY(jQ1ORKN15);
                jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jQ1ORKN15), fxz8mb.Jg4Z0Io9.oZ7qYn(jQ1ORKN15) * fJdF33N11111);
            } else {
                long jAXYSYCVY11112 = pGzD6265SVizei.aXYSYCVY();
                float fJdF33N11112 = jdF33N(bcXKTU);
                fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY11112);
                jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY11112), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY11112) * fJdF33N11112);
            }
            j10 = jQ1ORKN;
            if (z13) {
                zKBAd = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
            } else {
                zKBAd = new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K());
            }
            zKBAd2 = zKBAd;
            sFMiYaMK94T.rJCQt16(1666117569);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = new androidx.compose.ui.focus.LksRT6();
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1666119206);
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                objSgXstV6 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N11111112 = (androidx.compose.runtime.FjjWA4N) objSgXstV6;
            sFMiYaMK94T.uYRSwDm();
            kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
            sFMiYaMK94T.rJCQt16(1666125510);
            objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                objSgXstV7 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            fjjWA4N4 = (androidx.compose.runtime.FjjWA4N) objSgXstV7;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1666128579);
            objSgXstV8 = sFMiYaMK94T.sgXstV();
            if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                objSgXstV8 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV8);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N11111113 = (androidx.compose.runtime.FjjWA4N) objSgXstV8;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1666130438);
            objSgXstV9 = sFMiYaMK94T.sgXstV();
            if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                objSgXstV9 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV9);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N11111114 = (androidx.compose.runtime.FjjWA4N) objSgXstV9;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1666132419);
            objSgXstV10 = sFMiYaMK94T.sgXstV();
            if (objSgXstV10 == mY3jR.eszJ2B0a()) {
                keEzd6Yp = null;
                i28 = 2;
                objSgXstV10 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(-1, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV10);
            } else {
                keEzd6Yp = null;
                i28 = 2;
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N11111115 = (androidx.compose.runtime.FjjWA4N) objSgXstV10;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1666134179);
            objSgXstV11 = sFMiYaMK94T.sgXstV();
            if (objSgXstV11 == mY3jR.eszJ2B0a()) {
                objSgXstV11 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", keEzd6Yp, i28, keEzd6Yp);
                sFMiYaMK94T.z3luKc(objSgXstV11);
            }
            fjjWA4N5 = (androidx.compose.runtime.FjjWA4N) objSgXstV11;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1666137229);
            objSgXstV12 = sFMiYaMK94T.sgXstV();
            if (objSgXstV12 == mY3jR.eszJ2B0a()) {
                objSgXstV12 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(SetsKt.emptySet(), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV12);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N11111116 = (androidx.compose.runtime.FjjWA4N) objSgXstV12;
            sFMiYaMK94T.uYRSwDm();
            Integer numValueOf11110 = Integer.valueOf(i25);
            sFMiYaMK94T.rJCQt16(1666139892);
            zMTWLV = sFMiYaMK94T.mTWLV(kph7zx6);
            objSgXstV13 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                sFMiYaMK94T.z3luKc(objSgXstV13);
            } else {
                objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                sFMiYaMK94T.z3luKc(objSgXstV13);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf11110, (Function2) objSgXstV13, sFMiYaMK94T, (i35 >> 27) & 14);
            Integer numValueOf11111 = Integer.valueOf(i27);
            sFMiYaMK94T.rJCQt16(1666146311);
            objSgXstV14 = sFMiYaMK94T.sgXstV();
            if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                objSgXstV14 = new AAnYcst(bcXKTU, fjjWA4N, fjjWA4N2, fjjWA4N3, null);
                sFMiYaMK94T.z3luKc(objSgXstV14);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf11111, (Function2) objSgXstV14, sFMiYaMK94T, 0);
            Integer numValueOf11112 = Integer.valueOf(q1ORKN(fjjWA4N));
            sFMiYaMK94T.rJCQt16(1666154846);
            objSgXstV15 = sFMiYaMK94T.sgXstV();
            if (objSgXstV15 == mY3jR.eszJ2B0a()) {
                objSgXstV15 = new RFQ3AA8(fjjWA4N, bcXKTU, null);
                sFMiYaMK94T.z3luKc(objSgXstV15);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf11112, (Function2) objSgXstV15, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhOZ7qYn14 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd14 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY14 = n1vNRFSd14.aXYSYCVY();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1117 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY15 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bAXYSYCVY14, mY3jR1117.rjljd6i(), sFMiYaMK94T, 54);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1111 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn14);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1118 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR1118.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.ui.JQAVH jqavh18 = jqavh3;
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY15, mY3jR1118.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1111, mY3jR1118.dUI84());
            function2AXYSYCVY = mY3jR1118.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1111, mY3jR1118.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU15 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            strOZ7qYn2 = value.oZ7qYn();
            str = (String) yiLiUsMh(strOZ7qYn2, sFMiYaMK94T, 0);
            if (str == null) {
                str = "";
            }
            sFMiYaMK94T.rJCQt16(89367475);
            zMTWLV2 = sFMiYaMK94T.mTWLV(strOZ7qYn2) | sFMiYaMK94T.mTWLV(str);
            objSgXstV16 = sFMiYaMK94T.sgXstV();
            if (zMTWLV2) {
                objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                sFMiYaMK94T.z3luKc(objSgXstV16);
            } else {
                objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                sFMiYaMK94T.z3luKc(objSgXstV16);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(strOZ7qYn2, (Function2) objSgXstV16, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(89377928);
            objSgXstV17 = sFMiYaMK94T.sgXstV();
            if (objSgXstV17 == mY3jR.eszJ2B0a()) {
                objSgXstV17 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.EY5bX
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return O0DWnU.sMxPLer(bcXKTU, fjjWA4N2, fjjWA4N3, fjjWA4N, (androidx.compose.ui.text.QLaNltKD) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV17);
            }
            function3 = (Function1) objSgXstV17;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.text.selection.RNKsLmd rNKsLmd14 = new androidx.compose.foundation.text.selection.RNKsLmd(jUYRSwDm15, androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(jUYRSwDm15, 0.1f, 0.0f, 0.0f, 0.0f, 14, null), null);
            androidx.compose.ui.text.ZTkvew3 zTkvew3Q1ORKN14 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).q1ORKN();
            if (z11) {
                jRjljd6i = fxz8mb.XR9Xco.rjljd6i(16);
            } else {
                jRjljd6i = fxz8mb.XR9Xco.rjljd6i(32);
            }
            androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl17 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3Q1ORKN14, 0L, jRjljd6i, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
            mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhELbhX59K15 = bcXKTU15.eLbhX59K(mY3jR2, mY3jR1117.q1ORKN());
            float fEszJ2B0a14 = pGzD6265SVizei.eszJ2B0a();
            if (z11) {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(5);
            } else {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(2);
            }
            androidx.compose.ui.JQAVH jqavhUYRSwDm14 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhELbhX59K15, 0.0f, fEszJ2B0a14, fQLLw0g, 0.0f, 9, null);
            sFMiYaMK94T.rJCQt16(89469376);
            objSgXstV18 = sFMiYaMK94T.sgXstV();
            if (objSgXstV18 == mY3jR.eszJ2B0a()) {
                objSgXstV18 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Qq2TyU2J
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return O0DWnU.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV18);
            }
            sFMiYaMK94T.uYRSwDm();
            String str114 = str;
            j11 = jUYRSwDm;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(currencySymbol, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUYRSwDm14, false, (Function1) objSgXstV18, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl17, sFMiYaMK94T, (i35 >> 9) & 14, 0, 65528);
            androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl14 = mY3jR1117.ivfTYNl();
            sFMiYaMK94T.rJCQt16(89473185);
            objSgXstV19 = sFMiYaMK94T.sgXstV();
            if (objSgXstV19 == mY3jR.eszJ2B0a()) {
                objSgXstV19 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.AfGFIA
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return O0DWnU.eImdmIyv((androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV19);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp14 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV19, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn17 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl14, false);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1112 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E1112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp14);
            function0EszJ2B0a2 = mY3jR1118.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn17, mY3jR1118.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1112, mY3jR1118.dUI84());
            function2AXYSYCVY2 = mY3jR1118.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1112, mY3jR1118.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS15 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            if (oyaOvpOs(fjjWA4N4)) {
                str2 = strOZ7qYn2;
                sFMiYaMK94T.rJCQt16(2063629182);
                n84TFkA9(fjjWA4N4, true);
                sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                sFMiYaMK94T.rJCQt16(897859368);
                objSgXstV20 = sFMiYaMK94T.sgXstV();
                if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                    objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV20);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.gOqrBax();
                sFMiYa2.uYRSwDm();
            } else {
                str2 = strOZ7qYn2;
                sFMiYaMK94T.rJCQt16(2063629182);
                n84TFkA9(fjjWA4N4, true);
                sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                sFMiYaMK94T.rJCQt16(897859368);
                objSgXstV20 = sFMiYaMK94T.sgXstV();
                if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                    objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV20);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.gOqrBax();
                sFMiYa2.uYRSwDm();
            }
            boolean z214 = z17;
            Function1 function18 = function2;
            OTtpwH.aXYSYCVY(false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1099458168, true, new GU39Hcg(rNKsLmd14, bv3FS15, lksRT6, strAXYSYCVY14, value, function18, kph7zx6, zTkvew3IvfTYNl, z10, jUYRSwDm15, onValueChange, z214, fjjWA4N11111112), sFMiYa2, 54), sFMiYa2, 48, 1);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function4 = function18;
            z18 = z214;
            i29 = i25;
            jqavh4 = jqavh18;
        } else {
            if (i34 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i17 != 0) {
                z17 = false;
            } else {
                z17 = z16;
            }
            if (i19 != 0) {
                i25 = 0;
            } else {
                i25 = i10;
            }
            if (i22 != 0) {
                sFMiYaMK94T.rJCQt16(1666065030);
                objSgXstV21 = sFMiYaMK94T.sgXstV();
                if (objSgXstV21 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV21 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZKBAd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.bsO5Vo(((Boolean) obj2).booleanValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV21);
                }
                sFMiYaMK94T.uYRSwDm();
                function2 = (Function1) objSgXstV21;
            } else {
                function2 = function1;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(547742577, i35, i24, "net.one97.paytm.moneytransfer.eas_revamp.components.AmountField (AmountInput.kt:162)");
            }
            strOZ7qYn = value.oZ7qYn();
            i27 = 0;
            while (i26 < strOZ7qYn.length()) {
                if (Character.isDigit(strOZ7qYn.charAt(i26))) {
                    i27++;
                }
            }
            pGzD6265SVizei = sVizei(i27);
            sFMiYaMK94T.rJCQt16(1666072042);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(1.0f);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            bcXKTU = (androidx.compose.runtime.BcXKTU) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1666074082);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, i14, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1666076103);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("none", null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1666079138);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            if (Intrinsics.areEqual(value.oZ7qYn(), "0")) {
                sFMiYaMK94T.rJCQt16(108977726);
                jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(108977726);
                jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralWeak, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            }
            long jUYRSwDm16 = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0);
            String strAXYSYCVY15 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_amount_field, sFMiYaMK94T, 0);
            androidx.compose.ui.text.ZTkvew3 zTkvew3UTIfLNK14 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uTIfLNK0();
            long jAXYSYCVY11113 = pGzD6265SVizei.aXYSYCVY();
            float fJdF33N11113 = jdF33N(bcXKTU);
            fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY11113);
            zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3UTIfLNK14, 0L, fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY11113), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY11113) * fJdF33N11113), new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K()), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
            if (z13) {
                long jAXYSYCVY11114 = pGzD6265SVizei.aXYSYCVY();
                fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY11114);
                long jQ1ORKN16 = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY11114), (float) (((double) fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY11114)) * 0.66d));
                float fJdF33N11114 = jdF33N(bcXKTU);
                fxz8mb.XR9Xco.aXYSYCVY(jQ1ORKN16);
                jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jQ1ORKN16), fxz8mb.Jg4Z0Io9.oZ7qYn(jQ1ORKN16) * fJdF33N11114);
            } else {
                long jAXYSYCVY11115 = pGzD6265SVizei.aXYSYCVY();
                float fJdF33N11115 = jdF33N(bcXKTU);
                fxz8mb.XR9Xco.aXYSYCVY(jAXYSYCVY11115);
                jQ1ORKN = fxz8mb.XR9Xco.q1ORKN(fxz8mb.Jg4Z0Io9.osx7Pl0E(jAXYSYCVY11115), fxz8mb.Jg4Z0Io9.oZ7qYn(jAXYSYCVY11115) * fJdF33N11115);
            }
            j10 = jQ1ORKN;
            if (z13) {
                zKBAd = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
            } else {
                zKBAd = new androidx.compose.ui.text.font.ZKBAd(pGzD6265SVizei.eLbhX59K());
            }
            zKBAd2 = zKBAd;
            sFMiYaMK94T.rJCQt16(1666117569);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = new androidx.compose.ui.focus.LksRT6();
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1666119206);
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                objSgXstV6 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N11111117 = (androidx.compose.runtime.FjjWA4N) objSgXstV6;
            sFMiYaMK94T.uYRSwDm();
            kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
            sFMiYaMK94T.rJCQt16(1666125510);
            objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                objSgXstV7 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            fjjWA4N4 = (androidx.compose.runtime.FjjWA4N) objSgXstV7;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1666128579);
            objSgXstV8 = sFMiYaMK94T.sgXstV();
            if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                objSgXstV8 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV8);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N11111118 = (androidx.compose.runtime.FjjWA4N) objSgXstV8;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1666130438);
            objSgXstV9 = sFMiYaMK94T.sgXstV();
            if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                objSgXstV9 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV9);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N11111119 = (androidx.compose.runtime.FjjWA4N) objSgXstV9;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1666132419);
            objSgXstV10 = sFMiYaMK94T.sgXstV();
            if (objSgXstV10 == mY3jR.eszJ2B0a()) {
                keEzd6Yp = null;
                i28 = 2;
                objSgXstV10 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(-1, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV10);
            } else {
                keEzd6Yp = null;
                i28 = 2;
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N111111110 = (androidx.compose.runtime.FjjWA4N) objSgXstV10;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1666134179);
            objSgXstV11 = sFMiYaMK94T.sgXstV();
            if (objSgXstV11 == mY3jR.eszJ2B0a()) {
                objSgXstV11 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl("", keEzd6Yp, i28, keEzd6Yp);
                sFMiYaMK94T.z3luKc(objSgXstV11);
            }
            fjjWA4N5 = (androidx.compose.runtime.FjjWA4N) objSgXstV11;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1666137229);
            objSgXstV12 = sFMiYaMK94T.sgXstV();
            if (objSgXstV12 == mY3jR.eszJ2B0a()) {
                objSgXstV12 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(SetsKt.emptySet(), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV12);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N111111111 = (androidx.compose.runtime.FjjWA4N) objSgXstV12;
            sFMiYaMK94T.uYRSwDm();
            Integer numValueOf11113 = Integer.valueOf(i25);
            sFMiYaMK94T.rJCQt16(1666139892);
            zMTWLV = sFMiYaMK94T.mTWLV(kph7zx6);
            objSgXstV13 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                sFMiYaMK94T.z3luKc(objSgXstV13);
            } else {
                objSgXstV13 = new MY3jR(kph7zx6, lksRT6, null);
                sFMiYaMK94T.z3luKc(objSgXstV13);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf11113, (Function2) objSgXstV13, sFMiYaMK94T, (i35 >> 27) & 14);
            Integer numValueOf11114 = Integer.valueOf(i27);
            sFMiYaMK94T.rJCQt16(1666146311);
            objSgXstV14 = sFMiYaMK94T.sgXstV();
            if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                objSgXstV14 = new AAnYcst(bcXKTU, fjjWA4N, fjjWA4N2, fjjWA4N3, null);
                sFMiYaMK94T.z3luKc(objSgXstV14);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf11114, (Function2) objSgXstV14, sFMiYaMK94T, 0);
            Integer numValueOf11115 = Integer.valueOf(q1ORKN(fjjWA4N));
            sFMiYaMK94T.rJCQt16(1666154846);
            objSgXstV15 = sFMiYaMK94T.sgXstV();
            if (objSgXstV15 == mY3jR.eszJ2B0a()) {
                objSgXstV15 = new RFQ3AA8(fjjWA4N, bcXKTU, null);
                sFMiYaMK94T.z3luKc(objSgXstV15);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf11115, (Function2) objSgXstV15, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhOZ7qYn15 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd15 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY15 = n1vNRFSd15.aXYSYCVY();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1119 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY16 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bAXYSYCVY15, mY3jR1119.rjljd6i(), sFMiYaMK94T, 54);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1113 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E1113 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn15);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11110 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR11110.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.ui.JQAVH jqavh19 = jqavh3;
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY16, mY3jR11110.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1113, mY3jR11110.dUI84());
            function2AXYSYCVY = mY3jR11110.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1113, mY3jR11110.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU16 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            strOZ7qYn2 = value.oZ7qYn();
            str = (String) yiLiUsMh(strOZ7qYn2, sFMiYaMK94T, 0);
            if (str == null) {
                str = "";
            }
            sFMiYaMK94T.rJCQt16(89367475);
            zMTWLV2 = sFMiYaMK94T.mTWLV(strOZ7qYn2) | sFMiYaMK94T.mTWLV(str);
            objSgXstV16 = sFMiYaMK94T.sgXstV();
            if (zMTWLV2) {
                objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                sFMiYaMK94T.z3luKc(objSgXstV16);
            } else {
                objSgXstV16 = new LNd998w(strOZ7qYn2, str, fjjWA4N5, null);
                sFMiYaMK94T.z3luKc(objSgXstV16);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(strOZ7qYn2, (Function2) objSgXstV16, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(89377928);
            objSgXstV17 = sFMiYaMK94T.sgXstV();
            if (objSgXstV17 == mY3jR.eszJ2B0a()) {
                objSgXstV17 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.EY5bX
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return O0DWnU.sMxPLer(bcXKTU, fjjWA4N2, fjjWA4N3, fjjWA4N, (androidx.compose.ui.text.QLaNltKD) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV17);
            }
            function3 = (Function1) objSgXstV17;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.text.selection.RNKsLmd rNKsLmd15 = new androidx.compose.foundation.text.selection.RNKsLmd(jUYRSwDm16, androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(jUYRSwDm16, 0.1f, 0.0f, 0.0f, 0.0f, 14, null), null);
            androidx.compose.ui.text.ZTkvew3 zTkvew3Q1ORKN15 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).q1ORKN();
            if (z11) {
                jRjljd6i = fxz8mb.XR9Xco.rjljd6i(16);
            } else {
                jRjljd6i = fxz8mb.XR9Xco.rjljd6i(32);
            }
            androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl18 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3Q1ORKN15, 0L, jRjljd6i, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new androidx.compose.ui.text.GMtmhHQ(false), null, 0, 0, null, 16252921, null);
            mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhELbhX59K16 = bcXKTU16.eLbhX59K(mY3jR2, mY3jR1119.q1ORKN());
            float fEszJ2B0a15 = pGzD6265SVizei.eszJ2B0a();
            if (z11) {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(5);
            } else {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(2);
            }
            androidx.compose.ui.JQAVH jqavhUYRSwDm15 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhELbhX59K16, 0.0f, fEszJ2B0a15, fQLLw0g, 0.0f, 9, null);
            sFMiYaMK94T.rJCQt16(89469376);
            objSgXstV18 = sFMiYaMK94T.sgXstV();
            if (objSgXstV18 == mY3jR.eszJ2B0a()) {
                objSgXstV18 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Qq2TyU2J
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return O0DWnU.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV18);
            }
            sFMiYaMK94T.uYRSwDm();
            String str115 = str;
            j11 = jUYRSwDm;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(currencySymbol, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUYRSwDm15, false, (Function1) objSgXstV18, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl18, sFMiYaMK94T, (i35 >> 9) & 14, 0, 65528);
            androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl15 = mY3jR1119.ivfTYNl();
            sFMiYaMK94T.rJCQt16(89473185);
            objSgXstV19 = sFMiYaMK94T.sgXstV();
            if (objSgXstV19 == mY3jR.eszJ2B0a()) {
                objSgXstV19 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.AfGFIA
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return O0DWnU.eImdmIyv((androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV19);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp15 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV19, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn18 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl15, false);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1114 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E1114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp15);
            function0EszJ2B0a2 = mY3jR11110.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn18, mY3jR11110.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1114, mY3jR11110.dUI84());
            function2AXYSYCVY2 = mY3jR11110.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1114, mY3jR11110.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS16 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            if (oyaOvpOs(fjjWA4N4)) {
                str2 = strOZ7qYn2;
                sFMiYaMK94T.rJCQt16(2063629182);
                n84TFkA9(fjjWA4N4, true);
                sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                sFMiYaMK94T.rJCQt16(897859368);
                objSgXstV20 = sFMiYaMK94T.sgXstV();
                if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                    objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV20);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.gOqrBax();
                sFMiYa2.uYRSwDm();
            } else {
                str2 = strOZ7qYn2;
                sFMiYaMK94T.rJCQt16(2063629182);
                n84TFkA9(fjjWA4N4, true);
                sFMiYaMK94T.sVizei(897856196, sFMiYaMK94T.wtGiK9b(str2, Integer.valueOf(q1ORKN(fjjWA4N))));
                sFMiYaMK94T.rJCQt16(897859368);
                objSgXstV20 = sFMiYaMK94T.sgXstV();
                if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                    objSgXstV20 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RNKsLmd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return O0DWnU.mK94T((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV20);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.material3.IvVqPzQ.eLbhX59K(rrOpSI(str2, zTkvew3IvfTYNl, zKBAd2, j10, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV20, 1, null), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, function3, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 1575936, 57336);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.gOqrBax();
                sFMiYa2.uYRSwDm();
            }
            boolean z215 = z17;
            Function1 function19 = function2;
            OTtpwH.aXYSYCVY(false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1099458168, true, new GU39Hcg(rNKsLmd15, bv3FS16, lksRT6, strAXYSYCVY15, value, function19, kph7zx6, zTkvew3IvfTYNl, z10, jUYRSwDm16, onValueChange, z215, fjjWA4N11111117), sFMiYa2, 54), sFMiYa2, 48, 1);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function4 = function19;
            z18 = z215;
            i29 = i25;
            jqavh4 = jqavh19;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.QChIE25g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return O0DWnU.wtGiK9b(jqavh4, value, onValueChange, currencySymbol, z10, z11, z12, z13, z18, i29, z15, function4, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements Function2 {
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N bBHqyf;
        public final /* synthetic */ boolean ca3iT;
        public final /* synthetic */ boolean dNE3s;
        public final /* synthetic */ Function1 fdmP9GD;
        public final /* synthetic */ androidx.compose.ui.focus.LksRT6 gmzPK;
        public final /* synthetic */ long i2VlO;
        public final /* synthetic */ androidx.compose.foundation.text.selection.RNKsLmd njNibPNp;
        public final /* synthetic */ androidx.compose.ui.text.ZTkvew3 pz7TsV;
        public final /* synthetic */ androidx.compose.foundation.layout.Lx1jI vo5p9AUA;
        public final /* synthetic */ androidx.compose.ui.platform.KPH7ZX6 vskcqLTQ;
        public final /* synthetic */ androidx.compose.ui.text.input.CWlPQz9u xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;
        public final /* synthetic */ Function1 zigsCJW;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements Function2 {
            public final /* synthetic */ androidx.compose.runtime.FjjWA4N ca3iT;
            public final /* synthetic */ long dNE3s;
            public final /* synthetic */ androidx.compose.ui.platform.KPH7ZX6 fdmP9GD;
            public final /* synthetic */ String gmzPK;
            public final /* synthetic */ Function1 i2VlO;
            public final /* synthetic */ androidx.compose.foundation.layout.Lx1jI njNibPNp;
            public final /* synthetic */ boolean pz7TsV;
            public final /* synthetic */ androidx.compose.ui.focus.LksRT6 vo5p9AUA;
            public final /* synthetic */ androidx.compose.ui.text.ZTkvew3 vskcqLTQ;
            public final /* synthetic */ Function1 xINpNt2d;
            public final /* synthetic */ androidx.compose.ui.text.input.CWlPQz9u zYD7SXW6;
            public final /* synthetic */ boolean zigsCJW;

            public AAnYcst(androidx.compose.foundation.layout.Lx1jI lx1jI, androidx.compose.ui.focus.LksRT6 lksRT6, String str, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, Function1 function1, androidx.compose.ui.platform.KPH7ZX6 kph7zx6, androidx.compose.ui.text.ZTkvew3 zTkvew3, boolean z10, long j10, Function1 function2, boolean z11, androidx.compose.runtime.FjjWA4N fjjWA4N) {
                this.njNibPNp = lx1jI;
                this.vo5p9AUA = lksRT6;
                this.gmzPK = str;
                this.zYD7SXW6 = cWlPQz9u;
                this.xINpNt2d = function1;
                this.fdmP9GD = kph7zx6;
                this.vskcqLTQ = zTkvew3;
                this.pz7TsV = z10;
                this.dNE3s = j10;
                this.i2VlO = function2;
                this.zigsCJW = z11;
                this.ca3iT = fjjWA4N;
            }

            public static final Unit dUI84(androidx.compose.ui.platform.KPH7ZX6 kph7zx6, Function1 function1, androidx.compose.ui.text.input.CWlPQz9u it2) throws IOException {
                Intrinsics.checkNotNullParameter(it2, "it");
                String strSgXstV = O0DWnU.sgXstV(it2.oZ7qYn());
                if (!Intrinsics.areEqual(strSgXstV, it2.oZ7qYn())) {
                    if (kph7zx6 != null) {
                        kph7zx6.hide();
                    }
                    function1.invoke(androidx.compose.ui.text.input.CWlPQz9u.zDWsfFRp(it2, strSgXstV, new androidx.compose.ui.text.input.CWlPQz9u(strSgXstV, androidx.compose.ui.text.ECK8f.eszJ2B0a(strSgXstV.length()), (androidx.compose.ui.text.Kuh1mAB7) null, 4, (DefaultConstructorMarker) null).dUI84(), null, 4, null));
                } else if (Intrinsics.areEqual(strSgXstV, "0")) {
                    function1.invoke(androidx.compose.ui.text.input.CWlPQz9u.eLbhX59K(it2, null, androidx.compose.ui.text.ECK8f.eszJ2B0a(0), null, 5, null));
                } else {
                    function1.invoke(it2);
                }
                return Unit.INSTANCE;
            }

            public static final Unit ivfTYNl(String str, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.semantics.XR9Xco semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "amount-input-cursor-field");
                androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
                androidx.compose.ui.semantics.AXWzg4r.iQPti(semantics, net.one97.paytm.moneytransfer.eas_revamp.components.MY3jR.eszJ2B0a(cWlPQz9u.oZ7qYn()));
                return Unit.INSTANCE;
            }

            public static final Unit osx7Pl0E(Function1 function1, androidx.compose.ui.platform.KPH7ZX6 kph7zx6, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.focus.ItX6BnZf it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                O0DWnU.rtsRj(fjjWA4N, it2.isFocused());
                function1.invoke(Boolean.valueOf(it2.isFocused()));
                if (O0DWnU.jAM6dcNA(fjjWA4N) && kph7zx6 != null) {
                    kph7zx6.hide();
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                zDWsfFRp((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void zDWsfFRp(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-458617656, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AmountField.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AmountInput.kt:582)");
                }
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.focus.RkdvoZ.eszJ2B0a(this.njNibPNp.zPJpxWz(androidx.compose.ui.JQAVH.eszJ2B0a), this.vo5p9AUA);
                sFMiYa.rJCQt16(2099341227);
                boolean zMTWLV = sFMiYa.mTWLV(this.gmzPK) | sFMiYa.mTWLV(this.zYD7SXW6);
                final String str = this.gmzPK;
                final androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u = this.zYD7SXW6;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.QLaNltKD
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return O0DWnU.GU39Hcg.AAnYcst.ivfTYNl(str, cWlPQz9u, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a, false, (Function1) objSgXstV, 1, null);
                sFMiYa.rJCQt16(2099351239);
                boolean zMTWLV2 = sFMiYa.mTWLV(this.xINpNt2d) | sFMiYa.mTWLV(this.fdmP9GD);
                final Function1 function1 = this.xINpNt2d;
                final androidx.compose.ui.platform.KPH7ZX6 kph7zx6 = this.fdmP9GD;
                final androidx.compose.runtime.FjjWA4N fjjWA4N = this.ca3iT;
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.YcaGN
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return O0DWnU.GU39Hcg.AAnYcst.osx7Pl0E(function1, kph7zx6, fjjWA4N, (androidx.compose.ui.focus.ItX6BnZf) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.focus.RFQ3AA8.eszJ2B0a(jqavhZDWsfFRp, (Function1) objSgXstV2);
                androidx.compose.ui.text.ZTkvew3 zTkvew3 = this.vskcqLTQ;
                androidx.compose.ui.graphics.ANa7XE.MY3jR mY3jR = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY;
                androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3, mY3jR.ivfTYNl(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                androidx.compose.ui.graphics.BB13E1gA bB13E1gA = new androidx.compose.ui.graphics.BB13E1gA(this.pz7TsV ? this.dNE3s : mY3jR.ivfTYNl(), null);
                androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u2 = this.zYD7SXW6;
                sFMiYa.rJCQt16(2099305118);
                boolean zMTWLV3 = sFMiYa.mTWLV(this.fdmP9GD) | sFMiYa.mTWLV(this.i2VlO);
                final androidx.compose.ui.platform.KPH7ZX6 kph7zx7 = this.fdmP9GD;
                final Function1 function2 = this.i2VlO;
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (zMTWLV3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.CWlPQz9u
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return O0DWnU.GU39Hcg.AAnYcst.dUI84(kph7zx7, function2, (androidx.compose.ui.text.input.CWlPQz9u) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV3);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.foundation.text.RFQ3AA8.eszJ2B0a(cWlPQz9u2, (Function1) objSgXstV3, jqavhEszJ2B0a2, this.pz7TsV, this.zigsCJW, zTkvew3IvfTYNl, null, null, false, 1, 0, null, null, null, bB13E1gA, LzHtV.eszJ2B0a.eszJ2B0a(), sFMiYa, 805306368, 196608, 15808);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        public GU39Hcg(androidx.compose.foundation.text.selection.RNKsLmd rNKsLmd, androidx.compose.foundation.layout.Lx1jI lx1jI, androidx.compose.ui.focus.LksRT6 lksRT6, String str, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, Function1 function1, androidx.compose.ui.platform.KPH7ZX6 kph7zx6, androidx.compose.ui.text.ZTkvew3 zTkvew3, boolean z10, long j10, Function1 function2, boolean z11, androidx.compose.runtime.FjjWA4N fjjWA4N) {
            this.njNibPNp = rNKsLmd;
            this.vo5p9AUA = lx1jI;
            this.gmzPK = lksRT6;
            this.zYD7SXW6 = str;
            this.xINpNt2d = cWlPQz9u;
            this.fdmP9GD = function1;
            this.vskcqLTQ = kph7zx6;
            this.pz7TsV = zTkvew3;
            this.dNE3s = z10;
            this.i2VlO = j10;
            this.zigsCJW = function2;
            this.ca3iT = z11;
            this.bBHqyf = fjjWA4N;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1099458168, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AmountField.<anonymous>.<anonymous>.<anonymous> (AmountInput.kt:565)");
            }
            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{androidx.compose.ui.platform.CuakH3s9.rJCQt16().zDWsfFRp(new MY3jR()), androidx.compose.foundation.text.selection.I1KGSb0S.aXYSYCVY().zDWsfFRp(this.njNibPNp)}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-458617656, true, new AAnYcst(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, this.pz7TsV, this.dNE3s, this.i2VlO, this.zigsCJW, this.ca3iT, this.bBHqyf), sFMiYa, 54), sFMiYa, androidx.compose.runtime.HTDmd.rjljd6i | 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements androidx.compose.ui.platform.SvaBAkIt {
            @Override // androidx.compose.ui.platform.SvaBAkIt
            public androidx.compose.ui.platform.DfHk7 ivfTYNl() {
                return androidx.compose.ui.platform.DfHk7.Hidden;
            }

            @Override // androidx.compose.ui.platform.SvaBAkIt
            public void osx7Pl0E(fu36n3.HicDZW rect, Function0 function0, Function0 function1, Function0 function2, Function0 function3) {
                Intrinsics.checkNotNullParameter(rect, "rect");
            }

            @Override // androidx.compose.ui.platform.SvaBAkIt
            public void hide() {
            }
        }
    }
}
