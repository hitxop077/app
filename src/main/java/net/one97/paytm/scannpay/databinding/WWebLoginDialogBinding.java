package net.one97.paytm.scannpay.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import net.one97.paytm.design.element.PaytmButton;
import net.one97.paytm.design.element.PaytmTextView;
import net.one97.paytm.scannpay.R;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class WWebLoginDialogBinding implements MY3jR {
    public final LinearLayout njNibPNp;
    public final PaytmButton wCustomDialogBtnPositive;
    public final ImageView wCustomDialogClose;
    public final PaytmTextView wCustomDialogMessage;
    public final PaytmTextView wCustomDialogTitle;
    public final ImageView wImageBanner;

    public WWebLoginDialogBinding(LinearLayout linearLayout, PaytmButton paytmButton, ImageView imageView, PaytmTextView paytmTextView, PaytmTextView paytmTextView2, ImageView imageView2) {
        this.njNibPNp = linearLayout;
        this.wCustomDialogBtnPositive = paytmButton;
        this.wCustomDialogClose = imageView;
        this.wCustomDialogMessage = paytmTextView;
        this.wCustomDialogTitle = paytmTextView2;
        this.wImageBanner = imageView2;
    }

    public static WWebLoginDialogBinding bind(View view) {
        int i10 = R.id.w_custom_dialog_btn_positive;
        PaytmButton paytmButton = (PaytmButton) AAnYcst.eszJ2B0a(view, i10);
        if (paytmButton != null) {
            i10 = R.id.w_custom_dialog_close;
            ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
            if (imageView != null) {
                i10 = R.id.w_custom_dialog_message;
                PaytmTextView paytmTextView = (PaytmTextView) AAnYcst.eszJ2B0a(view, i10);
                if (paytmTextView != null) {
                    i10 = R.id.w_custom_dialog_title;
                    PaytmTextView paytmTextView2 = (PaytmTextView) AAnYcst.eszJ2B0a(view, i10);
                    if (paytmTextView2 != null) {
                        i10 = R.id.w_image_banner;
                        ImageView imageView2 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                        if (imageView2 != null) {
                            return new WWebLoginDialogBinding((LinearLayout) view, paytmButton, imageView, paytmTextView, paytmTextView2, imageView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static WWebLoginDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WWebLoginDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.w_web_login_dialog, viewGroup, false);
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
