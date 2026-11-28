package M2;

import android.view.View;
import android.widget.CheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytm.utility.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Bv3FS implements qxqs40.MY3jR {
    public final RoboTextView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final RoboTextView vo5p9AUA;
    public final RoboTextView xINpNt2d;
    public final CheckBox zYD7SXW6;

    public Bv3FS(ConstraintLayout constraintLayout, RoboTextView roboTextView, RoboTextView roboTextView2, CheckBox checkBox, RoboTextView roboTextView3) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = roboTextView;
        this.gmzPK = roboTextView2;
        this.zYD7SXW6 = checkBox;
        this.xINpNt2d = roboTextView3;
    }

    public static Bv3FS eszJ2B0a(View view) {
        int i10 = com.paytm.android.chat.JmXmcSi.btnContinue;
        RoboTextView roboTextView = (RoboTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (roboTextView != null) {
            i10 = com.paytm.android.chat.JmXmcSi.btnNonNow;
            RoboTextView roboTextView2 = (RoboTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (roboTextView2 != null) {
                i10 = com.paytm.android.chat.JmXmcSi.dialogCheckBox;
                CheckBox checkBox = (CheckBox) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (checkBox != null) {
                    i10 = com.paytm.android.chat.JmXmcSi.dialogDescription;
                    RoboTextView roboTextView3 = (RoboTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (roboTextView3 != null) {
                        return new Bv3FS((ConstraintLayout) view, roboTextView, roboTextView2, checkBox, roboTextView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
