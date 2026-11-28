package M2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd implements qxqs40.MY3jR {
    public final Toolbar dNE3s;
    public final RecyclerView fdmP9GD;
    public final LinearLayout gmzPK;
    public final View i2VlO;
    public final RelativeLayout njNibPNp;
    public final LinearLayout pz7TsV;
    public final AppBarLayout vo5p9AUA;
    public final RecyclerView vskcqLTQ;
    public final ImageView xINpNt2d;
    public final TextView zYD7SXW6;

    public N1vNRFSd(RelativeLayout relativeLayout, AppBarLayout appBarLayout, LinearLayout linearLayout, TextView textView, ImageView imageView, RecyclerView recyclerView, RecyclerView recyclerView2, LinearLayout linearLayout2, Toolbar toolbar, View view) {
        this.njNibPNp = relativeLayout;
        this.vo5p9AUA = appBarLayout;
        this.gmzPK = linearLayout;
        this.zYD7SXW6 = textView;
        this.xINpNt2d = imageView;
        this.fdmP9GD = recyclerView;
        this.vskcqLTQ = recyclerView2;
        this.pz7TsV = linearLayout2;
        this.dNE3s = toolbar;
        this.i2VlO = view;
    }

    public static N1vNRFSd eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static N1vNRFSd eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = com.paytm.android.chat.JmXmcSi.abl_select;
        AppBarLayout appBarLayout = (AppBarLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (appBarLayout != null) {
            i10 = com.paytm.android.chat.JmXmcSi.btn_messages_next;
            LinearLayout linearLayout = (LinearLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (linearLayout != null) {
                i10 = com.paytm.android.chat.JmXmcSi.empty_view_content;
                TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (textView != null) {
                    i10 = com.paytm.android.chat.JmXmcSi.img_select_send_contacts;
                    ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (imageView != null) {
                        i10 = com.paytm.android.chat.JmXmcSi.rv_all_contacts;
                        RecyclerView recyclerView = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (recyclerView != null) {
                            i10 = com.paytm.android.chat.JmXmcSi.rv_selected_contacts;
                            RecyclerView recyclerView2 = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (recyclerView2 != null) {
                                i10 = com.paytm.android.chat.JmXmcSi.select_bg;
                                LinearLayout linearLayout2 = (LinearLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (linearLayout2 != null) {
                                    i10 = com.paytm.android.chat.JmXmcSi.toolbar_channel_list;
                                    Toolbar toolbar = (Toolbar) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (toolbar != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = com.paytm.android.chat.JmXmcSi.view_divider))) != null) {
                                        return new N1vNRFSd((RelativeLayout) view, appBarLayout, linearLayout, textView, imageView, recyclerView, recyclerView2, linearLayout2, toolbar, viewEszJ2B0a);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static N1vNRFSd zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(com.paytm.android.chat.Jg4Z0Io9.chat_activity_select_contacts, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.njNibPNp;
    }
}
