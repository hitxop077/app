package M8;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.paytmbank.ppssdk.C2;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.BankPPSShareToWhatsAppModel;
import com.paytmbank.ppssdk.model.BankPPSUserModel;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnViewModelBankPPS;
import kotlin.NoWhenBranchMatchedException;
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
public final class EzDLb extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VxC6IxVA f293a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EzDLb(VxC6IxVA vxC6IxVA, Continuation continuation) {
        super(2, continuation);
        this.f293a = vxC6IxVA;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009a  */
    public static final Unit a(VxC6IxVA vxC6IxVA, LNd998w lNd998w) {
        boolean z10;
        if (vxC6IxVA.isAdded()) {
            AEY8zQq aEY8zQq = vxC6IxVA.vo5p9AUA;
            if (aEY8zQq == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aEY8zQq = null;
            }
            if (aEY8zQq.njNibPNp.isAttachedToWindow()) {
                if (lNd998w != null) {
                    if (lNd998w instanceof PH21eun) {
                        C2 c10 = ((PH21eun) lNd998w).eszJ2B0a;
                        if (c10 == null) {
                            return Unit.INSTANCE;
                        }
                        try {
                            FragmentActivity activity = vxC6IxVA.getActivity();
                            if (activity != null) {
                                Intent intentELbhX59K = ypmo8tp.AliKj1I.MY3jR.zDWsfFRp(activity).zPJpxWz("image/png").dUI84(c10.gmzPK).oZ7qYn(c10.dNE3s).osx7Pl0E(c10.pz7TsV).rjljd6i(c10.vskcqLTQ).eLbhX59K();
                                Intrinsics.checkNotNullExpressionValue(intentELbhX59K, "createChooserIntent(...)");
                                if (intentELbhX59K.resolveActivity(activity.getPackageManager()) != null) {
                                    activity.startActivity(intentELbhX59K);
                                } else {
                                    BankPpsExtensions.showToast$default(BankPpsExtensions.INSTANCE, activity, DfHk7.bank_pps_no_app_found, 0, 2, (Object) null);
                                }
                                Unit unit = Unit.INSTANCE;
                            }
                        } catch (Exception e10) {
                            e10.getMessage();
                            Unit unit2 = Unit.INSTANCE;
                        }
                    } else {
                        if (!(lNd998w instanceof LWoSaCGL)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        C2 data = ((LWoSaCGL) lNd998w).eszJ2B0a;
                        if (data == null) {
                            return Unit.INSTANCE;
                        }
                        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = vxC6IxVA.gmzPK;
                        if (bankPPSPostTransactionUIDataModel != null) {
                            z10 = bankPPSPostTransactionUIDataModel.getReferOnPaytm();
                        }
                        BankPPSUserModel.Companion.getClass();
                        Intrinsics.checkNotNullParameter(data, "data");
                        String str = data.njNibPNp;
                        String str2 = data.vo5p9AUA;
                        if (str2 == null) {
                            str2 = "";
                        }
                        BankPPSUserModel bankPPSUserModel = new BankPPSUserModel(str, str2, data.xINpNt2d, data.fdmP9GD);
                        Context context = vxC6IxVA.getContext();
                        if (context != null) {
                            BankPPSShareToWhatsAppModel data2 = new BankPPSShareToWhatsAppModel(bankPPSUserModel, data.gmzPK, BankMTPpsUtils.INSTANCE.getShareMessage(context, z10), data.bBHqyf);
                            int i10 = B7egvu.dNE3s;
                            Intrinsics.checkNotNullParameter(data2, "data");
                            B7egvu b7egvu = new B7egvu();
                            Bundle bundle = new Bundle();
                            bundle.putParcelable("SHARE_DETAILS", data2);
                            b7egvu.setArguments(bundle);
                            FragmentActivity activity2 = vxC6IxVA.getActivity();
                            if (activity2 != null) {
                                FragmentManager supportFragmentManager = activity2.getSupportFragmentManager();
                                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                                b7egvu.show(supportFragmentManager, "H2");
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EzDLb(this.f293a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new EzDLb(this.f293a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        BankPPSPostTxnViewModelBankPPS bankPPSPostTxnViewModelBankPPS = this.f293a.zYD7SXW6;
        if (bankPPSPostTxnViewModelBankPPS == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bankPPSPostTxnViewModelBankPPS = null;
        }
        SingleEventLiveData<LNd998w> bankPPSShareMediaFlowHelper = bankPPSPostTxnViewModelBankPPS.getBankPPSShareMediaFlowHelper();
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = this.f293a.getViewLifecycleOwner();
        final VxC6IxVA vxC6IxVA = this.f293a;
        bankPPSShareMediaFlowHelper.observe(viewLifecycleOwner, new YcfoFJkg(new Function1() { // from class: M8.ANdw3bYe
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return EzDLb.a(vxC6IxVA, (LNd998w) obj2);
            }
        }));
        return Unit.INSTANCE;
    }
}
