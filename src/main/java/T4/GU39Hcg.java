package T4;

import android.view.View;
import android.view.WindowManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p497q7.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class GU39Hcg {
    public final RFQ3AA8 eszJ2B0a;

    public GU39Hcg(RFQ3AA8 baseCommunicator) {
        Intrinsics.checkNotNullParameter(baseCommunicator, "baseCommunicator");
        this.eszJ2B0a = baseCommunicator;
    }

    public static final void eLbhX59K(JmXmcSi jmXmcSi, boolean z10, GU39Hcg gU39Hcg, View view) {
        jmXmcSi.dismiss();
        if (z10) {
            gU39Hcg.aXYSYCVY();
        }
    }

    public final void aXYSYCVY() {
        try {
            ypmo8tp.AAnYcst.oyaOvpOs(this.eszJ2B0a.rJCQt16());
            System.exit(0);
        } catch (Exception e10) {
            this.eszJ2B0a.rJCQt16().finishAndRemoveTask();
            e10.getMessage();
        }
    }

    public final JmXmcSi eszJ2B0a(String title, String message, String positiveCTA, Function0 cloneAppDialogShown) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(positiveCTA, "positiveCTA");
        Intrinsics.checkNotNullParameter(cloneAppDialogShown, "cloneAppDialogShown");
        final JmXmcSi jmXmcSi = new JmXmcSi(this.eszJ2B0a.rJCQt16());
        jmXmcSi.setTitle(title);
        jmXmcSi.zDWsfFRp(message);
        jmXmcSi.setCancelable(false);
        jmXmcSi.setCanceledOnTouchOutside(false);
        final boolean z10 = true;
        jmXmcSi.eLbhX59K(-1, positiveCTA, new View.OnClickListener() { // from class: T4.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GU39Hcg.eLbhX59K(jmXmcSi, z10, this, view);
            }
        });
        if (!this.eszJ2B0a.rJCQt16().isFinishing()) {
            try {
                jmXmcSi.show();
                cloneAppDialogShown.invoke();
                return jmXmcSi;
            } catch (WindowManager.BadTokenException e10) {
                e10.getMessage();
            }
        }
        return jmXmcSi;
    }
}
