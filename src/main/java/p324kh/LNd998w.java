package p324kh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.VI3TfJlk;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class LNd998w implements MY3jR {
    public final AppCompatImageView gmzPK;
    public final CardView njNibPNp;
    public final CardView vo5p9AUA;
    public final TextView zYD7SXW6;

    public LNd998w(CardView cardView, CardView cardView2, AppCompatImageView appCompatImageView, TextView textView) {
        this.njNibPNp = cardView;
        this.vo5p9AUA = cardView2;
        this.gmzPK = appCompatImageView;
        this.zYD7SXW6 = textView;
    }

    public static LNd998w eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(VI3TfJlk.pb_filter_chip, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static LNd998w eszJ2B0a(View view) {
        CardView cardView = (CardView) view;
        int i10 = U080F.ivCross;
        AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
        if (appCompatImageView != null) {
            i10 = U080F.tvName;
            TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
            if (textView != null) {
                return new LNd998w(cardView, cardView, appCompatImageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public CardView getRoot() {
        return this.njNibPNp;
    }
}
