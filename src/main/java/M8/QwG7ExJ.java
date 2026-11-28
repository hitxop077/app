package M8;

import android.widget.ImageView;
import android.widget.LinearLayout;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.ppsEnum.BanKPPSBottomLogoType;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class QwG7ExJ extends SFBaseViewHolder {
    public final /* synthetic */ NkLCk njNibPNp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QwG7ExJ(NkLCk nkLCk, FL9zl3 binding) {
        super(binding.njNibPNp);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.njNibPNp = nkLCk;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public final void doBinding(View view) {
        LinearLayout linearLayout;
        ArrayList<String> bottomLogos;
        ArrayList<String> bottomLogos2;
        ArrayList<String> bottomLogos3;
        ArrayList<String> bottomLogos4;
        ArrayList<String> bottomLogos5;
        ArrayList<String> bottomLogos6;
        ArrayList<String> bottomLogos7;
        ArrayList<String> bottomLogos8;
        ArrayList<String> bottomLogos9;
        LinearLayout linearLayout2;
        ArrayList<String> bottomLogos10;
        ArrayList<String> bottomLogos11;
        NkLCk nkLCk = this.njNibPNp;
        nkLCk.getClass();
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = nkLCk.vskcqLTQ;
        if (bankPPSPostTransactionUIDataModel != null && (bottomLogos11 = bankPPSPostTransactionUIDataModel.getBottomLogos()) != null) {
            bottomLogos11.size();
        }
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = nkLCk.vskcqLTQ;
        if (bankPPSPostTransactionUIDataModel2 == null || (bottomLogos10 = bankPPSPostTransactionUIDataModel2.getBottomLogos()) == null || !bottomLogos10.contains("PPBL")) {
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel3 = nkLCk.vskcqLTQ;
            if (bankPPSPostTransactionUIDataModel3 == null || (bottomLogos2 = bankPPSPostTransactionUIDataModel3.getBottomLogos()) == null || !bottomLogos2.contains("PPBL_UPI")) {
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel4 = nkLCk.vskcqLTQ;
                if (bankPPSPostTransactionUIDataModel4 == null || (bottomLogos = bankPPSPostTransactionUIDataModel4.getBottomLogos()) == null || !bottomLogos.contains("PPBL_UPI_RUPAY")) {
                    FL9zl3 fL9zl3 = nkLCk.gmzPK;
                    if (fL9zl3 != null && (linearLayout = fL9zl3.fdmP9GD) != null) {
                        BankPpsExtensions.INSTANCE.gone(linearLayout);
                    }
                    nkLCk.nyeBEo();
                } else {
                    nkLCk.eImdmIyv(BanKPPSBottomLogoType.PPBL_UPI_RUPAY);
                }
            } else {
                nkLCk.eImdmIyv(BanKPPSBottomLogoType.PPBL_UPI);
            }
        } else {
            nkLCk.eImdmIyv(BanKPPSBottomLogoType.PPBL);
        }
        FL9zl3 fL9zl4 = nkLCk.gmzPK;
        if (fL9zl4 != null && (linearLayout2 = fL9zl4.vo5p9AUA) != null) {
            linearLayout2.setPadding(nkLCk.xnFvJEz, nkLCk.zigsCJW, nkLCk.bBHqyf, nkLCk.ca3iT);
        }
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel5 = nkLCk.vskcqLTQ;
        if (((bankPPSPostTransactionUIDataModel5 == null || (bottomLogos9 = bankPPSPostTransactionUIDataModel5.getBottomLogos()) == null) ? 0 : bottomLogos9.size()) == 1) {
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel6 = nkLCk.vskcqLTQ;
            if (!((bankPPSPostTransactionUIDataModel6 == null || (bottomLogos8 = bankPPSPostTransactionUIDataModel6.getBottomLogos()) == null || !bottomLogos8.contains("PPBL")) ? false : true)) {
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel7 = nkLCk.vskcqLTQ;
                if (!((bankPPSPostTransactionUIDataModel7 == null || (bottomLogos7 = bankPPSPostTransactionUIDataModel7.getBottomLogos()) == null || !bottomLogos7.contains("PPBL_UPI")) ? false : true)) {
                    BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel8 = nkLCk.vskcqLTQ;
                    if (!((bankPPSPostTransactionUIDataModel8 == null || (bottomLogos6 = bankPPSPostTransactionUIDataModel8.getBottomLogos()) == null || !bottomLogos6.contains("PPBL_UPI_RUPAY")) ? false : true)) {
                        return;
                    }
                }
            }
            FL9zl3 fL9zl5 = nkLCk.gmzPK;
            if (fL9zl5 != null) {
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel9 = nkLCk.vskcqLTQ;
                if ((bankPPSPostTransactionUIDataModel9 == null || (bottomLogos5 = bankPPSPostTransactionUIDataModel9.getBottomLogos()) == null || !bottomLogos5.contains("PPBL")) ? false : true) {
                    nkLCk.eImdmIyv(BanKPPSBottomLogoType.PPBL);
                } else {
                    BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel10 = nkLCk.vskcqLTQ;
                    if ((bankPPSPostTransactionUIDataModel10 == null || (bottomLogos4 = bankPPSPostTransactionUIDataModel10.getBottomLogos()) == null || !bottomLogos4.contains("PPBL_UPI")) ? false : true) {
                        nkLCk.eImdmIyv(BanKPPSBottomLogoType.PPBL_UPI);
                    } else {
                        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel11 = nkLCk.vskcqLTQ;
                        if ((bankPPSPostTransactionUIDataModel11 == null || (bottomLogos3 = bankPPSPostTransactionUIDataModel11.getBottomLogos()) == null || !bottomLogos3.contains("PPBL_UPI_RUPAY")) ? false : true) {
                            nkLCk.eImdmIyv(BanKPPSBottomLogoType.PPBL_UPI_RUPAY);
                        }
                    }
                }
                BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
                ImageView ivPciDssLogoPostTxn = fL9zl5.zYD7SXW6;
                Intrinsics.checkNotNullExpressionValue(ivPciDssLogoPostTxn, "ivPciDssLogoPostTxn");
                bankPpsExtensions.gone(ivPciDssLogoPostTxn);
                ImageView ivIsoLogoPostTxn = fL9zl5.gmzPK;
                Intrinsics.checkNotNullExpressionValue(ivIsoLogoPostTxn, "ivIsoLogoPostTxn");
                bankPpsExtensions.gone(ivIsoLogoPostTxn);
            }
        }
    }
}
