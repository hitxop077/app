package net.one97.storefront.view.viewmodel;

import android.app.Application;
import android.content.Context;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.databinding.ObservableDouble;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.EY5bX;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.one97.storefront.R;
import net.one97.storefront.common.RedirectorModel;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.GridRVOnTouchListener;
import net.one97.storefront.modal.DummyModel;
import net.one97.storefront.modal.NoReview;
import net.one97.storefront.modal.ratingreview.CJRReviewResponseModel;
import net.one97.storefront.modal.ratingreview.CJRReviews;
import net.one97.storefront.modal.ratingreview.IRatingReviewModel;
import net.one97.storefront.modal.sfcommon.CJRRatingReview;
import net.one97.storefront.repositories.SFResponseRepository;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFUrlProvider;
import net.one97.storefront.utils.UrlUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class StoreRatingViewModel extends BaseViewModel {
    private static final int MORE_REVIEW_THRESHOLD = 2;
    private static final int REVIEWS_PER_PAGE = 10;
    private final AfGFIA data;
    private boolean hasMoreReviews;
    private final SFResponseRepository mRepository;
    private int pageNumber;
    private final ObservableDouble ratingValue;
    private final AfGFIA refreshPageLiveData;
    private final EY5bX reviews;
    private final ObservableInt showEmpty;
    private final ObservableInt showReviewSuccess;
    private CJRRatingReview storeRatingModel;
    private int widgetPostion;

    public StoreRatingViewModel(Application application) {
        super(application);
        this.hasMoreReviews = true;
        this.refreshPageLiveData = new SingleEventLiveData();
        this.mRepository = new SFResponseRepository();
        this.showEmpty = new ObservableInt(8);
        AfGFIA afGFIA = new AfGFIA();
        this.data = afGFIA;
        EY5bX eY5bX = new EY5bX();
        this.reviews = eY5bX;
        eY5bX.addSource(afGFIA, new RNKsLmd() { // from class: net.one97.storefront.view.viewmodel.HicDZW
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.lambda$new$0((List) obj);
            }
        });
        this.ratingValue = new ObservableDouble(0.0d);
        this.pageNumber = 0;
        this.showReviewSuccess = new ObservableInt(0);
    }

    public static void bindRecyclerViewAdapter(RecyclerView recyclerView, RecyclerView.GU39Hcg gU39Hcg) {
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(gU39Hcg);
    }

    private String getBaseUrl() {
        return SFUrlProvider.getRatingUrl();
    }

    private String getEntityType(CJRRatingReview cJRRatingReview) {
        if (cJRRatingReview == null) {
            return "";
        }
        return "/" + cJRRatingReview.getEntityType();
    }

    private String getRatingBody(float f10, CJRRatingReview cJRRatingReview, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("entityIdentifier", cJRRatingReview.getEntityIdentifier());
            jSONObject.putOpt("ratingValue", Integer.valueOf((int) f10));
            if (!TextUtils.isEmpty(str)) {
                jSONObject.putOpt("reviewDescription", str);
            }
        } catch (JSONException e10) {
            LogUtils.printStackTrace(e10);
        }
        return jSONObject.toString();
    }

    private HashMap<String, String> getRatingHeaders() {
        HashMap<String, String> map = new HashMap<>();
        map.put("Content-Type", "application/json");
        map.put("sso_token", SFArtifact.getInstance().getCommunicationListener().getSSOToken(getApplication()));
        map.put("X-client-secret", "kybid_brand_fe@123");
        map.put("X-client-name", "feBrand_client");
        return map;
    }

    private String getRatingUrl(CJRRatingReview cJRRatingReview) {
        return UrlUtils.appendSiteIdToUrl(getApplication(), getBaseUrl() + getEntityType(cJRRatingReview));
    }

    private String getReportBody(CJRReviews cJRReviews) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("reviewId", cJRReviews.getId());
        } catch (JSONException e10) {
            LogUtils.printStackTrace(e10);
        }
        return jSONObject.toString();
    }

    private String getReportUrl() {
        return SFUrlProvider.getReportUrl();
    }

    private String getReviewBody(CJRRatingReview cJRRatingReview, int i10) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.putOpt("entityIdentifier", cJRRatingReview.getEntityIdentifier());
            jSONObject2.putOpt("number", Integer.valueOf(i10));
            jSONObject2.putOpt("size", 10);
            jSONObject.putOpt(Ac.RFQ3AA8.GTM_KEY_PAGE, jSONObject2);
        } catch (JSONException e10) {
            LogUtils.printStackTrace(e10);
        }
        return jSONObject.toString();
    }

    private CJRReviews getReviewModel(Map<String, Object> map) {
        if (map == null || !map.containsKey(p497q7.SFMiYa.SELLAR_RATING_REVIEW)) {
            return null;
        }
        return (CJRReviews) map.get(p497q7.SFMiYa.SELLAR_RATING_REVIEW);
    }

    private static SpannableString getSpannableString(SpannableString spannableString, final TextView textView) {
        if (TextUtils.isEmpty(spannableString)) {
            return spannableString;
        }
        try {
            spannableString.setSpan(new ClickableSpan() { // from class: net.one97.storefront.view.viewmodel.StoreRatingViewModel.2
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    textPaint.setUnderlineText(false);
                    textPaint.setColor(textView.getContext().getResources().getColor(R.color.blue));
                }

                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                }
            }, spannableString.toString().indexOf("Write"), spannableString.length(), 33);
            return spannableString;
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return spannableString;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleErrorResponse(String str) {
        String string = getApplication().getResources().getString(R.string.sf_network_error_message);
        if (TextUtils.isEmpty(str)) {
            str = string;
        }
        Toast.makeText(getApplication().getApplicationContext(), str, 0).show();
    }

    private void handleReviewError() {
        List arrayList = (List) this.data.getValue();
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        arrayList.add(new NoReview());
        this.data.setValue(arrayList);
    }

    private void handleSuccessReviewResponse(CJRReviewResponseModel cJRReviewResponseModel) {
        List list;
        if (cJRReviewResponseModel == null || 200 != cJRReviewResponseModel.getCode() || cJRReviewResponseModel.getReviews() == null) {
            return;
        }
        if (cJRReviewResponseModel.getReviews().isEmpty() || this.data.getValue() == null) {
            if (!cJRReviewResponseModel.getReviews().isEmpty() || (list = (List) this.data.getValue()) == null || list.size() >= 2) {
                return;
            }
            list.add(new NoReview());
            this.data.setValue(list);
            this.hasMoreReviews = false;
            return;
        }
        List listSubList = (List) this.data.getValue();
        if (this.pageNumber == 0 && listSubList.size() > 1) {
            listSubList = listSubList.subList(0, 1);
        }
        listSubList.addAll(cJRReviewResponseModel.getReviews());
        boolean z10 = listSubList.size() - 1 < cJRReviewResponseModel.getTotalReviews();
        this.hasMoreReviews = z10;
        if (!z10) {
            listSubList.add(new DummyModel());
        }
        this.pageNumber++;
        this.data.setValue(listSubList);
    }

    private void hitAPIForRatingReview(CJRRatingReview cJRRatingReview, final float f10, String str, final SFResponseRepository.ISuccessResponseListener iSuccessResponseListener) {
        if (TextUtils.isEmpty(SFArtifact.getInstance().getCommunicationListener().getSSOToken(getApplication()))) {
            redirect(new RedirectorModel(1006, new HashMap()));
            return;
        }
        this.mRepository.networkCall(getRatingUrl(cJRRatingReview), getRatingBody(f10, cJRRatingReview, str), getRatingHeaders(), 1, new SFResponseRepository.ISuccessResponseListener() { // from class: net.one97.storefront.view.viewmodel.VVpVRy
            @Override // net.one97.storefront.repositories.SFResponseRepository.ISuccessResponseListener
            public final void onSuccess(String str2, JsonObject jsonObject) {
                this.eszJ2B0a.lambda$hitAPIForRatingReview$3(f10, iSuccessResponseListener, str2, jsonObject);
            }
        }, new SFResponseRepository.IErrorResponseListener() { // from class: net.one97.storefront.view.viewmodel.SFMiYa
            @Override // net.one97.storefront.repositories.SFResponseRepository.IErrorResponseListener
            public final void onError(String str2) {
                this.eszJ2B0a.handleErrorResponse(str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchReviews$1(String str, JsonObject jsonObject) {
        handleSuccessReviewResponse((CJRReviewResponseModel) new Gson().fromJson(str, CJRReviewResponseModel.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchReviews$2(String str) {
        handleReviewError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hitAPIForRatingReview$3(float f10, SFResponseRepository.ISuccessResponseListener iSuccessResponseListener, String str, JsonObject jsonObject) {
        setRatingValue(f10);
        if (iSuccessResponseListener != null) {
            iSuccessResponseListener.onSuccess(str, jsonObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(List list) {
        this.showEmpty.set(showReviewsVisibility(list));
        this.reviews.setValue(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reportReview$5(String str, JsonObject jsonObject) {
        handleSuccessReviewResponse(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reportReview$6(String str) {
        this.showReviewSuccess.set(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$submitReview$4(View view, String str, JsonObject jsonObject) {
        if (view != null) {
            Toast.makeText(view.getContext(), "Thank you for your feedback.", 0).show();
            view.performClick();
            refreshFragment();
        }
    }

    private void refreshFragment() {
        this.refreshPageLiveData.setValue(Boolean.TRUE);
    }

    public static void setRatingReviewText(TextView textView, Double d10) {
        textView.setText(getSpannableString(tegetRatingText(textView.getContext(), d10), textView));
    }

    private void setRatingValue(double d10) {
        this.ratingValue.set(d10);
    }

    private int showReviewsVisibility(List<IRatingReviewModel> list) {
        return (list == null || list.size() == 1) ? 0 : 8;
    }

    private static SpannableString tegetRatingText(Context context, Double d10) {
        return d10.doubleValue() == 0.0d ? new SpannableString(context.getString(R.string.tap_rate)) : new SpannableString(Html.fromHtml(context.getString(R.string.thanks_for_rating)));
    }

    public void fetchReviews(CJRRatingReview cJRRatingReview, boolean z10) {
        if (cJRRatingReview != null) {
            if (this.storeRatingModel != cJRRatingReview) {
                this.storeRatingModel = cJRRatingReview;
            }
            if (this.reviews.getValue() == null || ((List) this.reviews.getValue()).size() <= 1 || z10) {
                if (z10) {
                    this.pageNumber = 0;
                }
                fetchReviews(this.pageNumber);
            }
        }
    }

    public String getButtonText(int i10) {
        if (i10 == 1) {
            return getApplication().getString(R.string.btn_done);
        }
        return i10 == 2 ? getApplication().getString(R.string.f4081ok) : getApplication().getString(R.string.report);
    }

    public int getHeaderImage(int i10) {
        return i10 == 0 ? 8 : 0;
    }

    public String getHeaderText(int i10) {
        if (i10 == 1) {
            return getApplication().getString(R.string.report_review_des_success);
        }
        return i10 == 2 ? getApplication().getString(R.string.sf_something_went_wrong) : getApplication().getString(R.string.review_text);
    }

    public ObservableDouble getRatingValue() {
        return this.ratingValue;
    }

    public ZKBAd getRefreshPageLiveData() {
        return this.refreshPageLiveData;
    }

    public AfGFIA getReviews() {
        return this.reviews;
    }

    public ObservableInt getShowReviewSuccess() {
        return this.showReviewSuccess;
    }

    public void openReviewScreen(CJRRatingReview cJRRatingReview) {
        if (cJRRatingReview != null) {
            HashMap map = new HashMap();
            map.put(BaseViewModel.KEY_RATING_MODEL, cJRRatingReview);
            redirect(new RedirectorModel(1001, map));
        }
    }

    public void reportReview(RedirectorModel redirectorModel) {
        if (redirectorModel != null) {
            HashMap map = new HashMap();
            map.put(BaseViewModel.KEY_REVIEW_MODEL, getReviewModel(redirectorModel.getDataMap()));
            redirect(new RedirectorModel(1003, map));
        }
    }

    public void setInitData(List<IRatingReviewModel> list, int i10) {
        if (this.data.getValue() == null || ((List) this.data.getValue()).size() == 0) {
            this.data.setValue(list);
        }
        this.widgetPostion = i10;
    }

    public void submitReview(RatingBar ratingBar, String str, CJRRatingReview cJRRatingReview, final View view) {
        if (TextUtils.isEmpty(str)) {
            Toast.makeText(view.getContext(), "Comment cannot be empty", 0).show();
        } else {
            hitAPIForRatingReview(cJRRatingReview, ratingBar.getRating(), str, new SFResponseRepository.ISuccessResponseListener() { // from class: net.one97.storefront.view.viewmodel.Bv3FS
                @Override // net.one97.storefront.repositories.SFResponseRepository.ISuccessResponseListener
                public final void onSuccess(String str2, JsonObject jsonObject) {
                    this.eszJ2B0a.lambda$submitReview$4(view, str2, jsonObject);
                }
            });
        }
    }

    public static void bindRecyclerViewAdapter(RecyclerView recyclerView, StoreRatingViewModel storeRatingViewModel) {
        recyclerView.addOnItemTouchListener(new GridRVOnTouchListener(storeRatingViewModel.widgetPostion));
        recyclerView.addOnScrollListener(new RecyclerView.AXWzg4r() { // from class: net.one97.storefront.view.viewmodel.StoreRatingViewModel.1
            @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
            public void onScrolled(RecyclerView recyclerView2, int i10, int i11) {
                super.onScrolled(recyclerView2, i10, i11);
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView2.getLayoutManager();
                int size = StoreRatingViewModel.this.getReviews().getValue() != null ? ((List) StoreRatingViewModel.this.getReviews().getValue()).size() : 0;
                if (linearLayoutManager == null || size <= 0 || linearLayoutManager.findLastVisibleItemPosition() != size - 2 || !StoreRatingViewModel.this.hasMoreReviews) {
                    return;
                }
                StoreRatingViewModel.this.hasMoreReviews = false;
                StoreRatingViewModel storeRatingViewModel2 = StoreRatingViewModel.this;
                storeRatingViewModel2.fetchReviews(storeRatingViewModel2.pageNumber);
            }
        });
    }

    public void reportReview(CJRReviews cJRReviews) {
        this.mRepository.networkCall(UrlUtils.appendSiteIdToUrl(getApplication(), getReportUrl()), getReportBody(cJRReviews), getRatingHeaders(), 1, new SFResponseRepository.ISuccessResponseListener() { // from class: net.one97.storefront.view.viewmodel.JQAVH
            @Override // net.one97.storefront.repositories.SFResponseRepository.ISuccessResponseListener
            public final void onSuccess(String str, JsonObject jsonObject) {
                this.eszJ2B0a.lambda$reportReview$5(str, jsonObject);
            }
        }, new SFResponseRepository.IErrorResponseListener() { // from class: net.one97.storefront.view.viewmodel.Lx1jI
            @Override // net.one97.storefront.repositories.SFResponseRepository.IErrorResponseListener
            public final void onError(String str) {
                this.eszJ2B0a.lambda$reportReview$6(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchReviews(int i10) {
        CJRRatingReview cJRRatingReview = this.storeRatingModel;
        if (cJRRatingReview == null) {
            return;
        }
        if (TextUtils.isEmpty(cJRRatingReview.getEntityIdentifier())) {
            handleReviewError();
        }
        this.mRepository.networkCall(UrlUtils.appendSiteIdToUrl(getApplication(), this.storeRatingModel.getSeourl()), getReviewBody(this.storeRatingModel, i10), getRatingHeaders(), 1, new SFResponseRepository.ISuccessResponseListener() { // from class: net.one97.storefront.view.viewmodel.U080F
            @Override // net.one97.storefront.repositories.SFResponseRepository.ISuccessResponseListener
            public final void onSuccess(String str, JsonObject jsonObject) {
                this.eszJ2B0a.lambda$fetchReviews$1(str, jsonObject);
            }
        }, new SFResponseRepository.IErrorResponseListener() { // from class: net.one97.storefront.view.viewmodel.VI3TfJlk
            @Override // net.one97.storefront.repositories.SFResponseRepository.IErrorResponseListener
            public final void onError(String str) {
                this.eszJ2B0a.lambda$fetchReviews$2(str);
            }
        });
    }

    public void hitAPIForRatingReview(CJRRatingReview cJRRatingReview, RedirectorModel redirectorModel) {
        try {
            hitAPIForRatingReview(cJRRatingReview, Float.parseFloat(String.valueOf(redirectorModel.getDataMap().get("rating"))), "", null);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private void handleSuccessReviewResponse(String str) {
        try {
            if (new JSONObject(str).optInt("code") == 200) {
                this.showReviewSuccess.set(1);
            } else {
                this.showReviewSuccess.set(2);
            }
        } catch (JSONException e10) {
            LogUtils.printStackTrace(e10);
        }
    }
}
