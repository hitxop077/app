package giabc;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import coil3.JmXmcSi;
import coil3.NUIvmoc;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst implements JQAVH {
    public final aa9a0.SFMiYa aXYSYCVY;
    public final Bitmap eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements JQAVH.MY3jR {
        @Override // giabc.JQAVH.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public JQAVH eszJ2B0a(Bitmap bitmap, aa9a0.SFMiYa sFMiYa, NUIvmoc nUIvmoc) {
            return new AAnYcst(bitmap, sFMiYa);
        }
    }

    public AAnYcst(Bitmap bitmap, aa9a0.SFMiYa sFMiYa) {
        this.eszJ2B0a = bitmap;
        this.aXYSYCVY = sFMiYa;
    }

    @Override // giabc.JQAVH
    public Object eszJ2B0a(Continuation continuation) {
        return new Bv3FS(JmXmcSi.eLbhX59K(new BitmapDrawable(this.aXYSYCVY.eLbhX59K().getResources(), this.eszJ2B0a)), false, coil3.decode.XbU7b.MEMORY);
    }
}
