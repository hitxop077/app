package net.one97.storefront.view.viewmodel;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.RatingBar;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ObservableDouble;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.Map;
import net.one97.storefront.R;
import net.one97.storefront.common.RedirectorModel;
import net.one97.storefront.modal.sfcommon.CJRRatingReview;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.adapter.RatingChartAdapter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class RatingVHViewModel extends androidx.databinding.MY3jR {
    private final ObservableDouble storeRating;
    private final ObservableInt showRatingBar = new ObservableInt(8);
    private CJRRatingReview ratingReview = new CJRRatingReview();
    private final androidx.databinding.JQAVH redirect = new androidx.databinding.JQAVH();

    public RatingVHViewModel(ObservableDouble observableDouble) {
        this.storeRating = observableDouble;
    }

    private Map<Integer, Integer> getchartList(CJRRatingReview cJRRatingReview) {
        if (cJRRatingReview != null) {
            return cJRRatingReview.getLevelToRateCount();
        }
        return null;
    }

    public static void setRating(RatingBar ratingBar, Double d10) {
        if (ratingBar != null) {
            ratingBar.setRating(SFUtils.toFloat(String.valueOf(d10)));
        }
    }

    private void setShowRatingBar(int i10) {
        this.showRatingBar.set(i10);
        notifyChange();
    }

    public Double getAvgRating() {
        return this.ratingReview.getAvgRating();
    }

    public Drawable getDrawable(View view, String str) {
        str.getClass();
        if (str.equals("1")) {
            return fc6oya3h.RFQ3AA8.osx7Pl0E(view.getContext(), R.drawable.sf_progress_red);
        }
        return !str.equals("2") ? fc6oya3h.RFQ3AA8.osx7Pl0E(view.getContext(), R.drawable.sf_progress_green) : fc6oya3h.RFQ3AA8.osx7Pl0E(view.getContext(), R.drawable.sf_progress_orange);
    }

    public String getEntityIdentifier() {
        return this.ratingReview.getEntityIdentifier();
    }

    public String getEntityType() {
        return this.ratingReview.getEntityType();
    }

    public Integer getId() {
        return this.ratingReview.getId();
    }

    public Map<Integer, Integer> getLevelToRateCount() {
        return this.ratingReview.getLevelToRateCount();
    }

    public RecyclerView.GU39Hcg getRatingAdapter() {
        HashMap map = (HashMap) getchartList(this.ratingReview);
        CJRRatingReview cJRRatingReview = this.ratingReview;
        return new RatingChartAdapter(map, (cJRRatingReview == null || cJRRatingReview.getTotalRatings() == null) ? 1 : this.ratingReview.getTotalRatings().intValue(), this);
    }

    public int getRatingChartVisivility() {
        CJRRatingReview cJRRatingReview = this.ratingReview;
        return (cJRRatingReview == null || cJRRatingReview.getAvgRating() == null || this.ratingReview.getAvgRating().doubleValue() == 0.0d) ? 8 : 0;
    }

    public CJRRatingReview getRatingReview() {
        return this.ratingReview;
    }

    public ObservableDouble getRatingValue() {
        return this.storeRating;
    }

    public androidx.databinding.JQAVH getRedirect() {
        return this.redirect;
    }

    public String getSeourl() {
        return this.ratingReview.getSeourl();
    }

    public ObservableInt getShowRatingBar() {
        return this.showRatingBar;
    }

    public Integer getTotalRatings() {
        return this.ratingReview.getTotalRatings();
    }

    public Integer getTotalReview() {
        return this.ratingReview.getTotalReview();
    }

    public void onRatingBarClick(RatingBar ratingBar, float f10, boolean z10) {
        if (z10) {
            ObservableDouble observableDouble = this.storeRating;
            double d10 = observableDouble != null ? observableDouble.get() : 0.0d;
            ratingBar.setRating((float) d10);
            HashMap map = new HashMap();
            map.put("rating", Float.valueOf(f10));
            map.put("defaultRating", Double.valueOf(d10));
            this.redirect.set(new RedirectorModel(1002, map));
        }
    }

    public void setRatingReview(CJRRatingReview cJRRatingReview) {
        this.ratingReview = cJRRatingReview;
        notifyChange();
    }

    public void toggleRatingBar(Group group) {
        setShowRatingBar(group.getVisibility() == 0 ? 8 : 0);
    }

    public void writeAReview() {
        if (getRatingValue().get() != 0.0d) {
            this.redirect.set(new RedirectorModel(1001));
        }
    }
}
