package vdo29;

import android.os.Bundle;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class H8UuVVi implements androidx.loader.app.MY3jR.InterfaceC0617MY3jR {
    public final /* synthetic */ SignInHubActivity njNibPNp;

    public /* synthetic */ H8UuVVi(SignInHubActivity signInHubActivity, XR9Xco xR9Xco) {
        this.njNibPNp = signInHubActivity;
    }

    @Override // androidx.loader.app.MY3jR.InterfaceC0617MY3jR
    public final /* bridge */ /* synthetic */ void ax4dV(pefphh2.RFQ3AA8 rfq3aa8, Object obj) {
        SignInHubActivity signInHubActivity = this.njNibPNp;
        signInHubActivity.setResult(signInHubActivity.zYD7SXW6, signInHubActivity.xINpNt2d);
        this.njNibPNp.finish();
    }

    @Override // androidx.loader.app.MY3jR.InterfaceC0617MY3jR
    public final pefphh2.RFQ3AA8 oG3PNj(int i10, Bundle bundle) {
        return new XbU7b(this.njNibPNp, com.google.android.gms.common.api.N1vNRFSd.rjljd6i());
    }

    @Override // androidx.loader.app.MY3jR.InterfaceC0617MY3jR
    public final void pYrsb(pefphh2.RFQ3AA8 rfq3aa8) {
    }
}
