package de9omo38;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface AAnYcst {
    public static final MY3jR eszJ2B0a = MY3jR.eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final String aXYSYCVY;
        public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();

        static {
            String simpleName = AAnYcst.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            aXYSYCVY = simpleName;
        }

        public final String aXYSYCVY() {
            return aXYSYCVY;
        }

        public final AAnYcst eszJ2B0a() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                return XbU7b.aXYSYCVY;
            }
            if (i10 >= 29) {
                return N1vNRFSd.aXYSYCVY;
            }
            return i10 >= 28 ? LNd998w.aXYSYCVY : RFQ3AA8.aXYSYCVY;
        }
    }

    Rect eszJ2B0a(Activity activity);
}
