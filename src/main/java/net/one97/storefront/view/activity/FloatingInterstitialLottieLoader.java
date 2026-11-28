package net.one97.storefront.view.activity;

import android.content.Context;
import android.os.Handler;
import com.airbnb.lottie.BgOcqi;
import com.airbnb.lottie.LottieAnimationView;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.transcation.viewmodel.DirectFormItemType;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010JO\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\"\u0010#R \u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020 0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R$\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lnet/one97/storefront/view/activity/FloatingInterstitialLottieLoader;", "", "<init>", "()V", "", "url", "Lcom/airbnb/lottie/HicDZW;", "composition", "", "storePreload", "(Ljava/lang/String;Lcom/airbnb/lottie/HicDZW;)V", "consumePreload", "(Ljava/lang/String;)Lcom/airbnb/lottie/HicDZW;", "Landroid/content/Context;", "context", "fetchCompositionSync", "(Landroid/content/Context;Ljava/lang/String;)Lcom/airbnb/lottie/HicDZW;", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieView", "", SFConstants.LOOP, "Ljava/util/function/BooleanSupplier;", "isActive", "Ljava/lang/Runnable;", "onFirstFrame", "Ljava/util/function/Consumer;", "", "onError", "play", "(Lcom/airbnb/lottie/LottieAnimationView;Landroid/content/Context;Ljava/lang/String;ZLjava/util/function/BooleanSupplier;Ljava/lang/Runnable;Ljava/util/function/Consumer;)V", DirectFormItemType.CANCEL, "(Lcom/airbnb/lottie/LottieAnimationView;)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "sessionActive", "isSessionActive", "(Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/function/BooleanSupplier;)Z", "Ljava/util/concurrent/ConcurrentHashMap;", "activeSessions", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlin/Pair;", "preloadEntry", "Lkotlin/Pair;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FloatingInterstitialLottieLoader {
    private static volatile Pair<String, ? extends com.airbnb.lottie.HicDZW> preloadEntry;
    public static final FloatingInterstitialLottieLoader INSTANCE = new FloatingInterstitialLottieLoader();
    private static final ConcurrentHashMap<LottieAnimationView, AtomicBoolean> activeSessions = new ConcurrentHashMap<>();
    public static final int $stable = 8;

    private FloatingInterstitialLottieLoader() {
    }

    @JvmStatic
    public static final void cancel(LottieAnimationView lottieView) {
        Intrinsics.checkNotNullParameter(lottieView, "lottieView");
        AtomicBoolean atomicBooleanRemove = activeSessions.remove(lottieView);
        if (atomicBooleanRemove != null) {
            atomicBooleanRemove.set(false);
        }
        Handler handler = lottieView.getHandler();
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        lottieView.removeAllLottieOnCompositionLoadedListener();
        lottieView.cancelAnimation();
    }

    private final com.airbnb.lottie.HicDZW consumePreload(String url) {
        Pair<String, ? extends com.airbnb.lottie.HicDZW> pair = preloadEntry;
        if (pair == null) {
            return null;
        }
        preloadEntry = null;
        if (Intrinsics.areEqual(pair.getFirst(), url)) {
            return pair.getSecond();
        }
        return null;
    }

    @JvmStatic
    public static final com.airbnb.lottie.HicDZW fetchCompositionSync(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt.isBlank(url)) {
            return null;
        }
        return (com.airbnb.lottie.HicDZW) com.airbnb.lottie.AXWzg4r.egsKh(context.getApplicationContext(), url, url).aXYSYCVY();
    }

    private final boolean isSessionActive(AtomicBoolean sessionActive, BooleanSupplier isActive) {
        return sessionActive.get() && isActive.getAsBoolean();
    }

    @JvmStatic
    public static final void play(final LottieAnimationView lottieView, final Context context, final String url, boolean loop, final BooleanSupplier isActive, final Runnable onFirstFrame, final Consumer<Throwable> onError) {
        Intrinsics.checkNotNullParameter(lottieView, "lottieView");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(isActive, "isActive");
        Intrinsics.checkNotNullParameter(onFirstFrame, "onFirstFrame");
        Intrinsics.checkNotNullParameter(onError, "onError");
        if (StringsKt.isBlank(url)) {
            onError.accept(new IllegalArgumentException("Lottie url is empty"));
            return;
        }
        cancel(lottieView);
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        activeSessions.put(lottieView, atomicBoolean);
        lottieView.setRepeatCount(loop ? -1 : 0);
        new Thread(new Runnable() { // from class: net.one97.storefront.view.activity.O5Z56VT6
            @Override // java.lang.Runnable
            public final void run() {
                FloatingInterstitialLottieLoader.play$lambda$3(atomicBoolean, isActive, url, context, lottieView, onError, onFirstFrame);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void play$lambda$3(AtomicBoolean atomicBoolean, BooleanSupplier booleanSupplier, String str, Context context, LottieAnimationView lottieAnimationView, Consumer consumer, final Runnable runnable) {
        final AtomicBoolean atomicBoolean2;
        final BooleanSupplier booleanSupplier2;
        final LottieAnimationView lottieAnimationView2;
        final Consumer consumer2;
        final Throwable th2;
        try {
            FloatingInterstitialLottieLoader floatingInterstitialLottieLoader = INSTANCE;
            if (!floatingInterstitialLottieLoader.isSessionActive(atomicBoolean, booleanSupplier)) {
                return;
            }
            com.airbnb.lottie.HicDZW hicDZWConsumePreload = floatingInterstitialLottieLoader.consumePreload(str);
            if (hicDZWConsumePreload == null) {
                try {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    hicDZWConsumePreload = fetchCompositionSync(applicationContext, str);
                } catch (Throwable th3) {
                    th2 = th3;
                    atomicBoolean2 = atomicBoolean;
                    booleanSupplier2 = booleanSupplier;
                    lottieAnimationView2 = lottieAnimationView;
                    consumer2 = consumer;
                }
            }
            final com.airbnb.lottie.HicDZW hicDZW = hicDZWConsumePreload;
            if (!floatingInterstitialLottieLoader.isSessionActive(atomicBoolean, booleanSupplier)) {
                return;
            }
            atomicBoolean2 = atomicBoolean;
            booleanSupplier2 = booleanSupplier;
            lottieAnimationView2 = lottieAnimationView;
            consumer2 = consumer;
            try {
                lottieAnimationView2.post(new Runnable() { // from class: net.one97.storefront.view.activity.AXWzg4r
                    @Override // java.lang.Runnable
                    public final void run() {
                        FloatingInterstitialLottieLoader.play$lambda$3$lambda$1(atomicBoolean2, booleanSupplier2, hicDZW, consumer2, lottieAnimationView2, runnable);
                    }
                });
                return;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            atomicBoolean2 = atomicBoolean;
            booleanSupplier2 = booleanSupplier;
            lottieAnimationView2 = lottieAnimationView;
            consumer2 = consumer;
        }
        th2 = th;
        lottieAnimationView2.post(new Runnable() { // from class: net.one97.storefront.view.activity.JmXmcSi
            @Override // java.lang.Runnable
            public final void run() {
                FloatingInterstitialLottieLoader.play$lambda$3$lambda$2(atomicBoolean2, booleanSupplier2, consumer2, th2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void play$lambda$3$lambda$1(final AtomicBoolean atomicBoolean, final BooleanSupplier booleanSupplier, com.airbnb.lottie.HicDZW hicDZW, Consumer consumer, LottieAnimationView lottieAnimationView, final Runnable runnable) {
        if (INSTANCE.isSessionActive(atomicBoolean, booleanSupplier)) {
            if (hicDZW == null) {
                consumer.accept(null);
                return;
            }
            try {
                lottieAnimationView.addLottieOnCompositionLoadedListener(new BgOcqi() { // from class: net.one97.storefront.view.activity.NUIvmoc
                    @Override // com.airbnb.lottie.BgOcqi
                    public final void nuVNgEgU(com.airbnb.lottie.HicDZW hicDZW2) {
                        FloatingInterstitialLottieLoader.play$lambda$3$lambda$1$lambda$0(atomicBoolean, booleanSupplier, runnable, hicDZW2);
                    }
                });
                lottieAnimationView.setComposition(hicDZW);
                lottieAnimationView.playAnimation();
            } catch (Exception e10) {
                if (INSTANCE.isSessionActive(atomicBoolean, booleanSupplier)) {
                    consumer.accept(e10);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void play$lambda$3$lambda$1$lambda$0(AtomicBoolean atomicBoolean, BooleanSupplier booleanSupplier, Runnable runnable, com.airbnb.lottie.HicDZW hicDZW) {
        if (INSTANCE.isSessionActive(atomicBoolean, booleanSupplier)) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void play$lambda$3$lambda$2(AtomicBoolean atomicBoolean, BooleanSupplier booleanSupplier, Consumer consumer, Throwable th2) {
        if (INSTANCE.isSessionActive(atomicBoolean, booleanSupplier)) {
            consumer.accept(th2);
        }
    }

    @JvmStatic
    public static final void storePreload(String url, com.airbnb.lottie.HicDZW composition) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(composition, "composition");
        preloadEntry = new Pair<>(url, composition);
    }
}
