package com.paytmbank.bankmt;

import Tm.Ulw.WLAGPlVMjw;
import android.app.Activity;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class PUGL0nwi implements androidx.lifecycle.N1vNRFSd {
    public float gmzPK;
    public final WeakReference njNibPNp;
    public final androidx.lifecycle.AfGFIA vo5p9AUA;
    public final androidx.lifecycle.RNKsLmd zYD7SXW6;

    public static final void eLbhX59K(PUGL0nwi pUGL0nwi, float f10) {
        pUGL0nwi.aXYSYCVY(f10);
    }

    public final void aXYSYCVY(float f10) {
        Activity activity = (Activity) this.njNibPNp.get();
        if (activity != null) {
            try {
                WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
                attributes.screenBrightness = f10;
                activity.getWindow().setAttributes(attributes);
            } catch (Exception unused) {
            }
        }
    }

    public final void eszJ2B0a() {
        aXYSYCVY(this.gmzPK);
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onDestroy(androidx.lifecycle.RkdvoZ owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onDestroy(owner);
        this.vo5p9AUA.removeObserver(this.zYD7SXW6);
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onPause(androidx.lifecycle.RkdvoZ owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPause(owner);
        eszJ2B0a();
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onResume(androidx.lifecycle.RkdvoZ owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onResume(owner);
        zDWsfFRp();
    }

    public final void osx7Pl0E(float f10) {
        this.gmzPK = f10;
    }

    public final void zDWsfFRp() {
        aXYSYCVY(this.gmzPK);
    }

    public PUGL0nwi(WeakReference activity, androidx.lifecycle.AfGFIA afGFIA) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(afGFIA, WLAGPlVMjw.CBNRfQraHj);
        this.njNibPNp = activity;
        this.vo5p9AUA = afGFIA;
        this.gmzPK = 0.2f;
        androidx.lifecycle.RNKsLmd rNKsLmd = new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.bankmt.Pjwub
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                PUGL0nwi.eLbhX59K(this.njNibPNp, ((Float) obj).floatValue());
            }
        };
        this.zYD7SXW6 = rNKsLmd;
        afGFIA.observeForever(rNKsLmd);
    }
}
