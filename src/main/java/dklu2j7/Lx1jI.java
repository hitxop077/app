package dklu2j7;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI extends gqjl703.MY3jR {
    public final ImageView aXYSYCVY;
    public final Drawable dUI84;
    public final View eLbhX59K;
    public final Drawable ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public boolean qLLw0g = false;
    public final Drawable rjljd6i;
    public final boolean zDWsfFRp;
    public final String zPJpxWz;

    public Lx1jI(ImageView imageView, Context context, Drawable drawable, Drawable drawable2, Drawable drawable3, View view, boolean z10) {
        this.aXYSYCVY = imageView;
        this.ivfTYNl = drawable;
        this.dUI84 = drawable2;
        this.rjljd6i = drawable3 != null ? drawable3 : drawable2;
        this.osx7Pl0E = context.getString(n6gcj6.Lx1jI.cast_play);
        this.oZ7qYn = context.getString(n6gcj6.Lx1jI.cast_pause);
        this.zPJpxWz = context.getString(n6gcj6.Lx1jI.cast_stop);
        this.eLbhX59K = view;
        this.zDWsfFRp = z10;
        imageView.setEnabled(false);
    }

    private final void dUI84() {
        eszJ2B0a();
        this.aXYSYCVY.setEnabled(false);
    }

    @Override // gqjl703.MY3jR
    public final void aXYSYCVY() {
        dUI84();
    }

    @Override // gqjl703.MY3jR
    public final void eLbhX59K(n6gcj6.AAnYcst aAnYcst) {
        super.eLbhX59K(aAnYcst);
        dUI84();
    }

    public final void ivfTYNl(Drawable drawable, String str) {
        boolean zEquals = drawable.equals(this.aXYSYCVY.getDrawable());
        this.aXYSYCVY.setImageDrawable(drawable);
        this.aXYSYCVY.setContentDescription(str);
        this.aXYSYCVY.setVisibility(0);
        this.aXYSYCVY.setEnabled(true);
        View view = this.eLbhX59K;
        if (view != null) {
            view.setVisibility(8);
        }
        if (zEquals || !this.qLLw0g) {
            return;
        }
        this.aXYSYCVY.sendAccessibilityEvent(8);
    }

    public final void osx7Pl0E(boolean z10) {
        if (an89d.U080F.dUI84()) {
            this.qLLw0g = this.aXYSYCVY.isAccessibilityFocused();
        }
        View view = this.eLbhX59K;
        if (view != null) {
            view.setVisibility(0);
            if (this.qLLw0g) {
                this.eLbhX59K.sendAccessibilityEvent(8);
            }
        }
        this.aXYSYCVY.setVisibility(true == this.zDWsfFRp ? 4 : 0);
        this.aXYSYCVY.setEnabled(!z10);
    }

    @Override // gqjl703.MY3jR
    public final void zDWsfFRp() {
        this.aXYSYCVY.setEnabled(false);
        super.zDWsfFRp();
    }
}
