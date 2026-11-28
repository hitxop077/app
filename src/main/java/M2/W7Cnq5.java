package M2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.paytm.utility.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class W7Cnq5 implements qxqs40.MY3jR {
    public final RoboTextView bBHqyf;
    public final RoboTextView ca3iT;
    public final Button dNE3s;
    public final CoordinatorLayout fdmP9GD;
    public final Button gmzPK;
    public final ConstraintLayout i2VlO;
    public final ConstraintLayout njNibPNp;
    public final FrameLayout pz7TsV;
    public final AppBarLayout vo5p9AUA;
    public final View vskcqLTQ;
    public final CollapsingToolbarLayout xINpNt2d;
    public final ConstraintLayout zYD7SXW6;
    public final Toolbar zigsCJW;

    public W7Cnq5(ConstraintLayout constraintLayout, AppBarLayout appBarLayout, Button button, ConstraintLayout constraintLayout2, CollapsingToolbarLayout collapsingToolbarLayout, CoordinatorLayout coordinatorLayout, View view, FrameLayout frameLayout, Button button2, ConstraintLayout constraintLayout3, Toolbar toolbar, RoboTextView roboTextView, RoboTextView roboTextView2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = appBarLayout;
        this.gmzPK = button;
        this.zYD7SXW6 = constraintLayout2;
        this.xINpNt2d = collapsingToolbarLayout;
        this.fdmP9GD = coordinatorLayout;
        this.vskcqLTQ = view;
        this.pz7TsV = frameLayout;
        this.dNE3s = button2;
        this.i2VlO = constraintLayout3;
        this.zigsCJW = toolbar;
        this.ca3iT = roboTextView;
        this.bBHqyf = roboTextView2;
    }

    public static W7Cnq5 eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static W7Cnq5 eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = com.paytm.android.chat.JmXmcSi.appBarLayout;
        AppBarLayout appBarLayout = (AppBarLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (appBarLayout != null) {
            i10 = com.paytm.android.chat.JmXmcSi.btnContinueFloater;
            Button button = (Button) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (button != null) {
                i10 = com.paytm.android.chat.JmXmcSi.clBottomBar;
                ConstraintLayout constraintLayout = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (constraintLayout != null) {
                    i10 = com.paytm.android.chat.JmXmcSi.collapsingToolbar;
                    CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (collapsingToolbarLayout != null) {
                        i10 = com.paytm.android.chat.JmXmcSi.coordinator_layout;
                        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (coordinatorLayout != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = com.paytm.android.chat.JmXmcSi.divider))) != null) {
                            i10 = com.paytm.android.chat.JmXmcSi.flSplit;
                            FrameLayout frameLayout = (FrameLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (frameLayout != null) {
                                i10 = com.paytm.android.chat.JmXmcSi.markAsPaidCta;
                                Button button2 = (Button) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (button2 != null) {
                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
                                    i10 = com.paytm.android.chat.JmXmcSi.toolbar;
                                    Toolbar toolbar = (Toolbar) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (toolbar != null) {
                                        i10 = com.paytm.android.chat.JmXmcSi.tvRemainingAmount;
                                        RoboTextView roboTextView = (RoboTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (roboTextView != null) {
                                            i10 = com.paytm.android.chat.JmXmcSi.tvRemainingAmountTitle;
                                            RoboTextView roboTextView2 = (RoboTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (roboTextView2 != null) {
                                                return new W7Cnq5(constraintLayout2, appBarLayout, button, constraintLayout, collapsingToolbarLayout, coordinatorLayout, viewEszJ2B0a, frameLayout, button2, constraintLayout2, toolbar, roboTextView, roboTextView2);
                                            }
                                        }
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

    public static W7Cnq5 zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(com.paytm.android.chat.Jg4Z0Io9.chat_activity_split_payment, viewGroup, false);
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
