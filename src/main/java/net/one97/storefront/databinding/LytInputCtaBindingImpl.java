package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import java.util.ArrayList;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.AnimatingTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LytInputCtaBindingImpl extends LytInputCtaBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback59;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.gone_margin, 4);
    }

    public LytInputCtaBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 5, sIncludes, sViewsWithIds));
    }

    private boolean onChangeView(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        SmartGroupGrid4XNVH smartGroupGrid4XNVH = this.mHandler;
        net.one97.storefront.modal.sfcommon.View view2 = this.mView;
        if (smartGroupGrid4XNVH != null) {
            smartGroupGrid4XNVH.handleInputPropertyClick(view2);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        int i10;
        int inputPropertyTitleTimeout;
        String str;
        String str2;
        CustomAction customAction;
        ArrayList<String> inputPropertyTitle;
        String inputPropertyImageUrl;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        SmartGroupGrid4XNVH smartGroupGrid4XNVH = this.mHandler;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        int i11 = 0;
        ArrayList<String> arrayList = null;
        String inputPropertyRightImageUrl = null;
        if ((j10 & 7) != 0) {
            CustomAction customAction2 = smartGroupGrid4XNVH != null ? smartGroupGrid4XNVH.getmCustomAction() : null;
            Properties properties = view != null ? view.getProperties() : null;
            long j11 = j10 & 5;
            if (j11 == 0 || properties == null) {
                inputPropertyTitleTimeout = 0;
                inputPropertyTitle = null;
            } else {
                inputPropertyTitle = properties.getInputPropertyTitle();
                inputPropertyTitleTimeout = properties.getInputPropertyTitleTimeout();
            }
            if (properties != null) {
                inputPropertyRightImageUrl = properties.getInputPropertyRightImageUrl();
                inputPropertyImageUrl = properties.getInputPropertyImageUrl();
            } else {
                inputPropertyImageUrl = null;
            }
            if (j11 != 0) {
                boolean zIsEmpty = TextUtils.isEmpty(inputPropertyRightImageUrl);
                boolean zIsEmpty2 = TextUtils.isEmpty(inputPropertyImageUrl);
                if (j11 != 0) {
                    j10 |= zIsEmpty ? 64L : 32L;
                }
                if ((j10 & 5) != 0) {
                    j10 |= zIsEmpty2 ? 16L : 8L;
                }
                int i12 = zIsEmpty ? 8 : 0;
                i11 = zIsEmpty2 ? 8 : 0;
                customAction = customAction2;
                str2 = inputPropertyImageUrl;
                str = inputPropertyRightImageUrl;
                arrayList = inputPropertyTitle;
                i10 = i12;
            } else {
                customAction = customAction2;
                str2 = inputPropertyImageUrl;
                i10 = 0;
                str = inputPropertyRightImageUrl;
                arrayList = inputPropertyTitle;
            }
        } else {
            i10 = 0;
            inputPropertyTitleTimeout = 0;
            str = null;
            str2 = null;
            customAction = null;
        }
        if ((j10 & 4) != 0) {
            this.accInputCtaHeight.setOnClickListener(this.mCallback59);
        }
        if ((j10 & 5) != 0) {
            this.imgCta.setVisibility(i11);
            this.imgCtaRight.setVisibility(i10);
            AnimatingTextView.bindAnimationData(this.txvCta, arrayList, inputPropertyTitleTimeout);
        }
        if ((j10 & 7) != 0) {
            ClickableRVChildViewHolder.setImageUrl(this.imgCta, str2, 0, false, false, 0, null, false, customAction, false);
            ClickableRVChildViewHolder.setImageUrl(this.imgCtaRight, str, 0, false, false, 0, null, false, customAction, false);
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
        if (i10 != 0) {
            return false;
        }
        return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
    }

    @Override // net.one97.storefront.databinding.LytInputCtaBinding
    public void setHandler(SmartGroupGrid4XNVH smartGroupGrid4XNVH) {
        this.mHandler = smartGroupGrid4XNVH;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((SmartGroupGrid4XNVH) obj);
            return true;
        }
        if (BR.view != i10) {
            return false;
        }
        setView((net.one97.storefront.modal.sfcommon.View) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.LytInputCtaBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private LytInputCtaBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (RelativeLayout) objArr[0], (View) objArr[4], (SFBaseImageView) objArr[1], (SFBaseImageView) objArr[3], (AnimatingTextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.accInputCtaHeight.setTag(null);
        this.imgCta.setTag(null);
        this.imgCtaRight.setTag(null);
        this.txvCta.setTag(null);
        setRootTag(view);
        this.mCallback59 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
