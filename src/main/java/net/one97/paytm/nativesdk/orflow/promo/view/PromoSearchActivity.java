package net.one97.paytm.nativesdk.orflow.promo.view;

import android.app.AlertDialog;
import android.app.Application;
import android.app.ProgressDialog;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.volley.VolleyError;
import com.google.android.material.textfield.TextInputLayout;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.app.VerifyPromoResultListener;
import net.one97.paytm.nativesdk.common.view.activity.BaseActivity;
import net.one97.paytm.nativesdk.databinding.ActivityPromosearchBinding;
import net.one97.paytm.nativesdk.databinding.PromoDialogNetworkErrorBinding;
import net.one97.paytm.nativesdk.interfaces.PromoSearchListener;
import net.one97.paytm.nativesdk.orflow.Utility;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.orflow.promo.model.Offer;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoList;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoListItem;
import net.one97.paytm.nativesdk.widget.OnDelayClickListener;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 D2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002CDB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0014J\b\u0010\u001f\u001a\u00020\u001cH\u0002J\u0010\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u0015H\u0002J\u0012\u0010\"\u001a\u00020\u001c2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u0010%\u001a\u00020\u001cH\u0002J\b\u0010&\u001a\u00020\u001cH\u0016J\u0010\u0010'\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u0015H\u0002J\u0012\u0010(\u001a\u00020\u001c2\b\u0010)\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010*\u001a\u00020\u001cH\u0002J\u0012\u0010+\u001a\u00020\u001c2\b\u0010,\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010-\u001a\u00020\u001c2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\b\u00100\u001a\u00020\u001cH\u0002J$\u00101\u001a\u00020\u001c2\b\u00102\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u00020\u00172\b\u00105\u001a\u0004\u0018\u000106H\u0016J\u0012\u00107\u001a\u00020\u001c2\b\u00108\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u00109\u001a\u00020\u001c2\b\u00108\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010:\u001a\u00020\u001c2\b\u0010.\u001a\u0004\u0018\u00010;H\u0016J\u0012\u0010<\u001a\u00020\u001c2\b\u0010.\u001a\u0004\u0018\u00010;H\u0002J\b\u0010=\u001a\u00020\u001cH\u0002J\b\u0010>\u001a\u00020\u001cH\u0002J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\b\u0010?\u001a\u00020\bH\u0016J\u0012\u0010@\u001a\u00020\u001c2\b\u0010A\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010B\u001a\u00020\u001cH\u0014R\u001a\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/PromoSearchActivity;", "Lnet/one97/paytm/nativesdk/common/view/activity/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lnet/one97/paytm/nativesdk/interfaces/PromoSearchListener;", "Lnet/one97/paytm/nativesdk/app/VerifyPromoResultListener;", "<init>", "()V", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "TAG$1", "Ljava/lang/String;", "mPromoListAdapter", "Lnet/one97/paytm/nativesdk/orflow/promo/view/PromoListAdapter;", "mProgressDialog", "Landroid/app/ProgressDialog;", "mPromoItemList", "", "Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoListItem;", "applyEventAction", "clickedItemPostition", "", "isPromoApplied", "", "shouldKillActivity", "binding", "Lnet/one97/paytm/nativesdk/databinding/ActivityPromosearchBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "addEditTextFocusListener", "addOfferBottomSheet", "pos", "onClick", "v", "Landroid/view/View;", "applyManualPromoCode", "onBackPressed", "onPromoSelected", "showPromoError", "msg", "hidePromoError", "onPromoSearchSuccess", "responseJson", "onPromoSearchError", AddMoneyConstants.THIRD_PARTY_ERROR, "Lcom/android/volley/VolleyError;", "hidePromoList", "onVerifyPromoSuccess", "cjPayMethodResponse", "Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;", "isOfferApplied", "data", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$VerifyResponseData;", "onVerifyPromoError", "errorMessage", "onNonPromoError", "onVerifyPromoNetworkError", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ApiResponseError;", "showNoInternetDialog", "hideVerifyLoader", "showVerifyLoader", "getChildClassName", "saveActivityFromFinish", "activityName", "onDestroy", "ItemDecorator", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PromoSearchActivity extends BaseActivity implements View.OnClickListener, PromoSearchListener, VerifyPromoResultListener {
    private static final String TAG = "PromoSearchActivity";
    private ActivityPromosearchBinding binding;
    private boolean isPromoApplied;
    private ProgressDialog mProgressDialog;
    private List<PromoListItem> mPromoItemList;
    private PromoListAdapter mPromoListAdapter;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: TAG$1, reason: from kotlin metadata */
    private final String TAG = PromoSearchActivity.class.getSimpleName();
    private String applyEventAction = "";
    private int clickedItemPostition = -1;
    private final boolean shouldKillActivity = true;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/PromoSearchActivity$ItemDecorator;", "Landroidx/recyclerview/widget/RecyclerView$U080F;", "<init>", "(Lnet/one97/paytm/nativesdk/orflow/promo/view/PromoSearchActivity;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", SFConstants.VIEW, "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$IMpOqqn;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$IMpOqqn;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class ItemDecorator extends RecyclerView.U080F {
        public ItemDecorator() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.U080F
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.IMpOqqn state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            super.getItemOffsets(outRect, view, parent, state);
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            List list = PromoSearchActivity.this.mPromoItemList;
            Intrinsics.checkNotNull(list);
            if (childAdapterPosition == list.size() - 1) {
                outRect.bottom = (int) (30 * Utility.INSTANCE.getDensity(PromoSearchActivity.this));
            }
        }
    }

    private final void addEditTextFocusListener() {
        ActivityPromosearchBinding activityPromosearchBinding = this.binding;
        ActivityPromosearchBinding activityPromosearchBinding2 = null;
        if (activityPromosearchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPromosearchBinding = null;
        }
        activityPromosearchBinding.tietEnterPromo.clearFocus();
        ActivityPromosearchBinding activityPromosearchBinding3 = this.binding;
        if (activityPromosearchBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPromosearchBinding3 = null;
        }
        activityPromosearchBinding3.etDummy.requestFocus();
        ActivityPromosearchBinding activityPromosearchBinding4 = this.binding;
        if (activityPromosearchBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPromosearchBinding4 = null;
        }
        activityPromosearchBinding4.tietEnterPromo.addTextChangedListener(new TextWatcher() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.PromoSearchActivity.addEditTextFocusListener.1
            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s10, int start, int before, int count) {
                PromoSearchActivity.this.hidePromoError();
                ActivityPromosearchBinding activityPromosearchBinding5 = null;
                if (s10 == null || s10.length() != 0) {
                    ActivityPromosearchBinding activityPromosearchBinding6 = PromoSearchActivity.this.binding;
                    if (activityPromosearchBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityPromosearchBinding6 = null;
                    }
                    activityPromosearchBinding6.tvApplyOfferButton.setVisibility(0);
                    ActivityPromosearchBinding activityPromosearchBinding7 = PromoSearchActivity.this.binding;
                    if (activityPromosearchBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityPromosearchBinding5 = activityPromosearchBinding7;
                    }
                    activityPromosearchBinding5.ivEditCross.setVisibility(0);
                    return;
                }
                ActivityPromosearchBinding activityPromosearchBinding8 = PromoSearchActivity.this.binding;
                if (activityPromosearchBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityPromosearchBinding8 = null;
                }
                activityPromosearchBinding8.tvApplyOfferButton.setVisibility(8);
                ActivityPromosearchBinding activityPromosearchBinding9 = PromoSearchActivity.this.binding;
                if (activityPromosearchBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityPromosearchBinding5 = activityPromosearchBinding9;
                }
                activityPromosearchBinding5.ivEditCross.setVisibility(8);
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s10) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s10, int start, int count, int after) {
            }
        });
        ActivityPromosearchBinding activityPromosearchBinding5 = this.binding;
        if (activityPromosearchBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPromosearchBinding2 = activityPromosearchBinding5;
        }
        activityPromosearchBinding2.tietEnterPromo.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.Jg4Z0Io9
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                PromoSearchActivity.addEditTextFocusListener$lambda$0(this.njNibPNp, view, z10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEditTextFocusListener$lambda$0(PromoSearchActivity promoSearchActivity, View view, boolean z10) {
        ActivityPromosearchBinding activityPromosearchBinding = null;
        if (!z10) {
            ActivityPromosearchBinding activityPromosearchBinding2 = promoSearchActivity.binding;
            if (activityPromosearchBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityPromosearchBinding = activityPromosearchBinding2;
            }
            activityPromosearchBinding.tietEnterPromo.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(promoSearchActivity, R.drawable.edit_text_grey_line));
            return;
        }
        Utility utility = Utility.INSTANCE;
        utility.sendBankOffersEvent(promoSearchActivity, utility.getBankOfferEventParams("promocode", Utility.ACTION_PROMOCODE_CLICKED, PromoHelper.INSTANCE.getInstance().getVerticalName(), ""));
        ActivityPromosearchBinding activityPromosearchBinding3 = promoSearchActivity.binding;
        if (activityPromosearchBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPromosearchBinding = activityPromosearchBinding3;
        }
        activityPromosearchBinding.tietEnterPromo.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(promoSearchActivity, R.drawable.edit_text_blue_line));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addOfferBottomSheet(int pos) {
        PromoListItem promoListItem;
        List<PromoListItem> list = this.mPromoItemList;
        if (list == null || (promoListItem = list.get(pos)) == null) {
            return;
        }
        if (!NetworkUrlUtils.isNetworkAvailable(this) && TextUtils.isEmpty(promoListItem.getTerms())) {
            showNoInternetDialog(null);
            return;
        }
        OfferDetailBottomSheet offerDetailBottomSheet = new OfferDetailBottomSheet();
        Bundle bundle = new Bundle();
        bundle.putString("promoCode", promoListItem.getCode());
        bundle.putString("offerText", promoListItem.getTerms());
        bundle.putString("tncUrl", promoListItem.getTermsUrl());
        offerDetailBottomSheet.setArguments(bundle);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        offerDetailBottomSheet.show(supportFragmentManager, OfferDetailBottomSheet.class.getSimpleName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyManualPromoCode() {
        EditText editText;
        Editable text;
        ActivityPromosearchBinding activityPromosearchBinding = this.binding;
        ActivityPromosearchBinding activityPromosearchBinding2 = null;
        if (activityPromosearchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPromosearchBinding = null;
        }
        EditText editText2 = activityPromosearchBinding.tilEnterPromo.getEditText();
        if (editText2 != null && editText2.length() == 0) {
            ActivityPromosearchBinding activityPromosearchBinding3 = this.binding;
            if (activityPromosearchBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityPromosearchBinding3 = null;
            }
            activityPromosearchBinding3.tvPromoError.setVisibility(0);
            ActivityPromosearchBinding activityPromosearchBinding4 = this.binding;
            if (activityPromosearchBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityPromosearchBinding2 = activityPromosearchBinding4;
            }
            activityPromosearchBinding2.tvPromoError.setText(getString(R.string.pg_error_no_promocode));
            return;
        }
        ViewKeyboardUtils.hideKeyboard(this);
        if (!NetworkUrlUtils.isNetworkAvailable(this)) {
            showNoInternetDialog(null);
            return;
        }
        showVerifyLoader();
        PromoHelper companion = PromoHelper.INSTANCE.getInstance();
        ActivityPromosearchBinding activityPromosearchBinding5 = this.binding;
        if (activityPromosearchBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPromosearchBinding5 = null;
        }
        TextInputLayout textInputLayout = activityPromosearchBinding5.tilEnterPromo;
        companion.onPromoSelected((textInputLayout == null || (editText = textInputLayout.getEditText()) == null || (text = editText.getText()) == null) ? null : text.toString(), "", 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hidePromoError() {
        ActivityPromosearchBinding activityPromosearchBinding = this.binding;
        ActivityPromosearchBinding activityPromosearchBinding2 = null;
        if (activityPromosearchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPromosearchBinding = null;
        }
        activityPromosearchBinding.tvPromoError.setVisibility(8);
        ActivityPromosearchBinding activityPromosearchBinding3 = this.binding;
        if (activityPromosearchBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPromosearchBinding3 = null;
        }
        if (activityPromosearchBinding3.tietEnterPromo.hasFocus()) {
            ActivityPromosearchBinding activityPromosearchBinding4 = this.binding;
            if (activityPromosearchBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityPromosearchBinding2 = activityPromosearchBinding4;
            }
            activityPromosearchBinding2.tietEnterPromo.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this, R.drawable.edit_text_blue_line));
            return;
        }
        ActivityPromosearchBinding activityPromosearchBinding5 = this.binding;
        if (activityPromosearchBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPromosearchBinding2 = activityPromosearchBinding5;
        }
        activityPromosearchBinding2.tietEnterPromo.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this, R.drawable.edit_text_grey_line));
    }

    private final void hidePromoList() {
        ActivityPromosearchBinding activityPromosearchBinding = this.binding;
        ActivityPromosearchBinding activityPromosearchBinding2 = null;
        if (activityPromosearchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPromosearchBinding = null;
        }
        activityPromosearchBinding.llOtherOfferSeparator.setVisibility(8);
        ActivityPromosearchBinding activityPromosearchBinding3 = this.binding;
        if (activityPromosearchBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPromosearchBinding3 = null;
        }
        activityPromosearchBinding3.promoListView.setVisibility(4);
        ActivityPromosearchBinding activityPromosearchBinding4 = this.binding;
        if (activityPromosearchBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPromosearchBinding2 = activityPromosearchBinding4;
        }
        activityPromosearchBinding2.llNoPromoLayout.setVisibility(0);
    }

    private final void hideVerifyLoader() {
        ProgressDialog progressDialog = this.mProgressDialog;
        if (progressDialog == null || progressDialog == null || !progressDialog.isShowing() || isFinishing()) {
            return;
        }
        ProgressDialog progressDialog2 = this.mProgressDialog;
        if (progressDialog2 != null) {
            progressDialog2.dismiss();
        }
        this.mProgressDialog = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPromoSelected(int pos) {
        PromoListItem promoListItem;
        PromoListItem promoListItem2;
        Offer offer;
        PromoListItem promoListItem3;
        Object paymentFilters = null;
        if (!NetworkUrlUtils.isNetworkAvailable(this)) {
            showNoInternetDialog(null);
            return;
        }
        showVerifyLoader();
        PromoHelper companion = PromoHelper.INSTANCE.getInstance();
        List<PromoListItem> list = this.mPromoItemList;
        String code = (list == null || (promoListItem3 = list.get(pos)) == null) ? null : promoListItem3.getCode();
        List<PromoListItem> list2 = this.mPromoItemList;
        String title = (list2 == null || (promoListItem2 = list2.get(pos)) == null || (offer = promoListItem2.getOffer()) == null) ? null : offer.getTitle();
        List<PromoListItem> list3 = this.mPromoItemList;
        if (list3 != null && (promoListItem = list3.get(pos)) != null) {
            paymentFilters = promoListItem.getPaymentFilters();
        }
        companion.onPromoSelected(code, title, 0, paymentFilters);
    }

    private final void showNoInternetDialog(PaytmSDKRequestClient.ApiResponseError error) {
        String errorMsg;
        String errorTitle;
        PromoDialogNetworkErrorBinding promoDialogNetworkErrorBindingInflate = PromoDialogNetworkErrorBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(promoDialogNetworkErrorBindingInflate, "inflate(...)");
        View root = promoDialogNetworkErrorBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        if (error != null && (errorTitle = error.getErrorTitle()) != null) {
            promoDialogNetworkErrorBindingInflate.tvTitle.setText(errorTitle);
        }
        if (error != null && (errorMsg = error.getErrorMsg()) != null) {
            promoDialogNetworkErrorBindingInflate.tvMsg.setText(errorMsg);
        }
        final AlertDialog alertDialogCreate = new AlertDialog.Builder(this).create();
        alertDialogCreate.setView(root);
        alertDialogCreate.setCancelable(false);
        promoDialogNetworkErrorBindingInflate.tvOk.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.XR9Xco
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                alertDialogCreate.dismiss();
            }
        });
        alertDialogCreate.show();
    }

    private final void showPromoError(String msg) {
        ActivityPromosearchBinding activityPromosearchBinding = this.binding;
        ActivityPromosearchBinding activityPromosearchBinding2 = null;
        if (activityPromosearchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPromosearchBinding = null;
        }
        activityPromosearchBinding.tvPromoError.setVisibility(0);
        ActivityPromosearchBinding activityPromosearchBinding3 = this.binding;
        if (activityPromosearchBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPromosearchBinding3 = null;
        }
        activityPromosearchBinding3.tvPromoError.setText(msg);
        ActivityPromosearchBinding activityPromosearchBinding4 = this.binding;
        if (activityPromosearchBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPromosearchBinding4 = null;
        }
        Editable text = activityPromosearchBinding4.tietEnterPromo.getText();
        if (text == null || text.length() <= 0) {
            return;
        }
        ActivityPromosearchBinding activityPromosearchBinding5 = this.binding;
        if (activityPromosearchBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPromosearchBinding2 = activityPromosearchBinding5;
        }
        activityPromosearchBinding2.tietEnterPromo.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this, R.drawable.edit_text_error_line));
    }

    private final void showVerifyLoader() {
        ProgressDialog progressDialog = this.mProgressDialog;
        if (progressDialog == null || progressDialog == null || !progressDialog.isShowing()) {
            ProgressDialog progressDialog2 = new ProgressDialog(this);
            this.mProgressDialog = progressDialog2;
            try {
                progressDialog2.setIndeterminateDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this, R.drawable.promo_custom_progress_bar));
                ProgressDialog progressDialog3 = this.mProgressDialog;
                if (progressDialog3 != null) {
                    progressDialog3.setMessage(getString(R.string.pg_please_wait_progress_msg));
                }
                ProgressDialog progressDialog4 = this.mProgressDialog;
                if (progressDialog4 != null) {
                    progressDialog4.setCancelable(false);
                }
                ProgressDialog progressDialog5 = this.mProgressDialog;
                if (progressDialog5 != null) {
                    progressDialog5.setCanceledOnTouchOutside(false);
                }
                ProgressDialog progressDialog6 = this.mProgressDialog;
                if (progressDialog6 != null) {
                    progressDialog6.show();
                }
            } catch (IllegalArgumentException e10) {
                LogUtility.printStackTrace(this.TAG, e10);
            } catch (Exception unused) {
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity
    public String getChildClassName() {
        return TAG;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ActivityPromosearchBinding activityPromosearchBinding = this.binding;
        ActivityPromosearchBinding activityPromosearchBinding2 = null;
        if (activityPromosearchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPromosearchBinding = null;
        }
        if (activityPromosearchBinding.tilEnterPromo.hasFocus()) {
            ActivityPromosearchBinding activityPromosearchBinding3 = this.binding;
            if (activityPromosearchBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityPromosearchBinding2 = activityPromosearchBinding3;
            }
            activityPromosearchBinding2.tilEnterPromo.clearFocus();
        }
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        ActivityPromosearchBinding activityPromosearchBinding = null;
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = R.id.ivClose;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            finish();
            return;
        }
        int i11 = R.id.ivEditCross;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            ActivityPromosearchBinding activityPromosearchBinding2 = this.binding;
            if (activityPromosearchBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityPromosearchBinding = activityPromosearchBinding2;
            }
            activityPromosearchBinding.tietEnterPromo.setText("");
            return;
        }
        int i12 = R.id.tvApplyOffer;
        if (numValueOf != null && numValueOf.intValue() == i12) {
            Object tag = v10.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) tag).intValue();
            onPromoSelected(iIntValue);
            this.clickedItemPostition = iIntValue;
            hidePromoError();
            this.applyEventAction = Utility.ACTION_APPLY_CLICKED;
            return;
        }
        int i13 = R.id.tietEnterPromo;
        if (numValueOf != null && numValueOf.intValue() == i13) {
            Utility utility = Utility.INSTANCE;
            utility.sendBankOffersEvent(this, utility.getBankOfferEventParams("promocode", Utility.ACTION_PROMOCODE_CLICKED, PromoHelper.INSTANCE.getInstance().getVerticalName(), ""));
            return;
        }
        int i14 = R.id.llOfferDetails;
        if (numValueOf != null && numValueOf.intValue() == i14) {
            Object tag2 = v10.getTag();
            Intrinsics.checkNotNull(tag2, "null cannot be cast to non-null type kotlin.Int");
            addOfferBottomSheet(((Integer) tag2).intValue());
            Utility utility2 = Utility.INSTANCE;
            utility2.sendBankOffersEvent(this, utility2.getBankOfferEventParams("promocode", Utility.ACTION_OFFERDETAIL_CLICKED, PromoHelper.INSTANCE.getInstance().getVerticalName(), ""));
        }
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity, net.one97.paytm.nativesdk.common.view.activity.ThemedPaytmActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityPromosearchBinding activityPromosearchBindingInflate = ActivityPromosearchBinding.inflate(getLayoutInflater());
        this.binding = activityPromosearchBindingInflate;
        ActivityPromosearchBinding activityPromosearchBinding = null;
        if (activityPromosearchBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPromosearchBindingInflate = null;
        }
        setContentView(activityPromosearchBindingInflate.getRoot());
        getWindow().setSoftInputMode(3);
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        companion.getInstance().addPromoSearchObserver(this);
        companion.getInstance().addVerifyPromoObserver(this);
        PromoHelper companion2 = companion.getInstance();
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        companion2.getAllPromo(application);
        addEditTextFocusListener();
        ActivityPromosearchBinding activityPromosearchBinding2 = this.binding;
        if (activityPromosearchBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPromosearchBinding2 = null;
        }
        activityPromosearchBinding2.tietEnterPromo.setOnClickListener(this);
        ActivityPromosearchBinding activityPromosearchBinding3 = this.binding;
        if (activityPromosearchBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPromosearchBinding3 = null;
        }
        activityPromosearchBinding3.ivClose.setOnClickListener(this);
        ActivityPromosearchBinding activityPromosearchBinding4 = this.binding;
        if (activityPromosearchBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPromosearchBinding4 = null;
        }
        activityPromosearchBinding4.tvApplyOfferButton.setOnClickListener(new OnDelayClickListener() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.PromoSearchActivity.onCreate.1
            {
                super(0L, 1, null);
            }

            @Override // net.one97.paytm.nativesdk.widget.OnDelayClickListener
            public void onDelayClick(View v10) {
                PromoSearchActivity.this.applyManualPromoCode();
                PromoSearchActivity.this.clickedItemPostition = -1;
                PromoSearchActivity.this.hidePromoError();
                PromoSearchActivity.this.applyEventAction = Utility.ACTION_APPLY_OFFER_CLICK;
            }
        });
        ActivityPromosearchBinding activityPromosearchBinding5 = this.binding;
        if (activityPromosearchBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPromosearchBinding = activityPromosearchBinding5;
        }
        activityPromosearchBinding.ivEditCross.setOnClickListener(this);
        companion.getInstance().sendScreenViewEvent(this, "/promocode", companion.getInstance().getVerticalName());
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        companion.getInstance().removePromoSearchObserver(this);
        companion.getInstance().removeVerifyPromoObserver(this);
        companion.getInstance().onPromoSearchActivityDestroy(this.isPromoApplied);
        companion.getInstance().clearAllListeners();
        super.onDestroy();
    }

    @Override // net.one97.paytm.nativesdk.app.VerifyPromoResultListener
    public void onNonPromoError(String errorMessage) {
        onVerifyPromoError(errorMessage);
    }

    @Override // net.one97.paytm.nativesdk.interfaces.PromoSearchListener
    public void onPromoSearchError(VolleyError error) {
        hidePromoList();
    }

    @Override // net.one97.paytm.nativesdk.interfaces.PromoSearchListener
    public void onPromoSearchSuccess(String responseJson) {
        PromoList promoListCreatePromoList = PromoList.INSTANCE.createPromoList(responseJson);
        ActivityPromosearchBinding activityPromosearchBinding = null;
        List<PromoListItem> codes = promoListCreatePromoList != null ? promoListCreatePromoList.getCodes() : null;
        this.mPromoItemList = codes;
        if (codes != null) {
            Intrinsics.checkNotNull(codes);
            if (!codes.isEmpty()) {
                ActivityPromosearchBinding activityPromosearchBinding2 = this.binding;
                if (activityPromosearchBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityPromosearchBinding2 = null;
                }
                activityPromosearchBinding2.llOtherOfferSeparator.setVisibility(0);
                ActivityPromosearchBinding activityPromosearchBinding3 = this.binding;
                if (activityPromosearchBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityPromosearchBinding3 = null;
                }
                activityPromosearchBinding3.promoListView.setVisibility(0);
                ActivityPromosearchBinding activityPromosearchBinding4 = this.binding;
                if (activityPromosearchBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityPromosearchBinding4 = null;
                }
                TextView textView = activityPromosearchBinding4.tvOtherOfferText;
                String string = getString(R.string.pg_select_offer_text);
                List<PromoListItem> list = this.mPromoItemList;
                textView.setText(string + " (" + (list != null ? Integer.valueOf(list.size()) : null) + ")");
                this.mPromoListAdapter = new PromoListAdapter(this, this.mPromoItemList, new OnDelayClickListener() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.PromoSearchActivity.onPromoSearchSuccess.1
                    {
                        super(0L, 1, null);
                    }

                    @Override // net.one97.paytm.nativesdk.widget.OnDelayClickListener
                    public void onDelayClick(View v10) {
                        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
                        int i10 = R.id.llOfferDetails;
                        if (numValueOf != null && numValueOf.intValue() == i10) {
                            Object tag = v10.getTag();
                            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
                            PromoSearchActivity.this.addOfferBottomSheet(((Integer) tag).intValue());
                            Utility utility = Utility.INSTANCE;
                            utility.sendBankOffersEvent(PromoSearchActivity.this, utility.getBankOfferEventParams("promocode", Utility.ACTION_OFFERDETAIL_CLICKED, PromoHelper.INSTANCE.getInstance().getVerticalName(), ""));
                            return;
                        }
                        int i11 = R.id.tvApplyOffer;
                        if (numValueOf != null && numValueOf.intValue() == i11) {
                            Object tag2 = v10.getTag();
                            Intrinsics.checkNotNull(tag2, "null cannot be cast to non-null type kotlin.Int");
                            int iIntValue = ((Integer) tag2).intValue();
                            PromoSearchActivity.this.onPromoSelected(iIntValue);
                            PromoSearchActivity.this.clickedItemPostition = iIntValue;
                            PromoSearchActivity.this.hidePromoError();
                            PromoSearchActivity.this.applyEventAction = Utility.ACTION_APPLY_CLICKED;
                        }
                    }
                });
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
                ActivityPromosearchBinding activityPromosearchBinding5 = this.binding;
                if (activityPromosearchBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityPromosearchBinding5 = null;
                }
                RecyclerView recyclerView = activityPromosearchBinding5.promoListView;
                if (recyclerView != null) {
                    recyclerView.setLayoutManager(linearLayoutManager);
                }
                ActivityPromosearchBinding activityPromosearchBinding6 = this.binding;
                if (activityPromosearchBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityPromosearchBinding6 = null;
                }
                RecyclerView recyclerView2 = activityPromosearchBinding6.promoListView;
                if (recyclerView2 != null) {
                    recyclerView2.setAdapter(this.mPromoListAdapter);
                }
                ActivityPromosearchBinding activityPromosearchBinding7 = this.binding;
                if (activityPromosearchBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityPromosearchBinding = activityPromosearchBinding7;
                }
                activityPromosearchBinding.promoListView.addItemDecoration(new ItemDecorator());
                return;
            }
        }
        hidePromoList();
    }

    @Override // net.one97.paytm.nativesdk.app.VerifyPromoResultListener
    public void onVerifyPromoError(String errorMessage) {
        PromoListItem promoListItem;
        hideVerifyLoader();
        int i10 = this.clickedItemPostition;
        if (i10 == -1) {
            showPromoError(errorMessage);
        } else {
            List<PromoListItem> list = this.mPromoItemList;
            if (list != null && (promoListItem = list.get(i10)) != null) {
                promoListItem.setPromoErrorMsg(errorMessage);
            }
            PromoListAdapter promoListAdapter = this.mPromoListAdapter;
            if (promoListAdapter != null) {
                promoListAdapter.notifyItemChanged(this.clickedItemPostition);
            }
            ActivityPromosearchBinding activityPromosearchBinding = this.binding;
            if (activityPromosearchBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityPromosearchBinding = null;
            }
            activityPromosearchBinding.promoListView.scrollToPosition(this.clickedItemPostition);
        }
        Utility utility = Utility.INSTANCE;
        String str = this.applyEventAction;
        String verticalName = PromoHelper.INSTANCE.getInstance().getVerticalName();
        if (errorMessage == null) {
            errorMessage = "";
        }
        utility.sendBankOffersEvent(this, utility.getBankOfferEventParams("promocode", str, verticalName, "failed", errorMessage, ""));
    }

    @Override // net.one97.paytm.nativesdk.app.VerifyPromoResultListener
    public void onVerifyPromoNetworkError(PaytmSDKRequestClient.ApiResponseError error) {
        String errorMsg;
        hideVerifyLoader();
        hidePromoError();
        SDKUtility.handleVerticalError(error, this);
        Utility utility = Utility.INSTANCE;
        String str = this.applyEventAction;
        String verticalName = PromoHelper.INSTANCE.getInstance().getVerticalName();
        if (error == null || (errorMsg = error.getErrorMsg()) == null) {
            errorMsg = "";
        }
        utility.sendBankOffersEvent(this, utility.getBankOfferEventParams("promocode", str, verticalName, "failed", errorMsg, "Network Error"));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0039  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008f, code lost:
    
        if (r0 == null) goto L42;
     */
    @Override // net.one97.paytm.nativesdk.app.VerifyPromoResultListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onVerifyPromoSuccess(net.one97.paytm.nativesdk.common.model.CJPayMethodResponse r6, boolean r7, net.one97.paytm.nativesdk.app.PaytmSDKRequestClient.VerifyResponseData r8) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.nativesdk.orflow.promo.view.PromoSearchActivity.onVerifyPromoSuccess(net.one97.paytm.nativesdk.common.model.CJPayMethodResponse, boolean, net.one97.paytm.nativesdk.app.PaytmSDKRequestClient$VerifyResponseData):void");
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity
    public void saveActivityFromFinish(String activityName) {
        if (getChildClassName().equals(activityName)) {
            return;
        }
        finish();
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity
    /* JADX INFO: renamed from: shouldKillActivity, reason: from getter */
    public boolean getShouldKillActivity() {
        return this.shouldKillActivity;
    }
}
