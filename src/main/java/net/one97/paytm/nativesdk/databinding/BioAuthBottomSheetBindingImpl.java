package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BioAuthBottomSheetBindingImpl extends BioAuthBottomSheetBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final FrameLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.bioAuthScrollContent, 1);
        sparseIntArray.put(R.id.ivBioAuthHero, 2);
        sparseIntArray.put(R.id.tvBioAuthBadge, 3);
        sparseIntArray.put(R.id.tvBioAuthTitle, 4);
        sparseIntArray.put(R.id.tvBioAuthSubtitle, 5);
        sparseIntArray.put(R.id.rowBioAuth1, 6);
        sparseIntArray.put(R.id.iconBioAuth1, 7);
        sparseIntArray.put(R.id.tvBioAuthRow1Title, 8);
        sparseIntArray.put(R.id.tvBioAuthRow1Desc, 9);
        sparseIntArray.put(R.id.rowBioAuth2, 10);
        sparseIntArray.put(R.id.iconBioAuth2, 11);
        sparseIntArray.put(R.id.tvBioAuthRow2Title, 12);
        sparseIntArray.put(R.id.tvBioAuthRow2Desc, 13);
        sparseIntArray.put(R.id.rowBioAuth3, 14);
        sparseIntArray.put(R.id.iconBioAuth3, 15);
        sparseIntArray.put(R.id.tvBioAuthRow3Title, 16);
        sparseIntArray.put(R.id.tvBioAuthRow3Desc, 17);
        sparseIntArray.put(R.id.rowBioAuth4, 18);
        sparseIntArray.put(R.id.iconBioAuth4, 19);
        sparseIntArray.put(R.id.tvBioAuthRow4Title, 20);
        sparseIntArray.put(R.id.tvBioAuthRow4Desc, 21);
        sparseIntArray.put(R.id.btnBioAuthGotIt, 22);
    }

    public BioAuthBottomSheetBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 23, sIncludes, sViewsWithIds));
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

    private BioAuthBottomSheetBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (NestedScrollView) objArr[1], (TextView) objArr[22], (FrameLayout) objArr[7], (FrameLayout) objArr[11], (FrameLayout) objArr[15], (FrameLayout) objArr[19], (AppCompatImageView) objArr[2], (ConstraintLayout) objArr[6], (ConstraintLayout) objArr[10], (ConstraintLayout) objArr[14], (ConstraintLayout) objArr[18], (TextView) objArr[3], (TextView) objArr[9], (TextView) objArr[8], (TextView) objArr[13], (TextView) objArr[12], (TextView) objArr[17], (TextView) objArr[16], (TextView) objArr[21], (TextView) objArr[20], (TextView) objArr[5], (TextView) objArr[4]);
        this.mDirtyFlags = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.mboundView0 = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
