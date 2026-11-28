package t1e0723;

import android.app.PendingIntent;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst extends JQAVH implements RFQ3AA8 {
    public AAnYcst() {
        super("com.google.android.gms.auth.api.identity.internal.IGetPhoneNumberHintIntentCallback");
    }

    @Override // t1e0723.JQAVH
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        Status status = (Status) SFMiYa.eszJ2B0a(parcel, Status.CREATOR);
        PendingIntent pendingIntent = (PendingIntent) SFMiYa.eszJ2B0a(parcel, PendingIntent.CREATOR);
        SFMiYa.aXYSYCVY(parcel);
        u4hrVG5i(status, pendingIntent);
        return true;
    }
}
