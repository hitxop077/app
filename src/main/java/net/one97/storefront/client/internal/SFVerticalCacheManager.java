package net.one97.storefront.client.internal;

import android.content.Context;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.SFEventModel;
import net.one97.paytm.eventflux.model.SFEventType;
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.client.SFVerticalCacheData;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.room.CacheItemDatabase;
import net.one97.storefront.utils.LevelUpUtils;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\b\u0007\u0018\u0000 32\u00020\u00012\u00020\u0002:\u00013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00052\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\u00020\u00072\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0014j\b\u0012\u0004\u0012\u00020\u0005`\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u0004J'\u0010\u001d\u001a\u00020\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b#\u0010$J'\u0010&\u001a\u00020\u00072\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b&\u0010\u001eJ\u0015\u0010(\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u0005¢\u0006\u0004\b(\u0010\tJ\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010\u0004J'\u0010+\u001a\u00020\u00072\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0014j\b\u0012\u0004\u0012\u00020\u0005`\u0015H\u0016¢\u0006\u0004\b+\u0010\u0018RT\u0010/\u001aB\u0012\f\u0012\n -*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n -*\u0004\u0018\u00010\n0\n -* \u0012\f\u0012\n -*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n -*\u0004\u0018\u00010\n0\n\u0018\u00010.0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00101\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Lnet/one97/storefront/client/internal/SFVerticalCacheManager;", "Lnet/one97/storefront/client/internal/ISFVerticalCacheDataManager;", "Lcom/paytm/eventflux/sdk/JQAVH;", "<init>", "()V", "", "itemTag", "", "fireEventFluxForConfigRefetch", "(Ljava/lang/String;)V", "Lnet/one97/storefront/client/SFVerticalCacheData;", "verticalCacheData", "", "updateVerticalDataInDB", "(Lnet/one97/storefront/client/SFVerticalCacheData;)Z", "key", "Lkotlin/Function1;", "callback", "handleRemoveData", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "excludedKeys", "deleteAllData", "(Ljava/util/HashSet;)V", "prefetchVerticalCacheData", "", "listOfVerticalCacheData", "fireEventFlux", "updateVerticalData", "(Ljava/util/List;Ljava/lang/Boolean;)V", "", "getVerticalData", "(Ljava/lang/String;)Ljava/lang/Object;", "Lnet/one97/storefront/client/SFCacheDataType;", "getVerticalDataEnum", "(Ljava/lang/String;)Lnet/one97/storefront/client/SFCacheDataType;", "listOfKeys", "removeData", "msg", "logMsg", "getPublisherName", "()Ljava/lang/String;", "deleteAllVerticalCache", "", "kotlin.jvm.PlatformType", "", "dataMap", "Ljava/util/Map;", "isDbReadDone", "Z", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFVerticalCacheManager implements ISFVerticalCacheDataManager, com.paytm.eventflux.sdk.JQAVH {
    private final Map<String, SFVerticalCacheData> dataMap = Collections.synchronizedMap(new LinkedHashMap());
    private boolean isDbReadDone;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String TAG = SFVerticalCacheManager.class.getSimpleName();
    private static final Lazy<Context> context$delegate = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.client.internal.IMpOqqn
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SFVerticalCacheManager.context_delegate$lambda$4();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR#\u0010\n\u001a\n \u0006*\u0004\u0018\u00010\u000b0\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lnet/one97/storefront/client/internal/SFVerticalCacheManager$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "Ljava/lang/String;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context$delegate", "Lkotlin/Lazy;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Context getContext() {
            return (Context) SFVerticalCacheManager.context$delegate.getValue();
        }

        public final String getTAG() {
            return SFVerticalCacheManager.TAG;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFVerticalCacheManager$deleteAllData$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFVerticalCacheManager$deleteAllData$1", f = "SFVerticalCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ HashSet<String> $excludedKeys;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HashSet<String> hashSet, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$excludedKeys = hashSet;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFVerticalCacheManager.this.new AnonymousClass1(this.$excludedKeys, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ArrayList<String> arrayList;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LevelUpUtils.INSTANCE.print("SFVerticalCacheManager deleteAllData called ");
            CacheItemDatabase.Companion companion = CacheItemDatabase.INSTANCE;
            Context context = SFVerticalCacheManager.INSTANCE.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "<get-context>(...)");
            companion.getInstance(context).sfVerticalCacheDataDao().deleteAllItem();
            Map map = SFVerticalCacheManager.this.dataMap;
            Intrinsics.checkNotNullExpressionValue(map, "access$getDataMap$p(...)");
            SFVerticalCacheManager sFVerticalCacheManager = SFVerticalCacheManager.this;
            synchronized (map) {
                arrayList = new ArrayList(sFVerticalCacheManager.dataMap.keySet());
            }
            HashSet<String> hashSet = this.$excludedKeys;
            SFVerticalCacheManager sFVerticalCacheManager2 = SFVerticalCacheManager.this;
            for (String str : arrayList) {
                if (!hashSet.contains(str)) {
                    sFVerticalCacheManager2.dataMap.remove(str);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFVerticalCacheManager$handleRemoveData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFVerticalCacheManager$handleRemoveData$1", f = "SFVerticalCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27491 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Boolean, Unit> $callback;
        final /* synthetic */ String $key;
        int label;
        final /* synthetic */ SFVerticalCacheManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C27491(String str, SFVerticalCacheManager sFVerticalCacheManager, Function1<? super Boolean, Unit> function1, Continuation<? super C27491> continuation) {
            super(2, continuation);
            this.$key = str;
            this.this$0 = sFVerticalCacheManager;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27491(this.$key, this.this$0, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$key;
            SFVerticalCacheManager sFVerticalCacheManager = this.this$0;
            Function1<Boolean, Unit> function1 = this.$callback;
            try {
                Result.Companion companion = Result.INSTANCE;
                CacheItemDatabase.Companion companion2 = CacheItemDatabase.INSTANCE;
                Context context = SFVerticalCacheManager.INSTANCE.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "<get-context>(...)");
                if (companion2.getInstance(context).sfVerticalCacheDataDao().deleteItemForKey(str) > 0) {
                    sFVerticalCacheManager.dataMap.remove(str);
                    function1.invoke(Boxing.boxBoolean(true));
                    sFVerticalCacheManager.logMsg("Data removed from DB for " + str + ", updated dataMap as well");
                } else {
                    sFVerticalCacheManager.dataMap.remove(str);
                    function1.invoke(Boxing.boxBoolean(false));
                    sFVerticalCacheManager.logMsg("Key " + str + " was not present in DB, removed from dataMap");
                }
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Function1<Boolean, Unit> function2 = this.$callback;
            SFVerticalCacheManager sFVerticalCacheManager2 = this.this$0;
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
            if (thM432exceptionOrNullimpl != null) {
                function2.invoke(Boxing.boxBoolean(false));
                sFVerticalCacheManager2.logMsg("removeData() Exception " + thM432exceptionOrNullimpl);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27491) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFVerticalCacheManager$removeData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFVerticalCacheManager$removeData$1", f = "SFVerticalCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27501 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ Boolean $fireEventFlux;
        final /* synthetic */ List<String> $listOfKeys;
        int label;
        final /* synthetic */ SFVerticalCacheManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27501(List<String> list, Boolean bool, SFVerticalCacheManager sFVerticalCacheManager, Continuation<? super C27501> continuation) {
            super(2, continuation);
            this.$listOfKeys = list;
            this.$fireEventFlux = bool;
            this.this$0 = sFVerticalCacheManager;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.String] */
        public static final Unit invokeSuspend$lambda$1$lambda$0(Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef, String str, boolean z10) {
            booleanRef.element = booleanRef.element || z10;
            objectRef.element = objectRef.element + str + ",";
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27501(this.$listOfKeys, this.$fireEventFlux, this.this$0, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            List<String> list = this.$listOfKeys;
            SFVerticalCacheManager sFVerticalCacheManager = this.this$0;
            for (final String str : list) {
                sFVerticalCacheManager.handleRemoveData(str, new Function1() { // from class: net.one97.storefront.client.internal.PGzD6265
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return SFVerticalCacheManager.C27501.invokeSuspend$lambda$1$lambda$0(booleanRef, objectRef, str, ((Boolean) obj2).booleanValue());
                    }
                });
            }
            if (booleanRef.element && Intrinsics.areEqual(this.$fireEventFlux, Boxing.boxBoolean(true))) {
                this.this$0.logMsg("removeData() FIRING EVENT FLUX!!!!");
                LevelUpUtils.INSTANCE.print("removeData() FIRING EVENT FLUX!!!!");
                this.this$0.fireEventFluxForConfigRefetch((String) objectRef.element);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27501) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFVerticalCacheManager$updateVerticalData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFVerticalCacheManager$updateVerticalData$1", f = "SFVerticalCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27511 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ Boolean $fireEventFlux;
        final /* synthetic */ List<SFVerticalCacheData> $listOfVerticalCacheData;
        int label;
        final /* synthetic */ SFVerticalCacheManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27511(List<SFVerticalCacheData> list, SFVerticalCacheManager sFVerticalCacheManager, Boolean bool, Continuation<? super C27511> continuation) {
            super(2, continuation);
            this.$listOfVerticalCacheData = list;
            this.this$0 = sFVerticalCacheManager;
            this.$fireEventFlux = bool;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27511(this.$listOfVerticalCacheData, this.this$0, this.$fireEventFlux, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r15v11, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.String] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            int size = this.$listOfVerticalCacheData.size();
            LevelUpUtils levelUpUtils = LevelUpUtils.INSTANCE;
            List<SFVerticalCacheData> list = this.$listOfVerticalCacheData;
            levelUpUtils.print("updateBulkVerticalData() size " + (list != null ? Boxing.boxInt(list.size()) : null));
            List<SFVerticalCacheData> list2 = this.$listOfVerticalCacheData;
            SFVerticalCacheManager sFVerticalCacheManager = this.this$0;
            for (SFVerticalCacheData sFVerticalCacheData : list2) {
                if (sFVerticalCacheData.isPersistent()) {
                    LevelUpUtils levelUpUtils2 = LevelUpUtils.INSTANCE;
                    levelUpUtils2.print("updateBulkVerticalData()isPersistent true");
                    levelUpUtils2.print("updateBulkVerticalData()isPersistent dataMap.containsKey(verticalCacheData.dataKey) " + sFVerticalCacheManager.dataMap.containsKey(sFVerticalCacheData.getDataKey()));
                    if (sFVerticalCacheManager.dataMap.containsKey(sFVerticalCacheData.getDataKey())) {
                        SFVerticalCacheData sFVerticalCacheData2 = (SFVerticalCacheData) sFVerticalCacheManager.dataMap.get(sFVerticalCacheData.getDataKey());
                        SFCacheDataType dataValue = sFVerticalCacheData2 != null ? sFVerticalCacheData2.getDataValue() : null;
                        levelUpUtils2.print("updateBulkVerticalData()  value == " + dataValue + " and  verticalCacheData.dataValue == " + sFVerticalCacheData.getDataValue());
                        if (!Intrinsics.areEqual(dataValue, sFVerticalCacheData.getDataValue())) {
                            booleanRef.element = sFVerticalCacheManager.updateVerticalDataInDB(sFVerticalCacheData) || booleanRef.element;
                        }
                    } else {
                        booleanRef.element = sFVerticalCacheManager.updateVerticalDataInDB(sFVerticalCacheData) || booleanRef.element;
                    }
                } else {
                    LevelUpUtils.INSTANCE.print("updateBulkVerticalData()isPersistent false");
                    Map map = sFVerticalCacheManager.dataMap;
                    Intrinsics.checkNotNullExpressionValue(map, "access$getDataMap$p(...)");
                    map.put(sFVerticalCacheData.getDataKey(), sFVerticalCacheData);
                    booleanRef.element = true;
                    sFVerticalCacheManager.logMsg("updateBulkVerticalData() called for " + sFVerticalCacheData + " , not isPersistent updating directly");
                }
                objectRef.element = size == 1 ? sFVerticalCacheData.getDataKey() : objectRef.element + sFVerticalCacheData.getDataKey() + ",";
            }
            LevelUpUtils levelUpUtils3 = LevelUpUtils.INSTANCE;
            levelUpUtils3.print("updateBulkVerticalData() checking if atleast one insertion in DB is successful " + booleanRef.element);
            this.this$0.logMsg("updateBulkVerticalData() checking if atleast one insertion in DB is successful " + booleanRef.element);
            if (booleanRef.element && Intrinsics.areEqual(this.$fireEventFlux, Boxing.boxBoolean(true))) {
                levelUpUtils3.print("updateBulkVerticalData() FIRE EVENT FLUX");
                this.this$0.logMsg("updateBulkVerticalData() FIRING EVENT FLUX!!!!");
                ?? RemoveSuffix = StringsKt.removeSuffix((String) objectRef.element, (CharSequence) ",");
                objectRef.element = RemoveSuffix;
                this.this$0.fireEventFluxForConfigRefetch(RemoveSuffix);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27511) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context context_delegate$lambda$4() {
        return SFArtifact.getInstance().getContext();
    }

    private final void deleteAllData(HashSet<String> excludedKeys) {
        try {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AnonymousClass1(excludedKeys, null), 3, null);
        } catch (Exception e10) {
            logMsg("deleteAllData() Exception " + e10);
            LevelUpUtils.INSTANCE.print("SFVerticalCacheManager deleteAllData() Exception " + e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fireEventFluxForConfigRefetch(String itemTag) {
        LevelUpUtils levelUpUtils = LevelUpUtils.INSTANCE;
        levelUpUtils.print("updateBulkVerticalData() fireEventFluxForConfigRefetch == " + itemTag);
        if (itemTag != null) {
            try {
                if (itemTag.length() != 0) {
                    levelUpUtils.print("updateBulkVerticalData()item tag is NOT null");
                    com.paytm.eventflux.sdk.N1vNRFSd n1vNRFSd = com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a;
                    EventType eventType = EventType.STOREFRONT_EVENT;
                    n1vNRFSd.yxejkub(this, CollectionsKt.listOf(eventType));
                    n1vNRFSd.uTIfLNK0(this, eventType, new SFEventModel(SFEventType.SF_WIDGET_LOCAL_REFRESH.INSTANCE, null, null, null, SFConstants.SF_CACHE_VIEW_TAG, itemTag, 14, null));
                    n1vNRFSd.bsO5Vo(this);
                    return;
                }
            } catch (Exception e10) {
                LevelUpUtils.INSTANCE.print("updateBulkVerticalData() fire event flux exception " + e10);
                logMsg("fireEventFluxForConfigRefetch() Exception " + e10);
                return;
            }
        }
        levelUpUtils.print("updateBulkVerticalData()item tag is null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleRemoveData(String key, Function1<? super Boolean, Unit> callback) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new C27491(key, this, callback, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prefetchVerticalCacheData$lambda$1(SFVerticalCacheManager sFVerticalCacheManager) {
        try {
            sFVerticalCacheManager.logMsg("prefetchVerticalCacheData() called for Vertical Cache Data " + sFVerticalCacheManager.dataMap);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            CacheItemDatabase.Companion companion = CacheItemDatabase.INSTANCE;
            Context context = INSTANCE.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "<get-context>(...)");
            for (SFVerticalCacheData sFVerticalCacheData : companion.getInstance(context).sfVerticalCacheDataDao().getAllItems()) {
                linkedHashMap.put(sFVerticalCacheData.getDataKey(), sFVerticalCacheData);
            }
            sFVerticalCacheManager.dataMap.putAll(linkedHashMap);
            sFVerticalCacheManager.isDbReadDone = true;
            sFVerticalCacheManager.logMsg("Vertical Items pre fetched from DB : " + sFVerticalCacheManager.dataMap);
        } catch (SQLiteCantOpenDatabaseException e10) {
            sFVerticalCacheManager.logMsg("prefetchVerticalCacheData() SQLiteCantOpenDatabaseException " + e10);
        } catch (Exception e11) {
            sFVerticalCacheManager.logMsg("prefetchVerticalCacheData() Exception " + e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean updateVerticalDataInDB(SFVerticalCacheData verticalCacheData) {
        long jInsertData;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (verticalCacheData.isPersistent()) {
                CacheItemDatabase.Companion companion2 = CacheItemDatabase.INSTANCE;
                Context context = INSTANCE.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "<get-context>(...)");
                jInsertData = companion2.getInstance(context).sfVerticalCacheDataDao().insertData(verticalCacheData);
            } else {
                jInsertData = 1;
            }
            if (jInsertData >= 1) {
                Map<String, SFVerticalCacheData> dataMap = this.dataMap;
                Intrinsics.checkNotNullExpressionValue(dataMap, "dataMap");
                dataMap.put(verticalCacheData.getDataKey(), verticalCacheData);
                logMsg("Data inserted in DB for " + verticalCacheData + ", updated dataMap");
            } else {
                logMsg("Not able to insert data in DB for " + verticalCacheData);
            }
            return jInsertData >= 1;
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(Result.m429constructorimpl(ResultKt.createFailure(th2)));
            if (thM432exceptionOrNullimpl != null) {
                logMsg("updateVerticalData() Exception " + thM432exceptionOrNullimpl);
            }
            return false;
        }
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return SFConstants.SF_VERTICAL_CACHE_MANAGER;
    }

    @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
    public Object getVerticalData(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        SFVerticalCacheData orDefault = this.dataMap.getOrDefault(key, null);
        if (orDefault != null) {
            return orDefault.getFormattedValue();
        }
        return null;
    }

    @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
    public SFCacheDataType getVerticalDataEnum(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        SFVerticalCacheData orDefault = this.dataMap.getOrDefault(key, null);
        if (orDefault != null) {
            return orDefault.getDataValue();
        }
        return null;
    }

    public final void logMsg(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final void prefetchVerticalCacheData() {
        net.one97.storefront.threading.Task.runOnIOThread(new Runnable() { // from class: net.one97.storefront.client.internal.RkdvoZ
            @Override // java.lang.Runnable
            public final void run() {
                SFVerticalCacheManager.prefetchVerticalCacheData$lambda$1(this.njNibPNp);
            }
        });
    }

    @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
    public void removeData(List<String> listOfKeys, Boolean fireEventFlux) {
        Intrinsics.checkNotNullParameter(listOfKeys, "listOfKeys");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new C27501(listOfKeys, fireEventFlux, this, null), 3, null);
    }

    @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
    public void updateVerticalData(List<SFVerticalCacheData> listOfVerticalCacheData, Boolean fireEventFlux) {
        Intrinsics.checkNotNullParameter(listOfVerticalCacheData, "listOfVerticalCacheData");
        logMsg("updateBulkVerticalData() called for viewTag " + listOfVerticalCacheData);
        LevelUpUtils.INSTANCE.print("updateBulkVerticalData() called for viewTag " + listOfVerticalCacheData + " and fireEventFlux == " + fireEventFlux);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new C27511(listOfVerticalCacheData, this, fireEventFlux, null), 3, null);
    }

    @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
    public void deleteAllVerticalCache(HashSet<String> excludedKeys) {
        Intrinsics.checkNotNullParameter(excludedKeys, "excludedKeys");
        deleteAllData(excludedKeys);
    }

    @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
    public void deleteAllVerticalCache() {
    }
}
