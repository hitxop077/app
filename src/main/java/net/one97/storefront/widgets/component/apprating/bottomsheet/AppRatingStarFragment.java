package net.one97.storefront.widgets.component.apprating.bottomsheet;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RatingBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.databinding.AppRatingStarBinding;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModel;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModelFactory;
import net.one97.storefront.widgets.component.utils.AppRatingUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010&\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/bottomsheet/AppRatingStarFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "initViewModel", "initUI", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroidx/databinding/VI3TfJlk;", "getViewBindingForFragment", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Landroidx/databinding/VI3TfJlk;", "", "rating", "onRatingChanged", "(F)V", "Landroid/widget/RatingBar;", "getRatingBar", "()Landroid/widget/RatingBar;", "getCrossButton", "()Landroid/view/View;", "Lnet/one97/storefront/widgets/component/apprating/viewmodel/RatingViewModel;", "ratingViewModel", "Lnet/one97/storefront/widgets/component/apprating/viewmodel/RatingViewModel;", "getRatingViewModel", "()Lnet/one97/storefront/widgets/component/apprating/viewmodel/RatingViewModel;", "setRatingViewModel", "(Lnet/one97/storefront/widgets/component/apprating/viewmodel/RatingViewModel;)V", "", "mVertical", "Ljava/lang/String;", "binding", "Landroidx/databinding/VI3TfJlk;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class AppRatingStarFragment extends Fragment {
    public static final int $stable = 8;
    private androidx.databinding.VI3TfJlk binding;
    private String mVertical;
    protected RatingViewModel ratingViewModel;

    private final void initUI() {
        String str;
        if (TextUtils.isEmpty(this.mVertical)) {
            this.mVertical = "Paytm";
        }
        RatingBar ratingBar = getRatingBar();
        if (ratingBar != null) {
            ratingBar.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.U080F
                @Override // android.widget.RatingBar.OnRatingBarChangeListener
                public final void onRatingChanged(RatingBar ratingBar2, float f10, boolean z10) {
                    this.njNibPNp.onRatingChanged(f10);
                }
            });
        }
        View crossButton = getCrossButton();
        if (crossButton != null) {
            crossButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.VI3TfJlk
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AppRatingStarFragment.initUI$lambda$2(this.njNibPNp, view);
                }
            });
        }
        androidx.databinding.VI3TfJlk vI3TfJlk = this.binding;
        if (vI3TfJlk == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vI3TfJlk = null;
        }
        AppRatingStarBinding appRatingStarBinding = vI3TfJlk instanceof AppRatingStarBinding ? (AppRatingStarBinding) vI3TfJlk : null;
        if (appRatingStarBinding == null || (str = this.mVertical) == null) {
            return;
        }
        AppCompatTextView appCompatTextView = appRatingStarBinding.tvLoveUsingPaytm;
        int i10 = R.string.love_paytm_text;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        appCompatTextView.setText(getString(i10, lowerCase));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initUI$lambda$2(AppRatingStarFragment appRatingStarFragment, View view) {
        appRatingStarFragment.getRatingViewModel().getIsClosing().setValue(Boolean.TRUE);
        AppRatingUtils.INSTANCE.fireRatingCrossClickedEvent(appRatingStarFragment.mVertical, appRatingStarFragment.getRatingViewModel().getMVerticalKey(), appRatingStarFragment.getRatingViewModel().getMTransactionDetail(), appRatingStarFragment.getRatingViewModel().getMView());
    }

    private final void initViewModel() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            setRatingViewModel((RatingViewModel) new KpPYc30(activity, new RatingViewModelFactory()).eszJ2B0a(RatingViewModel.class));
            this.mVertical = getRatingViewModel().getMVertical();
        }
    }

    public View getCrossButton() {
        androidx.databinding.VI3TfJlk vI3TfJlk = this.binding;
        if (vI3TfJlk == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vI3TfJlk = null;
        }
        AppRatingStarBinding appRatingStarBinding = vI3TfJlk instanceof AppRatingStarBinding ? (AppRatingStarBinding) vI3TfJlk : null;
        if (appRatingStarBinding != null) {
            return appRatingStarBinding.buttonCross;
        }
        return null;
    }

    public RatingBar getRatingBar() {
        androidx.databinding.VI3TfJlk vI3TfJlk = this.binding;
        if (vI3TfJlk == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vI3TfJlk = null;
        }
        AppRatingStarBinding appRatingStarBinding = vI3TfJlk instanceof AppRatingStarBinding ? (AppRatingStarBinding) vI3TfJlk : null;
        if (appRatingStarBinding != null) {
            return appRatingStarBinding.appRatingBar;
        }
        return null;
    }

    public final RatingViewModel getRatingViewModel() {
        RatingViewModel ratingViewModel = this.ratingViewModel;
        if (ratingViewModel != null) {
            return ratingViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ratingViewModel");
        return null;
    }

    public androidx.databinding.VI3TfJlk getViewBindingForFragment(LayoutInflater inflater, ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        AppRatingStarBinding appRatingStarBindingInflate = AppRatingStarBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(appRatingStarBindingInflate, "inflate(...)");
        return appRatingStarBindingInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        this.binding = getViewBindingForFragment(inflater, container);
        initViewModel();
        initUI();
        androidx.databinding.VI3TfJlk vI3TfJlk = this.binding;
        if (vI3TfJlk == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vI3TfJlk = null;
        }
        return vI3TfJlk.getRoot();
    }

    public void onRatingChanged(float rating) {
        getRatingViewModel().getRating().setValue(Float.valueOf(rating));
    }

    public final void setRatingViewModel(RatingViewModel ratingViewModel) {
        Intrinsics.checkNotNullParameter(ratingViewModel, "<set-?>");
        this.ratingViewModel = ratingViewModel;
    }
}
