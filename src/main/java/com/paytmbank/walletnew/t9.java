package com.paytmbank.walletnew;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.paytmbank.walletnew.walletwrapper.WalletRoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class t9 extends androidx.databinding.VI3TfJlk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Button f3723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppCompatImageView f3724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f3725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f3726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WalletRoboTextView f3727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Q2 f3728f;

    public t9(Object obj, View view, int i10, Button button, AppCompatImageView appCompatImageView, ImageView imageView, TextView textView, WalletRoboTextView walletRoboTextView) {
        super(obj, view, i10);
        this.f3723a = button;
        this.f3724b = appCompatImageView;
        this.f3725c = imageView;
        this.f3726d = textView;
        this.f3727e = walletRoboTextView;
    }

    public abstract void a(Q2 q10);
}
