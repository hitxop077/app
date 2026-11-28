package org.npci.upi.security.pinactivitycomponent;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class OooOO0 implements MY3jR {
    public final ImageView OooO;
    public final RelativeLayout OooO00o;
    public final RelativeLayout OooO0O0;
    public final LinearLayout OooO0OO;
    public final ImageView OooO0Oo;
    public final TextView OooO0o;
    public final ImageView OooO0o0;
    public final TextView OooO0oO;
    public final TextView OooO0oo;
    public final Button OooOO0;

    public OooOO0(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, LinearLayout linearLayout, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3, ImageView imageView3, Button button) {
        this.OooO00o = relativeLayout;
        this.OooO0O0 = relativeLayout2;
        this.OooO0OO = linearLayout;
        this.OooO0Oo = imageView;
        this.OooO0o0 = imageView2;
        this.OooO0o = textView;
        this.OooO0oO = textView2;
        this.OooO0oo = textView3;
        this.OooO = imageView3;
        this.OooOO0 = button;
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.OooO00o;
    }

    public static OooOO0 OooO00o(LayoutInflater layoutInflater) {
        return OooO00o(layoutInflater, null, false);
    }

    public static OooOO0 OooO00o(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_user_auth_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return OooO00o(viewInflate);
    }

    public static OooOO0 OooO00o(View view) {
        int i10 = R.id.constraintLayout;
        RelativeLayout relativeLayout = (RelativeLayout) AAnYcst.eszJ2B0a(view, i10);
        if (relativeLayout != null) {
            i10 = R.id.divider;
            LinearLayout linearLayout = (LinearLayout) AAnYcst.eszJ2B0a(view, i10);
            if (linearLayout != null) {
                i10 = R.id.image_back;
                ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                if (imageView != null) {
                    i10 = R.id.image_mobile_lock;
                    ImageView imageView2 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                    if (imageView2 != null) {
                        i10 = R.id.mobile_lock_header;
                        TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
                        if (textView != null) {
                            i10 = R.id.mobile_lock_msg;
                            TextView textView2 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                            if (textView2 != null) {
                                i10 = R.id.mobile_lock_title;
                                TextView textView3 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                if (textView3 != null) {
                                    i10 = R.id.npciLogo;
                                    ImageView imageView3 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                                    if (imageView3 != null) {
                                        i10 = R.id.settings_button;
                                        Button button = (Button) AAnYcst.eszJ2B0a(view, i10);
                                        if (button != null) {
                                            return new OooOO0((RelativeLayout) view, relativeLayout, linearLayout, imageView, imageView2, textView, textView2, textView3, imageView3, button);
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
