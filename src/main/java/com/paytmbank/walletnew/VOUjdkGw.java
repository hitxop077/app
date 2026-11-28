package com.paytmbank.walletnew;

import Jq.nWf.npHpAFFKC;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.genericPassbook.activity.PassbookL2Activity;
import com.paytmbank.walletnew.passbook.genericPassbook.fragment.PassbookL2Fragment;
import com.paytmbank.walletnew.passbook.giftVoucher.GiftVoucherRedeemActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0004J)\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010-\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/paytmbank/walletnew/VOUjdkGw;", "Lcom/paytmbank/walletnew/W8ZYB;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankFragment;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "", "initViews", "(Landroid/view/View;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "ekiPo", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "catQJwg", "giftVoucherCount", "lF33E", "(I)V", "", "walletGrade", "", "wPmIc", "(Ljava/lang/String;)Z", "Landroid/widget/RelativeLayout;", "njNibPNp", "Landroid/widget/RelativeLayout;", "rl_buy_gift_voucher", "vo5p9AUA", "rl_redeem_gv", "gmzPK", "Landroid/view/View;", "v_divider", "Landroid/widget/TextView;", "zYD7SXW6", "Landroid/widget/TextView;", "tvGiftVoucherCount", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VOUjdkGw extends W8ZYB {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public View v_divider;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public RelativeLayout rl_buy_gift_voucher;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public RelativeLayout rl_redeem_gv;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView tvGiftVoucherCount;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements SKLHgO6 {
        public MY3jR() {
        }

        @Override // com.paytmbank.walletnew.SKLHgO6
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            if (i10 == 401) {
                LiQxZ8.eszJ2B0a.aXYSYCVY(VOUjdkGw.this.requireActivity(), MY3jR.class.getName(), null, pBNetworkCustomError, false, true);
            }
        }
    }

    private final void initViews(View view) {
        this.rl_buy_gift_voucher = (RelativeLayout) view.findViewById(IN53Wicu.rl_buy_gift_voucher);
        this.v_divider = view.findViewById(IN53Wicu.v_divider);
        this.tvGiftVoucherCount = (TextView) view.findViewById(IN53Wicu.tvGiftVoucherCount);
        this.rl_redeem_gv = (RelativeLayout) view.findViewById(IN53Wicu.rl_redeem_gv);
        RelativeLayout relativeLayout = this.rl_buy_gift_voucher;
        RelativeLayout relativeLayout2 = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rl_buy_gift_voucher");
            relativeLayout = null;
        }
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.SEXZE4Bs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VOUjdkGw.fNlKEW8(this.njNibPNp, view2);
            }
        });
        ekiPo();
        RelativeLayout relativeLayout3 = this.rl_redeem_gv;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rl_redeem_gv");
        } else {
            relativeLayout2 = relativeLayout3;
        }
        relativeLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.LpWxLZtg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VOUjdkGw.mEx3H(this.njNibPNp, view2);
            }
        });
        catQJwg();
    }

    public static final void k1LND7E1(VOUjdkGw vOUjdkGw, Ref.IntRef intRef, PBNetworkDataModel pBNetworkDataModel) {
        FragmentActivity activity = vOUjdkGw.getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        ZTg5voY zTg5voY = pBNetworkDataModel instanceof ZTg5voY ? (ZTg5voY) pBNetworkDataModel : null;
        if (zTg5voY == null || zTg5voY.getStatusCode() == null || !StringsKt.equals(zTg5voY.getStatusCode(), "SUCCESS", true)) {
            return;
        }
        if (zTg5voY.a() == null || zTg5voY.a().a() == null) {
            vOUjdkGw.lF33E(intRef.element);
            return;
        }
        int size = zTg5voY.a().a().size();
        intRef.element = size;
        vOUjdkGw.lF33E(size);
    }

    public static final void mEx3H(VOUjdkGw vOUjdkGw, View view) {
        PassbookHelper.getImplListener().sendNewCustomGTMEventsWithMultipleLabel(vOUjdkGw.getContext(), "passbook", "redeem_gift_voucher", null, null, "/passbook/gift-voucher", "WALLET");
        vOUjdkGw.startActivityForResult(new Intent(vOUjdkGw.getContext(), (Class<?>) GiftVoucherRedeemActivity.class), 345);
    }

    public final void catQJwg() {
        final Ref.IntRef intRef = new Ref.IntRef();
        AQlgAz.eszJ2B0a.ivfTYNl(getContext(), new HQRREN() { // from class: com.paytmbank.walletnew.UIhWx
            @Override // com.paytmbank.walletnew.HQRREN
            public final void onResponse(Object obj) {
                VOUjdkGw.k1LND7E1(this.njNibPNp, intRef, (PBNetworkDataModel) obj);
            }
        }, new MY3jR());
    }

    public final void ekiPo() {
        View view = null;
        if (PassbookHelper.getImplListener().isWalletBuySendGVCTAEnabled() && wPmIc(XrElQq.rtsRj.cD2sVQK(getContext()))) {
            RelativeLayout relativeLayout = this.rl_buy_gift_voucher;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rl_buy_gift_voucher");
                relativeLayout = null;
            }
            relativeLayout.setVisibility(0);
            View view2 = this.v_divider;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v_divider");
            } else {
                view = view2;
            }
            view.setVisibility(0);
            return;
        }
        RelativeLayout relativeLayout2 = this.rl_buy_gift_voucher;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rl_buy_gift_voucher");
            relativeLayout2 = null;
        }
        relativeLayout2.setVisibility(8);
        View view3 = this.v_divider;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v_divider");
        } else {
            view = view3;
        }
        view.setVisibility(8);
    }

    public final void lF33E(int giftVoucherCount) {
        View view = null;
        if (giftVoucherCount <= 0) {
            TextView textView = this.tvGiftVoucherCount;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvGiftVoucherCount");
                textView = null;
            }
            textView.setVisibility(8);
            RelativeLayout relativeLayout = this.rl_redeem_gv;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rl_redeem_gv");
                relativeLayout = null;
            }
            relativeLayout.setVisibility(8);
            View view2 = this.v_divider;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v_divider");
            } else {
                view = view2;
            }
            view.setVisibility(8);
            return;
        }
        TextView textView2 = this.tvGiftVoucherCount;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvGiftVoucherCount");
            textView2 = null;
        }
        textView2.setVisibility(0);
        TextView textView3 = this.tvGiftVoucherCount;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvGiftVoucherCount");
            textView3 = null;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getString(KOcix7AQ.wallet_passbook_gv_count);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(giftVoucherCount);
        String str = String.format(string, Arrays.copyOf(new Object[]{sb2.toString()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView3.setText(str);
        RelativeLayout relativeLayout2 = this.rl_redeem_gv;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rl_redeem_gv");
            relativeLayout2 = null;
        }
        relativeLayout2.setVisibility(0);
        RelativeLayout relativeLayout3 = this.rl_buy_gift_voucher;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rl_buy_gift_voucher");
            relativeLayout3 = null;
        }
        if (relativeLayout3.getVisibility() == 0) {
            View view3 = this.v_divider;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v_divider");
            } else {
                view = view3;
            }
            view.setVisibility(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        FragmentManager supportFragmentManager;
        FragmentManager supportFragmentManager2;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 129 || requestCode == 345 || resultCode == 1234) {
            FragmentActivity activity = getActivity();
            Fragment fragmentYRhi0ouT = null;
            Fragment fragmentYRhi0ouT2 = (activity == null || (supportFragmentManager2 = activity.getSupportFragmentManager()) == null) ? null : supportFragmentManager2.yRhi0ouT(IN53Wicu.l2Fragment);
            Intrinsics.checkNotNull(fragmentYRhi0ouT2, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.genericPassbook.fragment.PassbookL2Fragment");
            ((PassbookL2Fragment) fragmentYRhi0ouT2).fetchBalance();
            FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.genericPassbook.activity.PassbookL2Activity");
            ((PassbookL2Activity) activity2).getMDataModel().sMxPLer();
            FragmentActivity activity3 = getActivity();
            if (activity3 != null && (supportFragmentManager = activity3.getSupportFragmentManager()) != null) {
                fragmentYRhi0ouT = supportFragmentManager.yRhi0ouT(IN53Wicu.l2Fragment);
            }
            Intrinsics.checkNotNull(fragmentYRhi0ouT, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.genericPassbook.fragment.PassbookL2Fragment");
            ((PassbookL2Fragment) fragmentYRhi0ouT).fetchTransactions();
            catQJwg();
        }
        if (requestCode == 3 && resultCode == -1) {
            catQJwg();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(UpCEL.wallet_pass_gift_voucher_header, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initViews(view);
    }

    public final boolean wPmIc(String walletGrade) {
        List<String> listSplit;
        String stringFromGTM = PassbookHelper.getImplListener().getStringFromGTM(Mjg9EEu.eszJ2B0a.ivfTYNl());
        if (p497q7.IJQvNt.aXYSYCVY(stringFromGTM)) {
            return false;
        }
        String[] strArr = (stringFromGTM == null || (listSplit = new Regex(",").split(stringFromGTM, 0)) == null) ? null : (String[]) listSplit.toArray(new String[0]);
        if (strArr != null && strArr.length > 0) {
            Iterator it2 = ArrayIteratorKt.iterator(strArr);
            while (it2.hasNext()) {
                if (StringsKt.equals((String) it2.next(), walletGrade, true)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void fNlKEW8(VOUjdkGw vOUjdkGw, View view) {
        PassbookHelper.getImplListener().sendNewCustomGTMEventsWithMultipleLabel(vOUjdkGw.getContext(), "passbook", "buy_gift_voucher", null, null, "/passbook/gift-voucher", "WALLET");
        Intent intent = new Intent(vOUjdkGw.getContext(), PassbookHelper.getImplListener().getAddMoneyToGVActivity());
        intent.putExtra(npHpAFFKC.BqBnWOOki, AddMoneyConstants.GIFT_VOUCHER);
        intent.addFlags(67108864);
        vOUjdkGw.startActivityForResult(intent, 129);
    }
}
