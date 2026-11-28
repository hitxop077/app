package net.one97.paytm.scanner.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.ZKBAd;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.D4KLUvX;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.RNKsLmd;
import com.google.firebase.perf.metrics.Trace;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.base.BaseActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.QRHandler.HicDZW;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.scanner.viewmodel.PaySendWalletViewModel;
import net.one97.paytm.scannpay.R;
import net.one97.paytm.utils.XaeRKn;
import net.one97.storefront.modal.sfcommon.Item;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0015¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0015¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001a\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001d\u0010\u0003J\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\t¢\u0006\u0004\b\"\u0010\u0003J)\u0010'\u001a\u00020\t2\u0006\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010\u00172\u0006\u0010&\u001a\u00020#H\u0000¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\tH\u0000¢\u0006\u0004\b)\u0010\u0003J\u0011\u0010+\u001a\u0004\u0018\u00010*H\u0000¢\u0006\u0004\b+\u0010,R\u001f\u00102\u001a\n -*\u0004\u0018\u00010\u00170\u00178\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001b\u00108\u001a\u0002038FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001a\u0010;\u001a\u00020\u00178\u0006X\u0086D¢\u0006\f\n\u0004\b9\u0010/\u001a\u0004\b:\u00101R\u001b\u0010@\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u00105\u001a\u0004\b>\u0010?R\u001b\u0010D\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u00105\u001a\u0004\bB\u0010CR\u001b\u0010H\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u00105\u001a\u0004\bF\u0010G¨\u0006I"}, d2 = {"Lnet/one97/paytm/scanner/activity/PaySendActivityV2;", "Lnet/one97/paytm/base/BaseActivity;", "<init>", "()V", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "onNewIntent", "(Landroid/content/Intent;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", Item.KEY_TAG, ScanNPayPaymentsConstants.KEY_BUNDLE, "onReLogin", "(Ljava/lang/String;Landroid/os/Bundle;)V", "onDestroy", "onPause", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "initObserver", "", "isFromLogin", "qrCodeId", "isShowInvoke", "unpHX", "(ZLjava/lang/String;Z)V", "c7YX1WU9", "Landroidx/fragment/app/Fragment;", "xINpNt2d", "()Landroidx/fragment/app/Fragment;", "kotlin.jvm.PlatformType", "njNibPNp", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", RkpDetection.RKP_TAG, "Lnet/one97/paytm/scanner/viewmodel/PaySendWalletViewModel;", "vo5p9AUA", "Lkotlin/Lazy;", "xnFvJEz", "()Lnet/one97/paytm/scanner/viewmodel/PaySendWalletViewModel;", "paySendWalletViewModel", "gmzPK", "sRtu3PUY", "requestGeneratorTag", "LBm/MY3jR;", "zYD7SXW6", "fdmP9GD", "()LBm/MY3jR;", "flowDelegate", "LBm/LNd998w;", "ytgMq", "()LBm/LNd998w;", "uiDelegate", "LBm/AAnYcst;", "i2VlO", "()LBm/AAnYcst;", "navigationDelegate", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class PaySendActivityV2 extends BaseActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String TAG = PaySendActivityV2.class.getSimpleName();

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy paySendWalletViewModel = new D4KLUvX(Reflection.getOrCreateKotlinClass(PaySendWalletViewModel.class), new N1vNRFSd(this), new LNd998w(this), new XbU7b(null, this));

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final String requestGeneratorTag = "FJRQRRequestGeneratorFragment";

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy flowDelegate = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.activity.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PaySendActivityV2.gmzPK(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy uiDelegate = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.activity.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PaySendActivityV2.jac3rpKK(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Lazy navigationDelegate = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.activity.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PaySendActivityV2.nhkrxQ(this.njNibPNp);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd {
        public AAnYcst() {
            super(true);
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackPressed() {
            PaySendActivityV2.this.i2VlO().eszJ2B0a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final KpPYc30.RFQ3AA8 invoke() {
            return this.$this_viewModels.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaySendActivityV2.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PaySendActivityV2.this.xnFvJEz().lJEvO();
            net.one97.paytm.common.utils.LNd998w.resetScannerOpenTime(PaySendActivityV2.this);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function0 {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PNhZ1c invoke() {
            return this.$this_viewModels.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public RFQ3AA8(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.$extrasProducer = function0;
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            return (function0 == null || (mY3jR = (giothpj5.MY3jR) function0.invoke()) == null) ? this.$this_viewModels.getDefaultViewModelCreationExtras() : mY3jR;
        }
    }

    public static final Bm.MY3jR gmzPK(PaySendActivityV2 paySendActivityV2) {
        return new Bm.MY3jR(paySendActivityV2);
    }

    public static final Bm.LNd998w jac3rpKK(PaySendActivityV2 paySendActivityV2) {
        return new Bm.LNd998w(paySendActivityV2);
    }

    public static final Bm.AAnYcst nhkrxQ(PaySendActivityV2 paySendActivityV2) {
        return new Bm.AAnYcst(paySendActivityV2);
    }

    public static final Unit qLTwSRg(PaySendActivityV2 paySendActivityV2, Void r10) {
        paySendActivityV2.ytgMq().ivfTYNl();
        return Unit.INSTANCE;
    }

    @Override // net.one97.paytm.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        QrScanSessionLogger.getInstance().setNewTriggerPoint("Scan");
        super.attachBaseContext(newBase);
    }

    public final void c7YX1WU9() {
        ytgMq().dUI84();
    }

    public final Bm.MY3jR fdmP9GD() {
        return (Bm.MY3jR) this.flowDelegate.getValue();
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NONE;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final Bm.AAnYcst i2VlO() {
        return (Bm.AAnYcst) this.navigationDelegate.getValue();
    }

    public final void initObserver() {
        xnFvJEz().getInitRequestGeneratorFragment().observe(this, new RFQ3AA8(new Function1() { // from class: net.one97.paytm.scanner.activity.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PaySendActivityV2.qLTwSRg(this.njNibPNp, (Void) obj);
            }
        }));
    }

    @Override // net.one97.paytm.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        i2VlO().zDWsfFRp(requestCode, resultCode, data);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Trace traceOsx7Pl0E = Y.N1vNRFSd.osx7Pl0E("PaySendActivityV2_onCreate");
        setTheme(p497q7.LNd998w.e13FQ6().booleanValue() ? R.style.Theme_Paytm_ScanPayUI_Dark : R.style.Theme_Paytm_ScanPayUI_Light);
        super.onCreate(savedInstanceState);
        Lx1jI.pYrsb(this, Lx1jI.AAnYcst.Allowed);
        xnFvJEz().xh7Miikf(System.currentTimeMillis());
        setContentView(R.layout.w_activity_pay_send_v2);
        initObserver();
        fdmP9GD().eszJ2B0a(getIntent());
        ytgMq().osx7Pl0E(savedInstanceState);
        Bm.AAnYcst aAnYcstI2VlO = i2VlO();
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        aAnYcstI2VlO.aXYSYCVY(intent);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new MY3jR(null), 2, null);
        getOnBackPressedDispatcher().rjljd6i(this, new AAnYcst());
        traceOsx7Pl0E.stop();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        QrScanSessionLogger.getInstance().destroy();
        net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.eLbhX59K(false, "", 0L, System.currentTimeMillis() - xnFvJEz().getOpenScreenTimeStamp(), 0, null);
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        i2VlO().aXYSYCVY(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        xnFvJEz().cSLNcU(true);
    }

    @Override // net.one97.paytm.base.BaseActivity
    public void onReLogin(String tag, Bundle bundle) {
        fdmP9GD().aXYSYCVY(tag, bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        Trace traceOsx7Pl0E = Y.N1vNRFSd.osx7Pl0E("PaySendActivityV2_onResume");
        super.onResume();
        findViewById(R.id.scan_only_frag_container_ll).setVisibility(0);
        xnFvJEz().pOWyalWZ(System.currentTimeMillis());
        xnFvJEz().sjlceay(true);
        if (xnFvJEz().getResetTimer()) {
            xnFvJEz().ywA25jds();
        }
        if (xnFvJEz().getInitialOpen()) {
            HicDZW.eszJ2B0a.oyaOvpOs(Long.valueOf(System.currentTimeMillis() - xnFvJEz().getActivityOnCreateTimeStamp()));
        }
        xnFvJEz().rjEcYLh(false);
        traceOsx7Pl0E.stop();
    }

    /* JADX INFO: renamed from: sRtu3PUY, reason: from getter */
    public final String getRequestGeneratorTag() {
        return this.requestGeneratorTag;
    }

    public final void unpHX(boolean isFromLogin, String qrCodeId, boolean isShowInvoke) {
        ytgMq().oZ7qYn(isFromLogin, qrCodeId, isShowInvoke);
    }

    public final Fragment xINpNt2d() {
        return getSupportFragmentManager().iQPti(this.TAG);
    }

    public final PaySendWalletViewModel xnFvJEz() {
        return (PaySendWalletViewModel) this.paySendWalletViewModel.getValue();
    }

    public final Bm.LNd998w ytgMq() {
        return (Bm.LNd998w) this.uiDelegate.getValue();
    }
}
