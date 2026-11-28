package net.one97.paytm.vipcashback.helper;

import android.text.TextUtils;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.vipcashback.CashBackBaseMyOfferModalV4;
import net.one97.paytm.common.entity.vipcashback.CashBackTxnOrderStatus;
import net.one97.paytm.common.entity.vipcashback.CashbackAdsScratchCardStatus;
import net.one97.paytm.common.entity.vipcashback.CashbackAllCards;
import net.one97.paytm.common.entity.vipcashback.Data;
import net.one97.paytm.common.entity.vipcashback.GratificationDataModel;
import net.one97.paytm.common.entity.vipcashback.GratificationScratchCardData;
import net.one97.paytm.common.entity.vipcashback.PostTxnScratchCardWrapper;
import net.one97.paytm.common.entity.vipcashback.ScratchCard;
import net.one97.paytm.common.entity.vipcashback.ScratchCardData;
import net.one97.paytm.common.entity.vipcashback.ScratchCardImagesList;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u000e\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010\"\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\b\u0010 \u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u001a¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u001a¢\u0006\u0004\b(\u0010&J\u0017\u0010*\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b*\u0010+J\u0015\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J/\u00105\u001a\u00020\u00042\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u0004002\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000403¢\u0006\u0004\b5\u00106R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0016\u0010A\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R$\u0010G\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010&R$\u0010K\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010C\u001a\u0004\bI\u0010E\"\u0004\bJ\u0010&R$\u0010O\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010C\u001a\u0004\bM\u0010E\"\u0004\bN\u0010&R\"\u0010V\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR*\u0010^\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010W8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u0016\u0010`\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010QR$\u0010h\u001a\u0004\u0018\u00010a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR*\u0010n\u001a\u0016\u0012\u0004\u0012\u00020j\u0018\u00010ij\n\u0012\u0004\u0012\u00020j\u0018\u0001`k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u001c\u0010s\u001a\b\u0012\u0004\u0012\u00020p0o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u001c\u0010v\u001a\b\u0012\u0004\u0012\u00020t0o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010rR\u001c\u0010y\u001a\b\u0012\u0004\u0012\u00020w0o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010rR\u001c\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00060o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010rR*\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0o8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b|\u0010r\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R?\u0010\u0086\u0001\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0005\u0012\u00030\u0082\u00010ij\t\u0012\u0005\u0012\u00030\u0082\u0001`k0o8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0083\u0001\u0010r\u001a\u0005\b\u0084\u0001\u0010~\"\u0006\b\u0085\u0001\u0010\u0080\u0001R?\u0010\u008a\u0001\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0005\u0012\u00030\u0082\u00010ij\t\u0012\u0005\u0012\u00030\u0082\u0001`k0o8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0087\u0001\u0010r\u001a\u0005\b\u0088\u0001\u0010~\"\u0006\b\u0089\u0001\u0010\u0080\u0001R\u001b\u0010\u008e\u0001\u001a\t\u0012\u0004\u0012\u00020p0\u008b\u00018F¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001b\u0010\u0090\u0001\u001a\t\u0012\u0004\u0012\u00020t0\u008b\u00018F¢\u0006\b\u001a\u0006\b\u008f\u0001\u0010\u008d\u0001R\u001b\u0010\u0092\u0001\u001a\t\u0012\u0004\u0012\u00020w0\u008b\u00018F¢\u0006\b\u001a\u0006\b\u0091\u0001\u0010\u008d\u0001R\u001b\u0010\u0094\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u008b\u00018F¢\u0006\b\u001a\u0006\b\u0093\u0001\u0010\u008d\u0001¨\u0006\u0095\u0001"}, d2 = {"Lnet/one97/paytm/vipcashback/helper/PostTxnCashbackViewModel;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "", "aaT6EaG", "", "lRish", "()Z", "isAssured", "isLocked", "", "count", "isInitailisedState", "vtWRdB6", "(ZZIZ)V", "Lnet/one97/paytm/common/entity/vipcashback/CashBackBaseMyOfferModalV4;", "response", "xaBTL6e", "(Lnet/one97/paytm/common/entity/vipcashback/CashBackBaseMyOfferModalV4;)V", "Lnet/one97/paytm/common/entity/vipcashback/CashbackAllCards;", "lAA5v0F", "(Lnet/one97/paytm/common/entity/vipcashback/CashbackAllCards;)V", "Lnet/one97/paytm/common/entity/vipcashback/CashBackTxnOrderStatus;", "fxjjp3L", "(Lnet/one97/paytm/common/entity/vipcashback/CashBackTxnOrderStatus;)V", "", "amount", "", "ueK9oLv", "(Ljava/lang/String;)J", "txnId", "orderId", "otherParam", "dQccS3", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", "ids", "t6NhO2", "(Ljava/lang/String;)V", "data", "znIff", "queryParam", "rGuJugJ", "(Ljava/lang/String;)Z", "Lnet/one97/paytm/common/entity/vipcashback/GratificationDataModel;", "gratificationDataModel", "lLajV96G", "(Lnet/one97/paytm/common/entity/vipcashback/GratificationDataModel;)Z", "Lkotlin/Function1;", "Lnet/one97/paytm/common/entity/vipcashback/CashbackAdsScratchCardStatus;", "updateAdsDataCallback", "Lkotlin/Function0;", "errorCallBack", "p5ixf7A", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "LPp/AAnYcst;", "njNibPNp", "LPp/AAnYcst;", "vZ7b2", "()LPp/AAnYcst;", "setRepository", "(LPp/AAnYcst;)V", "repository", "vo5p9AUA", "Z", "isLockedCardAvailable", "gmzPK", "Ljava/lang/String;", "getMTxn", "()Ljava/lang/String;", "setMTxn", "mTxn", "zYD7SXW6", "getMOrderId", "setMOrderId", "mOrderId", "xINpNt2d", "getMOtherParam", "setMOtherParam", "mOtherParam", "fdmP9GD", "I", "getApiTryCount", "()I", "setApiTryCount", "(I)V", "apiTryCount", "", "vskcqLTQ", "Ljava/util/List;", "getApiRetryAttemptsInterval", "()Ljava/util/List;", "setApiRetryAttemptsInterval", "(Ljava/util/List;)V", "apiRetryAttemptsInterval", "pz7TsV", "assuredGratificationCount", "Lnc/Jg4Z0Io9;", "dNE3s", "Lnc/Jg4Z0Io9;", "getMPostTxnSyncResponse", "()Lnc/Jg4Z0Io9;", "setMPostTxnSyncResponse", "(Lnc/Jg4Z0Io9;)V", "mPostTxnSyncResponse", "Ljava/util/ArrayList;", "Lnet/one97/paytm/common/entity/vipcashback/ScratchCard;", "Lkotlin/collections/ArrayList;", "i2VlO", "Ljava/util/ArrayList;", "scratchCards", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/common/entity/vipcashback/PostTxnScratchCardWrapper;", "zigsCJW", "Landroidx/lifecycle/AfGFIA;", "_openScratchCard", "Lcom/paytm/network/CJRCommonNetworkCall;", "ca3iT", "_showNetworkError", "Lcom/paytm/network/model/NetworkCustomError;", "bBHqyf", "_showError", "xnFvJEz", "_notifyH5", "cOkM2", "bbHLTg0", "()Landroidx/lifecycle/AfGFIA;", "setScratchCardListEvent", "(Landroidx/lifecycle/AfGFIA;)V", "scratchCardListEvent", "Lnet/one97/paytm/common/entity/vipcashback/ScratchCardData;", "sRtu3PUY", "zY0gbzI", "set_openScratchCardV6", "_openScratchCardV6", "ytgMq", "hk3cm", "setReservedAdsCardObserver", "reservedAdsCardObserver", "Landroidx/lifecycle/ZKBAd;", "i8UtiT", "()Landroidx/lifecycle/ZKBAd;", "openScratchCard", "kHUok5hr", "showNetworkError", "mO2eijT", "showError", "vY04b", "notifyH5", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PostTxnCashbackViewModel extends androidx.lifecycle.Q5YIo {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public p411nc.Jg4Z0Io9 mPostTxnSyncResponse;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String mTxn;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public ArrayList scratchCards;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Pp.AAnYcst repository;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public int assuredGratificationCount;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean isLockedCardAvailable;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public List apiRetryAttemptsInterval;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String mOtherParam;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String mOrderId;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public int apiTryCount = -1;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA _openScratchCard = new androidx.lifecycle.AfGFIA();

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA _showNetworkError = new androidx.lifecycle.AfGFIA();

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA _showError = new androidx.lifecycle.AfGFIA();

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA _notifyH5 = new androidx.lifecycle.AfGFIA();

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA scratchCardListEvent = new androidx.lifecycle.AfGFIA();

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA _openScratchCardV6 = new androidx.lifecycle.AfGFIA();

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA reservedAdsCardObserver = new androidx.lifecycle.AfGFIA();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements androidx.lifecycle.RNKsLmd {
        public AAnYcst() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(XbU7b result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result instanceof XbU7b.RFQ3AA8) {
                Object objEszJ2B0a = ((XbU7b.RFQ3AA8) result).eszJ2B0a();
                if (objEszJ2B0a instanceof CashBackBaseMyOfferModalV4) {
                    PostTxnCashbackViewModel.this.xaBTL6e((CashBackBaseMyOfferModalV4) objEszJ2B0a);
                    return;
                }
                return;
            }
            if (result instanceof XbU7b.MY3jR) {
                if (((XbU7b.MY3jR) result).aXYSYCVY() instanceof CashBackBaseMyOfferModalV4) {
                    PostTxnCashbackViewModel.this._notifyH5.setValue(Boolean.FALSE);
                }
            } else if (result instanceof XbU7b.N1vNRFSd) {
                PostTxnCashbackViewModel.this._showNetworkError.setValue(((XbU7b.N1vNRFSd) result).eszJ2B0a());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements androidx.lifecycle.RNKsLmd {
        public LNd998w() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(XbU7b result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result instanceof XbU7b.RFQ3AA8) {
                Object objEszJ2B0a = ((XbU7b.RFQ3AA8) result).eszJ2B0a();
                if (objEszJ2B0a instanceof CashBackTxnOrderStatus) {
                    PostTxnCashbackViewModel.this.fxjjp3L((CashBackTxnOrderStatus) objEszJ2B0a);
                    return;
                }
                return;
            }
            if (result instanceof XbU7b.MY3jR) {
                if (((XbU7b.MY3jR) result).aXYSYCVY() instanceof CashBackBaseMyOfferModalV4) {
                    PostTxnCashbackViewModel.this._notifyH5.setValue(Boolean.FALSE);
                }
            } else if (result instanceof XbU7b.N1vNRFSd) {
                androidx.lifecycle.AfGFIA afGFIA = PostTxnCashbackViewModel.this._showNetworkError;
                CJRCommonNetworkCall cJRCommonNetworkCallEszJ2B0a = ((XbU7b.N1vNRFSd) result).eszJ2B0a();
                Intrinsics.checkNotNull(cJRCommonNetworkCallEszJ2B0a, "null cannot be cast to non-null type com.paytm.network.CJRCommonNetworkCall");
                afGFIA.setValue(cJRCommonNetworkCallEszJ2B0a);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.lifecycle.RNKsLmd {
        public MY3jR() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(XbU7b result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result instanceof XbU7b.RFQ3AA8) {
                Object objEszJ2B0a = ((XbU7b.RFQ3AA8) result).eszJ2B0a();
                if (objEszJ2B0a instanceof CashbackAllCards) {
                    PostTxnCashbackViewModel.this.lAA5v0F((CashbackAllCards) objEszJ2B0a);
                    return;
                }
                return;
            }
            if (!(result instanceof XbU7b.MY3jR)) {
                if (result instanceof XbU7b.N1vNRFSd) {
                    PostTxnCashbackViewModel.this._showNetworkError.setValue(((XbU7b.N1vNRFSd) result).eszJ2B0a());
                }
            } else if (((XbU7b.MY3jR) result).aXYSYCVY() instanceof CashbackAllCards) {
                PostTxnCashbackViewModel postTxnCashbackViewModel = PostTxnCashbackViewModel.this;
                PostTxnCashbackViewModel.rOicYIrx(postTxnCashbackViewModel, true, false, postTxnCashbackViewModel.assuredGratificationCount, false, 8, null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public N1vNRFSd(Function1 function) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements androidx.lifecycle.RNKsLmd {
        public RFQ3AA8() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(XbU7b result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result instanceof XbU7b.RFQ3AA8) {
                Object objEszJ2B0a = ((XbU7b.RFQ3AA8) result).eszJ2B0a();
                if (objEszJ2B0a instanceof CashBackBaseMyOfferModalV4) {
                    PostTxnCashbackViewModel.this.xaBTL6e((CashBackBaseMyOfferModalV4) objEszJ2B0a);
                    return;
                }
                return;
            }
            if (result instanceof XbU7b.MY3jR) {
                if (((XbU7b.MY3jR) result).aXYSYCVY() instanceof CashBackBaseMyOfferModalV4) {
                    PostTxnCashbackViewModel.this._notifyH5.setValue(Boolean.FALSE);
                }
            } else if (result instanceof XbU7b.N1vNRFSd) {
                androidx.lifecycle.AfGFIA afGFIA = PostTxnCashbackViewModel.this._showNetworkError;
                CJRCommonNetworkCall cJRCommonNetworkCallEszJ2B0a = ((XbU7b.N1vNRFSd) result).eszJ2B0a();
                Intrinsics.checkNotNull(cJRCommonNetworkCallEszJ2B0a, "null cannot be cast to non-null type com.paytm.network.CJRCommonNetworkCall");
                afGFIA.setValue(cJRCommonNetworkCallEszJ2B0a);
            }
        }
    }

    public static final Unit pYrsb(Function1 function1, Function0 function0, XbU7b xbU7b) {
        if (xbU7b instanceof XbU7b.RFQ3AA8) {
            Object objEszJ2B0a = ((XbU7b.RFQ3AA8) xbU7b).eszJ2B0a();
            if (objEszJ2B0a instanceof CashbackAdsScratchCardStatus) {
                function1.invoke(objEszJ2B0a);
            }
        } else if (xbU7b instanceof XbU7b.MY3jR) {
            function0.invoke();
        } else {
            boolean z10 = xbU7b instanceof XbU7b.N1vNRFSd;
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void rOicYIrx(PostTxnCashbackViewModel postTxnCashbackViewModel, boolean z10, boolean z11, int i10, boolean z12, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z12 = false;
        }
        postTxnCashbackViewModel.vtWRdB6(z10, z11, i10, z12);
    }

    public final void aaT6EaG() {
        PostTxnScratchCardWrapper postTxnScratchCardWrapper = new PostTxnScratchCardWrapper();
        postTxnScratchCardWrapper.setScratchCards(this.scratchCards);
        postTxnScratchCardWrapper.setVipCashBackOfferV4(this.mPostTxnSyncResponse);
        boolean z10 = false;
        if (lRish()) {
            int i10 = this.assuredGratificationCount;
            ArrayList arrayList = this.scratchCards;
            if (i10 + (arrayList != null ? arrayList.size() : 0) > 0 || this.isLockedCardAvailable) {
                z10 = true;
            }
        }
        postTxnScratchCardWrapper.setStageComplete(z10);
        this._openScratchCard.setValue(postTxnScratchCardWrapper);
    }

    /* JADX INFO: renamed from: bbHLTg0, reason: from getter */
    public final androidx.lifecycle.AfGFIA getScratchCardListEvent() {
        return this.scratchCardListEvent;
    }

    public final boolean dQccS3(String txnId, String orderId, String otherParam) {
        this.mTxn = txnId;
        this.mOrderId = orderId;
        this.mOtherParam = otherParam;
        this.apiRetryAttemptsInterval = new ArrayList(Tp.N1vNRFSd.eszJ2B0a.qLLw0g());
        this.apiTryCount++;
        if (!TextUtils.isEmpty(txnId) || !TextUtils.isEmpty(orderId)) {
            List list = this.apiRetryAttemptsInterval;
            if ((list != null ? list.size() : 0) > this.apiTryCount) {
                Pp.AAnYcst aAnYcstVZ7b2 = vZ7b2();
                List list2 = this.apiRetryAttemptsInterval;
                Integer num = list2 != null ? (Integer) list2.get(this.apiTryCount) : null;
                Intrinsics.checkNotNull(num);
                aAnYcstVZ7b2.ivfTYNl(num.intValue(), this.apiTryCount, txnId, orderId, otherParam).observeForever(new RFQ3AA8());
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: hk3cm, reason: from getter */
    public final androidx.lifecycle.AfGFIA getReservedAdsCardObserver() {
        return this.reservedAdsCardObserver;
    }

    public final androidx.lifecycle.ZKBAd i8UtiT() {
        return this._openScratchCard;
    }

    public final androidx.lifecycle.ZKBAd kHUok5hr() {
        return this._showNetworkError;
    }

    public final void lAA5v0F(CashbackAllCards response) {
        ScratchCard scratchCard;
        this.scratchCards = new ArrayList();
        ArrayList<ScratchCard> scratchCardList = response.data.getScratchCardList();
        if (response.getStatus() != 1 || scratchCardList == null) {
            if (response.getErrors() == null || response.getErrors().size() <= 0) {
                return;
            }
            rOicYIrx(this, true, false, this.assuredGratificationCount, false, 8, null);
            return;
        }
        Iterator<ScratchCard> it2 = scratchCardList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            ScratchCard next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            ScratchCard scratchCard2 = next;
            String scratchCardStatus = scratchCard2.getScratchCardStatus();
            Zp.RFQ3AA8.HicDZW.MY3jR mY3jR = Zp.RFQ3AA8.HicDZW.eszJ2B0a;
            if (Intrinsics.areEqual(scratchCardStatus, mY3jR.oZ7qYn()) || Intrinsics.areEqual(scratchCardStatus, mY3jR.zDWsfFRp())) {
                ArrayList arrayList = this.scratchCards;
                if (arrayList != null) {
                    arrayList.remove(scratchCard2);
                }
                ArrayList arrayList2 = this.scratchCards;
                if (arrayList2 != null) {
                    arrayList2.add(0, scratchCard2);
                }
            }
        }
        ArrayList arrayList3 = this.scratchCards;
        if ((arrayList3 != null ? arrayList3.size() : 0) <= 0) {
            rOicYIrx(this, false, this.isLockedCardAvailable, this.assuredGratificationCount, false, 8, null);
            return;
        }
        ArrayList arrayList4 = this.scratchCards;
        boolean zEquals$default = StringsKt.equals$default((arrayList4 == null || (scratchCard = (ScratchCard) arrayList4.get(0)) == null) ? null : scratchCard.getScratchCardStatus(), Zp.RFQ3AA8.HicDZW.eszJ2B0a.zDWsfFRp(), false, 2, null);
        ArrayList arrayList5 = this.scratchCards;
        rOicYIrx(this, false, zEquals$default, (arrayList5 != null ? arrayList5.size() : 0) + this.assuredGratificationCount, false, 8, null);
    }

    public final boolean lLajV96G(GratificationDataModel gratificationDataModel) {
        Intrinsics.checkNotNullParameter(gratificationDataModel, "gratificationDataModel");
        if (StringsKt.equals$default(gratificationDataModel.getRedemptionType(), "GAME_LINKED", false, 2, null)) {
            return true;
        }
        if (!StringsKt.equals$default(gratificationDataModel.getBonusAmount(), "0", false, 2, null) || StringsKt.equals$default(gratificationDataModel.getRedemptionType(), "collectible", false, 2, null)) {
            return StringsKt.equals$default(gratificationDataModel.getBonusAmount(), "0", false, 2, null) && !StringsKt.equals$default(gratificationDataModel.getRedemptionType(), "supercash_game", false, 2, null);
        }
        return true;
    }

    public final boolean lRish() {
        ArrayList arrayList;
        p411nc.RFQ3AA8 rfq3aa8;
        p411nc.NUIvmoc info;
        ArrayList<p411nc.RFQ3AA8> transactions;
        p411nc.JmXmcSi txnLinked;
        p411nc.Jg4Z0Io9 jg4Z0Io9 = this.mPostTxnSyncResponse;
        if (StringsKt.equals$default(jg4Z0Io9 != null ? jg4Z0Io9.getStatus() : null, Zp.RFQ3AA8.GU39Hcg.eszJ2B0a.osx7Pl0E(), false, 2, null)) {
            return false;
        }
        p411nc.Jg4Z0Io9 jg4Z0Io10 = this.mPostTxnSyncResponse;
        String stage = (jg4Z0Io10 == null || (txnLinked = jg4Z0Io10.getTxnLinked()) == null) ? null : txnLinked.getStage();
        p411nc.Jg4Z0Io9 jg4Z0Io11 = this.mPostTxnSyncResponse;
        if (jg4Z0Io11 == null || (info = jg4Z0Io11.getInfo()) == null || (transactions = info.getTransactions()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : transactions) {
                p411nc.RFQ3AA8 rfq3aa9 = (p411nc.RFQ3AA8) obj;
                if (Intrinsics.areEqual(rfq3aa9.getStage(), stage) && rfq3aa9.getStages() != null) {
                    arrayList.add(obj);
                }
            }
        }
        p411nc.Lx1jI stages = ((arrayList != null ? arrayList.size() : 0) <= 0 || arrayList == null || (rfq3aa8 = (p411nc.RFQ3AA8) arrayList.get(0)) == null) ? null : rfq3aa8.getStages();
        if (Intrinsics.areEqual(stages != null ? stages.getStageStatus() : null, Zp.RFQ3AA8.JQAVH.eszJ2B0a.eszJ2B0a())) {
            if ((stages != null ? stages.getGratification() : null) != null) {
                return true;
            }
        }
        return false;
    }

    public final androidx.lifecycle.ZKBAd mO2eijT() {
        return this._showError;
    }

    public final void p5ixf7A(final Function1 updateAdsDataCallback, final Function0 errorCallBack) {
        Intrinsics.checkNotNullParameter(updateAdsDataCallback, "updateAdsDataCallback");
        Intrinsics.checkNotNullParameter(errorCallBack, "errorCallBack");
        vZ7b2().aXYSYCVY().observeForever(new N1vNRFSd(new Function1() { // from class: net.one97.paytm.vipcashback.helper.LksRT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PostTxnCashbackViewModel.pYrsb(updateAdsDataCallback, errorCallBack, (XbU7b) obj);
            }
        }));
    }

    public final boolean rGuJugJ(String queryParam) {
        this.mOtherParam = queryParam;
        this.apiRetryAttemptsInterval = new ArrayList(Tp.N1vNRFSd.eszJ2B0a.qLLw0g());
        this.apiTryCount++;
        if (!TextUtils.isEmpty(this.mOtherParam)) {
            List list = this.apiRetryAttemptsInterval;
            if ((list != null ? list.size() : 0) > this.apiTryCount) {
                List list2 = this.apiRetryAttemptsInterval;
                int size = list2 != null ? list2.size() : 0;
                CommonUtility.eszJ2B0a.rjljd6i();
                Pp.AAnYcst aAnYcstVZ7b2 = vZ7b2();
                List list3 = this.apiRetryAttemptsInterval;
                Integer num = list3 != null ? (Integer) list3.get(this.apiTryCount) : null;
                Intrinsics.checkNotNull(num);
                aAnYcstVZ7b2.eszJ2B0a(num.intValue(), this.apiTryCount, queryParam, size).observeForever(new LNd998w());
                return true;
            }
        }
        return false;
    }

    public final void t6NhO2(String ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        vZ7b2().zDWsfFRp(ids).observeForever(new MY3jR());
    }

    public final long ueK9oLv(String amount) {
        if (amount == null || amount.length() == 0) {
            return 0L;
        }
        return (long) Float.parseFloat(amount);
    }

    public final androidx.lifecycle.ZKBAd vY04b() {
        return this._notifyH5;
    }

    public final Pp.AAnYcst vZ7b2() {
        Pp.AAnYcst aAnYcst = this.repository;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("repository");
        return null;
    }

    public final void vtWRdB6(boolean isAssured, boolean isLocked, int count, boolean isInitailisedState) {
        aaT6EaG();
    }

    /* JADX WARN: Code duplicated, block: B:80:0x010e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0113  */
    public final void xaBTL6e(CashBackBaseMyOfferModalV4 response) {
        Integer status;
        ArrayList arrayList;
        String id2;
        p411nc.Lx1jI stages;
        boolean z10;
        boolean z11;
        p411nc.Lx1jI stages2;
        p411nc.Lx1jI stages3;
        p411nc.Lx1jI stages4;
        String stageStatus;
        ArrayList<p411nc.RFQ3AA8> transactions;
        p411nc.Lx1jI stages5;
        String stageProgressConstruct;
        if (response != null) {
            p411nc.Jg4Z0Io9 data = response.getData();
            this.assuredGratificationCount = 0;
            if (response.getStatus() != 1 || data == null) {
                if (response.getErrors() == null || response.getErrors().size() <= 0 || (status = response.getErrors().get(0).getStatus()) == null || status.intValue() != 404 || !StringsKt.equals(response.getErrors().get(0).getErrorCode(), "SUCASH_4001", false)) {
                    this._notifyH5.setValue(Boolean.FALSE);
                    return;
                } else {
                    if (dQccS3(this.mTxn, this.mOrderId, this.mOtherParam)) {
                        return;
                    }
                    this._notifyH5.setValue(Boolean.FALSE);
                    return;
                }
            }
            p411nc.JmXmcSi txnLinked = data.getTxnLinked();
            String stage = txnLinked != null ? txnLinked.getStage() : null;
            p411nc.NUIvmoc info = data.getInfo();
            if (info == null || (transactions = info.getTransactions()) == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (Object obj : transactions) {
                    p411nc.RFQ3AA8 rfq3aa8 = (p411nc.RFQ3AA8) obj;
                    if (rfq3aa8.getStage().equals(stage) && (stages5 = rfq3aa8.getStages()) != null && (stageProgressConstruct = stages5.getStageProgressConstruct()) != null && stageProgressConstruct.length() > 0) {
                        arrayList.add(obj);
                    }
                }
            }
            p411nc.RFQ3AA8 rfq3aa9 = ((arrayList != null ? arrayList.size() : 0) <= 0 || arrayList == null) ? null : (p411nc.RFQ3AA8) arrayList.get(0);
            p411nc.Jg4Z0Io9 data2 = response.getData();
            this.mPostTxnSyncResponse = data2;
            if (StringsKt.equals$default(data2 != null ? data2.getStatus() : null, Zp.RFQ3AA8.GU39Hcg.eszJ2B0a.osx7Pl0E(), false, 2, null)) {
                vtWRdB6(false, true, 1, true);
                return;
            }
            if (!((rfq3aa9 == null || (stages4 = rfq3aa9.getStages()) == null || (stageStatus = stages4.getStageStatus()) == null || !stageStatus.equals(Zp.RFQ3AA8.JQAVH.eszJ2B0a.eszJ2B0a())) ? false : true)) {
                vtWRdB6(false, true, 1, true);
                return;
            }
            String str = "";
            if (((rfq3aa9 == null || (stages3 = rfq3aa9.getStages()) == null) ? null : stages3.getGratification()) != null) {
                ArrayList<p411nc.U080F> gratification = (rfq3aa9 == null || (stages2 = rfq3aa9.getStages()) == null) ? null : stages2.getGratification();
                Intrinsics.checkNotNull(gratification);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : gratification) {
                    p411nc.U080F u080f = (p411nc.U080F) obj2;
                    if ((u080f != null ? u080f.getScratchCardInfo() : null) == null) {
                        z10 = false;
                    } else {
                        String unlockText = u080f.getScratchCardInfo().getUnlockText();
                        if (unlockText == null) {
                            z11 = false;
                        } else if (unlockText.length() == 0) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        if (z11) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    }
                    if (z10) {
                        arrayList2.add(obj2);
                    }
                }
                this.isLockedCardAvailable = !arrayList2.isEmpty();
                ArrayList<p411nc.U080F> gratification2 = (rfq3aa9 == null || (stages = rfq3aa9.getStages()) == null) ? null : stages.getGratification();
                Intrinsics.checkNotNull(gratification2);
                Iterator<p411nc.U080F> it2 = gratification2.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                String str2 = "";
                while (it2.hasNext()) {
                    p411nc.U080F next = it2.next();
                    if ((next != null ? next.getScratchCardInfo() : null) != null) {
                        String unlockText2 = next.getScratchCardInfo().getUnlockText();
                        if (unlockText2 == null || unlockText2.length() == 0) {
                            p411nc.AXWzg4r scratchCardInfo = next.getScratchCardInfo();
                            if (scratchCardInfo == null || (id2 = scratchCardInfo.getId()) == null) {
                                id2 = "";
                            }
                            str2 = str2 + id2 + ",";
                        }
                    }
                    if ((next != null ? next.getGameGratification() : null) != null) {
                        this.isLockedCardAvailable = true;
                    } else {
                        this.assuredGratificationCount++;
                    }
                }
                str = str2;
            }
            if ((str == null || str.length() == 0) || str.length() <= 1) {
                boolean z12 = this.isLockedCardAvailable;
                rOicYIrx(this, !z12, z12, this.assuredGratificationCount, false, 8, null);
            } else {
                String strSubstring = str.substring(0, str.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                t6NhO2(strSubstring);
            }
        }
    }

    /* JADX INFO: renamed from: zY0gbzI, reason: from getter */
    public final androidx.lifecycle.AfGFIA get_openScratchCardV6() {
        return this._openScratchCardV6;
    }

    public final void znIff(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        vZ7b2().eLbhX59K(data).observeForever(new AAnYcst());
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:114:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:116:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:135:0x0237  */
    /* JADX WARN: Code duplicated, block: B:137:0x0241  */
    /* JADX WARN: Code duplicated, block: B:140:0x0257  */
    /* JADX WARN: Code duplicated, block: B:143:0x0261  */
    /* JADX WARN: Code duplicated, block: B:145:0x026e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0272  */
    /* JADX WARN: Code duplicated, block: B:149:0x0276  */
    /* JADX WARN: Code duplicated, block: B:151:0x0284  */
    /* JADX WARN: Code duplicated, block: B:154:0x028b  */
    /* JADX WARN: Code duplicated, block: B:156:0x028e  */
    /* JADX WARN: Code duplicated, block: B:158:0x0295  */
    /* JADX WARN: Code duplicated, block: B:161:0x029d  */
    /* JADX WARN: Code duplicated, block: B:164:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:166:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:169:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:171:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:173:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:176:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:178:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:180:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:182:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:185:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:187:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:190:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:200:0x0316  */
    /* JADX WARN: Code duplicated, block: B:202:0x0325  */
    /* JADX WARN: Code duplicated, block: B:203:0x032f  */
    /* JADX WARN: Code duplicated, block: B:206:0x0338  */
    /* JADX WARN: Code duplicated, block: B:207:0x0342  */
    /* JADX WARN: Code duplicated, block: B:210:0x034f  */
    /* JADX WARN: Code duplicated, block: B:216:0x0363  */
    /* JADX WARN: Code duplicated, block: B:232:0x038e  */
    /* JADX WARN: Code duplicated, block: B:236:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:245:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:247:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:248:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:250:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:254:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:256:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:259:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:263:0x0408  */
    /* JADX WARN: Code duplicated, block: B:265:0x040e  */
    /* JADX WARN: Code duplicated, block: B:267:0x041c  */
    /* JADX WARN: Code duplicated, block: B:270:0x0426  */
    /* JADX WARN: Code duplicated, block: B:273:0x0436  */
    /* JADX WARN: Code duplicated, block: B:274:0x0440  */
    /* JADX WARN: Code duplicated, block: B:277:0x0449  */
    /* JADX WARN: Code duplicated, block: B:278:0x0453  */
    /* JADX WARN: Code duplicated, block: B:281:0x0468  */
    /* JADX WARN: Code duplicated, block: B:284:0x0479  */
    /* JADX WARN: Code duplicated, block: B:298:0x04be  */
    /* JADX WARN: Code duplicated, block: B:313:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:316:0x050a  */
    /* JADX WARN: Code duplicated, block: B:319:0x0522  */
    /* JADX WARN: Code duplicated, block: B:322:0x0533  */
    /* JADX WARN: Code duplicated, block: B:35:0x009e  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:57:0x0106  */
    /* JADX WARN: Code duplicated, block: B:60:0x010d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0110  */
    /* JADX WARN: Code duplicated, block: B:65:0x0120  */
    /* JADX WARN: Code duplicated, block: B:66:0x0125  */
    /* JADX WARN: Code duplicated, block: B:69:0x012c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0136  */
    /* JADX WARN: Code duplicated, block: B:82:0x0169  */
    /* JADX WARN: Code duplicated, block: B:85:0x0170  */
    /* JADX WARN: Code duplicated, block: B:87:0x0173  */
    /* JADX WARN: Code duplicated, block: B:90:0x0180  */
    public final void fxjjp3L(CashBackTxnOrderStatus response) {
        Integer status;
        int i10;
        boolean z10;
        ScratchCardImagesList scratchCardImagesList;
        ScratchCardData scratchCardData;
        Boolean luckyDraw;
        String redemptionType;
        String upperCase;
        String redemptionType2;
        String upperCase2;
        String loyaltyTier;
        String frontendRedemptionType;
        String groupId;
        String bgSkinImgUrl;
        Boolean showExpiryTimer;
        boolean zBooleanValue;
        String str;
        CommonMethods.Companion companion;
        String upperCase3;
        String earnedForText;
        net.one97.paytm.v2.features.cashbacklanding.model.LNd998w lNd998w;
        String status2;
        boolean z11;
        boolean z12;
        Boolean luckyDraw2;
        String status3;
        boolean z13;
        String bgSkinImgUrl2;
        String bgLockedSkinImgUrl;
        String bgLockedSkinImgUrl2;
        String bgSkinImgUrl3;
        boolean z14;
        boolean z15;
        ScratchCardData scratchCardData2;
        String loyaltyTier2;
        String frontendRedemptionType2;
        String redemptionType3;
        String upperCase4;
        String redemptionType4;
        String upperCase5;
        String groupId2;
        String str2;
        boolean z16;
        String upperCase6;
        String earnedForText2;
        String frontendRedemptionType3;
        ScratchCardData scratchCardData3;
        String redemptionType5;
        String upperCase7;
        String redemptionType6;
        String upperCase8;
        String groupId3;
        GratificationScratchCardData scratchCardData4;
        boolean zBooleanValue2;
        CommonMethods.Companion companion2;
        String earnedText;
        String frontendRedemptionType4;
        GratificationScratchCardData scratchCardData5;
        net.one97.paytm.v2.features.cashbacklanding.model.LNd998w lNd998w2;
        String bgImage;
        GratificationScratchCardData scratchCardData6;
        String bgSkinImgUrl4;
        Boolean showExpiryTimer2;
        Intrinsics.checkNotNullParameter(response, "response");
        Data data = response.getData();
        ArrayList<GratificationDataModel> gratificationDataModel = data != null ? data.getGratificationDataModel() : null;
        if (response.getStatus() == 1) {
            ArrayList<p411nc.SFMiYa> errors = response.getErrors();
            if ((errors != null ? errors.size() : 0) == 0) {
                if (gratificationDataModel == null || gratificationDataModel.size() <= 0) {
                    this.reservedAdsCardObserver.postValue(new ArrayList());
                    return;
                }
                ScratchCardImagesList scratchCardImagesListZlPyDfl = CommonMethods.eszJ2B0a.zlPyDfl();
                ArrayList arrayList = new ArrayList();
                Iterator<GratificationDataModel> it2 = gratificationDataModel.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                int i11 = 0;
                while (it2.hasNext()) {
                    GratificationDataModel next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    GratificationDataModel gratificationDataModel2 = next;
                    GratificationScratchCardData scratchCardData7 = gratificationDataModel2.getScratchCardData();
                    String str3 = HKdYpEQOaC.FswWreXSxJWZWk;
                    if (scratchCardData7 != null) {
                        Boolean scratched = scratchCardData7.getScratched();
                        if (!(scratched != null ? scratched.booleanValue() : false)) {
                            i11++;
                        }
                        String displayType = scratchCardData7.getDisplayType();
                        Iterator<GratificationDataModel> it3 = it2;
                        if (displayType != null) {
                            i10 = i11;
                            z10 = StringsKt.equals(displayType, "SCRATCH_CARD", true);
                            if (z10) {
                                scratchCardData = new ScratchCardData();
                                luckyDraw = scratchCardData7.getLuckyDraw();
                                if (luckyDraw == null) {
                                    luckyDraw = Boolean.FALSE;
                                }
                                scratchCardData.luckyDraw = luckyDraw;
                                scratchCardData.mCashBackAmount = net.one97.paytm.referral.utility.RFQ3AA8.eszJ2B0a(gratificationDataModel2.getBonusAmount());
                                scratchCardData.scratchCardId = scratchCardData7.getId();
                                redemptionType = gratificationDataModel2.getRedemptionType();
                                if (redemptionType != null) {
                                    upperCase = redemptionType.toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                } else {
                                    upperCase = null;
                                }
                                scratchCardData.originalRedeemptionType = upperCase;
                                redemptionType2 = gratificationDataModel2.getRedemptionType();
                                if (redemptionType2 != null) {
                                    upperCase2 = redemptionType2.toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                                } else {
                                    upperCase2 = null;
                                }
                                scratchCardData.redemptionType = upperCase2;
                                loyaltyTier = gratificationDataModel2.getLoyaltyTier();
                                if (loyaltyTier == null) {
                                    loyaltyTier = "";
                                }
                                scratchCardData.loyaltyTier = loyaltyTier;
                                frontendRedemptionType = gratificationDataModel2.getFrontendRedemptionType();
                                if (frontendRedemptionType == null) {
                                    frontendRedemptionType = "";
                                }
                                scratchCardData.frontEndRedemptionType = frontendRedemptionType;
                                groupId = gratificationDataModel2.getGroupId();
                                if (groupId == null) {
                                    groupId = null;
                                }
                                scratchCardData.groupId = groupId;
                                bgSkinImgUrl = scratchCardData7.getBgSkinImgUrl();
                                if (bgSkinImgUrl == null) {
                                    bgSkinImgUrl = CommonMethods.eszJ2B0a.akPTh9t(scratchCardData.scratchCardId, scratchCardImagesListZlPyDfl);
                                } else {
                                    if (TextUtils.isEmpty(bgSkinImgUrl)) {
                                        bgSkinImgUrl = null;
                                    }
                                    if (bgSkinImgUrl == null) {
                                        bgSkinImgUrl = CommonMethods.eszJ2B0a.akPTh9t(scratchCardData.scratchCardId, scratchCardImagesListZlPyDfl);
                                    }
                                }
                                scratchCardData.scratch_card_image = bgSkinImgUrl;
                                showExpiryTimer = scratchCardData7.getShowExpiryTimer();
                                if (showExpiryTimer != null) {
                                    zBooleanValue = showExpiryTimer.booleanValue();
                                } else {
                                    zBooleanValue = false;
                                }
                                scratchCardData.showExpiryTimer = zBooleanValue;
                                str = scratchCardData.originalRedeemptionType;
                                if (str == null) {
                                    str = "";
                                }
                                companion = CommonMethods.eszJ2B0a;
                                if (companion.rCZ0V(str)) {
                                    if (!"COINS".equals(str) && !Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a.osx7Pl0E().equals(str) && !"GOLDCOINS".equals(str) && ueK9oLv(scratchCardData.mCashBackAmount) >= Tp.N1vNRFSd.eszJ2B0a.ydGaB1bU()) {
                                        bgSkinImgUrl3 = scratchCardData7.getBgSkinImgUrl();
                                        if (bgSkinImgUrl3 == null) {
                                            bgSkinImgUrl3 = scratchCardImagesListZlPyDfl.getGoldCard();
                                        } else {
                                            if (TextUtils.isEmpty(bgSkinImgUrl3)) {
                                                bgSkinImgUrl3 = null;
                                            }
                                            if (bgSkinImgUrl3 == null) {
                                                bgSkinImgUrl3 = scratchCardImagesListZlPyDfl.getGoldCard();
                                            }
                                        }
                                        scratchCardData.scratch_card_image = bgSkinImgUrl3;
                                        scratchCardData.isGoldCard = true;
                                    }
                                    scratchCardImagesList = scratchCardImagesListZlPyDfl;
                                } else {
                                    scratchCardImagesList = scratchCardImagesListZlPyDfl;
                                    Locale locale = Locale.ROOT;
                                    upperCase3 = "pgcashback".toUpperCase(locale);
                                    Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                                    if (!str.equals(upperCase3) || "PG_CASHBACK".equals(str)) {
                                        scratchCardData.redemptionType = "PG_CASHBACK";
                                        scratchCardData.originalRedeemptionType = "PG_CASHBACK";
                                    } else {
                                        String upperCase9 = "gvcashback".toUpperCase(locale);
                                        Intrinsics.checkNotNullExpressionValue(upperCase9, "toUpperCase(...)");
                                        if (str.equals(upperCase9) || "GV_CASHBACK".equals(str)) {
                                            scratchCardData.redemptionType = "GV_CASHBACK";
                                            scratchCardData.originalRedeemptionType = "GV_CASHBACK";
                                        } else if (!"COLLECTIBLE".equals(str)) {
                                            Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
                                            if (mY3jR.zDWsfFRp().equals(str)) {
                                                scratchCardData.bg_color_code = "#00B8F5";
                                                earnedForText = gratificationDataModel2.getEarnedForText();
                                                if (earnedForText == null) {
                                                    earnedForText = "";
                                                }
                                                scratchCardData.dealValue = earnedForText;
                                                scratchCardData.redemptionType = mY3jR.zDWsfFRp();
                                                scratchCardData.originalRedeemptionType = mY3jR.zDWsfFRp();
                                            } else {
                                                String upperCase10 = "crosspromo".toUpperCase(locale);
                                                Intrinsics.checkNotNullExpressionValue(upperCase10, "toUpperCase(...)");
                                                if (str.equals(upperCase10)) {
                                                    scratchCardData.bg_color_code = "#00B8F5";
                                                    earnedForText = gratificationDataModel2.getEarnedForText();
                                                    if (earnedForText == null) {
                                                        earnedForText = "";
                                                    }
                                                    scratchCardData.dealValue = earnedForText;
                                                    scratchCardData.redemptionType = mY3jR.zDWsfFRp();
                                                    scratchCardData.originalRedeemptionType = mY3jR.zDWsfFRp();
                                                } else if ("MGV".equals(str)) {
                                                    scratchCardData.redemptionType = "MGV";
                                                    scratchCardData.originalRedeemptionType = "MGV";
                                                } else if (str3.equals(str)) {
                                                    scratchCardData.redemptionType = str3;
                                                    scratchCardData.originalRedeemptionType = str3;
                                                } else if (mY3jR.ivfTYNl().equals(str)) {
                                                    scratchCardData.bg_color_code = "#10837C";
                                                    String earnedForText3 = gratificationDataModel2.getEarnedForText();
                                                    if (earnedForText3 == null) {
                                                        earnedForText3 = "";
                                                    }
                                                    scratchCardData.dealValue = earnedForText3;
                                                }
                                            }
                                        } else if (companion.m7KrVcu().containsKey(scratchCardData.groupId)) {
                                            String bgSkinImgUrl5 = scratchCardData7.getBgSkinImgUrl();
                                            if (bgSkinImgUrl5 == null) {
                                                lNd998w = (net.one97.paytm.v2.features.cashbacklanding.model.LNd998w) companion.m7KrVcu().get(scratchCardData.groupId);
                                                if (lNd998w != null) {
                                                    bgSkinImgUrl5 = lNd998w.getBgImage();
                                                } else {
                                                    bgSkinImgUrl5 = null;
                                                }
                                                if (bgSkinImgUrl5 == null) {
                                                    bgSkinImgUrl5 = "";
                                                }
                                            } else {
                                                if (TextUtils.isEmpty(bgSkinImgUrl5)) {
                                                    bgSkinImgUrl5 = null;
                                                }
                                                if (bgSkinImgUrl5 == null) {
                                                    lNd998w = (net.one97.paytm.v2.features.cashbacklanding.model.LNd998w) companion.m7KrVcu().get(scratchCardData.groupId);
                                                    if (lNd998w != null) {
                                                        bgSkinImgUrl5 = lNd998w.getBgImage();
                                                    } else {
                                                        bgSkinImgUrl5 = null;
                                                    }
                                                    if (bgSkinImgUrl5 == null) {
                                                        bgSkinImgUrl5 = "";
                                                    }
                                                }
                                            }
                                            scratchCardData.scratch_card_image = bgSkinImgUrl5;
                                        }
                                    }
                                }
                                status2 = scratchCardData7.getStatus();
                                if (status2 != null) {
                                    z11 = true;
                                    z12 = status2.equals(Zp.RFQ3AA8.HicDZW.eszJ2B0a.zDWsfFRp());
                                    if (z12) {
                                        scratchCardData.isLockedCard = z11;
                                        scratchCardData.description = scratchCardData7.getUnlockText();
                                        bgLockedSkinImgUrl2 = scratchCardData7.getBgLockedSkinImgUrl();
                                        if (bgLockedSkinImgUrl2 == null) {
                                            bgLockedSkinImgUrl2 = scratchCardImagesList.getLockedCard();
                                        } else {
                                            if (TextUtils.isEmpty(bgLockedSkinImgUrl2)) {
                                                bgLockedSkinImgUrl2 = null;
                                            }
                                            if (bgLockedSkinImgUrl2 == null) {
                                                bgLockedSkinImgUrl2 = scratchCardImagesList.getLockedCard();
                                            }
                                        }
                                        scratchCardData.scratch_card_image = bgLockedSkinImgUrl2;
                                    } else {
                                        scratchCardData.isScratchCard = z11;
                                    }
                                    luckyDraw2 = scratchCardData7.getLuckyDraw();
                                    if (luckyDraw2 == null) {
                                        luckyDraw2 = Boolean.FALSE;
                                    }
                                    scratchCardData.luckyDraw = luckyDraw2;
                                    if (luckyDraw2.booleanValue()) {
                                        status3 = scratchCardData7.getStatus();
                                        if (status3 == null && status3.equals(Zp.RFQ3AA8.HicDZW.eszJ2B0a.zDWsfFRp())) {
                                            z13 = true;
                                        } else {
                                            z13 = false;
                                        }
                                        if (z13) {
                                            bgLockedSkinImgUrl = scratchCardData7.getBgLockedSkinImgUrl();
                                            if (bgLockedSkinImgUrl == null) {
                                                bgLockedSkinImgUrl = scratchCardImagesList.getLuckyDrawCard();
                                            } else {
                                                if (TextUtils.isEmpty(bgLockedSkinImgUrl)) {
                                                    bgLockedSkinImgUrl = null;
                                                }
                                                if (bgLockedSkinImgUrl == null) {
                                                    bgLockedSkinImgUrl = scratchCardImagesList.getLuckyDrawCard();
                                                }
                                            }
                                            scratchCardData.scratch_card_image = bgLockedSkinImgUrl;
                                        } else {
                                            bgSkinImgUrl2 = scratchCardData7.getBgSkinImgUrl();
                                            if (bgSkinImgUrl2 == null) {
                                                bgSkinImgUrl2 = scratchCardImagesList.getLuckyDrawCard();
                                            } else {
                                                if (TextUtils.isEmpty(bgSkinImgUrl2)) {
                                                    bgSkinImgUrl2 = null;
                                                }
                                                if (bgSkinImgUrl2 == null) {
                                                    bgSkinImgUrl2 = scratchCardImagesList.getLuckyDrawCard();
                                                }
                                            }
                                            scratchCardData.scratch_card_image = bgSkinImgUrl2;
                                        }
                                    }
                                    arrayList.add(scratchCardData);
                                } else {
                                    z11 = true;
                                }
                                if (z12) {
                                    scratchCardData.isLockedCard = z11;
                                    scratchCardData.description = scratchCardData7.getUnlockText();
                                    bgLockedSkinImgUrl2 = scratchCardData7.getBgLockedSkinImgUrl();
                                    if (bgLockedSkinImgUrl2 == null) {
                                        bgLockedSkinImgUrl2 = scratchCardImagesList.getLockedCard();
                                    } else {
                                        if (TextUtils.isEmpty(bgLockedSkinImgUrl2)) {
                                            bgLockedSkinImgUrl2 = null;
                                        }
                                        if (bgLockedSkinImgUrl2 == null) {
                                            bgLockedSkinImgUrl2 = scratchCardImagesList.getLockedCard();
                                        }
                                    }
                                    scratchCardData.scratch_card_image = bgLockedSkinImgUrl2;
                                } else {
                                    scratchCardData.isScratchCard = z11;
                                }
                                luckyDraw2 = scratchCardData7.getLuckyDraw();
                                if (luckyDraw2 == null) {
                                    luckyDraw2 = Boolean.FALSE;
                                }
                                scratchCardData.luckyDraw = luckyDraw2;
                                if (luckyDraw2.booleanValue()) {
                                    status3 = scratchCardData7.getStatus();
                                    if (status3 == null) {
                                        z13 = false;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z13) {
                                        bgLockedSkinImgUrl = scratchCardData7.getBgLockedSkinImgUrl();
                                        if (bgLockedSkinImgUrl == null) {
                                            bgLockedSkinImgUrl = scratchCardImagesList.getLuckyDrawCard();
                                        } else {
                                            if (TextUtils.isEmpty(bgLockedSkinImgUrl)) {
                                                bgLockedSkinImgUrl = null;
                                            }
                                            if (bgLockedSkinImgUrl == null) {
                                                bgLockedSkinImgUrl = scratchCardImagesList.getLuckyDrawCard();
                                            }
                                        }
                                        scratchCardData.scratch_card_image = bgLockedSkinImgUrl;
                                    } else {
                                        bgSkinImgUrl2 = scratchCardData7.getBgSkinImgUrl();
                                        if (bgSkinImgUrl2 == null) {
                                            bgSkinImgUrl2 = scratchCardImagesList.getLuckyDrawCard();
                                        } else {
                                            if (TextUtils.isEmpty(bgSkinImgUrl2)) {
                                                bgSkinImgUrl2 = null;
                                            }
                                            if (bgSkinImgUrl2 == null) {
                                                bgSkinImgUrl2 = scratchCardImagesList.getLuckyDrawCard();
                                            }
                                        }
                                        scratchCardData.scratch_card_image = bgSkinImgUrl2;
                                    }
                                }
                                arrayList.add(scratchCardData);
                            } else {
                                scratchCardImagesList = scratchCardImagesListZlPyDfl;
                            }
                            it2 = it3;
                            i11 = i10;
                            scratchCardImagesListZlPyDfl = scratchCardImagesList;
                        } else {
                            i10 = i11;
                        }
                        if (z10) {
                            scratchCardData = new ScratchCardData();
                            luckyDraw = scratchCardData7.getLuckyDraw();
                            if (luckyDraw == null) {
                                luckyDraw = Boolean.FALSE;
                            }
                            scratchCardData.luckyDraw = luckyDraw;
                            scratchCardData.mCashBackAmount = net.one97.paytm.referral.utility.RFQ3AA8.eszJ2B0a(gratificationDataModel2.getBonusAmount());
                            scratchCardData.scratchCardId = scratchCardData7.getId();
                            redemptionType = gratificationDataModel2.getRedemptionType();
                            if (redemptionType != null) {
                                upperCase = redemptionType.toUpperCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                            } else {
                                upperCase = null;
                            }
                            scratchCardData.originalRedeemptionType = upperCase;
                            redemptionType2 = gratificationDataModel2.getRedemptionType();
                            if (redemptionType2 != null) {
                                upperCase2 = redemptionType2.toUpperCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                            } else {
                                upperCase2 = null;
                            }
                            scratchCardData.redemptionType = upperCase2;
                            loyaltyTier = gratificationDataModel2.getLoyaltyTier();
                            if (loyaltyTier == null) {
                                loyaltyTier = "";
                            }
                            scratchCardData.loyaltyTier = loyaltyTier;
                            frontendRedemptionType = gratificationDataModel2.getFrontendRedemptionType();
                            if (frontendRedemptionType == null) {
                                frontendRedemptionType = "";
                            }
                            scratchCardData.frontEndRedemptionType = frontendRedemptionType;
                            groupId = gratificationDataModel2.getGroupId();
                            if (groupId == null) {
                                groupId = null;
                            }
                            scratchCardData.groupId = groupId;
                            bgSkinImgUrl = scratchCardData7.getBgSkinImgUrl();
                            if (bgSkinImgUrl == null) {
                                bgSkinImgUrl = CommonMethods.eszJ2B0a.akPTh9t(scratchCardData.scratchCardId, scratchCardImagesListZlPyDfl);
                            } else {
                                if (TextUtils.isEmpty(bgSkinImgUrl)) {
                                    bgSkinImgUrl = null;
                                }
                                if (bgSkinImgUrl == null) {
                                    bgSkinImgUrl = CommonMethods.eszJ2B0a.akPTh9t(scratchCardData.scratchCardId, scratchCardImagesListZlPyDfl);
                                }
                            }
                            scratchCardData.scratch_card_image = bgSkinImgUrl;
                            showExpiryTimer = scratchCardData7.getShowExpiryTimer();
                            if (showExpiryTimer != null) {
                                zBooleanValue = showExpiryTimer.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            scratchCardData.showExpiryTimer = zBooleanValue;
                            str = scratchCardData.originalRedeemptionType;
                            if (str == null) {
                                str = "";
                            }
                            companion = CommonMethods.eszJ2B0a;
                            if (companion.rCZ0V(str)) {
                                if (!"COINS".equals(str)) {
                                    bgSkinImgUrl3 = scratchCardData7.getBgSkinImgUrl();
                                    if (bgSkinImgUrl3 == null) {
                                        bgSkinImgUrl3 = scratchCardImagesListZlPyDfl.getGoldCard();
                                    } else {
                                        if (TextUtils.isEmpty(bgSkinImgUrl3)) {
                                            bgSkinImgUrl3 = null;
                                        }
                                        if (bgSkinImgUrl3 == null) {
                                            bgSkinImgUrl3 = scratchCardImagesListZlPyDfl.getGoldCard();
                                        }
                                    }
                                    scratchCardData.scratch_card_image = bgSkinImgUrl3;
                                    scratchCardData.isGoldCard = true;
                                }
                                scratchCardImagesList = scratchCardImagesListZlPyDfl;
                            } else {
                                scratchCardImagesList = scratchCardImagesListZlPyDfl;
                                Locale locale2 = Locale.ROOT;
                                upperCase3 = "pgcashback".toUpperCase(locale2);
                                Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                                if (str.equals(upperCase3)) {
                                    scratchCardData.redemptionType = "PG_CASHBACK";
                                    scratchCardData.originalRedeemptionType = "PG_CASHBACK";
                                } else {
                                    scratchCardData.redemptionType = "PG_CASHBACK";
                                    scratchCardData.originalRedeemptionType = "PG_CASHBACK";
                                }
                            }
                            status2 = scratchCardData7.getStatus();
                            if (status2 != null) {
                                z11 = true;
                                if (status2.equals(Zp.RFQ3AA8.HicDZW.eszJ2B0a.zDWsfFRp())) {
                                }
                                if (z12) {
                                    scratchCardData.isLockedCard = z11;
                                    scratchCardData.description = scratchCardData7.getUnlockText();
                                    bgLockedSkinImgUrl2 = scratchCardData7.getBgLockedSkinImgUrl();
                                    if (bgLockedSkinImgUrl2 == null) {
                                        bgLockedSkinImgUrl2 = scratchCardImagesList.getLockedCard();
                                    } else {
                                        if (TextUtils.isEmpty(bgLockedSkinImgUrl2)) {
                                            bgLockedSkinImgUrl2 = null;
                                        }
                                        if (bgLockedSkinImgUrl2 == null) {
                                            bgLockedSkinImgUrl2 = scratchCardImagesList.getLockedCard();
                                        }
                                    }
                                    scratchCardData.scratch_card_image = bgLockedSkinImgUrl2;
                                } else {
                                    scratchCardData.isScratchCard = z11;
                                }
                                luckyDraw2 = scratchCardData7.getLuckyDraw();
                                if (luckyDraw2 == null) {
                                    luckyDraw2 = Boolean.FALSE;
                                }
                                scratchCardData.luckyDraw = luckyDraw2;
                                if (luckyDraw2.booleanValue()) {
                                    status3 = scratchCardData7.getStatus();
                                    if (status3 == null) {
                                        z13 = false;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z13) {
                                        bgLockedSkinImgUrl = scratchCardData7.getBgLockedSkinImgUrl();
                                        if (bgLockedSkinImgUrl == null) {
                                            bgLockedSkinImgUrl = scratchCardImagesList.getLuckyDrawCard();
                                        } else {
                                            if (TextUtils.isEmpty(bgLockedSkinImgUrl)) {
                                                bgLockedSkinImgUrl = null;
                                            }
                                            if (bgLockedSkinImgUrl == null) {
                                                bgLockedSkinImgUrl = scratchCardImagesList.getLuckyDrawCard();
                                            }
                                        }
                                        scratchCardData.scratch_card_image = bgLockedSkinImgUrl;
                                    } else {
                                        bgSkinImgUrl2 = scratchCardData7.getBgSkinImgUrl();
                                        if (bgSkinImgUrl2 == null) {
                                            bgSkinImgUrl2 = scratchCardImagesList.getLuckyDrawCard();
                                        } else {
                                            if (TextUtils.isEmpty(bgSkinImgUrl2)) {
                                                bgSkinImgUrl2 = null;
                                            }
                                            if (bgSkinImgUrl2 == null) {
                                                bgSkinImgUrl2 = scratchCardImagesList.getLuckyDrawCard();
                                            }
                                        }
                                        scratchCardData.scratch_card_image = bgSkinImgUrl2;
                                    }
                                }
                                arrayList.add(scratchCardData);
                            } else {
                                z11 = true;
                            }
                            if (z12) {
                                scratchCardData.isLockedCard = z11;
                                scratchCardData.description = scratchCardData7.getUnlockText();
                                bgLockedSkinImgUrl2 = scratchCardData7.getBgLockedSkinImgUrl();
                                if (bgLockedSkinImgUrl2 == null) {
                                    bgLockedSkinImgUrl2 = scratchCardImagesList.getLockedCard();
                                } else {
                                    if (TextUtils.isEmpty(bgLockedSkinImgUrl2)) {
                                        bgLockedSkinImgUrl2 = null;
                                    }
                                    if (bgLockedSkinImgUrl2 == null) {
                                        bgLockedSkinImgUrl2 = scratchCardImagesList.getLockedCard();
                                    }
                                }
                                scratchCardData.scratch_card_image = bgLockedSkinImgUrl2;
                            } else {
                                scratchCardData.isScratchCard = z11;
                            }
                            luckyDraw2 = scratchCardData7.getLuckyDraw();
                            if (luckyDraw2 == null) {
                                luckyDraw2 = Boolean.FALSE;
                            }
                            scratchCardData.luckyDraw = luckyDraw2;
                            if (luckyDraw2.booleanValue()) {
                                status3 = scratchCardData7.getStatus();
                                if (status3 == null) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                if (z13) {
                                    bgLockedSkinImgUrl = scratchCardData7.getBgLockedSkinImgUrl();
                                    if (bgLockedSkinImgUrl == null) {
                                        bgLockedSkinImgUrl = scratchCardImagesList.getLuckyDrawCard();
                                    } else {
                                        if (TextUtils.isEmpty(bgLockedSkinImgUrl)) {
                                            bgLockedSkinImgUrl = null;
                                        }
                                        if (bgLockedSkinImgUrl == null) {
                                            bgLockedSkinImgUrl = scratchCardImagesList.getLuckyDrawCard();
                                        }
                                    }
                                    scratchCardData.scratch_card_image = bgLockedSkinImgUrl;
                                } else {
                                    bgSkinImgUrl2 = scratchCardData7.getBgSkinImgUrl();
                                    if (bgSkinImgUrl2 == null) {
                                        bgSkinImgUrl2 = scratchCardImagesList.getLuckyDrawCard();
                                    } else {
                                        if (TextUtils.isEmpty(bgSkinImgUrl2)) {
                                            bgSkinImgUrl2 = null;
                                        }
                                        if (bgSkinImgUrl2 == null) {
                                            bgSkinImgUrl2 = scratchCardImagesList.getLuckyDrawCard();
                                        }
                                    }
                                    scratchCardData.scratch_card_image = bgSkinImgUrl2;
                                }
                            }
                            arrayList.add(scratchCardData);
                        } else {
                            scratchCardImagesList = scratchCardImagesListZlPyDfl;
                        }
                        it2 = it3;
                        i11 = i10;
                        scratchCardImagesListZlPyDfl = scratchCardImagesList;
                    } else {
                        Iterator<GratificationDataModel> it4 = it2;
                        ScratchCardImagesList scratchCardImagesList2 = scratchCardImagesListZlPyDfl;
                        String redemptionType7 = gratificationDataModel2.getRedemptionType();
                        if (redemptionType7 != null) {
                            z14 = true;
                            z15 = redemptionType7.equals("collectible");
                            if (z15) {
                                i11++;
                                scratchCardData3 = new ScratchCardData();
                                scratchCardData3.isScratchCard = z14;
                                redemptionType5 = gratificationDataModel2.getRedemptionType();
                                if (redemptionType5 != null) {
                                    upperCase7 = redemptionType5.toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(upperCase7, "toUpperCase(...)");
                                } else {
                                    upperCase7 = null;
                                }
                                scratchCardData3.originalRedeemptionType = upperCase7;
                                redemptionType6 = gratificationDataModel2.getRedemptionType();
                                if (redemptionType6 != null) {
                                    upperCase8 = redemptionType6.toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(upperCase8, "toUpperCase(...)");
                                } else {
                                    upperCase8 = null;
                                }
                                scratchCardData3.redemptionType = upperCase8;
                                scratchCardData3.luckyDraw = Boolean.FALSE;
                                groupId3 = gratificationDataModel2.getGroupId();
                                if (groupId3 == null) {
                                    groupId3 = null;
                                }
                                scratchCardData3.groupId = groupId3;
                                scratchCardData4 = gratificationDataModel2.getScratchCardData();
                                if (scratchCardData4 != null || (showExpiryTimer2 = scratchCardData4.getShowExpiryTimer()) == null) {
                                    zBooleanValue2 = false;
                                } else {
                                    zBooleanValue2 = showExpiryTimer2.booleanValue();
                                }
                                scratchCardData3.showExpiryTimer = zBooleanValue2;
                                if (scratchCardImagesList2 != null && scratchCardImagesList2.getScratchCardList() != null && scratchCardImagesList2.getScratchCardList().size() > 0) {
                                    scratchCardData6 = gratificationDataModel2.getScratchCardData();
                                    if (scratchCardData6 != null || (bgSkinImgUrl4 = scratchCardData6.getBgSkinImgUrl()) == null) {
                                        bgSkinImgUrl4 = scratchCardImagesList2.getScratchCardList().get(0);
                                    } else {
                                        if (TextUtils.isEmpty(bgSkinImgUrl4)) {
                                            bgSkinImgUrl4 = null;
                                        }
                                        if (bgSkinImgUrl4 == null) {
                                            bgSkinImgUrl4 = scratchCardImagesList2.getScratchCardList().get(0);
                                        }
                                    }
                                    scratchCardData3.scratch_card_image = bgSkinImgUrl4;
                                }
                                companion2 = CommonMethods.eszJ2B0a;
                                if (companion2.m7KrVcu().containsKey(scratchCardData3.groupId)) {
                                    scratchCardData5 = gratificationDataModel2.getScratchCardData();
                                    if (scratchCardData5 != null || (bgImage = scratchCardData5.getBgSkinImgUrl()) == null) {
                                        lNd998w2 = (net.one97.paytm.v2.features.cashbacklanding.model.LNd998w) companion2.m7KrVcu().get(scratchCardData3.groupId);
                                        if (lNd998w2 != null) {
                                            bgImage = lNd998w2.getBgImage();
                                        } else {
                                            bgImage = null;
                                        }
                                        if (bgImage == null) {
                                            bgImage = "";
                                        }
                                    } else {
                                        if (TextUtils.isEmpty(bgImage)) {
                                            bgImage = null;
                                        }
                                        if (bgImage == null) {
                                            lNd998w2 = (net.one97.paytm.v2.features.cashbacklanding.model.LNd998w) companion2.m7KrVcu().get(scratchCardData3.groupId);
                                            if (lNd998w2 != null) {
                                                bgImage = lNd998w2.getBgImage();
                                            } else {
                                                bgImage = null;
                                            }
                                            if (bgImage == null) {
                                                bgImage = "";
                                            }
                                        }
                                    }
                                    scratchCardData3.scratch_card_image = bgImage;
                                }
                                if (gratificationDataModel2.getScratchCardData() == null) {
                                    scratchCardData3.isScratchCard = false;
                                    scratchCardData3.isPostTransactionFlow = true;
                                    scratchCardData3.isAssured = true;
                                    earnedText = gratificationDataModel2.getEarnedText();
                                    if (earnedText == null) {
                                        earnedText = "";
                                    }
                                    scratchCardData3.dealValue = earnedText;
                                    frontendRedemptionType4 = gratificationDataModel2.getFrontendRedemptionType();
                                    if (frontendRedemptionType4 == null) {
                                        frontendRedemptionType4 = "";
                                    }
                                    scratchCardData3.dealBrand = frontendRedemptionType4;
                                    scratchCardData3.mThumbnail = gratificationDataModel2.getRedemptionIconUrl();
                                }
                                arrayList.add(scratchCardData3);
                            } else {
                                if (!lLajV96G(gratificationDataModel2)) {
                                    scratchCardData2 = new ScratchCardData();
                                    scratchCardData2.isAssured = true;
                                    loyaltyTier2 = gratificationDataModel2.getLoyaltyTier();
                                    if (loyaltyTier2 == null) {
                                        loyaltyTier2 = "";
                                    }
                                    scratchCardData2.loyaltyTier = loyaltyTier2;
                                    frontendRedemptionType2 = gratificationDataModel2.getFrontendRedemptionType();
                                    if (frontendRedemptionType2 == null) {
                                        frontendRedemptionType2 = "";
                                    }
                                    scratchCardData2.frontEndRedemptionType = frontendRedemptionType2;
                                    scratchCardData2.redemptionText = gratificationDataModel2.getRedemptionText();
                                    redemptionType3 = gratificationDataModel2.getRedemptionType();
                                    if (redemptionType3 != null) {
                                        upperCase4 = redemptionType3.toUpperCase(Locale.ROOT);
                                        Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
                                    } else {
                                        upperCase4 = null;
                                    }
                                    scratchCardData2.redemptionType = upperCase4;
                                    redemptionType4 = gratificationDataModel2.getRedemptionType();
                                    if (redemptionType4 != null) {
                                        upperCase5 = redemptionType4.toUpperCase(Locale.ROOT);
                                        Intrinsics.checkNotNullExpressionValue(upperCase5, "toUpperCase(...)");
                                    } else {
                                        upperCase5 = null;
                                    }
                                    scratchCardData2.originalRedeemptionType = upperCase5;
                                    scratchCardData2.mCashBackAmount = gratificationDataModel2.getBonusAmount();
                                    scratchCardData2.frontEndRedemptionType = gratificationDataModel2.getFrontendRedemptionType();
                                    groupId2 = gratificationDataModel2.getGroupId();
                                    if (groupId2 == null) {
                                        groupId2 = null;
                                    }
                                    scratchCardData2.groupId = groupId2;
                                    scratchCardData2.mThumbnail = gratificationDataModel2.getRedemptionIconUrl();
                                    scratchCardData2.endCashbackAmount = "0";
                                    str2 = scratchCardData2.redemptionType;
                                    if (str2 != null) {
                                        Locale locale3 = Locale.ROOT;
                                        upperCase6 = "pgcashback".toUpperCase(locale3);
                                        Intrinsics.checkNotNullExpressionValue(upperCase6, "toUpperCase(...)");
                                        if (!str2.equals(upperCase6) || "PG_CASHBACK".equals(str2)) {
                                            scratchCardData2.redemptionType = "PG_CASHBACK";
                                            scratchCardData2.originalRedeemptionType = "PG_CASHBACK";
                                        } else {
                                            String upperCase11 = "gvcashback".toUpperCase(locale3);
                                            Intrinsics.checkNotNullExpressionValue(upperCase11, "toUpperCase(...)");
                                            if (str2.equals(upperCase11) || "GV_CASHBACK".equals(str2)) {
                                                scratchCardData2.redemptionType = "GV_CASHBACK";
                                                scratchCardData2.originalRedeemptionType = "GV_CASHBACK";
                                            } else {
                                                String upperCase12 = "crosspromo".toUpperCase(locale3);
                                                Intrinsics.checkNotNullExpressionValue(upperCase12, "toUpperCase(...)");
                                                if (str2.equals(upperCase12)) {
                                                    earnedForText2 = gratificationDataModel2.getEarnedForText();
                                                    if (earnedForText2 == null) {
                                                        earnedForText2 = "";
                                                    }
                                                    scratchCardData2.dealValue = earnedForText2;
                                                    scratchCardData2.isPostTransactionFlow = true;
                                                    frontendRedemptionType3 = gratificationDataModel2.getFrontendRedemptionType();
                                                    if (frontendRedemptionType3 == null) {
                                                        frontendRedemptionType3 = "";
                                                    }
                                                    scratchCardData2.dealBrand = frontendRedemptionType3;
                                                    Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR2 = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
                                                    scratchCardData2.redemptionType = mY3jR2.zDWsfFRp();
                                                    scratchCardData2.originalRedeemptionType = mY3jR2.zDWsfFRp();
                                                } else {
                                                    Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR3 = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
                                                    if (mY3jR3.zDWsfFRp().equals(str2)) {
                                                        earnedForText2 = gratificationDataModel2.getEarnedForText();
                                                        if (earnedForText2 == null) {
                                                            earnedForText2 = "";
                                                        }
                                                        scratchCardData2.dealValue = earnedForText2;
                                                        scratchCardData2.isPostTransactionFlow = true;
                                                        frontendRedemptionType3 = gratificationDataModel2.getFrontendRedemptionType();
                                                        if (frontendRedemptionType3 == null) {
                                                            frontendRedemptionType3 = "";
                                                        }
                                                        scratchCardData2.dealBrand = frontendRedemptionType3;
                                                        Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR4 = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
                                                        scratchCardData2.redemptionType = mY3jR4.zDWsfFRp();
                                                        scratchCardData2.originalRedeemptionType = mY3jR4.zDWsfFRp();
                                                    } else if (Intrinsics.areEqual("MGV", str2)) {
                                                        String dealBrand = gratificationDataModel2.getDealBrand();
                                                        if (dealBrand == null) {
                                                            dealBrand = "";
                                                        }
                                                        scratchCardData2.dealBrand = dealBrand;
                                                        String dealValue = gratificationDataModel2.getDealValue();
                                                        if (dealValue == null) {
                                                            dealValue = "";
                                                        }
                                                        scratchCardData2.dealValue = dealValue;
                                                        scratchCardData2.isPostTransactionFlow = true;
                                                    } else if (Intrinsics.areEqual(mY3jR3.ivfTYNl(), str2)) {
                                                        scratchCardData2.dealBrand = gratificationDataModel2.getDealBrand();
                                                        scratchCardData2.dealValue = gratificationDataModel2.getDealValue();
                                                        scratchCardData2.isPostTransactionFlow = true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    z16 = true;
                                    scratchCardData2.isCardViewed = true;
                                    scratchCardData2.isCardScratched = true;
                                    if (!Intrinsics.areEqual(scratchCardData2.originalRedeemptionType, str3)) {
                                        arrayList.add(scratchCardData2);
                                    }
                                }
                                it2 = it4;
                                scratchCardImagesListZlPyDfl = scratchCardImagesList2;
                            }
                            z16 = true;
                            it2 = it4;
                            scratchCardImagesListZlPyDfl = scratchCardImagesList2;
                        } else {
                            z14 = true;
                        }
                        if (z15) {
                            i11++;
                            scratchCardData3 = new ScratchCardData();
                            scratchCardData3.isScratchCard = z14;
                            redemptionType5 = gratificationDataModel2.getRedemptionType();
                            if (redemptionType5 != null) {
                                upperCase7 = redemptionType5.toUpperCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(upperCase7, "toUpperCase(...)");
                            } else {
                                upperCase7 = null;
                            }
                            scratchCardData3.originalRedeemptionType = upperCase7;
                            redemptionType6 = gratificationDataModel2.getRedemptionType();
                            if (redemptionType6 != null) {
                                upperCase8 = redemptionType6.toUpperCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(upperCase8, "toUpperCase(...)");
                            } else {
                                upperCase8 = null;
                            }
                            scratchCardData3.redemptionType = upperCase8;
                            scratchCardData3.luckyDraw = Boolean.FALSE;
                            groupId3 = gratificationDataModel2.getGroupId();
                            if (groupId3 == null) {
                                groupId3 = null;
                            }
                            scratchCardData3.groupId = groupId3;
                            scratchCardData4 = gratificationDataModel2.getScratchCardData();
                            if (scratchCardData4 != null) {
                                zBooleanValue2 = false;
                            } else {
                                zBooleanValue2 = false;
                            }
                            scratchCardData3.showExpiryTimer = zBooleanValue2;
                            if (scratchCardImagesList2 != null) {
                                scratchCardData6 = gratificationDataModel2.getScratchCardData();
                                if (scratchCardData6 != null) {
                                    bgSkinImgUrl4 = scratchCardImagesList2.getScratchCardList().get(0);
                                } else {
                                    bgSkinImgUrl4 = scratchCardImagesList2.getScratchCardList().get(0);
                                }
                                scratchCardData3.scratch_card_image = bgSkinImgUrl4;
                            }
                            companion2 = CommonMethods.eszJ2B0a;
                            if (companion2.m7KrVcu().containsKey(scratchCardData3.groupId)) {
                                scratchCardData5 = gratificationDataModel2.getScratchCardData();
                                if (scratchCardData5 != null) {
                                    lNd998w2 = (net.one97.paytm.v2.features.cashbacklanding.model.LNd998w) companion2.m7KrVcu().get(scratchCardData3.groupId);
                                    if (lNd998w2 != null) {
                                        bgImage = lNd998w2.getBgImage();
                                    } else {
                                        bgImage = null;
                                    }
                                    if (bgImage == null) {
                                        bgImage = "";
                                    }
                                } else {
                                    lNd998w2 = (net.one97.paytm.v2.features.cashbacklanding.model.LNd998w) companion2.m7KrVcu().get(scratchCardData3.groupId);
                                    if (lNd998w2 != null) {
                                        bgImage = lNd998w2.getBgImage();
                                    } else {
                                        bgImage = null;
                                    }
                                    if (bgImage == null) {
                                        bgImage = "";
                                    }
                                }
                                scratchCardData3.scratch_card_image = bgImage;
                            }
                            if (gratificationDataModel2.getScratchCardData() == null) {
                                scratchCardData3.isScratchCard = false;
                                scratchCardData3.isPostTransactionFlow = true;
                                scratchCardData3.isAssured = true;
                                earnedText = gratificationDataModel2.getEarnedText();
                                if (earnedText == null) {
                                    earnedText = "";
                                }
                                scratchCardData3.dealValue = earnedText;
                                frontendRedemptionType4 = gratificationDataModel2.getFrontendRedemptionType();
                                if (frontendRedemptionType4 == null) {
                                    frontendRedemptionType4 = "";
                                }
                                scratchCardData3.dealBrand = frontendRedemptionType4;
                                scratchCardData3.mThumbnail = gratificationDataModel2.getRedemptionIconUrl();
                            }
                            arrayList.add(scratchCardData3);
                        } else {
                            if (!lLajV96G(gratificationDataModel2)) {
                                scratchCardData2 = new ScratchCardData();
                                scratchCardData2.isAssured = true;
                                loyaltyTier2 = gratificationDataModel2.getLoyaltyTier();
                                if (loyaltyTier2 == null) {
                                    loyaltyTier2 = "";
                                }
                                scratchCardData2.loyaltyTier = loyaltyTier2;
                                frontendRedemptionType2 = gratificationDataModel2.getFrontendRedemptionType();
                                if (frontendRedemptionType2 == null) {
                                    frontendRedemptionType2 = "";
                                }
                                scratchCardData2.frontEndRedemptionType = frontendRedemptionType2;
                                scratchCardData2.redemptionText = gratificationDataModel2.getRedemptionText();
                                redemptionType3 = gratificationDataModel2.getRedemptionType();
                                if (redemptionType3 != null) {
                                    upperCase4 = redemptionType3.toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
                                } else {
                                    upperCase4 = null;
                                }
                                scratchCardData2.redemptionType = upperCase4;
                                redemptionType4 = gratificationDataModel2.getRedemptionType();
                                if (redemptionType4 != null) {
                                    upperCase5 = redemptionType4.toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(upperCase5, "toUpperCase(...)");
                                } else {
                                    upperCase5 = null;
                                }
                                scratchCardData2.originalRedeemptionType = upperCase5;
                                scratchCardData2.mCashBackAmount = gratificationDataModel2.getBonusAmount();
                                scratchCardData2.frontEndRedemptionType = gratificationDataModel2.getFrontendRedemptionType();
                                groupId2 = gratificationDataModel2.getGroupId();
                                if (groupId2 == null) {
                                    groupId2 = null;
                                }
                                scratchCardData2.groupId = groupId2;
                                scratchCardData2.mThumbnail = gratificationDataModel2.getRedemptionIconUrl();
                                scratchCardData2.endCashbackAmount = "0";
                                str2 = scratchCardData2.redemptionType;
                                if (str2 != null) {
                                    Locale locale4 = Locale.ROOT;
                                    upperCase6 = "pgcashback".toUpperCase(locale4);
                                    Intrinsics.checkNotNullExpressionValue(upperCase6, "toUpperCase(...)");
                                    if (str2.equals(upperCase6)) {
                                        scratchCardData2.redemptionType = "PG_CASHBACK";
                                        scratchCardData2.originalRedeemptionType = "PG_CASHBACK";
                                    } else {
                                        scratchCardData2.redemptionType = "PG_CASHBACK";
                                        scratchCardData2.originalRedeemptionType = "PG_CASHBACK";
                                    }
                                }
                                z16 = true;
                                scratchCardData2.isCardViewed = true;
                                scratchCardData2.isCardScratched = true;
                                if (!Intrinsics.areEqual(scratchCardData2.originalRedeemptionType, str3)) {
                                    arrayList.add(scratchCardData2);
                                }
                            }
                            it2 = it4;
                            scratchCardImagesListZlPyDfl = scratchCardImagesList2;
                        }
                        z16 = true;
                        it2 = it4;
                        scratchCardImagesListZlPyDfl = scratchCardImagesList2;
                    }
                }
                if (arrayList.size() > 0) {
                    this._openScratchCardV6.postValue(arrayList);
                    this.scratchCardListEvent.postValue(Integer.valueOf(i11));
                    return;
                }
                return;
            }
        }
        if (response.getErrors() == null || response.getErrors().size() <= 0 || (status = response.getErrors().get(0).getStatus()) == null || status.intValue() != 404 || !StringsKt.equals(response.getErrors().get(0).getErrorCode(), "SUCASH_4001", false)) {
            this._notifyH5.setValue(Boolean.FALSE);
        } else {
            if (rGuJugJ(this.mOtherParam)) {
                return;
            }
            this._notifyH5.setValue(Boolean.FALSE);
        }
    }
}
