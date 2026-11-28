package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AfGFIA implements qxqs40.MY3jR {
    public final TextView fdmP9GD;
    public final Group gmzPK;
    public final ConstraintLayout njNibPNp;
    public final ConstraintLayout vo5p9AUA;
    public final View xINpNt2d;
    public final ImageView zYD7SXW6;

    public AfGFIA(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Group group, ImageView imageView, View view, TextView textView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = constraintLayout2;
        this.gmzPK = group;
        this.zYD7SXW6 = imageView;
        this.xINpNt2d = view;
        this.fdmP9GD = textView;
    }

    public static AfGFIA eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.upi.SFMiYa.mandate_item_action, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static AfGFIA eszJ2B0a(View view) {
        View viewEszJ2B0a;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = net.one97.paytm.upi.Bv3FS.group;
        Group group = (Group) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (group != null) {
            i10 = net.one97.paytm.upi.Bv3FS.imageButton;
            ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (imageView != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.upi.Bv3FS.lineOne))) != null) {
                i10 = net.one97.paytm.upi.Bv3FS.textView;
                TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (textView != null) {
                    return new AfGFIA(constraintLayout, constraintLayout, group, imageView, viewEszJ2B0a, textView);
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
