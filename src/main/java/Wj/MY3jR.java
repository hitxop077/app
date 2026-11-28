package Wj;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentManager;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.setmpin.view.UpiPluginSetMPINDebitCardActivity;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class MY3jR implements AAnYcst {
    @Override // Wj.AAnYcst
    public Intent aXYSYCVY(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // Wj.AAnYcst
    public void dUI84(Activity context, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Function1 qrCodeData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qrCodeData, "qrCodeData");
    }

    @Override // Wj.AAnYcst
    public Intent eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Intent(context, (Class<?>) UpiPluginSetMPINDebitCardActivity.class);
    }

    @Override // Wj.AAnYcst
    public void ivfTYNl(Activity context, String accRefId, int i10, boolean z10, boolean z11, String screenName, String flowName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
    }

    @Override // Wj.AAnYcst
    public void osx7Pl0E(String totalBal, String availableBal, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(totalBal, "totalBal");
        Intrinsics.checkNotNullParameter(availableBal, "availableBal");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
    }

    @Override // Wj.AAnYcst
    public Intent zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // Wj.AAnYcst
    public boolean oZ7qYn(Context context, String accRef, String arpc) {
        Intrinsics.checkNotNullParameter(context, pJAFbdR.oXQE);
        Intrinsics.checkNotNullParameter(accRef, "accRef");
        Intrinsics.checkNotNullParameter(arpc, "arpc");
        return false;
    }

    @Override // Wj.AAnYcst
    public void eszJ2B0a() {
    }
}
