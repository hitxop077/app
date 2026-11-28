package M2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytm.android.chat.view.RoundCornerImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class IMpOqqn implements qxqs40.MY3jR {
    public final TextView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final RoundCornerImageView vo5p9AUA;
    public final TextView xINpNt2d;
    public final TextView zYD7SXW6;

    public IMpOqqn(ConstraintLayout constraintLayout, RoundCornerImageView roundCornerImageView, TextView textView, TextView textView2, TextView textView3) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = roundCornerImageView;
        this.gmzPK = textView;
        this.zYD7SXW6 = textView2;
        this.xINpNt2d = textView3;
    }

    public static IMpOqqn eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(com.paytm.android.chat.Jg4Z0Io9.chat_row_full_screen_other, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static IMpOqqn eszJ2B0a(View view) {
        int i10 = com.paytm.android.chat.JmXmcSi.ivThumbnail;
        RoundCornerImageView roundCornerImageView = (RoundCornerImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (roundCornerImageView != null) {
            i10 = com.paytm.android.chat.JmXmcSi.tvDownload;
            TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (textView != null) {
                i10 = com.paytm.android.chat.JmXmcSi.tvFileName;
                TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (textView2 != null) {
                    i10 = com.paytm.android.chat.JmXmcSi.tvSharedOn;
                    TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (textView3 != null) {
                        return new IMpOqqn((ConstraintLayout) view, roundCornerImageView, textView, textView2, textView3);
                    }
                }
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
