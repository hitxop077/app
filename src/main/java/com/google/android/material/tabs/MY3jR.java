package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR {
    public static RectF aXYSYCVY(TabLayout.TabView tabView, int i10) {
        int contentWidth = tabView.getContentWidth();
        int contentHeight = tabView.getContentHeight();
        int iDUI84 = (int) ZKBAd.dUI84(tabView.getContext(), i10);
        if (contentWidth < iDUI84) {
            contentWidth = iDUI84;
        }
        int left = (tabView.getLeft() + tabView.getRight()) / 2;
        int top = (tabView.getTop() + tabView.getBottom()) / 2;
        int i11 = contentWidth / 2;
        return new RectF(left - i11, top - (contentHeight / 2), i11 + left, top + (left / 2));
    }

    public static RectF eszJ2B0a(TabLayout tabLayout, View view) {
        if (view == null) {
            return new RectF();
        }
        return (tabLayout.gA0EO() || !(view instanceof TabLayout.TabView)) ? new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()) : aXYSYCVY((TabLayout.TabView) view, 24);
    }

    public void eLbhX59K(TabLayout tabLayout, View view, Drawable drawable) {
        RectF rectFEszJ2B0a = eszJ2B0a(tabLayout, view);
        drawable.setBounds((int) rectFEszJ2B0a.left, drawable.getBounds().top, (int) rectFEszJ2B0a.right, drawable.getBounds().bottom);
    }

    public void zDWsfFRp(TabLayout tabLayout, View view, View view2, float f10, Drawable drawable) {
        RectF rectFEszJ2B0a = eszJ2B0a(tabLayout, view);
        RectF rectFEszJ2B0a2 = eszJ2B0a(tabLayout, view2);
        drawable.setBounds(dkax3h0.MY3jR.eLbhX59K((int) rectFEszJ2B0a.left, (int) rectFEszJ2B0a2.left, f10), drawable.getBounds().top, dkax3h0.MY3jR.eLbhX59K((int) rectFEszJ2B0a.right, (int) rectFEszJ2B0a2.right, f10), drawable.getBounds().bottom);
    }
}
