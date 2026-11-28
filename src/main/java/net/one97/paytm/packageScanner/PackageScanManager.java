package net.one97.paytm.packageScanner;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.utils.PGzD6265;
import p497q7.LNd998w;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class PackageScanManager {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final int osx7Pl0E = 8;
    public PackageInstallReceiver aXYSYCVY;
    public final Context eszJ2B0a;
    public final ExecutorService eLbhX59K = Executors.newSingleThreadExecutor();
    public final String zDWsfFRp = SFMiYa.KEY_PACKAGE;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lnet/one97/paytm/packageScanner/PackageScanManager$PackageInstallReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "(Lnet/one97/paytm/packageScanner/PackageScanManager;)V", "onReceive", "", "context", "Landroid/content/Context;", SDKConstants.PUSH_FROM_INTENT, "Landroid/content/Intent;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class PackageInstallReceiver extends BroadcastReceiver {
        public PackageInstallReceiver() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent != null ? intent.getAction() : null;
            if (action != null) {
                switch (action.hashCode()) {
                    case -1306353155:
                        if (!action.equals("android.intent.action.INSTALL_PACKAGE")) {
                        }
                        Objects.toString(intent.getData());
                        PackageScanManager.this.aXYSYCVY(context, true);
                        break;
                    case 525384130:
                        if (!action.equals("android.intent.action.PACKAGE_REMOVED")) {
                        }
                        Objects.toString(intent.getData());
                        PackageScanManager.this.aXYSYCVY(context, false);
                        break;
                    case 1544582882:
                        if (!action.equals("android.intent.action.PACKAGE_ADDED")) {
                        }
                        Objects.toString(intent.getData());
                        PackageScanManager.this.aXYSYCVY(context, true);
                        break;
                    case 1580442797:
                        if (!action.equals("android.intent.action.PACKAGE_FULLY_REMOVED")) {
                        }
                        Objects.toString(intent.getData());
                        PackageScanManager.this.aXYSYCVY(context, false);
                        break;
                }
            }
        }
    }

    public PackageScanManager(Context context) {
        this.eszJ2B0a = context;
    }

    public final void aXYSYCVY(Context context, boolean z10) {
        boolean zMTWLV = PGzD6265.mTWLV(context);
        if (!GTMLoader.pGHyP().mK94T("should_scan_for_fraud_apps", false) || zMTWLV || context == null || !LNd998w.iQPti(context)) {
            return;
        }
        this.eLbhX59K.execute(new PackageScanRunnable(context, z10));
    }

    public final void eLbhX59K() {
        this.aXYSYCVY = new PackageInstallReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addDataScheme(this.zDWsfFRp);
        intentFilter.addAction("android.intent.action.INSTALL_PACKAGE");
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_FULLY_REMOVED");
        if (Build.VERSION.SDK_INT >= 26) {
            Context context = this.eszJ2B0a;
            if (context != null) {
                context.registerReceiver(this.aXYSYCVY, intentFilter, AddMoneyConstants.PERMISSION_STRING_COMMON_RECEIVER, null, 4);
                return;
            }
            return;
        }
        Context context2 = this.eszJ2B0a;
        if (context2 != null) {
            context2.registerReceiver(this.aXYSYCVY, intentFilter, AddMoneyConstants.PERMISSION_STRING_COMMON_RECEIVER, null);
        }
    }

    public final void eszJ2B0a() {
        this.eLbhX59K.shutdown();
        try {
            if (this.eLbhX59K.awaitTermination(200L, TimeUnit.MILLISECONDS)) {
                return;
            }
            this.eLbhX59K.shutdownNow();
        } catch (InterruptedException unused) {
            this.eLbhX59K.shutdownNow();
        }
    }

    public final void zDWsfFRp() {
        PackageInstallReceiver packageInstallReceiver;
        Context context = this.eszJ2B0a;
        if (context == null || (packageInstallReceiver = this.aXYSYCVY) == null) {
            return;
        }
        context.unregisterReceiver(packageInstallReceiver);
        this.aXYSYCVY = null;
    }
}
