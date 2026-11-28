package com.paytm.sprint.sdk.sdui.actions;

import com.paytm.sprint.sdk.debug.ActionLogEntry;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.platform.TimeUtils_androidKt;
import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011\u0012\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0004\b\u0016\u0010\u0017Bg\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011¢\u0006\u0004\b\u0016\u0010\u0018JH\u0010 \u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u000e2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0004\b \u0010!JR\u0010#\u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0004\b#\u0010$JT\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001f0%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0%2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0004¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0006¢\u0006\u0004\b+\u0010,JC\u00102\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020\u001a2\b\u00100\u001a\u0004\u0018\u00010\u001a2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b2\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00105R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00106R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00107R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00108R\"\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00108R\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00109R%\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\f\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0015\u00108\u001a\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "", "Lcom/paytm/sprint/sdk/sdui/actions/ActionRegistry;", "actionRegistry", "Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "stateProvider", "Lcom/paytm/sprint/sdk/sdui/actions/TemplateResolver;", "templateResolver", "Lkotlinx/coroutines/QLaNltKD;", "coroutineScope", "Lkotlin/Function1;", "Lcom/paytm/sprint/sdk/sdui/actions/DialogState;", "", "showDialog", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "onActionHandler", "Lkotlin/Function0;", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "defaultBindsValue", "Lcom/paytm/sprint/sdk/debug/ActionLogEntry;", "actionTracer", "<init>", "(Lcom/paytm/sprint/sdk/sdui/actions/ActionRegistry;Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;Lcom/paytm/sprint/sdk/sdui/actions/TemplateResolver;Lkotlinx/coroutines/QLaNltKD;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "(Lcom/paytm/sprint/sdk/sdui/actions/ActionRegistry;Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;Lcom/paytm/sprint/sdk/sdui/actions/TemplateResolver;Lkotlinx/coroutines/QLaNltKD;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "action", "", "currentValue", "componentId", "formId", "bindsValue", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "dispatch", "(Lcom/paytm/sprint/sdk/sdui/actions/Action;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eventKey", "dispatchForEvent", "(Lcom/paytm/sprint/sdk/sdui/actions/Action;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "actions", "dispatchAll", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStateProvider", "()Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "getTemplateResolver", "()Lcom/paytm/sprint/sdk/sdui/actions/TemplateResolver;", "title", "message", "confirmText", "cancelText", "onResult", "requestDialog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lcom/paytm/sprint/sdk/sdui/actions/ActionRegistry;", "Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "Lcom/paytm/sprint/sdk/sdui/actions/TemplateResolver;", "Lkotlinx/coroutines/QLaNltKD;", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function0;", "getActionTracer", "()Lkotlin/jvm/functions/Function1;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActionDispatcher {
    public static final int $stable = 8;
    private final ActionRegistry actionRegistry;
    private final Function1<ActionLogEntry, Unit> actionTracer;
    private final QLaNltKD coroutineScope;
    private final Function0<BindsValue> defaultBindsValue;
    private final Function1<Action, Boolean> onActionHandler;
    private final Function1<DialogState, Unit> showDialog;
    private final StateProvider stateProvider;
    private final TemplateResolver templateResolver;

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionDispatcher$dispatchAll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionDispatcher", f = "ActionExecutor.kt", i = {0, 0, 0, 0, 0, 0}, l = {338}, m = "dispatchAll", n = {"this", "currentValue", "componentId", "formId", "bindsValue", "destination$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    public static final class C24871 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public C24871(Continuation<? super C24871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionDispatcher.this.dispatchAll(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionDispatcher$dispatchForEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionDispatcher", f = "ActionExecutor.kt", i = {0, 0, 0, 0, 0}, l = {321}, m = "dispatchForEvent", n = {"this", "action", "eventKey", "componentId", "startMs"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0"})
    public static final class C24881 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C24881(Continuation<? super C24881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionDispatcher.this.dispatchForEvent(null, null, null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActionDispatcher(ActionRegistry actionRegistry, StateProvider stateProvider, TemplateResolver templateResolver, QLaNltKD coroutineScope, Function1<? super DialogState, Unit> showDialog, Function1<? super Action, Boolean> function1, Function0<BindsValue> defaultBindsValue, Function1<? super ActionLogEntry, Unit> function2) {
        Intrinsics.checkNotNullParameter(actionRegistry, "actionRegistry");
        Intrinsics.checkNotNullParameter(stateProvider, "stateProvider");
        Intrinsics.checkNotNullParameter(templateResolver, "templateResolver");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(showDialog, "showDialog");
        Intrinsics.checkNotNullParameter(defaultBindsValue, "defaultBindsValue");
        this.actionRegistry = actionRegistry;
        this.stateProvider = stateProvider;
        this.templateResolver = templateResolver;
        this.coroutineScope = coroutineScope;
        this.showDialog = showDialog;
        this.onActionHandler = function1;
        this.defaultBindsValue = defaultBindsValue;
        this.actionTracer = function2;
    }

    public static /* synthetic */ Object dispatch$default(ActionDispatcher actionDispatcher, Action action, String str, String str2, String str3, BindsValue bindsValue, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        if ((i10 & 16) != 0) {
            bindsValue = null;
        }
        return actionDispatcher.dispatch(action, str, str2, str3, bindsValue, continuation);
    }

    public static /* synthetic */ Object dispatchAll$default(ActionDispatcher actionDispatcher, List list, String str, String str2, String str3, BindsValue bindsValue, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        if ((i10 & 16) != 0) {
            bindsValue = null;
        }
        return actionDispatcher.dispatchAll(list, str, str2, str3, bindsValue, continuation);
    }

    public static /* synthetic */ Object dispatchForEvent$default(ActionDispatcher actionDispatcher, Action action, String str, String str2, String str3, String str4, BindsValue bindsValue, Continuation continuation, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        if ((i10 & 16) != 0) {
            str4 = null;
        }
        if ((i10 & 32) != 0) {
            bindsValue = null;
        }
        return actionDispatcher.dispatchForEvent(action, str, str2, str3, str4, bindsValue, continuation);
    }

    public final Object dispatch(Action action, String str, String str2, String str3, BindsValue bindsValue, Continuation<? super ActionResult> continuation) {
        return dispatchForEvent(action, null, str, str2, str3, bindsValue, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x007b  */
    /* JADX WARN: Code duplicated, block: B:19:0x009a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x009b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x009b -> B:21:0x009e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object dispatchAll(java.util.List<? extends com.paytm.sprint.sdk.sdui.actions.Action> r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, com.paytm.sprint.sdk.sdui.engine.BindsValue r17, kotlin.coroutines.Continuation<? super java.util.List<? extends com.paytm.sprint.sdk.sdui.actions.ActionResult>> r18) {
        /*
            r12 = this;
            r0 = r18
            boolean r1 = r0 instanceof com.paytm.sprint.sdk.sdui.actions.ActionDispatcher.C24871
            if (r1 == 0) goto L15
            r1 = r0
            com.paytm.sprint.sdk.sdui.actions.ActionDispatcher$dispatchAll$1 r1 = (com.paytm.sprint.sdk.sdui.actions.ActionDispatcher.C24871) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.paytm.sprint.sdk.sdui.actions.ActionDispatcher$dispatchAll$1 r1 = new com.paytm.sprint.sdk.sdui.actions.ActionDispatcher$dispatchAll$1
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L57
            if (r3 != r4) goto L4f
            java.lang.Object r13 = r1.L$7
            java.util.Collection r13 = (java.util.Collection) r13
            java.lang.Object r3 = r1.L$6
            java.util.Iterator r3 = (java.util.Iterator) r3
            java.lang.Object r5 = r1.L$5
            java.util.Collection r5 = (java.util.Collection) r5
            java.lang.Object r6 = r1.L$4
            com.paytm.sprint.sdk.sdui.engine.BindsValue r6 = (com.paytm.sprint.sdk.sdui.engine.BindsValue) r6
            java.lang.Object r7 = r1.L$3
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r1.L$2
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r1.L$1
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r10 = r1.L$0
            com.paytm.sprint.sdk.sdui.actions.ActionDispatcher r10 = (com.paytm.sprint.sdk.sdui.actions.ActionDispatcher) r10
            kotlin.ResultKt.throwOnFailure(r0)
            r11 = r9
            r9 = r7
            r7 = r11
            r11 = r1
            goto L9e
        L4f:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L57:
            kotlin.ResultKt.throwOnFailure(r0)
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.ArrayList r0 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r13, r3)
            r0.<init>(r3)
            java.util.Iterator r13 = r13.iterator()
            r5 = r12
            r3 = r13
            r7 = r14
            r8 = r15
            r9 = r16
            r10 = r17
            r13 = r0
            r11 = r1
        L75:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto La7
            java.lang.Object r0 = r3.next()
            r6 = r0
            com.paytm.sprint.sdk.sdui.actions.Action r6 = (com.paytm.sprint.sdk.sdui.actions.Action) r6
            r11.L$0 = r5
            r11.L$1 = r7
            r11.L$2 = r8
            r11.L$3 = r9
            r11.L$4 = r10
            r11.L$5 = r13
            r11.L$6 = r3
            r11.L$7 = r13
            r11.label = r4
            java.lang.Object r0 = r5.dispatch(r6, r7, r8, r9, r10, r11)
            if (r0 != r2) goto L9b
            return r2
        L9b:
            r6 = r10
            r10 = r5
            r5 = r13
        L9e:
            com.paytm.sprint.sdk.sdui.actions.ActionResult r0 = (com.paytm.sprint.sdk.sdui.actions.ActionResult) r0
            r13.add(r0)
            r13 = r5
            r5 = r10
            r10 = r6
            goto L75
        La7:
            java.util.List r13 = (java.util.List) r13
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.actions.ActionDispatcher.dispatchAll(java.util.List, java.lang.String, java.lang.String, java.lang.String, com.paytm.sprint.sdk.sdui.engine.BindsValue, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object dispatchForEvent(Action action, String str, String str2, String str3, String str4, BindsValue bindsValue, Continuation<? super ActionResult> continuation) {
        C24881 c24881;
        String str5;
        String str6;
        ActionDispatcher actionDispatcher;
        long j10;
        Action action2;
        if (continuation instanceof C24881) {
            c24881 = (C24881) continuation;
            int i10 = c24881.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24881.label = i10 - Integer.MIN_VALUE;
            } else {
                c24881 = new C24881(continuation);
            }
        } else {
            c24881 = new C24881(continuation);
        }
        Object objDispatch = c24881.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c24881.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDispatch);
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.DEBUG;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "ActionExecutor", "ActionDispatcher: Dispatching " + Reflection.getOrCreateKotlinClass(action.getClass()).getSimpleName());
            }
            long jCurrentTimeMillis = this.actionTracer != null ? TimeUtils_androidKt.currentTimeMillis() : 0L;
            Function1<Action, Boolean> function1 = this.onActionHandler;
            if (function1 != null && function1.invoke(action).booleanValue()) {
                sprintLogger.d("ActionExecutor", "ActionDispatcher: Action handled by custom handler");
                Function1<ActionLogEntry, Unit> function2 = this.actionTracer;
                if (function2 != null) {
                    function2.invoke(ActionLogEntry.copy$default(ActionExecutorKt.buildActionLogEntry(action, ActionResult.Success.INSTANCE, str3, str, jCurrentTimeMillis), 0L, 0L, null, null, null, null, null, null, null, "host handler", null, null, false, null, null, 0, 65023, null));
                }
                return ActionResult.Success.INSTANCE;
            }
            BindsValue bindsValueInvoke = bindsValue == null ? this.defaultBindsValue.invoke() : bindsValue;
            str5 = str3;
            ActionContext actionContext = new ActionContext(this.stateProvider, this.templateResolver, str2, str5, str4, null, bindsValueInvoke, bindsValueInvoke != null ? bindsValueInvoke.resolveEventSink() : null, 32, null);
            ActionRegistry actionRegistry = this.actionRegistry;
            c24881.L$0 = this;
            c24881.L$1 = action;
            str6 = str;
            c24881.L$2 = str6;
            c24881.L$3 = str5;
            c24881.J$0 = jCurrentTimeMillis;
            c24881.label = 1;
            objDispatch = actionRegistry.dispatch(action, actionContext, c24881);
            if (objDispatch == coroutine_suspended) {
                return coroutine_suspended;
            }
            actionDispatcher = this;
            j10 = jCurrentTimeMillis;
            action2 = action;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j11 = c24881.J$0;
            String str7 = (String) c24881.L$3;
            String str8 = (String) c24881.L$2;
            action2 = (Action) c24881.L$1;
            actionDispatcher = (ActionDispatcher) c24881.L$0;
            ResultKt.throwOnFailure(objDispatch);
            str5 = str7;
            j10 = j11;
            str6 = str8;
        }
        ActionResult actionResult = (ActionResult) objDispatch;
        SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
        SprintLogger.Level level2 = SprintLogger.Level.DEBUG;
        if (sprintLogger2.isEnabled(level2)) {
            sprintLogger2.log(level2, "ActionExecutor", "ActionDispatcher: Result for " + Reflection.getOrCreateKotlinClass(action2.getClass()).getSimpleName() + ": " + actionResult);
        }
        Function1<ActionLogEntry, Unit> function3 = actionDispatcher.actionTracer;
        if (function3 == null) {
            return actionResult;
        }
        function3.invoke(ActionExecutorKt.buildActionLogEntry(action2, actionResult, str5, str6, j10));
        return actionResult;
    }

    public final Function1<ActionLogEntry, Unit> getActionTracer() {
        return this.actionTracer;
    }

    public final StateProvider getStateProvider() {
        return this.stateProvider;
    }

    public final TemplateResolver getTemplateResolver() {
        return this.templateResolver;
    }

    public final void requestDialog(String title, String message, String confirmText, String cancelText, Function1<? super Boolean, Unit> onResult) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(confirmText, "confirmText");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        this.showDialog.invoke(new DialogState(title, message, confirmText, cancelText, onResult));
    }

    public /* synthetic */ ActionDispatcher(ActionRegistry actionRegistry, StateProvider stateProvider, TemplateResolver templateResolver, QLaNltKD qLaNltKD, Function1 function1, Function1 function2, Function0 function0, Function1 function3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(actionRegistry, stateProvider, templateResolver, qLaNltKD, function1, (i10 & 32) != 0 ? null : function2, (i10 & 64) != 0 ? new Function0() { // from class: com.paytm.sprint.sdk.sdui.actions.ActionDispatcher.1
            @Override // kotlin.jvm.functions.Function0
            public final Void invoke() {
                return null;
            }
        } : function0, (i10 & 128) != 0 ? null : function3);
    }

    public /* synthetic */ ActionDispatcher(ActionRegistry actionRegistry, StateProvider stateProvider, TemplateResolver templateResolver, QLaNltKD qLaNltKD, Function1 function1, Function1 function2, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(actionRegistry, stateProvider, templateResolver, qLaNltKD, function1, (i10 & 32) != 0 ? null : function2, (i10 & 64) != 0 ? new Function0() { // from class: com.paytm.sprint.sdk.sdui.actions.ActionDispatcher.2
            @Override // kotlin.jvm.functions.Function0
            public final Void invoke() {
                return null;
            }
        } : function0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility only")
    public /* synthetic */ ActionDispatcher(ActionRegistry actionRegistry, StateProvider stateProvider, TemplateResolver templateResolver, QLaNltKD coroutineScope, Function1 showDialog, Function1 function1, Function0 defaultBindsValue) {
        this(actionRegistry, stateProvider, templateResolver, coroutineScope, showDialog, function1, defaultBindsValue, null);
        Intrinsics.checkNotNullParameter(actionRegistry, "actionRegistry");
        Intrinsics.checkNotNullParameter(stateProvider, "stateProvider");
        Intrinsics.checkNotNullParameter(templateResolver, "templateResolver");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(showDialog, "showDialog");
        Intrinsics.checkNotNullParameter(defaultBindsValue, "defaultBindsValue");
    }
}
