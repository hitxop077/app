package net.one97.storefront.view.viewholder;

import android.content.Context;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.utils.LogUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.view.viewholder.LottieInlineVHKt$LottiePlayer$4$1", f = "LottieInlineVH.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class LottieInlineVHKt$LottiePlayer$4$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ androidx.compose.runtime.FjjWA4N $isCompositionLoaded$delegate;
    final /* synthetic */ boolean $isLoop;
    final /* synthetic */ androidx.compose.runtime.FjjWA4N $lottieView$delegate;
    final /* synthetic */ Function0<Unit> $onLottieLoaded;
    final /* synthetic */ String $url;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieInlineVHKt$LottiePlayer$4$1(Context context, String str, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, boolean z10, Function0<Unit> function0, Continuation<? super LottieInlineVHKt$LottiePlayer$4$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$url = str;
        this.$isCompositionLoaded$delegate = fjjWA4N;
        this.$lottieView$delegate = fjjWA4N2;
        this.$isLoop = z10;
        this.$onLottieLoaded = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10, Function0 function0, androidx.compose.runtime.FjjWA4N fjjWA4N2, com.airbnb.lottie.HicDZW hicDZW) {
        LottieAnimationView lottieAnimationViewLottiePlayer$lambda$20 = LottieInlineVHKt.LottiePlayer$lambda$20(fjjWA4N);
        if (lottieAnimationViewLottiePlayer$lambda$20 != null) {
            lottieAnimationViewLottiePlayer$lambda$20.setComposition(hicDZW);
            lottieAnimationViewLottiePlayer$lambda$20.setRepeatCount(z10 ? -1 : 0);
            LottieInlineVHKt.LottiePlayer$lambda$24(fjjWA4N2, true);
            lottieAnimationViewLottiePlayer$lambda$20.playAnimation();
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$2(String str, Throwable th2) {
        LogUtils.e("LottieInlineVH", "Failed to load Lottie from " + str, th2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LottieInlineVHKt$LottiePlayer$4$1(this.$context, this.$url, this.$isCompositionLoaded$delegate, this.$lottieView$delegate, this.$isLoop, this.$onLottieLoaded, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Context context;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        LottieInlineVHKt.LottiePlayer$lambda$24(this.$isCompositionLoaded$delegate, false);
        SFArtifact sFArtifact = SFArtifact.getInstance();
        if (sFArtifact == null || (context = sFArtifact.getContext()) == null) {
            context = this.$context;
        }
        String str = this.$url;
        com.airbnb.lottie.ZTkvew3 zTkvew3Z3luKc = com.airbnb.lottie.AXWzg4r.z3luKc(context, str, str);
        final androidx.compose.runtime.FjjWA4N fjjWA4N = this.$lottieView$delegate;
        final boolean z10 = this.$isLoop;
        final Function0<Unit> function0 = this.$onLottieLoaded;
        final androidx.compose.runtime.FjjWA4N fjjWA4N2 = this.$isCompositionLoaded$delegate;
        com.airbnb.lottie.ZTkvew3 zTkvew3ZDWsfFRp = zTkvew3Z3luKc.zDWsfFRp(new com.airbnb.lottie.YcaGN() { // from class: net.one97.storefront.view.viewholder.LzHtV
            @Override // com.airbnb.lottie.YcaGN
            public final void onResult(Object obj2) {
                LottieInlineVHKt$LottiePlayer$4$1.invokeSuspend$lambda$1(fjjWA4N, z10, function0, fjjWA4N2, (com.airbnb.lottie.HicDZW) obj2);
            }
        });
        final String str2 = this.$url;
        zTkvew3ZDWsfFRp.eLbhX59K(new com.airbnb.lottie.YcaGN() { // from class: net.one97.storefront.view.viewholder.ANa7XE
            @Override // com.airbnb.lottie.YcaGN
            public final void onResult(Object obj2) {
                LottieInlineVHKt$LottiePlayer$4$1.invokeSuspend$lambda$2(str2, (Throwable) obj2);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((LottieInlineVHKt$LottiePlayer$4$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
