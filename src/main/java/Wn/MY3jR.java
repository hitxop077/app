package Wn;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.model.ZKBAd;
import net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor;
import net.one97.paytm.upi.common.util.VI3TfJlk;
import net.one97.paytm.upi.onboarding.profile.view.UpiSetMPINActivity;
import net.one97.paytm.upi.onboarding.profile.view.UpiStartMpinActivity;
import net.one97.paytm.upi.onboarding.registration.view.UPISettingsActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements Wj.AAnYcst {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: renamed from: Wn.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C0224MY3jR implements VI3TfJlk.MY3jR {
        public final /* synthetic */ Function1 eszJ2B0a;

        public C0224MY3jR(Function1 function1) {
            this.eszJ2B0a = function1;
        }

        @Override // net.one97.paytm.upi.common.util.VI3TfJlk.MY3jR
        public void eszJ2B0a(ZKBAd pQRData) {
            Intrinsics.checkNotNullParameter(pQRData, "pQRData");
            this.eszJ2B0a.invoke(pQRData);
        }
    }

    @Override // Wj.AAnYcst
    public Intent aXYSYCVY(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Intent(context, (Class<?>) UpiStartMpinActivity.class);
    }

    @Override // Wj.AAnYcst
    public void dUI84(Activity context, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Function1 qrCodeData) {
        String strIvfTYNl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qrCodeData, "qrCodeData");
        VI3TfJlk vI3TfJlkAXYSYCVY = VI3TfJlk.eLbhX59K.aXYSYCVY(context);
        if (aAnYcst == null || (strIvfTYNl = aAnYcst.ivfTYNl()) == null) {
            strIvfTYNl = "";
        }
        vI3TfJlkAXYSYCVY.yxejkub(strIvfTYNl, new C0224MY3jR(qrCodeData));
    }

    @Override // Wj.AAnYcst
    public Intent eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Intent(context, (Class<?>) UpiSetMPINActivity.class);
    }

    @Override // Wj.AAnYcst
    public void eszJ2B0a() {
        UpiPluginUPILiteInteractor.eszJ2B0a.vZ7b2();
    }

    @Override // Wj.AAnYcst
    public void ivfTYNl(Activity context, String accRefId, int i10, boolean z10, boolean z11, String screenName, String flowName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        UpiSetMPINActivity.Companion.zDWsfFRp(UpiSetMPINActivity.INSTANCE, context, accRefId, i10, z10, z11, screenName, flowName, false, 128, null);
    }

    @Override // Wj.AAnYcst
    public boolean oZ7qYn(Context context, String accRef, String arpc) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accRef, "accRef");
        Intrinsics.checkNotNullParameter(arpc, "arpc");
        return UpiPluginUPILiteInteractor.eszJ2B0a.rJZoEBN(context, accRef, arpc);
    }

    @Override // Wj.AAnYcst
    public void osx7Pl0E(String totalBal, String availableBal, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(totalBal, "totalBal");
        Intrinsics.checkNotNullParameter(availableBal, "availableBal");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Fragment fragmentIQPti = fragmentManager.iQPti("AccountBalanceBreakupSheet");
        if (fragmentIQPti != null) {
            if (fragmentIQPti instanceof net.one97.paytm.upi.onboarding.profile.view.AAnYcst) {
                ((net.one97.paytm.upi.onboarding.profile.view.AAnYcst) fragmentIQPti).dismiss();
            }
        } else {
            net.one97.paytm.upi.onboarding.profile.view.AAnYcst aAnYcst = new net.one97.paytm.upi.onboarding.profile.view.AAnYcst();
            aAnYcst.dxmdhl6(availableBal);
            aAnYcst.oXxpXY(totalBal);
            aAnYcst.show(fragmentManager, "AccountBalanceBreakupSheet");
        }
    }

    @Override // Wj.AAnYcst
    public Intent zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Intent(context, (Class<?>) UPISettingsActivity.class);
    }
}
