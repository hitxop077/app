package M2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst implements qxqs40.MY3jR {
    public final ImageView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final ConstraintLayout vo5p9AUA;
    public final ViewPager2 xINpNt2d;
    public final View zYD7SXW6;

    public AAnYcst(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, View view, ViewPager2 viewPager2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = constraintLayout2;
        this.gmzPK = imageView;
        this.zYD7SXW6 = view;
        this.xINpNt2d = viewPager2;
    }

    public static AAnYcst eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static AAnYcst eszJ2B0a(View view) {
        View viewEszJ2B0a;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = com.paytm.android.chat.JmXmcSi.ivBack;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = com.paytm.android.chat.JmXmcSi.overlay))) != null) {
            i10 = com.paytm.android.chat.JmXmcSi.vpSharedFiles;
            ViewPager2 viewPager2 = (ViewPager2) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (viewPager2 != null) {
                return new AAnYcst(constraintLayout, constraintLayout, imageView, viewEszJ2B0a, viewPager2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static AAnYcst zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(com.paytm.android.chat.Jg4Z0Io9.chat_activity_full_screen_shared_files, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
