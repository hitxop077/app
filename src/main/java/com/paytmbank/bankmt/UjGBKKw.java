package com.paytmbank.bankmt;

import android.view.ViewTreeObserver;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class UjGBKKw implements androidx.lifecycle.LksRT6 {
    public final MY3jR gmzPK;
    public final AppCompatActivity njNibPNp;
    public final Function1 vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements ViewTreeObserver.OnGlobalLayoutListener {
        public boolean njNibPNp;

        public MY3jR() {
            this.njNibPNp = AXWzg4r.eszJ2B0a.rjljd6i(UjGBKKw.this.njNibPNp);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            boolean zRjljd6i = AXWzg4r.eszJ2B0a.rjljd6i(UjGBKKw.this.njNibPNp);
            if (zRjljd6i == this.njNibPNp) {
                return;
            }
            UjGBKKw.this.zDWsfFRp(zRjljd6i);
            this.njNibPNp = zRjljd6i;
        }
    }

    public UjGBKKw(AppCompatActivity activity, Function1 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.njNibPNp = activity;
        this.vo5p9AUA = callback;
        this.gmzPK = new MY3jR();
        zDWsfFRp(AXWzg4r.eszJ2B0a.rjljd6i(activity));
        activity.getLifecycle().eszJ2B0a(this);
        aXYSYCVY();
    }

    public final void aXYSYCVY() {
        AXWzg4r.eszJ2B0a.eszJ2B0a(this.njNibPNp).getViewTreeObserver().addOnGlobalLayoutListener(this.gmzPK);
    }

    @androidx.lifecycle.I1KGSb0S(androidx.lifecycle.VI3TfJlk.MY3jR.ON_PAUSE)
    public final void onPause() {
        osx7Pl0E();
    }

    public final void osx7Pl0E() {
        AXWzg4r.eszJ2B0a.eszJ2B0a(this.njNibPNp).getViewTreeObserver().removeOnGlobalLayoutListener(this.gmzPK);
    }

    public final void zDWsfFRp(boolean z10) {
        if (z10) {
            this.vo5p9AUA.invoke(Boolean.TRUE);
        } else {
            if (z10) {
                return;
            }
            this.vo5p9AUA.invoke(Boolean.FALSE);
        }
    }
}
