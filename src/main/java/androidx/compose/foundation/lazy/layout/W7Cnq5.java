package androidx.compose.foundation.lazy.layout;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class W7Cnq5 {
    public static final float eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(2500);
    public static final float aXYSYCVY = fxz8mb.GU39Hcg.qLLw0g(1500);
    public static final float eLbhX59K = fxz8mb.GU39Hcg.qLLw0g(50);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ fxz8mb.LNd998w $density;
        final /* synthetic */ int $index;
        final /* synthetic */ int $numOfItemsForTeleport;
        final /* synthetic */ int $scrollOffset;
        final /* synthetic */ GU39Hcg $this_animateScrollToItem;
        float F$0;
        float F$1;
        float F$2;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function1 {
            final /* synthetic */ androidx.compose.foundation.gestures.Qq2TyU2J $$this$scroll;
            final /* synthetic */ Ref.FloatRef $prevValue;
            final /* synthetic */ float $target;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(float f10, Ref.FloatRef floatRef, androidx.compose.foundation.gestures.Qq2TyU2J qq2TyU2J) {
                super(1);
                this.$target = f10;
                this.$prevValue = floatRef;
                this.$$this$scroll = qq2TyU2J;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.animation.core.GU39Hcg) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.animation.core.GU39Hcg gU39Hcg) {
                float f10 = this.$target;
                float fCoerceAtLeast = 0.0f;
                if (f10 > 0.0f) {
                    fCoerceAtLeast = RangesKt.coerceAtMost(((Number) gU39Hcg.ivfTYNl()).floatValue(), this.$target);
                } else if (f10 < 0.0f) {
                    fCoerceAtLeast = RangesKt.coerceAtLeast(((Number) gU39Hcg.ivfTYNl()).floatValue(), this.$target);
                }
                float f11 = fCoerceAtLeast - this.$prevValue.element;
                if (f11 != this.$$this$scroll.eszJ2B0a(f11) || fCoerceAtLeast != ((Number) gU39Hcg.ivfTYNl()).floatValue()) {
                    gU39Hcg.eszJ2B0a();
                }
                this.$prevValue.element += f11;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0370MY3jR extends Lambda implements Function1 {
            final /* synthetic */ androidx.compose.foundation.gestures.Qq2TyU2J $$this$scroll;
            final /* synthetic */ Ref.ObjectRef<androidx.compose.animation.core.Lx1jI> $anim;
            final /* synthetic */ float $boundDistancePx;
            final /* synthetic */ boolean $forward;
            final /* synthetic */ int $index;
            final /* synthetic */ Ref.BooleanRef $loop;
            final /* synthetic */ Ref.IntRef $loops;
            final /* synthetic */ int $numOfItemsForTeleport;
            final /* synthetic */ Ref.FloatRef $prevValue;
            final /* synthetic */ int $scrollOffset;
            final /* synthetic */ float $target;
            final /* synthetic */ GU39Hcg $this_animateScrollToItem;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0370MY3jR(GU39Hcg gU39Hcg, int i10, float f10, Ref.FloatRef floatRef, androidx.compose.foundation.gestures.Qq2TyU2J qq2TyU2J, Ref.BooleanRef booleanRef, boolean z10, float f11, Ref.IntRef intRef, int i11, int i12, Ref.ObjectRef<androidx.compose.animation.core.Lx1jI> objectRef) {
                super(1);
                this.$this_animateScrollToItem = gU39Hcg;
                this.$index = i10;
                this.$target = f10;
                this.$prevValue = floatRef;
                this.$$this$scroll = qq2TyU2J;
                this.$loop = booleanRef;
                this.$forward = z10;
                this.$boundDistancePx = f11;
                this.$loops = intRef;
                this.$numOfItemsForTeleport = i11;
                this.$scrollOffset = i12;
                this.$anim = objectRef;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.animation.core.GU39Hcg) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.animation.core.GU39Hcg gU39Hcg) {
                if (!W7Cnq5.ivfTYNl(this.$this_animateScrollToItem, this.$index)) {
                    float fCoerceAtMost = (this.$target > 0.0f ? RangesKt.coerceAtMost(((Number) gU39Hcg.ivfTYNl()).floatValue(), this.$target) : RangesKt.coerceAtLeast(((Number) gU39Hcg.ivfTYNl()).floatValue(), this.$target)) - this.$prevValue.element;
                    float fEszJ2B0a = this.$$this$scroll.eszJ2B0a(fCoerceAtMost);
                    if (!W7Cnq5.ivfTYNl(this.$this_animateScrollToItem, this.$index) && !MY3jR.invokeSuspend$isOvershot(this.$forward, this.$this_animateScrollToItem, this.$index, this.$scrollOffset)) {
                        if (fCoerceAtMost != fEszJ2B0a) {
                            gU39Hcg.eszJ2B0a();
                            this.$loop.element = false;
                            return;
                        }
                        this.$prevValue.element += fCoerceAtMost;
                        if (this.$forward) {
                            if (((Number) gU39Hcg.ivfTYNl()).floatValue() > this.$boundDistancePx) {
                                gU39Hcg.eszJ2B0a();
                            }
                        } else if (((Number) gU39Hcg.ivfTYNl()).floatValue() < (-this.$boundDistancePx)) {
                            gU39Hcg.eszJ2B0a();
                        }
                        if (this.$forward) {
                            if (this.$loops.element >= 2) {
                                int iELbhX59K = this.$index - this.$this_animateScrollToItem.eLbhX59K();
                                int i10 = this.$numOfItemsForTeleport;
                                if (iELbhX59K > i10) {
                                    this.$this_animateScrollToItem.aXYSYCVY(this.$$this$scroll, this.$index - i10, 0);
                                }
                            }
                        } else if (this.$loops.element >= 2) {
                            int iEszJ2B0a = this.$this_animateScrollToItem.eszJ2B0a();
                            int i11 = this.$index;
                            int i12 = iEszJ2B0a - i11;
                            int i13 = this.$numOfItemsForTeleport;
                            if (i12 > i13) {
                                this.$this_animateScrollToItem.aXYSYCVY(this.$$this$scroll, i11 + i13, 0);
                            }
                        }
                    }
                }
                if (!MY3jR.invokeSuspend$isOvershot(this.$forward, this.$this_animateScrollToItem, this.$index, this.$scrollOffset)) {
                    if (W7Cnq5.ivfTYNl(this.$this_animateScrollToItem, this.$index)) {
                        throw new XbU7b(MathKt.roundToInt(this.$this_animateScrollToItem.zDWsfFRp(this.$index)), this.$anim.element);
                    }
                } else {
                    this.$this_animateScrollToItem.aXYSYCVY(this.$$this$scroll, this.$index, this.$scrollOffset);
                    this.$loop.element = false;
                    gU39Hcg.eszJ2B0a();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(int i10, fxz8mb.LNd998w lNd998w, GU39Hcg gU39Hcg, int i11, int i12, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$index = i10;
            this.$density = lNd998w;
            this.$this_animateScrollToItem = gU39Hcg;
            this.$scrollOffset = i11;
            this.$numOfItemsForTeleport = i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$isOvershot(boolean z10, GU39Hcg gU39Hcg, int i10, int i11) {
            if (z10) {
                if (gU39Hcg.eszJ2B0a() > i10) {
                    return true;
                }
                return gU39Hcg.eszJ2B0a() == i10 && gU39Hcg.osx7Pl0E() > i11;
            }
            if (gU39Hcg.eszJ2B0a() < i10) {
                return true;
            }
            return gU39Hcg.eszJ2B0a() == i10 && gU39Hcg.osx7Pl0E() < i11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$index, this.$density, this.$this_animateScrollToItem, this.$scrollOffset, this.$numOfItemsForTeleport, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.foundation.gestures.Qq2TyU2J qq2TyU2J, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qq2TyU2J, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00c9 A[Catch: XbU7b -> 0x00f4, TryCatch #2 {XbU7b -> 0x00f4, blocks: (B:27:0x00c5, B:29:0x00c9, B:31:0x00d1, B:33:0x00e5, B:43:0x0102, B:47:0x013f), top: B:92:0x00c5 }] */
        /* JADX WARN: Code duplicated, block: B:40:0x00fb A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:41:0x00fd  */
        /* JADX WARN: Code duplicated, block: B:45:0x013c  */
        /* JADX WARN: Code duplicated, block: B:46:0x013e  */
        /* JADX WARN: Code duplicated, block: B:51:0x0149  */
        /* JADX WARN: Code duplicated, block: B:52:0x014c  */
        /* JADX WARN: Code duplicated, block: B:59:0x018e  */
        /* JADX WARN: Code duplicated, block: B:60:0x0190  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v14, types: [T, androidx.compose.animation.core.Lx1jI] */
        /* JADX WARN: Type inference failed for: r7v0, types: [T, androidx.compose.animation.core.Lx1jI] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0190 -> B:88:0x0196). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r36) {
            /*
                Method dump skipped, instruction units count: 590
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.W7Cnq5.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final boolean ivfTYNl(GU39Hcg gU39Hcg, int i10) {
        return i10 <= gU39Hcg.eLbhX59K() && gU39Hcg.eszJ2B0a() <= i10;
    }

    public static final Object zDWsfFRp(GU39Hcg gU39Hcg, int i10, int i11, int i12, fxz8mb.LNd998w lNd998w, Continuation continuation) {
        Object objIvfTYNl = gU39Hcg.ivfTYNl(new MY3jR(i10, lNd998w, gU39Hcg, i11, i12, null), continuation);
        return objIvfTYNl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIvfTYNl : Unit.INSTANCE;
    }
}
