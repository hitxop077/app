package net.one97.paytm.nativesdk.transcation;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.Utils.BioAuthCounterManager;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000W\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\b\u0005*\u0001*\b\u0007\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001-B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0018\u0010\u0004R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\"\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010$\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010#R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010#R\u0016\u0010)\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lnet/one97/paytm/nativesdk/transcation/CustomTabHandlerActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lnet/one97/paytm/nativesdk/transcation/BioAuthDeepLinkCallback$BioAuthDeepLinkListener;", "<init>", "()V", "", "bindCustomTabsService", "launchCustomTab", "openInBrowser", "", "getCustomTabsPackage", "()Ljava/lang/String;", "appStatus", "onDeepLinkReceived", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "onNewIntent", "(Landroid/content/Intent;)V", "onResume", "onDestroy", "Lvtiwnr1/LNd998w;", "customTabsClient", "Lvtiwnr1/LNd998w;", "Lvtiwnr1/Lx1jI;", "customTabsSession", "Lvtiwnr1/Lx1jI;", "Lvtiwnr1/JQAVH;", "customTabsServiceConnection", "Lvtiwnr1/JQAVH;", "customTabsProviderPackage", "Ljava/lang/String;", "urlToLoad", "", "isCustomTabLaunched", "Z", "callingActivityName", "deepLinkReceived", "net/one97/paytm/nativesdk/transcation/CustomTabHandlerActivity$customTabsCallback$1", "customTabsCallback", "Lnet/one97/paytm/nativesdk/transcation/CustomTabHandlerActivity$customTabsCallback$1;", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomTabHandlerActivity extends AppCompatActivity implements BioAuthDeepLinkCallback.BioAuthDeepLinkListener {
    public static final String EXTRA_CALLING_ACTIVITY = "extra_calling_activity";
    public static final String EXTRA_RESULT = "extra_result";
    public static final String SECURE_URL = "secure_url";
    private static final String TAG = "CustomActivity";
    private String callingActivityName;
    private final CustomTabHandlerActivity$customTabsCallback$1 customTabsCallback = new vtiwnr1.RFQ3AA8() { // from class: net.one97.paytm.nativesdk.transcation.CustomTabHandlerActivity$customTabsCallback$1
    };
    private vtiwnr1.LNd998w customTabsClient;
    private String customTabsProviderPackage;
    private vtiwnr1.JQAVH customTabsServiceConnection;
    private vtiwnr1.Lx1jI customTabsSession;
    private boolean deepLinkReceived;
    private boolean isCustomTabLaunched;
    private String urlToLoad;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lnet/one97/paytm/nativesdk/transcation/CustomTabHandlerActivity$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "SECURE_URL", "EXTRA_RESULT", "EXTRA_CALLING_ACTIVITY", "launch", "", "context", "Landroidx/appcompat/app/AppCompatActivity;", "url", "callingActivity", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void launch(AppCompatActivity context, String url, String callingActivity) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(callingActivity, "callingActivity");
            Intent intent = new Intent(context, (Class<?>) CustomTabHandlerActivity.class);
            intent.putExtra(CustomTabHandlerActivity.SECURE_URL, url);
            intent.putExtra(CustomTabHandlerActivity.EXTRA_CALLING_ACTIVITY, callingActivity);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final void bindCustomTabsService() {
        String customTabsPackage = getCustomTabsPackage();
        if (customTabsPackage == null) {
            openInBrowser();
            return;
        }
        this.customTabsProviderPackage = customTabsPackage;
        vtiwnr1.JQAVH jqavh = new vtiwnr1.JQAVH() { // from class: net.one97.paytm.nativesdk.transcation.CustomTabHandlerActivity.bindCustomTabsService.1
            @Override // vtiwnr1.JQAVH
            public void onCustomTabsServiceConnected(ComponentName name, vtiwnr1.LNd998w client) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(client, "client");
                CustomTabHandlerActivity.this.customTabsClient = client;
                vtiwnr1.LNd998w lNd998w = CustomTabHandlerActivity.this.customTabsClient;
                if (lNd998w != null) {
                    lNd998w.zPJpxWz(0L);
                }
                CustomTabHandlerActivity customTabHandlerActivity = CustomTabHandlerActivity.this;
                vtiwnr1.LNd998w lNd998w2 = customTabHandlerActivity.customTabsClient;
                customTabHandlerActivity.customTabsSession = lNd998w2 != null ? lNd998w2.dUI84(CustomTabHandlerActivity.this.customTabsCallback) : null;
                if (CustomTabHandlerActivity.this.isCustomTabLaunched) {
                    return;
                }
                CustomTabHandlerActivity.this.isCustomTabLaunched = true;
                CustomTabHandlerActivity.this.launchCustomTab();
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName name) {
                CustomTabHandlerActivity.this.customTabsClient = null;
                CustomTabHandlerActivity.this.customTabsSession = null;
            }
        };
        this.customTabsServiceConnection = jqavh;
        Intrinsics.checkNotNull(jqavh);
        if (vtiwnr1.LNd998w.eszJ2B0a(this, customTabsPackage, jqavh)) {
            return;
        }
        openInBrowser();
    }

    private final String getCustomTabsPackage() {
        ServiceInfo serviceInfo;
        List<ResolveInfo> listQueryIntentServices = getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 131072);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentServices, "queryIntentServices(...)");
        ResolveInfo resolveInfo = (ResolveInfo) CollectionsKt.firstOrNull((List) listQueryIntentServices);
        if (resolveInfo == null || (serviceInfo = resolveInfo.serviceInfo) == null) {
            return null;
        }
        return serviceInfo.packageName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchCustomTab() {
        String str = this.urlToLoad;
        if (str == null) {
            return;
        }
        vtiwnr1.N1vNRFSd n1vNRFSdEszJ2B0a = new vtiwnr1.N1vNRFSd.C2304N1vNRFSd(this.customTabsSession).q1ORKN(true).yxejkub(true).oZ7qYn(true).uTIfLNK0(this, 0, 0).dUI84(this, 0, 0).eszJ2B0a();
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdEszJ2B0a, "build(...)");
        String str2 = this.customTabsProviderPackage;
        if (str2 != null) {
            n1vNRFSdEszJ2B0a.eszJ2B0a.setPackage(str2);
        }
        n1vNRFSdEszJ2B0a.eszJ2B0a.addFlags(65536);
        n1vNRFSdEszJ2B0a.eLbhX59K(this, Uri.parse(str));
    }

    private final void openInBrowser() {
        String str = this.urlToLoad;
        if (str == null) {
            return;
        }
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        BioAuthDeepLinkCallback.INSTANCE.registerListener(this);
        this.urlToLoad = getIntent().getStringExtra(SECURE_URL);
        this.callingActivityName = getIntent().getStringExtra(EXTRA_CALLING_ACTIVITY);
        String str = this.urlToLoad;
        if (str != null && str.length() != 0) {
            bindCustomTabsService();
        } else {
            setResult(0);
            finish();
        }
    }

    @Override // net.one97.paytm.nativesdk.transcation.BioAuthDeepLinkCallback.BioAuthDeepLinkListener
    public void onDeepLinkReceived(String appStatus) {
        this.deepLinkReceived = true;
        if (appStatus != null && Intrinsics.areEqual(appStatus, SDKConstants.KEY_PASSKEY_OPT_OUT)) {
            BioAuthCounterManager.INSTANCE.getInstance().registerOptOut();
        }
        Intent intent = new Intent(this, (Class<?>) InstrumentActivity.class);
        intent.setFlags(603979776);
        intent.putExtra(EXTRA_RESULT, appStatus);
        startActivity(intent);
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        BioAuthDeepLinkCallback.INSTANCE.unregisterListener(this);
        vtiwnr1.JQAVH jqavh = this.customTabsServiceConnection;
        if (jqavh != null) {
            try {
                unbindService(jqavh);
                Unit unit = Unit.INSTANCE;
            } catch (Exception unused) {
            }
        }
        this.customTabsServiceConnection = null;
        this.customTabsSession = null;
        this.customTabsClient = null;
        this.customTabsProviderPackage = null;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (!this.isCustomTabLaunched || this.deepLinkReceived) {
            return;
        }
        setResult(0);
        finish();
    }
}
