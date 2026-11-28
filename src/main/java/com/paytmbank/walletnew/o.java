package com.paytmbank.walletnew;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class o extends androidx.databinding.VI3TfJlk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f3601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f3602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f3603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f3604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f3605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f3606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public x0 f3607g;

    public o(Object obj, View view, int i10, TextView textView, ImageView imageView, TextView textView2, TextView textView3, TextView textView4, View view2) {
        super(obj, view, i10);
        this.f3601a = textView;
        this.f3602b = imageView;
        this.f3603c = textView2;
        this.f3604d = textView3;
        this.f3605e = textView4;
        this.f3606f = view2;
    }

    public static o a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return a(layoutInflater, viewGroup, z10, null);
    }

    public abstract void a(x0 x0Var);

    public static o a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (o) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, UpCEL.activate_wallet_interop, viewGroup, z10, obj);
    }
}
