package androidx.compose.material.ripple;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IvVqPzQ;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AXWzg4r extends RippleDrawable {
    public static final MY3jR xINpNt2d = new MY3jR(null);
    public Integer gmzPK;
    public final boolean njNibPNp;
    public ANa7XE vo5p9AUA;
    public boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public final void eszJ2B0a(RippleDrawable rippleDrawable, int i10) {
            rippleDrawable.setRadius(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public AXWzg4r(boolean z10) {
        super(ColorStateList.valueOf(p497q7.SFMiYa.QR_KEY_BLACK), null, z10 ? new ColorDrawable(-1) : null);
        this.njNibPNp = z10;
    }

    public final void aXYSYCVY(long j10, float f10) {
        long jEszJ2B0a = eszJ2B0a(j10, f10);
        ANa7XE aNa7XE = this.vo5p9AUA;
        if (aNa7XE == null ? false : ANa7XE.yxejkub(aNa7XE.sMxPLer(), jEszJ2B0a)) {
            return;
        }
        this.vo5p9AUA = ANa7XE.rjljd6i(jEszJ2B0a);
        setColor(ColorStateList.valueOf(IvVqPzQ.qLLw0g(jEszJ2B0a)));
    }

    public final void eLbhX59K(int i10) {
        Integer num = this.gmzPK;
        if (num != null && num.intValue() == i10) {
            return;
        }
        this.gmzPK = Integer.valueOf(i10);
        AAnYcst.eszJ2B0a.eszJ2B0a(this, i10);
    }

    public final long eszJ2B0a(long j10, float f10) {
        if (Build.VERSION.SDK_INT < 28) {
            f10 *= 2;
        }
        return ANa7XE.uTIfLNK0(j10, RangesKt.coerceAtMost(f10, 1.0f), 0.0f, 0.0f, 0.0f, 14, null);
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public Rect getDirtyBounds() {
        if (!this.njNibPNp) {
            this.zYD7SXW6 = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.zYD7SXW6 = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public boolean isProjected() {
        return this.zYD7SXW6;
    }
}
