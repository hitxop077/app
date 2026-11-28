package net.one97.storefront.view.customviews.bonusextension;

import androidx.compose.animation.core.AjKBk;
import androidx.compose.animation.core.ZKBAd;
import androidx.compose.runtime.FjjWA4N;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1", f = "BonusTimerExtensionBlock.kt", i = {0}, l = {316}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"})
public final class BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ androidx.compose.animation.core.MY3jR $bonusAlpha;
    final /* synthetic */ androidx.compose.animation.core.MY3jR $bonusOffsetDp;
    final /* synthetic */ androidx.compose.animation.core.MY3jR $bonusSlotHeightDp;
    final /* synthetic */ FjjWA4N $bonusTextVisible$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1$1", f = "BonusTimerExtensionBlock.kt", i = {}, l = {318}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ androidx.compose.animation.core.MY3jR $bonusOffsetDp;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(androidx.compose.animation.core.MY3jR mY3jR, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$bonusOffsetDp = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$bonusOffsetDp, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.animation.core.MY3jR mY3jR = this.$bonusOffsetDp;
                Float fBoxFloat = Boxing.boxFloat(0.0f);
                AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(300, 0, null, 6, null);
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1$2", f = "BonusTimerExtensionBlock.kt", i = {}, l = {321}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ androidx.compose.animation.core.MY3jR $bonusAlpha;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(androidx.compose.animation.core.MY3jR mY3jR, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$bonusAlpha = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$bonusAlpha, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.animation.core.MY3jR mY3jR = this.$bonusAlpha;
                Float fBoxFloat = Boxing.boxFloat(1.0f);
                AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(300, 0, null, 6, null);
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1$3", f = "BonusTimerExtensionBlock.kt", i = {}, l = {324}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ androidx.compose.animation.core.MY3jR $bonusSlotHeightDp;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(androidx.compose.animation.core.MY3jR mY3jR, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$bonusSlotHeightDp = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$bonusSlotHeightDp, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.animation.core.MY3jR mY3jR = this.$bonusSlotHeightDp;
                Float fBoxFloat = Boxing.boxFloat(BonusTimerExtensionBlockKt.BONUS_SLOT_NATURAL_HEIGHT_DP);
                AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(300, 0, null, 6, null);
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1$4", f = "BonusTimerExtensionBlock.kt", i = {}, l = {336}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ androidx.compose.animation.core.MY3jR $bonusOffsetDp;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(androidx.compose.animation.core.MY3jR mY3jR, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$bonusOffsetDp = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$bonusOffsetDp, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.animation.core.MY3jR mY3jR = this.$bonusOffsetDp;
                Float fBoxFloat = Boxing.boxFloat(-BonusTimerExtensionBlockKt.BONUS_EXIT_SLIDE_DISTANCE_DP);
                AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(400, 0, ZKBAd.zDWsfFRp(), 2, null);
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1$5, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1$5", f = "BonusTimerExtensionBlock.kt", i = {}, l = {342}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ androidx.compose.animation.core.MY3jR $bonusAlpha;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(androidx.compose.animation.core.MY3jR mY3jR, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$bonusAlpha = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(this.$bonusAlpha, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.animation.core.MY3jR mY3jR = this.$bonusAlpha;
                Float fBoxFloat = Boxing.boxFloat(0.0f);
                AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(400, 0, null, 6, null);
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1$6, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1$6", f = "BonusTimerExtensionBlock.kt", i = {}, l = {345}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass6 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ androidx.compose.animation.core.MY3jR $bonusSlotHeightDp;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(androidx.compose.animation.core.MY3jR mY3jR, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$bonusSlotHeightDp = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass6(this.$bonusSlotHeightDp, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.animation.core.MY3jR mY3jR = this.$bonusSlotHeightDp;
                Float fBoxFloat = Boxing.boxFloat(BonusTimerExtensionBlockKt.TIMER_BOTTOM_NATURAL_PADDING_DP);
                AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(400, 0, ZKBAd.zDWsfFRp(), 2, null);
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass6) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1(androidx.compose.animation.core.MY3jR mY3jR, FjjWA4N fjjWA4N, androidx.compose.animation.core.MY3jR mY3jR2, androidx.compose.animation.core.MY3jR mY3jR3, Continuation<? super BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1> continuation) {
        super(2, continuation);
        this.$bonusOffsetDp = mY3jR;
        this.$bonusTextVisible$delegate = fjjWA4N;
        this.$bonusAlpha = mY3jR2;
        this.$bonusSlotHeightDp = mY3jR3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1 bonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1 = new BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1(this.$bonusOffsetDp, this.$bonusTextVisible$delegate, this.$bonusAlpha, this.$bonusSlotHeightDp, continuation);
        bonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1.L$0 = obj;
        return bonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        QLaNltKD qLaNltKD;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            QLaNltKD qLaNltKD2 = (QLaNltKD) this.L$0;
            if (BonusTimerExtensionBlockKt.BonusTimerExtensionBlock$lambda$6(this.$bonusTextVisible$delegate)) {
                androidx.compose.animation.core.MY3jR mY3jR = this.$bonusOffsetDp;
                Float fBoxFloat = Boxing.boxFloat(BonusTimerExtensionBlockKt.BONUS_SLOT_NATURAL_HEIGHT_DP);
                this.L$0 = qLaNltKD2;
                this.label = 1;
                if (mY3jR.n84TFkA9(fBoxFloat, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                qLaNltKD = qLaNltKD2;
            } else {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD2, null, null, new AnonymousClass4(this.$bonusOffsetDp, null), 3, null);
                kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD2, null, null, new AnonymousClass5(this.$bonusAlpha, null), 3, null);
                kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD2, null, null, new AnonymousClass6(this.$bonusSlotHeightDp, null), 3, null);
            }
            return Unit.INSTANCE;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        QLaNltKD qLaNltKD3 = (QLaNltKD) this.L$0;
        ResultKt.throwOnFailure(obj);
        qLaNltKD = qLaNltKD3;
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new AnonymousClass1(this.$bonusOffsetDp, null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new AnonymousClass2(this.$bonusAlpha, null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new AnonymousClass3(this.$bonusSlotHeightDp, null), 3, null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$3$4$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
