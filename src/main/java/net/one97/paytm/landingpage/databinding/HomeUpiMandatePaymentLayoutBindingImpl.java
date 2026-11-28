package net.one97.paytm.landingpage.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.homepage.fragment.HomeUpiMendateActivity;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import p229he.W7Cnq5;
import p290je.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class HomeUpiMandatePaymentLayoutBindingImpl extends HomeUpiMandatePaymentLayoutBinding implements MY3jR.InterfaceC1475MY3jR {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback18;
    private final View.OnClickListener mCallback19;
    private final View.OnClickListener mCallback20;
    private final View.OnClickListener mCallback21;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(W7Cnq5.iconIv, 11);
        sparseIntArray.put(W7Cnq5.iconTv, 12);
        sparseIntArray.put(W7Cnq5.gl_start, 13);
    }

    public HomeUpiMandatePaymentLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 14, sIncludes, sViewsWithIds));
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
        HomeUpiMendateActivity homeUpiMendateActivity;
        if (i10 == 1) {
            HomeUpiMendateActivity homeUpiMendateActivity2 = this.mActivity;
            if (homeUpiMendateActivity2 != null) {
                homeUpiMendateActivity2.dJso1();
                return;
            }
            return;
        }
        if (i10 == 2) {
            HomeUpiMendateActivity homeUpiMendateActivity3 = this.mActivity;
            if (homeUpiMendateActivity3 != null) {
                homeUpiMendateActivity3.rezJjFJo();
                return;
            }
            return;
        }
        if (i10 != 3) {
            if (i10 == 4 && (homeUpiMendateActivity = this.mActivity) != null) {
                homeUpiMendateActivity.jbJcSKo();
                return;
            }
            return;
        }
        Item item = this.mItem;
        HomeUpiMendateActivity homeUpiMendateActivity4 = this.mActivity;
        if (homeUpiMendateActivity4 != null) {
            homeUpiMendateActivity4.ekiPo(item);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        String str;
        String str2;
        String str3;
        String str4;
        int i10;
        String str5;
        int i11;
        int i12;
        int i13;
        String reminderSubTitle;
        String iconImageLabel;
        int i14;
        boolean zIsEmpty;
        boolean z10;
        boolean zIsEmpty2;
        String str6;
        String str7;
        long j13;
        int i15;
        ItemCTA cta;
        String iconImageUrl;
        String altLabel;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        long j14 = j10 & 5;
        if (j14 != 0) {
            if (item != null) {
                reminderSubTitle = item.getReminderSubTitle();
                cta = item.getCta();
                str = item.getmName();
            } else {
                str = null;
                reminderSubTitle = null;
                cta = null;
            }
            boolean zIsEmpty3 = TextUtils.isEmpty(reminderSubTitle);
            zIsEmpty = TextUtils.isEmpty(str);
            if (j14 != 0) {
                j10 |= zIsEmpty3 ? 4096L : 2048L;
            }
            if ((j10 & 5) != 0) {
                j10 |= zIsEmpty ? 1040L : 520L;
            }
            if (cta != null) {
                iconImageUrl = cta.getIconImageUrl();
                altLabel = cta.getAltLabel();
                String altTitle = cta.getAltTitle();
                String title = cta.getTitle();
                iconImageLabel = cta.getIconImageLabel();
                str2 = altTitle;
                str3 = title;
                j11 = 0;
            } else {
                j11 = 0;
                str2 = null;
                str3 = null;
                iconImageUrl = null;
                iconImageLabel = null;
                altLabel = null;
            }
            i14 = zIsEmpty3 ? 8 : 0;
            int i16 = zIsEmpty ? 8 : 0;
            boolean zIsEmpty4 = TextUtils.isEmpty(iconImageUrl);
            j12 = 5;
            str4 = str2 + " Button";
            boolean zIsEmpty5 = TextUtils.isEmpty(str2);
            zIsEmpty2 = TextUtils.isEmpty(str3);
            if ((j10 & 5) != j11) {
                j10 |= zIsEmpty5 ? 65536L : 32768L;
            }
            if ((j10 & 5) != j11) {
                j10 |= zIsEmpty2 ? 262208L : 131104L;
            }
            boolean z11 = !zIsEmpty4;
            i10 = zIsEmpty5 ? 8 : 0;
            int i17 = zIsEmpty2 ? 8 : 0;
            if ((j10 & 5) != j11) {
                j10 |= !zIsEmpty4 ? 16640L : 8320L;
            }
            i11 = i16;
            i12 = !zIsEmpty4 ? 0 : 8;
            z10 = z11;
            i13 = i17;
            str6 = iconImageUrl;
            str5 = altLabel;
        } else {
            j11 = 0;
            j12 = 5;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            i10 = 0;
            str5 = null;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            reminderSubTitle = null;
            iconImageLabel = null;
            i14 = 0;
            zIsEmpty = false;
            z10 = false;
            zIsEmpty2 = false;
            str6 = null;
        }
        long j15 = j10 & j12;
        if (j15 != j11) {
            String str8 = zIsEmpty ? "" : str;
            str7 = (zIsEmpty2 ? "" : str3) + str8;
        } else {
            j10 = j10;
            str7 = null;
        }
        boolean z12 = (j10 & 16384) != j11 ? !TextUtils.isEmpty(str5) : false;
        if (j15 != j11) {
            if (!z10) {
                z12 = false;
            }
            if (j15 != j11) {
                j13 = j10 | (z12 ? 1048576L : 524288L);
            } else {
                j13 = j10;
            }
            i15 = z12 ? 0 : 8;
        } else {
            j13 = j10;
            i15 = 0;
        }
        if ((j13 & 4) != j11) {
            this.dummyScanView.setOnClickListener(this.mCallback21);
            this.moreOptions.setOnClickListener(this.mCallback20);
            this.popupCardClose.setOnClickListener(this.mCallback19);
            this.upiPopupActivityContainer.setOnClickListener(this.mCallback18);
        }
        if ((j13 & j12) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.infoTv, str5);
            this.infoTv.setVisibility(i15);
            this.logoIcon.setVisibility(i12);
            ClickableRVChildViewHolder.setImageUrl(this.logoIcon, str6, 0, false, true, 0, null, false, null, false);
            this.moreOptions.setVisibility(i10);
            cozkde5.XbU7b.osx7Pl0E(this.nameTv, str);
            this.nameTv.setVisibility(i11);
            cozkde5.XbU7b.osx7Pl0E(this.receivedPaymentButton, str2);
            this.receivedPaymentButton.setVisibility(i10);
            cozkde5.XbU7b.osx7Pl0E(this.subTitleTv, reminderSubTitle);
            this.subTitleTv.setVisibility(i14);
            cozkde5.XbU7b.osx7Pl0E(this.titleTv, str3);
            this.titleTv.setVisibility(i13);
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.logoIcon.setContentDescription(iconImageLabel);
                this.popUpActivityLayout.setContentDescription(str7);
                this.receivedPaymentButton.setContentDescription(str4);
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

    @Override // net.one97.paytm.landingpage.databinding.HomeUpiMandatePaymentLayoutBinding
    public void setActivity(HomeUpiMendateActivity homeUpiMendateActivity) {
        this.mActivity = homeUpiMendateActivity;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(p229he.MY3jR.aXYSYCVY);
        super.requestRebind();
    }

    @Override // net.one97.paytm.landingpage.databinding.HomeUpiMandatePaymentLayoutBinding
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

    private HomeUpiMandatePaymentLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (View) objArr[10], (Guideline) objArr[13], (ImageView) objArr[11], (TextView) objArr[12], (TextView) objArr[5], (ImageView) objArr[6], (ImageView) objArr[9], (TextView) objArr[3], (ConstraintLayout) objArr[1], (ImageView) objArr[8], (TextView) objArr[7], (TextView) objArr[4], (TextView) objArr[2], (LinearLayout) objArr[0]);
        this.mDirtyFlags = -1L;
        this.dummyScanView.setTag(null);
        this.infoTv.setTag(null);
        this.logoIcon.setTag(null);
        this.moreOptions.setTag(null);
        this.nameTv.setTag(null);
        this.popUpActivityLayout.setTag(null);
        this.popupCardClose.setTag(null);
        this.receivedPaymentButton.setTag(null);
        this.subTitleTv.setTag(null);
        this.titleTv.setTag(null);
        this.upiPopupActivityContainer.setTag(null);
        setRootTag(view);
        this.mCallback19 = new MY3jR(this, 2);
        this.mCallback21 = new MY3jR(this, 4);
        this.mCallback20 = new MY3jR(this, 3);
        this.mCallback18 = new MY3jR(this, 1);
        invalidateAll();
    }
}
