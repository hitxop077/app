package p426nq;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import java.lang.ref.WeakReference;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class MY3jR {
    public String aXYSYCVY;
    public String eLbhX59K;
    public Dialog eszJ2B0a;
    public WeakReference ivfTYNl;
    public final WeakReference zDWsfFRp;
    public boolean osx7Pl0E = false;
    public boolean dUI84 = false;

    public MY3jR(Context context) {
        this.zDWsfFRp = new WeakReference(context);
    }

    public void aXYSYCVY() {
        Context context;
        Dialog dialog = this.eszJ2B0a;
        if ((dialog == null || !dialog.isShowing()) && (context = (Context) this.zDWsfFRp.get()) != null) {
            Dialog dialog2 = new Dialog(context);
            this.eszJ2B0a = dialog2;
            dialog2.requestWindowFeature(1);
            this.eszJ2B0a.setContentView(R.layout.new_wallet_loader_dialog);
            if (!TextUtils.isEmpty(this.aXYSYCVY)) {
                ((TextView) this.eszJ2B0a.findViewById(R.id.tv_title)).setText(this.aXYSYCVY);
            }
            if (this.eLbhX59K != null) {
                ((TextView) this.eszJ2B0a.findViewById(R.id.tv_subtitle)).setText(this.eLbhX59K);
            }
            View viewFindViewById = this.eszJ2B0a.findViewById(R.id.lyt_wallet_loader);
            this.ivfTYNl = new WeakReference(viewFindViewById);
            if (viewFindViewById != null && viewFindViewById.findViewById(R.id.wallet_loader) != null) {
                net.one97.paytm.common.widgets.MY3jR.eszJ2B0a((LottieAnimationView) viewFindViewById.findViewById(R.id.wallet_loader));
            }
            this.eszJ2B0a.setCancelable(this.osx7Pl0E);
            this.eszJ2B0a.setCanceledOnTouchOutside(this.dUI84);
            try {
                if (((Activity) context).isFinishing()) {
                    return;
                }
                this.eszJ2B0a.show();
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    public void eszJ2B0a() {
        Dialog dialog;
        View view = (View) this.ivfTYNl.get();
        if (view == null || (dialog = this.eszJ2B0a) == null || !dialog.isShowing()) {
            return;
        }
        if (view.findViewById(R.id.wallet_loader) != null) {
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY((LottieAnimationView) view.findViewById(R.id.wallet_loader));
        }
        this.eszJ2B0a.dismiss();
    }
}
