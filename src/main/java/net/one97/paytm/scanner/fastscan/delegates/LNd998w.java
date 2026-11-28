package net.one97.paytm.scanner.fastscan.delegates;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.scanner.activity.PaySendInfoActivity;
import net.one97.paytm.scanner.fastscan.BaseScanViewModel;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;
import net.one97.paytm.scannpay.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LNd998w {
    public final net.one97.paytm.scanner.fastscan.AXWzg4r eszJ2B0a;

    public LNd998w(net.one97.paytm.scanner.fastscan.AXWzg4r fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.eszJ2B0a = fragment;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:67:0x013b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0170  */
    public final void aXYSYCVY(String payeeNumber, String str) {
        String bankUserName;
        String str2;
        boolean z10;
        String str3;
        Intrinsics.checkNotNullParameter(payeeNumber, "payeeNumber");
        if (!p497q7.Lx1jI.ywA25jds(this.eszJ2B0a.getActivity())) {
            Intent intent = new Intent(this.eszJ2B0a.requireActivity(), (Class<?>) PaySendInfoActivity.class);
            if (!TextUtils.isEmpty(payeeNumber)) {
                intent.putExtra("mobile", payeeNumber);
            }
            if (!TextUtils.isEmpty(str)) {
                intent.putExtra("name", str);
            }
            if (this.eszJ2B0a.gPR8wSDL().getHomePageItem() != null) {
                intent.putExtra("extra_home_data", this.eszJ2B0a.gPR8wSDL().getHomePageItem());
            }
            intent.putExtra("dest", p497q7.SFMiYa.P2P_SCREEN);
            this.eszJ2B0a.startActivity(intent);
            this.eszJ2B0a.requireActivity().finish();
            return;
        }
        Ec.AAnYcst aAnYcstZDWsfFRp = p454op.AAnYcst.zDWsfFRp();
        CJRHomePageItem homePageItem = this.eszJ2B0a.gPR8wSDL().getHomePageItem();
        String p2pmobilenumber = homePageItem != null ? homePageItem.getP2pmobilenumber() : null;
        CJRHomePageItem homePageItem2 = this.eszJ2B0a.gPR8wSDL().getHomePageItem();
        String name = homePageItem2 != null ? homePageItem2.getName() : null;
        if (name == null || name.length() == 0) {
            CJRHomePageItem homePageItem3 = this.eszJ2B0a.gPR8wSDL().getHomePageItem();
            if (homePageItem3 != null) {
                bankUserName = homePageItem3.getBankUserName();
                str2 = bankUserName;
            } else {
                str2 = null;
            }
        } else {
            CJRHomePageItem homePageItem4 = this.eszJ2B0a.gPR8wSDL().getHomePageItem();
            String name2 = homePageItem4 != null ? homePageItem4.getName() : null;
            if (name2 == null || name2.length() == 0) {
                str2 = "";
            } else {
                CJRHomePageItem homePageItem5 = this.eszJ2B0a.gPR8wSDL().getHomePageItem();
                if (homePageItem5 != null) {
                    bankUserName = homePageItem5.getName();
                    str2 = bankUserName;
                } else {
                    str2 = null;
                }
            }
        }
        CJRHomePageItem homePageItem6 = this.eszJ2B0a.gPR8wSDL().getHomePageItem();
        String str4 = homePageItem6 != null ? homePageItem6.getmAmount() : null;
        CJRHomePageItem homePageItem7 = this.eszJ2B0a.gPR8wSDL().getHomePageItem();
        String p2pcomment = homePageItem7 != null ? homePageItem7.getP2pcomment() : null;
        CJRHomePageItem homePageItem8 = this.eszJ2B0a.gPR8wSDL().getHomePageItem();
        boolean z11 = false;
        if (StringsKt.equals(homePageItem8 != null ? homePageItem8.getP2mIsAmountEnable() : null, "1", true)) {
            z11 = true;
        } else {
            CJRHomePageItem homePageItem9 = this.eszJ2B0a.gPR8wSDL().getHomePageItem();
            if (StringsKt.equals(homePageItem9 != null ? homePageItem9.getP2mIsAmountEnable() : null, "true", true)) {
                z11 = true;
            }
        }
        CJRHomePageItem homePageItem10 = this.eszJ2B0a.gPR8wSDL().getHomePageItem();
        if (StringsKt.equals(homePageItem10 != null ? homePageItem10.getP2mIsCommentEnable() : null, "1", true)) {
            z10 = true;
        } else {
            CJRHomePageItem homePageItem11 = this.eszJ2B0a.gPR8wSDL().getHomePageItem();
            if (StringsKt.equals(homePageItem11 != null ? homePageItem11.getP2mIsCommentEnable() : null, "true", true)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        CJRHomePageItem homePageItem12 = this.eszJ2B0a.gPR8wSDL().getHomePageItem();
        p454op.AAnYcst.zDWsfFRp().handleDeepLink(this.eszJ2B0a.getActivity(), aAnYcstZDWsfFRp.getPayDeeplink(p2pmobilenumber, "", "", null, str2, str4, p2pcomment, z11, z10, (homePageItem12 == null || (str3 = homePageItem12.mImageUrl) == null) ? "" : str3, null, false), null);
    }

    public final void eLbhX59K() {
        String str = p454op.AAnYcst.zDWsfFRp().getStringFromGTM(ScanPayGtmKeys.KEY_RECENT_SCANNER_DEEPLINK_URL, "paytmmp://sflandingslider?url=https://storefront.paytm.com/v2/h/mt-to-mobile-slider&screen=ToMobileNumber&keyboard_state=1&login_required=true") + p454op.AAnYcst.n84TFkA9(this.eszJ2B0a.gPR8wSDL().getDeeplinkMetaMap());
        if (p497q7.Lx1jI.ywA25jds(this.eszJ2B0a.getContext())) {
            QrScanSessionLogger.getInstance().recordTraceOnHawkeye("Search");
            p454op.AAnYcst.zDWsfFRp().handleDeepLink(this.eszJ2B0a.getContext(), str, new Bundle());
            this.eszJ2B0a.requireActivity().overridePendingTransition(R.anim.wallet_bottom_up, R.anim.do_not_move);
        } else {
            Intent intent = new Intent(this.eszJ2B0a.getActivity(), (Class<?>) PaySendInfoActivity.class);
            intent.putExtra("dest", "search_screen_wallet");
            intent.putExtra("toMobileDeeplink", str);
            this.eszJ2B0a.startActivity(intent);
        }
    }

    public final boolean eszJ2B0a(int i10, int i11, Intent intent) {
        Bundle extras;
        BaseScanViewModel baseScanViewModelYx4qN1St;
        if (i10 == 1802 && i11 == -1) {
            FragmentActivity activity = this.eszJ2B0a.getActivity();
            if (activity != null) {
                activity.setResult(-1);
            }
            FragmentActivity activity2 = this.eszJ2B0a.getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
            return true;
        }
        if (i11 == -1 && i10 == 9) {
            p454op.MY3jR.fk0tr(intent, this.eszJ2B0a.getActivity());
            return true;
        }
        if (i11 == -1 && i10 == this.eszJ2B0a.yuVF0a()) {
            net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.qLLw0g(this.eszJ2B0a.oUtADv());
            this.eszJ2B0a.eLTtT().openGallery();
            return true;
        }
        if (i10 == 3047) {
            if (p454op.MY3jR.rtsRj(this.eszJ2B0a.getContext())) {
                net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.qLLw0g(this.eszJ2B0a.oUtADv());
                this.eszJ2B0a.eLTtT().openGallery();
            }
            return true;
        }
        if (i10 != 3116) {
            return false;
        }
        if (p497q7.Lx1jI.ywA25jds(this.eszJ2B0a.getActivity()) && intent != null && (extras = intent.getExtras()) != null) {
            String string = extras.containsKey("QR_result") ? extras.getString("QR_result") : "";
            Long lValueOf = extras.containsKey("scanTime") ? Long.valueOf(extras.getLong("scantime")) : null;
            if (!TextUtils.isEmpty(string)) {
                net.one97.paytm.scanner.utils.MY3jR.rjljd6i = true;
                FragmentActivity activity3 = this.eszJ2B0a.getActivity();
                if (activity3 != null && !activity3.isFinishing() && !activity3.isDestroyed() && this.eszJ2B0a.isAdded() && string != null && (baseScanViewModelYx4qN1St = this.eszJ2B0a.yx4qN1St()) != null) {
                    baseScanViewModelYx4qN1St.fxjjp3L(string, false, lValueOf, this.eszJ2B0a.getActivity(), this.eszJ2B0a.oUtADv(), this.eszJ2B0a.gPR8wSDL().getIsFragmentEnable(), extras.getBoolean("isPaytmMerchant", false), this.eszJ2B0a.gPR8wSDL().getUthMedium());
                }
            }
        }
        return true;
    }
}
