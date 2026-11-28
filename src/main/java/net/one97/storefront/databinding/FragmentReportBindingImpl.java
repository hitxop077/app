package net.one97.storefront.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableInt;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import cozkde5.RFQ3AA8;
import epklhjf.MY3jR;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.fragment.ReportReviewBottomSheet;
import net.one97.storefront.view.viewmodel.StoreRatingViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class FragmentReportBindingImpl extends FragmentReportBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback130;
    private final View.OnClickListener mCallback131;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;
    private final TextView mboundView5;

    public FragmentReportBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 6, sIncludes, sViewsWithIds));
    }

    private boolean onChangeViewModelGetShowReviewSuccess(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeViewModelShowReviewSuccess(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        ReportReviewBottomSheet reportReviewBottomSheet;
        if (i10 != 1) {
            if (i10 == 2 && (reportReviewBottomSheet = this.mFragment) != null) {
                reportReviewBottomSheet.onReportClick();
                return;
            }
            return;
        }
        ReportReviewBottomSheet reportReviewBottomSheet2 = this.mFragment;
        if (reportReviewBottomSheet2 != null) {
            reportReviewBottomSheet2.dismiss();
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        Drawable drawableAXYSYCVY;
        String buttonText;
        String str;
        int i10;
        int i11;
        boolean z10;
        String string;
        String headerText;
        int headerImage;
        Context context;
        int i12;
        ObservableInt showReviewSuccess;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        StoreRatingViewModel storeRatingViewModel = this.mViewModel;
        String str2 = null;
        if ((27 & j10) != 0) {
            long j13 = j10 & 25;
            if (j13 != 0) {
                if (storeRatingViewModel != null) {
                    showReviewSuccess = storeRatingViewModel.getShowReviewSuccess();
                    j11 = 0;
                } else {
                    j11 = 0;
                    showReviewSuccess = null;
                }
                updateRegistration(0, showReviewSuccess);
                i10 = showReviewSuccess != null ? showReviewSuccess.get() : 0;
                if (storeRatingViewModel != null) {
                    buttonText = storeRatingViewModel.getButtonText(i10);
                    headerText = storeRatingViewModel.getHeaderText(i10);
                    headerImage = storeRatingViewModel.getHeaderImage(i10);
                } else {
                    buttonText = null;
                    headerText = null;
                    headerImage = 0;
                }
                z10 = i10 == 1;
                if (j13 != 0) {
                    j10 = z10 ? j10 | 1024 : j10 | 512;
                }
            } else {
                j11 = 0;
                buttonText = null;
                headerText = null;
                i10 = 0;
                headerImage = 0;
                z10 = false;
            }
            long j14 = j10 & 26;
            if (j14 != j11) {
                ObservableInt showReviewSuccess2 = storeRatingViewModel != null ? storeRatingViewModel.getShowReviewSuccess() : null;
                updateRegistration(1, showReviewSuccess2);
                boolean z11 = (showReviewSuccess2 != null ? showReviewSuccess2.get() : 0) == 1;
                if (j14 != j11) {
                    j10 |= z11 ? 64L : 32L;
                }
                if (z11) {
                    context = this.tickIcon.getContext();
                    i12 = R.drawable.sf_ic_tick;
                } else {
                    context = this.tickIcon.getContext();
                    i12 = R.drawable.sf_alert_icon_map;
                }
                drawableAXYSYCVY = MY3jR.aXYSYCVY(context, i12);
            } else {
                drawableAXYSYCVY = null;
            }
            str = headerText;
            i11 = headerImage;
            j12 = 26;
        } else {
            j11 = 0;
            j12 = 26;
            drawableAXYSYCVY = null;
            buttonText = null;
            str = null;
            i10 = 0;
            i11 = 0;
            z10 = false;
        }
        long j15 = j10 & 512;
        if (j15 != j11) {
            boolean z12 = i10 == 2;
            if (j15 != j11) {
                j10 |= z12 ? 256L : 128L;
            }
            string = this.header.getResources().getString(z12 ? R.string.oops : R.string.report_review);
        } else {
            string = null;
        }
        long j16 = j10 & 25;
        if (j16 != j11) {
            if (z10) {
                string = this.header.getResources().getString(R.string.report_review_success);
            }
            str2 = string;
        }
        if ((16 & j10) != j11) {
            this.closeButton.setOnClickListener(this.mCallback130);
            this.mboundView5.setOnClickListener(this.mCallback131);
        }
        if (j16 != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.content, str);
            cozkde5.XbU7b.osx7Pl0E(this.header, str2);
            cozkde5.XbU7b.osx7Pl0E(this.mboundView5, buttonText);
            this.tickIcon.setVisibility(i11);
        }
        if ((j10 & j12) != j11) {
            RFQ3AA8.eszJ2B0a(this.tickIcon, drawableAXYSYCVY);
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
        if (i10 == 0) {
            return onChangeViewModelGetShowReviewSuccess((ObservableInt) obj, i11);
        }
        if (i10 != 1) {
            return false;
        }
        return onChangeViewModelShowReviewSuccess((ObservableInt) obj, i11);
    }

    @Override // net.one97.storefront.databinding.FragmentReportBinding
    public void setFragment(ReportReviewBottomSheet reportReviewBottomSheet) {
        this.mFragment = reportReviewBottomSheet;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.fragment);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.fragment == i10) {
            setFragment((ReportReviewBottomSheet) obj);
            return true;
        }
        if (BR.viewModel != i10) {
            return false;
        }
        setViewModel((StoreRatingViewModel) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.FragmentReportBinding
    public void setViewModel(StoreRatingViewModel storeRatingViewModel) {
        this.mViewModel = storeRatingViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    private FragmentReportBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (SFBaseImageView) objArr[1], (TextView) objArr[4], (TextView) objArr[3], (SFBaseImageView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.closeButton.setTag(null);
        this.content.setTag(null);
        this.header.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[5];
        this.mboundView5 = textView;
        textView.setTag(null);
        this.tickIcon.setTag(null);
        setRootTag(view);
        this.mCallback130 = new OnClickListener(this, 1);
        this.mCallback131 = new OnClickListener(this, 2);
        invalidateAll();
    }
}
