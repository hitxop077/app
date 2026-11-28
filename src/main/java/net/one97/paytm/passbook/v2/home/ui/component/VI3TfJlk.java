package net.one97.paytm.passbook.v2.home.ui.component;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class VI3TfJlk {
    public static final VI3TfJlk eszJ2B0a = new VI3TfJlk();

    public final View aXYSYCVY(Context context, String availableLimit, String outstanding) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(availableLimit, "availableLimit");
        Intrinsics.checkNotNullParameter(outstanding, "outstanding");
        View viewInflate = LayoutInflater.from(context).inflate(net.one97.paytm.passbook.VI3TfJlk.pb_layout_tooltip_combined_balance_v3, (ViewGroup) null, false);
        TextView textView = (TextView) viewInflate.findViewById(net.one97.paytm.passbook.U080F.pb_cb_avl_value);
        if (textView != null) {
            textView.setText(availableLimit);
        }
        TextView textView2 = (TextView) viewInflate.findViewById(net.one97.paytm.passbook.U080F.pb_cb_out_value);
        if (textView2 != null) {
            textView2.setText(outstanding);
        }
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    public final Nc.VI3TfJlk eszJ2B0a(Context context, View contentView, View anchor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        return new Nc.VI3TfJlk.MY3jR(context, contentView, anchor).osx7Pl0E(Nc.MY3jR.CENTER).dUI84(Nc.AAnYcst.CUSTOM_VIEW_FLOATING).qLLw0g(Nc.ECK8f.BOTTOM).aXYSYCVY(false).zDWsfFRp(Kc.AAnYcst.surface3, Kc.AAnYcst.borderNeutralWeak).eszJ2B0a();
    }
}
