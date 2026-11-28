package Wn;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class VVpVRy {
    public static by9d0b1.AAnYcst eLbhX59K;
    public static final VVpVRy eszJ2B0a = new VVpVRy();
    public static int aXYSYCVY = -1;

    public static final ak.AAnYcst.RFQ3AA8 dUI84() {
        return ak.AAnYcst.RFQ3AA8.eszJ2B0a;
    }

    public static /* synthetic */ void eLbhX59K(VVpVRy vVpVRy, Activity activity, Fragment fragment, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            activity = null;
        }
        if ((i10 & 2) != 0) {
            fragment = null;
        }
        vVpVRy.aXYSYCVY(activity, fragment, function1);
    }

    public static /* synthetic */ void osx7Pl0E(VVpVRy vVpVRy, Activity activity, Fragment fragment, int i10, Function0 function0, by9d0b1.AAnYcst aAnYcst, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            activity = null;
        }
        if ((i11 & 2) != 0) {
            fragment = null;
        }
        if ((i11 & 4) != 0) {
            i10 = -1;
        }
        if ((i11 & 8) != 0) {
            function0 = new Function0() { // from class: Wn.Bv3FS
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return VVpVRy.dUI84();
                }
            };
        }
        if ((i11 & 16) != 0) {
            aAnYcst = null;
        }
        if ((i11 & 32) != 0) {
            str = "";
        }
        if ((i11 & 64) != 0) {
            str2 = "";
        }
        vVpVRy.ivfTYNl(activity, fragment, i10, function0, aAnYcst, str, str2);
    }

    public final void aXYSYCVY(Activity activity, Fragment fragment, Function1 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Zj.GU39Hcg.ivfTYNl.eszJ2B0a().zPJpxWz(activity, fragment, state, false);
    }

    public final void ivfTYNl(Activity activity, Fragment fragment, int i10, Function0 onboardingFlow, by9d0b1.AAnYcst aAnYcst, String screenName, String flowName) {
        Intrinsics.checkNotNullParameter(onboardingFlow, "onboardingFlow");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        O0DWnU.eszJ2B0a("UPI_Deb", "UpiOnboardingHelper#[screenName= " + screenName + ", flowName=" + flowName + " ]");
        aXYSYCVY = i10;
        O0DWnU.eszJ2B0a("UPI_OB", "[ Request code = " + i10 + ", Flow = " + onboardingFlow + " ]");
        by9d0b1.AAnYcst aAnYcst2 = eLbhX59K;
        if (aAnYcst2 != null) {
            if ((aAnYcst2 != null ? aAnYcst2.eszJ2B0a() : null) != null) {
                eLbhX59K = null;
            }
        }
        if (aAnYcst != null) {
            eLbhX59K = aAnYcst;
            if (aXYSYCVY == -1) {
                aXYSYCVY = 203;
            } else {
                O0DWnU.ivfTYNl("UPI_OB", "Expected either requestCode[Not -1] or launchForResult!!");
            }
        } else if (aXYSYCVY == -1) {
            return;
        }
        zDWsfFRp(activity, fragment, onboardingFlow, screenName, flowName);
    }

    public final void zDWsfFRp(Activity activity, Fragment fragment, Function0 function0, String str, String str2) {
        if (activity == null && fragment == null) {
            return;
        }
        O0DWnU.eszJ2B0a("UPI_OB", "Redirecting to UpiPluginOnboardingHelper");
        Zj.GU39Hcg.ivfTYNl.eszJ2B0a().wtGiK9b(activity, fragment, aXYSYCVY, function0, eLbhX59K, str, str2);
    }
}
