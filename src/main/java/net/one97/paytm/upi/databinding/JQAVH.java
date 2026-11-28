package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class JQAVH implements qxqs40.MY3jR {
    public final RecyclerView njNibPNp;
    public final RecyclerView vo5p9AUA;

    public JQAVH(RecyclerView recyclerView, RecyclerView recyclerView2) {
        this.njNibPNp = recyclerView;
        this.vo5p9AUA = recyclerView2;
    }

    public static JQAVH eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.upi.SFMiYa.adapter_mandate_operation_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static JQAVH eszJ2B0a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        RecyclerView recyclerView = (RecyclerView) view;
        return new JQAVH(recyclerView, recyclerView);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public RecyclerView getRoot() {
        return this.njNibPNp;
    }
}
