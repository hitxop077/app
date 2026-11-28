package com.paytmbank.bankmt;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class A extends androidx.databinding.VI3TfJlk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Button f899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f903e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f904f;

    public A(Object obj, View view, int i10, Button button, ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.f899a = button;
        this.f900b = constraintLayout;
        this.f901c = imageView;
        this.f902d = textView;
        this.f903e = textView2;
        this.f904f = textView3;
    }

    public static A a(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return a(layoutInflater, null);
    }

    public static A a(LayoutInflater layoutInflater, Object obj) {
        return (A) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, BgOcqi.bank_mt_dialog_during_call_payment_warning, null, false, obj);
    }
}
