package net.one97.paytm.oauth.sprint.login.host;

import android.app.Dialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    public final boolean aXYSYCVY(FragmentManager fragmentManager) {
        Dialog dialog;
        List listOG3PNj = fragmentManager.oG3PNj();
        Intrinsics.checkNotNullExpressionValue(listOG3PNj, "getFragments(...)");
        List<Fragment> list = listOG3PNj;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (Fragment fragment : list) {
            if ((fragment instanceof androidx.fragment.app.VVpVRy) && (dialog = ((androidx.fragment.app.VVpVRy) fragment).getDialog()) != null && dialog.isShowing()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void eszJ2B0a(FragmentActivity fragmentActivity, FragmentManager fragmentManager, boolean z10) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        if (fragmentActivity == 0 || z10 || aXYSYCVY(fragmentManager)) {
            return;
        }
        if (!(fragmentActivity instanceof LNd998w) || ((LNd998w) fragmentActivity).u4hrVG5i()) {
            net.one97.paytm.oauth.sprint.login.action.JQAVH.eszJ2B0a.zPJpxWz(fragmentActivity);
        }
    }
}
