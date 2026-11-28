package com.paytm.sprint.sdk.sdui.platform;

import android.content.Context;
import android.content.res.AssetManager;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.sdui.JsonFileLoader;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\u0013R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/platform/PlatformJsonLoader;", "", "<init>", "()V", "context", "Landroid/content/Context;", "defaultLayoutFile", "", "defaultDataFile", "configureDefaultScreenJson", "", "layoutFileName", "dataFileName", "initialize", "loadLayoutJson", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadDataJson", "loadJsonByName", HawkEyeUtils.FILE_NAME, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlatformJsonLoader {
    private static Context context;
    public static final PlatformJsonLoader INSTANCE = new PlatformJsonLoader();
    private static String defaultLayoutFile = "landing_layout.json";
    private static String defaultDataFile = "landing_data.json";
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.platform.PlatformJsonLoader$loadDataJson$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.platform.PlatformJsonLoader$loadDataJson$2", f = "PlatformJsonLoader.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super String>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AssetManager assets;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Context context = PlatformJsonLoader.context;
                if (context != null && (assets = context.getAssets()) != null) {
                    InputStream inputStreamOpen = assets.open("json/" + PlatformJsonLoader.defaultDataFile);
                    if (inputStreamOpen != null) {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
                        try {
                            String text = TextStreamsKt.readText(bufferedReader);
                            CloseableKt.closeFinally(bufferedReader, null);
                            if (text != null) {
                                return text;
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(bufferedReader, th2);
                                throw th3;
                            }
                        }
                    }
                }
                return JsonFileLoader.INSTANCE.loadFallbackDataJson();
            } catch (Exception e10) {
                SprintLogger sprintLogger = SprintLogger.INSTANCE;
                SprintLogger.Level level = SprintLogger.Level.ERROR;
                if (sprintLogger.isEnabled(level)) {
                    sprintLogger.log(level, "PlatformJsonLoader", "Error loading " + PlatformJsonLoader.defaultDataFile + ": " + e10.getMessage());
                }
                return JsonFileLoader.INSTANCE.loadFallbackDataJson();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.platform.PlatformJsonLoader$loadJsonByName$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.platform.PlatformJsonLoader$loadJsonByName$2", f = "PlatformJsonLoader.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25382 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super String>, Object> {
        final /* synthetic */ String $fileName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25382(String str, Continuation<? super C25382> continuation) {
            super(2, continuation);
            this.$fileName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25382(this.$fileName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Context context = PlatformJsonLoader.context;
            if (context == null) {
                throw new IllegalStateException("PlatformJsonLoader not initialized");
            }
            String strRemovePrefix = StringsKt.removePrefix(this.$fileName, (CharSequence) "json/");
            InputStream inputStreamOpen = context.getAssets().open("json/" + strRemovePrefix);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
            try {
                String text = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                return text;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(bufferedReader, th2);
                    throw th3;
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
            return ((C25382) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.platform.PlatformJsonLoader$loadLayoutJson$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.platform.PlatformJsonLoader$loadLayoutJson$2", f = "PlatformJsonLoader.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25392 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super String>, Object> {
        int label;

        public C25392(Continuation<? super C25392> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25392(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AssetManager assets;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Context context = PlatformJsonLoader.context;
                if (context != null && (assets = context.getAssets()) != null) {
                    InputStream inputStreamOpen = assets.open("json/" + PlatformJsonLoader.defaultLayoutFile);
                    if (inputStreamOpen != null) {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
                        try {
                            String text = TextStreamsKt.readText(bufferedReader);
                            CloseableKt.closeFinally(bufferedReader, null);
                            if (text != null) {
                                return text;
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(bufferedReader, th2);
                                throw th3;
                            }
                        }
                    }
                }
                return JsonFileLoader.INSTANCE.loadFallbackLayoutJson();
            } catch (Exception e10) {
                SprintLogger sprintLogger = SprintLogger.INSTANCE;
                SprintLogger.Level level = SprintLogger.Level.ERROR;
                if (sprintLogger.isEnabled(level)) {
                    sprintLogger.log(level, "PlatformJsonLoader", "Error loading " + PlatformJsonLoader.defaultLayoutFile + ": " + e10.getMessage());
                }
                return JsonFileLoader.INSTANCE.loadFallbackLayoutJson();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
            return ((C25392) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private PlatformJsonLoader() {
    }

    public final void configureDefaultScreenJson(String layoutFileName, String dataFileName) {
        Intrinsics.checkNotNullParameter(layoutFileName, "layoutFileName");
        Intrinsics.checkNotNullParameter(dataFileName, "dataFileName");
        defaultLayoutFile = layoutFileName;
        defaultDataFile = dataFileName;
    }

    public final Object loadDataJson(Continuation<? super String> continuation) {
        return HicDZW.dUI84(Q5YIo.aXYSYCVY(), new AnonymousClass2(null), continuation);
    }

    public final Object loadJsonByName(String str, Continuation<? super String> continuation) {
        return HicDZW.dUI84(Q5YIo.aXYSYCVY(), new C25382(str, null), continuation);
    }

    public final Object loadLayoutJson(Continuation<? super String> continuation) {
        return HicDZW.dUI84(Q5YIo.aXYSYCVY(), new C25392(null), continuation);
    }

    public final void initialize(Context context2) {
        Intrinsics.checkNotNullParameter(context2, YXAkFhvmrjl.axNO);
        context = context2.getApplicationContext();
    }
}
