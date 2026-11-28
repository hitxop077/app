package net.one97.paytm.passbook.uthdetails;

import Mg.PaymentHistoryTransactionItems;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import net.one97.paytm.passbook.ptl.utility.ppsevent.PPSUtility;
import net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/passbook/uthdetails/TransactionDetailsV2Activity;", "Lnet/one97/paytm/passbook/base/BaseActivity;", "<init>", "()V", "", "color", "", "isLightStatusBar", "", "handleChangeStatusBarColorActivity", "(IZ)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lnet/one97/paytm/passbook/uthdetails/viewmodel/TransactionDetailsV2VM;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lnet/one97/paytm/passbook/uthdetails/viewmodel/TransactionDetailsV2VM;", "viewModel", "Companion", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@AndroidEntryPoint
public final class TransactionDetailsV2Activity extends Hilt_TransactionDetailsV2Activity {

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = new androidx.lifecycle.D4KLUvX(Reflection.getOrCreateKotlinClass(TransactionDetailsV2VM.class), new LNd998w(this), new RFQ3AA8(this), new N1vNRFSd(null, this));

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements net.one97.paytm.passbook.uthdetails.N1vNRFSd {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.passbook.uthdetails.N1vNRFSd
        public void aXYSYCVY(String str, String str2, String str3, String str4, long j10, boolean z10) {
            Intent intent = new Intent(TransactionDetailsV2Activity.this, (Class<?>) TransactionDetailsV2Activity.class);
            intent.putExtra("txnId", str);
            intent.putExtra(CJRConstants.EXTRA_STREAM_SOURCE, str2);
            intent.putExtra("passbookType", "uth_detail");
            intent.putExtra("openSource", "uth_detail");
            intent.putExtra(CJRConstants.PASS_DATE_TIME_LABEL_KEY, j10);
            intent.putExtra("txnDate", net.one97.paytm.passbook.utility.RNKsLmd.rrOpSI(str4));
            intent.putExtra(CJRConstants.PASS_IS_CACHE_CHECK_DETAIL_KEY, z10);
            TransactionDetailsV2Activity.this.startActivity(intent);
        }

        @Override // net.one97.paytm.passbook.uthdetails.N1vNRFSd
        public void eszJ2B0a(int i10, boolean z10) {
            TransactionDetailsV2Activity.this.handleChangeStatusBarColorActivity(i10, z10);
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
        public final androidx.lifecycle.PNhZ1c invoke() {
            return this.$this_viewModels.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.uthdetails.TransactionDetailsV2Activity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(PaymentHistoryTransactionItems paymentHistoryTransactionItems, Intent intent, String str, String passbookType) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intrinsics.checkNotNullParameter(passbookType, "passbookType");
            intent.addFlags(67108864);
            if (paymentHistoryTransactionItems != null) {
                intent.putExtra("txnId", paymentHistoryTransactionItems.getTxnId());
                intent.putExtra("txnDate", paymentHistoryTransactionItems.getTxnDate());
                intent.putExtra(CJRConstants.EXTRA_STREAM_SOURCE, paymentHistoryTransactionItems.getStreamSource());
                if (Intrinsics.areEqual(PPSUtility.eszJ2B0a.zDWsfFRp(paymentHistoryTransactionItems.getVerticalID()), net.one97.paytm.passbook.ptl.utility.ppsevent.AAnYcst.MY3jR.eszJ2B0a)) {
                    intent.putExtra("PASS_IS_PPS_EVENT", paymentHistoryTransactionItems.getVerticalID());
                    intent.putExtra("passbookType", "pps_passbook");
                } else {
                    intent.putExtra("passbookType", passbookType);
                }
                intent.putExtra("openSource", passbookType);
                intent.putExtra(CJRConstants.PASS_UTH_METADATA_KEY, str);
                intent.putExtra(CJRConstants.PASS_DATE_TIME_LABEL_KEY, paymentHistoryTransactionItems.getTxnDate());
            }
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Function0 function0, ComponentActivity componentActivity) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.lifecycle.KpPYc30.RFQ3AA8 invoke() {
            return this.$this_viewModels.getDefaultViewModelProviderFactory();
        }
    }

    public final TransactionDetailsV2VM getViewModel() {
        return (TransactionDetailsV2VM) this.viewModel.getValue();
    }

    public final void handleChangeStatusBarColorActivity(int color, boolean isLightStatusBar) {
        setCustomStatusBarColor(color);
    }

    @Override // net.one97.paytm.passbook.uthdetails.Hilt_TransactionDetailsV2Activity, net.one97.paytm.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(net.one97.paytm.passbook.VI3TfJlk.activity_transaction_new_details_v2);
        handleChangeStatusBarColorActivity(net.one97.paytm.passbook.utility.UvR31Td.dUI84(this, net.one97.paytm.passbook.Bv3FS.surface1), !net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.osx7Pl0E());
        getSupportFragmentManager().rtsRj().oyaOvpOs(net.one97.paytm.passbook.U080F.detailsV3Fragment, TransactionDetailsV2Fragment.Companion.aXYSYCVY(TransactionDetailsV2Fragment.INSTANCE, getIntent(), new AAnYcst(), null, 4, null)).qLLw0g();
    }
}
