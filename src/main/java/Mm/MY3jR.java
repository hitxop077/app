package Mm;

import Ac.HicDZW;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scannpay.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final String aXYSYCVY = MY3jR.class.getSimpleName();

    public final void aXYSYCVY(FragmentActivity activity, Bundle bundle, boolean z10, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        eszJ2B0a(bundle, supportFragmentManager, z10, str);
    }

    public final void eszJ2B0a(Bundle bundle, FragmentManager fragmentManager, boolean z10, String str) {
        try {
            bundle.toString();
            Uri uri = Uri.parse(bundle.getString("deeplink"));
            boolean z11 = bundle.getBoolean("isGalleryScan");
            boolean z12 = bundle.getBoolean("isProsperityQR");
            long j10 = bundle.getLong("scanTime", 0L);
            long j11 = bundle.getLong("scanSessionTime");
            fragmentManager.rtsRj().n84TFkA9(R.id.scan_only_frag_container_ll, Ec.MY3jR.eszJ2B0a().getNewEASFragmentInstance(uri, Boolean.valueOf(z11), Boolean.valueOf(bundle.getBoolean("isMidScan")), Long.valueOf(j11), Long.valueOf(j10), Boolean.valueOf(z12), "FRAGMENT", Boolean.valueOf(z10), str), "EAS").oZ7qYn(null).qLLw0g();
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
        }
    }
}
