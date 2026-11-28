package com.paytm.sprint.sdk.delegates;

import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.platform.PlatformContext;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0006J\u0010\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u0006JD\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0014H\u0086@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00192\u0006\u0010\f\u001a\u00020\u0006J\u0006\u0010\u001a\u001a\u00020\tJ\u000e\u0010\u001b\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u0006J\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u0019R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/paytm/sprint/sdk/delegates/CustomActionRegistry;", "", "<init>", "()V", "actionables", "", "", "Lcom/paytm/sprint/sdk/delegates/SprintCustomActionables;", "register", "", "actionable", "unregister", "delegateKey", CJRConstants.KEY_ACTION_GET, "execute", "Lcom/paytm/sprint/sdk/ResponseResult;", "fragmentActivity", "Lcom/paytm/sprint/sdk/platform/PlatformContext;", "method", "args", "", "(Lcom/paytm/sprint/sdk/platform/PlatformContext;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isMethodSupported", "", "getSupportedMethods", "", "clear", "isRegistered", "getRegisteredKeys", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomActionRegistry {
    public static final CustomActionRegistry INSTANCE = new CustomActionRegistry();
    private static final Map<String, SprintCustomActionables> actionables = new LinkedHashMap();
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.delegates.CustomActionRegistry$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.delegates.CustomActionRegistry", f = "CustomActionRegistry.kt", i = {0}, l = {103}, m = "execute", n = {"method"}, s = {"L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CustomActionRegistry.this.execute(null, null, null, null, this);
        }
    }

    private CustomActionRegistry() {
    }

    public final void clear() {
        actionables.clear();
        SprintLogger.INSTANCE.d("CustomActionRegistry", "Cleared all registrations");
    }

    public final SprintCustomActionables get(String delegateKey) {
        Intrinsics.checkNotNullParameter(delegateKey, "delegateKey");
        return actionables.get(delegateKey);
    }

    public final Set<String> getRegisteredKeys() {
        return CollectionsKt.toSet(actionables.keySet());
    }

    public final Set<String> getSupportedMethods(String delegateKey) {
        Intrinsics.checkNotNullParameter(delegateKey, "delegateKey");
        SprintCustomActionables sprintCustomActionables = get(delegateKey);
        return sprintCustomActionables == null ? SetsKt.emptySet() : CollectionsKt.toSet(sprintCustomActionables.getMethodHandlers().keySet());
    }

    public final boolean isMethodSupported(String delegateKey, String method) {
        Intrinsics.checkNotNullParameter(delegateKey, "delegateKey");
        Intrinsics.checkNotNullParameter(method, "method");
        SprintCustomActionables sprintCustomActionables = get(delegateKey);
        if (sprintCustomActionables == null) {
            return false;
        }
        return sprintCustomActionables.getMethodHandlers().containsKey(method);
    }

    public final boolean isRegistered(String delegateKey) {
        Intrinsics.checkNotNullParameter(delegateKey, "delegateKey");
        return actionables.containsKey(delegateKey);
    }

    public final void register(SprintCustomActionables actionable) {
        Intrinsics.checkNotNullParameter(actionable, "actionable");
        actionables.put(actionable.getDelegateKey(), actionable);
        SprintLogger sprintLogger = SprintLogger.INSTANCE;
        SprintLogger.Level level = SprintLogger.Level.DEBUG;
        if (sprintLogger.isEnabled(level)) {
            sprintLogger.log(level, "CustomActionRegistry", "Registered actionable with key '" + actionable.getDelegateKey() + "'");
        }
    }

    public final void unregister(String delegateKey) {
        Intrinsics.checkNotNullParameter(delegateKey, "delegateKey");
        actionables.remove(delegateKey);
        SprintLogger sprintLogger = SprintLogger.INSTANCE;
        SprintLogger.Level level = SprintLogger.Level.DEBUG;
        if (sprintLogger.isEnabled(level)) {
            sprintLogger.log(level, "CustomActionRegistry", "Unregistered actionable with key '" + delegateKey + "'");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object execute(PlatformContext platformContext, String str, String str2, Map<String, String> map, Continuation<? super ResponseResult<? extends Object>> continuation) {
        AnonymousClass1 anonymousClass1;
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
        if (i11 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.DEBUG;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "CustomActionRegistry", "execute() called - delegate='" + str + "', method='" + str2 + "', args=" + map);
            }
            SprintCustomActionables sprintCustomActionables = get(str);
            if (sprintCustomActionables == null) {
                ResponseResult.Companion companion = ResponseResult.INSTANCE;
                Map<String, SprintCustomActionables> map2 = actionables;
                ResponseResult responseResultFailure = companion.failure(new IllegalStateException("Delegate not registered: " + str + ". Available keys: " + map2.keySet()));
                SprintLogger.Level level2 = SprintLogger.Level.WARN;
                if (sprintLogger.isEnabled(level2)) {
                    sprintLogger.log(level2, "CustomActionRegistry", "Delegate '" + str + "' not registered. Available keys: " + map2.keySet());
                }
                return responseResultFailure;
            }
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "CustomActionRegistry", tqdchUKWAvwgVj.SSeNTOXHCRCvh + Reflection.getOrCreateKotlinClass(sprintCustomActionables.getClass()).getSimpleName());
            }
            Function3<PlatformContext, Map<String, String>, Continuation<? super ResponseResult<? extends Object>>, Object> function3 = sprintCustomActionables.getMethodHandlers().get(str2);
            if (function3 == null) {
                ResponseResult responseResultFailure2 = ResponseResult.INSTANCE.failure(new IllegalArgumentException("Method not supported: " + str2 + " on " + str + ". Available methods: " + sprintCustomActionables.getMethodHandlers().keySet()));
                SprintLogger.Level level3 = SprintLogger.Level.WARN;
                if (sprintLogger.isEnabled(level3)) {
                    sprintLogger.log(level3, "CustomActionRegistry", "Method '" + str2 + "' not supported on '" + str + "'. Available: " + sprintCustomActionables.getMethodHandlers().keySet());
                }
                return responseResultFailure2;
            }
            anonymousClass1.L$0 = str2;
            anonymousClass1.label = 1;
            objInvoke = function3.invoke(platformContext, map, anonymousClass1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objInvoke);
        }
        ResponseResult responseResult = (ResponseResult) objInvoke;
        SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
        SprintLogger.Level level4 = SprintLogger.Level.DEBUG;
        if (sprintLogger2.isEnabled(level4)) {
            sprintLogger2.log(level4, "CustomActionRegistry", "Method '" + str2 + "' executed successfully, result: isSuccess=" + responseResult.isSuccess());
        }
        return responseResult;
    }
}
