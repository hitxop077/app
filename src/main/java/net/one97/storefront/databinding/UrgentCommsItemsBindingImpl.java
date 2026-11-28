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
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.color.model.SFTextColor;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewbindings.RecoWidgetViewBindings;
import net.one97.storefront.view.viewholder.UrgentCommsItemVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class UrgentCommsItemsBindingImpl extends UrgentCommsItemsBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.gl_start, 6);
        sparseIntArray.put(R.id.ivThreeOption, 7);
    }

    public UrgentCommsItemsBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 8, sIncludes, sViewsWithIds));
    }

    private boolean onChangeItem(Item item, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 != BR.mTitle) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        int i10;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        SFTextColor sFTextColor;
        SFTextColor sFTextColorCreateSfTextColorXML;
        SFTextColor sFTextColor2;
        SFTextColor sFTextColorCreateSfTextColorXML2;
        int i11;
        String str7;
        String label;
        String str8;
        Item.LayoutData layout;
        ItemCTA cta;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        UrgentCommsItemVH urgentCommsItemVH = this.mHandler;
        int i12 = 0;
        if ((j10 & 13) != 0) {
            long j12 = j10 & 9;
            if (j12 != 0) {
                if (item != null) {
                    layout = item.getLayout();
                    cta = item.getCta();
                    str8 = item.getmImageUrl();
                } else {
                    layout = null;
                    cta = null;
                    str8 = null;
                }
                str7 = layout != null ? layout.mLabel : null;
                label = cta != null ? cta.getLabel() : null;
                boolean zIsEmpty = TextUtils.isEmpty(str7);
                boolean zIsEmpty2 = TextUtils.isEmpty(label);
                if (j12 != 0) {
                    j10 |= !zIsEmpty ? 128L : 64L;
                }
                if ((j10 & 9) != 0) {
                    j10 |= !zIsEmpty2 ? 32L : 16L;
                }
                i11 = !zIsEmpty ? 0 : 8;
                if (zIsEmpty2) {
                    i12 = 8;
                }
            } else {
                i11 = 0;
                str7 = null;
                label = null;
                str8 = null;
            }
            if (item != null) {
                str4 = item.getmTitle();
                str = item.getmName();
                j11 = 0;
            } else {
                j11 = 0;
                str = null;
                str4 = null;
            }
            str2 = str + str4;
            str6 = str8;
            String str9 = label;
            str5 = str7;
            i10 = i11;
            str3 = str9;
        } else {
            j11 = 0;
            i10 = 0;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
        }
        long j13 = j10 & 10;
        if (j13 != j11) {
            CustomAction customAction = urgentCommsItemVH != null ? urgentCommsItemVH.getmCustomAction() : null;
            SFTextColor sFTextColorCreateSfTextColorXML3 = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.CTA_TEXT_UNIVERSAL_LIGHT, VI3TfJlk.getColorFromResource(this.cta1Tv, R.color.sf_white), null, customAction);
            SFPalette.TEXT text = SFPalette.TEXT.CTA_TEXT_UNIVERSAL_DARK;
            TextView textView = this.cta2Tv;
            int i13 = R.color.color_101010;
            sFTextColorCreateSfTextColorXML = SFPaletteUtility.createSfTextColorXML(text, VI3TfJlk.getColorFromResource(textView, i13), null, customAction);
            SFTextColor sFTextColorCreateSfTextColorXML4 = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, VI3TfJlk.getColorFromResource(this.titleTv, R.color.home_text_color), null, customAction);
            sFTextColorCreateSfTextColorXML2 = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.ITEM_MODERATE_SUBTITLE_COLOR, VI3TfJlk.getColorFromResource(this.nameTv, i13), null, customAction);
            sFTextColor = sFTextColorCreateSfTextColorXML3;
            sFTextColor2 = sFTextColorCreateSfTextColorXML4;
        } else {
            sFTextColor = null;
            sFTextColorCreateSfTextColorXML = null;
            sFTextColor2 = null;
            sFTextColorCreateSfTextColorXML2 = null;
        }
        if ((j10 & 9) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.cta1Tv, str3);
            this.cta1Tv.setVisibility(i12);
            cozkde5.XbU7b.osx7Pl0E(this.cta2Tv, str5);
            this.cta2Tv.setVisibility(i10);
            RecoWidgetViewBindings.setCircularImage(this.iconIv, str6, null, null, 0, null);
            cozkde5.XbU7b.osx7Pl0E(this.titleTv, str);
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.cta1Tv.setContentDescription(str3);
                this.cta2Tv.setContentDescription(str5);
                this.titleTv.setContentDescription(str);
            }
        }
        if (j13 != j11) {
            SFPaletteUtility.setSfTextColorOnDataBinding(this.cta1Tv, sFTextColor);
            SFPaletteUtility.setSfTextColorOnDataBinding(this.cta2Tv, sFTextColorCreateSfTextColorXML);
            SFPaletteUtility.setSfTextColorOnDataBinding(this.nameTv, sFTextColorCreateSfTextColorXML2);
            SFPaletteUtility.setSfTextColorOnDataBinding(this.titleTv, sFTextColor2);
        }
        if ((j10 & 13) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.nameTv, str4);
            CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.urgentCommsCl, item, str2, null);
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.nameTv.setContentDescription(str4);
            }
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
        return onChangeItem((Item) obj, i11);
    }

    @Override // net.one97.storefront.databinding.UrgentCommsItemsBinding
    public void setHandler(UrgentCommsItemVH urgentCommsItemVH) {
        this.mHandler = urgentCommsItemVH;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.UrgentCommsItemsBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.item == i10) {
            setItem((Item) obj);
            return true;
        }
        if (BR.handler != i10) {
            return false;
        }
        setHandler((UrgentCommsItemVH) obj);
        return true;
    }

    private UrgentCommsItemsBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (TextView) objArr[4], (TextView) objArr[5], (Guideline) objArr[6], (SFBaseImageView) objArr[1], (SFBaseImageView) objArr[7], (TextView) objArr[3], (TextView) objArr[2], (ConstraintLayout) objArr[0]);
        this.mDirtyFlags = -1L;
        this.cta1Tv.setTag(null);
        this.cta2Tv.setTag(null);
        this.iconIv.setTag(null);
        this.nameTv.setTag(null);
        this.titleTv.setTag(null);
        this.urgentCommsCl.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
