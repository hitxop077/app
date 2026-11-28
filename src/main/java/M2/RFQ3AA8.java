package M2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 implements qxqs40.MY3jR {
    public final ImageView gmzPK;
    public final DrawerLayout njNibPNp;
    public final FrameLayout vo5p9AUA;
    public final DrawerLayout xINpNt2d;
    public final Toolbar zYD7SXW6;

    public RFQ3AA8(DrawerLayout drawerLayout, FrameLayout frameLayout, ImageView imageView, Toolbar toolbar, DrawerLayout drawerLayout2) {
        this.njNibPNp = drawerLayout;
        this.vo5p9AUA = frameLayout;
        this.gmzPK = imageView;
        this.zYD7SXW6 = toolbar;
        this.xINpNt2d = drawerLayout2;
    }

    public static RFQ3AA8 eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static RFQ3AA8 eszJ2B0a(View view) {
        int i10 = com.paytm.android.chat.JmXmcSi.container_group_channel;
        FrameLayout frameLayout = (FrameLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (frameLayout != null) {
            i10 = com.paytm.android.chat.JmXmcSi.img_channel_user_pic;
            ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (imageView != null) {
                i10 = com.paytm.android.chat.JmXmcSi.toolbar_channel_list;
                Toolbar toolbar = (Toolbar) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (toolbar != null) {
                    DrawerLayout drawerLayout = (DrawerLayout) view;
                    return new RFQ3AA8(drawerLayout, frameLayout, imageView, toolbar, drawerLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static RFQ3AA8 zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(com.paytm.android.chat.Jg4Z0Io9.chat_activity_group_channel, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public DrawerLayout getRoot() {
        return this.njNibPNp;
    }
}
