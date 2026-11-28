package Tf;

import android.os.Bundle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.deeplink.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final void aXYSYCVY(MY3jR cjrMoviesH5) {
        String strUTIfLNK0;
        Intrinsics.checkNotNullParameter(cjrMoviesH5, "cjrMoviesH5");
        if (cjrMoviesH5 instanceof MY3jR.GU39Hcg) {
            strUTIfLNK0 = RFQ3AA8.eszJ2B0a.qLLw0g((MY3jR.GU39Hcg) cjrMoviesH5);
        } else if (cjrMoviesH5 instanceof MY3jR.W7Cnq5) {
            strUTIfLNK0 = RFQ3AA8.eszJ2B0a.zPJpxWz((MY3jR.W7Cnq5) cjrMoviesH5);
        } else if (cjrMoviesH5 instanceof MY3jR.XbU7b) {
            strUTIfLNK0 = RFQ3AA8.eszJ2B0a.rjljd6i((MY3jR.XbU7b) cjrMoviesH5);
        } else if (cjrMoviesH5 instanceof MY3jR.JQAVH) {
            strUTIfLNK0 = RFQ3AA8.eszJ2B0a.yxejkub((MY3jR.JQAVH) cjrMoviesH5);
        } else if (cjrMoviesH5 instanceof MY3jR.AAnYcst) {
            strUTIfLNK0 = RFQ3AA8.eszJ2B0a.ivfTYNl((MY3jR.AAnYcst) cjrMoviesH5);
        } else if (cjrMoviesH5 instanceof MY3jR.RFQ3AA8) {
            strUTIfLNK0 = RFQ3AA8.eszJ2B0a.osx7Pl0E((MY3jR.RFQ3AA8) cjrMoviesH5);
        } else if (cjrMoviesH5 instanceof MY3jR.N1vNRFSd) {
            strUTIfLNK0 = RFQ3AA8.eszJ2B0a.q1ORKN((MY3jR.N1vNRFSd) cjrMoviesH5);
        } else if (cjrMoviesH5 instanceof MY3jR.C0191MY3jR) {
            strUTIfLNK0 = RFQ3AA8.eszJ2B0a.aXYSYCVY((MY3jR.C0191MY3jR) cjrMoviesH5);
        } else if (cjrMoviesH5 instanceof MY3jR.LNd998w) {
            strUTIfLNK0 = RFQ3AA8.eszJ2B0a.dUI84((MY3jR.LNd998w) cjrMoviesH5);
        } else {
            if (!(cjrMoviesH5 instanceof MY3jR.HicDZW)) {
                throw new NoWhenBranchMatchedException();
            }
            strUTIfLNK0 = RFQ3AA8.eszJ2B0a.uTIfLNK0((MY3jR.HicDZW) cjrMoviesH5);
        }
        if (strUTIfLNK0 == null || strUTIfLNK0.length() == 0) {
            return;
        }
        ivfTYNl(strUTIfLNK0);
    }

    public final void eLbhX59K(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        ivfTYNl(url);
    }

    public final Bundle eszJ2B0a() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("showCrossButton", false);
        bundle.putString("vertical_name", "MOVIES");
        bundle.putBoolean("paytmShowTitleBar", false);
        return bundle;
    }

    public final void ivfTYNl(String str) {
        if (str.length() > 0) {
            UjGBKKw.qLLw0g().n84TFkA9("movies", "4bcd546ef380454ab9695c0f1857734b", str, eszJ2B0a(), null, false, CJRJarvisApplication.INSTANCE.aXYSYCVY());
        }
    }

    public final void zDWsfFRp(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        ivfTYNl(StringsKt.replaceFirst$default(url, "/movies", "/movies/h5movies", false, 4, (Object) null));
    }
}
