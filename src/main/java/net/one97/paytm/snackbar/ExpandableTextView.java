package net.one97.paytm.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ExpandableTextView extends TextView {
    public boolean fdmP9GD;
    public TimeInterpolator gmzPK;
    public final List njNibPNp;
    public TimeInterpolator vo5p9AUA;
    public boolean vskcqLTQ;
    public long xINpNt2d;
    public final int zYD7SXW6;

    public ExpandableTextView(Context context) {
        this(context, null);
    }

    public TimeInterpolator getCollapseInterpolator() {
        return this.gmzPK;
    }

    public TimeInterpolator getExpandInterpolator() {
        return this.vo5p9AUA;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        if (this.zYD7SXW6 == 0 && !this.vskcqLTQ && !this.fdmP9GD) {
            i11 = View.MeasureSpec.makeMeasureSpec(0, 1073741824);
        }
        super.onMeasure(i10, i11);
    }

    public void setAnimationDuration(long j10) {
        this.xINpNt2d = j10;
    }

    public void setCollapseInterpolator(TimeInterpolator timeInterpolator) {
        this.gmzPK = timeInterpolator;
    }

    public void setExpandInterpolator(TimeInterpolator timeInterpolator) {
        this.vo5p9AUA = timeInterpolator;
    }

    public void setInterpolator(TimeInterpolator timeInterpolator) {
        this.vo5p9AUA = timeInterpolator;
        this.gmzPK = timeInterpolator;
    }

    public ExpandableTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ExpandableTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.xINpNt2d = 750L;
        this.zYD7SXW6 = getMaxLines();
        this.njNibPNp = new ArrayList();
        this.vo5p9AUA = new AccelerateDecelerateInterpolator();
        this.gmzPK = new AccelerateDecelerateInterpolator();
    }
}
