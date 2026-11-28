package net.one97.paytm.design.element;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.paytm.sprint.sdk.SprintConfig;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0003¢\u0006\u0004\b\u0014\u0010\u0005J\u0019\u0010\u0017\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010 \u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0003H\u0016¢\u0006\u0004\b#\u0010\u001bJ\u0019\u0010&\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u0003H\u0016¢\u0006\u0004\b)\u0010\u001bJ\u0019\u0010,\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\t2\u0006\u00101\u001a\u00020\u0003H\u0016¢\u0006\u0004\b2\u0010\u001bJ/\u00105\u001a\u00020\t2\u0006\u00103\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u00104\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b5\u0010!J\u0019\u00108\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b8\u00109J!\u00108\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u0001062\u0006\u0010:\u001a\u00020\u0003H\u0017¢\u0006\u0004\b8\u0010;J+\u00108\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u0001062\u0006\u0010:\u001a\u00020\u00032\b\u0010=\u001a\u0004\u0018\u00010<H\u0017¢\u0006\u0004\b8\u0010>J#\u00108\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u0001062\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b8\u0010?J)\u00108\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u0001062\u0006\u0010@\u001a\u00020\u00032\u0006\u0010A\u001a\u00020\u0003H\u0016¢\u0006\u0004\b8\u0010BJ\u000f\u0010C\u001a\u00020\tH\u0016¢\u0006\u0004\bC\u0010\u000bJ\u0019\u0010E\u001a\u00020\t2\b\u0010D\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\bE\u00109J\u0017\u0010F\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u0003H\u0016¢\u0006\u0004\bF\u0010\u001bJ\u0019\u0010G\u001a\u00020\t2\b\u0010D\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\bG\u00109J\u001f\u0010I\u001a\u00020\t2\u0006\u00103\u001a\u00020\u00032\u0006\u0010H\u001a\u00020\u0003H\u0016¢\u0006\u0004\bI\u0010JJ\u001f\u0010K\u001a\u00020\t2\u0006\u00103\u001a\u00020\u00032\u0006\u0010H\u001a\u00020\u0003H\u0016¢\u0006\u0004\bK\u0010JJ\u0017\u0010M\u001a\u00020\t2\u0006\u0010L\u001a\u00020\u0006H\u0016¢\u0006\u0004\bM\u00100J\u0017\u0010O\u001a\u00020\t2\u0006\u0010N\u001a\u00020\u0003H\u0016¢\u0006\u0004\bO\u0010\u001bJ\u000f\u0010P\u001a\u00020\tH\u0007¢\u0006\u0004\bP\u0010\u000bR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u001b\u0010X\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010\u0005R\u001b\u0010[\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010V\u001a\u0004\bZ\u0010\u0005R\u001b\u0010^\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010V\u001a\u0004\b]\u0010\u0005R\u001b\u0010a\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010V\u001a\u0004\b`\u0010\u0005R\u001b\u0010d\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bb\u0010V\u001a\u0004\bc\u0010\u0005R\u001b\u0010g\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\be\u0010V\u001a\u0004\bf\u0010\u0005R\u0016\u0010j\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u001b\u0010o\u001a\u00020k8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010V\u001a\u0004\bm\u0010nR\u001b\u0010t\u001a\u00020p8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010V\u001a\u0004\br\u0010sR\u001b\u0010y\u001a\u00020u8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bv\u0010V\u001a\u0004\bw\u0010xR\u001b\u0010~\u001a\u00020z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b{\u0010V\u001a\u0004\b|\u0010}R\u001e\u0010\u0082\u0001\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0004\b\u007f\u0010V\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R \u0010\u0087\u0001\u001a\u00030\u0083\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0084\u0001\u0010V\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001e\u0010\u008a\u0001\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010V\u001a\u0005\b\u0089\u0001\u0010\u0005R\u0019\u0010\u008d\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0019\u0010\u008f\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008c\u0001¨\u0006\u0090\u0001"}, d2 = {"Lnet/one97/paytm/design/element/PaytmSnackbar;", "Landroid/widget/LinearLayout;", "Landroidx/lifecycle/LksRT6;", "", "getGravityBasedOnPosition", "()I", "", "getSnackbarTranslationY", "()F", "", "aXYSYCVY", "()V", "eszJ2B0a", "Landroid/view/MotionEvent;", GAUtil.EVENT, "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "performClick", "()Z", "getBackgroundDrawable", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "(Landroid/content/res/ColorStateList;)V", "gravity", "setGravity", "(I)V", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "setPadding", "(IIII)V", "resid", "setBackgroundResource", "Landroid/graphics/drawable/Drawable;", "background", "setBackground", "(Landroid/graphics/drawable/Drawable;)V", "color", "setBackgroundColor", "Landroid/graphics/PorterDuff$Mode;", "tintMode", "setBackgroundTintMode", "(Landroid/graphics/PorterDuff$Mode;)V", "elevation", "setElevation", "(F)V", "minHeight", "setMinimumHeight", "start", "end", "setPaddingRelative", "Landroid/view/View;", "child", "addView", "(Landroid/view/View;)V", "index", "(Landroid/view/View;I)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", p497q7.SFMiYa.WIDTH, "height", "(Landroid/view/View;II)V", "removeAllViews", SFConstants.VIEW, "removeView", "removeViewAt", "removeViewInLayout", "count", "removeViews", "(II)V", "removeViewsInLayout", "alpha", "setAlpha", "minWidth", "setMinimumWidth", "onDestroy", "Landroid/content/Context;", "njNibPNp", "Landroid/content/Context;", "parentContext", "vo5p9AUA", "Lkotlin/Lazy;", "getTextAppearanceBodyMedium", "textAppearanceBodyMedium", "gmzPK", "getTextColorLight", "textColorLight", "zYD7SXW6", "getBackgroundColorPositive", "backgroundColorPositive", "xINpNt2d", "getBackgroundColorNegative", "backgroundColorNegative", "fdmP9GD", "getBackgroundColorNeutral", "backgroundColorNeutral", "vskcqLTQ", "getBackgroundColorNotice", "backgroundColorNotice", "pz7TsV", "Z", "isAttachedInWindow", "Landroid/os/Handler;", "dNE3s", "getMHandler", "()Landroid/os/Handler;", "mHandler", "Ljava/lang/Runnable;", "i2VlO", "getAutoDismissFloatingRunnable", "()Ljava/lang/Runnable;", "autoDismissFloatingRunnable", "Lnet/one97/paytm/design/element/PaytmTextView;", "zigsCJW", "getTitleTextView", "()Lnet/one97/paytm/design/element/PaytmTextView;", "titleTextView", "Landroid/widget/ImageView;", "ca3iT", "getIconView", "()Landroid/widget/ImageView;", "iconView", "bBHqyf", "getTransparentView", "()Landroid/view/View;", "transparentView", "Lnet/one97/paytm/design/element/PaytmButton;", "xnFvJEz", "getActionButton", "()Lnet/one97/paytm/design/element/PaytmButton;", "actionButton", "cOkM2", "getSnackbarPadding", "snackbarPadding", "sRtu3PUY", "F", "startMoveX", "ytgMq", "startMoveY", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmSnackbar extends LinearLayout implements androidx.lifecycle.LksRT6 {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final Lazy transparentView;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final Lazy snackbarPadding;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final Lazy iconView;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy mHandler;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Lazy backgroundColorNeutral;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy textColorLight;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final Lazy autoDismissFloatingRunnable;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Context parentContext;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean isAttachedInWindow;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public float startMoveX;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy textAppearanceBodyMedium;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy backgroundColorNotice;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy backgroundColorNegative;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Lazy actionButton;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public float startMoveY;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy backgroundColorPositive;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Lazy titleTextView;

    private final PaytmButton getActionButton() {
        return (PaytmButton) this.actionButton.getValue();
    }

    private final Runnable getAutoDismissFloatingRunnable() {
        return (Runnable) this.autoDismissFloatingRunnable.getValue();
    }

    private final int getBackgroundColorNegative() {
        return ((Number) this.backgroundColorNegative.getValue()).intValue();
    }

    private final int getBackgroundColorNeutral() {
        return ((Number) this.backgroundColorNeutral.getValue()).intValue();
    }

    private final int getBackgroundColorNotice() {
        return ((Number) this.backgroundColorNotice.getValue()).intValue();
    }

    private final int getBackgroundColorPositive() {
        return ((Number) this.backgroundColorPositive.getValue()).intValue();
    }

    private final int getGravityBasedOnPosition() {
        throw null;
    }

    private final ImageView getIconView() {
        return (ImageView) this.iconView.getValue();
    }

    private final Handler getMHandler() {
        return (Handler) this.mHandler.getValue();
    }

    private final int getSnackbarPadding() {
        return ((Number) this.snackbarPadding.getValue()).intValue();
    }

    private final float getSnackbarTranslationY() {
        throw null;
    }

    private final int getTextAppearanceBodyMedium() {
        return ((Number) this.textAppearanceBodyMedium.getValue()).intValue();
    }

    private final int getTextColorLight() {
        return ((Number) this.textColorLight.getValue()).intValue();
    }

    private final PaytmTextView getTitleTextView() {
        return (PaytmTextView) this.titleTextView.getValue();
    }

    private final View getTransparentView() {
        return (View) this.transparentView.getValue();
    }

    public final void aXYSYCVY() {
        getMHandler().postDelayed(getAutoDismissFloatingRunnable(), SprintConfig.DEFAULT_CACHE_TIMEOUT);
    }

    public final void eszJ2B0a() {
        View decorView;
        ViewGroup viewGroup;
        getMHandler().removeCallbacksAndMessages(null);
        setTranslationY(0.0f);
        if (this.isAttachedInWindow) {
            setVisibility(8);
            Context context = this.parentContext;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            Window window = ((Activity) context).getWindow();
            if (window == null || (decorView = window.getDecorView()) == null || (viewGroup = (ViewGroup) decorView.findViewById(R.id.content)) == null) {
                return;
            }
            viewGroup.removeView(this);
        }
    }

    public final int getBackgroundDrawable() {
        throw null;
    }

    @androidx.lifecycle.I1KGSb0S(androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY)
    public final void onDestroy() {
        eszJ2B0a();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.onTouchEvent(event);
        float rawX = event.getRawX();
        float rawY = event.getRawY();
        float f10 = rawY - this.startMoveY;
        int action = event.getAction();
        if (action == 0) {
            getMHandler().removeCallbacksAndMessages(null);
            this.startMoveX = rawX;
            this.startMoveY = rawY;
            return true;
        }
        if (action != 1) {
            if (action != 2) {
                return false;
            }
            throw null;
        }
        performClick();
        if (f10 > 0.0f || f10 < 0.0f) {
            throw null;
        }
        aXYSYCVY();
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return true;
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList tint) {
        super.setBackgroundTintList(null);
    }

    @Override // android.widget.LinearLayout
    public void setGravity(int gravity) {
        super.setGravity(getGravityBasedOnPosition());
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int width, int height) {
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View child, ViewGroup.LayoutParams params) {
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index) {
        if (!(child instanceof PaytmTextView) && !(child instanceof PaytmButton) && !(child instanceof ImageView)) {
            if (!((child != null ? child.getTag() : null) instanceof String) || !Intrinsics.areEqual(child.getTag(), "transparentView")) {
                return;
            }
        }
        super.addView(child, index);
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        if (!(child instanceof PaytmTextView) && !(child instanceof PaytmButton) && !(child instanceof ImageView)) {
            if (!((child != null ? child.getTag() : null) instanceof String) || !Intrinsics.areEqual(child.getTag(), "transparentView")) {
                return;
            }
        }
        super.addView(child, index, params);
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
    }

    @Override // android.view.ViewGroup
    public void addView(View child) {
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int index) {
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
    }

    @Override // android.view.View
    public void setAlpha(float alpha) {
    }

    @Override // android.view.View
    public void setBackground(Drawable background) {
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int resid) {
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode tintMode) {
    }

    @Override // android.view.View
    public void setElevation(float elevation) {
    }

    @Override // android.view.View
    public void setMinimumHeight(int minHeight) {
    }

    @Override // android.view.View
    public void setMinimumWidth(int minWidth) {
    }

    @Override // android.view.ViewGroup
    public void removeViews(int start, int count) {
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int start, int count) {
    }

    @Override // android.view.View
    public void setPadding(int left, int top, int right, int bottom) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int start, int top, int end, int bottom) {
    }
}
