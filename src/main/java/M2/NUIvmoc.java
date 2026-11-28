package M2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class NUIvmoc implements qxqs40.MY3jR {
    public final ImageView gmzPK;
    public final LinearLayout njNibPNp;
    public final View vo5p9AUA;
    public final TextView zYD7SXW6;

    public NUIvmoc(LinearLayout linearLayout, View view, ImageView imageView, TextView textView) {
        this.njNibPNp = linearLayout;
        this.vo5p9AUA = view;
        this.gmzPK = imageView;
        this.zYD7SXW6 = textView;
    }

    public static NUIvmoc eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(com.paytm.android.chat.Jg4Z0Io9.chat_item_multi_funtion_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static NUIvmoc eszJ2B0a(View view) {
        int i10 = com.paytm.android.chat.JmXmcSi.divider;
        View viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (viewEszJ2B0a != null) {
            i10 = com.paytm.android.chat.JmXmcSi.iv_item_multi_view_icon;
            ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (imageView != null) {
                i10 = com.paytm.android.chat.JmXmcSi.tv_item_multi_view_name;
                TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (textView != null) {
                    return new NUIvmoc((LinearLayout) view, viewEszJ2B0a, imageView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.njNibPNp;
    }
}
