package f5zilcb;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class TPlO3 extends QLaNltKD {
    public final /* synthetic */ RFQ3AA8 dUI84;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TPlO3(RFQ3AA8 rfq3aa8, int i10, Bundle bundle) {
        super(rfq3aa8, i10, bundle);
        Objects.requireNonNull(rfq3aa8);
        this.dUI84 = rfq3aa8;
    }

    @Override // f5zilcb.QLaNltKD
    public final boolean ivfTYNl() {
        this.dUI84.sRtu3PUY.eszJ2B0a(ConnectionResult.fdmP9GD);
        return true;
    }

    @Override // f5zilcb.QLaNltKD
    public final void osx7Pl0E(ConnectionResult connectionResult) {
        RFQ3AA8 rfq3aa8 = this.dUI84;
        if (rfq3aa8.eImdmIyv() && rfq3aa8.pXVfQS()) {
            rfq3aa8.dhljW(16);
        } else {
            rfq3aa8.sRtu3PUY.eszJ2B0a(connectionResult);
            rfq3aa8.sVizei(connectionResult);
        }
    }
}
