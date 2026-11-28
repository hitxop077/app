package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class WidgetHeaderLayoutV1BindingImpl extends WidgetHeaderLayoutV1Binding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback102;
    private final View.OnClickListener mCallback103;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.gl_start, 4);
    }

    public WidgetHeaderLayoutV1BindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 5, sIncludes, sViewsWithIds));
    }

    private boolean onChangeView(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 == BR.title) {
            synchronized (this) {
                this.mDirtyFlags |= 8;
            }
            return true;
        }
        if (i10 != BR.spannableTitle) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        ViewTab viewTab;
        if (i10 == 1) {
            ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
            net.one97.storefront.modal.sfcommon.View view2 = this.mView;
            if (clickableRVChildViewHolder != null) {
                clickableRVChildViewHolder.handleViewAllClick(view2);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        ClickableRVChildViewHolder clickableRVChildViewHolder2 = this.mHandler;
        net.one97.storefront.modal.sfcommon.View view3 = this.mView;
        if (view3 == null || (viewTab = view3.getViewTab()) == null || TextUtils.isEmpty(viewTab.getUrl()) || clickableRVChildViewHolder2 == null) {
            return;
        }
        clickableRVChildViewHolder2.handleViewAllClickFor4xn(view3);
    }

    /* JADX WARN: Code duplicated, block: B:126:0x01bc A[PHI: r2
  0x01bc: PHI (r2v4 long) = (r2v3 long), (r2v7 long) binds: [B:116:0x01a7, B:125:0x01ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:49:0x00af  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00be  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fc  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        long j13;
        String viewAllLabel;
        CharSequence spannableTitle;
        String imageUrl;
        int i10;
        boolean zCheckV1WidgetHeaderVisibility;
        boolean z10;
        boolean zCheckViewAllVisibility;
        boolean z11;
        boolean z12;
        boolean z13;
        int i11;
        int i12;
        int i13;
        boolean z14;
        ViewTab viewTab;
        String url;
        boolean zCheckV1HeaderIconVisibility;
        boolean zCheckWidgetHeaderVisibility;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            j11 = 0;
            this.mDirtyFlags = 0L;
        }
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        long j14 = j10 & 43;
        String title = null;
        if ((63 & j10) != 0) {
            if (j14 != 0) {
                if (clickableRVChildViewHolder != null) {
                    zCheckViewAllVisibility = clickableRVChildViewHolder.checkViewAllVisibility(view);
                    zCheckWidgetHeaderVisibility = clickableRVChildViewHolder.checkWidgetHeaderVisibility(view);
                    zCheckV1WidgetHeaderVisibility = clickableRVChildViewHolder.checkV1WidgetHeaderVisibility(view);
                } else {
                    zCheckViewAllVisibility = false;
                    zCheckWidgetHeaderVisibility = false;
                    zCheckV1WidgetHeaderVisibility = false;
                }
                if (j14 != 0) {
                    j10 |= zCheckViewAllVisibility ? 512L : 256L;
                }
                if ((j10 & 43) != 0) {
                    j10 |= zCheckV1WidgetHeaderVisibility ? 2097152L : 1048576L;
                }
                z10 = !zCheckWidgetHeaderVisibility;
                if ((j10 & 43) != 0) {
                    j10 |= !zCheckWidgetHeaderVisibility ? 32768L : 16384L;
                }
            } else {
                z10 = false;
                zCheckViewAllVisibility = false;
                zCheckV1WidgetHeaderVisibility = false;
            }
            long j15 = j10 & 35;
            if (j15 != 0) {
                if (clickableRVChildViewHolder != null) {
                    viewAllLabel = clickableRVChildViewHolder.getViewAllLabel(view);
                    zCheckV1HeaderIconVisibility = clickableRVChildViewHolder.checkV1HeaderIconVisibility(view);
                } else {
                    viewAllLabel = null;
                    zCheckV1HeaderIconVisibility = false;
                }
                if (j15 != 0) {
                    j10 |= zCheckV1HeaderIconVisibility ? 128L : 64L;
                }
                if (!zCheckV1HeaderIconVisibility) {
                    i10 = 8;
                }
                if ((j10 & 37) != 0) {
                    if (view != null) {
                        viewTab = view.getViewTab();
                    } else {
                        viewTab = null;
                    }
                    if ((j10 & 33) != 0) {
                        if (viewTab != null) {
                            url = viewTab.getUrl();
                        } else {
                            url = null;
                        }
                        z14 = !TextUtils.isEmpty(url);
                    } else {
                        z14 = false;
                    }
                    if (viewTab != null) {
                        imageUrl = viewTab.getImageUrl();
                    } else {
                        imageUrl = null;
                    }
                } else {
                    imageUrl = null;
                    z14 = false;
                }
                if ((j10 & 57) != 0 || view == null) {
                    j12 = 43;
                    spannableTitle = null;
                } else {
                    title = view.getTitle();
                    spannableTitle = view.getSpannableTitle();
                    j12 = 43;
                }
                z11 = z14;
                j13 = 57;
            } else {
                viewAllLabel = null;
            }
            i10 = 0;
            if ((j10 & 37) != 0) {
                if (view != null) {
                    viewTab = view.getViewTab();
                } else {
                    viewTab = null;
                }
                if ((j10 & 33) != 0) {
                    if (viewTab != null) {
                        url = viewTab.getUrl();
                    } else {
                        url = null;
                    }
                    z14 = !TextUtils.isEmpty(url);
                } else {
                    z14 = false;
                }
                if (viewTab != null) {
                    imageUrl = viewTab.getImageUrl();
                } else {
                    imageUrl = null;
                }
            } else {
                imageUrl = null;
                z14 = false;
            }
            if ((j10 & 57) != 0) {
                j12 = 43;
                spannableTitle = null;
            } else {
                j12 = 43;
                spannableTitle = null;
            }
            z11 = z14;
            j13 = 57;
        } else {
            j11 = 0;
            j12 = 43;
            j13 = 57;
            viewAllLabel = null;
            spannableTitle = null;
            imageUrl = null;
            i10 = 0;
            zCheckV1WidgetHeaderVisibility = false;
            z10 = false;
            zCheckViewAllVisibility = false;
            z11 = false;
        }
        if ((j10 & 2129920) != j11) {
            if (view != null) {
                title = view.getTitle();
            }
            z12 = !TextUtils.isEmpty(title);
        } else {
            z12 = false;
        }
        long j16 = j10 & j12;
        if (j16 != j11) {
            z13 = zCheckViewAllVisibility ? z10 : false;
            if (j16 != j11) {
                j10 = z13 ? j10 | 131072 : j10 | 65536;
            }
        } else {
            z13 = false;
        }
        long j17 = j10 & j12;
        if (j17 != j11) {
            boolean z15 = z10 ? z12 : false;
            boolean z16 = zCheckV1WidgetHeaderVisibility ? z12 : false;
            if (j17 != j11) {
                j10 |= z15 ? 8192L : 4096L;
            }
            if ((j10 & j12) != j11) {
                j10 |= z16 ? 524288L : 262144L;
            }
            i12 = z15 ? 0 : 8;
            i11 = z16 ? 0 : 8;
        } else {
            i11 = 0;
            i12 = 0;
        }
        if ((j10 & 131072) != j11) {
            if (view != null) {
                title = view.getTitle();
            }
            z12 = !TextUtils.isEmpty(title);
        }
        String str = title;
        long j18 = j10 & j12;
        if (j18 != j11) {
            if (!z13) {
                z12 = false;
            }
            if (j18 != j11) {
                j10 |= z12 ? 2048L : 1024L;
            }
            i13 = z12 ? 0 : 8;
        }
        if ((j10 & j12) != j11) {
            this.accClParent.setVisibility(i11);
            this.clearText.setVisibility(i13);
            this.titleText.setVisibility(i12);
        }
        if ((32 & j10) != j11) {
            this.clearText.setOnClickListener(this.mCallback102);
            this.viewTabImage.setOnClickListener(this.mCallback103);
        }
        if ((j10 & 35) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.clearText, viewAllLabel);
            this.viewTabImage.setVisibility(i10);
        }
        if ((36 & j10) != j11) {
            CommonTextBindings.setCtaTextTheme(this.clearText, customAction);
            CommonTextBindings.setHeaderTextTheme(this.titleText, customAction);
            CommonColorBindings.updateDarkModeForeground(this.viewTabImage, customAction);
        }
        if ((41 & j10) != j11) {
            CommonAccessibilityBindings.setTitleContentDescription(this.titleText, str);
        }
        if ((j10 & j13) != j11) {
            CommonTextBindings.setSfHighlightText(this.titleText, spannableTitle, str);
        }
        if ((j10 & 33) != j11) {
            this.viewTabImage.setClickable(z11);
        }
        if ((j10 & 37) != j11) {
            ClickableRVChildViewHolder.setImageUrl(this.viewTabImage, imageUrl, 0, false, false, 0, null, false, customAction, true);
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
            this.mDirtyFlags = 32L;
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

    @Override // net.one97.storefront.databinding.WidgetHeaderLayoutV1Binding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.WidgetHeaderLayoutV1Binding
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

    @Override // net.one97.storefront.databinding.WidgetHeaderLayoutV1Binding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private WidgetHeaderLayoutV1BindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (TextView) objArr[2], (Guideline) objArr[4], (TextView) objArr[1], (SFBaseImageView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.accClParent.setTag(null);
        this.clearText.setTag(null);
        this.titleText.setTag(null);
        this.viewTabImage.setTag(null);
        setRootTag(view);
        this.mCallback102 = new OnClickListener(this, 1);
        this.mCallback103 = new OnClickListener(this, 2);
        invalidateAll();
    }
}
