package net.one97.paytm.vipcashback.fragment;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.MerchantStage;
import net.one97.paytm.common.entity.vipcashback.MerchantTransactions;
import net.one97.paytm.common.entity.vipcashback.TransactionsItem;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 [2\u00020\u00012\u00020\u0002:\u0001\\B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\"\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00192\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0007¢\u0006\u0004\b$\u0010\u0004J\r\u0010%\u001a\u00020\u0007¢\u0006\u0004\b%\u0010\u0004J\r\u0010&\u001a\u00020\u0007¢\u0006\u0004\b&\u0010\u0004J\r\u0010'\u001a\u00020\u0007¢\u0006\u0004\b'\u0010\u0004J\r\u0010(\u001a\u00020\u0007¢\u0006\u0004\b(\u0010\u0004R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R2\u0010J\u001a\u0012\u0012\u0004\u0012\u00020B0Aj\b\u0012\u0004\u0012\u00020B`C8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010R\u001a\u00020K8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0016\u0010V\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Z\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006]"}, d2 = {"Lnet/one97/paytm/vipcashback/fragment/Qq2TyU2J;", "Lnet/one97/paytm/vipcashback/fragment/N1vNRFSd;", "Lcom/paytm/network/listener/PaytmCommonApiListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "initUI", "", "showLoader", "wPmIc", "(Z)V", "Lcom/paytm/network/model/IJRPaytmDataModel;", "response", "onApiSuccess", "(Lcom/paytm/network/model/IJRPaytmDataModel;)V", "", "p0", "p1", "Lcom/paytm/network/model/NetworkCustomError;", "p2", "handleErrorCode", "(ILcom/paytm/network/model/IJRPaytmDataModel;Lcom/paytm/network/model/NetworkCustomError;)V", "yhZm6", "kizXFy", "showProgress", "zPJpxWz", "k5jtefQd", "", "dNE3s", "Ljava/lang/String;", "nZA6mbkU", "()Ljava/lang/String;", "cHqesYC", "(Ljava/lang/String;)V", "mGameId", "Lnet/one97/paytm/common/entity/vipcashback/MerchantStage;", "i2VlO", "Lnet/one97/paytm/common/entity/vipcashback/MerchantStage;", "awwDYus", "()Lnet/one97/paytm/common/entity/vipcashback/MerchantStage;", "y2LsG", "(Lnet/one97/paytm/common/entity/vipcashback/MerchantStage;)V", "mStage", "Lnet/one97/paytm/vipcashback/adapter/VVpVRy;", "zigsCJW", "Lnet/one97/paytm/vipcashback/adapter/VVpVRy;", "sxFvHXY", "()Lnet/one97/paytm/vipcashback/adapter/VVpVRy;", "bPMWP", "(Lnet/one97/paytm/vipcashback/adapter/VVpVRy;)V", "mTransactionsAdapter", "Ljava/util/ArrayList;", "Lnet/one97/paytm/common/entity/vipcashback/TransactionsItem;", "Lkotlin/collections/ArrayList;", "ca3iT", "Ljava/util/ArrayList;", "eKMa02P", "()Ljava/util/ArrayList;", "xdu68", "(Ljava/util/ArrayList;)V", "mArrayList", "LZp/RFQ3AA8;", "bBHqyf", "LZp/RFQ3AA8;", "eYV4OT", "()LZp/RFQ3AA8;", "rVUZ0kT", "(LZp/RFQ3AA8;)V", "mVipCashbackDataModel", "Landroidx/recyclerview/widget/RecyclerView;", "xnFvJEz", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroid/widget/LinearLayout;", "cOkM2", "Landroid/widget/LinearLayout;", "noOffersView", "sRtu3PUY", "MY3jR", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Qq2TyU2J extends N1vNRFSd implements PaytmCommonApiListener {

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int ytgMq = 8;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public Zp.RFQ3AA8 mVipCashbackDataModel;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public LinearLayout noOffersView;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public ArrayList mArrayList;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String mGameId;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public MerchantStage mStage;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public net.one97.paytm.vipcashback.adapter.VVpVRy mTransactionsAdapter;

    /* JADX INFO: renamed from: net.one97.paytm.vipcashback.fragment.Qq2TyU2J$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Qq2TyU2J eszJ2B0a(String gameId, MerchantStage merchantStage) {
            Intrinsics.checkNotNullParameter(gameId, "gameId");
            Intrinsics.checkNotNullParameter(merchantStage, "merchantStage");
            Bundle bundle = new Bundle();
            bundle.putSerializable(p497q7.SFMiYa.CASHBACK_OFFER_ID, gameId);
            bundle.putSerializable(p497q7.SFMiYa.CASHBACK_STAGE_ITEM, merchantStage);
            Qq2TyU2J qq2TyU2J = new Qq2TyU2J();
            qq2TyU2J.setArguments(bundle);
            return qq2TyU2J;
        }

        public Companion() {
        }
    }

    public static final Unit ncaY0ovd(Qq2TyU2J qq2TyU2J) {
        N1vNRFSd.dxmdhl6(qq2TyU2J, false, 1, null);
        return Unit.INSTANCE;
    }

    public final MerchantStage awwDYus() {
        MerchantStage merchantStage = this.mStage;
        if (merchantStage != null) {
            return merchantStage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mStage");
        return null;
    }

    public final void bPMWP(net.one97.paytm.vipcashback.adapter.VVpVRy vVpVRy) {
        Intrinsics.checkNotNullParameter(vVpVRy, "<set-?>");
        this.mTransactionsAdapter = vVpVRy;
    }

    public final void cHqesYC(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mGameId = str;
    }

    public final ArrayList eKMa02P() {
        ArrayList arrayList = this.mArrayList;
        if (arrayList != null) {
            return arrayList;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mArrayList");
        return null;
    }

    public final Zp.RFQ3AA8 eYV4OT() {
        Zp.RFQ3AA8 rfq3aa8 = this.mVipCashbackDataModel;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mVipCashbackDataModel");
        return null;
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int p10, IJRPaytmDataModel p11, NetworkCustomError p12) {
        Intrinsics.checkNotNullParameter(p12, "p2");
        zPJpxWz();
        zECWbFJ(p12);
    }

    @Override // net.one97.paytm.vipcashback.fragment.N1vNRFSd
    public void initUI() {
        xdu68(new ArrayList());
        rVUZ0kT(new Zp.RFQ3AA8(true));
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        Context mContext = getMContext();
        Intrinsics.checkNotNull(mContext);
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(mContext, net.one97.paytm.common.widgets.Gyx10a.divider);
        Intrinsics.checkNotNull(drawableOsx7Pl0E);
        recyclerView.addItemDecoration(new p241hq.MY3jR(drawableOsx7Pl0E, 0));
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getMContext()));
        Context mContext2 = getMContext();
        Intrinsics.checkNotNull(mContext2);
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        bPMWP(new net.one97.paytm.vipcashback.adapter.VVpVRy(mContext2, recyclerView3, eKMa02P()));
        RecyclerView recyclerView4 = this.recyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView4 = null;
        }
        recyclerView4.setAdapter(sxFvHXY());
        N1vNRFSd.dxmdhl6(this, false, 1, null);
    }

    public final void k5jtefQd() {
        if (eYV4OT().oZ7qYn() == 1) {
            LinearLayout linearLayout = this.noOffersView;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noOffersView");
                linearLayout = null;
            }
            linearLayout.setVisibility(0);
        }
    }

    public final void kizXFy() {
        sxFvHXY().mK94T(null);
    }

    public final String nZA6mbkU() {
        String str = this.mGameId;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mGameId");
        return null;
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel response) {
        MerchantTransactions.Data data;
        ArrayList<TransactionsItem> transactions;
        if (isAdded()) {
            zPJpxWz();
            if (response == null || !(response instanceof MerchantTransactions)) {
                k5jtefQd();
                return;
            }
            MerchantTransactions merchantTransactions = (MerchantTransactions) response;
            if (merchantTransactions.getStatus() != 1 || merchantTransactions.getData() == null) {
                if (merchantTransactions.getErrors() == null || merchantTransactions.getErrors().size() <= 0) {
                    return;
                }
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                p411nc.SFMiYa sFMiYa = merchantTransactions.getErrors().get(0);
                Intrinsics.checkNotNullExpressionValue(sFMiYa, "get(...)");
                zECWbFJ(companion.cn2fu(sFMiYa));
                return;
            }
            MerchantTransactions.Data data2 = merchantTransactions.getData();
            if ((data2 != null ? data2.getTransactions() : null) == null || (data = merchantTransactions.getData()) == null || (transactions = data.getTransactions()) == null || transactions.isEmpty()) {
                k5jtefQd();
            } else {
                net.one97.paytm.vipcashback.adapter.VVpVRy vVpVRySxFvHXY = sxFvHXY();
                ArrayList<TransactionsItem> transactions2 = merchantTransactions.getData().getTransactions();
                Intrinsics.checkNotNullExpressionValue(transactions2, "getTransactions(...)");
                vVpVRySxFvHXY.wtGiK9b(transactions2);
                eYV4OT().qLLw0g(merchantTransactions.getData().getOldestTxnTime());
            }
            Zp.RFQ3AA8 rfq3aa8EYV4OT = eYV4OT();
            rfq3aa8EYV4OT.q1ORKN(rfq3aa8EYV4OT.oZ7qYn() + 1);
            if (merchantTransactions.getData().isNext()) {
                yhZm6();
            } else {
                kizXFy();
            }
        }
    }

    @Override // net.one97.paytm.vipcashback.fragment.N1vNRFSd, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(p497q7.SFMiYa.CASHBACK_OFFER_ID) : null;
        Intrinsics.checkNotNull(string);
        cHqesYC(string);
        Bundle arguments2 = getArguments();
        Serializable serializable = arguments2 != null ? arguments2.getSerializable(p497q7.SFMiYa.CASHBACK_STAGE_ITEM) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.common.entity.vipcashback.MerchantStage");
        y2LsG((MerchantStage) serializable);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(Mp.GU39Hcg.fragment_merchant_transactions, (ViewGroup) null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.recyclerView = (RecyclerView) view.findViewById(Mp.W7Cnq5.recycler_view);
        this.noOffersView = (LinearLayout) view.findViewById(Mp.W7Cnq5.noOffersView);
    }

    public final void rVUZ0kT(Zp.RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<set-?>");
        this.mVipCashbackDataModel = rfq3aa8;
    }

    public final void showProgress() {
        sxFvHXY().nyeBEo();
    }

    public final net.one97.paytm.vipcashback.adapter.VVpVRy sxFvHXY() {
        net.one97.paytm.vipcashback.adapter.VVpVRy vVpVRy = this.mTransactionsAdapter;
        if (vVpVRy != null) {
            return vVpVRy;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTransactionsAdapter");
        return null;
    }

    @Override // net.one97.paytm.vipcashback.fragment.N1vNRFSd
    public void wPmIc(boolean showLoader) throws UnsupportedEncodingException {
        ArrayList<Integer> stage = awwDYus().getStage();
        String strSubstring = "";
        if ((stage != null ? stage.size() : 0) > 0) {
            int size = awwDYus().getStage().size() - 1;
            if (size >= 0) {
                int i10 = 0;
                while (true) {
                    strSubstring = strSubstring + awwDYus().getStage().get(i10) + ",";
                    if (i10 == size) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        Zp.RFQ3AA8 rfq3aa8EYV4OT = eYV4OT();
        String strNZA6mbkU = nZA6mbkU();
        String str = getAi.protectt.app.security.attestation.RkpDetection.RKP_TAG java.lang.String();
        Intrinsics.checkNotNullExpressionValue(str, "<get-TAG>(...)");
        CJRCommonNetworkCall cJRCommonNetworkCallOsx7Pl0E = rfq3aa8EYV4OT.osx7Pl0E(this, strNZA6mbkU, strSubstring, str);
        if (!p497q7.Lx1jI.eGN7m5(getMContext())) {
            tGEOvI2(cJRCommonNetworkCallOsx7Pl0E);
        } else {
            showProgress();
            cJRCommonNetworkCallOsx7Pl0E.performNetworkRequest();
        }
    }

    public final void xdu68(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.mArrayList = arrayList;
    }

    public final void y2LsG(MerchantStage merchantStage) {
        Intrinsics.checkNotNullParameter(merchantStage, "<set-?>");
        this.mStage = merchantStage;
    }

    public final void yhZm6() {
        sxFvHXY().mK94T(new Function0() { // from class: net.one97.paytm.vipcashback.fragment.EY5bX
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Qq2TyU2J.ncaY0ovd(this.njNibPNp);
            }
        });
    }

    public final void zPJpxWz() {
        net.one97.paytm.vipcashback.adapter.AAnYcst.n84TFkA9(sxFvHXY(), false, 1, null);
    }
}
