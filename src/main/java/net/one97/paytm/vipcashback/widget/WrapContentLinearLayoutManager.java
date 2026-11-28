package net.one97.paytm.vipcashback.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class WrapContentLinearLayoutManager extends LinearLayoutManager {
    public WrapContentLinearLayoutManager(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onLayoutChildren(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        try {
            super.onLayoutChildren(jg4Z0Io9, iMpOqqn);
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    public WrapContentLinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }
}
