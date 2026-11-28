package pswdyn;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LksRT6 implements d14g6x.Jg4Z0Io9, d14g6x.NUIvmoc {
    public final Resources njNibPNp;
    public final d14g6x.Jg4Z0Io9 vo5p9AUA;

    public LksRT6(Resources resources, d14g6x.Jg4Z0Io9 jg4Z0Io9) {
        this.njNibPNp = (Resources) wjvz9nzo.Lx1jI.zDWsfFRp(resources);
        this.vo5p9AUA = (d14g6x.Jg4Z0Io9) wjvz9nzo.Lx1jI.zDWsfFRp(jg4Z0Io9);
    }

    public static d14g6x.Jg4Z0Io9 ivfTYNl(Resources resources, d14g6x.Jg4Z0Io9 jg4Z0Io9) {
        if (jg4Z0Io9 == null) {
            return null;
        }
        return new LksRT6(resources, jg4Z0Io9);
    }

    @Override // d14g6x.Jg4Z0Io9
    public int aXYSYCVY() {
        return this.vo5p9AUA.aXYSYCVY();
    }

    @Override // d14g6x.Jg4Z0Io9
    public Class eLbhX59K() {
        return BitmapDrawable.class;
    }

    @Override // d14g6x.Jg4Z0Io9
    public void eszJ2B0a() {
        this.vo5p9AUA.eszJ2B0a();
    }

    @Override // d14g6x.NUIvmoc
    public void initialize() {
        d14g6x.Jg4Z0Io9 jg4Z0Io9 = this.vo5p9AUA;
        if (jg4Z0Io9 instanceof d14g6x.NUIvmoc) {
            ((d14g6x.NUIvmoc) jg4Z0Io9).initialize();
        }
    }

    @Override // d14g6x.Jg4Z0Io9
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.njNibPNp, (Bitmap) this.vo5p9AUA.get());
    }
}
