package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LayoutCategoryListItemBindingImpl extends LayoutCategoryListItemBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.grid_container_1, 5);
        sparseIntArray.put(R.id.first_item_image_container, 6);
    }

    public LayoutCategoryListItemBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 7, sIncludes, sViewsWithIds));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d A[PHI: r2
  0x002d: PHI (r2v1 long) = (r2v0 long), (r2v13 long) binds: [B:7:0x0018, B:14:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x004a A[PHI: r2
  0x004a: PHI (r2v3 long) = (r2v2 long), (r2v11 long) binds: [B:18:0x0034, B:25:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        int i10;
        int i11;
        String str;
        int i12;
        int i13;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        String str2 = this.mName;
        String str3 = this.mImageUrl;
        String str4 = this.mLabel;
        long j11 = j10 & 9;
        int i14 = 0;
        if (j11 != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            if (j11 != 0) {
                j10 |= zIsEmpty ? 32L : 16L;
            }
            if (zIsEmpty) {
                i10 = 4;
            } else {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        long j12 = j10 & 10;
        if (j12 != 0) {
            boolean zIsEmpty2 = TextUtils.isEmpty(str3);
            if (j12 != 0) {
                j10 |= zIsEmpty2 ? 128L : 64L;
            }
            if (zIsEmpty2) {
                i11 = 4;
            } else {
                i11 = 0;
            }
        } else {
            i11 = 0;
        }
        long j13 = j10 & 12;
        if (j13 != 0) {
            boolean zIsEmpty3 = TextUtils.isEmpty(str4);
            if (j13 != 0) {
                j10 |= zIsEmpty3 ? 512L : 256L;
            }
            i14 = zIsEmpty3 ? 4 : 0;
        }
        if ((10 & j10) != 0) {
            this.categoryIcon.setVisibility(i11);
            i12 = i10;
            str = str4;
            i13 = i14;
            ClickableRVChildViewHolder.setImageUrl(this.categoryIcon, str3, 0, false, false, 0, null, false, null, false);
        } else {
            str = str4;
            i12 = i10;
            i13 = i14;
        }
        if ((j10 & 9) != r4) {
            cozkde5.XbU7b.osx7Pl0E(this.categoryTitle, str2);
            this.categoryTitle.setVisibility(i12);
        }
        if ((j10 & 12) != 0) {
            this.icRaises.setVisibility(i13);
            cozkde5.XbU7b.osx7Pl0E(this.tvLabel, str);
            this.tvLabel.setVisibility(i13);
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
            this.mDirtyFlags = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // net.one97.storefront.databinding.LayoutCategoryListItemBinding
    public void setImageUrl(String str) {
        this.mImageUrl = str;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.imageUrl);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LayoutCategoryListItemBinding
    public void setLabel(String str) {
        this.mLabel = str;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.label);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LayoutCategoryListItemBinding
    public void setName(String str) {
        this.mName = str;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.name);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.name == i10) {
            setName((String) obj);
            return true;
        }
        if (BR.imageUrl == i10) {
            setImageUrl((String) obj);
            return true;
        }
        if (BR.label != i10) {
            return false;
        }
        setLabel((String) obj);
        return true;
    }

    private LayoutCategoryListItemBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (SFBaseImageView) objArr[2], (SFRobotoTextView) objArr[4], (LinearLayout) objArr[6], (Group) objArr[5], (SFBaseImageView) objArr[1], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.categoryIcon.setTag(null);
        this.categoryTitle.setTag(null);
        this.icRaises.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.tvLabel.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
