package p619u8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import p498q8.W7Cnq5;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Bv3FS implements MY3jR {
    public final ConstraintLayout njNibPNp;
    public final ConstraintLayout vo5p9AUA;

    public Bv3FS(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = constraintLayout2;
    }

    public static Bv3FS eszJ2B0a(View view) {
        int i10 = W7Cnq5.backArrowContainer;
        ConstraintLayout constraintLayout = (ConstraintLayout) AAnYcst.eszJ2B0a(view, i10);
        if (constraintLayout != null) {
            return new Bv3FS((ConstraintLayout) view, constraintLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
