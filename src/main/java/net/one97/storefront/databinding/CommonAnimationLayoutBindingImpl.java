package net.one97.storefront.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonLayoutBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class CommonAnimationLayoutBindingImpl extends CommonAnimationLayoutBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback74;
    private final View.OnClickListener mCallback75;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.ll_child_one, 5);
        sparseIntArray.put(R.id.ll_child_two, 6);
    }

    public CommonAnimationLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 7, sIncludes, sViewsWithIds));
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
        if (i10 == 1) {
            ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
            net.one97.storefront.modal.sfcommon.View view2 = this.mView;
            if (clickableRVChildViewHolder != null) {
                clickableRVChildViewHolder.handleRedirectionTabVCtaClick(view2);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        ClickableRVChildViewHolder clickableRVChildViewHolder2 = this.mHandler;
        net.one97.storefront.modal.sfcommon.View view3 = this.mView;
        if (clickableRVChildViewHolder2 != null) {
            clickableRVChildViewHolder2.handleRedirectionTabVCtaClick(view3);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        Drawable fallbackDrawable;
        String imageUrl;
        String verticalName;
        String tabVText2;
        Properties properties;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        long j11 = 15 & j10;
        String tabVText1 = null;
        if (j11 != 0) {
            Context context = clickableRVChildViewHolder != null ? clickableRVChildViewHolder.getContext() : null;
            if (view != null) {
                properties = view.getProperties();
                verticalName = view.getVerticalName();
            } else {
                properties = null;
                verticalName = null;
            }
            fallbackDrawable = WidgetUtil.getFallbackDrawable(context, customAction);
            imageUrl = properties != null ? properties.getImageUrl() : null;
            if ((j10 & 9) != 0) {
                tabVText1 = WidgetUtil.getTabVText1(view);
                tabVText2 = WidgetUtil.getTabVText2(view);
            } else {
                tabVText2 = null;
            }
        } else {
            fallbackDrawable = null;
            imageUrl = null;
            verticalName = null;
            tabVText2 = null;
        }
        if ((j10 & 8) != 0) {
            this.leftLabelOne.setOnClickListener(this.mCallback74);
            this.leftLabelTwo.setOnClickListener(this.mCallback75);
        }
        if ((12 & j10) != r4) {
            CommonColorBindings.updateDarkForeground(this.leftLabelOne, customAction);
            CommonTextBindings.setHeaderTextTheme(this.leftLabelOne, customAction);
            CommonColorBindings.updateDarkForeground(this.leftLabelTwo, customAction);
            CommonTextBindings.setHeaderTextTheme(this.leftLabelTwo, customAction);
        }
        if ((j10 & 9) != r4) {
            cozkde5.XbU7b.osx7Pl0E(this.leftLabelOne, tabVText1);
            cozkde5.XbU7b.osx7Pl0E(this.leftLabelTwo, tabVText2);
        }
        if (j11 != 0) {
            CommonLayoutBindings.setViewSwitcherImage(this.viewSwitcherImage, imageUrl, verticalName, fallbackDrawable, customAction);
        }
        if ((j10 & 11) != 0) {
            CommonLayoutBindings.setUpAnimation(this.viewSwitcherLeft, view, this.leftLabelOne, this.leftLabelTwo, clickableRVChildViewHolder);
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
        if (i10 != 0) {
            return false;
        }
        return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
    }

    @Override // net.one97.storefront.databinding.CommonAnimationLayoutBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.CommonAnimationLayoutBinding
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

    @Override // net.one97.storefront.databinding.CommonAnimationLayoutBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private CommonAnimationLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (LinearLayout) objArr[0], (TextView) objArr[2], (TextView) objArr[3], (LinearLayout) objArr[5], (LinearLayout) objArr[6], (SFBaseImageView) objArr[4], (ViewSwitcher) objArr[1]);
        this.mDirtyFlags = -1L;
        this.commonHeaderAnimationLayout.setTag(null);
        this.leftLabelOne.setTag(null);
        this.leftLabelTwo.setTag(null);
        this.viewSwitcherImage.setTag(null);
        this.viewSwitcherLeft.setTag(null);
        setRootTag(view);
        this.mCallback74 = new OnClickListener(this, 1);
        this.mCallback75 = new OnClickListener(this, 2);
        invalidateAll();
    }
}
