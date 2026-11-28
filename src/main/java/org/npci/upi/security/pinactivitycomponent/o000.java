package org.npci.upi.security.pinactivitycomponent;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class o000 implements MY3jR {
    public final LinearLayoutCompat OooO00o;
    public final LinearLayoutCompat OooO0O0;
    public final AppCompatImageView OooO0OO;
    public final AppCompatTextView OooO0Oo;
    public final AppCompatTextView OooO0o0;

    public o000(LinearLayoutCompat linearLayoutCompat, LinearLayoutCompat linearLayoutCompat2, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        this.OooO00o = linearLayoutCompat;
        this.OooO0O0 = linearLayoutCompat2;
        this.OooO0OO = appCompatImageView;
        this.OooO0Oo = appCompatTextView;
        this.OooO0o0 = appCompatTextView2;
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public LinearLayoutCompat getRoot() {
        return this.OooO00o;
    }

    public static o000 OooO00o(View view) {
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) view;
        int i10 = R.id.iv_header_image;
        AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
        if (appCompatImageView != null) {
            i10 = R.id.tv_sub_title;
            AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
            if (appCompatTextView != null) {
                i10 = R.id.tv_title;
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                if (appCompatTextView2 != null) {
                    return new o000(linearLayoutCompat, linearLayoutCompat, appCompatImageView, appCompatTextView, appCompatTextView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
