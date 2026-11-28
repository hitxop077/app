package coil.fetch;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b implements HicDZW {
    public final azd8af.Lx1jI aXYSYCVY;
    public final Drawable eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements HicDZW.MY3jR {
        @Override // coil.fetch.HicDZW.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public HicDZW eszJ2B0a(Drawable drawable, azd8af.Lx1jI lx1jI, coil.N1vNRFSd n1vNRFSd) {
            return new XbU7b(drawable, lx1jI);
        }
    }

    public XbU7b(Drawable drawable, azd8af.Lx1jI lx1jI) {
        this.eszJ2B0a = drawable;
        this.aXYSYCVY = lx1jI;
    }

    @Override // coil.fetch.HicDZW
    public Object eszJ2B0a(Continuation continuation) {
        Drawable bitmapDrawable;
        boolean zOyaOvpOs = coil.util.Lx1jI.oyaOvpOs(this.eszJ2B0a);
        if (zOyaOvpOs) {
            bitmapDrawable = new BitmapDrawable(this.aXYSYCVY.dUI84().getResources(), coil.util.VVpVRy.eszJ2B0a.eszJ2B0a(this.eszJ2B0a, this.aXYSYCVY.osx7Pl0E(), this.aXYSYCVY.yxejkub(), this.aXYSYCVY.uYRSwDm(), this.aXYSYCVY.eLbhX59K()));
        } else {
            bitmapDrawable = this.eszJ2B0a;
        }
        return new W7Cnq5(bitmapDrawable, zOyaOvpOs, coil.decode.XbU7b.MEMORY);
    }
}
