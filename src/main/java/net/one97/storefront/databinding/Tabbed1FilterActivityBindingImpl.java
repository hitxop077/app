package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.view.activity.SFTabbed1FilterActivity;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class Tabbed1FilterActivityBindingImpl extends Tabbed1FilterActivityBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback6;
    private final View.OnClickListener mCallback7;
    private final View.OnClickListener mCallback8;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.lyt_filter_header, 8);
        sparseIntArray.put(R.id.lyt_filter_list, 9);
        sparseIntArray.put(R.id.rv_filter, 10);
        sparseIntArray.put(R.id.progressBar, 11);
    }

    public Tabbed1FilterActivityBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 12, sIncludes, sViewsWithIds));
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        SFTabbed1FilterActivity sFTabbed1FilterActivity;
        if (i10 == 1) {
            SFTabbed1FilterActivity sFTabbed1FilterActivity2 = this.mHandler;
            if (sFTabbed1FilterActivity2 != null) {
                sFTabbed1FilterActivity2.handleClearAll();
                return;
            }
            return;
        }
        if (i10 != 2) {
            if (i10 == 3 && (sFTabbed1FilterActivity = this.mHandler) != null) {
                sFTabbed1FilterActivity.handleApplyAll();
                return;
            }
            return;
        }
        SFTabbed1FilterActivity sFTabbed1FilterActivity3 = this.mHandler;
        if (sFTabbed1FilterActivity3 != null) {
            sFTabbed1FilterActivity3.handleClose();
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CustomAction customAction = this.mCustomAction;
        if ((6 & j10) != 0) {
            CommonColorBindings.tabbed1FilterFooterBackground(this.lytFilterClose, customAction);
            CommonColorBindings.tabbed1FilterBackground(this.lytFilterDetail, customAction);
            CommonColorBindings.tabbedDivider(this.separator, customAction);
            CommonColorBindings.updateDarkModeForeground(this.tvApply, customAction);
            CommonColorBindings.updateDarkModeForeground(this.tvClearAll, customAction);
            CommonColorBindings.updateDarkModeForeground(this.tvClose, customAction);
            CommonTextBindings.tabbed1FilterTitleTheme(this.tvFilterPageName, customAction);
        }
        if ((j10 & 4) != 0) {
            this.tvApply.setOnClickListener(this.mCallback8);
            this.tvClearAll.setOnClickListener(this.mCallback6);
            this.tvClose.setOnClickListener(this.mCallback7);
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
            this.mDirtyFlags = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // net.one97.storefront.databinding.Tabbed1FilterActivityBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.Tabbed1FilterActivityBinding
    public void setHandler(SFTabbed1FilterActivity sFTabbed1FilterActivity) {
        this.mHandler = sFTabbed1FilterActivity;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((SFTabbed1FilterActivity) obj);
            return true;
        }
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    private Tabbed1FilterActivityBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ConstraintLayout) objArr[0], (LinearLayout) objArr[5], (FrameLayout) objArr[3], (LinearLayout) objArr[8], (LinearLayout) objArr[9], (ProgressBar) objArr[11], (RecyclerView) objArr[10], (View) objArr[4], (TextView) objArr[7], (TextView) objArr[2], (TextView) objArr[6], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.ccFilterPage.setTag(null);
        this.lytFilterClose.setTag(null);
        this.lytFilterDetail.setTag(null);
        this.separator.setTag(null);
        this.tvApply.setTag(null);
        this.tvClearAll.setTag(null);
        this.tvClose.setTag(null);
        this.tvFilterPageName.setTag(null);
        setRootTag(view);
        this.mCallback7 = new OnClickListener(this, 2);
        this.mCallback8 = new OnClickListener(this, 3);
        this.mCallback6 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
