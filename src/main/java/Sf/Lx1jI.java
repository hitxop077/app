package Sf;

import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.deeplink.DeepLinkData;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Lx1jI {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = 8;
    public static final String[] zDWsfFRp = {SFMiYa.URL_TYPE_MOVIETICKET, "movie_critic", SFMiYa.URL_TYPE_MOVIES_SHOW_TIME, SFMiYa.URL_TYPE_MOVIES_CONTENT, SFMiYa.URL_TYPE_UPCOMING_MOVIES, SFMiYa.URL_TYPE_MOVIE_ORDER_SUMMARY, SFMiYa.URL_TYPE_IMAXPAGE, "actor_details", "cinema-halls-and-movie-theatre", "low-price-movie-tickets", SFMiYa.URL_TYPE_MOVIES_SEAT_LAYOUT, SFMiYa.URL_TYPE_POSTORDER_FB, "offline-movies", SFMiYa.URL_TYPE_MOVIE_PASS, "entertainment_one_pager", SFMiYa.URL_TYPE_MOVIES_GROUPING, "freemovie"};
    public final DeepLinkData eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final Function1 aXYSYCVY;
        public final String eszJ2B0a;

        public AAnYcst(String deeplinkPattern, Function1 functionToExecute) {
            Intrinsics.checkNotNullParameter(deeplinkPattern, "deeplinkPattern");
            Intrinsics.checkNotNullParameter(functionToExecute, "functionToExecute");
            this.eszJ2B0a = deeplinkPattern;
            this.aXYSYCVY = functionToExecute;
        }

        public final Function1 aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "MoviesDeeplink(deeplinkPattern=" + this.eszJ2B0a + ", functionToExecute=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String[] eszJ2B0a() {
            return Lx1jI.zDWsfFRp;
        }

        public MY3jR() {
        }
    }

    public Lx1jI(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        this.eszJ2B0a = deepLinkData;
    }

    public static final Tf.MY3jR bsO5Vo(Lx1jI lx1jI, HashMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new VVpVRy(lx1jI.eszJ2B0a, params).eszJ2B0a();
    }

    public static final Tf.MY3jR jAM6dcNA(Lx1jI lx1jI, HashMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new VVpVRy(lx1jI.eszJ2B0a, params).aXYSYCVY();
    }

    public static final Tf.MY3jR mTWLV(Lx1jI lx1jI, HashMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new VVpVRy(lx1jI.eszJ2B0a, params).zDWsfFRp();
    }

    public static final Tf.MY3jR n84TFkA9(Lx1jI lx1jI, HashMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new VVpVRy(lx1jI.eszJ2B0a, params).ivfTYNl();
    }

    public static final Tf.MY3jR oyaOvpOs(Lx1jI lx1jI, HashMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new VVpVRy(lx1jI.eszJ2B0a, params).rjljd6i();
    }

    public static final Tf.MY3jR rJCQt16(Lx1jI lx1jI, HashMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new VVpVRy(lx1jI.eszJ2B0a, params).zPJpxWz();
    }

    public static final Tf.MY3jR rtsRj(Lx1jI lx1jI, HashMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new VVpVRy(lx1jI.eszJ2B0a, params).osx7Pl0E();
    }

    public static final Tf.MY3jR uTIfLNK0(Lx1jI lx1jI, HashMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new VVpVRy(lx1jI.eszJ2B0a, params).qLLw0g();
    }

    public static final Tf.MY3jR uYRSwDm(Lx1jI lx1jI, HashMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new VVpVRy(lx1jI.eszJ2B0a, params).q1ORKN();
    }

    public static final Tf.MY3jR yxejkub(Lx1jI lx1jI, HashMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new VVpVRy(lx1jI.eszJ2B0a, params).dUI84();
    }

    public final List q1ORKN() {
        return CollectionsKt.mutableListOf(new AAnYcst("paytmmp://movietickets?", new Function1() { // from class: Sf.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.uTIfLNK0(this.njNibPNp, (HashMap) obj);
            }
        }), new AAnYcst("paytmmp://upcoming-movies?", new Function1() { // from class: Sf.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.uYRSwDm(this.njNibPNp, (HashMap) obj);
            }
        }), new AAnYcst("paytmmp://low-price-movie-tickets?", new Function1() { // from class: Sf.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.yxejkub(this.njNibPNp, (HashMap) obj);
            }
        }), new AAnYcst("paytmmp://movie-details?", new Function1() { // from class: Sf.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.mTWLV(this.njNibPNp, (HashMap) obj);
            }
        }), new AAnYcst("paytmmp://movies-show-time?", new Function1() { // from class: Sf.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.rJCQt16(this.njNibPNp, (HashMap) obj);
            }
        }), new AAnYcst("paytmmp://cinema-halls-and-movie-theatre?", new Function1() { // from class: Sf.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.jAM6dcNA(this.njNibPNp, (HashMap) obj);
            }
        }), new AAnYcst("paytmmp://imaxpage?", new Function1() { // from class: Sf.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.rtsRj(this.njNibPNp, (HashMap) obj);
            }
        }), new AAnYcst("paytmmp://movie_order_summary?", new Function1() { // from class: Sf.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.oyaOvpOs(this.njNibPNp, (HashMap) obj);
            }
        }), new AAnYcst("paytmmp://movie_critic?", new Function1() { // from class: Sf.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.n84TFkA9(this.njNibPNp, (HashMap) obj);
            }
        }), new AAnYcst("paytmmp://actor_details?", new Function1() { // from class: Sf.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.bsO5Vo(this.njNibPNp, (HashMap) obj);
            }
        }));
    }

    public final Tf.MY3jR sMxPLer() {
        String mDeepLinkUrl = this.eszJ2B0a.getMDeepLinkUrl();
        Object objInvoke = null;
        if (mDeepLinkUrl != null) {
            for (AAnYcst aAnYcst : q1ORKN()) {
                try {
                    Rf.AAnYcst aAnYcst2 = new Rf.AAnYcst(aAnYcst.eszJ2B0a());
                    if (aAnYcst2.dUI84(mDeepLinkUrl)) {
                        HashMap map = new HashMap();
                        map.putAll(aAnYcst2.osx7Pl0E());
                        map.putAll(aAnYcst2.ivfTYNl());
                        objInvoke = aAnYcst.aXYSYCVY().invoke(map);
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        }
        Tf.MY3jR mY3jR = (Tf.MY3jR) objInvoke;
        return mY3jR == null ? new VVpVRy(this.eszJ2B0a, new HashMap()).qLLw0g() : mY3jR;
    }
}
