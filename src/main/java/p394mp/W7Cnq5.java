package p394mp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.pluginupi.common.widget.UpiPluginRoboTextView;
import p363lp.N1vNRFSd;
import p363lp.XbU7b;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class W7Cnq5 implements MY3jR {
    public final LinearLayout gmzPK;
    public final RelativeLayout njNibPNp;
    public final ImageView vo5p9AUA;
    public final UpiPluginRoboTextView xINpNt2d;
    public final RecyclerView zYD7SXW6;

    public W7Cnq5(RelativeLayout relativeLayout, ImageView imageView, LinearLayout linearLayout, RecyclerView recyclerView, UpiPluginRoboTextView upiPluginRoboTextView) {
        this.njNibPNp = relativeLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = linearLayout;
        this.zYD7SXW6 = recyclerView;
        this.xINpNt2d = upiPluginRoboTextView;
    }

    public static W7Cnq5 eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static W7Cnq5 eszJ2B0a(View view) {
        int i10 = N1vNRFSd.iv_bank_icon;
        ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = N1vNRFSd.ll_proceed;
            LinearLayout linearLayout = (LinearLayout) AAnYcst.eszJ2B0a(view, i10);
            if (linearLayout != null) {
                i10 = N1vNRFSd.rv_bank_account_list;
                RecyclerView recyclerView = (RecyclerView) AAnYcst.eszJ2B0a(view, i10);
                if (recyclerView != null) {
                    i10 = N1vNRFSd.tv_bank_card_msg;
                    UpiPluginRoboTextView upiPluginRoboTextView = (UpiPluginRoboTextView) AAnYcst.eszJ2B0a(view, i10);
                    if (upiPluginRoboTextView != null) {
                        return new W7Cnq5((RelativeLayout) view, imageView, linearLayout, recyclerView, upiPluginRoboTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static W7Cnq5 zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(XbU7b.fragment_upi_plugin_choose_bank, viewGroup, false);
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
