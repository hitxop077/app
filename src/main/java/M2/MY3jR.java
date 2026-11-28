package M2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR implements qxqs40.MY3jR {
    public final LinearLayout dNE3s;
    public final ConstraintLayout fdmP9GD;
    public final Button gmzPK;
    public final Toolbar i2VlO;
    public final ConstraintLayout njNibPNp;
    public final FrameLayout pz7TsV;
    public final AppBarLayout vo5p9AUA;
    public final CoordinatorLayout vskcqLTQ;
    public final CollapsingToolbarLayout xINpNt2d;
    public final Button zYD7SXW6;

    public MY3jR(ConstraintLayout constraintLayout, AppBarLayout appBarLayout, Button button, Button button2, CollapsingToolbarLayout collapsingToolbarLayout, ConstraintLayout constraintLayout2, CoordinatorLayout coordinatorLayout, FrameLayout frameLayout, LinearLayout linearLayout, Toolbar toolbar) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = appBarLayout;
        this.gmzPK = button;
        this.zYD7SXW6 = button2;
        this.xINpNt2d = collapsingToolbarLayout;
        this.fdmP9GD = constraintLayout2;
        this.vskcqLTQ = coordinatorLayout;
        this.pz7TsV = frameLayout;
        this.dNE3s = linearLayout;
        this.i2VlO = toolbar;
    }

    public static MY3jR eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static MY3jR eszJ2B0a(View view) {
        int i10 = com.paytm.android.chat.JmXmcSi.appBarLayout;
        AppBarLayout appBarLayout = (AppBarLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (appBarLayout != null) {
            i10 = com.paytm.android.chat.JmXmcSi.btnAddMembers;
            Button button = (Button) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (button != null) {
                i10 = com.paytm.android.chat.JmXmcSi.btnContinueFloater;
                Button button2 = (Button) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (button2 != null) {
                    i10 = com.paytm.android.chat.JmXmcSi.collapsingToolbar;
                    CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (collapsingToolbarLayout != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        i10 = com.paytm.android.chat.JmXmcSi.coordinator_layout;
                        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (coordinatorLayout != null) {
                            i10 = com.paytm.android.chat.JmXmcSi.flContacts;
                            FrameLayout frameLayout = (FrameLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (frameLayout != null) {
                                i10 = com.paytm.android.chat.JmXmcSi.llBtnLayout;
                                LinearLayout linearLayout = (LinearLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (linearLayout != null) {
                                    i10 = com.paytm.android.chat.JmXmcSi.toolbar;
                                    Toolbar toolbar = (Toolbar) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (toolbar != null) {
                                        return new MY3jR(constraintLayout, appBarLayout, button, button2, collapsingToolbarLayout, constraintLayout, coordinatorLayout, frameLayout, linearLayout, toolbar);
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

    public static MY3jR zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(com.paytm.android.chat.Jg4Z0Io9.chat_activity_contacts_selection, viewGroup, false);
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
