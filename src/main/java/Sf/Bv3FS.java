package Sf;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.deeplink.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class Bv3FS {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JmXmcSi aXYSYCVY(DeepLinkData deepLinkData) {
            if (deepLinkData == null) {
                return new JmXmcSi.MY3jR("Deeplink data is null");
            }
            if (deepLinkData.getMOriginalUrl() == null || !Rf.RFQ3AA8.eszJ2B0a(deepLinkData)) {
                eszJ2B0a(deepLinkData);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            String mOriginalUrl = deepLinkData.getMOriginalUrl();
            return mOriginalUrl != null ? Bv3FS.eszJ2B0a.eLbhX59K(mOriginalUrl) : false ? JmXmcSi.AAnYcst.eszJ2B0a : new JmXmcSi.MY3jR("Either issue with mOriginal url or handleMoviesWebLinks returned false");
        }

        public final boolean eLbhX59K(String str) {
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) "/movies/h5movies", false, 2, (Object) null)) {
                Tf.AAnYcst.eszJ2B0a.eLbhX59K(str);
                return true;
            }
            if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "/movies", false, 2, (Object) null)) {
                return false;
            }
            Tf.AAnYcst.eszJ2B0a.zDWsfFRp(str);
            return true;
        }

        public final void eszJ2B0a(DeepLinkData deepLinkData) {
            Tf.AAnYcst.eszJ2B0a.aXYSYCVY(new Lx1jI(deepLinkData).sMxPLer());
        }

        public final void ivfTYNl(String orderid) {
            Intrinsics.checkNotNullParameter(orderid, "orderid");
            String strUYRSwDm = Tf.RFQ3AA8.eszJ2B0a.uYRSwDm(orderid);
            if (strUYRSwDm != null) {
                eLbhX59K(strUYRSwDm);
            }
        }

        public final void zDWsfFRp() {
            String strQLLw0g = Tf.RFQ3AA8.eszJ2B0a.qLLw0g(new Tf.MY3jR.GU39Hcg(null, 1, null));
            if (strQLLw0g != null) {
                eLbhX59K(strQLLw0g);
            }
        }

        public MY3jR() {
        }
    }
}
