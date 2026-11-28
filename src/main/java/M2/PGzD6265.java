package M2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class PGzD6265 implements qxqs40.MY3jR {
    public final ConstraintLayout njNibPNp;
    public final RecyclerView vo5p9AUA;

    public PGzD6265(ConstraintLayout constraintLayout, RecyclerView recyclerView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = recyclerView;
    }

    public static PGzD6265 eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(com.paytm.android.chat.Jg4Z0Io9.chat_view_menu_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static PGzD6265 eszJ2B0a(View view) {
        int i10 = com.paytm.android.chat.JmXmcSi.recyclerview;
        RecyclerView recyclerView = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (recyclerView != null) {
            return new PGzD6265((ConstraintLayout) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
