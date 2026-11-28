package com.paytmbank.walletnew;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.beans.PBCJRLedgerV2;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.passbook.genericPassbook.fragment.PassbookL2Fragment;
import com.paytmbank.walletnew.passbook.search.PassbookSearchActivity;
import com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity;
import com.paytmbank.walletnew.passbook.transactionDetail.RecentTransactionsActivity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.passbook.utility.PassbookType;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.crypto.NoSuchPaddingException;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class VVpVRy extends CZlp1HN8 implements JUsjZy.RFQ3AA8 {
    public HQRREN dUI84;
    public final AppCompatActivity ivfTYNl;
    public ArrayList oZ7qYn;
    public HQRREN osx7Pl0E;
    public JUsjZy q1ORKN;
    public boolean qLLw0g;
    public View rjljd6i;
    public XMwSY uTIfLNK0;
    public int uYRSwDm;
    public MenuItem zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Ebkqb {
        public AAnYcst() {
        }

        @Override // com.paytmbank.walletnew.Ebkqb
        public void a(String str) {
            VVpVRy.this.mK94T();
            VVpVRy.this.sVizei();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements SKLHgO6 {
        public final /* synthetic */ Ref.ObjectRef njNibPNp;

        public LNd998w(Ref.ObjectRef objectRef) {
            this.njNibPNp = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.paytmbank.walletnew.SKLHgO6
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            ((androidx.lifecycle.AfGFIA) this.njNibPNp.element).postValue(new DztMZac(Rd6mON.ERROR, pBNetworkDataModel, pBNetworkCustomError));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Ebkqb {
        public MY3jR() {
        }

        @Override // com.paytmbank.walletnew.Ebkqb
        public void a(String str) {
            VVpVRy.this.mK94T();
            VVpVRy.this.sVizei();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements SKLHgO6 {
        public final /* synthetic */ androidx.lifecycle.AfGFIA njNibPNp;

        public RFQ3AA8(androidx.lifecycle.AfGFIA afGFIA) {
            this.njNibPNp = afGFIA;
        }

        @Override // com.paytmbank.walletnew.SKLHgO6
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            this.njNibPNp.postValue(new DztMZac(Rd6mON.ERROR, pBNetworkDataModel, pBNetworkCustomError));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VVpVRy(Context context, AppCompatActivity activity) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.ivfTYNl = activity;
        this.oZ7qYn = new ArrayList();
        this.qLLw0g = true;
    }

    public static final void gA0EO(androidx.lifecycle.AfGFIA afGFIA, PBNetworkDataModel pBNetworkDataModel) {
        if (pBNetworkDataModel instanceof FgkUs1) {
            afGFIA.postValue(new DztMZac(Rd6mON.SUCCESS, pBNetworkDataModel, null));
        }
    }

    public static final void jdF33N(AppCompatActivity appCompatActivity) {
        View viewFindViewById = appCompatActivity.findViewById(IN53Wicu.action_passbook_search_new);
        if (viewFindViewById != null) {
            UyXz6Ev.eszJ2B0a(viewFindViewById, appCompatActivity.getString(KOcix7AQ.pb_wallet_accessibility_wallet_passbook_search_button_desc), appCompatActivity.getString(KOcix7AQ.pb_wallet_accessibility_wallet_passbook_search_button_action));
        }
        View viewFindViewById2 = appCompatActivity.findViewById(IN53Wicu.action_passbook_search);
        if (viewFindViewById2 != null) {
            UyXz6Ev.eszJ2B0a(viewFindViewById2, appCompatActivity.getString(KOcix7AQ.pb_wallet_accessibility_wallet_passbook_search_button_desc), appCompatActivity.getString(KOcix7AQ.pb_wallet_accessibility_wallet_passbook_search_button_action));
        }
    }

    public static final void wtGiK9b(View view, View view2) {
        ((LinearLayout) view.findViewById(IN53Wicu.tagSavedLl)).setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void z3luKc(VVpVRy vVpVRy, Ref.ObjectRef objectRef, PBNetworkDataModel pBNetworkDataModel) {
        ArrayList<PBCJRTransaction> transactionList;
        if (pBNetworkDataModel instanceof QpOuCt) {
            ArrayList<PBCJRTransaction> arrayList = ((QpOuCt) pBNetworkDataModel).f2854g;
            if (arrayList != null) {
                vVpVRy.ceTXybVl(arrayList);
                JUsjZy jUsjZy = vVpVRy.q1ORKN;
                if (jUsjZy != null) {
                    jUsjZy.uTIfLNK0(vVpVRy.oZ7qYn);
                }
                ((androidx.lifecycle.AfGFIA) objectRef.element).postValue(new DztMZac(Rd6mON.SUCCESS, pBNetworkDataModel, null));
                vVpVRy.uYRSwDm += arrayList.size();
                return;
            }
            return;
        }
        if (!(pBNetworkDataModel instanceof PBCJRLedgerV2) || (transactionList = ((PBCJRLedgerV2) pBNetworkDataModel).getTransactionList()) == null) {
            return;
        }
        vVpVRy.ceTXybVl(transactionList);
        JUsjZy jUsjZy2 = vVpVRy.q1ORKN;
        if (jUsjZy2 != null) {
            jUsjZy2.uTIfLNK0(vVpVRy.oZ7qYn);
        }
        ((androidx.lifecycle.AfGFIA) objectRef.element).postValue(new DztMZac(Rd6mON.SUCCESS, pBNetworkDataModel, null));
        vVpVRy.uYRSwDm += transactionList.size();
    }

    @Override // com.paytmbank.walletnew.JUsjZy.RFQ3AA8
    public void aNB31q(int i10, PBCJRTransaction transaction) {
        Intent intent;
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intent intent2 = new Intent(jAM6dcNA(), (Class<?>) PassbookTransactionDetailsActivity.class);
        intent2.putExtra("passbook_detail_data", transaction);
        String mTxnType = transaction.getMTxnType();
        if (mTxnType == null) {
            mTxnType = "";
        }
        intent2.putExtra("EXTENDED_TXN_INFO", myMyVU(mTxnType));
        AppCompatActivity appCompatActivity = this.ivfTYNl;
        intent2.putExtra("sub_wallet_type", (appCompatActivity == null || (intent = appCompatActivity.getIntent()) == null) ? null : Integer.valueOf(intent.getIntExtra(CJRConstants.Passbook_TYPE, Integer.MIN_VALUE)));
        Context contextJAM6dcNA = jAM6dcNA();
        if (contextJAM6dcNA != null) {
            contextJAM6dcNA.startActivity(intent2);
        }
        PassbookHelper.getImplListener().sendCustomGTMEvents(jAM6dcNA(), "passbook", "recents_clicked", "wallet", "", "/passbook/wallet", "WALLET");
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public RecyclerView.GU39Hcg aXYSYCVY(Ncz6mJ listener, RecyclerView rvEntries) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(rvEntries, "rvEntries");
        JUsjZy jUsjZy = this.q1ORKN;
        if (jUsjZy == null) {
            jUsjZy = new JUsjZy(listener, this, PassbookType.PAYTM_WALLET.getValue());
        }
        this.q1ORKN = jUsjZy;
        Intrinsics.checkNotNull(jUsjZy);
        rvEntries.addItemDecoration(new PAZki(jUsjZy));
        JUsjZy jUsjZy2 = this.q1ORKN;
        Intrinsics.checkNotNull(jUsjZy2);
        return jUsjZy2;
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public boolean bsO5Vo() {
        return this.qLLw0g;
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public void c1pvtY() {
        PassbookHelper.getImplListener().sendOpenScreenWithDeviceInfoWST("/uth_passbook_myaccounts/Paytm_wallet", "WALLET", jAM6dcNA());
    }

    public final void ceTXybVl(ArrayList arrayList) {
        String mTxnDate;
        String mTxnDate2;
        if (arrayList.size() == 0) {
            this.qLLw0g = false;
        }
        if (this.oZ7qYn.size() <= 0 || (mTxnDate = ((PBCJRTransaction) CollectionsKt.last((List) this.oZ7qYn)).getMTxnDate()) == null) {
            mTxnDate = "";
        }
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            PBCJRTransaction pBCJRTransaction = (PBCJRTransaction) it2.next();
            if (pBCJRTransaction == null || (mTxnDate2 = pBCJRTransaction.getMTxnDate()) == null) {
                mTxnDate2 = "";
            }
            String strNyeBEo = nyeBEo(mTxnDate2);
            if (this.oZ7qYn.size() == 0 || !StringsKt.equals(strNyeBEo, mTxnDate, true)) {
                this.oZ7qYn.add(new LIHzAH(strNyeBEo));
            }
            if (pBCJRTransaction != null) {
                String mTxnDate3 = pBCJRTransaction.getMTxnDate();
                if (mTxnDate3 == null) {
                    mTxnDate3 = "";
                }
                pBCJRTransaction.setFormattedTxnTime(f4bPf(mTxnDate3));
            }
            if (pBCJRTransaction != null) {
                pBCJRTransaction.setmTxnDate(strNyeBEo);
            }
            if (pBCJRTransaction != null) {
                this.oZ7qYn.add(pBCJRTransaction);
            }
            mTxnDate = strNyeBEo;
        }
    }

    public final String d3penA(int i10) {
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

    @Override // com.paytmbank.walletnew.NhWfWlu
    public void dUI84(Menu menu, MenuInflater menuInflater) {
        super.dUI84(menu, menuInflater);
        if (menu != null) {
            if (menuInflater != null) {
                menuInflater.inflate(BdD6v.wallet_pass_passbookmenu, menu);
            }
            MenuItem menuItemFindItem = menu.findItem(IN53Wicu.action_passbook_search);
            if (menuItemFindItem != null) {
                menuItemFindItem.setVisible(false);
            }
            this.zPJpxWz = menu.findItem(IN53Wicu.action_passbook_search_new);
            final AppCompatActivity appCompatActivity = this.ivfTYNl;
            appCompatActivity.getWindow().getDecorView().post(new Runnable() { // from class: com.paytmbank.walletnew.JQAVH
                @Override // java.lang.Runnable
                public final void run() {
                    VVpVRy.jdF33N(appCompatActivity);
                }
            });
            MenuItem menuItem = this.zPJpxWz;
            if (menuItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSearchMenuItem");
                menuItem = null;
            }
            menuItem.setVisible(true);
        }
    }

    public final Bundle eTQUrp(PBCJRTransaction pBCJRTransaction) {
        Bundle bundle = new Bundle();
        bundle.putString(jAM6dcNA().getString(KOcix7AQ.wallet_passbook_pass_title), jAM6dcNA().getString(KOcix7AQ.wallet_passbook_tag_this_payment));
        bundle.putSerializable(jAM6dcNA().getString(KOcix7AQ.wallet_passbook_transaction), pBCJRTransaction);
        return bundle;
    }

    public final void egsKh(SKLHgO6 sKLHgO6, int i10) throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        HQRREN hqrren;
        HQRREN hqrren2;
        if (AuAu3wwL.eszJ2B0a.eszJ2B0a(jAM6dcNA())) {
            AQlgAz aQlgAz = AQlgAz.eszJ2B0a;
            Context contextJAM6dcNA = jAM6dcNA();
            int value = PassbookType.PAYTM_WALLET.getValue();
            String strD3penA = d3penA(i10);
            HQRREN hqrren3 = this.osx7Pl0E;
            if (hqrren3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("txnSuccessListener");
                hqrren2 = null;
            } else {
                hqrren2 = hqrren3;
            }
            aQlgAz.zDWsfFRp(contextJAM6dcNA, value, "PAYTM WALLET", strD3penA, hqrren2, sKLHgO6, this.uYRSwDm);
            return;
        }
        AQlgAz aQlgAz2 = AQlgAz.eszJ2B0a;
        Context contextJAM6dcNA2 = jAM6dcNA();
        int value2 = PassbookType.PAYTM_WALLET.getValue();
        String strD3penA2 = d3penA(i10);
        HQRREN hqrren4 = this.osx7Pl0E;
        if (hqrren4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("txnSuccessListener");
            hqrren = null;
        } else {
            hqrren = hqrren4;
        }
        aQlgAz2.aXYSYCVY(contextJAM6dcNA2, value2, "PAYTM WALLET", strD3penA2, hqrren, sKLHgO6, this.uYRSwDm);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, androidx.lifecycle.AfGFIA] */
    @Override // com.paytmbank.walletnew.NhWfWlu
    public synchronized androidx.lifecycle.ZKBAd eszJ2B0a(int i10) {
        final Ref.ObjectRef objectRef;
        try {
            objectRef = new Ref.ObjectRef();
            objectRef.element = new androidx.lifecycle.AfGFIA();
            LNd998w lNd998w = new LNd998w(objectRef);
            this.osx7Pl0E = new HQRREN() { // from class: com.paytmbank.walletnew.Bv3FS
                @Override // com.paytmbank.walletnew.HQRREN
                public final void onResponse(Object obj) {
                    VVpVRy.z3luKc(this.njNibPNp, objectRef, (PBNetworkDataModel) obj);
                }
            };
            if (this.qLLw0g) {
                egsKh(lNd998w, i10);
            } else {
                ((androidx.lifecycle.AfGFIA) objectRef.element).postValue(new DztMZac(Rd6mON.SUCCESS, null, null));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (androidx.lifecycle.ZKBAd) objectRef.element;
    }

    public final String f4bPf(String str) {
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

    @Override // com.paytmbank.walletnew.JUsjZy.RFQ3AA8
    public void fIz14cTt(int i10, PBCJRTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intent intent = new Intent(jAM6dcNA(), (Class<?>) RecentTransactionsActivity.class);
        intent.putExtra("data", transaction);
        intent.putExtra("index", i10);
        jAM6dcNA().startActivity(intent);
    }

    @Override // com.paytmbank.walletnew.JUsjZy.RFQ3AA8
    public void m7KrVcu(int i10, PBCJRTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        TmoYce tmoYce = new TmoYce();
        tmoYce.setArguments(eTQUrp(transaction));
        tmoYce.eKMa02P(new AAnYcst());
        tmoYce.show(this.ivfTYNl.getSupportFragmentManager(), TmoYce.class.getSimpleName());
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public void mK94T() {
        JUsjZy jUsjZy = this.q1ORKN;
        if (jUsjZy != null) {
            jUsjZy.notifyDataSetChanged();
        }
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public String[] mTWLV() {
        return jAM6dcNA().getResources().getStringArray(OSWQdga.wallet_passbook_tabs);
    }

    public final String myMyVU(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -917504720) {
            return !str.equals(CJRConstants.CREDIT_ADDED) ? "all" : CJRConstants.TAB_ADDED;
        }
        if (iHashCode != 2159) {
            return (iHashCode == 2190 && str.equals("DR")) ? CJRConstants.TAB_PAID : "all";
        }
        return !str.equals("CR") ? "all" : "received";
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public int n84TFkA9() {
        return this.oZ7qYn.size();
    }

    public final String nyeBEo(String str) {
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

    @Override // com.paytmbank.walletnew.NhWfWlu
    public void oZ7qYn(MenuItem menuItem) {
        super.oZ7qYn(menuItem);
        if (menuItem == null || menuItem.getItemId() != IN53Wicu.action_passbook_search_new) {
            return;
        }
        Intent intent = new Intent(jAM6dcNA(), (Class<?>) PassbookSearchActivity.class);
        intent.putExtra("title", jAM6dcNA().getResources().getString(KOcix7AQ.wallet_passbook_search));
        intent.putExtra("issearch", true);
        intent.putExtra("sub_wallet_type", PassbookType.PAYTM_WALLET.getValue());
        jAM6dcNA().startActivity(intent);
        PassbookHelper.getImplListener().sendCustomGTMEvents(jAM6dcNA(), "passbook", "wallet_search_clicked", null, "", "/passbook/wallet", "WALLET");
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public void osx7Pl0E(Context mContext, View viewId) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(viewId, "viewId");
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public String oyaOvpOs() {
        String string = jAM6dcNA().getString(KOcix7AQ.wallet_passbook_paytm_wallet);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public void q1ORKN(Throwable th2) {
        LiQxZ8.eszJ2B0a.eLbhX59K(this.ivfTYNl, th2, VVpVRy.class.getSimpleName());
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public void qLLw0g(TextView mBalanceTitleText) {
        Intrinsics.checkNotNullParameter(mBalanceTitleText, "mBalanceTitleText");
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public Pair rJCQt16() {
        String[] stringArray = jAM6dcNA().getResources().getStringArray(OSWQdga.wallet_passbook_tabs);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return new Pair(jAM6dcNA().getString(KOcix7AQ.wallet_passbook_wallet_filter_tran), (ArrayList) ArraysKt.toCollection(stringArray, new ArrayList()));
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public void rjljd6i(final View view) {
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        this.rjljd6i = view;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentView");
            view2 = null;
        } else {
            view2 = view;
        }
        ((TextView) view2.findViewById(IN53Wicu.okTv)).setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                VVpVRy.wtGiK9b(view, view3);
            }
        });
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public Drawable rtsRj() {
        return fc6oya3h.RFQ3AA8.osx7Pl0E(jAM6dcNA(), VxC6IxVA.wallet_pass_payments_bank_logo);
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public void sMxPLer() {
        this.qLLw0g = true;
        this.uYRSwDm = 0;
        ArrayList arrayList = this.oZ7qYn;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, android.widget.LinearLayout] */
    public final void sVizei() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        View view = this.rjljd6i;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentView");
            view = null;
        }
        objectRef.element = (LinearLayout) view.findViewById(IN53Wicu.tagSavedLl);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(jAM6dcNA(), W4ATocO.wallet_pass_text_scroll_top_to_bottom);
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

    public final AppCompatActivity sgXstV() {
        return this.ivfTYNl;
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public androidx.lifecycle.ZKBAd uTIfLNK0() {
        final androidx.lifecycle.AfGFIA afGFIA = new androidx.lifecycle.AfGFIA();
        try {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(afGFIA);
            this.dUI84 = new HQRREN() { // from class: com.paytmbank.walletnew.Lx1jI
                @Override // com.paytmbank.walletnew.HQRREN
                public final void onResponse(Object obj) {
                    VVpVRy.gA0EO(afGFIA, (PBNetworkDataModel) obj);
                }
            };
            AQlgAz aQlgAz = AQlgAz.eszJ2B0a;
            Context contextJAM6dcNA = jAM6dcNA();
            HQRREN hqrren = this.dUI84;
            if (hqrren == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fetchBalanceResponseHandler");
                hqrren = null;
            }
            aQlgAz.osx7Pl0E(contextJAM6dcNA, hqrren, rfq3aa8);
            return afGFIA;
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return afGFIA;
        }
    }

    @Override // com.paytmbank.walletnew.JUsjZy.RFQ3AA8
    public void ydGaB1bU(int i10, PBCJRTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        TmoYce tmoYce = new TmoYce();
        tmoYce.setArguments(eTQUrp(transaction));
        tmoYce.eKMa02P(new MY3jR());
        tmoYce.show(this.ivfTYNl.getSupportFragmentManager(), TmoYce.class.getSimpleName());
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public Fragment yxejkub() {
        XMwSY xMwSY = this.uTIfLNK0;
        if (xMwSY == null) {
            xMwSY = new XMwSY();
        }
        this.uTIfLNK0 = xMwSY;
        Intrinsics.checkNotNull(xMwSY);
        return xMwSY;
    }

    @Override // com.paytmbank.walletnew.NhWfWlu
    public void zDWsfFRp(int i10, int i11, Intent intent) {
        super.zDWsfFRp(i10, i11, intent);
        if (i10 == 3 || i10 == 127 || i10 == 128) {
            FragmentManager supportFragmentManager = this.ivfTYNl.getSupportFragmentManager();
            int i12 = IN53Wicu.l2Fragment;
            Fragment fragmentYRhi0ouT = supportFragmentManager.yRhi0ouT(i12);
            PassbookL2Fragment passbookL2Fragment = fragmentYRhi0ouT instanceof PassbookL2Fragment ? (PassbookL2Fragment) fragmentYRhi0ouT : null;
            if (passbookL2Fragment != null) {
                passbookL2Fragment.fetchBalance();
            }
            sMxPLer();
            Fragment fragmentYRhi0ouT2 = this.ivfTYNl.getSupportFragmentManager().yRhi0ouT(i12);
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

    @Override // com.paytmbank.walletnew.NhWfWlu
    public void ivfTYNl(int i10, Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, pdEt.NboSYOZBrFZW);
        sMxPLer();
        runnable.run();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Runnable {
        public final /* synthetic */ Ref.ObjectRef njNibPNp;
        public final /* synthetic */ VVpVRy vo5p9AUA;

        public N1vNRFSd(Ref.ObjectRef objectRef, VVpVRy vVpVRy) {
            this.njNibPNp = objectRef;
            this.vo5p9AUA = vVpVRy;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                LinearLayout linearLayout = (LinearLayout) this.njNibPNp.element;
                if (linearLayout == null || linearLayout.getVisibility() != 0) {
                    return;
                }
                Fragment fragmentYRhi0ouT = this.vo5p9AUA.sgXstV().getSupportFragmentManager().yRhi0ouT(IN53Wicu.l2Fragment);
                Intrinsics.checkNotNull(fragmentYRhi0ouT, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.genericPassbook.fragment.PassbookL2Fragment");
                if (((PassbookL2Fragment) fragmentYRhi0ouT).isAdded()) {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.vo5p9AUA.jAM6dcNA(), W4ATocO.wallet_pass_save_tag_banner_up);
                    LinearLayout linearLayout2 = (LinearLayout) this.njNibPNp.element;
                    if (linearLayout2 != null) {
                        linearLayout2.startAnimation(animationLoadAnimation);
                    }
                    animationLoadAnimation.setAnimationListener(new MY3jR(this.njNibPNp));
                }
            } catch (Exception unused) {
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
