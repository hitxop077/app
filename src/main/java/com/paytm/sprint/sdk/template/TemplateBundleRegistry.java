package com.paytm.sprint.sdk.template;

import Z1.RXa.UMYqOM;
import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.cache.CacheDataManager;
import com.paytm.sprint.sdk.cache.CacheDataResponse;
import com.paytm.sprint.sdk.cache.CacheRequest;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.network.NetworkManager;
import com.paytm.sprint.sdk.network.NetworkResponse;
import easypay.manager.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.client.internal.SFContainerImpl;
import p349lb.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010#\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0000¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b'\u0010(J\u001b\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00070)2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b*\u0010+J$\u0010,\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0019H\u0086@¢\u0006\u0004\b,\u0010-J\u0018\u0010/\u001a\u00020.2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b/\u00100J\u001c\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020.01H\u0086@¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b4\u00105J\u000f\u00108\u001a\u00020\u001cH\u0000¢\u0006\u0004\b7\u0010\u0003R \u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001f098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R&\u0010<\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R \u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006A"}, d2 = {"Lcom/paytm/sprint/sdk/template/TemplateBundleRegistry;", "", "<init>", "()V", "", "name", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lcom/paytm/sprint/sdk/template/LoadState;", "flow", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/ItX6BnZf;", "Llb/MY3jR;", "lockFor", "(Ljava/lang/String;)Llb/MY3jR;", "Lcom/paytm/sprint/sdk/template/BundleSource;", "source", "", "timeoutMs", "loadWithRetry", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/template/BundleSource;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadAndParse", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/template/BundleSource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "url", "fetchNetworkBody", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/sprint/sdk/template/BundleSource$Network;", "", "actualVersion", "expectedVersion", "", "maybeBackgroundRefresh", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/template/BundleSource$Network;Ljava/lang/Integer;Ljava/lang/Integer;)V", "Lcom/paytm/sprint/sdk/template/BundleConfig;", "config", "declare$sprint_sdk_release", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/template/BundleConfig;)V", "declare", "", "isNetwork", "(Ljava/lang/String;)Z", "peek", "(Ljava/lang/String;)Lcom/paytm/sprint/sdk/template/LoadState;", "Lkotlinx/coroutines/flow/CWlPQz9u;", "observe", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/CWlPQz9u;", "ensureLoaded", "(Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/sprint/sdk/template/RefreshResult;", SFContainerImpl.REFRESH_TAG, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "refreshAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear$sprint_sdk_release", "(Ljava/lang/String;)V", "clear", "clearAll$sprint_sdk_release", "clearAll", "", "configs", "Ljava/util/Map;", "states", "locks", "Lkotlinx/coroutines/QLaNltKD;", "backgroundScope", "Lkotlinx/coroutines/QLaNltKD;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TemplateBundleRegistry {
    public static final TemplateBundleRegistry INSTANCE = new TemplateBundleRegistry();
    private static final Map<String, BundleConfig> configs = new LinkedHashMap();
    private static final Map<String, ItX6BnZf> states = new LinkedHashMap();
    private static final Map<String, p349lb.MY3jR> locks = new LinkedHashMap();
    private static final QLaNltKD backgroundScope = YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(Q5YIo.eszJ2B0a()));
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.template.TemplateBundleRegistry$ensureLoaded$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.template.TemplateBundleRegistry", f = "TemplateBundleRegistry.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {350, Constants.ACTION_NB_PREVIOUS_BTN_CLICKED}, m = "ensureLoaded", n = {"name", "expectedVersion", "source", "$this$withLock_u24default$iv", "timeoutMs", "name", "expectedVersion", "source", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TemplateBundleRegistry.this.ensureLoaded(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.template.TemplateBundleRegistry$fetchNetworkBody$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.template.TemplateBundleRegistry", f = "TemplateBundleRegistry.kt", i = {0, 0, 0, 0, 1, 1, 1, 2}, l = {286, 293, 308}, m = "fetchNetworkBody", n = {"this", "name", "url", "req", "this", "name", "req", ScanNPayPaymentsConstants.BODY}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$0"})
    public static final class C25401 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C25401(Continuation<? super C25401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TemplateBundleRegistry.this.fetchNetworkBody(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.template.TemplateBundleRegistry$loadAndParse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.template.TemplateBundleRegistry", f = "TemplateBundleRegistry.kt", i = {}, l = {270, 274, 276}, m = "loadAndParse", n = {}, s = {})
    public static final class C25411 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C25411(Continuation<? super C25411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TemplateBundleRegistry.this.loadAndParse(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.template.TemplateBundleRegistry$loadWithRetry$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.template.TemplateBundleRegistry", f = "TemplateBundleRegistry.kt", i = {0, 0, 0, 0, 0}, l = {244}, m = "loadWithRetry", n = {"name", "source", "maxAttempts", "perAttemptMs", "attempt"}, s = {"L$0", "L$1", "I$0", "J$0", "I$1"})
    public static final class C25421 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C25421(Continuation<? super C25421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TemplateBundleRegistry.this.loadWithRetry(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.template.TemplateBundleRegistry$maybeBackgroundRefresh$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.template.TemplateBundleRegistry$maybeBackgroundRefresh$2", f = "TemplateBundleRegistry.kt", i = {0, 0, 1}, l = {327, 329}, m = "invokeSuspend", n = {"$this$launch", "req", "netRes"}, s = {"L$0", "L$1", "L$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $name;
        final /* synthetic */ BundleSource.Network $source;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(BundleSource.Network network, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$source = network;
            this.$name = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$source, this.$name, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:46:0x00ee A[Catch: all -> 0x011b, TryCatch #3 {all -> 0x011b, blocks: (B:44:0x00e2, B:46:0x00ee, B:43:0x00d9, B:25:0x007d, B:27:0x0083, B:31:0x0098, B:49:0x011e, B:51:0x012a, B:21:0x0075), top: B:66:0x0075 }] */
        /* JADX WARN: Code duplicated, block: B:51:0x012a A[Catch: all -> 0x011b, TRY_LEAVE, TryCatch #3 {all -> 0x011b, blocks: (B:44:0x00e2, B:46:0x00ee, B:43:0x00d9, B:25:0x007d, B:27:0x0083, B:31:0x0098, B:49:0x011e, B:51:0x012a, B:21:0x0075), top: B:66:0x0075 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x014e  */
        /* JADX WARN: Instruction removed from duplicated block: B:46:0x00ee, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:51:0x012a, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:57:0x014e, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AnonymousClass2 anonymousClass2;
            Throwable th2;
            CacheRequest cacheRequest;
            SprintLogger sprintLogger;
            String str;
            SprintLogger.Level level;
            ResponseResult responseResult;
            SprintLogger sprintLogger2;
            String str2;
            SprintLogger.Level level2;
            int statusCode;
            ResponseResult responseResult2;
            Throwable th3;
            SprintLogger sprintLogger3;
            String str3;
            SprintLogger.Level level3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    cacheRequest = (CacheRequest) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        anonymousClass2 = this;
                        responseResult = (ResponseResult) obj;
                        if (!(responseResult instanceof ResponseResult.Success) && 200 <= (statusCode = ((NetworkResponse) ((ResponseResult.Success) responseResult).getData()).getStatusCode()) && statusCode < 300 && ((NetworkResponse) ((ResponseResult.Success) responseResult).getData()).getBody().length() > 0) {
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                CacheDataManager cacheDataManager = CacheDataManager.INSTANCE;
                                String body = ((NetworkResponse) ((ResponseResult.Success) responseResult).getData()).getBody();
                                anonymousClass2.L$0 = responseResult;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.label = 2;
                                Object objUpdateCache = cacheDataManager.updateCache(cacheRequest, body, this);
                                if (objUpdateCache != coroutine_suspended) {
                                    responseResult2 = responseResult;
                                    obj = objUpdateCache;
                                }
                                return coroutine_suspended;
                            } catch (Throwable th4) {
                                th = th4;
                                responseResult2 = responseResult;
                                th3 = th;
                                Result.Companion companion2 = Result.INSTANCE;
                                Result.m429constructorimpl(ResultKt.createFailure(th3));
                                sprintLogger3 = SprintLogger.INSTANCE;
                                str3 = anonymousClass2.$name;
                                level3 = SprintLogger.Level.DEBUG;
                                if (sprintLogger3.isEnabled(level3)) {
                                    sprintLogger3.log(level3, "TemplateBundleRegistry", str3 + ": background refresh cached " + ((NetworkResponse) ((ResponseResult.Success) responseResult2).getData()).getBody().length() + " bytes for next launch");
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        sprintLogger2 = SprintLogger.INSTANCE;
                        str2 = anonymousClass2.$name;
                        level2 = SprintLogger.Level.DEBUG;
                        if (sprintLogger2.isEnabled(level2)) {
                            sprintLogger2.log(level2, "TemplateBundleRegistry", str2 + ": background refresh did not produce a cacheable body");
                        }
                    } catch (Throwable th5) {
                        th2 = th5;
                        anonymousClass2 = this;
                        sprintLogger = SprintLogger.INSTANCE;
                        str = anonymousClass2.$name;
                        level = SprintLogger.Level.ERROR;
                        if (sprintLogger.isEnabled(level)) {
                            sprintLogger.log(level, "TemplateBundleRegistry", str + ": background refresh failed: " + Reflection.getOrCreateKotlinClass(th2.getClass()).getSimpleName() + ": " + th2.getMessage());
                        }
                    }
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    responseResult2 = (ResponseResult) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        anonymousClass2 = this;
                    } catch (Throwable th6) {
                        th3 = th6;
                        anonymousClass2 = this;
                        Result.Companion companion3 = Result.INSTANCE;
                        Result.m429constructorimpl(ResultKt.createFailure(th3));
                    }
                }
                try {
                    Result.m429constructorimpl((ResponseResult) obj);
                } catch (Throwable th7) {
                    th = th7;
                    th3 = th;
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m429constructorimpl(ResultKt.createFailure(th3));
                }
                sprintLogger3 = SprintLogger.INSTANCE;
                str3 = anonymousClass2.$name;
                level3 = SprintLogger.Level.DEBUG;
                if (sprintLogger3.isEnabled(level3)) {
                    sprintLogger3.log(level3, "TemplateBundleRegistry", str3 + ": background refresh cached " + ((NetworkResponse) ((ResponseResult.Success) responseResult2).getData()).getBody().length() + " bytes for next launch");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                try {
                    CacheRequest cacheRequest2 = new CacheRequest(this.$source.getUrl(), "bundle:" + this.$name, null, 4, null);
                    NetworkManager networkManager = NetworkManager.INSTANCE;
                    String url = this.$source.getUrl();
                    this.L$0 = qLaNltKD;
                    this.L$1 = cacheRequest2;
                    this.label = 1;
                    anonymousClass2 = this;
                    try {
                        obj = NetworkManager.get$default(networkManager, url, null, null, anonymousClass2, 6, null);
                        if (obj != coroutine_suspended) {
                            cacheRequest = cacheRequest2;
                            responseResult = (ResponseResult) obj;
                            if (!(responseResult instanceof ResponseResult.Success)) {
                            }
                            sprintLogger2 = SprintLogger.INSTANCE;
                            str2 = anonymousClass2.$name;
                            level2 = SprintLogger.Level.DEBUG;
                            if (sprintLogger2.isEnabled(level2)) {
                                sprintLogger2.log(level2, "TemplateBundleRegistry", str2 + ": background refresh did not produce a cacheable body");
                            }
                        }
                        return coroutine_suspended;
                    } catch (Throwable th8) {
                        th = th8;
                        th2 = th;
                        sprintLogger = SprintLogger.INSTANCE;
                        str = anonymousClass2.$name;
                        level = SprintLogger.Level.ERROR;
                        if (sprintLogger.isEnabled(level)) {
                            sprintLogger.log(level, "TemplateBundleRegistry", str + ": background refresh failed: " + Reflection.getOrCreateKotlinClass(th2.getClass()).getSimpleName() + ": " + th2.getMessage());
                        }
                    }
                } catch (Throwable th9) {
                    th = th9;
                    anonymousClass2 = this;
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.template.TemplateBundleRegistry$refresh$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.template.TemplateBundleRegistry", f = "TemplateBundleRegistry.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3}, l = {346, 183, 195, 197}, m = SFContainerImpl.REFRESH_TAG, n = {"name", "source", "$this$withLock_u24default$iv", "name", "$this$withLock_u24default$iv", "req", "name", "$this$withLock_u24default$iv", "req", ScanNPayPaymentsConstants.BODY, "name", "$this$withLock_u24default$iv", "parsed", "previous"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    public static final class C25431 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C25431(Continuation<? super C25431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TemplateBundleRegistry.this.refresh(null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.template.TemplateBundleRegistry$refreshAll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.template.TemplateBundleRegistry", f = "TemplateBundleRegistry.kt", i = {0}, l = {217}, m = "refreshAll", n = {"result$iv"}, s = {"L$0"})
    public static final class C25441 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C25441(Continuation<? super C25441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TemplateBundleRegistry.this.refreshAll(this);
        }
    }

    private TemplateBundleRegistry() {
    }

    public static /* synthetic */ Object ensureLoaded$default(TemplateBundleRegistry templateBundleRegistry, String str, Integer num, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            num = null;
        }
        return templateBundleRegistry.ensureLoaded(str, num, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00da  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:63:0x0128  */
    /* JADX WARN: Code duplicated, block: B:67:0x0154  */
    /* JADX WARN: Code duplicated, block: B:70:0x015d  */
    /* JADX WARN: Code duplicated, block: B:72:0x016d  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:90:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:94:0x020b  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x0128, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:92:0x01e0, please report this as an issue */
    public final Object fetchNetworkBody(String str, String str2, Continuation<? super String> continuation) {
        C25401 c25401;
        CacheRequest cacheRequest;
        String str3;
        TemplateBundleRegistry templateBundleRegistry;
        Object objM429constructorimpl;
        String str4;
        CacheRequest cacheRequest2;
        ResponseResult responseResult;
        String jsonBody;
        SprintLogger sprintLogger;
        SprintLogger.Level level;
        String str5;
        CacheDataResponse cacheDataResponse;
        ResponseResult responseResult2;
        NetworkResponse networkResponse;
        int statusCode;
        String str6;
        String str7 = str;
        if (continuation instanceof C25401) {
            c25401 = (C25401) continuation;
            int i10 = c25401.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25401.label = i10 - Integer.MIN_VALUE;
            } else {
                c25401 = new C25401(continuation);
            }
        } else {
            c25401 = new C25401(continuation);
        }
        C25401 c25402 = c25401;
        Object objFetch = c25402.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c25402.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objFetch);
            cacheRequest = new CacheRequest(str2, "bundle:" + str7, null, 4, null);
            try {
                Result.Companion companion = Result.INSTANCE;
                CacheDataManager cacheDataManager = CacheDataManager.INSTANCE;
                c25402.L$0 = this;
                c25402.L$1 = str7;
                str3 = str2;
                try {
                    c25402.L$2 = str3;
                    c25402.L$3 = cacheRequest;
                    c25402.label = 1;
                    objFetch = cacheDataManager.fetch(cacheRequest, c25402);
                    if (objFetch != coroutine_suspended) {
                        templateBundleRegistry = this;
                        objM429constructorimpl = Result.m429constructorimpl((ResponseResult) objFetch);
                        CacheRequest cacheRequest3 = cacheRequest;
                        str4 = str7;
                        cacheRequest2 = cacheRequest3;
                        if (Result.m435isFailureimpl(objM429constructorimpl)) {
                            objM429constructorimpl = null;
                        }
                        responseResult = (ResponseResult) objM429constructorimpl;
                        if (responseResult != null) {
                            jsonBody = null;
                        } else {
                            jsonBody = null;
                        }
                        if (jsonBody == null) {
                        }
                        sprintLogger = SprintLogger.INSTANCE;
                        level = SprintLogger.Level.DEBUG;
                        if (sprintLogger.isEnabled(level)) {
                            sprintLogger.log(level, "TemplateBundleRegistry", str4 + ": cache miss; calling NetworkManager.get");
                        }
                        NetworkManager networkManager = NetworkManager.INSTANCE;
                        c25402.L$0 = templateBundleRegistry;
                        c25402.L$1 = str4;
                        c25402.L$2 = cacheRequest2;
                        c25402.L$3 = null;
                        c25402.label = 2;
                        objFetch = NetworkManager.get$default(networkManager, str3, null, null, c25402, 6, null);
                        if (objFetch != coroutine_suspended) {
                            str5 = str4;
                            responseResult2 = (ResponseResult) objFetch;
                            if (!(responseResult2 instanceof ResponseResult.Success)) {
                                networkResponse = (NetworkResponse) ((ResponseResult.Success) responseResult2).getData();
                                statusCode = networkResponse.getStatusCode();
                                if (200 <= statusCode) {
                                }
                                throw new IllegalStateException("Bundle '" + str5 + "' network fetch HTTP " + networkResponse.getStatusCode());
                            }
                            if (!(responseResult2 instanceof ResponseResult.Failure)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            ResponseResult.Failure failure = (ResponseResult.Failure) responseResult2;
                            throw new IllegalStateException("Bundle '" + str5 + "' network fetch failed: " + failure.getError().getMessage(), failure.getError());
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    templateBundleRegistry = this;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th));
                    CacheRequest cacheRequest4 = cacheRequest;
                    str4 = str7;
                    cacheRequest2 = cacheRequest4;
                    if (Result.m435isFailureimpl(objM429constructorimpl)) {
                        objM429constructorimpl = null;
                    }
                    responseResult = (ResponseResult) objM429constructorimpl;
                    if (responseResult != null) {
                        jsonBody = null;
                    } else {
                        jsonBody = null;
                    }
                    if (jsonBody == null) {
                    }
                    sprintLogger = SprintLogger.INSTANCE;
                    level = SprintLogger.Level.DEBUG;
                    if (sprintLogger.isEnabled(level)) {
                        sprintLogger.log(level, "TemplateBundleRegistry", str4 + ": cache miss; calling NetworkManager.get");
                    }
                    NetworkManager networkManager2 = NetworkManager.INSTANCE;
                    c25402.L$0 = templateBundleRegistry;
                    c25402.L$1 = str4;
                    c25402.L$2 = cacheRequest2;
                    c25402.L$3 = null;
                    c25402.label = 2;
                    objFetch = NetworkManager.get$default(networkManager2, str3, null, null, c25402, 6, null);
                    if (objFetch != coroutine_suspended) {
                        str5 = str4;
                        responseResult2 = (ResponseResult) objFetch;
                        if (!(responseResult2 instanceof ResponseResult.Success)) {
                            networkResponse = (NetworkResponse) ((ResponseResult.Success) responseResult2).getData();
                            statusCode = networkResponse.getStatusCode();
                            if (200 <= statusCode) {
                            }
                            throw new IllegalStateException("Bundle '" + str5 + "' network fetch HTTP " + networkResponse.getStatusCode());
                        }
                        if (!(responseResult2 instanceof ResponseResult.Failure)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ResponseResult.Failure failure2 = (ResponseResult.Failure) responseResult2;
                        throw new IllegalStateException("Bundle '" + str5 + "' network fetch failed: " + failure2.getError().getMessage(), failure2.getError());
                    }
                    return coroutine_suspended;
                }
            } catch (Throwable th3) {
                th = th3;
                str3 = str2;
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            CacheRequest cacheRequest5 = (CacheRequest) c25402.L$3;
            String str8 = (String) c25402.L$2;
            String str9 = (String) c25402.L$1;
            templateBundleRegistry = (TemplateBundleRegistry) c25402.L$0;
            try {
                ResultKt.throwOnFailure(objFetch);
                cacheRequest = cacheRequest5;
                str3 = str8;
                str7 = str9;
                try {
                    objM429constructorimpl = Result.m429constructorimpl((ResponseResult) objFetch);
                } catch (Throwable th4) {
                    th = th4;
                    Result.Companion companion3 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th5) {
                th = th5;
                cacheRequest = cacheRequest5;
                str3 = str8;
                str7 = str9;
                Result.Companion companion4 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th));
                CacheRequest cacheRequest6 = cacheRequest;
                str4 = str7;
                cacheRequest2 = cacheRequest6;
                if (Result.m435isFailureimpl(objM429constructorimpl)) {
                    objM429constructorimpl = null;
                }
                responseResult = (ResponseResult) objM429constructorimpl;
                if (responseResult != null) {
                    jsonBody = null;
                } else {
                    jsonBody = null;
                }
                if (jsonBody == null) {
                }
                sprintLogger = SprintLogger.INSTANCE;
                level = SprintLogger.Level.DEBUG;
                if (sprintLogger.isEnabled(level)) {
                    sprintLogger.log(level, "TemplateBundleRegistry", str4 + ": cache miss; calling NetworkManager.get");
                }
                NetworkManager networkManager3 = NetworkManager.INSTANCE;
                c25402.L$0 = templateBundleRegistry;
                c25402.L$1 = str4;
                c25402.L$2 = cacheRequest2;
                c25402.L$3 = null;
                c25402.label = 2;
                objFetch = NetworkManager.get$default(networkManager3, str3, null, null, c25402, 6, null);
                if (objFetch != coroutine_suspended) {
                    str5 = str4;
                    responseResult2 = (ResponseResult) objFetch;
                    if (!(responseResult2 instanceof ResponseResult.Success)) {
                        networkResponse = (NetworkResponse) ((ResponseResult.Success) responseResult2).getData();
                        statusCode = networkResponse.getStatusCode();
                        if (200 <= statusCode) {
                        }
                        throw new IllegalStateException("Bundle '" + str5 + "' network fetch HTTP " + networkResponse.getStatusCode());
                    }
                    if (!(responseResult2 instanceof ResponseResult.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ResponseResult.Failure failure3 = (ResponseResult.Failure) responseResult2;
                    throw new IllegalStateException("Bundle '" + str5 + "' network fetch failed: " + failure3.getError().getMessage(), failure3.getError());
                }
                return coroutine_suspended;
            }
            CacheRequest cacheRequest7 = cacheRequest;
            str4 = str7;
            cacheRequest2 = cacheRequest7;
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            responseResult = (ResponseResult) objM429constructorimpl;
            if (responseResult != null || (cacheDataResponse = (CacheDataResponse) responseResult.getOrNull()) == null) {
                jsonBody = null;
            } else {
                jsonBody = cacheDataResponse.getJsonBody();
            }
            if (jsonBody == null && jsonBody.length() != 0) {
                SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
                SprintLogger.Level level2 = SprintLogger.Level.DEBUG;
                if (sprintLogger2.isEnabled(level2)) {
                    sprintLogger2.log(level2, "TemplateBundleRegistry", str4 + ": cache hit (" + jsonBody.length() + " bytes)");
                }
                return jsonBody;
            }
            sprintLogger = SprintLogger.INSTANCE;
            level = SprintLogger.Level.DEBUG;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "TemplateBundleRegistry", str4 + ": cache miss; calling NetworkManager.get");
            }
            NetworkManager networkManager4 = NetworkManager.INSTANCE;
            c25402.L$0 = templateBundleRegistry;
            c25402.L$1 = str4;
            c25402.L$2 = cacheRequest2;
            c25402.L$3 = null;
            c25402.label = 2;
            objFetch = NetworkManager.get$default(networkManager4, str3, null, null, c25402, 6, null);
            if (objFetch != coroutine_suspended) {
                str5 = str4;
                responseResult2 = (ResponseResult) objFetch;
                if (!(responseResult2 instanceof ResponseResult.Success)) {
                    networkResponse = (NetworkResponse) ((ResponseResult.Success) responseResult2).getData();
                    statusCode = networkResponse.getStatusCode();
                    if (200 <= statusCode) {
                    }
                    throw new IllegalStateException("Bundle '" + str5 + "' network fetch HTTP " + networkResponse.getStatusCode());
                }
                if (!(responseResult2 instanceof ResponseResult.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                ResponseResult.Failure failure4 = (ResponseResult.Failure) responseResult2;
                throw new IllegalStateException("Bundle '" + str5 + "' network fetch failed: " + failure4.getError().getMessage(), failure4.getError());
            }
            return coroutine_suspended;
        }
        if (i11 == 2) {
            cacheRequest2 = (CacheRequest) c25402.L$2;
            str5 = (String) c25402.L$1;
            ResultKt.throwOnFailure(objFetch);
            responseResult2 = (ResponseResult) objFetch;
            if (!(responseResult2 instanceof ResponseResult.Success)) {
                if (!(responseResult2 instanceof ResponseResult.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                ResponseResult.Failure failure5 = (ResponseResult.Failure) responseResult2;
                throw new IllegalStateException("Bundle '" + str5 + "' network fetch failed: " + failure5.getError().getMessage(), failure5.getError());
            }
            networkResponse = (NetworkResponse) ((ResponseResult.Success) responseResult2).getData();
            statusCode = networkResponse.getStatusCode();
            if (200 <= statusCode || statusCode >= 300) {
                throw new IllegalStateException("Bundle '" + str5 + "' network fetch HTTP " + networkResponse.getStatusCode());
            }
            String body = networkResponse.getBody();
            if (body.length() == 0) {
                throw new IllegalStateException("Bundle '" + str5 + "' network fetch returned empty body");
            }
            try {
                Result.Companion companion5 = Result.INSTANCE;
                CacheDataManager cacheDataManager2 = CacheDataManager.INSTANCE;
                c25402.L$0 = body;
                c25402.L$1 = null;
                c25402.L$2 = null;
                c25402.label = 3;
                objFetch = cacheDataManager2.updateCache(cacheRequest2, body, c25402);
                if (objFetch != coroutine_suspended) {
                    str6 = body;
                    Result.m429constructorimpl((ResponseResult) objFetch);
                }
                return coroutine_suspended;
            } catch (Throwable th6) {
                th = th6;
                str6 = body;
                Result.Companion companion6 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str6 = (String) c25402.L$0;
            try {
                ResultKt.throwOnFailure(objFetch);
                Result.m429constructorimpl((ResponseResult) objFetch);
            } catch (Throwable th7) {
                th = th7;
                Result.Companion companion7 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th));
            }
        }
        return str6;
    }

    private final ItX6BnZf flow(String name) {
        Map<String, ItX6BnZf> map = states;
        ItX6BnZf itX6BnZfEszJ2B0a = map.get(name);
        if (itX6BnZfEszJ2B0a == null) {
            itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(LoadState.Missing.INSTANCE);
            map.put(name, itX6BnZfEszJ2B0a);
        }
        return itX6BnZfEszJ2B0a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        if (r10 == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0077, code lost:
    
        if (r10 == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008b, code lost:
    
        if (r10 == r1) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object loadAndParse(java.lang.String r8, com.paytm.sprint.sdk.template.BundleSource r9, kotlin.coroutines.Continuation<? super com.paytm.sprint.sdk.template.LoadState> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.paytm.sprint.sdk.template.TemplateBundleRegistry.C25411
            if (r0 == 0) goto L13
            r0 = r10
            com.paytm.sprint.sdk.template.TemplateBundleRegistry$loadAndParse$1 r0 = (com.paytm.sprint.sdk.template.TemplateBundleRegistry.C25411) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.sprint.sdk.template.TemplateBundleRegistry$loadAndParse$1 r0 = new com.paytm.sprint.sdk.template.TemplateBundleRegistry$loadAndParse$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L40
            if (r2 == r6) goto L3c
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            kotlin.ResultKt.throwOnFailure(r10)
            goto L8e
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L7a
        L3c:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L59
        L40:
            kotlin.ResultKt.throwOnFailure(r10)
            boolean r10 = r9 instanceof com.paytm.sprint.sdk.template.BundleSource.Asset
            if (r10 == 0) goto L5c
            kotlinx.coroutines.UjGBKKw r8 = kotlinx.coroutines.Q5YIo.eszJ2B0a()
            com.paytm.sprint.sdk.template.TemplateBundleRegistry$loadAndParse$body$1 r10 = new com.paytm.sprint.sdk.template.TemplateBundleRegistry$loadAndParse$body$1
            r10.<init>(r9, r3)
            r0.label = r6
            java.lang.Object r10 = kotlinx.coroutines.HicDZW.dUI84(r8, r10, r0)
            if (r10 != r1) goto L59
            goto L8d
        L59:
            java.lang.String r10 = (java.lang.String) r10
            goto L7c
        L5c:
            boolean r10 = r9 instanceof com.paytm.sprint.sdk.template.BundleSource.Inline
            if (r10 == 0) goto L67
            com.paytm.sprint.sdk.template.BundleSource$Inline r9 = (com.paytm.sprint.sdk.template.BundleSource.Inline) r9
            java.lang.String r10 = r9.getJson()
            goto L7c
        L67:
            boolean r10 = r9 instanceof com.paytm.sprint.sdk.template.BundleSource.Network
            if (r10 == 0) goto La2
            com.paytm.sprint.sdk.template.BundleSource$Network r9 = (com.paytm.sprint.sdk.template.BundleSource.Network) r9
            java.lang.String r9 = r9.getUrl()
            r0.label = r5
            java.lang.Object r10 = r7.fetchNetworkBody(r8, r9, r0)
            if (r10 != r1) goto L7a
            goto L8d
        L7a:
            java.lang.String r10 = (java.lang.String) r10
        L7c:
            kotlinx.coroutines.UjGBKKw r8 = kotlinx.coroutines.Q5YIo.eszJ2B0a()
            com.paytm.sprint.sdk.template.TemplateBundleRegistry$loadAndParse$parsed$1 r9 = new com.paytm.sprint.sdk.template.TemplateBundleRegistry$loadAndParse$parsed$1
            r9.<init>(r10, r3)
            r0.label = r4
            java.lang.Object r10 = kotlinx.coroutines.HicDZW.dUI84(r8, r9, r0)
            if (r10 != r1) goto L8e
        L8d:
            return r1
        L8e:
            com.paytm.sprint.sdk.template.BundleParseResult r10 = (com.paytm.sprint.sdk.template.BundleParseResult) r10
            com.paytm.sprint.sdk.template.LoadState$Cached r8 = new com.paytm.sprint.sdk.template.LoadState$Cached
            java.util.Map r9 = r10.getNodes()
            java.lang.Integer r0 = r10.getSchemaVersion()
            java.util.Map r10 = r10.getContracts()
            r8.<init>(r9, r0, r10)
            return r8
        La2:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
            r8.<init>()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.template.TemplateBundleRegistry.loadAndParse(java.lang.String, com.paytm.sprint.sdk.template.BundleSource, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(4:36|37|74|38) */
    /* JADX WARN: Can't wrap try/catch for region: R(4:60|75|30|(1:32)(1:33)) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:(2:69|12)|72|34|(4:36|37|74|38)(1:43)|44|45) */
    /* JADX WARN: Code duplicated, block: B:32:0x008c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x008d  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ad A[Catch: all -> 0x0042, LV4CzgpJ -> 0x00e6, TRY_LEAVE, TryCatch #1 {all -> 0x0042, blocks: (B:12:0x003d, B:34:0x0099, B:36:0x00ad, B:38:0x00c9, B:44:0x00f0), top: B:69:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:52:0x0126  */
    /* JADX WARN: Code duplicated, block: B:56:0x0163  */
    /* JADX WARN: Code duplicated, block: B:58:0x016d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0191  */
    /* JADX WARN: Code duplicated, block: B:61:0x0199  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00de, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00df, code lost:
    
        r1 = r12;
        r12 = r10;
        r9 = r8;
        r8 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e6, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e7, code lost:
    
        r22 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0111, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0112, code lost:
    
        r12 = r1;
        r4 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0115, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0116, code lost:
    
        r17 = r10;
        r11 = r4;
        r4 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0161, code lost:
    
        r1 = r12;
        r12 = r10;
        r9 = r8;
        r8 = r22;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x0126, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:58:0x016d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x01a3, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0116 -> B:18:0x004b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object loadWithRetry(java.lang.String r21, com.paytm.sprint.sdk.template.BundleSource r22, long r23, kotlin.coroutines.Continuation<? super com.paytm.sprint.sdk.template.LoadState> r25) {
        /*
            Method dump skipped, instruction units count: 486
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.template.TemplateBundleRegistry.loadWithRetry(java.lang.String, com.paytm.sprint.sdk.template.BundleSource, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final p349lb.MY3jR lockFor(String name) {
        Map<String, p349lb.MY3jR> map = locks;
        p349lb.MY3jR mY3jRAXYSYCVY = map.get(name);
        if (mY3jRAXYSYCVY == null) {
            mY3jRAXYSYCVY = W7Cnq5.aXYSYCVY(false, 1, null);
            map.put(name, mY3jRAXYSYCVY);
        }
        return mY3jRAXYSYCVY;
    }

    private final void maybeBackgroundRefresh(String name, BundleSource.Network source, Integer actualVersion, Integer expectedVersion) {
        if (expectedVersion == null) {
            return;
        }
        int iIntValue = actualVersion != null ? actualVersion.intValue() : 0;
        if (expectedVersion.intValue() <= iIntValue) {
            return;
        }
        SprintLogger sprintLogger = SprintLogger.INSTANCE;
        SprintLogger.Level level = SprintLogger.Level.DEBUG;
        if (sprintLogger.isEnabled(level)) {
            sprintLogger.log(level, "TemplateBundleRegistry", name + ": expectedVersion=" + expectedVersion + " > actual=" + iIntValue + " — background-refreshing cache for next launch");
        }
        Lx1jI.zDWsfFRp(backgroundScope, null, null, new AnonymousClass2(source, name, null), 3, null);
    }

    public final void clear$sprint_sdk_release(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        configs.remove(name);
        states.remove(name);
        locks.remove(name);
    }

    public final void clearAll$sprint_sdk_release() {
        configs.clear();
        states.clear();
        locks.clear();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object ensureLoaded(String str, Integer num, Continuation<? super LoadState> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        p349lb.MY3jR mY3jRLockFor;
        BundleSource bundleSource;
        long j10;
        p349lb.MY3jR mY3jR;
        LoadState loadStatePeek;
        Integer num2;
        String str2;
        BundleSource bundleSource2;
        String str3 = str;
        Integer num3 = num;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass2.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                LoadState loadStatePeek2 = peek(str);
                if (loadStatePeek2 instanceof LoadState.Cached) {
                    SprintLogger sprintLogger = SprintLogger.INSTANCE;
                    SprintLogger.Level level = SprintLogger.Level.DEBUG;
                    if (sprintLogger.isEnabled(level)) {
                        sprintLogger.log(level, "TemplateBundleRegistry", "ensureLoaded " + str3 + ": already Cached (fast path)");
                    }
                    return loadStatePeek2;
                }
                BundleConfig bundleConfig = configs.get(str3);
                if (bundleConfig == null) {
                    SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
                    SprintLogger.Level level2 = SprintLogger.Level.DEBUG;
                    if (sprintLogger2.isEnabled(level2)) {
                        sprintLogger2.log(level2, "TemplateBundleRegistry", "ensureLoaded " + str3 + ": not declared → Missing");
                    }
                    ItX6BnZf itX6BnZfFlow = flow(str);
                    LoadState.Missing missing = LoadState.Missing.INSTANCE;
                    itX6BnZfFlow.setValue(missing);
                    return missing;
                }
                BundleSource source = bundleConfig.getSource();
                long timeoutMs = bundleConfig.getTimeoutMs();
                SprintLogger sprintLogger3 = SprintLogger.INSTANCE;
                SprintLogger.Level level3 = SprintLogger.Level.DEBUG;
                if (sprintLogger3.isEnabled(level3)) {
                    sprintLogger3.log(level3, "TemplateBundleRegistry", "ensureLoaded " + str3 + ": source=" + source + ", expectedVersion=" + num3 + ", beginning fetch (timeout=" + timeoutMs + "ms)");
                }
                mY3jRLockFor = lockFor(str);
                anonymousClass2.L$0 = str3;
                anonymousClass2.L$1 = num3;
                anonymousClass2.L$2 = source;
                anonymousClass2.L$3 = mY3jRLockFor;
                anonymousClass2.J$0 = timeoutMs;
                anonymousClass2.label = 1;
                if (mY3jRLockFor.osx7Pl0E(null, anonymousClass2) != coroutine_suspended) {
                    bundleSource = source;
                    j10 = timeoutMs;
                }
                return coroutine_suspended;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mY3jR = (p349lb.MY3jR) anonymousClass2.L$3;
                bundleSource2 = (BundleSource) anonymousClass2.L$2;
                num2 = (Integer) anonymousClass2.L$1;
                str2 = (String) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    loadStatePeek = (LoadState) obj;
                    if ((loadStatePeek instanceof LoadState.Cached) && (bundleSource2 instanceof BundleSource.Network)) {
                        INSTANCE.maybeBackgroundRefresh(str2, (BundleSource.Network) bundleSource2, ((LoadState.Cached) loadStatePeek).getVersion(), num2);
                    }
                    INSTANCE.flow(str2).setValue(loadStatePeek);
                    mY3jRLockFor = mY3jR;
                    mY3jRLockFor.dUI84(null);
                    return loadStatePeek;
                } catch (Throwable th2) {
                    th = th2;
                    mY3jR.dUI84(null);
                    throw th;
                }
            }
            long j11 = anonymousClass2.J$0;
            p349lb.MY3jR mY3jR2 = (p349lb.MY3jR) anonymousClass2.L$3;
            bundleSource = (BundleSource) anonymousClass2.L$2;
            Integer num4 = (Integer) anonymousClass2.L$1;
            String str4 = (String) anonymousClass2.L$0;
            ResultKt.throwOnFailure(obj);
            mY3jRLockFor = mY3jR2;
            num3 = num4;
            str3 = str4;
            j10 = j11;
            TemplateBundleRegistry templateBundleRegistry = INSTANCE;
            loadStatePeek = templateBundleRegistry.peek(str3);
            if (!(loadStatePeek instanceof LoadState.Cached)) {
                templateBundleRegistry.flow(str3).setValue(LoadState.Loading.INSTANCE);
                anonymousClass2.L$0 = str3;
                anonymousClass2.L$1 = num3;
                anonymousClass2.L$2 = bundleSource;
                anonymousClass2.L$3 = mY3jRLockFor;
                anonymousClass2.label = 2;
                String str5 = str3;
                Object objLoadWithRetry = templateBundleRegistry.loadWithRetry(str5, bundleSource, j10, anonymousClass2);
                if (objLoadWithRetry != coroutine_suspended) {
                    num2 = num3;
                    mY3jR = mY3jRLockFor;
                    str2 = str5;
                    obj = objLoadWithRetry;
                    bundleSource2 = bundleSource;
                    loadStatePeek = (LoadState) obj;
                    if (loadStatePeek instanceof LoadState.Cached) {
                        INSTANCE.maybeBackgroundRefresh(str2, (BundleSource.Network) bundleSource2, ((LoadState.Cached) loadStatePeek).getVersion(), num2);
                    }
                    INSTANCE.flow(str2).setValue(loadStatePeek);
                    mY3jRLockFor = mY3jR;
                }
                return coroutine_suspended;
            }
            mY3jRLockFor.dUI84(null);
            return loadStatePeek;
        } catch (Throwable th3) {
            th = th3;
            mY3jR = mY3jRLockFor;
            mY3jR.dUI84(null);
            throw th;
        }
    }

    public final boolean isNetwork(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        BundleConfig bundleConfig = configs.get(name);
        return (bundleConfig != null ? bundleConfig.getSource() : null) instanceof BundleSource.Network;
    }

    public final CWlPQz9u observe(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(flow(name));
    }

    public final LoadState peek(String name) {
        LoadState loadState;
        Intrinsics.checkNotNullParameter(name, "name");
        ItX6BnZf itX6BnZf = states.get(name);
        return (itX6BnZf == null || (loadState = (LoadState) itX6BnZf.getValue()) == null) ? LoadState.Missing.INSTANCE : loadState;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x013a A[Catch: all -> 0x0074, TryCatch #1 {all -> 0x0074, blocks: (B:79:0x01ce, B:81:0x01e5, B:82:0x01e9, B:78:0x01c5, B:23:0x006f, B:61:0x0188, B:63:0x0194, B:65:0x019c, B:67:0x01a0, B:28:0x0085, B:50:0x0134, B:52:0x013a, B:56:0x014f, B:58:0x0162, B:83:0x0201, B:84:0x022e, B:85:0x022f, B:87:0x0233, B:88:0x0252, B:89:0x0253, B:90:0x0258), top: B:106:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0194 A[Catch: all -> 0x0074, TryCatch #1 {all -> 0x0074, blocks: (B:79:0x01ce, B:81:0x01e5, B:82:0x01e9, B:78:0x01c5, B:23:0x006f, B:61:0x0188, B:63:0x0194, B:65:0x019c, B:67:0x01a0, B:28:0x0085, B:50:0x0134, B:52:0x013a, B:56:0x014f, B:58:0x0162, B:83:0x0201, B:84:0x022e, B:85:0x022f, B:87:0x0233, B:88:0x0252, B:89:0x0253, B:90:0x0258), top: B:106:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x019b  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a0 A[Catch: all -> 0x0074, TRY_LEAVE, TryCatch #1 {all -> 0x0074, blocks: (B:79:0x01ce, B:81:0x01e5, B:82:0x01e9, B:78:0x01c5, B:23:0x006f, B:61:0x0188, B:63:0x0194, B:65:0x019c, B:67:0x01a0, B:28:0x0085, B:50:0x0134, B:52:0x013a, B:56:0x014f, B:58:0x0162, B:83:0x0201, B:84:0x022e, B:85:0x022f, B:87:0x0233, B:88:0x0252, B:89:0x0253, B:90:0x0258), top: B:106:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e5 A[Catch: all -> 0x0074, TryCatch #1 {all -> 0x0074, blocks: (B:79:0x01ce, B:81:0x01e5, B:82:0x01e9, B:78:0x01c5, B:23:0x006f, B:61:0x0188, B:63:0x0194, B:65:0x019c, B:67:0x01a0, B:28:0x0085, B:50:0x0134, B:52:0x013a, B:56:0x014f, B:58:0x0162, B:83:0x0201, B:84:0x022e, B:85:0x022f, B:87:0x0233, B:88:0x0252, B:89:0x0253, B:90:0x0258), top: B:106:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01e9 A[Catch: all -> 0x0074, TryCatch #1 {all -> 0x0074, blocks: (B:79:0x01ce, B:81:0x01e5, B:82:0x01e9, B:78:0x01c5, B:23:0x006f, B:61:0x0188, B:63:0x0194, B:65:0x019c, B:67:0x01a0, B:28:0x0085, B:50:0x0134, B:52:0x013a, B:56:0x014f, B:58:0x0162, B:83:0x0201, B:84:0x022e, B:85:0x022f, B:87:0x0233, B:88:0x0252, B:89:0x0253, B:90:0x0258), top: B:106:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x022f A[Catch: all -> 0x0074, TryCatch #1 {all -> 0x0074, blocks: (B:79:0x01ce, B:81:0x01e5, B:82:0x01e9, B:78:0x01c5, B:23:0x006f, B:61:0x0188, B:63:0x0194, B:65:0x019c, B:67:0x01a0, B:28:0x0085, B:50:0x0134, B:52:0x013a, B:56:0x014f, B:58:0x0162, B:83:0x0201, B:84:0x022e, B:85:0x022f, B:87:0x0233, B:88:0x0252, B:89:0x0253, B:90:0x0258), top: B:106:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0233 A[Catch: all -> 0x0074, TryCatch #1 {all -> 0x0074, blocks: (B:79:0x01ce, B:81:0x01e5, B:82:0x01e9, B:78:0x01c5, B:23:0x006f, B:61:0x0188, B:63:0x0194, B:65:0x019c, B:67:0x01a0, B:28:0x0085, B:50:0x0134, B:52:0x013a, B:56:0x014f, B:58:0x0162, B:83:0x0201, B:84:0x022e, B:85:0x022f, B:87:0x0233, B:88:0x0252, B:89:0x0253, B:90:0x0258), top: B:106:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0253 A[Catch: all -> 0x0074, TryCatch #1 {all -> 0x0074, blocks: (B:79:0x01ce, B:81:0x01e5, B:82:0x01e9, B:78:0x01c5, B:23:0x006f, B:61:0x0188, B:63:0x0194, B:65:0x019c, B:67:0x01a0, B:28:0x0085, B:50:0x0134, B:52:0x013a, B:56:0x014f, B:58:0x0162, B:83:0x0201, B:84:0x022e, B:85:0x022f, B:87:0x0233, B:88:0x0252, B:89:0x0253, B:90:0x0258), top: B:106:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Instruction removed from duplicated block: B:87:0x0233, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v3, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.StringBuilder] */
    public final Object refresh(String str, Continuation<? super RefreshResult> continuation) {
        C25431 c25431;
        Object failed;
        ?? r10;
        Object obj;
        ?? r11;
        BundleSource.Network network;
        p349lb.MY3jR mY3jR;
        String str2;
        CacheRequest cacheRequest;
        String str3;
        p349lb.MY3jR mY3jR2;
        CacheRequest cacheRequest2;
        ResponseResult responseResult;
        int statusCode;
        String body;
        p349lb.MY3jR mY3jR3;
        BundleParseResult bundleParseResult;
        ItX6BnZf itX6BnZf;
        LoadState loadState;
        LoadState.Cached cached;
        BundleParseResult bundleParseResult2;
        LoadState.Cached cached2;
        Object objUpdateCache;
        p349lb.MY3jR mY3jR4;
        LoadState.Cached cached3;
        if (continuation instanceof C25431) {
            c25431 = (C25431) continuation;
            int i10 = c25431.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25431.label = i10 - Integer.MIN_VALUE;
            } else {
                c25431 = new C25431(continuation);
            }
        } else {
            c25431 = new C25431(continuation);
        }
        C25431 c25432 = c25431;
        Object objDUI84 = c25432.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c25432.label;
        ?? r12 = 2;
        ?? r13 = 1;
        try {
            try {
                if (i11 == 0) {
                    ResultKt.throwOnFailure(objDUI84);
                    BundleConfig bundleConfig = configs.get(str);
                    if (bundleConfig == null) {
                        return new RefreshResult.Failed(new IllegalStateException("Bundle '" + str + "' is not declared"));
                    }
                    BundleSource source = bundleConfig.getSource();
                    network = source instanceof BundleSource.Network ? (BundleSource.Network) source : null;
                    if (network == null) {
                        return RefreshResult.NotApplicable.INSTANCE;
                    }
                    p349lb.MY3jR mY3jRLockFor = lockFor(str);
                    c25432.L$0 = str;
                    c25432.L$1 = network;
                    c25432.L$2 = mY3jRLockFor;
                    c25432.label = 1;
                    if (mY3jRLockFor.osx7Pl0E(null, c25432) != coroutine_suspended) {
                        mY3jR = mY3jRLockFor;
                        str2 = str;
                    }
                    return coroutine_suspended;
                }
                if (i11 == 1) {
                    p349lb.MY3jR mY3jR5 = (p349lb.MY3jR) c25432.L$2;
                    network = (BundleSource.Network) c25432.L$1;
                    String str4 = (String) c25432.L$0;
                    ResultKt.throwOnFailure(objDUI84);
                    mY3jR = mY3jR5;
                    str2 = str4;
                } else {
                    if (i11 == 2) {
                        cacheRequest = (CacheRequest) c25432.L$2;
                        p349lb.MY3jR mY3jR6 = (p349lb.MY3jR) c25432.L$1;
                        str3 = (String) c25432.L$0;
                        ResultKt.throwOnFailure(objDUI84);
                        mY3jR2 = mY3jR6;
                        cacheRequest2 = cacheRequest;
                        responseResult = (ResponseResult) objDUI84;
                        if (responseResult instanceof ResponseResult.Success) {
                            if (responseResult instanceof ResponseResult.Failure) {
                                throw new NoWhenBranchMatchedException();
                            }
                            throw new IllegalStateException("Bundle '" + str3 + "' refresh: network fetch failed", ((ResponseResult.Failure) responseResult).getError());
                        }
                        statusCode = ((NetworkResponse) ((ResponseResult.Success) responseResult).getData()).getStatusCode();
                        if (200 <= statusCode || statusCode >= 300 || ((NetworkResponse) ((ResponseResult.Success) responseResult).getData()).getBody().length() == 0) {
                            throw new IllegalStateException("Bundle '" + str3 + "' refresh: HTTP " + ((NetworkResponse) ((ResponseResult.Success) responseResult).getData()).getStatusCode() + " or empty body");
                        }
                        body = ((NetworkResponse) ((ResponseResult.Success) responseResult).getData()).getBody();
                        UjGBKKw ujGBKKwEszJ2B0a = Q5YIo.eszJ2B0a();
                        TemplateBundleRegistry$refresh$2$parsed$1 templateBundleRegistry$refresh$2$parsed$1 = new TemplateBundleRegistry$refresh$2$parsed$1(body, null);
                        c25432.L$0 = str3;
                        c25432.L$1 = mY3jR2;
                        c25432.L$2 = cacheRequest2;
                        c25432.L$3 = body;
                        c25432.label = 3;
                        objDUI84 = HicDZW.dUI84(ujGBKKwEszJ2B0a, templateBundleRegistry$refresh$2$parsed$1, c25432);
                        mY3jR3 = mY3jR2;
                        if (objDUI84 != coroutine_suspended) {
                            bundleParseResult = (BundleParseResult) objDUI84;
                            itX6BnZf = states.get(str3);
                            if (itX6BnZf != null) {
                                loadState = (LoadState) itX6BnZf.getValue();
                            } else {
                                loadState = null;
                            }
                            if (loadState instanceof LoadState.Cached) {
                                cached = (LoadState.Cached) loadState;
                            } else {
                                cached = null;
                            }
                            Result.Companion companion = Result.INSTANCE;
                            CacheDataManager cacheDataManager = CacheDataManager.INSTANCE;
                            c25432.L$0 = str3;
                            c25432.L$1 = mY3jR3;
                            c25432.L$2 = bundleParseResult;
                            c25432.L$3 = cached;
                            c25432.label = 4;
                            objUpdateCache = cacheDataManager.updateCache(cacheRequest2, body, c25432);
                            if (objUpdateCache != coroutine_suspended) {
                                bundleParseResult2 = bundleParseResult;
                                cached2 = cached;
                                objDUI84 = objUpdateCache;
                                mY3jR3 = mY3jR3;
                                Result.m429constructorimpl((ResponseResult) objDUI84);
                                mY3jR4 = mY3jR3;
                                cached3 = new LoadState.Cached(bundleParseResult2.getNodes(), bundleParseResult2.getSchemaVersion(), bundleParseResult2.getContracts());
                                if (Intrinsics.areEqual(cached2, cached3)) {
                                    obj = RefreshResult.Unchanged.INSTANCE;
                                    r11 = mY3jR4;
                                } else {
                                    INSTANCE.flow(str3).setValue(cached3);
                                    failed = new RefreshResult.Updated(cached3.getNodes().keySet());
                                    r10 = mY3jR4;
                                    obj = failed;
                                    r11 = r10;
                                }
                                return obj;
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (i11 != 3) {
                        if (i11 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        cached2 = (LoadState.Cached) c25432.L$3;
                        bundleParseResult2 = (BundleParseResult) c25432.L$2;
                        mY3jR3 = (p349lb.MY3jR) c25432.L$1;
                        str3 = (String) c25432.L$0;
                        try {
                            ResultKt.throwOnFailure(objDUI84);
                            mY3jR3 = mY3jR3;
                            Result.m429constructorimpl((ResponseResult) objDUI84);
                            mY3jR4 = mY3jR3;
                        } catch (Throwable th2) {
                            th = th2;
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m429constructorimpl(ResultKt.createFailure(th));
                            mY3jR4 = mY3jR3;
                        }
                        cached3 = new LoadState.Cached(bundleParseResult2.getNodes(), bundleParseResult2.getSchemaVersion(), bundleParseResult2.getContracts());
                        if (Intrinsics.areEqual(cached2, cached3)) {
                            obj = RefreshResult.Unchanged.INSTANCE;
                            r11 = mY3jR4;
                        } else {
                            INSTANCE.flow(str3).setValue(cached3);
                            failed = new RefreshResult.Updated(cached3.getNodes().keySet());
                            r10 = mY3jR4;
                            obj = failed;
                            r11 = r10;
                        }
                        return obj;
                    }
                    body = (String) c25432.L$3;
                    cacheRequest2 = (CacheRequest) c25432.L$2;
                    p349lb.MY3jR mY3jR7 = (p349lb.MY3jR) c25432.L$1;
                    str3 = (String) c25432.L$0;
                    ResultKt.throwOnFailure(objDUI84);
                    mY3jR3 = mY3jR7;
                    bundleParseResult = (BundleParseResult) objDUI84;
                    itX6BnZf = states.get(str3);
                    if (itX6BnZf != null) {
                        loadState = (LoadState) itX6BnZf.getValue();
                    } else {
                        loadState = null;
                    }
                    if (loadState instanceof LoadState.Cached) {
                        cached = (LoadState.Cached) loadState;
                    } else {
                        cached = null;
                    }
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        CacheDataManager cacheDataManager2 = CacheDataManager.INSTANCE;
                        c25432.L$0 = str3;
                        c25432.L$1 = mY3jR3;
                        c25432.L$2 = bundleParseResult;
                        c25432.L$3 = cached;
                        c25432.label = 4;
                        objUpdateCache = cacheDataManager2.updateCache(cacheRequest2, body, c25432);
                        if (objUpdateCache != coroutine_suspended) {
                            bundleParseResult2 = bundleParseResult;
                            cached2 = cached;
                            objDUI84 = objUpdateCache;
                            mY3jR3 = mY3jR3;
                            Result.m429constructorimpl((ResponseResult) objDUI84);
                            mY3jR4 = mY3jR3;
                            cached3 = new LoadState.Cached(bundleParseResult2.getNodes(), bundleParseResult2.getSchemaVersion(), bundleParseResult2.getContracts());
                            if (Intrinsics.areEqual(cached2, cached3)) {
                                obj = RefreshResult.Unchanged.INSTANCE;
                                r11 = mY3jR4;
                            } else {
                                INSTANCE.flow(str3).setValue(cached3);
                                failed = new RefreshResult.Updated(cached3.getNodes().keySet());
                                r10 = mY3jR4;
                                obj = failed;
                                r11 = r10;
                            }
                            return obj;
                        }
                        return coroutine_suspended;
                    } catch (Throwable th3) {
                        th = th3;
                        bundleParseResult2 = bundleParseResult;
                        cached2 = cached;
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m429constructorimpl(ResultKt.createFailure(th));
                        mY3jR4 = mY3jR3;
                    }
                }
                cacheRequest = new CacheRequest(network.getUrl(), "bundle:" + str2, null, 4, null);
                BundleSource.Network network2 = network;
                NetworkManager networkManager = NetworkManager.INSTANCE;
                String url = network2.getUrl();
                c25432.L$0 = str2;
                c25432.L$1 = mY3jR;
                c25432.L$2 = cacheRequest;
                c25432.label = 2;
                Object obj2 = NetworkManager.get$default(networkManager, url, null, null, c25432, 6, null);
                if (obj2 != coroutine_suspended) {
                    str3 = str2;
                    objDUI84 = obj2;
                    mY3jR2 = mY3jR;
                    cacheRequest2 = cacheRequest;
                    responseResult = (ResponseResult) objDUI84;
                    if (responseResult instanceof ResponseResult.Success) {
                        if (responseResult instanceof ResponseResult.Failure) {
                            throw new NoWhenBranchMatchedException();
                        }
                        throw new IllegalStateException("Bundle '" + str3 + "' refresh: network fetch failed", ((ResponseResult.Failure) responseResult).getError());
                    }
                    statusCode = ((NetworkResponse) ((ResponseResult.Success) responseResult).getData()).getStatusCode();
                    if (200 <= statusCode) {
                    }
                    throw new IllegalStateException("Bundle '" + str3 + "' refresh: HTTP " + ((NetworkResponse) ((ResponseResult.Success) responseResult).getData()).getStatusCode() + " or empty body");
                }
                return coroutine_suspended;
            } catch (Throwable th4) {
                th = th4;
                r13 = str2;
                r12 = mY3jR;
                try {
                    SprintLogger sprintLogger = SprintLogger.INSTANCE;
                    SprintLogger.Level level = SprintLogger.Level.ERROR;
                    if (sprintLogger.isEnabled(level)) {
                        sprintLogger.log(level, "TemplateBundleRegistry", "refresh " + r13 + ": THREW " + Reflection.getOrCreateKotlinClass(th.getClass()).getSimpleName() + ": " + th.getMessage());
                    }
                    failed = new RefreshResult.Failed(th);
                    r10 = r12;
                } finally {
                    r12.dUI84(null);
                }
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0071  */
    /* JADX WARN: Code duplicated, block: B:19:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x008b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x008b -> B:21:0x008c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object refreshAll(kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, ? extends com.paytm.sprint.sdk.template.RefreshResult>> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.paytm.sprint.sdk.template.TemplateBundleRegistry.C25441
            if (r0 == 0) goto L13
            r0 = r8
            com.paytm.sprint.sdk.template.TemplateBundleRegistry$refreshAll$1 r0 = (com.paytm.sprint.sdk.template.TemplateBundleRegistry.C25441) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.sprint.sdk.template.TemplateBundleRegistry$refreshAll$1 r0 = new com.paytm.sprint.sdk.template.TemplateBundleRegistry$refreshAll$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r2 = r0.L$3
            java.lang.Object r4 = r0.L$2
            java.util.Map r4 = (java.util.Map) r4
            java.lang.Object r5 = r0.L$1
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r6 = r0.L$0
            java.util.LinkedHashMap r6 = (java.util.LinkedHashMap) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L8c
        L37:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3f:
            kotlin.ResultKt.throwOnFailure(r8)
            java.util.Map<java.lang.String, com.paytm.sprint.sdk.template.BundleConfig> r8 = com.paytm.sprint.sdk.template.TemplateBundleRegistry.configs
            java.util.Set r8 = r8.keySet()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.List r8 = kotlin.collections.CollectionsKt.toList(r8)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r4 = 10
            int r4 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r8, r4)
            int r4 = kotlin.collections.MapsKt.mapCapacity(r4)
            r5 = 16
            int r4 = kotlin.ranges.RangesKt.coerceAtLeast(r4, r5)
            r2.<init>(r4)
            java.util.Iterator r8 = r8.iterator()
            r5 = r8
            r4 = r2
        L6b:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L93
            java.lang.Object r2 = r5.next()
            r8 = r2
            java.lang.String r8 = (java.lang.String) r8
            com.paytm.sprint.sdk.template.TemplateBundleRegistry r6 = com.paytm.sprint.sdk.template.TemplateBundleRegistry.INSTANCE
            r0.L$0 = r4
            r0.L$1 = r5
            r0.L$2 = r4
            r0.L$3 = r2
            r0.label = r3
            java.lang.Object r8 = r6.refresh(r8, r0)
            if (r8 != r1) goto L8b
            return r1
        L8b:
            r6 = r4
        L8c:
            com.paytm.sprint.sdk.template.RefreshResult r8 = (com.paytm.sprint.sdk.template.RefreshResult) r8
            r4.put(r2, r8)
            r4 = r6
            goto L6b
        L93:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.template.TemplateBundleRegistry.refreshAll(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void declare$sprint_sdk_release(String name, BundleConfig config) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(config, UMYqOM.BigcwKZuYupKUdN);
        Map<String, BundleConfig> map = configs;
        BundleConfig bundleConfig = map.get(name);
        if (Intrinsics.areEqual(bundleConfig, config)) {
            return;
        }
        if (bundleConfig != null) {
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.WARN;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "TemplateBundleRegistry", "WARN: re-declaring bundle '" + name + "' (was " + bundleConfig + ", now " + config + "). New config wins; next ensureLoaded will refetch.");
            }
        }
        map.put(name, config);
        flow(name).setValue(LoadState.Missing.INSTANCE);
    }
}
