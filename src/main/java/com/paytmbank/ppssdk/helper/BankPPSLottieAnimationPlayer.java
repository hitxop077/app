package com.paytmbank.ppssdk.helper;

import M8.LV4CzgpJ;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0017\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\"\u0010\u001f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\"\u0010#\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0012\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\"\u0010'\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0012\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016R\"\u0010+\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0012\u001a\u0004\b)\u0010\u0014\"\u0004\b*\u0010\u0016R\"\u0010/\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0012\u001a\u0004\b-\u0010\u0014\"\u0004\b.\u0010\u0016R\"\u00107\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010;\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010\u0012\u001a\u0004\b9\u0010\u0014\"\u0004\b:\u0010\u0016R\"\u0010?\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010\u0012\u001a\u0004\b=\u0010\u0014\"\u0004\b>\u0010\u0016¨\u0006@"}, d2 = {"Lcom/paytmbank/ppssdk/helper/BankPPSLottieAnimationPlayer;", "Lcom/airbnb/lottie/LottieAnimationView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View;", SFConstants.VIEW, "", "setPoints", "(Landroid/view/View;)V", "njNibPNp", "I", "getLottieWidth", "()I", "setLottieWidth", "(I)V", "lottieWidth", "vo5p9AUA", "getLottieHeight", "setLottieHeight", "lottieHeight", "gmzPK", "getLottieX", "setLottieX", "lottieX", "zYD7SXW6", "getLottieY", "setLottieY", "lottieY", "xINpNt2d", "getLottieCenterX", "setLottieCenterX", "lottieCenterX", "fdmP9GD", "getLottieCenterY", "setLottieCenterY", "lottieCenterY", "vskcqLTQ", "getTranslateFromProgress", "setTranslateFromProgress", "translateFromProgress", "", "pz7TsV", "Z", "getAnimated", "()Z", "setAnimated", "(Z)V", "animated", "dNE3s", "getX", "setX", "x", "i2VlO", "getY", "setY", "y", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankPPSLottieAnimationPlayer extends LottieAnimationView {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public int x;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public int lottieCenterY;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public int lottieX;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public int y;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public int lottieWidth;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean animated;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public int lottieHeight;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public int translateFromProgress;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public int lottieCenterX;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public int lottieY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankPPSLottieAnimationPlayer(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setScaleType(ImageView.ScaleType.CENTER_CROP);
    }

    private final void setPoints(View view) {
        if (!isLaidOut() || isLayoutRequested()) {
            addOnLayoutChangeListener(new LV4CzgpJ(this));
        } else {
            setLottieWidth(getWidth());
            setLottieHeight(getHeight());
        }
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        int i10 = iArr[0];
        this.lottieX = i10;
        this.lottieY = iArr[1];
        this.lottieCenterX = (getWidth() / 2) + i10;
        this.lottieCenterY = (getHeight() / 2) + this.lottieY;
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
    public BankPPSLottieAnimationPlayer(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        setScaleType(ImageView.ScaleType.CENTER_CROP);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankPPSLottieAnimationPlayer(Context context, AttributeSet attrs, int i10) {
        super(context, attrs, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        setScaleType(ImageView.ScaleType.CENTER_CROP);
    }
}
