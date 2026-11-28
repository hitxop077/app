package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aç\u0001\u0010\u001c\u001a\u0004\u0018\u00010\u00192\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\fH\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001aA\u0010\"\u001a\u00020\u001d*\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010%\u001a\u00020\b*\u00020$H\u0002¢\u0006\u0004\b%\u0010&\u001a\u001f\u0010)\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010(\u001a\u00020'H\u0000¢\u0006\u0004\b)\u0010*\u001a \u0010-\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010,\u001a\u00020+H\u0080@¢\u0006\u0004\b-\u0010.\u001aT\u00108\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010,\u001a\u00020+2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u0002000/2\u0006\u00103\u001a\u0002022\u000e\u00105\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u0001042\u0006\u00107\u001a\u000206H\u0082@¢\u0006\u0004\b8\u00109\u001a@\u0010;\u001a\u00020\u00062\u0010\u00101\u001a\f\u0012\u0004\u0012\u00020\n\u0012\u0002\b\u00030/2\u0006\u0010,\u001a\u00020+2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\n042\u0006\u00107\u001a\u000206H\u0082@¢\u0006\u0004\b;\u0010<\u001a0\u0010>\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010,\u001a\u00020+2\u0006\u00103\u001a\u0002022\u0006\u0010=\u001a\u00020\fH\u0080@¢\u0006\u0004\b>\u0010?\u001a0\u0010B\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010,\u001a\u00020+2\u0006\u00103\u001a\u0002022\u0006\u0010=\u001a\u00020\nH\u0080@¢\u0006\u0004\b@\u0010A\u001a \u0010C\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010,\u001a\u00020+H\u0082@¢\u0006\u0004\bC\u0010.\u001a\u001b\u0010F\u001a\b\u0012\u0004\u0012\u00020\f0E*\u0004\u0018\u00010DH\u0002¢\u0006\u0004\bF\u0010G\u001a\u0017\u0010K\u001a\u00020J2\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bK\u0010L\u001a\u0015\u0010N\u001a\u0004\u0018\u00010\f*\u00020MH\u0002¢\u0006\u0004\bN\u0010O\u001a\u0015\u0010P\u001a\u0004\u0018\u00010\n*\u00020\u0000H\u0000¢\u0006\u0004\bP\u0010Q\"\"\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190R8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\" \u0010W\u001a\b\u0012\u0004\u0012\u00020\f0R8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bW\u0010T\u001a\u0004\bX\u0010V\" \u0010Y\u001a\b\u0012\u0004\u0012\u00020\b0R8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bY\u0010T\u001a\u0004\bZ\u0010V\"X\u0010a\u001a@\u0012<\u0012:\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\\\u0012\b\b]\u0012\u0004\b\b(^\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\\\u0012\b\b]\u0012\u0004\b\b(_\u0012\u0004\u0012\u00020\u0006\u0018\u00010[j\u0004\u0018\u0001``0R8\u0000X\u0080\u0004¢\u0006\f\n\u0004\ba\u0010T\u001a\u0004\bb\u0010V\" \u0010e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020d0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010f\"$\u0010j\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020d0c*\u00020g8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u0010i*l\b\u0000\u0010k\"2\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\\\u0012\b\b]\u0012\u0004\b\b(^\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\\\u0012\b\b]\u0012\u0004\b\b(_\u0012\u0004\u0012\u00020\u00060[22\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\\\u0012\b\b]\u0012\u0004\b\b(^\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\\\u0012\b\b]\u0012\u0004\b\b(_\u0012\u0004\u0012\u00020\u00060[¨\u0006l"}, d2 = {"", "nodeId", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "transitions", "Lkotlin/Function1;", "Lkotlinx/serialization/json/JsonElement;", "", "onFinishDispatch", "", "resolveSkipWhen", "Landroidx/compose/ui/graphics/ANa7XE;", "initialBackgroundColor", "", "initialCornerRadiusDp", "initialAlpha", "initialOffsetX", "initialOffsetY", "initialRotate", "initialScaleX", "initialScaleY", "initialBorderColor", "initialBorderWidthDp", "initialShadowElevationDp", "initialWidthDp", "initialHeightDp", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionController;", "rememberTransitionController-AXhT8Zw", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/ANa7XE;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Landroidx/compose/ui/graphics/ANa7XE;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Landroidx/compose/runtime/SFMiYa;III)Lcom/paytm/sprint/sdk/sdui/engine/TransitionController;", "rememberTransitionController", "Landroidx/compose/ui/JQAVH;", "controller", "staticCornerRadiusDp", "staticBorderColorHex", "staticBorderWidthDp", "applyTransitions", "(Landroidx/compose/ui/JQAVH;Lcom/paytm/sprint/sdk/sdui/engine/TransitionController;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;)Landroidx/compose/ui/JQAVH;", "Landroidx/compose/ui/input/pointer/IMpOqqn;", "movedBeyondSlop", "(Landroidx/compose/ui/input/pointer/IMpOqqn;)Z", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionTrigger;", "trigger", "fireTrigger", "(Lcom/paytm/sprint/sdk/sdui/engine/TransitionController;Lcom/paytm/sprint/sdk/sdui/engine/TransitionTrigger;)V", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionConfig;", "entry", "runEntry", "(Lcom/paytm/sprint/sdk/sdui/engine/TransitionController;Lcom/paytm/sprint/sdk/sdui/engine/TransitionConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/animation/core/MY3jR;", "Landroidx/compose/animation/core/VVpVRy;", "anim", "Lcom/paytm/sprint/sdk/sdui/engine/AnimatableProperty;", "property", "", "keyframeValues", "Lcom/paytm/sprint/sdk/sdui/engine/LoopConfig;", SFConstants.LOOP, "runFloatProperty", "(Lcom/paytm/sprint/sdk/sdui/engine/TransitionController;Lcom/paytm/sprint/sdk/sdui/engine/TransitionConfig;Landroidx/compose/animation/core/MY3jR;Lcom/paytm/sprint/sdk/sdui/engine/AnimatableProperty;Ljava/util/List;Lcom/paytm/sprint/sdk/sdui/engine/LoopConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "colors", "runColorProperty", "(Landroidx/compose/animation/core/MY3jR;Lcom/paytm/sprint/sdk/sdui/engine/TransitionConfig;Ljava/util/List;Lcom/paytm/sprint/sdk/sdui/engine/LoopConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "target", "runBindingAnimateFloat", "(Lcom/paytm/sprint/sdk/sdui/engine/TransitionController;Lcom/paytm/sprint/sdk/sdui/engine/TransitionConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimatableProperty;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runBindingAnimateColor-42QJj7c", "(Lcom/paytm/sprint/sdk/sdui/engine/TransitionController;Lcom/paytm/sprint/sdk/sdui/engine/TransitionConfig;Lcom/paytm/sprint/sdk/sdui/engine/AnimatableProperty;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runBindingAnimateColor", "snapToFinal", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionSpec;", "Landroidx/compose/animation/core/HicDZW;", "toComposeFloatSpec", "(Lcom/paytm/sprint/sdk/sdui/engine/TransitionSpec;)Landroidx/compose/animation/core/HicDZW;", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionEasing;", "e", "Landroidx/compose/animation/core/ItX6BnZf;", "composeEasing", "(Lcom/paytm/sprint/sdk/sdui/engine/TransitionEasing;)Landroidx/compose/animation/core/ItX6BnZf;", "Lkotlinx/serialization/json/JsonPrimitive;", "toFloatOrNull", "(Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/Float;", "parseHexColor", "(Ljava/lang/String;)Landroidx/compose/ui/graphics/ANa7XE;", "Landroidx/compose/runtime/HUx1xD;", "LocalTransitionController", "Landroidx/compose/runtime/HUx1xD;", "getLocalTransitionController", "()Landroidx/compose/runtime/HUx1xD;", "LocalScrollProgress", "getLocalScrollProgress", "LocalListItemViewportVisible", "getLocalListItemViewportVisible", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "targetId", "animationId", "Lcom/paytm/sprint/sdk/sdui/engine/TriggerAnimationCallback;", "LocalTriggerAnimation", "getLocalTriggerAnimation", "Landroidx/compose/animation/core/Wg91SLQ;", "Landroidx/compose/animation/core/VI3TfJlk;", "ColorRgbaVectorConverter", "Landroidx/compose/animation/core/Wg91SLQ;", "Landroidx/compose/ui/graphics/ANa7XE$MY3jR;", "getVectorConverter", "(Landroidx/compose/ui/graphics/ANa7XE$MY3jR;)Landroidx/compose/animation/core/Wg91SLQ;", "VectorConverter", "TriggerAnimationCallback", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AnimationEngineKt {
    private static final androidx.compose.runtime.HUx1xD LocalTransitionController = androidx.compose.runtime.LksRT6.osx7Pl0E(new Function0() { // from class: com.paytm.sprint.sdk.sdui.engine.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AnimationEngineKt.LocalTransitionController$lambda$0();
        }
    });
    private static final androidx.compose.runtime.HUx1xD LocalScrollProgress = androidx.compose.runtime.LksRT6.zDWsfFRp(null, new Function0() { // from class: com.paytm.sprint.sdk.sdui.engine.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Float.valueOf(AnimationEngineKt.LocalScrollProgress$lambda$1());
        }
    }, 1, null);
    private static final androidx.compose.runtime.HUx1xD LocalListItemViewportVisible = androidx.compose.runtime.LksRT6.zDWsfFRp(null, new Function0() { // from class: com.paytm.sprint.sdk.sdui.engine.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(AnimationEngineKt.LocalListItemViewportVisible$lambda$2());
        }
    }, 1, null);
    private static final androidx.compose.runtime.HUx1xD LocalTriggerAnimation = androidx.compose.runtime.LksRT6.osx7Pl0E(new Function0() { // from class: com.paytm.sprint.sdk.sdui.engine.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AnimationEngineKt.LocalTriggerAnimation$lambda$3();
        }
    });
    private static final androidx.compose.animation.core.Wg91SLQ ColorRgbaVectorConverter = androidx.compose.animation.core.FjjWA4N.eszJ2B0a(new Function1<androidx.compose.ui.graphics.ANa7XE, androidx.compose.animation.core.VI3TfJlk>() { // from class: com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt$ColorRgbaVectorConverter$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ androidx.compose.animation.core.VI3TfJlk invoke(androidx.compose.ui.graphics.ANa7XE aNa7XE) {
            return m360invoke8_81llA(aNa7XE.sMxPLer());
        }

        /* JADX INFO: renamed from: invoke-8_81llA, reason: not valid java name */
        public final androidx.compose.animation.core.VI3TfJlk m360invoke8_81llA(long j10) {
            return new androidx.compose.animation.core.VI3TfJlk(androidx.compose.ui.graphics.ANa7XE.oyaOvpOs(j10), androidx.compose.ui.graphics.ANa7XE.rtsRj(j10), androidx.compose.ui.graphics.ANa7XE.rJCQt16(j10), androidx.compose.ui.graphics.ANa7XE.mTWLV(j10));
        }
    }, new Function1<androidx.compose.animation.core.VI3TfJlk, androidx.compose.ui.graphics.ANa7XE>() { // from class: com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt$ColorRgbaVectorConverter$2
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ androidx.compose.ui.graphics.ANa7XE invoke(androidx.compose.animation.core.VI3TfJlk vI3TfJlk) {
            return androidx.compose.ui.graphics.ANa7XE.rjljd6i(m361invokevNxB06k(vI3TfJlk));
        }

        /* JADX INFO: renamed from: invoke-vNxB06k, reason: not valid java name */
        public final long m361invokevNxB06k(androidx.compose.animation.core.VI3TfJlk v10) {
            Intrinsics.checkNotNullParameter(v10, "v");
            return androidx.compose.ui.graphics.IvVqPzQ.ivfTYNl(RangesKt.coerceIn(v10.osx7Pl0E(), 0.0f, 1.0f), RangesKt.coerceIn(v10.dUI84(), 0.0f, 1.0f), RangesKt.coerceIn(v10.oZ7qYn(), 0.0f, 1.0f), RangesKt.coerceIn(v10.rjljd6i(), 0.0f, 1.0f), null, 16, null);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TransitionEasing.values().length];
            try {
                iArr[TransitionEasing.Linear.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransitionEasing.EaseIn.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TransitionEasing.EaseOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TransitionEasing.EaseInOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TransitionEasing.Anticipate.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TransitionEasing.Overshoot.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt$applyTransitions$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/RNKsLmd;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/RNKsLmd;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt$applyTransitions$2", f = "AnimationEngine.kt", i = {}, l = {481}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<androidx.compose.ui.input.pointer.RNKsLmd, Continuation<? super Unit>, Object> {
        final /* synthetic */ TransitionController $controller;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt$applyTransitions$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/AAnYcst;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/AAnYcst;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt$applyTransitions$2$1", f = "AnimationEngine.kt", i = {0, 1, 1, 1, 1}, l = {483, 496}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope", "$this$awaitPointerEventScope", "downTimeMs", "tapEligible", "longPressFired"}, s = {"L$0", "L$0", "J$0", "I$0", "I$1"})
        public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.AAnYcst, Continuation<? super Unit>, Object> {
            final /* synthetic */ TransitionController $controller;
            int I$0;
            int I$1;
            long J$0;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(TransitionController transitionController, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$controller = transitionController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$controller, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.ui.input.pointer.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:38:0x00d5  */
            /* JADX WARN: Code duplicated, block: B:73:0x00c9 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:74:0x00e1 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:75:? A[LOOP:2: B:36:0x00cf->B:75:?, LOOP_END, SYNTHETIC] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005b -> B:11:0x003b). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0066 -> B:11:0x003b). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00a3 -> B:30:0x00a6). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r19) {
                /*
                    Method dump skipped, instruction units count: 317
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt.AnonymousClass2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TransitionController transitionController, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$controller = transitionController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$controller, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = (androidx.compose.ui.input.pointer.RNKsLmd) this.L$0;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$controller, null);
                this.label = 1;
                if (rNKsLmd.jQ1un5PA(anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt$fireTrigger$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt$fireTrigger$1", f = "AnimationEngine.kt", i = {}, l = {530}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ TransitionController $controller;
        final /* synthetic */ TransitionConfig $entry;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TransitionController transitionController, TransitionConfig transitionConfig, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$controller = transitionController;
            this.$entry = transitionConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$controller, this.$entry, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                TransitionController transitionController = this.$controller;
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

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt$runBindingAnimateFloat$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt", f = "AnimationEngine.kt", i = {2, 2}, l = {670, 674, 678}, m = "runBindingAnimateFloat", n = {"controller", "entry"}, s = {"L$0", "L$1"})
    public static final class C24981 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C24981(Continuation<? super C24981> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimationEngineKt.runBindingAnimateFloat(null, null, null, 0.0f, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt$runColorProperty$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt", f = "AnimationEngine.kt", i = {0, 0, 0, 0, 2, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 5, 5, 5}, l = {637, 641, 645, 646, 651, 652, 655}, m = "runColorProperty", n = {"anim", "colors", SFConstants.LOOP, "kfSpec", "anim", "colors", SFConstants.LOOP, "kfSpec", "iteration", "anim", "colors", SFConstants.LOOP, "kfSpec", "anim", "colors", "kfSpec", "anim", "colors", "kfSpec"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "I$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    public static final class C24991 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C24991(Continuation<? super C24991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimationEngineKt.runColorProperty(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt$runEntry$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt", f = "AnimationEngine.kt", i = {2, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {543, p497q7.SFMiYa.OTP_API_REQ_CODE, 559, 565}, m = "runEntry", n = {"controller", "entry", "keyframeValues", "keyframeColors", SFConstants.LOOP, "controller", "entry", "keyframeValues", "keyframeColors", SFConstants.LOOP}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"})
    public static final class C25001 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C25001(Continuation<? super C25001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimationEngineKt.runEntry(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt$runFloatProperty$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt", f = "AnimationEngine.kt", i = {0, 0, 0, 0, 2, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 5, 5, 5}, l = {SFConstants.ITEM_TYPE_VOUCHER, 597, 604, p497q7.SFMiYa.UTILITY_AMOUNT_SELECTION_REQ_CODE, 610, 611, 614, 617}, m = "runFloatProperty", n = {"anim", "keyframeValues", SFConstants.LOOP, "kfSpec", "anim", "keyframeValues", SFConstants.LOOP, "kfSpec", "iteration", "anim", "keyframeValues", SFConstants.LOOP, "kfSpec", "anim", "keyframeValues", "kfSpec", "anim", "keyframeValues", "kfSpec"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "I$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    public static final class C25011 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C25011(Continuation<? super C25011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimationEngineKt.runFloatProperty(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt$snapToFinal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt", f = "AnimationEngine.kt", i = {0, 0, 0, 1, 1}, l = {707, 711}, m = "snapToFinal", n = {"controller", "entry", "property", "controller", "entry"}, s = {"L$0", "L$1", "L$3", "L$0", "L$1"})
    public static final class C25021 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C25021(Continuation<? super C25021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimationEngineKt.snapToFinal(null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LocalListItemViewportVisible$lambda$2() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float LocalScrollProgress$lambda$1() {
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TransitionController LocalTransitionController$lambda$0() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function2 LocalTriggerAnimation$lambda$3() {
        return null;
    }

    public static final androidx.compose.ui.JQAVH applyTransitions(androidx.compose.ui.JQAVH jqavh, final TransitionController transitionController, Float f10, String str, Float f11) {
        r11p5ikb.W7Cnq5 w7Cnq5IvfTYNl;
        Float fCurrentFloat;
        Float fCurrentFloat2;
        androidx.compose.ui.graphics.ANa7XE aNa7XEM377currentColorijrfgN4;
        Float fCurrentFloat3;
        r11p5ikb.W7Cnq5 w7Cnq5IvfTYNl2;
        Float fCurrentFloat4;
        Float fCurrentFloat5;
        androidx.compose.ui.JQAVH jqavhRjljd6i = jqavh;
        Intrinsics.checkNotNullParameter(jqavhRjljd6i, "<this>");
        if (transitionController == null) {
            return jqavhRjljd6i;
        }
        Float fCurrentFloat6 = transitionController.currentFloat(AnimatableProperty.CornerRadius);
        if (fCurrentFloat6 == null) {
            fCurrentFloat6 = f10;
        }
        AnimatableProperty animatableProperty = AnimatableProperty.Width;
        if (transitionController.isAnimated(animatableProperty) && (fCurrentFloat5 = transitionController.currentFloat(animatableProperty)) != null && fCurrentFloat5.floatValue() >= 0.0f) {
            jqavhRjljd6i = androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(jqavhRjljd6i, fxz8mb.GU39Hcg.qLLw0g(fCurrentFloat5.floatValue()));
        }
        AnimatableProperty animatableProperty2 = AnimatableProperty.Height;
        if (transitionController.isAnimated(animatableProperty2) && (fCurrentFloat4 = transitionController.currentFloat(animatableProperty2)) != null && fCurrentFloat4.floatValue() >= 0.0f) {
            jqavhRjljd6i = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(jqavhRjljd6i, fxz8mb.GU39Hcg.qLLw0g(fCurrentFloat4.floatValue()));
        }
        androidx.compose.ui.JQAVH jqavhAXYSYCVY = jqavhRjljd6i;
        AnimatableProperty animatableProperty3 = AnimatableProperty.ShadowElevation;
        if (transitionController.isAnimated(animatableProperty3) && (fCurrentFloat3 = transitionController.currentFloat(animatableProperty3)) != null && fCurrentFloat3.floatValue() > 0.0f) {
            if (fCurrentFloat6 == null || (w7Cnq5IvfTYNl2 = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(fCurrentFloat6.floatValue()))) == null) {
                w7Cnq5IvfTYNl2 = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(0));
            }
            jqavhAXYSYCVY = androidx.compose.ui.draw.AXWzg4r.aXYSYCVY(jqavhAXYSYCVY, fxz8mb.GU39Hcg.qLLw0g(fCurrentFloat3.floatValue()), w7Cnq5IvfTYNl2, false, 0L, 0L, 28, null);
        }
        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = jqavhAXYSYCVY;
        AnimatableProperty animatableProperty4 = AnimatableProperty.BackgroundColor;
        if (transitionController.isAnimated(animatableProperty4) && (aNa7XEM377currentColorijrfgN4 = transitionController.m377currentColorijrfgN4(animatableProperty4)) != null) {
            jqavhOsx7Pl0E = (fCurrentFloat6 == null || fCurrentFloat6.floatValue() <= 0.0f) ? androidx.compose.foundation.N1vNRFSd.zDWsfFRp(jqavhOsx7Pl0E, aNa7XEM377currentColorijrfgN4.sMxPLer(), null, 2, null) : androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhOsx7Pl0E, aNa7XEM377currentColorijrfgN4.sMxPLer(), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(fCurrentFloat6.floatValue())));
        }
        AnimatableProperty animatableProperty5 = AnimatableProperty.BorderColor;
        boolean zIsAnimated = transitionController.isAnimated(animatableProperty5);
        AnimatableProperty animatableProperty6 = AnimatableProperty.BorderWidth;
        boolean zIsAnimated2 = transitionController.isAnimated(animatableProperty6);
        if (zIsAnimated || zIsAnimated2) {
            androidx.compose.ui.graphics.ANa7XE aNa7XEM377currentColorijrfgN5 = transitionController.m377currentColorijrfgN4(animatableProperty5);
            Float fCurrentFloat7 = transitionController.currentFloat(animatableProperty6);
            if (aNa7XEM377currentColorijrfgN5 == null) {
                aNa7XEM377currentColorijrfgN5 = str != null ? parseHexColor(str) : null;
            }
            if (fCurrentFloat7 == null) {
                fCurrentFloat7 = f11;
            }
            if (aNa7XEM377currentColorijrfgN5 != null && fCurrentFloat7 != null && fCurrentFloat7.floatValue() > 0.0f) {
                if (fCurrentFloat6 == null || (w7Cnq5IvfTYNl = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(fCurrentFloat6.floatValue()))) == null) {
                    w7Cnq5IvfTYNl = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(0));
                }
                jqavhOsx7Pl0E = androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhOsx7Pl0E, fxz8mb.GU39Hcg.qLLw0g(fCurrentFloat7.floatValue()), aNa7XEM377currentColorijrfgN5.sMxPLer(), w7Cnq5IvfTYNl);
            }
        }
        AnimatableProperty animatableProperty7 = AnimatableProperty.Blur;
        if (transitionController.isAnimated(animatableProperty7) && (fCurrentFloat2 = transitionController.currentFloat(animatableProperty7)) != null && fCurrentFloat2.floatValue() > 0.0f) {
            jqavhOsx7Pl0E = androidx.compose.ui.draw.AAnYcst.eLbhX59K(jqavhOsx7Pl0E, fxz8mb.GU39Hcg.qLLw0g(fCurrentFloat2.floatValue()), null, 2, null);
        }
        AnimatableProperty animatableProperty8 = AnimatableProperty.Padding;
        if (transitionController.isAnimated(animatableProperty8) && (fCurrentFloat = transitionController.currentFloat(animatableProperty8)) != null && fCurrentFloat.floatValue() > 0.0f) {
            jqavhOsx7Pl0E = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(jqavhOsx7Pl0E, fxz8mb.GU39Hcg.qLLw0g(fCurrentFloat.floatValue()));
        }
        return androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhOsx7Pl0E, new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AnimationEngineKt.applyTransitions$lambda$12(transitionController, (androidx.compose.ui.graphics.JmDWKvbs) obj);
            }
        }), transitionController, new AnonymousClass2(transitionController, null));
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH applyTransitions$default(androidx.compose.ui.JQAVH jqavh, TransitionController transitionController, Float f10, String str, Float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = null;
        }
        if ((i10 & 4) != 0) {
            str = null;
        }
        if ((i10 & 8) != 0) {
            f11 = null;
        }
        return applyTransitions(jqavh, transitionController, f10, str, f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit applyTransitions$lambda$12(TransitionController transitionController, androidx.compose.ui.graphics.JmDWKvbs graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.eLbhX59K(((Number) transitionController.getAlpha().uYRSwDm()).floatValue());
        float fFloatValue = ((Number) transitionController.getScaleY().uYRSwDm()).floatValue();
        graphicsLayer.zPJpxWz(((Number) transitionController.getScaleX().uYRSwDm()).floatValue());
        if (fFloatValue == 1.0f) {
            fFloatValue = ((Number) transitionController.getScaleX().uYRSwDm()).floatValue();
        }
        graphicsLayer.q1ORKN(fFloatValue);
        graphicsLayer.rjljd6i(((Number) transitionController.getRotate().uYRSwDm()).floatValue());
        graphicsLayer.uTIfLNK0(graphicsLayer.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(((Number) transitionController.getOffsetX().uYRSwDm()).floatValue())));
        graphicsLayer.zDWsfFRp(graphicsLayer.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(((Number) transitionController.getOffsetY().uYRSwDm()).floatValue())));
        return Unit.INSTANCE;
    }

    private static final androidx.compose.animation.core.ItX6BnZf composeEasing(TransitionEasing transitionEasing) {
        switch (WhenMappings.$EnumSwitchMapping$0[transitionEasing.ordinal()]) {
            case 1:
                return androidx.compose.animation.core.ZKBAd.ivfTYNl();
            case 2:
                return androidx.compose.animation.core.ZKBAd.eLbhX59K();
            case 3:
                return androidx.compose.animation.core.ZKBAd.osx7Pl0E();
            case 4:
                return androidx.compose.animation.core.ZKBAd.zDWsfFRp();
            case 5:
                return androidx.compose.animation.core.ZKBAd.eLbhX59K();
            case 6:
                return androidx.compose.animation.core.ZKBAd.osx7Pl0E();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final void fireTrigger(TransitionController controller, TransitionTrigger trigger) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        for (TransitionConfig transitionConfig : controller.getEntries()) {
            if (transitionConfig.getTrigger() == trigger) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(controller.getScope(), null, null, new AnonymousClass1(controller, transitionConfig, null), 3, null);
            }
        }
    }

    public static final androidx.compose.runtime.HUx1xD getLocalListItemViewportVisible() {
        return LocalListItemViewportVisible;
    }

    public static final androidx.compose.runtime.HUx1xD getLocalScrollProgress() {
        return LocalScrollProgress;
    }

    public static final androidx.compose.runtime.HUx1xD getLocalTransitionController() {
        return LocalTransitionController;
    }

    public static final androidx.compose.runtime.HUx1xD getLocalTriggerAnimation() {
        return LocalTriggerAnimation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.core.Wg91SLQ getVectorConverter(androidx.compose.ui.graphics.ANa7XE.MY3jR mY3jR) {
        return ColorRgbaVectorConverter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean movedBeyondSlop(androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn) {
        float fUTIfLNK0 = fu36n3.W7Cnq5.uTIfLNK0(iMpOqqn.oZ7qYn()) - fu36n3.W7Cnq5.uTIfLNK0(iMpOqqn.qLLw0g());
        float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(iMpOqqn.oZ7qYn()) - fu36n3.W7Cnq5.uYRSwDm(iMpOqqn.qLLw0g());
        return (fUTIfLNK0 * fUTIfLNK0) + (fUYRSwDm * fUYRSwDm) > 10000.0f;
    }

    public static final androidx.compose.ui.graphics.ANa7XE parseHexColor(String str) {
        Object objM429constructorimpl;
        androidx.compose.ui.graphics.ANa7XE aNa7XERjljd6i;
        Intrinsics.checkNotNullParameter(str, "<this>");
        String strRemovePrefix = StringsKt.removePrefix(StringsKt.trim((CharSequence) str).toString(), (CharSequence) "#");
        try {
            Result.Companion companion = Result.INSTANCE;
            int length = strRemovePrefix.length();
            if (length == 6) {
                String strSubstring = strRemovePrefix.substring(0, 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                int i10 = Integer.parseInt(strSubstring, CharsKt.checkRadix(16));
                String strSubstring2 = strRemovePrefix.substring(2, 4);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                int i11 = Integer.parseInt(strSubstring2, CharsKt.checkRadix(16));
                String strSubstring3 = strRemovePrefix.substring(4, 6);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.ivfTYNl(i10 / 255.0f, i11 / 255.0f, Integer.parseInt(strSubstring3, CharsKt.checkRadix(16)) / 255.0f, 1.0f, null, 16, null));
            } else if (length != 8) {
                aNa7XERjljd6i = null;
            } else {
                String strSubstring4 = strRemovePrefix.substring(0, 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                int i12 = Integer.parseInt(strSubstring4, CharsKt.checkRadix(16));
                String strSubstring5 = strRemovePrefix.substring(2, 4);
                Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                int i13 = Integer.parseInt(strSubstring5, CharsKt.checkRadix(16));
                String strSubstring6 = strRemovePrefix.substring(4, 6);
                Intrinsics.checkNotNullExpressionValue(strSubstring6, "substring(...)");
                int i14 = Integer.parseInt(strSubstring6, CharsKt.checkRadix(16));
                String strSubstring7 = strRemovePrefix.substring(6, 8);
                Intrinsics.checkNotNullExpressionValue(strSubstring7, "substring(...)");
                aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.ivfTYNl(i13 / 255.0f, i14 / 255.0f, Integer.parseInt(strSubstring7, CharsKt.checkRadix(16)) / 255.0f, i12 / 255.0f, null, 16, null));
            }
            objM429constructorimpl = Result.m429constructorimpl(aNa7XERjljd6i);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return (androidx.compose.ui.graphics.ANa7XE) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
    }

    /* JADX WARN: Code duplicated, block: B:80:0x011a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0137  */
    /* JADX WARN: Code duplicated, block: B:88:0x0162  */
    /* JADX INFO: renamed from: rememberTransitionController-AXhT8Zw, reason: not valid java name */
    public static final TransitionController m358rememberTransitionControllerAXhT8Zw(String str, TransitionList transitions, Function1<? super JsonElement, Unit> onFinishDispatch, Function1<? super String, Boolean> resolveSkipWhen, androidx.compose.ui.graphics.ANa7XE aNa7XE, Float f10, Float f11, Float f12, Float f13, Float f14, Float f15, Float f16, androidx.compose.ui.graphics.ANa7XE aNa7XE2, Float f17, Float f18, Float f19, Float f20, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11, int i12) {
        TransitionController transitionController;
        AnimatableProperty animatableProperty;
        androidx.compose.animation.core.MY3jR mY3jRColorAnimatableFor;
        AnimatableProperty animatableProperty2;
        androidx.compose.animation.core.MY3jR mY3jRColorAnimatableFor2;
        Object obj;
        Intrinsics.checkNotNullParameter(transitions, "transitions");
        Intrinsics.checkNotNullParameter(onFinishDispatch, "onFinishDispatch");
        Intrinsics.checkNotNullParameter(resolveSkipWhen, "resolveSkipWhen");
        sFMiYa.rJCQt16(1259385904);
        androidx.compose.ui.graphics.ANa7XE aNa7XE3 = (i12 & 16) != 0 ? null : aNa7XE;
        Float f21 = (i12 & 32) != 0 ? null : f10;
        Float f22 = (i12 & 64) != 0 ? null : f11;
        Float f23 = (i12 & 128) != 0 ? null : f12;
        Float f24 = (i12 & 256) != 0 ? null : f13;
        Float f25 = (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : f14;
        Float f26 = (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : f15;
        Float f27 = (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : f16;
        androidx.compose.ui.graphics.ANa7XE aNa7XE4 = (i12 & 4096) != 0 ? null : aNa7XE2;
        Float f28 = (i12 & 8192) != 0 ? null : f17;
        Float f29 = (i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : f18;
        Float f30 = (i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : f19;
        Float f31 = (i12 & 65536) != 0 ? null : f20;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1259385904, i10, i11, "com.paytm.sprint.sdk.sdui.engine.rememberTransitionController (AnimationEngine.kt:323)");
        }
        if (transitions.getEntries().isEmpty()) {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return null;
        }
        boolean zIsReducedMotionEnabled = AnimationEngine_androidKt.isReducedMotionEnabled(sFMiYa, 0);
        Object objSgXstV = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            objSgXstV = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYa));
            sFMiYa.z3luKc(objSgXstV);
        }
        kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
        sFMiYa.rJCQt16(722867953);
        boolean zRtsRj = ((((i10 & 112) ^ 48) > 32 && sFMiYa.mTWLV(transitions)) || (i10 & 48) == 32) | sFMiYa.rtsRj(zIsReducedMotionEnabled);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zRtsRj) {
            transitionController = new TransitionController(str, transitions.getEntries(), zIsReducedMotionEnabled, onFinishDispatch, resolveSkipWhen, qLaNltKDEszJ2B0a);
            if (aNa7XE3 != null) {
                animatableProperty2 = AnimatableProperty.BackgroundColor;
                if (transitionController.isAnimated(animatableProperty2)) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKDEszJ2B0a, null, null, new AnimationEngineKt$rememberTransitionController$controller$1$1$1$1(mY3jRColorAnimatableFor2, aNa7XE3, null), 3, null);
                }
            }
            if (aNa7XE4 != null) {
                animatableProperty = AnimatableProperty.BorderColor;
                if (transitionController.isAnimated(animatableProperty)) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKDEszJ2B0a, null, null, new AnimationEngineKt$rememberTransitionController$controller$1$1$2$1(mY3jRColorAnimatableFor, aNa7XE4, null), 3, null);
                }
            }
            rememberTransitionController_AXhT8Zw$lambda$8$lambda$7$seedFloat(transitionController, qLaNltKDEszJ2B0a, AnimatableProperty.CornerRadius, f21);
            rememberTransitionController_AXhT8Zw$lambda$8$lambda$7$seedFloat(transitionController, qLaNltKDEszJ2B0a, AnimatableProperty.Alpha, f22);
            rememberTransitionController_AXhT8Zw$lambda$8$lambda$7$seedFloat(transitionController, qLaNltKDEszJ2B0a, AnimatableProperty.OffsetX, f23);
            rememberTransitionController_AXhT8Zw$lambda$8$lambda$7$seedFloat(transitionController, qLaNltKDEszJ2B0a, AnimatableProperty.OffsetY, f24);
            rememberTransitionController_AXhT8Zw$lambda$8$lambda$7$seedFloat(transitionController, qLaNltKDEszJ2B0a, AnimatableProperty.Rotate, f25);
            rememberTransitionController_AXhT8Zw$lambda$8$lambda$7$seedFloat(transitionController, qLaNltKDEszJ2B0a, AnimatableProperty.ScaleX, f26);
            rememberTransitionController_AXhT8Zw$lambda$8$lambda$7$seedFloat(transitionController, qLaNltKDEszJ2B0a, AnimatableProperty.ScaleY, f27);
            rememberTransitionController_AXhT8Zw$lambda$8$lambda$7$seedFloat(transitionController, qLaNltKDEszJ2B0a, AnimatableProperty.BorderWidth, f28);
            rememberTransitionController_AXhT8Zw$lambda$8$lambda$7$seedFloat(transitionController, qLaNltKDEszJ2B0a, AnimatableProperty.ShadowElevation, f29);
            rememberTransitionController_AXhT8Zw$lambda$8$lambda$7$seedFloat(transitionController, qLaNltKDEszJ2B0a, AnimatableProperty.Width, f30);
            rememberTransitionController_AXhT8Zw$lambda$8$lambda$7$seedFloat(transitionController, qLaNltKDEszJ2B0a, AnimatableProperty.Height, f31);
            sFMiYa.z3luKc(transitionController);
            obj = transitionController;
        } else {
            obj = objSgXstV2;
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                transitionController = new TransitionController(str, transitions.getEntries(), zIsReducedMotionEnabled, onFinishDispatch, resolveSkipWhen, qLaNltKDEszJ2B0a);
                if (aNa7XE3 != null) {
                    animatableProperty2 = AnimatableProperty.BackgroundColor;
                    if (transitionController.isAnimated(animatableProperty2) && (mY3jRColorAnimatableFor2 = transitionController.colorAnimatableFor(animatableProperty2)) != null) {
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKDEszJ2B0a, null, null, new AnimationEngineKt$rememberTransitionController$controller$1$1$1$1(mY3jRColorAnimatableFor2, aNa7XE3, null), 3, null);
                    }
                }
                if (aNa7XE4 != null) {
                    animatableProperty = AnimatableProperty.BorderColor;
                    if (transitionController.isAnimated(animatableProperty) && (mY3jRColorAnimatableFor = transitionController.colorAnimatableFor(animatableProperty)) != null) {
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKDEszJ2B0a, null, null, new AnimationEngineKt$rememberTransitionController$controller$1$1$2$1(mY3jRColorAnimatableFor, aNa7XE4, null), 3, null);
                    }
                }
                rememberTransitionController_AXhT8Zw$lambda$8$lambda$7$seedFloat(transitionController, qLaNltKDEszJ2B0a, AnimatableProperty.CornerRadius, f21);
                rememberTransitionController_AXhT8Zw$lambda$8$lambda$7$seedFloat(transitionController, qLaNltKDEszJ2B0a, AnimatableProperty.Alpha, f22);
                rememberTransitionController_AXhT8Zw$lambda$8$lambda$7$seedFloat(transitionController, qLaNltKDEszJ2B0a, AnimatableProperty.OffsetX, f23);
                rememberTransitionController_AXhT8Zw$lambda$8$lambda$7$seedFloat(transitionController, qLaNltKDEszJ2B0a, AnimatableProperty.OffsetY, f24);
                rememberTransitionController_AXhT8Zw$lambda$8$lambda$7$seedFloat(transitionController, qLaNltKDEszJ2B0a, AnimatableProperty.Rotate, f25);
                rememberTransitionController_AXhT8Zw$lambda$8$lambda$7$seedFloat(transitionController, qLaNltKDEszJ2B0a, AnimatableProperty.ScaleX, f26);
                rememberTransitionController_AXhT8Zw$lambda$8$lambda$7$seedFloat(transitionController, qLaNltKDEszJ2B0a, AnimatableProperty.ScaleY, f27);
                rememberTransitionController_AXhT8Zw$lambda$8$lambda$7$seedFloat(transitionController, qLaNltKDEszJ2B0a, AnimatableProperty.BorderWidth, f28);
                rememberTransitionController_AXhT8Zw$lambda$8$lambda$7$seedFloat(transitionController, qLaNltKDEszJ2B0a, AnimatableProperty.ShadowElevation, f29);
                rememberTransitionController_AXhT8Zw$lambda$8$lambda$7$seedFloat(transitionController, qLaNltKDEszJ2B0a, AnimatableProperty.Width, f30);
                rememberTransitionController_AXhT8Zw$lambda$8$lambda$7$seedFloat(transitionController, qLaNltKDEszJ2B0a, AnimatableProperty.Height, f31);
                sFMiYa.z3luKc(transitionController);
                obj = transitionController;
            }
        }
        TransitionController transitionController2 = (TransitionController) obj;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(722937045);
        boolean zANB31q = sFMiYa.aNB31q(transitionController2);
        Object objSgXstV3 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV3 == mY3jR.eszJ2B0a()) {
            objSgXstV3 = new AnimationEngineKt$rememberTransitionController$1$1(transitionController2, null);
            sFMiYa.z3luKc(objSgXstV3);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.runtime.CWlPQz9u.dUI84(transitionController2, (Function2) objSgXstV3, sFMiYa, 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return transitionController2;
    }

    private static final void rememberTransitionController_AXhT8Zw$lambda$8$lambda$7$seedFloat(TransitionController transitionController, kotlinx.coroutines.QLaNltKD qLaNltKD, AnimatableProperty animatableProperty, Float f10) {
        androidx.compose.animation.core.MY3jR mY3jRAnimatableFor;
        if (f10 == null || !transitionController.isAnimated(animatableProperty) || (mY3jRAnimatableFor = transitionController.animatableFor(animatableProperty)) == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new AnimationEngineKt$rememberTransitionController$controller$1$1$seedFloat$1$1(mY3jRAnimatableFor, f10, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007b, code lost:
    
        if (r1.n84TFkA9(r9, r6) == r0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0098, code lost:
    
        if (r1.n84TFkA9(r9, r6) == r0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e7, code lost:
    
        if (androidx.compose.animation.core.MY3jR.osx7Pl0E(r1, r12, r3, null, null, r6, 12, null) == r0) goto L58;
     */
    /* JADX INFO: renamed from: runBindingAnimateColor-42QJj7c, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m359runBindingAnimateColor42QJj7c(com.paytm.sprint.sdk.sdui.engine.TransitionController r9, com.paytm.sprint.sdk.sdui.engine.TransitionConfig r10, com.paytm.sprint.sdk.sdui.engine.AnimatableProperty r11, long r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt.m359runBindingAnimateColor42QJj7c(com.paytm.sprint.sdk.sdui.engine.TransitionController, com.paytm.sprint.sdk.sdui.engine.TransitionConfig, com.paytm.sprint.sdk.sdui.engine.AnimatableProperty, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0078, code lost:
    
        if (r9.n84TFkA9(r10, r6) == r0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009a, code lost:
    
        if (r9.n84TFkA9(r10, r6) == r0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c5, code lost:
    
        if (androidx.compose.animation.core.MY3jR.osx7Pl0E(r1, r11, r3, null, null, r6, 12, null) == r0) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object runBindingAnimateFloat(com.paytm.sprint.sdk.sdui.engine.TransitionController r9, com.paytm.sprint.sdk.sdui.engine.TransitionConfig r10, com.paytm.sprint.sdk.sdui.engine.AnimatableProperty r11, float r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt.runBindingAnimateFloat(com.paytm.sprint.sdk.sdui.engine.TransitionController, com.paytm.sprint.sdk.sdui.engine.TransitionConfig, com.paytm.sprint.sdk.sdui.engine.AnimatableProperty, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x0121  */
    /* JADX WARN: Code duplicated, block: B:43:0x0143  */
    /* JADX WARN: Code duplicated, block: B:46:0x0153  */
    /* JADX WARN: Code duplicated, block: B:49:0x016e  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x016e -> B:50:0x0173). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x017a -> B:51:0x0178). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x01d6 -> B:66:0x01d9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object runColorProperty(androidx.compose.animation.core.MY3jR r16, com.paytm.sprint.sdk.sdui.engine.TransitionConfig r17, java.util.List<androidx.compose.ui.graphics.ANa7XE> r18, com.paytm.sprint.sdk.sdui.engine.LoopConfig r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /*
            Method dump skipped, instruction units count: 580
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt.runColorProperty(androidx.compose.animation.core.MY3jR, com.paytm.sprint.sdk.sdui.engine.TransitionConfig, java.util.List, com.paytm.sprint.sdk.sdui.engine.LoopConfig, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runColorProperty$lambda$21(int i10, List list, androidx.compose.animation.core.CWlPQz9u.AAnYcst keyframes) {
        Intrinsics.checkNotNullParameter(keyframes, "$this$keyframes");
        keyframes.zDWsfFRp(i10);
        int size = i10 / (list.size() - 1);
        int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            keyframes.osx7Pl0E(androidx.compose.ui.graphics.ANa7XE.rjljd6i(((androidx.compose.ui.graphics.ANa7XE) obj).sMxPLer()), i11 * size);
            i11 = i12;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0114  */
    /* JADX WARN: Code duplicated, block: B:75:0x0159  */
    /* JADX WARN: Code duplicated, block: B:78:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0083, code lost:
    
        if (snapToFinal(r12, r13, r0) == r1) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009c, code lost:
    
        if (snapToFinal(r12, r13, r0) == r1) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object runEntry(com.paytm.sprint.sdk.sdui.engine.TransitionController r12, com.paytm.sprint.sdk.sdui.engine.TransitionConfig r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instruction units count: 355
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt.runEntry(com.paytm.sprint.sdk.sdui.engine.TransitionController, com.paytm.sprint.sdk.sdui.engine.TransitionConfig, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x0124  */
    /* JADX WARN: Code duplicated, block: B:43:0x014b  */
    /* JADX WARN: Code duplicated, block: B:46:0x015b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0176  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0159 -> B:51:0x017c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0176 -> B:50:0x0179). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x01e5 -> B:15:0x004f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object runFloatProperty(com.paytm.sprint.sdk.sdui.engine.TransitionController r21, com.paytm.sprint.sdk.sdui.engine.TransitionConfig r22, androidx.compose.animation.core.MY3jR r23, com.paytm.sprint.sdk.sdui.engine.AnimatableProperty r24, java.util.List<java.lang.Float> r25, com.paytm.sprint.sdk.sdui.engine.LoopConfig r26, kotlin.coroutines.Continuation<? super kotlin.Unit> r27) {
        /*
            Method dump skipped, instruction units count: 636
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt.runFloatProperty(com.paytm.sprint.sdk.sdui.engine.TransitionController, com.paytm.sprint.sdk.sdui.engine.TransitionConfig, androidx.compose.animation.core.MY3jR, com.paytm.sprint.sdk.sdui.engine.AnimatableProperty, java.util.List, com.paytm.sprint.sdk.sdui.engine.LoopConfig, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runFloatProperty$lambda$17(int i10, List list, androidx.compose.animation.core.CWlPQz9u.AAnYcst keyframes) {
        Intrinsics.checkNotNullParameter(keyframes, "$this$keyframes");
        keyframes.zDWsfFRp(i10);
        int size = i10 / (list.size() - 1);
        int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            keyframes.osx7Pl0E(Float.valueOf(((Number) obj).floatValue()), i11 * size);
            i11 = i12;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0063 A[PHI: r8 r9 r10
  0x0063: PHI (r8v5 com.paytm.sprint.sdk.sdui.engine.TransitionController) = 
  (r8v0 com.paytm.sprint.sdk.sdui.engine.TransitionController)
  (r8v1 com.paytm.sprint.sdk.sdui.engine.TransitionController)
  (r8v1 com.paytm.sprint.sdk.sdui.engine.TransitionController)
  (r8v1 com.paytm.sprint.sdk.sdui.engine.TransitionController)
  (r8v10 com.paytm.sprint.sdk.sdui.engine.TransitionController)
 binds: [B:16:0x0055, B:35:0x00b1, B:55:0x0063, B:44:0x00ce, B:49:0x00e4] A[DONT_GENERATE, DONT_INLINE]
  0x0063: PHI (r9v5 java.util.Iterator<com.paytm.sprint.sdk.sdui.engine.AnimatableProperty>) = 
  (r9v1 java.util.Iterator<com.paytm.sprint.sdk.sdui.engine.AnimatableProperty>)
  (r9v2 java.util.Iterator<com.paytm.sprint.sdk.sdui.engine.AnimatableProperty>)
  (r9v2 java.util.Iterator<com.paytm.sprint.sdk.sdui.engine.AnimatableProperty>)
  (r9v2 java.util.Iterator<com.paytm.sprint.sdk.sdui.engine.AnimatableProperty>)
  (r9v8 java.util.Iterator<com.paytm.sprint.sdk.sdui.engine.AnimatableProperty>)
 binds: [B:16:0x0055, B:35:0x00b1, B:55:0x0063, B:44:0x00ce, B:49:0x00e4] A[DONT_GENERATE, DONT_INLINE]
  0x0063: PHI (r10v7 com.paytm.sprint.sdk.sdui.engine.TransitionConfig) = 
  (r10v4 com.paytm.sprint.sdk.sdui.engine.TransitionConfig)
  (r10v5 com.paytm.sprint.sdk.sdui.engine.TransitionConfig)
  (r10v5 com.paytm.sprint.sdk.sdui.engine.TransitionConfig)
  (r10v5 com.paytm.sprint.sdk.sdui.engine.TransitionConfig)
  (r10v8 com.paytm.sprint.sdk.sdui.engine.TransitionConfig)
 binds: [B:16:0x0055, B:35:0x00b1, B:55:0x0063, B:44:0x00ce, B:49:0x00e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0069  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ad A[PHI: r2 r8 r9 r10
  0x00ad: PHI (r2v1 com.paytm.sprint.sdk.sdui.engine.AnimatableProperty) = (r2v6 com.paytm.sprint.sdk.sdui.engine.AnimatableProperty), (r2v9 com.paytm.sprint.sdk.sdui.engine.AnimatableProperty) binds: [B:33:0x00aa, B:20:0x0073] A[DONT_GENERATE, DONT_INLINE]
  0x00ad: PHI (r8v1 com.paytm.sprint.sdk.sdui.engine.TransitionController) = 
  (r8v4 com.paytm.sprint.sdk.sdui.engine.TransitionController)
  (r8v5 com.paytm.sprint.sdk.sdui.engine.TransitionController)
 binds: [B:33:0x00aa, B:20:0x0073] A[DONT_GENERATE, DONT_INLINE]
  0x00ad: PHI (r9v2 java.util.Iterator<com.paytm.sprint.sdk.sdui.engine.AnimatableProperty>) = 
  (r9v4 java.util.Iterator<com.paytm.sprint.sdk.sdui.engine.AnimatableProperty>)
  (r9v5 java.util.Iterator<com.paytm.sprint.sdk.sdui.engine.AnimatableProperty>)
 binds: [B:33:0x00aa, B:20:0x0073] A[DONT_GENERATE, DONT_INLINE]
  0x00ad: PHI (r10v5 com.paytm.sprint.sdk.sdui.engine.TransitionConfig) = (r10v6 com.paytm.sprint.sdk.sdui.engine.TransitionConfig), (r10v7 com.paytm.sprint.sdk.sdui.engine.TransitionConfig) binds: [B:33:0x00aa, B:20:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00b1 -> B:17:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00e1 -> B:49:0x00e4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object snapToFinal(com.paytm.sprint.sdk.sdui.engine.TransitionController r8, com.paytm.sprint.sdk.sdui.engine.TransitionConfig r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt.snapToFinal(com.paytm.sprint.sdk.sdui.engine.TransitionController, com.paytm.sprint.sdk.sdui.engine.TransitionConfig, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final androidx.compose.animation.core.HicDZW toComposeFloatSpec(TransitionSpec transitionSpec) {
        if (transitionSpec == null) {
            return androidx.compose.animation.core.JQAVH.q1ORKN(1.0f, 1500.0f, null, 4, null);
        }
        if (transitionSpec instanceof TransitionSpec.Tween) {
            TransitionSpec.Tween tween = (TransitionSpec.Tween) transitionSpec;
            return androidx.compose.animation.core.JQAVH.uTIfLNK0(tween.getDurationMs(), tween.getDelayMs(), composeEasing(tween.getEasing()));
        }
        if (transitionSpec instanceof TransitionSpec.Spring) {
            TransitionSpec.Spring spring = (TransitionSpec.Spring) transitionSpec;
            return androidx.compose.animation.core.JQAVH.q1ORKN(spring.getDampingRatio(), spring.getStiffness(), null, 4, null);
        }
        if (transitionSpec instanceof TransitionSpec.Decay) {
            return androidx.compose.animation.core.JQAVH.q1ORKN(0.5f, 200.0f, null, 4, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final Float toFloatOrNull(JsonPrimitive jsonPrimitive) {
        Float fQLLw0g = Db.JQAVH.qLLw0g(jsonPrimitive);
        if (fQLLw0g == null) {
            Double dRjljd6i = Db.JQAVH.rjljd6i(jsonPrimitive);
            fQLLw0g = dRjljd6i != null ? Float.valueOf((float) dRjljd6i.doubleValue()) : null;
            if (fQLLw0g == null) {
                String strDUI84 = Db.JQAVH.dUI84(jsonPrimitive);
                if (strDUI84 != null) {
                    return StringsKt.toFloatOrNull(strDUI84);
                }
                return null;
            }
        }
        return fQLLw0g;
    }
}
