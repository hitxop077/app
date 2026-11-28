package androidx.browser.browseractions;

import a3jkth.MY3jR;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class BrowserActionsFallbackMenuView extends LinearLayout {
    public final int njNibPNp;
    public final int vo5p9AUA;

    public BrowserActionsFallbackMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = getResources().getDimensionPixelOffset(MY3jR.browser_actions_context_menu_min_padding);
        this.vo5p9AUA = getResources().getDimensionPixelOffset(MY3jR.browser_actions_context_menu_max_width);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(getResources().getDisplayMetrics().widthPixels - (this.njNibPNp * 2), this.vo5p9AUA), 1073741824), i11);
    }
}
