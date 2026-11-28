package com.paytm.sprint.sdk.sdui.actions;

import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u0000 #2\u00020\u0001:\u0001#Jw\u0010\u0002\u001a\u00020\u0003\"\b\b\u0000\u0010\u0004*\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00040\u00072P\u0010\b\u001aL\b\u0001\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tj\b\u0012\u0004\u0012\u0002H\u0004`\u0011H&¢\u0006\u0002\u0010\u0012JE\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152.\u0010\u0016\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017H&¢\u0006\u0002\u0010\u0019JE\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152.\u0010\u0016\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017H&¢\u0006\u0002\u0010\u0019J*\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0018H¦@¢\u0006\u0002\u0010\u001dJ\u001e\u0010\u001e\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u001fJ\b\u0010 \u001a\u00020\u0003H&J \u0010!\u001a\u00020\"\"\b\b\u0000\u0010\u0004*\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0007H&¨\u0006$"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/ActionRegistry;", "", "register", "", "T", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "actionClass", "Lkotlin/reflect/KClass;", "handler", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "action", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;", "context", "Lkotlin/coroutines/Continuation;", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "Lcom/paytm/sprint/sdk/sdui/actions/ActionHandler;", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function3;)V", "addEventListener", GAUtil.EVENT, "", "listener", "Lkotlin/Function2;", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "removeEventListener", "dispatchEvent", "payload", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatch", "(Lcom/paytm/sprint/sdk/sdui/actions/Action;Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAll", "hasHandler", "", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ActionRegistry {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0006\u0010\t\u001a\u00020\u0005Jw\u0010\n\u001a\u00020\u0007\"\b\b\u0000\u0010\u000b*\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u000e2P\u0010\u000f\u001aL\b\u0001\u0012\u0013\u0012\u0011H\u000b¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010j\b\u0012\u0004\u0012\u0002H\u000b`\u0018H\u0007¢\u0006\u0002\u0010\u0019J\u001e\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0087@¢\u0006\u0002\u0010\u001bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/ActionRegistry$Companion;", "", "<init>", "()V", "globalInstance", "Lcom/paytm/sprint/sdk/sdui/actions/ActionRegistry;", "setGlobalInstance", "", "instance", "getGlobalInstance", "register", "T", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "actionClass", "Lkotlin/reflect/KClass;", "handler", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "action", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;", "context", "Lkotlin/coroutines/Continuation;", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "Lcom/paytm/sprint/sdk/sdui/actions/ActionHandler;", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function3;)V", "dispatch", "(Lcom/paytm/sprint/sdk/sdui/actions/Action;Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static ActionRegistry globalInstance;

        private Companion() {
        }

        @Deprecated(message = "Use ActionRegistry instance methods via DI instead", replaceWith = @ReplaceWith(expression = "actionRegistry.dispatch(action, context)", imports = {}))
        public final Object dispatch(Action action, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            return getGlobalInstance().dispatch(action, actionContext, continuation);
        }

        public final ActionRegistry getGlobalInstance() {
            ActionRegistry actionRegistry = globalInstance;
            if (actionRegistry != null) {
                return actionRegistry;
            }
            throw new IllegalStateException("Global ActionRegistry instance not set. Call ActionRegistry.setGlobalInstance() first, or use dependency injection to get per-screen instances.");
        }

        @Deprecated(message = "Use ActionRegistry instance methods via DI instead", replaceWith = @ReplaceWith(expression = "actionRegistry.register(actionClass, handler)", imports = {}))
        public final <T extends Action> void register(KClass<T> actionClass, Function3<? super T, ? super ActionContext, ? super Continuation<? super ActionResult>, ? extends Object> handler) {
            Intrinsics.checkNotNullParameter(actionClass, "actionClass");
            Intrinsics.checkNotNullParameter(handler, "handler");
            getGlobalInstance().register(actionClass, handler);
        }

        public final void setGlobalInstance(ActionRegistry instance) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            globalInstance = instance;
        }
    }

    void addEventListener(String event, Function2<? super Map<String, String>, ? super Continuation<? super Unit>, ? extends Object> listener);

    void clearAll();

    Object dispatch(Action action, ActionContext actionContext, Continuation<? super ActionResult> continuation);

    Object dispatchEvent(String str, Map<String, String> map, Continuation<? super Unit> continuation);

    <T extends Action> boolean hasHandler(KClass<T> actionClass);

    <T extends Action> void register(KClass<T> actionClass, Function3<? super T, ? super ActionContext, ? super Continuation<? super ActionResult>, ? extends Object> handler);

    void removeEventListener(String event, Function2<? super Map<String, String>, ? super Continuation<? super Unit>, ? extends Object> listener);
}
