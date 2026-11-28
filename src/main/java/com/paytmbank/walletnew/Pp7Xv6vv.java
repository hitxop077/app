package com.paytmbank.walletnew;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.walletnew.p2b.view.activity.SendMoneyToBankActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.P2bListenerProvider;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.beneficiaryModels.BeneficiaryEntity;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 k2\u00060\u0001j\u0002`\u00022\u00020\u00032\u00020\u0004:\u0001lB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\t2\u000e\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0019\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u0014J\r\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u0006J\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020\t2\u000e\u0010#\u001a\n\u0018\u00010!j\u0004\u0018\u0001`\"H\u0016¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\t¢\u0006\u0004\b&\u0010\u0006J\u0019\u0010(\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b(\u0010\u000bJ\u000f\u0010)\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010\u0006J\r\u0010*\u001a\u00020\t¢\u0006\u0004\b*\u0010\u0006J\u000f\u0010+\u001a\u00020\tH\u0002¢\u0006\u0004\b+\u0010\u0006J\u0019\u0010.\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b.\u0010/J3\u00102\u001a\u00020\t2\"\u0010-\u001a\u001e\u0012\b\u0012\u00060!j\u0002`\"\u0018\u000100j\u000e\u0012\b\u0012\u00060!j\u0002`\"\u0018\u0001`1H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\tH\u0002¢\u0006\u0004\b4\u0010\u0006J\u000f\u00105\u001a\u00020\tH\u0002¢\u0006\u0004\b5\u0010\u0006J3\u00106\u001a\u00020\t2\"\u0010-\u001a\u001e\u0012\b\u0012\u00060!j\u0002`\"\u0018\u000100j\u000e\u0012\b\u0012\u00060!j\u0002`\"\u0018\u0001`1H\u0002¢\u0006\u0004\b6\u00103J\u000f\u00107\u001a\u00020\tH\u0002¢\u0006\u0004\b7\u0010\u0006J\u000f\u00108\u001a\u00020\tH\u0002¢\u0006\u0004\b8\u0010\u0006J\u001f\u0010<\u001a\u00020\t2\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u000209H\u0002¢\u0006\u0004\b<\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010G\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010DR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010O\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010LR2\u0010R\u001a\u001e\u0012\b\u0012\u00060!j\u0002`\"\u0018\u000100j\u000e\u0012\b\u0012\u00060!j\u0002`\"\u0018\u0001`18\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR2\u0010T\u001a\u001e\u0012\b\u0012\u00060!j\u0002`\"\u0018\u000100j\u000e\u0012\b\u0012\u00060!j\u0002`\"\u0018\u0001`18\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010QR\u0018\u0010X\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010Z\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010WR\u0018\u0010^\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010b\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010j\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010i¨\u0006m"}, d2 = {"Lcom/paytmbank/walletnew/Pp7Xv6vv;", "Lcom/paytmbank/walletnew/W8ZYB;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankFragment;", "Lcom/paytmbank/walletnew/LJDy51fc$MY3jR;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "", "initViews", "(Landroid/view/View;)V", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "nZA6mbkU", "(Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "fNlKEW8", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Lnet/one97/paytm/common/entity/beneficiaryModels/BeneficiaryEntity;", "Lcom/paytmbank/walletnew/walletlibalias/WalletBeneficiaryEntity;", "beneficiary", "sxIF4R1", "(Lnet/one97/paytm/common/entity/beneficiaryModels/BeneficiaryEntity;)V", "k1LND7E1", "v", "onClick", "onDestroyView", "onSessionTimeOut", "ekiPo", "", "data", "tGEOvI2", "(Ljava/lang/Integer;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "zQo6G", "(Ljava/util/ArrayList;)V", "mEx3H", "lF33E", "ncaY0ovd", "wPmIc", "catQJwg", "", "accountNumberOrVpa", "ifsc", "eKMa02P", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/paytmbank/walletnew/o7;", "njNibPNp", "Lcom/paytmbank/walletnew/o7;", "beneficiaryViewModel", "Landroid/widget/TextView;", "vo5p9AUA", "Landroid/widget/TextView;", "mTvAddNewBeneficiary", "gmzPK", "mTvOwnAccountHeader", "zYD7SXW6", "mTvOtherAccountHeader", "Landroidx/recyclerview/widget/RecyclerView;", "xINpNt2d", "Landroidx/recyclerview/widget/RecyclerView;", "mRvSelfAccountList", "fdmP9GD", "mRvOtherAccountList", "vskcqLTQ", "Ljava/util/ArrayList;", "selfAccountList", "pz7TsV", "otherAccountList", "Lcom/paytmbank/walletnew/LJDy51fc;", "dNE3s", "Lcom/paytmbank/walletnew/LJDy51fc;", "selfListAdapter", "i2VlO", "otherListAdapter", "Lcom/paytmbank/walletnew/CiTWua;", "zigsCJW", "Lcom/paytmbank/walletnew/CiTWua;", "listener", "Landroid/widget/RelativeLayout;", "ca3iT", "Landroid/widget/RelativeLayout;", "rlProgressView", "Lcom/airbnb/lottie/LottieAnimationView;", "bBHqyf", "Lcom/airbnb/lottie/LottieAnimationView;", "lavProgressLoading", "", "xnFvJEz", "Ljava/lang/Boolean;", "isLoadedFromBack", "cOkM2", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Pp7Xv6vv extends W8ZYB implements LJDy51fc.MY3jR, View.OnClickListener {

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public LottieAnimationView lavProgressLoading;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public RelativeLayout rlProgressView;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public LJDy51fc selfListAdapter;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public RecyclerView mRvOtherAccountList;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public TextView mTvOwnAccountHeader;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public LJDy51fc otherListAdapter;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public o7 beneficiaryViewModel;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public TextView mTvAddNewBeneficiary;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public RecyclerView mRvSelfAccountList;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView mTvOtherAccountHeader;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public CiTWua listener;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public ArrayList selfAccountList = new ArrayList();

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public ArrayList otherAccountList = new ArrayList();

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public Boolean isLoadedFromBack = Boolean.FALSE;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[BhxfkcI.values().length];
            try {
                iArr[BhxfkcI.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BhxfkcI.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BhxfkcI.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BhxfkcI.ABORTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BhxfkcI.AUTHENTICATION_FAILURE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.paytmbank.walletnew.Pp7Xv6vv$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Fragment eszJ2B0a(double d10) {
            Pp7Xv6vv pp7Xv6vv = new Pp7Xv6vv();
            Bundle bundle = new Bundle();
            bundle.putDouble("amount", d10);
            pp7Xv6vv.setArguments(bundle);
            return pp7Xv6vv;
        }

        public Companion() {
        }
    }

    public static final void dxmdhl6(Pp7Xv6vv pp7Xv6vv, PBNetworkCustomError pBNetworkCustomError) {
        androidx.lifecycle.AfGFIA afGFIAXaBTL6e;
        if (pBNetworkCustomError != null) {
            com.paytmbank.walletnew.utilitycommon.N1vNRFSd.eszJ2B0a.aXYSYCVY(pp7Xv6vv.getActivity(), pBNetworkCustomError, SendMoneyToBankActivity.class.getCanonicalName(), null, Boolean.FALSE, true, true);
            pp7Xv6vv.catQJwg();
            o7 o7Var = pp7Xv6vv.beneficiaryViewModel;
            if (o7Var == null || (afGFIAXaBTL6e = o7Var.xaBTL6e()) == null) {
                return;
            }
            afGFIAXaBTL6e.setValue(null);
        }
    }

    private final void initViews(View view) {
        this.mTvAddNewBeneficiary = view != null ? (TextView) view.findViewById(IN53Wicu.tv_add_account) : null;
        this.mTvOwnAccountHeader = view != null ? (TextView) view.findViewById(IN53Wicu.tv_own_account_header) : null;
        this.mTvOtherAccountHeader = view != null ? (TextView) view.findViewById(IN53Wicu.tv_other_account_header) : null;
        RecyclerView recyclerView = view != null ? (RecyclerView) view.findViewById(IN53Wicu.rv_own_account) : null;
        this.mRvSelfAccountList = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        ArrayList arrayList = this.selfAccountList;
        Intrinsics.checkNotNull(arrayList);
        LJDy51fc lJDy51fc = new LJDy51fc(fragmentActivityRequireActivity, arrayList, this);
        this.selfListAdapter = lJDy51fc;
        RecyclerView recyclerView2 = this.mRvSelfAccountList;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(lJDy51fc);
        }
        RecyclerView recyclerView3 = view != null ? (RecyclerView) view.findViewById(IN53Wicu.rv_other_account) : null;
        this.mRvOtherAccountList = recyclerView3;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        ArrayList arrayList2 = this.otherAccountList;
        Intrinsics.checkNotNull(arrayList2);
        LJDy51fc lJDy51fc2 = new LJDy51fc(activity, arrayList2, this);
        this.otherListAdapter = lJDy51fc2;
        RecyclerView recyclerView4 = this.mRvOtherAccountList;
        if (recyclerView4 != null) {
            recyclerView4.setAdapter(lJDy51fc2);
        }
        TextView textView = this.mTvAddNewBeneficiary;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        this.rlProgressView = view != null ? (RelativeLayout) view.findViewById(IN53Wicu.rl_progress_view) : null;
        this.lavProgressLoading = view != null ? (LottieAnimationView) view.findViewById(IN53Wicu.lav_progress_loading) : null;
    }

    public static final void kizXFy(Pp7Xv6vv pp7Xv6vv, L6ItbIS l6ItbIS) {
        BhxfkcI bhxfkcIELbhX59K = l6ItbIS != null ? l6ItbIS.eLbhX59K() : null;
        int i10 = bhxfkcIELbhX59K == null ? -1 : AAnYcst.eszJ2B0a[bhxfkcIELbhX59K.ordinal()];
        if (i10 == 1) {
            pp7Xv6vv.tGEOvI2((Integer) l6ItbIS.eszJ2B0a());
            return;
        }
        if (i10 == 2) {
            pp7Xv6vv.wPmIc();
            return;
        }
        if (i10 == 3) {
            pp7Xv6vv.nZA6mbkU(l6ItbIS.aXYSYCVY());
        } else if (i10 == 4) {
            pp7Xv6vv.catQJwg();
        } else {
            if (i10 != 5) {
                return;
            }
            pp7Xv6vv.nZA6mbkU(l6ItbIS.aXYSYCVY());
        }
    }

    private final void nZA6mbkU(PBNetworkCustomError error) {
        catQJwg();
        if ((error != null ? error.networkResponse : null) == null || ((error == null || error.getStatusCode() != 401) && ((error == null || error.getStatusCode() != 403) && (error == null || error.getStatusCode() != 410)))) {
            tGEOvI2(0);
        } else {
            onSessionTimeOut();
        }
    }

    public static final void oBgel(Pp7Xv6vv pp7Xv6vv, Boolean bool) {
        if (bool.booleanValue()) {
            pp7Xv6vv.catQJwg();
            pp7Xv6vv.k1LND7E1();
        }
    }

    public static final void oXxpXY(Pp7Xv6vv pp7Xv6vv, L6ItbIS l6ItbIS) {
        BhxfkcI bhxfkcIELbhX59K = l6ItbIS != null ? l6ItbIS.eLbhX59K() : null;
        if ((bhxfkcIELbhX59K == null ? -1 : AAnYcst.eszJ2B0a[bhxfkcIELbhX59K.ordinal()]) == 1) {
            pp7Xv6vv.ncaY0ovd((ArrayList) l6ItbIS.eszJ2B0a());
        }
    }

    public static final void yhZm6(Pp7Xv6vv pp7Xv6vv, L6ItbIS l6ItbIS) {
        BhxfkcI bhxfkcIELbhX59K = l6ItbIS != null ? l6ItbIS.eLbhX59K() : null;
        if ((bhxfkcIELbhX59K == null ? -1 : AAnYcst.eszJ2B0a[bhxfkcIELbhX59K.ordinal()]) == 1) {
            pp7Xv6vv.zQo6G((ArrayList) l6ItbIS.eszJ2B0a());
        }
    }

    public static final void zECWbFJ(Pp7Xv6vv pp7Xv6vv, Pair pair) {
        if (((Boolean) pair.getFirst()).booleanValue()) {
            return;
        }
        pp7Xv6vv.ekiPo();
        pp7Xv6vv.catQJwg();
    }

    public final void catQJwg() {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        RelativeLayout relativeLayout = this.rlProgressView;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        CLofV.bsO5Vo(this.lavProgressLoading);
    }

    public final void eKMa02P(String accountNumberOrVpa, String ifsc) {
        if (!CLofV.jAM6dcNA(getContext())) {
            p497q7.Lx1jI.iu8f9oI(getActivity(), getResources().getString(KOcix7AQ.p2b_no_connection), getResources().getString(KOcix7AQ.p2b_no_internet));
            return;
        }
        wPmIc();
        o7 o7Var = this.beneficiaryViewModel;
        if (o7Var != null) {
            Bundle arguments = getArguments();
            double d10 = arguments != null ? arguments.getDouble("amount") : 0.0d;
            String simpleName = Pp7Xv6vv.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            o7Var.vY04b(accountNumberOrVpa, ifsc, 0.0d, d10, simpleName);
        }
    }

    public final void ekiPo() {
        androidx.lifecycle.AfGFIA afGFIAAaT6EaG;
        p497q7.Lx1jI.gQqCm(getActivity(), getString(KOcix7AQ.p2b_limit_error), true, false);
        o7 o7Var = this.beneficiaryViewModel;
        if (o7Var == null || (afGFIAAaT6EaG = o7Var.aaT6EaG()) == null) {
            return;
        }
        afGFIAAaT6EaG.setValue(new Pair(Boolean.TRUE, null));
    }

    public final void fNlKEW8() {
        androidx.lifecycle.AfGFIA afGFIAHk3cm;
        androidx.lifecycle.AfGFIA afGFIALAA5v0F;
        androidx.lifecycle.AfGFIA afGFIADQccS3;
        androidx.lifecycle.AfGFIA afGFIAXaBTL6e;
        androidx.lifecycle.AfGFIA afGFIACS1hSU;
        androidx.lifecycle.AfGFIA afGFIAAaT6EaG;
        o7 o7Var = this.beneficiaryViewModel;
        if (o7Var != null && (afGFIAAaT6EaG = o7Var.aaT6EaG()) != null) {
            afGFIAAaT6EaG.observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.DVE5E
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    Pp7Xv6vv.zECWbFJ(this.njNibPNp, (Pair) obj);
                }
            });
        }
        o7 o7Var2 = this.beneficiaryViewModel;
        if (o7Var2 != null && (afGFIACS1hSU = o7Var2.cS1hSU()) != null) {
            afGFIACS1hSU.observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.UqxrpY
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    Pp7Xv6vv.oBgel(this.njNibPNp, (Boolean) obj);
                }
            });
        }
        o7 o7Var3 = this.beneficiaryViewModel;
        if (o7Var3 != null && (afGFIAXaBTL6e = o7Var3.xaBTL6e()) != null) {
            afGFIAXaBTL6e.observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.GUko5pr
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    Pp7Xv6vv.dxmdhl6(this.njNibPNp, (PBNetworkCustomError) obj);
                }
            });
        }
        o7 o7Var4 = this.beneficiaryViewModel;
        if (o7Var4 != null && (afGFIADQccS3 = o7Var4.dQccS3()) != null) {
            afGFIADQccS3.observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.FL9zl3
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    Pp7Xv6vv.oXxpXY(this.njNibPNp, (L6ItbIS) obj);
                }
            });
        }
        o7 o7Var5 = this.beneficiaryViewModel;
        if (o7Var5 != null && (afGFIALAA5v0F = o7Var5.lAA5v0F()) != null) {
            afGFIALAA5v0F.observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.RnbdIhH
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    Pp7Xv6vv.yhZm6(this.njNibPNp, (L6ItbIS) obj);
                }
            });
        }
        o7 o7Var6 = this.beneficiaryViewModel;
        if (o7Var6 == null || (afGFIAHk3cm = o7Var6.hk3cm()) == null) {
            return;
        }
        afGFIAHk3cm.observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.BKEAPb
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                Pp7Xv6vv.kizXFy(this.njNibPNp, (L6ItbIS) obj);
            }
        });
    }

    public final void k1LND7E1() {
        androidx.lifecycle.AfGFIA afGFIACS1hSU;
        CiTWua ciTWua = this.listener;
        if (ciTWua != null) {
            ciTWua.addTransferSummaryFragment(true);
        }
        o7 o7Var = this.beneficiaryViewModel;
        if (o7Var == null || (afGFIACS1hSU = o7Var.cS1hSU()) == null) {
            return;
        }
        afGFIACS1hSU.setValue(Boolean.FALSE);
    }

    public final void lF33E() {
        TextView textView = this.mTvOwnAccountHeader;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.mTvOtherAccountHeader;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        RecyclerView recyclerView = this.mRvSelfAccountList;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
    }

    public final void mEx3H() {
        TextView textView = this.mTvOtherAccountHeader;
        if (textView != null) {
            textView.setVisibility(8);
        }
        RecyclerView recyclerView = this.mRvOtherAccountList;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
    }

    public final void ncaY0ovd(ArrayList data) {
        catQJwg();
        if (data != null) {
            if (data.size() <= 0) {
                lF33E();
                return;
            }
            ArrayList arrayList = this.selfAccountList;
            if (arrayList != null) {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.selfAccountList;
            if (arrayList2 != null) {
                arrayList2.addAll(data);
            }
            LJDy51fc lJDy51fc = this.selfListAdapter;
            if (lJDy51fc != null) {
                lJDy51fc.notifyDataSetChanged();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        fNlKEW8();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof CiTWua) {
            this.listener = (CiTWua) context;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        CiTWua ciTWua;
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = IN53Wicu.tv_add_account;
        if (numValueOf == null || numValueOf.intValue() != i10 || (ciTWua = this.listener) == null) {
            return;
        }
        ciTWua.addAddAccountFragment(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        o7 o7Var;
        super.onCreate(savedInstanceState);
        this.isLoadedFromBack = Boolean.FALSE;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            androidx.lifecycle.KpPYc30.MY3jR.C0606MY3jR c0606MY3jR = androidx.lifecycle.KpPYc30.MY3jR.Companion;
            Application application = activity.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            o7Var = (o7) new androidx.lifecycle.KpPYc30(activity, c0606MY3jR.eszJ2B0a(application)).eszJ2B0a(o7.class);
        } else {
            o7Var = null;
        }
        this.beneficiaryViewModel = o7Var;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(UpCEL.p2b_fragment_beneficiary_list, container, false);
        initViews(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.isLoadedFromBack = Boolean.TRUE;
    }

    public final void onSessionTimeOut() {
        androidx.lifecycle.AfGFIA afGFIAHk3cm;
        CiTWua ciTWua = this.listener;
        if (ciTWua != null) {
            ciTWua.onSessionTimeOut();
        }
        o7 o7Var = this.beneficiaryViewModel;
        if (o7Var == null || (afGFIAHk3cm = o7Var.hk3cm()) == null) {
            return;
        }
        afGFIAHk3cm.setValue(L6ItbIS.ivfTYNl.eszJ2B0a(null, false));
    }

    @Override // com.paytmbank.walletnew.LJDy51fc.MY3jR
    public void sxIF4R1(BeneficiaryEntity beneficiary) {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing() || beneficiary == null) {
            return;
        }
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        companion.getP2bInteractionListener().sendGTMEvents(getContext(), "P2B", "Benefeciary_selected", null, SendMoneyToBankActivity.INSTANCE.getSource(), null, "p2b", companion.getP2bInteractionListener().getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet"));
        BeneficiaryEntity.OtherBankAccountDetail otherBankAccountDetail = beneficiary.instrumentPreferences.otherBank.accounts.get(0).accountDetail;
        String str = otherBankAccountDetail.accountHolderName;
        String str2 = otherBankAccountDetail.accountNumber;
        String str3 = otherBankAccountDetail.ifscCode;
        String str4 = otherBankAccountDetail.bankName;
        CiTWua ciTWua = this.listener;
        if (ciTWua != null) {
            ciTWua.saveBeneficiaryDetails(str2, str, str3, true, str4, "");
        }
        Intrinsics.checkNotNull(str2);
        Intrinsics.checkNotNull(str3);
        eKMa02P(str2, str3);
    }

    public final void tGEOvI2(Integer data) {
        CiTWua ciTWua;
        androidx.lifecycle.AfGFIA afGFIAMO2eijT;
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing() || data == null || data.intValue() != 0) {
            return;
        }
        o7 o7Var = this.beneficiaryViewModel;
        Boolean bool = (o7Var == null || (afGFIAMO2eijT = o7Var.mO2eijT()) == null) ? null : (Boolean) afGFIAMO2eijT.getValue();
        if ((bool == null || !bool.booleanValue()) && (ciTWua = this.listener) != null) {
            ciTWua.addAddAccountFragment(false);
        }
        o7 o7Var2 = this.beneficiaryViewModel;
        if (o7Var2 != null) {
            o7Var2.pYrsb(Boolean.FALSE);
        }
    }

    public final void wPmIc() {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        RelativeLayout relativeLayout = this.rlProgressView;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        CLofV.mTWLV(this.lavProgressLoading);
    }

    public final void zQo6G(ArrayList data) {
        catQJwg();
        if (data != null) {
            if (data.size() <= 0) {
                mEx3H();
                return;
            }
            ArrayList arrayList = this.otherAccountList;
            if (arrayList != null) {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.otherAccountList;
            if (arrayList2 != null) {
                arrayList2.addAll(data);
            }
            LJDy51fc lJDy51fc = this.otherListAdapter;
            if (lJDy51fc != null) {
                lJDy51fc.notifyDataSetChanged();
            }
        }
    }
}
