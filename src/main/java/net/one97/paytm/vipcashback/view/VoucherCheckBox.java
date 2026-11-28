package net.one97.paytm.vipcashback.view;

import Mp.GU39Hcg;
import Mp.HicDZW;
import Mp.W7Cnq5;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.B7egvu;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n61oxo9k.LksRT6;
import net.one97.paytm.common.entity.vipcashback.VoucherFilterItem;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.vipcashback.view.VoucherCheckBox;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/vipcashback/view/VoucherCheckBox;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/paytm/common/entity/vipcashback/VoucherFilterItem;", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/vipcashback/VoucherFilterItem;)V", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoucherCheckBox extends LinearLayout {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends androidx.core.view.MY3jR {
        public final /* synthetic */ Context aXYSYCVY;
        public final /* synthetic */ CheckBox eszJ2B0a;

        public MY3jR(CheckBox checkBox, Context context) {
            this.eszJ2B0a = checkBox;
            this.aXYSYCVY = context;
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View host, LksRT6 info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.k1RnCK1W(true);
            info.pIeOLUO0(this.eszJ2B0a.isChecked());
            info.k85yoboL(this.aXYSYCVY.getString(HicDZW.accessibility_role_checkbox));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCheckBox(Context context, VoucherFilterItem item) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        final View viewInflate = LayoutInflater.from(context).inflate(GU39Hcg.voucher_filter_item, (ViewGroup) null, false);
        TextView textView = (TextView) viewInflate.findViewById(W7Cnq5.title);
        textView.setText(item.getDisplayName());
        final CheckBox checkBox = (CheckBox) viewInflate.findViewById(W7Cnq5.checkbox);
        checkBox.setChecked(item.isSelected());
        textView.setImportantForAccessibility(2);
        checkBox.setImportantForAccessibility(2);
        viewInflate.setContentDescription(item.getDisplayName());
        B7egvu.iQPti(viewInflate, new MY3jR(checkBox, context));
        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: fq.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VoucherCheckBox.aXYSYCVY(checkBox, viewInflate, view);
            }
        });
        addView(viewInflate);
    }

    public static final void aXYSYCVY(CheckBox checkBox, View view, View view2) {
        checkBox.setChecked(!checkBox.isChecked());
        view2.sendAccessibilityEvent(EmiUtil.EMI_PLAN_REQUEST_CODE);
        view.invalidate();
    }
}
