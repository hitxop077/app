package net.one97.paytm.utils;

import android.app.Dialog;
import android.content.Context;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class B7egvu extends Dialog {
    public Context njNibPNp;
    public LottieAnimationView vo5p9AUA;

    public B7egvu(Context context) {
        super(context, R.style.ThemeDialogLoader);
        this.njNibPNp = context;
        getWindow().requestFeature(1);
        setContentView(R.layout.wallet_custom_dialog_lottie_loader);
        this.vo5p9AUA = (LottieAnimationView) findViewById(R.id.wallet_loader);
        eszJ2B0a();
    }

    public void eszJ2B0a() {
        if (this.njNibPNp != null) {
            net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(this.vo5p9AUA);
        }
    }
}
