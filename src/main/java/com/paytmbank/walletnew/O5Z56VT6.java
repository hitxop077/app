package com.paytmbank.walletnew;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.common.StoreFrontGAHandler;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class O5Z56VT6 {
    public static final O5Z56VT6 eszJ2B0a = new O5Z56VT6();

    public final void eszJ2B0a(FragmentManager fragmentManager, View container, List rvWidgets, String screenName, StoreFrontGAHandler gaHandler) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(rvWidgets, "rvWidgets");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(gaHandler, "gaHandler");
        Fragment fragmentYRhi0ouT = fragmentManager.yRhi0ouT(container.getId());
        if (fragmentYRhi0ouT == null) {
            fragmentYRhi0ouT = RQTZZt00.INSTANCE.eszJ2B0a(rvWidgets, screenName);
        }
        if (fragmentYRhi0ouT instanceof RQTZZt00) {
            ((RQTZZt00) fragmentYRhi0ouT).catQJwg(gaHandler);
        }
        if (fragmentYRhi0ouT.isAdded()) {
            return;
        }
        androidx.fragment.app.UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
        Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
        uvR31TdRtsRj.aXYSYCVY(container.getId(), fragmentYRhi0ouT);
        uvR31TdRtsRj.qLLw0g();
    }
}
