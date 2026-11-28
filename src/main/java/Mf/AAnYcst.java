package Mf;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.VVpVRy;
import com.paytm.sprint.sdk.platform.PlatformContext;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AAnYcst {
    public static final void aXYSYCVY(final FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            fragmentActivity.runOnUiThread(new Runnable() { // from class: Mf.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    AAnYcst.zDWsfFRp(fragmentActivity);
                }
            });
        }
    }

    public static final void eLbhX59K(PlatformContext platformContext) {
        Context androidContext = platformContext != null ? platformContext.getAndroidContext() : null;
        aXYSYCVY(androidContext instanceof FragmentActivity ? (FragmentActivity) androidContext : null);
    }

    public static final void zDWsfFRp(FragmentActivity fragmentActivity) {
        Fragment fragmentIQPti = fragmentActivity.getSupportFragmentManager().iQPti("SprintBottomSheet");
        VVpVRy vVpVRy = fragmentIQPti instanceof VVpVRy ? (VVpVRy) fragmentIQPti : null;
        if (vVpVRy != null) {
            vVpVRy.dismissAllowingStateLoss();
        }
    }
}
