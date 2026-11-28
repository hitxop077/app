package net.one97.paytm.postpaymentsdk.util;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0002J\u0016\u00103\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00104\u001a\u000205J\u0016\u00106\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00104\u001a\u000205J\u0010\u00107\u001a\u0002002\u0006\u00101\u001a\u000202H\u0002R\u001a\u0010\f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0017\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R\u001a\u0010\u001a\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R\u001a\u0010\u001d\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b\u001f\u0010\u0010R\u001a\u0010 \u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010\u0010R\u001a\u0010#\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u000e\"\u0004\b+\u0010\u0010R\u001a\u0010,\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u000e\"\u0004\b.\u0010\u0010¨\u00068"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/util/LottiePlayer;", "Lcom/airbnb/lottie/LottieAnimationView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "lottieWidth", "getLottieWidth", "()I", "setLottieWidth", "(I)V", "lottieHeight", "getLottieHeight", "setLottieHeight", "lottieX", "getLottieX", "setLottieX", "lottieY", "getLottieY", "setLottieY", "lottieCenterX", "getLottieCenterX", "setLottieCenterX", "lottieCenterY", "getLottieCenterY", "setLottieCenterY", "translateFromProgress", "getTranslateFromProgress", "setTranslateFromProgress", "animated", "", "getAnimated", "()Z", "setAnimated", "(Z)V", "x", "getX", "setX", "y", "getY", "setY", "setPoints", "", SFConstants.VIEW, "Landroid/view/View;", "moveCenterToLocationWithObjectAnimator", "duration", "", "moveCenterToLocation", "lottieViewLocationPoints", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LottiePlayer extends LottieAnimationView {
    public static final int $stable = 8;
    private boolean animated;
    private int lottieCenterX;
    private int lottieCenterY;
    private int lottieHeight;
    private int lottieWidth;
    private int lottieX;
    private int lottieY;
    private int translateFromProgress;
    private int x;
    private int y;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements View.OnLayoutChangeListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            LottiePlayer.this.setLottieWidth(view.getWidth());
            LottiePlayer.this.setLottieHeight(view.getHeight());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottiePlayer(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setScaleType(ImageView.ScaleType.CENTER_CROP);
    }

    private final void lottieViewLocationPoints(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        int width = i10 + (view.getWidth() / 2);
        int height = i11 + (view.getHeight() / 2);
        int i12 = width - this.lottieCenterX;
        int i13 = this.lottieCenterY - height;
        getHeight();
        getWidth();
        this.x = this.lottieX + i12;
        this.y = 0 - i13;
        view.getWidth();
        view.getHeight();
    }

    private final void setPoints(View view) {
        if (!isLaidOut() || isLayoutRequested()) {
            addOnLayoutChangeListener(new MY3jR());
        } else {
            setLottieWidth(getWidth());
            setLottieHeight(getHeight());
        }
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        int i10 = iArr[0];
        this.lottieX = i10;
        this.lottieY = iArr[1];
        this.lottieCenterX = i10 + (getWidth() / 2);
        this.lottieCenterY = this.lottieY + (getHeight() / 2);
        getWidth();
        getHeight();
    }

    public final boolean getAnimated() {
        return this.animated;
    }

    public final int getLottieCenterX() {
        return this.lottieCenterX;
    }

    public final int getLottieCenterY() {
        return this.lottieCenterY;
    }

    public final int getLottieHeight() {
        return this.lottieHeight;
    }

    public final int getLottieWidth() {
        return this.lottieWidth;
    }

    public final int getLottieX() {
        return this.lottieX;
    }

    public final int getLottieY() {
        return this.lottieY;
    }

    public final int getTranslateFromProgress() {
        return this.translateFromProgress;
    }

    @Override // android.view.View
    public final int getX() {
        return this.x;
    }

    @Override // android.view.View
    public final int getY() {
        return this.y;
    }

    public final void moveCenterToLocation(View view, long duration) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.animated) {
            return;
        }
        this.animated = true;
        setPoints(view);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        lottieViewLocationPoints(view);
        animate().x(this.x + 5).setDuration(duration);
        animate().y(this.y).setDuration(duration);
    }

    public final void moveCenterToLocationWithObjectAnimator(View view, long duration) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.animated) {
            return;
        }
        this.animated = true;
        setPoints(view);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        lottieViewLocationPoints(view);
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this, "X", this.x + 5).setDuration(duration);
        Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(this, "Y", this.y).setDuration(duration);
        Intrinsics.checkNotNullExpressionValue(duration3, "setDuration(...)");
        ObjectAnimator duration4 = ObjectAnimator.ofFloat(this, "scaleX", 0.0f).setDuration(duration);
        Intrinsics.checkNotNullExpressionValue(duration4, "setDuration(...)");
        ObjectAnimator duration5 = ObjectAnimator.ofFloat(this, "scaleY", 0.0f).setDuration(duration);
        Intrinsics.checkNotNullExpressionValue(duration5, "setDuration(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(duration2, duration3, duration4, duration5);
        animatorSet.start();
    }

    public final void setAnimated(boolean z10) {
        this.animated = z10;
    }

    public final void setLottieCenterX(int i10) {
        this.lottieCenterX = i10;
    }

    public final void setLottieCenterY(int i10) {
        this.lottieCenterY = i10;
    }

    public final void setLottieHeight(int i10) {
        this.lottieHeight = i10;
    }

    public final void setLottieWidth(int i10) {
        this.lottieWidth = i10;
    }

    public final void setLottieX(int i10) {
        this.lottieX = i10;
    }

    public final void setLottieY(int i10) {
        this.lottieY = i10;
    }

    public final void setTranslateFromProgress(int i10) {
        this.translateFromProgress = i10;
    }

    public final void setX(int i10) {
        this.x = i10;
    }

    public final void setY(int i10) {
        this.y = i10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottiePlayer(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        setScaleType(ImageView.ScaleType.CENTER_CROP);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottiePlayer(Context context, AttributeSet attrs, int i10) {
        super(context, attrs, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        setScaleType(ImageView.ScaleType.CENTER_CROP);
    }
}
