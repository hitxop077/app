package net.one97.paytm.nativesdk.orflow.promo.view;

import android.content.Context;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.airbnb.lottie.LottieAnimationView;
import com.android.volley.VolleyError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.databinding.OfferDetailSheetBinding;
import net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment;
import net.one97.paytm.nativesdk.orflow.Utility;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.orflow.promo.datasource.PromoDataSource;
import net.one97.paytm.nativesdk.orflow.promo.datasource.PromoSearchRepository;
import net.one97.paytm.nativesdk.orflow.promo.model.OfferDetailModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J&\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0013H\u0016J\b\u0010\u001f\u001a\u00020\u0013H\u0002J\b\u0010 \u001a\u00020\u0013H\u0002R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/OfferDetailBottomSheet;", "Lnet/one97/paytm/nativesdk/orflow/BaseBottomSheetDialogFragment;", "<init>", "()V", "promoCode", "", "getPromoCode", "()Ljava/lang/String;", "setPromoCode", "(Ljava/lang/String;)V", "offerText", "getOfferText", "setOfferText", "tncUrl", "getTncUrl", "setTncUrl", "binding", "Lnet/one97/paytm/nativesdk/databinding/OfferDetailSheetBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "getLayoutId", "", "initView", "showLoading", "hideLoading", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OfferDetailBottomSheet extends BaseBottomSheetDialogFragment {
    public static final int $stable = 8;
    private OfferDetailSheetBinding binding;
    private String tncUrl;
    private String promoCode = "";
    private String offerText = "";

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideLoading() {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) getMView().findViewById(R.id.ltv_loading);
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
            lottieAnimationView.setAnimation("Payments-Loader.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.cancelAnimation();
        }
        OfferDetailSheetBinding offerDetailSheetBinding = this.binding;
        if (offerDetailSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            offerDetailSheetBinding = null;
        }
        offerDetailSheetBinding.ltvLoading.setVisibility(8);
    }

    private final void showLoading() {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) getMView().findViewById(R.id.ltv_loading);
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("Payments-Loader.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
        }
        OfferDetailSheetBinding offerDetailSheetBinding = this.binding;
        if (offerDetailSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            offerDetailSheetBinding = null;
        }
        offerDetailSheetBinding.ltvLoading.setVisibility(0);
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public int getLayoutId() {
        return R.layout.offer_detail_sheet;
    }

    public final String getOfferText() {
        return this.offerText;
    }

    public final String getPromoCode() {
        return this.promoCode;
    }

    public final String getTncUrl() {
        return this.tncUrl;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void initView() {
        String str = this.promoCode;
        OfferDetailSheetBinding offerDetailSheetBinding = null;
        if (str != null) {
            OfferDetailSheetBinding offerDetailSheetBinding2 = this.binding;
            if (offerDetailSheetBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                offerDetailSheetBinding2 = null;
            }
            offerDetailSheetBinding2.tvPromoCode.setText(str);
        }
        OfferDetailSheetBinding offerDetailSheetBinding3 = this.binding;
        if (offerDetailSheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            offerDetailSheetBinding3 = null;
        }
        offerDetailSheetBinding3.ivClose.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.dismissAllowingStateLoss();
            }
        });
        if (!TextUtils.isEmpty(this.offerText)) {
            OfferDetailSheetBinding offerDetailSheetBinding4 = this.binding;
            if (offerDetailSheetBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                offerDetailSheetBinding = offerDetailSheetBinding4;
            }
            offerDetailSheetBinding.tvOfferDetail.setText(Html.fromHtml(this.offerText));
            return;
        }
        if (TextUtils.isEmpty(this.tncUrl)) {
            return;
        }
        showLoading();
        PromoSearchRepository.Companion companion = PromoSearchRepository.INSTANCE;
        Context context = getContext();
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext);
        PromoSearchRepository companion2 = companion.getInstance(applicationContext);
        String str2 = this.tncUrl;
        Intrinsics.checkNotNull(str2);
        companion2.getOfferDetail(str2, new PromoDataSource.Callback<OfferDetailModel>() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.OfferDetailBottomSheet.initView.3
            @Override // com.android.volley.Response.ErrorListener
            public void onErrorResponse(VolleyError error) {
                OfferDetailBottomSheet.this.hideLoading();
            }

            @Override // com.android.volley.Response.Listener
            public void onResponse(OfferDetailModel response) {
                String terms;
                OfferDetailBottomSheet.this.hideLoading();
                if (response == null || (terms = response.getTerms()) == null) {
                    return;
                }
                OfferDetailSheetBinding offerDetailSheetBinding5 = OfferDetailBottomSheet.this.binding;
                if (offerDetailSheetBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    offerDetailSheetBinding5 = null;
                }
                offerDetailSheetBinding5.tvOfferDetail.setText(Html.fromHtml(terms));
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            savedInstanceState = getArguments();
        }
        this.promoCode = savedInstanceState != null ? savedInstanceState.getString("promoCode") : null;
        this.offerText = savedInstanceState != null ? savedInstanceState.getString("offerText") : null;
        this.tncUrl = savedInstanceState != null ? savedInstanceState.getString("tncUrl") : null;
        Utility utility = Utility.INSTANCE;
        utility.sendBankOffersEvent(getContext(), utility.getBankOfferEventParams("promocode", Utility.ACTION_OFFERDETAIL_LOADED, PromoHelper.INSTANCE.getInstance().getVerticalName(), ""));
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        OfferDetailSheetBinding offerDetailSheetBindingInflate = OfferDetailSheetBinding.inflate(inflater);
        this.binding = offerDetailSheetBindingInflate;
        if (offerDetailSheetBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            offerDetailSheetBindingInflate = null;
        }
        setMView(offerDetailSheetBindingInflate.getRoot());
        return getMView();
    }

    public final void setOfferText(String str) {
        this.offerText = str;
    }

    public final void setPromoCode(String str) {
        this.promoCode = str;
    }

    public final void setTncUrl(String str) {
        this.tncUrl = str;
    }
}
