package net.one97.paytm.scannpay.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.scannpay.R;
import net.one97.paytm.widget.AlphaNumericSearchView;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MtExperienceSearchToolBarBinding implements MY3jR {
    public final TextView errorMsgTv1;
    public final AlphaNumericSearchView etSearch;
    public final ConstraintLayout headerContainer;
    public final ImageView ivBack;
    public final ConstraintLayout njNibPNp;
    public final TextView tvHeader;
    public final TextView tvHelp;
    public final TextView tvSetting;
    public final TextView tvSubHeader;

    public MtExperienceSearchToolBarBinding(ConstraintLayout constraintLayout, TextView textView, AlphaNumericSearchView alphaNumericSearchView, ConstraintLayout constraintLayout2, ImageView imageView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.njNibPNp = constraintLayout;
        this.errorMsgTv1 = textView;
        this.etSearch = alphaNumericSearchView;
        this.headerContainer = constraintLayout2;
        this.ivBack = imageView;
        this.tvHeader = textView2;
        this.tvHelp = textView3;
        this.tvSetting = textView4;
        this.tvSubHeader = textView5;
    }

    public static MtExperienceSearchToolBarBinding bind(View view) {
        int i10 = R.id.errorMsgTv1;
        TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            i10 = R.id.et_search;
            AlphaNumericSearchView alphaNumericSearchView = (AlphaNumericSearchView) AAnYcst.eszJ2B0a(view, i10);
            if (alphaNumericSearchView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i10 = R.id.iv_back;
                ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                if (imageView != null) {
                    i10 = R.id.tvHeader;
                    TextView textView2 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                    if (textView2 != null) {
                        i10 = R.id.tvHelp;
                        TextView textView3 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                        if (textView3 != null) {
                            i10 = R.id.tvSetting;
                            TextView textView4 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                            if (textView4 != null) {
                                i10 = R.id.tvSubHeader;
                                TextView textView5 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                if (textView5 != null) {
                                    return new MtExperienceSearchToolBarBinding(constraintLayout, textView, alphaNumericSearchView, constraintLayout, imageView, textView2, textView3, textView4, textView5);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static MtExperienceSearchToolBarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MtExperienceSearchToolBarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.mt_experience_search_tool_bar, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // qxqs40.MY3jR
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
