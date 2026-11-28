package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import cozkde5.W7Cnq5;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.color.model.SFTextColor;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.modal.sfcommon.JWTimerModel;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.JourneyWidgetV2;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LytJourneyV2RootBindingImpl extends LytJourneyV2RootBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback128;
    private final View.OnClickListener mCallback129;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.barrier_txv, 10);
        sparseIntArray.put(R.id.gl_end, 11);
        sparseIntArray.put(R.id.dummy_rv_mock, 12);
        sparseIntArray.put(R.id.rv_items, 13);
        sparseIntArray.put(R.id.grp_single_item, 14);
        sparseIntArray.put(R.id.grp_multi_item, 15);
        sparseIntArray.put(R.id.gl_bottom, 16);
        sparseIntArray.put(R.id.cta_view, 17);
        sparseIntArray.put(R.id.grp_cta, 18);
        sparseIntArray.put(R.id.shimmer_view, 19);
        sparseIntArray.put(R.id.shimmer_bg, 20);
    }

    public LytJourneyV2RootBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 21, sIncludes, sViewsWithIds));
    }

    private boolean onChangeItem(Item item, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 != BR.itemSubtitle) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        return true;
    }

    private boolean onChangeItem2(Item item, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 2;
            }
            return true;
        }
        if (i10 != BR.itemSubtitle) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        return true;
    }

    private boolean onChangeTimerModel(JWTimerModel jWTimerModel, int i10) {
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
            this.mDirtyFlags |= 256;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        if (i10 == 1) {
            JourneyWidgetV2 journeyWidgetV2 = this.mHandler;
            Item item = this.mItem;
            if (item == null || journeyWidgetV2 == null) {
                return;
            }
            journeyWidgetV2.handleDeepLink(item, 0);
            return;
        }
        if (i10 != 2) {
            return;
        }
        JourneyWidgetV2 journeyWidgetV3 = this.mHandler;
        net.one97.storefront.modal.sfcommon.View view2 = this.mView;
        Item item2 = this.mItem2;
        if (journeyWidgetV3 != null) {
            journeyWidgetV3.handleJWCTADeepLink(item2, view2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0108  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        int i10;
        boolean z10;
        String str;
        String itemSubtitle;
        String str2;
        String str3;
        String itemSubtitle2;
        String str4;
        String str5;
        String str6;
        String str7;
        long expiryTime;
        long j12;
        JourneyWidgetV2 journeyWidgetV2;
        int i11;
        int colorFromResource;
        int i12;
        int i13;
        int i14;
        SFTextColor sFTextColorCreateSfTextColorXML;
        SFTextColor sFTextColorCreateSfTextColorXML2;
        SFTextColor sFTextColor;
        SFTextColor sFTextColorCreateSfTextColorXML3;
        SFTextColor sFTextColorCreateSfTextColorXML4;
        SFTextColor sFTextColorCreateSfTextColorXML5;
        CustomAction customAction;
        SFTextColor sFTextColorCreateSfTextColorXML6;
        String title;
        String labelTextColor;
        String imageUrl;
        String bgColor;
        String label;
        int i15;
        boolean z11;
        String str8;
        String str9;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        Item item2 = this.mItem2;
        JWTimerModel jWTimerModel = this.mTimerModel;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        Boolean bool = this.mDarkModeEnabled;
        JourneyWidgetV2 journeyWidgetV3 = this.mHandler;
        if ((613 & j10) != 0) {
            String str10 = ((j10 & 545) == 0 || item == null) ? null : item.getmAltImageUrl();
            long j13 = j10 & 513;
            if (j13 != 0) {
                z11 = item != null;
                if (item != null) {
                    str8 = item.getmName();
                    str9 = item.getmAltImageUrl();
                } else {
                    str8 = null;
                    str9 = null;
                }
                boolean zIsEmpty = TextUtils.isEmpty(str9);
                if (j13 != 0) {
                    j10 |= !zIsEmpty ? 8192L : 4096L;
                }
                i15 = !zIsEmpty ? 0 : 4;
            } else {
                i15 = 0;
                z11 = false;
                str8 = null;
            }
            if ((j10 & 581) == 0 || item == null) {
                z10 = z11;
                str = str8;
                str2 = str10;
                j11 = 513;
                i10 = i15;
                itemSubtitle = null;
            } else {
                z10 = z11;
                str = str8;
                str2 = str10;
                i10 = i15;
                itemSubtitle = item.getItemSubtitle();
                j11 = 513;
            }
        } else {
            j11 = 513;
            i10 = 0;
            z10 = false;
            str = null;
            itemSubtitle = null;
            str2 = null;
        }
        if ((j10 & 678) != 0) {
            if ((j10 & 546) != 0) {
                ItemCTA cta = item2 != null ? item2.getCta() : null;
                if (cta != null) {
                    labelTextColor = cta.getLabelTextColor();
                    imageUrl = cta.getImageUrl();
                } else {
                    labelTextColor = null;
                    imageUrl = null;
                }
                if ((j10 & 514) == 0 || cta == null) {
                    title = null;
                } else {
                    bgColor = cta.getBgColor();
                    label = cta.getLabel();
                    title = cta.getTitle();
                }
                if ((j10 & 646) != 0 || item2 == null) {
                    str4 = title;
                    str3 = labelTextColor;
                    str5 = imageUrl;
                    str6 = bgColor;
                    str7 = label;
                    itemSubtitle2 = null;
                } else {
                    itemSubtitle2 = item2.getItemSubtitle();
                    str4 = title;
                    str3 = labelTextColor;
                    str5 = imageUrl;
                    str6 = bgColor;
                    str7 = label;
                }
            } else {
                title = null;
                labelTextColor = null;
                imageUrl = null;
            }
            bgColor = null;
            label = null;
            if ((j10 & 646) != 0) {
                str4 = title;
                str3 = labelTextColor;
                str5 = imageUrl;
                str6 = bgColor;
                str7 = label;
                itemSubtitle2 = null;
            } else {
                str4 = title;
                str3 = labelTextColor;
                str5 = imageUrl;
                str6 = bgColor;
                str7 = label;
                itemSubtitle2 = null;
            }
        } else {
            str3 = null;
            itemSubtitle2 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
        }
        if ((j10 & 711) != 0) {
            expiryTime = jWTimerModel != null ? jWTimerModel.getExpiryTime() : 0L;
        } else {
            expiryTime = 0;
        }
        String title2 = ((j10 & 776) == 0 || view == null) ? null : view.getTitle();
        long j14 = j10 & 560;
        if (j14 != 0) {
            boolean zSafeUnbox = VI3TfJlk.safeUnbox(bool);
            if (j14 != 0) {
                j10 |= zSafeUnbox ? 2787328L : 1393664L;
            }
            int colorFromResource2 = zSafeUnbox ? VI3TfJlk.getColorFromResource(this.tvTitle2, R.color.color_FFFFFF) : VI3TfJlk.getColorFromResource(this.tvTitle2, R.color.color_414244);
            int colorFromResource3 = VI3TfJlk.getColorFromResource(this.tvTitle, zSafeUnbox ? R.color.color_FFFFFF : R.color.color_141414);
            int colorFromResource4 = zSafeUnbox ? VI3TfJlk.getColorFromResource(this.tvSubtitle, R.color.color_FFFFFF) : VI3TfJlk.getColorFromResource(this.tvSubtitle, R.color.color_414244);
            int colorFromResource5 = zSafeUnbox ? VI3TfJlk.getColorFromResource(this.txvCta, R.color.color_FFFFFF) : VI3TfJlk.getColorFromResource(this.txvCta, R.color.color_282828);
            i14 = colorFromResource3;
            colorFromResource = VI3TfJlk.getColorFromResource(this.tvSubtitle2, zSafeUnbox ? R.color.color_FFFFFF : R.color.color_141414);
            i12 = colorFromResource2;
            journeyWidgetV2 = journeyWidgetV3;
            i13 = colorFromResource5;
            j12 = j10;
            i11 = colorFromResource4;
        } else {
            j12 = j10;
            journeyWidgetV2 = journeyWidgetV3;
            i11 = 0;
            colorFromResource = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
        }
        if ((j12 & 563) != 0) {
            CustomAction customAction2 = journeyWidgetV2 != null ? journeyWidgetV2.getmCustomAction() : null;
            if ((j12 & 560) != 0) {
                SFPalette.TEXT text = SFPalette.TEXT.VIEW_TITLE_COLOR;
                sFTextColorCreateSfTextColorXML6 = SFPaletteUtility.createSfTextColorXML(text, i12, null, customAction2);
                sFTextColorCreateSfTextColorXML3 = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, i13, null, customAction2);
                SFPalette.TEXT text2 = SFPalette.TEXT.ITEM_TITLE_COLOR;
                sFTextColorCreateSfTextColorXML = SFPaletteUtility.createSfTextColorXML(text2, i11, null, customAction2);
                sFTextColorCreateSfTextColorXML2 = SFPaletteUtility.createSfTextColorXML(text2, colorFromResource, null, customAction2);
                sFTextColorCreateSfTextColorXML5 = SFPaletteUtility.createSfTextColorXML(text, i14, null, customAction2);
            } else {
                sFTextColorCreateSfTextColorXML = null;
                sFTextColorCreateSfTextColorXML2 = null;
                sFTextColorCreateSfTextColorXML3 = null;
                sFTextColorCreateSfTextColorXML5 = null;
                sFTextColorCreateSfTextColorXML6 = null;
            }
            sFTextColorCreateSfTextColorXML4 = (j12 & 546) != 0 ? SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.CTA_TEXT_UNIVERSAL_LIGHT, VI3TfJlk.getColorFromResource(this.txvBtnCta, R.color.white), str3, customAction2) : null;
            customAction = customAction2;
            sFTextColor = sFTextColorCreateSfTextColorXML6;
        } else {
            itemSubtitle2 = itemSubtitle2;
            title2 = title2;
            str4 = str4;
            sFTextColorCreateSfTextColorXML = null;
            sFTextColorCreateSfTextColorXML2 = null;
            sFTextColor = null;
            sFTextColorCreateSfTextColorXML3 = null;
            sFTextColorCreateSfTextColorXML4 = null;
            sFTextColorCreateSfTextColorXML5 = null;
            customAction = null;
        }
        if ((j12 & j11) != 0) {
            W7Cnq5.eLbhX59K(this.clRoot, this.mCallback128, z10);
            this.imgArrow.setVisibility(i10);
            ClickableRVChildViewHolder.setImagePostMeasure(this.imgIcon, item, 0, false, null);
            cozkde5.XbU7b.osx7Pl0E(this.tvTitle, str);
        }
        if ((j12 & 545) != 0) {
            ClickableRVChildViewHolder.setImageUrl(this.imgArrow, str2, 0, false, false, 0, null, false, customAction, true);
        }
        if ((j12 & 546) != 0) {
            ClickableRVChildViewHolder.setImageUrl(this.imgCta, str5, 0, false, false, 0, null, false, customAction, true);
            SFPaletteUtility.setSfTextColorOnDataBinding(this.txvBtnCta, sFTextColorCreateSfTextColorXML4);
        }
        if ((j12 & 560) != 0) {
            SFPaletteUtility.setSfTextColorOnDataBinding(this.tvSubtitle, sFTextColorCreateSfTextColorXML);
            SFPaletteUtility.setSfTextColorOnDataBinding(this.tvSubtitle2, sFTextColorCreateSfTextColorXML2);
            SFPaletteUtility.setSfTextColorOnDataBinding(this.tvTitle, sFTextColorCreateSfTextColorXML5);
            SFPaletteUtility.setSfTextColorOnDataBinding(this.tvTitle2, sFTextColor);
            SFPaletteUtility.setSfTextColorOnDataBinding(this.txvCta, sFTextColorCreateSfTextColorXML3);
        }
        if ((j12 & 581) != 0) {
            JourneyWidgetV2.bindExpiryText(this.tvSubtitle, itemSubtitle, Long.valueOf(expiryTime), jWTimerModel);
        }
        if ((j12 & 646) != 0) {
            JourneyWidgetV2.bindExpiryText(this.tvSubtitle2, itemSubtitle2, Long.valueOf(expiryTime), jWTimerModel);
        }
        if ((j12 & 776) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvTitle2, title2);
        }
        if ((j12 & 514) != 0) {
            String str11 = str7;
            cozkde5.XbU7b.osx7Pl0E(this.txvBtnCta, str11);
            TextView textView = this.txvBtnCta;
            CommonColorBindings.setTextBackground(textView, str6, null, VI3TfJlk.getColorFromResource(textView, R.color.paytm_blue), 0);
            cozkde5.XbU7b.osx7Pl0E(this.txvCta, str4);
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.txvBtnCta.setContentDescription(str11);
            }
        }
        if ((j12 & 512) != 0) {
            this.txvBtnCta.setOnClickListener(this.mCallback129);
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
            this.mDirtyFlags = 512L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeItem((Item) obj, i11);
        }
        if (i10 == 1) {
            return onChangeItem2((Item) obj, i11);
        }
        if (i10 == 2) {
            return onChangeTimerModel((JWTimerModel) obj, i11);
        }
        if (i10 != 3) {
            return false;
        }
        return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
    }

    @Override // net.one97.storefront.databinding.LytJourneyV2RootBinding
    public void setDarkModeEnabled(Boolean bool) {
        this.mDarkModeEnabled = bool;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.darkModeEnabled);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytJourneyV2RootBinding
    public void setHandler(JourneyWidgetV2 journeyWidgetV2) {
        this.mHandler = journeyWidgetV2;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytJourneyV2RootBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytJourneyV2RootBinding
    public void setItem2(Item item) {
        updateRegistration(1, item);
        this.mItem2 = item;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.item2);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytJourneyV2RootBinding
    public void setTimerModel(JWTimerModel jWTimerModel) {
        updateRegistration(2, jWTimerModel);
        this.mTimerModel = jWTimerModel;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.timerModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.item == i10) {
            setItem((Item) obj);
            return true;
        }
        if (BR.item2 == i10) {
            setItem2((Item) obj);
            return true;
        }
        if (BR.timerModel == i10) {
            setTimerModel((JWTimerModel) obj);
            return true;
        }
        if (BR.view == i10) {
            setView((net.one97.storefront.modal.sfcommon.View) obj);
            return true;
        }
        if (BR.darkModeEnabled == i10) {
            setDarkModeEnabled((Boolean) obj);
            return true;
        }
        if (BR.handler != i10) {
            return false;
        }
        setHandler((JourneyWidgetV2) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.LytJourneyV2RootBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(3, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private LytJourneyV2RootBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 4, (Barrier) objArr[10], (ConstraintLayout) objArr[0], (View) objArr[17], (View) objArr[12], (Guideline) objArr[16], (Guideline) objArr[11], (Group) objArr[18], (Group) objArr[15], (Group) objArr[14], (SFBaseImageView) objArr[4], (SFBaseImageView) objArr[7], (SFImageView) objArr[1], (RecyclerView) objArr[13], (View) objArr[20], (ShimmerFrameLayout) objArr[19], (TextView) objArr[3], (TextView) objArr[6], (TextView) objArr[2], (TextView) objArr[5], (TextView) objArr[9], (TextView) objArr[8]);
        this.mDirtyFlags = -1L;
        this.clRoot.setTag(null);
        this.imgArrow.setTag(null);
        this.imgCta.setTag(null);
        this.imgIcon.setTag(null);
        this.tvSubtitle.setTag(null);
        this.tvSubtitle2.setTag(null);
        this.tvTitle.setTag(null);
        this.tvTitle2.setTag(null);
        this.txvBtnCta.setTag(null);
        this.txvCta.setTag(null);
        setRootTag(view);
        this.mCallback128 = new OnClickListener(this, 1);
        this.mCallback129 = new OnClickListener(this, 2);
        invalidateAll();
    }
}
