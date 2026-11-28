package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.upi.common.util.UpiCircularImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class Qq2TyU2J implements qxqs40.MY3jR {
    public final TextView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final TextView vo5p9AUA;
    public final View xINpNt2d;
    public final UpiCircularImageView zYD7SXW6;

    public Qq2TyU2J(ConstraintLayout constraintLayout, TextView textView, TextView textView2, UpiCircularImageView upiCircularImageView, View view) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = textView;
        this.gmzPK = textView2;
        this.zYD7SXW6 = upiCircularImageView;
        this.xINpNt2d = view;
    }

    public static Qq2TyU2J eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.upi.SFMiYa.mandate_detail_timeline_item_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static Qq2TyU2J eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = net.one97.paytm.upi.Bv3FS.date;
        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            i10 = net.one97.paytm.upi.Bv3FS.message;
            TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (textView2 != null) {
                i10 = net.one97.paytm.upi.Bv3FS.timelineCircle;
                UpiCircularImageView upiCircularImageView = (UpiCircularImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (upiCircularImageView != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.upi.Bv3FS.verticalLine))) != null) {
                    return new Qq2TyU2J((ConstraintLayout) view, textView, textView2, upiCircularImageView, viewEszJ2B0a);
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
