package com.paytmbank.walletnew;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.walletnew.utilitycommon.CustomAmountTextInputEditText;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class J0 extends androidx.databinding.VI3TfJlk {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final LottieAnimationView f2488A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public x0 f2489B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f2490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f2491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f2492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CustomAmountTextInputEditText f2493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f2494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f2495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Guideline f2496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ImageView f2497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f2498i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextView f2499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RelativeLayout f2500k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RelativeLayout f2501l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextView f2502m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final LinearLayout f2503n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final TextView f2504o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ConstraintLayout f2505p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final TextView f2506q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ConstraintLayout f2507r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ImageView f2508s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f2509t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f2510u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final LinearLayout f2511v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final HorizontalScrollView f2512w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f2513x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f2514y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f2515z;

    public J0(Object obj, View view, int i10, ConstraintLayout constraintLayout, View view2, ConstraintLayout constraintLayout2, CustomAmountTextInputEditText customAmountTextInputEditText, TextView textView, TextView textView2, Guideline guideline, ImageView imageView, TextView textView3, TextView textView4, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView5, LinearLayout linearLayout, TextView textView6, ConstraintLayout constraintLayout3, TextView textView7, ConstraintLayout constraintLayout4, ImageView imageView2, TextView textView8, TextView textView9, LinearLayout linearLayout2, HorizontalScrollView horizontalScrollView, TextView textView10, TextView textView11, TextView textView12, LottieAnimationView lottieAnimationView) {
        super(obj, view, i10);
        this.f2490a = constraintLayout;
        this.f2491b = view2;
        this.f2492c = constraintLayout2;
        this.f2493d = customAmountTextInputEditText;
        this.f2494e = textView;
        this.f2495f = textView2;
        this.f2496g = guideline;
        this.f2497h = imageView;
        this.f2498i = textView3;
        this.f2499j = textView4;
        this.f2500k = relativeLayout;
        this.f2501l = relativeLayout2;
        this.f2502m = textView5;
        this.f2503n = linearLayout;
        this.f2504o = textView6;
        this.f2505p = constraintLayout3;
        this.f2506q = textView7;
        this.f2507r = constraintLayout4;
        this.f2508s = imageView2;
        this.f2509t = textView8;
        this.f2510u = textView9;
        this.f2511v = linearLayout2;
        this.f2512w = horizontalScrollView;
        this.f2513x = textView10;
        this.f2514y = textView11;
        this.f2515z = textView12;
        this.f2488A = lottieAnimationView;
    }

    public static J0 a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return a(layoutInflater, viewGroup, z10, null);
    }

    public abstract void a(x0 x0Var);

    public static J0 a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (J0) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, UpCEL.am_item_wallet_add_money, viewGroup, z10, obj);
    }
}
