package p535rg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.sprint.login.host.BgOcqi;
import net.one97.paytm.oauth.utils.OAuthUtils;
import p261ig.Gyx10a;
import p261ig.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();
    public static final WeakHashMap aXYSYCVY = new WeakHashMap();
    public static final int eLbhX59K = 8;

    public final void aXYSYCVY(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        aXYSYCVY.remove(activity);
    }

    public final void eLbhX59K(FragmentActivity activity, ViewGroup container) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(container, "container");
        WeakHashMap weakHashMap = aXYSYCVY;
        if (weakHashMap.containsKey(activity)) {
            return;
        }
        View viewInflate = LayoutInflater.from(activity).inflate(Gyx10a.progress_view, container, false);
        container.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        OAuthUtils.jNLC3lHE((LottieAnimationView) viewInflate.findViewById(VI3TfJlk.lottie_view_id));
        viewInflate.bringToFront();
        viewInflate.setElevation(activity.getResources().getDisplayMetrics().density * 24.0f);
        weakHashMap.put(activity, viewInflate);
        AAnYcst.dUI84("page_loader_shown", null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void eszJ2B0a(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        BgOcqi bgOcqi = activity instanceof BgOcqi ? (BgOcqi) activity : null;
        if (bgOcqi != null) {
            bgOcqi.nTsRtF9(true);
        }
        if (bgOcqi != null) {
            bgOcqi.hdY4U1I();
        }
        View view = (View) aXYSYCVY.remove(activity);
        if (view != null) {
            OAuthUtils.akPTh9t((LottieAnimationView) view.findViewById(VI3TfJlk.lottie_view_id));
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
        }
        AAnYcst.dUI84("page_loader_dismissed", null, 2, null);
    }
}
