package net.one97.paytm.coins.viewmodel;

import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.RNKsLmd;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.vipcashback.CashbackAllCards;
import net.one97.paytm.common.entity.vipcashback.RedemptionMetaData;
import net.one97.paytm.common.entity.vipcashback.ScratchCard;
import net.one97.paytm.common.entity.vipcashback.ScratchCardSectionListData;
import net.one97.paytm.common.entity.vipcashback.SourceMetaData;
import net.one97.paytm.vipcashback.helper.XbU7b;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import p653vc.BalanceModel;
import p653vc.CheckBalanceApiModel;
import p653vc.N1vNRFSd;
import p653vc.PaginatorModel;
import p653vc.PaytmCoinsPassBookModel;
import p653vc.ResponseModel;
import p653vc.TransactionHeader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b(\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J[\u0010\u001a\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\u0015\u0012\u0004\u0012\u00020\u00190\u00182\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0006j\b\u0012\u0004\u0012\u00020\u0014`\u00152\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001d\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010#\u001a\u00020\t2\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\u00152\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0013\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%¢\u0006\u0004\b'\u0010(J#\u0010)\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\u00150%¢\u0006\u0004\b)\u0010(J\u001d\u0010*\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\u0015¢\u0006\u0004\b*\u0010+J\u0013\u0010-\u001a\b\u0012\u0004\u0012\u00020,0%¢\u0006\u0004\b-\u0010(J\u0013\u0010.\u001a\b\u0012\u0004\u0012\u00020!0%¢\u0006\u0004\b.\u0010(J\u0013\u0010/\u001a\b\u0012\u0004\u0012\u00020!0%¢\u0006\u0004\b/\u0010(J\r\u00101\u001a\u000200¢\u0006\u0004\b1\u00102J\u0013\u00104\u001a\b\u0012\u0004\u0012\u0002030%¢\u0006\u0004\b4\u0010(J\u0013\u00106\u001a\b\u0012\u0004\u0012\u0002050%¢\u0006\u0004\b6\u0010(J\u0013\u00107\u001a\b\u0012\u0004\u0012\u00020!0%¢\u0006\u0004\b7\u0010(J\r\u00108\u001a\u00020!¢\u0006\u0004\b8\u00109J\r\u0010;\u001a\u00020:¢\u0006\u0004\b;\u0010<J\u0015\u0010>\u001a\u00020\t2\u0006\u0010=\u001a\u00020:¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\t¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\t¢\u0006\u0004\bB\u0010AJ\r\u0010C\u001a\u00020\t¢\u0006\u0004\bC\u0010AJ\r\u0010D\u001a\u00020\t¢\u0006\u0004\bD\u0010AJC\u0010H\u001a\u00020\t2\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\u00152\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010F\u001a\u0004\u0018\u00010E2\u0006\u0010G\u001a\u000200¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u0004\u0018\u00010E¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u000200¢\u0006\u0004\bL\u00102J\u0015\u0010N\u001a\u00020\t2\u0006\u0010M\u001a\u000200¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u000200¢\u0006\u0004\bP\u00102J\r\u0010Q\u001a\u00020\t¢\u0006\u0004\bQ\u0010AR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u001c\u0010V\u001a\b\u0012\u0004\u0012\u00020,0%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR,\u0010X\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\u00150%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010UR&\u0010[\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR&\u0010]\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010ZR\u001c\u0010_\u001a\b\u0012\u0004\u0012\u00020!0%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010UR\u001c\u0010a\u001a\b\u0012\u0004\u0012\u00020!0%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010UR\u0016\u0010e\u001a\u00020b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u001c\u0010g\u001a\b\u0012\u0004\u0012\u0002030%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010UR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010UR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020!0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010UR\u001c\u0010m\u001a\b\u0012\u0004\u0012\u0002050%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010UR\u0016\u0010p\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010s\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010v\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010x\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010oR\"\u0010}\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010r\u001a\u0004\bz\u00109\"\u0004\b{\u0010|R$\u0010\u0081\u0001\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b~\u0010r\u001a\u0004\b\u007f\u00109\"\u0005\b\u0080\u0001\u0010|R)\u0010F\u001a\u0004\u0018\u00010E8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0005\b\u0084\u0001\u0010K\"\u0006\b\u0085\u0001\u0010\u0086\u0001R%\u0010G\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010o\u001a\u0005\b\u0088\u0001\u00102\"\u0005\b\u0089\u0001\u0010O¨\u0006\u008a\u0001"}, d2 = {"Lnet/one97/paytm/coins/viewmodel/PaytmCoinsViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/coins/repository/AAnYcst;", "coinRepository", "<init>", "(Lnet/one97/paytm/coins/repository/AAnYcst;)V", "Ljava/util/ArrayList;", "Lvc/N1vNRFSd;", "transactionList", "", "kYt7w", "(Ljava/util/ArrayList;)V", "Lcom/paytm/network/model/IJRPaytmDataModel;", "response", "m8rcW6", "(Lcom/paytm/network/model/IJRPaytmDataModel;)V", "Lnet/one97/paytm/common/entity/vipcashback/ScratchCardSectionListData;", "data", "ahxwvx7", "(Lnet/one97/paytm/common/entity/vipcashback/ScratchCardSectionListData;)V", "Lnet/one97/paytm/common/entity/vipcashback/ScratchCard;", "Lkotlin/collections/ArrayList;", "scratchCards", "pendingList", "Lkotlin/Pair;", "", "pYrsb", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)Lkotlin/Pair;", "scratchCard", "creditPoints", "gUh8W", "(Lnet/one97/paytm/common/entity/vipcashback/ScratchCard;D)Lvc/N1vNRFSd;", "list", "", "isNext", "eGN7m5", "(Ljava/util/ArrayList;DZ)V", "Landroidx/lifecycle/AfGFIA;", "", "xaBTL6e", "()Landroidx/lifecycle/AfGFIA;", "vtWRdB6", "lRish", "()Ljava/util/ArrayList;", "Lvc/AAnYcst;", "zY0gbzI", "rGuJugJ", "fxjjp3L", "", "mO2eijT", "()Ljava/lang/String;", "Lcom/paytm/network/model/NetworkCustomError;", "dQccS3", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "cS1hSU", "lLajV96G", "lJEvO", "()Z", "", "rOicYIrx", "()I", "newOffset", "uGNMI", "(I)V", "t6NhO2", "()V", "znIff", "jcL6PiUV", "bbHLTg0", "", "beforeTime", "excludedId", "o8XBpFs", "(Ljava/util/ArrayList;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;)V", "kHUok5hr", "()Ljava/lang/Long;", "lAA5v0F", "merchantTransactionId", "hOufK", "(Ljava/lang/String;)V", "aaT6EaG", "zqwV0", "njNibPNp", "Lnet/one97/paytm/coins/repository/AAnYcst;", "vo5p9AUA", "Landroidx/lifecycle/AfGFIA;", "balanceApiModel", "gmzPK", "loyatyPointsList", "zYD7SXW6", "Ljava/util/ArrayList;", "loyaltyArrayList", "xINpNt2d", "loyaltyPendingList", "fdmP9GD", "passBookFailureError", "vskcqLTQ", "checkBalanceFailureError", "Lvc/W7Cnq5;", "pz7TsV", "Lvc/W7Cnq5;", "paginatorModel", "dNE3s", "networkCustomError", "i2VlO", "creditPointsSuccess", "zigsCJW", "listEmptyObserver", "ca3iT", "redeemOrderSummary", "bBHqyf", "Ljava/lang/String;", "initialPaytmCoinCount", "xnFvJEz", "Z", "hasMoreData", "cOkM2", "I", "offset", "sRtu3PUY", "pointsPendingText", "ytgMq", "rJZoEBN", "setNextMore", "(Z)V", "isNextMore", "lw3QOa", "nTsRtF9", "eeGvX4e", "isLoadMoreCalled", "qLTwSRg", "Ljava/lang/Long;", "getBeforeTime", "kwniG", "(Ljava/lang/Long;)V", "kEFka3", "getExcludedId", "setExcludedId", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmCoinsViewModel extends Q5YIo {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public String initialPaytmCoinCount;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public int offset;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public AfGFIA redeemOrderSummary;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public AfGFIA networkCustomError;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public AfGFIA passBookFailureError;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public AfGFIA loyatyPointsList;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final AfGFIA creditPointsSuccess;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public String excludedId;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public boolean isLoadMoreCalled;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final net.one97.paytm.coins.repository.AAnYcst coinRepository;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public PaginatorModel paginatorModel;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public Long beforeTime;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public String pointsPendingText;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public AfGFIA balanceApiModel;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public AfGFIA checkBalanceFailureError;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ArrayList loyaltyPendingList;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public boolean hasMoreData;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public boolean isNextMore;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public ArrayList loyaltyArrayList;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final AfGFIA listEmptyObserver;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd {
        public AAnYcst() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(XbU7b result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (!(result instanceof XbU7b.RFQ3AA8)) {
                PaytmCoinsViewModel.this.eeGvX4e(false);
                return;
            }
            PaytmCoinsViewModel.this.eeGvX4e(false);
            PaytmCoinsViewModel paytmCoinsViewModel = PaytmCoinsViewModel.this;
            Object objEszJ2B0a = ((XbU7b.RFQ3AA8) result).eszJ2B0a();
            Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type com.paytm.network.model.IJRPaytmDataModel");
            paytmCoinsViewModel.m8rcW6((IJRPaytmDataModel) objEszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements RNKsLmd {
        public LNd998w() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(XbU7b result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result instanceof XbU7b.RFQ3AA8) {
                XbU7b.RFQ3AA8 rfq3aa8 = (XbU7b.RFQ3AA8) result;
                if (rfq3aa8.eszJ2B0a() instanceof CJROrderSummary) {
                    PaytmCoinsViewModel.this.redeemOrderSummary.postValue(rfq3aa8.eszJ2B0a());
                    return;
                } else {
                    PaytmCoinsViewModel.this.networkCustomError.postValue(new NetworkCustomError());
                    return;
                }
            }
            if (result instanceof XbU7b.MY3jR) {
                XbU7b.MY3jR mY3jR = (XbU7b.MY3jR) result;
                if (mY3jR.eszJ2B0a() != null) {
                    AfGFIA afGFIA = PaytmCoinsViewModel.this.networkCustomError;
                    NetworkCustomError networkCustomErrorEszJ2B0a = mY3jR.eszJ2B0a();
                    Intrinsics.checkNotNull(networkCustomErrorEszJ2B0a);
                    afGFIA.postValue(networkCustomErrorEszJ2B0a);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RNKsLmd {
        public MY3jR() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(XbU7b result) {
            String activeBalance;
            Intrinsics.checkNotNullParameter(result, "result");
            if (!(result instanceof XbU7b.RFQ3AA8)) {
                if (result instanceof XbU7b.MY3jR) {
                    PaytmCoinsViewModel.this.checkBalanceFailureError.postValue(Boolean.TRUE);
                    AfGFIA afGFIA = PaytmCoinsViewModel.this.networkCustomError;
                    NetworkCustomError networkCustomErrorEszJ2B0a = ((XbU7b.MY3jR) result).eszJ2B0a();
                    Intrinsics.checkNotNull(networkCustomErrorEszJ2B0a);
                    afGFIA.postValue(networkCustomErrorEszJ2B0a);
                    return;
                }
                return;
            }
            XbU7b.RFQ3AA8 rfq3aa8 = (XbU7b.RFQ3AA8) result;
            if (!(rfq3aa8.eszJ2B0a() instanceof CheckBalanceApiModel)) {
                PaytmCoinsViewModel.this.checkBalanceFailureError.postValue(Boolean.TRUE);
                return;
            }
            PaytmCoinsViewModel.this.balanceApiModel.postValue(rfq3aa8.eszJ2B0a());
            BalanceModel response = ((CheckBalanceApiModel) rfq3aa8.eszJ2B0a()).getResponse();
            if (response == null || (activeBalance = response.getActiveBalance()) == null) {
                return;
            }
            PaytmCoinsViewModel.this.initialPaytmCoinCount = activeBalance;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements RNKsLmd {
        public RFQ3AA8() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(XbU7b result) {
            ArrayList<N1vNRFSd> loyaltyPoints;
            Intrinsics.checkNotNullParameter(result, "result");
            if (!(result instanceof XbU7b.RFQ3AA8)) {
                if (result instanceof XbU7b.MY3jR) {
                    AfGFIA afGFIA = PaytmCoinsViewModel.this.networkCustomError;
                    NetworkCustomError networkCustomErrorEszJ2B0a = ((XbU7b.MY3jR) result).eszJ2B0a();
                    Intrinsics.checkNotNull(networkCustomErrorEszJ2B0a);
                    afGFIA.postValue(networkCustomErrorEszJ2B0a);
                    return;
                }
                return;
            }
            XbU7b.RFQ3AA8 rfq3aa8 = (XbU7b.RFQ3AA8) result;
            if (!(rfq3aa8.eszJ2B0a() instanceof PaytmCoinsPassBookModel)) {
                PaytmCoinsViewModel.this.passBookFailureError.postValue(Boolean.TRUE);
                return;
            }
            ResponseModel response = ((PaytmCoinsPassBookModel) rfq3aa8.eszJ2B0a()).getResponse();
            if ((response != null ? response.getPaginator() : null) != null) {
                PaytmCoinsViewModel paytmCoinsViewModel = PaytmCoinsViewModel.this;
                ResponseModel response2 = ((PaytmCoinsPassBookModel) rfq3aa8.eszJ2B0a()).getResponse();
                Intrinsics.checkNotNull(response2);
                PaginatorModel paginator = response2.getPaginator();
                Intrinsics.checkNotNull(paginator);
                paytmCoinsViewModel.paginatorModel = paginator;
            }
            ResponseModel response3 = ((PaytmCoinsPassBookModel) rfq3aa8.eszJ2B0a()).getResponse();
            if (response3 == null || (loyaltyPoints = response3.getLoyaltyPoints()) == null) {
                PaytmCoinsViewModel.this.passBookFailureError.postValue(Boolean.TRUE);
                return;
            }
            PaytmCoinsViewModel paytmCoinsViewModel2 = PaytmCoinsViewModel.this;
            paytmCoinsViewModel2.kYt7w(loyaltyPoints);
            paytmCoinsViewModel2.jcL6PiUV();
            paytmCoinsViewModel2.loyatyPointsList.postValue(paytmCoinsViewModel2.loyaltyArrayList);
            paytmCoinsViewModel2.uGNMI(paytmCoinsViewModel2.offset + 1);
        }
    }

    public PaytmCoinsViewModel(net.one97.paytm.coins.repository.AAnYcst coinRepository) {
        Intrinsics.checkNotNullParameter(coinRepository, "coinRepository");
        this.coinRepository = coinRepository;
        this.balanceApiModel = new AfGFIA();
        this.loyatyPointsList = new AfGFIA();
        this.loyaltyArrayList = new ArrayList();
        this.loyaltyPendingList = new ArrayList();
        this.passBookFailureError = new AfGFIA();
        this.checkBalanceFailureError = new AfGFIA();
        this.paginatorModel = new PaginatorModel(null, null, null, null, 15, null);
        this.networkCustomError = new AfGFIA();
        this.creditPointsSuccess = new AfGFIA();
        this.listEmptyObserver = new AfGFIA();
        this.redeemOrderSummary = new AfGFIA();
        this.initialPaytmCoinCount = "0";
        this.hasMoreData = true;
        this.offset = 1;
        this.pointsPendingText = "";
        this.excludedId = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void kYt7w(ArrayList transactionList) {
        String strEszJ2B0a;
        if (transactionList.size() == 0) {
            this.hasMoreData = false;
        }
        if (this.loyaltyArrayList.size() > 0) {
            p682wc.RFQ3AA8 rfq3aa8 = p682wc.RFQ3AA8.eszJ2B0a;
            String accountingTimestamp = ((N1vNRFSd) CollectionsKt.last((List) this.loyaltyArrayList)).getAccountingTimestamp();
            Intrinsics.checkNotNull(accountingTimestamp);
            strEszJ2B0a = rfq3aa8.eszJ2B0a(accountingTimestamp, "yyyy-MM-dd HH:mm:ss", "MMMM yyyy");
        } else {
            strEszJ2B0a = "";
        }
        Iterator it2 = transactionList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            N1vNRFSd n1vNRFSd = (N1vNRFSd) next;
            p682wc.RFQ3AA8 rfq3aa9 = p682wc.RFQ3AA8.eszJ2B0a;
            String accountingTimestamp2 = n1vNRFSd.getAccountingTimestamp();
            Intrinsics.checkNotNull(accountingTimestamp2);
            String strEszJ2B0a2 = rfq3aa9.eszJ2B0a(accountingTimestamp2, "yyyy-MM-dd HH:mm:ss", "MMMM yyyy");
            if (this.loyaltyArrayList.size() == 0) {
                this.loyaltyArrayList.add(new TransactionHeader(strEszJ2B0a2));
            } else if (!StringsKt.equals(strEszJ2B0a2, strEszJ2B0a, true)) {
                this.loyaltyArrayList.add(new TransactionHeader(strEszJ2B0a2));
            }
            String accountingTimestamp3 = n1vNRFSd.getAccountingTimestamp();
            Intrinsics.checkNotNull(accountingTimestamp3);
            n1vNRFSd.setFormattedTxnTime(rfq3aa9.zDWsfFRp(rfq3aa9.eszJ2B0a(accountingTimestamp3, "yyyy-MM-dd HH:mm:ss", "dd MMM, hh:mm a")));
            n1vNRFSd.setTxnDate(strEszJ2B0a2);
            this.loyaltyArrayList.add(n1vNRFSd);
            strEszJ2B0a = strEszJ2B0a2;
        }
    }

    /* JADX INFO: renamed from: aaT6EaG, reason: from getter */
    public final String getPointsPendingText() {
        return this.pointsPendingText;
    }

    public final void ahxwvx7(ScratchCardSectionListData data) {
        this.beforeTime = data.getBeforeTime();
        ArrayList<Long> excludedIds = data.getExcludedIds();
        if (excludedIds != null) {
            this.excludedId = TextUtils.join(",", excludedIds);
        }
        this.isNextMore = data.getIsNext();
    }

    public final void bbHLTg0() {
        this.coinRepository.zDWsfFRp(this.beforeTime, this.excludedId).observeForever(new AAnYcst());
    }

    /* JADX INFO: renamed from: cS1hSU, reason: from getter */
    public final AfGFIA getRedeemOrderSummary() {
        return this.redeemOrderSummary;
    }

    /* JADX INFO: renamed from: dQccS3, reason: from getter */
    public final AfGFIA getNetworkCustomError() {
        return this.networkCustomError;
    }

    public final void eGN7m5(ArrayList list, double creditPoints, boolean isNext) {
        if (list.isEmpty()) {
            this.listEmptyObserver.postValue(Boolean.TRUE);
            return;
        }
        this.loyaltyPendingList.addAll(list);
        Triple triple = new Triple(Double.valueOf(creditPoints), list, Boolean.valueOf(isNext));
        if (creditPoints != 0.0d) {
            this.pointsPendingText = p682wc.LNd998w.eszJ2B0a(creditPoints) + (isNext ? ku.XbU7b.ANY_NON_NULL_MARKER : "");
        }
        this.creditPointsSuccess.postValue(triple);
    }

    public final void eeGvX4e(boolean z10) {
        this.isLoadMoreCalled = z10;
    }

    /* JADX INFO: renamed from: fxjjp3L, reason: from getter */
    public final AfGFIA getCheckBalanceFailureError() {
        return this.checkBalanceFailureError;
    }

    public final N1vNRFSd gUh8W(ScratchCard scratchCard, double creditPoints) {
        SourceMetaData sourceMetaData;
        SourceMetaData sourceMetaData2;
        SourceMetaData sourceMetaData3;
        SourceMetaData sourceMetaData4;
        SourceMetaData sourceMetaData5;
        Long createdAt;
        RedemptionMetaData redemptionMetaData;
        N1vNRFSd n1vNRFSd = new N1vNRFSd(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        n1vNRFSd.setAccountingAmount((scratchCard == null || (redemptionMetaData = scratchCard.getRedemptionMetaData()) == null) ? null : redemptionMetaData.getAmount());
        n1vNRFSd.setAccountingTimestamp(CommonMethods.eszJ2B0a.fk0tr((scratchCard == null || (createdAt = scratchCard.getCreatedAt()) == null) ? 0L : createdAt.longValue(), "yyyy-MM-dd HH:mm:ss"));
        n1vNRFSd.setAccountingType("");
        n1vNRFSd.setActiveBalance(p682wc.LNd998w.eszJ2B0a(creditPoints));
        n1vNRFSd.setSuccessful(Boolean.FALSE);
        n1vNRFSd.setTransactionType("PENDING");
        n1vNRFSd.setExpiryTime("");
        n1vNRFSd.setExtendInfo(new p653vc.LNd998w((scratchCard == null || (sourceMetaData5 = scratchCard.getSourceMetaData()) == null) ? null : sourceMetaData5.getOfferName(), (scratchCard == null || (sourceMetaData4 = scratchCard.getSourceMetaData()) == null) ? null : sourceMetaData4.getDeeplink(), scratchCard != null ? scratchCard.getEarnedFor() : null, (scratchCard == null || (sourceMetaData3 = scratchCard.getSourceMetaData()) == null) ? null : sourceMetaData3.getOfferName(), (scratchCard == null || (sourceMetaData2 = scratchCard.getSourceMetaData()) == null) ? null : sourceMetaData2.getOfferIconUrl(), (scratchCard == null || (sourceMetaData = scratchCard.getSourceMetaData()) == null) ? null : sourceMetaData.getOfferDescription(), null, null, null, null, 960, null));
        n1vNRFSd.setRedemptionText(scratchCard != null ? scratchCard.getRedemptionText() : null);
        return n1vNRFSd;
    }

    public final void hOufK(String merchantTransactionId) {
        Intrinsics.checkNotNullParameter(merchantTransactionId, "merchantTransactionId");
        this.coinRepository.eszJ2B0a(merchantTransactionId).observeForever(new LNd998w());
    }

    public final void jcL6PiUV() {
        for (N1vNRFSd n1vNRFSd : this.loyaltyArrayList) {
            String accountingAmount = n1vNRFSd.getAccountingAmount();
            if (accountingAmount != null && !StringsKt.isBlank(accountingAmount)) {
                String accountingAmount2 = n1vNRFSd.getAccountingAmount();
                Intrinsics.checkNotNull(accountingAmount2);
                n1vNRFSd.setFormattedAmountText(p682wc.LNd998w.eszJ2B0a(Double.parseDouble(accountingAmount2)));
            }
            String activeBalance = n1vNRFSd.getActiveBalance();
            if (activeBalance != null && !StringsKt.isBlank(activeBalance)) {
                String activeBalance2 = n1vNRFSd.getActiveBalance();
                Intrinsics.checkNotNull(activeBalance2);
                n1vNRFSd.setFormattedActiveBalanceText(p682wc.LNd998w.eszJ2B0a(Double.parseDouble(activeBalance2)));
            }
        }
    }

    /* JADX INFO: renamed from: kHUok5hr, reason: from getter */
    public final Long getBeforeTime() {
        return this.beforeTime;
    }

    public final void kwniG(Long l10) {
        this.beforeTime = l10;
    }

    /* JADX INFO: renamed from: lAA5v0F, reason: from getter */
    public final String getExcludedId() {
        return this.excludedId;
    }

    public final boolean lJEvO() {
        PaginatorModel paginatorModel;
        if (this.offset > 1 && (paginatorModel = this.paginatorModel) != null) {
            if (paginatorModel.getTotalPage() == null) {
                this.hasMoreData = false;
            } else {
                int i10 = this.offset;
                Integer totalPage = this.paginatorModel.getTotalPage();
                Intrinsics.checkNotNull(totalPage);
                if (i10 > totalPage.intValue()) {
                    this.hasMoreData = false;
                }
            }
        }
        return this.hasMoreData;
    }

    /* JADX INFO: renamed from: lLajV96G, reason: from getter */
    public final AfGFIA getListEmptyObserver() {
        return this.listEmptyObserver;
    }

    /* JADX INFO: renamed from: lRish, reason: from getter */
    public final ArrayList getLoyaltyPendingList() {
        return this.loyaltyPendingList;
    }

    public final void m8rcW6(IJRPaytmDataModel response) {
        ScratchCardSectionListData scratchCardSectionListData;
        CashbackAllCards cashbackAllCards = response instanceof CashbackAllCards ? (CashbackAllCards) response : null;
        if (cashbackAllCards == null || (scratchCardSectionListData = cashbackAllCards.data) == null) {
            return;
        }
        ahxwvx7(scratchCardSectionListData);
        ArrayList<ScratchCard> scratchCardList = scratchCardSectionListData.getScratchCardList();
        if (scratchCardList == null || scratchCardList.isEmpty()) {
            eGN7m5(new ArrayList(), 0.0d, scratchCardSectionListData.getIsNext());
        } else {
            Pair pairPYrsb = pYrsb(scratchCardList, this.loyaltyPendingList);
            eGN7m5((ArrayList) pairPYrsb.component1(), ((Number) pairPYrsb.component2()).doubleValue(), scratchCardSectionListData.getIsNext());
        }
    }

    /* JADX INFO: renamed from: mO2eijT, reason: from getter */
    public final String getInitialPaytmCoinCount() {
        return this.initialPaytmCoinCount;
    }

    /* JADX INFO: renamed from: nTsRtF9, reason: from getter */
    public final boolean getIsLoadMoreCalled() {
        return this.isLoadMoreCalled;
    }

    public final void o8XBpFs(ArrayList list, Boolean isNext, Long beforeTime, String excludedId) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(excludedId, "excludedId");
        this.loyaltyPendingList = list;
        this.beforeTime = beforeTime;
        this.excludedId = excludedId;
        if (Intrinsics.areEqual(isNext, Boolean.TRUE)) {
            this.isNextMore = true;
        } else if (Intrinsics.areEqual(isNext, Boolean.FALSE)) {
            this.isNextMore = false;
        } else {
            if (isNext != null) {
                throw new NoWhenBranchMatchedException();
            }
            this.isNextMore = false;
        }
    }

    public final Pair pYrsb(ArrayList scratchCards, ArrayList pendingList) {
        RedemptionMetaData redemptionMetaData;
        String amount;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = scratchCards.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        double d10 = 0.0d;
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            ScratchCard scratchCard = (ScratchCard) next;
            if (pendingList.isEmpty() && (redemptionMetaData = scratchCard.getRedemptionMetaData()) != null && (amount = redemptionMetaData.getAmount()) != null) {
                d10 += Double.parseDouble(amount);
            }
            arrayList.add(gUh8W(scratchCard, d10));
        }
        return TuplesKt.to(arrayList, Double.valueOf(d10));
    }

    /* JADX INFO: renamed from: rGuJugJ, reason: from getter */
    public final AfGFIA getPassBookFailureError() {
        return this.passBookFailureError;
    }

    /* JADX INFO: renamed from: rJZoEBN, reason: from getter */
    public final boolean getIsNextMore() {
        return this.isNextMore;
    }

    public final int rOicYIrx() {
        ArrayList arrayList = this.loyaltyArrayList;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final void t6NhO2() {
        this.coinRepository.aXYSYCVY().observeForever(new MY3jR());
    }

    public final void uGNMI(int newOffset) {
        this.offset = newOffset;
    }

    /* JADX INFO: renamed from: vtWRdB6, reason: from getter */
    public final AfGFIA getLoyatyPointsList() {
        return this.loyatyPointsList;
    }

    /* JADX INFO: renamed from: xaBTL6e, reason: from getter */
    public final AfGFIA getCreditPointsSuccess() {
        return this.creditPointsSuccess;
    }

    /* JADX INFO: renamed from: zY0gbzI, reason: from getter */
    public final AfGFIA getBalanceApiModel() {
        return this.balanceApiModel;
    }

    public final void znIff() {
        this.coinRepository.eLbhX59K(this.offset).observeForever(new RFQ3AA8());
    }

    public final void zqwV0() {
        this.redeemOrderSummary = new AfGFIA();
    }
}
