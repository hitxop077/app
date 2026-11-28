package v1rhqhyl;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import androidx.work.H8UuVVi;
import androidx.work.impl.utils.AXWzg4r;
import androidx.work.impl.utils.NUIvmoc;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW extends W7Cnq5 {
    public final MY3jR dUI84;
    public final ConnectivityManager osx7Pl0E;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ConnectivityManager.NetworkCallback {
        public MY3jR() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities capabilities) {
            Intrinsics.checkNotNullParameter(network, "network");
            Intrinsics.checkNotNullParameter(capabilities, "capabilities");
            H8UuVVi.ivfTYNl().eszJ2B0a(JQAVH.eszJ2B0a, "Network capabilities changed: " + capabilities);
            HicDZW hicDZW = HicDZW.this;
            hicDZW.dUI84(Build.VERSION.SDK_INT >= 28 ? JQAVH.zDWsfFRp(capabilities) : JQAVH.eLbhX59K(hicDZW.osx7Pl0E));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            H8UuVVi.ivfTYNl().eszJ2B0a(JQAVH.eszJ2B0a, "Network connection lost");
            HicDZW hicDZW = HicDZW.this;
            hicDZW.dUI84(JQAVH.eLbhX59K(hicDZW.osx7Pl0E));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HicDZW(Context context, k5en3m.AAnYcst taskExecutor) {
        super(context, taskExecutor);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        Object systemService = zDWsfFRp().getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.osx7Pl0E = (ConnectivityManager) systemService;
        this.dUI84 = new MY3jR();
    }

    @Override // v1rhqhyl.W7Cnq5
    public void oZ7qYn() {
        try {
            H8UuVVi.ivfTYNl().eszJ2B0a(JQAVH.eszJ2B0a, "Registering network callback");
            AXWzg4r.eszJ2B0a(this.osx7Pl0E, this.dUI84);
        } catch (IllegalArgumentException e10) {
            H8UuVVi.ivfTYNl().zDWsfFRp(JQAVH.eszJ2B0a, "Received exception while registering network callback", e10);
        } catch (SecurityException e11) {
            H8UuVVi.ivfTYNl().zDWsfFRp(JQAVH.eszJ2B0a, "Received exception while registering network callback", e11);
        }
    }

    @Override // v1rhqhyl.W7Cnq5
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public androidx.work.impl.constraints.N1vNRFSd ivfTYNl() {
        return JQAVH.eLbhX59K(this.osx7Pl0E);
    }

    @Override // v1rhqhyl.W7Cnq5
    public void rjljd6i() {
        try {
            H8UuVVi.ivfTYNl().eszJ2B0a(JQAVH.eszJ2B0a, "Unregistering network callback");
            NUIvmoc.eLbhX59K(this.osx7Pl0E, this.dUI84);
        } catch (IllegalArgumentException e10) {
            H8UuVVi.ivfTYNl().zDWsfFRp(JQAVH.eszJ2B0a, "Received exception while unregistering network callback", e10);
        } catch (SecurityException e11) {
            H8UuVVi.ivfTYNl().zDWsfFRp(JQAVH.eszJ2B0a, "Received exception while unregistering network callback", e11);
        }
    }
}
