package M8;

import com.paytmbank.ppssdk.helper.BankPPSMtPPSGTMHelper;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.ppsEnum.BanKPPSBottomLogoType;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class SSStvurU implements kotlinx.coroutines.flow.JQAVH {
    public final /* synthetic */ VxC6IxVA njNibPNp;

    public SSStvurU(VxC6IxVA vxC6IxVA) {
        this.njNibPNp = vxC6IxVA;
    }

    @Override // kotlinx.coroutines.flow.JQAVH
    public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
        return eszJ2B0a(((Boolean) obj).booleanValue());
    }

    public final Unit eszJ2B0a(boolean z10) {
        ArrayList<String> bottomLogos;
        ArrayList<String> bottomLogos2;
        ArrayList<String> bottomLogos3;
        ArrayList<String> bottomLogos4;
        boolean zIsProcessingBottomThemeEnabled = BankPPSMtPPSGTMHelper.INSTANCE.isProcessingBottomThemeEnabled();
        AEY8zQq aEY8zQq = null;
        if (!z10 || zIsProcessingBottomThemeEnabled) {
            VxC6IxVA vxC6IxVA = this.njNibPNp;
            AEY8zQq aEY8zQq2 = vxC6IxVA.vo5p9AUA;
            if (aEY8zQq2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aEY8zQq2 = null;
            }
            aEY8zQq2.zYD7SXW6.vo5p9AUA.setVisibility(8);
            AEY8zQq aEY8zQq3 = vxC6IxVA.vo5p9AUA;
            if (aEY8zQq3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aEY8zQq3 = null;
            }
            aEY8zQq3.zYD7SXW6.fdmP9GD.setVisibility(8);
            AEY8zQq aEY8zQq4 = vxC6IxVA.vo5p9AUA;
            if (aEY8zQq4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aEY8zQq4 = null;
            }
            aEY8zQq4.zYD7SXW6.gmzPK.setVisibility(8);
            AEY8zQq aEY8zQq5 = vxC6IxVA.vo5p9AUA;
            if (aEY8zQq5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aEY8zQq = aEY8zQq5;
            }
            aEY8zQq.zYD7SXW6.zYD7SXW6.setVisibility(8);
        } else {
            VxC6IxVA vxC6IxVA2 = this.njNibPNp;
            AEY8zQq aEY8zQq6 = vxC6IxVA2.vo5p9AUA;
            if (aEY8zQq6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aEY8zQq6 = null;
            }
            aEY8zQq6.zYD7SXW6.vo5p9AUA.setVisibility(0);
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = vxC6IxVA2.gmzPK;
            if (bankPPSPostTransactionUIDataModel != null && (bottomLogos4 = bankPPSPostTransactionUIDataModel.getBottomLogos()) != null) {
                bottomLogos4.size();
            }
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = vxC6IxVA2.gmzPK;
            if (bankPPSPostTransactionUIDataModel2 == null || (bottomLogos3 = bankPPSPostTransactionUIDataModel2.getBottomLogos()) == null || !bottomLogos3.contains("PPBL")) {
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel3 = vxC6IxVA2.gmzPK;
                if (bankPPSPostTransactionUIDataModel3 == null || (bottomLogos2 = bankPPSPostTransactionUIDataModel3.getBottomLogos()) == null || !bottomLogos2.contains("PPBL_UPI")) {
                    BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel4 = vxC6IxVA2.gmzPK;
                    if (bankPPSPostTransactionUIDataModel4 == null || (bottomLogos = bankPPSPostTransactionUIDataModel4.getBottomLogos()) == null || !bottomLogos.contains("PPBL_UPI_RUPAY")) {
                        AEY8zQq aEY8zQq7 = vxC6IxVA2.vo5p9AUA;
                        if (aEY8zQq7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            aEY8zQq = aEY8zQq7;
                        }
                        BankPpsExtensions.INSTANCE.gone(aEY8zQq.zYD7SXW6.fdmP9GD);
                        vxC6IxVA2.d();
                    } else {
                        vxC6IxVA2.oXxpXY(BanKPPSBottomLogoType.PPBL_UPI_RUPAY);
                    }
                } else {
                    vxC6IxVA2.oXxpXY(BanKPPSBottomLogoType.PPBL_UPI);
                }
            } else {
                vxC6IxVA2.oXxpXY(BanKPPSBottomLogoType.PPBL);
            }
        }
        return Unit.INSTANCE;
    }
}
