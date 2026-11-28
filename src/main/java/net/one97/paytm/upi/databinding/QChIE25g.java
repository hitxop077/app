package net.one97.paytm.upi.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.upi.common.util.UpiCircularImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class QChIE25g implements qxqs40.MY3jR {
    public final TextView bBHqyf;
    public final View ca3iT;
    public final UpiCircularImageView dNE3s;
    public final Bv3FS fdmP9GD;
    public final RecyclerView gmzPK;
    public final ConstraintLayout i2VlO;
    public final ConstraintLayout njNibPNp;
    public final TextView pz7TsV;
    public final ConstraintLayout vo5p9AUA;
    public final TextView vskcqLTQ;
    public final TextView xINpNt2d;
    public final TextView xnFvJEz;
    public final ConstraintLayout zYD7SXW6;
    public final TextView zigsCJW;

    public QChIE25g(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, RecyclerView recyclerView, ConstraintLayout constraintLayout3, TextView textView, Bv3FS bv3FS, TextView textView2, TextView textView3, UpiCircularImageView upiCircularImageView, ConstraintLayout constraintLayout4, TextView textView4, View view, TextView textView5, TextView textView6) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = constraintLayout2;
        this.gmzPK = recyclerView;
        this.zYD7SXW6 = constraintLayout3;
        this.xINpNt2d = textView;
        this.fdmP9GD = bv3FS;
        this.vskcqLTQ = textView2;
        this.pz7TsV = textView3;
        this.dNE3s = upiCircularImageView;
        this.i2VlO = constraintLayout4;
        this.zigsCJW = textView4;
        this.ca3iT = view;
        this.bBHqyf = textView5;
        this.xnFvJEz = textView6;
    }

    public static QChIE25g eszJ2B0a(View view) {
        View viewEszJ2B0a;
        View viewEszJ2B0a2;
        int i10 = net.one97.paytm.upi.Bv3FS.accountContainerLayout;
        ConstraintLayout constraintLayout = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (constraintLayout != null) {
            i10 = net.one97.paytm.upi.Bv3FS.accountsRecyclerView;
            RecyclerView recyclerView = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (recyclerView != null) {
                i10 = net.one97.paytm.upi.Bv3FS.accountsTopLayout;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (constraintLayout2 != null) {
                    i10 = net.one97.paytm.upi.Bv3FS.addBankAccount;
                    TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (textView != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.upi.Bv3FS.bottomColorLayout))) != null) {
                        Bv3FS bv3FSEszJ2B0a = Bv3FS.eszJ2B0a(viewEszJ2B0a);
                        i10 = net.one97.paytm.upi.Bv3FS.contactInitials;
                        TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView2 != null) {
                            i10 = net.one97.paytm.upi.Bv3FS.description;
                            TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (textView3 != null) {
                                i10 = net.one97.paytm.upi.Bv3FS.image;
                                UpiCircularImageView upiCircularImageView = (UpiCircularImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (upiCircularImageView != null) {
                                    i10 = net.one97.paytm.upi.Bv3FS.imageLayout;
                                    ConstraintLayout constraintLayout3 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (constraintLayout3 != null) {
                                        i10 = net.one97.paytm.upi.Bv3FS.name;
                                        TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (textView4 != null && (viewEszJ2B0a2 = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.upi.Bv3FS.separator))) != null) {
                                            i10 = net.one97.paytm.upi.Bv3FS.transferFrom;
                                            TextView textView5 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (textView5 != null) {
                                                i10 = net.one97.paytm.upi.Bv3FS.upiId;
                                                TextView textView6 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (textView6 != null) {
                                                    return new QChIE25g((ConstraintLayout) view, constraintLayout, recyclerView, constraintLayout2, textView, bv3FSEszJ2B0a, textView2, textView3, upiCircularImageView, constraintLayout3, textView4, viewEszJ2B0a2, textView5, textView6);
                                                }
                                            }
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

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
