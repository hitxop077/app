package com.paytmbank.walletnew;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.walletnew.walletwrapper.WalletRoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class y9 extends x9 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f3789x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final SparseIntArray f3790y;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f3791w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f3790y = sparseIntArray;
        sparseIntArray.put(IN53Wicu.wallet_loader, 1);
        sparseIntArray.put(IN53Wicu.card_container, 2);
        sparseIntArray.put(IN53Wicu.newCardContainer, 3);
        sparseIntArray.put(IN53Wicu.tv_enter_card_number, 4);
        sparseIntArray.put(IN53Wicu.etCardNumber, 5);
        sparseIntArray.put(IN53Wicu.iv_card_logo, 6);
        sparseIntArray.put(IN53Wicu.iv_cross, 7);
        sparseIntArray.put(IN53Wicu.tvExipary, 8);
        sparseIntArray.put(IN53Wicu.et_expiry_validity, 9);
        sparseIntArray.put(IN53Wicu.cvvLayout, 10);
        sparseIntArray.put(IN53Wicu.tvCvv, 11);
        sparseIntArray.put(IN53Wicu.tv_cvv_help, 12);
        sparseIntArray.put(IN53Wicu.etCvv, 13);
        sparseIntArray.put(IN53Wicu.lowSuccessRateTv, 14);
        sparseIntArray.put(IN53Wicu.two_mode_auth_layout, 15);
        sparseIntArray.put(IN53Wicu.rb_atm_pin, 16);
        sparseIntArray.put(IN53Wicu.rb_otp, 17);
        sparseIntArray.put(IN53Wicu.saveCardForFutureCB, 18);
        sparseIntArray.put(IN53Wicu.btnProceed, 19);
        sparseIntArray.put(IN53Wicu.newCardAddBtn, 20);
        sparseIntArray.put(IN53Wicu.tvPayWithNewDebitCard, 21);
    }

    public y9(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 22, f3789x, f3790y));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.f3791w = 0L;
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f3791w != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f3791w = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        return true;
    }

    public y9(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (LinearLayout) objArr[19], (LinearLayout) objArr[2], (LinearLayout) objArr[10], (EditText) objArr[5], (EditText) objArr[13], (EditText) objArr[9], (ImageView) objArr[6], (ImageView) objArr[7], (WalletRoboTextView) objArr[14], (LinearLayout) objArr[20], (LinearLayout) objArr[3], (RadioButton) objArr[16], (RadioButton) objArr[17], (CheckBox) objArr[18], (LinearLayout) objArr[0], (WalletRoboTextView) objArr[11], (WalletRoboTextView) objArr[12], (WalletRoboTextView) objArr[4], (WalletRoboTextView) objArr[8], (WalletRoboTextView) objArr[21], (RadioGroup) objArr[15], (LottieAnimationView) objArr[1]);
        this.f3791w = -1L;
        this.f3781o.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
