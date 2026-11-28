package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BsSubscriptionDetailsBindingImpl extends BsSubscriptionDetailsBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.img_cancel, 1);
        sparseIntArray.put(R.id.tv_bs_title, 2);
        sparseIntArray.put(R.id.tv_subs_heading, 3);
        sparseIntArray.put(R.id.cl_subs_detail_card, 4);
        sparseIntArray.put(R.id.tv_txn_amount_title, 5);
        sparseIntArray.put(R.id.tv_txn_amount_value, 6);
        sparseIntArray.put(R.id.tv_renewal_amount_title, 7);
        sparseIntArray.put(R.id.tv_renewal_amount_value, 8);
        sparseIntArray.put(R.id.tv_subs_frequency_title, 9);
        sparseIntArray.put(R.id.tv_frequency_value, 10);
        sparseIntArray.put(R.id.tv_subs_validity_title, 11);
        sparseIntArray.put(R.id.tv_subs_validity_value, 12);
        sparseIntArray.put(R.id.tv_next_payment_title, 13);
        sparseIntArray.put(R.id.tv_next_payment_value, 14);
        sparseIntArray.put(R.id.tv_actual_amount_vary, 15);
        sparseIntArray.put(R.id.subs_upi_push_group, 16);
        sparseIntArray.put(R.id.view_divider_sub_details, 17);
        sparseIntArray.put(R.id.tv_bank_ac_details, 18);
        sparseIntArray.put(R.id.tv_bank_name_ac_num, 19);
        sparseIntArray.put(R.id.tv_bank_ifsc_code, 20);
        sparseIntArray.put(R.id.tv_bank_ac_type, 21);
        sparseIntArray.put(R.id.view_iv_bank_sub_logo, 22);
        sparseIntArray.put(R.id.iv_bank_sub_logo, 23);
        sparseIntArray.put(R.id.lnr_pay_subs_details, 24);
        sparseIntArray.put(R.id.btn_pay_subs_details, 25);
    }

    public BsSubscriptionDetailsBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 26, sIncludes, sViewsWithIds));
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

    private BsSubscriptionDetailsBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (TextView) objArr[25], (ConstraintLayout) objArr[4], (ConstraintLayout) objArr[0], (ImageView) objArr[1], (ImageView) objArr[23], (LinearLayout) objArr[24], (Group) objArr[16], (TextView) objArr[15], (TextView) objArr[18], (TextView) objArr[21], (TextView) objArr[20], (TextView) objArr[19], (TextView) objArr[2], (TextView) objArr[10], (TextView) objArr[13], (TextView) objArr[14], (TextView) objArr[7], (TextView) objArr[8], (TextView) objArr[9], (TextView) objArr[3], (TextView) objArr[11], (TextView) objArr[12], (TextView) objArr[5], (TextView) objArr[6], (View) objArr[17], (View) objArr[22]);
        this.mDirtyFlags = -1L;
        this.clSubsDetailSheet.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
