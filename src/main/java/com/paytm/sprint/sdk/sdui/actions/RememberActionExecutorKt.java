package com.paytm.sprint.sdk.sdui.actions;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.O0DWnU;
import androidx.compose.runtime.UvR31Td;
import com.paytm.sprint.sdk.debug.ActionLogEntry;
import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aå\u0001\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00022\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\u00022:\b\u0002\u0010\u0011\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\f2&\b\u0002\u0010\u0014\u001a \b\u0001\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\f2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001aý\u0001\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00022\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\u00022:\b\u0002\u0010\u0011\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\f2&\b\u0002\u0010\u0014\u001a \b\u0001\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\f2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00152\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\n\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0019\u0010\u001d¨\u0006 ²\u0006\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "stateProvider", "Lkotlin/Function1;", "", "jqlResolver", "", "fragmentActivity", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "onActionHandler", "", "onRequestFocus", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "stateKey", "currentValue", "onTriggerOnChange", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ScrollTo;", "Lkotlin/coroutines/Continuation;", "onScrollTo", "Lkotlin/Function0;", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "defaultBindsValue", "Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "rememberActionExecutor", "(Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;II)Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "Lcom/paytm/sprint/sdk/debug/ActionLogEntry;", "actionTracer", "(Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/SFMiYa;II)Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "Lcom/paytm/sprint/sdk/sdui/actions/DialogState;", "pendingDialog", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RememberActionExecutorKt {
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility only")
    public static final /* synthetic */ ActionDispatcher rememberActionExecutor(StateProvider stateProvider, Function1 function1, Object obj, Function1 function2, Function1 function3, Function2 function4, Function2 function5, Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        Function0 function6;
        sFMiYa.rJCQt16(-712543895);
        if ((i11 & 1) != 0) {
            sFMiYa.rJCQt16(-183357403);
            Object objSgXstV = sFMiYa.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new DefaultStateProvider();
                sFMiYa.z3luKc(objSgXstV);
            }
            stateProvider = (DefaultStateProvider) objSgXstV;
            sFMiYa.uYRSwDm();
        }
        if ((i11 & 2) != 0) {
            function1 = null;
        }
        if ((i11 & 4) != 0) {
            obj = null;
        }
        Function1 function7 = (i11 & 8) != 0 ? null : function2;
        Function1 function8 = (i11 & 16) != 0 ? null : function3;
        Function2 function9 = (i11 & 32) != 0 ? null : function4;
        Function2 function10 = (i11 & 64) == 0 ? function5 : null;
        if ((i11 & 128) != 0) {
            sFMiYa.rJCQt16(-183344406);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: com.paytm.sprint.sdk.sdui.actions.RememberActionExecutorKt$rememberActionExecutor$2$1
                    @Override // kotlin.jvm.functions.Function0
                    public final Void invoke() {
                        return null;
                    }
                };
                sFMiYa.z3luKc(objSgXstV2);
            }
            sFMiYa.uYRSwDm();
            function6 = (Function0) objSgXstV2;
        } else {
            function6 = function0;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-712543895, i10, -1, "com.paytm.sprint.sdk.sdui.actions.rememberActionExecutor (RememberActionExecutor.kt:27)");
        }
        ActionDispatcher actionDispatcherRememberActionExecutor = rememberActionExecutor(stateProvider, function1, obj, function7, function8, function9, function10, function6, null, sFMiYa, (i10 & 14) | 100663296 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | (i10 & 29360128), 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return actionDispatcherRememberActionExecutor;
    }

    private static final DialogState rememberActionExecutor$lambda$11(FjjWA4N fjjWA4N) {
        return (DialogState) fjjWA4N.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberActionExecutor$lambda$15$lambda$14(FjjWA4N fjjWA4N, DialogState dialogState) {
        Intrinsics.checkNotNullParameter(dialogState, "dialogState");
        fjjWA4N.setValue(dialogState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberActionExecutor$lambda$19$lambda$16(FjjWA4N fjjWA4N, String title, String message, String confirmText, String str, Function1 onResult) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(confirmText, "confirmText");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        fjjWA4N.setValue(new DialogState(title, message, confirmText, str, onResult));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberActionExecutor$lambda$19$lambda$17(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberActionExecutor$lambda$19$lambda$18(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberActionExecutor$lambda$24$lambda$21$lambda$20(DialogState dialogState, FjjWA4N fjjWA4N) {
        fjjWA4N.setValue(null);
        dialogState.getOnResult().invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberActionExecutor$lambda$24$lambda$23$lambda$22(DialogState dialogState, FjjWA4N fjjWA4N) {
        fjjWA4N.setValue(null);
        dialogState.getOnResult().invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UvR31Td rememberActionExecutor$lambda$7$lambda$6(final PlatformActionExecutor platformActionExecutor, Object obj, O0DWnU DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        platformActionExecutor.setFragmentActivity(obj);
        return new UvR31Td() { // from class: com.paytm.sprint.sdk.sdui.actions.RememberActionExecutorKt$rememberActionExecutor$lambda$7$lambda$6$$inlined$onDispose$1
            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
                platformActionExecutor.setFragmentActivity(null);
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0238  */
    /* JADX WARN: Code duplicated, block: B:155:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:157:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:159:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:161:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:166:0x030c  */
    /* JADX WARN: Code duplicated, block: B:170:0x0332  */
    /* JADX WARN: Code duplicated, block: B:175:0x0355  */
    /* JADX WARN: Code duplicated, block: B:179:0x037c  */
    public static final ActionDispatcher rememberActionExecutor(StateProvider stateProvider, Function1<? super String, String> function1, Object obj, Function1<? super Action, Boolean> function2, Function1<? super String, Unit> function3, Function2<? super String, ? super String, Unit> function4, Function2<? super Action.ScrollTo, ? super Continuation<? super Unit>, ? extends Object> function5, Function0<BindsValue> function0, Function1<? super ActionLogEntry, Unit> function6, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        StateProvider stateProvider2;
        Function0<BindsValue> function7;
        StateProvider stateProvider3;
        boolean z10;
        boolean zMTWLV;
        Object objSgXstV;
        StateProvider stateProvider4;
        ActionDispatcher actionDispatcher;
        boolean zMTWLV2;
        Object objSgXstV2;
        final DialogState dialogStateRememberActionExecutor$lambda$11;
        boolean zMTWLV3;
        Object objSgXstV3;
        boolean zMTWLV4;
        Object objSgXstV4;
        sFMiYa.rJCQt16(378853302);
        if ((i11 & 1) != 0) {
            sFMiYa.rJCQt16(-183324635);
            Object objSgXstV5 = sFMiYa.sgXstV();
            if (objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV5 = new DefaultStateProvider();
                sFMiYa.z3luKc(objSgXstV5);
            }
            stateProvider2 = (DefaultStateProvider) objSgXstV5;
            sFMiYa.uYRSwDm();
        } else {
            stateProvider2 = stateProvider;
        }
        Function1<? super String, String> function8 = (i11 & 2) != 0 ? null : function1;
        final Object obj2 = (i11 & 4) != 0 ? null : obj;
        Function1<? super Action, Boolean> function9 = (i11 & 8) != 0 ? null : function2;
        Function1<? super String, Unit> function10 = (i11 & 16) != 0 ? null : function3;
        Function2<? super String, ? super String, Unit> function11 = (i11 & 32) != 0 ? null : function4;
        Function2<? super Action.ScrollTo, ? super Continuation<? super Unit>, ? extends Object> rememberActionExecutorKt$rememberActionExecutor$7$4 = (i11 & 64) != 0 ? null : function5;
        if ((i11 & 128) != 0) {
            sFMiYa.rJCQt16(-183311638);
            Object objSgXstV6 = sFMiYa.sgXstV();
            if (objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV6 = new Function0() { // from class: com.paytm.sprint.sdk.sdui.actions.RememberActionExecutorKt$rememberActionExecutor$4$1
                    @Override // kotlin.jvm.functions.Function0
                    public final Void invoke() {
                        return null;
                    }
                };
                sFMiYa.z3luKc(objSgXstV6);
            }
            function7 = (Function0) objSgXstV6;
            sFMiYa.uYRSwDm();
        } else {
            function7 = function0;
        }
        Function1<? super ActionLogEntry, Unit> function12 = (i11 & 256) != 0 ? null : function6;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(378853302, i10, -1, "com.paytm.sprint.sdk.sdui.actions.rememberActionExecutor (RememberActionExecutor.kt:55)");
        }
        sFMiYa.rJCQt16(-183305369);
        Object objSgXstV7 = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV7 == mY3jR.eszJ2B0a()) {
            objSgXstV7 = new PlatformActionExecutor();
            sFMiYa.z3luKc(objSgXstV7);
        }
        final PlatformActionExecutor platformActionExecutor = (PlatformActionExecutor) objSgXstV7;
        sFMiYa.uYRSwDm();
        Object fragmentActivityFromContext = PlatformContext_androidKt.getFragmentActivityFromContext(sFMiYa, 0);
        if (fragmentActivityFromContext != null) {
            obj2 = fragmentActivityFromContext;
        }
        sFMiYa.rJCQt16(-183300215);
        boolean zANB31q = sFMiYa.aNB31q(platformActionExecutor) | sFMiYa.aNB31q(obj2);
        Object objSgXstV8 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV8 == mY3jR.eszJ2B0a()) {
            objSgXstV8 = new Function1() { // from class: com.paytm.sprint.sdk.sdui.actions.IMpOqqn
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return RememberActionExecutorKt.rememberActionExecutor$lambda$7$lambda$6(platformActionExecutor, obj2, (O0DWnU) obj3);
                }
            };
            sFMiYa.z3luKc(objSgXstV8);
        }
        sFMiYa.uYRSwDm();
        CWlPQz9u.eLbhX59K(obj2, (Function1) objSgXstV8, sFMiYa, 0);
        sFMiYa.rJCQt16(-183295040);
        boolean z11 = (((i10 & 112) ^ 48) > 32 && sFMiYa.mTWLV(function8)) || (i10 & 48) == 32;
        Object objSgXstV9 = sFMiYa.sgXstV();
        if (z11 || objSgXstV9 == mY3jR.eszJ2B0a()) {
            objSgXstV9 = new DefaultTemplateResolver(function8);
            sFMiYa.z3luKc(objSgXstV9);
        }
        DefaultTemplateResolver defaultTemplateResolver = (DefaultTemplateResolver) objSgXstV9;
        sFMiYa.uYRSwDm();
        Object objSgXstV10 = sFMiYa.sgXstV();
        if (objSgXstV10 == mY3jR.eszJ2B0a()) {
            Object aliKj1I = new androidx.compose.runtime.AliKj1I(CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYa));
            sFMiYa.z3luKc(aliKj1I);
            objSgXstV10 = aliKj1I;
        }
        QLaNltKD qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV10).eszJ2B0a();
        sFMiYa.rJCQt16(-183290621);
        Object objSgXstV11 = sFMiYa.sgXstV();
        if (objSgXstV11 == mY3jR.eszJ2B0a()) {
            objSgXstV11 = new ActionRegistryImpl();
            sFMiYa.z3luKc(objSgXstV11);
        }
        ActionRegistryImpl actionRegistryImpl = (ActionRegistryImpl) objSgXstV11;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(-183288687);
        Object objSgXstV12 = sFMiYa.sgXstV();
        if (objSgXstV12 == mY3jR.eszJ2B0a()) {
            objSgXstV12 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
            sFMiYa.z3luKc(objSgXstV12);
        }
        final FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV12;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(-183286936);
        boolean zMTWLV5 = sFMiYa.mTWLV(actionRegistryImpl);
        Object objSgXstV13 = sFMiYa.sgXstV();
        if (zMTWLV5 || objSgXstV13 == mY3jR.eszJ2B0a()) {
            ActionRegistry.INSTANCE.setGlobalInstance(actionRegistryImpl);
            objSgXstV13 = Boolean.TRUE;
            sFMiYa.z3luKc(objSgXstV13);
        }
        ((Boolean) objSgXstV13).getClass();
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(-183282285);
        int i12 = (i10 & 14) ^ 6;
        if (i12 <= 4 || !sFMiYa.mTWLV(stateProvider2)) {
            stateProvider3 = stateProvider2;
            if ((i10 & 6) != 4) {
                z10 = false;
            }
            zMTWLV = z10 | sFMiYa.mTWLV(defaultTemplateResolver) | sFMiYa.mTWLV(qLaNltKDEszJ2B0a) | sFMiYa.mTWLV(actionRegistryImpl) | ((((i10 & 7168) ^ 3072) <= 2048 && sFMiYa.mTWLV(function9)) || (i10 & 3072) == 2048) | ((((29360128 & i10) ^ 12582912) <= 8388608 && sFMiYa.mTWLV(function7)) || (i10 & 12582912) == 8388608) | ((((234881024 & i10) ^ 100663296) <= 67108864 && sFMiYa.mTWLV(function12)) || (i10 & 100663296) == 67108864);
            objSgXstV = sFMiYa.sgXstV();
            if (!zMTWLV || objSgXstV == mY3jR.eszJ2B0a()) {
                StateProvider stateProvider5 = stateProvider3;
                objSgXstV = new ActionDispatcher(actionRegistryImpl, stateProvider5, defaultTemplateResolver, qLaNltKDEszJ2B0a, new Function1() { // from class: com.paytm.sprint.sdk.sdui.actions.PGzD6265
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return RememberActionExecutorKt.rememberActionExecutor$lambda$15$lambda$14(fjjWA4N, (DialogState) obj3);
                    }
                }, function9, function7, function12);
                stateProvider4 = stateProvider5;
                sFMiYa.z3luKc(objSgXstV);
            } else {
                stateProvider4 = stateProvider3;
            }
            actionDispatcher = (ActionDispatcher) objSgXstV;
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(-183264041);
            zMTWLV2 = sFMiYa.mTWLV(platformActionExecutor) | ((i12 <= 4 && sFMiYa.mTWLV(stateProvider4)) || (i10 & 6) == 4) | sFMiYa.mTWLV(actionRegistryImpl) | sFMiYa.mTWLV(actionDispatcher) | ((((57344 & i10) ^ 24576) <= 16384 && sFMiYa.mTWLV(function10)) || (i10 & 24576) == 16384) | ((((458752 & i10) ^ 196608) <= 131072 && sFMiYa.mTWLV(function11)) || (i10 & 196608) == 131072) | sFMiYa.mTWLV(rememberActionExecutorKt$rememberActionExecutor$7$4);
            objSgXstV2 = sFMiYa.sgXstV();
            if (!zMTWLV2 || objSgXstV2 == mY3jR.eszJ2B0a()) {
                Function5 function13 = new Function5() { // from class: com.paytm.sprint.sdk.sdui.actions.AliKj1I
                    @Override // kotlin.jvm.functions.Function5
                    public final Object invoke(Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
                        return RememberActionExecutorKt.rememberActionExecutor$lambda$19$lambda$16(fjjWA4N, (String) obj3, (String) obj4, (String) obj5, (String) obj6, (Function1) obj7);
                    }
                };
                if (function10 == null) {
                    function10 = new Function1() { // from class: com.paytm.sprint.sdk.sdui.actions.ItX6BnZf
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return RememberActionExecutorKt.rememberActionExecutor$lambda$19$lambda$17((String) obj3);
                        }
                    };
                }
                if (function11 == null) {
                    function11 = new Function2() { // from class: com.paytm.sprint.sdk.sdui.actions.GMtmhHQ
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            return RememberActionExecutorKt.rememberActionExecutor$lambda$19$lambda$18((String) obj3, (String) obj4);
                        }
                    };
                }
                if (rememberActionExecutorKt$rememberActionExecutor$7$4 == null) {
                    rememberActionExecutorKt$rememberActionExecutor$7$4 = new RememberActionExecutorKt$rememberActionExecutor$7$4(null);
                }
                ActionExecutorKt.registerDefaultHandlers(actionRegistryImpl, platformActionExecutor, stateProvider4, actionDispatcher, function13, function10, function11, rememberActionExecutorKt$rememberActionExecutor$7$4);
                actionDispatcher = actionDispatcher;
                objSgXstV2 = Boolean.TRUE;
                sFMiYa.z3luKc(objSgXstV2);
            }
            ((Boolean) objSgXstV2).getClass();
            sFMiYa.uYRSwDm();
            dialogStateRememberActionExecutor$lambda$11 = rememberActionExecutor$lambda$11(fjjWA4N);
            if (dialogStateRememberActionExecutor$lambda$11 != null) {
                String title = dialogStateRememberActionExecutor$lambda$11.getTitle();
                String message = dialogStateRememberActionExecutor$lambda$11.getMessage();
                String confirmText = dialogStateRememberActionExecutor$lambda$11.getConfirmText();
                String cancelText = dialogStateRememberActionExecutor$lambda$11.getCancelText();
                sFMiYa.rJCQt16(914357179);
                zMTWLV3 = sFMiYa.mTWLV(dialogStateRememberActionExecutor$lambda$11);
                objSgXstV3 = sFMiYa.sgXstV();
                if (!zMTWLV3 || objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.sprint.sdk.sdui.actions.ZKBAd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RememberActionExecutorKt.rememberActionExecutor$lambda$24$lambda$21$lambda$20(dialogStateRememberActionExecutor$lambda$11, fjjWA4N);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV3);
                }
                Function0 function14 = (Function0) objSgXstV3;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(914360892);
                zMTWLV4 = sFMiYa.mTWLV(dialogStateRememberActionExecutor$lambda$11);
                objSgXstV4 = sFMiYa.sgXstV();
                if (!zMTWLV4 || objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function0() { // from class: com.paytm.sprint.sdk.sdui.actions.EY5bX
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RememberActionExecutorKt.rememberActionExecutor$lambda$24$lambda$23$lambda$22(dialogStateRememberActionExecutor$lambda$11, fjjWA4N);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV4);
                }
                sFMiYa.uYRSwDm();
                ActionExecutor_androidKt.PlatformAlertDialog(title, message, confirmText, cancelText, function14, (Function0) objSgXstV4, sFMiYa, 0);
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return actionDispatcher;
        }
        stateProvider3 = stateProvider2;
        z10 = true;
        zMTWLV = z10 | sFMiYa.mTWLV(defaultTemplateResolver) | sFMiYa.mTWLV(qLaNltKDEszJ2B0a) | sFMiYa.mTWLV(actionRegistryImpl) | ((((i10 & 7168) ^ 3072) <= 2048 && sFMiYa.mTWLV(function9)) || (i10 & 3072) == 2048) | ((((29360128 & i10) ^ 12582912) <= 8388608 && sFMiYa.mTWLV(function7)) || (i10 & 12582912) == 8388608) | ((((234881024 & i10) ^ 100663296) <= 67108864 && sFMiYa.mTWLV(function12)) || (i10 & 100663296) == 67108864);
        objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV) {
            StateProvider stateProvider6 = stateProvider3;
            objSgXstV = new ActionDispatcher(actionRegistryImpl, stateProvider6, defaultTemplateResolver, qLaNltKDEszJ2B0a, new Function1() { // from class: com.paytm.sprint.sdk.sdui.actions.PGzD6265
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return RememberActionExecutorKt.rememberActionExecutor$lambda$15$lambda$14(fjjWA4N, (DialogState) obj3);
                }
            }, function9, function7, function12);
            stateProvider4 = stateProvider6;
            sFMiYa.z3luKc(objSgXstV);
        } else {
            StateProvider stateProvider7 = stateProvider3;
            objSgXstV = new ActionDispatcher(actionRegistryImpl, stateProvider7, defaultTemplateResolver, qLaNltKDEszJ2B0a, new Function1() { // from class: com.paytm.sprint.sdk.sdui.actions.PGzD6265
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return RememberActionExecutorKt.rememberActionExecutor$lambda$15$lambda$14(fjjWA4N, (DialogState) obj3);
                }
            }, function9, function7, function12);
            stateProvider4 = stateProvider7;
            sFMiYa.z3luKc(objSgXstV);
        }
        actionDispatcher = (ActionDispatcher) objSgXstV;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(-183264041);
        zMTWLV2 = sFMiYa.mTWLV(platformActionExecutor) | ((i12 <= 4 && sFMiYa.mTWLV(stateProvider4)) || (i10 & 6) == 4) | sFMiYa.mTWLV(actionRegistryImpl) | sFMiYa.mTWLV(actionDispatcher) | ((((57344 & i10) ^ 24576) <= 16384 && sFMiYa.mTWLV(function10)) || (i10 & 24576) == 16384) | ((((458752 & i10) ^ 196608) <= 131072 && sFMiYa.mTWLV(function11)) || (i10 & 196608) == 131072) | sFMiYa.mTWLV(rememberActionExecutorKt$rememberActionExecutor$7$4);
        objSgXstV2 = sFMiYa.sgXstV();
        if (!zMTWLV2) {
            Function5 function15 = new Function5() { // from class: com.paytm.sprint.sdk.sdui.actions.AliKj1I
                @Override // kotlin.jvm.functions.Function5
                public final Object invoke(Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
                    return RememberActionExecutorKt.rememberActionExecutor$lambda$19$lambda$16(fjjWA4N, (String) obj3, (String) obj4, (String) obj5, (String) obj6, (Function1) obj7);
                }
            };
            if (function10 == null) {
                function10 = new Function1() { // from class: com.paytm.sprint.sdk.sdui.actions.ItX6BnZf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return RememberActionExecutorKt.rememberActionExecutor$lambda$19$lambda$17((String) obj3);
                    }
                };
            }
            if (function11 == null) {
                function11 = new Function2() { // from class: com.paytm.sprint.sdk.sdui.actions.GMtmhHQ
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return RememberActionExecutorKt.rememberActionExecutor$lambda$19$lambda$18((String) obj3, (String) obj4);
                    }
                };
            }
            if (rememberActionExecutorKt$rememberActionExecutor$7$4 == null) {
                rememberActionExecutorKt$rememberActionExecutor$7$4 = new RememberActionExecutorKt$rememberActionExecutor$7$4(null);
            }
            ActionExecutorKt.registerDefaultHandlers(actionRegistryImpl, platformActionExecutor, stateProvider4, actionDispatcher, function15, function10, function11, rememberActionExecutorKt$rememberActionExecutor$7$4);
            actionDispatcher = actionDispatcher;
            objSgXstV2 = Boolean.TRUE;
            sFMiYa.z3luKc(objSgXstV2);
        } else {
            Function5 function16 = new Function5() { // from class: com.paytm.sprint.sdk.sdui.actions.AliKj1I
                @Override // kotlin.jvm.functions.Function5
                public final Object invoke(Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
                    return RememberActionExecutorKt.rememberActionExecutor$lambda$19$lambda$16(fjjWA4N, (String) obj3, (String) obj4, (String) obj5, (String) obj6, (Function1) obj7);
                }
            };
            if (function10 == null) {
                function10 = new Function1() { // from class: com.paytm.sprint.sdk.sdui.actions.ItX6BnZf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return RememberActionExecutorKt.rememberActionExecutor$lambda$19$lambda$17((String) obj3);
                    }
                };
            }
            if (function11 == null) {
                function11 = new Function2() { // from class: com.paytm.sprint.sdk.sdui.actions.GMtmhHQ
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return RememberActionExecutorKt.rememberActionExecutor$lambda$19$lambda$18((String) obj3, (String) obj4);
                    }
                };
            }
            if (rememberActionExecutorKt$rememberActionExecutor$7$4 == null) {
                rememberActionExecutorKt$rememberActionExecutor$7$4 = new RememberActionExecutorKt$rememberActionExecutor$7$4(null);
            }
            ActionExecutorKt.registerDefaultHandlers(actionRegistryImpl, platformActionExecutor, stateProvider4, actionDispatcher, function16, function10, function11, rememberActionExecutorKt$rememberActionExecutor$7$4);
            actionDispatcher = actionDispatcher;
            objSgXstV2 = Boolean.TRUE;
            sFMiYa.z3luKc(objSgXstV2);
        }
        ((Boolean) objSgXstV2).getClass();
        sFMiYa.uYRSwDm();
        dialogStateRememberActionExecutor$lambda$11 = rememberActionExecutor$lambda$11(fjjWA4N);
        if (dialogStateRememberActionExecutor$lambda$11 != null) {
            String title2 = dialogStateRememberActionExecutor$lambda$11.getTitle();
            String message2 = dialogStateRememberActionExecutor$lambda$11.getMessage();
            String confirmText2 = dialogStateRememberActionExecutor$lambda$11.getConfirmText();
            String cancelText2 = dialogStateRememberActionExecutor$lambda$11.getCancelText();
            sFMiYa.rJCQt16(914357179);
            zMTWLV3 = sFMiYa.mTWLV(dialogStateRememberActionExecutor$lambda$11);
            objSgXstV3 = sFMiYa.sgXstV();
            if (!zMTWLV3) {
                objSgXstV3 = new Function0() { // from class: com.paytm.sprint.sdk.sdui.actions.ZKBAd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RememberActionExecutorKt.rememberActionExecutor$lambda$24$lambda$21$lambda$20(dialogStateRememberActionExecutor$lambda$11, fjjWA4N);
                    }
                };
                sFMiYa.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new Function0() { // from class: com.paytm.sprint.sdk.sdui.actions.ZKBAd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RememberActionExecutorKt.rememberActionExecutor$lambda$24$lambda$21$lambda$20(dialogStateRememberActionExecutor$lambda$11, fjjWA4N);
                    }
                };
                sFMiYa.z3luKc(objSgXstV3);
            }
            Function0 function17 = (Function0) objSgXstV3;
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(914360892);
            zMTWLV4 = sFMiYa.mTWLV(dialogStateRememberActionExecutor$lambda$11);
            objSgXstV4 = sFMiYa.sgXstV();
            if (!zMTWLV4) {
                objSgXstV4 = new Function0() { // from class: com.paytm.sprint.sdk.sdui.actions.EY5bX
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RememberActionExecutorKt.rememberActionExecutor$lambda$24$lambda$23$lambda$22(dialogStateRememberActionExecutor$lambda$11, fjjWA4N);
                    }
                };
                sFMiYa.z3luKc(objSgXstV4);
            } else {
                objSgXstV4 = new Function0() { // from class: com.paytm.sprint.sdk.sdui.actions.EY5bX
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RememberActionExecutorKt.rememberActionExecutor$lambda$24$lambda$23$lambda$22(dialogStateRememberActionExecutor$lambda$11, fjjWA4N);
                    }
                };
                sFMiYa.z3luKc(objSgXstV4);
            }
            sFMiYa.uYRSwDm();
            ActionExecutor_androidKt.PlatformAlertDialog(title2, message2, confirmText2, cancelText2, function17, (Function0) objSgXstV4, sFMiYa, 0);
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return actionDispatcher;
    }
}
