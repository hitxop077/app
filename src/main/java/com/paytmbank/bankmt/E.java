package com.paytmbank.bankmt;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.bankmt.moneytransfer.customview.BankMtSmoothTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class E extends androidx.databinding.VI3TfJlk {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f1018A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f1019B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final ConstraintLayout f1020C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final g0 f1021D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final ConstraintLayout f1022E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final TextView f1023F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final TextView f1024G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public PNhZ1c f1025H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f1026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f1027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final VI3TfJlk f1028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f1029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Barrier f1030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Barrier f1031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final FrameLayout f1032g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LksRT6 f1033h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final FrameLayout f1034i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Guideline f1035j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Guideline f1036k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Guideline f1037l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final BankMtSmoothTextView f1038m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ImageView f1039n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ImageView f1040o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final OKFkKs f1041p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final v f1042q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final T f1043r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f1044s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AppCompatImageView f1045t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ConstraintLayout f1046u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ConstraintLayout f1047v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final CoordinatorLayout f1048w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final RecyclerView f1049x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final FrameLayout f1050y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f1051z;

    public E(Object obj, View view, int i10, ImageView imageView, ImageView imageView2, VI3TfJlk vI3TfJlk, ImageView imageView3, Barrier barrier, Barrier barrier2, FrameLayout frameLayout, LksRT6 lksRT6, FrameLayout frameLayout2, Guideline guideline, Guideline guideline2, Guideline guideline3, BankMtSmoothTextView bankMtSmoothTextView, ImageView imageView4, ImageView imageView5, OKFkKs oKFkKs, v vVar, T t10, TextView textView, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, CoordinatorLayout coordinatorLayout, RecyclerView recyclerView, FrameLayout frameLayout3, TextView textView2, TextView textView3, TextView textView4, ConstraintLayout constraintLayout3, g0 g0Var, ConstraintLayout constraintLayout4, TextView textView5, TextView textView6) {
        super(obj, view, i10);
        this.f1026a = imageView;
        this.f1027b = imageView2;
        this.f1028c = vI3TfJlk;
        this.f1029d = imageView3;
        this.f1030e = barrier;
        this.f1031f = barrier2;
        this.f1032g = frameLayout;
        this.f1033h = lksRT6;
        this.f1034i = frameLayout2;
        this.f1035j = guideline;
        this.f1036k = guideline2;
        this.f1037l = guideline3;
        this.f1038m = bankMtSmoothTextView;
        this.f1039n = imageView4;
        this.f1040o = imageView5;
        this.f1041p = oKFkKs;
        this.f1042q = vVar;
        this.f1043r = t10;
        this.f1044s = textView;
        this.f1045t = appCompatImageView;
        this.f1046u = constraintLayout;
        this.f1047v = constraintLayout2;
        this.f1048w = coordinatorLayout;
        this.f1049x = recyclerView;
        this.f1050y = frameLayout3;
        this.f1051z = textView2;
        this.f1018A = textView3;
        this.f1019B = textView4;
        this.f1020C = constraintLayout3;
        this.f1021D = g0Var;
        this.f1022E = constraintLayout4;
        this.f1023F = textView5;
        this.f1024G = textView6;
    }

    public static E a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return a(layoutInflater, viewGroup, z10, null);
    }

    public abstract void a(PNhZ1c pNhZ1c);

    public static E a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (E) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, BgOcqi.bank_mt_eas, viewGroup, z10, obj);
    }
}
