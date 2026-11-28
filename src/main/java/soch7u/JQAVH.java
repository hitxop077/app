package soch7u;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import d14g6x.Jg4Z0Io9;
import d14g6x.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class JQAVH implements Jg4Z0Io9, NUIvmoc {
    public final Drawable njNibPNp;

    public JQAVH(Drawable drawable) {
        this.njNibPNp = (Drawable) wjvz9nzo.Lx1jI.zDWsfFRp(drawable);
    }

    public void initialize() {
        Drawable drawable = this.njNibPNp;
        if (drawable instanceof BitmapDrawable) {
            ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
        } else if (drawable instanceof ufnph8.RFQ3AA8) {
            ((ufnph8.RFQ3AA8) drawable).ivfTYNl().prepareToDraw();
        }
    }

    @Override // d14g6x.Jg4Z0Io9
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public final Drawable get() {
        Drawable.ConstantState constantState = this.njNibPNp.getConstantState();
        return constantState == null ? this.njNibPNp : constantState.newDrawable();
    }
}
