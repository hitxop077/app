package net.one97.storefront.databinding;

import android.content.res.Resources;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import cozkde5.W7Cnq5;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.sfbaseviews.SFBaseImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class BottomSheetFragmentBindingImpl extends BottomSheetFragmentBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.divider, 6);
        sparseIntArray.put(R.id.bottom_bar_transparent_overlay, 7);
    }

    public BottomSheetFragmentBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 8, sIncludes, sViewsWithIds));
    }

    private boolean onChangeHeaderWidget(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeHeaderWidgetItem(Item item, int i10) {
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
            this.mDirtyFlags |= 12;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        float dimension;
        int i10;
        int i11;
        String str;
        int i12;
        String str2;
        String itemSubtitle;
        long j11;
        boolean zIsEmpty;
        long j12;
        Resources resources;
        int i13;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        net.one97.storefront.modal.sfcommon.View view = this.mHeaderWidget;
        Item item = this.mHeaderWidgetItem;
        long j13 = j10 & 17;
        String str3 = null;
        int i14 = 0;
        if (j13 != 0) {
            Properties properties = view != null ? view.getProperties() : null;
            boolean z10 = view != null;
            if (j13 != 0) {
                j10 |= z10 ? 17408L : 8704L;
            }
            boolean crossFlag = properties != null ? properties.getCrossFlag() : false;
            if ((j10 & 17) != 0) {
                j10 |= crossFlag ? 64L : 32L;
            }
            i11 = z10 ? 0 : 8;
            if (z10) {
                resources = this.contentFrame.getResources();
                i13 = R.dimen.widget_top_padding;
            } else {
                resources = this.contentFrame.getResources();
                i13 = R.dimen.dimen_0dp;
            }
            dimension = resources.getDimension(i13);
            i10 = crossFlag ? 0 : 8;
        } else {
            dimension = 0.0f;
            i10 = 0;
            i11 = 0;
        }
        if ((30 & j10) != 0) {
            long j14 = j10 & 18;
            if (j14 != 0) {
                str2 = item != null ? item.getmName() : null;
                boolean zIsEmpty2 = TextUtils.isEmpty(str2);
                if (j14 != 0) {
                    j10 |= !zIsEmpty2 ? 4096L : 2048L;
                }
                if (zIsEmpty2) {
                    i12 = 8;
                }
                if ((j10 & 22) != 0 || item == null) {
                    itemSubtitle = null;
                } else {
                    itemSubtitle = item.getItemSubtitle();
                }
                j11 = j10 & 26;
                if (j11 != 0) {
                    zIsEmpty = TextUtils.isEmpty(item != null ? item.getItemSubtitle() : null);
                    if (j11 != 0) {
                        if (zIsEmpty) {
                            j12 = 128;
                        } else {
                            j12 = 256;
                        }
                        j10 |= j12;
                    }
                    i14 = zIsEmpty ? 8 : 0;
                }
                str = str2;
                str3 = itemSubtitle;
            } else {
                str2 = null;
            }
            i12 = 0;
            if ((j10 & 22) != 0) {
                itemSubtitle = null;
            } else {
                itemSubtitle = null;
            }
            j11 = j10 & 26;
            if (j11 != 0) {
                zIsEmpty = TextUtils.isEmpty(item != null ? item.getItemSubtitle() : null);
                if (j11 != 0) {
                    if (zIsEmpty) {
                        j12 = 256;
                    } else {
                        j12 = 128;
                    }
                    j10 |= j12;
                }
                i14 = zIsEmpty ? 8 : 0;
            }
            str = str2;
            str3 = itemSubtitle;
        } else {
            str = null;
            i12 = 0;
        }
        if ((17 & j10) != 0) {
            W7Cnq5.osx7Pl0E(this.contentFrame, dimension);
            this.headerGroup.setVisibility(i11);
            this.sliderCross.setVisibility(i10);
        }
        if ((j10 & 22) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.sliderSubTitle, str3);
        }
        if ((j10 & 26) != 0) {
            this.sliderSubTitle.setVisibility(i14);
        }
        if ((j10 & 18) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.sliderTitle, str);
            this.sliderTitle.setVisibility(i12);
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
        if (i10 == 0) {
            return onChangeHeaderWidget((net.one97.storefront.modal.sfcommon.View) obj, i11);
        }
        if (i10 != 1) {
            return false;
        }
        return onChangeHeaderWidgetItem((Item) obj, i11);
    }

    @Override // net.one97.storefront.databinding.BottomSheetFragmentBinding
    public void setHeaderWidget(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mHeaderWidget = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.headerWidget);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.BottomSheetFragmentBinding
    public void setHeaderWidgetItem(Item item) {
        updateRegistration(1, item);
        this.mHeaderWidgetItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.headerWidgetItem);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.headerWidget == i10) {
            setHeaderWidget((net.one97.storefront.modal.sfcommon.View) obj);
            return true;
        }
        if (BR.headerWidgetItem != i10) {
            return false;
        }
        setHeaderWidgetItem((Item) obj);
        return true;
    }

    private BottomSheetFragmentBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (ConstraintLayout) objArr[0], (View) objArr[7], (FrameLayout) objArr[5], (SFBaseImageView) objArr[6], (Group) objArr[4], (SFBaseImageView) objArr[3], (TextView) objArr[2], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.accSheetTitle.setTag(null);
        this.contentFrame.setTag(null);
        this.headerGroup.setTag(null);
        this.sliderCross.setTag(null);
        this.sliderSubTitle.setTag(null);
        this.sliderTitle.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
