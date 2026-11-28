package net.one97.paytm.v2.features.cashbacklanding.ui;

import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class H8UuVVi {
    public static final H8UuVVi eszJ2B0a = new H8UuVVi();

    public static /* synthetic */ void aXYSYCVY(H8UuVVi h8UuVVi, View view, View view2, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = h8UuVVi.eLbhX59K();
        }
        h8UuVVi.eszJ2B0a(view, view2, z10);
    }

    public final boolean eLbhX59K() {
        try {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            if (hicDZWELbhX59K != null) {
                return hicDZWELbhX59K.isDarkModeEnabled();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void eszJ2B0a(View widgetRoot, View view, boolean z10) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(widgetRoot, "widgetRoot");
        if (!z10 || view == null) {
            return;
        }
        int iZDWsfFRp = zDWsfFRp(widgetRoot, Mp.RFQ3AA8.surface4, Mp.LNd998w.color_101010);
        int iZDWsfFRp2 = zDWsfFRp(widgetRoot, Mp.RFQ3AA8.surface2, Mp.LNd998w.color_1d252d);
        int iZDWsfFRp3 = zDWsfFRp(widgetRoot, Mp.RFQ3AA8.textNeutralStrong, Mp.LNd998w.white);
        widgetRoot.setBackgroundColor(iZDWsfFRp);
        view.setBackgroundColor(iZDWsfFRp);
        TextView textView = (TextView) view.findViewById(Mp.W7Cnq5.dummy);
        if (textView != null) {
            textView.setTextColor(iZDWsfFRp3);
        }
        float dimension = view.getResources().getDimension(Mp.N1vNRFSd.dimen_10dp);
        Iterator it2 = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(Mp.W7Cnq5.dummy1), Integer.valueOf(Mp.W7Cnq5.dummy2), Integer.valueOf(Mp.W7Cnq5.dummy5)}).iterator();
        while (it2.hasNext()) {
            View viewFindViewById = view.findViewById(((Number) it2.next()).intValue());
            if (viewFindViewById != null && (imageView = (ImageView) viewFindViewById.findViewById(Mp.W7Cnq5.backGroundS)) != null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(dimension);
                gradientDrawable.setColor(iZDWsfFRp2);
                imageView.setBackground(gradientDrawable);
            }
        }
    }

    public final int zDWsfFRp(View view, int i10, int i11) {
        try {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(view.getContext(), Kc.Lx1jI.Theme_Paytm_Dark_Translucent_v3);
            TypedValue typedValue = new TypedValue();
            if (!contextThemeWrapper.getTheme().resolveAttribute(i10, typedValue, true)) {
                return fc6oya3h.RFQ3AA8.eLbhX59K(view.getContext(), i11);
            }
            int i12 = typedValue.resourceId;
            return i12 != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(contextThemeWrapper, i12) : typedValue.data;
        } catch (Exception unused) {
            return fc6oya3h.RFQ3AA8.eLbhX59K(view.getContext(), i11);
        }
    }
}
