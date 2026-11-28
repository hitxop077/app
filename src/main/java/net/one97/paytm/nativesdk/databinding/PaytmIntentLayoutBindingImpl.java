package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.instruments.paytmIntent.viewmodel.PaytmIntentViewModel;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PaytmIntentLayoutBindingImpl extends PaytmIntentLayoutBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.paytmIntentLayout, 1);
        sparseIntArray.put(R.id.rb_check, 2);
        sparseIntArray.put(R.id.txt_primary_info, 3);
        sparseIntArray.put(R.id.ivUpiIcon, 4);
        sparseIntArray.put(R.id.ivPaytmIntentIcon, 5);
        sparseIntArray.put(R.id.tvError, 6);
        sparseIntArray.put(R.id.llChargesAndOfferDetailPaytmUpi, 7);
    }

    public PaytmIntentLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 8, sIncludes, sViewsWithIds));
    }

    private boolean onChangeViewModel(PaytmIntentViewModel paytmIntentViewModel, int i10) {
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
        return onChangeViewModel((PaytmIntentViewModel) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.view == i10) {
            setView((View) obj);
            return true;
        }
        if (BR.viewModel != i10) {
            return false;
        }
        setViewModel((PaytmIntentViewModel) obj);
        return true;
    }

    @Override // net.one97.paytm.nativesdk.databinding.PaytmIntentLayoutBinding
    public void setView(View view) {
        this.mView = view;
    }

    @Override // net.one97.paytm.nativesdk.databinding.PaytmIntentLayoutBinding
    public void setViewModel(PaytmIntentViewModel paytmIntentViewModel) {
        this.mViewModel = paytmIntentViewModel;
    }

    private PaytmIntentLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ImageView) objArr[5], (ImageView) objArr[4], (ChargesAndOfferDetailView) objArr[7], (LinearLayout) objArr[0], (ConstraintLayout) objArr[1], (RadioButton) objArr[2], (TextView) objArr[6], (RoboTextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.llTopLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
