package p293jh;

import android.app.Dialog;
import android.content.Context;
import android.view.Window;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.NUIvmoc;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR extends Dialog {
    public final Context njNibPNp;
    public final LottieAnimationView vo5p9AUA;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(Context context) {
        super(context, NUIvmoc.ThemeDialogLoader);
        Intrinsics.checkNotNullParameter(context, "context");
        this.njNibPNp = context;
        Window window = getWindow();
        if (window != null) {
            window.requestFeature(1);
        }
        setContentView(VI3TfJlk.pass_w_custom_dialog_lottie_loader);
        this.vo5p9AUA = (LottieAnimationView) findViewById(U080F.passbook_loader);
    }

    public final void aXYSYCVY() {
        if (this.njNibPNp != null) {
            show();
            LottieAnimationView lottieAnimationView = this.vo5p9AUA;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.setAnimation("Payments-Loader.json");
                lottieAnimationView.loop(true);
                lottieAnimationView.playAnimation();
            }
        }
    }

    public final void eszJ2B0a() {
        if (this.njNibPNp != null) {
            LottieAnimationView lottieAnimationView = this.vo5p9AUA;
            if (lottieAnimationView != null) {
                lottieAnimationView.cancelAnimation();
                lottieAnimationView.setVisibility(8);
            }
            dismiss();
        }
    }
}
