package p072c8;

import android.content.Context;
import androidx.lifecycle.AfGFIA;
import com.paytmbank.contactDiscovery.Bv3FS;
import com.paytmbank.contactDiscovery.O5Z56VT6;
import com.paytmbank.contactDiscovery.contact.communicator.ContactInterface;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class QeEV5ji {
    public static final Boolean aXYSYCVY;
    public static final Boolean eLbhX59K;
    public static final QeEV5ji eszJ2B0a = new QeEV5ji();
    public static final Integer zDWsfFRp;

    static {
        ContactInterface contactInterfaceAXYSYCVY = PxxW8Q1.aXYSYCVY();
        aXYSYCVY = contactInterfaceAXYSYCVY != null ? Boolean.valueOf(contactInterfaceAXYSYCVY.getBooleanFromGTM("pbIsPhoneSyncEnableV2", true)) : null;
        ContactInterface contactInterfaceAXYSYCVY2 = PxxW8Q1.aXYSYCVY();
        eLbhX59K = contactInterfaceAXYSYCVY2 != null ? Boolean.valueOf(contactInterfaceAXYSYCVY2.getBooleanFromGTM("pbIsContactSyncEnableV2", true)) : null;
        ContactInterface contactInterfaceAXYSYCVY3 = PxxW8Q1.aXYSYCVY();
        zDWsfFRp = contactInterfaceAXYSYCVY3 != null ? Integer.valueOf(contactInterfaceAXYSYCVY3.getIntegerFromGTM("pb_mte_comsMigrationEnabled_android", -1)) : null;
    }

    public final Boolean aXYSYCVY() {
        return eLbhX59K;
    }

    public final Boolean eLbhX59K() {
        return aXYSYCVY;
    }

    public final AfGFIA eszJ2B0a(Context context, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Bv3FS.eszJ2B0a.eszJ2B0a(context, i10, i11, O5Z56VT6.eszJ2B0a.zPJpxWz(i12));
    }
}
