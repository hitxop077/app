package com.paytm.sprint.sdk.sdui.actions;

import com.paytm.sprint.sdk.GtmUrlResolverKt;
import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.SprintConfig;
import com.paytm.sprint.sdk.SprintSDK;
import com.paytm.sprint.sdk.debug.ActionLogEntry;
import com.paytm.sprint.sdk.debug.PiiRedactor;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.delegates.CustomActionRegistry;
import com.paytm.sprint.sdk.delegates.CustomActionResolution;
import com.paytm.sprint.sdk.navigation.SprintNavigationDelegate;
import com.paytm.sprint.sdk.platform.PlatformContext;
import com.paytm.sprint.sdk.platform.PlatformContextHolder;
import com.paytm.sprint.sdk.platform.TimeUtils_androidKt;
import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import com.paytm.sprint.sdk.sdui.engine.DataProviderConfigKt;
import com.paytm.sprint.sdk.sdui.network.HttpClientProvider;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a+\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a;\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0017\u001a#\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00192\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\rH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a!\u0010!\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0000¢\u0006\u0004\b!\u0010\"\u001a)\u0010)\u001a\u00020(2\u0006\u0010#\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010'\u001a\u00020&H\u0000¢\u0006\u0004\b)\u0010*\u001a¶\u0002\u0010C\u001a\u00020(2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u00062\u008e\u0001\b\u0002\u0010:\u001a\u0087\u0001\u0012\u0013\u0012\u00110\r¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(3\u0012\u0013\u0012\u00110\r¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(4\u0012\u0013\u0012\u00110\r¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(5\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(6\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020(07¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020(\u0018\u000100j\u0004\u0018\u0001`92\u0014\b\u0002\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020(0728\b\u0002\u0010?\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(=\u0012\u0013\u0012\u00110\r¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(>\u0012\u0004\u0012\u00020(0<2$\b\u0002\u0010B\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020@\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0A\u0012\u0006\u0012\u0004\u0018\u00010$0<H\u0000¢\u0006\u0004\bC\u0010D*\u0084\u0002\u0010E\"\u007f\u0012\u0013\u0012\u00110\r¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(3\u0012\u0013\u0012\u00110\r¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(4\u0012\u0013\u0012\u00110\r¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(5\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(6\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020(07¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020(002\u007f\u0012\u0013\u0012\u00110\r¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(3\u0012\u0013\u0012\u00110\r¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(4\u0012\u0013\u0012\u00110\r¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(5\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(6\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020(07¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020(00¨\u0006F"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/PlatformActionExecutor;", "platformExecutor", "Lkotlinx/coroutines/QLaNltKD;", "coroutineScope", "Lkotlin/Pair;", "Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "createDeeplinkParentContext", "(Lcom/paytm/sprint/sdk/sdui/actions/PlatformActionExecutor;Lkotlinx/coroutines/QLaNltKD;)Lkotlin/Pair;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "result", "", "componentId", "eventKey", "", "startMs", "Lcom/paytm/sprint/sdk/debug/ActionLogEntry;", "buildActionLogEntry", "(Lcom/paytm/sprint/sdk/sdui/actions/Action;Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;Ljava/lang/String;Ljava/lang/String;J)Lcom/paytm/sprint/sdk/debug/ActionLogEntry;", "", "actionHasOnSuccess", "(Lcom/paytm/sprint/sdk/sdui/actions/Action;)Z", "actionHasOnFailure", "", "actionParamsSummary", "(Lcom/paytm/sprint/sdk/sdui/actions/Action;)Ljava/util/Map;", "raw", "rawCustomSprintArgLikelyContainsBindPlaceholders", "(Ljava/lang/String;)Z", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "bindsValue", "resolveCustomSprintActionArgWithBinds", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;)Ljava/lang/String;", "key", "", "value", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;", "context", "", "writeSetState", "(Ljava/lang/String;Ljava/lang/Object;Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;)V", "Lcom/paytm/sprint/sdk/sdui/actions/ActionRegistry;", "actionRegistry", "executor", "stateProvider", "actionDispatcher", "Lkotlin/Function5;", "Lkotlin/ParameterName;", "name", "title", "message", "confirmText", "cancelText", "Lkotlin/Function1;", "onResult", "Lcom/paytm/sprint/sdk/sdui/actions/DialogCallback;", "showDialogCallback", "onRequestFocus", "Lkotlin/Function2;", "stateKey", "currentValue", "onTriggerOnChange", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ScrollTo;", "Lkotlin/coroutines/Continuation;", "onScrollTo", "registerDefaultHandlers", "(Lcom/paytm/sprint/sdk/sdui/actions/ActionRegistry;Lcom/paytm/sprint/sdk/sdui/actions/PlatformActionExecutor;Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "DialogCallback", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ActionExecutorKt {

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$10, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintBottomSheet;", "context", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$10", f = "ActionExecutor.kt", i = {}, l = {661}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass10 extends SuspendLambda implements Function3<Action.OpenSprintBottomSheet, ActionContext, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ ActionDispatcher $actionDispatcher;
        final /* synthetic */ PlatformActionExecutor $executor;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass10(PlatformActionExecutor platformActionExecutor, ActionDispatcher actionDispatcher, Continuation<? super AnonymousClass10> continuation) {
            super(3, continuation);
            this.$executor = platformActionExecutor;
            this.$actionDispatcher = actionDispatcher;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.OpenSprintBottomSheet openSprintBottomSheet, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            AnonymousClass10 anonymousClass10 = new AnonymousClass10(this.$executor, this.$actionDispatcher, continuation);
            anonymousClass10.L$0 = openSprintBottomSheet;
            anonymousClass10.L$1 = actionContext;
            return anonymousClass10.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strResolve;
            String strResolve2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Action.OpenSprintBottomSheet openSprintBottomSheet = (Action.OpenSprintBottomSheet) this.L$0;
                ActionContext actionContext = (ActionContext) this.L$1;
                String layoutUrlTag = openSprintBottomSheet.getLayoutUrlTag();
                if (layoutUrlTag == null || StringsKt.isBlank(layoutUrlTag)) {
                    strResolve = actionContext.getTemplateResolver().resolve(openSprintBottomSheet.getLayoutUrl(), actionContext);
                } else {
                    Object objResolveUrlFromDirectOrTag = GtmUrlResolverKt.resolveUrlFromDirectOrTag(null, openSprintBottomSheet.getLayoutUrlTag(), "layout");
                    PlatformActionExecutor platformActionExecutor = this.$executor;
                    Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objResolveUrlFromDirectOrTag);
                    if (thM432exceptionOrNullimpl != null) {
                        platformActionExecutor.log("OpenSprintBottomSheet: " + thM432exceptionOrNullimpl.getMessage(), AddMoneyConstants.THIRD_PARTY_ERROR);
                        String message = thM432exceptionOrNullimpl.getMessage();
                        if (message == null) {
                            message = "Failed to resolve layout URL";
                        }
                        return new ActionResult.Failure(message);
                    }
                    strResolve = (String) objResolveUrlFromDirectOrTag;
                }
                String dataUrlTag = openSprintBottomSheet.getDataUrlTag();
                if (dataUrlTag == null || StringsKt.isBlank(dataUrlTag)) {
                    strResolve2 = actionContext.getTemplateResolver().resolve(openSprintBottomSheet.getDataUrl(), actionContext);
                } else {
                    Object objResolveUrlFromDirectOrTag2 = GtmUrlResolverKt.resolveUrlFromDirectOrTag(null, openSprintBottomSheet.getDataUrlTag(), "data");
                    PlatformActionExecutor platformActionExecutor2 = this.$executor;
                    Throwable thM432exceptionOrNullimpl2 = Result.m432exceptionOrNullimpl(objResolveUrlFromDirectOrTag2);
                    if (thM432exceptionOrNullimpl2 != null) {
                        platformActionExecutor2.log("OpenSprintBottomSheet: " + thM432exceptionOrNullimpl2.getMessage(), AddMoneyConstants.THIRD_PARTY_ERROR);
                        String message2 = thM432exceptionOrNullimpl2.getMessage();
                        if (message2 == null) {
                            message2 = "Failed to resolve data URL";
                        }
                        return new ActionResult.Failure(message2);
                    }
                    strResolve2 = (String) objResolveUrlFromDirectOrTag2;
                }
                String strResolve3 = actionContext.getTemplateResolver().resolve(strResolve, actionContext);
                String strResolve4 = actionContext.getTemplateResolver().resolve(strResolve2, actionContext);
                String layoutType = openSprintBottomSheet.getLayoutType();
                String strResolve5 = layoutType != null ? actionContext.getTemplateResolver().resolve(layoutType, actionContext) : null;
                String dataType = openSprintBottomSheet.getDataType();
                String strResolve6 = dataType != null ? actionContext.getTemplateResolver().resolve(dataType, actionContext) : null;
                String title = openSprintBottomSheet.getTitle();
                String strResolve7 = title != null ? actionContext.getTemplateResolver().resolve(title, actionContext) : null;
                Map<String, String> params = openSprintBottomSheet.getParams();
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(params.size()));
                Iterator<T> it2 = params.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    linkedHashMap.put(entry.getKey(), actionContext.getTemplateResolver().resolve((String) entry.getValue(), actionContext));
                }
                String strResolve8 = actionContext.getTemplateResolver().resolve(openSprintBottomSheet.getResultKey(), actionContext);
                PlatformActionExecutor platformActionExecutor3 = this.$executor;
                StateProvider stateProvider = actionContext.getStateProvider();
                String str = strResolve5;
                ActionDispatcher actionDispatcher = this.$actionDispatcher;
                this.L$0 = null;
                this.label = 1;
                if (platformActionExecutor3.openSprintBottomSheet(strResolve3, strResolve4, str, strResolve6, strResolve7, linkedHashMap, strResolve8, stateProvider, actionDispatcher, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return ActionResult.Success.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$11, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$SetState;", "context", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$11", f = "ActionExecutor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass11 extends SuspendLambda implements Function3<Action.SetState, ActionContext, Continuation<? super ActionResult>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass11(Continuation<? super AnonymousClass11> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.SetState setState, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            AnonymousClass11 anonymousClass11 = new AnonymousClass11(continuation);
            anonymousClass11.L$0 = setState;
            anonymousClass11.L$1 = actionContext;
            return anonymousClass11.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Action.SetState setState = (Action.SetState) this.L$0;
            ActionContext actionContext = (ActionContext) this.L$1;
            ActionExecutorKt.writeSetState(setState.getKey(), ExpressionEvaluator.INSTANCE.reduceMathInString(actionContext.getTemplateResolver().resolve(setState.getValue(), actionContext)), actionContext);
            return ActionResult.Success.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$12, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$RequestFocus;", "context", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$12", f = "ActionExecutor.kt", i = {0}, l = {681}, m = "invokeSuspend", n = {"id"}, s = {"L$0"})
    public static final class AnonymousClass12 extends SuspendLambda implements Function3<Action.RequestFocus, ActionContext, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ Function1<String, Unit> $onRequestFocus;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass12(Function1<? super String, Unit> function1, Continuation<? super AnonymousClass12> continuation) {
            super(3, continuation);
            this.$onRequestFocus = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.RequestFocus requestFocus, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            AnonymousClass12 anonymousClass12 = new AnonymousClass12(this.$onRequestFocus, continuation);
            anonymousClass12.L$0 = requestFocus;
            anonymousClass12.L$1 = actionContext;
            return anonymousClass12.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Action.RequestFocus requestFocus = (Action.RequestFocus) this.L$0;
                ActionContext actionContext = (ActionContext) this.L$1;
                String strResolve = actionContext.getTemplateResolver().resolve(requestFocus.getComponentId(), actionContext);
                if (!StringsKt.isBlank(strResolve)) {
                    this.L$0 = strResolve;
                    this.label = 1;
                    if (VX4rr.aXYSYCVY(32L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = strResolve;
                }
                return ActionResult.Success.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
            this.$onRequestFocus.invoke(str);
            return ActionResult.Success.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$13, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$TriggerOnChange;", "context", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$13", f = "ActionExecutor.kt", i = {0, 0}, l = {692}, m = "invokeSuspend", n = {"context", "key"}, s = {"L$0", "L$1"})
    public static final class AnonymousClass13 extends SuspendLambda implements Function3<Action.TriggerOnChange, ActionContext, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ Function2<String, String, Unit> $onTriggerOnChange;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass13(Function2<? super String, ? super String, Unit> function2, Continuation<? super AnonymousClass13> continuation) {
            super(3, continuation);
            this.$onTriggerOnChange = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.TriggerOnChange triggerOnChange, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            AnonymousClass13 anonymousClass13 = new AnonymousClass13(this.$onTriggerOnChange, continuation);
            anonymousClass13.L$0 = triggerOnChange;
            anonymousClass13.L$1 = actionContext;
            return anonymousClass13.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ActionContext actionContext;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Action.TriggerOnChange triggerOnChange = (Action.TriggerOnChange) this.L$0;
                actionContext = (ActionContext) this.L$1;
                String strResolve = actionContext.getTemplateResolver().resolve(triggerOnChange.getStateKey(), actionContext);
                if (!StringsKt.isBlank(strResolve)) {
                    this.L$0 = actionContext;
                    this.L$1 = strResolve;
                    this.label = 1;
                    if (VX4rr.aXYSYCVY(16L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = strResolve;
                }
                return ActionResult.Success.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$1;
            actionContext = (ActionContext) this.L$0;
            ResultKt.throwOnFailure(obj);
            Object value = actionContext.getStateProvider().getValue(str);
            String string = value != null ? value.toString() : null;
            if (string == null) {
                string = "";
            }
            this.$onTriggerOnChange.invoke(str, string);
            return ActionResult.Success.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$14, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ScrollTo;", "context", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$14", f = "ActionExecutor.kt", i = {}, l = {705}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass14 extends SuspendLambda implements Function3<Action.ScrollTo, ActionContext, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ PlatformActionExecutor $executor;
        final /* synthetic */ Function2<Action.ScrollTo, Continuation<? super Unit>, Object> $onScrollTo;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass14(PlatformActionExecutor platformActionExecutor, Function2<? super Action.ScrollTo, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass14> continuation) {
            super(3, continuation);
            this.$executor = platformActionExecutor;
            this.$onScrollTo = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.ScrollTo scrollTo, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            AnonymousClass14 anonymousClass14 = new AnonymousClass14(this.$executor, this.$onScrollTo, continuation);
            anonymousClass14.L$0 = scrollTo;
            anonymousClass14.L$1 = actionContext;
            return anonymousClass14.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Action.ScrollTo scrollTo = (Action.ScrollTo) this.L$0;
                ActionContext actionContext = (ActionContext) this.L$1;
                String strResolve = actionContext.getTemplateResolver().resolve(scrollTo.getTarget(), actionContext);
                if (StringsKt.isBlank(strResolve)) {
                    this.$executor.log("scrollTo: target is blank", "warn");
                    return ActionResult.Success.INSTANCE;
                }
                Function2<Action.ScrollTo, Continuation<? super Unit>, Object> function2 = this.$onScrollTo;
                Action.ScrollTo scrollToCopy$default = Action.ScrollTo.copy$default(scrollTo, strResolve, null, null, null, null, null, false, null, 254, null);
                this.L$0 = null;
                this.label = 1;
                if (function2.invoke(scrollToCopy$default, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return ActionResult.Success.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$15, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ResetForm;", "<unused var>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$15", f = "ActionExecutor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass15 extends SuspendLambda implements Function3<Action.ResetForm, ActionContext, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ StateProvider $stateProvider;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass15(StateProvider stateProvider, Continuation<? super AnonymousClass15> continuation) {
            super(3, continuation);
            this.$stateProvider = stateProvider;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.ResetForm resetForm, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            AnonymousClass15 anonymousClass15 = new AnonymousClass15(this.$stateProvider, continuation);
            anonymousClass15.L$0 = resetForm;
            return anonymousClass15.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$stateProvider.resetForm(((Action.ResetForm) this.L$0).getFormId());
            return ActionResult.Success.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$16, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitDialog;", "context", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$16", f = "ActionExecutor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass16 extends SuspendLambda implements Function3<Action.SubmitDialog, ActionContext, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ PlatformActionExecutor $executor;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass16(PlatformActionExecutor platformActionExecutor, Continuation<? super AnonymousClass16> continuation) {
            super(3, continuation);
            this.$executor = platformActionExecutor;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.SubmitDialog submitDialog, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            AnonymousClass16 anonymousClass16 = new AnonymousClass16(this.$executor, continuation);
            anonymousClass16.L$0 = submitDialog;
            return anonymousClass16.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Action.SubmitDialog submitDialog = (Action.SubmitDialog) this.L$0;
            this.$executor.log("SubmitDialog: formId=" + submitDialog.getFormId() + ", data=" + submitDialog.getData() + ", actions=" + submitDialog.getActions().size(), p497q7.SFMiYa.KEY_SEATS_INFO);
            return ActionResult.Success.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$17, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitForm;", "context", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$17", f = "ActionExecutor.kt", i = {0, 0, 2}, l = {739, 746, 766}, m = "invokeSuspend", n = {"action", "context", "context"}, s = {"L$0", "L$1", "L$0"})
    public static final class AnonymousClass17 extends SuspendLambda implements Function3<Action.SubmitForm, ActionContext, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ ActionRegistry $actionRegistry;
        final /* synthetic */ PlatformActionExecutor $executor;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$17$1, reason: invalid class name */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "responseBody", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$17$1", f = "ActionExecutor.kt", i = {}, l = {751}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super ActionResult>, Object> {
            final /* synthetic */ Action.SubmitForm $action;
            final /* synthetic */ ActionRegistry $actionRegistry;
            final /* synthetic */ ActionContext $context;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ActionContext actionContext, Action.SubmitForm submitForm, ActionRegistry actionRegistry, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$context = actionContext;
                this.$action = submitForm;
                this.$actionRegistry = actionRegistry;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$context, this.$action, this.$actionRegistry, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Iterator<Action> it2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.$context.getStateProvider().setValue("lastResponse", (String) this.L$0);
                    it2 = this.$action.getOnSuccess().iterator();
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it2 = (Iterator) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                while (it2.hasNext()) {
                    Action next = it2.next();
                    ActionRegistry actionRegistry = this.$actionRegistry;
                    ActionContext actionContext = this.$context;
                    this.L$0 = it2;
                    this.label = 1;
                    if (actionRegistry.dispatch(next, actionContext, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return ActionResult.Success.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(String str, Continuation<? super ActionResult> continuation) {
                return ((AnonymousClass1) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$17$2, reason: invalid class name */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", AddMoneyConstants.THIRD_PARTY_ERROR, ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$17$2", f = "ActionExecutor.kt", i = {0}, l = {758}, m = "invokeSuspend", n = {AddMoneyConstants.THIRD_PARTY_ERROR}, s = {"L$0"})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<Throwable, Continuation<? super ActionResult>, Object> {
            final /* synthetic */ Action.SubmitForm $action;
            final /* synthetic */ ActionRegistry $actionRegistry;
            final /* synthetic */ ActionContext $context;
            /* synthetic */ Object L$0;
            Object L$1;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(ActionContext actionContext, Action.SubmitForm submitForm, ActionRegistry actionRegistry, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$context = actionContext;
                this.$action = submitForm;
                this.$actionRegistry = actionRegistry;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$context, this.$action, this.$actionRegistry, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Iterator<Action> it2;
                Throwable th2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Throwable th3 = (Throwable) this.L$0;
                    StateProvider stateProvider = this.$context.getStateProvider();
                    String message = th3.getMessage();
                    if (message == null) {
                        message = "Unknown error";
                    }
                    stateProvider.setValue("lastError", message);
                    it2 = this.$action.getOnFailure().iterator();
                    th2 = th3;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it2 = (Iterator) this.L$1;
                    th2 = (Throwable) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                while (it2.hasNext()) {
                    Action next = it2.next();
                    ActionRegistry actionRegistry = this.$actionRegistry;
                    ActionContext actionContext = this.$context;
                    this.L$0 = th2;
                    this.L$1 = it2;
                    this.label = 1;
                    if (actionRegistry.dispatch(next, actionContext, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                String message2 = th2.getMessage();
                if (message2 == null) {
                    message2 = "Form submission failed";
                }
                return new ActionResult.Failure(message2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Throwable th2, Continuation<? super ActionResult> continuation) {
                return ((AnonymousClass2) create(th2, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass17(PlatformActionExecutor platformActionExecutor, ActionRegistry actionRegistry, Continuation<? super AnonymousClass17> continuation) {
            super(3, continuation);
            this.$executor = platformActionExecutor;
            this.$actionRegistry = actionRegistry;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$2$lambda$1(Map.Entry entry) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                value = "";
            }
            return "\"" + str + "\":\"" + value + "\"";
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.SubmitForm submitForm, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            AnonymousClass17 anonymousClass17 = new AnonymousClass17(this.$executor, this.$actionRegistry, continuation);
            anonymousClass17.L$0 = submitForm;
            anonymousClass17.L$1 = actionContext;
            return anonymousClass17.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0117  */
        /* JADX WARN: Code duplicated, block: B:35:0x012b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:37:? A[LOOP:0: B:27:0x0111->B:37:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x00e6, code lost:
        
            if (r0 == r9) goto L31;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            /*
                Method dump skipped, instruction units count: 303
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt.AnonymousClass17.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$18, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$HttpRequest;", "context", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$18", f = "ActionExecutor.kt", i = {0, 0}, l = {SFConstants.ITEM_BG_SMART_3XN, 785}, m = "invokeSuspend", n = {"action", "context"}, s = {"L$0", "L$1"})
    public static final class AnonymousClass18 extends SuspendLambda implements Function3<Action.HttpRequest, ActionContext, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ ActionRegistry $actionRegistry;
        final /* synthetic */ PlatformActionExecutor $executor;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$18$1, reason: invalid class name */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "responseBody", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$18$1", f = "ActionExecutor.kt", i = {}, l = {801}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super ActionResult>, Object> {
            final /* synthetic */ Action.HttpRequest $action;
            final /* synthetic */ ActionRegistry $actionRegistry;
            final /* synthetic */ ActionContext $context;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ActionContext actionContext, Action.HttpRequest httpRequest, ActionRegistry actionRegistry, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$context = actionContext;
                this.$action = httpRequest;
                this.$actionRegistry = actionRegistry;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0(Db.N1vNRFSd n1vNRFSd) {
                n1vNRFSd.osx7Pl0E(true);
                return Unit.INSTANCE;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$context, this.$action, this.$actionRegistry, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Iterator<Action> it2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = (String) this.L$0;
                    this.$context.getStateProvider().setValue("response", str);
                    this.$context.getStateProvider().setValue("response.body", str);
                    try {
                        this.$context.getStateProvider().setValue("response.data", Db.Jg4Z0Io9.aXYSYCVY(null, new Function1() { // from class: com.paytm.sprint.sdk.sdui.actions.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ActionExecutorKt.AnonymousClass18.AnonymousClass1.invokeSuspend$lambda$0((Db.N1vNRFSd) obj2);
                            }
                        }, 1, null).oZ7qYn(str).toString());
                    } catch (Exception unused) {
                    }
                    it2 = this.$action.getOnSuccess().iterator();
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it2 = (Iterator) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                while (it2.hasNext()) {
                    Action next = it2.next();
                    ActionRegistry actionRegistry = this.$actionRegistry;
                    ActionContext actionContext = this.$context;
                    this.L$0 = it2;
                    this.label = 1;
                    if (actionRegistry.dispatch(next, actionContext, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return ActionResult.Success.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(String str, Continuation<? super ActionResult> continuation) {
                return ((AnonymousClass1) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$18$2, reason: invalid class name */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", AddMoneyConstants.THIRD_PARTY_ERROR, ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$18$2", f = "ActionExecutor.kt", i = {0}, l = {809}, m = "invokeSuspend", n = {AddMoneyConstants.THIRD_PARTY_ERROR}, s = {"L$0"})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<Throwable, Continuation<? super ActionResult>, Object> {
            final /* synthetic */ Action.HttpRequest $action;
            final /* synthetic */ ActionRegistry $actionRegistry;
            final /* synthetic */ ActionContext $context;
            /* synthetic */ Object L$0;
            Object L$1;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(ActionContext actionContext, Action.HttpRequest httpRequest, ActionRegistry actionRegistry, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$context = actionContext;
                this.$action = httpRequest;
                this.$actionRegistry = actionRegistry;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$context, this.$action, this.$actionRegistry, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Iterator<Action> it2;
                Throwable th2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Throwable th3 = (Throwable) this.L$0;
                    StateProvider stateProvider = this.$context.getStateProvider();
                    String message = th3.getMessage();
                    if (message == null) {
                        message = "Unknown error";
                    }
                    stateProvider.setValue(AddMoneyConstants.THIRD_PARTY_ERROR, message);
                    StateProvider stateProvider2 = this.$context.getStateProvider();
                    String message2 = th3.getMessage();
                    stateProvider2.setValue("error.message", message2 != null ? message2 : "Unknown error");
                    it2 = this.$action.getOnFailure().iterator();
                    th2 = th3;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it2 = (Iterator) this.L$1;
                    th2 = (Throwable) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                while (it2.hasNext()) {
                    Action next = it2.next();
                    ActionRegistry actionRegistry = this.$actionRegistry;
                    ActionContext actionContext = this.$context;
                    this.L$0 = th2;
                    this.L$1 = it2;
                    this.label = 1;
                    if (actionRegistry.dispatch(next, actionContext, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                String message3 = th2.getMessage();
                if (message3 == null) {
                    message3 = "HTTP request failed";
                }
                return new ActionResult.Failure(message3);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Throwable th2, Continuation<? super ActionResult> continuation) {
                return ((AnonymousClass2) create(th2, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass18(PlatformActionExecutor platformActionExecutor, ActionRegistry actionRegistry, Continuation<? super AnonymousClass18> continuation) {
            super(3, continuation);
            this.$executor = platformActionExecutor;
            this.$actionRegistry = actionRegistry;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.HttpRequest httpRequest, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            AnonymousClass18 anonymousClass18 = new AnonymousClass18(this.$executor, this.$actionRegistry, continuation);
            anonymousClass18.L$0 = httpRequest;
            anonymousClass18.L$1 = actionContext;
            return anonymousClass18.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ActionContext actionContext;
            Object objRequest$default;
            Action.HttpRequest httpRequest;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Action.HttpRequest httpRequest2 = (Action.HttpRequest) this.L$0;
                actionContext = (ActionContext) this.L$1;
                String strResolve = actionContext.getTemplateResolver().resolve(httpRequest2.getUrl(), actionContext);
                String body = httpRequest2.getBody();
                String strResolve2 = body != null ? actionContext.getTemplateResolver().resolve(body, actionContext) : null;
                Map<String, String> headers = httpRequest2.getHeaders();
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(headers.size()));
                Iterator<T> it2 = headers.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    linkedHashMap.put(entry.getKey(), actionContext.getTemplateResolver().resolve((String) entry.getValue(), actionContext));
                }
                this.$executor.log("HTTP " + httpRequest2.getMethod() + " to " + strResolve, "debug");
                HttpClientProvider httpClientProvider = HttpClientProvider.INSTANCE;
                String method = httpRequest2.getMethod();
                this.L$0 = httpRequest2;
                this.L$1 = actionContext;
                this.label = 1;
                objRequest$default = HttpClientProvider.request$default(httpClientProvider, method, strResolve, strResolve2, linkedHashMap, null, this, 16, null);
                if (objRequest$default != coroutine_suspended) {
                    httpRequest = httpRequest2;
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ActionContext actionContext2 = (ActionContext) this.L$1;
            httpRequest = (Action.HttpRequest) this.L$0;
            ResultKt.throwOnFailure(obj);
            actionContext = actionContext2;
            objRequest$default = obj;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(actionContext, httpRequest, this.$actionRegistry, null);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(actionContext, httpRequest, this.$actionRegistry, null);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            Object objFold = ((ResponseResult) objRequest$default).fold(anonymousClass1, anonymousClass2, this);
            return objFold == coroutine_suspended ? coroutine_suspended : objFold;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$19, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ShowToast;", "context", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$19", f = "ActionExecutor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass19 extends SuspendLambda implements Function3<Action.ShowToast, ActionContext, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ PlatformActionExecutor $executor;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass19(PlatformActionExecutor platformActionExecutor, Continuation<? super AnonymousClass19> continuation) {
            super(3, continuation);
            this.$executor = platformActionExecutor;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.ShowToast showToast, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            AnonymousClass19 anonymousClass19 = new AnonymousClass19(this.$executor, continuation);
            anonymousClass19.L$0 = showToast;
            anonymousClass19.L$1 = actionContext;
            return anonymousClass19.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Action.ShowToast showToast = (Action.ShowToast) this.L$0;
            ActionContext actionContext = (ActionContext) this.L$1;
            String strResolve = actionContext.getTemplateResolver().resolve(showToast.getMessage(), actionContext);
            PlatformActionExecutor platformActionExecutor = this.$executor;
            String lowerCase = showToast.getDuration().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            platformActionExecutor.showToast(strResolve, Intrinsics.areEqual(lowerCase, "long"));
            return ActionResult.Success.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$20, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ShowDialog;", "context", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$20", f = "ActionExecutor.kt", i = {0, 0, 0, 0, 1, 1, 2, 3}, l = {1040, 836, 845, 847}, m = "invokeSuspend", n = {"action", "context", "title", "message", "action", "context", "context", "context"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$0", "L$0"})
    public static final class AnonymousClass20 extends SuspendLambda implements Function3<Action.ShowDialog, ActionContext, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ ActionRegistry $actionRegistry;
        final /* synthetic */ PlatformActionExecutor $executor;
        final /* synthetic */ Function5<String, String, String, String, Function1<? super Boolean, Unit>, Unit> $showDialogCallback;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass20(Function5<? super String, ? super String, ? super String, ? super String, ? super Function1<? super Boolean, Unit>, Unit> function5, PlatformActionExecutor platformActionExecutor, ActionRegistry actionRegistry, Continuation<? super AnonymousClass20> continuation) {
            super(3, continuation);
            this.$showDialogCallback = function5;
            this.$executor = platformActionExecutor;
            this.$actionRegistry = actionRegistry;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.ShowDialog showDialog, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            AnonymousClass20 anonymousClass20 = new AnonymousClass20(this.$showDialogCallback, this.$executor, this.$actionRegistry, continuation);
            anonymousClass20.L$0 = showDialog;
            anonymousClass20.L$1 = actionContext;
            return anonymousClass20.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00fa  */
        /* JADX WARN: Code duplicated, block: B:32:0x010d  */
        /* JADX WARN: Code duplicated, block: B:35:0x0126  */
        /* JADX WARN: Code duplicated, block: B:38:0x0139  */
        /* JADX WARN: Code duplicated, block: B:44:0x0151 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:46:? A[LOOP:0: B:36:0x0133->B:46:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:47:0x0151 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:1: B:30:0x0107->B:50:?, LOOP_END, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            ActionContext actionContext;
            Object objShowDialog;
            Action.ShowDialog showDialog;
            Object objSMxPLer;
            boolean zBooleanValue;
            ActionRegistry actionRegistry;
            Iterator it2;
            ActionContext actionContext2;
            ActionRegistry actionRegistry2;
            Iterator it3;
            ActionContext actionContext3;
            Action action;
            Action action2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    ActionContext actionContext4 = (ActionContext) this.L$1;
                    showDialog = (Action.ShowDialog) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    actionContext = actionContext4;
                    objSMxPLer = obj;
                    zBooleanValue = ((Boolean) objSMxPLer).booleanValue();
                    if (zBooleanValue) {
                        List<Action> onConfirm = showDialog.getOnConfirm();
                        actionRegistry2 = this.$actionRegistry;
                        it3 = onConfirm.iterator();
                        actionContext3 = actionContext;
                        while (it3.hasNext()) {
                            action = (Action) it3.next();
                            this.L$0 = actionContext3;
                            this.L$1 = actionRegistry2;
                            this.L$2 = it3;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.label = 3;
                            if (actionRegistry2.dispatch(action, actionContext3, this) == coroutine_suspended) {
                            }
                        }
                        return ActionResult.Success.INSTANCE;
                    }
                    List<Action> onCancel = showDialog.getOnCancel();
                    actionRegistry = this.$actionRegistry;
                    it2 = onCancel.iterator();
                    actionContext2 = actionContext;
                    while (it2.hasNext()) {
                        action2 = (Action) it2.next();
                        this.L$0 = actionContext2;
                        this.L$1 = actionRegistry;
                        this.L$2 = it2;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 4;
                        if (actionRegistry.dispatch(action2, actionContext2, this) == coroutine_suspended) {
                        }
                    }
                    return ActionResult.Success.INSTANCE;
                }
                if (i10 != 2) {
                    if (i10 == 3) {
                        it3 = (Iterator) this.L$2;
                        actionRegistry2 = (ActionRegistry) this.L$1;
                        actionContext3 = (ActionContext) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        while (it3.hasNext()) {
                            action = (Action) it3.next();
                            this.L$0 = actionContext3;
                            this.L$1 = actionRegistry2;
                            this.L$2 = it3;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.label = 3;
                            if (actionRegistry2.dispatch(action, actionContext3, this) == coroutine_suspended) {
                            }
                        }
                        return ActionResult.Success.INSTANCE;
                    }
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it2 = (Iterator) this.L$2;
                    actionRegistry = (ActionRegistry) this.L$1;
                    actionContext2 = (ActionContext) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    while (it2.hasNext()) {
                        action2 = (Action) it2.next();
                        this.L$0 = actionContext2;
                        this.L$1 = actionRegistry;
                        this.L$2 = it2;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 4;
                        if (actionRegistry.dispatch(action2, actionContext2, this) == coroutine_suspended) {
                        }
                    }
                    return ActionResult.Success.INSTANCE;
                }
                ActionContext actionContext5 = (ActionContext) this.L$1;
                showDialog = (Action.ShowDialog) this.L$0;
                ResultKt.throwOnFailure(obj);
                actionContext = actionContext5;
                objShowDialog = obj;
                zBooleanValue = ((Boolean) objShowDialog).booleanValue();
                if (zBooleanValue) {
                    List<Action> onConfirm2 = showDialog.getOnConfirm();
                    actionRegistry2 = this.$actionRegistry;
                    it3 = onConfirm2.iterator();
                    actionContext3 = actionContext;
                    while (it3.hasNext()) {
                        action = (Action) it3.next();
                        this.L$0 = actionContext3;
                        this.L$1 = actionRegistry2;
                        this.L$2 = it3;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 3;
                        if (actionRegistry2.dispatch(action, actionContext3, this) == coroutine_suspended) {
                        }
                    }
                    return ActionResult.Success.INSTANCE;
                }
                List<Action> onCancel2 = showDialog.getOnCancel();
                actionRegistry = this.$actionRegistry;
                it2 = onCancel2.iterator();
                actionContext2 = actionContext;
                while (it2.hasNext()) {
                    action2 = (Action) it2.next();
                    this.L$0 = actionContext2;
                    this.L$1 = actionRegistry;
                    this.L$2 = it2;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 4;
                    if (actionRegistry.dispatch(action2, actionContext2, this) == coroutine_suspended) {
                    }
                }
                return ActionResult.Success.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            Action.ShowDialog showDialog2 = (Action.ShowDialog) this.L$0;
            actionContext = (ActionContext) this.L$1;
            String strResolve = actionContext.getTemplateResolver().resolve(showDialog2.getTitle(), actionContext);
            String strResolve2 = actionContext.getTemplateResolver().resolve(showDialog2.getMessage(), actionContext);
            Function5<String, String, String, String, Function1<? super Boolean, Unit>, Unit> function5 = this.$showDialogCallback;
            if (function5 != null) {
                this.L$0 = showDialog2;
                this.L$1 = actionContext;
                this.L$2 = strResolve;
                this.L$3 = strResolve2;
                this.L$4 = function5;
                this.label = 1;
                final kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(this), 1);
                vI3TfJlk.z3luKc();
                function5.invoke(strResolve, strResolve2, showDialog2.getConfirmText(), showDialog2.getCancelText(), new Function1<Boolean, Unit>() { // from class: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$20$confirmed$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        invoke(bool.booleanValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(boolean z10) {
                        vI3TfJlk.resumeWith(Result.m429constructorimpl(Boolean.valueOf(z10)));
                    }
                });
                objSMxPLer = vI3TfJlk.sMxPLer();
                if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (objSMxPLer != coroutine_suspended) {
                    showDialog = showDialog2;
                    zBooleanValue = ((Boolean) objSMxPLer).booleanValue();
                    if (zBooleanValue) {
                        List<Action> onConfirm3 = showDialog.getOnConfirm();
                        actionRegistry2 = this.$actionRegistry;
                        it3 = onConfirm3.iterator();
                        actionContext3 = actionContext;
                        while (it3.hasNext()) {
                            action = (Action) it3.next();
                            this.L$0 = actionContext3;
                            this.L$1 = actionRegistry2;
                            this.L$2 = it3;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.label = 3;
                            if (actionRegistry2.dispatch(action, actionContext3, this) == coroutine_suspended) {
                            }
                        }
                        return ActionResult.Success.INSTANCE;
                    }
                    List<Action> onCancel3 = showDialog.getOnCancel();
                    actionRegistry = this.$actionRegistry;
                    it2 = onCancel3.iterator();
                    actionContext2 = actionContext;
                    while (it2.hasNext()) {
                        action2 = (Action) it2.next();
                        this.L$0 = actionContext2;
                        this.L$1 = actionRegistry;
                        this.L$2 = it2;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 4;
                        if (actionRegistry.dispatch(action2, actionContext2, this) == coroutine_suspended) {
                        }
                    }
                    return ActionResult.Success.INSTANCE;
                }
            } else {
                PlatformActionExecutor platformActionExecutor = this.$executor;
                String confirmText = showDialog2.getConfirmText();
                String cancelText = showDialog2.getCancelText();
                this.L$0 = showDialog2;
                this.L$1 = actionContext;
                this.label = 2;
                objShowDialog = platformActionExecutor.showDialog(strResolve, strResolve2, confirmText, cancelText, this);
                if (objShowDialog != coroutine_suspended) {
                    showDialog = showDialog2;
                    zBooleanValue = ((Boolean) objShowDialog).booleanValue();
                    if (zBooleanValue) {
                        List<Action> onConfirm4 = showDialog.getOnConfirm();
                        actionRegistry2 = this.$actionRegistry;
                        it3 = onConfirm4.iterator();
                        actionContext3 = actionContext;
                        while (it3.hasNext()) {
                            action = (Action) it3.next();
                            this.L$0 = actionContext3;
                            this.L$1 = actionRegistry2;
                            this.L$2 = it3;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.label = 3;
                            if (actionRegistry2.dispatch(action, actionContext3, this) == coroutine_suspended) {
                            }
                        }
                        return ActionResult.Success.INSTANCE;
                    }
                    List<Action> onCancel4 = showDialog.getOnCancel();
                    actionRegistry = this.$actionRegistry;
                    it2 = onCancel4.iterator();
                    actionContext2 = actionContext;
                    while (it2.hasNext()) {
                        action2 = (Action) it2.next();
                        this.L$0 = actionContext2;
                        this.L$1 = actionRegistry;
                        this.L$2 = it2;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 4;
                        if (actionRegistry.dispatch(action2, actionContext2, this) == coroutine_suspended) {
                        }
                    }
                    return ActionResult.Success.INSTANCE;
                }
            }
            return coroutine_suspended;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$21, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Validate;", "context", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$21", f = "ActionExecutor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass21 extends SuspendLambda implements Function3<Action.Validate, ActionContext, Continuation<? super ActionResult>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass21(Continuation<? super AnonymousClass21> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.Validate validate, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            AnonymousClass21 anonymousClass21 = new AnonymousClass21(continuation);
            anonymousClass21.L$0 = validate;
            anonymousClass21.L$1 = actionContext;
            return anonymousClass21.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Action.Validate validate = (Action.Validate) this.L$0;
            ActionContext actionContext = (ActionContext) this.L$1;
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.DEBUG;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "ActionExecutor", "Validate: field=" + validate.getField() + ", regex=" + validate.getRegex());
            }
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "ActionExecutor", "Validate: currentValue=" + actionContext.getCurrentValue());
            }
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "ActionExecutor", "Validate: stateProvider.getValue(" + validate.getField() + ")=" + actionContext.getStateProvider().getValue(validate.getField()));
            }
            String currentValue = actionContext.getCurrentValue();
            if (currentValue == null) {
                Object value = actionContext.getStateProvider().getValue(validate.getField());
                currentValue = value != null ? value.toString() : null;
                if (currentValue == null) {
                    currentValue = "";
                }
            }
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "ActionExecutor", "Validate: fieldValue='" + currentValue + "'");
            }
            boolean zMatches = new Regex(validate.getRegex()).matches(currentValue);
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "ActionExecutor", "Validate: isValid=" + zMatches);
            }
            if (zMatches) {
                actionContext.getStateProvider().setValue(validate.getField() + "Error", "");
                actionContext.getStateProvider().setValue(validate.getField() + "Valid", Boxing.boxBoolean(true));
                actionContext.getStateProvider().setValue(validate.getField(), currentValue);
                if (sprintLogger.isEnabled(level)) {
                    sprintLogger.log(level, "ActionExecutor", "Validate: SUCCESS - set " + validate.getField() + "Valid=true");
                }
                return ActionResult.Success.INSTANCE;
            }
            String strResolve = actionContext.getTemplateResolver().resolve(validate.getErrorMessage(), actionContext);
            actionContext.getStateProvider().setValue(validate.getField() + "Error", strResolve);
            actionContext.getStateProvider().setValue(validate.getField() + "Valid", Boxing.boxBoolean(false));
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "ActionExecutor", "Validate: FAILED - set " + validate.getField() + "Valid=false");
            }
            return new ActionResult.Failure(strResolve);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$22, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ValidateForm;", "context", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$22", f = "ActionExecutor.kt", i = {0, 1}, l = {896, 899}, m = "invokeSuspend", n = {"context", "context"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass22 extends SuspendLambda implements Function3<Action.ValidateForm, ActionContext, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ ActionRegistry $actionRegistry;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass22(ActionRegistry actionRegistry, Continuation<? super AnonymousClass22> continuation) {
            super(3, continuation);
            this.$actionRegistry = actionRegistry;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.ValidateForm validateForm, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            AnonymousClass22 anonymousClass22 = new AnonymousClass22(this.$actionRegistry, continuation);
            anonymousClass22.L$0 = validateForm;
            anonymousClass22.L$1 = actionContext;
            return anonymousClass22.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0091  */
        /* JADX WARN: Code duplicated, block: B:34:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:40:0x00d6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:42:? A[LOOP:0: B:24:0x008b->B:42:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:44:0x00d6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:46:? A[LOOP:1: B:32:0x00bc->B:46:?, LOOP_END, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ActionRegistry actionRegistry;
            ActionContext actionContext;
            Iterator it2;
            ActionRegistry actionRegistry2;
            ActionContext actionContext2;
            Iterator it3;
            Action action;
            Action action2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    it3 = (Iterator) this.L$2;
                    actionRegistry2 = (ActionRegistry) this.L$1;
                    actionContext2 = (ActionContext) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    while (it3.hasNext()) {
                        action = (Action) it3.next();
                        this.L$0 = actionContext2;
                        this.L$1 = actionRegistry2;
                        this.L$2 = it3;
                        this.label = 1;
                        if (actionRegistry2.dispatch(action, actionContext2, this) == coroutine_suspended) {
                        }
                    }
                    return ActionResult.Success.INSTANCE;
                }
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it2 = (Iterator) this.L$2;
                actionRegistry = (ActionRegistry) this.L$1;
                actionContext = (ActionContext) this.L$0;
                ResultKt.throwOnFailure(obj);
                while (it2.hasNext()) {
                    action2 = (Action) it2.next();
                    this.L$0 = actionContext;
                    this.L$1 = actionRegistry;
                    this.L$2 = it2;
                    this.label = 2;
                    if (actionRegistry.dispatch(action2, actionContext, this) == coroutine_suspended) {
                    }
                }
                return new ActionResult.Failure("Form validation failed");
            }
            ResultKt.throwOnFailure(obj);
            Action.ValidateForm validateForm = (Action.ValidateForm) this.L$0;
            ActionContext actionContext3 = (ActionContext) this.L$1;
            Collection<Object> collectionValues = actionContext3.getStateProvider().getFormData(validateForm.getFormId()).values();
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator<T> it4 = collectionValues.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        Object next = it4.next();
                        if (next == null || next.toString().length() <= 0) {
                            List<Action> onInvalid = validateForm.getOnInvalid();
                            actionRegistry = this.$actionRegistry;
                            actionContext = actionContext3;
                            it2 = onInvalid.iterator();
                            while (it2.hasNext()) {
                                action2 = (Action) it2.next();
                                this.L$0 = actionContext;
                                this.L$1 = actionRegistry;
                                this.L$2 = it2;
                                this.label = 2;
                                if (actionRegistry.dispatch(action2, actionContext, this) == coroutine_suspended) {
                                }
                            }
                            return new ActionResult.Failure("Form validation failed");
                        }
                    }
                }
            }
            List<Action> onValid = validateForm.getOnValid();
            actionRegistry2 = this.$actionRegistry;
            actionContext2 = actionContext3;
            it3 = onValid.iterator();
            while (it3.hasNext()) {
                action = (Action) it3.next();
                this.L$0 = actionContext2;
                this.L$1 = actionRegistry2;
                this.L$2 = it3;
                this.label = 1;
                if (actionRegistry2.dispatch(action, actionContext2, this) == coroutine_suspended) {
                }
            }
            return ActionResult.Success.INSTANCE;
            return coroutine_suspended;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$23, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Log;", "context", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$23", f = "ActionExecutor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass23 extends SuspendLambda implements Function3<Action.Log, ActionContext, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ PlatformActionExecutor $executor;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass23(PlatformActionExecutor platformActionExecutor, Continuation<? super AnonymousClass23> continuation) {
            super(3, continuation);
            this.$executor = platformActionExecutor;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.Log log, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            AnonymousClass23 anonymousClass23 = new AnonymousClass23(this.$executor, continuation);
            anonymousClass23.L$0 = log;
            anonymousClass23.L$1 = actionContext;
            return anonymousClass23.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Action.Log log = (Action.Log) this.L$0;
            ActionContext actionContext = (ActionContext) this.L$1;
            String strResolve = actionContext.getTemplateResolver().resolve(log.getMessage(), actionContext);
            SprintLogger.INSTANCE.d("ActionExecutor", "Log Action: [" + log.getLevel() + "] " + strResolve);
            this.$executor.log(strResolve, log.getLevel());
            return ActionResult.Success.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$24, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Delay;", "<unused var>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$24", f = "ActionExecutor.kt", i = {}, l = {916}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass24 extends SuspendLambda implements Function3<Action.Delay, ActionContext, Continuation<? super ActionResult>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass24(Continuation<? super AnonymousClass24> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.Delay delay, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            AnonymousClass24 anonymousClass24 = new AnonymousClass24(continuation);
            anonymousClass24.L$0 = delay;
            return anonymousClass24.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long ms2 = ((Action.Delay) this.L$0).getMs();
                this.label = 1;
                if (VX4rr.aXYSYCVY(ms2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return ActionResult.Success.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$25, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Vibrate;", "<unused var>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$25", f = "ActionExecutor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass25 extends SuspendLambda implements Function3<Action.Vibrate, ActionContext, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ PlatformActionExecutor $executor;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass25(PlatformActionExecutor platformActionExecutor, Continuation<? super AnonymousClass25> continuation) {
            super(3, continuation);
            this.$executor = platformActionExecutor;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.Vibrate vibrate, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            AnonymousClass25 anonymousClass25 = new AnonymousClass25(this.$executor, continuation);
            anonymousClass25.L$0 = vibrate;
            return anonymousClass25.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Action.Vibrate vibrate = (Action.Vibrate) this.L$0;
            this.$executor.vibrate(vibrate.getPattern(), vibrate.getType());
            return ActionResult.Success.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$26, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$CopyToClipboard;", "context", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$26", f = "ActionExecutor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass26 extends SuspendLambda implements Function3<Action.CopyToClipboard, ActionContext, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ PlatformActionExecutor $executor;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass26(PlatformActionExecutor platformActionExecutor, Continuation<? super AnonymousClass26> continuation) {
            super(3, continuation);
            this.$executor = platformActionExecutor;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.CopyToClipboard copyToClipboard, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            AnonymousClass26 anonymousClass26 = new AnonymousClass26(this.$executor, continuation);
            anonymousClass26.L$0 = copyToClipboard;
            anonymousClass26.L$1 = actionContext;
            return anonymousClass26.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Action.CopyToClipboard copyToClipboard = (Action.CopyToClipboard) this.L$0;
            ActionContext actionContext = (ActionContext) this.L$1;
            boolean zCopyToClipboard = this.$executor.copyToClipboard(actionContext.getTemplateResolver().resolve(copyToClipboard.getValue(), actionContext));
            if (zCopyToClipboard && copyToClipboard.getShowToast()) {
                this.$executor.showToast(actionContext.getTemplateResolver().resolve(copyToClipboard.getToastMessage(), actionContext), false);
            }
            return zCopyToClipboard ? ActionResult.Success.INSTANCE : new ActionResult.Failure("Failed to copy");
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$27, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$CustomSprintAction;", "context", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$27", f = "ActionExecutor.kt", i = {0, 0, 0, 1, 1, 2, 2, 3, 3, 3, 4, 4}, l = {976, 980, 1015, p497q7.SFMiYa.REQUEST_CODE_CONVERSATION_SETTING, 1033}, m = "invokeSuspend", n = {"action", "context", "errorMessage", "action", "context", "action", "context", "action", "context", "errorMessage", "context", "e"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1"})
    public static final class AnonymousClass27 extends SuspendLambda implements Function3<Action.CustomSprintAction, ActionContext, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ ActionRegistry $actionRegistry;
        final /* synthetic */ PlatformActionExecutor $executor;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$27$WhenMappings */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DelegateScope.values().length];
                try {
                    iArr[DelegateScope.Global.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DelegateScope.Local.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass27(PlatformActionExecutor platformActionExecutor, ActionRegistry actionRegistry, Continuation<? super AnonymousClass27> continuation) {
            super(3, continuation);
            this.$executor = platformActionExecutor;
            this.$actionRegistry = actionRegistry;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.CustomSprintAction customSprintAction, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            AnonymousClass27 anonymousClass27 = new AnonymousClass27(this.$executor, this.$actionRegistry, continuation);
            anonymousClass27.L$0 = customSprintAction;
            anonymousClass27.L$1 = actionContext;
            return anonymousClass27.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:103:0x034b A[Catch: Exception -> 0x0057, TryCatch #1 {Exception -> 0x0057, blocks: (B:13:0x0051, B:130:0x041f, B:132:0x0425, B:135:0x043f, B:18:0x006c, B:108:0x0399, B:110:0x039f, B:113:0x03b8, B:21:0x007c, B:77:0x0299, B:79:0x02a5, B:80:0x02bd, B:83:0x02c7, B:85:0x02d2, B:88:0x02de, B:90:0x02eb, B:91:0x0309, B:93:0x030d, B:95:0x031c, B:97:0x0336, B:101:0x033e, B:103:0x034b, B:104:0x0368, B:106:0x036e, B:107:0x038d, B:115:0x03bb, B:123:0x03d1, B:125:0x03d9, B:126:0x03ed, B:128:0x03f3, B:129:0x0412, B:118:0x03c0, B:120:0x03c4, B:137:0x0445, B:138:0x044a), top: B:156:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:106:0x036e A[Catch: Exception -> 0x0057, TryCatch #1 {Exception -> 0x0057, blocks: (B:13:0x0051, B:130:0x041f, B:132:0x0425, B:135:0x043f, B:18:0x006c, B:108:0x0399, B:110:0x039f, B:113:0x03b8, B:21:0x007c, B:77:0x0299, B:79:0x02a5, B:80:0x02bd, B:83:0x02c7, B:85:0x02d2, B:88:0x02de, B:90:0x02eb, B:91:0x0309, B:93:0x030d, B:95:0x031c, B:97:0x0336, B:101:0x033e, B:103:0x034b, B:104:0x0368, B:106:0x036e, B:107:0x038d, B:115:0x03bb, B:123:0x03d1, B:125:0x03d9, B:126:0x03ed, B:128:0x03f3, B:129:0x0412, B:118:0x03c0, B:120:0x03c4, B:137:0x0445, B:138:0x044a), top: B:156:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:110:0x039f A[Catch: Exception -> 0x0057, TryCatch #1 {Exception -> 0x0057, blocks: (B:13:0x0051, B:130:0x041f, B:132:0x0425, B:135:0x043f, B:18:0x006c, B:108:0x0399, B:110:0x039f, B:113:0x03b8, B:21:0x007c, B:77:0x0299, B:79:0x02a5, B:80:0x02bd, B:83:0x02c7, B:85:0x02d2, B:88:0x02de, B:90:0x02eb, B:91:0x0309, B:93:0x030d, B:95:0x031c, B:97:0x0336, B:101:0x033e, B:103:0x034b, B:104:0x0368, B:106:0x036e, B:107:0x038d, B:115:0x03bb, B:123:0x03d1, B:125:0x03d9, B:126:0x03ed, B:128:0x03f3, B:129:0x0412, B:118:0x03c0, B:120:0x03c4, B:137:0x0445, B:138:0x044a), top: B:156:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:115:0x03bb A[Catch: Exception -> 0x0057, TryCatch #1 {Exception -> 0x0057, blocks: (B:13:0x0051, B:130:0x041f, B:132:0x0425, B:135:0x043f, B:18:0x006c, B:108:0x0399, B:110:0x039f, B:113:0x03b8, B:21:0x007c, B:77:0x0299, B:79:0x02a5, B:80:0x02bd, B:83:0x02c7, B:85:0x02d2, B:88:0x02de, B:90:0x02eb, B:91:0x0309, B:93:0x030d, B:95:0x031c, B:97:0x0336, B:101:0x033e, B:103:0x034b, B:104:0x0368, B:106:0x036e, B:107:0x038d, B:115:0x03bb, B:123:0x03d1, B:125:0x03d9, B:126:0x03ed, B:128:0x03f3, B:129:0x0412, B:118:0x03c0, B:120:0x03c4, B:137:0x0445, B:138:0x044a), top: B:156:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:117:0x03bf  */
        /* JADX WARN: Code duplicated, block: B:118:0x03c0 A[Catch: Exception -> 0x0057, TryCatch #1 {Exception -> 0x0057, blocks: (B:13:0x0051, B:130:0x041f, B:132:0x0425, B:135:0x043f, B:18:0x006c, B:108:0x0399, B:110:0x039f, B:113:0x03b8, B:21:0x007c, B:77:0x0299, B:79:0x02a5, B:80:0x02bd, B:83:0x02c7, B:85:0x02d2, B:88:0x02de, B:90:0x02eb, B:91:0x0309, B:93:0x030d, B:95:0x031c, B:97:0x0336, B:101:0x033e, B:103:0x034b, B:104:0x0368, B:106:0x036e, B:107:0x038d, B:115:0x03bb, B:123:0x03d1, B:125:0x03d9, B:126:0x03ed, B:128:0x03f3, B:129:0x0412, B:118:0x03c0, B:120:0x03c4, B:137:0x0445, B:138:0x044a), top: B:156:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:120:0x03c4 A[Catch: Exception -> 0x0057, TryCatch #1 {Exception -> 0x0057, blocks: (B:13:0x0051, B:130:0x041f, B:132:0x0425, B:135:0x043f, B:18:0x006c, B:108:0x0399, B:110:0x039f, B:113:0x03b8, B:21:0x007c, B:77:0x0299, B:79:0x02a5, B:80:0x02bd, B:83:0x02c7, B:85:0x02d2, B:88:0x02de, B:90:0x02eb, B:91:0x0309, B:93:0x030d, B:95:0x031c, B:97:0x0336, B:101:0x033e, B:103:0x034b, B:104:0x0368, B:106:0x036e, B:107:0x038d, B:115:0x03bb, B:123:0x03d1, B:125:0x03d9, B:126:0x03ed, B:128:0x03f3, B:129:0x0412, B:118:0x03c0, B:120:0x03c4, B:137:0x0445, B:138:0x044a), top: B:156:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:122:0x03d0  */
        /* JADX WARN: Code duplicated, block: B:125:0x03d9 A[Catch: Exception -> 0x0057, TryCatch #1 {Exception -> 0x0057, blocks: (B:13:0x0051, B:130:0x041f, B:132:0x0425, B:135:0x043f, B:18:0x006c, B:108:0x0399, B:110:0x039f, B:113:0x03b8, B:21:0x007c, B:77:0x0299, B:79:0x02a5, B:80:0x02bd, B:83:0x02c7, B:85:0x02d2, B:88:0x02de, B:90:0x02eb, B:91:0x0309, B:93:0x030d, B:95:0x031c, B:97:0x0336, B:101:0x033e, B:103:0x034b, B:104:0x0368, B:106:0x036e, B:107:0x038d, B:115:0x03bb, B:123:0x03d1, B:125:0x03d9, B:126:0x03ed, B:128:0x03f3, B:129:0x0412, B:118:0x03c0, B:120:0x03c4, B:137:0x0445, B:138:0x044a), top: B:156:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:128:0x03f3 A[Catch: Exception -> 0x0057, TryCatch #1 {Exception -> 0x0057, blocks: (B:13:0x0051, B:130:0x041f, B:132:0x0425, B:135:0x043f, B:18:0x006c, B:108:0x0399, B:110:0x039f, B:113:0x03b8, B:21:0x007c, B:77:0x0299, B:79:0x02a5, B:80:0x02bd, B:83:0x02c7, B:85:0x02d2, B:88:0x02de, B:90:0x02eb, B:91:0x0309, B:93:0x030d, B:95:0x031c, B:97:0x0336, B:101:0x033e, B:103:0x034b, B:104:0x0368, B:106:0x036e, B:107:0x038d, B:115:0x03bb, B:123:0x03d1, B:125:0x03d9, B:126:0x03ed, B:128:0x03f3, B:129:0x0412, B:118:0x03c0, B:120:0x03c4, B:137:0x0445, B:138:0x044a), top: B:156:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:132:0x0425 A[Catch: Exception -> 0x0057, TryCatch #1 {Exception -> 0x0057, blocks: (B:13:0x0051, B:130:0x041f, B:132:0x0425, B:135:0x043f, B:18:0x006c, B:108:0x0399, B:110:0x039f, B:113:0x03b8, B:21:0x007c, B:77:0x0299, B:79:0x02a5, B:80:0x02bd, B:83:0x02c7, B:85:0x02d2, B:88:0x02de, B:90:0x02eb, B:91:0x0309, B:93:0x030d, B:95:0x031c, B:97:0x0336, B:101:0x033e, B:103:0x034b, B:104:0x0368, B:106:0x036e, B:107:0x038d, B:115:0x03bb, B:123:0x03d1, B:125:0x03d9, B:126:0x03ed, B:128:0x03f3, B:129:0x0412, B:118:0x03c0, B:120:0x03c4, B:137:0x0445, B:138:0x044a), top: B:156:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:137:0x0445 A[Catch: Exception -> 0x0057, TryCatch #1 {Exception -> 0x0057, blocks: (B:13:0x0051, B:130:0x041f, B:132:0x0425, B:135:0x043f, B:18:0x006c, B:108:0x0399, B:110:0x039f, B:113:0x03b8, B:21:0x007c, B:77:0x0299, B:79:0x02a5, B:80:0x02bd, B:83:0x02c7, B:85:0x02d2, B:88:0x02de, B:90:0x02eb, B:91:0x0309, B:93:0x030d, B:95:0x031c, B:97:0x0336, B:101:0x033e, B:103:0x034b, B:104:0x0368, B:106:0x036e, B:107:0x038d, B:115:0x03bb, B:123:0x03d1, B:125:0x03d9, B:126:0x03ed, B:128:0x03f3, B:129:0x0412, B:118:0x03c0, B:120:0x03c4, B:137:0x0445, B:138:0x044a), top: B:156:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:141:0x0455  */
        /* JADX WARN: Code duplicated, block: B:145:0x0488  */
        /* JADX WARN: Code duplicated, block: B:151:0x04ac  */
        /* JADX WARN: Code duplicated, block: B:161:0x04a2 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:163:? A[LOOP:0: B:143:0x0482->B:163:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:165:0x043e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:167:? A[LOOP:1: B:130:0x041f->B:167:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:169:0x03b6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:171:? A[LOOP:2: B:108:0x0399->B:171:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:173:0x0273 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:175:? A[LOOP:3: B:157:0x0255->B:175:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:66:0x025b A[Catch: Exception -> 0x0275, TryCatch #2 {Exception -> 0x0275, blocks: (B:64:0x0255, B:66:0x025b, B:71:0x0278), top: B:157:0x0255 }] */
        /* JADX WARN: Code duplicated, block: B:79:0x02a5 A[Catch: Exception -> 0x0057, TryCatch #1 {Exception -> 0x0057, blocks: (B:13:0x0051, B:130:0x041f, B:132:0x0425, B:135:0x043f, B:18:0x006c, B:108:0x0399, B:110:0x039f, B:113:0x03b8, B:21:0x007c, B:77:0x0299, B:79:0x02a5, B:80:0x02bd, B:83:0x02c7, B:85:0x02d2, B:88:0x02de, B:90:0x02eb, B:91:0x0309, B:93:0x030d, B:95:0x031c, B:97:0x0336, B:101:0x033e, B:103:0x034b, B:104:0x0368, B:106:0x036e, B:107:0x038d, B:115:0x03bb, B:123:0x03d1, B:125:0x03d9, B:126:0x03ed, B:128:0x03f3, B:129:0x0412, B:118:0x03c0, B:120:0x03c4, B:137:0x0445, B:138:0x044a), top: B:156:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:83:0x02c7 A[Catch: Exception -> 0x0057, TRY_ENTER, TryCatch #1 {Exception -> 0x0057, blocks: (B:13:0x0051, B:130:0x041f, B:132:0x0425, B:135:0x043f, B:18:0x006c, B:108:0x0399, B:110:0x039f, B:113:0x03b8, B:21:0x007c, B:77:0x0299, B:79:0x02a5, B:80:0x02bd, B:83:0x02c7, B:85:0x02d2, B:88:0x02de, B:90:0x02eb, B:91:0x0309, B:93:0x030d, B:95:0x031c, B:97:0x0336, B:101:0x033e, B:103:0x034b, B:104:0x0368, B:106:0x036e, B:107:0x038d, B:115:0x03bb, B:123:0x03d1, B:125:0x03d9, B:126:0x03ed, B:128:0x03f3, B:129:0x0412, B:118:0x03c0, B:120:0x03c4, B:137:0x0445, B:138:0x044a), top: B:156:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:85:0x02d2 A[Catch: Exception -> 0x0057, TRY_LEAVE, TryCatch #1 {Exception -> 0x0057, blocks: (B:13:0x0051, B:130:0x041f, B:132:0x0425, B:135:0x043f, B:18:0x006c, B:108:0x0399, B:110:0x039f, B:113:0x03b8, B:21:0x007c, B:77:0x0299, B:79:0x02a5, B:80:0x02bd, B:83:0x02c7, B:85:0x02d2, B:88:0x02de, B:90:0x02eb, B:91:0x0309, B:93:0x030d, B:95:0x031c, B:97:0x0336, B:101:0x033e, B:103:0x034b, B:104:0x0368, B:106:0x036e, B:107:0x038d, B:115:0x03bb, B:123:0x03d1, B:125:0x03d9, B:126:0x03ed, B:128:0x03f3, B:129:0x0412, B:118:0x03c0, B:120:0x03c4, B:137:0x0445, B:138:0x044a), top: B:156:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:88:0x02de A[Catch: Exception -> 0x0057, TRY_ENTER, TryCatch #1 {Exception -> 0x0057, blocks: (B:13:0x0051, B:130:0x041f, B:132:0x0425, B:135:0x043f, B:18:0x006c, B:108:0x0399, B:110:0x039f, B:113:0x03b8, B:21:0x007c, B:77:0x0299, B:79:0x02a5, B:80:0x02bd, B:83:0x02c7, B:85:0x02d2, B:88:0x02de, B:90:0x02eb, B:91:0x0309, B:93:0x030d, B:95:0x031c, B:97:0x0336, B:101:0x033e, B:103:0x034b, B:104:0x0368, B:106:0x036e, B:107:0x038d, B:115:0x03bb, B:123:0x03d1, B:125:0x03d9, B:126:0x03ed, B:128:0x03f3, B:129:0x0412, B:118:0x03c0, B:120:0x03c4, B:137:0x0445, B:138:0x044a), top: B:156:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:90:0x02eb A[Catch: Exception -> 0x0057, TryCatch #1 {Exception -> 0x0057, blocks: (B:13:0x0051, B:130:0x041f, B:132:0x0425, B:135:0x043f, B:18:0x006c, B:108:0x0399, B:110:0x039f, B:113:0x03b8, B:21:0x007c, B:77:0x0299, B:79:0x02a5, B:80:0x02bd, B:83:0x02c7, B:85:0x02d2, B:88:0x02de, B:90:0x02eb, B:91:0x0309, B:93:0x030d, B:95:0x031c, B:97:0x0336, B:101:0x033e, B:103:0x034b, B:104:0x0368, B:106:0x036e, B:107:0x038d, B:115:0x03bb, B:123:0x03d1, B:125:0x03d9, B:126:0x03ed, B:128:0x03f3, B:129:0x0412, B:118:0x03c0, B:120:0x03c4, B:137:0x0445, B:138:0x044a), top: B:156:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:91:0x0309 A[Catch: Exception -> 0x0057, TryCatch #1 {Exception -> 0x0057, blocks: (B:13:0x0051, B:130:0x041f, B:132:0x0425, B:135:0x043f, B:18:0x006c, B:108:0x0399, B:110:0x039f, B:113:0x03b8, B:21:0x007c, B:77:0x0299, B:79:0x02a5, B:80:0x02bd, B:83:0x02c7, B:85:0x02d2, B:88:0x02de, B:90:0x02eb, B:91:0x0309, B:93:0x030d, B:95:0x031c, B:97:0x0336, B:101:0x033e, B:103:0x034b, B:104:0x0368, B:106:0x036e, B:107:0x038d, B:115:0x03bb, B:123:0x03d1, B:125:0x03d9, B:126:0x03ed, B:128:0x03f3, B:129:0x0412, B:118:0x03c0, B:120:0x03c4, B:137:0x0445, B:138:0x044a), top: B:156:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:93:0x030d A[Catch: Exception -> 0x0057, TryCatch #1 {Exception -> 0x0057, blocks: (B:13:0x0051, B:130:0x041f, B:132:0x0425, B:135:0x043f, B:18:0x006c, B:108:0x0399, B:110:0x039f, B:113:0x03b8, B:21:0x007c, B:77:0x0299, B:79:0x02a5, B:80:0x02bd, B:83:0x02c7, B:85:0x02d2, B:88:0x02de, B:90:0x02eb, B:91:0x0309, B:93:0x030d, B:95:0x031c, B:97:0x0336, B:101:0x033e, B:103:0x034b, B:104:0x0368, B:106:0x036e, B:107:0x038d, B:115:0x03bb, B:123:0x03d1, B:125:0x03d9, B:126:0x03ed, B:128:0x03f3, B:129:0x0412, B:118:0x03c0, B:120:0x03c4, B:137:0x0445, B:138:0x044a), top: B:156:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:95:0x031c A[Catch: Exception -> 0x0057, TryCatch #1 {Exception -> 0x0057, blocks: (B:13:0x0051, B:130:0x041f, B:132:0x0425, B:135:0x043f, B:18:0x006c, B:108:0x0399, B:110:0x039f, B:113:0x03b8, B:21:0x007c, B:77:0x0299, B:79:0x02a5, B:80:0x02bd, B:83:0x02c7, B:85:0x02d2, B:88:0x02de, B:90:0x02eb, B:91:0x0309, B:93:0x030d, B:95:0x031c, B:97:0x0336, B:101:0x033e, B:103:0x034b, B:104:0x0368, B:106:0x036e, B:107:0x038d, B:115:0x03bb, B:123:0x03d1, B:125:0x03d9, B:126:0x03ed, B:128:0x03f3, B:129:0x0412, B:118:0x03c0, B:120:0x03c4, B:137:0x0445, B:138:0x044a), top: B:156:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:96:0x0334  */
        /* JADX WARN: Instruction removed from duplicated block: B:103:0x034b, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:106:0x036e, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:125:0x03d9, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:128:0x03f3, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:141:0x0455, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:79:0x02a5, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:90:0x02eb, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:95:0x031c, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v1 */
        /* JADX WARN: Type inference failed for: r3v5 */
        /* JADX WARN: Type inference failed for: r3v9 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Action.CustomSprintAction customSprintAction;
            SprintLogger sprintLogger;
            SprintLogger.Level level;
            Exception exc;
            Iterator it2;
            ActionRegistry actionRegistry;
            ActionContext actionContext;
            Action action;
            ActionContext actionContext2;
            String str;
            Object objExecute;
            Action.CustomSprintAction customSprintAction2;
            ActionContext actionContext3;
            String str2;
            String str3;
            Iterator it3;
            ActionRegistry actionRegistry2;
            Action action2;
            ResponseResult responseResult;
            SprintLogger sprintLogger2;
            SprintLogger.Level level2;
            String message;
            SprintLogger.Level level3;
            ActionRegistry actionRegistry3;
            Iterator it4;
            String str4;
            String storeResultIn;
            ActionRegistry actionRegistry4;
            Iterator it5;
            Object orNull;
            String string;
            Action action3;
            Action action4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            ?? r10 = 1;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        it3 = (Iterator) this.L$4;
                        actionRegistry2 = (ActionRegistry) this.L$3;
                        str3 = (String) this.L$2;
                        ActionContext actionContext4 = (ActionContext) this.L$1;
                        Action.CustomSprintAction customSprintAction3 = (Action.CustomSprintAction) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            actionContext2 = actionContext4;
                            customSprintAction = customSprintAction3;
                            while (it3.hasNext()) {
                                try {
                                    action2 = (Action) it3.next();
                                    this.L$0 = customSprintAction;
                                    this.L$1 = actionContext2;
                                    this.L$2 = str3;
                                    this.L$3 = actionRegistry2;
                                    this.L$4 = it3;
                                    this.label = 1;
                                    if (actionRegistry2.dispatch(action2, actionContext2, this) == coroutine_suspended) {
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                    r10 = actionContext2;
                                    sprintLogger = SprintLogger.INSTANCE;
                                    level = SprintLogger.Level.ERROR;
                                    if (sprintLogger.isEnabled(level)) {
                                        sprintLogger.log(level, "ActionExecutor", "ActionExecutor: CustomSprintAction exception - " + e.getMessage());
                                    }
                                    e.printStackTrace();
                                    List<Action> onFailure = customSprintAction.getOnFailure();
                                    ActionRegistry actionRegistry5 = this.$actionRegistry;
                                    exc = e;
                                    it2 = onFailure.iterator();
                                    actionRegistry = actionRegistry5;
                                    actionContext = r10;
                                    while (it2.hasNext()) {
                                        action = (Action) it2.next();
                                        this.L$0 = actionContext;
                                        this.L$1 = exc;
                                        this.L$2 = actionRegistry;
                                        this.L$3 = it2;
                                        this.L$4 = null;
                                        this.label = 5;
                                        if (actionRegistry.dispatch(action, actionContext, this) == coroutine_suspended) {
                                        }
                                    }
                                    String message2 = exc.getMessage();
                                    return new ActionResult.Failure(message2 != null ? message2 : "Unknown error");
                                }
                            }
                            return new ActionResult.Failure(str3);
                        } catch (Exception e11) {
                            e = e11;
                            r10 = actionContext4;
                            customSprintAction = customSprintAction3;
                            sprintLogger = SprintLogger.INSTANCE;
                            level = SprintLogger.Level.ERROR;
                            if (sprintLogger.isEnabled(level)) {
                                sprintLogger.log(level, "ActionExecutor", "ActionExecutor: CustomSprintAction exception - " + e.getMessage());
                            }
                            e.printStackTrace();
                            List<Action> onFailure2 = customSprintAction.getOnFailure();
                            ActionRegistry actionRegistry6 = this.$actionRegistry;
                            exc = e;
                            it2 = onFailure2.iterator();
                            actionRegistry = actionRegistry6;
                            actionContext = r10;
                            while (it2.hasNext()) {
                                action = (Action) it2.next();
                                this.L$0 = actionContext;
                                this.L$1 = exc;
                                this.L$2 = actionRegistry;
                                this.L$3 = it2;
                                this.L$4 = null;
                                this.label = 5;
                                if (actionRegistry.dispatch(action, actionContext, this) == coroutine_suspended) {
                                }
                            }
                            String message3 = exc.getMessage();
                            return new ActionResult.Failure(message3 != null ? message3 : "Unknown error");
                        }
                    }
                    if (i10 != 2) {
                        if (i10 == 3) {
                            it5 = (Iterator) this.L$3;
                            actionRegistry4 = (ActionRegistry) this.L$2;
                            actionContext3 = (ActionContext) this.L$1;
                            customSprintAction2 = (Action.CustomSprintAction) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            while (it5.hasNext()) {
                                action3 = (Action) it5.next();
                                this.L$0 = customSprintAction2;
                                this.L$1 = actionContext3;
                                this.L$2 = actionRegistry4;
                                this.L$3 = it5;
                                this.label = 3;
                                if (actionRegistry4.dispatch(action3, actionContext3, this) == coroutine_suspended) {
                                }
                            }
                            return ActionResult.Success.INSTANCE;
                        }
                        if (i10 == 4) {
                            it4 = (Iterator) this.L$4;
                            actionRegistry3 = (ActionRegistry) this.L$3;
                            str4 = (String) this.L$2;
                            actionContext3 = (ActionContext) this.L$1;
                            customSprintAction2 = (Action.CustomSprintAction) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            while (it4.hasNext()) {
                                action4 = (Action) it4.next();
                                this.L$0 = customSprintAction2;
                                this.L$1 = actionContext3;
                                this.L$2 = str4;
                                this.L$3 = actionRegistry3;
                                this.L$4 = it4;
                                this.label = 4;
                                if (actionRegistry3.dispatch(action4, actionContext3, this) == coroutine_suspended) {
                                }
                            }
                            return new ActionResult.Failure(str4);
                        }
                        if (i10 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        it2 = (Iterator) this.L$3;
                        ActionRegistry actionRegistry7 = (ActionRegistry) this.L$2;
                        exc = (Exception) this.L$1;
                        ActionContext actionContext5 = (ActionContext) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        actionRegistry = actionRegistry7;
                        actionContext = actionContext5;
                        while (it2.hasNext()) {
                            action = (Action) it2.next();
                            this.L$0 = actionContext;
                            this.L$1 = exc;
                            this.L$2 = actionRegistry;
                            this.L$3 = it2;
                            this.L$4 = null;
                            this.label = 5;
                            if (actionRegistry.dispatch(action, actionContext, this) == coroutine_suspended) {
                            }
                        }
                        String message4 = exc.getMessage();
                        return new ActionResult.Failure(message4 != null ? message4 : "Unknown error");
                    }
                    actionContext3 = (ActionContext) this.L$1;
                    customSprintAction2 = (Action.CustomSprintAction) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objExecute = obj;
                    responseResult = (ResponseResult) objExecute;
                    sprintLogger2 = SprintLogger.INSTANCE;
                    level2 = SprintLogger.Level.DEBUG;
                    if (sprintLogger2.isEnabled(level2)) {
                        sprintLogger2.log(level2, "ActionExecutor", "ActionExecutor: CustomSprintAction execute returned: isSuccess=" + responseResult.isSuccess());
                    }
                    message = "";
                    if (responseResult.isSuccess()) {
                        if (!(responseResult instanceof ResponseResult.Success)) {
                            if (responseResult instanceof ResponseResult.Failure) {
                                throw new NoWhenBranchMatchedException();
                            }
                            message = ((ResponseResult.Failure) responseResult).getError().getMessage();
                            if (message == null) {
                                message = "Unknown error";
                            }
                        }
                        level3 = SprintLogger.Level.WARN;
                        if (sprintLogger2.isEnabled(level3)) {
                            sprintLogger2.log(level3, "ActionExecutor", "ActionExecutor: CustomSprintAction failed - " + message);
                        }
                        if (sprintLogger2.isEnabled(level2)) {
                            sprintLogger2.log(level2, "ActionExecutor", "ActionExecutor: Executing " + customSprintAction2.getOnFailure().size() + " onFailure actions");
                        }
                        List<Action> onFailure3 = customSprintAction2.getOnFailure();
                        actionRegistry3 = this.$actionRegistry;
                        it4 = onFailure3.iterator();
                        str4 = message;
                        while (it4.hasNext()) {
                            action4 = (Action) it4.next();
                            this.L$0 = customSprintAction2;
                            this.L$1 = actionContext3;
                            this.L$2 = str4;
                            this.L$3 = actionRegistry3;
                            this.L$4 = it4;
                            this.label = 4;
                            if (actionRegistry3.dispatch(action4, actionContext3, this) == coroutine_suspended) {
                            }
                        }
                        return new ActionResult.Failure(str4);
                    }
                    sprintLogger2.d("ActionExecutor", "ActionExecutor: CustomSprintAction succeeded");
                    storeResultIn = customSprintAction2.getStoreResultIn();
                    if (storeResultIn != null) {
                        orNull = responseResult.getOrNull();
                        if (orNull instanceof String) {
                            actionContext3.getStateProvider().setValue(storeResultIn, orNull);
                            if (sprintLogger2.isEnabled(level2)) {
                                sprintLogger2.log(level2, "ActionExecutor", "ActionExecutor: Stored string value='" + orNull + "' in state['" + storeResultIn + "']");
                            }
                        } else if (orNull instanceof Unit) {
                            actionContext3.getStateProvider().setValue(storeResultIn, "success");
                            if (sprintLogger2.isEnabled(level2)) {
                                sprintLogger2.log(level2, "ActionExecutor", "ActionExecutor: Stored 'success' in state['" + storeResultIn + "']");
                            }
                        } else {
                            if (orNull != null && (string = orNull.toString()) != null) {
                                message = string;
                            }
                            actionContext3.getStateProvider().setValue(storeResultIn, message);
                            if (sprintLogger2.isEnabled(level2)) {
                                sprintLogger2.log(level2, "ActionExecutor", "ActionExecutor: Stored '" + message + "' in state['" + storeResultIn + "']");
                            }
                        }
                    }
                    if (sprintLogger2.isEnabled(level2)) {
                        sprintLogger2.log(level2, "ActionExecutor", "ActionExecutor: Executing " + customSprintAction2.getOnSuccess().size() + " onSuccess actions");
                    }
                    List<Action> onSuccess = customSprintAction2.getOnSuccess();
                    actionRegistry4 = this.$actionRegistry;
                    it5 = onSuccess.iterator();
                    while (it5.hasNext()) {
                        action3 = (Action) it5.next();
                        this.L$0 = customSprintAction2;
                        this.L$1 = actionContext3;
                        this.L$2 = actionRegistry4;
                        this.L$3 = it5;
                        this.label = 3;
                        if (actionRegistry4.dispatch(action3, actionContext3, this) == coroutine_suspended) {
                        }
                    }
                    return ActionResult.Success.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                Action.CustomSprintAction customSprintAction4 = (Action.CustomSprintAction) this.L$0;
                actionContext2 = (ActionContext) this.L$1;
                try {
                    int i11 = WhenMappings.$EnumSwitchMapping$0[customSprintAction4.getDelegateScope().ordinal()];
                    if (i11 == 1) {
                        str = DataProviderConfigKt.DATASOURCE_TYPE_GLOBAL;
                    } else {
                        if (i11 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        str = DataProviderConfigKt.DATASOURCE_TYPE_LOCAL;
                    }
                    DelegateScope delegateScope = ActionParser.INSTANCE.parseDelegateScope(actionContext2.getTemplateResolver().resolve(str, actionContext2));
                    SprintLogger.INSTANCE.d("ActionExecutor", "ActionExecutor: Executing CustomSprintAction - delegateScope=" + delegateScope + " delegate='" + customSprintAction4.getDelegate() + "', method='" + customSprintAction4.getMethod() + "'");
                    String strResolve = actionContext2.getTemplateResolver().resolve(customSprintAction4.getDelegate(), actionContext2);
                    String strResolve2 = actionContext2.getTemplateResolver().resolve(customSprintAction4.getMethod(), actionContext2);
                    Map<String, String> args = customSprintAction4.getArgs();
                    LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(args.size()));
                    for (Object obj2 : args.entrySet()) {
                        linkedHashMap.put(((Map.Entry) obj2).getKey(), actionContext2.getTemplateResolver().resolve(ActionExecutorKt.resolveCustomSprintActionArgWithBinds((String) ((Map.Entry) obj2).getValue(), actionContext2.getBindsValue()), actionContext2));
                    }
                    SprintLogger sprintLogger3 = SprintLogger.INSTANCE;
                    SprintLogger.Level level4 = SprintLogger.Level.DEBUG;
                    if (sprintLogger3.isEnabled(level4)) {
                        sprintLogger3.log(level4, "ActionExecutor", "ActionExecutor: Resolved - delegate='" + strResolve + "', method='" + strResolve2 + "', args=" + linkedHashMap);
                    }
                    CustomActionResolution customActionResolution = CustomActionResolution.INSTANCE;
                    if (!customActionResolution.isMethodSupported(delegateScope, actionContext2.getBindsValue(), strResolve, strResolve2)) {
                        int i12 = WhenMappings.$EnumSwitchMapping$0[delegateScope.ordinal()];
                        if (i12 == 1) {
                            CustomActionRegistry customActionRegistry = CustomActionRegistry.INSTANCE;
                            str2 = customActionRegistry.isRegistered(strResolve) ? "Action not recognized: Method '" + strResolve2 + "' is not supported on delegate '" + strResolve + "'. Available methods: " + customActionRegistry.getSupportedMethods(strResolve) : "Action not recognized: Delegate '" + strResolve + "' is not registered. Available delegates: " + customActionRegistry.getRegisteredKeys();
                        } else {
                            if (i12 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            str2 = "Local custom action not recognized: delegate '" + strResolve + "', method '" + strResolve2 + "'. Register screen-local handlers via SprintScreen.localCustomActionables or BindsValue.setLocalCustomActionables with matching delegateKey and methodHandlers.";
                        }
                        SprintLogger.Level level5 = SprintLogger.Level.WARN;
                        if (sprintLogger3.isEnabled(level5)) {
                            sprintLogger3.log(level5, "ActionExecutor", "ActionExecutor: CustomSprintAction validation failed - " + str2);
                        }
                        List<Action> onFailure4 = customSprintAction4.getOnFailure();
                        ActionRegistry actionRegistry8 = this.$actionRegistry;
                        str3 = str2;
                        it3 = onFailure4.iterator();
                        actionRegistry2 = actionRegistry8;
                        customSprintAction = customSprintAction4;
                        while (it3.hasNext()) {
                            action2 = (Action) it3.next();
                            this.L$0 = customSprintAction;
                            this.L$1 = actionContext2;
                            this.L$2 = str3;
                            this.L$3 = actionRegistry2;
                            this.L$4 = it3;
                            this.label = 1;
                            if (actionRegistry2.dispatch(action2, actionContext2, this) == coroutine_suspended) {
                            }
                        }
                        return new ActionResult.Failure(str3);
                    }
                    PlatformContext fragmentActivity = this.$executor.getFragmentActivity();
                    BindsValue bindsValue = actionContext2.getBindsValue();
                    this.L$0 = customSprintAction4;
                    this.L$1 = actionContext2;
                    this.label = 2;
                    objExecute = customActionResolution.execute(delegateScope, fragmentActivity, bindsValue, strResolve, strResolve2, linkedHashMap, this);
                    if (objExecute != coroutine_suspended) {
                        customSprintAction2 = customSprintAction4;
                        actionContext3 = actionContext2;
                        responseResult = (ResponseResult) objExecute;
                        sprintLogger2 = SprintLogger.INSTANCE;
                        level2 = SprintLogger.Level.DEBUG;
                        if (sprintLogger2.isEnabled(level2)) {
                            sprintLogger2.log(level2, "ActionExecutor", "ActionExecutor: CustomSprintAction execute returned: isSuccess=" + responseResult.isSuccess());
                        }
                        message = "";
                        if (responseResult.isSuccess()) {
                            if (!(responseResult instanceof ResponseResult.Success)) {
                                if (responseResult instanceof ResponseResult.Failure) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                message = ((ResponseResult.Failure) responseResult).getError().getMessage();
                                if (message == null) {
                                    message = "Unknown error";
                                }
                            }
                            level3 = SprintLogger.Level.WARN;
                            if (sprintLogger2.isEnabled(level3)) {
                                sprintLogger2.log(level3, "ActionExecutor", "ActionExecutor: CustomSprintAction failed - " + message);
                            }
                            if (sprintLogger2.isEnabled(level2)) {
                                sprintLogger2.log(level2, "ActionExecutor", "ActionExecutor: Executing " + customSprintAction2.getOnFailure().size() + " onFailure actions");
                            }
                            List<Action> onFailure5 = customSprintAction2.getOnFailure();
                            actionRegistry3 = this.$actionRegistry;
                            it4 = onFailure5.iterator();
                            str4 = message;
                            while (it4.hasNext()) {
                                action4 = (Action) it4.next();
                                this.L$0 = customSprintAction2;
                                this.L$1 = actionContext3;
                                this.L$2 = str4;
                                this.L$3 = actionRegistry3;
                                this.L$4 = it4;
                                this.label = 4;
                                if (actionRegistry3.dispatch(action4, actionContext3, this) == coroutine_suspended) {
                                }
                            }
                            return new ActionResult.Failure(str4);
                        }
                        sprintLogger2.d("ActionExecutor", "ActionExecutor: CustomSprintAction succeeded");
                        storeResultIn = customSprintAction2.getStoreResultIn();
                        if (storeResultIn != null) {
                            orNull = responseResult.getOrNull();
                            if (orNull instanceof String) {
                                actionContext3.getStateProvider().setValue(storeResultIn, orNull);
                                if (sprintLogger2.isEnabled(level2)) {
                                    sprintLogger2.log(level2, "ActionExecutor", "ActionExecutor: Stored string value='" + orNull + "' in state['" + storeResultIn + "']");
                                }
                            } else if (orNull instanceof Unit) {
                                actionContext3.getStateProvider().setValue(storeResultIn, "success");
                                if (sprintLogger2.isEnabled(level2)) {
                                    sprintLogger2.log(level2, "ActionExecutor", "ActionExecutor: Stored 'success' in state['" + storeResultIn + "']");
                                }
                            } else {
                                if (orNull != null) {
                                    message = string;
                                }
                                actionContext3.getStateProvider().setValue(storeResultIn, message);
                                if (sprintLogger2.isEnabled(level2)) {
                                    sprintLogger2.log(level2, "ActionExecutor", "ActionExecutor: Stored '" + message + "' in state['" + storeResultIn + "']");
                                }
                            }
                        }
                        if (sprintLogger2.isEnabled(level2)) {
                            sprintLogger2.log(level2, "ActionExecutor", "ActionExecutor: Executing " + customSprintAction2.getOnSuccess().size() + " onSuccess actions");
                        }
                        List<Action> onSuccess2 = customSprintAction2.getOnSuccess();
                        actionRegistry4 = this.$actionRegistry;
                        it5 = onSuccess2.iterator();
                        while (it5.hasNext()) {
                            action3 = (Action) it5.next();
                            this.L$0 = customSprintAction2;
                            this.L$1 = actionContext3;
                            this.L$2 = actionRegistry4;
                            this.L$3 = it5;
                            this.label = 3;
                            if (actionRegistry4.dispatch(action3, actionContext3, this) == coroutine_suspended) {
                            }
                        }
                        return ActionResult.Success.INSTANCE;
                    }
                } catch (Exception e12) {
                    e = e12;
                    customSprintAction = customSprintAction4;
                    r10 = actionContext2;
                    sprintLogger = SprintLogger.INSTANCE;
                    level = SprintLogger.Level.ERROR;
                    if (sprintLogger.isEnabled(level)) {
                        sprintLogger.log(level, "ActionExecutor", "ActionExecutor: CustomSprintAction exception - " + e.getMessage());
                    }
                    e.printStackTrace();
                    List<Action> onFailure6 = customSprintAction.getOnFailure();
                    ActionRegistry actionRegistry9 = this.$actionRegistry;
                    exc = e;
                    it2 = onFailure6.iterator();
                    actionRegistry = actionRegistry9;
                    actionContext = r10;
                    while (it2.hasNext()) {
                        action = (Action) it2.next();
                        this.L$0 = actionContext;
                        this.L$1 = exc;
                        this.L$2 = actionRegistry;
                        this.L$3 = it2;
                        this.L$4 = null;
                        this.label = 5;
                        if (actionRegistry.dispatch(action, actionContext, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    String message5 = exc.getMessage();
                    return new ActionResult.Failure(message5 != null ? message5 : "Unknown error");
                }
            } catch (Exception e13) {
                e = e13;
            }
            return coroutine_suspended;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$3, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ScrollTo;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$3", f = "ActionExecutor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<Action.ScrollTo, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Action.ScrollTo scrollTo, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(scrollTo, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$4, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$Deeplink;", "context", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$4", f = "ActionExecutor.kt", i = {0}, l = {p497q7.SFMiYa.SIGN_IN_SIGN_UP_EMI}, m = "invokeSuspend", n = {"url"}, s = {"L$0"})
    public static final class AnonymousClass4 extends SuspendLambda implements Function3<Action.Deeplink, ActionContext, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ PlatformActionExecutor $executor;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(PlatformActionExecutor platformActionExecutor, Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
            this.$executor = platformActionExecutor;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.Deeplink deeplink, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$executor, continuation);
            anonymousClass4.L$0 = deeplink;
            anonymousClass4.L$1 = actionContext;
            return anonymousClass4.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Action.Deeplink deeplink = (Action.Deeplink) this.L$0;
                ActionContext actionContext = (ActionContext) this.L$1;
                String strResolve = actionContext.getTemplateResolver().resolve(deeplink.getUrl(), actionContext);
                if (Intrinsics.areEqual(strResolve, "sprint://back")) {
                    this.$executor.openDeeplink(strResolve);
                    return ActionResult.Success.INSTANCE;
                }
                SprintConfig config = SprintSDK.INSTANCE.getConfig();
                SprintNavigationDelegate navigationDelegate = config != null ? config.getNavigationDelegate() : null;
                PlatformContext fragmentActivity = this.$executor.getFragmentActivity();
                if (fragmentActivity == null) {
                    fragmentActivity = PlatformContextHolder.INSTANCE.getContext();
                }
                if (navigationDelegate == null || fragmentActivity == null) {
                    this.$executor.openDeeplink(strResolve);
                } else {
                    try {
                        this.L$0 = strResolve;
                        this.label = 1;
                        if (navigationDelegate.handleDeeplink(fragmentActivity, strResolve, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Exception unused) {
                        str = strResolve;
                        this.$executor.openDeeplink(str);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception unused2) {
                    this.$executor.openDeeplink(str);
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            return ActionResult.Success.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$5, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$GoBack;", "context", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$5", f = "ActionExecutor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass5 extends SuspendLambda implements Function3<Action.GoBack, ActionContext, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ PlatformActionExecutor $executor;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(PlatformActionExecutor platformActionExecutor, Continuation<? super AnonymousClass5> continuation) {
            super(3, continuation);
            this.$executor = platformActionExecutor;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.GoBack goBack, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.$executor, continuation);
            anonymousClass5.L$0 = goBack;
            return anonymousClass5.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$executor.goBack(((Action.GoBack) this.L$0).getOptions());
            return ActionResult.Success.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$6, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$FinishHost;", "context", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$6", f = "ActionExecutor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass6 extends SuspendLambda implements Function3<Action.FinishHost, ActionContext, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ PlatformActionExecutor $executor;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(PlatformActionExecutor platformActionExecutor, Continuation<? super AnonymousClass6> continuation) {
            super(3, continuation);
            this.$executor = platformActionExecutor;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.FinishHost finishHost, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            return new AnonymousClass6(this.$executor, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$executor.finishHost();
            return ActionResult.Success.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$7, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintUI;", "context", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$7", f = "ActionExecutor.kt", i = {0}, l = {585}, m = "invokeSuspend", n = {"context"}, s = {"L$0"})
    public static final class AnonymousClass7 extends SuspendLambda implements Function3<Action.OpenSprintUI, ActionContext, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ ActionRegistry $actionRegistry;
        final /* synthetic */ PlatformActionExecutor $executor;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(PlatformActionExecutor platformActionExecutor, ActionRegistry actionRegistry, Continuation<? super AnonymousClass7> continuation) {
            super(3, continuation);
            this.$executor = platformActionExecutor;
            this.$actionRegistry = actionRegistry;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.OpenSprintUI openSprintUI, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            AnonymousClass7 anonymousClass7 = new AnonymousClass7(this.$executor, this.$actionRegistry, continuation);
            anonymousClass7.L$0 = openSprintUI;
            anonymousClass7.L$1 = actionContext;
            return anonymousClass7.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strResolve;
            String strResolve2;
            Iterator it2;
            ActionContext actionContext;
            ActionRegistry actionRegistry;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Action.OpenSprintUI openSprintUI = (Action.OpenSprintUI) this.L$0;
                ActionContext actionContext2 = (ActionContext) this.L$1;
                String layoutUrlTag = openSprintUI.getLayout().getLayoutUrlTag();
                if (layoutUrlTag == null || StringsKt.isBlank(layoutUrlTag)) {
                    strResolve = actionContext2.getTemplateResolver().resolve(openSprintUI.getLayout().getLayoutUrl(), actionContext2);
                } else {
                    String strResolve3 = actionContext2.getTemplateResolver().resolve(openSprintUI.getLayout().getLayoutUrlTag(), actionContext2);
                    String layoutUrl = openSprintUI.getLayout().getLayoutUrl();
                    Object objResolveUrlFromDirectOrTag = GtmUrlResolverKt.resolveUrlFromDirectOrTag(StringsKt.isBlank(layoutUrl) ? null : actionContext2.getTemplateResolver().resolve(layoutUrl, actionContext2), strResolve3, "layout");
                    PlatformActionExecutor platformActionExecutor = this.$executor;
                    Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objResolveUrlFromDirectOrTag);
                    if (thM432exceptionOrNullimpl != null) {
                        platformActionExecutor.log("OpenSprintUI layout: " + thM432exceptionOrNullimpl.getMessage(), AddMoneyConstants.THIRD_PARTY_ERROR);
                        String message = thM432exceptionOrNullimpl.getMessage();
                        if (message == null) {
                            message = "Failed to resolve layout URL from tag";
                        }
                        return new ActionResult.Failure(message);
                    }
                    strResolve = (String) objResolveUrlFromDirectOrTag;
                }
                String str = strResolve;
                String layoutType = openSprintUI.getLayout().getLayoutType();
                String strResolve4 = layoutType != null ? actionContext2.getTemplateResolver().resolve(layoutType, actionContext2) : null;
                String layoutCacheTag = openSprintUI.getLayout().getLayoutCacheTag();
                LayoutConfig layoutConfig = new LayoutConfig(str, null, strResolve4, layoutCacheTag != null ? actionContext2.getTemplateResolver().resolve(layoutCacheTag, actionContext2) : null, openSprintUI.getLayout().getMetaCommands());
                String dataUrlTag = openSprintUI.getData().getDataUrlTag();
                if (dataUrlTag == null || StringsKt.isBlank(dataUrlTag)) {
                    strResolve2 = actionContext2.getTemplateResolver().resolve(openSprintUI.getData().getDataUrl(), actionContext2);
                } else {
                    String strResolve5 = actionContext2.getTemplateResolver().resolve(openSprintUI.getData().getDataUrlTag(), actionContext2);
                    String dataUrl = openSprintUI.getData().getDataUrl();
                    Object objResolveUrlFromDirectOrTag2 = GtmUrlResolverKt.resolveUrlFromDirectOrTag(StringsKt.isBlank(dataUrl) ? null : actionContext2.getTemplateResolver().resolve(dataUrl, actionContext2), strResolve5, "data");
                    PlatformActionExecutor platformActionExecutor2 = this.$executor;
                    Throwable thM432exceptionOrNullimpl2 = Result.m432exceptionOrNullimpl(objResolveUrlFromDirectOrTag2);
                    if (thM432exceptionOrNullimpl2 != null) {
                        platformActionExecutor2.log("OpenSprintUI data: " + thM432exceptionOrNullimpl2.getMessage(), AddMoneyConstants.THIRD_PARTY_ERROR);
                        String message2 = thM432exceptionOrNullimpl2.getMessage();
                        if (message2 == null) {
                            message2 = "Failed to resolve data URL from tag";
                        }
                        return new ActionResult.Failure(message2);
                    }
                    strResolve2 = (String) objResolveUrlFromDirectOrTag2;
                }
                String str2 = strResolve2;
                String dataType = openSprintUI.getData().getDataType();
                String strResolve6 = dataType != null ? actionContext2.getTemplateResolver().resolve(dataType, actionContext2) : null;
                String dataCacheTag = openSprintUI.getData().getDataCacheTag();
                DataConfig dataConfig = new DataConfig(str2, null, strResolve6, dataCacheTag != null ? actionContext2.getTemplateResolver().resolve(dataCacheTag, actionContext2) : null, openSprintUI.getData().getMetaCommands(), null, 32, null);
                String title = openSprintUI.getTitle();
                String strResolve7 = title != null ? actionContext2.getTemplateResolver().resolve(title, actionContext2) : null;
                Map<String, String> params = openSprintUI.getParams();
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(params.size()));
                Iterator<T> it3 = params.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry = (Map.Entry) it3.next();
                    linkedHashMap.put(entry.getKey(), actionContext2.getTemplateResolver().resolve((String) entry.getValue(), actionContext2));
                }
                this.$executor.openSprintUI(layoutConfig, dataConfig, strResolve7, linkedHashMap);
                List<Action> onSuccess = openSprintUI.getOnSuccess();
                ActionRegistry actionRegistry2 = this.$actionRegistry;
                it2 = onSuccess.iterator();
                actionContext = actionContext2;
                actionRegistry = actionRegistry2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it2 = (Iterator) this.L$2;
                actionRegistry = (ActionRegistry) this.L$1;
                actionContext = (ActionContext) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            while (it2.hasNext()) {
                Action action = (Action) it2.next();
                this.L$0 = actionContext;
                this.L$1 = actionRegistry;
                this.L$2 = it2;
                this.label = 1;
                if (actionRegistry.dispatch(action, actionContext, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return ActionResult.Success.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$8, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintDeeplink;", "context", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$8", f = "ActionExecutor.kt", i = {0, 0, 1, 1}, l = {SFConstants.ITEM_TYPE_VOUCHER, 597}, m = "invokeSuspend", n = {"action", "context", "context", "e"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class AnonymousClass8 extends SuspendLambda implements Function3<Action.OpenSprintDeeplink, ActionContext, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ ActionRegistry $actionRegistry;
        final /* synthetic */ PlatformActionExecutor $executor;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(PlatformActionExecutor platformActionExecutor, ActionRegistry actionRegistry, Continuation<? super AnonymousClass8> continuation) {
            super(3, continuation);
            this.$executor = platformActionExecutor;
            this.$actionRegistry = actionRegistry;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.OpenSprintDeeplink openSprintDeeplink, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            AnonymousClass8 anonymousClass8 = new AnonymousClass8(this.$executor, this.$actionRegistry, continuation);
            anonymousClass8.L$0 = openSprintDeeplink;
            anonymousClass8.L$1 = actionContext;
            return anonymousClass8.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ActionRegistry actionRegistry;
            Iterator it2;
            Exception exc;
            ActionContext actionContext;
            Action.OpenSprintDeeplink openSprintDeeplink;
            ActionRegistry actionRegistry2;
            Iterator it3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    openSprintDeeplink = (Action.OpenSprintDeeplink) this.L$0;
                    actionContext = (ActionContext) this.L$1;
                    this.$executor.openSprintDeeplink(actionContext.getTemplateResolver().resolve(openSprintDeeplink.getDeeplinkUrl(), actionContext));
                    List<Action> onSuccess = openSprintDeeplink.getOnSuccess();
                    actionRegistry2 = this.$actionRegistry;
                    it3 = onSuccess.iterator();
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        it2 = (Iterator) this.L$3;
                        actionRegistry = (ActionRegistry) this.L$2;
                        exc = (Exception) this.L$1;
                        actionContext = (ActionContext) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        while (it2.hasNext()) {
                            Action action = (Action) it2.next();
                            this.L$0 = actionContext;
                            this.L$1 = exc;
                            this.L$2 = actionRegistry;
                            this.L$3 = it2;
                            this.label = 2;
                            if (actionRegistry.dispatch(action, actionContext, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        String message = exc.getMessage();
                        if (message == null) {
                            message = "Unknown error";
                        }
                        return new ActionResult.Failure(message);
                    }
                    it3 = (Iterator) this.L$3;
                    actionRegistry2 = (ActionRegistry) this.L$2;
                    actionContext = (ActionContext) this.L$1;
                    openSprintDeeplink = (Action.OpenSprintDeeplink) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                while (it3.hasNext()) {
                    Action action2 = (Action) it3.next();
                    this.L$0 = openSprintDeeplink;
                    this.L$1 = actionContext;
                    this.L$2 = actionRegistry2;
                    this.L$3 = it3;
                    this.label = 1;
                    if (actionRegistry2.dispatch(action2, actionContext, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return ActionResult.Success.INSTANCE;
            } catch (Exception e10) {
                SprintLogger sprintLogger = SprintLogger.INSTANCE;
                SprintLogger.Level level = SprintLogger.Level.ERROR;
                if (sprintLogger.isEnabled(level)) {
                    sprintLogger.log(level, "ActionExecutor", "Error launching Sprint deeplink: " + e10.getMessage());
                }
                List<Action> onFailure = openSprintDeeplink.getOnFailure();
                actionRegistry = this.$actionRegistry;
                it2 = onFailure.iterator();
                exc = e10;
            }
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$9, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/sdui/actions/ActionResult;", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintDialog;", "context", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.actions.ActionExecutorKt$registerDefaultHandlers$9", f = "ActionExecutor.kt", i = {}, l = {628}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass9 extends SuspendLambda implements Function3<Action.OpenSprintDialog, ActionContext, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ ActionDispatcher $actionDispatcher;
        final /* synthetic */ PlatformActionExecutor $executor;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass9(PlatformActionExecutor platformActionExecutor, ActionDispatcher actionDispatcher, Continuation<? super AnonymousClass9> continuation) {
            super(3, continuation);
            this.$executor = platformActionExecutor;
            this.$actionDispatcher = actionDispatcher;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Action.OpenSprintDialog openSprintDialog, ActionContext actionContext, Continuation<? super ActionResult> continuation) {
            AnonymousClass9 anonymousClass9 = new AnonymousClass9(this.$executor, this.$actionDispatcher, continuation);
            anonymousClass9.L$0 = openSprintDialog;
            anonymousClass9.L$1 = actionContext;
            return anonymousClass9.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strResolve;
            String strResolve2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Action.OpenSprintDialog openSprintDialog = (Action.OpenSprintDialog) this.L$0;
                ActionContext actionContext = (ActionContext) this.L$1;
                String layoutUrlTag = openSprintDialog.getLayoutUrlTag();
                String str = qYkcJkCHDCbfS.Lrn;
                if (layoutUrlTag == null || StringsKt.isBlank(layoutUrlTag)) {
                    strResolve = actionContext.getTemplateResolver().resolve(openSprintDialog.getLayoutUrl(), actionContext);
                } else {
                    Object objResolveUrlFromDirectOrTag = GtmUrlResolverKt.resolveUrlFromDirectOrTag(null, openSprintDialog.getLayoutUrlTag(), "layout");
                    PlatformActionExecutor platformActionExecutor = this.$executor;
                    Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objResolveUrlFromDirectOrTag);
                    if (thM432exceptionOrNullimpl != null) {
                        platformActionExecutor.log("OpenSprintDialog: " + thM432exceptionOrNullimpl.getMessage(), str);
                        String message = thM432exceptionOrNullimpl.getMessage();
                        if (message == null) {
                            message = "Failed to resolve layout URL";
                        }
                        return new ActionResult.Failure(message);
                    }
                    strResolve = (String) objResolveUrlFromDirectOrTag;
                }
                String dataUrlTag = openSprintDialog.getDataUrlTag();
                if (dataUrlTag == null || StringsKt.isBlank(dataUrlTag)) {
                    strResolve2 = actionContext.getTemplateResolver().resolve(openSprintDialog.getDataUrl(), actionContext);
                } else {
                    Object objResolveUrlFromDirectOrTag2 = GtmUrlResolverKt.resolveUrlFromDirectOrTag(null, openSprintDialog.getDataUrlTag(), "data");
                    PlatformActionExecutor platformActionExecutor2 = this.$executor;
                    Throwable thM432exceptionOrNullimpl2 = Result.m432exceptionOrNullimpl(objResolveUrlFromDirectOrTag2);
                    if (thM432exceptionOrNullimpl2 != null) {
                        platformActionExecutor2.log("OpenSprintDialog: " + thM432exceptionOrNullimpl2.getMessage(), str);
                        String message2 = thM432exceptionOrNullimpl2.getMessage();
                        if (message2 == null) {
                            message2 = "Failed to resolve data URL";
                        }
                        return new ActionResult.Failure(message2);
                    }
                    strResolve2 = (String) objResolveUrlFromDirectOrTag2;
                }
                String strResolve3 = actionContext.getTemplateResolver().resolve(strResolve, actionContext);
                String strResolve4 = actionContext.getTemplateResolver().resolve(strResolve2, actionContext);
                String layoutType = openSprintDialog.getLayoutType();
                String strResolve5 = layoutType != null ? actionContext.getTemplateResolver().resolve(layoutType, actionContext) : null;
                String dataType = openSprintDialog.getDataType();
                String strResolve6 = dataType != null ? actionContext.getTemplateResolver().resolve(dataType, actionContext) : null;
                String title = openSprintDialog.getTitle();
                String strResolve7 = title != null ? actionContext.getTemplateResolver().resolve(title, actionContext) : null;
                Map<String, String> params = openSprintDialog.getParams();
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(params.size()));
                Iterator<T> it2 = params.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    linkedHashMap.put(entry.getKey(), actionContext.getTemplateResolver().resolve((String) entry.getValue(), actionContext));
                }
                String strResolve8 = actionContext.getTemplateResolver().resolve(openSprintDialog.getResultKey(), actionContext);
                PlatformActionExecutor platformActionExecutor3 = this.$executor;
                StateProvider stateProvider = actionContext.getStateProvider();
                String str2 = strResolve5;
                ActionDispatcher actionDispatcher = this.$actionDispatcher;
                this.L$0 = null;
                this.label = 1;
                if (platformActionExecutor3.openSprintDialog(strResolve3, strResolve4, str2, strResolve6, strResolve7, linkedHashMap, strResolve8, stateProvider, actionDispatcher, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return ActionResult.Success.INSTANCE;
        }
    }

    private static final boolean actionHasOnFailure(Action action) {
        if (action instanceof Action.SubmitForm) {
            return !((Action.SubmitForm) action).getOnFailure().isEmpty();
        }
        if (action instanceof Action.HttpRequest) {
            return !((Action.HttpRequest) action).getOnFailure().isEmpty();
        }
        return (action instanceof Action.CustomSprintAction) && !((Action.CustomSprintAction) action).getOnFailure().isEmpty();
    }

    private static final boolean actionHasOnSuccess(Action action) {
        if (action instanceof Action.SubmitForm) {
            return !((Action.SubmitForm) action).getOnSuccess().isEmpty();
        }
        if (action instanceof Action.HttpRequest) {
            return !((Action.HttpRequest) action).getOnSuccess().isEmpty();
        }
        return (action instanceof Action.CustomSprintAction) && !((Action.CustomSprintAction) action).getOnSuccess().isEmpty();
    }

    private static final Map<String, String> actionParamsSummary(Action action) {
        if (action instanceof Action.CustomSprintAction) {
            return PiiRedactor.INSTANCE.redact(((Action.CustomSprintAction) action).getArgs());
        }
        if (action instanceof Action.SetState) {
            Action.SetState setState = (Action.SetState) action;
            return PiiRedactor.INSTANCE.redact(MapsKt.mapOf(TuplesKt.to("key", setState.getKey()), TuplesKt.to("value", setState.getValue().toString())));
        }
        if (action instanceof Action.HttpRequest) {
            Action.HttpRequest httpRequest = (Action.HttpRequest) action;
            return PiiRedactor.INSTANCE.redact(MapsKt.mapOf(TuplesKt.to("url", httpRequest.getUrl()), TuplesKt.to("method", httpRequest.getMethod())));
        }
        if (action instanceof Action.Deeplink) {
            return MapsKt.mapOf(TuplesKt.to("url", ((Action.Deeplink) action).getUrl()));
        }
        if (action instanceof Action.OpenSprintUI) {
            PiiRedactor piiRedactor = PiiRedactor.INSTANCE;
            Action.OpenSprintUI openSprintUI = (Action.OpenSprintUI) action;
            Map<String, String> params = openSprintUI.getParams();
            String title = openSprintUI.getTitle();
            if (title == null) {
                title = "";
            }
            return piiRedactor.redact(MapsKt.plus(params, MapsKt.mapOf(TuplesKt.to("title", title))));
        }
        if (action instanceof Action.DispatchEvent) {
            return PiiRedactor.INSTANCE.redact(((Action.DispatchEvent) action).getPayload());
        }
        if (action instanceof Action.ShowToast) {
            return MapsKt.mapOf(TuplesKt.to("message", ((Action.ShowToast) action).getMessage()));
        }
        if (!(action instanceof Action.ShowDialog)) {
            return MapsKt.emptyMap();
        }
        Action.ShowDialog showDialog = (Action.ShowDialog) action;
        return MapsKt.mapOf(TuplesKt.to("title", showDialog.getTitle()), TuplesKt.to("message", showDialog.getMessage()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x002a  */
    public static final ActionLogEntry buildActionLogEntry(Action action, ActionResult actionResult, String str, String str2, long j10) {
        String str3;
        String str4;
        ActionOptions options;
        DelegateScope delegateScope;
        long jCurrentTimeMillis = j10 > 0 ? TimeUtils_androidKt.currentTimeMillis() - j10 : 0L;
        if ((actionResult instanceof ActionResult.Success) || (actionResult instanceof ActionResult.Value)) {
            if (actionHasOnSuccess(action)) {
                str3 = "onSuccess";
                str4 = str3;
            } else {
                str4 = null;
            }
        } else if ((actionResult instanceof ActionResult.Failure) && actionHasOnFailure(action)) {
            str3 = "onFailure";
            str4 = str3;
        } else {
            str4 = null;
        }
        long jCurrentTimeMillis2 = j10 > 0 ? j10 : TimeUtils_androidKt.currentTimeMillis();
        String simpleName = Reflection.getOrCreateKotlinClass(action.getClass()).getSimpleName();
        if (simpleName == null) {
            simpleName = SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN;
        }
        String str5 = simpleName;
        Map<String, String> mapActionParamsSummary = actionParamsSummary(action);
        boolean z10 = action instanceof Action.CustomSprintAction;
        Action.CustomSprintAction customSprintAction = z10 ? (Action.CustomSprintAction) action : null;
        String delegate = customSprintAction != null ? customSprintAction.getDelegate() : null;
        Action.CustomSprintAction customSprintAction2 = z10 ? (Action.CustomSprintAction) action : null;
        String method = customSprintAction2 != null ? customSprintAction2.getMethod() : null;
        Action.CustomSprintAction customSprintAction3 = z10 ? (Action.CustomSprintAction) action : null;
        String strName = (customSprintAction3 == null || (delegateScope = customSprintAction3.getDelegateScope()) == null) ? null : delegateScope.name();
        Action.GoBack goBack = action instanceof Action.GoBack ? (Action.GoBack) action : null;
        String string = (goBack == null || (options = goBack.getOptions()) == null) ? null : options.toString();
        Action.DispatchEvent dispatchEvent = action instanceof Action.DispatchEvent ? (Action.DispatchEvent) action : null;
        return new ActionLogEntry(jCurrentTimeMillis2, jCurrentTimeMillis, str2, str, str5, mapActionParamsSummary, delegate, method, strName, str4, string, dispatchEvent != null ? dispatchEvent.getEvent() : null, false, null, null, 0, 61440, null);
    }

    public static final Pair<StateProvider, ActionDispatcher> createDeeplinkParentContext(PlatformActionExecutor platformExecutor, QLaNltKD coroutineScope) {
        Intrinsics.checkNotNullParameter(platformExecutor, "platformExecutor");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        DefaultStateProvider defaultStateProvider = new DefaultStateProvider();
        ActionRegistryImpl actionRegistryImpl = new ActionRegistryImpl();
        ActionDispatcher actionDispatcher = new ActionDispatcher(actionRegistryImpl, defaultStateProvider, new DefaultTemplateResolver(null), coroutineScope, new Function1() { // from class: com.paytm.sprint.sdk.sdui.actions.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ActionExecutorKt.createDeeplinkParentContext$lambda$0((DialogState) obj);
            }
        }, null, null, null, 192, null);
        registerDefaultHandlers$default(actionRegistryImpl, platformExecutor, defaultStateProvider, actionDispatcher, null, null, null, null, 224, null);
        return TuplesKt.to(defaultStateProvider, actionDispatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createDeeplinkParentContext$lambda$0(DialogState it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }

    public static final boolean rawCustomSprintArgLikelyContainsBindPlaceholders(String raw) {
        char cCharAt;
        Intrinsics.checkNotNullParameter(raw, "raw");
        if (!StringsKt.contains$default((CharSequence) raw, '{', false, 2, (Object) null)) {
            return false;
        }
        String string = StringsKt.trim((CharSequence) raw).toString();
        if (StringsKt.startsWith$default((CharSequence) string, '{', false, 2, (Object) null) && string.length() > 1 && string.charAt(1) == '\"') {
            return false;
        }
        return (StringsKt.startsWith$default((CharSequence) string, '[', false, 2, (Object) null) && string.length() > 1 && ((cCharAt = string.charAt(1)) == '\t' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\"' || cCharAt == '-' || cCharAt == ']' || cCharAt == '{' || Character.isDigit(cCharAt))) ? false : true;
    }

    public static final void registerDefaultHandlers(ActionRegistry actionRegistry, PlatformActionExecutor executor, StateProvider stateProvider, ActionDispatcher actionDispatcher, Function5<? super String, ? super String, ? super String, ? super String, ? super Function1<? super Boolean, Unit>, Unit> function5, Function1<? super String, Unit> onRequestFocus, Function2<? super String, ? super String, Unit> onTriggerOnChange, Function2<? super Action.ScrollTo, ? super Continuation<? super Unit>, ? extends Object> onScrollTo) {
        Intrinsics.checkNotNullParameter(actionRegistry, "actionRegistry");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(stateProvider, "stateProvider");
        Intrinsics.checkNotNullParameter(actionDispatcher, "actionDispatcher");
        Intrinsics.checkNotNullParameter(onRequestFocus, "onRequestFocus");
        Intrinsics.checkNotNullParameter(onTriggerOnChange, "onTriggerOnChange");
        Intrinsics.checkNotNullParameter(onScrollTo, "onScrollTo");
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.Deeplink.class), new AnonymousClass4(executor, null));
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.GoBack.class), new AnonymousClass5(executor, null));
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.FinishHost.class), new AnonymousClass6(executor, null));
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.OpenSprintUI.class), new AnonymousClass7(executor, actionRegistry, null));
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.OpenSprintDeeplink.class), new AnonymousClass8(executor, actionRegistry, null));
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.OpenSprintDialog.class), new AnonymousClass9(executor, actionDispatcher, null));
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.OpenSprintBottomSheet.class), new AnonymousClass10(executor, actionDispatcher, null));
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.SetState.class), new AnonymousClass11(null));
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.RequestFocus.class), new AnonymousClass12(onRequestFocus, null));
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.TriggerOnChange.class), new AnonymousClass13(onTriggerOnChange, null));
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.ScrollTo.class), new AnonymousClass14(executor, onScrollTo, null));
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.ResetForm.class), new AnonymousClass15(stateProvider, null));
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.SubmitDialog.class), new AnonymousClass16(executor, null));
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.SubmitForm.class), new AnonymousClass17(executor, actionRegistry, null));
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.HttpRequest.class), new AnonymousClass18(executor, actionRegistry, null));
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.ShowToast.class), new AnonymousClass19(executor, null));
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.ShowDialog.class), new AnonymousClass20(function5, executor, actionRegistry, null));
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.Validate.class), new AnonymousClass21(null));
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.ValidateForm.class), new AnonymousClass22(actionRegistry, null));
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.Log.class), new AnonymousClass23(executor, null));
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.Delay.class), new AnonymousClass24(null));
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.Vibrate.class), new AnonymousClass25(executor, null));
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.CopyToClipboard.class), new AnonymousClass26(executor, null));
        actionRegistry.register(Reflection.getOrCreateKotlinClass(Action.CustomSprintAction.class), new AnonymousClass27(executor, actionRegistry, null));
    }

    public static /* synthetic */ void registerDefaultHandlers$default(ActionRegistry actionRegistry, PlatformActionExecutor platformActionExecutor, StateProvider stateProvider, ActionDispatcher actionDispatcher, Function5 function5, Function1 function1, Function2 function2, Function2 function3, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            function5 = null;
        }
        if ((i10 & 32) != 0) {
            function1 = new Function1() { // from class: com.paytm.sprint.sdk.sdui.actions.AAnYcst
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ActionExecutorKt.registerDefaultHandlers$lambda$1((String) obj2);
                }
            };
        }
        if ((i10 & 64) != 0) {
            function2 = new Function2() { // from class: com.paytm.sprint.sdk.sdui.actions.RFQ3AA8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ActionExecutorKt.registerDefaultHandlers$lambda$2((String) obj2, (String) obj3);
                }
            };
        }
        if ((i10 & 128) != 0) {
            function3 = new AnonymousClass3(null);
        }
        registerDefaultHandlers(actionRegistry, platformActionExecutor, stateProvider, actionDispatcher, function5, function1, function2, function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerDefaultHandlers$lambda$1(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerDefaultHandlers$lambda$2(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static final String resolveCustomSprintActionArgWithBinds(String raw, BindsValue bindsValue) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        return (bindsValue != null && rawCustomSprintArgLikelyContainsBindPlaceholders(raw)) ? bindsValue.resolveString(raw) : raw;
    }

    public static final void writeSetState(String key, Object obj, ActionContext context) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(context, "context");
        BindsValue bindsValue = context.getBindsValue();
        if (StringsKt.startsWith$default(key, BindsValue.LOCAL_PREFIX, false, 2, (Object) null)) {
            if ((bindsValue != null ? bindsValue.nearestInstanceScope() : null) != null) {
                bindsValue.setValue(key, obj);
                return;
            }
        }
        context.getStateProvider().setValue(key, obj);
    }
}
