package onzsn1e4;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.layout.JQAVH;
import androidx.window.layout.Lx1jI;
import androidx.window.layout.VVpVRy;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 {
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();

    public final JQAVH aXYSYCVY(Context context, WindowLayoutInfo info) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(info, "info");
        VVpVRy vVpVRy = new VVpVRy(null, 1, 0 == true ? 1 : 0);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            return eLbhX59K(vVpVRy.aXYSYCVY(context), info);
        }
        if (i10 < 29 || !(context instanceof Activity)) {
            throw new UnsupportedOperationException("Display Features are only supported after Q. Display features for non-Activity contexts are not expected to be reported on devices running Q.");
        }
        return eLbhX59K(vVpVRy.eszJ2B0a((Activity) context), info);
    }

    public final JQAVH eLbhX59K(Lx1jI windowMetrics, WindowLayoutInfo info) {
        androidx.window.layout.RFQ3AA8 rfq3aa8EszJ2B0a;
        Intrinsics.checkNotNullParameter(windowMetrics, "windowMetrics");
        Intrinsics.checkNotNullParameter(info, "info");
        List<FoldingFeature> displayFeatures = info.getDisplayFeatures();
        Intrinsics.checkNotNullExpressionValue(displayFeatures, "getDisplayFeatures(...)");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature foldingFeature : displayFeatures) {
            if (foldingFeature instanceof FoldingFeature) {
                W7Cnq5 w7Cnq5 = eszJ2B0a;
                Intrinsics.checkNotNull(foldingFeature);
                rfq3aa8EszJ2B0a = w7Cnq5.eszJ2B0a(windowMetrics, foldingFeature);
            } else {
                rfq3aa8EszJ2B0a = null;
            }
            if (rfq3aa8EszJ2B0a != null) {
                arrayList.add(rfq3aa8EszJ2B0a);
            }
        }
        return new JQAVH(arrayList);
    }

    public final androidx.window.layout.RFQ3AA8 eszJ2B0a(Lx1jI windowMetrics, FoldingFeature oemFeature) {
        androidx.window.layout.LNd998w.AAnYcst aAnYcstEszJ2B0a;
        androidx.window.layout.RFQ3AA8.AAnYcst aAnYcst;
        Intrinsics.checkNotNullParameter(windowMetrics, "windowMetrics");
        Intrinsics.checkNotNullParameter(oemFeature, "oemFeature");
        int type = oemFeature.getType();
        if (type == 1) {
            aAnYcstEszJ2B0a = androidx.window.layout.LNd998w.AAnYcst.aXYSYCVY.eszJ2B0a();
        } else {
            if (type != 2) {
                return null;
            }
            aAnYcstEszJ2B0a = androidx.window.layout.LNd998w.AAnYcst.aXYSYCVY.aXYSYCVY();
        }
        int state = oemFeature.getState();
        if (state == 1) {
            aAnYcst = androidx.window.layout.RFQ3AA8.AAnYcst.eLbhX59K;
        } else {
            if (state != 2) {
                return null;
            }
            aAnYcst = androidx.window.layout.RFQ3AA8.AAnYcst.zDWsfFRp;
        }
        Rect bounds = oemFeature.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        if (!zDWsfFRp(windowMetrics, new androidx.window.core.AAnYcst(bounds))) {
            return null;
        }
        Rect bounds2 = oemFeature.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds2, "getBounds(...)");
        return new androidx.window.layout.LNd998w(new androidx.window.core.AAnYcst(bounds2), aAnYcstEszJ2B0a, aAnYcst);
    }

    public final boolean zDWsfFRp(Lx1jI lx1jI, androidx.window.core.AAnYcst aAnYcst) {
        Rect rectEszJ2B0a = lx1jI.eszJ2B0a();
        if (aAnYcst.ivfTYNl()) {
            return false;
        }
        if (aAnYcst.zDWsfFRp() != rectEszJ2B0a.width() && aAnYcst.eszJ2B0a() != rectEszJ2B0a.height()) {
            return false;
        }
        if (aAnYcst.zDWsfFRp() >= rectEszJ2B0a.width() || aAnYcst.eszJ2B0a() >= rectEszJ2B0a.height()) {
            return (aAnYcst.zDWsfFRp() == rectEszJ2B0a.width() && aAnYcst.eszJ2B0a() == rectEszJ2B0a.height()) ? false : true;
        }
        return false;
    }
}
