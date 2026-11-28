package net.one97.paytm.landingpage.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.homepage.fragment.HomeUpiMendateActivity;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import p229he.W7Cnq5;
import p290je.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class HomeUpiMandateCollectLayoutBindingImpl extends HomeUpiMandateCollectLayoutBinding implements MY3jR.InterfaceC1475MY3jR {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback5;
    private final View.OnClickListener mCallback6;
    private final View.OnClickListener mCallback7;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(W7Cnq5.popUpActivityLayout, 8);
        sparseIntArray.put(W7Cnq5.iconIv, 9);
        sparseIntArray.put(W7Cnq5.iconTv, 10);
        sparseIntArray.put(W7Cnq5.name_tv, 11);
        sparseIntArray.put(W7Cnq5.invisible_tv, 12);
        sparseIntArray.put(W7Cnq5.know_more_btn, 13);
        sparseIntArray.put(W7Cnq5.upi_id_view, 14);
        sparseIntArray.put(W7Cnq5.merged_text__divider_view, 15);
        sparseIntArray.put(W7Cnq5.payment_button_view, 16);
        sparseIntArray.put(W7Cnq5.action_button_container, 17);
        sparseIntArray.put(W7Cnq5.button_loader, 18);
        sparseIntArray.put(W7Cnq5.popupCardClose, 19);
        sparseIntArray.put(W7Cnq5.bottomPaddingView, 20);
    }

    public HomeUpiMandateCollectLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 21, sIncludes, sViewsWithIds));
    }

    private boolean onChangeItem(Item item, int i10) {
        if (i10 == p229he.MY3jR.eszJ2B0a) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 == p229he.MY3jR.q1ORKN) {
            synchronized (this) {
                this.mDirtyFlags |= 8;
            }
            return true;
        }
        if (i10 != p229he.MY3jR.uTIfLNK0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    @Override // p290je.MY3jR.InterfaceC1475MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        if (i10 == 1) {
            Item item = this.mItem;
            Boolean bool = this.mFirst;
            HomeUpiMendateActivity homeUpiMendateActivity = this.mActivity;
            if (homeUpiMendateActivity != null) {
                homeUpiMendateActivity.wF4dOnYr(bool.booleanValue(), item);
                return;
            }
            return;
        }
        if (i10 == 2) {
            Item item2 = this.mItem;
            Boolean bool2 = this.mFirst;
            HomeUpiMendateActivity homeUpiMendateActivity2 = this.mActivity;
            if (homeUpiMendateActivity2 != null) {
                homeUpiMendateActivity2.rnrPz2FW(bool2.booleanValue(), item2);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        Item item3 = this.mItem;
        Boolean bool3 = this.mFirst;
        HomeUpiMendateActivity homeUpiMendateActivity3 = this.mActivity;
        if (homeUpiMendateActivity3 != null) {
            homeUpiMendateActivity3.bHQIPFRl(bool3, item3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00eb A[PHI: r2
  0x00eb: PHI (r2v2 long) = (r2v1 long), (r2v5 long) binds: [B:45:0x00d6, B:52:0x00e8] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        long j13;
        int i10;
        boolean z10;
        String longSubtitle;
        String str;
        ItemCTA itemCTA;
        String str2;
        String itemSubtitle;
        String str3;
        int i11;
        String str4;
        String str5;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        Boolean bool = this.mFirst;
        if ((57 & j10) != 0) {
            long j14 = j10 & 33;
            if (j14 != 0) {
                if (item != null) {
                    String str6 = item.getmBrand();
                    ItemCTA cta = item.getCta();
                    str5 = item.getmTitle();
                    str = str6;
                    itemCTA = cta;
                    j11 = 0;
                } else {
                    j11 = 0;
                    str = null;
                    itemCTA = null;
                    str5 = null;
                }
                j12 = 49;
                str2 = str + " Button";
                boolean zIsEmpty = TextUtils.isEmpty(str);
                z10 = itemCTA != null;
                if (j14 != 0) {
                    j10 = z10 ? j10 | 2048 : j10 | 1024;
                }
                if ((j10 & 33) != j11) {
                    j10 |= !zIsEmpty ? 128L : 64L;
                }
                i10 = !zIsEmpty ? 0 : 8;
            } else {
                j11 = 0;
                j12 = 49;
                i10 = 0;
                z10 = false;
                str = null;
                itemCTA = null;
                str2 = null;
                str5 = null;
            }
            itemSubtitle = ((j10 & 41) == j11 || item == null) ? null : item.getItemSubtitle();
            if ((j10 & j12) == j11 || item == null) {
                j13 = 41;
                longSubtitle = null;
            } else {
                longSubtitle = item.getLongSubtitle();
                j13 = 41;
            }
            str3 = str5;
        } else {
            j11 = 0;
            j12 = 49;
            j13 = 41;
            i10 = 0;
            z10 = false;
            longSubtitle = null;
            str = null;
            itemCTA = null;
            str2 = null;
            itemSubtitle = null;
            str3 = null;
        }
        long j15 = j10 & 34;
        if (j15 != j11) {
            boolean zSafeUnbox = VI3TfJlk.safeUnbox(bool);
            if (j15 != j11) {
                j10 |= zSafeUnbox ? 512L : 256L;
            }
            i11 = zSafeUnbox ? 8 : 0;
        }
        String label = ((2048 & j10) == j11 || itemCTA == null) ? null : itemCTA.getLabel();
        long j16 = j10 & 33;
        if (j16 != j11) {
            if (!z10) {
                label = "";
            }
            str4 = label + " Button";
        } else {
            label = null;
            str4 = null;
        }
        if ((j10 & j13) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.bigAmountTv, itemSubtitle);
        }
        if ((32 & j10) != j11) {
            this.dismissButton.setOnClickListener(this.mCallback5);
            this.paymentButton.setOnClickListener(this.mCallback6);
            this.popupCardCloseClickView.setOnClickListener(this.mCallback7);
        }
        if (j16 != j11) {
            this.dismissButton.setVisibility(i10);
            cozkde5.XbU7b.osx7Pl0E(this.dismissButton, str);
            cozkde5.XbU7b.osx7Pl0E(this.paymentButton, label);
            cozkde5.XbU7b.osx7Pl0E(this.titleTv, str3);
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.dismissButton.setContentDescription(str2);
                this.paymentButton.setContentDescription(str4);
            }
        }
        if ((j10 & j12) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.mergedTextView, longSubtitle);
        }
        if ((j10 & 34) != j11) {
            this.newLabel.setVisibility(i11);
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

    @Override // net.one97.paytm.landingpage.databinding.HomeUpiMandateCollectLayoutBinding
    public void setActivity(HomeUpiMendateActivity homeUpiMendateActivity) {
        this.mActivity = homeUpiMendateActivity;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(p229he.MY3jR.aXYSYCVY);
        super.requestRebind();
    }

    @Override // net.one97.paytm.landingpage.databinding.HomeUpiMandateCollectLayoutBinding
    public void setFirst(Boolean bool) {
        this.mFirst = bool;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(p229he.MY3jR.osx7Pl0E);
        super.requestRebind();
    }

    @Override // net.one97.paytm.landingpage.databinding.HomeUpiMandateCollectLayoutBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(p229he.MY3jR.rjljd6i);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (p229he.MY3jR.rjljd6i == i10) {
            setItem((Item) obj);
            return true;
        }
        if (p229he.MY3jR.osx7Pl0E == i10) {
            setFirst((Boolean) obj);
            return true;
        }
        if (p229he.MY3jR.aXYSYCVY != i10) {
            return false;
        }
        setActivity((HomeUpiMendateActivity) obj);
        return true;
    }

    private HomeUpiMandateCollectLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[17], (TextView) objArr[3], (View) objArr[20], (LottieAnimationView) objArr[18], (TextView) objArr[5], (ImageView) objArr[9], (TextView) objArr[10], (TextView) objArr[12], (TextView) objArr[13], (View) objArr[15], (TextView) objArr[4], (TextView) objArr[11], (TextView) objArr[1], (TextView) objArr[6], (View) objArr[16], (ConstraintLayout) objArr[8], (ImageView) objArr[19], (View) objArr[7], (TextView) objArr[2], (View) objArr[14], (LinearLayout) objArr[0]);
        this.mDirtyFlags = -1L;
        this.bigAmountTv.setTag(null);
        this.dismissButton.setTag(null);
        this.mergedTextView.setTag(null);
        this.newLabel.setTag(null);
        this.paymentButton.setTag(null);
        this.popupCardCloseClickView.setTag(null);
        this.titleTv.setTag(null);
        this.upiPopupActivityContainer.setTag(null);
        setRootTag(view);
        this.mCallback6 = new MY3jR(this, 2);
        this.mCallback5 = new MY3jR(this, 1);
        this.mCallback7 = new MY3jR(this, 3);
        invalidateAll();
    }
}
