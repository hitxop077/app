package M2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ItX6BnZf implements qxqs40.MY3jR {
    public final AppCompatImageView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final AppCompatImageView vo5p9AUA;
    public final TextView zYD7SXW6;

    public ItX6BnZf(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, TextView textView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = appCompatImageView;
        this.gmzPK = appCompatImageView2;
        this.zYD7SXW6 = textView;
    }

    public static ItX6BnZf eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(com.paytm.android.chat.Jg4Z0Io9.chat_viewholder_menu_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static ItX6BnZf eszJ2B0a(View view) {
        int i10 = com.paytm.android.chat.JmXmcSi.imgChevron;
        AppCompatImageView appCompatImageView = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (appCompatImageView != null) {
            i10 = com.paytm.android.chat.JmXmcSi.imgIcon;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (appCompatImageView2 != null) {
                i10 = com.paytm.android.chat.JmXmcSi.txtTitle;
                TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (textView != null) {
                    return new ItX6BnZf((ConstraintLayout) view, appCompatImageView, appCompatImageView2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
