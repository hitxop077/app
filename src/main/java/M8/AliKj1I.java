package M8;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AliKj1I implements qxqs40.MY3jR {
    public final Group gmzPK;
    public final ConstraintLayout njNibPNp;
    public final TextView vo5p9AUA;
    public final Group xINpNt2d;
    public final LottieAnimationView zYD7SXW6;

    public AliKj1I(ConstraintLayout constraintLayout, TextView textView, Group group, LottieAnimationView lottieAnimationView, Group group2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = textView;
        this.gmzPK = group;
        this.zYD7SXW6 = lottieAnimationView;
        this.xINpNt2d = group2;
    }

    @Override // qxqs40.MY3jR
    public final View getRoot() {
        return this.njNibPNp;
    }
}
