package Pf;

import X9.JQAVH;
import android.app.Application;
import net.one97.paytm.moneytransfer.toself.viewmodel.ToSelfViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XbU7b implements X9.N1vNRFSd {
    public final JQAVH aXYSYCVY;

    public XbU7b(JQAVH jqavh) {
        this.aXYSYCVY = jqavh;
    }

    public static ToSelfViewModel eLbhX59K(Application application) {
        return new ToSelfViewModel(application);
    }

    public static XbU7b eszJ2B0a(JQAVH jqavh) {
        return new XbU7b(jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ToSelfViewModel get() {
        return eLbhX59K((Application) this.aXYSYCVY.get());
    }
}
