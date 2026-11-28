package azd8af;

import androidx.lifecycle.RkdvoZ;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements VVpVRy {
    public final androidx.lifecycle.VI3TfJlk njNibPNp;
    public final IDClkQ0 vo5p9AUA;

    public MY3jR(androidx.lifecycle.VI3TfJlk vI3TfJlk, IDClkQ0 iDClkQ0) {
        this.njNibPNp = vI3TfJlk;
        this.vo5p9AUA = iDClkQ0;
    }

    public void eszJ2B0a() {
        IDClkQ0.MY3jR.eszJ2B0a(this.vo5p9AUA, null, 1, null);
    }

    @Override // azd8af.VVpVRy
    public void ivfTYNl() {
        this.njNibPNp.zDWsfFRp(this);
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onDestroy(RkdvoZ rkdvoZ) {
        eszJ2B0a();
    }

    @Override // azd8af.VVpVRy
    public void start() {
        this.njNibPNp.eszJ2B0a(this);
    }
}
