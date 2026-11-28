package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.CirclePageIndicator;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.customviews.SFCustomPager;
import net.one97.storefront.widgets.component.smarticongrid.viewmodel.SmartGridDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SfGridPopupLayoutBindingImpl extends SfGridPopupLayoutBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.guideline_begin, 5);
        sparseIntArray.put(R.id.guideline_end, 6);
        sparseIntArray.put(R.id.guideline_top, 7);
        sparseIntArray.put(R.id.tickerLayout, 8);
        sparseIntArray.put(R.id.gridViewPager, 9);
        sparseIntArray.put(R.id.progressLottie, 10);
    }

    public SfGridPopupLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 11, sIncludes, sViewsWithIds));
    }

    private boolean onChangeDataModel(SmartGridDataModel smartGridDataModel, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 == BR.title) {
            synchronized (this) {
                this.mDirtyFlags |= 2;
            }
            return true;
        }
        if (i10 != BR.pagerIndicatorVisibility) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        SmartGridDataModel smartGridDataModel = this.mDataModel;
        String title = null;
        int pagerIndicatorVisibility = 0;
        if ((15 & j10) != 0) {
            String tickerText = ((j10 & 9) == 0 || smartGridDataModel == null) ? null : smartGridDataModel.getTickerText();
            if ((j10 & 13) != 0 && smartGridDataModel != null) {
                pagerIndicatorVisibility = smartGridDataModel.getPagerIndicatorVisibility();
            }
            if ((j10 & 11) != 0 && smartGridDataModel != null) {
                title = smartGridDataModel.getTitle();
            }
            String str2 = title;
            title = tickerText;
            str = str2;
        } else {
            str = null;
        }
        if ((13 & j10) != 0) {
            this.indicator.setVisibility(pagerIndicatorVisibility);
        }
        if ((j10 & 9) != 0) {
            SmartGridDataModel.setImageWithDefault(this.tickerIcon, smartGridDataModel);
            cozkde5.XbU7b.osx7Pl0E(this.tickerText, title);
        }
        if ((j10 & 11) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.titleTV, str);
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
            this.mDirtyFlags = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return onChangeDataModel((SmartGridDataModel) obj, i11);
    }

    @Override // net.one97.storefront.databinding.SfGridPopupLayoutBinding
    public void setDataModel(SmartGridDataModel smartGridDataModel) {
        updateRegistration(0, smartGridDataModel);
        this.mDataModel = smartGridDataModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.dataModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.dataModel != i10) {
            return false;
        }
        setDataModel((SmartGridDataModel) obj);
        return true;
    }

    private SfGridPopupLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (SFCustomPager) objArr[9], (Guideline) objArr[5], (Guideline) objArr[6], (Guideline) objArr[7], (CirclePageIndicator) objArr[4], (ConstraintLayout) objArr[0], (LottieAnimationView) objArr[10], (SFBaseImageView) objArr[2], (LinearLayout) objArr[8], (TextView) objArr[3], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.indicator.setTag(null);
        this.popupLayout.setTag(null);
        this.tickerIcon.setTag(null);
        this.tickerText.setTag(null);
        this.titleTV.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
