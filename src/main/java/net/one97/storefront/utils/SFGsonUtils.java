package net.one97.storefront.utils;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.InputStreamReader;
import java.io.Reader;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u000b\u001a\u0004\u0018\u0001H\f\"\u0004\b\u0000\u0010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\f0\u000fH\u0087@¢\u0006\u0002\u0010\u0010J5\u0010\u0011\u001a\u0004\u0018\u0001H\f\"\u0004\b\u0000\u0010\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\f0\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016J8\u0010\u0017\u001a\u0004\u0018\u0001H\f\"\u0004\b\u0000\u0010\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\f0\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010\u0018J.\u0010\u0019\u001a\u0004\u0018\u0001H\f\"\u0004\b\u0000\u0010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\f0\u000fH\u0086@¢\u0006\u0002\u0010\u0010J5\u0010\u001a\u001a\u0004\u0018\u0001H\f\"\u0004\b\u0000\u0010\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\f0\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016J+\u0010\u001b\u001a\u0004\u0018\u0001H\f\"\u0004\b\u0000\u0010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\f0\u000f¢\u0006\u0002\u0010\u001cJ+\u0010\u001d\u001a\u0004\u0018\u0001H\f\"\u0004\b\u0000\u0010\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u0002H\f0\u000f¢\u0006\u0002\u0010!J\u001c\u0010\"\u001a\u0004\u0018\u00010\u00132\u0006\u0010\r\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0007R#\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006#"}, d2 = {"Lnet/one97/storefront/utils/SFGsonUtils;", "", "<init>", "()V", "mGson", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "getMGson", "()Lcom/google/gson/Gson;", "mGson$delegate", "Lkotlin/Lazy;", "getClientPojo", "T", "obj", "targetClass", "Ljava/lang/Class;", "(Ljava/lang/Object;Ljava/lang/Class;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPojo", "json", "", "useHtcFix", "", "(Ljava/lang/String;Ljava/lang/Class;Z)Ljava/lang/Object;", "getPojoFromJson", "(Ljava/lang/String;Ljava/lang/Class;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSFPojo", "getPojoFromJsonWithoutCoroutine", "getSFPojoWithoutCoroutine", "(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;", "fromJson", "reader", "Ljava/io/InputStreamReader;", "classType", "(Ljava/io/InputStreamReader;Ljava/lang/Class;)Ljava/lang/Object;", "toJson", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFGsonUtils {
    public static final SFGsonUtils INSTANCE = new SFGsonUtils();

    /* JADX INFO: renamed from: mGson$delegate, reason: from kotlin metadata */
    private static final Lazy mGson = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.ZnYtB8l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SFGsonUtils.mGson_delegate$lambda$0();
        }
    });
    public static final int $stable = 8;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: net.one97.storefront.utils.SFGsonUtils$getClientPojo$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/QLaNltKD;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.utils.SFGsonUtils$getClientPojo$2", f = "SFGsonUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2<T> extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super T>, Object> {
        final /* synthetic */ Object $obj;
        final /* synthetic */ Class<T> $targetClass;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Object obj, Class<T> cls, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$obj = obj;
            this.$targetClass = cls;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$obj, this.$targetClass, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                SFGsonUtils sFGsonUtils = SFGsonUtils.INSTANCE;
                return sFGsonUtils.getPojo(sFGsonUtils.getMGson().toJson(this.$obj), this.$targetClass, true);
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super T> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: net.one97.storefront.utils.SFGsonUtils$getPojoFromJson$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/QLaNltKD;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.utils.SFGsonUtils$getPojoFromJson$2", f = "SFGsonUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27782<T> extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super T>, Object> {
        final /* synthetic */ String $json;
        final /* synthetic */ Class<T> $targetClass;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27782(String str, Class<T> cls, Continuation<? super C27782> continuation) {
            super(2, continuation);
            this.$json = str;
            this.$targetClass = cls;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27782(this.$json, this.$targetClass, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return SFGsonUtils.getPojoFromJsonWithoutCoroutine$default(SFGsonUtils.INSTANCE, this.$json, this.$targetClass, false, 4, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super T> continuation) {
            return ((C27782) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: net.one97.storefront.utils.SFGsonUtils$getSFPojo$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/QLaNltKD;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.utils.SFGsonUtils$getSFPojo$2", f = "SFGsonUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27792<T> extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super T>, Object> {
        final /* synthetic */ Object $obj;
        final /* synthetic */ Class<T> $targetClass;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27792(Object obj, Class<T> cls, Continuation<? super C27792> continuation) {
            super(2, continuation);
            this.$obj = obj;
            this.$targetClass = cls;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27792(this.$obj, this.$targetClass, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return SFGsonUtils.INSTANCE.getSFPojoWithoutCoroutine(this.$obj, this.$targetClass);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super T> continuation) {
            return ((C27792) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private SFGsonUtils() {
    }

    @JvmStatic
    public static final <T> Object getClientPojo(Object obj, Class<T> cls, Continuation<? super T> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.eszJ2B0a(), new AnonymousClass2(obj, cls, null), continuation);
    }

    public static /* synthetic */ Object getPojo$default(SFGsonUtils sFGsonUtils, String str, Class cls, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return sFGsonUtils.getPojo(str, cls, z10);
    }

    public static /* synthetic */ Object getPojoFromJson$default(SFGsonUtils sFGsonUtils, String str, Class cls, boolean z10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return sFGsonUtils.getPojoFromJson(str, cls, z10, continuation);
    }

    public static /* synthetic */ Object getPojoFromJsonWithoutCoroutine$default(SFGsonUtils sFGsonUtils, String str, Class cls, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return sFGsonUtils.getPojoFromJsonWithoutCoroutine(str, cls, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Gson mGson_delegate$lambda$0() {
        HomeUtils.d("gson initialised ", true);
        return new GsonBuilder().setExclusionStrategies(new ExclusionStrategy() { // from class: net.one97.storefront.utils.SFGsonUtils$mGson$2$1
            @Override // com.google.gson.ExclusionStrategy
            public boolean shouldSkipClass(Class<?> clazz) {
                return false;
            }

            @Override // com.google.gson.ExclusionStrategy
            public boolean shouldSkipField(FieldAttributes f10) {
                Intrinsics.checkNotNullParameter(f10, "f");
                return Intrinsics.areEqual(f10.getDeclaringClass(), Throwable.class);
            }
        }).create();
    }

    public static /* synthetic */ String toJson$default(SFGsonUtils sFGsonUtils, Object obj, boolean z10, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return sFGsonUtils.toJson(obj, z10);
    }

    public final <T> T fromJson(InputStreamReader reader, Class<T> classType) {
        Intrinsics.checkNotNullParameter(classType, "classType");
        try {
            return (T) getMGson().fromJson((Reader) reader, (Class) classType);
        } catch (Exception unused) {
            return null;
        }
    }

    public final Gson getMGson() {
        return (Gson) mGson.getValue();
    }

    public final <T> T getPojo(String json, Class<T> targetClass, boolean useHtcFix) {
        Intrinsics.checkNotNullParameter(targetClass, "targetClass");
        try {
            return (T) getMGson().fromJson(json, (Class) targetClass);
        } catch (Exception e10) {
            HomeUtils.d$default("exception in gson parsing " + e10.getLocalizedMessage(), false, 2, null);
            LogUtils.printStackTrace(e10);
            return null;
        } catch (IncompatibleClassChangeError unused) {
            return null;
        }
    }

    public final <T> Object getPojoFromJson(String str, Class<T> cls, boolean z10, Continuation<? super T> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.eszJ2B0a(), new C27782(str, cls, null), continuation);
    }

    public final <T> T getPojoFromJsonWithoutCoroutine(String json, Class<T> targetClass, boolean useHtcFix) {
        Intrinsics.checkNotNullParameter(targetClass, "targetClass");
        return (T) getPojo(json, targetClass, useHtcFix);
    }

    public final <T> Object getSFPojo(Object obj, Class<T> cls, Continuation<? super T> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.eszJ2B0a(), new C27792(obj, cls, null), continuation);
    }

    public final <T> T getSFPojoWithoutCoroutine(Object obj, Class<T> targetClass) {
        Intrinsics.checkNotNullParameter(targetClass, "targetClass");
        try {
            return (T) getPojo$default(this, getMGson().toJson(obj), targetClass, false, 4, null);
        } catch (Exception unused) {
            return null;
        }
    }

    public final String toJson(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        return toJson$default(this, obj, false, 2, null);
    }

    public final String toJson(Object obj, boolean useHtcFix) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        try {
            return getMGson().toJson(obj);
        } catch (Exception unused) {
            return null;
        }
    }
}
