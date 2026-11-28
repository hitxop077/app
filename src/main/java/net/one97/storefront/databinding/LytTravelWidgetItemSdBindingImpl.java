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
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LytTravelWidgetItemSdBindingImpl extends LytTravelWidgetItemSdBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.gl_start, 8);
        sparseIntArray.put(R.id.divider, 9);
    }

    public LytTravelWidgetItemSdBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 10, sIncludes, sViewsWithIds));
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
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:155:0x0260 A[PHI: r2
  0x0260: PHI (r2v4 long) = (r2v3 long), (r2v10 long) binds: [B:144:0x0248, B:153:0x025b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        long j13;
        String str;
        String str2;
        String str3;
        String str4;
        Item.LayoutData layout;
        String label;
        String str5;
        String iconImageUrl;
        int i10;
        int i11;
        boolean z10;
        boolean zIsEmpty;
        String itemSubtitle;
        boolean z11;
        boolean zIsEmpty2;
        int i12;
        boolean zIsEmpty3;
        String str6;
        String str7;
        String str8;
        String str9;
        int i13;
        int i14;
        String str10;
        String itemSubtitle2;
        String labelBgColor;
        String str11;
        ItemCTA cta;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        String str12 = null;
        if ((j10 & 13) != 0) {
            long j14 = j10 & 9;
            if (j14 != 0) {
                if (item != null) {
                    layout = item.getLayout();
                    cta = item.getCta();
                    str10 = item.getmName();
                    itemSubtitle2 = item.getItemSubtitle();
                } else {
                    layout = null;
                    cta = null;
                    str10 = null;
                    itemSubtitle2 = null;
                }
                if (layout != null) {
                    labelBgColor = layout.getLabelBgColor();
                    str11 = layout.getmLabel();
                } else {
                    labelBgColor = null;
                    str11 = null;
                }
                if (cta != null) {
                    label = cta.getLabel();
                    iconImageUrl = cta.getIconImageUrl();
                } else {
                    label = null;
                    iconImageUrl = null;
                }
                z10 = cta == null;
                boolean zIsEmpty4 = TextUtils.isEmpty(itemSubtitle2);
                if (j14 != 0) {
                    j10 = z10 ? j10 | 128 : j10 | 64;
                }
                if ((j10 & 9) != 0) {
                    j10 |= zIsEmpty4 ? 2097152L : 1048576L;
                }
                i10 = zIsEmpty4 ? 8 : 0;
            } else {
                layout = null;
                str10 = null;
                itemSubtitle2 = null;
                labelBgColor = null;
                str11 = null;
                label = null;
                iconImageUrl = null;
                i10 = 0;
                z10 = false;
            }
            String str13 = item != null ? item.getmTitle() : null;
            zIsEmpty = TextUtils.isEmpty(str13);
            if ((j10 & 9) != 0) {
                j10 |= zIsEmpty ? 10240L : 5120L;
            }
            if ((j10 & 13) != 0) {
                j10 = zIsEmpty ? j10 | 131072 : j10 | 65536;
            }
            if ((j10 & 9) != 0) {
                i11 = zIsEmpty ? 8 : 0;
                j13 = 64;
                str5 = str13;
            } else {
                str5 = str13;
                j13 = 64;
                i11 = 0;
            }
            str = str10;
            str2 = itemSubtitle2;
            j11 = 0;
            str3 = labelBgColor;
            str4 = str11;
            j12 = 13;
        } else {
            j11 = 0;
            j12 = 13;
            j13 = 64;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            layout = null;
            label = null;
            str5 = null;
            iconImageUrl = null;
            i10 = 0;
            i11 = 0;
            z10 = false;
            zIsEmpty = false;
        }
        if ((j10 & 197632) != j11) {
            long j15 = j10 & 1024;
            if (j15 != j11) {
                if (item != null) {
                    layout = item.getLayout();
                }
                z11 = layout == null;
                if (j15 != j11) {
                    j10 = z11 ? j10 | 524288 : j10 | 262144;
                }
            } else {
                z11 = false;
            }
            if ((j10 & 196608) != j11) {
                itemSubtitle = item != null ? item.getItemSubtitle() : null;
                zIsEmpty2 = TextUtils.isEmpty(itemSubtitle);
                if ((j10 & 131072) != j11) {
                    j10 |= zIsEmpty2 ? 32L : 16L;
                }
                if ((j10 & 65536) != j11) {
                    j10 = zIsEmpty2 ? j10 | 32768 : j10 | 16384;
                }
            } else {
                itemSubtitle = null;
                zIsEmpty2 = false;
            }
        } else {
            itemSubtitle = null;
            z11 = false;
            zIsEmpty2 = false;
        }
        boolean zIsEmpty5 = (j10 & j13) != j11 ? TextUtils.isEmpty(label) : false;
        long j16 = j10 & 9;
        if (j16 != j11) {
            if (z10) {
                zIsEmpty5 = true;
            }
            if (j16 != j11) {
                j10 |= zIsEmpty5 ? 8388608L : 4194304L;
            }
            i12 = zIsEmpty5 ? 8 : 0;
        } else {
            i12 = 0;
        }
        if ((j10 & 262144) != j11) {
            if (layout != null) {
                str4 = layout.getmLabel();
            }
            zIsEmpty3 = TextUtils.isEmpty(str4);
        } else {
            zIsEmpty3 = false;
        }
        if ((131072 & j10) != j11) {
            str6 = zIsEmpty2 ? "Resume Booking" : itemSubtitle;
        } else {
            str6 = null;
        }
        long j17 = j10 & 16384;
        if (j17 != j11) {
            str7 = " " + itemSubtitle;
        } else {
            str7 = null;
        }
        if ((j10 & 49152) != j11) {
            if (item != 0) {
                str5 = item.getmTitle();
            }
            str9 = str5;
            if (j17 != j11) {
                str8 = "Resume Booking " + (str9 != null ? str9.concat(str7) : null);
            } else {
                str8 = null;
            }
        } else {
            str8 = null;
            str9 = str5;
        }
        if ((j10 & 65536) == j11) {
            str8 = null;
        } else if (zIsEmpty2) {
            str8 = str9;
        }
        long j18 = j10 & 1024;
        if (j18 == j11) {
            i13 = 0;
        } else {
            boolean z12 = z11 ? true : zIsEmpty3;
            if (j18 != j11) {
                j10 |= z12 ? 512L : 256L;
            }
            if (z12) {
                i13 = 8;
            } else {
                i13 = 0;
            }
        }
        long j19 = j10 & 9;
        if (j19 != j11) {
            i14 = zIsEmpty ? 8 : i13;
        } else {
            i14 = 0;
        }
        long j20 = j10 & j12;
        if (j20 != j11) {
            str12 = zIsEmpty ? str6 : str8;
        }
        String str14 = str12;
        if (j19 != j11) {
            ClickableRVChildViewHolder.setImageUrl(this.ivSearch, iconImageUrl, 0, false, false, 0, null, false, null, false);
            String str15 = label;
            cozkde5.XbU7b.osx7Pl0E(this.searchTv, str15);
            this.searchTv.setVisibility(i12);
            cozkde5.XbU7b.osx7Pl0E(this.tvInfo, str2);
            this.tvInfo.setVisibility(i10);
            this.tvResume.setVisibility(i14);
            cozkde5.XbU7b.osx7Pl0E(this.tvResume, str4);
            CommonColorBindings.setColorbg(this.tvResume, str3);
            cozkde5.XbU7b.osx7Pl0E(this.tvSd, str9);
            this.tvSd.setVisibility(i11);
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.mboundView0.setContentDescription(str);
                this.newClickableView.setContentDescription(str15);
            }
        }
        if (j20 == j11 || VI3TfJlk.getBuildSdkInt() < 4) {
            return;
        }
        this.srpClickableView.setContentDescription(str14);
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

    @Override // net.one97.storefront.databinding.LytTravelWidgetItemSdBinding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
    }

    @Override // net.one97.storefront.databinding.LytTravelWidgetItemSdBinding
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
        setHandler((ClickableRVChildViewHolder) obj);
        return true;
    }

    private LytTravelWidgetItemSdBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (View) objArr[9], (Guideline) objArr[8], (SFBaseImageView) objArr[6], (View) objArr[2], (TextView) objArr[7], (View) objArr[1], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.ivSearch.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.newClickableView.setTag(null);
        this.searchTv.setTag(null);
        this.srpClickableView.setTag(null);
        this.tvInfo.setTag(null);
        this.tvResume.setTag(null);
        this.tvSd.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
