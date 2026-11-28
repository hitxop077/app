package net.one97.storefront.utils;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0007\u001a&\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\f"}, d2 = {"setText", "", "textView", "Landroid/widget/TextView;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "labelVisibility", SFConstants.VIEW, "Landroid/view/View;", "", "pos", "", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SFBindingAdaptersKt {
    public static final void labelVisibility(View view, List<? extends Item> item, int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        try {
            i11 = !TextUtils.isEmpty(item.get(i10).getLayout().getmLabel()) ? 0 : 4;
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
        view.setVisibility(i11);
    }

    public static final void setText(TextView textView, Item item) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (item != null) {
            try {
                if (!TextUtils.isEmpty(item.getmName())) {
                    textView.setText(item.getmName());
                    return;
                }
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
                return;
            }
        }
        textView.setVisibility(8);
    }
}
