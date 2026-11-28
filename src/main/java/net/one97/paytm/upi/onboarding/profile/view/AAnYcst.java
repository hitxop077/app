package net.one97.paytm.upi.onboarding.profile.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0018\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/upi/onboarding/profile/view/AAnYcst;", "Lsd/W7Cnq5;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "njNibPNp", "Ljava/lang/String;", "getTotalBalance", "()Ljava/lang/String;", "oXxpXY", "(Ljava/lang/String;)V", "totalBalance", "vo5p9AUA", "getAvailableBalance", "dxmdhl6", PayUtility.AVAILABLE_BALANCE, "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AAnYcst extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String totalBalance;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String availableBalance;

    public static final void wPmIc(AAnYcst aAnYcst, View view) {
        aAnYcst.dismiss();
    }

    public final void dxmdhl6(String str) {
        this.availableBalance = str;
    }

    public final void oXxpXY(String str) {
        this.totalBalance = str;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(SFMiYa.fragment_account_balance_breakup, container, false);
        TextView textView = (TextView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.tv_available_bal);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        int i10 = Gyx10a.rs_str;
        String string = getString(i10, net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(this.availableBalance));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        TextView textView2 = (TextView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.tv_total_bal);
        String string2 = getString(i10, net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(this.totalBalance));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView2.setText(str2);
        ((ImageView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.upi_close_button)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.upi.onboarding.profile.view.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AAnYcst.wPmIc(this.njNibPNp, view);
            }
        });
        try {
            String str3 = this.totalBalance;
            double d10 = 0.0d;
            if (str3 != null) {
                double d11 = Double.parseDouble(str3);
                String str4 = this.availableBalance;
                d10 = d11 - (str4 != null ? Double.parseDouble(str4) : 0.0d);
            }
            TextView textView3 = (TextView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.tv_bal_on_hold);
            String string3 = getString(i10, String.valueOf(d10));
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String str5 = String.format(string3, Arrays.copyOf(new Object[0], 0));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            textView3.setText(str5);
            return viewInflate;
        } catch (NumberFormatException e10) {
            ZKBAd.zDWsfFRp(e10);
            return viewInflate;
        }
    }
}
