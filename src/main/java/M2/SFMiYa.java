package M2;

import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class SFMiYa implements qxqs40.MY3jR {
    public final RelativeLayout njNibPNp;
    public final RelativeLayout vo5p9AUA;

    public SFMiYa(RelativeLayout relativeLayout, RelativeLayout relativeLayout2) {
        this.njNibPNp = relativeLayout;
        this.vo5p9AUA = relativeLayout2;
    }

    public static SFMiYa eszJ2B0a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        RelativeLayout relativeLayout = (RelativeLayout) view;
        return new SFMiYa(relativeLayout, relativeLayout);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.njNibPNp;
    }
}
