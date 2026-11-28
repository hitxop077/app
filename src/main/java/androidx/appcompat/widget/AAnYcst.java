package androidx.appcompat.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AAnYcst extends Drawable {
    public final ActionBarContainer eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static void eszJ2B0a(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }
    }

    public AAnYcst(ActionBarContainer actionBarContainer) {
        this.eszJ2B0a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.eszJ2B0a;
        if (actionBarContainer.pz7TsV) {
            Drawable drawable = actionBarContainer.vskcqLTQ;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.xINpNt2d;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        ActionBarContainer actionBarContainer2 = this.eszJ2B0a;
        Drawable drawable3 = actionBarContainer2.fdmP9GD;
        if (drawable3 == null || !actionBarContainer2.dNE3s) {
            return;
        }
        drawable3.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        ActionBarContainer actionBarContainer = this.eszJ2B0a;
        if (actionBarContainer.pz7TsV) {
            if (actionBarContainer.vskcqLTQ != null) {
                MY3jR.eszJ2B0a(actionBarContainer.xINpNt2d, outline);
            }
        } else {
            Drawable drawable = actionBarContainer.xINpNt2d;
            if (drawable != null) {
                MY3jR.eszJ2B0a(drawable, outline);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
