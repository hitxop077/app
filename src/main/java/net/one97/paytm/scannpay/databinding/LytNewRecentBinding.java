package net.one97.paytm.scannpay.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import net.one97.paytm.scannpay.R;
import net.one97.paytm.widget.CircularImageView;
import net.one97.paytm.widget.CircularTextView;
import net.one97.paytm.widget.ScanNPayCircularProgressBar;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LytNewRecentBinding implements MY3jR {
    public final RelativeLayout container;
    public final AppCompatImageView ivCross;
    public final CircularImageView ivLogo;
    public final RelativeLayout njNibPNp;
    public final ScanNPayCircularProgressBar progressBar;
    public final RelativeLayout rlLogo;
    public final CircularTextView tvInitials;
    public final TextView tvName;

    public LytNewRecentBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, AppCompatImageView appCompatImageView, CircularImageView circularImageView, ScanNPayCircularProgressBar scanNPayCircularProgressBar, RelativeLayout relativeLayout3, CircularTextView circularTextView, TextView textView) {
        this.njNibPNp = relativeLayout;
        this.container = relativeLayout2;
        this.ivCross = appCompatImageView;
        this.ivLogo = circularImageView;
        this.progressBar = scanNPayCircularProgressBar;
        this.rlLogo = relativeLayout3;
        this.tvInitials = circularTextView;
        this.tvName = textView;
    }

    public static LytNewRecentBinding bind(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i10 = R.id.iv_cross;
        AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
        if (appCompatImageView != null) {
            i10 = R.id.iv_logo;
            CircularImageView circularImageView = (CircularImageView) AAnYcst.eszJ2B0a(view, i10);
            if (circularImageView != null) {
                i10 = R.id.progress_bar;
                ScanNPayCircularProgressBar scanNPayCircularProgressBar = (ScanNPayCircularProgressBar) AAnYcst.eszJ2B0a(view, i10);
                if (scanNPayCircularProgressBar != null) {
                    i10 = R.id.rl_logo;
                    RelativeLayout relativeLayout2 = (RelativeLayout) AAnYcst.eszJ2B0a(view, i10);
                    if (relativeLayout2 != null) {
                        i10 = R.id.tv_initials;
                        CircularTextView circularTextView = (CircularTextView) AAnYcst.eszJ2B0a(view, i10);
                        if (circularTextView != null) {
                            i10 = R.id.tv_name;
                            TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
                            if (textView != null) {
                                return new LytNewRecentBinding(relativeLayout, relativeLayout, appCompatImageView, circularImageView, scanNPayCircularProgressBar, relativeLayout2, circularTextView, textView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static LytNewRecentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LytNewRecentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.lyt_new_recent, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // qxqs40.MY3jR
    public RelativeLayout getRoot() {
        return this.njNibPNp;
    }
}
