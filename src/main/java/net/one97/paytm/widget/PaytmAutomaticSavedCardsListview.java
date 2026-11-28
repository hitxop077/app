package net.one97.paytm.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ListView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class PaytmAutomaticSavedCardsListview extends ListView {
    public PaytmAutomaticSavedCardsListview(Context context) {
        super(context);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    public PaytmAutomaticSavedCardsListview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PaytmAutomaticSavedCardsListview(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
