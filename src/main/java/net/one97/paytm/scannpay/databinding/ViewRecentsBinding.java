package net.one97.paytm.scannpay.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.scannpay.R;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewRecentsBinding implements MY3jR {
    public final LinearLayout njNibPNp;
    public final TextView p2pCpRecentTv;
    public final LinearLayout recentsContainer;
    public final ConstraintLayout recentsLayout;
    public final RecyclerView soHorizontalRecentRv;

    public ViewRecentsBinding(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, ConstraintLayout constraintLayout, RecyclerView recyclerView) {
        this.njNibPNp = linearLayout;
        this.p2pCpRecentTv = textView;
        this.recentsContainer = linearLayout2;
        this.recentsLayout = constraintLayout;
        this.soHorizontalRecentRv = recyclerView;
    }

    public static ViewRecentsBinding bind(View view) {
        int i10 = R.id.p2p_cp_recent_tv;
        TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i10 = R.id.recentsLayout;
            ConstraintLayout constraintLayout = (ConstraintLayout) AAnYcst.eszJ2B0a(view, i10);
            if (constraintLayout != null) {
                i10 = R.id.so_horizontal_recent_rv;
                RecyclerView recyclerView = (RecyclerView) AAnYcst.eszJ2B0a(view, i10);
                if (recyclerView != null) {
                    return new ViewRecentsBinding(linearLayout, textView, linearLayout, constraintLayout, recyclerView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static ViewRecentsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewRecentsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.view_recents, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // qxqs40.MY3jR
    public LinearLayout getRoot() {
        return this.njNibPNp;
    }
}
