package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.transcation.OtpEditText;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class ActivityNativePaymentBindingImpl extends ActivityNativePaymentBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.scrollView2, 1);
        sparseIntArray.put(R.id.ivBack, 2);
        sparseIntArray.put(R.id.ivHeaderLogo, 3);
        sparseIntArray.put(R.id.llOtpErrorView, 4);
        sparseIntArray.put(R.id.tvOtpErrorMsg, 5);
        sparseIntArray.put(R.id.rlResendOtpSuccess, 6);
        sparseIntArray.put(R.id.tvResendOtpSuccess, 7);
        sparseIntArray.put(R.id.tvPaymentAmount, 8);
        sparseIntArray.put(R.id.tvOtpMsg, 9);
        sparseIntArray.put(R.id.ivBankLogo, 10);
        sparseIntArray.put(R.id.otpEditText, 11);
        sparseIntArray.put(R.id.llResendOtp, 12);
        sparseIntArray.put(R.id.tvInvalidOtpText, 13);
        sparseIntArray.put(R.id.tvResendOtp, 14);
        sparseIntArray.put(R.id.tvSubmitOtpTime, 15);
        sparseIntArray.put(R.id.payButton, 16);
        sparseIntArray.put(R.id.tvPaySecurely, 17);
        sparseIntArray.put(R.id.ltv_loading, 18);
        sparseIntArray.put(R.id.tvTapToPause, 19);
        sparseIntArray.put(R.id.guideline, 20);
        sparseIntArray.put(R.id.llFooterLayout, 21);
        sparseIntArray.put(R.id.guidelineFooter, 22);
        sparseIntArray.put(R.id.rlFooter, 23);
        sparseIntArray.put(R.id.tvBanksiteText, 24);
        sparseIntArray.put(R.id.tvGoToBankWebSite, 25);
        sparseIntArray.put(R.id.ltv_loading1, 26);
        sparseIntArray.put(R.id.separator, 27);
        sparseIntArray.put(R.id.tvFooterText, 28);
        sparseIntArray.put(R.id.ivFooterLogo, 29);
        sparseIntArray.put(R.id.footerSeparator, 30);
        sparseIntArray.put(R.id.fragment_container, 31);
        sparseIntArray.put(R.id.easypayBrowserFragment, 32);
        sparseIntArray.put(R.id.disableClickView, 33);
    }

    public ActivityNativePaymentBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 34, sIncludes, sViewsWithIds));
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

    private ActivityNativePaymentBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (FrameLayout) objArr[33], (FrameLayout) objArr[32], (TextView) objArr[30], (FrameLayout) objArr[31], (LinearLayout) objArr[20], (View) objArr[22], (ImageView) objArr[2], (ImageView) objArr[10], (ImageView) objArr[29], (ImageView) objArr[3], (RelativeLayout) objArr[21], (LinearLayout) objArr[4], (LinearLayout) objArr[12], (LottieAnimationView) objArr[18], (LottieAnimationView) objArr[26], (OtpEditText) objArr[11], (RelativeLayout) objArr[16], (RelativeLayout) objArr[23], (LinearLayout) objArr[6], (ScrollView) objArr[1], (View) objArr[27], (TextView) objArr[24], (TextView) objArr[28], (TextView) objArr[25], (TextView) objArr[13], (TextView) objArr[5], (TextView) objArr[9], (TextView) objArr[17], (TextView) objArr[8], (TextView) objArr[14], (TextView) objArr[7], (TextView) objArr[15], (TextView) objArr[19]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
