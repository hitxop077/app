package t1e0723;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w extends MY3jR implements IInterface {
    public LNd998w(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService");
    }

    public final void jcL6PiUV(RFQ3AA8 rfq3aa8, GetPhoneNumberHintIntentRequest getPhoneNumberHintIntentRequest, String str) {
        Parcel parcelM8rcW6 = m8rcW6();
        SFMiYa.zDWsfFRp(parcelM8rcW6, rfq3aa8);
        SFMiYa.eLbhX59K(parcelM8rcW6, getPhoneNumberHintIntentRequest);
        parcelM8rcW6.writeString(str);
        ouycaSm(4, parcelM8rcW6);
    }
}
