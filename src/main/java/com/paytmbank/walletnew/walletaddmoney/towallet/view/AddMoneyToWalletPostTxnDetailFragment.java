package com.paytmbank.walletnew.walletaddmoney.towallet.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import com.paytmbank.walletnew.BlLMP4ep;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.KD75itm;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.M;
import com.paytmbank.walletnew.MkXy0K3;
import com.paytmbank.walletnew.Pj3JLsSs;
import com.paytmbank.walletnew.Q1tGL;
import com.paytmbank.walletnew.SubscriptionResponseBody;
import com.paytmbank.walletnew.U080F;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.V5yw5Kcl;
import com.paytmbank.walletnew.W8ZYB;
import com.paytmbank.walletnew.coreModel.PBOrderSummary;
import com.paytmbank.walletnew.l3;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import com.paytmbank.walletnew.utilitycommon.IAddMoneyListener;
import com.paytmbank.walletnew.utilitycommon.UtilsConstants;
import com.paytmbank.walletnew.utilitycommon.c;
import com.paytmbank.walletnew.utilitycommon.d;
import com.paytmbank.walletnew.walletlanding.view.AddMoneyNewActivity;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryPayment;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0018\b\u0002\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0010j\b\u0012\u0004\u0012\u00020\r`\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0018\u001a\u00020\u00052\n\u0010\u0017\u001a\u00060\u0015j\u0002`\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u00020\u00052\u0006\u0010#\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b)\u0010\fJ\u0015\u0010+\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020*¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\u00052\n\u0010\u0017\u001a\u00060\u0015j\u0002`\u0016¢\u0006\u0004\b-\u0010\u0019J\u0015\u0010/\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020.¢\u0006\u0004\b/\u00100R\"\u00108\u001a\u0002018\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0016\u0010C\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010E\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010B¨\u0006F"}, d2 = {"Lcom/paytmbank/walletnew/walletaddmoney/towallet/view/AddMoneyToWalletPostTxnDetailFragment;", "Lcom/paytmbank/walletnew/W8ZYB;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankFragment;", "<init>", "()V", "", "mEx3H", "lF33E", "wPmIc", "Lcom/paytmbank/walletnew/Q1tGL;", "state", "zQo6G", "(Lcom/paytmbank/walletnew/Q1tGL;)V", "", GAUtil.EVENT, "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "xINpNt2d", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "Lcom/paytmbank/walletnew/coreModel/PBOrderSummary;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJROrderSummary;", "response", "zECWbFJ", "(Lcom/paytmbank/walletnew/coreModel/PBOrderSummary;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "source", "cHqesYC", "(Ljava/lang/String;)V", "sxFvHXY", "Lcom/paytmbank/walletnew/U080F;", "oXxpXY", "(Lcom/paytmbank/walletnew/U080F;)V", "awwDYus", "Lcom/paytmbank/walletnew/RyQme;", "nZA6mbkU", "(Lcom/paytmbank/walletnew/RyQme;)V", "Lcom/paytmbank/walletnew/l3;", "njNibPNp", "Lcom/paytmbank/walletnew/l3;", "fNlKEW8", "()Lcom/paytmbank/walletnew/l3;", "tGEOvI2", "(Lcom/paytmbank/walletnew/l3;)V", "binder", "Lcom/paytmbank/walletnew/M;", "vo5p9AUA", "Lcom/paytmbank/walletnew/M;", "k1LND7E1", "()Lcom/paytmbank/walletnew/M;", "oBgel", "(Lcom/paytmbank/walletnew/M;)V", "viewModel", "gmzPK", "Ljava/lang/String;", "deeplinkSource", "zYD7SXW6", "setupAutomaticAddMoneyLabel", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddMoneyToWalletPostTxnDetailFragment extends W8ZYB {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public l3 binder;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public M viewModel;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String deeplinkSource = "";

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String setupAutomaticAddMoneyLabel = new String();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd {
        public AAnYcst() {
        }

        public void eszJ2B0a(int i10) {
            FragmentActivity activity;
            if (i10 == IN53Wicu.ccFeeInfoImv) {
                AddMoneyToWalletPostTxnDetailFragment.this.wPmIc();
                return;
            }
            if (i10 == IN53Wicu.viewDetailTv) {
                if (AddMoneyToWalletPostTxnDetailFragment.this.isAdded() && (AddMoneyToWalletPostTxnDetailFragment.this.getActivity() instanceof AddMoneyToWalletPostTxnActivity)) {
                    FragmentActivity activity2 = AddMoneyToWalletPostTxnDetailFragment.this.getActivity();
                    Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.paytmbank.walletnew.walletaddmoney.towallet.view.AddMoneyToWalletPostTxnActivity");
                    ((AddMoneyToWalletPostTxnActivity) activity2).updateState(Q1tGL.SUCCESS_DETAIL);
                }
                AddMoneyToWalletPostTxnDetailFragment.this.xINpNt2d("custom_event", "view_details_clicked", CollectionsKt.arrayListOf("add_money"));
                return;
            }
            if (i10 == IN53Wicu.tryAgainTv) {
                AddMoneyToWalletPostTxnDetailFragment.this.lF33E();
                return;
            }
            if (i10 == IN53Wicu.moneyAlreadyDeductedTv) {
                new Pj3JLsSs(AddMoneyToWalletPostTxnDetailFragment.this.deeplinkSource).show(AddMoneyToWalletPostTxnDetailFragment.this.getChildFragmentManager(), Pj3JLsSs.class.getName());
                return;
            }
            if (i10 == IN53Wicu.tv_setup_automatic_add_money) {
                FragmentActivity activity3 = AddMoneyToWalletPostTxnDetailFragment.this.getActivity();
                AddMoneyToWalletPostTxnDetailFragment.this.xINpNt2d("custom_event", GAConstants.SETUP_AUTOMATIC_ADD_MONEY_CLICKED, CollectionsKt.arrayListOf("add_money"));
                c.eszJ2B0a.uTIfLNK0(activity3);
                return;
            }
            if (i10 != IN53Wicu.iv_share) {
                if (i10 != IN53Wicu.cross_iv || (activity = AddMoneyToWalletPostTxnDetailFragment.this.getActivity()) == null) {
                    return;
                }
                activity.onBackPressed();
                return;
            }
            if (AddMoneyToWalletPostTxnDetailFragment.this.isAdded() && (AddMoneyToWalletPostTxnDetailFragment.this.getActivity() instanceof AddMoneyToWalletPostTxnActivity)) {
                if (AddMoneyToWalletPostTxnDetailFragment.this.k1LND7E1().pYrsb() == null) {
                    FragmentActivity activity4 = AddMoneyToWalletPostTxnDetailFragment.this.getActivity();
                    Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type com.paytmbank.walletnew.walletaddmoney.towallet.view.AddMoneyToWalletPostTxnActivity");
                    ((AddMoneyToWalletPostTxnActivity) activity4).updateState(Q1tGL.SUCCESS_DETAIL);
                }
                FragmentActivity activity5 = AddMoneyToWalletPostTxnDetailFragment.this.getActivity();
                Intrinsics.checkNotNull(activity5, "null cannot be cast to non-null type com.paytmbank.walletnew.walletaddmoney.towallet.view.AddMoneyToWalletPostTxnActivity");
                ((AddMoneyToWalletPostTxnActivity) activity5).getBinder().f3676A.callOnClick();
            }
        }

        @Override // androidx.lifecycle.RNKsLmd
        public /* bridge */ /* synthetic */ void onChanged(Object obj) {
            eszJ2B0a(((Number) obj).intValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Q1tGL.values().length];
            try {
                iArr[Q1tGL.SUCCESS_INITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Q1tGL.SUCCESS_DETAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Q1tGL.PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Q1tGL.FULLFILMENT_PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Q1tGL.FAILURE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static /* synthetic */ void eKMa02P(AddMoneyToWalletPostTxnDetailFragment addMoneyToWalletPostTxnDetailFragment, String str, String str2, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            arrayList = new ArrayList();
        }
        addMoneyToWalletPostTxnDetailFragment.xINpNt2d(str, str2, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x005c  */
    public final void lF33E() {
        double totalPrice;
        if (isAdded()) {
            Intent intent = new Intent(getContext(), (Class<?>) AddMoneyNewActivity.class);
            PBOrderSummary pBOrderSummaryBbHLTg0 = k1LND7E1().bbHLTg0();
            if ((pBOrderSummaryBbHLTg0 != null ? pBOrderSummaryBbHLTg0.getOrderedCartList() : null) == null) {
                totalPrice = 0.0d;
            } else {
                PBOrderSummary pBOrderSummaryBbHLTg1 = k1LND7E1().bbHLTg0();
                ArrayList<CJROrderedCart> orderedCartList = pBOrderSummaryBbHLTg1 != null ? pBOrderSummaryBbHLTg1.getOrderedCartList() : null;
                Intrinsics.checkNotNull(orderedCartList);
                if (orderedCartList.size() > 0) {
                    PBOrderSummary pBOrderSummaryBbHLTg2 = k1LND7E1().bbHLTg0();
                    ArrayList<CJROrderedCart> orderedCartList2 = pBOrderSummaryBbHLTg2 != null ? pBOrderSummaryBbHLTg2.getOrderedCartList() : null;
                    Intrinsics.checkNotNull(orderedCartList2);
                    totalPrice = orderedCartList2.get(0).getTotalPrice();
                } else {
                    totalPrice = 0.0d;
                }
            }
            if (Double.compare(totalPrice, 0.0d) > 0) {
                intent.putExtra("amount", totalPrice);
            }
            startActivity(intent);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    private final void mEx3H() {
        View view;
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        k1LND7E1().vZ7b2().observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: com.paytmbank.walletnew.walletaddmoney.towallet.view.Bv3FS
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                AddMoneyToWalletPostTxnDetailFragment.ncaY0ovd(this.njNibPNp, (String) obj);
            }
        });
        if (getActivity() instanceof AddMoneyToWalletPostTxnActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.paytmbank.walletnew.walletaddmoney.towallet.view.AddMoneyToWalletPostTxnActivity");
            if (((AddMoneyToWalletPostTxnActivity) activity).getShouldShowSetupAutomaticAddMoneyView()) {
                String string = getString(KOcix7AQ.am_order_summary_setup_automatic_txt);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (string.length() > 0) {
                    View view2 = getView();
                    if (view2 != null && (viewFindViewById3 = view2.findViewById(IN53Wicu.tv_setup_automatic_add_money)) != null) {
                        viewFindViewById3.setVisibility(0);
                    }
                    this.setupAutomaticAddMoneyLabel = GAConstants.SETUP_AUTOMATIC_ADD_MONEY_LABEL;
                }
            }
        }
        k1LND7E1().mO2eijT().observe(getViewLifecycleOwner(), new AAnYcst());
        View view3 = getView();
        if (view3 != null && (viewFindViewById2 = view3.findViewById(IN53Wicu.activate_full_kyc)) != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.walletaddmoney.towallet.view.VVpVRy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    AddMoneyToWalletPostTxnDetailFragment.yhZm6(this.njNibPNp, view4);
                }
            });
        }
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        boolean isMinKyc = companion.getAddMoneyListener().getIsMinKyc();
        int kYCUserStatus = companion.getAddMoneyListener().getKYCUserStatus();
        if (!isMinKyc || kYCUserStatus != 0 || (view = getView()) == null || (viewFindViewById = view.findViewById(IN53Wicu.full_kyc_layout)) == null) {
            return;
        }
        viewFindViewById.setVisibility(0);
    }

    public static final void ncaY0ovd(AddMoneyToWalletPostTxnDetailFragment addMoneyToWalletPostTxnDetailFragment, String t10) {
        Intrinsics.checkNotNullParameter(t10, "t");
        addMoneyToWalletPostTxnDetailFragment.k1LND7E1().aaT6EaG().set(addMoneyToWalletPostTxnDetailFragment.getString(KOcix7AQ.add_paytm_balance_new) + " ₹" + t10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void wPmIc() {
        M mK1LND7E1 = k1LND7E1();
        new KD75itm(mK1LND7E1.fxjjp3L(), mK1LND7E1.vtWRdB6(), mK1LND7E1.hk3cm(), mK1LND7E1.p5ixf7A(), mK1LND7E1.t6NhO2(), mK1LND7E1.cS1hSU()).show(getChildFragmentManager(), "AddMoneyToWalletBottomSheetCCFee");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void xINpNt2d(String event, String action, ArrayList labels) {
        V5yw5Kcl.yxejkub(this, event, action, labels, com.paytmbank.walletnew.utilitycommon.XbU7b.oZ7qYn(), this.deeplinkSource, GAConstants.WALLET_ADD_MONEY, null, 64, null);
    }

    public static final void yhZm6(AddMoneyToWalletPostTxnDetailFragment addMoneyToWalletPostTxnDetailFragment, View view) {
        if (addMoneyToWalletPostTxnDetailFragment.getContext() != null) {
            MkXy0K3.zDWsfFRp(addMoneyToWalletPostTxnDetailFragment.getActivity(), "add_money", "add_money_full_kyc_selected", AddMoneyConstants.POST_TRANSACTION_SCREEN_NAME, CollectionsKt.arrayListOf(com.paytmbank.walletnew.utilitycommon.XbU7b.oZ7qYn(), "Wallet", "", addMoneyToWalletPostTxnDetailFragment.deeplinkSource), "");
            d dVar = d.eszJ2B0a;
            dVar.oZ7qYn(dVar.rtsRj(), addMoneyToWalletPostTxnDetailFragment.getActivity());
        }
    }

    private final void zECWbFJ(PBOrderSummary response) {
        ArrayList<CJROrderSummaryPayment> paymentInfo = response.getPaymentInfo();
        if (paymentInfo == null || paymentInfo.size() == 0 || getActivity() == null || !isAdded()) {
            return;
        }
        IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.paytmbank.walletnew.walletaddmoney.towallet.view.AddMoneyToWalletPostTxnActivity");
        Object mHomewidget = ((AddMoneyToWalletPostTxnActivity) activity).getMHomewidget();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        FragmentManager supportFragmentManager = requireActivity().getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        View viewOnTransactionComplete = addMoneyListener.onTransactionComplete(mHomewidget, fragmentActivityRequireActivity, supportFragmentManager, null, null, response.getId(), AddMoneyConstants.ADD_MONEY_CASHBACK_VERTICAL_ID, p514qp.MY3jR.WALLET_ADD_MONEY, "");
        if (viewOnTransactionComplete != null) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = getResources().getDimensionPixelOffset(BlLMP4ep.dimen_20dp);
            fNlKEW8().f3519i.addView(viewOnTransactionComplete, layoutParams);
        }
    }

    private final void zQo6G(Q1tGL state) {
        int i10 = MY3jR.eszJ2B0a[state.ordinal()];
        if (i10 == 1 || i10 == 2) {
            xINpNt2d(UtilsConstants.EVENT_TYPE_OPEN_SCREEN, "add_money_success", CollectionsKt.arrayListOf(this.setupAutomaticAddMoneyLabel));
            fNlKEW8().f3514f0.setBackgroundColor(Color.parseColor("#21c17a"));
            fNlKEW8().f3494R.setText(getString(KOcix7AQ.money_added_successful));
            return;
        }
        if (i10 == 3 || i10 == 4) {
            eKMa02P(this, UtilsConstants.EVENT_TYPE_OPEN_SCREEN, "add_money_pending", null, 4, null);
            fNlKEW8().f3514f0.setBackgroundColor(Color.parseColor("#ffa000"));
            fNlKEW8().f3494R.setText(getString(KOcix7AQ.money_added_to_wallet_pending));
        } else {
            if (i10 != 5) {
                return;
            }
            eKMa02P(this, UtilsConstants.EVENT_TYPE_OPEN_SCREEN, "add_money_failure", null, 4, null);
            fNlKEW8().f3514f0.setBackgroundColor(Color.parseColor("#fd5c5c"));
            fNlKEW8().f3494R.setText(getString(KOcix7AQ.add_money_to_wallet_failed));
            String strANB31q = p497q7.Lx1jI.aNB31q(requireContext());
            String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.WALLET_ADD_MONEY_CTA_ENABLED, AddMoneyConstants.WALLET_COMPLIANCE_DEFAULT_VERSION);
            if (strANB31q == null || stringfromGTM.length() <= 0 || !CJRWalletUtility.INSTANCE.isFeatureCompatibleWithMinVersion(stringfromGTM, strANB31q)) {
                fNlKEW8().f3504a0.setVisibility(8);
            } else {
                fNlKEW8().f3504a0.setVisibility(0);
            }
        }
    }

    public final void awwDYus(PBOrderSummary response) {
        Intrinsics.checkNotNullParameter(response, "response");
        M mK1LND7E1 = k1LND7E1();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        mK1LND7E1.wsnPLH(contextRequireContext, response);
        PBOrderSummary pBOrderSummaryBbHLTg0 = k1LND7E1().bbHLTg0();
        if (pBOrderSummaryBbHLTg0 != null) {
            zECWbFJ(pBOrderSummaryBbHLTg0);
        }
    }

    public final void cHqesYC(String source) {
        if (source != null) {
            this.deeplinkSource = source;
        }
    }

    public final l3 fNlKEW8() {
        l3 l3Var = this.binder;
        if (l3Var != null) {
            return l3Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binder");
        return null;
    }

    public final M k1LND7E1() {
        M m10 = this.viewModel;
        if (m10 != null) {
            return m10;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void nZA6mbkU(SubscriptionResponseBody response) {
        Intrinsics.checkNotNullParameter(response, "response");
        M mK1LND7E1 = k1LND7E1();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        mK1LND7E1.mdZSo(contextRequireContext, response);
    }

    public final void oBgel(M m10) {
        Intrinsics.checkNotNullParameter(m10, "<set-?>");
        this.viewModel = m10;
    }

    public final void oXxpXY(U080F state) {
        Intrinsics.checkNotNullParameter(state, "state");
        fNlKEW8().a(state);
        k1LND7E1().n40GqHTQ(state);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        tGEOvI2((l3) androidx.databinding.W7Cnq5.oZ7qYn(inflater, UpCEL.fragment_add_money_to_wallet_post_detail_view, container, false));
        return fNlKEW8().getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        oBgel((M) new KpPYc30(this).eszJ2B0a(M.class));
        fNlKEW8().a(k1LND7E1());
        mEx3H();
    }

    public final void sxFvHXY(Q1tGL state) {
        Intrinsics.checkNotNullParameter(state, "state");
        fNlKEW8().a(state);
        k1LND7E1().ueK9oLv(state);
        zQo6G(state);
    }

    public final void tGEOvI2(l3 l3Var) {
        Intrinsics.checkNotNullParameter(l3Var, "<set-?>");
        this.binder = l3Var;
    }
}
