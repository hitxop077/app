package p166fc;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.view.Window;
import android.view.WindowManager;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR extends Dialog {
    public int njNibPNp;

    public MY3jR(Activity activity) {
        this(activity, 0);
    }

    @Override // android.app.Dialog
    public void show() {
        Window window = getWindow();
        window.setBackgroundDrawableResource(R.color.white);
        window.addFlags(2);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(window.getAttributes());
        int i10 = this.njNibPNp;
        if (i10 > 0) {
            layoutParams.width = i10;
        }
        layoutParams.height = -2;
        layoutParams.dimAmount = 0.7f;
        super.show();
        getWindow().setAttributes(layoutParams);
    }

    public MY3jR(Activity activity, int i10) {
        super(activity, i10);
        this.njNibPNp = 0;
        if (activity != null) {
            this.njNibPNp = LNd998w.f4bPf(activity) * 14;
        }
    }
}
