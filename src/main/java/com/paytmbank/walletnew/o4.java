package com.paytmbank.walletnew;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class o4 extends androidx.databinding.VI3TfJlk {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final View f3612A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public AMWalletCard f3613B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f3614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f3615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f3616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f3617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f3618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f3619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f3620g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ConstraintLayout f3621h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Group f3622i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Group f3623j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Group f3624k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Group f3625l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ImageView f3626m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ConstraintLayout f3627n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ConstraintLayout f3628o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final TextView f3629p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final TextView f3630q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ConstraintLayout f3631r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final FrameLayout f3632s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f3633t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f3634u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f3635v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f3636w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f3637x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f3638y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f3639z;

    public o4(Object obj, View view, int i10, ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, ConstraintLayout constraintLayout2, Group group, Group group2, Group group3, Group group4, ImageView imageView, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, TextView textView7, TextView textView8, ConstraintLayout constraintLayout5, FrameLayout frameLayout, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, View view2) {
        super(obj, view, i10);
        this.f3614a = constraintLayout;
        this.f3615b = textView;
        this.f3616c = textView2;
        this.f3617d = textView3;
        this.f3618e = textView4;
        this.f3619f = textView5;
        this.f3620g = textView6;
        this.f3621h = constraintLayout2;
        this.f3622i = group;
        this.f3623j = group2;
        this.f3624k = group3;
        this.f3625l = group4;
        this.f3626m = imageView;
        this.f3627n = constraintLayout3;
        this.f3628o = constraintLayout4;
        this.f3629p = textView7;
        this.f3630q = textView8;
        this.f3631r = constraintLayout5;
        this.f3632s = frameLayout;
        this.f3633t = textView9;
        this.f3634u = textView10;
        this.f3635v = textView11;
        this.f3636w = textView12;
        this.f3637x = textView13;
        this.f3638y = textView14;
        this.f3639z = textView15;
        this.f3612A = view2;
    }

    public static o4 a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return a(layoutInflater, viewGroup, z10, null);
    }

    public abstract void a(AMWalletCard aMWalletCard);

    public static o4 a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (o4) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, UpCEL.layout_wallet_transit_card, viewGroup, z10, obj);
    }
}
