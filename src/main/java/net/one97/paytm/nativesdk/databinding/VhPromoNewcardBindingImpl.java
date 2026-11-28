package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.widget.CardNumberEditText;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class VhPromoNewcardBindingImpl extends VhPromoNewcardBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.radio_button_new_card, 1);
        sparseIntArray.put(R.id.tvNewCardTitle, 2);
        sparseIntArray.put(R.id.cardInputTitle, 3);
        sparseIntArray.put(R.id.etCardNumber, 4);
        sparseIntArray.put(R.id.iv_card_logo, 5);
        sparseIntArray.put(R.id.iv_cross, 6);
        sparseIntArray.put(R.id.tvEmiText, 7);
        sparseIntArray.put(R.id.errorContainer, 8);
        sparseIntArray.put(R.id.tvInputError, 9);
        sparseIntArray.put(R.id.tvErrorMessage, 10);
    }

    public VhPromoNewcardBindingImpl(XbU7b xbU7b, View view) {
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

    private VhPromoNewcardBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (TextView) objArr[3], (LinearLayout) objArr[8], (CardNumberEditText) objArr[4], (ImageView) objArr[5], (ImageView) objArr[6], (RelativeLayout) objArr[0], (RadioButton) objArr[1], (TextView) objArr[7], (TextView) objArr[10], (TextView) objArr[9], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.newCardContainer.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
