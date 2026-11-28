package com.google.firebase.perf.util;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class GU39Hcg implements ViewTreeObserver.OnPreDrawListener {
    public final Runnable gmzPK;
    public final Handler njNibPNp = new Handler(Looper.getMainLooper());
    public final AtomicReference vo5p9AUA;
    public final Runnable zYD7SXW6;

    public GU39Hcg(View view, Runnable runnable, Runnable runnable2) {
        this.vo5p9AUA = new AtomicReference(view);
        this.gmzPK = runnable;
        this.zYD7SXW6 = runnable2;
    }

    public static void eszJ2B0a(View view, Runnable runnable, Runnable runnable2) {
        view.getViewTreeObserver().addOnPreDrawListener(new GU39Hcg(view, runnable, runnable2));
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        View view = (View) this.vo5p9AUA.getAndSet(null);
        if (view == null) {
            return true;
        }
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        this.njNibPNp.post(this.gmzPK);
        this.njNibPNp.postAtFrontOfQueue(this.zYD7SXW6);
        return true;
    }
}
