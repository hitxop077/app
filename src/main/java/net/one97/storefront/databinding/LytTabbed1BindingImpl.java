package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.google.android.material.tabs.TabLayout;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.Tabbed1ViewPager;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LytTabbed1BindingImpl extends LytTabbed1Binding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.header_view_stub, 1);
        sparseIntArray.put(R.id.tab_container, 5);
        sparseIntArray.put(R.id.infinite_grid, 6);
    }

    public LytTabbed1BindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 7, sIncludes, sViewsWithIds));
    }

    private boolean onChangeView(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 != BR.title) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        boolean zCheckV1WidgetHeaderVisibility;
        boolean z10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        long j11 = j10 & 27;
        int i10 = 0;
        String title = null;
        if (j11 != 0) {
            if ((j10 & 25) != 0 && view != null) {
                title = view.getTitle();
            }
            zCheckV1WidgetHeaderVisibility = clickableRVChildViewHolder != null ? clickableRVChildViewHolder.checkV1WidgetHeaderVisibility(view) : false;
            if (j11 != 0) {
                j10 = zCheckV1WidgetHeaderVisibility ? j10 | 256 : j10 | 128;
            }
        } else {
            zCheckV1WidgetHeaderVisibility = false;
        }
        if ((j10 & 256) != 0) {
            if (view != null) {
                title = view.getTitle();
            }
            z10 = !TextUtils.isEmpty(title);
        } else {
            z10 = false;
        }
        String str = title;
        long j12 = j10 & 27;
        if (j12 != 0) {
            if (!zCheckV1WidgetHeaderVisibility) {
                z10 = false;
            }
            if (j12 != 0) {
                j10 |= z10 ? 64L : 32L;
            }
            if (!z10) {
                i10 = 8;
            }
        }
        if ((j10 & 20) != 0) {
            CommonColorBindings.tabbedDivider(this.Divider, customAction);
            if (this.headerViewStub.zPJpxWz()) {
                this.headerViewStub.dUI84().setVariable(BR.customAction, customAction);
            }
            CommonTextBindings.tabbed1TextColor(this.layoutTabs, customAction);
            CommonTextBindings.tabbed1V1TitleTheme(this.tabbed1V1Title, customAction);
            CommonColorBindings.tabbed1WidgetBackground(this.tabbedRootContainer, customAction);
        }
        if ((j10 & 18) != 0 && this.headerViewStub.zPJpxWz()) {
            this.headerViewStub.dUI84().setVariable(BR.handler, clickableRVChildViewHolder);
        }
        if ((j10 & 17) != 0 && this.headerViewStub.zPJpxWz()) {
            this.headerViewStub.dUI84().setVariable(BR.view, view);
        }
        if ((j10 & 25) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tabbed1V1Title, str);
        }
        if ((j10 & 27) != 0) {
            this.tabbed1V1Title.setVisibility(i10);
        }
        if (this.headerViewStub.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.headerViewStub.dUI84());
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
        if (i10 != 0) {
            return false;
        }
        return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
    }

    @Override // net.one97.storefront.databinding.LytTabbed1Binding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytTabbed1Binding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((ClickableRVChildViewHolder) obj);
            return true;
        }
        if (BR.customAction == i10) {
            setCustomAction((CustomAction) obj);
            return true;
        }
        if (BR.view != i10) {
            return false;
        }
        setView((net.one97.storefront.modal.sfcommon.View) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.LytTabbed1Binding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private LytTabbed1BindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (View) objArr[3], new Gyx10a((ViewStub) objArr[1]), (Tabbed1ViewPager) objArr[6], (TabLayout) objArr[4], (FrameLayout) objArr[5], (TextView) objArr[2], (LinearLayout) objArr[0]);
        this.mDirtyFlags = -1L;
        this.Divider.setTag(null);
        this.headerViewStub.qLLw0g(this);
        this.layoutTabs.setTag(null);
        this.tabbed1V1Title.setTag(null);
        this.tabbedRootContainer.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
