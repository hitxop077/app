package com.paytm.android.pd.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import net.one97.paytm.design.v3.components.PaytmButtonV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class EbdConfirmBottomSheetBindingImpl extends EbdConfirmBottomSheetBinding {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(p760z3.Bv3FS.title, 1);
        sparseIntArray.put(p760z3.Bv3FS.closeButton, 2);
        sparseIntArray.put(p760z3.Bv3FS.nsvParent, 3);
        sparseIntArray.put(p760z3.Bv3FS.contentParent, 4);
        sparseIntArray.put(p760z3.Bv3FS.editBtn, 5);
        sparseIntArray.put(p760z3.Bv3FS.bankAccountNumberLabel, 6);
        sparseIntArray.put(p760z3.Bv3FS.bankAccountNumberValue, 7);
        sparseIntArray.put(p760z3.Bv3FS.bankNameLabel, 8);
        sparseIntArray.put(p760z3.Bv3FS.bankNameValue, 9);
        sparseIntArray.put(p760z3.Bv3FS.ifscLabel, 10);
        sparseIntArray.put(p760z3.Bv3FS.ifscValue, 11);
        sparseIntArray.put(p760z3.Bv3FS.bankVerifiedNameLabel, 12);
        sparseIntArray.put(p760z3.Bv3FS.bankVerifiedNameValue, 13);
        sparseIntArray.put(p760z3.Bv3FS.ifscGroup, 14);
        sparseIntArray.put(p760z3.Bv3FS.proceedButton, 15);
    }

    public EbdConfirmBottomSheetBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 16, sIncludes, sViewsWithIds));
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

    private EbdConfirmBottomSheetBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (TextView) objArr[6], (TextView) objArr[7], (TextView) objArr[8], (TextView) objArr[9], (TextView) objArr[12], (TextView) objArr[13], (ImageView) objArr[2], (ConstraintLayout) objArr[4], (TextView) objArr[5], (Group) objArr[14], (TextView) objArr[10], (TextView) objArr[11], (NestedScrollView) objArr[3], (PaytmButtonV3) objArr[15], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
