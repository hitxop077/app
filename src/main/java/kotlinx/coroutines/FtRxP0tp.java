package kotlinx.coroutines;

import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class FtRxP0tp implements HUwff {
    public final boolean njNibPNp;

    public FtRxP0tp(boolean z10) {
        this.njNibPNp = z10;
    }

    @Override // kotlinx.coroutines.HUwff
    public XaeRKn aXYSYCVY() {
        return null;
    }

    @Override // kotlinx.coroutines.HUwff
    public boolean isActive() {
        return this.njNibPNp;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Empty{");
        sb2.append(isActive() ? "Active" : SDKConstants.GA_KEY_NEW);
        sb2.append('}');
        return sb2.toString();
    }
}
