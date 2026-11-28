package p300jo;

import Mj.UpiMultiPspBankAccount;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.Lx1jI;
import net.one97.paytm.upi.databinding.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RFQ3AA8 extends RecyclerView.GMtmhHQ {
    public UpiMultiPspBankAccount gmzPK;
    public final View njNibPNp;
    public final UvR31Td vo5p9AUA;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.njNibPNp = itemView;
        UvR31Td uvR31TdEszJ2B0a = UvR31Td.eszJ2B0a(itemView);
        Intrinsics.checkNotNullExpressionValue(uvR31TdEszJ2B0a, "bind(...)");
        this.vo5p9AUA = uvR31TdEszJ2B0a;
    }

    public final UvR31Td bsO5Vo() {
        return this.vo5p9AUA;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0088  */
    public final void n84TFkA9(UpiMultiPspBankAccount bankAccount, boolean z10, boolean z11, boolean z12) {
        Context context;
        int i10;
        String string;
        Intrinsics.checkNotNullParameter(bankAccount, "bankAccount");
        sMxPLer(bankAccount);
        String string2 = bankAccount.getBank() + " " + bankAccount.getDisplayAccountNumber();
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string2, '-', 0, false, 6, (Object) null);
        if (iIndexOf$default != -1) {
            StringBuilder sb2 = new StringBuilder(string2);
            sb2.insert(iIndexOf$default + 1, ' ');
            string2 = sb2.toString();
        }
        this.vo5p9AUA.vskcqLTQ.setText(string2);
        if (!UpiGTMLoader.pv6OM().oZ7qYn()) {
            this.vo5p9AUA.getRoot().setAlpha(1.0f);
            LinearLayout bankSubTextContainer = this.vo5p9AUA.zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(bankSubTextContainer, "bankSubTextContainer");
            ZKBAd.eszJ2B0a(bankSubTextContainer);
        } else if (StringsKt.equals(UpiGTMLoader.pv6OM().nhkrxQ(), bankAccount.getIfsc(), true)) {
            LinearLayout bankSubTextContainer2 = this.vo5p9AUA.zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(bankSubTextContainer2, "bankSubTextContainer");
            ZKBAd.osx7Pl0E(bankSubTextContainer2);
            TextView textView = this.vo5p9AUA.pz7TsV;
            if (z12) {
                context = this.njNibPNp.getContext();
                if (context != null) {
                    i10 = Gyx10a.upi_select_default_not_support_warning_change_it;
                    string = context.getString(i10);
                } else {
                    string = null;
                }
            } else {
                context = this.njNibPNp.getContext();
                if (context != null) {
                    i10 = Gyx10a.upi_select_default_not_support_warning;
                    string = context.getString(i10);
                } else {
                    string = null;
                }
            }
            textView.setText(string);
            this.vo5p9AUA.fdmP9GD.setAlpha(0.5f);
            this.vo5p9AUA.vskcqLTQ.setAlpha(0.5f);
            this.vo5p9AUA.gmzPK.setAlpha(0.5f);
        } else {
            this.vo5p9AUA.getRoot().setAlpha(1.0f);
            LinearLayout bankSubTextContainer3 = this.vo5p9AUA.zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(bankSubTextContainer3, "bankSubTextContainer");
            ZKBAd.eszJ2B0a(bankSubTextContainer3);
        }
        VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
        Context context2 = this.vo5p9AUA.vo5p9AUA.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context2).bJd1xA("TPAP_UPI", "/mt_settingspage"), bankAccount.getLogoUrl(), null, 2, null);
        int i11 = Lx1jI.ic_mt_default_bank;
        VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i11)).zPJpxWz(Integer.valueOf(i11)), this.vo5p9AUA.vo5p9AUA, null, 2, null);
        this.vo5p9AUA.gmzPK.setChecked(z10);
        this.vo5p9AUA.xINpNt2d.setVisibility(z11 ? 0 : 8);
    }

    public final void sMxPLer(UpiMultiPspBankAccount upiMultiPspBankAccount) {
        Intrinsics.checkNotNullParameter(upiMultiPspBankAccount, "<set-?>");
        this.gmzPK = upiMultiPspBankAccount;
    }
}
