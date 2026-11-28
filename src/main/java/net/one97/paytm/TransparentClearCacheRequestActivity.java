package net.one97.paytm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.deeplink.PaytmDebugDeeplinkHandler;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/TransparentClearCacheRequestActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Lnet/one97/paytm/deeplink/PaytmDebugDeeplinkHandler$DebuggingRequest;", "z4RQA", "()Lnet/one97/paytm/deeplink/PaytmDebugDeeplinkHandler$DebuggingRequest;", "njNibPNp", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TransparentClearCacheRequestActivity extends PaytmActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: net.one97.paytm.TransparentClearCacheRequestActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(Context context, PaytmDebugDeeplinkHandler.DebuggingRequest clearCacheRequest) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(clearCacheRequest, "clearCacheRequest");
            Intent intent = new Intent(context, (Class<?>) TransparentClearCacheRequestActivity.class);
            intent.putExtra("key_clear_cache_request", clearCacheRequest);
            intent.setFlags(872415232);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        super.attachBaseContext(p563se.W7Cnq5.osx7Pl0E(newBase));
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        PaytmDebugDeeplinkHandler.DebuggingRequest debuggingRequestZ4RQA = z4RQA();
        if (debuggingRequestZ4RQA == null) {
            finish();
            return;
        }
        String strZDWsfFRp = debuggingRequestZ4RQA.getFunctionName();
        if (Intrinsics.areEqual(strZDWsfFRp, "clearWebViewCache")) {
            PaytmDebugDeeplinkHandler.eszJ2B0a.uTIfLNK0(this, debuggingRequestZ4RQA);
        } else if (Intrinsics.areEqual(strZDWsfFRp, "refreshLocalisationCache")) {
            PaytmDebugDeeplinkHandler.eszJ2B0a.egsKh(this, debuggingRequestZ4RQA);
        }
        finish();
    }

    public final PaytmDebugDeeplinkHandler.DebuggingRequest z4RQA() {
        return (PaytmDebugDeeplinkHandler.DebuggingRequest) getIntent().getParcelableExtra("key_clear_cache_request");
    }
}
