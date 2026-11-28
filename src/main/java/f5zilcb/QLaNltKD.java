package f5zilcb;

import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class QLaNltKD extends ZnYtB8l {
    public final Bundle ivfTYNl;
    public final /* synthetic */ RFQ3AA8 osx7Pl0E;
    public final int zDWsfFRp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QLaNltKD(RFQ3AA8 rfq3aa8, int i10, Bundle bundle) {
        super(rfq3aa8, Boolean.TRUE);
        Objects.requireNonNull(rfq3aa8);
        this.osx7Pl0E = rfq3aa8;
        this.zDWsfFRp = i10;
        this.ivfTYNl = bundle;
    }

    @Override // f5zilcb.ZnYtB8l
    public final /* bridge */ /* synthetic */ void eszJ2B0a(Object obj) {
        int i10 = this.zDWsfFRp;
        if (i10 != 0) {
            this.osx7Pl0E.oqgjooY(1, null);
            Bundle bundle = this.ivfTYNl;
            osx7Pl0E(new ConnectionResult(i10, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
        } else {
            if (ivfTYNl()) {
                return;
            }
            this.osx7Pl0E.oqgjooY(1, null);
            osx7Pl0E(new ConnectionResult(8, null));
        }
    }

    public abstract boolean ivfTYNl();

    public abstract void osx7Pl0E(ConnectionResult connectionResult);
}
