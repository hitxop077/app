package com.paytmbank.commontools.modulesmanager.ui;

import Y7.AXWzg4r;
import Y7.B7egvu;
import Y7.H8UuVVi;
import Y7.ItX6BnZf;
import Y7.JmXmcSi;
import Y7.NUIvmoc;
import Y7.O5Z56VT6;
import Y7.U080F;
import Y7.VVpVRy;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.commontools.V;
import com.paytmbank.commontools.utils.BankModulesInitChecksResponse;
import fc6oya3h.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.activity.PaytmActivity;
import qxqs40.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/paytmbank/commontools/modulesmanager/ui/BankModulesManagerActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "commontools_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankModulesManagerActivity extends PaytmActivity {
    public static BankModulesInitChecksResponse gmzPK;
    public ItX6BnZf njNibPNp;
    public V vo5p9AUA;

    @Override // android.app.Activity
    public final void finish() {
        gmzPK = null;
        super.finish();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(AXWzg4r.activity_bank_manager, (ViewGroup) null, false);
        int i10 = O5Z56VT6.loader;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) AAnYcst.eszJ2B0a(viewInflate, i10);
        if (lottieAnimationView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
        this.njNibPNp = new ItX6BnZf(constraintLayout, lottieAnimationView);
        setContentView(constraintLayout);
        B7egvu.eLbhX59K(this, RFQ3AA8.eLbhX59K(this, NUIvmoc.app_theme_color));
        this.vo5p9AUA = (V) new KpPYc30(this, new U080F()).eszJ2B0a(V.class);
        Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new VVpVRy(this, null), 3, null);
        ItX6BnZf itX6BnZf = this.njNibPNp;
        if (itX6BnZf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itX6BnZf = null;
        }
        LottieAnimationView loader = itX6BnZf.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(0);
        loader.setAnimation(JmXmcSi.payments_loader);
        loader.loop(true);
        loader.playAnimation();
        getOnBackPressedDispatcher().rjljd6i(this, new Y7.Lx1jI());
        V v10 = this.vo5p9AUA;
        if (v10 != null) {
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new H8UuVVi(v10, null), 3, null);
        }
    }
}
