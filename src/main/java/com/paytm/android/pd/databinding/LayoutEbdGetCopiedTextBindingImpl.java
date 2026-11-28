package com.paytm.android.pd.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.AfGFIA;
import com.paytm.android.ebd.view.Ctz0A;
import com.paytm.android.ebd.viewmodel.EBDViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class LayoutEbdGetCopiedTextBindingImpl extends LayoutEbdGetCopiedTextBinding {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(p760z3.Bv3FS.tvReceived, 3);
        sparseIntArray.put(p760z3.Bv3FS.tvCopyMessage, 4);
        sparseIntArray.put(p760z3.Bv3FS.image_one, 5);
        sparseIntArray.put(p760z3.Bv3FS.imageRightArrow, 6);
    }

    public LayoutEbdGetCopiedTextBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 7, sIncludes, sViewsWithIds));
    }

    private boolean onChangeViewModelCopyPasteNewBannerUrl(AfGFIA afGFIA, int i10) {
        if (i10 != p760z3.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeViewModelIsCopyPasteNewBannerVisible(AfGFIA afGFIA, int i10) {
        if (i10 != p760z3.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        boolean zSafeUnbox;
        AfGFIA isCopyPasteNewBannerVisible;
        AfGFIA copyPasteNewBannerUrl;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        EBDViewModel eBDViewModel = this.mViewModel;
        long j11 = 27 & j10;
        boolean z10 = false;
        String str = null;
        if (j11 != 0) {
            if (eBDViewModel != null) {
                copyPasteNewBannerUrl = eBDViewModel.getCopyPasteNewBannerUrl();
                isCopyPasteNewBannerVisible = eBDViewModel.getIsCopyPasteNewBannerVisible();
            } else {
                isCopyPasteNewBannerVisible = null;
                copyPasteNewBannerUrl = null;
            }
            updateLiveDataRegistration(0, copyPasteNewBannerUrl);
            updateLiveDataRegistration(1, isCopyPasteNewBannerVisible);
            String str2 = copyPasteNewBannerUrl != null ? (String) copyPasteNewBannerUrl.getValue() : null;
            boolean zSafeUnbox2 = androidx.databinding.VI3TfJlk.safeUnbox(isCopyPasteNewBannerVisible != null ? (Boolean) isCopyPasteNewBannerVisible.getValue() : null);
            z10 = zSafeUnbox2;
            zSafeUnbox = (j10 & 26) != 0 ? androidx.databinding.VI3TfJlk.safeUnbox(Boolean.valueOf(!zSafeUnbox2)) : false;
            str = str2;
        } else {
            zSafeUnbox = false;
        }
        if (j11 != 0) {
            com.paytm.android.ebd.utils.HicDZW.z3luKc(this.ivCopyPasteNewBanner, str, z10);
        }
        if ((j10 & 26) != 0) {
            com.paytm.android.ebd.utils.HicDZW.m7KrVcu(this.mboundView1, zSafeUnbox);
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
            this.mDirtyFlags = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeViewModelCopyPasteNewBannerUrl((AfGFIA) obj, i11);
        }
        if (i10 != 1) {
            return false;
        }
        return onChangeViewModelIsCopyPasteNewBannerVisible((AfGFIA) obj, i11);
    }

    @Override // com.paytm.android.pd.databinding.LayoutEbdGetCopiedTextBinding
    public void setFragment(Ctz0A ctz0A) {
        this.mFragment = ctz0A;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (p760z3.MY3jR.aXYSYCVY == i10) {
            setFragment((Ctz0A) obj);
            return true;
        }
        if (p760z3.MY3jR.eLbhX59K != i10) {
            return false;
        }
        setViewModel((EBDViewModel) obj);
        return true;
    }

    @Override // com.paytm.android.pd.databinding.LayoutEbdGetCopiedTextBinding
    public void setViewModel(EBDViewModel eBDViewModel) {
        this.mViewModel = eBDViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(p760z3.MY3jR.eLbhX59K);
        super.requestRebind();
    }

    private LayoutEbdGetCopiedTextBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (ImageView) objArr[5], (ImageView) objArr[6], (ImageView) objArr[2], (FrameLayout) objArr[0], (AppCompatTextView) objArr[4], (AppCompatTextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.ivCopyPasteNewBanner.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.mboundView1 = constraintLayout;
        constraintLayout.setTag(null);
        this.root.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
