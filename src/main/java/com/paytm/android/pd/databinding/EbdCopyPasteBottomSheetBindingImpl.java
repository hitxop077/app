package com.paytm.android.pd.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.AfGFIA;
import com.paytm.android.ebd.ui.EBDTextInputEditText;
import com.paytm.android.ebd.ui.EBDTextInputLayout;
import com.paytm.android.ebd.viewmodel.EBDViewModel;
import net.one97.paytm.design.v3.components.PaytmButtonV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class EbdCopyPasteBottomSheetBindingImpl extends EbdCopyPasteBottomSheetBinding {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;
    private androidx.databinding.GU39Hcg ptietCopyPasteandroidTextAttrChanged;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements androidx.databinding.GU39Hcg {
        public MY3jR() {
        }

        @Override // androidx.databinding.GU39Hcg
        public void onChange() {
            AfGFIA copiedTextBs;
            String strEszJ2B0a = cozkde5.XbU7b.eszJ2B0a(EbdCopyPasteBottomSheetBindingImpl.this.ptietCopyPaste);
            EBDViewModel eBDViewModel = EbdCopyPasteBottomSheetBindingImpl.this.mViewModel;
            if (eBDViewModel == null || (copiedTextBs = eBDViewModel.getCopiedTextBs()) == null) {
                return;
            }
            copiedTextBs.setValue(strEszJ2B0a);
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(p760z3.Bv3FS.title, 5);
        sparseIntArray.put(p760z3.Bv3FS.closeButton, 6);
        sparseIntArray.put(p760z3.Bv3FS.titleBarrier, 7);
        sparseIntArray.put(p760z3.Bv3FS.message, 8);
        sparseIntArray.put(p760z3.Bv3FS.ptilCopyPaste, 9);
    }

    public EbdCopyPasteBottomSheetBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 10, sIncludes, sViewsWithIds));
    }

    private boolean onChangeViewModelCopiedTextBs(AfGFIA afGFIA, int i10) {
        if (i10 != p760z3.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeViewModelShowNoBankError(AfGFIA afGFIA, int i10) {
        if (i10 != p760z3.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeViewModelShowPaste(AfGFIA afGFIA, int i10) {
        if (i10 != p760z3.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:34:0x006a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0071  */
    /* JADX WARN: Code duplicated, block: B:38:0x0078  */
    /* JADX WARN: Code duplicated, block: B:40:0x0088  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        boolean zSafeUnbox;
        boolean zSafeUnbox2;
        String str;
        AfGFIA showPaste;
        Boolean bool;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        EBDViewModel eBDViewModel = this.mViewModel;
        boolean zSafeUnbox3 = false;
        if ((31 & j10) != 0) {
            if ((j10 & 25) != 0) {
                AfGFIA showNoBankError = eBDViewModel != null ? eBDViewModel.getShowNoBankError() : null;
                updateLiveDataRegistration(0, showNoBankError);
                zSafeUnbox2 = androidx.databinding.VI3TfJlk.safeUnbox(showNoBankError != null ? (Boolean) showNoBankError.getValue() : null);
            } else {
                zSafeUnbox2 = false;
            }
            if ((j10 & 26) != 0) {
                AfGFIA copiedTextBs = eBDViewModel != null ? eBDViewModel.getCopiedTextBs() : null;
                j11 = 0;
                updateLiveDataRegistration(1, copiedTextBs);
                if (copiedTextBs != null) {
                    str = (String) copiedTextBs.getValue();
                }
                if ((j10 & 28) != j11) {
                    if (eBDViewModel != null) {
                        showPaste = eBDViewModel.getShowPaste();
                    } else {
                        showPaste = null;
                    }
                    updateLiveDataRegistration(2, showPaste);
                    if (showPaste != null) {
                        bool = (Boolean) showPaste.getValue();
                    } else {
                        bool = null;
                    }
                    zSafeUnbox3 = androidx.databinding.VI3TfJlk.safeUnbox(bool);
                    zSafeUnbox = androidx.databinding.VI3TfJlk.safeUnbox(Boolean.valueOf(!zSafeUnbox3));
                } else {
                    zSafeUnbox = false;
                }
            } else {
                j11 = 0;
            }
            str = null;
            if ((j10 & 28) != j11) {
                if (eBDViewModel != null) {
                    showPaste = eBDViewModel.getShowPaste();
                } else {
                    showPaste = null;
                }
                updateLiveDataRegistration(2, showPaste);
                if (showPaste != null) {
                    bool = (Boolean) showPaste.getValue();
                } else {
                    bool = null;
                }
                zSafeUnbox3 = androidx.databinding.VI3TfJlk.safeUnbox(bool);
                zSafeUnbox = androidx.databinding.VI3TfJlk.safeUnbox(Boolean.valueOf(!zSafeUnbox3));
            } else {
                zSafeUnbox = false;
            }
        } else {
            j11 = 0;
            zSafeUnbox = false;
            zSafeUnbox2 = false;
            str = null;
        }
        if ((28 & j10) != j11) {
            com.paytm.android.ebd.utils.HicDZW.m7KrVcu(this.pasteButton, zSafeUnbox3);
            com.paytm.android.ebd.utils.HicDZW.m7KrVcu(this.proceedButton, zSafeUnbox);
        }
        if ((j10 & 26) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.ptietCopyPaste, str);
        }
        if ((16 & j10) != j11) {
            cozkde5.XbU7b.dUI84(this.ptietCopyPaste, null, null, null, this.ptietCopyPasteandroidTextAttrChanged);
        }
        if ((j10 & 25) != j11) {
            com.paytm.android.ebd.utils.HicDZW.m7KrVcu(this.tvErrorMsg, zSafeUnbox2);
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
            return onChangeViewModelShowNoBankError((AfGFIA) obj, i11);
        }
        if (i10 == 1) {
            return onChangeViewModelCopiedTextBs((AfGFIA) obj, i11);
        }
        if (i10 != 2) {
            return false;
        }
        return onChangeViewModelShowPaste((AfGFIA) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (p760z3.MY3jR.eLbhX59K != i10) {
            return false;
        }
        setViewModel((EBDViewModel) obj);
        return true;
    }

    @Override // com.paytm.android.pd.databinding.EbdCopyPasteBottomSheetBinding
    public void setViewModel(EBDViewModel eBDViewModel) {
        this.mViewModel = eBDViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(p760z3.MY3jR.eLbhX59K);
        super.requestRebind();
    }

    private EbdCopyPasteBottomSheetBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 3, (ImageView) objArr[6], (TextView) objArr[8], (PaytmButtonV3) objArr[3], (PaytmButtonV3) objArr[4], (EBDTextInputEditText) objArr[1], (EBDTextInputLayout) objArr[9], (TextView) objArr[5], (Barrier) objArr[7], (TextView) objArr[2]);
        this.ptietCopyPasteandroidTextAttrChanged = new MY3jR();
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.pasteButton.setTag(null);
        this.proceedButton.setTag(null);
        this.ptietCopyPaste.setTag(null);
        this.tvErrorMsg.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
