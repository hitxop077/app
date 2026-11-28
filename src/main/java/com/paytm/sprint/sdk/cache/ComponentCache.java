package com.paytm.sprint.sdk.cache;

import com.paytm.sprint.sdk.sdui.dependencies.ComponentCacheService;
import com.paytm.sprint.sdk.sdui.engine.LayoutComponent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import p349lb.MY3jR;
import p349lb.W7Cnq5;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0014\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001fR \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00100!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/paytm/sprint/sdk/cache/ComponentCache;", "Lcom/paytm/sprint/sdk/sdui/dependencies/ComponentCacheService;", "<init>", "()V", "", "targetSize", "", "evictOldestEntries", "(I)V", "", "hash", "updateAccessOrder", "(Ljava/lang/String;)V", "maxSize", "initialize", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", CJRConstants.KEY_ACTION_GET, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "component", "put", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSize", "getMaxSize", "()I", "jsonString", "generateHash", "(Ljava/lang/String;)Ljava/lang/String;", "DEFAULT_MAX_CACHE_SIZE", "I", "maxCacheSize", "", SFMiYa.ORDER_SUMMARY_IS_FROM_CACHE, "Ljava/util/Map;", "", "accessOrder", "Ljava/util/List;", "Llb/MY3jR;", "mutex", "Llb/MY3jR;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ComponentCache implements ComponentCacheService {
    private static final int DEFAULT_MAX_CACHE_SIZE = 100;
    public static final ComponentCache INSTANCE = new ComponentCache();
    private static int maxCacheSize = 100;
    private static final Map<String, LayoutComponent> cache = new LinkedHashMap();
    private static final List<String> accessOrder = new ArrayList();
    private static final MY3jR mutex = W7Cnq5.aXYSYCVY(false, 1, null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.cache.ComponentCache$clear$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.cache.ComponentCache", f = "ComponentCache.kt", i = {0}, l = {168}, m = "clear", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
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
            return ComponentCache.this.clear(this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.cache.ComponentCache$get$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.cache.ComponentCache", f = "ComponentCache.kt", i = {0, 0}, l = {168}, m = CJRConstants.KEY_ACTION_GET, n = {"hash", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    public static final class C24831 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C24831(Continuation<? super C24831> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ComponentCache.this.get(null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.cache.ComponentCache$getSize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.cache.ComponentCache", f = "ComponentCache.kt", i = {0}, l = {168}, m = "getSize", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    public static final class C24841 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C24841(Continuation<? super C24841> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ComponentCache.this.getSize(this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.cache.ComponentCache$initialize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.cache.ComponentCache", f = "ComponentCache.kt", i = {0, 0}, l = {168}, m = "initialize", n = {"$this$withLock_u24default$iv", "maxSize"}, s = {"L$0", "I$0"})
    public static final class C24851 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C24851(Continuation<? super C24851> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ComponentCache.this.initialize(0, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.cache.ComponentCache$put$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.cache.ComponentCache", f = "ComponentCache.kt", i = {0, 0, 0}, l = {168}, m = "put", n = {"hash", "component", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
    public static final class C24861 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C24861(Continuation<? super C24861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ComponentCache.this.put(null, null, this);
        }
    }

    private ComponentCache() {
    }

    private final void evictOldestEntries(int targetSize) {
        while (true) {
            Map<String, LayoutComponent> map = cache;
            if (map.size() <= targetSize) {
                return;
            }
            List<String> list = accessOrder;
            if (list.isEmpty()) {
                return;
            } else {
                map.remove(list.remove(0));
            }
        }
    }

    private final void updateAccessOrder(String hash) {
        List<String> list = accessOrder;
        list.remove(hash);
        list.add(hash);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object clear(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        MY3jR mY3jR;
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
            MY3jR mY3jR2 = mutex;
            anonymousClass1.L$0 = mY3jR2;
            anonymousClass1.label = 1;
            if (mY3jR2.osx7Pl0E(null, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mY3jR = mY3jR2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR = (MY3jR) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            cache.clear();
            accessOrder.clear();
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            mY3jR.dUI84(null);
        }
    }

    @Override // com.paytm.sprint.sdk.sdui.dependencies.ComponentCacheService
    public String generateHash(String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        return jsonString.length() + "_" + jsonString.hashCode() + "_" + StringsKt.take(jsonString, 100).hashCode();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.sprint.sdk.sdui.dependencies.ComponentCacheService
    public Object get(String str, Continuation<? super LayoutComponent> continuation) {
        C24831 c24831;
        MY3jR mY3jR;
        if (continuation instanceof C24831) {
            c24831 = (C24831) continuation;
            int i10 = c24831.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24831.label = i10 - Integer.MIN_VALUE;
            } else {
                c24831 = new C24831(continuation);
            }
        } else {
            c24831 = new C24831(continuation);
        }
        Object obj = c24831.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c24831.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            mY3jR = mutex;
            c24831.L$0 = str;
            c24831.L$1 = mY3jR;
            c24831.label = 1;
            if (mY3jR.osx7Pl0E(null, c24831) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            MY3jR mY3jR2 = (MY3jR) c24831.L$1;
            String str2 = (String) c24831.L$0;
            ResultKt.throwOnFailure(obj);
            mY3jR = mY3jR2;
            str = str2;
        }
        try {
            LayoutComponent layoutComponent = cache.get(str);
            if (layoutComponent != null) {
                INSTANCE.updateAccessOrder(str);
            }
            return layoutComponent;
        } finally {
            mY3jR.dUI84(null);
        }
    }

    public final int getMaxSize() {
        return maxCacheSize;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getSize(Continuation<? super Integer> continuation) {
        C24841 c24841;
        MY3jR mY3jR;
        if (continuation instanceof C24841) {
            c24841 = (C24841) continuation;
            int i10 = c24841.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24841.label = i10 - Integer.MIN_VALUE;
            } else {
                c24841 = new C24841(continuation);
            }
        } else {
            c24841 = new C24841(continuation);
        }
        Object obj = c24841.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c24841.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            MY3jR mY3jR2 = mutex;
            c24841.L$0 = mY3jR2;
            c24841.label = 1;
            if (mY3jR2.osx7Pl0E(null, c24841) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mY3jR = mY3jR2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR = (MY3jR) c24841.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            return Boxing.boxInt(cache.size());
        } finally {
            mY3jR.dUI84(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.sprint.sdk.sdui.dependencies.ComponentCacheService
    public Object initialize(int i10, Continuation<? super Unit> continuation) {
        C24851 c24851;
        MY3jR mY3jR;
        if (continuation instanceof C24851) {
            c24851 = (C24851) continuation;
            int i11 = c24851.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c24851.label = i11 - Integer.MIN_VALUE;
            } else {
                c24851 = new C24851(continuation);
            }
        } else {
            c24851 = new C24851(continuation);
        }
        Object obj = c24851.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = c24851.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(obj);
            MY3jR mY3jR2 = mutex;
            c24851.L$0 = mY3jR2;
            c24851.I$0 = i10;
            c24851.label = 1;
            if (mY3jR2.osx7Pl0E(null, c24851) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mY3jR = mY3jR2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = c24851.I$0;
            mY3jR = (MY3jR) c24851.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            if (i10 <= 0) {
                throw new IllegalArgumentException("Cache size must be positive");
            }
            maxCacheSize = i10;
            INSTANCE.evictOldestEntries(i10);
            Unit unit = Unit.INSTANCE;
            mY3jR.dUI84(null);
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            mY3jR.dUI84(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.sprint.sdk.sdui.dependencies.ComponentCacheService
    public Object put(String str, LayoutComponent layoutComponent, Continuation<? super Unit> continuation) {
        C24861 c24861;
        MY3jR mY3jR;
        if (continuation instanceof C24861) {
            c24861 = (C24861) continuation;
            int i10 = c24861.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24861.label = i10 - Integer.MIN_VALUE;
            } else {
                c24861 = new C24861(continuation);
            }
        } else {
            c24861 = new C24861(continuation);
        }
        Object obj = c24861.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c24861.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            mY3jR = mutex;
            c24861.L$0 = str;
            c24861.L$1 = layoutComponent;
            c24861.L$2 = mY3jR;
            c24861.label = 1;
            if (mY3jR.osx7Pl0E(null, c24861) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            MY3jR mY3jR2 = (MY3jR) c24861.L$2;
            layoutComponent = (LayoutComponent) c24861.L$1;
            String str2 = (String) c24861.L$0;
            ResultKt.throwOnFailure(obj);
            mY3jR = mY3jR2;
            str = str2;
        }
        try {
            Map<String, LayoutComponent> map = cache;
            boolean zContainsKey = map.containsKey(str);
            map.put(str, layoutComponent);
            if (zContainsKey) {
                INSTANCE.updateAccessOrder(str);
            } else {
                accessOrder.add(str);
                INSTANCE.evictOldestEntries(maxCacheSize);
            }
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            mY3jR.dUI84(null);
        }
    }
}
