package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.lifecycle.RkdvoZ;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.instruments.netbanking.view.IndexFastScrollRecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PromoNbOnlyBottomsheetBindingImpl extends PromoNbOnlyBottomsheetBinding {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;
    private final RelativeLayout mboundView1;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(19);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(1, new String[]{"layout_result_not_found"}, new int[]{2}, new int[]{R.layout.layout_result_not_found});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.nbLoadingView, 3);
        sparseIntArray.put(R.id.pb_progress, 4);
        sparseIntArray.put(R.id.tvTitle, 5);
        sparseIntArray.put(R.id.ivClose, 6);
        sparseIntArray.put(R.id.search_bar, 7);
        sparseIntArray.put(R.id.imgSearch, 8);
        sparseIntArray.put(R.id.searchView, 9);
        sparseIntArray.put(R.id.img_edt_cross, 10);
        sparseIntArray.put(R.id.rv_bank_list, 11);
        sparseIntArray.put(R.id.llApplyOfferFooter, 12);
        sparseIntArray.put(R.id.llApplyOffer, 13);
        sparseIntArray.put(R.id.tvApplyOffer, 14);
        sparseIntArray.put(R.id.ltv_loading, 15);
        sparseIntArray.put(R.id.bottomSeparator1, 16);
        sparseIntArray.put(R.id.bottomSeparator2, 17);
        sparseIntArray.put(R.id.disableClickView, 18);
    }

    public PromoNbOnlyBottomsheetBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 19, sIncludes, sViewsWithIds));
    }

    private boolean onChangeListEmptyLayoutContainer(LayoutResultNotFoundBinding layoutResultNotFoundBinding, int i10) {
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
        VI3TfJlk.executeBindingsOn(this.listEmptyLayoutContainer);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.listEmptyLayoutContainer.hasPendingBindings();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 2L;
        }
        this.listEmptyLayoutContainer.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return onChangeListEmptyLayoutContainer((LayoutResultNotFoundBinding) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.listEmptyLayoutContainer.setLifecycleOwner(rkdvoZ);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        return true;
    }

    private PromoNbOnlyBottomsheetBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (View) objArr[16], (View) objArr[17], (FrameLayout) objArr[18], (ImageView) objArr[10], (ImageView) objArr[8], (ImageView) objArr[6], (LayoutResultNotFoundBinding) objArr[2], (LinearLayout) objArr[13], (LinearLayout) objArr[12], (LottieAnimationView) objArr[15], (ScrollView) objArr[3], (ProgressBar) objArr[4], (IndexFastScrollRecyclerView) objArr[11], (RelativeLayout) objArr[7], (EditText) objArr[9], (TextView) objArr[14], (TextView) objArr[5]);
        this.mDirtyFlags = -1L;
        setContainedBinding(this.listEmptyLayoutContainer);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[1];
        this.mboundView1 = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
