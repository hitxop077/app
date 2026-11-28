package com.paytm.sprint.sdk.sdui.engine;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$TransitionsWrapper$15$1", f = "DynamicLayout.kt", i = {0, 0}, l = {p497q7.SFMiYa.SEAT_FOOD_AND_BEVERGES}, m = "invokeSuspend", n = {"c", "v"}, s = {"L$0", "F$0"})
public final class DynamicLayoutKt$TransitionsWrapper$15$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ TransitionController $controller;
    final /* synthetic */ float $scrollProgress;
    float F$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLayoutKt$TransitionsWrapper$15$1(TransitionController transitionController, float f10, Continuation<? super DynamicLayoutKt$TransitionsWrapper$15$1> continuation) {
        super(2, continuation);
        this.$controller = transitionController;
        this.$scrollProgress = f10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$TransitionsWrapper$15$1(this.$controller, this.$scrollProgress, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0042  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0091 -> B:33:0x00e5). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TransitionController transitionController;
        Iterator<TransitionConfig> it2;
        TransitionConfig next;
        List<JsonPrimitive> values;
        Iterator<AnimatableProperty> it3;
        Iterator<TransitionConfig> it4;
        float f10;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            transitionController = this.$controller;
            if (transitionController == null) {
                return Unit.INSTANCE;
            }
            it2 = transitionController.getEntries().iterator();
            while (it2.hasNext()) {
                next = it2.next();
                if (next.getTrigger() != TransitionTrigger.OnScroll && (values = next.getValues()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (JsonPrimitive jsonPrimitive : values) {
                        Float fQLLw0g = Db.JQAVH.qLLw0g(jsonPrimitive);
                        if (fQLLw0g == null) {
                            Double dRjljd6i = Db.JQAVH.rjljd6i(jsonPrimitive);
                            fQLLw0g = dRjljd6i != null ? Boxing.boxFloat((float) dRjljd6i.doubleValue()) : null;
                        }
                        if (fQLLw0g != null) {
                            arrayList.add(fQLLw0g);
                        }
                    }
                    if (arrayList.size() >= 2) {
                        float fCoerceIn = RangesKt.coerceIn(this.$scrollProgress, 0.0f, 1.0f) * (arrayList.size() - 1);
                        int iCoerceIn = RangesKt.coerceIn((int) fCoerceIn, 0, arrayList.size() - 1);
                        float fFloatValue = ((Number) arrayList.get(iCoerceIn)).floatValue() + ((((Number) arrayList.get(RangesKt.coerceAtMost(iCoerceIn + 1, arrayList.size() - 1))).floatValue() - ((Number) arrayList.get(iCoerceIn)).floatValue()) * (fCoerceIn - iCoerceIn));
                        it3 = next.getProperties().iterator();
                        it4 = it2;
                        f10 = fFloatValue;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f10 = this.F$0;
        Iterator<AnimatableProperty> it5 = (Iterator) this.L$2;
        Iterator<TransitionConfig> it6 = (Iterator) this.L$1;
        TransitionController transitionController2 = (TransitionController) this.L$0;
        ResultKt.throwOnFailure(obj);
        it3 = it5;
        it4 = it6;
        transitionController = transitionController2;
        while (it3.hasNext()) {
            androidx.compose.animation.core.MY3jR mY3jRAnimatableFor = transitionController.animatableFor(it3.next());
            if (mY3jRAnimatableFor != null) {
                Float fBoxFloat = Boxing.boxFloat(f10);
                this.L$0 = transitionController;
                this.L$1 = it4;
                this.L$2 = it3;
                this.F$0 = f10;
                this.label = 1;
                if (mY3jRAnimatableFor.n84TFkA9(fBoxFloat, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        it2 = it4;
        while (it2.hasNext()) {
            next = it2.next();
            if (next.getTrigger() != TransitionTrigger.OnScroll) {
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$TransitionsWrapper$15$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
