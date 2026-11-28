package net.one97.paytm.moneytransfer.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RkdvoZ;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.shimmer.ShimmerFrameLayout;
import net.one97.paytm.moneytransfer.eas.util.ProceedPaymentButton;
import net.one97.paytm.upi.databinding.O0DWnU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MtAccountsBottomsheetFragmentBindingImpl extends MtAccountsBottomsheetFragmentBinding {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private androidx.databinding.GU39Hcg cbDebConsentandroidCheckedAttrChanged;
    private long mDirtyFlags;
    private final LinearLayout mboundView1;
    private final ItemCcSimmerBinding mboundView11;
    private final ItemCcSimmerBinding mboundView12;
    private final ItemCcSimmerBinding mboundView13;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements androidx.databinding.GU39Hcg {
        public MY3jR() {
        }

        @Override // androidx.databinding.GU39Hcg
        public void onChange() {
            AfGFIA legacyConsentCBLiveData;
            boolean zIsChecked = MtAccountsBottomsheetFragmentBindingImpl.this.cbDebConsent.isChecked();
            net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS = MtAccountsBottomsheetFragmentBindingImpl.this.mListener;
            if (bv3FS == null || (legacyConsentCBLiveData = bv3FS.getLegacyConsentCBLiveData()) == null) {
                return;
            }
            legacyConsentCBLiveData.setValue(Boolean.valueOf(zIsChecked));
        }
    }

    static {
        androidx.databinding.VI3TfJlk.HicDZW hicDZW = new androidx.databinding.VI3TfJlk.HicDZW(39);
        sIncludes = hicDZW;
        int i10 = net.one97.paytm.moneytransfer.AXWzg4r.item_cc_simmer;
        hicDZW.eszJ2B0a(1, new String[]{"item_cc_simmer", "item_cc_simmer", "item_cc_simmer"}, new int[]{6, 7, 8}, new int[]{i10, i10, i10});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.bankHealthBanner, 4);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.logo_container, 5);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.background, 9);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.grabber, 10);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.receiverInfoLayout, 11);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.paytmBrandingLogo, 12);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.receiver_imageView, 13);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.initials, 14);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.receiver_name, 15);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.cross, 16);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.receiver_banking_name, 17);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.accountContainerLayoutV3, 18);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.transferFromV3, 19);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.transferFromAmount, 20);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.tv_from, 21);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.cl_convFee, 22);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.tv_conFee_base_title, 23);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.tv_conFee_base_amount, 24);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.tv_conFee_title, 25);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.tv_conFee_amount, 26);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.conFee_separator, 27);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.temp_view, 28);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.temp_conFee_base_title, 29);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.temp_conFee_title, 30);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.temp_conFee_separator, 31);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.accountsRecyclerViewV3, 32);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.shimmer_fl, 33);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.barrier_pay_from, 34);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.bottomLayout, 35);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.proceed, 36);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.progress_container, 37);
        sparseIntArray.put(net.one97.paytm.moneytransfer.O5Z56VT6.progress, 38);
    }

    public MtAccountsBottomsheetFragmentBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 39, sIncludes, sViewsWithIds));
    }

    private boolean onChangeListenerConsentCBLiveData(AfGFIA afGFIA, int i10) {
        if (i10 != net.one97.paytm.moneytransfer.MY3jR.aXYSYCVY) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS = this.mListener;
        long j11 = 7 & j10;
        boolean zSafeUnbox = false;
        if (j11 != 0) {
            AfGFIA legacyConsentCBLiveData = bv3FS != null ? bv3FS.getLegacyConsentCBLiveData() : null;
            updateLiveDataRegistration(0, legacyConsentCBLiveData);
            zSafeUnbox = androidx.databinding.VI3TfJlk.safeUnbox(legacyConsentCBLiveData != null ? (Boolean) legacyConsentCBLiveData.getValue() : null);
        }
        if (j11 != 0) {
            cozkde5.MY3jR.eszJ2B0a(this.cbDebConsent, zSafeUnbox);
        }
        if ((j10 & 4) != 0) {
            cozkde5.MY3jR.aXYSYCVY(this.cbDebConsent, null, this.cbDebConsentandroidCheckedAttrChanged);
        }
        androidx.databinding.VI3TfJlk.executeBindingsOn(this.mboundView11);
        androidx.databinding.VI3TfJlk.executeBindingsOn(this.mboundView12);
        androidx.databinding.VI3TfJlk.executeBindingsOn(this.mboundView13);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.mboundView11.hasPendingBindings() || this.mboundView12.hasPendingBindings() || this.mboundView13.hasPendingBindings();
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
        this.mboundView11.invalidateAll();
        this.mboundView12.invalidateAll();
        this.mboundView13.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return onChangeListenerConsentCBLiveData((AfGFIA) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.mboundView11.setLifecycleOwner(rkdvoZ);
        this.mboundView12.setLifecycleOwner(rkdvoZ);
        this.mboundView13.setLifecycleOwner(rkdvoZ);
    }

    @Override // net.one97.paytm.moneytransfer.databinding.MtAccountsBottomsheetFragmentBinding
    public void setListener(net.one97.paytm.moneytransfer.eas.helper.Bv3FS bv3FS) {
        this.mListener = bv3FS;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(net.one97.paytm.moneytransfer.MY3jR.ivfTYNl);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (net.one97.paytm.moneytransfer.MY3jR.ivfTYNl != i10) {
            return false;
        }
        setListener((net.one97.paytm.moneytransfer.eas.helper.Bv3FS) obj);
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private MtAccountsBottomsheetFragmentBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[18];
        RecyclerView recyclerView = (RecyclerView) objArr[32];
        View view2 = (View) objArr[9];
        Object obj = objArr[4];
        Bv3FS bv3FSEszJ2B0a = obj != null ? Bv3FS.eszJ2B0a((View) obj) : null;
        Barrier barrier = (Barrier) objArr[34];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[35];
        CheckBox checkBox = (CheckBox) objArr[2];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArr[22];
        ImageView imageView = (ImageView) objArr[27];
        ImageView imageView2 = (ImageView) objArr[16];
        ImageView imageView3 = (ImageView) objArr[10];
        TextView textView = (TextView) objArr[14];
        Object obj2 = objArr[5];
        super(xbU7b, view, 1, constraintLayout, recyclerView, view2, bv3FSEszJ2B0a, barrier, constraintLayout2, checkBox, constraintLayout3, imageView, imageView2, imageView3, textView, obj2 != null ? O0DWnU.eszJ2B0a((View) obj2) : null, (ConstraintLayout) objArr[3], (AppCompatImageView) objArr[12], (ProceedPaymentButton) objArr[36], (LottieAnimationView) objArr[38], (FrameLayout) objArr[37], (TextView) objArr[17], (AppCompatImageView) objArr[13], (ConstraintLayout) objArr[11], (TextView) objArr[15], (ConstraintLayout) objArr[0], (ShimmerFrameLayout) objArr[33], (TextView) objArr[29], (ImageView) objArr[31], (TextView) objArr[30], (LinearLayout) objArr[28], (TextView) objArr[20], (TextView) objArr[19], (TextView) objArr[26], (TextView) objArr[24], (TextView) objArr[23], (TextView) objArr[25], (TextView) objArr[21]);
        this.cbDebConsentandroidCheckedAttrChanged = new MY3jR();
        this.mDirtyFlags = -1L;
        this.cbDebConsent.setTag(null);
        this.logoContainerCl.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.mboundView1 = linearLayout;
        linearLayout.setTag(null);
        ItemCcSimmerBinding itemCcSimmerBinding = (ItemCcSimmerBinding) objArr[6];
        this.mboundView11 = itemCcSimmerBinding;
        setContainedBinding(itemCcSimmerBinding);
        ItemCcSimmerBinding itemCcSimmerBinding2 = (ItemCcSimmerBinding) objArr[7];
        this.mboundView12 = itemCcSimmerBinding2;
        setContainedBinding(itemCcSimmerBinding2);
        ItemCcSimmerBinding itemCcSimmerBinding3 = (ItemCcSimmerBinding) objArr[8];
        this.mboundView13 = itemCcSimmerBinding3;
        setContainedBinding(itemCcSimmerBinding3);
        this.rootContainerCl.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
