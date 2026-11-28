package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.cache.CacheDataResponse;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.sdui.dependencies.CacheService;
import com.paytm.sprint.sdk.sdui.dependencies.HttpClient;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$fetchNetworkComponent$json$1", f = "SprintScreenViewModel.kt", i = {}, l = {1409, 1411, 1413, 1440, 1441}, m = "invokeSuspend", n = {}, s = {})
public final class SprintScreenViewModel$fetchNetworkComponent$json$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super String>, Object> {
    final /* synthetic */ CacheService $cacheService;
    final /* synthetic */ Ref.ObjectRef<NetworkErrorType> $errorType;
    final /* synthetic */ HttpClient $httpClient;
    final /* synthetic */ boolean $isDarkMode;
    final /* synthetic */ boolean $isLayout;
    final /* synthetic */ String $label;
    final /* synthetic */ Map<String, Object> $metadata;
    final /* synthetic */ SprintModel $model;
    final /* synthetic */ SprintDataType $resolvedType;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ SprintScreenViewModel this$0;

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$fetchNetworkComponent$json$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", ScanNPayPaymentsConstants.BODY}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$fetchNetworkComponent$json$1$2", f = "SprintScreenViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<String, Continuation<? super String>, Object> {
        final /* synthetic */ Ref.ObjectRef<NetworkErrorType> $errorType;
        final /* synthetic */ String $label;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Ref.ObjectRef<NetworkErrorType> objectRef, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$errorType = objectRef;
            this.$label = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$errorType, this.$label, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [T, com.paytm.sprint.sdk.NetworkErrorType] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            String str2 = this.$label;
            SprintLogger.Level level = SprintLogger.Level.DEBUG;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "SprintVM", "  fetchNetworkComponent(" + str2 + "): HTTP success, bodyLen=" + str.length());
            }
            if (str.length() == 0) {
                return null;
            }
            try {
                Db.AAnYcst.zDWsfFRp.oZ7qYn(str);
                return str;
            } catch (Exception e10) {
                SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
                String str3 = this.$label;
                SprintLogger.Level level2 = SprintLogger.Level.DEBUG;
                if (sprintLogger2.isEnabled(level2)) {
                    sprintLogger2.log(level2, "SprintVM", "  fetchNetworkComponent(" + str3 + "): invalid JSON response — " + e10.getMessage());
                }
                this.$errorType.element = NetworkErrorType.INVALID_RESPONSE;
                return null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$fetchNetworkComponent$json$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "e", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$fetchNetworkComponent$json$1$3", f = "SprintScreenViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<Throwable, Continuation<? super String>, Object> {
        final /* synthetic */ Ref.ObjectRef<NetworkErrorType> $errorType;
        final /* synthetic */ String $label;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ SprintScreenViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Ref.ObjectRef<NetworkErrorType> objectRef, SprintScreenViewModel sprintScreenViewModel, String str, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$errorType = objectRef;
            this.this$0 = sprintScreenViewModel;
            this.$label = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$errorType, this.this$0, this.$label, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        /* JADX WARN: Type inference failed for: r8v4, types: [T, com.paytm.sprint.sdk.NetworkErrorType] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Throwable th2 = (Throwable) this.L$0;
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            String str = this.$label;
            SprintLogger.Level level = SprintLogger.Level.DEBUG;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "SprintVM", "  fetchNetworkComponent(" + str + "): HTTP failure: " + Reflection.getOrCreateKotlinClass(th2.getClass()).getSimpleName() + ": " + th2.getMessage());
            }
            this.$errorType.element = this.this$0.getErrorType(th2);
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Throwable th2, Continuation<? super String> continuation) {
            return ((AnonymousClass3) create(th2, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$fetchNetworkComponent$json$1$5, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "response", "Lcom/paytm/sprint/sdk/cache/CacheDataResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$fetchNetworkComponent$json$1$5", f = "SprintScreenViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<CacheDataResponse, Continuation<? super String>, Object> {
        final /* synthetic */ Ref.ObjectRef<NetworkErrorType> $errorType;
        final /* synthetic */ String $label;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ SprintScreenViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(SprintScreenViewModel sprintScreenViewModel, Ref.ObjectRef<NetworkErrorType> objectRef, String str, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.this$0 = sprintScreenViewModel;
            this.$errorType = objectRef;
            this.$label = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.this$0, this.$errorType, this.$label, continuation);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CacheDataResponse cacheDataResponse, Continuation<? super String> continuation) {
            return ((AnonymousClass5) create(cacheDataResponse, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [T, com.paytm.sprint.sdk.NetworkErrorType] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String jsonBody = ((CacheDataResponse) this.L$0).getJsonBody();
            if (jsonBody.length() == 0) {
                return null;
            }
            if (this.this$0.jsonBodyIsValid(jsonBody)) {
                return jsonBody;
            }
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            String str = this.$label;
            SprintLogger.Level level = SprintLogger.Level.DEBUG;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "SprintVM", "  fetchNetworkComponent(" + str + "): LOCAL_JSON invalid JSON — " + StringsKt.take(jsonBody, 120));
            }
            this.$errorType.element = NetworkErrorType.INVALID_RESPONSE;
            return null;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$fetchNetworkComponent$json$1$6, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "e", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$fetchNetworkComponent$json$1$6", f = "SprintScreenViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass6 extends SuspendLambda implements Function2<Throwable, Continuation<? super String>, Object> {
        final /* synthetic */ Ref.ObjectRef<NetworkErrorType> $errorType;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ SprintScreenViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(Ref.ObjectRef<NetworkErrorType> objectRef, SprintScreenViewModel sprintScreenViewModel, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$errorType = objectRef;
            this.this$0 = sprintScreenViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(this.$errorType, this.this$0, continuation);
            anonymousClass6.L$0 = obj;
            return anonymousClass6;
        }

        /* JADX WARN: Type inference failed for: r3v4, types: [T, com.paytm.sprint.sdk.NetworkErrorType] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Throwable th2 = (Throwable) this.L$0;
            this.$errorType.element = this.this$0.getErrorType(th2);
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Throwable th2, Continuation<? super String> continuation) {
            return ((AnonymousClass6) create(th2, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SprintDataType.values().length];
            try {
                iArr[SprintDataType.NETWORK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SprintDataType.LOCAL_JSON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SprintDataType.INLINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SprintScreenViewModel$fetchNetworkComponent$json$1(SprintDataType sprintDataType, HttpClient httpClient, String str, Map<String, ? extends Object> map, boolean z10, SprintModel sprintModel, boolean z11, CacheService cacheService, String str2, Ref.ObjectRef<NetworkErrorType> objectRef, SprintScreenViewModel sprintScreenViewModel, Continuation<? super SprintScreenViewModel$fetchNetworkComponent$json$1> continuation) {
        super(2, continuation);
        this.$resolvedType = sprintDataType;
        this.$httpClient = httpClient;
        this.$url = str;
        this.$metadata = map;
        this.$isLayout = z10;
        this.$model = sprintModel;
        this.$isDarkMode = z11;
        this.$cacheService = cacheService;
        this.$label = str2;
        this.$errorType = objectRef;
        this.this$0 = sprintScreenViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SprintScreenViewModel$fetchNetworkComponent$json$1(this.$resolvedType, this.$httpClient, this.$url, this.$metadata, this.$isLayout, this.$model, this.$isDarkMode, this.$cacheService, this.$label, this.$errorType, this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d6, code lost:
    
        if (r12 == r0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0120, code lost:
    
        if (r12 == r0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0132, code lost:
    
        if (r12 == r0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0151, code lost:
    
        if (r12 == r0) goto L59;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.SprintScreenViewModel$fetchNetworkComponent$json$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
        return ((SprintScreenViewModel$fetchNetworkComponent$json$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
