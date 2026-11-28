package M2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XbU7b implements qxqs40.MY3jR {
    public final LinearLayout gmzPK;
    public final RelativeLayout njNibPNp;
    public final AppBarLayout vo5p9AUA;
    public final Toolbar xINpNt2d;
    public final RecyclerView zYD7SXW6;

    public XbU7b(RelativeLayout relativeLayout, AppBarLayout appBarLayout, LinearLayout linearLayout, RecyclerView recyclerView, Toolbar toolbar) {
        this.njNibPNp = relativeLayout;
        this.vo5p9AUA = appBarLayout;
        this.gmzPK = linearLayout;
        this.zYD7SXW6 = recyclerView;
        this.xINpNt2d = toolbar;
    }

    public static XbU7b eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static XbU7b eszJ2B0a(View view) {
        int i10 = com.paytm.android.chat.JmXmcSi.abl_select;
        AppBarLayout appBarLayout = (AppBarLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (appBarLayout != null) {
            i10 = com.paytm.android.chat.JmXmcSi.btn_send_contacts;
            LinearLayout linearLayout = (LinearLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (linearLayout != null) {
                i10 = com.paytm.android.chat.JmXmcSi.rv_send_contacts_select_phone;
                RecyclerView recyclerView = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (recyclerView != null) {
                    i10 = com.paytm.android.chat.JmXmcSi.toolbar_send_contacts;
                    Toolbar toolbar = (Toolbar) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (toolbar != null) {
                        return new XbU7b((RelativeLayout) view, appBarLayout, linearLayout, recyclerView, toolbar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static XbU7b zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(com.paytm.android.chat.Jg4Z0Io9.chat_activity_send_contacts, viewGroup, false);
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
