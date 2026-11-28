package com.paytmbank.walletnew;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import com.paytmbank.walletnew.passbook.beans.CJRSubWallet;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.passbook.subWallet.PassbookSubwalletActivity;
import com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity;
import com.paytmbank.walletnew.passbook.transactionDetail.RecentTransactionsActivity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import javax.crypto.NoSuchPaddingException;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u0006J\u001f\u0010!\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b#\u0010\"J\u001f\u0010$\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b$\u0010\"J\u001f\u0010%\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b%\u0010\"J\u000f\u0010&\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010\u0006J\u001f\u0010+\u001a\u00020\t2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\tH\u0002¢\u0006\u0004\b-\u0010\u0006J\u0017\u00100\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101R\u0016\u00104\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010N\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010P\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010M¨\u0006Q"}, d2 = {"Lcom/paytmbank/walletnew/Kzoay5;", "Lcom/paytmbank/walletnew/W8ZYB;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankFragment;", "Lcom/paytmbank/walletnew/YgGxq7$RFQ3AA8;", "Lcom/paytmbank/walletnew/YgGxq7$LNd998w;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Landroid/view/View;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onLoadMore", "position", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "transaction", "ydGaB1bU", "(ILcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;)V", "m7KrVcu", "fIz14cTt", "aNB31q", "ekiPo", "Lcom/airbnb/lottie/LottieAnimationView;", "loader", "", "enable", "mEx3H", "(Lcom/airbnb/lottie/LottieAnimationView;Z)V", "catQJwg", "", "txnType", "zECWbFJ", "(Ljava/lang/String;)Ljava/lang/String;", "njNibPNp", "I", "mSubWalletType", "Lcom/paytmbank/walletnew/passbook/beans/CJRSubWallet;", "vo5p9AUA", "Lcom/paytmbank/walletnew/passbook/beans/CJRSubWallet;", "mSubWalletData", "Lcom/paytmbank/walletnew/N8;", "gmzPK", "Lcom/paytmbank/walletnew/N8;", "walletTxnVM", "Lcom/paytmbank/walletnew/YgGxq7;", "zYD7SXW6", "Lcom/paytmbank/walletnew/YgGxq7;", "adapter", "xINpNt2d", "Ljava/lang/String;", "selectedFilter", "Landroidx/recyclerview/widget/RecyclerView;", "fdmP9GD", "Landroidx/recyclerview/widget/RecyclerView;", "rvPassbookEntries", "Landroid/widget/RelativeLayout;", "vskcqLTQ", "Landroid/widget/RelativeLayout;", "rlNoData", "pz7TsV", "Lcom/airbnb/lottie/LottieAnimationView;", "loaderBottom", "dNE3s", "loaderCenter", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Kzoay5 extends W8ZYB implements YgGxq7.RFQ3AA8, YgGxq7.LNd998w {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public LottieAnimationView loaderCenter;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public RecyclerView rvPassbookEntries;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public N8 walletTxnVM;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public int mSubWalletType;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public LottieAnimationView loaderBottom;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public CJRSubWallet mSubWalletData;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public RelativeLayout rlNoData;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String selectedFilter;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public YgGxq7 adapter;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Ebkqb {
        public final /* synthetic */ int aXYSYCVY;

        public AAnYcst(int i10) {
            this.aXYSYCVY = i10;
        }

        @Override // com.paytmbank.walletnew.Ebkqb
        public void a(String str) {
            YgGxq7 ygGxq7 = Kzoay5.this.adapter;
            if (ygGxq7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                ygGxq7 = null;
            }
            ygGxq7.notifyItemChanged(this.aXYSYCVY);
            Kzoay5.this.catQJwg();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Ebkqb {
        public final /* synthetic */ int aXYSYCVY;

        public MY3jR(int i10) {
            this.aXYSYCVY = i10;
        }

        @Override // com.paytmbank.walletnew.Ebkqb
        public void a(String str) {
            YgGxq7 ygGxq7 = Kzoay5.this.adapter;
            if (ygGxq7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                ygGxq7 = null;
            }
            ygGxq7.notifyItemChanged(this.aXYSYCVY);
            Kzoay5.this.catQJwg();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public RFQ3AA8(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    private final void a(View view) {
        this.rvPassbookEntries = (RecyclerView) view.findViewById(IN53Wicu.rvPassbookEntries);
        this.rlNoData = (RelativeLayout) view.findViewById(IN53Wicu.rlNoData);
        this.loaderBottom = (LottieAnimationView) view.findViewById(IN53Wicu.loaderBottom);
        this.loaderCenter = (LottieAnimationView) view.findViewById(IN53Wicu.loaderCenter);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        this.adapter = new YgGxq7(this, this, this.mSubWalletType);
        RecyclerView recyclerView = this.rvPassbookEntries;
        N8 n10 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPassbookEntries");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView2 = this.rvPassbookEntries;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPassbookEntries");
            recyclerView2 = null;
        }
        YgGxq7 ygGxq7 = this.adapter;
        if (ygGxq7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            ygGxq7 = null;
        }
        recyclerView2.setAdapter(ygGxq7);
        RecyclerView recyclerView3 = this.rvPassbookEntries;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPassbookEntries");
            recyclerView3 = null;
        }
        YgGxq7 ygGxq8 = this.adapter;
        if (ygGxq8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            ygGxq8 = null;
        }
        recyclerView3.addItemDecoration(new PAZki(ygGxq8));
        N8 n11 = this.walletTxnVM;
        if (n11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletTxnVM");
            n11 = null;
        }
        n11.pYrsb().observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.H2DWl
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                Kzoay5.oXxpXY(this.njNibPNp, (ArrayList) obj);
            }
        });
        N8 n12 = this.walletTxnVM;
        if (n12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletTxnVM");
            n12 = null;
        }
        n12.p5ixf7A().observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.JjvEnYw
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                Kzoay5.lF33E(this.njNibPNp, (GMtmhHQ) obj);
            }
        });
        N8 n13 = this.walletTxnVM;
        if (n13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletTxnVM");
            n13 = null;
        }
        n13.ueK9oLv().observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.BB13E1gA
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                Kzoay5.dxmdhl6(this.njNibPNp, (Boolean) obj);
            }
        });
        N8 n14 = this.walletTxnVM;
        if (n14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletTxnVM");
        } else {
            n10 = n14;
        }
        n10.hdY4U1I().observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.DVb0tc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Kzoay5.k1LND7E1(this.njNibPNp, (PBNetworkCustomError) obj);
            }
        }));
    }

    public static final void dxmdhl6(Kzoay5 kzoay5, Boolean bool) {
        YgGxq7 ygGxq7 = kzoay5.adapter;
        LottieAnimationView lottieAnimationView = null;
        if (ygGxq7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            ygGxq7 = null;
        }
        if (ygGxq7.getItemCount() > 0) {
            LottieAnimationView lottieAnimationView2 = kzoay5.loaderBottom;
            if (lottieAnimationView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loaderBottom");
            } else {
                lottieAnimationView = lottieAnimationView2;
            }
            Intrinsics.checkNotNull(bool);
            kzoay5.mEx3H(lottieAnimationView, bool.booleanValue());
            return;
        }
        LottieAnimationView lottieAnimationView3 = kzoay5.loaderCenter;
        if (lottieAnimationView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loaderCenter");
        } else {
            lottieAnimationView = lottieAnimationView3;
        }
        Intrinsics.checkNotNull(bool);
        kzoay5.mEx3H(lottieAnimationView, bool.booleanValue());
    }

    public static final Unit k1LND7E1(Kzoay5 kzoay5, PBNetworkCustomError pBNetworkCustomError) {
        LiQxZ8.eszJ2B0a.aXYSYCVY(kzoay5.requireActivity(), Kzoay5.class.getName(), null, pBNetworkCustomError, false, true);
        return Unit.INSTANCE;
    }

    public static final void lF33E(final Kzoay5 kzoay5, final GMtmhHQ gMtmhHQ) {
        N8 n10 = kzoay5.walletTxnVM;
        if (n10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletTxnVM");
            n10 = null;
        }
        n10.ueK9oLv().postValue(Boolean.FALSE);
        FragmentActivity activity = kzoay5.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.base.BaseActivity");
        ((BaseActivity) activity).showNetworkDialog(new DialogInterface.OnClickListener() { // from class: com.paytmbank.walletnew.ZCSXESq
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                Kzoay5.wPmIc(this.njNibPNp, gMtmhHQ, dialogInterface, i10);
            }
        });
    }

    public static final void oXxpXY(Kzoay5 kzoay5, ArrayList arrayList) {
        YgGxq7 ygGxq7 = kzoay5.adapter;
        RelativeLayout relativeLayout = null;
        if (ygGxq7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            ygGxq7 = null;
        }
        ygGxq7.uTIfLNK0(arrayList);
        if (arrayList == null || arrayList.size() != 0) {
            return;
        }
        RelativeLayout relativeLayout2 = kzoay5.rlNoData;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlNoData");
        } else {
            relativeLayout = relativeLayout2;
        }
        relativeLayout.setVisibility(0);
    }

    public static final void wPmIc(Kzoay5 kzoay5, GMtmhHQ gMtmhHQ, DialogInterface dialogInterface, int i10) {
        N8 n10 = kzoay5.walletTxnVM;
        if (n10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletTxnVM");
            n10 = null;
        }
        Intrinsics.checkNotNull(gMtmhHQ);
        n10.pRC4y(gMtmhHQ);
    }

    @Override // com.paytmbank.walletnew.YgGxq7.LNd998w
    public void aNB31q(int position, PBCJRTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intent intent = new Intent(getContext(), (Class<?>) PassbookTransactionDetailsActivity.class);
        intent.putExtra("passbook_detail_data", transaction);
        String mTxnType = transaction.getMTxnType();
        if (mTxnType == null) {
            mTxnType = "";
        }
        intent.putExtra("EXTENDED_TXN_INFO", zECWbFJ(mTxnType));
        intent.putExtra("sub_wallet_type", this.mSubWalletType);
        Context context = getContext();
        if (context != null) {
            context.startActivity(intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, android.widget.LinearLayout] */
    public final void catQJwg() {
        if (getActivity() instanceof PassbookSubwalletActivity) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.subWallet.PassbookSubwalletActivity");
            objectRef.element = ((PassbookSubwalletActivity) activity).getMTagSavedLl();
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), W4ATocO.wallet_pass_text_scroll_top_to_bottom);
            LinearLayout linearLayout = (LinearLayout) objectRef.element;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            LinearLayout linearLayout2 = (LinearLayout) objectRef.element;
            if (linearLayout2 != null) {
                linearLayout2.startAnimation(animationLoadAnimation);
            }
            new Handler().postDelayed(new LNd998w(objectRef, this), p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY);
        }
    }

    public final void ekiPo() throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Context context = getContext();
        if (context != null) {
            if (AuAu3wwL.eszJ2B0a.eszJ2B0a(context)) {
                N8 n10 = this.walletTxnVM;
                if (n10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("walletTxnVM");
                    n10 = null;
                }
                int i10 = this.mSubWalletType;
                CJRSubWallet cJRSubWallet = this.mSubWalletData;
                n10.vY04b(i10, cJRSubWallet != null ? cJRSubWallet.getSubWalletName() : null, this.selectedFilter);
                return;
            }
            N8 n11 = this.walletTxnVM;
            if (n11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletTxnVM");
                n11 = null;
            }
            int i11 = this.mSubWalletType;
            CJRSubWallet cJRSubWallet2 = this.mSubWalletData;
            n11.wsnPLH(i11, cJRSubWallet2 != null ? cJRSubWallet2.getSubWalletName() : null, this.selectedFilter);
        }
    }

    @Override // com.paytmbank.walletnew.YgGxq7.LNd998w
    public void fIz14cTt(int position, PBCJRTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intent intent = new Intent(getContext(), (Class<?>) RecentTransactionsActivity.class);
        intent.putExtra("data", transaction);
        intent.putExtra("index", position);
        startActivity(intent);
    }

    @Override // com.paytmbank.walletnew.YgGxq7.LNd998w
    public void m7KrVcu(int position, PBCJRTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Bundle bundle = new Bundle();
        bundle.putString(getString(KOcix7AQ.wallet_passbook_pass_title), getString(KOcix7AQ.wallet_passbook_tag_this_payment));
        bundle.putSerializable(getString(KOcix7AQ.wallet_passbook_transaction), transaction);
        TmoYce tmoYce = new TmoYce();
        tmoYce.setArguments(bundle);
        tmoYce.eKMa02P(new AAnYcst(position));
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            tmoYce.show(fragmentManager, TmoYce.class.getSimpleName());
        }
    }

    public final void mEx3H(LottieAnimationView loader, boolean enable) {
        if (enable) {
            loader.setVisibility(0);
            IXjeG.eszJ2B0a.eLbhX59K(loader);
        } else {
            loader.setVisibility(8);
            IXjeG.eszJ2B0a.ivfTYNl(loader);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 3 && resultCode == -1) {
            ekiPo();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(UpCEL.wallet_pass_fragment_subwallet_transactions, container, false);
    }

    @Override // com.paytmbank.walletnew.YgGxq7.RFQ3AA8
    public void onLoadMore() throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        N8 n10 = this.walletTxnVM;
        N8 n11 = null;
        if (n10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletTxnVM");
            n10 = null;
        }
        if (n10.hk3cm()) {
            return;
        }
        N8 n12 = this.walletTxnVM;
        if (n12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletTxnVM");
        } else {
            n11 = n12;
        }
        if (n11.vZ7b2()) {
            return;
        }
        ekiPo();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.walletTxnVM = (N8) new androidx.lifecycle.KpPYc30(this).eszJ2B0a(N8.class);
        Bundle arguments = getArguments();
        this.mSubWalletType = arguments != null ? arguments.getInt(getString(KOcix7AQ.wallet_passbook_subwallet_type)) : 0;
        this.mSubWalletData = (CJRSubWallet) (arguments != null ? arguments.getSerializable(getString(KOcix7AQ.wallet_passbook_subwallet)) : null);
        this.selectedFilter = arguments != null ? arguments.getString(getString(KOcix7AQ.wallet_passbook_selected_filter)) : null;
        a(view);
        ekiPo();
    }

    @Override // com.paytmbank.walletnew.YgGxq7.LNd998w
    public void ydGaB1bU(int position, PBCJRTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Bundle bundle = new Bundle();
        bundle.putString(getString(KOcix7AQ.wallet_passbook_pass_title), getString(KOcix7AQ.wallet_passbook_tag_this_payment));
        bundle.putSerializable(getString(KOcix7AQ.wallet_passbook_transaction), transaction);
        TmoYce tmoYce = new TmoYce();
        tmoYce.setArguments(bundle);
        tmoYce.eKMa02P(new MY3jR(position));
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            tmoYce.show(fragmentManager, TmoYce.class.getSimpleName());
        }
    }

    public final String zECWbFJ(String txnType) {
        int iHashCode = txnType.hashCode();
        if (iHashCode == -917504720) {
            return !txnType.equals(CJRConstants.CREDIT_ADDED) ? "all" : CJRConstants.TAB_ADDED;
        }
        if (iHashCode != 2159) {
            return (iHashCode == 2190 && txnType.equals("DR")) ? CJRConstants.TAB_PAID : "all";
        }
        return !txnType.equals("CR") ? "all" : "received";
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Runnable {
        public final /* synthetic */ Ref.ObjectRef njNibPNp;
        public final /* synthetic */ Kzoay5 vo5p9AUA;

        public LNd998w(Ref.ObjectRef objectRef, Kzoay5 kzoay5) {
            this.njNibPNp = objectRef;
            this.vo5p9AUA = kzoay5;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            LinearLayout linearLayout = (LinearLayout) this.njNibPNp.element;
            if (linearLayout != null && linearLayout.getVisibility() == 0 && this.vo5p9AUA.isAdded()) {
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.vo5p9AUA.getContext(), W4ATocO.wallet_pass_save_tag_banner_up);
                ((LinearLayout) this.njNibPNp.element).startAnimation(animationLoadAnimation);
                animationLoadAnimation.setAnimationListener(new MY3jR(this.njNibPNp));
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Animation.AnimationListener {
            public final /* synthetic */ Ref.ObjectRef njNibPNp;

            public MY3jR(Ref.ObjectRef objectRef) {
                this.njNibPNp = objectRef;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                ((LinearLayout) this.njNibPNp.element).setVisibility(8);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        }
    }
}
