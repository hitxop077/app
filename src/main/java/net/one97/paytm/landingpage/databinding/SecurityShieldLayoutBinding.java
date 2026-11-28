package net.one97.paytm.landingpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.flyout.viewmodel.LeftFlyoutViewModel;
import net.one97.storefront.widgets.callback.CustomAction;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class SecurityShieldLayoutBinding extends VI3TfJlk {
    public final ConstraintLayout accIvBgSecurityShield;
    public final View divider1;
    public final View divider2;
    public final AppCompatImageView ivSecurityShieldBadge;
    protected CustomAction mCustomAction;
    protected LeftFlyoutViewModel mViewModel;
    public final TextView switchSecurityShield;
    public final TextView tvSecurityShieldSubtitle;
    public final TextView tvSecurityShieldTitle;

    public SecurityShieldLayoutBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, View view2, View view3, AppCompatImageView appCompatImageView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.accIvBgSecurityShield = constraintLayout;
        this.divider1 = view2;
        this.divider2 = view3;
        this.ivSecurityShieldBadge = appCompatImageView;
        this.switchSecurityShield = textView;
        this.tvSecurityShieldSubtitle = textView2;
        this.tvSecurityShieldTitle = textView3;
    }

    public static SecurityShieldLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SecurityShieldLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public LeftFlyoutViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setViewModel(LeftFlyoutViewModel leftFlyoutViewModel);

    @Deprecated
    public static SecurityShieldLayoutBinding bind(View view, Object obj) {
        return (SecurityShieldLayoutBinding) VI3TfJlk.bind(obj, view, GU39Hcg.security_shield_layout);
    }

    @Deprecated
    public static SecurityShieldLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SecurityShieldLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.security_shield_layout, viewGroup, z10, obj);
    }

    public static SecurityShieldLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SecurityShieldLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SecurityShieldLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.security_shield_layout, null, false, obj);
    }
}
