package Xl;

import android.view.View;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class N1vNRFSd implements ViewPager.JQAVH {
    @Override // androidx.viewpager.widget.ViewPager.JQAVH
    public void transformPage(View page, float f10) {
        Intrinsics.checkNotNullParameter(page, "page");
        if (f10 < -1.0f || f10 > 1.0f) {
            return;
        }
        ViewParent parent = page.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type androidx.viewpager.widget.ViewPager");
        ViewPager viewPager = (ViewPager) parent;
        int left = ((page.getLeft() - viewPager.getScrollX()) + (page.getMeasuredWidth() / 2)) - (viewPager.getMeasuredWidth() / 2);
        float fAbs = 1 - Math.abs((left * 0.25f) / viewPager.getMeasuredWidth());
        TextView textView = (TextView) page.findViewById(VVpVRy.tv_qr_msg);
        TextView textView2 = (TextView) page.findViewById(VVpVRy.tv_ticket_time);
        if (fAbs > 0.0f) {
            float f11 = -left;
            textView.setTranslationX(f11);
            textView2.setTranslationX(f11);
        }
    }
}
