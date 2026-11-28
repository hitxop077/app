package net.one97.paytm.common.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class ExpandableHeightListView extends ListView {
    public boolean njNibPNp;
    public AdapterView.OnItemClickListener vo5p9AUA;

    public ExpandableHeightListView(Context context) {
        super(context);
        this.njNibPNp = false;
    }

    public boolean eszJ2B0a() {
        return this.njNibPNp;
    }

    public AdapterView.OnItemClickListener getCustomOnItemClickListener() {
        return this.vo5p9AUA;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i10, int i11) {
        if (!eszJ2B0a()) {
            super.onMeasure(i10, i11);
            return;
        }
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    public void setExpanded(boolean z10) {
        this.njNibPNp = z10;
    }

    @Override // android.widget.AdapterView
    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        super.setOnItemClickListener(onItemClickListener);
        this.vo5p9AUA = onItemClickListener;
    }

    public ExpandableHeightListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = false;
    }

    public ExpandableHeightListView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = false;
    }
}
