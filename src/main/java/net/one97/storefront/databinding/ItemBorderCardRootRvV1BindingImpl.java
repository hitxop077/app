package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.common.views.ShimmerFrameLayout;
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
import net.one97.storefront.view.viewbindings.CommonLayoutBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class ItemBorderCardRootRvV1BindingImpl extends ItemBorderCardRootRvV1Binding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback120;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.header_view_stub, 1);
        sparseIntArray.put(R.id.group, 7);
        sparseIntArray.put(R.id.gl_start, 8);
        sparseIntArray.put(R.id.gl_end, 9);
        sparseIntArray.put(R.id.gl_top, 10);
        sparseIntArray.put(R.id.gl_bottom, 11);
        sparseIntArray.put(R.id.right_text_view, 12);
        sparseIntArray.put(R.id.right_icon, 13);
        sparseIntArray.put(R.id.view_tab_image, 14);
        sparseIntArray.put(R.id.acc_rvThinBanner, 15);
        sparseIntArray.put(R.id.footer_view_stub_rv, 16);
        sparseIntArray.put(R.id.footer_view_stub_compose, 17);
        sparseIntArray.put(R.id.footer2_view_stub, 18);
        sparseIntArray.put(R.id.custom_seekbar_stub, 19);
        sparseIntArray.put(R.id.shimmer_parent, 20);
        sparseIntArray.put(R.id.shimmer_imageview, 21);
    }

    public ItemBorderCardRootRvV1BindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 22, sIncludes, sViewsWithIds));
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

    /* JADX WARN: Code duplicated, block: B:102:0x016d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0170  */
    /* JADX WARN: Code duplicated, block: B:106:0x0174 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0176  */
    /* JADX WARN: Code duplicated, block: B:109:0x017b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0180  */
    /* JADX WARN: Code duplicated, block: B:113:0x0185  */
    /* JADX WARN: Code duplicated, block: B:116:0x018b  */
    /* JADX WARN: Code duplicated, block: B:119:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:130:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:132:0x01da  */
    /* JADX WARN: Code duplicated, block: B:136:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:138:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:142:0x0218  */
    /* JADX WARN: Code duplicated, block: B:145:0x0223  */
    /* JADX WARN: Code duplicated, block: B:148:0x0235  */
    /* JADX WARN: Code duplicated, block: B:151:0x0246  */
    /* JADX WARN: Code duplicated, block: B:154:0x0257  */
    /* JADX WARN: Code duplicated, block: B:157:0x0268  */
    /* JADX WARN: Code duplicated, block: B:160:0x0279  */
    /* JADX WARN: Code duplicated, block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:43:0x00be  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:52:0x00df  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:62:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0102  */
    /* JADX WARN: Code duplicated, block: B:64:0x0105  */
    /* JADX WARN: Code duplicated, block: B:66:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x010b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0110  */
    /* JADX WARN: Code duplicated, block: B:71:0x0115  */
    /* JADX WARN: Code duplicated, block: B:72:0x0118  */
    /* JADX WARN: Code duplicated, block: B:74:0x011f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0128 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x012a  */
    /* JADX WARN: Code duplicated, block: B:79:0x012d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0131 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0133  */
    /* JADX WARN: Code duplicated, block: B:84:0x0139  */
    /* JADX WARN: Code duplicated, block: B:87:0x0140  */
    /* JADX WARN: Code duplicated, block: B:88:0x0143 A[PHI: r2
  0x0143: PHI (r2v4 long) = (r2v3 long), (r2v10 long) binds: [B:76:0x0126, B:85:0x013d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:91:0x014a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x014c  */
    /* JADX WARN: Code duplicated, block: B:96:0x015d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x015f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0162  */
    /* JADX WARN: Code duplicated, block: B:99:0x0165  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String title;
        String subtitle;
        boolean z10;
        SFTextColor sFTextColorCreateSfTextColorXML;
        boolean z11;
        boolean z12;
        long j11;
        int i10;
        long j12;
        int i11;
        String str;
        boolean z13;
        long j13;
        int i12;
        long j14;
        boolean z14;
        long j15;
        boolean z15;
        int i13;
        long j16;
        boolean zIsEmpty;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        SFTextColor sFTextColor = null;
        if ((31 & j10) != 0) {
            title = ((j10 & 25) == 0 || view == null) ? null : view.getTitle();
            subtitle = ((j10 & 17) == 0 || view == null) ? null : view.getSubtitle();
            long j17 = j10 & 27;
            if (j17 != 0) {
                boolean zCheckWidgetHeaderVisibility = clickableRVChildViewHolder != null ? clickableRVChildViewHolder.checkWidgetHeaderVisibility(view) : false;
                z10 = !zCheckWidgetHeaderVisibility;
                if (j17 != 0) {
                    j10 = !zCheckWidgetHeaderVisibility ? j10 | 262208 : j10 | 131104;
                }
                if ((j10 & 19) != 0) {
                    j10 = !zCheckWidgetHeaderVisibility ? j10 | 256 : j10 | 128;
                }
            }
            if ((j10 & 23) != 0 || (j10 & 20) == 0) {
                sFTextColorCreateSfTextColorXML = null;
            } else {
                SFTextColor sFTextColorCreateSfTextColorXML2 = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.VIEW_TITLE_COLOR, VI3TfJlk.getColorFromResource(this.viewName, R.color.color_101010), null, customAction);
                sFTextColorCreateSfTextColorXML = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.VIEW_SUBTITLE_COLOR, VI3TfJlk.getColorFromResource(this.subtitle, R.color.color_8A101010), null, customAction);
                sFTextColor = sFTextColorCreateSfTextColorXML2;
            }
            if ((262464 & j10) != 0) {
                if ((j10 & 262208) != 0) {
                    if (view != null) {
                        title = view.getTitle();
                    }
                    zIsEmpty = TextUtils.isEmpty(title);
                    z12 = !zIsEmpty;
                    if ((j10 & 64) != 0) {
                        if (zIsEmpty) {
                            j10 |= 8192;
                        } else {
                            j10 |= 16384;
                        }
                    }
                } else {
                    z12 = false;
                }
                if ((j10 & 256) != 0) {
                    if (view != null) {
                        subtitle = view.getSubtitle();
                    }
                    z11 = !TextUtils.isEmpty(subtitle);
                } else {
                    z11 = false;
                }
            } else {
                z11 = false;
                z12 = false;
            }
            j11 = j10 & 19;
            if (j11 != 0) {
                if (z10) {
                    z15 = z11;
                } else {
                    z15 = false;
                }
                if (j11 != 0) {
                    if (z15) {
                        j16 = 1024;
                    } else {
                        j16 = 512;
                    }
                    j10 |= j16;
                }
                if (z15) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                i10 = i13;
            } else {
                i10 = 0;
            }
            j12 = j10 & 27;
            if (j12 == 0) {
                i11 = 0;
            } else {
                if (z10) {
                    z14 = z12;
                } else {
                    z14 = false;
                }
                if (j12 != 0) {
                    if (z14) {
                        j15 = 65536;
                    } else {
                        j15 = 32768;
                    }
                    j10 |= j15;
                }
                if (z14) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
            }
            if ((j10 & 8192) != 0) {
                if (view != null) {
                    subtitle = view.getSubtitle();
                }
                z11 = !TextUtils.isEmpty(subtitle);
            }
            str = subtitle;
            if ((j10 & 64) != 0) {
                z13 = false;
            } else if (z12) {
                z13 = true;
            } else {
                z13 = z11;
            }
            j13 = j10 & 27;
            if (j13 != 0) {
                if (!z10) {
                    z13 = false;
                }
                if (j13 != 0) {
                    if (z13) {
                        j14 = 4096;
                    } else {
                        j14 = 2048;
                    }
                    j10 |= j14;
                }
                i12 = z13 ? 0 : 8;
            } else {
                i12 = 0;
            }
            if ((25 & j10) != 0) {
                CommonAccessibilityBindings.setAccessibilityTitleContentDescription(this.accClParent, view, title);
                cozkde5.XbU7b.osx7Pl0E(this.viewName, title);
                CommonAccessibilityBindings.setTitleContentDescription(this.viewName, title);
            }
            if ((16 & j10) != 0) {
                this.accTextRightContainer.setOnClickListener(this.mCallback120);
            }
            if ((j10 & 23) != 0) {
                CommonLayoutBindings.setFooter(this.footerTv, view, clickableRVChildViewHolder, customAction);
            }
            if ((18 & j10) != 0 && this.headerViewStub.zPJpxWz()) {
                this.headerViewStub.dUI84().setVariable(BR.handler, clickableRVChildViewHolder);
            }
            if ((17 & j10) != 0) {
                if (this.headerViewStub.zPJpxWz()) {
                    this.headerViewStub.dUI84().setVariable(BR.view, view);
                }
                cozkde5.XbU7b.osx7Pl0E(this.subtitle, str);
            }
            if ((j10 & 20) != 0) {
                if (this.headerViewStub.zPJpxWz()) {
                    this.headerViewStub.dUI84().setVariable(BR.customAction, customAction);
                }
                SFPaletteUtility.setSfTextColorOnDataBinding(this.subtitle, sFTextColorCreateSfTextColorXML);
                CommonTextBindings.setHeaderTextTheme(this.viewName, customAction);
                SFPaletteUtility.setSfTextColorOnDataBinding(this.viewName, sFTextColor);
            }
            if ((j10 & 19) != 0) {
                this.subtitle.setVisibility(i10);
            }
            if ((j10 & 27) != 0) {
                this.view.setVisibility(i12);
                this.viewName.setVisibility(i11);
            }
            if (this.customSeekbarStub.dUI84() != null) {
                VI3TfJlk.executeBindingsOn(this.customSeekbarStub.dUI84());
            }
            if (this.footer2ViewStub.dUI84() != null) {
                VI3TfJlk.executeBindingsOn(this.footer2ViewStub.dUI84());
            }
            if (this.footerViewStubCompose.dUI84() != null) {
                VI3TfJlk.executeBindingsOn(this.footerViewStubCompose.dUI84());
            }
            if (this.footerViewStubRv.dUI84() != null) {
                VI3TfJlk.executeBindingsOn(this.footerViewStubRv.dUI84());
            }
            if (this.headerViewStub.dUI84() != null) {
                VI3TfJlk.executeBindingsOn(this.headerViewStub.dUI84());
            }
        }
        title = null;
        subtitle = null;
        z10 = false;
        if ((j10 & 23) != 0) {
            sFTextColorCreateSfTextColorXML = null;
        } else {
            sFTextColorCreateSfTextColorXML = null;
        }
        if ((262464 & j10) != 0) {
            if ((j10 & 262208) != 0) {
                if (view != null) {
                    title = view.getTitle();
                }
                zIsEmpty = TextUtils.isEmpty(title);
                z12 = !zIsEmpty;
                if ((j10 & 64) != 0) {
                    if (zIsEmpty) {
                        j10 |= 16384;
                    } else {
                        j10 |= 8192;
                    }
                }
            } else {
                z12 = false;
            }
            if ((j10 & 256) != 0) {
                if (view != null) {
                    subtitle = view.getSubtitle();
                }
                z11 = !TextUtils.isEmpty(subtitle);
            } else {
                z11 = false;
            }
        } else {
            z11 = false;
            z12 = false;
        }
        j11 = j10 & 19;
        if (j11 != 0) {
            if (z10) {
                z15 = z11;
            } else {
                z15 = false;
            }
            if (j11 != 0) {
                if (z15) {
                    j16 = 1024;
                } else {
                    j16 = 512;
                }
                j10 |= j16;
            }
            if (z15) {
                i13 = 0;
            } else {
                i13 = 8;
            }
            i10 = i13;
        } else {
            i10 = 0;
        }
        j12 = j10 & 27;
        if (j12 == 0) {
            i11 = 0;
        } else {
            if (z10) {
                z14 = z12;
            } else {
                z14 = false;
            }
            if (j12 != 0) {
                if (z14) {
                    j15 = 65536;
                } else {
                    j15 = 32768;
                }
                j10 |= j15;
            }
            if (z14) {
                i11 = 0;
            } else {
                i11 = 8;
            }
        }
        if ((j10 & 8192) != 0) {
            if (view != null) {
                subtitle = view.getSubtitle();
            }
            z11 = !TextUtils.isEmpty(subtitle);
        }
        str = subtitle;
        if ((j10 & 64) != 0) {
            z13 = false;
        } else if (z12) {
            z13 = true;
        } else {
            z13 = z11;
        }
        j13 = j10 & 27;
        if (j13 != 0) {
            if (!z10) {
                z13 = false;
            }
            if (j13 != 0) {
                if (z13) {
                    j14 = 4096;
                } else {
                    j14 = 2048;
                }
                j10 |= j14;
            }
            i12 = z13 ? 0 : 8;
        } else {
            i12 = 0;
        }
        if ((25 & j10) != 0) {
            CommonAccessibilityBindings.setAccessibilityTitleContentDescription(this.accClParent, view, title);
            cozkde5.XbU7b.osx7Pl0E(this.viewName, title);
            CommonAccessibilityBindings.setTitleContentDescription(this.viewName, title);
        }
        if ((16 & j10) != 0) {
            this.accTextRightContainer.setOnClickListener(this.mCallback120);
        }
        if ((j10 & 23) != 0) {
            CommonLayoutBindings.setFooter(this.footerTv, view, clickableRVChildViewHolder, customAction);
        }
        if ((18 & j10) != 0) {
            this.headerViewStub.dUI84().setVariable(BR.handler, clickableRVChildViewHolder);
        }
        if ((17 & j10) != 0) {
            if (this.headerViewStub.zPJpxWz()) {
                this.headerViewStub.dUI84().setVariable(BR.view, view);
            }
            cozkde5.XbU7b.osx7Pl0E(this.subtitle, str);
        }
        if ((j10 & 20) != 0) {
            if (this.headerViewStub.zPJpxWz()) {
                this.headerViewStub.dUI84().setVariable(BR.customAction, customAction);
            }
            SFPaletteUtility.setSfTextColorOnDataBinding(this.subtitle, sFTextColorCreateSfTextColorXML);
            CommonTextBindings.setHeaderTextTheme(this.viewName, customAction);
            SFPaletteUtility.setSfTextColorOnDataBinding(this.viewName, sFTextColor);
        }
        if ((j10 & 19) != 0) {
            this.subtitle.setVisibility(i10);
        }
        if ((j10 & 27) != 0) {
            this.view.setVisibility(i12);
            this.viewName.setVisibility(i11);
        }
        if (this.customSeekbarStub.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.customSeekbarStub.dUI84());
        }
        if (this.footer2ViewStub.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.footer2ViewStub.dUI84());
        }
        if (this.footerViewStubCompose.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.footerViewStubCompose.dUI84());
        }
        if (this.footerViewStubRv.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.footerViewStubRv.dUI84());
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

    @Override // net.one97.storefront.databinding.ItemBorderCardRootRvV1Binding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemBorderCardRootRvV1Binding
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

    @Override // net.one97.storefront.databinding.ItemBorderCardRootRvV1Binding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private ItemBorderCardRootRvV1BindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (RecyclerView) objArr[15], (LinearLayout) objArr[4], new Gyx10a((ViewStub) objArr[19]), new Gyx10a((ViewStub) objArr[18]), (TextView) objArr[6], new Gyx10a((ViewStub) objArr[17]), new Gyx10a((ViewStub) objArr[16]), (Guideline) objArr[11], (Guideline) objArr[9], (Guideline) objArr[8], (Guideline) objArr[10], (Group) objArr[7], new Gyx10a((ViewStub) objArr[1]), (SFBaseImageView) objArr[13], (TextView) objArr[12], (View) objArr[21], (ShimmerFrameLayout) objArr[20], (TextView) objArr[3], (View) objArr[5], (SFRobotoTextView) objArr[2], (SFBaseImageView) objArr[14]);
        this.mDirtyFlags = -1L;
        this.accClParent.setTag(null);
        this.accTextRightContainer.setTag(null);
        this.customSeekbarStub.qLLw0g(this);
        this.footer2ViewStub.qLLw0g(this);
        this.footerTv.setTag(null);
        this.footerViewStubCompose.qLLw0g(this);
        this.footerViewStubRv.qLLw0g(this);
        this.headerViewStub.qLLw0g(this);
        this.subtitle.setTag(null);
        this.view.setTag(null);
        this.viewName.setTag(null);
        setRootTag(view);
        this.mCallback120 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
