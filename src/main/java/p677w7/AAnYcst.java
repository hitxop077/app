package p677w7;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.B7jyquGm;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.ui.graphics.AfGFIA;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.graphics.Qq2TyU2J;
import androidx.compose.ui.graphics.Wg91SLQ;
import androidx.compose.ui.graphics.drawscope.XbU7b;
import androidx.compose.ui.graphics.painter.LNd998w;
import fu36n3.VVpVRy;
import fxz8mb.AXWzg4r;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst extends LNd998w implements B7jyquGm {
    public final FjjWA4N dNE3s;
    public final Lazy i2VlO;
    public final FjjWA4N pz7TsV;
    public final Drawable vskcqLTQ;

    /* JADX INFO: renamed from: w7.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2310AAnYcst implements Drawable.Callback {
        public C2310AAnYcst() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable d10) {
            Intrinsics.checkNotNullParameter(d10, "d");
            AAnYcst.this.oyaOvpOs(AAnYcst.this.rJCQt16() + 1);
            AAnYcst aAnYcst = AAnYcst.this;
            aAnYcst.n84TFkA9(LNd998w.ivfTYNl(aAnYcst.jAM6dcNA()));
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable d10, Runnable what, long j10) {
            Intrinsics.checkNotNullParameter(d10, "d");
            Intrinsics.checkNotNullParameter(what, "what");
            LNd998w.osx7Pl0E().postAtTime(what, j10);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable d10, Runnable what) {
            Intrinsics.checkNotNullParameter(d10, "d");
            Intrinsics.checkNotNullParameter(what, "what");
            LNd998w.osx7Pl0E().removeCallbacks(what);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AXWzg4r.values().length];
            try {
                iArr[AXWzg4r.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AXWzg4r.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public AAnYcst(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.vskcqLTQ = drawable;
        this.pz7TsV = AWBQ0Hz.ivfTYNl(0, null, 2, null);
        this.dNE3s = AWBQ0Hz.ivfTYNl(VVpVRy.eLbhX59K(LNd998w.ivfTYNl(drawable)), null, 2, null);
        this.i2VlO = LazyKt.lazy(new Function0() { // from class: w7.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AAnYcst.yxejkub(this.njNibPNp);
            }
        });
        if (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    private final Drawable.Callback mTWLV() {
        return (Drawable.Callback) this.i2VlO.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n84TFkA9(long j10) {
        this.dNE3s.setValue(VVpVRy.eLbhX59K(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void oyaOvpOs(int i10) {
        this.pz7TsV.setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int rJCQt16() {
        return ((Number) this.pz7TsV.getValue()).intValue();
    }

    private final long rtsRj() {
        return ((VVpVRy) this.dNE3s.getValue()).uTIfLNK0();
    }

    public static final C2310AAnYcst yxejkub(AAnYcst aAnYcst) {
        return aAnYcst.new C2310AAnYcst();
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public boolean aXYSYCVY(CpUzy cpUzy) {
        this.vskcqLTQ.setColorFilter(cpUzy != null ? AfGFIA.aXYSYCVY(cpUzy) : null);
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public boolean eLbhX59K(AXWzg4r layoutDirection) {
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        Drawable drawable = this.vskcqLTQ;
        int i10 = MY3jR.eszJ2B0a[layoutDirection.ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            i11 = 0;
        } else if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return drawable.setLayoutDirection(i11);
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public boolean eszJ2B0a(float f10) {
        this.vskcqLTQ.setAlpha(RangesKt.coerceIn(MathKt.roundToInt(f10 * 255), 0, 255));
        return true;
    }

    public final Drawable jAM6dcNA() {
        return this.vskcqLTQ;
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public long oZ7qYn() {
        return rtsRj();
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onAbandoned() {
        onForgotten();
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onForgotten() {
        Object obj = this.vskcqLTQ;
        if (obj instanceof Animatable) {
            ((Animatable) obj).stop();
        }
        this.vskcqLTQ.setVisible(false, false);
        this.vskcqLTQ.setCallback(null);
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onRemembered() {
        this.vskcqLTQ.setCallback(mTWLV());
        this.vskcqLTQ.setVisible(true, true);
        Object obj = this.vskcqLTQ;
        if (obj instanceof Animatable) {
            ((Animatable) obj).start();
        }
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public void zPJpxWz(XbU7b xbU7b) {
        Intrinsics.checkNotNullParameter(xbU7b, "<this>");
        Wg91SLQ wg91SLQZDWsfFRp = xbU7b.oG3PNj().zDWsfFRp();
        rJCQt16();
        this.vskcqLTQ.setBounds(0, 0, MathKt.roundToInt(VVpVRy.rjljd6i(xbU7b.eszJ2B0a())), MathKt.roundToInt(VVpVRy.dUI84(xbU7b.eszJ2B0a())));
        try {
            wg91SLQZDWsfFRp.c1pvtY();
            this.vskcqLTQ.draw(Qq2TyU2J.zDWsfFRp(wg91SLQZDWsfFRp));
        } finally {
            wg91SLQZDWsfFRp.rJCQt16();
        }
    }
}
