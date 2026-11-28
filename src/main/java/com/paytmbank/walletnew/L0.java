package com.paytmbank.walletnew;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class L0 extends androidx.databinding.VI3TfJlk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Barrier f2609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f2610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TabLayout f2611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f2612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ViewFlipper f2613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ViewPager2 f2614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f2615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f2616h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ConstraintLayout f2617i;

    public L0(Object obj, View view, int i10, Barrier barrier, View view2, TabLayout tabLayout, LinearLayout linearLayout, ViewFlipper viewFlipper, ViewPager2 viewPager2, TextView textView, TextView textView2, ConstraintLayout constraintLayout) {
        super(obj, view, i10);
        this.f2609a = barrier;
        this.f2610b = view2;
        this.f2611c = tabLayout;
        this.f2612d = linearLayout;
        this.f2613e = viewFlipper;
        this.f2614f = viewPager2;
        this.f2615g = textView;
        this.f2616h = textView2;
        this.f2617i = constraintLayout;
    }

    public static L0 a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return a(layoutInflater, viewGroup, z10, null);
    }

    public static L0 a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (L0) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, UpCEL.am_item_wallet_transit_card, viewGroup, z10, obj);
    }
}
