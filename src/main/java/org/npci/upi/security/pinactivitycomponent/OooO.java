package org.npci.upi.security.pinactivitycomponent;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class OooO implements MY3jR {
    public final RelativeLayout OooO;
    public final RelativeLayout OooO00o;
    public final CardView OooO0O0;
    public final AppCompatImageView OooO0OO;
    public final AppCompatImageView OooO0Oo;
    public final Keypad OooO0o;
    public final AppCompatImageView OooO0o0;
    public final o000 OooO0oO;
    public final RelativeLayout OooO0oo;
    public final RecyclerView OooOO0;
    public final StepIndicatorView OooOO0O;
    public final AppCompatTextView OooOO0o;
    public final AppCompatTextView OooOOO;
    public final AppCompatTextView OooOOO0;
    public final AppCompatTextView OooOOOO;

    public OooO(RelativeLayout relativeLayout, CardView cardView, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, Keypad keypad, o000 o000Var, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RecyclerView recyclerView, StepIndicatorView stepIndicatorView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4) {
        this.OooO00o = relativeLayout;
        this.OooO0O0 = cardView;
        this.OooO0OO = appCompatImageView;
        this.OooO0Oo = appCompatImageView2;
        this.OooO0o0 = appCompatImageView3;
        this.OooO0o = keypad;
        this.OooO0oO = o000Var;
        this.OooO0oo = relativeLayout2;
        this.OooO = relativeLayout3;
        this.OooOO0 = recyclerView;
        this.OooOO0O = stepIndicatorView;
        this.OooOO0o = appCompatTextView;
        this.OooOOO0 = appCompatTextView2;
        this.OooOOO = appCompatTextView3;
        this.OooOOOO = appCompatTextView4;
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.OooO00o;
    }

    public static OooO OooO00o(LayoutInflater layoutInflater) {
        return OooO00o(layoutInflater, null, false);
    }

    public static OooO OooO00o(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_pin_activity_component, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return OooO00o(viewInflate);
    }

    public static OooO OooO00o(View view) {
        View viewEszJ2B0a;
        int i10 = R.id.cv_toolBar;
        CardView cardView = (CardView) AAnYcst.eszJ2B0a(view, i10);
        if (cardView != null) {
            i10 = R.id.iv_close;
            AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
            if (appCompatImageView != null) {
                i10 = R.id.iv_info_dropdown;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                if (appCompatImageView2 != null) {
                    i10 = R.id.iv_upi_logo;
                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                    if (appCompatImageView3 != null) {
                        i10 = R.id.keypad;
                        Keypad keypad = (Keypad) AAnYcst.eszJ2B0a(view, i10);
                        if (keypad != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = R.id.l_header))) != null) {
                            o000 o000VarOooO00o = o000.OooO00o(viewEszJ2B0a);
                            i10 = R.id.rl_header;
                            RelativeLayout relativeLayout = (RelativeLayout) AAnYcst.eszJ2B0a(view, i10);
                            if (relativeLayout != null) {
                                i10 = R.id.rl_header_info;
                                RelativeLayout relativeLayout2 = (RelativeLayout) AAnYcst.eszJ2B0a(view, i10);
                                if (relativeLayout2 != null) {
                                    i10 = R.id.rv_pi_data;
                                    RecyclerView recyclerView = (RecyclerView) AAnYcst.eszJ2B0a(view, i10);
                                    if (recyclerView != null) {
                                        i10 = R.id.step_indicator_view;
                                        StepIndicatorView stepIndicatorView = (StepIndicatorView) AAnYcst.eszJ2B0a(view, i10);
                                        if (stepIndicatorView != null) {
                                            i10 = R.id.tv_ac_masked_details;
                                            AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                            if (appCompatTextView != null) {
                                                i10 = R.id.tv_bank_name;
                                                AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                                if (appCompatTextView2 != null) {
                                                    i10 = R.id.tv_info_sub_title;
                                                    AppCompatTextView appCompatTextView3 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                                    if (appCompatTextView3 != null) {
                                                        i10 = R.id.tv_info_title;
                                                        AppCompatTextView appCompatTextView4 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                                        if (appCompatTextView4 != null) {
                                                            return new OooO((RelativeLayout) view, cardView, appCompatImageView, appCompatImageView2, appCompatImageView3, keypad, o000VarOooO00o, relativeLayout, relativeLayout2, recyclerView, stepIndicatorView, appCompatTextView, appCompatTextView2, appCompatTextView3, appCompatTextView4);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
