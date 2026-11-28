package hgoty;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AAnYcst extends com.google.android.material.tabs.MY3jR {
    @Override // com.google.android.material.tabs.MY3jR
    public void zDWsfFRp(TabLayout tabLayout, View view, View view2, float f10, Drawable drawable) {
        if (f10 >= 0.5f) {
            view = view2;
        }
        RectF rectFEszJ2B0a = com.google.android.material.tabs.MY3jR.eszJ2B0a(tabLayout, view);
        float fAXYSYCVY = f10 < 0.5f ? dkax3h0.MY3jR.aXYSYCVY(1.0f, 0.0f, 0.0f, 0.5f, f10) : dkax3h0.MY3jR.aXYSYCVY(0.0f, 1.0f, 0.5f, 1.0f, f10);
        drawable.setBounds((int) rectFEszJ2B0a.left, drawable.getBounds().top, (int) rectFEszJ2B0a.right, drawable.getBounds().bottom);
        drawable.setAlpha((int) (fAXYSYCVY * 255.0f));
    }
}
