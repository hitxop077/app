package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableDouble;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.CJRRatingReview;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.fragment.WriteAReviewBottomSheet;
import net.one97.storefront.view.viewmodel.RatingVHViewModel;
import net.one97.storefront.view.viewmodel.StoreRatingViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class FragmentReviewBindingImpl extends FragmentReviewBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback56;
    private final View.OnClickListener mCallback57;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;
    private final TextView mboundView3;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.header, 4);
        sparseIntArray.put(R.id.comment, 5);
    }

    public FragmentReviewBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 6, sIncludes, sViewsWithIds));
    }

    private boolean onChangeViewModelRatingValue(ObservableDouble observableDouble, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        EditText editText;
        if (i10 == 1) {
            WriteAReviewBottomSheet writeAReviewBottomSheet = this.mFragment;
            if (writeAReviewBottomSheet != null) {
                writeAReviewBottomSheet.dismiss();
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        CJRRatingReview cJRRatingReview = this.mRatingModel;
        StoreRatingViewModel storeRatingViewModel = this.mViewModel;
        if (storeRatingViewModel == null || (editText = this.comment) == null) {
            return;
        }
        editText.getText();
        if (this.comment.getText() != null) {
            this.comment.getText().toString();
            storeRatingViewModel.submitReview(this.rating, this.comment.getText().toString(), cJRRatingReview, this.closeButton);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        double d10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        StoreRatingViewModel storeRatingViewModel = this.mViewModel;
        long j11 = 25 & j10;
        if (j11 == 0) {
            d10 = 0.0d;
        } else {
            ObservableDouble ratingValue = storeRatingViewModel != null ? storeRatingViewModel.getRatingValue() : null;
            updateRegistration(0, ratingValue);
            if (ratingValue != null) {
                d10 = ratingValue.get();
            } else {
                d10 = 0.0d;
            }
        }
        if ((j10 & 16) != 0) {
            this.closeButton.setOnClickListener(this.mCallback56);
            this.mboundView3.setOnClickListener(this.mCallback57);
        }
        if (j11 != 0) {
            RatingVHViewModel.setRating(this.rating, Double.valueOf(d10));
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.mDirtyFlags != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return onChangeViewModelRatingValue((ObservableDouble) obj, i11);
    }

    @Override // net.one97.storefront.databinding.FragmentReviewBinding
    public void setFragment(WriteAReviewBottomSheet writeAReviewBottomSheet) {
        this.mFragment = writeAReviewBottomSheet;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.fragment);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.FragmentReviewBinding
    public void setRatingModel(CJRRatingReview cJRRatingReview) {
        this.mRatingModel = cJRRatingReview;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.ratingModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.fragment == i10) {
            setFragment((WriteAReviewBottomSheet) obj);
            return true;
        }
        if (BR.ratingModel == i10) {
            setRatingModel((CJRRatingReview) obj);
            return true;
        }
        if (BR.viewModel != i10) {
            return false;
        }
        setViewModel((StoreRatingViewModel) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.FragmentReviewBinding
    public void setViewModel(StoreRatingViewModel storeRatingViewModel) {
        this.mViewModel = storeRatingViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    private FragmentReviewBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (SFBaseImageView) objArr[1], (EditText) objArr[5], (TextView) objArr[4], (RatingBar) objArr[2]);
        this.mDirtyFlags = -1L;
        this.closeButton.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[3];
        this.mboundView3 = textView;
        textView.setTag(null);
        this.rating.setTag(null);
        setRootTag(view);
        this.mCallback56 = new OnClickListener(this, 1);
        this.mCallback57 = new OnClickListener(this, 2);
        invalidateAll();
    }
}
