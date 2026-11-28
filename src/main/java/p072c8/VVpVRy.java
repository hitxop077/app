package p072c8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class VVpVRy implements MY3jR {
    public final AppCompatTextView gmzPK;
    public final LinearLayout njNibPNp;
    public final TextView vo5p9AUA;

    public VVpVRy(LinearLayout linearLayout, TextView textView, AppCompatTextView appCompatTextView) {
        this.njNibPNp = linearLayout;
        this.vo5p9AUA = textView;
        this.gmzPK = appCompatTextView;
    }

    public static VVpVRy aXYSYCVY(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(YcaGN.row_group_header, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eLbhX59K(viewInflate);
    }

    public static VVpVRy eLbhX59K(View view) {
        int i10 = QLaNltKD.showAccDetailTv;
        TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            i10 = QLaNltKD.tv_mt_header;
            AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
            if (appCompatTextView != null) {
                return new VVpVRy((LinearLayout) view, textView, appCompatTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.njNibPNp;
    }
}
