package com.paytmbank.walletnew;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import com.paytmbank.walletnew.utilitycommon.ShimmerFrameLayout;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class TcuEr extends RecyclerView.GMtmhHQ {
    public final UHllT gmzPK;
    public final L0 njNibPNp;
    public final x0 vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ViewPager2.HicDZW {
        public final /* synthetic */ TcuEr aXYSYCVY;
        public final /* synthetic */ List eszJ2B0a;

        public MY3jR(List list, TcuEr tcuEr) {
            this.eszJ2B0a = list;
            this.aXYSYCVY = tcuEr;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
        public void onPageSelected(int i10) {
            String status;
            super.onPageSelected(i10);
            AMWalletCardDetails vdc = ((AMWalletCard) this.eszJ2B0a.get(i10)).getVdc();
            if ((vdc == null || (status = vdc.getStatus()) == null) ? false : status.equals("ISSUED")) {
                this.aXYSYCVY.njNibPNp.f2616h.setVisibility(0);
            } else {
                this.aXYSYCVY.njNibPNp.f2616h.setVisibility(8);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TcuEr(L0 binding, x0 x0Var, UHllT listener) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = binding;
        this.vo5p9AUA = x0Var;
        this.gmzPK = listener;
    }

    public static final void bsO5Vo(TabLayout.W7Cnq5 w7Cnq5, int i10) {
        Intrinsics.checkNotNullParameter(w7Cnq5, "<unused var>");
    }

    public static final void sMxPLer(TcuEr tcuEr, View view) {
        tcuEr.gmzPK.e(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM("amWalletCardManageDeeplink", "paytmmp://payment_bank?featuretype=prepaid_card&userType=old"));
        UHllT.MY3jR.eszJ2B0a(tcuEr.gmzPK, "custom_event", GAConstants.CARD_MANAGE_CLICKED, CollectionsKt.arrayListOf("Manage"), null, 8, null);
    }

    public final void c1pvtY(Object transitCardItem, boolean z10) {
        Intrinsics.checkNotNullParameter(transitCardItem, "transitCardItem");
        if (transitCardItem instanceof WalletTransitCardItem) {
            WalletTransitCardItem walletTransitCardItem = (WalletTransitCardItem) transitCardItem;
            if (walletTransitCardItem.getShowShimmerLoader()) {
                mK94T(true);
            } else {
                mK94T(false);
                eImdmIyv(walletTransitCardItem.getCardImageURL(), walletTransitCardItem.getWalletCards());
            }
            if (z10) {
                this.njNibPNp.f2610b.setVisibility(8);
            } else {
                this.njNibPNp.f2610b.setVisibility(0);
            }
        }
    }

    public final void eImdmIyv(String str, List list) {
        this.njNibPNp.f2613e.setDisplayedChild(0);
        L0 l10 = this.njNibPNp;
        ViewPager2 viewPager2 = l10.f2614f;
        l10.f2615g.setVisibility(0);
        viewPager2.setVisibility(0);
        viewPager2.setAdapter(this.gmzPK.yTRok27e(str, list));
        if (list.size() > 1) {
            LinearLayout tabLayoutContainer = this.njNibPNp.f2612d;
            Intrinsics.checkNotNullExpressionValue(tabLayoutContainer, "tabLayoutContainer");
            V5yw5Kcl.aXYSYCVY(tabLayoutContainer, true);
            new com.google.android.material.tabs.AAnYcst(this.njNibPNp.f2611c, viewPager2, new com.google.android.material.tabs.AAnYcst.InterfaceC0860AAnYcst() { // from class: com.paytmbank.walletnew.BiWEAZZL
                @Override // com.google.android.material.tabs.AAnYcst.InterfaceC0860AAnYcst
                public final void eszJ2B0a(TabLayout.W7Cnq5 w7Cnq5, int i10) {
                    TcuEr.bsO5Vo(w7Cnq5, i10);
                }
            }).eszJ2B0a();
            viewPager2.setClipChildren(false);
            viewPager2.setClipToPadding(false);
            viewPager2.setOffscreenPageLimit(3);
            viewPager2.setPadding(15, 0, 120, 0);
        } else {
            viewPager2.setPadding(18, 0, 18, 0);
        }
        viewPager2.zPJpxWz(new MY3jR(list, this));
        this.njNibPNp.f2616h.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.Gbp9Fvt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TcuEr.sMxPLer(this.njNibPNp, view);
            }
        });
    }

    public final void mK94T(boolean z10) {
        ViewFlipper viewFlipper = this.njNibPNp.f2613e;
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) viewFlipper.findViewById(IN53Wicu.transitCardShimmer);
        if (z10) {
            viewFlipper.setDisplayedChild(1);
            shimmerFrameLayout.qLLw0g();
        } else {
            shimmerFrameLayout.q1ORKN();
            viewFlipper.setDisplayedChild(0);
        }
    }
}
