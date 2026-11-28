package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class ActivityLinkPostTxnBindingImpl extends ActivityLinkPostTxnBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.scrollView, 1);
        sparseIntArray.put(R.id.lyt_container_main, 2);
        sparseIntArray.put(R.id.header, 3);
        sparseIntArray.put(R.id.iv_back, 4);
        sparseIntArray.put(R.id.paytm_logo, 5);
        sparseIntArray.put(R.id.tvShare, 6);
        sparseIntArray.put(R.id.receiver_card, 7);
        sparseIntArray.put(R.id.status_card, 8);
        sparseIntArray.put(R.id.merchantContainer, 9);
        sparseIntArray.put(R.id.rl_contact_logo, 10);
        sparseIntArray.put(R.id.tv_contact_initial, 11);
        sparseIntArray.put(R.id.ivProfile, 12);
        sparseIntArray.put(R.id.tv_merchantName, 13);
        sparseIntArray.put(R.id.tv_verifiedName, 14);
        sparseIntArray.put(R.id.llAmount, 15);
        sparseIntArray.put(R.id.tv_txnAmount, 16);
        sparseIntArray.put(R.id.tv_txnAmountFraction, 17);
        sparseIntArray.put(R.id.lavSuccess, 18);
        sparseIntArray.put(R.id.ivStatus, 19);
        sparseIntArray.put(R.id.tvTxnDate, 20);
        sparseIntArray.put(R.id.tvTxnStatus, 21);
        sparseIntArray.put(R.id.tvPcf, 22);
        sparseIntArray.put(R.id.tvComment, 23);
        sparseIntArray.put(R.id.llP2mOrderId, 24);
        sparseIntArray.put(R.id.tvP2mOrderId, 25);
        sparseIntArray.put(R.id.ivP2mOrderId, 26);
        sparseIntArray.put(R.id.tvFailedComment, 27);
        sparseIntArray.put(R.id.tvRepeatPayment, 28);
        sparseIntArray.put(R.id.tvTryAgain, 29);
        sparseIntArray.put(R.id.redirection_waiting_layout, 30);
        sparseIntArray.put(R.id.redirection_text_view, 31);
        sparseIntArray.put(R.id.redirection_waiting_progress_bar, 32);
        sparseIntArray.put(R.id.card_bottom_1, 33);
        sparseIntArray.put(R.id.card_bottom_2, 34);
        sparseIntArray.put(R.id.llPrimaryInfo, 35);
        sparseIntArray.put(R.id.details_card, 36);
        sparseIntArray.put(R.id.tvTitle, 37);
        sparseIntArray.put(R.id.ivCross, 38);
        sparseIntArray.put(R.id.ll_itemDetails, 39);
        sparseIntArray.put(R.id.tv_p2mPaymentConfirmation, 40);
        sparseIntArray.put(R.id.view_divider, 41);
        sparseIntArray.put(R.id.tv_detail_TxnId, 42);
        sparseIntArray.put(R.id.tv_copy_txn_id, 43);
        sparseIntArray.put(R.id.tv_detail_date, 44);
        sparseIntArray.put(R.id.lyt_orderId_fp, 45);
        sparseIntArray.put(R.id.tv_orderId_fp, 46);
        sparseIntArray.put(R.id.tv_copy_fp, 47);
        sparseIntArray.put(R.id.llSecondaryInfo, 48);
        sparseIntArray.put(R.id.invite_card, 49);
        sparseIntArray.put(R.id.ivBolt, 50);
        sparseIntArray.put(R.id.tvInviteTitle, 51);
        sparseIntArray.put(R.id.tvInviteContent, 52);
        sparseIntArray.put(R.id.tvInviteCta, 53);
    }

    public ActivityLinkPostTxnBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 54, sIncludes, sViewsWithIds));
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

    private ActivityLinkPostTxnBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (View) objArr[33], (View) objArr[34], (ConstraintLayout) objArr[36], (ConstraintLayout) objArr[3], (ConstraintLayout) objArr[49], (AppCompatImageView) objArr[4], (ImageView) objArr[50], (ImageView) objArr[38], (AppCompatImageView) objArr[26], (AppCompatImageView) objArr[12], (AppCompatImageView) objArr[19], (LottieAnimationView) objArr[18], (LinearLayout) objArr[15], (LinearLayout) objArr[39], (LinearLayout) objArr[24], (ConstraintLayout) objArr[35], (LinearLayout) objArr[48], (ConstraintLayout) objArr[2], (LinearLayout) objArr[45], (RelativeLayout) objArr[9], (AppCompatImageView) objArr[5], (CardView) objArr[7], (TextView) objArr[31], (LinearLayout) objArr[30], (LottieAnimationView) objArr[32], (CardView) objArr[10], (NestedScrollView) objArr[1], (RelativeLayout) objArr[8], (TextView) objArr[23], (AppCompatTextView) objArr[11], (TextView) objArr[47], (TextView) objArr[43], (TextView) objArr[44], (TextView) objArr[42], (TextView) objArr[27], (TextView) objArr[52], (TextView) objArr[53], (TextView) objArr[51], (TextView) objArr[13], (TextView) objArr[46], (AppCompatTextView) objArr[25], (TextView) objArr[40], (TextView) objArr[22], (TextView) objArr[28], (TextView) objArr[6], (TextView) objArr[37], (TextView) objArr[29], (TextView) objArr[16], (TextView) objArr[17], (TextView) objArr[20], (TextView) objArr[21], (TextView) objArr[14], (View) objArr[41]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
