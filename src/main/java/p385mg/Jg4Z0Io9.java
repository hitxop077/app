package p385mg;

import android.view.View;
import android.widget.LinearLayout;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class Jg4Z0Io9 implements MY3jR {
    public final LinearLayout njNibPNp;

    public Jg4Z0Io9(LinearLayout linearLayout) {
        this.njNibPNp = linearLayout;
    }

    public static Jg4Z0Io9 eszJ2B0a(View view) {
        if (view != null) {
            return new Jg4Z0Io9((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.njNibPNp;
    }
}
