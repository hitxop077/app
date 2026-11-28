package net.one97.paytm.moneytransfer.intent;

import Vn.Eu8HaRy;
import Vn.GlDZha1l;
import Vn.ZbNvtLI;
import android.net.Uri;
import android.os.Bundle;
import kotlin.Metadata;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.upi.QChIE25g;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\f\u0010\rR$\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/moneytransfer/intent/UpiMetaActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "kbvYIwF", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "z4RQA", "", "njNibPNp", "I", "LOGIN_REQUEST_CODE", "Landroid/net/Uri;", "vo5p9AUA", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "setUri", "(Landroid/net/Uri;)V", "uri", "", "gmzPK", "Ljava/lang/String;", RkpDetection.RKP_TAG, "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiMetaActivity extends PaytmActivity {

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Uri uri;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final int LOGIN_REQUEST_CODE = 3;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final String TAG = "CL_LIB";

    private final void kbvYIwF() {
        QChIE25g.zDWsfFRp().ivfTYNl().myMyVU(this, String.valueOf(this.uri), UpiGTMLoader.pv6OM().sgsBv());
        finish();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        net.one97.paytm.pluginupi.common.utils.VVpVRy.hOK23P5(this);
        super.onCreate(savedInstanceState);
        setTheme(net.one97.paytm.upi.NUIvmoc.DarkBottomSheetTransparentTheme);
        setContentView(net.one97.paytm.upi.SFMiYa.activity_deeplink);
        z4RQA();
    }

    public final void z4RQA() {
        if (getIntent() != null) {
            this.uri = getIntent().getData();
        }
        Eu8HaRy eu8HaRy = Eu8HaRy.eszJ2B0a;
        AnalyticsEventBuilder analyticsEventBuilderScreenName = new AnalyticsEventBuilder(eu8HaRy.egsKh()).category(eu8HaRy.egsKh()).action(ZbNvtLI.eszJ2B0a.oM3JvmC()).screenName(GlDZha1l.eszJ2B0a.gOqrBax());
        Uri uri = this.uri;
        analyticsEventBuilderScreenName.label(0, uri != null ? uri.toString() : null).logMoneyTransferEvent(this);
        kbvYIwF();
    }
}
