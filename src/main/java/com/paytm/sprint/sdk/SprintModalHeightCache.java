package com.paytm.sprint.sdk;

import android.content.Context;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import n6gcj6.sMYe.vCeOCsg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\b\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0013J'\u0010\u0019\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010 \u001a\u00020\u001d2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001c\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\"\u0010$\u001a\u0004\u0018\u00010\u00142\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b$\u0010%J0\u0010(\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u001dH\u0086@¢\u0006\u0004\b(\u0010)J\r\u0010+\u001a\u00020*¢\u0006\u0004\b+\u0010\u0003R%\u00102\u001a\b\u0012\u0004\u0012\u00020-0,*\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00106\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b6\u00107R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u0005088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lcom/paytm/sprint/sdk/SprintModalHeightCache;", "", "<init>", "()V", "", "", p497q7.SFMiYa.EXTRAS, "dataInline", "inlineDataKeySegment", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;", "input", "hashString", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/paytm/sprint/sdk/SprintModel;", "model", "modalType", "generateCacheKey", "(Lcom/paytm/sprint/sdk/SprintModel;Ljava/lang/String;)Ljava/lang/String;", "Lcom/paytm/sprint/sdk/SprintModelParcelable;", "(Lcom/paytm/sprint/sdk/SprintModelParcelable;Ljava/lang/String;)Ljava/lang/String;", "", "cachedHeightPx", "", "loadingFraction", "screenHeightPx", "resolveModalSeedHeightPx", "(Ljava/lang/Integer;FI)I", "currentHeight", "newHeight", "", "decideSave$sprint_sdk_release", "(Ljava/lang/Integer;I)Z", "decideSave", "Landroid/content/Context;", "context", "cacheKey", "getHeight", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "heightPx", "isNetworkRender", "saveHeight", "(Landroid/content/Context;Ljava/lang/String;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "clearSessionTracking", "Landroidx/datastore/core/HicDZW;", "Landroidx/datastore/preferences/core/XbU7b;", "dataStore$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getDataStore", "(Landroid/content/Context;)Landroidx/datastore/core/HicDZW;", "dataStore", "Llb/MY3jR;", "mutex", "Llb/MY3jR;", "INLINE_DATA_HASH_EXTRA", "Ljava/lang/String;", "", "networkSavedKeys", "Ljava/util/Set;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintModalHeightCache {
    public static final String INLINE_DATA_HASH_EXTRA = "inline_data_hash";
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property2(new PropertyReference2Impl(SprintModalHeightCache.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};
    public static final SprintModalHeightCache INSTANCE = new SprintModalHeightCache();

    /* JADX INFO: renamed from: dataStore$delegate, reason: from kotlin metadata */
    private static final ReadOnlyProperty dataStore = androidx.datastore.preferences.MY3jR.aXYSYCVY("sprint_modal_heights", null, null, null, 14, null);
    private static final p349lb.MY3jR mutex = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
    private static final Set<String> networkSavedKeys = new LinkedHashSet();
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintModalHeightCache$getHeight$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintModalHeightCache", f = "SprintModalHeightCache.kt", i = {}, l = {147}, m = "getHeight", n = {}, s = {})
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
            return SprintModalHeightCache.this.getHeight(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintModalHeightCache$saveHeight$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintModalHeightCache", f = "SprintModalHeightCache.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {239, 180, 196}, m = "saveHeight", n = {"context", "cacheKey", "$this$withLock_u24default$iv", "heightPx", "isNetworkRender", "context", "cacheKey", "$this$withLock_u24default$iv", "key", "heightPx", "isNetworkRender", "cacheKey", "$this$withLock_u24default$iv", "currentHeight", "heightPx", "isNetworkRender"}, s = {"L$0", "L$1", "L$2", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "I$0", "Z$0", "L$0", "L$1", "L$2", "I$0", "Z$0"})
    public static final class C24491 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C24491(Continuation<? super C24491> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SprintModalHeightCache.this.saveHeight(null, null, 0, false, this);
        }
    }

    private SprintModalHeightCache() {
    }

    private final androidx.datastore.core.HicDZW getDataStore(Context context) {
        return (androidx.datastore.core.HicDZW) dataStore.getValue(context, $$delegatedProperties[0]);
    }

    private final String hashString(String input) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = input.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNull(bArrDigest);
        return CollectionsKt.joinToString$default(ArraysKt.take(bArrDigest, 16), "", null, null, 0, null, new Function1() { // from class: com.paytm.sprint.sdk.RNKsLmd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SprintModalHeightCache.hashString$lambda$8(((Byte) obj).byteValue());
            }
        }, 30, null);
    }

    private final String inlineDataKeySegment(Map<String, String> extras, String dataInline) {
        String str = extras.get(INLINE_DATA_HASH_EXTRA);
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        return dataInline != null ? INSTANCE.hashString(dataInline) : "";
    }

    public final void clearSessionTracking() {
        networkSavedKeys.clear();
    }

    public final boolean decideSave$sprint_sdk_release(Integer currentHeight, int newHeight) {
        return currentHeight == null || currentHeight.intValue() != newHeight;
    }

    public final String generateCacheKey(SprintModel model, String modalType) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(modalType, "modalType");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(modalType);
        sb2.append("|");
        sb2.append(model.getLayout().getLayoutUrl());
        sb2.append("|");
        sb2.append(model.getData().getDataUrl());
        sb2.append("|");
        sb2.append(INSTANCE.inlineDataKeySegment(model.getExtras(), model.getData().getDataInline()));
        sb2.append("|");
        for (Map.Entry entry : CollectionsKt.sortedWith(model.getExtras().entrySet(), new Comparator() { // from class: com.paytm.sprint.sdk.SprintModalHeightCache$generateCacheKey$lambda$4$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return ComparisonsKt.compareValues((String) ((Map.Entry) t10).getKey(), (String) ((Map.Entry) t11).getKey());
            }
        })) {
            sb2.append(((String) entry.getKey()) + p497q7.SFMiYa.EQUAL_TO + ((String) entry.getValue()) + ";");
        }
        return hashString(sb2.toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getHeight(Context context, String str, Continuation<? super Integer> continuation) {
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
        Object objMK94T = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass1.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objMK94T);
                final androidx.datastore.preferences.core.XbU7b.MY3jR mY3jRIvfTYNl = androidx.datastore.preferences.core.HicDZW.ivfTYNl(str);
                final kotlinx.coroutines.flow.HicDZW data = getDataStore(context).getData();
                kotlinx.coroutines.flow.HicDZW hicDZW = new kotlinx.coroutines.flow.HicDZW() { // from class: com.paytm.sprint.sdk.SprintModalHeightCache$getHeight$$inlined$map$1

                    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintModalHeightCache$getHeight$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Obfuscated */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements kotlinx.coroutines.flow.JQAVH {
                        final /* synthetic */ androidx.datastore.preferences.core.XbU7b.MY3jR $key$inlined;
                        final /* synthetic */ kotlinx.coroutines.flow.JQAVH $this_unsafeFlow;

                        /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintModalHeightCache$getHeight$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        @DebugMetadata(c = "com.paytm.sprint.sdk.SprintModalHeightCache$getHeight$$inlined$map$1$2", f = "SprintModalHeightCache.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(kotlinx.coroutines.flow.JQAVH jqavh, androidx.datastore.preferences.core.XbU7b.MY3jR mY3jR) {
                            this.$this_unsafeFlow = jqavh;
                            this.$key$inlined = mY3jR;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.JQAVH
                        public final Object emit(Object obj, Continuation continuation) {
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
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i11 = anonymousClass1.label;
                            if (i11 == 0) {
                                ResultKt.throwOnFailure(obj2);
                                kotlinx.coroutines.flow.JQAVH jqavh = this.$this_unsafeFlow;
                                Object objAXYSYCVY = ((androidx.datastore.preferences.core.XbU7b) obj).aXYSYCVY(this.$key$inlined);
                                anonymousClass1.label = 1;
                                if (jqavh.emit(objAXYSYCVY, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i11 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.HicDZW
                    public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation2) {
                        Object objCollect = data.collect(new AnonymousClass2(jqavh, mY3jRIvfTYNl), continuation2);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
                anonymousClass1.label = 1;
                objMK94T = kotlinx.coroutines.flow.Lx1jI.mK94T(hicDZW, anonymousClass1);
                if (objMK94T == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objMK94T);
            }
            return (Integer) objMK94T;
        } catch (Exception unused) {
            return null;
        }
    }

    public final int resolveModalSeedHeightPx(Integer cachedHeightPx, float loadingFraction, int screenHeightPx) {
        return (cachedHeightPx == null || cachedHeightPx.intValue() <= 0) ? (int) (screenHeightPx * loadingFraction) : cachedHeightPx.intValue();
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0123 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:23:0x006b, B:44:0x0110, B:48:0x0119, B:51:0x0123, B:52:0x0128, B:54:0x0146), top: B:76:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0164  */
    /* JADX WARN: Code duplicated, block: B:59:0x016b A[Catch: all -> 0x0049, Exception -> 0x004c, TRY_ENTER, TryCatch #1 {Exception -> 0x004c, blocks: (B:14:0x0044, B:59:0x016b, B:65:0x017b), top: B:77:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0172  */
    /* JADX WARN: Code duplicated, block: B:62:0x0175  */
    /* JADX WARN: Code duplicated, block: B:64:0x0179  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:84:0x0146 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final Object saveHeight(Context context, String str, int i10, boolean z10, Continuation<? super Boolean> continuation) throws Throwable {
        C24491 c24491;
        String str2;
        int i11;
        boolean z11;
        Context context2;
        p349lb.MY3jR mY3jR;
        p349lb.MY3jR mY3jR2;
        final androidx.datastore.preferences.core.XbU7b.MY3jR mY3jRIvfTYNl;
        int i12;
        p349lb.MY3jR mY3jR3;
        boolean z12;
        String str3;
        androidx.datastore.preferences.core.XbU7b.MY3jR mY3jR4;
        Integer num;
        SprintModalHeightCache sprintModalHeightCache;
        int i13;
        String str4;
        androidx.datastore.core.HicDZW dataStore2;
        SprintModalHeightCache$saveHeight$2$1 sprintModalHeightCache$saveHeight$2$1;
        Object obj;
        boolean z13;
        boolean z14;
        String str5;
        if (continuation instanceof C24491) {
            c24491 = (C24491) continuation;
            int i14 = c24491.label;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c24491.label = i14 - Integer.MIN_VALUE;
            } else {
                c24491 = new C24491(continuation);
            }
        } else {
            c24491 = new C24491(continuation);
        }
        Object obj2 = c24491.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i15 = c24491.label;
        try {
            if (i15 == 0) {
                ResultKt.throwOnFailure(obj2);
                p349lb.MY3jR mY3jR5 = mutex;
                c24491.L$0 = context;
                str2 = str;
                c24491.L$1 = str2;
                c24491.L$2 = mY3jR5;
                i11 = i10;
                c24491.I$0 = i11;
                z11 = z10;
                c24491.Z$0 = z11;
                c24491.label = 1;
                if (mY3jR5.osx7Pl0E(null, c24491) != coroutine_suspended) {
                    context2 = context;
                    mY3jR = mY3jR5;
                }
                return coroutine_suspended;
            }
            if (i15 == 1) {
                boolean z15 = c24491.Z$0;
                int i16 = c24491.I$0;
                p349lb.MY3jR mY3jR6 = (p349lb.MY3jR) c24491.L$2;
                String str6 = (String) c24491.L$1;
                context2 = (Context) c24491.L$0;
                ResultKt.throwOnFailure(obj2);
                z11 = z15;
                mY3jR = mY3jR6;
                i11 = i16;
                str2 = str6;
            } else {
                if (i15 != 2) {
                    if (i15 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z13 = c24491.Z$0;
                    i13 = c24491.I$0;
                    obj = (Integer) c24491.L$2;
                    mY3jR2 = (p349lb.MY3jR) c24491.L$1;
                    str4 = (String) c24491.L$0;
                    try {
                        try {
                            ResultKt.throwOnFailure(obj2);
                            if (z13) {
                                networkSavedKeys.add(str4);
                            }
                            if (obj == null) {
                                str5 = "first-save";
                            } else {
                                str5 = "height-changed";
                            }
                            if (obj == null) {
                                obj = "none";
                            }
                            SprintModalHeightCacheKt.logModalHeight("saved " + i13 + "px (was " + obj + ", reason=" + str5 + ") network=" + z13 + " key=" + str4);
                            z14 = true;
                        } catch (Throwable th2) {
                            th = th2;
                            mY3jR2.dUI84(null);
                            throw th;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        SprintModalHeightCacheKt.logModalHeight("save FAILED " + i13 + "px key=" + str4 + " err=" + e.getMessage());
                        z14 = false;
                    }
                    Boolean boolBoxBoolean = Boxing.boxBoolean(z14);
                    mY3jR2.dUI84(null);
                    return boolBoxBoolean;
                }
                z12 = c24491.Z$0;
                i12 = c24491.I$0;
                mY3jR4 = (androidx.datastore.preferences.core.XbU7b.MY3jR) c24491.L$3;
                mY3jR3 = (p349lb.MY3jR) c24491.L$2;
                str3 = (String) c24491.L$1;
                context2 = (Context) c24491.L$0;
                try {
                    try {
                        ResultKt.throwOnFailure(obj2);
                        num = (Integer) obj2;
                    } catch (Exception unused) {
                        num = null;
                    }
                    sprintModalHeightCache = INSTANCE;
                    if (!sprintModalHeightCache.decideSave$sprint_sdk_release(num, i12)) {
                        if (z12) {
                            networkSavedKeys.add(str3);
                        }
                        SprintModalHeightCacheKt.logModalHeight("save skipped (unchanged " + i12 + "px) key=" + str3);
                        mY3jR2 = mY3jR3;
                        z14 = false;
                        Boolean boolBoxBoolean2 = Boxing.boxBoolean(z14);
                        mY3jR2.dUI84(null);
                        return boolBoxBoolean2;
                    }
                    try {
                        dataStore2 = sprintModalHeightCache.getDataStore(context2);
                        sprintModalHeightCache$saveHeight$2$1 = new SprintModalHeightCache$saveHeight$2$1(mY3jR4, i12, null);
                        c24491.L$0 = str3;
                        c24491.L$1 = mY3jR3;
                        c24491.L$2 = num;
                        c24491.L$3 = null;
                        c24491.I$0 = i12;
                        c24491.Z$0 = z12;
                        c24491.label = 3;
                        if (androidx.datastore.preferences.core.JQAVH.eszJ2B0a(dataStore2, sprintModalHeightCache$saveHeight$2$1, c24491) != coroutine_suspended) {
                            obj = num;
                            z13 = z12;
                            i13 = i12;
                            mY3jR2 = mY3jR3;
                            str4 = str3;
                            if (z13) {
                                networkSavedKeys.add(str4);
                            }
                            if (obj == null) {
                                str5 = "first-save";
                            } else {
                                str5 = "height-changed";
                            }
                            if (obj == null) {
                                obj = "none";
                            }
                            SprintModalHeightCacheKt.logModalHeight("saved " + i13 + "px (was " + obj + ", reason=" + str5 + ") network=" + z13 + " key=" + str4);
                            z14 = true;
                            Boolean boolBoxBoolean3 = Boxing.boxBoolean(z14);
                            mY3jR2.dUI84(null);
                            return boolBoxBoolean3;
                        }
                        return coroutine_suspended;
                    } catch (Exception e11) {
                        e = e11;
                        i13 = i12;
                        mY3jR2 = mY3jR3;
                        str4 = str3;
                        SprintModalHeightCacheKt.logModalHeight("save FAILED " + i13 + "px key=" + str4 + " err=" + e.getMessage());
                        z14 = false;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    mY3jR2 = mY3jR3;
                    mY3jR2.dUI84(null);
                    throw th;
                }
            }
            if (!z11) {
                try {
                    if (networkSavedKeys.contains(str2)) {
                        SprintModalHeightCacheKt.logModalHeight("save skipped (network precedence) " + i11 + "px key=" + str2);
                        mY3jR2 = mY3jR;
                    }
                    z14 = false;
                    Boolean boolBoxBoolean4 = Boxing.boxBoolean(z14);
                    mY3jR2.dUI84(null);
                    return boolBoxBoolean4;
                } catch (Throwable th4) {
                    th = th4;
                    mY3jR2 = mY3jR;
                    mY3jR2.dUI84(null);
                    throw th;
                }
            }
            final kotlinx.coroutines.flow.HicDZW data = INSTANCE.getDataStore(context2).getData();
            kotlinx.coroutines.flow.HicDZW hicDZW = new kotlinx.coroutines.flow.HicDZW() { // from class: com.paytm.sprint.sdk.SprintModalHeightCache$saveHeight$lambda$11$$inlined$map$1

                /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintModalHeightCache$saveHeight$lambda$11$$inlined$map$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Obfuscated */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements kotlinx.coroutines.flow.JQAVH {
                    final /* synthetic */ androidx.datastore.preferences.core.XbU7b.MY3jR $key$inlined;
                    final /* synthetic */ kotlinx.coroutines.flow.JQAVH $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintModalHeightCache$saveHeight$lambda$11$$inlined$map$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintModalHeightCache$saveHeight$lambda$11$$inlined$map$1$2", f = "SprintModalHeightCache.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(kotlinx.coroutines.flow.JQAVH jqavh, androidx.datastore.preferences.core.XbU7b.MY3jR mY3jR) {
                        this.$this_unsafeFlow = jqavh;
                        this.$key$inlined = mY3jR;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.JQAVH
                    public final Object emit(Object obj, Continuation continuation) {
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
                        Object obj2 = anonymousClass1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i11 = anonymousClass1.label;
                        if (i11 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            kotlinx.coroutines.flow.JQAVH jqavh = this.$this_unsafeFlow;
                            Object objAXYSYCVY = ((androidx.datastore.preferences.core.XbU7b) obj).aXYSYCVY(this.$key$inlined);
                            anonymousClass1.label = 1;
                            if (jqavh.emit(objAXYSYCVY, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlinx.coroutines.flow.HicDZW
                public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation2) {
                    Object objCollect = data.collect(new AnonymousClass2(jqavh, mY3jRIvfTYNl), continuation2);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            };
            c24491.L$0 = context2;
            c24491.L$1 = str2;
            c24491.L$2 = mY3jR;
            c24491.L$3 = mY3jRIvfTYNl;
            c24491.I$0 = i11;
            c24491.Z$0 = z11;
            c24491.label = 2;
            Object objMK94T = kotlinx.coroutines.flow.Lx1jI.mK94T(hicDZW, c24491);
            if (objMK94T != coroutine_suspended) {
                String str7 = str2;
                mY3jR4 = mY3jRIvfTYNl;
                obj2 = objMK94T;
                i12 = i11;
                mY3jR3 = mY3jR;
                z12 = z11;
                str3 = str7;
                num = (Integer) obj2;
                sprintModalHeightCache = INSTANCE;
                if (!sprintModalHeightCache.decideSave$sprint_sdk_release(num, i12)) {
                    if (z12) {
                        networkSavedKeys.add(str3);
                    }
                    SprintModalHeightCacheKt.logModalHeight("save skipped (unchanged " + i12 + "px) key=" + str3);
                    mY3jR2 = mY3jR3;
                    z14 = false;
                    Boolean boolBoxBoolean5 = Boxing.boxBoolean(z14);
                    mY3jR2.dUI84(null);
                    return boolBoxBoolean5;
                }
                dataStore2 = sprintModalHeightCache.getDataStore(context2);
                sprintModalHeightCache$saveHeight$2$1 = new SprintModalHeightCache$saveHeight$2$1(mY3jR4, i12, null);
                c24491.L$0 = str3;
                c24491.L$1 = mY3jR3;
                c24491.L$2 = num;
                c24491.L$3 = null;
                c24491.I$0 = i12;
                c24491.Z$0 = z12;
                c24491.label = 3;
                if (androidx.datastore.preferences.core.JQAVH.eszJ2B0a(dataStore2, sprintModalHeightCache$saveHeight$2$1, c24491) != coroutine_suspended) {
                    obj = num;
                    z13 = z12;
                    i13 = i12;
                    mY3jR2 = mY3jR3;
                    str4 = str3;
                    if (z13) {
                        networkSavedKeys.add(str4);
                    }
                    if (obj == null) {
                        str5 = "first-save";
                    } else {
                        str5 = "height-changed";
                    }
                    if (obj == null) {
                        obj = "none";
                    }
                    SprintModalHeightCacheKt.logModalHeight("saved " + i13 + "px (was " + obj + ", reason=" + str5 + ") network=" + z13 + " key=" + str4);
                    z14 = true;
                    Boolean boolBoxBoolean6 = Boxing.boxBoolean(z14);
                    mY3jR2.dUI84(null);
                    return boolBoxBoolean6;
                }
            }
        } catch (Exception unused2) {
            i12 = i11;
            mY3jR3 = mY3jR;
            z12 = z11;
            str3 = str2;
            mY3jR4 = mY3jRIvfTYNl;
            num = null;
        }
        mY3jRIvfTYNl = androidx.datastore.preferences.core.HicDZW.ivfTYNl(str2);
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence hashString$lambda$8(byte b10) {
        String str = String.format(vCeOCsg.DNjrZtmR, Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String generateCacheKey(SprintModelParcelable model, String modalType) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(modalType, "modalType");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(modalType);
        sb2.append("|");
        sb2.append(model.getLayoutUrl());
        sb2.append("|");
        sb2.append(model.getDataUrl());
        sb2.append("|");
        sb2.append(INSTANCE.inlineDataKeySegment(model.getExtras(), model.getDataInline()));
        sb2.append("|");
        for (Map.Entry entry : CollectionsKt.sortedWith(model.getExtras().entrySet(), new Comparator() { // from class: com.paytm.sprint.sdk.SprintModalHeightCache$generateCacheKey$lambda$7$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return ComparisonsKt.compareValues((String) ((Map.Entry) t10).getKey(), (String) ((Map.Entry) t11).getKey());
            }
        })) {
            sb2.append(((String) entry.getKey()) + p497q7.SFMiYa.EQUAL_TO + ((String) entry.getValue()) + ";");
        }
        return hashString(sb2.toString());
    }
}
