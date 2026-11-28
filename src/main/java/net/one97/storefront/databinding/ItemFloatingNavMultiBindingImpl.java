package net.one97.storefront.databinding;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.viewholder.FabBaseVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemFloatingNavMultiBindingImpl extends ItemFloatingNavMultiBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback124;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.animationView, 4);
    }

    public ItemFloatingNavMultiBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 5, sIncludes, sViewsWithIds));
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
                this.mDirtyFlags |= 8;
            }
            return true;
        }
        if (i10 != BR.notificationActive) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        FabBaseVH fabBaseVH = this.mHandler;
        Item item = this.mItem;
        Integer num = this.mPosition;
        if (fabBaseVH != null) {
            fabBaseVH.handleDeepLink(view, item, num.intValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0061  */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:35:0x006a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String str;
        String str2;
        int i10;
        int i11;
        Context context;
        CustomAction customAction;
        String str3;
        int i12;
        long j11;
        boolean zIsNotificationActive;
        long j12;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        Integer num = this.mPosition;
        FabBaseVH fabBaseVH = this.mHandler;
        if ((63 & j10) != 0) {
            String str4 = ((j10 & 37) == 0 || item == null) ? null : item.getmImageUrl();
            long j13 = j10 & 41;
            if (j13 != 0) {
                str3 = item != null ? item.getmTitle() : null;
                boolean zIsEmpty = TextUtils.isEmpty(str3);
                if (j13 != 0) {
                    j10 |= !zIsEmpty ? 128L : 64L;
                }
                if (zIsEmpty) {
                    i12 = 4;
                }
                j11 = j10 & 49;
                if (j11 != 0) {
                    if (item != null) {
                        zIsNotificationActive = item.isNotificationActive();
                    } else {
                        zIsNotificationActive = false;
                    }
                    if (j11 != 0) {
                        if (zIsNotificationActive) {
                            j12 = 512;
                        } else {
                            j12 = 256;
                        }
                        j10 |= j12;
                    }
                    i10 = zIsNotificationActive ? 0 : 4;
                    str = str3;
                    str2 = str4;
                    i11 = i12;
                } else {
                    str2 = str4;
                    i10 = 0;
                    i11 = i12;
                    str = str3;
                }
            } else {
                str3 = null;
            }
            i12 = 0;
            j11 = j10 & 49;
            if (j11 != 0) {
                if (item != null) {
                    zIsNotificationActive = item.isNotificationActive();
                } else {
                    zIsNotificationActive = false;
                }
                if (j11 != 0) {
                    if (zIsNotificationActive) {
                        j12 = 512;
                    } else {
                        j12 = 256;
                    }
                    j10 |= j12;
                }
                i10 = zIsNotificationActive ? 0 : 4;
                str = str3;
                str2 = str4;
                i11 = i12;
            } else {
                str2 = str4;
                i10 = 0;
                i11 = i12;
                str = str3;
            }
        } else {
            str = null;
            str2 = null;
            i10 = 0;
            i11 = 0;
        }
        long j14 = j10 & 35;
        int iSafeUnbox = j14 != r4 ? VI3TfJlk.safeUnbox(num) : 0;
        long j15 = 37 & j10;
        if (j15 == r4 || fabBaseVH == null) {
            context = null;
            customAction = null;
        } else {
            CustomAction customAction2 = fabBaseVH.getmCustomAction();
            context = fabBaseVH.getContext();
            customAction = customAction2;
        }
        if ((41 & j10) != r4) {
            this.categoryTitle.setVisibility(i11);
            this.categoryTitle.setText(str);
        }
        if ((j10 & 49) != r4) {
            this.dot.setVisibility(i10);
        }
        if (j15 != r4) {
            ClickableRVChildViewHolder.setImageUrl(this.groupImageView, str2, 0, false, false, 0, context, false, customAction, false);
        }
        if ((j10 & 32) != 0) {
            this.itemParent.setOnClickListener(this.mCallback124);
        }
        if (j14 != r4) {
            CommonAccessibilityBindings.setItemContentDescription(this.itemParent, item, iSafeUnbox, true);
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
        return onChangeItem((Item) obj, i11);
    }

    @Override // net.one97.storefront.databinding.ItemFloatingNavMultiBinding
    public void setHandler(FabBaseVH fabBaseVH) {
        this.mHandler = fabBaseVH;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemFloatingNavMultiBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemFloatingNavMultiBinding
    public void setPosition(Integer num) {
        this.mPosition = num;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.position);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.item == i10) {
            setItem((Item) obj);
            return true;
        }
        if (BR.position == i10) {
            setPosition((Integer) obj);
            return true;
        }
        if (BR.handler != i10) {
            return false;
        }
        setHandler((FabBaseVH) obj);
        return true;
    }

    private ItemFloatingNavMultiBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (SFBaseImageView) objArr[4], (SFRobotoTextView) objArr[2], (View) objArr[3], (SFBaseImageView) objArr[1], (ConstraintLayout) objArr[0]);
        this.mDirtyFlags = -1L;
        this.categoryTitle.setTag(null);
        this.dot.setTag(null);
        this.groupImageView.setTag(null);
        this.itemParent.setTag(null);
        setRootTag(view);
        this.mCallback124 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
