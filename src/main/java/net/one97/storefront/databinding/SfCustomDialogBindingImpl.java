package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.utils.PopupUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SfCustomDialogBindingImpl extends SfCustomDialogBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback28;
    private final View.OnClickListener mCallback29;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    public SfCustomDialogBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 5, sIncludes, sViewsWithIds));
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        PopupUtils.ICancelListener cancelListener;
        PopupUtils.DialogDataModel dialogDataModel;
        PopupUtils.IOkListener okListener;
        if (i10 != 1) {
            if (i10 != 2 || (dialogDataModel = this.mDialogDataModel) == null || (okListener = dialogDataModel.getOkListener()) == null) {
                return;
            }
            okListener.onOkClick();
            return;
        }
        PopupUtils.DialogDataModel dialogDataModel2 = this.mDialogDataModel;
        if (dialogDataModel2 == null || (cancelListener = dialogDataModel2.getCancelListener()) == null) {
            return;
        }
        cancelListener.onCancelClick();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String str;
        String str2;
        String content;
        byte b10;
        String cancelButton;
        String okButton;
        String title;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        PopupUtils.DialogDataModel dialogDataModel = this.mDialogDataModel;
        long j11 = j10 & 3;
        String str3 = null;
        PopupUtils.IOkListener okListener = null;
        int i10 = 0;
        if (j11 != 0) {
            if (dialogDataModel != null) {
                okListener = dialogDataModel.getOkListener();
                okButton = dialogDataModel.getOkButton();
                content = dialogDataModel.getContent();
                title = dialogDataModel.getTitle();
                cancelButton = dialogDataModel.getCancelButton();
            } else {
                cancelButton = null;
                okButton = null;
                content = null;
                title = null;
            }
            byte b11 = okListener == null;
            if (j11 != 0) {
                j10 = b11 != false ? j10 | 8 : j10 | 4;
            }
            String str4 = okButton;
            str2 = cancelButton;
            b10 = b11;
            str3 = str4;
            str = title;
        } else {
            str = null;
            str2 = null;
            content = null;
            b10 = false;
        }
        boolean zIsEmpty = (4 & j10) != 0 ? TextUtils.isEmpty(str3) : false;
        long j12 = j10 & 3;
        if (j12 != 0) {
            boolean z10 = b10 == true ? true : zIsEmpty;
            if (j12 != 0) {
                j10 |= z10 ? 32L : 16L;
            }
            if (z10) {
                i10 = 8;
            }
        }
        if ((2 & j10) != 0) {
            this.txvCancel.setOnClickListener(this.mCallback28);
            this.txvOk.setOnClickListener(this.mCallback29);
        }
        if ((j10 & 3) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.txvCancel, str2);
            cozkde5.XbU7b.osx7Pl0E(this.txvContent, content);
            cozkde5.XbU7b.osx7Pl0E(this.txvOk, str3);
            this.txvOk.setVisibility(i10);
            cozkde5.XbU7b.osx7Pl0E(this.txvTitle, str);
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

    @Override // net.one97.storefront.databinding.SfCustomDialogBinding
    public void setDialogDataModel(PopupUtils.DialogDataModel dialogDataModel) {
        this.mDialogDataModel = dialogDataModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.dialogDataModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.dialogDataModel != i10) {
            return false;
        }
        setDialogDataModel((PopupUtils.DialogDataModel) obj);
        return true;
    }

    private SfCustomDialogBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (TextView) objArr[3], (TextView) objArr[2], (TextView) objArr[4], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.txvCancel.setTag(null);
        this.txvContent.setTag(null);
        this.txvOk.setTag(null);
        this.txvTitle.setTag(null);
        setRootTag(view);
        this.mCallback28 = new OnClickListener(this, 1);
        this.mCallback29 = new OnClickListener(this, 2);
        invalidateAll();
    }
}
