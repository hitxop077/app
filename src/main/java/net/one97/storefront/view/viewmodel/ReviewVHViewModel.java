package net.one97.storefront.view.viewmodel;

import android.text.TextUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import net.one97.storefront.common.RedirectorModel;
import net.one97.storefront.modal.ratingreview.CJRReviewDetail;
import net.one97.storefront.modal.ratingreview.CJRReviews;
import net.one97.storefront.utils.LogUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ReviewVHViewModel extends androidx.databinding.MY3jR {
    private androidx.databinding.JQAVH redirect = new androidx.databinding.JQAVH();
    private CJRReviews review;

    public String getDate(String str, String str2) {
        Date date;
        if (!TextUtils.isEmpty(str) && str.contains("T")) {
            str = str.substring(0, str.indexOf("T"));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(p497q7.SFMiYa.BUS_TICKET_FOOTER_DATE_FORMAT);
        try {
            date = simpleDateFormat.parse(str);
        } catch (ParseException e10) {
            LogUtils.printStackTrace(e10);
            date = null;
        }
        String str3 = date != null ? simpleDateFormat2.format(date) : "";
        if (TextUtils.isEmpty(str2)) {
            return str3;
        }
        return str2 + ", " + str3;
    }

    public String getName() {
        CJRReviews cJRReviews = this.review;
        return cJRReviews != null ? cJRReviews.getName() : "";
    }

    public int getRating() {
        CJRReviews cJRReviews = this.review;
        if (cJRReviews != null) {
            return cJRReviews.getRating();
        }
        return 0;
    }

    public androidx.databinding.HicDZW getRedirect() {
        return this.redirect;
    }

    public String getReviewDate() {
        CJRReviews cJRReviews = this.review;
        return cJRReviews != null ? cJRReviews.getReviewDate() : "";
    }

    public CJRReviewDetail getReviewDetail() {
        CJRReviews cJRReviews = this.review;
        return (cJRReviews == null || cJRReviews.getReviewDetail() == null) ? new CJRReviewDetail() : this.review.getReviewDetail();
    }

    public boolean isLastItem() {
        CJRReviews cJRReviews = this.review;
        return cJRReviews != null && cJRReviews.isLastItem();
    }

    public void onReportClick() {
        HashMap map = new HashMap();
        map.put(p497q7.SFMiYa.SELLAR_RATING_REVIEW, this.review);
        this.redirect.set(new RedirectorModel(1003, map));
    }

    public void setReviewModel(CJRReviews cJRReviews) {
        this.review = cJRReviews;
        notifyChange();
    }
}
