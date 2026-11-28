package net.one97.paytm.upi.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class UvR31Td implements qxqs40.MY3jR {
    public final FrameLayout fdmP9GD;
    public final AppCompatRadioButton gmzPK;
    public final ConstraintLayout njNibPNp;
    public final TextView pz7TsV;
    public final ImageView vo5p9AUA;
    public final TextView vskcqLTQ;
    public final View xINpNt2d;
    public final LinearLayout zYD7SXW6;

    public UvR31Td(ConstraintLayout constraintLayout, ImageView imageView, AppCompatRadioButton appCompatRadioButton, LinearLayout linearLayout, View view, FrameLayout frameLayout, TextView textView, TextView textView2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = appCompatRadioButton;
        this.zYD7SXW6 = linearLayout;
        this.xINpNt2d = view;
        this.fdmP9GD = frameLayout;
        this.vskcqLTQ = textView;
        this.pz7TsV = textView2;
    }

    public static UvR31Td eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = net.one97.paytm.upi.Bv3FS.bank_logo;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = net.one97.paytm.upi.Bv3FS.bank_radio;
            AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (appCompatRadioButton != null) {
                i10 = net.one97.paytm.upi.Bv3FS.bank_sub_text_container;
                LinearLayout linearLayout = (LinearLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (linearLayout != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.upi.Bv3FS.divider))) != null) {
                    i10 = net.one97.paytm.upi.Bv3FS.logo_container;
                    FrameLayout frameLayout = (FrameLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (frameLayout != null) {
                        i10 = net.one97.paytm.upi.Bv3FS.tv_bank_name;
                        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView != null) {
                            i10 = net.one97.paytm.upi.Bv3FS.tv_default_bank_warning_message;
                            TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (textView2 != null) {
                                return new UvR31Td((ConstraintLayout) view, imageView, appCompatRadioButton, linearLayout, viewEszJ2B0a, frameLayout, textView, textView2);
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
