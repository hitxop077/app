package com.google.android.play.core.appupdate;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS implements AAnYcst {
    public final HicDZW aXYSYCVY;
    public final Context eLbhX59K;
    public final XR9Xco eszJ2B0a;
    public final Handler zDWsfFRp = new Handler(Looper.getMainLooper());

    public Bv3FS(XR9Xco xR9Xco, HicDZW hicDZW, Context context) {
        this.eszJ2B0a = xR9Xco;
        this.aXYSYCVY = hicDZW;
        this.eLbhX59K = context;
    }

    @Override // com.google.android.play.core.appupdate.AAnYcst
    public final boolean aXYSYCVY(MY3jR mY3jR, int i10, Activity activity, int i11) {
        LNd998w lNd998wELbhX59K = LNd998w.eLbhX59K(i10);
        if (activity == null) {
            return false;
        }
        return dUI84(mY3jR, new Lx1jI(this, activity), lNd998wELbhX59K, i11);
    }

    public final boolean dUI84(MY3jR mY3jR, uqdv3pcz.MY3jR mY3jR2, LNd998w lNd998w, int i10) {
        if (mY3jR == null || mY3jR2 == null || lNd998w == null || !mY3jR.eLbhX59K(lNd998w) || mY3jR.oZ7qYn()) {
            return false;
        }
        mY3jR.dUI84();
        mY3jR2.eszJ2B0a(mY3jR.ivfTYNl(lNd998w).getIntentSender(), i10, null, 0, 0, 0, null);
        return true;
    }

    @Override // com.google.android.play.core.appupdate.AAnYcst
    public final boolean eLbhX59K(MY3jR mY3jR, Activity activity, LNd998w lNd998w, int i10) {
        if (activity == null) {
            return false;
        }
        return dUI84(mY3jR, new Lx1jI(this, activity), lNd998w, i10);
    }

    @Override // com.google.android.play.core.appupdate.AAnYcst
    public final Task eszJ2B0a() {
        return this.eszJ2B0a.ivfTYNl(this.eLbhX59K.getPackageName());
    }

    @Override // com.google.android.play.core.appupdate.AAnYcst
    public final synchronized void ivfTYNl(ib355ar.AAnYcst aAnYcst) {
        this.aXYSYCVY.aXYSYCVY(aAnYcst);
    }

    @Override // com.google.android.play.core.appupdate.AAnYcst
    public final synchronized void osx7Pl0E(ib355ar.AAnYcst aAnYcst) {
        this.aXYSYCVY.eLbhX59K(aAnYcst);
    }

    @Override // com.google.android.play.core.appupdate.AAnYcst
    public final Task zDWsfFRp() {
        return this.eszJ2B0a.zDWsfFRp(this.eLbhX59K.getPackageName());
    }
}
