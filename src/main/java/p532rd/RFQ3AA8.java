package p532rd;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.landingpage.databinding.HomeDebugSettingsLayoutBinding;
import net.one97.paytm.utils.ROakya;
import p229he.LNd998w;
import p229he.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 extends RecyclerView.GMtmhHQ {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(final HomeDebugSettingsLayoutBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        TextView tvdebugSetting = binding.tvdebugSetting;
        Intrinsics.checkNotNullExpressionValue(tvdebugSetting, "tvdebugSetting");
        ROakya rOakya = ROakya.TEXT_NEUTRAL_STRONG;
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        tvdebugSetting.setTextColor(ROakya.resolveColor$default(rOakya, context, LNd998w.color_7E7E7E, null, 4, null));
        ROakya rOakya2 = ROakya.SURFACE_1;
        Context context2 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        tvdebugSetting.setForeground(rOakya2.setCustomForeground(context2, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(30))));
        tvdebugSetting.setOnClickListener(new View.OnClickListener() { // from class: rd.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RFQ3AA8.bsO5Vo(binding, view);
            }
        });
        if (p740yc.RFQ3AA8.eLbhX59K().rJCQt16() || p740yc.RFQ3AA8.eLbhX59K().rjljd6i()) {
            tvdebugSetting.setVisibility(0);
            Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(binding.getRoot().getContext(), XbU7b.home_have_an_issue);
            if (drawableOsx7Pl0E != null) {
                drawableOsx7Pl0E.setBounds(0, 0, p497q7.LNd998w.osx7Pl0E(16), p497q7.LNd998w.osx7Pl0E(16));
            }
            tvdebugSetting.setCompoundDrawables(drawableOsx7Pl0E, null, null, null);
        }
    }

    public static final void bsO5Vo(HomeDebugSettingsLayoutBinding homeDebugSettingsLayoutBinding, View view) {
        p740yc.RFQ3AA8.aXYSYCVY().checkDeepLinking(homeDebugSettingsLayoutBinding.getRoot().getContext(), "paytmmp://debug_setting");
    }
}
