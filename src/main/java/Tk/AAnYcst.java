package Tk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst implements qxqs40.MY3jR {
    public final ConstraintLayout bBHqyf;
    public final TextView cOkM2;
    public final Guideline ca3iT;
    public final O5Z56VT6 dNE3s;
    public final TextView fdmP9GD;
    public final ImageView gmzPK;
    public final Guideline i2VlO;
    public final ConstraintLayout njNibPNp;
    public final TextView pz7TsV;
    public final TextView sRtu3PUY;
    public final RecyclerView vo5p9AUA;
    public final TextView vskcqLTQ;
    public final ConstraintLayout xINpNt2d;
    public final ImageView xnFvJEz;
    public final ImageView ytgMq;
    public final Guideline zYD7SXW6;
    public final TextView zigsCJW;

    public AAnYcst(ConstraintLayout constraintLayout, RecyclerView recyclerView, ImageView imageView, Guideline guideline, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3, O5Z56VT6 o5z56vt6, Guideline guideline2, TextView textView4, Guideline guideline3, ConstraintLayout constraintLayout3, ImageView imageView2, TextView textView5, TextView textView6, ImageView imageView3) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = recyclerView;
        this.gmzPK = imageView;
        this.zYD7SXW6 = guideline;
        this.xINpNt2d = constraintLayout2;
        this.fdmP9GD = textView;
        this.vskcqLTQ = textView2;
        this.pz7TsV = textView3;
        this.dNE3s = o5z56vt6;
        this.i2VlO = guideline2;
        this.zigsCJW = textView4;
        this.ca3iT = guideline3;
        this.bBHqyf = constraintLayout3;
        this.xnFvJEz = imageView2;
        this.cOkM2 = textView5;
        this.sRtu3PUY = textView6;
        this.ytgMq = imageView3;
    }

    public static AAnYcst eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static AAnYcst eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = Sk.N1vNRFSd.apps_rv;
        RecyclerView recyclerView = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (recyclerView != null) {
            i10 = Sk.N1vNRFSd.close_iv;
            ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (imageView != null) {
                i10 = Sk.N1vNRFSd.end_gl;
                Guideline guideline = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (guideline != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i10 = Sk.N1vNRFSd.nameInitialsTv;
                    TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (textView != null) {
                        i10 = Sk.N1vNRFSd.othersAppTv;
                        TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView2 != null) {
                            i10 = Sk.N1vNRFSd.share_to_others_tv;
                            TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (textView3 != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = Sk.N1vNRFSd.shimmer_fl))) != null) {
                                O5Z56VT6 o5z56vt6EszJ2B0a = O5Z56VT6.eszJ2B0a(viewEszJ2B0a);
                                i10 = Sk.N1vNRFSd.start_gl;
                                Guideline guideline2 = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (guideline2 != null) {
                                    i10 = Sk.N1vNRFSd.title_tv;
                                    TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (textView4 != null) {
                                        i10 = Sk.N1vNRFSd.topGl;
                                        Guideline guideline3 = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (guideline3 != null) {
                                            i10 = Sk.N1vNRFSd.user_cl;
                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (constraintLayout2 != null) {
                                                i10 = Sk.N1vNRFSd.user_iv;
                                                ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (imageView2 != null) {
                                                    i10 = Sk.N1vNRFSd.user_name_tv;
                                                    TextView textView5 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                    if (textView5 != null) {
                                                        i10 = Sk.N1vNRFSd.user_phone_tv;
                                                        TextView textView6 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                        if (textView6 != null) {
                                                            i10 = Sk.N1vNRFSd.whats_app_iv;
                                                            ImageView imageView3 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                            if (imageView3 != null) {
                                                                return new AAnYcst(constraintLayout, recyclerView, imageView, guideline, constraintLayout, textView, textView2, textView3, o5z56vt6EszJ2B0a, guideline2, textView4, guideline3, constraintLayout2, imageView2, textView5, textView6, imageView3);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static AAnYcst zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Sk.XbU7b.fragment_bottomsheet_whatsapp_share, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
