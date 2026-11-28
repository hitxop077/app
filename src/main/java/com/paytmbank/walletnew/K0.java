package com.paytmbank.walletnew;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.navigation.internal.BX.meAnPBps;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.walletnew.utilitycommon.CustomAmountTextInputEditText;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class K0 extends J0 {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f2577D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final SparseIntArray f2578E;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public long f2579C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f2578E = sparseIntArray;
        sparseIntArray.put(IN53Wicu.label_am, 2);
        sparseIntArray.put(IN53Wicu.option_container, 3);
        sparseIntArray.put(IN53Wicu.choose_option, 4);
        sparseIntArray.put(IN53Wicu.info, 5);
        sparseIntArray.put(IN53Wicu.offer_container, 6);
        sparseIntArray.put(IN53Wicu.img_offer_icon, 7);
        sparseIntArray.put(IN53Wicu.tv_bank_addmoney, 8);
        sparseIntArray.put(IN53Wicu.amount_and_promo_container, 9);
        sparseIntArray.put(IN53Wicu.promo_layout, 10);
        sparseIntArray.put(IN53Wicu.tv_applied_coupon_text, 11);
        sparseIntArray.put(IN53Wicu.remove_coupon, 12);
        sparseIntArray.put(IN53Wicu.offer_details_text, 13);
        sparseIntArray.put(IN53Wicu.apply_promo_text, 14);
        sparseIntArray.put(IN53Wicu.rs_tv, 15);
        sparseIntArray.put(IN53Wicu.amw_amount_input_et, 16);
        sparseIntArray.put(IN53Wicu.promo_apply_message, 17);
        sparseIntArray.put(IN53Wicu.suggestive_money_add_view_scroller, 18);
        sparseIntArray.put(IN53Wicu.suggestive_money_add_view, 19);
        sparseIntArray.put(IN53Wicu.subscribed_view, 20);
        sparseIntArray.put(IN53Wicu.proceed_cl, 21);
        sparseIntArray.put(IN53Wicu.empty_view, 22);
        sparseIntArray.put(IN53Wicu.proceed, 23);
        sparseIntArray.put(IN53Wicu.loader_container, 24);
        sparseIntArray.put(IN53Wicu.view_loader, 25);
        sparseIntArray.put(IN53Wicu.add_money_shadow_overlay, 26);
    }

    public K0(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 27, f2577D, f2578E));
    }

    @Override // com.paytmbank.walletnew.J0
    public void a(x0 x0Var) {
        this.f2489B = x0Var;
        synchronized (this) {
            this.f2579C |= 2;
        }
        notifyPropertyChanged(W6mYC.eLbhX59K);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.f2579C;
            this.f2579C = 0L;
        }
        x0 x0Var = this.f2489B;
        long j11 = j10 & 7;
        String str = null;
        int i10 = 0;
        if (j11 != 0) {
            androidx.databinding.JQAVH jqavhAdXMZ = x0Var != null ? x0Var.adXMZ() : null;
            updateRegistration(0, jqavhAdXMZ);
            str = jqavhAdXMZ != null ? (String) jqavhAdXMZ.get() : null;
            boolean zEquals = str != null ? str.equals(meAnPBps.FvWp) : false;
            if (j11 != 0) {
                j10 |= zEquals ? 16L : 8L;
            }
            if (zEquals) {
                i10 = 8;
            }
        }
        if ((j10 & 7) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.f2513x, str);
            this.f2513x.setVisibility(i10);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f2579C != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f2579C = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return a((androidx.databinding.JQAVH) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (W6mYC.eLbhX59K != i10) {
            return false;
        }
        a((x0) obj);
        return true;
    }

    public K0(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (View) objArr[26], (ConstraintLayout) objArr[9], (CustomAmountTextInputEditText) objArr[16], (TextView) objArr[14], (TextView) objArr[4], (Guideline) objArr[22], (ImageView) objArr[7], (TextView) objArr[5], (TextView) objArr[2], (RelativeLayout) objArr[24], (RelativeLayout) objArr[6], (TextView) objArr[13], (LinearLayout) objArr[3], (TextView) objArr[23], (ConstraintLayout) objArr[21], (TextView) objArr[17], (ConstraintLayout) objArr[10], (ImageView) objArr[12], (TextView) objArr[15], (TextView) objArr[20], (LinearLayout) objArr[19], (HorizontalScrollView) objArr[18], (TextView) objArr[1], (TextView) objArr[11], (TextView) objArr[8], (LottieAnimationView) objArr[25]);
        this.f2579C = -1L;
        this.f2490a.setTag(null);
        this.f2513x.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(androidx.databinding.JQAVH jqavh, int i10) {
        if (i10 != W6mYC.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.f2579C |= 1;
        }
        return true;
    }
}
