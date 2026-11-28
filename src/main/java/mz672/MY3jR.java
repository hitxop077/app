package mz672;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.D4KLUvX;
import androidx.core.view.FtRxP0tp;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static final int eszJ2B0a = LNd998w.pooling_container_listener_holder_tag;
    public static final int aXYSYCVY = LNd998w.is_pooling_container_tag;

    public static final void aXYSYCVY(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Iterator<View> it2 = FtRxP0tp.getAllViews(view).iterator();
        while (it2.hasNext()) {
            zDWsfFRp(it2.next()).aXYSYCVY();
        }
    }

    public static final void dUI84(View view, AAnYcst listener) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        zDWsfFRp(view).eLbhX59K(listener);
    }

    public static final void eLbhX59K(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Iterator it2 = D4KLUvX.aXYSYCVY(viewGroup).iterator();
        while (it2.hasNext()) {
            zDWsfFRp((View) it2.next()).aXYSYCVY();
        }
    }

    public static final void eszJ2B0a(View view, AAnYcst listener) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        zDWsfFRp(view).eszJ2B0a(listener);
    }

    public static final boolean ivfTYNl(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object tag = view.getTag(aXYSYCVY);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final void oZ7qYn(View view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setTag(aXYSYCVY, Boolean.valueOf(z10));
    }

    public static final boolean osx7Pl0E(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        for (Object obj : FtRxP0tp.getAncestors(view)) {
            if ((obj instanceof View) && ivfTYNl((View) obj)) {
                return true;
            }
        }
        return false;
    }

    public static final RFQ3AA8 zDWsfFRp(View view) {
        int i10 = eszJ2B0a;
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) view.getTag(i10);
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        RFQ3AA8 rfq3aa9 = new RFQ3AA8();
        view.setTag(i10, rfq3aa9);
        return rfq3aa9;
    }
}
