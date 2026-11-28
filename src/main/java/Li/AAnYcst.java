package Li;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst implements qxqs40.MY3jR {
    public final ConstraintLayout njNibPNp;
    public final ConstraintLayout vo5p9AUA;

    public AAnYcst(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = constraintLayout2;
    }

    public static AAnYcst eszJ2B0a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        return new AAnYcst(constraintLayout, constraintLayout);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
