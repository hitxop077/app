package com.paytm.sprint.sdk.delegates;

import com.paytm.sprint.sdk.sdui.engine.JsonElementContentEquality;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.JQAVH;
import kotlinx.coroutines.flow.Lx1jI;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/paytm/sprint/sdk/delegates/FlowPlatformReactiveJsonStream;", "Lcom/paytm/sprint/sdk/delegates/PlatformReactiveJsonStream;", "Lkotlinx/coroutines/flow/HicDZW;", "Lkotlinx/serialization/json/JsonElement;", "flow", "<init>", "(Lkotlinx/coroutines/flow/HicDZW;)V", "Lkotlinx/coroutines/QLaNltKD;", "scope", "Lkotlin/Function1;", "", "onEach", "Lkotlinx/coroutines/IDClkQ0;", "startCollect", "(Lkotlinx/coroutines/QLaNltKD;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/IDClkQ0;", "Lkotlinx/coroutines/flow/HicDZW;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class FlowPlatformReactiveJsonStream implements PlatformReactiveJsonStream {
    private final HicDZW flow;

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.delegates.FlowPlatformReactiveJsonStream$startCollect$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.delegates.FlowPlatformReactiveJsonStream$startCollect$1", f = "DataProviderPayload.kt", i = {}, l = {46}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<JsonElement, Unit> $onEach;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super JsonElement, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$onEach = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$0(JsonElement jsonElement, JsonElement jsonElement2) {
            return JsonElementContentEquality.INSTANCE.equals(jsonElement, jsonElement2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlowPlatformReactiveJsonStream.this.new AnonymousClass1(this.$onEach, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                HicDZW hicDZWJAM6dcNA = Lx1jI.jAM6dcNA(FlowPlatformReactiveJsonStream.this.flow, new Function2() { // from class: com.paytm.sprint.sdk.delegates.MY3jR
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return Boolean.valueOf(FlowPlatformReactiveJsonStream.AnonymousClass1.invokeSuspend$lambda$0((JsonElement) obj2, (JsonElement) obj3));
                    }
                });
                final Function1<JsonElement, Unit> function1 = this.$onEach;
                JQAVH jqavh = new JQAVH() { // from class: com.paytm.sprint.sdk.delegates.FlowPlatformReactiveJsonStream.startCollect.1.2
                    @Override // kotlinx.coroutines.flow.JQAVH
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((JsonElement) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(JsonElement jsonElement, Continuation<? super Unit> continuation) {
                        function1.invoke(jsonElement);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (hicDZWJAM6dcNA.collect(jqavh, this) == coroutine_suspended) {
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

    public FlowPlatformReactiveJsonStream(HicDZW flow) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.flow = flow;
    }

    @Override // com.paytm.sprint.sdk.delegates.PlatformReactiveJsonStream
    public IDClkQ0 startCollect(QLaNltKD scope, Function1<? super JsonElement, Unit> onEach) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onEach, "onEach");
        return kotlinx.coroutines.Lx1jI.zDWsfFRp(scope, null, null, new AnonymousClass1(onEach, null), 3, null);
    }
}
