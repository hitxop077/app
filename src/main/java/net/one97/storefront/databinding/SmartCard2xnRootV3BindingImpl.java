package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.lifecycle.RkdvoZ;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SmartCard2xnRootV3BindingImpl extends SmartCard2xnRootV3Binding {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final LinearLayout mboundView2;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(5);
        sIncludes = hicDZW;
        int i10 = R.layout.lyt_card_2xn_child;
        hicDZW.eszJ2B0a(2, new String[]{"lyt_card_2xn_child", "lyt_card_2xn_child"}, new int[]{3, 4}, new int[]{i10, i10});
        sViewsWithIds = null;
    }

    public SmartCard2xnRootV3BindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 5, sIncludes, sViewsWithIds));
    }

    private boolean onChangeLlLeft(LytCard2xnChildBinding lytCard2xnChildBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeLlRight(LytCard2xnChildBinding lytCard2xnChildBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeView(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 4;
            }
            return true;
        }
        if (i10 != BR.title) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0030 A[PHI: r0 r10
  0x0030: PHI (r0v2 long) = (r0v1 long), (r0v10 long) binds: [B:6:0x0014, B:15:0x002b] A[DONT_GENERATE, DONT_INLINE]
  0x0030: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:6:0x0014, B:15:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CustomAction customAction = this.mCustomAction;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        long j11 = j10 & 100;
        String title = null;
        if (j11 == 0) {
            i10 = 0;
        } else {
            title = view != null ? view.getTitle() : null;
            boolean zIsEmpty = TextUtils.isEmpty(title);
            if (j11 != 0) {
                j10 |= zIsEmpty ? 256L : 128L;
            }
            if (zIsEmpty) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        if ((100 & j10) != 0) {
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.accLlParent.setContentDescription(title);
            }
            cozkde5.XbU7b.osx7Pl0E(this.tvViewTitle, title);
            this.tvViewTitle.setVisibility(i10);
        }
        if ((64 & j10) != 0) {
            this.llLeft.setPosition(0);
            this.llRight.setPosition(1);
        }
        if ((j10 & 80) != 0) {
            this.llLeft.setCustomAction(customAction);
            this.llRight.setCustomAction(customAction);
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
            this.mDirtyFlags = 64L;
        }
        this.llLeft.invalidateAll();
        this.llRight.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeLlRight((LytCard2xnChildBinding) obj, i11);
        }
        if (i10 == 1) {
            return onChangeLlLeft((LytCard2xnChildBinding) obj, i11);
        }
        if (i10 != 2) {
            return false;
        }
        return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
    }

    @Override // net.one97.storefront.databinding.SmartCard2xnRootV3Binding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.SmartCard2xnRootV3Binding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.llLeft.setLifecycleOwner(rkdvoZ);
        this.llRight.setLifecycleOwner(rkdvoZ);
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

    @Override // net.one97.storefront.databinding.SmartCard2xnRootV3Binding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(2, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private SmartCard2xnRootV3BindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 3, (LinearLayout) objArr[0], (LytCard2xnChildBinding) objArr[3], (LytCard2xnChildBinding) objArr[4], (AppCompatTextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.accLlParent.setTag(null);
        setContainedBinding(this.llLeft);
        setContainedBinding(this.llRight);
        LinearLayout linearLayout = (LinearLayout) objArr[2];
        this.mboundView2 = linearLayout;
        linearLayout.setTag(null);
        this.tvViewTitle.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
