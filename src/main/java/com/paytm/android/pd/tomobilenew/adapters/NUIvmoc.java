package com.paytm.android.pd.tomobilenew.adapters;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class NUIvmoc {
    public Object aXYSYCVY;
    public final MY3jR eLbhX59K;
    public final Jg4Z0Io9 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RecyclerView.JQAVH {
        public MY3jR() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onChanged() {
            super.onChanged();
            NUIvmoc.this.zDWsfFRp();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeChanged(int i10, int i11) {
            super.onItemRangeChanged(i10, i11);
            if (i10 == 0) {
                NUIvmoc.this.zDWsfFRp();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeInserted(int i10, int i11) {
            super.onItemRangeInserted(i10, i11);
            if (i10 == 0) {
                NUIvmoc.this.zDWsfFRp();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeMoved(int i10, int i11, int i12) {
            super.onItemRangeMoved(i10, i11, i12);
            if (i10 == 0 || i11 == 0) {
                NUIvmoc.this.zDWsfFRp();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeRemoved(int i10, int i11) {
            super.onItemRangeRemoved(i10, i11);
            if (i10 == 0) {
                NUIvmoc.this.zDWsfFRp();
            }
        }
    }

    public NUIvmoc(Jg4Z0Io9 adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.eszJ2B0a = adapter;
        this.aXYSYCVY = CollectionsKt.firstOrNull((List) adapter.getCurrentList());
        this.eLbhX59K = new MY3jR();
    }

    public final void aXYSYCVY() {
        this.eszJ2B0a.registerAdapterDataObserver(this.eLbhX59K);
    }

    public final void eLbhX59K() {
        this.eszJ2B0a.unregisterAdapterDataObserver(this.eLbhX59K);
    }

    public final List eszJ2B0a(Object obj, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Object objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) list);
        if (objFirstOrNull == null) {
            return CollectionsKt.emptyList();
        }
        if (Intrinsics.areEqual(obj, objFirstOrNull)) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        if (obj instanceof p524r4.JmXmcSi) {
            Iterator it2 = list.iterator();
            int i10 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i10 = -1;
                    break;
                }
                if (Intrinsics.areEqual(obj, it2.next())) {
                    break;
                }
                i10++;
            }
            if (i10 != -1) {
                arrayList.add(Integer.valueOf(i10));
            }
        }
        if (objFirstOrNull instanceof p524r4.JmXmcSi) {
            arrayList.add(0);
        }
        return arrayList;
    }

    public final void zDWsfFRp() {
        Object obj = this.aXYSYCVY;
        Object objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) this.eszJ2B0a.getCurrentList());
        if (Intrinsics.areEqual(obj, objFirstOrNull)) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Iterator it2 = eszJ2B0a(obj, this.eszJ2B0a.getCurrentList()).iterator();
            while (it2.hasNext()) {
                this.eszJ2B0a.notifyItemChanged(((Number) it2.next()).intValue());
            }
            this.aXYSYCVY = objFirstOrNull;
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
