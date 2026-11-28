package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.component.customviews.SFNotificationPopup;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SfNotificationPopupBindingImpl extends SfNotificationPopupBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback47;
    private final View.OnClickListener mCallback48;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.guideline_top, 6);
        sparseIntArray.put(R.id.guideline_bottom, 7);
        sparseIntArray.put(R.id.guideline_start, 8);
        sparseIntArray.put(R.id.guideline_end, 9);
    }

    public SfNotificationPopupBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 10, sIncludes, sViewsWithIds));
    }

    private boolean onChangeItem(Item item, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 == BR.mTitle) {
            synchronized (this) {
                this.mDirtyFlags |= 4;
            }
            return true;
        }
        if (i10 != BR.itemSubtitle) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        SFNotificationPopup sFNotificationPopup;
        if (i10 != 1) {
            if (i10 == 2 && (sFNotificationPopup = this.mClickhandler) != null) {
                sFNotificationPopup.dismissWidget();
                return;
            }
            return;
        }
        Item item = this.mItem;
        SFNotificationPopup sFNotificationPopup2 = this.mClickhandler;
        if (sFNotificationPopup2 != null) {
            sFNotificationPopup2.handleDeeplink(item);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String str;
        String str2;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        String str3 = null;
        if ((29 & j10) != 0) {
            String str4 = ((j10 & 17) == 0 || item == null) ? null : item.getmImageUrl();
            String itemSubtitle = ((j10 & 25) == 0 || item == null) ? null : item.getItemSubtitle();
            if ((j10 & 21) != 0 && item != null) {
                str3 = item.getmTitle();
            }
            str2 = str4;
            str = str3;
            str3 = itemSubtitle;
        } else {
            str = null;
            str2 = null;
        }
        if ((16 & j10) != 0) {
            this.grpLayout.setOnClickListener(this.mCallback47);
            this.imgDismiss.setOnClickListener(this.mCallback48);
        }
        if ((17 & j10) != 0) {
            ClickableRVChildViewHolder.setImageUrl(this.viewImg, str2, 0, false, false, 0, null, false, null, false);
        }
        if ((25 & j10) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.viewSubtitle, str3);
        }
        if ((j10 & 21) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.viewTitle, str);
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
        return onChangeItem((Item) obj, i11);
    }

    @Override // net.one97.storefront.databinding.SfNotificationPopupBinding
    public void setClickhandler(SFNotificationPopup sFNotificationPopup) {
        this.mClickhandler = sFNotificationPopup;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.clickhandler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.SfNotificationPopupBinding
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
        if (BR.clickhandler != i10) {
            return false;
        }
        setClickhandler((SFNotificationPopup) obj);
        return true;
    }

    private SfNotificationPopupBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (Group) objArr[1], (Guideline) objArr[7], (Guideline) objArr[9], (Guideline) objArr[8], (Guideline) objArr[6], (SFBaseImageView) objArr[5], (SFBaseImageView) objArr[4], (TextView) objArr[3], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.grpLayout.setTag(null);
        this.imgDismiss.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.viewImg.setTag(null);
        this.viewSubtitle.setTag(null);
        this.viewTitle.setTag(null);
        setRootTag(view);
        this.mCallback47 = new OnClickListener(this, 1);
        this.mCallback48 = new OnClickListener(this, 2);
        invalidateAll();
    }
}
