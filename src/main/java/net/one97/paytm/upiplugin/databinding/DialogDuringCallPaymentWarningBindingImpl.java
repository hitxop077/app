package net.one97.paytm.upiplugin.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.design.v3.components.PaytmButtonV3;
import p363lp.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class DialogDuringCallPaymentWarningBindingImpl extends DialogDuringCallPaymentWarningBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(N1vNRFSd.iv_warning, 1);
        sparseIntArray.put(N1vNRFSd.cl_info, 2);
        sparseIntArray.put(N1vNRFSd.tv_title, 3);
        sparseIntArray.put(N1vNRFSd.tv_description, 4);
        sparseIntArray.put(N1vNRFSd.tv_note, 5);
        sparseIntArray.put(N1vNRFSd.app_info, 6);
        sparseIntArray.put(N1vNRFSd.app_icon, 7);
        sparseIntArray.put(N1vNRFSd.app_name, 8);
        sparseIntArray.put(N1vNRFSd.bv_authorise_pay, 9);
        sparseIntArray.put(N1vNRFSd.bv_secondary, 10);
    }

    public DialogDuringCallPaymentWarningBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 11, sIncludes, sViewsWithIds));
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

    private DialogDuringCallPaymentWarningBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ImageView) objArr[7], (LinearLayout) objArr[6], (TextView) objArr[8], (TextView) objArr[9], (PaytmButtonV3) objArr[10], (ConstraintLayout) objArr[2], (ImageView) objArr[1], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
