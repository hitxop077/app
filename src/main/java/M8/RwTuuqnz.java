package M8;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.ppssdk.R0;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.util.BankMTPpsConstants;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class RwTuuqnz extends RecyclerView.AXWzg4r {
    public final /* synthetic */ VxC6IxVA eszJ2B0a;

    public RwTuuqnz(VxC6IxVA vxC6IxVA) {
        this.eszJ2B0a = vxC6IxVA;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
    public final void onScrolled(RecyclerView recyclerView, int i10, int i11) {
        Context context;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i10, i11);
        if (i11 > 0) {
            R0 r10 = this.eszJ2B0a.fdmP9GD;
            if (r10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("analyticsViewModel");
                r10 = null;
            }
            if (!r10.njNibPNp) {
                Context context2 = this.eszJ2B0a.getContext();
                if (context2 != null) {
                    VxC6IxVA vxC6IxVA = this.eszJ2B0a;
                    R0 r11 = vxC6IxVA.fdmP9GD;
                    if (r11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("analyticsViewModel");
                        r11 = null;
                    }
                    BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = vxC6IxVA.gmzPK;
                    r11.getClass();
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter("PPS_up_scroll_impression", "eventDescription");
                    Ctz0A ctz0AEszJ2B0a = new Ctz0A("PPS_up_scroll_impression").eLbhX59K("event_action", "PPS_up_scroll_impression").eLbhX59K("screenName", "mt_post_txn_screen_sdk").eszJ2B0a(BankMTPpsConstants.INSTANCE.getVerticalName(bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getSource() : null));
                    BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
                    ctz0AEszJ2B0a.eLbhX59K("event_category", bankMTPpsUtils.getEventCategory(bankPPSPostTransactionUIDataModel)).aXYSYCVY(bankMTPpsUtils.getPaymentMode(bankPPSPostTransactionUIDataModel), 1).aXYSYCVY(bankMTPpsUtils.getPaymentCategory(bankPPSPostTransactionUIDataModel), 2).aXYSYCVY(bankMTPpsUtils.getPaymentStatus(bankPPSPostTransactionUIDataModel), 3).aXYSYCVY(bankMTPpsUtils.getTxnType(bankPPSPostTransactionUIDataModel), 4).aXYSYCVY(bankMTPpsUtils.getErrorCode(bankPPSPostTransactionUIDataModel), 5);
                    r11.njNibPNp = true;
                    return;
                }
                return;
            }
        }
        if (i11 < 0) {
            R0 r12 = this.eszJ2B0a.fdmP9GD;
            if (r12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("analyticsViewModel");
                r12 = null;
            }
            if (r12.vo5p9AUA || (context = this.eszJ2B0a.getContext()) == null) {
                return;
            }
            VxC6IxVA vxC6IxVA2 = this.eszJ2B0a;
            R0 r13 = vxC6IxVA2.fdmP9GD;
            if (r13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("analyticsViewModel");
                r13 = null;
            }
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = vxC6IxVA2.gmzPK;
            r13.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter("PPS_down_scroll_impression", "eventDescription");
            Ctz0A ctz0AEszJ2B0a2 = new Ctz0A("PPS_down_scroll_impression").eLbhX59K("event_action", "PPS_down_scroll_impression").eLbhX59K("screenName", "mt_post_txn_screen_sdk").eszJ2B0a(BankMTPpsConstants.INSTANCE.getVerticalName(bankPPSPostTransactionUIDataModel2 != null ? bankPPSPostTransactionUIDataModel2.getSource() : null));
            BankMTPpsUtils bankMTPpsUtils2 = BankMTPpsUtils.INSTANCE;
            ctz0AEszJ2B0a2.eLbhX59K("event_category", bankMTPpsUtils2.getEventCategory(bankPPSPostTransactionUIDataModel2)).aXYSYCVY(bankMTPpsUtils2.getPaymentMode(bankPPSPostTransactionUIDataModel2), 1).aXYSYCVY(bankMTPpsUtils2.getPaymentCategory(bankPPSPostTransactionUIDataModel2), 2).aXYSYCVY(bankMTPpsUtils2.getPaymentStatus(bankPPSPostTransactionUIDataModel2), 3).aXYSYCVY(bankMTPpsUtils2.getTxnType(bankPPSPostTransactionUIDataModel2), 4).aXYSYCVY(bankMTPpsUtils2.getErrorCode(bankPPSPostTransactionUIDataModel2), 5);
            r13.vo5p9AUA = true;
        }
    }
}
