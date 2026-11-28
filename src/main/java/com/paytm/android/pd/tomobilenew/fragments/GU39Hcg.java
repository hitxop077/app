package com.paytm.android.pd.tomobilenew.fragments;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class GU39Hcg {
    public static final void aXYSYCVY(FragmentActivity fragmentActivity, p524r4.Bv3FS entry, String pulseCategory, String longPressSource, String screenName, Function1 function1) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<this>");
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(pulseCategory, "pulseCategory");
        Intrinsics.checkNotNullParameter(longPressSource, "longPressSource");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        if (fragmentActivity.isFinishing()) {
            return;
        }
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        eLbhX59K(supportFragmentManager, entry, pulseCategory, longPressSource, screenName, function1);
    }

    public static final void eLbhX59K(FragmentManager fragmentManager, p524r4.Bv3FS bv3FS, String str, String str2, String str3, Function1 function1) {
        LNd998w lNd998wZDWsfFRp = LNd998w.INSTANCE.zDWsfFRp(bv3FS, str, str2, str3);
        if (function1 != null) {
            lNd998wZDWsfFRp.r3XKhbvb(function1);
        }
        androidx.fragment.app.UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
        uvR31TdRtsRj.ivfTYNl(lNd998wZDWsfFRp, "long_press_fragment");
        uvR31TdRtsRj.oZ7qYn(null);
        uvR31TdRtsRj.qLLw0g();
    }

    public static final void eszJ2B0a(Fragment fragment, p524r4.Bv3FS entry, String pulseCategory, String longPressSource, String screenName, Function1 function1) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(pulseCategory, "pulseCategory");
        Intrinsics.checkNotNullParameter(longPressSource, "longPressSource");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        FragmentActivity activity = fragment.getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        eLbhX59K(childFragmentManager, entry, pulseCategory, longPressSource, screenName, function1);
    }

    public static /* synthetic */ void ivfTYNl(FragmentActivity fragmentActivity, p524r4.Bv3FS bv3FS, String str, String str2, String str3, Function1 function1, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            function1 = null;
        }
        aXYSYCVY(fragmentActivity, bv3FS, str, str2, str3, function1);
    }

    public static /* synthetic */ void zDWsfFRp(Fragment fragment, p524r4.Bv3FS bv3FS, String str, String str2, String str3, Function1 function1, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            function1 = null;
        }
        eszJ2B0a(fragment, bv3FS, str, str2, str3, function1);
    }
}
