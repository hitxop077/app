package G8;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class EY5bX extends KpPYc30 {
    public View gmzPK;
    public LottieAnimationView zYD7SXW6;

    private void a() {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ekiPo(O0DWnU.card_dot_progress_bar);
        this.zYD7SXW6 = lottieAnimationView;
        catQJwg(lottieAnimationView);
    }

    public final void catQJwg(final LottieAnimationView lottieAnimationView) {
        try {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("Payments-Loader.json");
            lottieAnimationView.setFailureListener(new com.airbnb.lottie.YcaGN() { // from class: G8.ZKBAd
                @Override // com.airbnb.lottie.YcaGN
                public final void onResult(Object obj) {
                    this.njNibPNp.fNlKEW8(lottieAnimationView, (Throwable) obj);
                }
            });
            lottieAnimationView.setRepeatCount(-1);
            lottieAnimationView.playAnimation();
        } catch (Exception unused) {
            k1LND7E1(lottieAnimationView);
        }
    }

    public final View ekiPo(int i10) {
        return this.gmzPK.findViewById(i10);
    }

    public final /* synthetic */ void fNlKEW8(LottieAnimationView lottieAnimationView, Throwable th2) {
        k1LND7E1(lottieAnimationView);
    }

    public final void k1LND7E1(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
            lottieAnimationView.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.gmzPK = layoutInflater.inflate(QLaNltKD.pb_activity_forgot_passcode_loading, viewGroup, false);
        a();
        return this.gmzPK;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        k1LND7E1(this.zYD7SXW6);
        super.onDestroyView();
    }
}
