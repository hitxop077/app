package net.one97.paytm.scannpay.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import net.one97.paytm.scannpay.R;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RowGroupHeaderBinding implements MY3jR {
    public final LinearLayout njNibPNp;
    public final TextView showAccDetailTv;
    public final AppCompatTextView tvMtHeader;

    public RowGroupHeaderBinding(LinearLayout linearLayout, TextView textView, AppCompatTextView appCompatTextView) {
        this.njNibPNp = linearLayout;
        this.showAccDetailTv = textView;
        this.tvMtHeader = appCompatTextView;
    }

    public static RowGroupHeaderBinding bind(View view) {
        int i10 = R.id.showAccDetailTv;
        TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            i10 = R.id.tv_mt_header;
            AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
            if (appCompatTextView != null) {
                return new RowGroupHeaderBinding((LinearLayout) view, textView, appCompatTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static RowGroupHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RowGroupHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.row_group_header, viewGroup, false);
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
