package cyb88c;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.insets.ProtectionLayout;
import com.google.common.collect.UhFXwfhx;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR {
    public ProtectionLayout aXYSYCVY;
    public szvhyr.MY3jR eLbhX59K;
    public FrameLayout eszJ2B0a;
    public szvhyr.MY3jR zDWsfFRp;

    public MY3jR(Activity activity, int i10) {
        this.eLbhX59K = new szvhyr.MY3jR(2, i10);
        this.zDWsfFRp = new szvhyr.MY3jR(8, i10);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.eszJ2B0a = frameLayout;
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ProtectionLayout protectionLayout = new ProtectionLayout(activity, UhFXwfhx.of(this.eLbhX59K, this.zDWsfFRp));
        this.aXYSYCVY = protectionLayout;
        this.eszJ2B0a.addView(protectionLayout);
        this.aXYSYCVY.setVisibility(0);
    }

    public FrameLayout aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public void eLbhX59K(int i10) {
        this.zDWsfFRp.mTWLV(i10);
    }

    public void eszJ2B0a(View view) {
        this.aXYSYCVY.addView(view);
    }

    public void zDWsfFRp(int i10) {
        this.eLbhX59K.mTWLV(i10);
    }
}
