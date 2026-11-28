package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.paytm.utility.RoboTextView;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class GenericOffersListItemBindingImpl extends GenericOffersListItemBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.expiring_soon_image_view, 1);
        sparseIntArray.put(R.id.timer_image_view, 2);
        sparseIntArray.put(R.id.offerbg, 3);
        sparseIntArray.put(R.id.overlayView, 4);
        sparseIntArray.put(R.id.offerLogo, 5);
        sparseIntArray.put(R.id.offerLogo_view_all, 6);
        sparseIntArray.put(R.id.offerTitle, 7);
        sparseIntArray.put(R.id.offerTitle_2, 8);
        sparseIntArray.put(R.id.offerSubTitle, 9);
        sparseIntArray.put(R.id.offerViewAll, 10);
    }

    public GenericOffersListItemBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 11, sIncludes, sViewsWithIds));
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

    private GenericOffersListItemBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ConstraintLayout) objArr[0], (SFBaseImageView) objArr[1], (SFBaseImageView) objArr[5], (SFBaseImageView) objArr[6], (RoboTextView) objArr[9], (RoboTextView) objArr[7], (RoboTextView) objArr[8], (RoboTextView) objArr[10], (SFBaseImageView) objArr[3], (RelativeLayout) objArr[4], (SFBaseImageView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.clParent.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
