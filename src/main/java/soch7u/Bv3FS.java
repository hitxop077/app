package soch7u;

import android.graphics.drawable.Drawable;
import d14g6x.Jg4Z0Io9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS extends JQAVH {
    public Bv3FS(Drawable drawable) {
        super(drawable);
    }

    public static Jg4Z0Io9 ivfTYNl(Drawable drawable) {
        if (drawable != null) {
            return new Bv3FS(drawable);
        }
        return null;
    }

    @Override // d14g6x.Jg4Z0Io9
    public int aXYSYCVY() {
        return Math.max(1, this.njNibPNp.getIntrinsicWidth() * this.njNibPNp.getIntrinsicHeight() * 4);
    }

    @Override // d14g6x.Jg4Z0Io9
    public Class eLbhX59K() {
        return this.njNibPNp.getClass();
    }

    @Override // d14g6x.Jg4Z0Io9
    public void eszJ2B0a() {
    }
}
