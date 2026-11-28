package cozkde5;

import android.widget.RatingBar;
import androidx.databinding.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements RatingBar.OnRatingBarChangeListener {
        public final /* synthetic */ RatingBar.OnRatingBarChangeListener njNibPNp;
        public final /* synthetic */ GU39Hcg vo5p9AUA;

        public MY3jR(RatingBar.OnRatingBarChangeListener onRatingBarChangeListener, GU39Hcg gU39Hcg) {
            this.njNibPNp = onRatingBarChangeListener;
            this.vo5p9AUA = gU39Hcg;
        }

        @Override // android.widget.RatingBar.OnRatingBarChangeListener
        public void onRatingChanged(RatingBar ratingBar, float f10, boolean z10) {
            RatingBar.OnRatingBarChangeListener onRatingBarChangeListener = this.njNibPNp;
            if (onRatingBarChangeListener != null) {
                onRatingBarChangeListener.onRatingChanged(ratingBar, f10, z10);
            }
            this.vo5p9AUA.onChange();
        }
    }

    public static void aXYSYCVY(RatingBar ratingBar, float f10) {
        if (ratingBar.getRating() != f10) {
            ratingBar.setRating(f10);
        }
    }

    public static void eszJ2B0a(RatingBar ratingBar, RatingBar.OnRatingBarChangeListener onRatingBarChangeListener, GU39Hcg gU39Hcg) {
        if (gU39Hcg == null) {
            ratingBar.setOnRatingBarChangeListener(onRatingBarChangeListener);
        } else {
            ratingBar.setOnRatingBarChangeListener(new MY3jR(onRatingBarChangeListener, gU39Hcg));
        }
    }
}
