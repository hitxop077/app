package com.paytm.android.pd.databinding;

import android.text.SpannableString;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.AfGFIA;
import com.paytm.android.ebd.view.Ctz0A;
import com.paytm.android.ebd.viewmodel.EBDViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class LayoutEbdCopiedTextBindingImpl extends LayoutEbdCopiedTextBinding implements V3.MY3jR.InterfaceC0208MY3jR {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback7;
    private final View.OnClickListener mCallback8;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(p760z3.Bv3FS.svShowCopiedText, 4);
        sparseIntArray.put(p760z3.Bv3FS.clCopyPasteAnim, 5);
        sparseIntArray.put(p760z3.Bv3FS.ctaBarrier, 6);
    }

    public LayoutEbdCopiedTextBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 7, sIncludes, sViewsWithIds));
    }

    private boolean onChangeViewModelCopiedTextFormatted(AfGFIA afGFIA, int i10) {
        if (i10 != p760z3.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeViewModelShowCopiedTextBox(AfGFIA afGFIA, int i10) {
        if (i10 != p760z3.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // V3.MY3jR.InterfaceC0208MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        Ctz0A ctz0A;
        if (i10 != 1) {
            if (i10 == 2 && (ctz0A = this.mFragment) != null) {
                ctz0A.uyFebS();
                return;
            }
            return;
        }
        Ctz0A ctz0A2 = this.mFragment;
        if (ctz0A2 != null) {
            ctz0A2.oOerG9Fl();
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        boolean zSafeUnbox;
        AfGFIA showCopiedTextBox;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Ctz0A ctz0A = this.mFragment;
        EBDViewModel eBDViewModel = this.mViewModel;
        SpannableString spannableString = null;
        boolean z10 = false;
        if ((31 & j10) != 0) {
            long j12 = j10 & 29;
            if (j12 != 0) {
                if (eBDViewModel != null) {
                    showCopiedTextBox = eBDViewModel.getShowCopiedTextBox();
                    j11 = 0;
                } else {
                    j11 = 0;
                    showCopiedTextBox = null;
                }
                updateLiveDataRegistration(0, showCopiedTextBox);
                zSafeUnbox = androidx.databinding.VI3TfJlk.safeUnbox(showCopiedTextBox != null ? (Boolean) showCopiedTextBox.getValue() : null);
                if (j12 != 0) {
                    j10 = zSafeUnbox ? j10 | 64 : j10 | 32;
                }
            } else {
                j11 = 0;
                zSafeUnbox = false;
            }
            if ((j10 & 26) != j11) {
                AfGFIA copiedTextFormatted = eBDViewModel != null ? eBDViewModel.getCopiedTextFormatted() : null;
                updateLiveDataRegistration(1, copiedTextFormatted);
                if (copiedTextFormatted != null) {
                    spannableString = (SpannableString) copiedTextFormatted.getValue();
                }
            }
        } else {
            j11 = 0;
            zSafeUnbox = false;
        }
        boolean enableClipboardFunctionality = ((j10 & 64) == j11 || ctz0A == null) ? false : ctz0A.getEnableClipboardFunctionality();
        long j13 = j10 & 29;
        if (j13 != j11 && zSafeUnbox) {
            z10 = enableClipboardFunctionality;
        }
        if (j13 != j11) {
            com.paytm.android.ebd.utils.HicDZW.m7KrVcu(this.flShowCopiedText, z10);
            com.paytm.android.ebd.utils.HicDZW.m7KrVcu(this.mboundView0, z10);
        }
        if ((16 & j10) != j11) {
            this.tvClear.setOnClickListener(this.mCallback8);
            this.tvShowCopiedText.setOnClickListener(this.mCallback7);
        }
        if ((j10 & 26) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.tvShowCopiedText, spannableString);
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
            return onChangeViewModelShowCopiedTextBox((AfGFIA) obj, i11);
        }
        if (i10 != 1) {
            return false;
        }
        return onChangeViewModelCopiedTextFormatted((AfGFIA) obj, i11);
    }

    @Override // com.paytm.android.pd.databinding.LayoutEbdCopiedTextBinding
    public void setFragment(Ctz0A ctz0A) {
        this.mFragment = ctz0A;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(p760z3.MY3jR.aXYSYCVY);
        super.requestRebind();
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

    @Override // com.paytm.android.pd.databinding.LayoutEbdCopiedTextBinding
    public void setViewModel(EBDViewModel eBDViewModel) {
        this.mViewModel = eBDViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(p760z3.MY3jR.eLbhX59K);
        super.requestRebind();
    }

    private LayoutEbdCopiedTextBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (ConstraintLayout) objArr[5], (Barrier) objArr[6], (FrameLayout) objArr[1], (NestedScrollView) objArr[4], (TextView) objArr[3], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.flShowCopiedText.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.tvClear.setTag(null);
        this.tvShowCopiedText.setTag(null);
        setRootTag(view);
        this.mCallback7 = new V3.MY3jR(this, 1);
        this.mCallback8 = new V3.MY3jR(this, 2);
        invalidateAll();
    }
}
