package net.one97.paytm.v2.features.cashbackoffers.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.utils.XaeRKn;
import net.one97.paytm.vipcashback.activity.AJRCashBackBaseActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/v2/features/cashbackoffers/ui/OfferListActivity;", "Lnet/one97/paytm/vipcashback/activity/AJRCashBackBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "onNewIntent", "(Landroid/content/Intent;)V", "onBackPressed", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "xINpNt2d", "Lnet/one97/paytm/v2/features/cashbackoffers/ui/OfferListActivity;", "context", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OfferListActivity extends AJRCashBackBaseActivity {

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final OfferListActivity context = this;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OfferListActivity.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UvR31Td uvR31TdRtsRj = OfferListActivity.this.getSupportFragmentManager().rtsRj();
            Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
            int i10 = Mp.W7Cnq5.fragmentContainer;
            ZKBAd.Companion companion = ZKBAd.INSTANCE;
            Intent intent = OfferListActivity.this.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            uvR31TdRtsRj.oyaOvpOs(i10, companion.eszJ2B0a(intent, OfferListActivity.this.context));
            uvR31TdRtsRj.qLLw0g();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NAVIGATION_BAR;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ZKBAd zKBAd = (ZKBAd) getSupportFragmentManager().yRhi0ouT(Mp.W7Cnq5.fragmentContainer);
        if (zKBAd != null) {
            Boolean boolJMuFaJ = zKBAd.jMuFaJ();
            if (boolJMuFaJ != null ? boolJMuFaJ.booleanValue() : false) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // net.one97.paytm.vipcashback.activity.AJRCashBackBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
        Uc.AAnYcst.qLLw0g(this, hicDZWELbhX59K != null ? hicDZWELbhX59K.isDarkModeEnabled() : false);
        super.onCreate(savedInstanceState);
        setContentView(Mp.GU39Hcg.activity_offer_list);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new MY3jR(null), 3, null);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        ZKBAd zKBAd = (ZKBAd) supportFragmentManager.yRhi0ouT(Mp.W7Cnq5.fragmentContainer);
        if (zKBAd != null) {
            zKBAd.gOqrBax();
        }
    }
}
