package com.paytmbank.walletnew;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class M0 extends L0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f2689k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final SparseIntArray f2690l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f2691j;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f2690l = sparseIntArray;
        sparseIntArray.put(IN53Wicu.wallet_transit_card_container, 1);
        sparseIntArray.put(IN53Wicu.wallet_cards_title_tv, 2);
        sparseIntArray.put(IN53Wicu.wallet_manage_card_tv, 3);
        sparseIntArray.put(IN53Wicu.wallet_cards_pager, 4);
        sparseIntArray.put(IN53Wicu.tab_layout_container, 5);
        sparseIntArray.put(IN53Wicu.tab_layout, 6);
        sparseIntArray.put(IN53Wicu.proceed_btn_bar, 7);
        sparseIntArray.put(IN53Wicu.shadow_overlay_one, 8);
    }

    public M0(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 9, f2689k, f2690l));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        synchronized (this) {
            this.f2691j = 0L;
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f2691j != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f2691j = 1L;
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

    public M0(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (Barrier) objArr[7], (View) objArr[8], (TabLayout) objArr[6], (LinearLayout) objArr[5], (ViewFlipper) objArr[0], (ViewPager2) objArr[4], (TextView) objArr[2], (TextView) objArr[3], (ConstraintLayout) objArr[1]);
        this.f2691j = -1L;
        this.f2613e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
