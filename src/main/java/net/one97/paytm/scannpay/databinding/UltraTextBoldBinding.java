package net.one97.paytm.scannpay.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import net.one97.paytm.scannpay.R;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class UltraTextBoldBinding implements MY3jR {
    public final TextView njNibPNp;

    public UltraTextBoldBinding(TextView textView) {
        this.njNibPNp = textView;
    }

    public static UltraTextBoldBinding bind(View view) {
        if (view != null) {
            return new UltraTextBoldBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static UltraTextBoldBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UltraTextBoldBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.ultra_text_bold, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // qxqs40.MY3jR
    public TextView getRoot() {
        return this.njNibPNp;
    }
}
