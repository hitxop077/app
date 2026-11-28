package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class Tabbed1ItemSortBottomsheetBindingImpl extends Tabbed1ItemSortBottomsheetBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.sorttv, 1);
        sparseIntArray.put(R.id.closeButton, 2);
        sparseIntArray.put(R.id.sortRecyclerview, 3);
    }

    public Tabbed1ItemSortBottomsheetBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 4, sIncludes, sViewsWithIds));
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
            this.mDirtyFlags = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // net.one97.storefront.databinding.Tabbed1ItemSortBottomsheetBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    private Tabbed1ItemSortBottomsheetBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ConstraintLayout) objArr[0], (SFBaseImageView) objArr[2], (RecyclerView) objArr[3], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.bottomSheet.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
