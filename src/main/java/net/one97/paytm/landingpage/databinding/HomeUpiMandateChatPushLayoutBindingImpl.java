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
import java.util.List;
import net.one97.paytm.homepage.fragment.HomeUpiMendateActivity;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.modal.reco.DismissRecoAction;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import p229he.W7Cnq5;
import p290je.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class HomeUpiMandateChatPushLayoutBindingImpl extends HomeUpiMandateChatPushLayoutBinding implements MY3jR.InterfaceC1475MY3jR {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback22;
    private final View.OnClickListener mCallback23;
    private final View.OnClickListener mCallback24;
    private final View.OnClickListener mCallback25;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(W7Cnq5.popUpActivityLayout, 9);
        sparseIntArray.put(W7Cnq5.iconIv, 10);
        sparseIntArray.put(W7Cnq5.iconTv, 11);
        sparseIntArray.put(W7Cnq5.action_button_container, 12);
    }

    public HomeUpiMandateChatPushLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 13, sIncludes, sViewsWithIds));
    }

    private boolean onChangeItem(Item item, int i10) {
        if (i10 != p229he.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // p290je.MY3jR.InterfaceC1475MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        List<DismissRecoAction> dismissActions;
        HomeUpiMendateActivity homeUpiMendateActivity;
        if (i10 == 1) {
            HomeUpiMendateActivity homeUpiMendateActivity2 = this.mActivity;
            if (homeUpiMendateActivity2 != null) {
                homeUpiMendateActivity2.sKXAQ1t();
                return;
            }
            return;
        }
        if (i10 == 2) {
            Item item = this.mItem;
            HomeUpiMendateActivity homeUpiMendateActivity3 = this.mActivity;
            if (item == null || (dismissActions = item.getDismissActions()) == null || dismissActions.isEmpty() || homeUpiMendateActivity3 == null) {
                return;
            }
            homeUpiMendateActivity3.ut8kMkOs((DismissRecoAction) VI3TfJlk.getFromList(dismissActions, 0));
            return;
        }
        if (i10 != 3) {
            if (i10 == 4 && (homeUpiMendateActivity = this.mActivity) != null) {
                homeUpiMendateActivity.jbJcSKo();
                return;
            }
            return;
        }
        Item item2 = this.mItem;
        HomeUpiMendateActivity homeUpiMendateActivity4 = this.mActivity;
        if (homeUpiMendateActivity4 != null) {
            homeUpiMendateActivity4.bHQIPFRl(Boolean.TRUE, item2);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        int i10;
        int i11;
        int i12;
        boolean z10;
        boolean z11;
        boolean z12;
        long j11;
        long j12;
        long j13;
        String strCVesuPTl;
        String str;
        String str2;
        List<DismissRecoAction> dismissActions;
        String str3;
        ItemCTA cta;
        int i13;
        int i14;
        int i15;
        boolean z13;
        boolean z14;
        String label;
        int i16;
        String str4;
        String label2;
        String str5;
        int i17;
        int i18;
        int i19;
        String str6;
        String str7;
        String strAYNvW;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        HomeUpiMendateActivity homeUpiMendateActivity = this.mActivity;
        String str8 = null;
        boolean z15 = false;
        if ((j10 & 7) != 0) {
            long j14 = j10 & 5;
            if (j14 != 0) {
                if (item != null) {
                    dismissActions = item.getDismissActions();
                    cta = item.getCta();
                    str6 = item.getmName();
                    str7 = item.getmTitle();
                } else {
                    dismissActions = null;
                    cta = null;
                    str6 = null;
                    str7 = null;
                }
                z10 = dismissActions != null;
                z11 = cta == null;
                z12 = cta != null;
                boolean zIsEmpty = StringUtils.isEmpty(str6);
                boolean zIsEmpty2 = StringUtils.isEmpty(str7);
                if (j14 != 0) {
                    j10 = z10 ? j10 | 1024 : j10 | 512;
                }
                if ((j10 & 5) != 0) {
                    j10 = z11 ? j10 | 16777216 : j10 | 8388608;
                }
                if ((j10 & 5) != 0) {
                    j10 |= z12 ? 1048576L : 524288L;
                }
                if ((j10 & 5) != 0) {
                    j10 |= zIsEmpty ? 67108864L : 33554432L;
                }
                if ((j10 & 5) != 0) {
                    j10 |= zIsEmpty2 ? 64L : 32L;
                }
                i19 = zIsEmpty ? 2 : 1;
                i10 = zIsEmpty2 ? 2 : 1;
                if ((j10 & 5) != 0) {
                    j10 |= !zIsEmpty ? 4096L : 2048L;
                }
                if ((j10 & 5) != 0) {
                    j10 |= !zIsEmpty2 ? 262144L : 131072L;
                }
                i17 = !zIsEmpty ? 0 : 8;
                i18 = !zIsEmpty2 ? 0 : 8;
            } else {
                i10 = 0;
                z10 = false;
                z11 = false;
                z12 = false;
                i17 = 0;
                i18 = 0;
                i19 = 0;
                dismissActions = null;
                cta = null;
                str6 = null;
                str7 = null;
            }
            if (homeUpiMendateActivity != null) {
                strAYNvW = homeUpiMendateActivity.aYNvW(item);
                strCVesuPTl = homeUpiMendateActivity.cVesuPTl(item);
            } else {
                strCVesuPTl = null;
                strAYNvW = null;
            }
            boolean zIsEmpty3 = TextUtils.isEmpty(strAYNvW);
            boolean zIsEmpty4 = TextUtils.isEmpty(strCVesuPTl);
            if ((j10 & 7) != 0) {
                j10 |= !zIsEmpty3 ? 4194304L : 2097152L;
            }
            if ((j10 & 7) != 0) {
                j10 |= !zIsEmpty4 ? 16L : 8L;
            }
            i11 = !zIsEmpty3 ? 0 : 8;
            i12 = !zIsEmpty4 ? 0 : 8;
            str = str6;
            str2 = str7;
            j11 = 7;
            i13 = i17;
            i14 = i18;
            j12 = 8388608;
            i15 = i19;
            str3 = strAYNvW;
            j13 = 1024;
        } else {
            i10 = 0;
            i11 = 0;
            i12 = 0;
            z10 = false;
            z11 = false;
            z12 = false;
            j11 = 7;
            j12 = 8388608;
            j13 = 1024;
            strCVesuPTl = null;
            str = null;
            str2 = null;
            dismissActions = null;
            str3 = null;
            cta = null;
            i13 = 0;
            i14 = 0;
            i15 = 0;
        }
        if ((j10 & j13) != 0) {
            if (item != null) {
                dismissActions = item.getDismissActions();
            }
            z13 = !(dismissActions != null ? dismissActions.isEmpty() : false);
        } else {
            z13 = false;
        }
        if ((j10 & 9437184) != 0) {
            label = cta != null ? cta.getLabel() : null;
            z14 = (j10 & j12) != 0 && label == null;
        } else {
            z14 = false;
            label = null;
        }
        long j15 = j10 & 5;
        if (j15 != 0) {
            if (!z10) {
                z13 = false;
            }
            if (!z12) {
                label = "";
            }
            if (z11) {
                z14 = true;
            }
            if (j15 != 0) {
                j10 = z13 ? j10 | 268435712 : j10 | 134217856;
            }
            if ((j10 & 5) != 0) {
                j10 |= z14 ? 65536L : 32768L;
            }
            str4 = label;
            i16 = z14 ? 8 : 0;
        } else {
            z13 = false;
            i16 = 0;
            str4 = null;
        }
        if ((j10 & 268435712) != 0) {
            if (item != null) {
                dismissActions = item.getDismissActions();
            }
            DismissRecoAction dismissRecoAction = dismissActions != null ? (DismissRecoAction) VI3TfJlk.getFromList(dismissActions, 0) : null;
            label2 = dismissRecoAction != null ? dismissRecoAction.getLabel() : null;
            long j16 = j10 & 268435456;
            if (j16 != 0) {
                boolean z16 = label2 == null;
                if (j16 != 0) {
                    j10 |= z16 ? 16384L : 8192L;
                }
                z15 = z16;
            }
        } else {
            label2 = null;
        }
        long j17 = j10 & 5;
        if (j17 != 0) {
            str5 = z13 ? label2 : "";
        } else {
            str5 = null;
        }
        if ((j10 & 268435456) == 0) {
            label2 = null;
        } else if (z15) {
            label2 = "";
        }
        if (j17 != 0) {
            str8 = z13 ? label2 : "";
        }
        String str9 = str8;
        if ((j10 & 4) != 0) {
            this.dummyScanView.setOnClickListener(this.mCallback25);
            this.markPaid.setOnClickListener(this.mCallback23);
            this.popupCardClose.setOnClickListener(this.mCallback24);
            this.upiPopupActivityContainer.setOnClickListener(this.mCallback22);
        }
        if (j17 != 0) {
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.markPaid.setContentDescription(str9);
            }
            cozkde5.XbU7b.osx7Pl0E(this.markPaid, str5);
            cozkde5.XbU7b.osx7Pl0E(this.receivedPaymentButton, str4);
            this.receivedPaymentButton.setVisibility(i16);
            this.titleTv.setMaxLines(i10);
            cozkde5.XbU7b.osx7Pl0E(this.titleTv, str);
            this.titleTv.setVisibility(i13);
            this.titleTv2.setMaxLines(i15);
            cozkde5.XbU7b.osx7Pl0E(this.titleTv2, str2);
            this.titleTv2.setVisibility(i14);
        }
        if ((j10 & j11) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.nameTv, str3);
            this.nameTv.setVisibility(i11);
            cozkde5.XbU7b.osx7Pl0E(this.subtitleTv, strCVesuPTl);
            this.subtitleTv.setVisibility(i12);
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

    @Override // net.one97.paytm.landingpage.databinding.HomeUpiMandateChatPushLayoutBinding
    public void setActivity(HomeUpiMendateActivity homeUpiMendateActivity) {
        this.mActivity = homeUpiMendateActivity;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(p229he.MY3jR.aXYSYCVY);
        super.requestRebind();
    }

    @Override // net.one97.paytm.landingpage.databinding.HomeUpiMandateChatPushLayoutBinding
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
        if (p229he.MY3jR.aXYSYCVY != i10) {
            return false;
        }
        setActivity((HomeUpiMendateActivity) obj);
        return true;
    }

    private HomeUpiMandateChatPushLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[12], (View) objArr[8], (ImageView) objArr[10], (TextView) objArr[11], (TextView) objArr[5], (TextView) objArr[4], (ConstraintLayout) objArr[9], (ImageView) objArr[7], (TextView) objArr[6], (TextView) objArr[3], (TextView) objArr[1], (TextView) objArr[2], (LinearLayout) objArr[0]);
        this.mDirtyFlags = -1L;
        this.dummyScanView.setTag(null);
        this.markPaid.setTag(null);
        this.nameTv.setTag(null);
        this.popupCardClose.setTag(null);
        this.receivedPaymentButton.setTag(null);
        this.subtitleTv.setTag(null);
        this.titleTv.setTag(null);
        this.titleTv2.setTag(null);
        this.upiPopupActivityContainer.setTag(null);
        setRootTag(view);
        this.mCallback23 = new MY3jR(this, 2);
        this.mCallback24 = new MY3jR(this, 3);
        this.mCallback25 = new MY3jR(this, 4);
        this.mCallback22 = new MY3jR(this, 1);
        invalidateAll();
    }
}
