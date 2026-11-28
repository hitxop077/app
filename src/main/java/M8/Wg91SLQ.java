package M8;

import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.BankPPSShareReceipt;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnViewModelBankPPS;
import com.paytmbank.ppssdk.widget.BankPPSShareView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Wg91SLQ implements kotlinx.coroutines.flow.JQAVH {
    public final /* synthetic */ VxC6IxVA njNibPNp;

    public Wg91SLQ(VxC6IxVA vxC6IxVA) {
        this.njNibPNp = vxC6IxVA;
    }

    public static final void ivfTYNl(VxC6IxVA vxC6IxVA, BankPPSShareReceipt bankPPSShareReceipt) {
        FragmentActivity activity = vxC6IxVA.getActivity();
        if (activity != null) {
            BankPPSPostTxnViewModelBankPPS bankPPSPostTxnViewModelBankPPS = vxC6IxVA.zYD7SXW6;
            AEY8zQq aEY8zQq = null;
            if (bankPPSPostTxnViewModelBankPPS == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bankPPSPostTxnViewModelBankPPS = null;
            }
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = vxC6IxVA.gmzPK;
            AEY8zQq aEY8zQq2 = vxC6IxVA.vo5p9AUA;
            if (aEY8zQq2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aEY8zQq = aEY8zQq2;
            }
            BankPPSShareView shareView = aEY8zQq.sRtu3PUY;
            Intrinsics.checkNotNullExpressionValue(shareView, "shareView");
            bankPPSPostTxnViewModelBankPPS.sharePaymentScreenShot(activity, bankPPSPostTransactionUIDataModel, shareView, bankPPSShareReceipt);
        }
    }

    @Override // kotlinx.coroutines.flow.JQAVH
    public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
        return eszJ2B0a();
    }

    public final Unit eszJ2B0a() {
        VxC6IxVA vxC6IxVA = this.njNibPNp;
        AEY8zQq aEY8zQq = vxC6IxVA.vo5p9AUA;
        AEY8zQq aEY8zQq2 = null;
        if (aEY8zQq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq = null;
        }
        aEY8zQq.sRtu3PUY.setData(vxC6IxVA.gmzPK);
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.njNibPNp.xINpNt2d;
        if (bankPPSPostTxnEventSharedViewModelBankPPS == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
            bankPPSPostTxnEventSharedViewModelBankPPS = null;
        }
        final BankPPSShareReceipt bankPPSShareReceipt = (BankPPSShareReceipt) bankPPSPostTxnEventSharedViewModelBankPPS.getBankPPSShareReceiptData().getValue();
        AEY8zQq aEY8zQq3 = this.njNibPNp.vo5p9AUA;
        if (aEY8zQq3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aEY8zQq2 = aEY8zQq3;
        }
        aEY8zQq2.sRtu3PUY.setPayerData(bankPPSShareReceipt);
        Handler handler = new Handler(Looper.getMainLooper());
        final VxC6IxVA vxC6IxVA2 = this.njNibPNp;
        handler.postDelayed(new Runnable() { // from class: M8.AjKBk
            @Override // java.lang.Runnable
            public final void run() {
                Wg91SLQ.ivfTYNl(vxC6IxVA2, bankPPSShareReceipt);
            }
        }, 200L);
        return Unit.INSTANCE;
    }
}
