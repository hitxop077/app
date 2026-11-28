package net.one97.storefront.widgets.component.apprating.bottomsheet;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.databinding.AppRatingIssueCategoryBinding;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModel;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModelFactory;
import net.one97.storefront.widgets.component.model.RatingL1;
import net.one97.storefront.widgets.component.model.RatingL2;
import net.one97.storefront.widgets.component.utils.AppRatingUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J&\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u001a\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001e\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010 J\b\u0010!\u001a\u00020\u0006H\u0002J\b\u0010\"\u001a\u00020\u0006H\u0002J\b\u0010#\u001a\u00020\u001cH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/bottomsheet/AppRatingIssueCategoryL2Fragment;", "Landroidx/fragment/app/Fragment;", "Lnet/one97/storefront/widgets/component/apprating/bottomsheet/CategorySelectedListener;", "<init>", "()V", "vertical", "", "selectedList", "", "getSelectedList", "()Ljava/util/List;", "setSelectedList", "(Ljava/util/List;)V", "selectedRating", "", "ratingViewModel", "Lnet/one97/storefront/widgets/component/apprating/viewmodel/RatingViewModel;", "binding", "Lnet/one97/storefront/databinding/AppRatingIssueCategoryBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", SFConstants.VIEW, "updateUI", "ratingL2", "Lnet/one97/storefront/widgets/component/model/RatingL2;", "getUserFeedback", "getUserComment", "notifyOnItemSelection", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppRatingIssueCategoryL2Fragment extends Fragment implements CategorySelectedListener {
    public static final int $stable = 8;
    private AppRatingIssueCategoryBinding binding;
    private RatingViewModel ratingViewModel;
    public List<String> selectedList;
    private int selectedRating;
    private String vertical;

    private final String getUserComment() {
        AppRatingIssueCategoryBinding appRatingIssueCategoryBinding = this.binding;
        if (appRatingIssueCategoryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            appRatingIssueCategoryBinding = null;
        }
        AppCompatEditText appCompatEditText = appRatingIssueCategoryBinding.etComments;
        return String.valueOf(appCompatEditText != null ? appCompatEditText.getText() : null);
    }

    private final String getUserFeedback() {
        if (getSelectedList() == null || getSelectedList().size() <= 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        int size = getSelectedList().size();
        for (int i10 = 0; i10 < size; i10++) {
            sb2.append(getSelectedList().get(i10));
            if (i10 != getSelectedList().size() - 1) {
                sb2.append(",");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateUI$lambda$4(AppRatingIssueCategoryL2Fragment appRatingIssueCategoryL2Fragment, View view) {
        AppRatingUtils appRatingUtils = AppRatingUtils.INSTANCE;
        RatingViewModel ratingViewModel = appRatingIssueCategoryL2Fragment.ratingViewModel;
        RatingViewModel ratingViewModel2 = null;
        if (ratingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ratingViewModel");
            ratingViewModel = null;
        }
        String mVertical = ratingViewModel.getMVertical();
        RatingViewModel ratingViewModel3 = appRatingIssueCategoryL2Fragment.ratingViewModel;
        if (ratingViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ratingViewModel");
            ratingViewModel3 = null;
        }
        String mVerticalKey = ratingViewModel3.getMVerticalKey();
        RatingViewModel ratingViewModel4 = appRatingIssueCategoryL2Fragment.ratingViewModel;
        if (ratingViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ratingViewModel");
            ratingViewModel4 = null;
        }
        String mTransactionDetail = ratingViewModel4.getMTransactionDetail();
        RatingViewModel ratingViewModel5 = appRatingIssueCategoryL2Fragment.ratingViewModel;
        if (ratingViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ratingViewModel");
            ratingViewModel5 = null;
        }
        appRatingUtils.fireFeedbackCrossClickedEvent(mVertical, mVerticalKey, mTransactionDetail, ratingViewModel5.getMView());
        RatingViewModel ratingViewModel6 = appRatingIssueCategoryL2Fragment.ratingViewModel;
        if (ratingViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ratingViewModel");
        } else {
            ratingViewModel2 = ratingViewModel6;
        }
        ratingViewModel2.getDimissPopup().setValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateUI$lambda$5(AppRatingIssueCategoryL2Fragment appRatingIssueCategoryL2Fragment, View view) {
        RatingViewModel ratingViewModel = appRatingIssueCategoryL2Fragment.ratingViewModel;
        RatingViewModel ratingViewModel2 = null;
        if (ratingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ratingViewModel");
            ratingViewModel = null;
        }
        ratingViewModel.setInlineRatingSubmitCommitted(true);
        RatingViewModel ratingViewModel3 = appRatingIssueCategoryL2Fragment.ratingViewModel;
        if (ratingViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ratingViewModel");
            ratingViewModel3 = null;
        }
        ratingViewModel3.getIsFormSubmit().setValue(Boolean.TRUE);
        AppRatingUtils appRatingUtils = AppRatingUtils.INSTANCE;
        RatingViewModel ratingViewModel4 = appRatingIssueCategoryL2Fragment.ratingViewModel;
        if (ratingViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ratingViewModel");
            ratingViewModel4 = null;
        }
        String mVertical = ratingViewModel4.getMVertical();
        String userFeedback = appRatingIssueCategoryL2Fragment.getUserFeedback();
        String userComment = appRatingIssueCategoryL2Fragment.getUserComment();
        RatingViewModel ratingViewModel5 = appRatingIssueCategoryL2Fragment.ratingViewModel;
        if (ratingViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ratingViewModel");
            ratingViewModel5 = null;
        }
        String mVerticalKey = ratingViewModel5.getMVerticalKey();
        int i10 = appRatingIssueCategoryL2Fragment.selectedRating;
        RatingViewModel ratingViewModel6 = appRatingIssueCategoryL2Fragment.ratingViewModel;
        if (ratingViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ratingViewModel");
            ratingViewModel6 = null;
        }
        String mTransactionDetail = ratingViewModel6.getMTransactionDetail();
        RatingViewModel ratingViewModel7 = appRatingIssueCategoryL2Fragment.ratingViewModel;
        if (ratingViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ratingViewModel");
        } else {
            ratingViewModel2 = ratingViewModel7;
        }
        appRatingUtils.fireFeedbackSubmitEvent(mVertical, userFeedback, userComment, mVerticalKey, i10, mTransactionDetail, ratingViewModel2.getMView());
    }

    public final List<String> getSelectedList() {
        List<String> list = this.selectedList;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectedList");
        return null;
    }

    @Override // net.one97.storefront.widgets.component.apprating.bottomsheet.CategorySelectedListener
    public void notifyOnItemSelection() {
        AppRatingIssueCategoryBinding appRatingIssueCategoryBinding = null;
        if (getSelectedList().size() > 0) {
            AppRatingIssueCategoryBinding appRatingIssueCategoryBinding2 = this.binding;
            if (appRatingIssueCategoryBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                appRatingIssueCategoryBinding2 = null;
            }
            appRatingIssueCategoryBinding2.bSubmit.setEnabled(true);
            AppRatingIssueCategoryBinding appRatingIssueCategoryBinding3 = this.binding;
            if (appRatingIssueCategoryBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                appRatingIssueCategoryBinding = appRatingIssueCategoryBinding3;
            }
            appRatingIssueCategoryBinding.bSubmit.setAlpha(1.0f);
            return;
        }
        AppRatingIssueCategoryBinding appRatingIssueCategoryBinding4 = this.binding;
        if (appRatingIssueCategoryBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            appRatingIssueCategoryBinding4 = null;
        }
        appRatingIssueCategoryBinding4.bSubmit.setEnabled(false);
        AppRatingIssueCategoryBinding appRatingIssueCategoryBinding5 = this.binding;
        if (appRatingIssueCategoryBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            appRatingIssueCategoryBinding = appRatingIssueCategoryBinding5;
        }
        appRatingIssueCategoryBinding.bSubmit.setAlpha(0.5f);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        AppRatingIssueCategoryBinding appRatingIssueCategoryBindingInflate = AppRatingIssueCategoryBinding.inflate(inflater, container, false);
        this.binding = appRatingIssueCategoryBindingInflate;
        AppRatingIssueCategoryBinding appRatingIssueCategoryBinding = null;
        if (appRatingIssueCategoryBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            appRatingIssueCategoryBindingInflate = null;
        }
        appRatingIssueCategoryBindingInflate.etComments.setVisibility(0);
        AppRatingIssueCategoryBinding appRatingIssueCategoryBinding2 = this.binding;
        if (appRatingIssueCategoryBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            appRatingIssueCategoryBinding2 = null;
        }
        appRatingIssueCategoryBinding2.bSubmit.setVisibility(0);
        AppRatingIssueCategoryBinding appRatingIssueCategoryBinding3 = this.binding;
        if (appRatingIssueCategoryBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            appRatingIssueCategoryBinding = appRatingIssueCategoryBinding3;
        }
        return appRatingIssueCategoryBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setSelectedList(new ArrayList());
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.ratingViewModel = (RatingViewModel) new KpPYc30(activity, new RatingViewModelFactory()).eszJ2B0a(RatingViewModel.class);
        }
        RatingViewModel ratingViewModel = this.ratingViewModel;
        if (ratingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ratingViewModel");
            ratingViewModel = null;
        }
        String mVertical = ratingViewModel.getMVertical();
        this.vertical = mVertical;
        if (TextUtils.isEmpty(mVertical)) {
            this.vertical = "Paytm";
        }
        RatingViewModel ratingViewModel2 = this.ratingViewModel;
        if (ratingViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ratingViewModel");
            ratingViewModel2 = null;
        }
        RatingL1 ratingL1 = (RatingL1) ratingViewModel2.getSelectedL1().getValue();
        updateUI(ratingL1 != null ? ratingL1.getL2List() : null);
    }

    public final void setSelectedList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.selectedList = list;
    }

    public final void updateUI(RatingL2 ratingL2) {
        List<String> list;
        String string;
        Context context = getContext();
        AppRatingIssueCategoryBinding appRatingIssueCategoryBinding = null;
        if (context != null) {
            int userSavedRating = AppRatingUtils.INSTANCE.getUserSavedRating(context);
            AppRatingIssueCategoryBinding appRatingIssueCategoryBinding2 = this.binding;
            if (appRatingIssueCategoryBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                appRatingIssueCategoryBinding2 = null;
            }
            appRatingIssueCategoryBinding2.etComments.setHint((userSavedRating == 1 || userSavedRating == 2) ? getString(R.string.comment_box_hint_rating_1_or_2) : getString(R.string.comment_box_hint_rating_3));
            AppRatingIssueCategoryBinding appRatingIssueCategoryBinding3 = this.binding;
            if (appRatingIssueCategoryBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                appRatingIssueCategoryBinding3 = null;
            }
            AppCompatTextView appCompatTextView = appRatingIssueCategoryBinding3.tvLoveUsingPaytm;
            if (userSavedRating == 1 || userSavedRating == 2) {
                string = getString(R.string.question_text_rating_1_or_2, this.vertical);
            } else if (userSavedRating == 3 || userSavedRating == 4 || userSavedRating == 5) {
                string = getString(R.string.question_text_rating_3_and_above);
            } else {
                string = ratingL2 != null ? ratingL2.getQuestion() : null;
            }
            appCompatTextView.setText(string);
        }
        if (ratingL2 != null && (list = ratingL2.getList()) != null) {
            IssueL2Adapter issueL2Adapter = new IssueL2Adapter(list, getSelectedList(), this);
            AppRatingIssueCategoryBinding appRatingIssueCategoryBinding4 = this.binding;
            if (appRatingIssueCategoryBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                appRatingIssueCategoryBinding4 = null;
            }
            appRatingIssueCategoryBinding4.rvChoices.setLayoutManager(new LinearLayoutManager(getContext()));
            AppRatingIssueCategoryBinding appRatingIssueCategoryBinding5 = this.binding;
            if (appRatingIssueCategoryBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                appRatingIssueCategoryBinding5 = null;
            }
            appRatingIssueCategoryBinding5.rvChoices.setAdapter(issueL2Adapter);
        }
        Context context2 = getContext();
        if (context2 != null) {
            this.selectedRating = AppRatingUtils.INSTANCE.getUserSavedRating(context2);
        }
        AppRatingIssueCategoryBinding appRatingIssueCategoryBinding6 = this.binding;
        if (appRatingIssueCategoryBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            appRatingIssueCategoryBinding6 = null;
        }
        appRatingIssueCategoryBinding6.cancelButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.VVpVRy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppRatingIssueCategoryL2Fragment.updateUI$lambda$4(this.njNibPNp, view);
            }
        });
        AppRatingIssueCategoryBinding appRatingIssueCategoryBinding7 = this.binding;
        if (appRatingIssueCategoryBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            appRatingIssueCategoryBinding7 = null;
        }
        appRatingIssueCategoryBinding7.bSubmit.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.SFMiYa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppRatingIssueCategoryL2Fragment.updateUI$lambda$5(this.njNibPNp, view);
            }
        });
        AppRatingIssueCategoryBinding appRatingIssueCategoryBinding8 = this.binding;
        if (appRatingIssueCategoryBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            appRatingIssueCategoryBinding8 = null;
        }
        appRatingIssueCategoryBinding8.etComments.setImeOptions(6);
        AppRatingIssueCategoryBinding appRatingIssueCategoryBinding9 = this.binding;
        if (appRatingIssueCategoryBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            appRatingIssueCategoryBinding = appRatingIssueCategoryBinding9;
        }
        appRatingIssueCategoryBinding.etComments.setRawInputType(1);
    }
}
