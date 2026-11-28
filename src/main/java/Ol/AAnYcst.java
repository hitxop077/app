package Ol;

import android.content.Context;
import net.one97.paytm.common.entity.shopping.LayoutType;
import net.one97.paytm.recharge.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class AAnYcst {
    public String eszJ2B0a;

    public void aXYSYCVY(LayoutType layoutType, Context context) {
        if (layoutType == null || context == null) {
            return;
        }
        if (layoutType == LayoutType.LAYOUT_SMART_ICON_GRID) {
            this.eszJ2B0a = context.getString(Gyx10a.v8_os_do_more_with_paytm);
        } else if (layoutType == LayoutType.LAYOUT_CAROUSEL1) {
            this.eszJ2B0a = context.getString(Gyx10a.v8_os_deals_for_you);
        }
    }

    public String eszJ2B0a() {
        return this.eszJ2B0a;
    }
}
