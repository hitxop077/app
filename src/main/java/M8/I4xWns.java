package M8;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import com.paytmbank.ppssdk.view.fragments.BankPPSMinimalisticBottomSheetDialogFragment;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.view.viewmodel.SingleEventLiveData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class I4xWns extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VxC6IxVA f310a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I4xWns(VxC6IxVA vxC6IxVA, Continuation continuation) {
        super(2, continuation);
        this.f310a = vxC6IxVA;
    }

    public static final Unit a(VxC6IxVA vxC6IxVA, Boolean bool) {
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel;
        FragmentManager supportFragmentManager;
        if (bool.booleanValue()) {
            int i10 = VxC6IxVA.dNE3s;
            FragmentActivity activity = vxC6IxVA.getActivity();
            if (((activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) ? null : supportFragmentManager.iQPti(BankPPSMinimalisticBottomSheetDialogFragment.TAG)) == null) {
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = vxC6IxVA.gmzPK;
                if ((bankPPSPostTransactionUIDataModel2 != null ? bankPPSPostTransactionUIDataModel2.getBankPPSTxnMeta() : null) != null && (bankPPSPostTransactionUIDataModel = vxC6IxVA.gmzPK) != null) {
                    BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
                    String dateFromMiliSeconds = bankMTPpsUtils.getDateFromMiliSeconds(Long.valueOf(Long.parseLong(bankPPSPostTransactionUIDataModel.getTimeStamp())), "dd MMM yyyy , hh:mm aa");
                    FragmentActivity activity2 = vxC6IxVA.getActivity();
                    bankMTPpsUtils.loadBottomSheetFragment(bankPPSPostTransactionUIDataModel, BankPPSMinimalisticBottomSheetDialogFragment.TAG, dateFromMiliSeconds, activity2 != null ? activity2.getSupportFragmentManager() : null, true);
                }
            }
        } else {
            int i11 = VxC6IxVA.dNE3s;
            vxC6IxVA.getClass();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new I4xWns(this.f310a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new I4xWns(this.f310a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.f310a.xINpNt2d;
        if (bankPPSPostTxnEventSharedViewModelBankPPS == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
            bankPPSPostTxnEventSharedViewModelBankPPS = null;
        }
        SingleEventLiveData<Boolean> bottomSheetStatus = bankPPSPostTxnEventSharedViewModelBankPPS.getBottomSheetStatus();
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = this.f310a.getViewLifecycleOwner();
        final VxC6IxVA vxC6IxVA = this.f310a;
        bottomSheetStatus.observe(viewLifecycleOwner, new YcfoFJkg(new Function1() { // from class: M8.Pp7Xv6vv
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return I4xWns.a(vxC6IxVA, (Boolean) obj2);
            }
        }));
        return Unit.INSTANCE;
    }
}
