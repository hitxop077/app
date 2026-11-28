package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class ChargesInfoDetailViewBindingImpl extends ChargesInfoDetailViewBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.close, 1);
        sparseIntArray.put(R.id.tvTitle, 2);
        sparseIntArray.put(R.id.chargesMessage, 3);
        sparseIntArray.put(R.id.tvPlatformFeeTitle, 4);
        sparseIntArray.put(R.id.tvPlatformFeeAmount, 5);
        sparseIntArray.put(R.id.tvPlatformFeeInfo, 6);
        sparseIntArray.put(R.id.separator_line, 7);
        sparseIntArray.put(R.id.tvConvenienceFeeTitle, 8);
        sparseIntArray.put(R.id.tvConvenienceFeeAmount, 9);
        sparseIntArray.put(R.id.tvConvenienceFeeInfo, 10);
        sparseIntArray.put(R.id.tvCfUPIonAccTtl, 11);
        sparseIntArray.put(R.id.tvCfUPIonAccTtl2, 12);
        sparseIntArray.put(R.id.tvCfUPIonAccAmt, 13);
        sparseIntArray.put(R.id.tvCfUPIonCCTtl, 14);
        sparseIntArray.put(R.id.tvCfUPIonCCTtlAmt, 15);
        sparseIntArray.put(R.id.tvCfUPIonCreditLineTtl, 16);
        sparseIntArray.put(R.id.tvCfUPIonCreditLineAmt, 17);
        sparseIntArray.put(R.id.tvCfOnUPIPPITtl, 18);
        sparseIntArray.put(R.id.tvCfUPIonPPIAmt, 19);
    }

    public ChargesInfoDetailViewBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 20, sIncludes, sViewsWithIds));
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
            this.mDirtyFlags = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        return true;
    }

    private ChargesInfoDetailViewBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ScrollView) objArr[3], (AppCompatImageView) objArr[1], (View) objArr[7], (TextView) objArr[18], (TextView) objArr[13], (TextView) objArr[11], (TextView) objArr[12], (TextView) objArr[14], (TextView) objArr[15], (TextView) objArr[17], (TextView) objArr[16], (TextView) objArr[19], (TextView) objArr[9], (TextView) objArr[10], (TextView) objArr[8], (TextView) objArr[5], (TextView) objArr[6], (TextView) objArr[4], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
