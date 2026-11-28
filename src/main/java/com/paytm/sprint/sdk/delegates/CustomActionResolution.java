package com.paytm.sprint.sdk.delegates;

import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.platform.PlatformContext;
import com.paytm.sprint.sdk.sdui.actions.DelegateScope;
import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJV\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u0012H\u0086@¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/paytm/sprint/sdk/delegates/CustomActionResolution;", "", "<init>", "()V", "isMethodSupported", "", "delegateScope", "Lcom/paytm/sprint/sdk/sdui/actions/DelegateScope;", "bindsValue", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "delegateKey", "", "method", "execute", "Lcom/paytm/sprint/sdk/ResponseResult;", "platformContext", "Lcom/paytm/sprint/sdk/platform/PlatformContext;", "args", "", "(Lcom/paytm/sprint/sdk/sdui/actions/DelegateScope;Lcom/paytm/sprint/sdk/platform/PlatformContext;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomActionResolution {
    public static final int $stable = 0;
    public static final CustomActionResolution INSTANCE = new CustomActionResolution();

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

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.delegates.CustomActionResolution$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.delegates.CustomActionResolution", f = "CustomActionResolution.kt", i = {}, l = {40, 64}, m = "execute", n = {}, s = {})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CustomActionResolution.this.execute(null, null, null, null, null, null, this);
        }
    }

    private CustomActionResolution() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object execute(DelegateScope delegateScope, PlatformContext platformContext, BindsValue bindsValue, String str, String str2, Map<String, String> map, Continuation<? super ResponseResult<? extends Object>> continuation) {
        AnonymousClass1 anonymousClass1;
        BindsValue rootScope;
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
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass1.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objInvoke);
                int i12 = WhenMappings.$EnumSwitchMapping$0[delegateScope.ordinal()];
                if (i12 == 1) {
                    CustomActionRegistry customActionRegistry = CustomActionRegistry.INSTANCE;
                    anonymousClass1.label = 1;
                    Object objExecute = customActionRegistry.execute(platformContext, str, str2, map, anonymousClass1);
                    if (objExecute != coroutine_suspended) {
                        return objExecute;
                    }
                } else {
                    if (i12 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (bindsValue == null || (rootScope = bindsValue.getRootScope()) == null) {
                        return ResponseResult.INSTANCE.failure(new IllegalStateException("delegateScope=local requires a BindsValue context (screen root). Ensure SprintScreen passes defaultBindsValue or dispatch(..., bindsValue = ...)."));
                    }
                    SprintCustomActionables localCustomActionable = rootScope.getLocalCustomActionable(str);
                    if (localCustomActionable == null) {
                        return ResponseResult.INSTANCE.failure(new IllegalStateException("Local delegate not registered: '" + str + "'. Register via SprintScreen.localCustomActionables or BindsValue.setLocalCustomActionables."));
                    }
                    Function3<PlatformContext, Map<String, String>, Continuation<? super ResponseResult<? extends Object>>, Object> function3 = localCustomActionable.getMethodHandlers().get(str2);
                    if (function3 == null) {
                        return ResponseResult.INSTANCE.failure(new IllegalArgumentException("Method not supported: '" + str2 + "' on local delegate '" + str + "'. Available: " + localCustomActionable.getMethodHandlers().keySet()));
                    }
                    anonymousClass1.label = 2;
                    objInvoke = function3.invoke(platformContext, map, anonymousClass1);
                    if (objInvoke == coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            if (i11 == 1) {
                ResultKt.throwOnFailure(objInvoke);
                return objInvoke;
            }
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objInvoke);
            return (ResponseResult) objInvoke;
        } catch (Exception e10) {
            return ResponseResult.INSTANCE.failure(e10);
        }
    }

    public final boolean isMethodSupported(DelegateScope delegateScope, BindsValue bindsValue, String delegateKey, String method) {
        BindsValue rootScope;
        SprintCustomActionables localCustomActionable;
        Intrinsics.checkNotNullParameter(delegateScope, "delegateScope");
        Intrinsics.checkNotNullParameter(delegateKey, "delegateKey");
        Intrinsics.checkNotNullParameter(method, "method");
        int i10 = WhenMappings.$EnumSwitchMapping$0[delegateScope.ordinal()];
        if (i10 == 1) {
            return CustomActionRegistry.INSTANCE.isMethodSupported(delegateKey, method);
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        if (bindsValue == null || (rootScope = bindsValue.getRootScope()) == null || (localCustomActionable = rootScope.getLocalCustomActionable(delegateKey)) == null) {
            return false;
        }
        return localCustomActionable.getMethodHandlers().containsKey(method);
    }
}
