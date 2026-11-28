package ysf3a8;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.webkit.WebView;
import eti6s88.Gyx10a;
import eti6s88.SFMiYa;
import eti6s88.U080F;
import eti6s88.VI3TfJlk;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;
import java.util.WeakHashMap;
import ku.XbU7b;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LNd998w {
    public static final Uri eszJ2B0a = Uri.parse(XbU7b.ANY_MARKER);
    public static final Uri aXYSYCVY = Uri.parse("");
    public static final WeakHashMap eLbhX59K = new WeakHashMap();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface MY3jR {
        void eszJ2B0a(WebView webView, AAnYcst aAnYcst, Uri uri, boolean z10, ysf3a8.MY3jR mY3jR);
    }

    public static WebViewProviderBoundaryInterface aXYSYCVY(WebView webView) {
        return zDWsfFRp().createWebView(webView);
    }

    public static boolean dUI84() {
        if (SFMiYa.rrOpSI.zDWsfFRp()) {
            return zDWsfFRp().getStatics().isMultiProcessEnabled();
        }
        throw SFMiYa.eszJ2B0a();
    }

    public static PackageInfo eLbhX59K() {
        if (Build.VERSION.SDK_INT >= 26) {
            return eti6s88.RFQ3AA8.eszJ2B0a();
        }
        try {
            return ivfTYNl();
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    public static void eszJ2B0a(WebView webView, String str, Set set, MY3jR mY3jR) {
        if (!SFMiYa.gOqrBax.zDWsfFRp()) {
            throw SFMiYa.eszJ2B0a();
        }
        osx7Pl0E(webView).eszJ2B0a(str, (String[]) set.toArray(new String[0]), mY3jR);
    }

    public static PackageInfo ivfTYNl() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static void oZ7qYn(WebView webView, String str) {
        if (!SFMiYa.gOqrBax.zDWsfFRp()) {
            throw SFMiYa.eszJ2B0a();
        }
        osx7Pl0E(webView).aXYSYCVY(str);
    }

    public static VI3TfJlk osx7Pl0E(WebView webView) {
        if (!SFMiYa.nZaGFW.zDWsfFRp()) {
            return new VI3TfJlk(aXYSYCVY(webView));
        }
        WeakHashMap weakHashMap = eLbhX59K;
        VI3TfJlk vI3TfJlk = (VI3TfJlk) weakHashMap.get(webView);
        if (vI3TfJlk != null) {
            return vI3TfJlk;
        }
        VI3TfJlk vI3TfJlk2 = new VI3TfJlk(aXYSYCVY(webView));
        weakHashMap.put(webView, vI3TfJlk2);
        return vI3TfJlk2;
    }

    public static Gyx10a zDWsfFRp() {
        return U080F.eLbhX59K();
    }
}
