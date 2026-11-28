package p282j6;

import android.content.Context;
import com.paytm.paicommon.HicDZW;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p405n6.AAnYcst;
import p466p6.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS {
    public static final Bv3FS eszJ2B0a = new Bv3FS();
    public static volatile HicDZW[] aXYSYCVY = new HicDZW[LNd998w.MY3jR.values().length];
    public static volatile AAnYcst.C1573AAnYcst[] eLbhX59K = new AAnYcst.C1573AAnYcst[LNd998w.MY3jR.values().length];

    public final void aXYSYCVY(LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        synchronized (this) {
            aXYSYCVY[sdkType.ordinal()] = null;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final HicDZW dUI84(LNd998w.MY3jR mY3jR) {
        int iOrdinal = mY3jR.ordinal();
        if (aXYSYCVY.length <= iOrdinal) {
            return null;
        }
        return aXYSYCVY[iOrdinal];
    }

    public final HicDZW eLbhX59K(Context context, LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        int iOrdinal = sdkType.ordinal();
        if (aXYSYCVY[iOrdinal] == null) {
            synchronized (Bv3FS.class) {
                try {
                    if (aXYSYCVY[iOrdinal] == null) {
                        aXYSYCVY[iOrdinal] = new HicDZW(context, sdkType);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        HicDZW hicDZW = aXYSYCVY[iOrdinal];
        Intrinsics.checkNotNull(hicDZW);
        return hicDZW;
    }

    public final AAnYcst.C1573AAnYcst eszJ2B0a(LNd998w.MY3jR mY3jR) {
        AAnYcst aAnYcst = new AAnYcst();
        eLbhX59K[mY3jR.ordinal()] = aAnYcst.eszJ2B0a();
        return aAnYcst.eszJ2B0a();
    }

    public final AAnYcst.C1573AAnYcst ivfTYNl(LNd998w.MY3jR mY3jR) {
        int iOrdinal = mY3jR.ordinal();
        if (eLbhX59K.length <= iOrdinal) {
            return null;
        }
        return eLbhX59K[iOrdinal];
    }

    public final HicDZW osx7Pl0E(LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        return dUI84(sdkType);
    }

    public final AAnYcst.C1573AAnYcst zDWsfFRp(LNd998w.MY3jR sdkType) {
        AAnYcst.C1573AAnYcst c1573AAnYcstIvfTYNl;
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        AAnYcst.C1573AAnYcst c1573AAnYcstIvfTYNl2 = ivfTYNl(sdkType);
        if (c1573AAnYcstIvfTYNl2 != null) {
            return c1573AAnYcstIvfTYNl2;
        }
        synchronized (this) {
            Bv3FS bv3FS = eszJ2B0a;
            c1573AAnYcstIvfTYNl = bv3FS.ivfTYNl(sdkType);
            if (c1573AAnYcstIvfTYNl == null) {
                c1573AAnYcstIvfTYNl = bv3FS.eszJ2B0a(sdkType);
            }
        }
        return c1573AAnYcstIvfTYNl;
    }
}
