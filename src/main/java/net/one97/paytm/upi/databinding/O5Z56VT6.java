package net.one97.paytm.upi.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class O5Z56VT6 implements qxqs40.MY3jR {
    public final RadioGroup gmzPK;
    public final LinearLayout njNibPNp;
    public final ImageView vo5p9AUA;

    public O5Z56VT6(LinearLayout linearLayout, ImageView imageView, RadioGroup radioGroup) {
        this.njNibPNp = linearLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = radioGroup;
    }

    public static O5Z56VT6 eszJ2B0a(View view) {
        int i10 = net.one97.paytm.upi.Bv3FS.closeButton;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = net.one97.paytm.upi.Bv3FS.typeRadioGroup;
            RadioGroup radioGroup = (RadioGroup) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (radioGroup != null) {
                return new O5Z56VT6((LinearLayout) view, imageView, radioGroup);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.njNibPNp;
    }
}
