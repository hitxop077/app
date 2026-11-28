package net.one97.paytm.oauth.sprint.login.host;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import com.paytm.sprint.sdk.SprintModel;
import com.paytm.sprint.sdk.SprintSafeAreaDelegateKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class JQAVH {
    public static final JQAVH eszJ2B0a = new JQAVH();

    public final int aXYSYCVY(Resources resources, String str) {
        int identifier = resources.getIdentifier(str, "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public final int dUI84(int i10, float f10) {
        if (i10 <= 0 || f10 <= 0.0f) {
            return 0;
        }
        return (int) ((i10 / f10) + 0.5f);
    }

    public final int eLbhX59K(Activity activity) {
        Resources resources = activity.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        int iAXYSYCVY = aXYSYCVY(resources, "navigation_bar_height");
        if (iAXYSYCVY > 0) {
            return iAXYSYCVY;
        }
        Resources system = Resources.getSystem();
        Intrinsics.checkNotNullExpressionValue(system, "getSystem(...)");
        return aXYSYCVY(system, "navigation_bar_height");
    }

    public final SprintModel eszJ2B0a(SprintModel model, Activity activity) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(activity, "activity");
        int iRjljd6i = rjljd6i(activity);
        return iRjljd6i <= 0 ? model : SprintModel.copy$default(model, null, null, null, MapsKt.plus(model.getExtras(), MapsKt.mapOf(TuplesKt.to(SprintSafeAreaDelegateKt.SAFE_AREA_TOP_EXTRA, String.valueOf(iRjljd6i)))), null, null, null, null, null, 503, null);
    }

    public final int ivfTYNl(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return dUI84(osx7Pl0E(activity), activity.getResources().getDisplayMetrics().density);
    }

    public final int oZ7qYn(Activity activity) {
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E;
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E2;
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        View decorView = window != null ? window.getDecorView() : null;
        HTDmd hTDmdZ3luKc = decorView != null ? B7egvu.z3luKc(decorView) : null;
        int i10 = 0;
        int i11 = (hTDmdZ3luKc == null || (n1vNRFSdOsx7Pl0E3 = hTDmdZ3luKc.osx7Pl0E(HTDmd.VI3TfJlk.dUI84())) == null) ? 0 : n1vNRFSdOsx7Pl0E3.aXYSYCVY;
        int i12 = (hTDmdZ3luKc == null || (n1vNRFSdOsx7Pl0E2 = hTDmdZ3luKc.osx7Pl0E(HTDmd.VI3TfJlk.oZ7qYn())) == null) ? 0 : n1vNRFSdOsx7Pl0E2.aXYSYCVY;
        if (hTDmdZ3luKc != null && (n1vNRFSdOsx7Pl0E = hTDmdZ3luKc.osx7Pl0E(HTDmd.VI3TfJlk.aXYSYCVY())) != null) {
            i10 = n1vNRFSdOsx7Pl0E.aXYSYCVY;
        }
        return Math.max(Math.max(zPJpxWz(activity), Math.max(i11, Math.max(i12, i10))), zDWsfFRp(activity));
    }

    public final int osx7Pl0E(Activity activity) {
        HTDmd hTDmdZ3luKc;
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        View decorView = window != null ? window.getDecorView() : null;
        return Math.max((decorView == null || (hTDmdZ3luKc = B7egvu.z3luKc(decorView)) == null || (n1vNRFSdOsx7Pl0E = hTDmdZ3luKc.osx7Pl0E(HTDmd.VI3TfJlk.osx7Pl0E())) == null) ? 0 : n1vNRFSdOsx7Pl0E.zDWsfFRp, eLbhX59K(activity));
    }

    public final int rjljd6i(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return dUI84(oZ7qYn(activity), activity.getResources().getDisplayMetrics().density);
    }

    public final int zDWsfFRp(Activity activity) {
        Resources resources = activity.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        int iAXYSYCVY = aXYSYCVY(resources, "status_bar_height");
        if (iAXYSYCVY > 0) {
            return iAXYSYCVY;
        }
        Resources system = Resources.getSystem();
        Intrinsics.checkNotNullExpressionValue(system, "getSystem(...)");
        return aXYSYCVY(system, "status_bar_height");
    }

    public final int zPJpxWz(Activity activity) {
        Object objM429constructorimpl;
        if (Build.VERSION.SDK_INT < 30) {
            return 0;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            WindowInsets windowInsets = activity.getWindowManager().getCurrentWindowMetrics().getWindowInsets();
            Intrinsics.checkNotNullExpressionValue(windowInsets, "getWindowInsets(...)");
            objM429constructorimpl = Result.m429constructorimpl(Integer.valueOf(Math.max(windowInsets.getInsets(WindowInsets.Type.statusBars()).top, Math.max(windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.statusBars()).top, windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.systemBars()).top))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
            objM429constructorimpl = 0;
        }
        return ((Number) objM429constructorimpl).intValue();
    }
}
