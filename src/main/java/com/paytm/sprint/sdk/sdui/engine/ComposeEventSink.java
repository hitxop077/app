package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.SprintEventSink;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00052\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u001bR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR&\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001dR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001eR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001fR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010 ¨\u0006!"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/ComposeEventSink;", "Lcom/paytm/sprint/sdk/sdui/actions/SprintEventSink;", "parent", "handlerSink", "", "", "", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "handlers", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "scope", "Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "dispatcher", "Lkotlinx/coroutines/QLaNltKD;", "coroutineScope", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component", "<init>", "(Lcom/paytm/sprint/sdk/sdui/actions/SprintEventSink;Lcom/paytm/sprint/sdk/sdui/actions/SprintEventSink;Ljava/util/Map;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;Lkotlinx/coroutines/QLaNltKD;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;)V", GAUtil.EVENT, "", "handles", "(Ljava/lang/String;)Z", "payload", "sourceId", "emit", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)Z", "Lcom/paytm/sprint/sdk/sdui/actions/SprintEventSink;", "Ljava/util/Map;", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "Lkotlinx/coroutines/QLaNltKD;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ComposeEventSink implements SprintEventSink {
    private final LayoutComponent component;
    private final kotlinx.coroutines.QLaNltKD coroutineScope;
    private final ActionDispatcher dispatcher;
    private final SprintEventSink handlerSink;
    private final Map<String, List<Action>> handlers;
    private final SprintEventSink parent;
    private final BindsValue scope;

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.ComposeEventSink$emit$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.ComposeEventSink$emit$1", f = "DynamicLayout.kt", i = {}, l = {8659}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Action> $actions;
        final /* synthetic */ SprintEventPayload $eventPayload;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(List<? extends Action> list, SprintEventPayload sprintEventPayload, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$actions = list;
            this.$eventPayload = sprintEventPayload;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ComposeEventSink.this.new AnonymousClass1(this.$actions, this.$eventPayload, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ActionDispatcher actionDispatcher = ComposeEventSink.this.dispatcher;
                List<Action> list = this.$actions;
                BindsValue bindsValue = ComposeEventSink.this.scope;
                SprintEventPayload sprintEventPayload = this.$eventPayload;
                SprintEventSink sprintEventSink = ComposeEventSink.this.handlerSink;
                this.label = 1;
                if (DynamicLayoutKt.dispatchForEvent(actionDispatcher, list, bindsValue, sprintEventPayload, sprintEventSink, this) == coroutine_suspended) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public ComposeEventSink(SprintEventSink sprintEventSink, SprintEventSink sprintEventSink2, Map<String, ? extends List<? extends Action>> handlers, BindsValue scope, ActionDispatcher actionDispatcher, kotlinx.coroutines.QLaNltKD coroutineScope, LayoutComponent component) {
        Intrinsics.checkNotNullParameter(handlers, "handlers");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(component, "component");
        this.parent = sprintEventSink;
        this.handlerSink = sprintEventSink2;
        this.handlers = handlers;
        this.scope = scope;
        this.dispatcher = actionDispatcher;
        this.coroutineScope = coroutineScope;
        this.component = component;
    }

    @Override // com.paytm.sprint.sdk.sdui.actions.SprintEventSink
    public boolean emit(String event, Map<String, String> payload, String sourceId) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(payload, "payload");
        List<Action> list = this.handlers.get(event);
        List<Action> list2 = list;
        if (list2 != null && !list2.isEmpty() && this.dispatcher != null) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.coroutineScope, null, null, new AnonymousClass1(list, SprintEventPayload.Companion.fromStringMap$default(SprintEventPayload.INSTANCE, event, payload, sourceId, null, 8, null), null), 3, null);
            return true;
        }
        SprintEventSink sprintEventSink = this.parent;
        if (sprintEventSink != null) {
            return sprintEventSink.emit(event, payload, sourceId);
        }
        return false;
    }

    public final boolean handles(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<Action> list = this.handlers.get(event);
        return !(list == null || list.isEmpty());
    }
}
