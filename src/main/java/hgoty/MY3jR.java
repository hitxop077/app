package hgoty;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR extends com.google.android.material.tabs.MY3jR {
    public static float ivfTYNl(float f10) {
        return (float) (1.0d - Math.cos((((double) f10) * 3.141592653589793d) / 2.0d));
    }

    public static float osx7Pl0E(float f10) {
        return (float) Math.sin((((double) f10) * 3.141592653589793d) / 2.0d);
    }

    @Override // com.google.android.material.tabs.MY3jR
    public void zDWsfFRp(TabLayout tabLayout, View view, View view2, float f10, Drawable drawable) {
        float fOsx7Pl0E;
        float fIvfTYNl;
        RectF rectFEszJ2B0a = com.google.android.material.tabs.MY3jR.eszJ2B0a(tabLayout, view);
        RectF rectFEszJ2B0a2 = com.google.android.material.tabs.MY3jR.eszJ2B0a(tabLayout, view2);
        if (rectFEszJ2B0a.left < rectFEszJ2B0a2.left) {
            fOsx7Pl0E = ivfTYNl(f10);
            fIvfTYNl = osx7Pl0E(f10);
        } else {
            fOsx7Pl0E = osx7Pl0E(f10);
            fIvfTYNl = ivfTYNl(f10);
        }
        drawable.setBounds(dkax3h0.MY3jR.eLbhX59K((int) rectFEszJ2B0a.left, (int) rectFEszJ2B0a2.left, fOsx7Pl0E), drawable.getBounds().top, dkax3h0.MY3jR.eLbhX59K((int) rectFEszJ2B0a.right, (int) rectFEszJ2B0a2.right, fIvfTYNl), drawable.getBounds().bottom);
    }
}
