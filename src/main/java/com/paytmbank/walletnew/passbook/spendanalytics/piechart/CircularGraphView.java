package com.paytmbank.walletnew.passbook.spendanalytics.piechart;

import android.content.Context;
import android.util.AttributeSet;
import com.paytmbank.walletnew.XbU7b;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CircularGraphView extends AbstractCircularGraphView {
    public MY3jR i2VlO;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void a(int i10);
    }

    public CircularGraphView(Context context) {
        this(context, null);
    }

    @Override // com.paytmbank.walletnew.passbook.spendanalytics.piechart.AbstractCircularGraphView
    public void dUI84(int i10, XbU7b xbU7b) {
        MY3jR mY3jR = this.i2VlO;
        if (mY3jR != null) {
            mY3jR.a(i10);
        }
    }

    public void setData(ArrayList<XbU7b> arrayList) {
        qLLw0g();
        this.xINpNt2d = arrayList;
        eLbhX59K();
        invalidate();
    }

    public void setOnItemClickListener(MY3jR mY3jR) {
        this.i2VlO = mY3jR;
    }

    public CircularGraphView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public CircularGraphView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
