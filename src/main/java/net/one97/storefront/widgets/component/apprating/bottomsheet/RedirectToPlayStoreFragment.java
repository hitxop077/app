package net.one97.storefront.widgets.component.apprating.bottomsheet;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.databinding.RedirectPlaystoreBinding;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGTMConstants;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModel;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModelFactory;
import net.one97.storefront.widgets.component.utils.AppRatingUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u001a\u001a\u00020\u0017H\u0016J\n\u0010\u001b\u001a\u0004\u0018\u00010\u000fH\u0016J\n\u0010\u001c\u001a\u0004\u0018\u00010\u000fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/bottomsheet/RedirectToPlayStoreFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "mVertical", "", "mVerticalKey", "mTransactionDetail", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "openPlayStoreDeeplink", "imageView", "Landroid/widget/ImageView;", "binding", "Lnet/one97/storefront/databinding/RedirectPlaystoreBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", SFConstants.VIEW, "getNowNowButton", "loadImage", "getCancelButton", "getRateUsButton", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class RedirectToPlayStoreFragment extends Fragment {
    public static final int $stable = 8;
    private RedirectPlaystoreBinding binding;
    private ImageView imageView;
    private String mTransactionDetail;
    private String openPlayStoreDeeplink;
    private String mVertical = "";
    private String mVerticalKey = "";
    private String imageUrl = "";

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$4$lambda$1(RatingViewModel ratingViewModel, RedirectToPlayStoreFragment redirectToPlayStoreFragment, View view) {
        ratingViewModel.setInlineRatingSubmitCommitted(true);
        if (TextUtils.isEmpty(redirectToPlayStoreFragment.openPlayStoreDeeplink)) {
            p497q7.Lx1jI.sjlceay(redirectToPlayStoreFragment.getContext());
        } else {
            AppRatingUtils.INSTANCE.fireRatingDeeplink(redirectToPlayStoreFragment.getActivity(), redirectToPlayStoreFragment.openPlayStoreDeeplink, null);
        }
        AppRatingUtils.INSTANCE.firePlaystorePopupCTAClickEvent(redirectToPlayStoreFragment.mVertical, redirectToPlayStoreFragment.mVerticalKey, redirectToPlayStoreFragment.mTransactionDetail, ratingViewModel.getMView());
        ratingViewModel.getDimissPopup().setValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$4$lambda$2(RedirectToPlayStoreFragment redirectToPlayStoreFragment, RatingViewModel ratingViewModel, View view) {
        AppRatingUtils.INSTANCE.firePlaystorePopupCTACancelEvent(redirectToPlayStoreFragment.mVertical, redirectToPlayStoreFragment.mVerticalKey, redirectToPlayStoreFragment.mTransactionDetail, ratingViewModel.getMView());
        ratingViewModel.getDimissPopup().setValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$4$lambda$3(RedirectToPlayStoreFragment redirectToPlayStoreFragment, RatingViewModel ratingViewModel, View view) {
        AppRatingUtils.INSTANCE.firePlaystorePopupCTACancelEvent(redirectToPlayStoreFragment.mVertical, redirectToPlayStoreFragment.mVerticalKey, redirectToPlayStoreFragment.mTransactionDetail, ratingViewModel.getMView());
        ratingViewModel.getDimissPopup().setValue(Boolean.TRUE);
    }

    public View getCancelButton() {
        RedirectPlaystoreBinding redirectPlaystoreBinding = this.binding;
        if (redirectPlaystoreBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            redirectPlaystoreBinding = null;
        }
        return redirectPlaystoreBinding.cancelButton;
    }

    public View getNowNowButton() {
        return null;
    }

    public View getRateUsButton() {
        RedirectPlaystoreBinding redirectPlaystoreBinding = this.binding;
        if (redirectPlaystoreBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            redirectPlaystoreBinding = null;
        }
        return redirectPlaystoreBinding.rateUsButton;
    }

    public void loadImage() {
        String str = this.imageUrl;
        ImageView imageView = null;
        if (str != null) {
            ImageView imageView2 = this.imageView;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageView");
                imageView2 = null;
            }
            ViewUtils.loadImage(str, imageView2, R.drawable.sf_star_popup_selected);
        }
        if (this.imageUrl == null) {
            ImageView imageView3 = this.imageView;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageView");
            } else {
                imageView = imageView3;
            }
            ImageUtility.loadDrawablePlaceholderAsync(imageView, requireContext(), R.drawable.sf_star_popup_selected);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        RedirectPlaystoreBinding redirectPlaystoreBindingInflate = RedirectPlaystoreBinding.inflate(inflater, container, false);
        this.binding = redirectPlaystoreBindingInflate;
        RedirectPlaystoreBinding redirectPlaystoreBinding = null;
        if (redirectPlaystoreBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            redirectPlaystoreBindingInflate = null;
        }
        this.imageView = redirectPlaystoreBindingInflate.star;
        RedirectPlaystoreBinding redirectPlaystoreBinding2 = this.binding;
        if (redirectPlaystoreBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            redirectPlaystoreBinding = redirectPlaystoreBinding2;
        }
        return redirectPlaystoreBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mVertical = arguments.getString("vertical", "");
            this.mVerticalKey = arguments.getString(SFConstants.INTENT_PARAM_VERTICAL_KEY, "");
            this.mTransactionDetail = arguments.getString("transaction_detail");
            this.imageUrl = arguments.getString(SFConstants.PLAYSTORE_IMAGE_URL, "");
            this.openPlayStoreDeeplink = arguments.getString(SFGTMConstants.OPEN_PLAY_STORE_DEEPLINK, "");
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            final RatingViewModel ratingViewModel = (RatingViewModel) new KpPYc30(activity, new RatingViewModelFactory()).eszJ2B0a(RatingViewModel.class);
            View rateUsButton = getRateUsButton();
            if (rateUsButton != null) {
                rateUsButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.LksRT6
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        RedirectToPlayStoreFragment.onViewCreated$lambda$4$lambda$1(ratingViewModel, this, view2);
                    }
                });
            }
            View cancelButton = getCancelButton();
            if (cancelButton != null) {
                cancelButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.RkdvoZ
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        RedirectToPlayStoreFragment.onViewCreated$lambda$4$lambda$2(this.njNibPNp, ratingViewModel, view2);
                    }
                });
            }
            View nowNowButton = getNowNowButton();
            if (nowNowButton != null) {
                nowNowButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.IMpOqqn
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        RedirectToPlayStoreFragment.onViewCreated$lambda$4$lambda$3(this.njNibPNp, ratingViewModel, view2);
                    }
                });
            }
            loadImage();
        }
    }
}
