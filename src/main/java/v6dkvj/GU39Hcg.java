package v6dkvj;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg extends ir9vwy.MY3jR implements IInterface {
    public GU39Hcg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
    }

    public final void aJzbOa5L(jcwfs78.W7Cnq5 w7Cnq5, JQAVH jqavh) {
        Parcel parcelM8rcW6 = m8rcW6();
        ir9vwy.RFQ3AA8.zDWsfFRp(parcelM8rcW6, w7Cnq5);
        ir9vwy.RFQ3AA8.zDWsfFRp(parcelM8rcW6, jqavh);
        jcL6PiUV(6, parcelM8rcW6);
    }

    public final void mbqfW(W7Cnq5 w7Cnq5, ApiFeatureRequest apiFeatureRequest, JQAVH jqavh) {
        Parcel parcelM8rcW6 = m8rcW6();
        ir9vwy.RFQ3AA8.zDWsfFRp(parcelM8rcW6, w7Cnq5);
        ir9vwy.RFQ3AA8.eLbhX59K(parcelM8rcW6, apiFeatureRequest);
        ir9vwy.RFQ3AA8.zDWsfFRp(parcelM8rcW6, jqavh);
        jcL6PiUV(2, parcelM8rcW6);
    }

    public final void mnnFu(W7Cnq5 w7Cnq5, ApiFeatureRequest apiFeatureRequest) {
        Parcel parcelM8rcW6 = m8rcW6();
        ir9vwy.RFQ3AA8.zDWsfFRp(parcelM8rcW6, w7Cnq5);
        ir9vwy.RFQ3AA8.eLbhX59K(parcelM8rcW6, apiFeatureRequest);
        jcL6PiUV(1, parcelM8rcW6);
    }
}
