package net.one97.storefront.databinding;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.color.model.SFTextColor;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class ItemFullWidthRootRvSmallTiBindingImpl extends ItemFullWidthRootRvSmallTiBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback33;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.header_view_stub_v1, 3);
        sparseIntArray.put(R.id.divider_top, 5);
        sparseIntArray.put(R.id.gl_start, 6);
        sparseIntArray.put(R.id.gl_end, 7);
        sparseIntArray.put(R.id.gl_top, 8);
        sparseIntArray.put(R.id.gl_bottom, 9);
        sparseIntArray.put(R.id.subtitle_item_spacing, 10);
        sparseIntArray.put(R.id.acc_rvThinBanner, 11);
        sparseIntArray.put(R.id.divider_bottom, 12);
    }

    public ItemFullWidthRootRvSmallTiBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 13, sIncludes, sViewsWithIds));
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

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        ViewTab viewTab;
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        net.one97.storefront.modal.sfcommon.View view2 = this.mView;
        if (view2 == null || (viewTab = view2.getViewTab()) == null || TextUtils.isEmpty(viewTab.getUrl()) || clickableRVChildViewHolder == null) {
            return;
        }
        clickableRVChildViewHolder.handleViewAllClickFor4xn(view2);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:105:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:108:0x01da  */
    /* JADX WARN: Code duplicated, block: B:111:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:34:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:38:0x007a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0086  */
    /* JADX WARN: Code duplicated, block: B:43:0x008b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0095  */
    /* JADX WARN: Code duplicated, block: B:49:0x009a  */
    /* JADX WARN: Code duplicated, block: B:51:0x009f  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:82:0x0141  */
    /* JADX WARN: Code duplicated, block: B:90:0x0176  */
    /* JADX WARN: Code duplicated, block: B:92:0x017e  */
    /* JADX WARN: Code duplicated, block: B:96:0x019e  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a6  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String title;
        String imageUrl;
        long j11;
        long j12;
        int i10;
        boolean z10;
        int i11;
        String str;
        SFTextColor sFTextColorCreateSfTextColorXML;
        Context context;
        int i12;
        boolean z11;
        long j13;
        String subtitle;
        boolean zIsEmpty;
        int i13;
        long j14;
        ViewTab viewTab;
        String url;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        long j15 = 23;
        int i14 = 0;
        SFTextColor sFTextColor = null;
        if ((31 & j10) != 0) {
            long j16 = j10 & 25;
            if (j16 != 0) {
                title = view != null ? view.getTitle() : null;
                boolean zIsEmpty2 = TextUtils.isEmpty(title);
                if (j16 != 0) {
                    j10 |= zIsEmpty2 ? 256L : 128L;
                }
                if (zIsEmpty2) {
                    i10 = 8;
                }
                if ((j10 & 23) != 0) {
                    if (view != null) {
                        viewTab = view.getViewTab();
                    } else {
                        viewTab = null;
                    }
                    if ((j10 & 17) != 0) {
                        if (viewTab != null) {
                            url = viewTab.getUrl();
                        } else {
                            url = null;
                        }
                        z11 = !TextUtils.isEmpty(url);
                    } else {
                        z11 = false;
                    }
                    if (viewTab != null) {
                        imageUrl = viewTab.getImageUrl();
                    } else {
                        imageUrl = null;
                    }
                } else {
                    imageUrl = null;
                    z11 = false;
                }
                j13 = j10 & 17;
                if (j13 != 0) {
                    if (view != null) {
                        subtitle = view.getSubtitle();
                    } else {
                        subtitle = null;
                    }
                    zIsEmpty = TextUtils.isEmpty(subtitle);
                    if (j13 != 0) {
                        if (zIsEmpty) {
                            j14 = 1024;
                        } else {
                            j14 = 512;
                        }
                        j10 |= j14;
                    }
                    if (zIsEmpty) {
                        i13 = 8;
                    } else {
                        i13 = 0;
                    }
                    str = subtitle;
                    j12 = 17;
                    z10 = z11;
                    i11 = i13;
                    j11 = 25;
                } else {
                    z10 = z11;
                    j11 = 25;
                    j12 = 17;
                    i11 = 0;
                    str = null;
                }
            } else {
                title = null;
            }
            i10 = 0;
            if ((j10 & 23) != 0) {
                if (view != null) {
                    viewTab = view.getViewTab();
                } else {
                    viewTab = null;
                }
                if ((j10 & 17) != 0) {
                    if (viewTab != null) {
                        url = viewTab.getUrl();
                    } else {
                        url = null;
                    }
                    z11 = !TextUtils.isEmpty(url);
                } else {
                    z11 = false;
                }
                if (viewTab != null) {
                    imageUrl = viewTab.getImageUrl();
                } else {
                    imageUrl = null;
                }
            } else {
                imageUrl = null;
                z11 = false;
            }
            j13 = j10 & 17;
            if (j13 != 0) {
                if (view != null) {
                    subtitle = view.getSubtitle();
                } else {
                    subtitle = null;
                }
                zIsEmpty = TextUtils.isEmpty(subtitle);
                if (j13 != 0) {
                    if (zIsEmpty) {
                        j14 = 1024;
                    } else {
                        j14 = 512;
                    }
                    j10 |= j14;
                }
                if (zIsEmpty) {
                    i13 = 8;
                } else {
                    i13 = 0;
                }
                str = subtitle;
                j12 = 17;
                z10 = z11;
                i11 = i13;
                j11 = 25;
            } else {
                z10 = z11;
                j11 = 25;
                j12 = 17;
                i11 = 0;
                str = null;
            }
        } else {
            title = null;
            imageUrl = null;
            j11 = 25;
            j12 = 17;
            i10 = 0;
            z10 = false;
            i11 = 0;
            str = null;
        }
        if ((j10 & 23) != 0) {
            Context context2 = clickableRVChildViewHolder != null ? clickableRVChildViewHolder.getContext() : null;
            long j17 = j10 & 19;
            if (j17 != 0) {
                boolean zCheckV1HeaderIconVisibility = clickableRVChildViewHolder != null ? clickableRVChildViewHolder.checkV1HeaderIconVisibility(view) : false;
                if (j17 != 0) {
                    j10 |= zCheckV1HeaderIconVisibility ? 64L : 32L;
                }
                i14 = zCheckV1HeaderIconVisibility ? 0 : 8;
            }
            if ((j10 & 20) != 0) {
                SFTextColor sFTextColorCreateSfTextColorXML2 = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.VIEW_SUBTITLE_COLOR, VI3TfJlk.getColorFromResource(this.subTitle, R.color.color_747D84), null, customAction);
                context = context2;
                j10 = j10;
                sFTextColorCreateSfTextColorXML = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.VIEW_TITLE_COLOR, VI3TfJlk.getColorFromResource(this.viewName, R.color.header_color_regular), null, customAction);
                sFTextColor = sFTextColorCreateSfTextColorXML2;
            } else {
                j15 = 23;
                context = context2;
                i12 = i14;
                sFTextColorCreateSfTextColorXML = null;
            }
            if ((j10 & j11) != 0) {
                CommonAccessibilityBindings.setAccessibilityTitleContentDescription(this.accClRoot, view, title);
                cozkde5.XbU7b.osx7Pl0E(this.viewName, title);
                this.viewName.setVisibility(i10);
                CommonAccessibilityBindings.setTitleContentDescription(this.viewName, title);
            }
            if ((j10 & 18) != 0 && this.headerViewStubV1.zPJpxWz()) {
                this.headerViewStubV1.dUI84().setVariable(BR.handler, clickableRVChildViewHolder);
            }
            if ((j10 & j12) != 0) {
                if (this.headerViewStubV1.zPJpxWz()) {
                    this.headerViewStubV1.dUI84().setVariable(BR.view, view);
                }
                cozkde5.XbU7b.osx7Pl0E(this.subTitle, str);
                this.subTitle.setVisibility(i11);
                this.viewTabImage.setClickable(z10);
            }
            if ((j10 & 20) != 0) {
                if (this.headerViewStubV1.zPJpxWz()) {
                    this.headerViewStubV1.dUI84().setVariable(BR.customAction, customAction);
                }
                SFPaletteUtility.setSfTextColorOnDataBinding(this.subTitle, sFTextColor);
                SFPaletteUtility.setSfTextColorOnDataBinding(this.viewName, sFTextColorCreateSfTextColorXML);
            }
            if ((16 & j10) != 0) {
                this.viewTabImage.setOnClickListener(this.mCallback33);
            }
            if ((j10 & 19) != 0) {
                this.viewTabImage.setVisibility(i12);
            }
            if ((j10 & j15) != 0) {
                ClickableRVChildViewHolder.setImageUrl(this.viewTabImage, imageUrl, 0, false, false, 0, context, false, customAction, true);
            }
            if (this.headerViewStubV1.dUI84() != null) {
                VI3TfJlk.executeBindingsOn(this.headerViewStubV1.dUI84());
            }
        }
        sFTextColorCreateSfTextColorXML = null;
        context = null;
        i12 = i14;
        if ((j10 & j11) != 0) {
            CommonAccessibilityBindings.setAccessibilityTitleContentDescription(this.accClRoot, view, title);
            cozkde5.XbU7b.osx7Pl0E(this.viewName, title);
            this.viewName.setVisibility(i10);
            CommonAccessibilityBindings.setTitleContentDescription(this.viewName, title);
        }
        if ((j10 & 18) != 0) {
            this.headerViewStubV1.dUI84().setVariable(BR.handler, clickableRVChildViewHolder);
        }
        if ((j10 & j12) != 0) {
            if (this.headerViewStubV1.zPJpxWz()) {
                this.headerViewStubV1.dUI84().setVariable(BR.view, view);
            }
            cozkde5.XbU7b.osx7Pl0E(this.subTitle, str);
            this.subTitle.setVisibility(i11);
            this.viewTabImage.setClickable(z10);
        }
        if ((j10 & 20) != 0) {
            if (this.headerViewStubV1.zPJpxWz()) {
                this.headerViewStubV1.dUI84().setVariable(BR.customAction, customAction);
            }
            SFPaletteUtility.setSfTextColorOnDataBinding(this.subTitle, sFTextColor);
            SFPaletteUtility.setSfTextColorOnDataBinding(this.viewName, sFTextColorCreateSfTextColorXML);
        }
        if ((16 & j10) != 0) {
            this.viewTabImage.setOnClickListener(this.mCallback33);
        }
        if ((j10 & 19) != 0) {
            this.viewTabImage.setVisibility(i12);
        }
        if ((j10 & j15) != 0) {
            ClickableRVChildViewHolder.setImageUrl(this.viewTabImage, imageUrl, 0, false, false, 0, context, false, customAction, true);
        }
        if (this.headerViewStubV1.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.headerViewStubV1.dUI84());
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

    @Override // net.one97.storefront.databinding.ItemFullWidthRootRvSmallTiBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemFullWidthRootRvSmallTiBinding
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
        if (BR.view == i10) {
            setView((net.one97.storefront.modal.sfcommon.View) obj);
            return true;
        }
        if (BR.handler == i10) {
            setHandler((ClickableRVChildViewHolder) obj);
            return true;
        }
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.ItemFullWidthRootRvSmallTiBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private ItemFullWidthRootRvSmallTiBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (RecyclerView) objArr[11], (View) objArr[12], (View) objArr[5], (Guideline) objArr[9], (Guideline) objArr[7], (Guideline) objArr[6], (Guideline) objArr[8], new Gyx10a((ViewStub) objArr[3]), (TextView) objArr[4], (View) objArr[10], (SFRobotoTextView) objArr[1], (SFBaseImageView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.accClRoot.setTag(null);
        this.headerViewStubV1.qLLw0g(this);
        this.subTitle.setTag(null);
        this.viewName.setTag(null);
        this.viewTabImage.setTag(null);
        setRootTag(view);
        this.mCallback33 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
