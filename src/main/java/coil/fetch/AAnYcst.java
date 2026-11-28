package coil.fetch;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst implements HicDZW {
    public final azd8af.Lx1jI aXYSYCVY;
    public final Bitmap eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements HicDZW.MY3jR {
        @Override // coil.fetch.HicDZW.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public HicDZW eszJ2B0a(Bitmap bitmap, azd8af.Lx1jI lx1jI, coil.N1vNRFSd n1vNRFSd) {
            return new AAnYcst(bitmap, lx1jI);
        }
    }

    public AAnYcst(Bitmap bitmap, azd8af.Lx1jI lx1jI) {
        this.eszJ2B0a = bitmap;
        this.aXYSYCVY = lx1jI;
    }

    @Override // coil.fetch.HicDZW
    public Object eszJ2B0a(Continuation continuation) {
        return new W7Cnq5(new BitmapDrawable(this.aXYSYCVY.dUI84().getResources(), this.eszJ2B0a), false, coil.decode.XbU7b.MEMORY);
    }
}
