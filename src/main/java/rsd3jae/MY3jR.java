package rsd3jae;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import easypay.manager.Constants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public final View aXYSYCVY;
    public final int eLbhX59K;
    public final TimeInterpolator eszJ2B0a;
    public final int ivfTYNl;
    public androidx.activity.AAnYcst osx7Pl0E;
    public final int zDWsfFRp;

    public MY3jR(View view) {
        this.aXYSYCVY = view;
        Context context = view.getContext();
        this.eszJ2B0a = JQAVH.dUI84(context, g13xi.RFQ3AA8.motionEasingStandardDecelerateInterpolator, t3ijkgqf.MY3jR.eszJ2B0a(0.0f, 0.0f, 0.0f, 1.0f));
        this.eLbhX59K = JQAVH.osx7Pl0E(context, g13xi.RFQ3AA8.motionDurationMedium2, 300);
        this.zDWsfFRp = JQAVH.osx7Pl0E(context, g13xi.RFQ3AA8.motionDurationShort3, Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN);
        this.ivfTYNl = JQAVH.osx7Pl0E(context, g13xi.RFQ3AA8.motionDurationShort2, 100);
    }

    public androidx.activity.AAnYcst aXYSYCVY() {
        androidx.activity.AAnYcst aAnYcst = this.osx7Pl0E;
        this.osx7Pl0E = null;
        return aAnYcst;
    }

    public androidx.activity.AAnYcst eLbhX59K() {
        androidx.activity.AAnYcst aAnYcst = this.osx7Pl0E;
        this.osx7Pl0E = null;
        return aAnYcst;
    }

    public float eszJ2B0a(float f10) {
        return this.eszJ2B0a.getInterpolation(f10);
    }

    public androidx.activity.AAnYcst ivfTYNl(androidx.activity.AAnYcst aAnYcst) {
        androidx.activity.AAnYcst aAnYcst2 = this.osx7Pl0E;
        this.osx7Pl0E = aAnYcst;
        return aAnYcst2;
    }

    public void zDWsfFRp(androidx.activity.AAnYcst aAnYcst) {
        this.osx7Pl0E = aAnYcst;
    }
}
