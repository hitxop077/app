package com.paytmbank.walletnew;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytmbank.walletnew.utilitycommon.ShimmerFrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class T0 extends androidx.databinding.VI3TfJlk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Barrier f3033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f3034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f3035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final H0 f3036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f3037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConstraintLayout f3038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ConstraintLayout f3039g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ConstraintLayout f3040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ImageView f3041i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final View f3042j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextView f3043k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ConstraintLayout f3044l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final View f3045m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final LinearLayout f3046n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final TextView f3047o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final TextView f3048p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final TextView f3049q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final View f3050r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ConstraintLayout f3051s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ShimmerFrameLayout f3052t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ImageView f3053u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public x0 f3054v;

    public T0(Object obj, View view, int i10, Barrier barrier, View view2, TextView textView, H0 h10, TextView textView2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ImageView imageView, View view3, TextView textView3, ConstraintLayout constraintLayout4, View view4, LinearLayout linearLayout, TextView textView4, TextView textView5, TextView textView6, View view5, ConstraintLayout constraintLayout5, ShimmerFrameLayout shimmerFrameLayout, ImageView imageView2) {
        super(obj, view, i10);
        this.f3033a = barrier;
        this.f3034b = view2;
        this.f3035c = textView;
        this.f3036d = h10;
        this.f3037e = textView2;
        this.f3038f = constraintLayout;
        this.f3039g = constraintLayout2;
        this.f3040h = constraintLayout3;
        this.f3041i = imageView;
        this.f3042j = view3;
        this.f3043k = textView3;
        this.f3044l = constraintLayout4;
        this.f3045m = view4;
        this.f3046n = linearLayout;
        this.f3047o = textView4;
        this.f3048p = textView5;
        this.f3049q = textView6;
        this.f3050r = view5;
        this.f3051s = constraintLayout5;
        this.f3052t = shimmerFrameLayout;
        this.f3053u = imageView2;
    }

    public static T0 a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return a(layoutInflater, viewGroup, z10, null);
    }

    public abstract void a(x0 x0Var);

    public static T0 a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (T0) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, UpCEL.am_sf_item_paytm_balance, viewGroup, z10, obj);
    }
}
