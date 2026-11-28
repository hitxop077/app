package net.one97.paytm.packageScanner.view;

import Gg.Bv3FS;
import aedbszp.MY3jR;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.packageScanner.PackageScanManager;
import net.one97.paytm.packageScanner.view.SecurityAlertActivity;
import p563se.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003R\u001f\u0010\u001a\u001a\u00060\u0015R\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001d\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0016\u0010\u001c¨\u0006!"}, d2 = {"Lnet/one97/paytm/packageScanner/view/SecurityAlertActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "onNewIntent", "(Landroid/content/Intent;)V", "onDestroy", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "onBackPressed", "vo5p9AUA", "Lnet/one97/paytm/packageScanner/view/SecurityAlertActivity$DangerousAppRemovedReceiver;", "njNibPNp", "Lkotlin/Lazy;", "ldrPnFf5", "()Lnet/one97/paytm/packageScanner/view/SecurityAlertActivity$DangerousAppRemovedReceiver;", "dangerousAppRemovedReceiver", "Lnet/one97/paytm/packageScanner/PackageScanManager;", "()Lnet/one97/paytm/packageScanner/PackageScanManager;", "packageScanner", "gmzPK", "MY3jR", "DangerousAppRemovedReceiver", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SecurityAlertActivity extends PaytmActivity {
    public static final int zYD7SXW6 = 8;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy dangerousAppRemovedReceiver = LazyKt.lazy(new Function0() { // from class: Gg.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SecurityAlertActivity.nimiGA(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy packageScanner = LazyKt.lazy(new Function0() { // from class: Gg.XbU7b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SecurityAlertActivity.gmzPK(this.njNibPNp);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lnet/one97/paytm/packageScanner/view/SecurityAlertActivity$DangerousAppRemovedReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "(Lnet/one97/paytm/packageScanner/view/SecurityAlertActivity;)V", "onReceive", "", "context", "Landroid/content/Context;", SDKConstants.PUSH_FROM_INTENT, "Landroid/content/Intent;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class DangerousAppRemovedReceiver extends BroadcastReceiver {
        public DangerousAppRemovedReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            SecurityAlertActivity.this.finish();
        }
    }

    public static final PackageScanManager gmzPK(SecurityAlertActivity securityAlertActivity) {
        return new PackageScanManager(securityAlertActivity);
    }

    public static final DangerousAppRemovedReceiver nimiGA(SecurityAlertActivity securityAlertActivity) {
        return securityAlertActivity.new DangerousAppRemovedReceiver();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(W7Cnq5.osx7Pl0E(newBase));
    }

    public final DangerousAppRemovedReceiver ldrPnFf5() {
        return (DangerousAppRemovedReceiver) this.dangerousAppRemovedReceiver.getValue();
    }

    public final PackageScanManager njNibPNp() {
        return (PackageScanManager) this.packageScanner.getValue();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT == 26) {
            setRequestedOrientation(-1);
        } else {
            setRequestedOrientation(1);
        }
        setContentView(R.layout.layout_security_activity);
        MY3jR.aXYSYCVY(this).eLbhX59K(ldrPnFf5(), new IntentFilter("NoDangerousAppFound"));
        vo5p9AUA();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        MY3jR.aXYSYCVY(this).osx7Pl0E(ldrPnFf5());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        Fragment fragmentYRhi0ouT = getSupportFragmentManager().yRhi0ouT(R.id.container);
        if ((fragmentYRhi0ouT instanceof Bv3FS) && intent.hasExtra("InstalledAppList")) {
            Bundle extras = intent.getExtras();
            Serializable serializable = extras != null ? extras.getSerializable("InstalledAppList") : null;
            if (serializable != null && (serializable instanceof ArrayList)) {
                ((Bv3FS) fragmentYRhi0ouT).eKMa02P((ArrayList) serializable);
                return;
            }
        }
        getSupportFragmentManager().fJF5ikJ();
        vo5p9AUA();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        njNibPNp().aXYSYCVY(this, true);
    }

    public final void vo5p9AUA() {
        Bv3FS bv3FS = new Bv3FS();
        Bundle bundle = new Bundle();
        Intent intent = getIntent();
        bundle.putAll(intent != null ? intent.getExtras() : null);
        bv3FS.setArguments(bundle);
        getSupportFragmentManager().rtsRj().aXYSYCVY(R.id.container, bv3FS).oZ7qYn(Bv3FS.class.getName()).qLLw0g();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
