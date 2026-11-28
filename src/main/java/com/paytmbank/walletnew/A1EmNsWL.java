package com.paytmbank.walletnew;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.beans.CJRSubWallet;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.passbook.genericPassbook.fragment.PassbookL2Fragment;
import com.paytmbank.walletnew.passbook.main.entity.MultiSubWallet;
import com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity;
import com.paytmbank.walletnew.passbook.transactionDetail.RecentTransactionsActivity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.passbook.utility.CirclePageIndicator;
import com.paytmbank.walletnew.passbook.utility.PassbookType;
import com.paytmbank.walletnew.walletwrapper.WalletRoboTextView;
import java.io.Serializable;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.crypto.NoSuchPaddingException;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class A1EmNsWL extends CZlp1HN8 implements JUsjZy.RFQ3AA8 {
    public final int dUI84;
    public final Context ivfTYNl;
    public String jAM6dcNA;
    public Fragment mTWLV;
    public HQRREN oZ7qYn;
    public final AppCompatActivity osx7Pl0E;
    public View q1ORKN;
    public ArrayList qLLw0g;
    public int rJCQt16;
    public SKLHgO6 rjljd6i;
    public androidx.lifecycle.AfGFIA rtsRj;
    public ArrayList uTIfLNK0;
    public boolean uYRSwDm;
    public JUsjZy yxejkub;
    public HQRREN zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Ebkqb {
        public AAnYcst() {
        }

        @Override // com.paytmbank.walletnew.Ebkqb
        public void a(String str) {
            A1EmNsWL.this.mK94T();
            A1EmNsWL.this.oqgjooY();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements SKLHgO6 {
        public LNd998w() {
        }

        @Override // com.paytmbank.walletnew.SKLHgO6
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            androidx.lifecycle.AfGFIA afGFIA = A1EmNsWL.this.rtsRj;
            if (afGFIA != null) {
                afGFIA.postValue(new DztMZac(Rd6mON.ERROR, pBNetworkDataModel, pBNetworkCustomError));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Ebkqb {
        public MY3jR() {
        }

        @Override // com.paytmbank.walletnew.Ebkqb
        public void a(String str) {
            A1EmNsWL.this.mK94T();
            A1EmNsWL.this.oqgjooY();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements SKLHgO6 {
        public final /* synthetic */ Ref.ObjectRef njNibPNp;

        public RFQ3AA8(Ref.ObjectRef objectRef) {
            this.njNibPNp = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.paytmbank.walletnew.SKLHgO6
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            ((androidx.lifecycle.AfGFIA) this.njNibPNp.element).postValue(new DztMZac(Rd6mON.ERROR, pBNetworkDataModel, pBNetworkCustomError));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A1EmNsWL(Context context, AppCompatActivity activity, int i10) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.ivfTYNl = context;
        this.osx7Pl0E = activity;
        this.dUI84 = i10;
        this.qLLw0g = new ArrayList();
        this.uYRSwDm = true;
        this.rtsRj = new androidx.lifecycle.AfGFIA();
    }

    private final String d3penA(String str) {
        try {
            String str2 = new SimpleDateFormat("hh:mm a").format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(str));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        } catch (Exception unused) {
            return str;
        }
    }

    public static final int eTQUrp(CJRSubWallet cJRSubWallet, CJRSubWallet cJRSubWallet2) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyy", Locale.US);
        try {
            return (int) (simpleDateFormat.parse(cJRSubWallet2.getMExpiry()).getTime() - simpleDateFormat.parse(cJRSubWallet.getMExpiry()).getTime());
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void egsKh(Ref.ObjectRef objectRef, A1EmNsWL a1EmNsWL, PBNetworkDataModel pBNetworkDataModel) throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String strB;
        List listA;
        if (pBNetworkDataModel instanceof FgkUs1) {
            ((androidx.lifecycle.AfGFIA) objectRef.element).setValue(new DztMZac(Rd6mON.SUCCESS, pBNetworkDataModel, null));
            XrElQq xrElQq = XrElQq.rtsRj;
            Context contextJAM6dcNA = a1EmNsWL.jAM6dcNA();
            FgkUs1 fgkUs1 = (FgkUs1) pBNetworkDataModel;
            WEiZIW wEiZIWA = fgkUs1.a();
            if (wEiZIWA == null || (strB = wEiZIWA.b()) == null) {
                strB = "";
            }
            xrElQq.lyNDS(contextJAM6dcNA, strB);
            WEiZIW wEiZIWA2 = fgkUs1.a();
            if (wEiZIWA2 != null && (listA = wEiZIWA2.a()) != null) {
                a1EmNsWL.uTIfLNK0 = (ArrayList) listA;
                a1EmNsWL.akPTh9t();
            }
            a1EmNsWL.f4bPf(0);
            Fragment fragment = a1EmNsWL.mTWLV;
            VOUjdkGw vOUjdkGw = fragment instanceof VOUjdkGw ? (VOUjdkGw) fragment : null;
            if (vOUjdkGw != null) {
                vOUjdkGw.ekiPo();
            }
        }
    }

    public static final void fk0tr(AppCompatActivity appCompatActivity) {
        View viewFindViewById = appCompatActivity.findViewById(IN53Wicu.action_passbook_search_new);
        if (viewFindViewById != null) {
            UyXz6Ev.eszJ2B0a(viewFindViewById, appCompatActivity.getString(KOcix7AQ.pb_wallet_accessibility_wallet_passbook_search_button_desc), appCompatActivity.getString(KOcix7AQ.pb_wallet_accessibility_wallet_passbook_search_button_action));
        }
        View viewFindViewById2 = appCompatActivity.findViewById(IN53Wicu.action_passbook_search);
        if (viewFindViewById2 != null) {
            UyXz6Ev.eszJ2B0a(viewFindViewById2, appCompatActivity.getString(KOcix7AQ.pb_wallet_accessibility_wallet_passbook_search_button_desc), appCompatActivity.getString(KOcix7AQ.pb_wallet_accessibility_wallet_passbook_search_button_action));
        }
    }

    public static final void gA0EO(View view, View view2) {
        ((LinearLayout) view.findViewById(IN53Wicu.tagSavedLl)).setVisibility(8);
    }

    private final String sVizei(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -917504720) {
            return !str.equals(CJRConstants.CREDIT_ADDED) ? "all" : CJRConstants.TAB_ADDED;
        }
        if (iHashCode != 2159) {
            return (iHashCode == 2190 && str.equals("DR")) ? CJRConstants.TAB_PAID : "all";
        }
        return !str.equals("CR") ? "all" : "received";
    }

    private final String wtGiK9b(String str) {
        try {
            String str2 = new SimpleDateFormat("dd MMM yyyy").format(new SimpleDateFormat("yyyy-MM-dd").parse(str));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            String upperCase = str2.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return upperCase;
        } catch (Exception unused) {
            return str;
        }
    }

    public static final void z3luKc(A1EmNsWL a1EmNsWL, PBNetworkDataModel pBNetworkDataModel) {
        if (pBNetworkDataModel instanceof QpOuCt) {
            QpOuCt qpOuCt = (QpOuCt) pBNetworkDataModel;
            ArrayList<PBCJRTransaction> mTransactionList = qpOuCt.f2854g;
            Intrinsics.checkNotNullExpressionValue(mTransactionList, "mTransactionList");
            a1EmNsWL.rrOpSI(mTransactionList);
            JUsjZy jUsjZy = a1EmNsWL.yxejkub;
            if (jUsjZy != null) {
                jUsjZy.uTIfLNK0(a1EmNsWL.qLLw0g);
            }
            androidx.lifecycle.AfGFIA afGFIA = a1EmNsWL.rtsRj;
            if (afGFIA != null) {
                afGFIA.postValue(new DztMZac(Rd6mON.SUCCESS, pBNetworkDataModel, null));
            }
            ArrayList<PBCJRTransaction> arrayList = qpOuCt.f2854g;
            if (arrayList != null) {
                a1EmNsWL.rJCQt16 += arrayList.size();
            }
        }
    }

    @Override // com.paytmbank.walletnew.JUsjZy.RFQ3AA8
    public void aNB31q(int i10, PBCJRTransaction transaction) {
        Intent intent;
        Intent intent2;
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intent intent3 = new Intent(this.ivfTYNl, (Class<?>) PassbookTransactionDetailsActivity.class);
        intent3.putExtra("passbook_detail_data", transaction);
        String mTxnType = transaction.getMTxnType();
        if (mTxnType == null) {
            mTxnType = "";
        }
        intent3.putExtra("EXTENDED_TXN_INFO", sVizei(mTxnType));
        AppCompatActivity appCompatActivity = this.osx7Pl0E;
        intent3.putExtra("sub_wallet_type", (appCompatActivity == null || (intent2 = appCompatActivity.getIntent()) == null) ? null : Integer.valueOf(intent2.getIntExtra(CJRConstants.Passbook_TYPE, Integer.MIN_VALUE)));
        Context context = this.ivfTYNl;
        if (context != null) {
            context.startActivity(intent3);
        }
        if (this.dUI84 == PassbookType.LOYALTY_WALLET_TYPE_7.getValue() || this.dUI84 == PassbookType.LOYALTY_WALLET.getValue()) {
            AppCompatActivity appCompatActivity2 = this.osx7Pl0E;
            Serializable serializableExtra = (appCompatActivity2 == null || (intent = appCompatActivity2.getIntent()) == null) ? null : intent.getSerializableExtra(CJRConstants.PASS_FIRST_GAMES_KEY);
            if ((serializableExtra instanceof PassbookType ? (PassbookType) serializableExtra : null) == PassbookType.PAYTM_FIRST_GAMES_WALLET) {
                PassbookHelper.getImplListener().sendCustomGTMEvents(this.ivfTYNl, "passbook", "recents_clicked", "paytm first games", "", "/passbook/first-games", "WALLET");
            } else {
                PassbookHelper.getImplListener().sendCustomGTMEvents(this.ivfTYNl, "passbook", "recents_clicked", "loyalty wallet", "", "/passbook/loyalty-wallet", "WALLET");
            }
        }
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public RecyclerView.GU39Hcg aXYSYCVY(Ncz6mJ listener, RecyclerView rvEntries) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(rvEntries, "rvEntries");
        JUsjZy jUsjZy = this.yxejkub;
        if (jUsjZy == null) {
            jUsjZy = new JUsjZy(listener, this, this.dUI84);
        }
        this.yxejkub = jUsjZy;
        Intrinsics.checkNotNull(jUsjZy);
        rvEntries.addItemDecoration(new PAZki(jUsjZy));
        JUsjZy jUsjZy2 = this.yxejkub;
        Intrinsics.checkNotNull(jUsjZy2);
        return jUsjZy2;
    }

    public void akPTh9t() {
        FragmentManager supportFragmentManager;
        FragmentManager supportFragmentManager2;
        ArrayList<CJRSubWallet> subWalletList = wZvYQ().getSubWalletList();
        Intrinsics.checkNotNullExpressionValue(subWalletList, "getSubWalletList(...)");
        ArrayList arrayListJdF33N = jdF33N(subWalletList);
        yiLiUsMh(arrayListJdF33N);
        int iCeTXybVl = ceTXybVl(arrayListJdF33N);
        if (this.dUI84 != PassbookType.GIFT_VOUCHER.getValue() && this.dUI84 != PassbookType.TOLL.getValue() && this.uTIfLNK0 != null) {
            AppCompatActivity appCompatActivity = this.osx7Pl0E;
            Fragment fragmentYRhi0ouT = (appCompatActivity == null || (supportFragmentManager2 = appCompatActivity.getSupportFragmentManager()) == null) ? null : supportFragmentManager2.yRhi0ouT(IN53Wicu.l2Fragment);
            PassbookL2Fragment passbookL2Fragment = fragmentYRhi0ouT instanceof PassbookL2Fragment ? (PassbookL2Fragment) fragmentYRhi0ouT : null;
            if (passbookL2Fragment != null) {
                ((LinearLayout) passbookL2Fragment.getMView().findViewById(IN53Wicu.multipleSubWalletLayout)).setVisibility(0);
                Pjwub pjwub = new Pjwub(this.ivfTYNl, arrayListJdF33N);
                View mView = passbookL2Fragment.getMView();
                int i10 = IN53Wicu.multipleSubWalletPager;
                ((ViewPager) mView.findViewById(i10)).setAdapter(pjwub);
                View mView2 = passbookL2Fragment.getMView();
                int i11 = IN53Wicu.pageIndicator;
                ((CirclePageIndicator) mView2.findViewById(i11)).setViewPager((ViewPager) passbookL2Fragment.getMView().findViewById(i10));
                if (iCeTXybVl > -1) {
                    ((ViewPager) passbookL2Fragment.getMView().findViewById(i10)).setCurrentItem(iCeTXybVl, true);
                }
                if (arrayListJdF33N.size() > 1) {
                    ((CirclePageIndicator) passbookL2Fragment.getMView().findViewById(i11)).setVisibility(0);
                } else {
                    ((CirclePageIndicator) passbookL2Fragment.getMView().findViewById(i11)).setVisibility(8);
                }
            }
        }
        if (this.dUI84 == PassbookType.TOLL.getValue()) {
            AppCompatActivity appCompatActivity2 = this.osx7Pl0E;
            Fragment fragmentYRhi0ouT2 = (appCompatActivity2 == null || (supportFragmentManager = appCompatActivity2.getSupportFragmentManager()) == null) ? null : supportFragmentManager.yRhi0ouT(IN53Wicu.l2Fragment);
            PassbookL2Fragment passbookL2Fragment2 = fragmentYRhi0ouT2 instanceof PassbookL2Fragment ? (PassbookL2Fragment) fragmentYRhi0ouT2 : null;
            if (passbookL2Fragment2 != null) {
                View mView3 = passbookL2Fragment2.getMView();
                int i12 = IN53Wicu.walletSubTitle;
                WalletRoboTextView walletRoboTextView = (WalletRoboTextView) mView3.findViewById(i12);
                if (walletRoboTextView != null) {
                    walletRoboTextView.setVisibility(0);
                }
                WalletRoboTextView walletRoboTextView2 = (WalletRoboTextView) passbookL2Fragment2.getMView().findViewById(i12);
                if (walletRoboTextView2 != null) {
                    walletRoboTextView2.setText(KOcix7AQ.wallet_passbook_toll_tag_payments);
                }
            }
        }
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public boolean bsO5Vo() {
        return this.uYRSwDm;
    }

    public final void bzHsCEa(int i10) throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        HQRREN hqrren;
        HQRREN hqrren2;
        if (this.oZ7qYn == null || this.rjljd6i == null) {
            return;
        }
        if (AuAu3wwL.eszJ2B0a.eszJ2B0a(jAM6dcNA())) {
            AQlgAz aQlgAz = AQlgAz.eszJ2B0a;
            Context contextJAM6dcNA = jAM6dcNA();
            int i11 = this.dUI84;
            String str = this.jAM6dcNA;
            String str2 = str == null ? "" : str;
            String strHOK23P5 = hOK23P5(i10);
            HQRREN hqrren3 = this.oZ7qYn;
            if (hqrren3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("txnSuccessListener");
                hqrren2 = null;
            } else {
                hqrren2 = hqrren3;
            }
            SKLHgO6 sKLHgO6 = this.rjljd6i;
            Intrinsics.checkNotNull(sKLHgO6);
            aQlgAz.zDWsfFRp(contextJAM6dcNA, i11, str2, strHOK23P5, hqrren2, sKLHgO6, this.rJCQt16);
            return;
        }
        AQlgAz aQlgAz2 = AQlgAz.eszJ2B0a;
        Context contextJAM6dcNA2 = jAM6dcNA();
        int i12 = this.dUI84;
        String str3 = this.jAM6dcNA;
        String str4 = str3 == null ? "" : str3;
        String strHOK23P6 = hOK23P5(i10);
        HQRREN hqrren4 = this.oZ7qYn;
        if (hqrren4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("txnSuccessListener");
            hqrren = null;
        } else {
            hqrren = hqrren4;
        }
        SKLHgO6 sKLHgO7 = this.rjljd6i;
        Intrinsics.checkNotNull(sKLHgO7);
        aQlgAz2.aXYSYCVY(contextJAM6dcNA2, i12, str4, strHOK23P6, hqrren, sKLHgO7, this.rJCQt16);
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public void c1pvtY() {
        Intent intent;
        AppCompatActivity appCompatActivity = this.osx7Pl0E;
        Serializable serializableExtra = (appCompatActivity == null || (intent = appCompatActivity.getIntent()) == null) ? null : intent.getSerializableExtra(CJRConstants.PASS_FIRST_GAMES_KEY);
        if ((serializableExtra instanceof PassbookType ? (PassbookType) serializableExtra : null) == PassbookType.PAYTM_FIRST_GAMES_WALLET) {
            PassbookHelper.getImplListener().sendOpenScreenWithDeviceInfoWST("/uth_passbook_myaccounts/first_games", "WALLET", this.ivfTYNl);
        } else if (this.dUI84 == PassbookType.LOYALTY_WALLET_TYPE_7.getValue() || this.dUI84 == PassbookType.LOYALTY_WALLET.getValue()) {
            PassbookHelper.getImplListener().sendOpenScreenWithDeviceInfoWST("/uth_passbook_myaccounts/loyalty_wallet", "WALLET", this.ivfTYNl);
        }
    }

    public final int ceTXybVl(ArrayList arrayList) {
        int i10;
        CJRSubWallet cJRSubWallet;
        int intExtra = this.osx7Pl0E.getIntent().getIntExtra("clicked_wallet_id", -1);
        String stringExtra = this.osx7Pl0E.getIntent().getStringExtra(CJRConstants.CLICKED_WALLET_ISSUER_ID);
        if (arrayList != null) {
            int size = arrayList.size();
            i10 = -1;
            for (int i11 = 0; i11 < size; i11++) {
                CJRSubWallet cJRSubWallet2 = (CJRSubWallet) arrayList.get(i11);
                if (cJRSubWallet2 != null && cJRSubWallet2.getMId() == intExtra && !TextUtils.isEmpty(stringExtra) && Intrinsics.areEqual(stringExtra, ((CJRSubWallet) arrayList.get(i11)).getMIssuerId())) {
                    this.jAM6dcNA = ((CJRSubWallet) arrayList.get(i11)).getSubWalletName();
                    return i11;
                }
                if (((CJRSubWallet) arrayList.get(i11)).getMId() == intExtra) {
                    this.jAM6dcNA = ((CJRSubWallet) arrayList.get(i11)).getSubWalletName();
                    i10 = i11;
                }
            }
        } else {
            i10 = -1;
        }
        if (i10 > -1) {
            this.jAM6dcNA = (arrayList == null || (cJRSubWallet = (CJRSubWallet) arrayList.get(i10)) == null) ? null : cJRSubWallet.getSubWalletName();
        }
        return i10;
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public void dUI84(Menu menu, MenuInflater menuInflater) {
        MenuItem menuItemFindItem;
        MenuItem menuItemFindItem2;
        super.dUI84(menu, menuInflater);
        if (this.dUI84 != PassbookType.GIFT_VOUCHER.getValue()) {
            if (menuInflater != null) {
                menuInflater.inflate(BdD6v.wallet_pass_passbookmenu, menu);
            }
            if (menu != null && (menuItemFindItem2 = menu.findItem(IN53Wicu.action_passbook_search)) != null) {
                menuItemFindItem2.setVisible(false);
            }
            if (menu != null && (menuItemFindItem = menu.findItem(IN53Wicu.action_how_it_works_bs_info)) != null) {
                menuItemFindItem.setVisible(true);
            }
            final AppCompatActivity appCompatActivity = this.osx7Pl0E;
            appCompatActivity.getWindow().getDecorView().post(new Runnable() { // from class: com.paytmbank.walletnew.KeEzd6Yp
                @Override // java.lang.Runnable
                public final void run() {
                    A1EmNsWL.fk0tr(appCompatActivity);
                }
            });
        }
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public synchronized androidx.lifecycle.ZKBAd eszJ2B0a(int i10) {
        try {
            this.rtsRj = new androidx.lifecycle.AfGFIA();
            this.rjljd6i = new LNd998w();
            this.oZ7qYn = new HQRREN() { // from class: com.paytmbank.walletnew.JnxaAci
                @Override // com.paytmbank.walletnew.HQRREN
                public final void onResponse(Object obj) {
                    A1EmNsWL.z3luKc(this.njNibPNp, (PBNetworkDataModel) obj);
                }
            };
            if (this.uYRSwDm) {
                f4bPf(i10);
            } else {
                androidx.lifecycle.AfGFIA afGFIA = this.rtsRj;
                if (afGFIA != null) {
                    afGFIA.postValue(new DztMZac(Rd6mON.SUCCESS, null, null));
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.rtsRj;
    }

    public final void f4bPf(int i10) throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String str = this.jAM6dcNA;
        if (str == null || str.length() == 0) {
            return;
        }
        bzHsCEa(i10);
    }

    @Override // com.paytmbank.walletnew.JUsjZy.RFQ3AA8
    public void fIz14cTt(int i10, PBCJRTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intent intent = new Intent(this.ivfTYNl, (Class<?>) RecentTransactionsActivity.class);
        intent.putExtra("data", transaction);
        intent.putExtra("index", i10);
        this.ivfTYNl.startActivity(intent);
    }

    public final String gOqrBax(int i10) {
        if (i10 == 1) {
            return "PAID";
        }
        if (i10 == 2) {
            return p497q7.SFMiYa.TYPE_DIGITAL_GOLD_RECEIVED_UPPER;
        }
        if (i10 != 3) {
            return i10 != 4 ? "ALL" : "ON_HOLD";
        }
        return p497q7.SFMiYa.TYPE_DIGITAL_GOLD_ADDED;
    }

    public final String hOK23P5(int i10) {
        return this.dUI84 == PassbookType.GIFT_VOUCHER.getValue() ? sgXstV(i10) : gOqrBax(i10);
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public void ivfTYNl(int i10, Runnable fetchTransactionCallable) {
        Intrinsics.checkNotNullParameter(fetchTransactionCallable, "fetchTransactionCallable");
        sMxPLer();
        fetchTransactionCallable.run();
    }

    public final AppCompatActivity jNLC3lHE() {
        return this.osx7Pl0E;
    }

    public final ArrayList jdF33N(ArrayList arrayList) {
        if (this.dUI84 != PassbookType.LOYALTY_WALLET.getValue() && this.dUI84 != PassbookType.LOYALTY_WALLET_TYPE_7.getValue() && this.dUI84 != PassbookType.ALLOWALANCE_WALLET.getValue()) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i10 = 0;
        for (Object obj : arrayList) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            CJRSubWallet cJRSubWallet = (CJRSubWallet) obj;
            if (CollectionsKt.contains(arrayList2, cJRSubWallet.getMIssuerId())) {
                ((CJRSubWallet) CollectionsKt.last((List) arrayList3)).setBalance(((CJRSubWallet) CollectionsKt.last((List) arrayList3)).getMBalance() + cJRSubWallet.getMBalance());
            } else {
                arrayList3.add(cJRSubWallet);
                String mIssuerId = cJRSubWallet.getMIssuerId();
                if (mIssuerId != null) {
                    arrayList2.add(mIssuerId);
                }
            }
            i10 = i11;
        }
        return arrayList3;
    }

    public final Context kOOHmYh() {
        return this.ivfTYNl;
    }

    @Override // com.paytmbank.walletnew.JUsjZy.RFQ3AA8
    public void m7KrVcu(int i10, PBCJRTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Bundle bundle = new Bundle();
        bundle.putString(jAM6dcNA().getString(KOcix7AQ.wallet_passbook_pass_title), jAM6dcNA().getString(KOcix7AQ.wallet_passbook_tag_this_payment));
        bundle.putSerializable(jAM6dcNA().getString(KOcix7AQ.wallet_passbook_transaction), transaction);
        TmoYce tmoYce = new TmoYce();
        tmoYce.setArguments(bundle);
        tmoYce.eKMa02P(new AAnYcst());
        tmoYce.show(this.osx7Pl0E.getSupportFragmentManager(), TmoYce.class.getSimpleName());
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public void mK94T() {
        JUsjZy jUsjZy = this.yxejkub;
        if (jUsjZy != null) {
            jUsjZy.notifyDataSetChanged();
        }
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public String[] mTWLV() {
        return this.dUI84 == PassbookType.GIFT_VOUCHER.getValue() ? jAM6dcNA().getResources().getStringArray(OSWQdga.wallet_passbook_tabs_gift_voucher) : jAM6dcNA().getResources().getStringArray(OSWQdga.wallet_passbook_tabs);
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public int n84TFkA9() {
        return this.qLLw0g.size();
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public void oZ7qYn(MenuItem menuItem) {
        super.oZ7qYn(menuItem);
        if (menuItem == null || menuItem.getItemId() != IN53Wicu.action_how_it_works_bs_info) {
            return;
        }
        ArrayList arrayList = this.uTIfLNK0;
        if (arrayList == null) {
            Toast.makeText(this.ivfTYNl, "Please Wait", 0).show();
            return;
        }
        int iCeTXybVl = ceTXybVl(arrayList);
        if (iCeTXybVl > -1) {
            LV4CzgpJ.Companion companion = LV4CzgpJ.INSTANCE;
            Object obj = arrayList.get(iCeTXybVl);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            FragmentManager supportFragmentManager = this.osx7Pl0E.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            companion.eLbhX59K((CJRSubWallet) obj, supportFragmentManager);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, android.widget.LinearLayout] */
    public final void oqgjooY() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        View view = this.q1ORKN;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentView");
            view = null;
        }
        objectRef.element = (LinearLayout) view.findViewById(IN53Wicu.tagSavedLl);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.ivfTYNl, W4ATocO.wallet_pass_text_scroll_top_to_bottom);
        LinearLayout linearLayout = (LinearLayout) objectRef.element;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        LinearLayout linearLayout2 = (LinearLayout) objectRef.element;
        if (linearLayout2 != null) {
            linearLayout2.startAnimation(animationLoadAnimation);
        }
        new Handler().postDelayed(new N1vNRFSd(objectRef, this), p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY);
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public void osx7Pl0E(Context context, View viewId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewId, "viewId");
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public String oyaOvpOs() {
        int i10 = this.dUI84;
        PassbookType passbookType = PassbookType.LOYALTY_WALLET_TYPE_7;
        if (i10 == passbookType.getValue()) {
            String walletName = passbookType.getWalletName();
            Intrinsics.checkNotNullExpressionValue(walletName, "getWalletName(...)");
            return walletName;
        }
        PassbookType passbookType2 = PassbookType.LOYALTY_WALLET;
        if (i10 == passbookType2.getValue()) {
            String walletName2 = passbookType2.getWalletName();
            Intrinsics.checkNotNullExpressionValue(walletName2, "getWalletName(...)");
            return walletName2;
        }
        PassbookType passbookType3 = PassbookType.ALLOWALANCE_WALLET;
        if (i10 == passbookType3.getValue()) {
            String walletName3 = passbookType3.getWalletName();
            Intrinsics.checkNotNullExpressionValue(walletName3, "getWalletName(...)");
            return walletName3;
        }
        if (i10 == PassbookType.FOOD_WALLET.getValue()) {
            String string = this.ivfTYNl.getString(KOcix7AQ.wallet_passbook_food_wallet);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (i10 == PassbookType.GIFT_VOUCHER.getValue()) {
            String string2 = this.ivfTYNl.getString(KOcix7AQ.wallet_passbook_gift_voucher);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (i10 != PassbookType.TOLL.getValue()) {
            return "";
        }
        String string3 = this.ivfTYNl.getString(KOcix7AQ.wallet_passbook_fastag);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public void q1ORKN(Throwable th2) {
        LiQxZ8 liQxZ8 = LiQxZ8.eszJ2B0a;
        Context context = this.ivfTYNl;
        liQxZ8.eLbhX59K(context instanceof Activity ? (Activity) context : null, th2, A1EmNsWL.class.getSimpleName());
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public void qLLw0g(TextView mBalanceTitleText) {
        Intrinsics.checkNotNullParameter(mBalanceTitleText, "mBalanceTitleText");
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public Pair rJCQt16() {
        if (this.dUI84 == PassbookType.GIFT_VOUCHER.getValue()) {
            String string = jAM6dcNA().getString(KOcix7AQ.wallet_passbook_wallet_filter_tran);
            String[] stringArray = jAM6dcNA().getResources().getStringArray(OSWQdga.wallet_passbook_tabs_gift_voucher);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            return new Pair(string, ArraysKt.toCollection(stringArray, new ArrayList()));
        }
        String[] stringArray2 = jAM6dcNA().getResources().getStringArray(OSWQdga.wallet_passbook_tabs);
        Intrinsics.checkNotNullExpressionValue(stringArray2, "getStringArray(...)");
        return new Pair(jAM6dcNA().getString(KOcix7AQ.wallet_passbook_wallet_filter_tran), (ArrayList) ArraysKt.toCollection(stringArray2, new ArrayList()));
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public void rjljd6i(final View view) {
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        this.q1ORKN = view;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentView");
            view2 = null;
        } else {
            view2 = view;
        }
        ((TextView) view2.findViewById(IN53Wicu.okTv)).setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.SvaBAkIt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                A1EmNsWL.gA0EO(view, view3);
            }
        });
    }

    public final void rrOpSI(ArrayList arrayList) {
        String mTxnDate;
        if (arrayList.size() == 0) {
            this.uYRSwDm = false;
        }
        if (this.qLLw0g.size() <= 0 || (mTxnDate = ((PBCJRTransaction) CollectionsKt.last((List) this.qLLw0g)).getMTxnDate()) == null) {
            mTxnDate = "";
        }
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            PBCJRTransaction pBCJRTransaction = (PBCJRTransaction) next;
            String mTxnDate2 = pBCJRTransaction.getMTxnDate();
            if (mTxnDate2 == null) {
                mTxnDate2 = "";
            }
            String strWtGiK9b = wtGiK9b(mTxnDate2);
            if (this.qLLw0g.size() == 0 || !StringsKt.equals(strWtGiK9b, mTxnDate, true)) {
                this.qLLw0g.add(new LIHzAH(strWtGiK9b));
            }
            String mTxnDate3 = pBCJRTransaction.getMTxnDate();
            if (mTxnDate3 == null) {
                mTxnDate3 = "";
            }
            pBCJRTransaction.setFormattedTxnTime(d3penA(mTxnDate3));
            pBCJRTransaction.setmTxnDate(strWtGiK9b);
            this.qLLw0g.add(pBCJRTransaction);
            mTxnDate = strWtGiK9b;
        }
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public Drawable rtsRj() {
        return fc6oya3h.RFQ3AA8.osx7Pl0E(this.ivfTYNl, VxC6IxVA.wallet_pass_payments_bank_logo);
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public void sMxPLer() {
        this.uYRSwDm = true;
        this.rJCQt16 = 0;
        ArrayList arrayList = this.qLLw0g;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    public final String sgXstV(int i10) {
        if (i10 == 0) {
            return "ALL";
        }
        if (i10 != 1) {
            return i10 != 2 ? "ALL" : p497q7.SFMiYa.TYPE_DIGITAL_GOLD_ADDED;
        }
        return "PAID";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, androidx.lifecycle.AfGFIA] */
    @Override // com.paytmbank.walletnew.NhWfWlu
    public androidx.lifecycle.ZKBAd uTIfLNK0() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new androidx.lifecycle.AfGFIA();
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(objectRef);
        this.zPJpxWz = new HQRREN() { // from class: com.paytmbank.walletnew.DfHk7
            @Override // com.paytmbank.walletnew.HQRREN
            public final void onResponse(Object obj) throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                A1EmNsWL.egsKh(objectRef, this, (PBNetworkDataModel) obj);
            }
        };
        AQlgAz aQlgAz = AQlgAz.eszJ2B0a;
        Context contextJAM6dcNA = jAM6dcNA();
        HQRREN hqrren = this.zPJpxWz;
        if (hqrren == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fetchBalanceResponseHandler");
            hqrren = null;
        }
        aQlgAz.osx7Pl0E(contextJAM6dcNA, hqrren, rfq3aa8);
        return (androidx.lifecycle.ZKBAd) objectRef.element;
    }

    public final MultiSubWallet wZvYQ() {
        MultiSubWallet multiSubWallet = new MultiSubWallet(this.dUI84, false);
        ArrayList arrayList = this.uTIfLNK0;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((CJRSubWallet) arrayList.get(i10)).getMSubWalletType() == this.dUI84) {
                    multiSubWallet.addSubWallet((CJRSubWallet) arrayList.get(i10));
                }
            }
        }
        return multiSubWallet;
    }

    @Override // com.paytmbank.walletnew.JUsjZy.RFQ3AA8
    public void ydGaB1bU(int i10, PBCJRTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Bundle bundle = new Bundle();
        bundle.putString(jAM6dcNA().getString(KOcix7AQ.wallet_passbook_pass_title), jAM6dcNA().getString(KOcix7AQ.wallet_passbook_tag_this_payment));
        bundle.putSerializable(jAM6dcNA().getString(KOcix7AQ.wallet_passbook_transaction), transaction);
        TmoYce tmoYce = new TmoYce();
        tmoYce.setArguments(bundle);
        tmoYce.eKMa02P(new MY3jR());
        tmoYce.show(this.osx7Pl0E.getSupportFragmentManager(), TmoYce.class.getSimpleName());
    }

    public final void yiLiUsMh(ArrayList arrayList) {
        CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.paytmbank.walletnew.O4Wup9pT
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return A1EmNsWL.eTQUrp((CJRSubWallet) obj, (CJRSubWallet) obj2);
            }
        });
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public Fragment yxejkub() {
        Fragment vOUjdkGw;
        if (this.dUI84 == PassbookType.GIFT_VOUCHER.getValue()) {
            vOUjdkGw = new VOUjdkGw();
        } else {
            Bundle bundle = new Bundle();
            bundle.putInt(jAM6dcNA().getString(KOcix7AQ.wallet_passbook_type), this.dUI84);
            I1KGSb0S i1KGSb0S = new I1KGSb0S();
            i1KGSb0S.setArguments(bundle);
            vOUjdkGw = i1KGSb0S;
        }
        this.mTWLV = vOUjdkGw;
        Intrinsics.checkNotNull(vOUjdkGw);
        return vOUjdkGw;
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public void zDWsfFRp(int i10, int i11, Intent intent) {
        super.zDWsfFRp(i10, i11, intent);
        if (i10 == 127 || i10 == 128 || i10 == 1234) {
            FragmentManager supportFragmentManager = this.osx7Pl0E.getSupportFragmentManager();
            int i12 = IN53Wicu.l2Fragment;
            Fragment fragmentYRhi0ouT = supportFragmentManager.yRhi0ouT(i12);
            PassbookL2Fragment passbookL2Fragment = fragmentYRhi0ouT instanceof PassbookL2Fragment ? (PassbookL2Fragment) fragmentYRhi0ouT : null;
            if (passbookL2Fragment != null) {
                passbookL2Fragment.fetchBalance();
            }
            sMxPLer();
            Fragment fragmentYRhi0ouT2 = this.osx7Pl0E.getSupportFragmentManager().yRhi0ouT(i12);
            PassbookL2Fragment passbookL2Fragment2 = fragmentYRhi0ouT2 instanceof PassbookL2Fragment ? (PassbookL2Fragment) fragmentYRhi0ouT2 : null;
            if (passbookL2Fragment2 != null) {
                passbookL2Fragment2.fetchTransactions();
            }
        }
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public void zPJpxWz(FrameLayout pbBannerContainer) {
        Intrinsics.checkNotNullParameter(pbBannerContainer, "pbBannerContainer");
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Runnable {
        public final /* synthetic */ Ref.ObjectRef njNibPNp;
        public final /* synthetic */ A1EmNsWL vo5p9AUA;

        public N1vNRFSd(Ref.ObjectRef objectRef, A1EmNsWL a1EmNsWL) {
            this.njNibPNp = objectRef;
            this.vo5p9AUA = a1EmNsWL;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            FragmentManager supportFragmentManager;
            LinearLayout linearLayout = (LinearLayout) this.njNibPNp.element;
            if (linearLayout == null || linearLayout.getVisibility() != 0) {
                return;
            }
            AppCompatActivity appCompatActivityJNLC3lHE = this.vo5p9AUA.jNLC3lHE();
            if (((appCompatActivityJNLC3lHE == null || (supportFragmentManager = appCompatActivityJNLC3lHE.getSupportFragmentManager()) == null) ? null : supportFragmentManager.yRhi0ouT(IN53Wicu.l2Fragment)) != null) {
                Fragment fragmentYRhi0ouT = this.vo5p9AUA.jNLC3lHE().getSupportFragmentManager().yRhi0ouT(IN53Wicu.l2Fragment);
                Intrinsics.checkNotNull(fragmentYRhi0ouT, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.genericPassbook.fragment.PassbookL2Fragment");
                if (((PassbookL2Fragment) fragmentYRhi0ouT).isAdded()) {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.vo5p9AUA.kOOHmYh(), W4ATocO.wallet_pass_save_tag_banner_up);
                    LinearLayout linearLayout2 = (LinearLayout) this.njNibPNp.element;
                    if (linearLayout2 != null) {
                        linearLayout2.startAnimation(animationLoadAnimation);
                    }
                    animationLoadAnimation.setAnimationListener(new MY3jR(this.njNibPNp));
                }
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
                LinearLayout linearLayout = (LinearLayout) this.njNibPNp.element;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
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
