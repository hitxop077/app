package net.one97.paytm.landingpage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import p229he.W7Cnq5;
import p290je.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class DialogAddWidgetBottomSheetBindingImpl extends DialogAddWidgetBottomSheetBinding implements MY3jR.InterfaceC1475MY3jR {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback14;
    private final View.OnClickListener mCallback15;
    private final View.OnClickListener mCallback16;
    private final View.OnClickListener mCallback17;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(W7Cnq5.addWidgetBottomSheet, 5);
        sparseIntArray.put(W7Cnq5.titleTextView, 6);
        sparseIntArray.put(W7Cnq5.messageTextView, 7);
        sparseIntArray.put(W7Cnq5.backgroundImageView, 8);
        sparseIntArray.put(W7Cnq5.widgetTypeImageView, 9);
        sparseIntArray.put(W7Cnq5.buttonLayout, 10);
        sparseIntArray.put(W7Cnq5.widgetAddedBottomSheet, 11);
        sparseIntArray.put(W7Cnq5.successTitleTextView, 12);
        sparseIntArray.put(W7Cnq5.successMessageTextView, 13);
        sparseIntArray.put(W7Cnq5.successBackgroundImageView, 14);
        sparseIntArray.put(W7Cnq5.successWidgetTypeImageView, 15);
        sparseIntArray.put(W7Cnq5.successButtonLayout, 16);
    }

    public DialogAddWidgetBottomSheetBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 17, sIncludes, sViewsWithIds));
    }

    @Override // p290je.MY3jR.InterfaceC1475MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        net.one97.paytm.widget.oswidget.MY3jR mY3jR;
        if (i10 == 1) {
            net.one97.paytm.widget.oswidget.MY3jR mY3jR2 = this.mDialog;
            if (mY3jR2 != null) {
                mY3jR2.zQo6G(1);
                return;
            }
            return;
        }
        if (i10 == 2) {
            net.one97.paytm.widget.oswidget.MY3jR mY3jR3 = this.mDialog;
            if (mY3jR3 != null) {
                mY3jR3.zQo6G(2);
                return;
            }
            return;
        }
        if (i10 != 3) {
            if (i10 == 4 && (mY3jR = this.mDialog) != null) {
                mY3jR.zQo6G(3);
                return;
            }
            return;
        }
        net.one97.paytm.widget.oswidget.MY3jR mY3jR4 = this.mDialog;
        if (mY3jR4 != null) {
            mY3jR4.yhZm6();
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        if ((j10 & 2) != 0) {
            this.dismissButton.setOnClickListener(this.mCallback14);
            this.doneButton.setOnClickListener(this.mCallback17);
            this.negativeButton.setOnClickListener(this.mCallback15);
            this.positiveButton.setOnClickListener(this.mCallback16);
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
            this.mDirtyFlags = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // net.one97.paytm.landingpage.databinding.DialogAddWidgetBottomSheetBinding
    public void setDialog(net.one97.paytm.widget.oswidget.MY3jR mY3jR) {
        this.mDialog = mY3jR;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(p229he.MY3jR.ivfTYNl);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (p229he.MY3jR.ivfTYNl != i10) {
            return false;
        }
        setDialog((net.one97.paytm.widget.oswidget.MY3jR) obj);
        return true;
    }

    private DialogAddWidgetBottomSheetBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ConstraintLayout) objArr[5], (ImageView) objArr[8], (LinearLayout) objArr[10], (ImageView) objArr[1], (AppCompatButton) objArr[4], (TextView) objArr[7], (AppCompatButton) objArr[2], (AppCompatButton) objArr[3], (ConstraintLayout) objArr[0], (ImageView) objArr[14], (LinearLayout) objArr[16], (TextView) objArr[13], (TextView) objArr[12], (ImageView) objArr[15], (TextView) objArr[6], (ConstraintLayout) objArr[11], (ImageView) objArr[9]);
        this.mDirtyFlags = -1L;
        this.dismissButton.setTag(null);
        this.doneButton.setTag(null);
        this.negativeButton.setTag(null);
        this.positiveButton.setTag(null);
        this.rootView.setTag(null);
        setRootTag(view);
        this.mCallback16 = new MY3jR(this, 3);
        this.mCallback17 = new MY3jR(this, 4);
        this.mCallback14 = new MY3jR(this, 1);
        this.mCallback15 = new MY3jR(this, 2);
        invalidateAll();
    }
}
