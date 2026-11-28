package androidx.compose.material.ripple;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AnimationUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 A2\u00020\u0001:\u0001BB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJN\u0010)\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\b0'ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\b¢\u0006\u0004\b+\u0010\u0018J(\u0010.\u001a\u00020\b2\u0006\u0010!\u001a\u00020 2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%ø\u0001\u0000¢\u0006\u0004\b,\u0010-J\r\u0010/\u001a\u00020\b¢\u0006\u0004\b/\u0010\u0018J\u0017\u00100\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b0\u0010\nR\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001e\u0010(\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006C"}, d2 = {"Landroidx/compose/material/ripple/RippleHostView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "pressed", "", "setRippleState", "(Z)V", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "refreshDrawableState", "()V", "Landroid/graphics/drawable/Drawable;", "who", "invalidateDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Landroidx/compose/foundation/interaction/U080F$AAnYcst;", "interaction", "bounded", "Lfu36n3/VVpVRy;", "size", "radius", "Landroidx/compose/ui/graphics/ANa7XE;", "color", "", "alpha", "Lkotlin/Function0;", "onInvalidateRipple", "aXYSYCVY", "(Landroidx/compose/foundation/interaction/U080F$AAnYcst;ZJIJFLkotlin/jvm/functions/Function0;)V", "ivfTYNl", "setRippleProperties-07v42R4", "(JJF)V", "setRippleProperties", "zDWsfFRp", "eLbhX59K", "Landroidx/compose/material/ripple/AXWzg4r;", "njNibPNp", "Landroidx/compose/material/ripple/AXWzg4r;", "ripple", "vo5p9AUA", "Ljava/lang/Boolean;", "", "gmzPK", "Ljava/lang/Long;", "lastRippleStateChangeTimeMillis", "Ljava/lang/Runnable;", "zYD7SXW6", "Ljava/lang/Runnable;", "resetRippleRunnable", "xINpNt2d", "Lkotlin/jvm/functions/Function0;", "fdmP9GD", "MY3jR", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RippleHostView extends View {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Long lastRippleStateChangeTimeMillis;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public AXWzg4r ripple;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Boolean bounded;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Function0 onInvalidateRipple;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Runnable resetRippleRunnable;
    public static final int vskcqLTQ = 8;
    public static final int[] pz7TsV = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] dNE3s = new int[0];

    public RippleHostView(Context context) {
        super(context);
    }

    private final void setRippleState(boolean pressed) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.resetRippleRunnable;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l10 = this.lastRippleStateChangeTimeMillis;
        long jLongValue = jCurrentAnimationTimeMillis - (l10 != null ? l10.longValue() : 0L);
        if (pressed || jLongValue >= 5) {
            int[] iArr = pressed ? pz7TsV : dNE3s;
            AXWzg4r aXWzg4r = this.ripple;
            if (aXWzg4r != null) {
                aXWzg4r.setState(iArr);
            }
        } else {
            Runnable runnable2 = new Runnable() { // from class: androidx.compose.material.ripple.Bv3FS
                @Override // java.lang.Runnable
                public final void run() {
                    RippleHostView.setRippleState$lambda$2(this.njNibPNp);
                }
            };
            this.resetRippleRunnable = runnable2;
            postDelayed(runnable2, 50L);
        }
        this.lastRippleStateChangeTimeMillis = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$2(RippleHostView rippleHostView) {
        AXWzg4r aXWzg4r = rippleHostView.ripple;
        if (aXWzg4r != null) {
            aXWzg4r.setState(dNE3s);
        }
        rippleHostView.resetRippleRunnable = null;
    }

    public final void aXYSYCVY(androidx.compose.foundation.interaction.U080F.AAnYcst interaction, boolean bounded, long size, int radius, long color, float alpha, Function0 onInvalidateRipple) {
        if (this.ripple == null || !Intrinsics.areEqual(Boolean.valueOf(bounded), this.bounded)) {
            eLbhX59K(bounded);
            this.bounded = Boolean.valueOf(bounded);
        }
        AXWzg4r aXWzg4r = this.ripple;
        Intrinsics.checkNotNull(aXWzg4r);
        this.onInvalidateRipple = onInvalidateRipple;
        aXWzg4r.eLbhX59K(radius);
        m155setRippleProperties07v42R4(size, color, alpha);
        if (bounded) {
            aXWzg4r.setHotspot(fu36n3.W7Cnq5.uTIfLNK0(interaction.eszJ2B0a()), fu36n3.W7Cnq5.uYRSwDm(interaction.eszJ2B0a()));
        } else {
            aXWzg4r.setHotspot(aXWzg4r.getBounds().centerX(), aXWzg4r.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void eLbhX59K(boolean bounded) {
        AXWzg4r aXWzg4r = new AXWzg4r(bounded);
        setBackground(aXWzg4r);
        this.ripple = aXWzg4r;
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable who) {
        Function0 function0 = this.onInvalidateRipple;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void ivfTYNl() {
        setRippleState(false);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(0, 0);
    }

    /* JADX INFO: renamed from: setRippleProperties-07v42R4, reason: not valid java name */
    public final void m155setRippleProperties07v42R4(long size, long color, float alpha) {
        AXWzg4r aXWzg4r = this.ripple;
        if (aXWzg4r == null) {
            return;
        }
        aXWzg4r.aXYSYCVY(color, alpha);
        Rect rect = new Rect(0, 0, MathKt.roundToInt(fu36n3.VVpVRy.rjljd6i(size)), MathKt.roundToInt(fu36n3.VVpVRy.dUI84(size)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        aXWzg4r.setBounds(rect);
    }

    public final void zDWsfFRp() {
        this.onInvalidateRipple = null;
        Runnable runnable = this.resetRippleRunnable;
        if (runnable != null) {
            removeCallbacks(runnable);
            Runnable runnable2 = this.resetRippleRunnable;
            Intrinsics.checkNotNull(runnable2);
            runnable2.run();
        } else {
            AXWzg4r aXWzg4r = this.ripple;
            if (aXWzg4r != null) {
                aXWzg4r.setState(dNE3s);
            }
        }
        AXWzg4r aXWzg4r2 = this.ripple;
        if (aXWzg4r2 == null) {
            return;
        }
        aXWzg4r2.setVisible(false, false);
        unscheduleDrawable(aXWzg4r2);
    }

    @Override // android.view.View
    public void refreshDrawableState() {
    }

    @Override // android.view.View
    public void onLayout(boolean changed, int l10, int t10, int r10, int b10) {
    }
}
