package net.one97.paytm.landingpage.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;
import p229he.MY3jR;
import p229he.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class LeftNaviFooterLayoutBindingImpl extends LeftNaviFooterLayoutBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(W7Cnq5.item_text, 4);
        sparseIntArray.put(W7Cnq5.app_version, 5);
    }

    public LeftNaviFooterLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 6, sIncludes, sViewsWithIds));
    }

    private boolean onChangeItem(Item item, int i10) {
        if (i10 != MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004f A[PHI: r2
  0x004f: PHI (r2v4 long) = (r2v0 long), (r2v10 long) binds: [B:14:0x0038, B:21:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String str;
        String str2;
        int i10;
        int i11;
        String str3;
        String str4;
        ItemCTA cta;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        CustomAction customAction = this.mCustomAction;
        String imageUrl = null;
        int i12 = 0;
        if ((j10 & 7) != 0) {
            if (item != null) {
                str4 = item.getmAltImageUrl();
                cta = item.getCta();
                str3 = item.getmImageUrl();
            } else {
                str3 = null;
                str4 = null;
                cta = null;
            }
            imageUrl = cta != null ? cta.getImageUrl() : null;
            long j11 = j10 & 5;
            if (j11 != 0) {
                boolean zIsEmpty = TextUtils.isEmpty(imageUrl);
                if (j11 != 0) {
                    j10 |= !zIsEmpty ? 256L : 128L;
                }
                if (zIsEmpty) {
                    i11 = 8;
                } else {
                    i11 = 0;
                }
            } else {
                i11 = 0;
            }
            long j12 = j10 & 5;
            if (j12 != 0) {
                boolean zIsEmpty2 = TextUtils.isEmpty(str4);
                boolean zIsEmpty3 = TextUtils.isEmpty(str3);
                if (j12 != 0) {
                    j10 |= !zIsEmpty2 ? 16L : 8L;
                }
                if ((j10 & 5) != 0) {
                    j10 |= !zIsEmpty3 ? 64L : 32L;
                }
                int i13 = !zIsEmpty2 ? 0 : 8;
                str2 = str3;
                str = imageUrl;
                imageUrl = str4;
                i10 = zIsEmpty3 ? 8 : 0;
                i12 = i13;
            } else {
                str2 = str3;
                str = imageUrl;
                imageUrl = str4;
                i10 = 0;
            }
        } else {
            str = null;
            str2 = null;
            i10 = 0;
            i11 = 0;
        }
        if ((5 & j10) != 0) {
            this.ivFooterBottom.setVisibility(i12);
            this.ivFooterMiddle.setVisibility(i11);
            this.ivFooterTop.setVisibility(i10);
        }
        if ((j10 & 7) != 0) {
            ClickableRVChildViewHolder.setImageUrl(this.ivFooterBottom, imageUrl, 0, false, false, 0, null, false, customAction, true);
            ClickableRVChildViewHolder.setImageUrl(this.ivFooterMiddle, str, 0, false, false, 0, null, false, customAction, true);
            ClickableRVChildViewHolder.setImageUrl(this.ivFooterTop, str2, 0, false, false, 0, null, false, customAction, true);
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
        return onChangeItem((Item) obj, i11);
    }

    @Override // net.one97.paytm.landingpage.databinding.LeftNaviFooterLayoutBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(MY3jR.zDWsfFRp);
        super.requestRebind();
    }

    @Override // net.one97.paytm.landingpage.databinding.LeftNaviFooterLayoutBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(MY3jR.rjljd6i);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (MY3jR.rjljd6i == i10) {
            setItem((Item) obj);
            return true;
        }
        if (MY3jR.zDWsfFRp != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    private LeftNaviFooterLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (LinearLayout) objArr[0], (TextView) objArr[5], (TextView) objArr[4], (ImageView) objArr[3], (ImageView) objArr[2], (ImageView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.accFlyoutFooter.setTag(null);
        this.ivFooterBottom.setTag(null);
        this.ivFooterMiddle.setTag(null);
        this.ivFooterTop.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
