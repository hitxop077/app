package com.google.android.material.datepicker;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class NUIvmoc extends LinearLayoutManager {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends androidx.recyclerview.widget.U080F {
        public MY3jR(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.U080F
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    public NUIvmoc(Context context, int i10, boolean z10) {
        super(context, i10, z10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn, int i10) {
        MY3jR mY3jR = new MY3jR(recyclerView.getContext());
        mY3jR.setTargetPosition(i10);
        startSmoothScroll(mY3jR);
    }
}
