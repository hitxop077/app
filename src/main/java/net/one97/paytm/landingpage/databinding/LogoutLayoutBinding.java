package net.one97.paytm.landingpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.flyout.viewmodel.LeftFlyoutViewModel;
import net.one97.storefront.widgets.callback.CustomAction;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class LogoutLayoutBinding extends VI3TfJlk {
    public final ConstraintLayout accProfileContainerLayout;
    public final AppCompatTextView lnProfileLogin;
    public final AppCompatTextView lnProfileSignup;
    protected CustomAction mCustomAction;
    protected LeftFlyoutViewModel mVm;
    public final AppCompatTextView tvWelcome;
    public final AppCompatTextView tvWelcomeSubtitle;

    public LogoutLayoutBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4) {
        super(obj, view, i10);
        this.accProfileContainerLayout = constraintLayout;
        this.lnProfileLogin = appCompatTextView;
        this.lnProfileSignup = appCompatTextView2;
        this.tvWelcome = appCompatTextView3;
        this.tvWelcomeSubtitle = appCompatTextView4;
    }

    public static LogoutLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LogoutLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public LeftFlyoutViewModel getVm() {
        return this.mVm;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setVm(LeftFlyoutViewModel leftFlyoutViewModel);

    @Deprecated
    public static LogoutLayoutBinding bind(View view, Object obj) {
        return (LogoutLayoutBinding) VI3TfJlk.bind(obj, view, GU39Hcg.logout_layout);
    }

    @Deprecated
    public static LogoutLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LogoutLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.logout_layout, viewGroup, z10, obj);
    }

    public static LogoutLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LogoutLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LogoutLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.logout_layout, null, false, obj);
    }
}
