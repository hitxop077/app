package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class ActivityPromosearchBindingImpl extends ActivityPromosearchBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.tvTitle, 1);
        sparseIntArray.put(R.id.ivClose, 2);
        sparseIntArray.put(R.id.etDummy, 3);
        sparseIntArray.put(R.id.tilEnterPromo, 4);
        sparseIntArray.put(R.id.tietEnterPromo, 5);
        sparseIntArray.put(R.id.ivEditCross, 6);
        sparseIntArray.put(R.id.tvPromoError, 7);
        sparseIntArray.put(R.id.llOtherOfferSeparator, 8);
        sparseIntArray.put(R.id.tvOtherOfferText, 9);
        sparseIntArray.put(R.id.promoListView, 10);
        sparseIntArray.put(R.id.llApply, 11);
        sparseIntArray.put(R.id.tvApplyOfferButton, 12);
        sparseIntArray.put(R.id.llNoPromoLayout, 13);
    }

    public ActivityPromosearchBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 14, sIncludes, sViewsWithIds));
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

    private ActivityPromosearchBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (EditText) objArr[3], (ImageView) objArr[2], (ImageView) objArr[6], (LinearLayout) objArr[11], (ScrollView) objArr[13], (LinearLayout) objArr[8], (RecyclerView) objArr[10], (TextInputEditText) objArr[5], (TextInputLayout) objArr[4], (TextView) objArr[12], (TextView) objArr[9], (TextView) objArr[7], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
