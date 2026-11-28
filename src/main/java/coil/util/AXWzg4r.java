package coil.util;

import android.content.Context;
import kotlin.io.FilesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AXWzg4r {
    public static coil.disk.MY3jR aXYSYCVY;
    public static final AXWzg4r eszJ2B0a = new AXWzg4r();

    public final synchronized coil.disk.MY3jR eszJ2B0a(Context context) {
        coil.disk.MY3jR mY3jREszJ2B0a;
        mY3jREszJ2B0a = aXYSYCVY;
        if (mY3jREszJ2B0a == null) {
            mY3jREszJ2B0a = new coil.disk.MY3jR.C0805MY3jR().eLbhX59K(FilesKt.resolve(Lx1jI.q1ORKN(context), "image_cache")).eszJ2B0a();
            aXYSYCVY = mY3jREszJ2B0a;
        }
        return mY3jREszJ2B0a;
    }
}
