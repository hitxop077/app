package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.util.CircleImageView;
import net.one97.paytm.nativesdk.util.ShimmerFrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class LayoutSubscriptionPaymentStatusBindingImpl extends LayoutSubscriptionPaymentStatusBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final NestedScrollView mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.parentView, 1);
        sparseIntArray.put(R.id.ll_summary_header, 2);
        sparseIntArray.put(R.id.iv_back_arrow_asps, 3);
        sparseIntArray.put(R.id.iv_paytm_logo_asps, 4);
        sparseIntArray.put(R.id.iv_motif_asps, 5);
        sparseIntArray.put(R.id.iv_share_icon_asps, 6);
        sparseIntArray.put(R.id.shareView, 7);
        sparseIntArray.put(R.id.iv_merchant_logo_asps, 8);
        sparseIntArray.put(R.id.tv_payment_status_asps, 9);
        sparseIntArray.put(R.id.tv_paid_successfully_to_merchant_asps, 10);
        sparseIntArray.put(R.id.tv_amount_paid_asps, 11);
        sparseIntArray.put(R.id.iv_payment_status_asps, 12);
        sparseIntArray.put(R.id.tv_status_message_asps, 13);
        sparseIntArray.put(R.id.v_separator_message_order_id, 14);
        sparseIntArray.put(R.id.tv_order_id_asps, 15);
        sparseIntArray.put(R.id.b_payment_status_message, 16);
        sparseIntArray.put(R.id.tv_date_time_asps, 17);
        sparseIntArray.put(R.id.v_subscription_details_asps, 18);
        sparseIntArray.put(R.id.tv_subscription_details_asps, 19);
        sparseIntArray.put(R.id.tv_subscription_frequency_asps, 20);
        sparseIntArray.put(R.id.tv_subscription_amount_asps, 21);
        sparseIntArray.put(R.id.tv_next_payment_due_on_asps, 22);
        sparseIntArray.put(R.id.tv_next_payment_date_asps, 23);
        sparseIntArray.put(R.id.v_separator_subscription_detail_passbook, 24);
        sparseIntArray.put(R.id.iv_passbok_asps, 25);
        sparseIntArray.put(R.id.tv_view_passbook_title_asps, 26);
        sparseIntArray.put(R.id.iv_passbook_forward_asps, 27);
        sparseIntArray.put(R.id.v_balance_divider_asps, 28);
        sparseIntArray.put(R.id.iv_need_help_asps, 29);
        sparseIntArray.put(R.id.tv_need_help_title_asps, 30);
        sparseIntArray.put(R.id.rl_seal, 31);
        sparseIntArray.put(R.id.iv_seal_of_trust_asps, 32);
        sparseIntArray.put(R.id.tv_paytm_trust_text_asps, 33);
        sparseIntArray.put(R.id.v_light_blue_asps, 34);
        sparseIntArray.put(R.id.v_dark_blue_asps, 35);
        sparseIntArray.put(R.id.shimmer_view, 36);
    }

    public LayoutSubscriptionPaymentStatusBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 37, sIncludes, sViewsWithIds));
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

    private LayoutSubscriptionPaymentStatusBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (Barrier) objArr[16], (ImageView) objArr[3], (CircleImageView) objArr[8], (ImageView) objArr[5], (ImageView) objArr[29], (ImageView) objArr[25], (ImageView) objArr[27], (ImageView) objArr[12], (ImageView) objArr[4], (ImageView) objArr[32], (ImageView) objArr[6], (RelativeLayout) objArr[2], (ConstraintLayout) objArr[1], (RelativeLayout) objArr[31], (ConstraintLayout) objArr[7], (ShimmerFrameLayout) objArr[36], (TextView) objArr[11], (TextView) objArr[17], (TextView) objArr[30], (TextView) objArr[23], (TextView) objArr[22], (TextView) objArr[15], (TextView) objArr[10], (TextView) objArr[9], (TextView) objArr[33], (TextView) objArr[13], (TextView) objArr[21], (TextView) objArr[19], (TextView) objArr[20], (TextView) objArr[26], (View) objArr[28], (View) objArr[35], (View) objArr[34], (View) objArr[14], (View) objArr[24], (View) objArr[18]);
        this.mDirtyFlags = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.mboundView0 = nestedScrollView;
        nestedScrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
