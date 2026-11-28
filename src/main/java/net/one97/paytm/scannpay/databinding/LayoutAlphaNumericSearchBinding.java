package net.one97.paytm.scannpay.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import net.one97.paytm.scannpay.R;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LayoutAlphaNumericSearchBinding implements MY3jR {
    public final EditText etSearchView;
    public final ImageView ivCross;
    public final ImageView ivDrawableLeft;
    public final ImageView ivKeyPad;
    public final LinearLayout njNibPNp;
    public final LinearLayout rootViewSearch;

    public LayoutAlphaNumericSearchBinding(LinearLayout linearLayout, EditText editText, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout2) {
        this.njNibPNp = linearLayout;
        this.etSearchView = editText;
        this.ivCross = imageView;
        this.ivDrawableLeft = imageView2;
        this.ivKeyPad = imageView3;
        this.rootViewSearch = linearLayout2;
    }

    public static LayoutAlphaNumericSearchBinding bind(View view) {
        int i10 = R.id.etSearchView;
        EditText editText = (EditText) AAnYcst.eszJ2B0a(view, i10);
        if (editText != null) {
            i10 = R.id.ivCross;
            ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
            if (imageView != null) {
                i10 = R.id.ivDrawableLeft;
                ImageView imageView2 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                if (imageView2 != null) {
                    i10 = R.id.ivKeyPad;
                    ImageView imageView3 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                    if (imageView3 != null) {
                        LinearLayout linearLayout = (LinearLayout) view;
                        return new LayoutAlphaNumericSearchBinding(linearLayout, editText, imageView, imageView2, imageView3, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static LayoutAlphaNumericSearchBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutAlphaNumericSearchBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_alpha_numeric_search, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // qxqs40.MY3jR
    public LinearLayout getRoot() {
        return this.njNibPNp;
    }
}
