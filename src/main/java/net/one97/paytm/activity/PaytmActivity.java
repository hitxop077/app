package net.one97.paytm.activity;

import Ac.HicDZW;
import C7.N1vNRFSd;
import D7.GU39Hcg;
import D7.MY3jR;
import D7.RFQ3AA8;
import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.IMpOqqn;
import com.google.android.material.snackbar.Snackbar;
import com.paytm.eventflux.sdk.Lx1jI;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CellularNetworkHelper;
import com.paytm.network.networkstate.NetworkStateUIManager;
import com.paytm.network.utils.NetworkModule;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import g13xi.W7Cnq5;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.Jgaqro;
import net.one97.paytm.PEHS84h;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.base.JQAVH;
import net.one97.paytm.base.activity.PaytmVariantActivity;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.utils.FOuNY;
import net.one97.paytm.utils.FtRxP0tp;
import net.one97.paytm.utils.XaeRKn;
import p497q7.JmXmcSi;
import p497q7.PGzD6265;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 v2\u00020\u00012\u00020\u0002:\u0001wB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\u00020\b2\n\u0010\u0014\u001a\u00060\u0012j\u0002`\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0019\u0010\u0004J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001a\u0010\u000eJ\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001c\u0010\u000eJ\u000f\u0010\u001d\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001d\u0010\u0004J\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J)\u0010'\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\b\u0010&\u001a\u0004\u0018\u00010%H\u0014¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u000f¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u001eH\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\bH\u0014¢\u0006\u0004\b.\u0010\u0004J/\u00104\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u001e2\u0006\u00100\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\"2\u0006\u00103\u001a\u000202H\u0014¢\u0006\u0004\b4\u00105J\u001f\u00107\u001a\u00020\b2\u0006\u00106\u001a\u00020%2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u00020\b2\b\u00106\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u001eH\u0002¢\u0006\u0004\b;\u0010-J\u0017\u0010=\u001a\u00020\b2\u0006\u0010<\u001a\u00020\u000fH\u0002¢\u0006\u0004\b=\u0010+J\u000f\u0010>\u001a\u00020\bH\u0002¢\u0006\u0004\b>\u0010\u0004J\u000f\u0010?\u001a\u00020\bH\u0002¢\u0006\u0004\b?\u0010\u0004J\u000f\u0010@\u001a\u00020\bH\u0002¢\u0006\u0004\b@\u0010\u0004J\u0017\u0010C\u001a\u00020\b2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\bH\u0002¢\u0006\u0004\bE\u0010\u0004J\u000f\u0010F\u001a\u00020\bH\u0002¢\u0006\u0004\bF\u0010\u0004J\u0017\u0010G\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\"H\u0002¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\bH\u0002¢\u0006\u0004\bI\u0010\u0004J\u000f\u0010J\u001a\u00020\u001eH\u0002¢\u0006\u0004\bJ\u0010-J!\u0010K\u001a\u00020\b2\b\u00106\u001a\u0004\u0018\u00010%2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\bK\u00108R\u001a\u0010L\u001a\u00020\u000f8\u0006X\u0086D¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010\u0011R\u0018\u0010P\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010R\u001a\u00020\u000f8\u0006X\u0086D¢\u0006\f\n\u0004\bR\u0010M\u001a\u0004\bS\u0010\u0011R\u0018\u0010U\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010W\u001a\u00020\"8\u0002X\u0082D¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Y\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010[\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010MR\u0016\u0010\\\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010MR\u001b\u0010`\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010\u0011R\u001b\u0010c\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010^\u001a\u0004\bb\u0010\u0011R\u0016\u0010e\u001a\u00020d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010g\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010MR \u0010i\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\"\u0010k\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010M\u001a\u0004\bl\u0010\u0011\"\u0004\bm\u0010+R\u001c\u0010o\u001a\u0004\u0018\u00010n8\u0002X\u0082\u0004¢\u0006\f\n\u0004\bo\u0010p\u0012\u0004\bq\u0010\u0004R\u0016\u0010r\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010ZR\u0018\u0010t\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010u¨\u0006x"}, d2 = {"Lnet/one97/paytm/activity/PaytmActivity;", "Lnet/one97/paytm/base/activity/PaytmVariantActivity;", "Lcom/paytm/eventflux/sdk/Lx1jI;", "<init>", "()V", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "", "doIntegrityChecks", "onStart", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "getSubscriberName", "()Ljava/lang/String;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "runnable", "showNoInternetBanner", "(Ljava/lang/Runnable;)V", "initForegroundRequiredLibrary", "onRestart", "onStop", "onRestoreInstanceState", "outState", "onSaveInstanceState", "onDestroy", "", "hasFocus", "onWindowFocusChanged", "(Z)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "flowName", "appLaunchFinished", "(Ljava/lang/String;)V", "isAppLaunchingActivity", "()Z", "onThirdPartyPaymentAppLockVerificationStarting", "showNoInternet", "showSlowInternet", "nwBnrType", "", "initialDelay", "showNetworkStateBanner", "(ZZIJ)V", SDKConstants.PUSH_FROM_INTENT, "startActivityForResult", "(Landroid/content/Intent;I)V", "startActivity", "(Landroid/content/Intent;)V", "cD2sVQK", "message", "hob1ko", "nDrscDv", "vZVj6pRS", "wAaBOFLE", "Landroid/app/Activity;", "paytmActivity", "yTRok27e", "(Landroid/app/Activity;)V", "d1Kf5", "tsmgBj0M", "x2wCHV", "(I)Z", "f65E22u", "pVONR3", "csdTuPIG", "BASE_TAG", "Ljava/lang/String;", "getBASE_TAG", "LD7/RFQ3AA8;", "activityRenderTrace", "LD7/RFQ3AA8;", "LOCAL_TAG", "getLOCAL_TAG", "Lcom/paytm/network/networkstate/NetworkStateUIManager;", "networkStateUIManager", "Lcom/paytm/network/networkstate/NetworkStateUIManager;", "REQUEST_CODE_VERIFY_LOCK", "I", "isActivityRestarted", "Z", "EXTRA_LAST_APP_BG_TIME", "EXTRA_RESTORED_CLASS_NAME", "appLockSkipList$delegate", "Lkotlin/Lazy;", "hvhb3", "appLockSkipList", "thirdPartyPaymentActivities$delegate", "puVo4fuE", "thirdPartyPaymentActivities", "Lq7/JmXmcSi;", "cloneDialog", "Lq7/JmXmcSi;", "currentRestoredClass", "Lkotlin/Function1;", "messageListener", "Lkotlin/jvm/functions/Function1;", "mScreenCapturedName", "getMScreenCapturedName", "setMScreenCapturedName", "Landroid/app/Activity$ScreenCaptureCallback;", "screenCaptureCallback", "Landroid/app/Activity$ScreenCaptureCallback;", "getScreenCaptureCallback$annotations", "isScreenCaptureCallbackRegistered", "Lkotlinx/coroutines/IDClkQ0;", "eventFluxJob", "Lkotlinx/coroutines/IDClkQ0;", "Companion", "MY3jR", "PaytmBase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class PaytmActivity extends PaytmVariantActivity implements Lx1jI {
    private static final String COMMUNICATOR_IMPL_CLASS = "net.one97.paytm.base.PaytmBaseCommunicatorImpl";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int activityCount;
    private static long appPushedInBackgroundTimeInMillis;
    private static boolean isAppLockAsked;
    private RFQ3AA8 activityRenderTrace;
    private JmXmcSi cloneDialog;
    private IDClkQ0 eventFluxJob;
    private boolean isActivityRestarted;
    private boolean isScreenCaptureCallbackRegistered;
    private String mScreenCapturedName;
    private NetworkStateUIManager networkStateUIManager;
    private final Activity.ScreenCaptureCallback screenCaptureCallback;
    private final String BASE_TAG = "PaytmActivity";
    private final String LOCAL_TAG = "RootTestCases";
    private final int REQUEST_CODE_VERIFY_LOCK = CellularNetworkHelper.DEFAULT_TIMEOUT_MS;
    private String EXTRA_LAST_APP_BG_TIME = "last_app_bg_time";
    private String EXTRA_RESTORED_CLASS_NAME = "restored_class_name";

    /* JADX INFO: renamed from: appLockSkipList$delegate, reason: from kotlin metadata */
    private final Lazy appLockSkipList = LazyKt.lazy(new Function0() { // from class: Mb.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PaytmActivity.dPwO8aR();
        }
    });

    /* JADX INFO: renamed from: thirdPartyPaymentActivities$delegate, reason: from kotlin metadata */
    private final Lazy thirdPartyPaymentActivities = LazyKt.lazy(new Function0() { // from class: Mb.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PaytmActivity.hE6Cgm();
        }
    });
    private String currentRestoredClass = "";
    private final Function1<String, Unit> messageListener = new Function1() { // from class: Mb.N1vNRFSd
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return PaytmActivity.fgJ48(this.njNibPNp, (String) obj);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements T4.RFQ3AA8 {
        public AAnYcst() {
        }

        @Override // T4.RFQ3AA8
        public void aXYSYCVY(String errorMsg) {
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            Jgaqro.eszJ2B0a.eszJ2B0a().aXYSYCVY(errorMsg);
        }

        @Override // T4.RFQ3AA8
        public void dUI84(Activity activity, String category, String action, String screenName) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            Jgaqro.eszJ2B0a.eszJ2B0a().dUI84(activity, category, action, screenName);
        }

        @Override // T4.RFQ3AA8
        public boolean eLbhX59K(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return Jgaqro.eszJ2B0a.eszJ2B0a().eLbhX59K(context);
        }

        @Override // T4.RFQ3AA8
        public void eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Jgaqro.eszJ2B0a.eszJ2B0a().eszJ2B0a(context);
        }

        @Override // T4.RFQ3AA8
        public String ivfTYNl(Context context, boolean z10) {
            Intrinsics.checkNotNullParameter(context, "context");
            return Jgaqro.eszJ2B0a.eszJ2B0a().ivfTYNl(context, z10);
        }

        @Override // T4.RFQ3AA8
        public QLaNltKD jAM6dcNA() {
            return IMpOqqn.eszJ2B0a(PaytmActivity.this);
        }

        @Override // T4.RFQ3AA8
        public String mTWLV(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return Jgaqro.eszJ2B0a.eszJ2B0a().mTWLV(context);
        }

        @Override // T4.RFQ3AA8
        public String oZ7qYn(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return Jgaqro.eszJ2B0a.eszJ2B0a().oZ7qYn(context);
        }

        @Override // T4.RFQ3AA8
        public void osx7Pl0E(Activity activity, String event, Map dataMap, boolean z10) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(dataMap, "dataMap");
            Jgaqro.eszJ2B0a.eszJ2B0a().osx7Pl0E(activity, event, dataMap, z10);
        }

        @Override // T4.RFQ3AA8
        public String q1ORKN(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return Jgaqro.eszJ2B0a.eszJ2B0a().q1ORKN(context);
        }

        @Override // T4.RFQ3AA8
        public boolean qLLw0g() {
            return Jgaqro.eszJ2B0a.eszJ2B0a().qLLw0g();
        }

        @Override // T4.RFQ3AA8
        public Activity rJCQt16() {
            return PaytmActivity.this;
        }

        @Override // T4.RFQ3AA8
        public String rjljd6i(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return Jgaqro.eszJ2B0a.eszJ2B0a().rjljd6i(context);
        }

        @Override // T4.RFQ3AA8
        public List uTIfLNK0() {
            return Jgaqro.eszJ2B0a.eszJ2B0a().uTIfLNK0();
        }

        @Override // T4.RFQ3AA8
        public boolean uYRSwDm() {
            return Jgaqro.eszJ2B0a.eszJ2B0a().uYRSwDm();
        }

        @Override // T4.RFQ3AA8
        public void yxejkub(String cloneApp, String str, String clonePath) {
            Intrinsics.checkNotNullParameter(cloneApp, "cloneApp");
            Intrinsics.checkNotNullParameter(str, "native");
            Intrinsics.checkNotNullParameter(clonePath, "clonePath");
            Jgaqro.eszJ2B0a.eszJ2B0a().yxejkub(cloneApp, str, clonePath);
        }

        @Override // T4.RFQ3AA8
        public void zDWsfFRp(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Jgaqro.eszJ2B0a.eszJ2B0a().zDWsfFRp(context);
        }

        @Override // T4.RFQ3AA8
        public boolean zPJpxWz() {
            return Jgaqro.eszJ2B0a.eszJ2B0a().zPJpxWz();
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.activity.PaytmActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long aXYSYCVY() {
            return PaytmActivity.appPushedInBackgroundTimeInMillis;
        }

        public final boolean eLbhX59K() {
            return PaytmActivity.isAppLockAsked;
        }

        public final void zDWsfFRp() {
            try {
                JQAVH.MY3jR mY3jR = JQAVH.ivfTYNl;
                Object objNewInstance = JQAVH.class.getDeclaredConstructor(null).newInstance(null);
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type net.one97.paytm.PaytmBaseCommunicator");
                Jgaqro.eszJ2B0a.aXYSYCVY((PEHS84h) objNewInstance);
            } catch (Exception e10) {
                e10.getMessage();
                e10.getMessage();
                HicDZW.zDWsfFRp(e10);
            }
        }

        public Companion() {
        }
    }

    public PaytmActivity() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.mScreenCapturedName = simpleName;
        this.screenCaptureCallback = Build.VERSION.SDK_INT >= 34 ? new Activity.ScreenCaptureCallback() { // from class: Mb.XbU7b
            @Override // android.app.Activity.ScreenCaptureCallback
            public final void onScreenCaptured() {
                PaytmActivity.xAtQNfA(this.eszJ2B0a);
            }
        } : null;
        Jgaqro jgaqro = Jgaqro.eszJ2B0a;
        if (jgaqro.eLbhX59K()) {
            jgaqro.eszJ2B0a().jAM6dcNA();
        } else {
            INSTANCE.zDWsfFRp();
            jgaqro.eszJ2B0a().jAM6dcNA();
        }
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("activity_render", "activity_render_flow", CollectionsKt.listOf(MY3jR.FIREBASE), "/"));
        this.activityRenderTrace = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.aXYSYCVY("activity_trace", getClass().getSimpleName());
        }
        RFQ3AA8 rfq3aa8 = this.activityRenderTrace;
        if (rfq3aa8 != null) {
            rfq3aa8.uTIfLNK0("paytm_activity_trace");
        }
        if (jgaqro.eLbhX59K()) {
            jgaqro.eszJ2B0a().rJCQt16();
        }
        initForegroundRequiredLibrary();
    }

    public static final boolean c7h0nDNJ(com.paytm.eventflux.sdk.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return true;
    }

    public static final String dPwO8aR() {
        return Jgaqro.eszJ2B0a.eszJ2B0a().m7KrVcu();
    }

    public static final void dqdxF(PaytmActivity paytmActivity, View view) {
        N1vNRFSd.eszJ2B0a.osx7Pl0E(paytmActivity);
    }

    public static final Unit fgJ48(PaytmActivity paytmActivity, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        paytmActivity.hob1ko(message);
        return Unit.INSTANCE;
    }

    public static final void gW1Jxr(PaytmActivity paytmActivity) {
        paytmActivity.showNetworkStateBanner(NetworkModule.isEnableNetworkBanner(), false, NetworkModule.isOldNwBnr(), NetworkModule.getNwSTBNRTime());
    }

    public static final String hE6Cgm() {
        return Jgaqro.eszJ2B0a.eszJ2B0a().sMxPLer();
    }

    public static final boolean sTQ00MK(PaytmActivity paytmActivity, com.paytm.eventflux.sdk.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.eLbhX59K() == EventType.APP_IN_BACKGROUND) {
            paytmActivity.getClass();
            appPushedInBackgroundTimeInMillis = System.currentTimeMillis();
            return true;
        }
        paytmActivity.getClass();
        paytmActivity.f65E22u();
        return true;
    }

    public static final void xAtQNfA(PaytmActivity paytmActivity) {
        String str = paytmActivity.mScreenCapturedName;
        Jgaqro.eszJ2B0a.eszJ2B0a().yiLiUsMh(paytmActivity, "", "screenshot_taken", "", "", "", "", paytmActivity.mScreenCapturedName, "Jarvis");
    }

    public final void appLaunchFinished(String flowName) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Jgaqro.eszJ2B0a.eszJ2B0a().sgXstV(flowName);
    }

    public final boolean cD2sVQK() {
        try {
            return Build.VERSION.SDK_INT >= 34 && checkSelfPermission("android.permission.DETECT_SCREEN_CAPTURE") == 0;
        } catch (Exception e10) {
            e10.getMessage();
            return false;
        }
    }

    public final void csdTuPIG(Intent intent, int requestCode) {
        ComponentName component;
        String className = (intent == null || (component = intent.getComponent()) == null) ? null : component.getClassName();
        if (className != null) {
            Context applicationContext = getApplicationContext();
            if (className.equals((applicationContext != null ? applicationContext.getPackageName() : null) + ".auth.activity.AJRAuthActivity")) {
                Jgaqro.eszJ2B0a.eszJ2B0a().oyaOvpOs(new WeakReference(this), requestCode, intent.getStringExtra("VERTICAL_NAME"), intent);
            }
        }
    }

    public final void d1Kf5() {
        RFQ3AA8 rfq3aa8 = this.activityRenderTrace;
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a(true);
        }
        this.activityRenderTrace = null;
    }

    public final void doIntegrityChecks() {
        T4.AAnYcst aAnYcst = T4.AAnYcst.eszJ2B0a;
        AAnYcst aAnYcst2 = new AAnYcst();
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        aAnYcst.mTWLV(aAnYcst2, applicationContext, this);
    }

    public final void f65E22u() {
        if (!this.isActivityRestarted || appPushedInBackgroundTimeInMillis <= 0) {
            return;
        }
        Jgaqro jgaqro = Jgaqro.eszJ2B0a;
        if (jgaqro.eszJ2B0a().mK94T()) {
            if (System.currentTimeMillis() - appPushedInBackgroundTimeInMillis <= jgaqro.eszJ2B0a().c1pvtY() * 1000 || jgaqro.eszJ2B0a().hOK23P5(this, false)) {
                appPushedInBackgroundTimeInMillis = 0L;
                return;
            }
            isAppLockAsked = true;
            onThirdPartyPaymentAppLockVerificationStarting();
            PEHS84h.MY3jR.aXYSYCVY(jgaqro.eszJ2B0a(), this, this.REQUEST_CODE_VERIFY_LOCK, null, null, 12, null);
        }
    }

    public final String getBASE_TAG() {
        return this.BASE_TAG;
    }

    public final String getLOCAL_TAG() {
        return this.LOCAL_TAG;
    }

    public final String getMScreenCapturedName() {
        return this.mScreenCapturedName;
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return CJRCommonNetworkCall.VerticalId.AUTH.toString();
    }

    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.BOTH;
    }

    public final void hob1ko(String message) {
        View viewFindViewById = getWindow().getDecorView().findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        Snackbar snackbarE13FQ6 = Snackbar.e13FQ6(viewFindViewById, message, -2);
        Intrinsics.checkNotNullExpressionValue(snackbarE13FQ6, "make(...)");
        View viewEgsKh = snackbarE13FQ6.egsKh();
        Intrinsics.checkNotNullExpressionValue(viewEgsKh, "getView(...)");
        viewEgsKh.setBackgroundColor(SFMiYa.QR_KEY_BLACK);
        TextView textView = (TextView) viewEgsKh.findViewById(W7Cnq5.snackbar_text);
        TextView textView2 = (TextView) viewEgsKh.findViewById(W7Cnq5.snackbar_action);
        textView.setTextColor(-1);
        textView2.setTextColor(-65536);
        PEHS84h pEHS84hEszJ2B0a = Jgaqro.eszJ2B0a.eszJ2B0a();
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        snackbarE13FQ6.yRhi0ouT(pEHS84hEszJ2B0a.ydGaB1bU(applicationContext), new View.OnClickListener() { // from class: Mb.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaytmActivity.dqdxF(this.njNibPNp, view);
            }
        });
        snackbarE13FQ6.kOOHmYh();
    }

    public final String hvhb3() {
        return (String) this.appLockSkipList.getValue();
    }

    public final void initForegroundRequiredLibrary() {
        PEHS84h pEHS84hEszJ2B0a = Jgaqro.eszJ2B0a.eszJ2B0a();
        if (pEHS84hEszJ2B0a.rrOpSI()) {
            pEHS84hEszJ2B0a = null;
        }
        if (pEHS84hEszJ2B0a != null) {
            pEHS84hEszJ2B0a.rtsRj();
        }
    }

    public boolean isAppLaunchingActivity() {
        return false;
    }

    public final void nDrscDv() {
        Activity.ScreenCaptureCallback screenCaptureCallback;
        if (Build.VERSION.SDK_INT < 34 || !cD2sVQK() || (screenCaptureCallback = this.screenCaptureCallback) == null) {
            return;
        }
        try {
            registerScreenCaptureCallback(Executors.newSingleThreadExecutor(), screenCaptureCallback);
            this.isScreenCaptureCallbackRegistered = true;
        } catch (SecurityException e10) {
            e10.getMessage();
            HicDZW.zDWsfFRp(e10);
        } catch (Exception e11) {
            e11.getMessage();
            HicDZW.zDWsfFRp(e11);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        PaytmActivity paytmActivity;
        super.onActivityResult(requestCode, resultCode, data);
        if (781 == requestCode && resultCode == 0) {
            N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
            n1vNRFSd.rtsRj();
            paytmActivity = this;
            N1vNRFSd.mTWLV(n1vNRFSd, paytmActivity, new N1vNRFSd.MY3jR("", null, "", "close_tapped_on_playstore_popup", 2, null), null, 4, null);
        } else {
            paytmActivity = this;
        }
        if (1006 == requestCode) {
            if (!Intrinsics.areEqual(getClass().getSimpleName(), "AJRMainActivity")) {
                Jgaqro.eszJ2B0a.eszJ2B0a().jdF33N(resultCode, this);
            }
            if (resultCode != 0 && resultCode != -1) {
                yTRok27e(this);
            }
        }
        if (requestCode == paytmActivity.REQUEST_CODE_VERIFY_LOCK && resultCode == -1) {
            appPushedInBackgroundTimeInMillis = 0L;
            isAppLockAsked = false;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        if (Build.VERSION.SDK_INT >= 35) {
            FtRxP0tp ftRxP0tp = FtRxP0tp.eszJ2B0a;
            View viewFindViewById = findViewById(R.id.content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            ftRxP0tp.ivfTYNl(viewFindViewById, getSystemBarInsetMode());
        }
        FOuNY fOuNY = FOuNY.eszJ2B0a;
        Window window = getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        fOuNY.yxejkub(this, window);
        Jgaqro jgaqro = Jgaqro.eszJ2B0a;
        if (!jgaqro.eszJ2B0a().sVizei()) {
            PEHS84h.MY3jR.eszJ2B0a(jgaqro.eszJ2B0a(), false, 1, null);
        }
        jgaqro.eszJ2B0a().n84TFkA9();
        PEHS84h pEHS84hEszJ2B0a = jgaqro.eszJ2B0a();
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        pEHS84hEszJ2B0a.wtGiK9b(applicationContext);
        if (getClass().getSimpleName().equals("AJRMainActivity")) {
            PEHS84h pEHS84hEszJ2B0a2 = jgaqro.eszJ2B0a();
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            pEHS84hEszJ2B0a2.d3penA(this, supportFragmentManager);
            T4.AAnYcst.eszJ2B0a.qLLw0g();
        }
        yTRok27e(this);
        if (!isAppLaunchingActivity() && jgaqro.eszJ2B0a().gA0EO()) {
            jgaqro.eszJ2B0a().z3luKc();
            jgaqro.eszJ2B0a().f4bPf();
            jgaqro.eszJ2B0a().ceTXybVl();
            PEHS84h pEHS84hEszJ2B0a3 = jgaqro.eszJ2B0a();
            Application application = getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            pEHS84hEszJ2B0a3.nyeBEo(application);
        }
        wAaBOFLE();
        if (!isAppLaunchingActivity() && jgaqro.eszJ2B0a().eImdmIyv() && savedInstanceState == null) {
            tsmgBj0M();
        }
        String strHvhb3 = hvhb3();
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        if (!StringsKt.contains$default((CharSequence) strHvhb3, (CharSequence) simpleName, false, 2, (Object) null)) {
            activityCount++;
        }
        PGzD6265.eszJ2B0a.eszJ2B0a(this.messageListener);
        super.onCreate(savedInstanceState);
        if (!jgaqro.eszJ2B0a().isDebugOrQaBuild()) {
            T4.AAnYcst.eszJ2B0a.zPJpxWz(this);
        }
        showNoInternetBanner(new Runnable() { // from class: Mb.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                PaytmActivity.gW1Jxr(this.njNibPNp);
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        NetworkStateUIManager networkStateUIManager = this.networkStateUIManager;
        if (networkStateUIManager != null) {
            if (networkStateUIManager != null) {
                getLifecycle().zDWsfFRp(networkStateUIManager);
            }
            this.networkStateUIManager = null;
        }
        IDClkQ0 iDClkQ0 = this.eventFluxJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        String strHvhb3 = hvhb3();
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        if (!StringsKt.contains$default((CharSequence) strHvhb3, (CharSequence) simpleName, false, 2, (Object) null)) {
            activityCount--;
        }
        appPushedInBackgroundTimeInMillis = 0L;
        PGzD6265.eszJ2B0a.eLbhX59K(this.messageListener);
        FOuNY.eszJ2B0a.ivfTYNl();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        this.isActivityRestarted = true;
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        Objects.toString(savedInstanceState);
        this.currentRestoredClass = savedInstanceState.getString(this.EXTRA_RESTORED_CLASS_NAME, "");
        this.isActivityRestarted = true;
        appPushedInBackgroundTimeInMillis = savedInstanceState.getLong(this.EXTRA_LAST_APP_BG_TIME, 0L);
        f65E22u();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        if (this.currentRestoredClass.length() == 0 || !Intrinsics.areEqual(this.currentRestoredClass, getClass().getSimpleName())) {
            this.currentRestoredClass = getClass().getSimpleName();
            long jCurrentTimeMillis = appPushedInBackgroundTimeInMillis;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            outState.putString(this.EXTRA_RESTORED_CLASS_NAME, getClass().getSimpleName());
            outState.putLong(this.EXTRA_LAST_APP_BG_TIME, jCurrentTimeMillis);
        }
        super.onSaveInstanceState(outState);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        vZVj6pRS();
        if (Jgaqro.eszJ2B0a.eszJ2B0a().fIz14cTt(this)) {
            nDrscDv();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        Activity.ScreenCaptureCallback screenCaptureCallback;
        super.onStop();
        this.isActivityRestarted = false;
        if (Build.VERSION.SDK_INT < 34 || !this.isScreenCaptureCallbackRegistered || (screenCaptureCallback = this.screenCaptureCallback) == null) {
            return;
        }
        try {
            unregisterScreenCaptureCallback(screenCaptureCallback);
            this.isScreenCaptureCallbackRegistered = false;
        } catch (SecurityException e10) {
            e10.getMessage();
            HicDZW.zDWsfFRp(e10);
        } catch (Exception e11) {
            e11.getMessage();
            HicDZW.zDWsfFRp(e11);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (!isAppLaunchingActivity()) {
            PEHS84h pEHS84hEszJ2B0a = Jgaqro.eszJ2B0a.eszJ2B0a();
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            pEHS84hEszJ2B0a.fk0tr(simpleName);
        }
        d1Kf5();
    }

    public final boolean pVONR3() {
        return getClass().getSimpleName().equals("LauncherActivity") || getClass().getSimpleName().equals("DeepLinkActivity") || getClass().getSimpleName().equals("AJRMainActivity") || getClass().getSimpleName().equals("OAuthMainActivity") || getClass().getSimpleName().equals("OauthWebViewActivity") || getClass().getSimpleName().equals("AJRAuthActivity") || getClass().getSimpleName().equals("AppLockIntermediateActivity") || getClass().getSimpleName().equals("TransparentAppLockActivity") || getClass().getSimpleName().equals("AJRChangePassword") || getClass().getSimpleName().equals("MergeAccountActivity") || getClass().getSimpleName().equals("OAuthBaseActivity") || getClass().getSimpleName().equals("UpdatePhoneNumberActivity") || getClass().getSimpleName().equals("ForgotPasswordContainerActivity");
    }

    public final String puVo4fuE() {
        return (String) this.thirdPartyPaymentActivities.getValue();
    }

    public final void setMScreenCapturedName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mScreenCapturedName = str;
    }

    public void showNetworkStateBanner(boolean showNoInternet, boolean showSlowInternet, int nwBnrType, long initialDelay) {
        if (this.networkStateUIManager == null && x2wCHV(nwBnrType)) {
            NetworkStateUIManager networkStateUIManager = new NetworkStateUIManager(this, showNoInternet, showSlowInternet, nwBnrType, initialDelay);
            getLifecycle().eszJ2B0a(networkStateUIManager);
            this.networkStateUIManager = networkStateUIManager;
        }
    }

    public void showNoInternetBanner(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        runnable.run();
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        ComponentName component;
        if (intent != null && (component = intent.getComponent()) != null) {
            String className = component.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            if (StringsKt.contains$default((CharSequence) className, (CharSequence) "AJRMainActivity", false, 2, (Object) null)) {
                intent.addFlags(603979776);
            }
        }
        csdTuPIG(intent, 0);
        super.startActivity(intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int requestCode) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        csdTuPIG(intent, requestCode);
        super.startActivityForResult(intent, requestCode);
    }

    public final void tsmgBj0M() {
        long longExtra = getIntent().getLongExtra(SFMiYa.EXTRA_OAUTH_APP_PUSHED_BG_TIMER, 0L);
        if (longExtra > 0) {
            appPushedInBackgroundTimeInMillis = longExtra;
        }
        Jgaqro jgaqro = Jgaqro.eszJ2B0a;
        if (jgaqro.eszJ2B0a().mK94T()) {
            String strPuVo4fuE = puVo4fuE();
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            if (StringsKt.contains$default((CharSequence) strPuVo4fuE, (CharSequence) simpleName, false, 2, (Object) null)) {
                if (appPushedInBackgroundTimeInMillis <= 0 || isAppLockAsked) {
                    if (activityCount != 0 || isAppLockAsked || jgaqro.eszJ2B0a().hOK23P5(this, true)) {
                        return;
                    }
                    onThirdPartyPaymentAppLockVerificationStarting();
                    PEHS84h pEHS84hEszJ2B0a = jgaqro.eszJ2B0a();
                    int i10 = this.REQUEST_CODE_VERIFY_LOCK;
                    String simpleName2 = getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                    pEHS84hEszJ2B0a.egsKh(this, i10, simpleName2, Boolean.TRUE);
                    return;
                }
                if (System.currentTimeMillis() - appPushedInBackgroundTimeInMillis <= jgaqro.eszJ2B0a().c1pvtY() * 1000 && jgaqro.eszJ2B0a().hOK23P5(this, true)) {
                    appPushedInBackgroundTimeInMillis = 0L;
                    return;
                }
                onThirdPartyPaymentAppLockVerificationStarting();
                PEHS84h pEHS84hEszJ2B0a2 = jgaqro.eszJ2B0a();
                int i11 = this.REQUEST_CODE_VERIFY_LOCK;
                String simpleName3 = getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName3, "getSimpleName(...)");
                pEHS84hEszJ2B0a2.egsKh(this, i11, simpleName3, Boolean.TRUE);
            }
        }
    }

    public final void vZVj6pRS() {
        if (getClass().getSimpleName().equals("OAuthMainActivity")) {
            doIntegrityChecks();
        }
        if (pVONR3()) {
            return;
        }
        doIntegrityChecks();
    }

    public final void wAaBOFLE() {
        if (this.eventFluxJob != null) {
            return;
        }
        this.eventFluxJob = com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.rJCQt16(this, CollectionsKt.mutableListOf(EventType.APP_IN_FOREGROUND, EventType.APP_IN_BACKGROUND), new Function1() { // from class: Mb.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PaytmActivity.c7h0nDNJ((com.paytm.eventflux.sdk.MY3jR) obj));
            }
        }, new Function1() { // from class: Mb.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PaytmActivity.sTQ00MK(this.njNibPNp, (com.paytm.eventflux.sdk.MY3jR) obj));
            }
        });
    }

    public final boolean x2wCHV(int nwBnrType) {
        boolean z10 = true;
        if (((nwBnrType != 0 && nwBnrType != 1 && nwBnrType != -1) || !getClass().getSimpleName().equals("AJRMainActivity")) && nwBnrType != 2 && nwBnrType != -2) {
            z10 = false;
        }
        Objects.toString(getTheme());
        return z10;
    }

    public final void yTRok27e(Activity paytmActivity) {
        if (pVONR3()) {
            return;
        }
        PEHS84h pEHS84hEszJ2B0a = Jgaqro.eszJ2B0a.eszJ2B0a();
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        pEHS84hEszJ2B0a.gOqrBax(paytmActivity, simpleName);
    }

    public void onThirdPartyPaymentAppLockVerificationStarting() {
    }
}
