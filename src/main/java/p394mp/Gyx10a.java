package p394mp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import p363lp.N1vNRFSd;
import p363lp.XbU7b;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class Gyx10a implements MY3jR {
    public final TextView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final CheckBox vo5p9AUA;

    public Gyx10a(ConstraintLayout constraintLayout, CheckBox checkBox, TextView textView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = checkBox;
        this.gmzPK = textView;
    }

    public static Gyx10a eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(XbU7b.item_upi_plugin_defaultbank_smart_transfer, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static Gyx10a eszJ2B0a(View view) {
        int i10 = N1vNRFSd.smartTransferCB;
        CheckBox checkBox = (CheckBox) AAnYcst.eszJ2B0a(view, i10);
        if (checkBox != null) {
            i10 = N1vNRFSd.smartTransferTV;
            TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
            if (textView != null) {
                return new Gyx10a((ConstraintLayout) view, checkBox, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
