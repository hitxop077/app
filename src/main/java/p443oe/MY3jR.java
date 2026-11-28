package p443oe;

import android.app.ActionBar;
import android.view.ViewGroup;
import net.one97.paytm.R;
import net.one97.paytm.landingpage.activity.HomeBaseActivity;
import net.one97.paytm.landingpage.widgets.CartMenuView;
import p497q7.LNd998w;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class MY3jR {
    public CartMenuView aXYSYCVY;
    public int eszJ2B0a;

    public void aXYSYCVY(String str) {
        CartMenuView cartMenuView = this.aXYSYCVY;
        if (cartMenuView != null) {
            cartMenuView.setCartMenuText(str, this.eszJ2B0a);
            eLbhX59K(0);
        }
    }

    public void eLbhX59K(int i10) {
        CartMenuView cartMenuView = this.aXYSYCVY;
        if (cartMenuView != null) {
            cartMenuView.setCartMenuTextVisibility(i10);
        }
    }

    public void eszJ2B0a(HomeBaseActivity homeBaseActivity, CartMenuView cartMenuView) {
        if (Lx1jI.wzitIAJ8() > 11) {
            new ActionBar.LayoutParams(-1, -2).height = this.eszJ2B0a;
        } else {
            ((ViewGroup.MarginLayoutParams) new androidx.appcompat.app.ActionBar.LayoutParams(-1, -2)).height = this.eszJ2B0a;
        }
        this.eszJ2B0a = LNd998w.f4bPf(homeBaseActivity);
        if (cartMenuView != null) {
            this.aXYSYCVY = cartMenuView;
            cartMenuView.setImageBackground(R.drawable.ic_cart_dark_smiley);
            cartMenuView.setCartMenuTextVisibility(8);
            cartMenuView.setMainLayoutParams();
            int i10 = this.eszJ2B0a;
            cartMenuView.setCartMenuTextMargin(0, i10 / 5, i10 / 4, 0);
            cartMenuView.setOnCartMenuClickListener(homeBaseActivity);
        }
    }
}
