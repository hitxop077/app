package net.one97.paytm.passbook.search.uiHandler;

import Hg.PaymentHistoryResponse;
import Jg.SearchAutoCompleteListingApiParams;
import Jg.UthSearchFilterMetaDataModel;
import Mg.JmXmcSi;
import Mg.PaymentHistoryTransactionItems;
import Mg.U080F;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.compose.foundation.layout.Bv3FS;
import androidx.compose.foundation.layout.HicDZW;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.Lx1jI;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.GU39Hcg;
import androidx.compose.ui.JQAVH;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Function;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.passbook.receivemoney.ui.AXWzg4r;
import net.one97.paytm.passbook.search.activity.SearchTransactionHistory;
import net.one97.paytm.passbook.search.viewmodel.SearchTransactionHistoryViewModel;
import net.one97.paytm.passbook.uthdetails.TransactionDetailsV2Activity;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.CuakH3s9;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.NUIvmoc;
import org.json.JSONObject;
import p106dd.ECK8f;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class W7Cnq5 implements p418ni.MY3jR.InterfaceC2132MY3jR {
    public ECK8f bBHqyf;
    public Group ca3iT;
    public HashMap dNE3s;
    public String fdmP9GD;
    public ShimmerFrameLayout gmzPK;
    public p418ni.MY3jR i2VlO;
    public final SearchTransactionHistory njNibPNp;
    public HashMap pz7TsV;
    public LottieAnimationView vo5p9AUA;
    public HashMap vskcqLTQ;
    public String xINpNt2d;
    public ComposeView zYD7SXW6;
    public RecyclerView zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public AAnYcst(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function2 {
        public final /* synthetic */ p744yh.MY3jR njNibPNp;
        public final /* synthetic */ W7Cnq5 vo5p9AUA;

        /* JADX INFO: renamed from: net.one97.paytm.passbook.search.uiHandler.W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1761MY3jR implements Function2 {
            public final /* synthetic */ p744yh.MY3jR njNibPNp;
            public final /* synthetic */ W7Cnq5 vo5p9AUA;

            public C1761MY3jR(p744yh.MY3jR mY3jR, W7Cnq5 w7Cnq5) {
                this.njNibPNp = mY3jR;
                this.vo5p9AUA = w7Cnq5;
            }

            public static final Unit eLbhX59K(W7Cnq5 w7Cnq5) {
                w7Cnq5.bzHsCEa(true);
                return Unit.INSTANCE;
            }

            public final void aXYSYCVY(SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(888957567, i10, -1, "net.one97.paytm.passbook.search.uiHandler.SearchHistoryListUIHandler.manageComposeView.<anonymous>.<anonymous> (SearchHistoryListUIHandler.kt:562)");
                }
                JQAVH jqavhOsx7Pl0E = Wg91SLQ.osx7Pl0E(JQAVH.eszJ2B0a, 0.0f, 1, null);
                androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                p744yh.MY3jR mY3jR = this.njNibPNp;
                final W7Cnq5 w7Cnq5 = this.vo5p9AUA;
                UvR31Td uvR31TdOZ7qYn = HicDZW.oZ7qYn(rfq3aa8IvfTYNl, false);
                int iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYa, 0);
                RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E2 = GU39Hcg.osx7Pl0E(sFMiYa, jqavhOsx7Pl0E);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa.ivfTYNl();
                }
                SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
                Bv3FS bv3FS = Bv3FS.eszJ2B0a;
                sFMiYa.rJCQt16(952816135);
                boolean zANB31q = sFMiYa.aNB31q(w7Cnq5);
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.search.uiHandler.XbU7b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return W7Cnq5.MY3jR.C1761MY3jR.eLbhX59K(w7Cnq5);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                AXWzg4r.osx7Pl0E(mY3jR, null, (Function0) objSgXstV, sFMiYa, 0, 2);
                sFMiYa.dUI84();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                aXYSYCVY((SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        public MY3jR(p744yh.MY3jR mY3jR, W7Cnq5 w7Cnq5) {
            this.njNibPNp = mY3jR;
            this.vo5p9AUA = w7Cnq5;
        }

        public final void eszJ2B0a(SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-1504217733, i10, -1, "net.one97.paytm.passbook.search.uiHandler.SearchHistoryListUIHandler.manageComposeView.<anonymous> (SearchHistoryListUIHandler.kt:559)");
            }
            net.one97.paytm.passbook.base.N1vNRFSd.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(888957567, true, new C1761MY3jR(this.njNibPNp, this.vo5p9AUA), sFMiYa, 54), sFMiYa, 6);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends RecyclerView.AXWzg4r {
        public RFQ3AA8() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            RecyclerView recyclerView2 = W7Cnq5.this.zigsCJW;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchListRView");
                recyclerView2 = null;
            }
            if (recyclerView2.canScrollVertically(1) || W7Cnq5.this.njNibPNp.getMSearchTransactionHistoryViewModel().getPaymentHistorySearchTriggered()) {
                return;
            }
            W7Cnq5.jNLC3lHE(W7Cnq5.this, false, 1, null);
        }
    }

    public W7Cnq5(SearchTransactionHistory searchTransactionHistory) {
        Intrinsics.checkNotNullParameter(searchTransactionHistory, "searchTransactionHistory");
        this.njNibPNp = searchTransactionHistory;
        this.xINpNt2d = "";
        this.fdmP9GD = "";
        this.vskcqLTQ = new HashMap();
        this.pz7TsV = new HashMap();
        this.dNE3s = new HashMap();
    }

    public static /* synthetic */ void ajI4U(W7Cnq5 w7Cnq5, NetworkCustomError networkCustomError, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            networkCustomError = null;
        }
        w7Cnq5.e13FQ6(networkCustomError);
    }

    public static final Unit gOqrBax(W7Cnq5 w7Cnq5, Gh.RFQ3AA8 rfq3aa8) {
        if (w7Cnq5.njNibPNp.getMSearchTransactionHistoryViewModel().getPaymentHistorySearchTriggered() || !w7Cnq5.sgXstV()) {
            w7Cnq5.cn2fu(false);
            w7Cnq5.njNibPNp.getMSearchTransactionHistoryViewModel().cC1u7(false);
            rfq3aa8.getClass();
            w7Cnq5.eImdmIyv(rfq3aa8);
        }
        return Unit.INSTANCE;
    }

    public static final Unit hOK23P5(W7Cnq5 w7Cnq5, CopyOnWriteArrayList copyOnWriteArrayList) {
        Intrinsics.checkNotNull(copyOnWriteArrayList);
        w7Cnq5.pGHyP(copyOnWriteArrayList);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void jNLC3lHE(W7Cnq5 w7Cnq5, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        w7Cnq5.bzHsCEa(z10);
    }

    public static /* synthetic */ void jdF33N(W7Cnq5 w7Cnq5, String str, boolean z10, String str2, SearchAutoCompleteListingApiParams searchAutoCompleteListingApiParams, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            searchAutoCompleteListingApiParams = null;
        }
        if ((i10 & 16) != 0) {
            z11 = false;
        }
        w7Cnq5.wtGiK9b(str, z10, str2, searchAutoCompleteListingApiParams, z11);
    }

    public static /* synthetic */ void sMxPLer(W7Cnq5 w7Cnq5, HashMap map, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        w7Cnq5.bsO5Vo(map, z10, z11);
    }

    public static /* synthetic */ void uTIfLNK0(W7Cnq5 w7Cnq5, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        w7Cnq5.q1ORKN(z10);
    }

    public static /* synthetic */ void yxejkub(W7Cnq5 w7Cnq5, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        w7Cnq5.uYRSwDm(z10, z11);
    }

    public final void aNB31q(String str, String str2, Integer num, int i10, Gh.MY3jR mY3jR, boolean z10) {
        dUI84(false);
        p744yh.MY3jR mY3jR2 = new p744yh.MY3jR(str, z10, mY3jR, Integer.valueOf(mY3jR instanceof Gh.MY3jR.RFQ3AA8 ? net.one97.paytm.passbook.SFMiYa.no_network : net.one97.paytm.passbook.SFMiYa.placeholder_receive_money), Integer.valueOf(i10), false, 0, 0, 192, null);
        Object obj = null;
        ComposeView composeView = null;
        if (jAM6dcNA().q1ORKN() == 0) {
            ComposeView composeView2 = this.zYD7SXW6;
            if (composeView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorComposeView");
                composeView2 = null;
            }
            NUIvmoc.eImdmIyv(composeView2, false, 1, null);
            ComposeView composeView3 = this.zYD7SXW6;
            if (composeView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorComposeView");
            } else {
                composeView = composeView3;
            }
            composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1504217733, true, new MY3jR(mY3jR2, this)));
            return;
        }
        SearchTransactionHistoryViewModel mSearchTransactionHistoryViewModel = this.njNibPNp.getMSearchTransactionHistoryViewModel();
        for (Object obj2 : mSearchTransactionHistoryViewModel.getTempUthList()) {
            if (((U080F) obj2).zDWsfFRp() == 5) {
                obj = obj2;
                break;
            }
        }
        U080F u080f = (U080F) obj;
        if (u080f != null) {
            mSearchTransactionHistoryViewModel.getTempUthList().remove(u080f);
        }
        mSearchTransactionHistoryViewModel.getTempUthList().add(new U080F(5, mY3jR2));
        mSearchTransactionHistoryViewModel.sjlceay();
    }

    public final void akPTh9t() {
        SearchTransactionHistory searchTransactionHistory = this.njNibPNp;
        searchTransactionHistory.deleteUthSearchListingPreferences();
        SearchTransactionHistoryViewModel mSearchTransactionHistoryViewModel = searchTransactionHistory.getMSearchTransactionHistoryViewModel();
        mSearchTransactionHistoryViewModel.getPaymentHistoryTransactionItems().clear();
        mSearchTransactionHistoryViewModel.eeLOeo0r(0);
        mSearchTransactionHistoryViewModel.mVyDwN(false);
        mSearchTransactionHistoryViewModel.getTempUthList().clear();
        mSearchTransactionHistoryViewModel.jHZuq("");
        mSearchTransactionHistoryViewModel.sisiEl(false);
        jAM6dcNA().mK94T();
    }

    public final void baBvqf(p418ni.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.i2VlO = mY3jR;
    }

    public final void bsO5Vo(HashMap params, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(params, "params");
        kOOHmYh(params);
        akPTh9t();
        gbFHS2(true);
        iQPti(z10, z11);
    }

    public final void bzHsCEa(boolean z10) {
        SearchTransactionHistoryViewModel mSearchTransactionHistoryViewModel = this.njNibPNp.getMSearchTransactionHistoryViewModel();
        if (!mSearchTransactionHistoryViewModel.getPaymentHistoryTransactionItems().isEmpty() || z10) {
            if (mSearchTransactionHistoryViewModel.getIsFetchNetworkTransaction()) {
                gbFHS2(true);
                uTIfLNK0(this, false, 1, null);
            } else {
                if (mSearchTransactionHistoryViewModel.getIsShowMoreVisible()) {
                    return;
                }
                gbFHS2(true);
                yxejkub(this, false, false, 3, null);
            }
        }
    }

    public final void c1pvtY(String str) {
        RecyclerView recyclerView = this.zigsCJW;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchListRView");
            recyclerView = null;
        }
        NUIvmoc.jAM6dcNA(recyclerView);
        RecyclerView recyclerView3 = this.zigsCJW;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchListRView");
        } else {
            recyclerView2 = recyclerView3;
        }
        aNB31q(recyclerView2.getContext().getString(net.one97.paytm.passbook.Gyx10a.pb_no_record_filter_msg), null, null, net.one97.paytm.passbook.Gyx10a.pb_error_title, Gh.MY3jR.AAnYcst.eszJ2B0a, false);
        htsFy("zero", str);
    }

    public final void ceTXybVl() {
        ComposeView composeView = this.zYD7SXW6;
        if (composeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorComposeView");
            composeView = null;
        }
        NUIvmoc.jAM6dcNA(composeView);
    }

    public final void cn2fu(boolean z10) {
        Group group = null;
        if (z10) {
            net.one97.paytm.passbook.search.uiHandler.AAnYcst mRecentSearchUIHandler = this.njNibPNp.getMRecentSearchUIHandler();
            List listQLLw0g = mRecentSearchUIHandler != null ? mRecentSearchUIHandler.qLLw0g() : null;
            if (listQLLw0g != null && !listQLLw0g.isEmpty()) {
                qCP0O(false);
                ceTXybVl();
                ShimmerFrameLayout shimmerFrameLayout = this.gmzPK;
                if (shimmerFrameLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mShimmerLayout");
                    shimmerFrameLayout = null;
                }
                NUIvmoc.c1pvtY(shimmerFrameLayout, false);
                Group group2 = this.ca3iT;
                if (group2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recentSuggestionsGrp");
                } else {
                    group = group2;
                }
                NUIvmoc.c1pvtY(group, true);
                return;
            }
        }
        Group group3 = this.ca3iT;
        if (group3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentSuggestionsGrp");
        } else {
            group = group3;
        }
        NUIvmoc.c1pvtY(group, false);
    }

    public final void d3penA(ConstraintLayout constraintLayout) {
        this.zigsCJW = (RecyclerView) constraintLayout.findViewById(net.one97.paytm.passbook.U080F.transactionsRV);
        this.ca3iT = (Group) constraintLayout.findViewById(net.one97.paytm.passbook.U080F.recentSuggestionsGroup);
        this.gmzPK = (ShimmerFrameLayout) constraintLayout.findViewById(net.one97.paytm.passbook.U080F.paymentHistoryShimmerLayout);
        this.vo5p9AUA = (LottieAnimationView) constraintLayout.findViewById(net.one97.paytm.passbook.U080F.loaderBottom);
        this.zYD7SXW6 = (ComposeView) constraintLayout.findViewById(net.one97.paytm.passbook.U080F.errorComposeView);
    }

    public final void dUI84(boolean z10) {
        Object next;
        SearchTransactionHistoryViewModel mSearchTransactionHistoryViewModel = this.njNibPNp.getMSearchTransactionHistoryViewModel();
        Iterator it2 = mSearchTransactionHistoryViewModel.getTempUthList().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((U080F) next).zDWsfFRp() != 21);
        U080F u080f = (U080F) next;
        if (u080f != null) {
            mSearchTransactionHistoryViewModel.getTempUthList().remove(u080f);
            mSearchTransactionHistoryViewModel.sjlceay();
        }
        if (!z10 || this.njNibPNp.getMSearchTransactionHistoryViewModel().cSLNcU()) {
            return;
        }
        mSearchTransactionHistoryViewModel.getTempUthList().add(new U080F(21, new Mg.Bv3FS(true)));
        mSearchTransactionHistoryViewModel.sjlceay();
    }

    public final void dhljW(String str, int i10) {
        CollectionsKt.arrayListOf(str).add(String.valueOf(i10));
    }

    public final void e13FQ6(NetworkCustomError networkCustomError) {
        net.one97.paytm.passbook.utility.JQAVH.rtsRj.pVONR3(this.njNibPNp, null, networkCustomError, false, true);
    }

    public final void eImdmIyv(Gh.RFQ3AA8 rfq3aa8) {
        if (rfq3aa8 instanceof Gh.RFQ3AA8.LNd998w) {
            eTQUrp((Gh.RFQ3AA8.LNd998w) rfq3aa8);
            return;
        }
        if (rfq3aa8 instanceof Gh.RFQ3AA8.MY3jR) {
            gbFHS2(false);
            oyaOvpOs((Gh.RFQ3AA8.MY3jR) rfq3aa8);
        } else if (rfq3aa8 instanceof Gh.RFQ3AA8.C0063RFQ3AA8) {
            mK94T((Gh.RFQ3AA8.C0063RFQ3AA8) rfq3aa8);
        } else if (rfq3aa8 instanceof Gh.RFQ3AA8.N1vNRFSd) {
            fk0tr((Gh.RFQ3AA8.N1vNRFSd) rfq3aa8);
        } else if (rfq3aa8 instanceof Gh.RFQ3AA8.AAnYcst) {
            uTIfLNK0(this, false, 1, null);
        }
    }

    public final void eTQUrp(Gh.RFQ3AA8.LNd998w lNd998w) {
        if (lNd998w.eszJ2B0a() == null) {
            gbFHS2(false);
        } else if (lNd998w.eszJ2B0a().eLbhX59K() == p597th.XbU7b.SUCCESS) {
            z3luKc(lNd998w, "api");
        } else {
            gbFHS2(false);
            rtsRj(lNd998w.eszJ2B0a(), "api");
        }
    }

    public final void egsKh(PaymentHistoryResponse paymentHistoryResponse, String str) {
        p477pi.HicDZW hicDZW = p477pi.HicDZW.eszJ2B0a;
        JsonElement paginationParams = paymentHistoryResponse.getPaginationParams();
        JsonObject jsonObject = paginationParams instanceof JsonObject ? (JsonObject) paginationParams : null;
        JsonElement extendedInfo = paymentHistoryResponse.getExtendedInfo();
        hicDZW.sVizei(jsonObject, extendedInfo instanceof JsonObject ? (JsonObject) extendedInfo : null);
        zgyCN88q(paymentHistoryResponse.getTxns());
        ArrayList<PaymentHistoryTransactionItems> txns = paymentHistoryResponse.getTxns();
        pXVfQS(txns != null ? txns.size() : 0, str);
    }

    public final void f4bPf(ConstraintLayout rootViewCL) {
        Intrinsics.checkNotNullParameter(rootViewCL, "rootViewCL");
        d3penA(rootViewCL);
        zlPyDfl();
        yiLiUsMh();
        rrOpSI();
    }

    public final HashMap fIz14cTt(HashMap map, HashMap map2) {
        HashMap map3 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            map3.put(entry.getKey(), entry.getValue());
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            map3.put(entry2.getKey(), entry2.getValue());
        }
        return map3;
    }

    public final void fk0tr(Gh.RFQ3AA8.N1vNRFSd n1vNRFSd) {
        gbFHS2(false);
        if (!GTMLoader.eszJ2B0a.qIyFhFZs() || myMyVU()) {
            return;
        }
        this.njNibPNp.getMSearchTransactionHistoryViewModel().sisiEl(n1vNRFSd.eszJ2B0a());
        gA0EO("uth_search_filter_BE_cta_visible");
        dUI84(n1vNRFSd.eszJ2B0a());
    }

    public final void gA0EO(String str) {
        CuakH3s9.eszJ2B0a.eszJ2B0a(this.njNibPNp, "uth_passbook", str, CollectionsKt.arrayListOf(this.xINpNt2d, String.valueOf(!sgXstV())), null, "/uth_search_filter", (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    public final void gbFHS2(boolean z10) {
        LottieAnimationView lottieAnimationView = null;
        ComposeView composeView = null;
        if (!this.njNibPNp.getMSearchTransactionHistoryViewModel().getPaymentHistoryTransactionItems().isEmpty()) {
            yRhi0ouT(false);
            LottieAnimationView lottieAnimationView2 = this.vo5p9AUA;
            if (lottieAnimationView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLoaderBottom");
            } else {
                lottieAnimationView = lottieAnimationView2;
            }
            qLLw0g(lottieAnimationView, z10);
            return;
        }
        cn2fu(false);
        RecyclerView recyclerView = this.zigsCJW;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchListRView");
            recyclerView = null;
        }
        NUIvmoc.jAM6dcNA(recyclerView);
        ceTXybVl();
        ComposeView composeView2 = this.zYD7SXW6;
        if (composeView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorComposeView");
        } else {
            composeView = composeView2;
        }
        NUIvmoc.jAM6dcNA(composeView);
        yRhi0ouT(z10);
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void handleDownloadClick(String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void handleOnFilterMetaDataClicked(UthSearchFilterMetaDataModel uthSearchFilterMetaDataResponse) {
        Intrinsics.checkNotNullParameter(uthSearchFilterMetaDataResponse, "uthSearchFilterMetaDataResponse");
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void handleOnSearchClicked(UthSearchFilterMetaDataModel uthSearchFilterMetaDataResponse, String str) {
        Intrinsics.checkNotNullParameter(uthSearchFilterMetaDataResponse, "uthSearchFilterMetaDataResponse");
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void handleSpendMoneyRefresh(String headerDate) {
        Intrinsics.checkNotNullParameter(headerDate, "headerDate");
    }

    public final void htsFy(String str, String str2) {
        this.njNibPNp.sendEvent("uth_search_filter_results_loaded", CollectionsKt.arrayListOf(!ydGaB1bU() ? this.xINpNt2d : "", String.valueOf(!sgXstV()), str2, str));
    }

    public final void iQPti(boolean z10, boolean z11) {
        if (ydGaB1bU() || GTMLoader.eszJ2B0a.j7Fl83()) {
            uYRSwDm(z10, z11);
        } else {
            q1ORKN(z10);
        }
    }

    public final void ivfTYNl() {
        this.vskcqLTQ.putAll(this.njNibPNp.getMSearchTransactionHistoryViewModel().mpAwBV(true, true));
    }

    public final p418ni.MY3jR jAM6dcNA() {
        p418ni.MY3jR mY3jR = this.i2VlO;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uthAdapter");
        return null;
    }

    public final void kOOHmYh(HashMap map) {
        this.vskcqLTQ = map;
        ivfTYNl();
        osx7Pl0E(ydGaB1bU(), this.vskcqLTQ);
    }

    public final void m7KrVcu(JmXmcSi jmXmcSi, UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel) {
        Intent intentZPJpxWz = zPJpxWz(jmXmcSi, uthSearchFilterMetaDataModel);
        RecyclerView recyclerView = this.zigsCJW;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchListRView");
            recyclerView = null;
        }
        Context context = recyclerView.getContext();
        if (context != null) {
            context.startActivity(intentZPJpxWz);
        }
    }

    public final void mK94T(Gh.RFQ3AA8.C0063RFQ3AA8 c0063rfq3aa8) {
        gbFHS2(false);
        dUI84(false);
        zgyCN88q(c0063rfq3aa8.eszJ2B0a());
        htsFy("non-zero", p497q7.SFMiYa.ORDER_SUMMARY_IS_FROM_CACHE);
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public SearchTransactionHistory getContainerActivity() {
        return this.njNibPNp;
    }

    public final boolean myMyVU() {
        CopyOnWriteArrayList tempUthList = this.njNibPNp.getMSearchTransactionHistoryViewModel().getTempUthList();
        if (tempUthList != null && tempUthList.isEmpty()) {
            return false;
        }
        Iterator it2 = tempUthList.iterator();
        while (it2.hasNext()) {
            if (((U080F) it2.next()).zDWsfFRp() == 5) {
                return true;
            }
        }
        return false;
    }

    public final void n84TFkA9(String str, String str2, String str3, boolean z10) {
        int asInt;
        JsonElement jsonElement;
        try {
            JsonObject jsonObjectC1pvtY = p477pi.HicDZW.eszJ2B0a.c1pvtY();
            asInt = (jsonObjectC1pvtY == null || (jsonElement = jsonObjectC1pvtY.get(CJRConstants.PAGE_NO)) == null) ? 1 : jsonElement.getAsInt();
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
        if (asInt > 1) {
            aNB31q(str, str3, null, net.one97.paytm.passbook.Gyx10a.pb_error_title, Gh.MY3jR.C0062MY3jR.eszJ2B0a, z10);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = this.njNibPNp.getString(net.one97.paytm.passbook.Gyx10a.passbook_payment_history_list_default_failure_msg);
        }
        oFBLnx7(str, str2, z10);
    }

    public final void nyeBEo(String str, String str2, boolean z10, String str3) {
        net.one97.paytm.passbook.search.uiHandler.AAnYcst mRecentSearchUIHandler = this.njNibPNp.getMRecentSearchUIHandler();
        if (mRecentSearchUIHandler != null) {
            mRecentSearchUIHandler.uTIfLNK0(str, str2, z10, str3);
        }
    }

    public final void oFBLnx7(String str, String str2, boolean z10) {
        htsFy("zero", str2);
        cn2fu(false);
        aNB31q(str, null, null, net.one97.paytm.passbook.Gyx10a.pb_error_title, Gh.MY3jR.C0062MY3jR.eszJ2B0a, z10);
    }

    public final void oZ7qYn() {
        this.vskcqLTQ = new HashMap();
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void onMapperItemClicked(String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void onShowMoreClicked() {
        RecyclerView recyclerView = this.zigsCJW;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchListRView");
            recyclerView = null;
        }
        Context context = recyclerView.getContext();
        SearchTransactionHistoryViewModel mSearchTransactionHistoryViewModel = this.njNibPNp.getMSearchTransactionHistoryViewModel();
        dUI84(false);
        boolean zWtGiK9b = context != null ? NUIvmoc.wtGiK9b(context) : false;
        this.njNibPNp.getMSearchTransactionHistoryViewModel().sisiEl(false);
        gA0EO("uth_search_filter_BE_cta_clicked");
        gbFHS2(true);
        mSearchTransactionHistoryViewModel.aaT6EaG(this.dNE3s, false, context != null ? NUIvmoc.q1ORKN(context) : null, context != null ? NUIvmoc.uTIfLNK0(context) : null, zWtGiK9b, true);
    }

    public final void oqgjooY(String str, int i10) {
        this.njNibPNp.sendEvent(str, CollectionsKt.arrayListOf(String.valueOf(i10)));
    }

    public final void osx7Pl0E(boolean z10, HashMap map) {
        if (!z10) {
            map = fIz14cTt(this.pz7TsV, this.vskcqLTQ);
        }
        this.dNE3s = map;
    }

    public final void oyaOvpOs(Gh.RFQ3AA8.MY3jR mY3jR) {
        Gh.MY3jR mY3jREszJ2B0a = mY3jR.eszJ2B0a();
        Gh.MY3jR.RFQ3AA8 rfq3aa8 = Gh.MY3jR.RFQ3AA8.eszJ2B0a;
        if (Intrinsics.areEqual(mY3jREszJ2B0a, rfq3aa8)) {
            aNB31q(null, null, null, net.one97.paytm.passbook.Gyx10a.passbook_no_connection, rfq3aa8, true);
            return;
        }
        RecyclerView recyclerView = null;
        if (Intrinsics.areEqual(mY3jREszJ2B0a, Gh.MY3jR.N1vNRFSd.eszJ2B0a)) {
            ajI4U(this, null, 1, null);
            return;
        }
        if (Intrinsics.areEqual(mY3jREszJ2B0a, Gh.MY3jR.AAnYcst.eszJ2B0a)) {
            aNB31q(null, null, null, net.one97.paytm.passbook.Gyx10a.pb_error_title, Gh.MY3jR.C0062MY3jR.eszJ2B0a, true);
            return;
        }
        if (Intrinsics.areEqual(mY3jREszJ2B0a, Gh.MY3jR.LNd998w.eszJ2B0a)) {
            RecyclerView recyclerView2 = this.zigsCJW;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchListRView");
            } else {
                recyclerView = recyclerView2;
            }
            aNB31q(recyclerView.getContext().getString(net.one97.paytm.passbook.Gyx10a.pb_no_record_filter_msg), null, null, net.one97.paytm.passbook.Gyx10a.pb_error_title, Gh.MY3jR.C0062MY3jR.eszJ2B0a, false);
        }
    }

    public final void pGHyP(CopyOnWriteArrayList copyOnWriteArrayList) {
        copyOnWriteArrayList.size();
        if (copyOnWriteArrayList.size() == 0 && jAM6dcNA().q1ORKN() == 0) {
            c1pvtY("");
            return;
        }
        p418ni.MY3jR mY3jRJAM6dcNA = jAM6dcNA();
        List mutableList = CollectionsKt.toMutableList((Collection) copyOnWriteArrayList);
        ArrayList arrayList = mutableList instanceof ArrayList ? (ArrayList) mutableList : null;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        p418ni.MY3jR.rJCQt16(mY3jRJAM6dcNA, arrayList, this.njNibPNp.getItemViewHolderListener(), null, 4, null);
    }

    public final void pXVfQS(int i10, String str) {
        String tagSearchQuery = this.njNibPNp.getMSearchTransactionHistoryViewModel().getTagSearchQuery();
        if (tagSearchQuery != null && tagSearchQuery.length() > 0) {
            dhljW(tagSearchQuery, i10);
        }
        htsFy("non-zero", str);
    }

    public final void q1ORKN(boolean z10) {
        SearchTransactionHistoryViewModel mSearchTransactionHistoryViewModel = this.njNibPNp.getMSearchTransactionHistoryViewModel();
        HashMap map = this.dNE3s;
        RecyclerView recyclerView = this.zigsCJW;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchListRView");
            recyclerView = null;
        }
        Context context = recyclerView.getContext();
        String strQ1ORKN = context != null ? NUIvmoc.q1ORKN(context) : null;
        RecyclerView recyclerView3 = this.zigsCJW;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchListRView");
            recyclerView3 = null;
        }
        Context context2 = recyclerView3.getContext();
        String strUTIfLNK0 = context2 != null ? NUIvmoc.uTIfLNK0(context2) : null;
        RecyclerView recyclerView4 = this.zigsCJW;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchListRView");
        } else {
            recyclerView2 = recyclerView4;
        }
        Context context3 = recyclerView2.getContext();
        SearchTransactionHistoryViewModel.cS1hSU(mSearchTransactionHistoryViewModel, map, z10, strQ1ORKN, strUTIfLNK0, context3 != null ? NUIvmoc.wtGiK9b(context3) : false, false, 32, null);
    }

    public final void qCP0O(boolean z10) {
        RecyclerView recyclerView = this.zigsCJW;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchListRView");
            recyclerView = null;
        }
        NUIvmoc.c1pvtY(recyclerView, z10);
    }

    public final void qLLw0g(LottieAnimationView lottieAnimationView, boolean z10) {
        if (z10) {
            NUIvmoc.eImdmIyv(lottieAnimationView, false, 1, null);
            net.one97.paytm.passbook.utility.RFQ3AA8.eszJ2B0a.aXYSYCVY(lottieAnimationView);
        } else {
            NUIvmoc.jAM6dcNA(lottieAnimationView);
            net.one97.paytm.passbook.utility.RFQ3AA8.eszJ2B0a.eLbhX59K(lottieAnimationView);
        }
    }

    public final void rCZ0V(boolean z10) {
        if (ydGaB1bU() || GTMLoader.eszJ2B0a.j7Fl83()) {
            yxejkub(this, z10, false, 2, null);
        } else {
            q1ORKN(z10);
        }
    }

    public final HashMap rJCQt16() {
        return this.vskcqLTQ;
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void refreshUTH(int i10, boolean z10, int i11) {
        this.njNibPNp.getMSearchTransactionHistoryViewModel().mVyDwN(true);
        bzHsCEa(true);
    }

    public final void rjljd6i() {
        this.pz7TsV = new HashMap();
    }

    public final void rrOpSI() {
        this.njNibPNp.getMSearchTransactionHistoryViewModel().wbdsoq().observe(this.njNibPNp, new AAnYcst(new Function1() { // from class: net.one97.paytm.passbook.search.uiHandler.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.hOK23P5(this.njNibPNp, (CopyOnWriteArrayList) obj);
            }
        }));
    }

    public final void rtsRj(p597th.AAnYcst aAnYcst, String str) {
        NetworkResponse networkResponse;
        byte[] bArr;
        JSONObject jSONObjectAx4dV;
        p597th.MY3jR mY3jRAXYSYCVY;
        PaymentHistoryResponse paymentHistoryResponse = aAnYcst != null ? (PaymentHistoryResponse) aAnYcst.eszJ2B0a() : null;
        NetworkCustomError networkCustomErrorAXYSYCVY = (aAnYcst == null || (mY3jRAXYSYCVY = aAnYcst.aXYSYCVY()) == null) ? null : mY3jRAXYSYCVY.aXYSYCVY();
        if (((networkCustomErrorAXYSYCVY != null && networkCustomErrorAXYSYCVY.getStatusCode() == -1) || networkCustomErrorAXYSYCVY == null || networkCustomErrorAXYSYCVY.getStatusCode() != 410) && ((networkCustomErrorAXYSYCVY == null || networkCustomErrorAXYSYCVY.getStatusCode() != 401) && (networkCustomErrorAXYSYCVY == null || networkCustomErrorAXYSYCVY.getStatusCode() != 403))) {
            n84TFkA9((networkCustomErrorAXYSYCVY == null || (networkResponse = networkCustomErrorAXYSYCVY.networkResponse) == null || (bArr = networkResponse.data) == null || (jSONObjectAx4dV = net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a.ax4dV(bArr)) == null) ? null : jSONObjectAx4dV.optString("message"), str, paymentHistoryResponse != null ? paymentHistoryResponse.getResponseCode() : null, paymentHistoryResponse != null ? Intrinsics.areEqual(paymentHistoryResponse.isRetryAble(), Boolean.TRUE) : false);
        } else {
            htsFy("zero", str);
            e13FQ6(networkCustomErrorAXYSYCVY);
        }
    }

    public final void sVizei(JmXmcSi item, int i10, UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel) {
        Intrinsics.checkNotNullParameter(item, "item");
        oqgjooY("uth_search_results_detailpage_clicked", i10);
        RecyclerView recyclerView = this.zigsCJW;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchListRView");
            recyclerView = null;
        }
        Context context = recyclerView.getContext();
        if (context == null || !NUIvmoc.wtGiK9b(context)) {
            supclA();
        } else {
            m7KrVcu(item, uthSearchFilterMetaDataModel);
        }
    }

    public final boolean sgXstV() {
        return this.vskcqLTQ.isEmpty();
    }

    public final void supclA() {
        ECK8f eCK8f = this.bBHqyf;
        if (eCK8f == null || !(eCK8f == null || eCK8f.isAdded())) {
            this.bBHqyf = net.one97.paytm.passbook.utility.JQAVH.rtsRj.xAtQNfA(this.njNibPNp);
        }
    }

    public final void uYRSwDm(boolean z10, boolean z11) {
        SearchTransactionHistoryViewModel mSearchTransactionHistoryViewModel = this.njNibPNp.getMSearchTransactionHistoryViewModel();
        RecyclerView recyclerView = this.zigsCJW;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchListRView");
            recyclerView = null;
        }
        Context context = recyclerView.getContext();
        mSearchTransactionHistoryViewModel.m8rcW6(context != null ? NUIvmoc.wtGiK9b(context) : false, this.dNE3s, z10, z11);
    }

    public final void wZvYQ(boolean z10, String str, SearchAutoCompleteListingApiParams searchAutoCompleteListingApiParams, String queryString) {
        Intrinsics.checkNotNullParameter(queryString, "queryString");
        this.fdmP9GD = this.xINpNt2d;
        this.xINpNt2d = queryString;
        HashMap map = new HashMap();
        map.put(p497q7.SFMiYa.INTENT_QUERY, this.xINpNt2d);
        map.put("fromAutoComplete", String.valueOf(z10));
        if (searchAutoCompleteListingApiParams != null) {
            map.put("searchFields", String.valueOf(searchAutoCompleteListingApiParams.getSearchFields()));
            map.put("filterApplied", String.valueOf(searchAutoCompleteListingApiParams.getFilterApplied()));
        }
        if (str != null && str.length() != 0) {
            map.put("searchType", "contactBook");
            map.put("contactBookNumbers", str);
        }
        map.putAll(this.njNibPNp.getMSearchTransactionHistoryViewModel().mpAwBV(true, true));
        this.pz7TsV = map;
        osx7Pl0E(sgXstV(), this.pz7TsV);
    }

    public final void wtGiK9b(String queryString, boolean z10, String str, SearchAutoCompleteListingApiParams searchAutoCompleteListingApiParams, boolean z11) {
        Intrinsics.checkNotNullParameter(queryString, "queryString");
        wZvYQ(z10, str, searchAutoCompleteListingApiParams, queryString);
        akPTh9t();
        gbFHS2(true);
        rCZ0V(z11);
        nyeBEo(queryString, str, z10, searchAutoCompleteListingApiParams != null ? searchAutoCompleteListingApiParams.getSearchFields() : null);
    }

    public final void yRhi0ouT(boolean z10) {
        ShimmerFrameLayout shimmerFrameLayout = null;
        if (z10) {
            ShimmerFrameLayout shimmerFrameLayout2 = this.gmzPK;
            if (shimmerFrameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mShimmerLayout");
                shimmerFrameLayout2 = null;
            }
            NUIvmoc.eImdmIyv(shimmerFrameLayout2, false, 1, null);
            shimmerFrameLayout2.yxejkub();
            return;
        }
        ShimmerFrameLayout shimmerFrameLayout3 = this.gmzPK;
        if (shimmerFrameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mShimmerLayout");
        } else {
            shimmerFrameLayout = shimmerFrameLayout3;
        }
        NUIvmoc.jAM6dcNA(shimmerFrameLayout);
        shimmerFrameLayout.mTWLV();
    }

    public final boolean ydGaB1bU() {
        return this.pz7TsV.isEmpty();
    }

    public final void yiLiUsMh() {
        this.njNibPNp.getMSearchTransactionHistoryViewModel().rFPiQv6().observe(this.njNibPNp, new AAnYcst(new Function1() { // from class: net.one97.paytm.passbook.search.uiHandler.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.gOqrBax(this.njNibPNp, (Gh.RFQ3AA8) obj);
            }
        }));
    }

    public final void z3luKc(Gh.RFQ3AA8.LNd998w lNd998w, String str) {
        PaymentHistoryResponse paymentHistoryResponse;
        ArrayList<PaymentHistoryTransactionItems> txns;
        JsonElement paginationParams;
        p597th.AAnYcst aAnYcstEszJ2B0a = lNd998w.eszJ2B0a();
        if (aAnYcstEszJ2B0a != null && (paymentHistoryResponse = (PaymentHistoryResponse) aAnYcstEszJ2B0a.eszJ2B0a()) != null) {
            ComposeView composeView = this.zYD7SXW6;
            if (composeView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorComposeView");
                composeView = null;
            }
            NUIvmoc.jAM6dcNA(composeView);
            if (!TextUtils.isEmpty(paymentHistoryResponse.getStatus()) && StringsKt.equals(paymentHistoryResponse.getStatus(), "failure", true) && !TextUtils.isEmpty(paymentHistoryResponse.getResponseCode())) {
                gbFHS2(false);
                n84TFkA9(paymentHistoryResponse.getMessage(), str, paymentHistoryResponse.getResponseCode(), Intrinsics.areEqual(paymentHistoryResponse.isRetryAble(), Boolean.TRUE));
            } else if (jAM6dcNA().q1ORKN() == 0 && (txns = paymentHistoryResponse.getTxns()) != null && txns.size() == 0 && (paginationParams = paymentHistoryResponse.getPaginationParams()) != null && paginationParams.isJsonNull()) {
                gbFHS2(false);
                p477pi.HicDZW hicDZW = p477pi.HicDZW.eszJ2B0a;
                JsonElement paginationParams2 = paymentHistoryResponse.getPaginationParams();
                JsonObject jsonObject = paginationParams2 instanceof JsonObject ? (JsonObject) paginationParams2 : null;
                JsonElement extendedInfo = paymentHistoryResponse.getExtendedInfo();
                hicDZW.sVizei(jsonObject, extendedInfo instanceof JsonObject ? (JsonObject) extendedInfo : null);
                c1pvtY(str);
            } else {
                egsKh(paymentHistoryResponse, str);
            }
        }
        p597th.AAnYcst aAnYcstEszJ2B0a2 = lNd998w.eszJ2B0a();
        if ((aAnYcstEszJ2B0a2 != null ? (PaymentHistoryResponse) aAnYcstEszJ2B0a2.eszJ2B0a() : null) == null) {
            gbFHS2(false);
            rtsRj(null, str);
        }
    }

    public final Intent zPJpxWz(JmXmcSi jmXmcSi, UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel) {
        RecyclerView recyclerView = this.zigsCJW;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchListRView");
            recyclerView = null;
        }
        Intent intent = new Intent(recyclerView.getContext(), (Class<?>) TransactionDetailsV2Activity.class);
        intent.addFlags(67108864);
        String json = new Gson().toJson(uthSearchFilterMetaDataModel);
        PaymentHistoryTransactionItems paymentHistoryTransactionItems = jmXmcSi instanceof PaymentHistoryTransactionItems ? (PaymentHistoryTransactionItems) jmXmcSi : null;
        if (paymentHistoryTransactionItems != null) {
            TransactionDetailsV2Activity.INSTANCE.eszJ2B0a(paymentHistoryTransactionItems, intent, json, "search_results");
        }
        intent.putExtra(CJRConstants.PASS_IS_CACHE_CHECK_DETAIL_KEY, net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a.sMxPLer(this.njNibPNp));
        return intent;
    }

    public final void zgyCN88q(List list) {
        cn2fu(false);
        List list2 = list;
        if ((list2 != null && !list2.isEmpty()) || p477pi.HicDZW.eszJ2B0a.c1pvtY() == null) {
            gbFHS2(false);
        }
        RecyclerView recyclerView = this.zigsCJW;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchListRView");
            recyclerView = null;
        }
        NUIvmoc.eImdmIyv(recyclerView, false, 1, null);
        this.njNibPNp.getMSearchTransactionHistoryViewModel().gSaZIdj(list);
    }

    public final void zlPyDfl() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.njNibPNp);
        baBvqf(new p418ni.MY3jR(this, true, true, false, this.njNibPNp.getMSearchTransactionHistoryViewModel().getMSourceScreen(), false, false, 8, null));
        RecyclerView recyclerView = this.zigsCJW;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchListRView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView3 = this.zigsCJW;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchListRView");
            recyclerView3 = null;
        }
        recyclerView3.setAdapter(jAM6dcNA());
        RecyclerView recyclerView4 = this.zigsCJW;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchListRView");
            recyclerView4 = null;
        }
        p418ni.MY3jR mY3jRJAM6dcNA = jAM6dcNA();
        LottieAnimationView lottieAnimationView = this.vo5p9AUA;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoaderBottom");
            lottieAnimationView = null;
        }
        ComposeView composeView = this.zYD7SXW6;
        if (composeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorComposeView");
            composeView = null;
        }
        p447oi.GU39Hcg.aXYSYCVY(recyclerView4, mY3jRJAM6dcNA, new p447oi.XbU7b(lottieAnimationView, composeView, false), false);
        RecyclerView recyclerView5 = this.zigsCJW;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchListRView");
        } else {
            recyclerView2 = recyclerView5;
        }
        recyclerView2.addOnScrollListener(new RFQ3AA8());
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void onRetryClicked() {
    }
}
