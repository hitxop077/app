package p425np;

import Fd.AAnYcst;
import Fd.MY3jR;
import Hd.LNd998w;
import android.net.Uri;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.storefront.view.activity.SFSliderActivity;
import p497q7.SFMiYa;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RFQ3AA8 {
    public static volatile Boolean ivfTYNl;
    public static volatile List oZ7qYn;
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final Set aXYSYCVY = SetsKt.setOf((Object[]) new String[]{"storefront.paytm.com", "api.paytm.com", "storefront-staging.paytm.com", "storefront-beta.paytm.com"});
    public static final Set eLbhX59K = SetsKt.setOf((Object[]) new String[]{"catalog.paytm.com", "catalog.paytmmall.com", "middleware.paytm.com", "middleware.paytmmall.com", "catalog-staging.paytm.com", "catalog-staging.paytmmall.com", "middleware-staging.paytm.com", "middleware-staging.paytmmall.com", "catalog-beta.paytm.com", "catalog-beta.paytmmall.com", "middleware-beta.paytm.com", "middleware-beta.paytmmall.com"});
    public static final Set zDWsfFRp = SetsKt.setOf((Object[]) new String[]{"sflanding", SFSliderActivity.URL_TYPE_SF_SLIDER, "homepage", "homepage_secondary", "deals"});
    public static final Lazy osx7Pl0E = LazyKt.lazy(new Function0() { // from class: np.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RFQ3AA8.mTWLV();
        }
    });
    public static final Lazy dUI84 = LazyKt.lazy(new Function0() { // from class: np.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RFQ3AA8.rJCQt16();
        }
    });
    public static final int rjljd6i = 8;

    public static final Set mTWLV() {
        return AAnYcst.eszJ2B0a.ivfTYNl(aXYSYCVY);
    }

    public static final Set rJCQt16() {
        return AAnYcst.eszJ2B0a.ivfTYNl(SetsKt.plus(aXYSYCVY, (Iterable) eLbhX59K));
    }

    public final Set dUI84() {
        return (Set) dUI84.getValue();
    }

    public final List eLbhX59K() {
        List list = oZ7qYn;
        if (list != null) {
            return list;
        }
        List listJAM6dcNA = jAM6dcNA();
        oZ7qYn = listJAM6dcNA;
        return listJAM6dcNA;
    }

    public final Set ivfTYNl() {
        return dUI84();
    }

    public final List jAM6dcNA() {
        List listAXYSYCVY = MY3jR.eszJ2B0a.aXYSYCVY(n84TFkA9("whiteListedSfUrls"));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listAXYSYCVY) {
            String str = (String) obj;
            if (StringsKt.startsWith(str, "https://", true) && str.length() > 8) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final String n84TFkA9(String str) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(str, "");
            if (strKHUok5hr == null) {
                strKHUok5hr = "";
            }
            objM429constructorimpl = Result.m429constructorimpl(strKHUok5hr);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return (String) (Result.m435isFailureimpl(objM429constructorimpl) ? "" : objM429constructorimpl);
    }

    public final boolean oZ7qYn(String str) {
        if (str == null) {
            return false;
        }
        Set set = zDWsfFRp;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return set.contains(lowerCase);
    }

    public final Set osx7Pl0E() {
        return (Set) osx7Pl0E.getValue();
    }

    public final Set oyaOvpOs() {
        return osx7Pl0E();
    }

    public final boolean q1ORKN() {
        Boolean bool = ivfTYNl;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zRtsRj = rtsRj();
        ivfTYNl = Boolean.valueOf(zRtsRj);
        return zRtsRj;
    }

    public final boolean qLLw0g(String str, String str2) {
        String queryParameter;
        if (!oZ7qYn(str) || str2 == null || StringsKt.isBlank(str2) || !q1ORKN()) {
            return true;
        }
        try {
            Uri uri = Uri.parse(str2);
            if (uri.isOpaque() || (queryParameter = uri.getQueryParameter("url")) == null || StringsKt.isBlank(queryParameter)) {
                return true;
            }
            return yxejkub(str, queryParameter, SFMiYa.INTENT_QUERY);
        } catch (Exception unused) {
            return false;
        }
    }

    public final void rjljd6i() {
        ivfTYNl = null;
    }

    public final boolean rtsRj() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(C6.AAnYcst.aXYSYCVY.dUI84(CJRJarvisApplication.INSTANCE.aXYSYCVY(), CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).qLLw0g("enforceDeeplinkUrlAllowlist", true, false)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Boolean bool = Boolean.TRUE;
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = bool;
        }
        return ((Boolean) objM429constructorimpl).booleanValue();
    }

    public final boolean uTIfLNK0(String str, String str2) {
        if (oZ7qYn(str) && str2 != null && !StringsKt.isBlank(str2) && q1ORKN()) {
            return yxejkub(str, str2, "resolved");
        }
        return true;
    }

    public final boolean uYRSwDm(String url, String flow, String stage) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(stage, "stage");
        return zDWsfFRp(url, oyaOvpOs(), flow, stage);
    }

    public final boolean yxejkub(String str, String url, String stage) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (!oZ7qYn(str)) {
            return true;
        }
        if (StringsKt.equals(str, "deals", true)) {
            if (str == null) {
                str = "deals";
            }
            return zPJpxWz(url, str, stage);
        }
        if (str == null) {
            str = "sflanding";
        }
        return uYRSwDm(url, str, stage);
    }

    public final boolean zDWsfFRp(String str, Set set, String str2, String str3) {
        LNd998w lNd998wOZ7qYn = AAnYcst.eszJ2B0a.oZ7qYn(str, set, eLbhX59K());
        lNd998wOZ7qYn.eszJ2B0a();
        if (lNd998wOZ7qYn.zDWsfFRp() || lNd998wOZ7qYn.eLbhX59K()) {
            return true;
        }
        Objects.toString(lNd998wOZ7qYn.aXYSYCVY());
        return false;
    }

    public final boolean zPJpxWz(String url, String flow, String stage) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(stage, "stage");
        return zDWsfFRp(url, ivfTYNl(), flow, stage);
    }
}
