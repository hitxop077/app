package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.instruments.upipush.viewmodel.UpiPushViewModel;
import net.one97.paytm.nativesdk.upiaddnpay.AddnPayConsentView;
import net.one97.paytm.nativesdk.widget.CustomMultipleLineTextView;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class SingleVpaLayoutBindingImpl extends SingleVpaLayoutBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.vpa_top_layout, 1);
        sparseIntArray.put(R.id.rb_check, 2);
        sparseIntArray.put(R.id.rb_bank_name, 3);
        sparseIntArray.put(R.id.tv_bank_name_line2, 4);
        sparseIntArray.put(R.id.ivBhimUpiIcon, 5);
        sparseIntArray.put(R.id.tvLastUsedTag, 6);
        sparseIntArray.put(R.id.llAcNumberMultilineCaseContainer, 7);
        sparseIntArray.put(R.id.tvAcNumberMultilineCase, 8);
        sparseIntArray.put(R.id.tvSavedVpaAccountInfo, 9);
        sparseIntArray.put(R.id.tvLenderName, 10);
        sparseIntArray.put(R.id.bankLogoContainerSavedVpa, 11);
        sparseIntArray.put(R.id.ivBankIconSavedVpa, 12);
        sparseIntArray.put(R.id.llCheckBalanceContainer, 13);
        sparseIntArray.put(R.id.tvCheckBalance, 14);
        sparseIntArray.put(R.id.tvFetchingBalance, 15);
        sparseIntArray.put(R.id.ltv_loading_checkbalance, 16);
        sparseIntArray.put(R.id.upiAddNPayConsentBox, 17);
        sparseIntArray.put(R.id.tvInsufficientBalance, 18);
        sparseIntArray.put(R.id.llChangesAndOfferDetail, 19);
        sparseIntArray.put(R.id.tvLimitExhaust, 20);
        sparseIntArray.put(R.id.tv_proceed_deduct_info, 21);
    }

    public SingleVpaLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 22, sIncludes, sViewsWithIds));
    }

    private boolean onChangeModel(UpiPushViewModel upiPushViewModel, int i10) {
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
        return onChangeModel((UpiPushViewModel) obj, i11);
    }

    @Override // net.one97.paytm.nativesdk.databinding.SingleVpaLayoutBinding
    public void setModel(UpiPushViewModel upiPushViewModel) {
        this.mModel = upiPushViewModel;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.model == i10) {
            setModel((UpiPushViewModel) obj);
            return true;
        }
        if (BR.view != i10) {
            return false;
        }
        setView((View) obj);
        return true;
    }

    @Override // net.one97.paytm.nativesdk.databinding.SingleVpaLayoutBinding
    public void setView(View view) {
        this.mView = view;
    }

    private SingleVpaLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (FrameLayout) objArr[11], (ImageView) objArr[12], (ImageView) objArr[5], (LinearLayout) objArr[7], (ChargesAndOfferDetailView) objArr[19], (LinearLayout) objArr[13], (LinearLayout) objArr[0], (LottieAnimationView) objArr[16], (CustomMultipleLineTextView) objArr[3], (RadioButton) objArr[2], (TextView) objArr[8], (CustomMultipleLineTextView) objArr[4], (RoboTextView) objArr[14], (TextView) objArr[15], (RoboTextView) objArr[18], (TextView) objArr[6], (TextView) objArr[10], (TextView) objArr[20], (TextView) objArr[21], (RoboTextView) objArr[9], (AddnPayConsentView) objArr[17], (ConstraintLayout) objArr[1]);
        this.mDirtyFlags = -1L;
        this.llTopLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
