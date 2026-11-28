package com.paytm.sprint.sdk.sdui.actions;

import com.paytm.sprint.sdk.SprintConfig;
import com.paytm.sprint.sdk.SprintSDK;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.motion.SprintRiveInputRegistry;
import com.paytm.sprint.sdk.sdui.engine.AnimationControllerRegistry;
import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import com.paytm.sprint.sdk.sdui.engine.DataProviderConfigKt;
import com.paytm.sprint.sdk.template.BundleInstance;
import com.paytm.sprint.sdk.template.BundleInstances;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.view.viewholder.JourneyWidgetV2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ \u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u000e\u0010\nJ(\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0017\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u001a\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001d\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010 \u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b \u0010!J \u0010#\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\"2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b#\u0010$J \u0010&\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020%2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b&\u0010'J \u0010)\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020(2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b)\u0010*J \u0010,\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020+2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b,\u0010-Jy\u00108\u001a\u00020\u0010\"\b\b\u0000\u0010.*\u00020\u00042\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/2P\u00107\u001aL\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b04\u0012\u0006\u0012\u0004\u0018\u00010501j\b\u0012\u0004\u0012\u00028\u0000`6H\u0016¢\u0006\u0004\b8\u00109JG\u0010>\u001a\u00020\u00102\u0006\u0010:\u001a\u00020\u000b2.\u0010=\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0<\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001004\u0012\u0006\u0012\u0004\u0018\u0001050;H\u0016¢\u0006\u0004\b>\u0010?JG\u0010@\u001a\u00020\u00102\u0006\u0010:\u001a\u00020\u000b2.\u0010=\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0<\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001004\u0012\u0006\u0012\u0004\u0018\u0001050;H\u0016¢\u0006\u0004\b@\u0010?J,\u0010B\u001a\u00020\u00102\u0006\u0010:\u001a\u00020\u000b2\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0<H\u0096@¢\u0006\u0004\bB\u0010CJ \u0010D\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\bD\u0010\nJ\u000f\u0010E\u001a\u00020\u0010H\u0016¢\u0006\u0004\bE\u0010\u0003J'\u0010G\u001a\u00020F\"\b\b\u0000\u0010.*\u00020\u00042\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/H\u0016¢\u0006\u0004\bG\u0010HRr\u0010J\u001a`\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040/\u0012N\u0012L\b\u0001\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b04\u0012\u0006\u0012\u0004\u0018\u00010501j\b\u0012\u0004\u0012\u00020\u0004`60I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KRN\u0010M\u001a<\u0012\u0004\u0012\u00020\u000b\u00122\u00120\u0012,\u0012*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0<\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001004\u0012\u0006\u0012\u0004\u0018\u0001050;0L0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010KR \u0010O\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020N0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010K¨\u0006P"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/ActionRegistryImpl;", "Lcom/paytm/sprint/sdk/sdui/actions/ActionRegistry;", "<init>", "()V", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;", "context", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "dispatchIn", "(Lcom/paytm/sprint/sdk/sdui/actions/Action;Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getActionCondition", "(Lcom/paytm/sprint/sdk/sdui/actions/Action;)Ljava/lang/String;", "dispatchSingle", "result", "", "handleActionCallbacks", "(Lcom/paytm/sprint/sdk/sdui/actions/Action;Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Sequence;", "dispatchSequence", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$Sequence;Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Parallel;", "dispatchParallel", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$Parallel;Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Condition;", "dispatchCondition", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$Condition;Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Debounce;", "dispatchDebounce", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$Debounce;Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Loop;", "dispatchLoop", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$Loop;Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Switch;", "dispatchSwitch", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$Switch;Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$DispatchEvent;", "dispatchEventAction", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$DispatchEvent;Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Emit;", "dispatchEmit", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$Emit;Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitDialog;", "dispatchSubmitDialog", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitDialog;Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "Lkotlin/reflect/KClass;", "actionClass", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "Lkotlin/coroutines/Continuation;", "", "Lcom/paytm/sprint/sdk/sdui/actions/ActionHandler;", "handler", "register", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function3;)V", GAUtil.EVENT, "Lkotlin/Function2;", "", "listener", "addEventListener", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "removeEventListener", "payload", "dispatchEvent", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatch", "clearAll", "", "hasHandler", "(Lkotlin/reflect/KClass;)Z", "", "handlers", "Ljava/util/Map;", "", "eventListeners", "Lkotlinx/coroutines/IDClkQ0;", "debounceJobs", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActionRegistryImpl implements ActionRegistry {
    public static final int $stable = 8;
    private final Map<KClass<? extends Action>, Function3<Action, ActionContext, Continuation<? super ActionResult>, Object>> handlers = new LinkedHashMap();
    private final Map<String, List<Function2<Map<String, String>, Continuation<? super Unit>, Object>>> eventListeners = new LinkedHashMap();
    private final Map<String, IDClkQ0> debounceJobs = new LinkedHashMap();

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl$dispatchCondition$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl", f = "ActionRegistry.kt", i = {0, 0}, l = {393}, m = "dispatchCondition", n = {"this", "context"}, s = {"L$0", "L$1"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionRegistryImpl.this.dispatchCondition(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl$dispatchDebounce$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl$dispatchDebounce$2", f = "ActionRegistry.kt", i = {}, l = {p497q7.SFMiYa.ERROR_CODE_409, 410}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ Action.Debounce $action;
        final /* synthetic */ ActionContext $context;
        final /* synthetic */ String $key;
        int label;
        final /* synthetic */ ActionRegistryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Action.Debounce debounce, ActionRegistryImpl actionRegistryImpl, ActionContext actionContext, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$action = debounce;
            this.this$0 = actionRegistryImpl;
            this.$context = actionContext;
            this.$key = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$action, this.this$0, this.$context, this.$key, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
        
            if (r7.dispatch(r1, r3, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L43
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L30
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)
                com.paytm.sprint.sdk.sdui.actions.Action$Debounce r7 = r6.$action
                long r4 = r7.getMs()
                r6.label = r3
                java.lang.Object r7 = kotlinx.coroutines.VX4rr.aXYSYCVY(r4, r6)
                if (r7 != r0) goto L30
                goto L42
            L30:
                com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl r7 = r6.this$0
                com.paytm.sprint.sdk.sdui.actions.Action$Debounce r1 = r6.$action
                com.paytm.sprint.sdk.sdui.actions.Action r1 = r1.getAction()
                com.paytm.sprint.sdk.sdui.actions.ActionContext r3 = r6.$context
                r6.label = r2
                java.lang.Object r7 = r7.dispatch(r1, r3, r6)
                if (r7 != r0) goto L43
            L42:
                return r0
            L43:
                com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl r7 = r6.this$0
                java.util.Map r7 = com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl.access$getDebounceJobs$p(r7)
                java.lang.String r0 = r6.$key
                r7.remove(r0)
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl$dispatchEmit$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl", f = "ActionRegistry.kt", i = {}, l = {484}, m = "dispatchEmit", n = {}, s = {})
    public static final class C24891 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C24891(Continuation<? super C24891> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionRegistryImpl.this.dispatchEmit(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl$dispatchEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl", f = "ActionRegistry.kt", i = {0, 0}, l = {209}, m = "dispatchEvent", n = {GAUtil.EVENT, "payload"}, s = {"L$0", "L$1"})
    public static final class C24901 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C24901(Continuation<? super C24901> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionRegistryImpl.this.dispatchEvent(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl$dispatchEventAction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl", f = "ActionRegistry.kt", i = {}, l = {JourneyWidgetV2.MESSAGE_KEY_TIMER}, m = "dispatchEventAction", n = {}, s = {})
    public static final class C24911 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C24911(Continuation<? super C24911> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionRegistryImpl.this.dispatchEventAction(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl$dispatchLoop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl", f = "ActionRegistry.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {425, 430}, m = "dispatchLoop", n = {"this", "action", "context", "index", "this", "action", "context"}, s = {"L$0", "L$1", "L$2", "I$2", "L$0", "L$1", "L$2"})
    public static final class C24921 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C24921(Continuation<? super C24921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionRegistryImpl.this.dispatchLoop(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl$dispatchParallel$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl$dispatchParallel$2", f = "ActionRegistry.kt", i = {}, l = {370}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24932 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ Action.Parallel $action;
        final /* synthetic */ ActionContext $context;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ActionRegistryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24932(Action.Parallel parallel, ActionRegistryImpl actionRegistryImpl, ActionContext actionContext, Continuation<? super C24932> continuation) {
            super(2, continuation);
            this.$action = parallel;
            this.this$0 = actionRegistryImpl;
            this.$context = actionContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C24932 c24932 = new C24932(this.$action, this.this$0, this.$context, continuation);
            c24932.L$0 = obj;
            return c24932;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            Object obj2 = null;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                List<Action> actions = this.$action.getActions();
                ActionRegistryImpl actionRegistryImpl = this.this$0;
                ActionContext actionContext = this.$context;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(actions, 10));
                Iterator<T> it2 = actions.iterator();
                while (it2.hasNext()) {
                    arrayList.add(kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new ActionRegistryImpl$dispatchParallel$2$results$1$1(actionRegistryImpl, (Action) it2.next(), actionContext, null), 3, null));
                }
                this.label = 1;
                obj = kotlinx.coroutines.XbU7b.eszJ2B0a(arrayList, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            for (Object obj3 : (List) obj) {
                if (((ActionResult) obj3) instanceof ActionResult.Failure) {
                    obj2 = obj3;
                    break;
                }
            }
            ActionResult actionResult = (ActionResult) obj2;
            return actionResult == null ? ActionResult.Success.INSTANCE : actionResult;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super ActionResult> continuation) {
            return ((C24932) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl$dispatchSequence$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl", f = "ActionRegistry.kt", i = {0, 0}, l = {355}, m = "dispatchSequence", n = {"this", "context"}, s = {"L$0", "L$1"})
    public static final class C24941 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C24941(Continuation<? super C24941> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionRegistryImpl.this.dispatchSequence(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl$dispatchSingle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl", f = "ActionRegistry.kt", i = {0, 0, 0, 1, 1, 1, 1, 2}, l = {314, 316, 321}, m = "dispatchSingle", n = {"this", "action", "context", "this", "action", "context", "result", "failure"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0"})
    public static final class C24951 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C24951(Continuation<? super C24951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionRegistryImpl.this.dispatchSingle(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl$dispatchSwitch$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl", f = "ActionRegistry.kt", i = {0, 0}, l = {p497q7.SFMiYa.INTENT_ALTERNATE_REQUEST_SIGN_IN}, m = "dispatchSwitch", n = {"this", "context"}, s = {"L$0", "L$1"})
    public static final class C24961 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C24961(Continuation<? super C24961> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionRegistryImpl.this.dispatchSwitch(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl$handleActionCallbacks$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl", f = "ActionRegistry.kt", i = {0, 0, 1, 1}, l = {342, 345}, m = "handleActionCallbacks", n = {"this", "context", "this", "context"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class C24971 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C24971(Continuation<? super C24971> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionRegistryImpl.this.handleActionCallbacks(null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0093  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object dispatchCondition(Action.Condition condition, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
        AnonymousClass1 anonymousClass1;
        String condition2;
        Iterator it2;
        ActionRegistryImpl actionRegistryImpl;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.DEBUG;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "ActionRegistry", "Condition: Original condition='" + condition.getCondition() + "'");
            }
            BindsValue bindsValue = actionContext.getBindsValue();
            if (bindsValue == null) {
                condition2 = condition.getCondition();
            } else {
                if (!StringsKt.contains$default((CharSequence) condition.getCondition(), (CharSequence) "{{", false, 2, (Object) null)) {
                    bindsValue = null;
                }
                if (bindsValue == null || (condition2 = ExpressionEvaluator.INSTANCE.resolveTemplates(condition.getCondition(), bindsValue, actionContext.getCurrentValue())) == null) {
                    condition2 = condition.getCondition();
                }
            }
            String strResolve = actionContext.getTemplateResolver().resolve(condition2, actionContext);
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "ActionRegistry", "Condition: Resolved condition='" + strResolve + "'");
            }
            boolean zEvaluate = ExpressionEvaluator.INSTANCE.evaluate(strResolve, actionContext.getStateProvider(), actionContext.getCurrentValue());
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "ActionRegistry", "Condition: isTrue=" + zEvaluate + ", thenActions=" + condition.getThenActions().size() + ", elseActions=" + condition.getElseActions().size());
            }
            List<Action> thenActions = zEvaluate ? condition.getThenActions() : condition.getElseActions();
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "ActionRegistry", "Condition: Executing " + thenActions.size() + " actions");
            }
            it2 = thenActions.iterator();
            actionRegistryImpl = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it2 = (Iterator) anonymousClass1.L$2;
            actionContext = (ActionContext) anonymousClass1.L$1;
            actionRegistryImpl = (ActionRegistryImpl) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        while (it2.hasNext()) {
            Action action = (Action) it2.next();
            anonymousClass1.L$0 = actionRegistryImpl;
            anonymousClass1.L$1 = actionContext;
            anonymousClass1.L$2 = it2;
            anonymousClass1.label = 1;
            if (actionRegistryImpl.dispatch(action, actionContext, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return ActionResult.Success.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object dispatchDebounce(Action.Debounce debounce, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
        String simpleName = Reflection.getOrCreateKotlinClass(debounce.getAction().getClass()).getSimpleName();
        String componentId = actionContext.getComponentId();
        if (componentId == null) {
            componentId = DataProviderConfigKt.DATASOURCE_TYPE_GLOBAL;
        }
        String str = simpleName + "_" + componentId;
        IDClkQ0 iDClkQ0 = this.debounceJobs.get(str);
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.debounceJobs.put(str, kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new AnonymousClass2(debounce, this, actionContext, str, null), 3, null));
        return ActionResult.Success.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object dispatchEmit(Action.Emit emit, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
        C24891 c24891;
        if (continuation instanceof C24891) {
            c24891 = (C24891) continuation;
            int i10 = c24891.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24891.label = i10 - Integer.MIN_VALUE;
            } else {
                c24891 = new C24891(continuation);
            }
        } else {
            c24891 = new C24891(continuation);
        }
        Object obj = c24891.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c24891.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (StringsKt.isBlank(emit.getEvent())) {
                SprintLogger sprintLogger = SprintLogger.INSTANCE;
                SprintLogger.Level level = SprintLogger.Level.WARN;
                if (sprintLogger.isEnabled(level)) {
                    sprintLogger.log(level, "ActionRegistry", "emit: missing 'event' name — skipping");
                }
                return new ActionResult.Failure("emit: missing event name");
            }
            BindsValue bindsValue = actionContext.getBindsValue();
            BundleInstance bundleInstanceStrictEmitViolation = null;
            if (bindsValue != null) {
                SprintConfig config = SprintSDK.INSTANCE.getConfig();
                if (config == null || !config.getStrictBundles()) {
                    bindsValue = null;
                }
                if (bindsValue != null) {
                    bundleInstanceStrictEmitViolation = BundleInstances.INSTANCE.strictEmitViolation(emit.getEvent(), bindsValue);
                }
            }
            if (bundleInstanceStrictEmitViolation != null) {
                SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
                SprintLogger.Level level2 = SprintLogger.Level.WARN;
                if (sprintLogger2.isEnabled(level2)) {
                    sprintLogger2.log(level2, "ActionRegistry", "emit '" + emit.getEvent() + "' rejected: not declared by network bundle " + bundleInstanceStrictEmitViolation.getBundle() + "/" + bundleInstanceStrictEmitViolation.getNode());
                }
                return new ActionResult.Failure("emit '" + emit.getEvent() + "' not declared by " + bundleInstanceStrictEmitViolation.getBundle() + "/" + bundleInstanceStrictEmitViolation.getNode());
            }
            Map<String, String> payload = emit.getPayload();
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(payload.size()));
            Iterator<T> it2 = payload.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                linkedHashMap.put(entry.getKey(), actionContext.getTemplateResolver().resolve((String) entry.getValue(), actionContext));
            }
            SprintEventSink eventSink = actionContext.getEventSink();
            if (!(eventSink != null ? eventSink.emit(emit.getEvent(), linkedHashMap, actionContext.getComponentId()) : false)) {
                SprintLogger sprintLogger3 = SprintLogger.INSTANCE;
                SprintLogger.Level level3 = SprintLogger.Level.WARN;
                if (sprintLogger3.isEnabled(level3)) {
                    sprintLogger3.log(level3, "ActionRegistry", "emit '" + emit.getEvent() + "': no enclosing eventActions handler");
                }
            }
            String event = emit.getEvent();
            c24891.label = 1;
            if (dispatchEvent(event, linkedHashMap, c24891) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return ActionResult.Success.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object dispatchEventAction(Action.DispatchEvent dispatchEvent, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
        C24911 c24911;
        if (continuation instanceof C24911) {
            c24911 = (C24911) continuation;
            int i10 = c24911.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24911.label = i10 - Integer.MIN_VALUE;
            } else {
                c24911 = new C24911(continuation);
            }
        } else {
            c24911 = new C24911(continuation);
        }
        Object obj = c24911.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c24911.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Map<String, String> payload = dispatchEvent.getPayload();
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(payload.size()));
            Iterator<T> it2 = payload.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                linkedHashMap.put(entry.getKey(), actionContext.getTemplateResolver().resolve((String) entry.getValue(), actionContext));
            }
            String event = dispatchEvent.getEvent();
            c24911.label = 1;
            if (dispatchEvent(event, linkedHashMap, c24911) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return ActionResult.Success.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object dispatchIn(Action action, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
        String target;
        String target2;
        String actionCondition = getActionCondition(action);
        if (actionCondition != null && !ExpressionEvaluator.INSTANCE.evaluate(actionCondition, actionContext.getStateProvider(), actionContext.getCurrentValue())) {
            return ActionResult.Success.INSTANCE;
        }
        if (action instanceof Action.Sequence) {
            return dispatchSequence((Action.Sequence) action, actionContext, continuation);
        }
        if (action instanceof Action.Parallel) {
            return dispatchParallel((Action.Parallel) action, actionContext, continuation);
        }
        if (action instanceof Action.Condition) {
            return dispatchCondition((Action.Condition) action, actionContext, continuation);
        }
        if (action instanceof Action.Debounce) {
            return dispatchDebounce((Action.Debounce) action, actionContext, continuation);
        }
        if (action instanceof Action.Loop) {
            return dispatchLoop((Action.Loop) action, actionContext, continuation);
        }
        if (action instanceof Action.Switch) {
            return dispatchSwitch((Action.Switch) action, actionContext, continuation);
        }
        if (action instanceof Action.DispatchEvent) {
            return dispatchEventAction((Action.DispatchEvent) action, actionContext, continuation);
        }
        if (action instanceof Action.Emit) {
            return dispatchEmit((Action.Emit) action, actionContext, continuation);
        }
        if (action instanceof Action.SubmitDialog) {
            return dispatchSubmitDialog((Action.SubmitDialog) action, actionContext, continuation);
        }
        if (action instanceof Action.TriggerAnimation) {
            Action.TriggerAnimation triggerAnimation = (Action.TriggerAnimation) action;
            if (!Intrinsics.areEqual(triggerAnimation.getTarget(), "self") || (target2 = actionContext.getComponentId()) == null) {
                target2 = triggerAnimation.getTarget();
            }
            AnimationControllerRegistry.INSTANCE.fire(target2, triggerAnimation.getId());
            return ActionResult.Success.INSTANCE;
        }
        if (!(action instanceof Action.TriggerRiveInput)) {
            return dispatchSingle(action, actionContext, continuation);
        }
        Action.TriggerRiveInput triggerRiveInput = (Action.TriggerRiveInput) action;
        if (!Intrinsics.areEqual(triggerRiveInput.getTarget(), "self") || (target = actionContext.getComponentId()) == null) {
            target = triggerRiveInput.getTarget();
        }
        SprintRiveInputRegistry.INSTANCE.dispatch(target, triggerRiveInput.getInput(), triggerRiveInput.getValue(), triggerRiveInput.getStateMachine());
        return ActionResult.Success.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x007a  */
    /* JADX WARN: Code duplicated, block: B:21:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:27:0x00da  */
    /* JADX WARN: Code duplicated, block: B:34:0x0104  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00fc -> B:33:0x00fd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object dispatchLoop(com.paytm.sprint.sdk.sdui.actions.Action.Loop r21, com.paytm.sprint.sdk.sdui.actions.ActionContext r22, kotlin.coroutines.Continuation<? super com.paytm.sprint.sdk.sdui.actions.ActionResult> r23) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl.dispatchLoop(com.paytm.sprint.sdk.sdui.actions.Action$Loop, com.paytm.sprint.sdk.sdui.actions.ActionContext, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object dispatchParallel(Action.Parallel parallel, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
        return YcaGN.dUI84(new C24932(parallel, this, actionContext, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    /* JADX WARN: Code duplicated, block: B:19:0x0065 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x006c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0063 -> B:20:0x0066). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object dispatchSequence(com.paytm.sprint.sdk.sdui.actions.Action.Sequence r6, com.paytm.sprint.sdk.sdui.actions.ActionContext r7, kotlin.coroutines.Continuation<? super com.paytm.sprint.sdk.sdui.actions.ActionResult> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl.C24941
            if (r0 == 0) goto L13
            r0 = r8
            com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl$dispatchSequence$1 r0 = (com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl.C24941) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl$dispatchSequence$1 r0 = new com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl$dispatchSequence$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r6 = r0.L$2
            java.util.Iterator r6 = (java.util.Iterator) r6
            java.lang.Object r7 = r0.L$1
            com.paytm.sprint.sdk.sdui.actions.ActionContext r7 = (com.paytm.sprint.sdk.sdui.actions.ActionContext) r7
            java.lang.Object r2 = r0.L$0
            com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl r2 = (com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L66
        L35:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3d:
            kotlin.ResultKt.throwOnFailure(r8)
            java.util.List r6 = r6.getActions()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
            r2 = r5
        L4b:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L6d
            java.lang.Object r8 = r6.next()
            com.paytm.sprint.sdk.sdui.actions.Action r8 = (com.paytm.sprint.sdk.sdui.actions.Action) r8
            r0.L$0 = r2
            r0.L$1 = r7
            r0.L$2 = r6
            r0.label = r3
            java.lang.Object r8 = r2.dispatch(r8, r7, r0)
            if (r8 != r1) goto L66
            return r1
        L66:
            com.paytm.sprint.sdk.sdui.actions.ActionResult r8 = (com.paytm.sprint.sdk.sdui.actions.ActionResult) r8
            boolean r4 = r8 instanceof com.paytm.sprint.sdk.sdui.actions.ActionResult.Failure
            if (r4 == 0) goto L4b
            return r8
        L6d:
            com.paytm.sprint.sdk.sdui.actions.ActionResult$Success r6 = com.paytm.sprint.sdk.sdui.actions.ActionResult.Success.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl.dispatchSequence(com.paytm.sprint.sdk.sdui.actions.Action$Sequence, com.paytm.sprint.sdk.sdui.actions.ActionContext, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a1, code lost:
    
        if (r2.handleActionCallbacks(r12, r14, r13, r0) == r1) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00fb, code lost:
    
        if (r5.handleActionCallbacks(r2, r14, r13, r0) == r1) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return r14;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00b3, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object dispatchSingle(com.paytm.sprint.sdk.sdui.actions.Action r12, com.paytm.sprint.sdk.sdui.actions.ActionContext r13, kotlin.coroutines.Continuation<? super com.paytm.sprint.sdk.sdui.actions.ActionResult> r14) {
        /*
            Method dump skipped, instruction units count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl.dispatchSingle(com.paytm.sprint.sdk.sdui.actions.Action, com.paytm.sprint.sdk.sdui.actions.ActionContext, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object dispatchSubmitDialog(Action.SubmitDialog submitDialog, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
        return dispatchSingle(submitDialog, actionContext, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object dispatchSwitch(Action.Switch r10, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
        C24961 c24961;
        Iterator it2;
        ActionRegistryImpl actionRegistryImpl;
        if (continuation instanceof C24961) {
            c24961 = (C24961) continuation;
            int i10 = c24961.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24961.label = i10 - Integer.MIN_VALUE;
            } else {
                c24961 = new C24961(continuation);
            }
        } else {
            c24961 = new C24961(continuation);
        }
        Object obj = c24961.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c24961.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            List<Action> defaultActions = r10.getCases().get(StringsKt.trim((CharSequence) actionContext.getTemplateResolver().resolve(r10.getExpression(), actionContext)).toString());
            if (defaultActions == null) {
                defaultActions = r10.getDefaultActions();
            }
            it2 = defaultActions.iterator();
            actionRegistryImpl = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it2 = (Iterator) c24961.L$2;
            actionContext = (ActionContext) c24961.L$1;
            actionRegistryImpl = (ActionRegistryImpl) c24961.L$0;
            ResultKt.throwOnFailure(obj);
        }
        while (it2.hasNext()) {
            Action action = (Action) it2.next();
            c24961.L$0 = actionRegistryImpl;
            c24961.L$1 = actionContext;
            c24961.L$2 = it2;
            c24961.label = 1;
            if (actionRegistryImpl.dispatch(action, actionContext, c24961) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return ActionResult.Success.INSTANCE;
    }

    private final String getActionCondition(Action action) {
        if (action instanceof Action.OpenSprintUI) {
            return ((Action.OpenSprintUI) action).getCondition();
        }
        if (action instanceof Action.OpenSprintDeeplink) {
            return ((Action.OpenSprintDeeplink) action).getCondition();
        }
        if (action instanceof Action.OpenSprintDialog) {
            return ((Action.OpenSprintDialog) action).getCondition();
        }
        if (action instanceof Action.OpenSprintBottomSheet) {
            return ((Action.OpenSprintBottomSheet) action).getCondition();
        }
        if (action instanceof Action.SetState) {
            return ((Action.SetState) action).getCondition();
        }
        if (action instanceof Action.RequestFocus) {
            return ((Action.RequestFocus) action).getCondition();
        }
        if (action instanceof Action.TriggerOnChange) {
            return ((Action.TriggerOnChange) action).getCondition();
        }
        if (action instanceof Action.ResetForm) {
            return ((Action.ResetForm) action).getCondition();
        }
        if (action instanceof Action.SubmitDialog) {
            return ((Action.SubmitDialog) action).getCondition();
        }
        if (action instanceof Action.SubmitForm) {
            return ((Action.SubmitForm) action).getCondition();
        }
        if (action instanceof Action.HttpRequest) {
            return ((Action.HttpRequest) action).getCondition();
        }
        if (action instanceof Action.ShowToast) {
            return ((Action.ShowToast) action).getCondition();
        }
        if (action instanceof Action.TriggerAnimation) {
            return ((Action.TriggerAnimation) action).getCondition();
        }
        if (action instanceof Action.TriggerRiveInput) {
            return ((Action.TriggerRiveInput) action).getCondition();
        }
        if (action instanceof Action.ShowDialog) {
            return ((Action.ShowDialog) action).getCondition();
        }
        if (action instanceof Action.ValidateForm) {
            return ((Action.ValidateForm) action).getCondition();
        }
        if (action instanceof Action.Validate) {
            return ((Action.Validate) action).getCondition();
        }
        if (action instanceof Action.Log) {
            return ((Action.Log) action).getCondition();
        }
        if (action instanceof Action.Delay) {
            return ((Action.Delay) action).getCondition();
        }
        if (action instanceof Action.Vibrate) {
            return ((Action.Vibrate) action).getCondition();
        }
        if (action instanceof Action.CopyToClipboard) {
            return ((Action.CopyToClipboard) action).getCondition();
        }
        if (action instanceof Action.DispatchEvent) {
            return ((Action.DispatchEvent) action).getCondition();
        }
        if (action instanceof Action.Emit) {
            return ((Action.Emit) action).getCondition();
        }
        if (action instanceof Action.Deeplink) {
            return ((Action.Deeplink) action).getCondition();
        }
        if (action instanceof Action.GoBack) {
            return ((Action.GoBack) action).getCondition();
        }
        if (action instanceof Action.FinishHost) {
            return ((Action.FinishHost) action).getCondition();
        }
        if (action instanceof Action.Sequence) {
            return ((Action.Sequence) action).getCondition();
        }
        if (action instanceof Action.Parallel) {
            return ((Action.Parallel) action).getCondition();
        }
        if (action instanceof Action.Debounce) {
            return ((Action.Debounce) action).getCondition();
        }
        if (action instanceof Action.Loop) {
            return ((Action.Loop) action).getCondition();
        }
        if (action instanceof Action.Switch) {
            return ((Action.Switch) action).getCondition();
        }
        if (action instanceof Action.CustomSprintAction) {
            return ((Action.CustomSprintAction) action).getCondition();
        }
        if (action instanceof Action.ScrollTo) {
            return ((Action.ScrollTo) action).getCondition();
        }
        if (action instanceof Action.Condition) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:? A[LOOP:0: B:31:0x00a8->B:49:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:? A[LOOP:1: B:39:0x00d1->B:53:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object handleActionCallbacks(Action action, ActionResult actionResult, ActionContext actionContext, Continuation<? super Unit> continuation) {
        C24971 c24971;
        Pair pair;
        Iterator it2;
        ActionContext actionContext2;
        ActionRegistryImpl actionRegistryImpl;
        Iterator it3;
        ActionContext actionContext3;
        ActionRegistryImpl actionRegistryImpl2;
        Action action2;
        Action action3;
        if (continuation instanceof C24971) {
            c24971 = (C24971) continuation;
            int i10 = c24971.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24971.label = i10 - Integer.MIN_VALUE;
            } else {
                c24971 = new C24971(continuation);
            }
        } else {
            c24971 = new C24971(continuation);
        }
        Object obj = c24971.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c24971.label;
        if (i11 != 0) {
            if (i11 == 1) {
                it2 = (Iterator) c24971.L$2;
                actionContext2 = (ActionContext) c24971.L$1;
                actionRegistryImpl = (ActionRegistryImpl) c24971.L$0;
                ResultKt.throwOnFailure(obj);
                while (it2.hasNext()) {
                    action2 = (Action) it2.next();
                    c24971.L$0 = actionRegistryImpl;
                    c24971.L$1 = actionContext2;
                    c24971.L$2 = it2;
                    c24971.label = 1;
                    if (actionRegistryImpl.dispatch(action2, actionContext2, c24971) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it3 = (Iterator) c24971.L$2;
            actionContext3 = (ActionContext) c24971.L$1;
            actionRegistryImpl2 = (ActionRegistryImpl) c24971.L$0;
            ResultKt.throwOnFailure(obj);
            while (it3.hasNext()) {
                action3 = (Action) it3.next();
                c24971.L$0 = actionRegistryImpl2;
                c24971.L$1 = actionContext3;
                c24971.L$2 = it3;
                c24971.label = 2;
                if (actionRegistryImpl2.dispatch(action3, actionContext3, c24971) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        if (action instanceof Action.SubmitForm) {
            Action.SubmitForm submitForm = (Action.SubmitForm) action;
            pair = TuplesKt.to(submitForm.getOnSuccess(), submitForm.getOnFailure());
        } else if (action instanceof Action.HttpRequest) {
            Action.HttpRequest httpRequest = (Action.HttpRequest) action;
            pair = TuplesKt.to(httpRequest.getOnSuccess(), httpRequest.getOnFailure());
        } else {
            pair = TuplesKt.to(CollectionsKt.emptyList(), CollectionsKt.emptyList());
        }
        List list = (List) pair.component1();
        List list2 = (List) pair.component2();
        if ((actionResult instanceof ActionResult.Success) || (actionResult instanceof ActionResult.Value)) {
            it2 = list.iterator();
            actionContext2 = actionContext;
            actionRegistryImpl = this;
            while (it2.hasNext()) {
                action2 = (Action) it2.next();
                c24971.L$0 = actionRegistryImpl;
                c24971.L$1 = actionContext2;
                c24971.L$2 = it2;
                c24971.label = 1;
                if (actionRegistryImpl.dispatch(action2, actionContext2, c24971) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (!(actionResult instanceof ActionResult.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        it3 = list2.iterator();
        actionContext3 = actionContext;
        actionRegistryImpl2 = this;
        while (it3.hasNext()) {
            action3 = (Action) it3.next();
            c24971.L$0 = actionRegistryImpl2;
            c24971.L$1 = actionContext3;
            c24971.L$2 = it3;
            c24971.label = 2;
            if (actionRegistryImpl2.dispatch(action3, actionContext3, c24971) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.paytm.sprint.sdk.sdui.actions.ActionRegistry
    public void addEventListener(String event, Function2<? super Map<String, String>, ? super Continuation<? super Unit>, ? extends Object> listener) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Map<String, List<Function2<Map<String, String>, Continuation<? super Unit>, Object>>> map = this.eventListeners;
        List<Function2<Map<String, String>, Continuation<? super Unit>, Object>> arrayList = map.get(event);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            map.put(event, arrayList);
        }
        arrayList.add(listener);
    }

    @Override // com.paytm.sprint.sdk.sdui.actions.ActionRegistry
    public void clearAll() {
        this.handlers.clear();
        this.eventListeners.clear();
        Iterator<T> it2 = this.debounceJobs.values().iterator();
        while (it2.hasNext()) {
            IDClkQ0.MY3jR.eszJ2B0a((IDClkQ0) it2.next(), null, 1, null);
        }
        this.debounceJobs.clear();
    }

    @Override // com.paytm.sprint.sdk.sdui.actions.ActionRegistry
    public Object dispatch(Action action, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
        if (action.getFromCaller()) {
            BindsValue bindsValue = actionContext.getBindsValue();
            BindsValue bindsValueCallerView = bindsValue != null ? BundleInstances.INSTANCE.callerView(bindsValue) : null;
            if (bindsValueCallerView != actionContext.getBindsValue()) {
                return dispatchIn(action, ActionContext.copy$default(actionContext, null, null, null, null, null, null, bindsValueCallerView, null, 191, null), continuation);
            }
        }
        return dispatchIn(action, actionContext, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0070 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0071 -> B:28:0x0073). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0083 -> B:28:0x0073). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0085 -> B:28:0x0073). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.paytm.sprint.sdk.sdui.actions.ActionRegistry
    public java.lang.Object dispatchEvent(java.lang.String r10, java.util.Map<java.lang.String, java.lang.String> r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl.C24901
            if (r0 == 0) goto L13
            r0 = r12
            com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl$dispatchEvent$1 r0 = (com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl.C24901) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl$dispatchEvent$1 r0 = new com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl$dispatchEvent$1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r10 = r0.L$2
            java.util.Iterator r10 = (java.util.Iterator) r10
            java.lang.Object r11 = r0.L$1
            java.util.Map r11 = (java.util.Map) r11
            java.lang.Object r2 = r0.L$0
            java.lang.String r2 = (java.lang.String) r2
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L35
            goto L73
        L35:
            r12 = move-exception
            goto L7b
        L37:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3f:
            kotlin.ResultKt.throwOnFailure(r12)
            java.util.Map<java.lang.String, java.util.List<kotlin.jvm.functions.Function2<java.util.Map<java.lang.String, java.lang.String>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object>>> r12 = r9.eventListeners
            java.lang.Object r12 = r12.get(r10)
            java.util.List r12 = (java.util.List) r12
            if (r12 == 0) goto La8
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
            r8 = r11
            r11 = r10
            r10 = r12
            r12 = r8
        L56:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto La8
            java.lang.Object r2 = r10.next()
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r0.L$0 = r11     // Catch: java.lang.Exception -> L76
            r0.L$1 = r12     // Catch: java.lang.Exception -> L76
            r0.L$2 = r10     // Catch: java.lang.Exception -> L76
            r0.label = r3     // Catch: java.lang.Exception -> L76
            java.lang.Object r2 = r2.invoke(r12, r0)     // Catch: java.lang.Exception -> L76
            if (r2 != r1) goto L71
            return r1
        L71:
            r2 = r11
            r11 = r12
        L73:
            r12 = r11
            r11 = r2
            goto L56
        L76:
            r2 = move-exception
            r8 = r2
            r2 = r11
            r11 = r12
            r12 = r8
        L7b:
            com.paytm.sprint.sdk.debug.SprintLogger r4 = com.paytm.sprint.sdk.debug.SprintLogger.INSTANCE
            com.paytm.sprint.sdk.debug.SprintLogger$Level r5 = com.paytm.sprint.sdk.debug.SprintLogger.Level.ERROR
            boolean r6 = r4.isEnabled(r5)
            if (r6 == 0) goto L73
            java.lang.String r12 = r12.getMessage()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Error in event listener for '"
            r6.append(r7)
            r6.append(r2)
            java.lang.String r7 = "': "
            r6.append(r7)
            r6.append(r12)
            java.lang.String r12 = r6.toString()
            java.lang.String r6 = "ActionRegistry"
            r4.log(r5, r6, r12)
            goto L73
        La8:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.actions.ActionRegistryImpl.dispatchEvent(java.lang.String, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.paytm.sprint.sdk.sdui.actions.ActionRegistry
    public <T extends Action> boolean hasHandler(KClass<T> actionClass) {
        Intrinsics.checkNotNullParameter(actionClass, "actionClass");
        return this.handlers.containsKey(actionClass);
    }

    @Override // com.paytm.sprint.sdk.sdui.actions.ActionRegistry
    public <T extends Action> void register(KClass<T> actionClass, Function3<? super T, ? super ActionContext, ? super Continuation<? super ActionResult>, ? extends Object> handler) {
        Intrinsics.checkNotNullParameter(actionClass, "actionClass");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.handlers.put(actionClass, handler);
    }

    @Override // com.paytm.sprint.sdk.sdui.actions.ActionRegistry
    public void removeEventListener(String event, Function2<? super Map<String, String>, ? super Continuation<? super Unit>, ? extends Object> listener) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(listener, "listener");
        List<Function2<Map<String, String>, Continuation<? super Unit>, Object>> list = this.eventListeners.get(event);
        if (list != null) {
            list.remove(listener);
        }
    }
}
