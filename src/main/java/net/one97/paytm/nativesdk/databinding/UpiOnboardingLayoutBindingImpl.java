package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.instruments.upionboarding.UpiOnboardingViewModel;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class UpiOnboardingLayoutBindingImpl extends UpiOnboardingLayoutBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.singleUpiOnboardingView, 1);
        sparseIntArray.put(R.id.singleUpiOnboardingIcon, 2);
        sparseIntArray.put(R.id.singleUpiOnboardingMainText, 3);
        sparseIntArray.put(R.id.singleUpiOnboardingSubText, 4);
        sparseIntArray.put(R.id.rb_check, 5);
        sparseIntArray.put(R.id.newUpiOnboardingView, 6);
        sparseIntArray.put(R.id.newupiOnboardingIcon, 7);
        sparseIntArray.put(R.id.newupiOnboardingTextView, 8);
        sparseIntArray.put(R.id.tvOfferText, 9);
    }

    public UpiOnboardingLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 10, sIncludes, sViewsWithIds));
    }

    private boolean onChangeModel(UpiOnboardingViewModel upiOnboardingViewModel, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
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
            this.mDirtyFlags = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return onChangeModel((UpiOnboardingViewModel) obj, i11);
    }

    @Override // net.one97.paytm.nativesdk.databinding.UpiOnboardingLayoutBinding
    public void setModel(UpiOnboardingViewModel upiOnboardingViewModel) {
        this.mModel = upiOnboardingViewModel;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.model == i10) {
            setModel((UpiOnboardingViewModel) obj);
            return true;
        }
        if (BR.view != i10) {
            return false;
        }
        setView((View) obj);
        return true;
    }

    @Override // net.one97.paytm.nativesdk.databinding.UpiOnboardingLayoutBinding
    public void setView(View view) {
        this.mView = view;
    }

    private UpiOnboardingLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[6], (AppCompatImageView) objArr[7], (TextView) objArr[8], (LinearLayout) objArr[0], (RadioButton) objArr[5], (ImageView) objArr[2], (TextView) objArr[3], (TextView) objArr[4], (ConstraintLayout) objArr[1], (RoboTextView) objArr[9]);
        this.mDirtyFlags = -1L;
        this.parentLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
