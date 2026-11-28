package M2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.appbar.AppBarLayout;
import com.paytm.utility.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class VVpVRy implements qxqs40.MY3jR {
    public final AppBarLayout bBHqyf;
    public final TextView cOkM2;
    public final RecyclerView ca3iT;
    public final Lx1jI dNE3s;
    public final LottieAnimationView fdmP9GD;
    public final RoboTextView gmzPK;
    public final HicDZW i2VlO;
    public final ConstraintLayout njNibPNp;
    public final ConstraintLayout pz7TsV;
    public final ImageView vo5p9AUA;
    public final SFMiYa vskcqLTQ;
    public final RoboTextView xINpNt2d;
    public final ComposeView xnFvJEz;
    public final ViewPager2 zYD7SXW6;
    public final RoboTextView zigsCJW;

    public VVpVRy(ConstraintLayout constraintLayout, ImageView imageView, RoboTextView roboTextView, ViewPager2 viewPager2, RoboTextView roboTextView2, LottieAnimationView lottieAnimationView, SFMiYa sFMiYa, ConstraintLayout constraintLayout2, Lx1jI lx1jI, HicDZW hicDZW, RoboTextView roboTextView3, RecyclerView recyclerView, AppBarLayout appBarLayout, ComposeView composeView, TextView textView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = roboTextView;
        this.zYD7SXW6 = viewPager2;
        this.xINpNt2d = roboTextView2;
        this.fdmP9GD = lottieAnimationView;
        this.vskcqLTQ = sFMiYa;
        this.pz7TsV = constraintLayout2;
        this.dNE3s = lx1jI;
        this.i2VlO = hicDZW;
        this.zigsCJW = roboTextView3;
        this.ca3iT = recyclerView;
        this.bBHqyf = appBarLayout;
        this.xnFvJEz = composeView;
        this.cOkM2 = textView;
    }

    public static VVpVRy eszJ2B0a(View view) {
        View viewEszJ2B0a;
        View viewEszJ2B0a2;
        int i10 = com.paytm.android.chat.JmXmcSi.btnBack;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = com.paytm.android.chat.JmXmcSi.btnMarkAllRead;
            RoboTextView roboTextView = (RoboTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (roboTextView != null) {
                i10 = com.paytm.android.chat.JmXmcSi.chatHomeViewPager;
                ViewPager2 viewPager2 = (ViewPager2) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (viewPager2 != null) {
                    i10 = com.paytm.android.chat.JmXmcSi.chatMsgText;
                    RoboTextView roboTextView2 = (RoboTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (roboTextView2 != null) {
                        i10 = com.paytm.android.chat.JmXmcSi.headerAnimation;
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (lottieAnimationView != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = com.paytm.android.chat.JmXmcSi.layoutCustomerEmptyView))) != null) {
                            SFMiYa sFMiYaEszJ2B0a = SFMiYa.eszJ2B0a(viewEszJ2B0a);
                            i10 = com.paytm.android.chat.JmXmcSi.layoutHeader;
                            ConstraintLayout constraintLayout = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (constraintLayout != null && (viewEszJ2B0a2 = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = com.paytm.android.chat.JmXmcSi.layoutLoader))) != null) {
                                Lx1jI lx1jIEszJ2B0a = Lx1jI.eszJ2B0a(viewEszJ2B0a2);
                                i10 = com.paytm.android.chat.JmXmcSi.layoutSelectionMenu;
                                View viewEszJ2B0a3 = qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (viewEszJ2B0a3 != null) {
                                    HicDZW hicDZWEszJ2B0a = HicDZW.eszJ2B0a(viewEszJ2B0a3);
                                    i10 = com.paytm.android.chat.JmXmcSi.newChatTv;
                                    RoboTextView roboTextView3 = (RoboTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (roboTextView3 != null) {
                                        i10 = com.paytm.android.chat.JmXmcSi.rvBottomButtons;
                                        RecyclerView recyclerView = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (recyclerView != null) {
                                            i10 = com.paytm.android.chat.JmXmcSi.searchAppBarLayout;
                                            AppBarLayout appBarLayout = (AppBarLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (appBarLayout != null) {
                                                i10 = com.paytm.android.chat.JmXmcSi.searchBarComposeView;
                                                ComposeView composeView = (ComposeView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (composeView != null) {
                                                    i10 = com.paytm.android.chat.JmXmcSi.txtPinError;
                                                    TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                    if (textView != null) {
                                                        return new VVpVRy((ConstraintLayout) view, imageView, roboTextView, viewPager2, roboTextView2, lottieAnimationView, sFMiYaEszJ2B0a, constraintLayout, lx1jIEszJ2B0a, hicDZWEszJ2B0a, roboTextView3, recyclerView, appBarLayout, composeView, textView);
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
