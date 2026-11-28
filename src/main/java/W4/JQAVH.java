package W4;

import android.content.Context;
import androidx.work.XR9Xco;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JQAVH {
    public static final JQAVH eszJ2B0a = new JQAVH();

    public final XR9Xco.MY3jR eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            try {
                if (XbU7b.osx7Pl0E()) {
                    XR9Xco.MY3jR mY3jREszJ2B0a = XR9Xco.MY3jR.eszJ2B0a();
                    Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "failure(...)");
                    return mY3jREszJ2B0a;
                }
                if (!XbU7b.eLbhX59K().aXYSYCVY.eszJ2B0a()) {
                    XR9Xco.MY3jR mY3jREszJ2B0a2 = XR9Xco.MY3jR.eszJ2B0a();
                    Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a2, "failure(...)");
                    return mY3jREszJ2B0a2;
                }
                e5.XbU7b.MY3jR mY3jR = p128e5.XbU7b.aXYSYCVY;
                p128e5.LNd998w lNd998wAXYSYCVY = mY3jR.eszJ2B0a().aXYSYCVY();
                p128e5.MY3jR mY3jREszJ2B0a3 = mY3jR.eszJ2B0a().eszJ2B0a();
                p220h5.MY3jR mY3jREszJ2B0a4 = mY3jREszJ2B0a3.eszJ2B0a();
                if (mY3jREszJ2B0a4 == null) {
                    XR9Xco.MY3jR mY3jREszJ2B0a5 = XR9Xco.MY3jR.eszJ2B0a();
                    Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a5, "failure(...)");
                    return mY3jREszJ2B0a5;
                }
                Map mapAXYSYCVY = mY3jREszJ2B0a3.aXYSYCVY();
                String strQ1ORKN = mY3jREszJ2B0a4.q1ORKN();
                if (strQ1ORKN == null || strQ1ORKN.length() == 0) {
                    throw new p404n5.MY3jR("config.serverEndPoints is null");
                }
                if (mapAXYSYCVY == null || mapAXYSYCVY.isEmpty()) {
                    throw new p404n5.MY3jR("config.secret is null");
                }
                try {
                    if (new p435o5.MY3jR(context, lNd998wAXYSYCVY, mY3jREszJ2B0a4, mapAXYSYCVY).eszJ2B0a(true)) {
                        XR9Xco.MY3jR mY3jRELbhX59K = XR9Xco.MY3jR.eLbhX59K();
                        Intrinsics.checkNotNull(mY3jRELbhX59K);
                        return mY3jRELbhX59K;
                    }
                    XR9Xco.MY3jR mY3jRAXYSYCVY = XR9Xco.MY3jR.aXYSYCVY();
                    Intrinsics.checkNotNull(mY3jRAXYSYCVY);
                    return mY3jRAXYSYCVY;
                } catch (p404n5.MY3jR unused) {
                    XR9Xco.MY3jR mY3jREszJ2B0a6 = XR9Xco.MY3jR.eszJ2B0a();
                    Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a6, "failure(...)");
                    return mY3jREszJ2B0a6;
                }
            } catch (p159f5.MY3jR e10) {
                e10.getMessage();
                XR9Xco.MY3jR mY3jREszJ2B0a7 = XR9Xco.MY3jR.eszJ2B0a();
                Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a7, "failure(...)");
                return mY3jREszJ2B0a7;
            } catch (Exception e11) {
                e11.getMessage();
                XR9Xco.MY3jR mY3jREszJ2B0a8 = XR9Xco.MY3jR.eszJ2B0a();
                Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a8, "failure(...)");
                return mY3jREszJ2B0a8;
            }
        } catch (p404n5.MY3jR e12) {
            e12.getMessage();
            XR9Xco.MY3jR mY3jREszJ2B0a9 = XR9Xco.MY3jR.eszJ2B0a();
            Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a9, "failure(...)");
            return mY3jREszJ2B0a9;
        }
    }
}
