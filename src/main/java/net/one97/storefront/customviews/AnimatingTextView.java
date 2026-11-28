package net.one97.storefront.customviews;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.utils.LogUtils;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0017\u0018\u0000 42\u00020\u0001:\u00014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020&J\u0006\u0010(\u001a\u00020&J\u0006\u0010)\u001a\u00020&J\b\u0010*\u001a\u00020&H\u0014J\b\u0010+\u001a\u00020&H\u0014J\u001e\u0010,\u001a\u00020&2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010J\u000e\u0010-\u001a\u00020&2\u0006\u0010\"\u001a\u00020!J\u0012\u0010.\u001a\u00020&2\b\u0010/\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010.\u001a\u00020&H\u0004J\b\u00100\u001a\u00020\u001cH\u0002J\b\u00101\u001a\u00020&H\u0002J\u000e\u00102\u001a\u00020&2\u0006\u00103\u001a\u00020\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lnet/one97/storefront/customviews/AnimatingTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getAttrs", "()Landroid/util/AttributeSet;", "fadeInAnimation", "Landroid/view/animation/Animation;", "fadeOutAnimation", "texts", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getTexts", "()Ljava/util/ArrayList;", "setTexts", "(Ljava/util/ArrayList;)V", "animHandler", "Landroid/os/Handler;", "getAnimHandler", "()Landroid/os/Handler;", "setAnimHandler", "(Landroid/os/Handler;)V", "isTextShown", "", "()Z", "setTextShown", "(Z)V", "position", "", "timeout", "stopped", "isAnimationStarted", "resume", "", "pause", "stop", "restart", "onDetachedFromWindow", "onAttachedToWindow", "setAnimationTexts", "setTimeout", "startAnimation", "animation", "isAnimationEnabled", "stopAnimation", "log", "msg", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class AnimatingTextView extends AppCompatTextView {
    public static final int DEFAULT_TIME_OUT = 2;
    public static final String TAG = "AnimTV";
    private Handler animHandler;
    private final AttributeSet attrs;
    private Animation fadeInAnimation;
    private Animation fadeOutAnimation;
    private boolean isAnimationStarted;
    private boolean isTextShown;
    private int position;
    private boolean stopped;
    private ArrayList<String> texts;
    private int timeout;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lnet/one97/storefront/customviews/AnimatingTextView$Companion;", "", "<init>", "()V", "DEFAULT_TIME_OUT", "", RkpDetection.RKP_TAG, "", "bindAnimationData", "", "textView", "Lnet/one97/storefront/customviews/AnimatingTextView;", "texts", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "duration", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void bindAnimationData$default(Companion companion, AnimatingTextView animatingTextView, ArrayList arrayList, int i10, int i11, Object obj) {
            if ((i11 & 4) != 0) {
                i10 = 2;
            }
            companion.bindAnimationData(animatingTextView, arrayList, i10);
        }

        @JvmStatic
        public final void bindAnimationData(AnimatingTextView textView, ArrayList<String> texts, int duration) {
            Intrinsics.checkNotNullParameter(textView, "textView");
            if (texts != null) {
                textView.setAnimationTexts(texts);
                textView.setTimeout(duration * 1000);
            }
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatingTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.attrs = attrs;
        this.texts = new ArrayList<>();
        this.timeout = 2;
        this.fadeInAnimation = AnimationUtils.loadAnimation(context, R.anim.in_anim);
        this.fadeOutAnimation = AnimationUtils.loadAnimation(context, R.anim.out_anim);
        this.isTextShown = true;
        this.animHandler = new Handler();
    }

    @JvmStatic
    public static final void bindAnimationData(AnimatingTextView animatingTextView, ArrayList<String> arrayList, int i10) {
        INSTANCE.bindAnimationData(animatingTextView, arrayList, i10);
    }

    private final boolean isAnimationEnabled() {
        ArrayList<String> arrayList = this.texts;
        return (arrayList == null || arrayList.isEmpty() || this.timeout <= 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resume$lambda$0(AnimatingTextView animatingTextView) {
        if (animatingTextView.isTextShown || animatingTextView.texts.size() <= 0) {
            return;
        }
        animatingTextView.isTextShown = true;
        animatingTextView.position = (animatingTextView.position + 1) % animatingTextView.texts.size();
        animatingTextView.startAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startAnimation$lambda$1(final AnimatingTextView animatingTextView) {
        animatingTextView.log("Inside animHandler postDelayed");
        animatingTextView.startAnimation(animatingTextView.fadeOutAnimation);
        Animation animation = animatingTextView.fadeOutAnimation;
        if (animation == null || !animation.equals(animatingTextView.getAnimation())) {
            animatingTextView.log("not equal");
        } else {
            animatingTextView.getAnimation().setAnimationListener(new Animation.AnimationListener() { // from class: net.one97.storefront.customviews.AnimatingTextView$startAnimation$1$1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation2) {
                    Intrinsics.checkNotNullParameter(animation2, "animation");
                    if (this.this$0.isShown()) {
                        this.this$0.isAnimationStarted = false;
                        AnimatingTextView animatingTextView2 = this.this$0;
                        animatingTextView2.position = (animatingTextView2.position + 1) % this.this$0.getTexts().size();
                        this.this$0.startAnimation();
                    }
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation2) {
                    Intrinsics.checkNotNullParameter(animation2, "animation");
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation2) {
                    Intrinsics.checkNotNullParameter(animation2, "animation");
                    this.this$0.isAnimationStarted = true;
                }
            });
        }
    }

    private final void stopAnimation() {
        this.animHandler.removeCallbacksAndMessages(null);
        if (getAnimation() != null) {
            log("stopAnimation");
            getAnimation().cancel();
            clearAnimation();
        }
    }

    public final Handler getAnimHandler() {
        return this.animHandler;
    }

    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    public final ArrayList<String> getTexts() {
        return this.texts;
    }

    /* JADX INFO: renamed from: isTextShown, reason: from getter */
    public final boolean getIsTextShown() {
        return this.isTextShown;
    }

    public final void log(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LogUtils.d("AnimatingTextView", msg + "\t" + isShown());
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        log("oAttachedFromWindow ");
        resume();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        log("onDetachedFromWindow ");
        pause();
    }

    public final void pause() {
        log("OnPauseCalled");
        if (this.isAnimationStarted) {
            return;
        }
        this.isTextShown = false;
        stopAnimation();
    }

    public final void restart() {
        log("OnRestartCalled ");
        this.isTextShown = true;
        this.stopped = false;
        startAnimation();
        invalidate();
    }

    public final void resume() {
        log("OnResumeCalled attached = " + isAttachedToWindow());
        if (isAttachedToWindow()) {
            new Handler().postDelayed(new Runnable() { // from class: net.one97.storefront.customviews.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    AnimatingTextView.resume$lambda$0(this.njNibPNp);
                }
            }, this.timeout);
        }
    }

    public final void setAnimHandler(Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "<set-?>");
        this.animHandler = handler;
    }

    public final void setAnimationTexts(ArrayList<String> texts) {
        Intrinsics.checkNotNullParameter(texts, "texts");
        if (texts.isEmpty()) {
            texts.add("");
        }
        stopAnimation();
        this.texts.clear();
        this.texts.addAll(texts);
        this.position = 0;
    }

    public final void setTextShown(boolean z10) {
        this.isTextShown = z10;
    }

    public final void setTexts(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.texts = arrayList;
    }

    public final void setTimeout(int timeout) {
        this.timeout = timeout;
        stopAnimation();
        startAnimation();
    }

    @Override // android.view.View
    public void startAnimation(Animation animation) {
        if (!isShown() || this.stopped) {
            return;
        }
        super.startAnimation(animation);
    }

    public final void stop() {
        log("OnStopCalled");
        this.isTextShown = false;
        this.stopped = true;
        stopAnimation();
    }

    public final void startAnimation() {
        if (isInEditMode() || !isAnimationEnabled()) {
            return;
        }
        setText(this.texts.get(this.position));
        if (this.texts.size() > 1) {
            startAnimation(this.fadeInAnimation);
            log("Just Above animHandler");
            this.animHandler.postDelayed(new Runnable() { // from class: net.one97.storefront.customviews.AAnYcst
                @Override // java.lang.Runnable
                public final void run() {
                    AnimatingTextView.startAnimation$lambda$1(this.njNibPNp);
                }
            }, this.timeout);
        }
    }
}
