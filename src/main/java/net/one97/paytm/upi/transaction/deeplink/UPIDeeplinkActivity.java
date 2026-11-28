package net.one97.paytm.upi.transaction.deeplink;

import Ao.N1vNRFSd;
import Ao.W7Cnq5;
import Ao.XbU7b;
import Vn.Eu8HaRy;
import Vn.GlDZha1l;
import Vn.ZbNvtLI;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.GMtmhHQ;
import net.one97.paytm.upi.NUIvmoc;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.SFMiYa;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00182\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000f\u0010\u000bJ)\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010\u0003J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\u0003R\u0014\u0010'\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010&R$\u0010.\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0014\u00101\u001a\u00020/8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u00100R\u0018\u00104\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00107\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u00106¨\u00069"}, d2 = {"Lnet/one97/paytm/upi/transaction/deeplink/UPIDeeplinkActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "vo5p9AUA", "z4RQA", "nimiGA", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "outState", "onSaveInstanceState", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "fdmP9GD", "(Landroid/os/Bundle;)Z", "njNibPNp", "()Z", "Landroid/content/Context;", "context", "gmzPK", "(Landroid/content/Context;)V", "kbvYIwF", "LAo/W7Cnq5;", "xINpNt2d", "()LAo/W7Cnq5;", "i2VlO", "ldrPnFf5", "I", "LOGIN_REQUEST_CODE", "Landroid/net/Uri;", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "setUri", "(Landroid/net/Uri;)V", "uri", "", "Ljava/lang/String;", RkpDetection.RKP_TAG, "zYD7SXW6", "LAo/W7Cnq5;", "resolvedReferrerAttribution", "LAo/N1vNRFSd;", "LAo/N1vNRFSd;", "returnTracker", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UPIDeeplinkActivity extends PaytmActivity {

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Uri uri;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public W7Cnq5 resolvedReferrerAttribution;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final int LOGIN_REQUEST_CODE = 3;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final String TAG = "CL_LIB";

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public N1vNRFSd returnTracker = new N1vNRFSd(false, false, 3, null);

    private final void nimiGA() {
        MPCChatSourceTracker mPCChatSourceTrackerD3penA;
        String queryParameter;
        Bundle extras;
        String strJAM6dcNA = UpiGTMLoader.pv6OM().jAM6dcNA();
        String strRtsRj = UpiGTMLoader.pv6OM().rtsRj();
        List listOyaOvpOs = UpiGTMLoader.pv6OM().oyaOvpOs();
        getCallingPackage();
        if (getCallingPackage() != null) {
            if (StringsKt.equals$default(getCallingPackage(), strJAM6dcNA, false, 2, null) && (extras = getIntent().getExtras()) != null && extras.containsKey(strRtsRj)) {
                Bundle extras2 = getIntent().getExtras();
                String strValueOf = String.valueOf(extras2 != null ? extras2.get(strRtsRj) : null);
                if (listOyaOvpOs != null && listOyaOvpOs.size() > 0 && listOyaOvpOs.contains(strValueOf)) {
                    ScanPaymentModelClass scanPaymentModelClass = new ScanPaymentModelClass();
                    Uri uri = this.uri;
                    Boolean bool = Boolean.TRUE;
                    Boolean bool2 = Boolean.FALSE;
                    QChIE25g.zDWsfFRp().ivfTYNl().ceTXybVl(this, scanPaymentModelClass.vY04b(uri, bool, bool2, 0L, 0L, bool, bool2), UpiUtilsKT.d3penA(UpiUtilsKT.eszJ2B0a, null, null, null, 7, null));
                    finish();
                    return;
                }
            }
        }
        IntentPaymentModelClass intentPaymentModelClassCNOKsX = new IntentPaymentModelClass().cNOKsX(this.uri);
        W7Cnq5 w7Cnq5XINpNt2d = this.resolvedReferrerAttribution;
        if (w7Cnq5XINpNt2d == null) {
            w7Cnq5XINpNt2d = xINpNt2d();
        }
        XbU7b.aXYSYCVY(intentPaymentModelClassCNOKsX, w7Cnq5XINpNt2d);
        GMtmhHQ gMtmhHQIvfTYNl = QChIE25g.zDWsfFRp().ivfTYNl();
        Uri uri2 = this.uri;
        if (uri2 == null || (queryParameter = uri2.getQueryParameter("source")) == null || (mPCChatSourceTrackerD3penA = UpiUtilsKT.eszJ2B0a.ceTXybVl(queryParameter, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", queryParameter)))) == null) {
            mPCChatSourceTrackerD3penA = UpiUtilsKT.d3penA(UpiUtilsKT.eszJ2B0a, null, null, null, 7, null);
        }
        gMtmhHQIvfTYNl.sgXstV(this, intentPaymentModelClassCNOKsX, mPCChatSourceTrackerD3penA);
        finish();
    }

    private final void vo5p9AUA() {
        Intent intent = new Intent(this, (Class<?>) DummyDeepLinkActivity.class);
        intent.setFlags(268468224);
        startActivity(intent);
    }

    private final void z4RQA() {
        if (getIntent() != null) {
            this.uri = getIntent().getData();
        }
        kbvYIwF();
        if (!ZTkvew3.yiLiUsMh(this.uri)) {
            if (LNd998w.iQPti(getApplicationContext())) {
                nimiGA();
                return;
            } else {
                i2VlO();
                return;
            }
        }
        nimiGA();
        Eu8HaRy eu8HaRy = Eu8HaRy.eszJ2B0a;
        AnalyticsEventBuilder analyticsEventBuilderScreenName = new AnalyticsEventBuilder(eu8HaRy.egsKh()).category(eu8HaRy.egsKh()).action(ZbNvtLI.eszJ2B0a.oLMJm()).screenName(GlDZha1l.eszJ2B0a.gOqrBax());
        Uri uri = this.uri;
        analyticsEventBuilderScreenName.label(0, uri != null ? uri.toString() : null).logMoneyTransferEvent(this);
        finish();
    }

    public final boolean fdmP9GD(Bundle savedInstanceState) {
        if (savedInstanceState == null || !savedInstanceState.getBoolean("contextual_h5_pending", false)) {
            return false;
        }
        this.returnTracker = new N1vNRFSd(true, savedInstanceState.getBoolean("contextual_h5_stopped", false));
        return true;
    }

    public final void gmzPK(Context context) {
        List<ActivityManager.AppTask> appTasks;
        ActivityManager.AppTask appTask;
        try {
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager == null || (appTasks = activityManager.getAppTasks()) == null || (appTask = (ActivityManager.AppTask) CollectionsKt.firstOrNull((List) appTasks)) == null || appTask.getTaskInfo().id == getTaskId()) {
                return;
            }
            appTask.finishAndRemoveTask();
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }

    public final void i2VlO() {
        QChIE25g.zDWsfFRp().ivfTYNl().dhljW(this.LOGIN_REQUEST_CODE, this, true);
    }

    public final void kbvYIwF() {
        this.resolvedReferrerAttribution = xINpNt2d();
        Eu8HaRy eu8HaRy = Eu8HaRy.eszJ2B0a;
        AnalyticsEventBuilder analyticsEventBuilderScreenName = new AnalyticsEventBuilder(eu8HaRy.egsKh()).category(eu8HaRy.egsKh()).action(ZbNvtLI.eszJ2B0a.i6onOZ()).screenName(GlDZha1l.eszJ2B0a.gOqrBax());
        Uri uri = this.uri;
        AnalyticsEventBuilder analyticsEventBuilderLabel = analyticsEventBuilderScreenName.label(0, uri != null ? uri.toString() : null);
        W7Cnq5 w7Cnq5 = this.resolvedReferrerAttribution;
        analyticsEventBuilderLabel.label(2, w7Cnq5 != null ? w7Cnq5.eszJ2B0a() : null).logMoneyTransferEvent(this);
    }

    public final void ldrPnFf5() {
        z4RQA();
    }

    public final boolean njNibPNp() {
        Object objM429constructorimpl;
        Intent intent = getIntent();
        Uri data = intent != null ? intent.getData() : null;
        String strEszJ2B0a = Ao.LNd998w.eszJ2B0a.eszJ2B0a(data, UpiGTMLoader.pv6OM().asrpyB());
        if (strEszJ2B0a == null) {
            return false;
        }
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        gmzPK(applicationContext);
        try {
            QChIE25g.zDWsfFRp().ivfTYNl().myMyVU(this, String.valueOf(data), strEszJ2B0a);
            this.returnTracker.aXYSYCVY();
            this.uri = data;
            try {
                Result.Companion companion = Result.INSTANCE;
                kbvYIwF();
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Result.m432exceptionOrNullimpl(objM429constructorimpl);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == this.LOGIN_REQUEST_CODE) {
            if (resultCode == -1) {
                ldrPnFf5();
            } else {
                finish();
            }
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        VVpVRy.hOK23P5(this);
        super.onCreate(savedInstanceState);
        setTheme(NUIvmoc.DarkBottomSheetTransparentTheme);
        setContentView(SFMiYa.activity_deeplink);
        if (fdmP9GD(savedInstanceState) || njNibPNp()) {
            return;
        }
        vo5p9AUA();
        z4RQA();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        if (this.returnTracker.eszJ2B0a()) {
            outState.putBoolean("contextual_h5_pending", true);
            outState.putBoolean("contextual_h5_stopped", this.returnTracker.ivfTYNl(isChangingConfigurations()));
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.returnTracker.eLbhX59K()) {
            finish();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        if (isChangingConfigurations()) {
            return;
        }
        this.returnTracker.zDWsfFRp();
    }

    public final W7Cnq5 xINpNt2d() {
        W7Cnq5 w7Cnq5GOqrBax;
        QChIE25g qChIE25gZDWsfFRp = QChIE25g.zDWsfFRp();
        GMtmhHQ gMtmhHQIvfTYNl = qChIE25gZDWsfFRp != null ? qChIE25gZDWsfFRp.ivfTYNl() : null;
        return (gMtmhHQIvfTYNl == null || (w7Cnq5GOqrBax = gMtmhHQIvfTYNl.gOqrBax(this, getIntent(), getReferrer(), true)) == null) ? new W7Cnq5(null, null, 3, null) : w7Cnq5GOqrBax;
    }
}
