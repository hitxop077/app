package q9zeiwup;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.internal.TelemetryData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends ir9vwy.MY3jR implements IInterface {
    public MY3jR(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    public final void mnnFu(TelemetryData telemetryData) {
        Parcel parcelM8rcW6 = m8rcW6();
        ir9vwy.RFQ3AA8.eLbhX59K(parcelM8rcW6, telemetryData);
        ahxwvx7(1, parcelM8rcW6);
    }
}
