package Jm;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.fastscan.AXWzg4r;
import net.one97.paytm.scanner.fastscan.scannerx.W7Cnq5;
import net.one97.paytm.scanner.fastscan.scanosaur.LNd998w;
import net.one97.paytm.scanner.utils.H8UuVVi;
import net.one97.paytm.scanner.utils.O5Z56VT6;
import p497q7.SFMiYa;
import p549s.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final AXWzg4r eszJ2B0a(boolean z10, boolean z11, boolean z12, boolean z13, String str, Boolean bool, Boolean bool2, Boolean bool3, int i10) {
        Boolean bool4 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool3, bool4)) {
            O5Z56VT6.eszJ2B0a.osx7Pl0E();
        }
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        AXWzg4r aXWzg4rZPJpxWz = o5z56vt6.zPJpxWz();
        if (aXWzg4rZPJpxWz == null) {
            aXWzg4rZPJpxWz = H8UuVVi.aXYSYCVY() ? new W7Cnq5() : new LNd998w();
            aXWzg4rZPJpxWz.hashCode();
            GU39Hcg.aXYSYCVY().zDWsfFRp("FastScanFragmentFactory:Fragment Object: Creating New:" + aXWzg4rZPJpxWz.isAdded());
            if (!Intrinsics.areEqual(bool3, bool4)) {
                o5z56vt6.rJCQt16(aXWzg4rZPJpxWz);
            }
        } else {
            GU39Hcg.aXYSYCVY().zDWsfFRp("FastScanFragmentFactory:Fragment Object: Using Cached: " + aXWzg4rZPJpxWz.isAdded());
            aXWzg4rZPJpxWz.hashCode();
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
        bundle.putBoolean("isFromMiddleScan", z12);
        bundle.putBoolean("imei_validate", z13);
        aXWzg4rZPJpxWz.setArguments(bundle);
        return aXWzg4rZPJpxWz;
    }
}
