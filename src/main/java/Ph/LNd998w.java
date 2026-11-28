package Ph;

import Lh.JQAVH;
import Mh.TransactionGetTagResponse;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import android.view.animation.CycleInterpolator;
import android.view.animation.TranslateAnimation;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.gson.Gson;
import com.paytm.android.pd.scanner.ui.AXWzg4r;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.CWlPQz9u;
import net.one97.paytm.passbook.utility.CuakH3s9;
import net.one97.paytm.passbook.utility.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class LNd998w {
    public static final Lazy eszJ2B0a = LazyKt.lazy(new Function0() { // from class: Ph.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LNd998w.oZ7qYn();
        }
    });
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: Ph.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LNd998w.rjljd6i();
        }
    });

    public static final GTMLoader dUI84() {
        return (GTMLoader) aXYSYCVY.getValue();
    }

    public static final boolean eLbhX59K(Context context) {
        if (context != null) {
            return CWlPQz9u.eszJ2B0a.eszJ2B0a(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext()).qLLw0g("is_add_tag_clicked_first_time", true, true);
        }
        return true;
    }

    public static final int ivfTYNl(int i10) {
        return (int) (i10 * Resources.getSystem().getDisplayMetrics().density);
    }

    public static final Gson oZ7qYn() {
        return new Gson();
    }

    public static final Gson osx7Pl0E() {
        return (Gson) eszJ2B0a.getValue();
    }

    public static final void q1ORKN(boolean z10) {
        CWlPQz9u.eszJ2B0a.eszJ2B0a(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext()).eImdmIyv("is_tag_first_time_click_required", z10, true);
    }

    public static final TranslateAnimation qLLw0g(View view, boolean z10) {
        Vibrator defaultVibrator;
        Intrinsics.checkNotNullParameter(view, "<this>");
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 10.0f, 0.0f, 0.0f);
        translateAnimation.setDuration(200L);
        translateAnimation.setInterpolator(new CycleInterpolator(4.0f));
        if (z10) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 31) {
                Object systemService = view.getContext().getSystemService("vibrator_manager");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.VibratorManager");
                defaultVibrator = AXWzg4r.eszJ2B0a(systemService).getDefaultVibrator();
            } else {
                Object systemService2 = view.getContext().getSystemService("vibrator");
                Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.os.Vibrator");
                defaultVibrator = (Vibrator) systemService2;
            }
            Intrinsics.checkNotNull(defaultVibrator);
            if (i10 >= 26) {
                defaultVibrator.vibrate(VibrationEffect.createOneShot(200L, -1));
                return translateAnimation;
            }
            defaultVibrator.vibrate(200L);
        }
        return translateAnimation;
    }

    public static final GTMLoader rjljd6i() {
        return GTMLoader.eszJ2B0a;
    }

    public static final void uTIfLNK0(FragmentActivity activity, Oh.RFQ3AA8.MY3jR viewState, Function0 retryClicked) {
        Boolean boolIsRetryable;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        Intrinsics.checkNotNullParameter(retryClicked, "retryClicked");
        if (activity.isFinishing()) {
            return;
        }
        JQAVH.MY3jR mY3jR = new JQAVH.MY3jR();
        TransactionGetTagResponse transactionGetTagResponse = (TransactionGetTagResponse) viewState.eszJ2B0a();
        mY3jR.eLbhX59K((transactionGetTagResponse == null || (boolIsRetryable = transactionGetTagResponse.isRetryable()) == null) ? false : boolIsRetryable.booleanValue());
        TransactionGetTagResponse transactionGetTagResponse2 = (TransactionGetTagResponse) viewState.eszJ2B0a();
        mY3jR.aXYSYCVY(transactionGetTagResponse2 != null ? transactionGetTagResponse2.getMessage() : null);
        mY3jR.zDWsfFRp(new MY3jR(retryClicked));
        JQAVH jqavhEszJ2B0a = mY3jR.eszJ2B0a();
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        jqavhEszJ2B0a.show(supportFragmentManager, "TransactionTagErrorBottomSheet");
        CuakH3s9 cuakH3s9 = CuakH3s9.eszJ2B0a;
        TransactionGetTagResponse transactionGetTagResponse3 = (TransactionGetTagResponse) viewState.eszJ2B0a();
        cuakH3s9.eszJ2B0a(activity, "uth_passbook", "ERROR_SCENARIO", transactionGetTagResponse3 != null ? CollectionsKt.arrayListOf(String.valueOf(transactionGetTagResponse3.getHttpCode()), String.valueOf(transactionGetTagResponse3.isRetryable())) : null, null, "/uth_passbook_tags", (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    public static final boolean zDWsfFRp() {
        return CWlPQz9u.eszJ2B0a.eszJ2B0a(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext()).qLLw0g("is_tag_first_time_click_required", true, true);
    }

    public static final void zPJpxWz(Context context, String str, String str2, ArrayList arrayList, String str3, String str4) {
        if (str == null || context == null) {
            return;
        }
        CuakH3s9.eszJ2B0a.eszJ2B0a(context, str, str2, arrayList, str3, str4, (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Ph.MY3jR {
        public final /* synthetic */ Function0 njNibPNp;

        public MY3jR(Function0 function0) {
            this.njNibPNp = function0;
        }

        @Override // Ph.MY3jR
        public void pressRetry() {
            this.njNibPNp.invoke();
        }

        @Override // Ph.MY3jR
        public void backClick() {
        }
    }
}
