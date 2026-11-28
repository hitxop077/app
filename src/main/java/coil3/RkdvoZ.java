package coil3;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.ZTkvew3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RkdvoZ {
    public static final boolean aXYSYCVY(Jg4Z0Io9.MY3jR mY3jR) {
        return Build.VERSION.SDK_INT >= 29 && AXWzg4r.eLbhX59K(mY3jR) && Intrinsics.areEqual(AXWzg4r.eszJ2B0a(mY3jR), coil3.decode.U080F.eLbhX59K);
    }

    public static final aa9a0.LNd998w eLbhX59K(aa9a0.XbU7b xbU7b, ZTkvew3 zTkvew3) {
        xbU7b.eImdmIyv();
        return new aa9a0.VVpVRy(zTkvew3);
    }

    public static final GU39Hcg.MY3jR eszJ2B0a(GU39Hcg.MY3jR mY3jR, Jg4Z0Io9.MY3jR mY3jR2) {
        mY3jR.zPJpxWz(new kk6cju.MY3jR(), Reflection.getOrCreateKotlinClass(Uri.class));
        mY3jR.zPJpxWz(new kk6cju.N1vNRFSd(), Reflection.getOrCreateKotlinClass(Integer.class));
        mY3jR.qLLw0g(new wr6ejf8.MY3jR(), Reflection.getOrCreateKotlinClass(EY5bX.class));
        mY3jR.rjljd6i(new giabc.MY3jR.C1382MY3jR(), Reflection.getOrCreateKotlinClass(EY5bX.class));
        mY3jR.rjljd6i(new giabc.XbU7b.MY3jR(), Reflection.getOrCreateKotlinClass(EY5bX.class));
        mY3jR.rjljd6i(new giabc.SFMiYa.MY3jR(), Reflection.getOrCreateKotlinClass(EY5bX.class));
        mY3jR.rjljd6i(new giabc.GU39Hcg.MY3jR(), Reflection.getOrCreateKotlinClass(Drawable.class));
        mY3jR.rjljd6i(new giabc.AAnYcst.MY3jR(), Reflection.getOrCreateKotlinClass(Bitmap.class));
        p349lb.GU39Hcg gU39HcgAXYSYCVY = p349lb.Bv3FS.aXYSYCVY(AXWzg4r.aXYSYCVY(mY3jR2), 0, 2, null);
        if (aXYSYCVY(mY3jR2)) {
            mY3jR.dUI84(new coil3.decode.GMtmhHQ.MY3jR(gU39HcgAXYSYCVY));
        }
        mY3jR.dUI84(new coil3.decode.RFQ3AA8.C0814RFQ3AA8(gU39HcgAXYSYCVY, AXWzg4r.eszJ2B0a(mY3jR2)));
        return mY3jR;
    }

    public static final boolean zDWsfFRp(aa9a0.XbU7b xbU7b) {
        xbU7b.eImdmIyv();
        return (xbU7b.c1pvtY() instanceof bk1xwvoq.JQAVH) || aa9a0.GU39Hcg.zPJpxWz(xbU7b) != null;
    }
}
