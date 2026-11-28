package giabc;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil3.JmXmcSi;
import coil3.NUIvmoc;
import coil3.util.ZKBAd;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg implements JQAVH {
    public final aa9a0.SFMiYa aXYSYCVY;
    public final Drawable eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements JQAVH.MY3jR {
        @Override // giabc.JQAVH.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public JQAVH eszJ2B0a(Drawable drawable, aa9a0.SFMiYa sFMiYa, NUIvmoc nUIvmoc) {
            return new GU39Hcg(drawable, sFMiYa);
        }
    }

    public GU39Hcg(Drawable drawable, aa9a0.SFMiYa sFMiYa) {
        this.eszJ2B0a = drawable;
        this.aXYSYCVY = sFMiYa;
    }

    @Override // giabc.JQAVH
    public Object eszJ2B0a(Continuation continuation) {
        Drawable bitmapDrawable;
        boolean zOZ7qYn = ZKBAd.oZ7qYn(this.eszJ2B0a);
        if (zOZ7qYn) {
            bitmapDrawable = new BitmapDrawable(this.aXYSYCVY.eLbhX59K().getResources(), coil3.util.W7Cnq5.eszJ2B0a.eszJ2B0a(this.eszJ2B0a, aa9a0.GU39Hcg.dUI84(this.aXYSYCVY), this.aXYSYCVY.qLLw0g(), this.aXYSYCVY.zPJpxWz(), this.aXYSYCVY.rjljd6i() == bk1xwvoq.RFQ3AA8.INEXACT));
        } else {
            bitmapDrawable = this.eszJ2B0a;
        }
        return new Bv3FS(JmXmcSi.eLbhX59K(bitmapDrawable), zOZ7qYn, coil3.decode.XbU7b.MEMORY);
    }
}
