package com.paytm.sprint.sdk.sdui.engine;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u0004\u0018\u00010!2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\"\u0010#J#\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020&\u0018\u00010%2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b'\u0010(J!\u0010)\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0002\b\u0003\u0018\u00010%2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b)\u0010(J\u0015\u0010*\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b*\u0010+J\u001d\u0010-\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u001e¢\u0006\u0004\b-\u0010.J\u001d\u00101\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010,\u001a\u00020!¢\u0006\u0004\b/\u00100J\u0015\u00103\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u0002¢\u0006\u0004\b3\u00104R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00105\u001a\u0004\b6\u0010\u001dR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u00107\u001a\u0004\b8\u00109R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010:\u001a\u0004\b;\u0010<R#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8\u0006¢\u0006\f\n\u0004\b\f\u0010=\u001a\u0004\b>\u0010?R#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\t8\u0006¢\u0006\f\n\u0004\b\r\u0010=\u001a\u0004\b@\u0010?R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010A\u001a\u0004\bB\u0010CR#\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020&0%8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR#\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020&0%8\u0006¢\u0006\f\n\u0004\bH\u0010E\u001a\u0004\bI\u0010GR#\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020&0%8\u0006¢\u0006\f\n\u0004\bJ\u0010E\u001a\u0004\bK\u0010GR#\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020&0%8\u0006¢\u0006\f\n\u0004\bL\u0010E\u001a\u0004\bM\u0010GR#\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020&0%8\u0006¢\u0006\f\n\u0004\bN\u0010E\u001a\u0004\bO\u0010GR#\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020&0%8\u0006¢\u0006\f\n\u0004\bP\u0010E\u001a\u0004\bQ\u0010GR,\u0010S\u001a\u001a\u0012\u0004\u0012\u00020\u0012\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020&0%0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR*\u0010U\u001a\u0018\u0012\u0004\u0012\u00020\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020!\u0012\u0002\b\u00030%0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010TR \u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010TR \u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020!0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010TR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00120X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00120[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010Z¨\u0006]"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/TransitionController;", "", "", "nodeId", "", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionConfig;", "entries", "", "reducedMotion", "Lkotlin/Function1;", "Lkotlinx/serialization/json/JsonElement;", "", "onFinishDispatch", "resolveSkipWhen", "Lkotlinx/coroutines/QLaNltKD;", "scope", "<init>", "(Ljava/lang/String;Ljava/util/List;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/QLaNltKD;)V", "Lcom/paytm/sprint/sdk/sdui/engine/AnimatableProperty;", "property", "isAnimated", "(Lcom/paytm/sprint/sdk/sdui/engine/AnimatableProperty;)Z", "Lcom/paytm/sprint/sdk/sdui/engine/TextInterpolator;", "contentInterpolator", "()Lcom/paytm/sprint/sdk/sdui/engine/TextInterpolator;", "", "contentDurationMs", "()I", "contentNumberFormat", "()Ljava/lang/String;", "", "currentFloat", "(Lcom/paytm/sprint/sdk/sdui/engine/AnimatableProperty;)Ljava/lang/Float;", "Landroidx/compose/ui/graphics/ANa7XE;", "currentColor-ijrfgN4", "(Lcom/paytm/sprint/sdk/sdui/engine/AnimatableProperty;)Landroidx/compose/ui/graphics/ANa7XE;", "currentColor", "Landroidx/compose/animation/core/MY3jR;", "Landroidx/compose/animation/core/VVpVRy;", "animatableFor", "(Lcom/paytm/sprint/sdk/sdui/engine/AnimatableProperty;)Landroidx/compose/animation/core/MY3jR;", "colorAnimatableFor", "restingFloat", "(Lcom/paytm/sprint/sdk/sdui/engine/AnimatableProperty;)F", "value", "handleBindingChangeFloat", "(Lcom/paytm/sprint/sdk/sdui/engine/AnimatableProperty;F)V", "handleBindingChangeColor-4WTKRHQ", "(Lcom/paytm/sprint/sdk/sdui/engine/AnimatableProperty;J)V", "handleBindingChangeColor", "animationId", "fireManual", "(Ljava/lang/String;)V", "Ljava/lang/String;", "getNodeId", "Ljava/util/List;", "getEntries", "()Ljava/util/List;", "Z", "getReducedMotion", "()Z", "Lkotlin/jvm/functions/Function1;", "getOnFinishDispatch", "()Lkotlin/jvm/functions/Function1;", "getResolveSkipWhen", "Lkotlinx/coroutines/QLaNltKD;", "getScope", "()Lkotlinx/coroutines/QLaNltKD;", "alpha", "Landroidx/compose/animation/core/MY3jR;", "getAlpha", "()Landroidx/compose/animation/core/MY3jR;", "scaleX", "getScaleX", "scaleY", "getScaleY", "rotate", "getRotate", "offsetX", "getOffsetX", "offsetY", "getOffsetY", "", "floatPropAnims", "Ljava/util/Map;", "colorPropAnims", "lastBoundFloat", "lastBoundColor", "", "firstBindingSeen", "Ljava/util/Set;", "", "propertiesTargeted", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TransitionController {
    public static final int $stable = 8;
    private final androidx.compose.animation.core.MY3jR alpha;
    private final Map<AnimatableProperty, androidx.compose.animation.core.MY3jR> colorPropAnims;
    private final List<TransitionConfig> entries;
    private final Set<AnimatableProperty> firstBindingSeen;
    private final Map<AnimatableProperty, androidx.compose.animation.core.MY3jR> floatPropAnims;
    private final Map<AnimatableProperty, androidx.compose.ui.graphics.ANa7XE> lastBoundColor;
    private final Map<AnimatableProperty, Float> lastBoundFloat;
    private final String nodeId;
    private final androidx.compose.animation.core.MY3jR offsetX;
    private final androidx.compose.animation.core.MY3jR offsetY;
    private final Function1<JsonElement, Unit> onFinishDispatch;
    private final Set<AnimatableProperty> propertiesTargeted;
    private final boolean reducedMotion;
    private final Function1<String, Boolean> resolveSkipWhen;
    private final androidx.compose.animation.core.MY3jR rotate;
    private final androidx.compose.animation.core.MY3jR scaleX;
    private final androidx.compose.animation.core.MY3jR scaleY;
    private final kotlinx.coroutines.QLaNltKD scope;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnimatableProperty.values().length];
            try {
                iArr[AnimatableProperty.Alpha.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnimatableProperty.Scale.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnimatableProperty.ScaleX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AnimatableProperty.ScaleY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AnimatableProperty.Rotate.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AnimatableProperty.OffsetX.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AnimatableProperty.OffsetY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AnimatableProperty.CornerRadius.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AnimatableProperty.BorderWidth.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[AnimatableProperty.ShadowElevation.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[AnimatableProperty.Blur.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[AnimatableProperty.FontSize.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[AnimatableProperty.FontWeight.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[AnimatableProperty.LetterSpacing.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[AnimatableProperty.LineHeight.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[AnimatableProperty.Width.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[AnimatableProperty.Height.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[AnimatableProperty.Color.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[AnimatableProperty.BackgroundColor.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[AnimatableProperty.BorderColor.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[AnimatableProperty.Padding.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[AnimatableProperty.Content.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.TransitionController$fireManual$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.TransitionController$fireManual$1", f = "AnimationEngine.kt", i = {}, l = {271}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ TransitionConfig $entry;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TransitionConfig transitionConfig, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$entry = transitionConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TransitionController.this.new AnonymousClass1(this.$entry, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                TransitionController transitionController = TransitionController.this;
                TransitionConfig transitionConfig = this.$entry;
                this.label = 1;
                if (AnimationEngineKt.runEntry(transitionController, transitionConfig, this) == coroutine_suspended) {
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
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.TransitionController$handleBindingChangeFloat$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.TransitionController$handleBindingChangeFloat$1", f = "AnimationEngine.kt", i = {}, l = {228}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25341 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ androidx.compose.animation.core.MY3jR $anim;
        final /* synthetic */ float $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25341(androidx.compose.animation.core.MY3jR mY3jR, float f10, Continuation<? super C25341> continuation) {
            super(2, continuation);
            this.$anim = mY3jR;
            this.$value = f10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25341(this.$anim, this.$value, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.animation.core.MY3jR mY3jR = this.$anim;
                Float fBoxFloat = Boxing.boxFloat(this.$value);
                this.label = 1;
                if (mY3jR.n84TFkA9(fBoxFloat, this) == coroutine_suspended) {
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
            return ((C25341) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.TransitionController$handleBindingChangeFloat$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.TransitionController$handleBindingChangeFloat$2", f = "AnimationEngine.kt", i = {}, l = {236}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ TransitionConfig $entry;
        final /* synthetic */ AnimatableProperty $property;
        final /* synthetic */ float $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TransitionConfig transitionConfig, AnimatableProperty animatableProperty, float f10, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$entry = transitionConfig;
            this.$property = animatableProperty;
            this.$value = f10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TransitionController.this.new AnonymousClass2(this.$entry, this.$property, this.$value, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                TransitionController transitionController = TransitionController.this;
                TransitionConfig transitionConfig = this.$entry;
                AnimatableProperty animatableProperty = this.$property;
                float f10 = this.$value;
                this.label = 1;
                if (AnimationEngineKt.runBindingAnimateFloat(transitionController, transitionConfig, animatableProperty, f10, this) == coroutine_suspended) {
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
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TransitionController(String str, List<TransitionConfig> entries, boolean z10, Function1<? super JsonElement, Unit> onFinishDispatch, Function1<? super String, Boolean> resolveSkipWhen, kotlinx.coroutines.QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(onFinishDispatch, "onFinishDispatch");
        Intrinsics.checkNotNullParameter(resolveSkipWhen, "resolveSkipWhen");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.nodeId = str;
        this.entries = entries;
        this.reducedMotion = z10;
        this.onFinishDispatch = onFinishDispatch;
        this.resolveSkipWhen = resolveSkipWhen;
        this.scope = scope;
        this.alpha = androidx.compose.animation.core.AAnYcst.aXYSYCVY(1.0f, 0.0f, 2, null);
        this.scaleX = androidx.compose.animation.core.AAnYcst.aXYSYCVY(1.0f, 0.0f, 2, null);
        this.scaleY = androidx.compose.animation.core.AAnYcst.aXYSYCVY(1.0f, 0.0f, 2, null);
        this.rotate = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
        this.offsetX = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
        this.offsetY = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
        this.floatPropAnims = new LinkedHashMap();
        this.colorPropAnims = new LinkedHashMap();
        this.lastBoundFloat = new LinkedHashMap();
        this.lastBoundColor = new LinkedHashMap();
        this.firstBindingSeen = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = entries.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList, ((TransitionConfig) it2.next()).getProperties());
        }
        this.propertiesTargeted = CollectionsKt.toSet(arrayList);
    }

    public final androidx.compose.animation.core.MY3jR animatableFor(AnimatableProperty property) {
        Intrinsics.checkNotNullParameter(property, "property");
        switch (WhenMappings.$EnumSwitchMapping$0[property.ordinal()]) {
            case 1:
                return this.alpha;
            case 2:
            case 3:
                return this.scaleX;
            case 4:
                return this.scaleY;
            case 5:
                return this.rotate;
            case 6:
                return this.offsetX;
            case 7:
                return this.offsetY;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                Map<AnimatableProperty, androidx.compose.animation.core.MY3jR> map = this.floatPropAnims;
                androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY = map.get(property);
                if (mY3jRAXYSYCVY == null) {
                    mY3jRAXYSYCVY = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                    map.put(property, mY3jRAXYSYCVY);
                }
                return mY3jRAXYSYCVY;
            case 18:
            case 19:
            case 20:
                return null;
            case 21:
                Map<AnimatableProperty, androidx.compose.animation.core.MY3jR> map2 = this.floatPropAnims;
                androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY2 = map2.get(property);
                if (mY3jRAXYSYCVY2 == null) {
                    mY3jRAXYSYCVY2 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                    map2.put(property, mY3jRAXYSYCVY2);
                }
                return mY3jRAXYSYCVY2;
            case 22:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final androidx.compose.animation.core.MY3jR colorAnimatableFor(AnimatableProperty property) {
        Intrinsics.checkNotNullParameter(property, "property");
        switch (WhenMappings.$EnumSwitchMapping$0[property.ordinal()]) {
            case 18:
            case 19:
            case 20:
                Map<AnimatableProperty, androidx.compose.animation.core.MY3jR> map = this.colorPropAnims;
                androidx.compose.animation.core.MY3jR mY3jR = map.get(property);
                if (mY3jR == null) {
                    androidx.compose.ui.graphics.ANa7XE.MY3jR mY3jR2 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY;
                    androidx.compose.animation.core.MY3jR mY3jR3 = new androidx.compose.animation.core.MY3jR(androidx.compose.ui.graphics.ANa7XE.rjljd6i(mY3jR2.ivfTYNl()), AnimationEngineKt.getVectorConverter(mY3jR2), null, null, 12, null);
                    map.put(property, mY3jR3);
                    mY3jR = mY3jR3;
                }
                return mY3jR;
            default:
                return null;
        }
    }

    public final int contentDurationMs() {
        Object next;
        Iterator<T> it2 = this.entries.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((TransitionConfig) next).getProperties().contains(AnimatableProperty.Content));
        TransitionConfig transitionConfig = (TransitionConfig) next;
        if (transitionConfig == null) {
            return 300;
        }
        TransitionSpec spec = transitionConfig.getSpec();
        TransitionSpec.Tween tween = spec instanceof TransitionSpec.Tween ? (TransitionSpec.Tween) spec : null;
        if (tween != null) {
            return tween.getDurationMs();
        }
        return 300;
    }

    public final TextInterpolator contentInterpolator() {
        Object next;
        if (!this.propertiesTargeted.contains(AnimatableProperty.Content)) {
            return null;
        }
        Iterator<T> it2 = this.entries.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((TransitionConfig) next).getProperties().contains(AnimatableProperty.Content));
        TransitionConfig transitionConfig = (TransitionConfig) next;
        if (transitionConfig != null) {
            return transitionConfig.getInterpolator();
        }
        return null;
    }

    public final String contentNumberFormat() {
        Object next;
        String numberFormat;
        Iterator<T> it2 = this.entries.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((TransitionConfig) next).getProperties().contains(AnimatableProperty.Content));
        TransitionConfig transitionConfig = (TransitionConfig) next;
        return (transitionConfig == null || (numberFormat = transitionConfig.getNumberFormat()) == null) ? "{0}" : numberFormat;
    }

    /* JADX INFO: renamed from: currentColor-ijrfgN4, reason: not valid java name */
    public final androidx.compose.ui.graphics.ANa7XE m377currentColorijrfgN4(AnimatableProperty property) {
        androidx.compose.animation.core.MY3jR mY3jR;
        Intrinsics.checkNotNullParameter(property, "property");
        if (this.propertiesTargeted.contains(property) && (mY3jR = this.colorPropAnims.get(property)) != null) {
            return (androidx.compose.ui.graphics.ANa7XE) mY3jR.uYRSwDm();
        }
        return null;
    }

    public final Float currentFloat(AnimatableProperty property) {
        Intrinsics.checkNotNullParameter(property, "property");
        if (!this.propertiesTargeted.contains(property)) {
            return null;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[property.ordinal()]) {
            case 1:
                return (Float) this.alpha.uYRSwDm();
            case 2:
            case 3:
                return (Float) this.scaleX.uYRSwDm();
            case 4:
                return (Float) this.scaleY.uYRSwDm();
            case 5:
                return (Float) this.rotate.uYRSwDm();
            case 6:
                return (Float) this.offsetX.uYRSwDm();
            case 7:
                return (Float) this.offsetY.uYRSwDm();
            default:
                androidx.compose.animation.core.MY3jR mY3jR = this.floatPropAnims.get(property);
                if (mY3jR != null) {
                    return (Float) mY3jR.uYRSwDm();
                }
                return null;
        }
    }

    public final void fireManual(String animationId) {
        Intrinsics.checkNotNullParameter(animationId, "animationId");
        for (TransitionConfig transitionConfig : this.entries) {
            if (Intrinsics.areEqual(transitionConfig.getId(), animationId)) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(this.scope, null, null, new AnonymousClass1(transitionConfig, null), 3, null);
            }
        }
    }

    public final androidx.compose.animation.core.MY3jR getAlpha() {
        return this.alpha;
    }

    public final List<TransitionConfig> getEntries() {
        return this.entries;
    }

    public final String getNodeId() {
        return this.nodeId;
    }

    public final androidx.compose.animation.core.MY3jR getOffsetX() {
        return this.offsetX;
    }

    public final androidx.compose.animation.core.MY3jR getOffsetY() {
        return this.offsetY;
    }

    public final Function1<JsonElement, Unit> getOnFinishDispatch() {
        return this.onFinishDispatch;
    }

    public final boolean getReducedMotion() {
        return this.reducedMotion;
    }

    public final Function1<String, Boolean> getResolveSkipWhen() {
        return this.resolveSkipWhen;
    }

    public final androidx.compose.animation.core.MY3jR getRotate() {
        return this.rotate;
    }

    public final androidx.compose.animation.core.MY3jR getScaleX() {
        return this.scaleX;
    }

    public final androidx.compose.animation.core.MY3jR getScaleY() {
        return this.scaleY;
    }

    public final kotlinx.coroutines.QLaNltKD getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: handleBindingChangeColor-4WTKRHQ, reason: not valid java name */
    public final void m378handleBindingChangeColor4WTKRHQ(AnimatableProperty property, long value) {
        Intrinsics.checkNotNullParameter(property, "property");
        androidx.compose.ui.graphics.ANa7XE aNa7XE = this.lastBoundColor.get(property);
        this.lastBoundColor.put(property, androidx.compose.ui.graphics.ANa7XE.rjljd6i(value));
        if (aNa7XE == null ? false : androidx.compose.ui.graphics.ANa7XE.yxejkub(aNa7XE.sMxPLer(), value)) {
            return;
        }
        boolean zContains = this.firstBindingSeen.contains(property);
        this.firstBindingSeen.add(property);
        if (!zContains) {
            androidx.compose.animation.core.MY3jR mY3jRColorAnimatableFor = colorAnimatableFor(property);
            if (mY3jRColorAnimatableFor == null) {
                return;
            }
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.scope, null, null, new TransitionController$handleBindingChangeColor$1(mY3jRColorAnimatableFor, value, null), 3, null);
            return;
        }
        for (TransitionConfig transitionConfig : this.entries) {
            if (transitionConfig.getTrigger() == TransitionTrigger.OnBindingChange && transitionConfig.getProperties().contains(property)) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(this.scope, null, null, new TransitionController$handleBindingChangeColor$2(this, transitionConfig, property, value, null), 3, null);
            }
        }
    }

    public final void handleBindingChangeFloat(AnimatableProperty property, float value) {
        Intrinsics.checkNotNullParameter(property, "property");
        Float f10 = this.lastBoundFloat.get(property);
        this.lastBoundFloat.put(property, Float.valueOf(value));
        if (Intrinsics.areEqual(f10, value)) {
            return;
        }
        boolean zContains = this.firstBindingSeen.contains(property);
        this.firstBindingSeen.add(property);
        if (!zContains) {
            androidx.compose.animation.core.MY3jR mY3jRAnimatableFor = animatableFor(property);
            if (mY3jRAnimatableFor == null) {
                return;
            }
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.scope, null, null, new C25341(mY3jRAnimatableFor, value, null), 3, null);
            return;
        }
        for (TransitionConfig transitionConfig : this.entries) {
            if (transitionConfig.getTrigger() == TransitionTrigger.OnBindingChange && transitionConfig.getProperties().contains(property)) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(this.scope, null, null, new AnonymousClass2(transitionConfig, property, value, null), 3, null);
            }
        }
    }

    public final boolean isAnimated(AnimatableProperty property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return this.propertiesTargeted.contains(property);
    }

    public final float restingFloat(AnimatableProperty property) {
        Intrinsics.checkNotNullParameter(property, "property");
        int i10 = WhenMappings.$EnumSwitchMapping$0[property.ordinal()];
        return (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? 1.0f : 0.0f;
    }
}
