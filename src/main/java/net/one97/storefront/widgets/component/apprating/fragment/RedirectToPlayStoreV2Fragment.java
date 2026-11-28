package net.one97.storefront.widgets.component.apprating.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.databinding.LytRedirectPlaystoreV2Binding;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.apprating.AppRatingV2ThemeHelper;
import net.one97.storefront.widgets.component.apprating.bottomsheet.RedirectToPlayStoreFragment;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModel;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModelFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u0014\u001a\u00020\u000fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/fragment/RedirectToPlayStoreV2Fragment;", "Lnet/one97/storefront/widgets/component/apprating/bottomsheet/RedirectToPlayStoreFragment;", "<init>", "()V", "binding", "Lnet/one97/storefront/databinding/LytRedirectPlaystoreV2Binding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", SFConstants.VIEW, "getCancelButton", "getRateUsButton", "getNowNowButton", "loadImage", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RedirectToPlayStoreV2Fragment extends RedirectToPlayStoreFragment {
    public static final int $stable = 8;
    private LytRedirectPlaystoreV2Binding binding;

    @Override // net.one97.storefront.widgets.component.apprating.bottomsheet.RedirectToPlayStoreFragment
    public View getCancelButton() {
        LytRedirectPlaystoreV2Binding lytRedirectPlaystoreV2Binding = this.binding;
        if (lytRedirectPlaystoreV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytRedirectPlaystoreV2Binding = null;
        }
        return lytRedirectPlaystoreV2Binding.imgCross;
    }

    @Override // net.one97.storefront.widgets.component.apprating.bottomsheet.RedirectToPlayStoreFragment
    public View getNowNowButton() {
        LytRedirectPlaystoreV2Binding lytRedirectPlaystoreV2Binding = this.binding;
        if (lytRedirectPlaystoreV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytRedirectPlaystoreV2Binding = null;
        }
        return lytRedirectPlaystoreV2Binding.notNowButton;
    }

    @Override // net.one97.storefront.widgets.component.apprating.bottomsheet.RedirectToPlayStoreFragment
    public View getRateUsButton() {
        LytRedirectPlaystoreV2Binding lytRedirectPlaystoreV2Binding = this.binding;
        if (lytRedirectPlaystoreV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytRedirectPlaystoreV2Binding = null;
        }
        return lytRedirectPlaystoreV2Binding.rateUsButton;
    }

    @Override // net.one97.storefront.widgets.component.apprating.bottomsheet.RedirectToPlayStoreFragment
    public void loadImage() {
        String verticalName;
        FragmentActivity activity = getActivity();
        LytRedirectPlaystoreV2Binding lytRedirectPlaystoreV2Binding = null;
        String str = "";
        String str2 = SFConstants.DEFAULT_VERTICAL_NAME_RATING;
        if (activity != null) {
            RatingViewModel ratingViewModel = (RatingViewModel) new KpPYc30(activity, new RatingViewModelFactory()).eszJ2B0a(RatingViewModel.class);
            String imageUrl = ratingViewModel.getImageUrl(RatingViewModel.KEY_REDIRECT_PLAYSTORE_IMAGE_URL);
            if (imageUrl.length() <= 0) {
                imageUrl = null;
            }
            if (imageUrl != null) {
                net.one97.storefront.modal.sfcommon.View mView = ratingViewModel.getMView();
                if (mView != null && (verticalName = mView.getVerticalName()) != null) {
                    str2 = verticalName;
                }
                str = imageUrl;
            }
        }
        String str3 = str;
        String str4 = str2;
        LytRedirectPlaystoreV2Binding lytRedirectPlaystoreV2Binding2 = this.binding;
        if (lytRedirectPlaystoreV2Binding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            lytRedirectPlaystoreV2Binding = lytRedirectPlaystoreV2Binding2;
        }
        ImageUtility.loadImageAsync(lytRedirectPlaystoreV2Binding.star, getActivity(), str3, str4, R.drawable.sf_rating_default_image, (MetaDetails) null);
    }

    @Override // net.one97.storefront.widgets.component.apprating.bottomsheet.RedirectToPlayStoreFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LytRedirectPlaystoreV2Binding lytRedirectPlaystoreV2BindingInflate = LytRedirectPlaystoreV2Binding.inflate(inflater, container, false);
        this.binding = lytRedirectPlaystoreV2BindingInflate;
        if (lytRedirectPlaystoreV2BindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytRedirectPlaystoreV2BindingInflate = null;
        }
        View root = lytRedirectPlaystoreV2BindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // net.one97.storefront.widgets.component.apprating.bottomsheet.RedirectToPlayStoreFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            RatingViewModel ratingViewModel = (RatingViewModel) new KpPYc30(activity, new RatingViewModelFactory()).eszJ2B0a(RatingViewModel.class);
            LytRedirectPlaystoreV2Binding lytRedirectPlaystoreV2Binding = this.binding;
            LytRedirectPlaystoreV2Binding lytRedirectPlaystoreV2Binding2 = null;
            if (lytRedirectPlaystoreV2Binding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                lytRedirectPlaystoreV2Binding = null;
            }
            AppCompatTextView appCompatTextView = lytRedirectPlaystoreV2Binding.txvTitle;
            String string = getString(R.string.would_you_rate_us);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            appCompatTextView.setText(ratingViewModel.getPlaystoreTitle(string));
            LytRedirectPlaystoreV2Binding lytRedirectPlaystoreV2Binding3 = this.binding;
            if (lytRedirectPlaystoreV2Binding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                lytRedirectPlaystoreV2Binding3 = null;
            }
            AppCompatTextView appCompatTextView2 = lytRedirectPlaystoreV2Binding3.txvSubtitle;
            String string2 = getString(R.string.jr_app_rating_playstore_subtitle);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            appCompatTextView2.setText(ratingViewModel.getPlaystoreSubTitle(string2));
            LytRedirectPlaystoreV2Binding lytRedirectPlaystoreV2Binding4 = this.binding;
            if (lytRedirectPlaystoreV2Binding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                lytRedirectPlaystoreV2Binding4 = null;
            }
            AppCompatTextView appCompatTextView3 = lytRedirectPlaystoreV2Binding4.rateUsButton;
            String string3 = getString(R.string.sure_rate_us);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            appCompatTextView3.setText(ratingViewModel.getPlaystoreConfirmTitle(string3));
            LytRedirectPlaystoreV2Binding lytRedirectPlaystoreV2Binding5 = this.binding;
            if (lytRedirectPlaystoreV2Binding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                lytRedirectPlaystoreV2Binding5 = null;
            }
            AppCompatTextView appCompatTextView4 = lytRedirectPlaystoreV2Binding5.notNowButton;
            String string4 = getString(R.string.not_now_rate_us);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            appCompatTextView4.setText(ratingViewModel.getPlaystoreCancelTitle(string4));
            AppRatingV2ThemeHelper appRatingV2ThemeHelper = AppRatingV2ThemeHelper.INSTANCE;
            LytRedirectPlaystoreV2Binding lytRedirectPlaystoreV2Binding6 = this.binding;
            if (lytRedirectPlaystoreV2Binding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                lytRedirectPlaystoreV2Binding2 = lytRedirectPlaystoreV2Binding6;
            }
            appRatingV2ThemeHelper.applyPlayStoreScreenTheme(lytRedirectPlaystoreV2Binding2, ratingViewModel.getCustomAction());
        }
    }
}
