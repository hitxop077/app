package com.paytmbank.walletnew.passbook.utility;

import android.content.Context;
import android.util.AttributeSet;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class InteractiveScrollView extends NestedScrollView {
    public MY3jR gWHlGdCk;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void a();
    }

    public InteractiveScrollView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public MY3jR getOnBottomReachedListener() {
        return this.gWHlGdCk;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void onScrollChanged(int i10, int i11, int i12, int i13) {
        MY3jR mY3jR;
        if (getChildAt(getChildCount() - 1).getBottom() - (getHeight() + getScrollY()) == 0 && (mY3jR = this.gWHlGdCk) != null) {
            mY3jR.a();
        }
        super.onScrollChanged(i10, i11, i12, i13);
    }

    public void setOnBottomReachedListener(MY3jR mY3jR) {
        this.gWHlGdCk = mY3jR;
    }

    public InteractiveScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public InteractiveScrollView(Context context) {
        super(context);
    }
}
