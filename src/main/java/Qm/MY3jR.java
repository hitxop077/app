package Qm;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.utils.H8UuVVi;
import net.one97.paytm.scanner.utils.O5Z56VT6;
import net.one97.paytm.scannerV2.fastscan.LNd998w;
import net.one97.paytm.scannerV2.fastscan.scannerx.GU39Hcg;
import net.one97.paytm.scannerV2.fastscan.scanosaur.N1vNRFSd;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final LNd998w eszJ2B0a(boolean z10, boolean z11, boolean z12, boolean z13, String str, Boolean bool, Boolean bool2, Boolean bool3, int i10, String str2) {
        Boolean bool4 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool3, bool4)) {
            O5Z56VT6.eszJ2B0a.osx7Pl0E();
        }
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        LNd998w lNd998wRjljd6i = o5z56vt6.rjljd6i();
        if (lNd998wRjljd6i == null) {
            lNd998wRjljd6i = H8UuVVi.aXYSYCVY() ? new GU39Hcg() : new N1vNRFSd();
            lNd998wRjljd6i.hashCode();
            p549s.GU39Hcg.aXYSYCVY().zDWsfFRp("FastScanFragmentFactory:Fragment Object: Creating New:" + lNd998wRjljd6i.isAdded());
            if (!Intrinsics.areEqual(bool3, bool4)) {
                o5z56vt6.mTWLV(lNd998wRjljd6i);
            }
        } else {
            p549s.GU39Hcg.aXYSYCVY().zDWsfFRp("FastScanFragmentFactory:Fragment Object: Using Cached: " + lNd998wRjljd6i.isAdded());
            lNd998wRjljd6i.hashCode();
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("scan_only", z10);
        bundle.putBoolean(SFMiYa.KEY_IS_READ_TEXT, z11);
        if (bool3 != null) {
            bundle.putBoolean("is_from_H5", bool3.booleanValue());
        }
        bundle.putInt("scannerType", i10);
        if (bool2 != null) {
            bundle.putBoolean("is_from_login", bool2.booleanValue());
        }
        if (bool != null) {
            bundle.putBoolean("isShowInvoke", bool.booleanValue());
        }
        if (str != null) {
            bundle.putString("qrCodeId", str);
        }
        if (str2 != null) {
            bundle.putString("source", str2);
        }
        bundle.putBoolean("isFromMiddleScan", z12);
        bundle.putBoolean("imei_validate", z13);
        lNd998wRjljd6i.setArguments(bundle);
        return lNd998wRjljd6i;
    }
}
