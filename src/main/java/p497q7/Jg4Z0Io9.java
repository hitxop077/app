package p497q7;

import Ac.HicDZW;
import android.content.Context;
import androidx.biometric.LNd998w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Jg4Z0Io9 {
    public static final Jg4Z0Io9 eszJ2B0a = new Jg4Z0Io9();

    public final boolean aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            LNd998w lNd998wOZ7qYn = LNd998w.oZ7qYn(context);
            Intrinsics.checkNotNullExpressionValue(lNd998wOZ7qYn, "from(...)");
            return lNd998wOZ7qYn.aXYSYCVY(255) == 0;
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            return false;
        }
    }

    public final boolean eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Intrinsics.areEqual(eszJ2B0a(context), "bio_strong");
    }

    public final String eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            LNd998w lNd998wOZ7qYn = LNd998w.oZ7qYn(context);
            Intrinsics.checkNotNullExpressionValue(lNd998wOZ7qYn, "from(...)");
            int iAXYSYCVY = lNd998wOZ7qYn.aXYSYCVY(15);
            if (iAXYSYCVY == 0 || iAXYSYCVY == 11) {
                return "bio_strong";
            }
            int iAXYSYCVY2 = lNd998wOZ7qYn.aXYSYCVY(255);
            return (iAXYSYCVY2 == 0 || iAXYSYCVY2 == 11) ? "bio_weak" : "none";
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            return "none";
        }
    }
}
