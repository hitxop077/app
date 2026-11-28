package Tf;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class RFQ3AA8 {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY(Tf.MY3jR.C0191MY3jR cjrMoviesH5) {
            Intrinsics.checkNotNullParameter(cjrMoviesH5, "cjrMoviesH5");
            Uri.Builder builderELbhX59K = eLbhX59K();
            if (builderELbhX59K != null) {
                builderELbhX59K.appendPath("celebrity");
            }
            if (builderELbhX59K != null) {
                builderELbhX59K.appendPath("x-" + cjrMoviesH5.eszJ2B0a());
            }
            if (builderELbhX59K != null) {
                return builderELbhX59K.toString();
            }
            return null;
        }

        public final String dUI84(Tf.MY3jR.LNd998w cjrMoviesH5) {
            Intrinsics.checkNotNullParameter(cjrMoviesH5, "cjrMoviesH5");
            Uri.Builder builderELbhX59K = eLbhX59K();
            if (builderELbhX59K != null) {
                builderELbhX59K.appendPath("imax");
            }
            String strEszJ2B0a = cjrMoviesH5.eszJ2B0a();
            if (strEszJ2B0a != null && ExtensionsKt.isNotNullNotBlank(strEszJ2B0a) && builderELbhX59K != null) {
                builderELbhX59K.appendQueryParameter("city", cjrMoviesH5.eszJ2B0a());
            }
            if (builderELbhX59K != null) {
                return builderELbhX59K.toString();
            }
            return null;
        }

        public final Uri.Builder eLbhX59K() {
            return Uri.parse(zDWsfFRp()).buildUpon();
        }

        public final Uri.Builder eszJ2B0a(Uri.Builder builder, String str) {
            String lowerCase;
            if (TextUtils.isEmpty(str)) {
                str = Rf.MY3jR.eszJ2B0a.aXYSYCVY();
            }
            if (ExtensionsKt.isNotNullNotBlank(str) && !Intrinsics.areEqual(SFMiYa.ORDER_SUMMARY_STATUS_NULL, str)) {
                if (str != null) {
                    lowerCase = str.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                builder.appendPath(lowerCase);
            }
            return builder;
        }

        public final String ivfTYNl(Tf.MY3jR.AAnYcst cjrMoviesH5) {
            Intrinsics.checkNotNullParameter(cjrMoviesH5, "cjrMoviesH5");
            Uri.Builder builderELbhX59K = eLbhX59K();
            if (builderELbhX59K != null) {
                RFQ3AA8.eszJ2B0a.eszJ2B0a(builderELbhX59K, cjrMoviesH5.aXYSYCVY());
            }
            if (builderELbhX59K != null) {
                builderELbhX59K.appendPath("x-c");
            }
            if (builderELbhX59K != null) {
                builderELbhX59K.appendPath(cjrMoviesH5.eszJ2B0a());
            }
            if (builderELbhX59K != null) {
                return builderELbhX59K.toString();
            }
            return null;
        }

        public final String oZ7qYn(Tf.MY3jR.XbU7b cjrMoviesH5) {
            Intrinsics.checkNotNullParameter(cjrMoviesH5, "cjrMoviesH5");
            Uri.Builder builderBuildUpon = Uri.parse(zDWsfFRp()).buildUpon();
            if (builderBuildUpon != null) {
                builderBuildUpon.appendPath("x-critic-reviews-" + cjrMoviesH5.eszJ2B0a());
            }
            if (builderBuildUpon != null) {
                return builderBuildUpon.toString();
            }
            return null;
        }

        public final String osx7Pl0E(Tf.MY3jR.RFQ3AA8 cjrMoviesH5) {
            Intrinsics.checkNotNullParameter(cjrMoviesH5, "cjrMoviesH5");
            Uri.Builder builderELbhX59K = eLbhX59K();
            if (builderELbhX59K != null) {
                RFQ3AA8.eszJ2B0a.eszJ2B0a(builderELbhX59K, cjrMoviesH5.eszJ2B0a());
            }
            if (builderELbhX59K != null) {
                builderELbhX59K.appendPath("cinema-halls-and-movie-theatre");
            }
            if (builderELbhX59K != null) {
                return builderELbhX59K.toString();
            }
            return null;
        }

        public final String q1ORKN(Tf.MY3jR.N1vNRFSd cjrMoviesH5) {
            Intrinsics.checkNotNullParameter(cjrMoviesH5, "cjrMoviesH5");
            Uri.Builder builderBuildUpon = Uri.parse(zDWsfFRp()).buildUpon();
            if (builderBuildUpon != null) {
                RFQ3AA8.eszJ2B0a.eszJ2B0a(builderBuildUpon, cjrMoviesH5.eszJ2B0a());
            }
            if (builderBuildUpon != null) {
                builderBuildUpon.appendPath("low-price-movie-tickets");
            }
            if (builderBuildUpon != null) {
                return builderBuildUpon.toString();
            }
            return null;
        }

        public final String qLLw0g(Tf.MY3jR.GU39Hcg cjrMoviesH5) {
            Intrinsics.checkNotNullParameter(cjrMoviesH5, "cjrMoviesH5");
            Uri.Builder builderBuildUpon = Uri.parse(zDWsfFRp()).buildUpon();
            if (builderBuildUpon != null) {
                RFQ3AA8.eszJ2B0a.eszJ2B0a(builderBuildUpon, cjrMoviesH5.eszJ2B0a());
            }
            if (builderBuildUpon != null) {
                return builderBuildUpon.toString();
            }
            return null;
        }

        public final String rjljd6i(Tf.MY3jR.XbU7b cjrMoviesH5) {
            Intrinsics.checkNotNullParameter(cjrMoviesH5, "cjrMoviesH5");
            if (cjrMoviesH5.aXYSYCVY() == 3) {
                return oZ7qYn(cjrMoviesH5);
            }
            Uri.Builder builderBuildUpon = Uri.parse(zDWsfFRp()).buildUpon();
            if (builderBuildUpon != null) {
                builderBuildUpon.appendPath("x-movie-detail-" + cjrMoviesH5.eszJ2B0a());
            }
            if (builderBuildUpon != null) {
                return builderBuildUpon.toString();
            }
            return null;
        }

        public final String uYRSwDm(String orderId) {
            Intrinsics.checkNotNullParameter(orderId, "orderId");
            Uri.Builder builderELbhX59K = eLbhX59K();
            if (builderELbhX59K != null) {
                builderELbhX59K.appendPath("myorders");
            }
            if (builderELbhX59K != null) {
                builderELbhX59K.appendPath(orderId);
            }
            if (builderELbhX59K != null) {
                return builderELbhX59K.toString();
            }
            return null;
        }

        public final String yxejkub(Tf.MY3jR.JQAVH cjrMoviesH5) {
            Intrinsics.checkNotNullParameter(cjrMoviesH5, "cjrMoviesH5");
            Uri.Builder builderBuildUpon = Uri.parse(zDWsfFRp()).buildUpon();
            if (builderBuildUpon != null) {
                builderBuildUpon.appendPath(SFMiYa.URL_TYPE_UPCOMING_MOVIES);
            }
            String strEszJ2B0a = cjrMoviesH5.eszJ2B0a();
            if (strEszJ2B0a != null && ExtensionsKt.isNotNullNotBlank(strEszJ2B0a) && builderBuildUpon != null) {
                builderBuildUpon.appendQueryParameter("city", cjrMoviesH5.eszJ2B0a());
            }
            String strAXYSYCVY = cjrMoviesH5.aXYSYCVY();
            if (strAXYSYCVY != null && ExtensionsKt.isNotNullNotBlank(strAXYSYCVY) && builderBuildUpon != null) {
                builderBuildUpon.appendQueryParameter(SFMiYa.PUSH_FILTER_DETAILS, cjrMoviesH5.aXYSYCVY());
            }
            if (builderBuildUpon != null) {
                return builderBuildUpon.toString();
            }
            return null;
        }

        public final String zDWsfFRp() {
            String str = p480pl.MY3jR.mTWLV() ? "https://staging.paytm.com/movies/h5movies/" : "https://paytm.com/movies/h5movies/";
            String strMO2eijT = GTMLoader.pGHyP().mO2eijT("movies_h5_url");
            return strMO2eijT == null ? str : strMO2eijT;
        }

        public final String zPJpxWz(Tf.MY3jR.W7Cnq5 cjrMoviesH5) {
            Intrinsics.checkNotNullParameter(cjrMoviesH5, "cjrMoviesH5");
            Uri.Builder builderBuildUpon = Uri.parse(zDWsfFRp()).buildUpon();
            if (builderBuildUpon != null) {
                RFQ3AA8.eszJ2B0a.eszJ2B0a(builderBuildUpon, cjrMoviesH5.eszJ2B0a());
            }
            if (builderBuildUpon != null) {
                builderBuildUpon.appendPath("x-movie-ticket-booking-" + cjrMoviesH5.aXYSYCVY());
            }
            if (builderBuildUpon != null) {
                return builderBuildUpon.toString();
            }
            return null;
        }

        public MY3jR() {
        }

        public final String uTIfLNK0(Tf.MY3jR.HicDZW hicDZW) {
            Intrinsics.checkNotNullParameter(hicDZW, RMYshdd.YkyMtVBcXZe);
            return uYRSwDm(hicDZW.eszJ2B0a());
        }
    }
}
