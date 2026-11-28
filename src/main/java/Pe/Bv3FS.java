package Pe;

import Vn.Eu8HaRy;
import Vn.GlDZha1l;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.cllibsdk.analytics.AnalyticsBaseViewModel;
import net.one97.paytm.moneytransfer.collect.viewmodel.PaymentRequestVM;
import net.one97.paytm.moneytransfer.collect.viewmodel.RequestBlockedAnalyticsVM;
import net.one97.paytm.upi.transaction.common.models.BlockedUserItem;
import net.one97.storefront.utils.SFConstants;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 P2\u00020\u0001:\u0001QB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u0003J)\u0010 \u001a\u00020\u00042\u001a\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001dj\n\u0012\u0004\u0012\u00020\u0018\u0018\u0001`\u001e¢\u0006\u0004\b \u0010!J\u0011\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J5\u0010/\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u001c\u0010.\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00180\u001dj\b\u0012\u0004\u0012\u00020\u0018`\u001e0-H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\bH\u0002¢\u0006\u0004\b1\u0010\u0003J\u000f\u00103\u001a\u000202H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\bH\u0002¢\u0006\u0004\b5\u0010\u0003J\u0019\u00107\u001a\u00020\b2\b\b\u0002\u00106\u001a\u00020%H\u0002¢\u0006\u0004\b7\u0010(J\u0017\u00109\u001a\u00020\b2\u0006\u00108\u001a\u00020\u0018H\u0002¢\u0006\u0004\b9\u0010\u001bJ\u000f\u0010:\u001a\u00020\bH\u0002¢\u0006\u0004\b:\u0010\u0003J\u000f\u0010;\u001a\u00020\bH\u0002¢\u0006\u0004\b;\u0010\u0003J\u000f\u0010<\u001a\u00020\bH\u0002¢\u0006\u0004\b<\u0010\u0003R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010C\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010F\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010J\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010M\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010O\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010L¨\u0006R"}, d2 = {"LPe/Bv3FS;", "LQe/XbU7b;", "<init>", "()V", "", "action", "label4", "value", "", "sendEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "initViews", "Lnet/one97/paytm/upi/transaction/common/models/AAnYcst;", "upiPendingRequestModel", "oG3PNj", "(Lnet/one97/paytm/upi/transaction/common/models/AAnYcst;)V", "onDestroyView", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "blockRequest", "bbm3Ae8Q", "(Ljava/util/ArrayList;)Ljava/lang/String;", "Lnet/one97/paytm/moneytransfer/collect/viewmodel/RequestBlockedAnalyticsVM;", "k5jtefQd", "()Lnet/one97/paytm/moneytransfer/collect/viewmodel/RequestBlockedAnalyticsVM;", "", "success", "ii763sXT", "(Z)V", "", "size", "ujRx4Hw0", "(I)V", "LGe/MY3jR;", "_pendingRequestList", "iQdQxA", "(Ljava/lang/String;LGe/MY3jR;)V", "egPsQi", "LOe/LNd998w;", "oTNo2", "()LOe/LNd998w;", "rVUZ0kT", "show", "eLTtT", "uBlockedUserItem", "b2Rm3GCi", "bPMWP", "xUx1Ru", "wfoNLtWI", "Lnet/one97/paytm/moneytransfer/databinding/O5Z56VT6;", "vskcqLTQ", "Lnet/one97/paytm/moneytransfer/databinding/O5Z56VT6;", "binding", "pz7TsV", "Lnet/one97/paytm/moneytransfer/collect/viewmodel/RequestBlockedAnalyticsVM;", "requestBlockedAnalyticsVM", "dNE3s", "LOe/LNd998w;", "paymentBlockedUserAdapter", "LPe/Kuh1mAB7;", "i2VlO", "LPe/Kuh1mAB7;", "unBlockedUserInformationFragment", "zigsCJW", "Z", "isRefreshedEvent", "ca3iT", "isUserLandedOnPage", "bBHqyf", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Bv3FS extends Qe.XbU7b {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int xnFvJEz = 8;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public boolean isUserLandedOnPage;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public Oe.LNd998w paymentBlockedUserAdapter;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public Kuh1mAB7 unBlockedUserInformationFragment;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public RequestBlockedAnalyticsVM requestBlockedAnalyticsVM;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public net.one97.paytm.moneytransfer.databinding.O5Z56VT6 binding;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public boolean isRefreshedEvent;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Ge.AAnYcst.values().length];
            try {
                iArr[Ge.AAnYcst.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Ge.AAnYcst.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Ge.AAnYcst.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Ge.AAnYcst.AUTHENTICATION_FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public LNd998w(Function1 function) {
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

    /* JADX INFO: renamed from: Pe.Bv3FS$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Bv3FS eszJ2B0a() {
            return new Bv3FS();
        }

        public Companion() {
        }
    }

    public static final Unit aDAs2Wj(Bv3FS bv3FS, Ge.MY3jR mY3jR) {
        net.one97.paytm.moneytransfer.databinding.O5Z56VT6 o5z56vt6 = null;
        Ge.AAnYcst aAnYcstELbhX59K = mY3jR != null ? mY3jR.eLbhX59K() : null;
        int i10 = aAnYcstELbhX59K == null ? -1 : AAnYcst.eszJ2B0a[aAnYcstELbhX59K.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                net.one97.paytm.moneytransfer.databinding.O5Z56VT6 o5z56vt7 = bv3FS.binding;
                if (o5z56vt7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    o5z56vt6 = o5z56vt7;
                }
                LottieAnimationView upiProgressBar = o5z56vt6.sRtu3PUY;
                Intrinsics.checkNotNullExpressionValue(upiProgressBar, "upiProgressBar");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(upiProgressBar);
                Collection collection = (Collection) mY3jR.eszJ2B0a();
                if (collection == null || collection.isEmpty()) {
                    bv3FS.oTNo2().q1ORKN(new ArrayList());
                    bv3FS.eLTtT(true);
                } else {
                    Oe.LNd998w lNd998wOTNo2 = bv3FS.oTNo2();
                    ArrayList arrayList = (ArrayList) mY3jR.eszJ2B0a();
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    lNd998wOTNo2.q1ORKN(arrayList);
                    bv3FS.eLTtT(false);
                    if (bv3FS.isRefreshedEvent) {
                        bv3FS.iQdQxA("page_refreshed", mY3jR);
                    } else {
                        bv3FS.iQdQxA("block_available", mY3jR);
                    }
                }
                ArrayList arrayList2 = (ArrayList) mY3jR.eszJ2B0a();
                bv3FS.ujRx4Hw0(arrayList2 != null ? arrayList2.size() : 0);
                bv3FS.ii763sXT(true);
            } else if (i10 != 3) {
                net.one97.paytm.moneytransfer.databinding.O5Z56VT6 o5z56vt8 = bv3FS.binding;
                if (o5z56vt8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    o5z56vt6 = o5z56vt8;
                }
                LottieAnimationView upiProgressBar2 = o5z56vt6.sRtu3PUY;
                Intrinsics.checkNotNullExpressionValue(upiProgressBar2, "upiProgressBar");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(upiProgressBar2);
                bv3FS.eLTtT(true);
            } else {
                net.one97.paytm.moneytransfer.databinding.O5Z56VT6 o5z56vt9 = bv3FS.binding;
                if (o5z56vt9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    o5z56vt6 = o5z56vt9;
                }
                LottieAnimationView upiProgressBar3 = o5z56vt6.sRtu3PUY;
                Intrinsics.checkNotNullExpressionValue(upiProgressBar3, "upiProgressBar");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(upiProgressBar3);
                bv3FS.oTNo2().q1ORKN(new ArrayList());
                bv3FS.eLTtT(true);
                bv3FS.ujRx4Hw0(0);
                bv3FS.ii763sXT(false);
            }
        } else {
            bv3FS.xUx1Ru();
        }
        return Unit.INSTANCE;
    }

    public static final void dtqdTx(Bv3FS bv3FS, View view) {
        if (Qe.XbU7b.k1LND7E1(bv3FS, null, 1, null) && bv3FS.tGEOvI2().vZ7b2()) {
            bv3FS.isRefreshedEvent = true;
            RequestBlockedAnalyticsVM requestBlockedAnalyticsVMK5jtefQd = bv3FS.k5jtefQd();
            if (requestBlockedAnalyticsVMK5jtefQd != null) {
                requestBlockedAnalyticsVMK5jtefQd.q621agW();
            }
            RequestBlockedAnalyticsVM requestBlockedAnalyticsVMK5jtefQd2 = bv3FS.k5jtefQd();
            if (requestBlockedAnalyticsVMK5jtefQd2 != null) {
                requestBlockedAnalyticsVMK5jtefQd2.i8UtiT(new Date().getTime());
            }
            RequestBlockedAnalyticsVM requestBlockedAnalyticsVMK5jtefQd3 = bv3FS.k5jtefQd();
            if (requestBlockedAnalyticsVMK5jtefQd3 != null) {
                requestBlockedAnalyticsVMK5jtefQd3.mdZSo();
            }
            PaymentRequestVM.znIff(bv3FS.tGEOvI2(), 0, null, 2, null);
        }
    }

    public static final void l67YuttP(Bv3FS bv3FS, View view) {
        FragmentActivity activity = bv3FS.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public static final String nixfT0(Function1 function1, Object obj) {
        return (String) function1.invoke(obj);
    }

    private final void sendEvent(String action, String label4, String value) {
        p746yj.Qq2TyU2J.zDWsfFRp(getContext(), "upi_collect_pay_v1", action, "/mt_block_user_screen", "", "", label4, value, "/mt_hompage_pop-up_screen", "TPAP_UPI");
    }

    public static final void verQq(Bv3FS bv3FS) {
        FragmentActivity activity = bv3FS.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final Unit zHXKq7(Bv3FS bv3FS, Ge.MY3jR mY3jR) {
        String payerPspName;
        String payerPspName2;
        String payeeVPA;
        BlockedUserItem blockedUserItem;
        RequestBlockedAnalyticsVM requestBlockedAnalyticsVMK5jtefQd = bv3FS.k5jtefQd();
        String str = "";
        if (requestBlockedAnalyticsVMK5jtefQd != null) {
            if (mY3jR == null || (blockedUserItem = (BlockedUserItem) mY3jR.eszJ2B0a()) == null || (payeeVPA = blockedUserItem.getPayeeVPA()) == null) {
                payeeVPA = "";
            }
            requestBlockedAnalyticsVMK5jtefQd.setPayeeVPA(payeeVPA);
        }
        Ge.AAnYcst aAnYcstELbhX59K = mY3jR != null ? mY3jR.eLbhX59K() : null;
        int i10 = aAnYcstELbhX59K == null ? -1 : AAnYcst.eszJ2B0a[aAnYcstELbhX59K.ordinal()];
        if (i10 == 2) {
            RequestBlockedAnalyticsVM requestBlockedAnalyticsVMK5jtefQd2 = bv3FS.k5jtefQd();
            if (requestBlockedAnalyticsVMK5jtefQd2 != null) {
                BlockedUserItem blockedUserItem2 = (BlockedUserItem) mY3jR.eszJ2B0a();
                if (blockedUserItem2 != null && (payerPspName = blockedUserItem2.getPayerPspName()) != null) {
                    str = payerPspName;
                }
                requestBlockedAnalyticsVMK5jtefQd2.n40GqHTQ(true, str);
            }
            BlockedUserItem blockedUserItem3 = (BlockedUserItem) mY3jR.eszJ2B0a();
            if (blockedUserItem3 != null) {
                bv3FS.b2Rm3GCi(blockedUserItem3);
                bv3FS.oTNo2().qLLw0g(blockedUserItem3);
                bv3FS.rVUZ0kT();
            }
        } else if (i10 == 4) {
            bv3FS.bPMWP();
            RequestBlockedAnalyticsVM requestBlockedAnalyticsVMK5jtefQd3 = bv3FS.k5jtefQd();
            if (requestBlockedAnalyticsVMK5jtefQd3 != null) {
                BlockedUserItem blockedUserItem4 = (BlockedUserItem) mY3jR.eszJ2B0a();
                if (blockedUserItem4 != null && (payerPspName2 = blockedUserItem4.getPayerPspName()) != null) {
                    str = payerPspName2;
                }
                requestBlockedAnalyticsVMK5jtefQd3.n40GqHTQ(false, str);
            }
        }
        return Unit.INSTANCE;
    }

    public final void b2Rm3GCi(BlockedUserItem uBlockedUserItem) {
        if (this.unBlockedUserInformationFragment == null) {
            this.unBlockedUserInformationFragment = Kuh1mAB7.INSTANCE.eszJ2B0a();
        }
        Kuh1mAB7 kuh1mAB7 = this.unBlockedUserInformationFragment;
        Kuh1mAB7 kuh1mAB8 = null;
        if (kuh1mAB7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unBlockedUserInformationFragment");
            kuh1mAB7 = null;
        }
        if (!kuh1mAB7.isVisible()) {
            Kuh1mAB7 kuh1mAB9 = this.unBlockedUserInformationFragment;
            if (kuh1mAB9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("unBlockedUserInformationFragment");
                kuh1mAB9 = null;
            }
            kuh1mAB9.verQq(uBlockedUserItem);
            Kuh1mAB7 kuh1mAB10 = this.unBlockedUserInformationFragment;
            if (kuh1mAB10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("unBlockedUserInformationFragment");
            } else {
                kuh1mAB8 = kuh1mAB10;
            }
            kuh1mAB8.show(getChildFragmentManager(), Kuh1mAB7.class.getSimpleName());
        }
        sendEvent("success_bottom_sheet_shown", "", String.valueOf(oTNo2().rjljd6i().size()));
    }

    public final void bPMWP() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Zj.LNd998w.zDWsfFRp((PaytmActivity) activity, new RFQ3AA8(), true, true, "collect_block", "PaymentRequestFragment", "", "", null, null, null, 1792, null);
        }
    }

    public final String bbm3Ae8Q(ArrayList blockRequest) {
        Stream stream;
        List list;
        String string;
        if (blockRequest != null && !blockRequest.isEmpty() && blockRequest != null && (stream = blockRequest.stream()) != null) {
            final N1vNRFSd n1vNRFSd = new MutablePropertyReference1Impl() { // from class: Pe.Bv3FS.N1vNRFSd
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((BlockedUserItem) obj).getPayeeVPA();
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((BlockedUserItem) obj).setPayeeVPA((String) obj2);
                }
            };
            Stream map = stream.map(new java.util.function.Function() { // from class: Pe.Lx1jI
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Bv3FS.nixfT0(n1vNRFSd, obj);
                }
            });
            if (map != null && (list = (List) map.collect(Collectors.toList())) != null && (string = list.toString()) != null) {
                return string;
            }
        }
        return "";
    }

    public final void eLTtT(boolean show) {
        net.one97.paytm.moneytransfer.databinding.O5Z56VT6 o5z56vt6 = null;
        if (show) {
            net.one97.paytm.moneytransfer.databinding.O5Z56VT6 o5z56vt7 = this.binding;
            if (o5z56vt7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                o5z56vt7 = null;
            }
            Group groupNoRequestFound = o5z56vt7.xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(groupNoRequestFound, "groupNoRequestFound");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(groupNoRequestFound);
            net.one97.paytm.moneytransfer.databinding.O5Z56VT6 o5z56vt8 = this.binding;
            if (o5z56vt8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                o5z56vt6 = o5z56vt8;
            }
            Group groupRequestFound = o5z56vt6.fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(groupRequestFound, "groupRequestFound");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(groupRequestFound);
            return;
        }
        net.one97.paytm.moneytransfer.databinding.O5Z56VT6 o5z56vt9 = this.binding;
        if (o5z56vt9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            o5z56vt9 = null;
        }
        Group groupNoRequestFound2 = o5z56vt9.xINpNt2d;
        Intrinsics.checkNotNullExpressionValue(groupNoRequestFound2, "groupNoRequestFound");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(groupNoRequestFound2);
        net.one97.paytm.moneytransfer.databinding.O5Z56VT6 o5z56vt10 = this.binding;
        if (o5z56vt10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            o5z56vt6 = o5z56vt10;
        }
        Group groupRequestFound2 = o5z56vt6.fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(groupRequestFound2, "groupRequestFound");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(groupRequestFound2);
    }

    public final void egPsQi() {
        if (this.paymentBlockedUserAdapter == null) {
            this.paymentBlockedUserAdapter = new Oe.LNd998w(new ArrayList(), this);
            net.one97.paytm.moneytransfer.databinding.O5Z56VT6 o5z56vt6 = this.binding;
            Oe.LNd998w lNd998w = null;
            if (o5z56vt6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                o5z56vt6 = null;
            }
            o5z56vt6.ca3iT.setLayoutManager(new LinearLayoutManager(getContext()));
            net.one97.paytm.moneytransfer.databinding.O5Z56VT6 o5z56vt7 = this.binding;
            if (o5z56vt7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                o5z56vt7 = null;
            }
            RecyclerView recyclerView = o5z56vt7.ca3iT;
            Oe.LNd998w lNd998w2 = this.paymentBlockedUserAdapter;
            if (lNd998w2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentBlockedUserAdapter");
            } else {
                lNd998w = lNd998w2;
            }
            recyclerView.setAdapter(lNd998w);
        }
    }

    public final void iQdQxA(String action, Ge.MY3jR _pendingRequestList) {
        Collection collection = (Collection) _pendingRequestList.eszJ2B0a();
        if (collection == null || collection.isEmpty()) {
            return;
        }
        String strBbm3Ae8Q = bbm3Ae8Q((ArrayList) _pendingRequestList.eszJ2B0a());
        ArrayList arrayList = (ArrayList) _pendingRequestList.eszJ2B0a();
        sendEvent(action, strBbm3Ae8Q, String.valueOf(arrayList != null ? arrayList.size() : 0));
    }

    public final void ii763sXT(boolean success) {
        if (this.isRefreshedEvent) {
            this.isRefreshedEvent = false;
            RequestBlockedAnalyticsVM requestBlockedAnalyticsVMK5jtefQd = k5jtefQd();
            if (requestBlockedAnalyticsVMK5jtefQd != null) {
                requestBlockedAnalyticsVMK5jtefQd.vY04b(new Date().getTime());
            }
            RequestBlockedAnalyticsVM requestBlockedAnalyticsVMK5jtefQd2 = k5jtefQd();
            if (requestBlockedAnalyticsVMK5jtefQd2 != null) {
                requestBlockedAnalyticsVMK5jtefQd2.ueK9oLv(success);
            }
        }
    }

    public final void initViews() {
        xUx1Ru();
        net.one97.paytm.moneytransfer.databinding.O5Z56VT6 o5z56vt6 = null;
        if (fNlKEW8(new net.one97.paytm.pluginupi.common.utils.IMpOqqn.MY3jR() { // from class: Pe.XbU7b
            @Override // net.one97.paytm.pluginupi.common.utils.IMpOqqn.MY3jR
            public final void onDialogDismissed() {
                Bv3FS.verQq(this.eszJ2B0a);
            }
        })) {
            PaymentRequestVM.znIff(tGEOvI2(), 0, null, 2, null);
        }
        net.one97.paytm.moneytransfer.databinding.O5Z56VT6 o5z56vt7 = this.binding;
        if (o5z56vt7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            o5z56vt7 = null;
        }
        o5z56vt7.vskcqLTQ.setOnClickListener(new View.OnClickListener() { // from class: Pe.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Bv3FS.l67YuttP(this.njNibPNp, view);
            }
        });
        net.one97.paytm.moneytransfer.databinding.O5Z56VT6 o5z56vt8 = this.binding;
        if (o5z56vt8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            o5z56vt6 = o5z56vt8;
        }
        o5z56vt6.dNE3s.setOnClickListener(new View.OnClickListener() { // from class: Pe.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Bv3FS.dtqdTx(this.njNibPNp, view);
            }
        });
        tGEOvI2().getBlockedUserListLiveData().observe(getViewLifecycleOwner(), new LNd998w(new Function1() { // from class: Pe.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Bv3FS.aDAs2Wj(this.njNibPNp, (Ge.MY3jR) obj);
            }
        }));
        tGEOvI2().getOnRequestMarkedAsUnBlock().observe(getViewLifecycleOwner(), new LNd998w(new Function1() { // from class: Pe.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Bv3FS.zHXKq7(this.njNibPNp, (Ge.MY3jR) obj);
            }
        }));
    }

    public final RequestBlockedAnalyticsVM k5jtefQd() {
        RequestBlockedAnalyticsVM requestBlockedAnalyticsVM = this.requestBlockedAnalyticsVM;
        if (requestBlockedAnalyticsVM == null) {
            return null;
        }
        if (requestBlockedAnalyticsVM != null) {
            return requestBlockedAnalyticsVM;
        }
        Intrinsics.throwUninitializedPropertyAccessException("requestBlockedAnalyticsVM");
        return null;
    }

    @Override // Qe.XbU7b, Le.AAnYcst
    public void oG3PNj(BlockedUserItem upiPendingRequestModel) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        if (Qe.XbU7b.k1LND7E1(this, null, 1, null)) {
            RequestBlockedAnalyticsVM requestBlockedAnalyticsVMK5jtefQd = k5jtefQd();
            if (requestBlockedAnalyticsVMK5jtefQd != null) {
                String payeeVPA = upiPendingRequestModel.getPayeeVPA();
                String payerPspName = upiPendingRequestModel.getPayerPspName();
                if (payerPspName == null) {
                    payerPspName = "";
                }
                requestBlockedAnalyticsVMK5jtefQd.pRC4y(payeeVPA, payerPspName);
            }
            PaymentRequestVM.kYt7w(tGEOvI2(), upiPendingRequestModel, null, 2, null);
        }
    }

    public final Oe.LNd998w oTNo2() {
        if (this.paymentBlockedUserAdapter == null) {
            egPsQi();
        }
        Oe.LNd998w lNd998w = this.paymentBlockedUserAdapter;
        if (lNd998w != null) {
            return lNd998w;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paymentBlockedUserAdapter");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        PaymentRequestVM paymentRequestVMZECWbFJ = zECWbFJ();
        if (paymentRequestVMZECWbFJ != null) {
            paymentRequestVMZECWbFJ.cS1hSU();
        }
        super.onDestroyView();
    }

    @Override // Qe.XbU7b, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        AnalyticsBaseViewModel screenName;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.isUserLandedOnPage = true;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            eKMa02P((PaymentRequestVM) new KpPYc30(activity, zQo6G()).eszJ2B0a(PaymentRequestVM.class));
            this.requestBlockedAnalyticsVM = (RequestBlockedAnalyticsVM) new KpPYc30(activity).eszJ2B0a(RequestBlockedAnalyticsVM.class);
            RequestBlockedAnalyticsVM requestBlockedAnalyticsVMK5jtefQd = k5jtefQd();
            if (requestBlockedAnalyticsVMK5jtefQd != null && (screenName = requestBlockedAnalyticsVMK5jtefQd.setScreenName(GlDZha1l.eszJ2B0a.aNB31q())) != null) {
                screenName.setCategory(Eu8HaRy.eszJ2B0a.jdF33N());
            }
            initViews();
            sendEvent("screen_open", "", "");
            wfoNLtWI();
        }
    }

    public final void rVUZ0kT() {
        ArrayList arrayListRjljd6i = oTNo2().rjljd6i();
        if (arrayListRjljd6i != null && !arrayListRjljd6i.isEmpty()) {
            eLTtT(false);
        } else {
            oTNo2().q1ORKN(new ArrayList());
            eLTtT(true);
        }
    }

    public final void ujRx4Hw0(int size) {
        if (this.isUserLandedOnPage) {
            this.isUserLandedOnPage = false;
            RequestBlockedAnalyticsVM requestBlockedAnalyticsVMK5jtefQd = k5jtefQd();
            if (requestBlockedAnalyticsVMK5jtefQd != null) {
                requestBlockedAnalyticsVMK5jtefQd.wsnPLH(size);
            }
        }
    }

    public final void wfoNLtWI() {
        net.one97.paytm.upi.common.util.U080F u080f = net.one97.paytm.upi.common.util.U080F.eszJ2B0a;
        net.one97.paytm.moneytransfer.databinding.O5Z56VT6 o5z56vt6 = this.binding;
        if (o5z56vt6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            o5z56vt6 = null;
        }
        net.one97.paytm.upi.databinding.O0DWnU o0DWnU = o5z56vt6.i2VlO;
        Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
        boolean zBooleanValue = boolAkPTh9t.booleanValue();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        u080f.qLLw0g(o0DWnU, "blocked_users", zBooleanValue, contextRequireContext);
    }

    public final void xUx1Ru() {
        net.one97.paytm.moneytransfer.databinding.O5Z56VT6 o5z56vt6 = this.binding;
        net.one97.paytm.moneytransfer.databinding.O5Z56VT6 o5z56vt7 = null;
        if (o5z56vt6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            o5z56vt6 = null;
        }
        Group groupNoRequestFound = o5z56vt6.xINpNt2d;
        Intrinsics.checkNotNullExpressionValue(groupNoRequestFound, "groupNoRequestFound");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(groupNoRequestFound);
        net.one97.paytm.moneytransfer.databinding.O5Z56VT6 o5z56vt8 = this.binding;
        if (o5z56vt8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            o5z56vt8 = null;
        }
        Group groupRequestFound = o5z56vt8.fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(groupRequestFound, "groupRequestFound");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(groupRequestFound);
        net.one97.paytm.moneytransfer.databinding.O5Z56VT6 o5z56vt9 = this.binding;
        if (o5z56vt9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            o5z56vt9 = null;
        }
        net.one97.paytm.pluginupi.common.utils.SFMiYa.aXYSYCVY(o5z56vt9.sRtu3PUY);
        net.one97.paytm.moneytransfer.databinding.O5Z56VT6 o5z56vt10 = this.binding;
        if (o5z56vt10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            o5z56vt7 = o5z56vt10;
        }
        LottieAnimationView upiProgressBar = o5z56vt7.sRtu3PUY;
        Intrinsics.checkNotNullExpressionValue(upiProgressBar, "upiProgressBar");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(upiProgressBar);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, zkhTrzmEWKTQ.EaQ);
        net.one97.paytm.moneytransfer.databinding.O5Z56VT6 o5z56vt6ELbhX59K = net.one97.paytm.moneytransfer.databinding.O5Z56VT6.eLbhX59K(inflater);
        this.binding = o5z56vt6ELbhX59K;
        if (o5z56vt6ELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            o5z56vt6ELbhX59K = null;
        }
        ConstraintLayout constraintLayoutAXYSYCVY = o5z56vt6ELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutAXYSYCVY, "getRoot(...)");
        return constraintLayoutAXYSYCVY;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Zj.RFQ3AA8 {
        public RFQ3AA8() {
        }

        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
            FragmentActivity activity = Bv3FS.this.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
        }
    }
}
