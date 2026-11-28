package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.lifecycle.RkdvoZ;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Footer;
import net.one97.storefront.view.viewbindings.CommonLayoutBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LytComboTableRootBindingImpl extends LytComboTableRootBinding {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final LinearLayout mboundView1;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(5);
        sIncludes = hicDZW;
        int i10 = R.layout.lyt_combo_ti;
        hicDZW.eszJ2B0a(1, new String[]{"lyt_combo_ti", "lyt_combo_ti"}, new int[]{3, 4}, new int[]{i10, i10});
        sViewsWithIds = null;
    }

    public LytComboTableRootBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 5, sIncludes, sViewsWithIds));
    }

    private boolean onChangeLeftview(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangeLlLeft(LytComboTiBinding lytComboTiBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeLlRight(LytComboTiBinding lytComboTiBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeRightview(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeView(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 8;
            }
            return true;
        }
        if (i10 != BR.title) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        return true;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        net.one97.storefront.modal.sfcommon.View view = this.mRightview;
        net.one97.storefront.modal.sfcommon.View view2 = this.mView;
        net.one97.storefront.modal.sfcommon.View view3 = this.mLeftview;
        String str = null;
        if ((488 & j10) == 0) {
            i10 = 0;
        } else {
            String title = ((j10 & 392) == 0 || view2 == null) ? null : view2.getTitle();
            long j11 = j10 & 264;
            if (j11 != 0) {
                Footer footer = view2 != null ? view2.getFooter() : null;
                boolean zIsFooterAvailable = footer != null ? footer.isFooterAvailable() : false;
                if (j11 != 0) {
                    j10 |= zIsFooterAvailable ? 1024L : 512L;
                }
                int i11 = zIsFooterAvailable ? 0 : 8;
                str = title;
                i10 = i11;
            } else {
                str = title;
                i10 = 0;
            }
        }
        long j12 = j10 & 272;
        if ((392 & j10) != 0 && VI3TfJlk.getBuildSdkInt() >= 4) {
            this.accLlParent.setContentDescription(str);
        }
        if ((264 & j10) != 0) {
            this.footerTv.setVisibility(i10);
        }
        if ((360 & j10) != 0) {
            CommonLayoutBindings.setFooter(this.footerTv, view2, clickableRVChildViewHolder, customAction);
        }
        if ((256 & j10) != 0) {
            this.llLeft.setPosition(0);
            this.llRight.setPosition(1);
        }
        if ((320 & j10) != 0) {
            this.llLeft.setCustomAction(customAction);
            this.llRight.setCustomAction(customAction);
        }
        if (j12 != 0) {
            this.llLeft.setView(view3);
        }
        if ((j10 & 260) != 0) {
            this.llRight.setView(view);
        }
        VI3TfJlk.executeBindingsOn(this.llLeft);
        VI3TfJlk.executeBindingsOn(this.llRight);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.llLeft.hasPendingBindings() || this.llRight.hasPendingBindings();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 256L;
        }
        this.llLeft.invalidateAll();
        this.llRight.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeLlRight((LytComboTiBinding) obj, i11);
        }
        if (i10 == 1) {
            return onChangeLlLeft((LytComboTiBinding) obj, i11);
        }
        if (i10 == 2) {
            return onChangeRightview((net.one97.storefront.modal.sfcommon.View) obj, i11);
        }
        if (i10 == 3) {
            return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
        }
        if (i10 != 4) {
            return false;
        }
        return onChangeLeftview((net.one97.storefront.modal.sfcommon.View) obj, i11);
    }

    @Override // net.one97.storefront.databinding.LytComboTableRootBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytComboTableRootBinding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytComboTableRootBinding
    public void setLeftview(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(4, view);
        this.mLeftview = view;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.leftview);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.llLeft.setLifecycleOwner(rkdvoZ);
        this.llRight.setLifecycleOwner(rkdvoZ);
    }

    @Override // net.one97.storefront.databinding.LytComboTableRootBinding
    public void setRightview(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(2, view);
        this.mRightview = view;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.rightview);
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
        if (BR.rightview == i10) {
            setRightview((net.one97.storefront.modal.sfcommon.View) obj);
            return true;
        }
        if (BR.view == i10) {
            setView((net.one97.storefront.modal.sfcommon.View) obj);
            return true;
        }
        if (BR.leftview != i10) {
            return false;
        }
        setLeftview((net.one97.storefront.modal.sfcommon.View) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.LytComboTableRootBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(3, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private LytComboTableRootBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 5, (LinearLayout) objArr[0], (TextView) objArr[2], (LytComboTiBinding) objArr[3], (LytComboTiBinding) objArr[4]);
        this.mDirtyFlags = -1L;
        this.accLlParent.setTag(null);
        this.footerTv.setTag(null);
        setContainedBinding(this.llLeft);
        setContainedBinding(this.llRight);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.mboundView1 = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
