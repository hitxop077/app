package net.one97.paytm.recharge.common.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.material.tabs.TabLayout;
import java.lang.reflect.Field;
import net.one97.paytm.recharge.common.utils.B7egvu;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRCustomTabLayout extends TabLayout {
    public int fhDfH;

    public CJRCustomTabLayout(Context context) {
        super(context);
        yiLiUsMh();
    }

    @Override // com.google.android.material.tabs.TabLayout
    public TabLayout.W7Cnq5 fk0tr() {
        try {
        } catch (Exception e10) {
            CJRRechargeUtilities.INSTANCE.debugLogExceptions(e10);
        }
        return super.fk0tr();
    }

    public void setNumberOfTabs(int i10) {
        this.fhDfH = i10;
        yiLiUsMh();
    }

    public final void yiLiUsMh() {
        if (this.fhDfH == 0) {
            return;
        }
        int i10 = B7egvu.eszJ2B0a(getContext())[0] / this.fhDfH;
        try {
            Field declaredField = TabLayout.class.getDeclaredField("c7YX1WU9");
            declaredField.setAccessible(true);
            declaredField.set(this, Integer.valueOf(i10));
        } catch (IllegalAccessException e10) {
            e10.getMessage();
        } catch (NoSuchFieldException e11) {
            e11.getMessage();
        }
    }

    public CJRCustomTabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        yiLiUsMh();
    }

    public CJRCustomTabLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        yiLiUsMh();
    }
}
