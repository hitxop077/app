package net.one97.paytm.recharge.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.recharge.MY3jR;
import net.one97.paytm.recharge.model.utility.CJRRichMessage;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class AlertItemBindingImpl extends AlertItemBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;

    public AlertItemBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 4, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String str;
        String text;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CJRRichMessage cJRRichMessage = this.mItem;
        long j11 = j10 & 3;
        int i10 = 0;
        String str2 = null;
        if (j11 != 0) {
            if (cJRRichMessage != null) {
                String sub_heading = cJRRichMessage.getSub_heading();
                String image = cJRRichMessage.getImage();
                text = cJRRichMessage.getText();
                str = sub_heading;
                str2 = image;
            } else {
                str = null;
                text = null;
            }
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            if (j11 != 0) {
                j10 |= zIsEmpty ? 8L : 4L;
            }
            i10 = zIsEmpty ? 8 : 0;
            str2 = text;
        } else {
            str = null;
        }
        if ((j10 & 3) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.desc, str2);
            this.infoImage.setVisibility(i10);
            cozkde5.XbU7b.osx7Pl0E(this.subHeading, str);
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

    @Override // net.one97.paytm.recharge.databinding.AlertItemBinding
    public void setItem(CJRRichMessage cJRRichMessage) {
        this.mItem = cJRRichMessage;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(MY3jR.eszJ2B0a);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (MY3jR.eszJ2B0a != i10) {
            return false;
        }
        setItem((CJRRichMessage) obj);
        return true;
    }

    private AlertItemBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (TextView) objArr[3], (ImageView) objArr[1], (ConstraintLayout) objArr[0], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.desc.setTag(null);
        this.infoImage.setTag(null);
        this.parent.setTag(null);
        this.subHeading.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
