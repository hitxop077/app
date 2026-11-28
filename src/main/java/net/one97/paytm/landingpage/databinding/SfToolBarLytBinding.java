package net.one97.paytm.landingpage.databinding;

import Ld.AAnYcst;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.widget.HomeImageView;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class SfToolBarLytBinding extends VI3TfJlk {
    public final ConstraintLayout accRootHeader;
    public final LottieAnimationView festiveLottie;
    public final View grpTitle;
    public final AppCompatImageView helpSupportIcon;
    public final HomeImageView homeLogo;
    public final AppCompatImageView icUserImg;
    public final TextView icUserNameImg;
    public final AppCompatImageView ivHeaderPill;
    public final LinearLayout llHeaderPill;
    protected AAnYcst mClickHandler;
    public final AppCompatTextView notiCircle;
    public final Gyx10a searchHeaderStub;
    public final AppCompatImageView searchIcon;
    public final ConstraintLayout toolbarStaticRow;
    public final AppCompatTextView tvHeaderPill;
    public final AppCompatImageView updateIconHome;
    public final LottieAnimationView updateLottie;

    public SfToolBarLytBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView, View view2, AppCompatImageView appCompatImageView, HomeImageView homeImageView, AppCompatImageView appCompatImageView2, TextView textView, AppCompatImageView appCompatImageView3, LinearLayout linearLayout, AppCompatTextView appCompatTextView, Gyx10a gyx10a, AppCompatImageView appCompatImageView4, ConstraintLayout constraintLayout2, AppCompatTextView appCompatTextView2, AppCompatImageView appCompatImageView5, LottieAnimationView lottieAnimationView2) {
        super(obj, view, i10);
        this.accRootHeader = constraintLayout;
        this.festiveLottie = lottieAnimationView;
        this.grpTitle = view2;
        this.helpSupportIcon = appCompatImageView;
        this.homeLogo = homeImageView;
        this.icUserImg = appCompatImageView2;
        this.icUserNameImg = textView;
        this.ivHeaderPill = appCompatImageView3;
        this.llHeaderPill = linearLayout;
        this.notiCircle = appCompatTextView;
        this.searchHeaderStub = gyx10a;
        this.searchIcon = appCompatImageView4;
        this.toolbarStaticRow = constraintLayout2;
        this.tvHeaderPill = appCompatTextView2;
        this.updateIconHome = appCompatImageView5;
        this.updateLottie = lottieAnimationView2;
    }

    public static SfToolBarLytBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SfToolBarLytBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public AAnYcst getClickHandler() {
        return this.mClickHandler;
    }

    public abstract void setClickHandler(AAnYcst aAnYcst);

    @Deprecated
    public static SfToolBarLytBinding bind(View view, Object obj) {
        return (SfToolBarLytBinding) VI3TfJlk.bind(obj, view, GU39Hcg.sf_tool_bar_lyt);
    }

    @Deprecated
    public static SfToolBarLytBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SfToolBarLytBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.sf_tool_bar_lyt, viewGroup, z10, obj);
    }

    public static SfToolBarLytBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SfToolBarLytBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SfToolBarLytBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.sf_tool_bar_lyt, null, false, obj);
    }
}
