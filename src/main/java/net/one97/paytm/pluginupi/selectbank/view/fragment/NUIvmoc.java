package net.one97.paytm.pluginupi.selectbank.view.fragment;

import Jq.nWf.npHpAFFKC;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.YcaGN;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.CWlPQz9u;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UjGBKKw;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.widget.UpiPluginShimmerFrameLayout;
import net.one97.paytm.pluginupi.selectbank.data.models.BankIfscDetails;
import net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity;
import net.one97.paytm.pluginupi.selectbank.viewmodel.UpiPluginBankLAPViewModel;
import net.one97.storefront.utils.SFConstants;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 w2\u00020\u00012\u00020\u0002:\u0001xB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u0017\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u0016H\u0002¢\u0006\u0004\b#\u0010\u0019JG\u0010(\u001a\u00020\u000f2\u001a\u0010&\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010$j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`%2\u001a\u0010'\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010$j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`%H\u0002¢\u0006\u0004\b(\u0010)J+\u0010+\u001a\u00020\u000f2\u001a\u0010*\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010$j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`%H\u0002¢\u0006\u0004\b+\u0010,J;\u00101\u001a\u0002002\b\b\u0002\u0010-\u001a\u00020\u00162\u0006\u0010/\u001a\u00020.2\u0018\b\u0002\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u00120$j\b\u0012\u0004\u0012\u00020\u0012`%H\u0002¢\u0006\u0004\b1\u00102J#\u00104\u001a\u0002002\b\b\u0002\u0010-\u001a\u00020\u00162\b\b\u0002\u00103\u001a\u00020\u0016H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u0002002\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J-\u0010;\u001a\b\u0012\u0004\u0012\u0002000:2\u0016\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u00120$j\b\u0012\u0004\u0012\u00020\u0012`%H\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010?\u001a\u00020\u000f2\b\b\u0002\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020\u0016H\u0002¢\u0006\u0004\bB\u0010\u0019J\u0017\u0010D\u001a\u00020\u000f2\u0006\u0010C\u001a\u00020\u0016H\u0002¢\u0006\u0004\bD\u0010\u0019J\u0019\u0010G\u001a\u00020\u000f2\b\u0010F\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0004\bG\u0010HJ\u0019\u0010K\u001a\u00020\u000f2\b\u0010J\u001a\u0004\u0018\u00010IH\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u000fH\u0002¢\u0006\u0004\bM\u0010\u0004J\u0017\u0010O\u001a\u00020\u000f2\u0006\u0010N\u001a\u00020\u0016H\u0002¢\u0006\u0004\bO\u0010\u0019J\u001f\u0010R\u001a\u00020\u000f2\u0006\u0010P\u001a\u00020\u00162\u0006\u0010Q\u001a\u00020\u0016H\u0002¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u000206H\u0002¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u000206H\u0002¢\u0006\u0004\bV\u0010UJ\u001f\u0010X\u001a\u00020\u000f2\u0006\u0010W\u001a\u0002062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\bX\u0010YJ1\u0010\\\u001a\u00020\u000f2\u0006\u0010W\u001a\u0002062\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010Z\u001a\u00020\u00162\u0006\u0010[\u001a\u000206H\u0002¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\u000fH\u0002¢\u0006\u0004\b^\u0010\u0004J\u0017\u0010_\u001a\u00020\u000f2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\b_\u0010HJ\u000f\u0010`\u001a\u00020\u000fH\u0002¢\u0006\u0004\b`\u0010\u0004J\u0017\u0010a\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\ba\u0010\u0015J\u000f\u0010b\u001a\u00020\u000fH\u0002¢\u0006\u0004\bb\u0010\u0004R\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010j\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010m\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010p\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010r\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010oR\u0018\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010u¨\u0006y"}, d2 = {"Lnet/one97/paytm/pluginupi/selectbank/view/fragment/NUIvmoc;", "Lsd/HicDZW;", "Lnet/one97/paytm/pluginupi/selectbank/view/fragment/EY5bX$AAnYcst;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "accountProvider", "ii763sXT", "(Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;)V", "", "isBackPressed", "lLajV96G", "(Z)V", "supclA", "initView", "zHXKq7", "initViewModel", "Lnet/one97/paytm/pluginupi/selectbank/viewmodel/AAnYcst;", "uiStates", "hKDYFgjB", "(Lnet/one97/paytm/pluginupi/selectbank/viewmodel/AAnYcst;)V", "isLoading", "r3XKhbvb", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "topBanks", "allBanks", "aIDER", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "filteredBankList", "nixfT0", "(Ljava/util/ArrayList;)V", "itemsVisibility", "LGk/N1vNRFSd;", "popularHeader", "LGk/Lx1jI;", "sxFvHXY", "(ZLGk/N1vNRFSd;Ljava/util/ArrayList;)LGk/Lx1jI;", "dividerVisibility", "yhZm6", "(ZZ)LGk/Lx1jI;", "", "title", "awwDYus", "(Ljava/lang/String;)LGk/Lx1jI;", "", "eKMa02P", "(Ljava/util/ArrayList;)Ljava/util/List;", "", "type", "yuVF0a", "(I)V", "validIfscEntered", "aDAs2Wj", "isFetching", "oTNo2", "Lnet/one97/paytm/pluginupi/selectbank/data/models/AAnYcst;", "ifscDetails", "verQq", "(Lnet/one97/paytm/pluginupi/selectbank/data/models/AAnYcst;)V", "Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", "noIfscFoundError", "dtqdTx", "(Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;)V", "wfoNLtWI", "noSearchFound", "zqnm7T", "isFinishActivity", "isSkipPress", "k5jtefQd", "(ZZ)V", "rVUZ0kT", "()Ljava/lang/String;", "bPMWP", "psp", "cHqesYC", "(Ljava/lang/String;Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;)V", "isUserRestrictedForOB", "pspToDeb", "eLTtT", "(Ljava/lang/String;Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;ZLjava/lang/String;)V", "y2LsG", "egPsQi", "gPR8wSDL", "bbm3Ae8Q", "b2Rm3GCi", "Lmp/ItX6BnZf;", "njNibPNp", "Lmp/ItX6BnZf;", "binding", "Lnet/one97/paytm/pluginupi/selectbank/viewmodel/UpiPluginBankLAPViewModel;", "vo5p9AUA", "Lnet/one97/paytm/pluginupi/selectbank/viewmodel/UpiPluginBankLAPViewModel;", "bankViewModel", "gmzPK", "Lnet/one97/paytm/pluginupi/selectbank/viewmodel/AAnYcst;", "prevUiStates", "zYD7SXW6", "Ljava/lang/String;", "screenName", "xINpNt2d", "flowName", "LGk/W7Cnq5;", "fdmP9GD", "LGk/W7Cnq5;", "upiPluginBankLapAdapter", "vskcqLTQ", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NUIvmoc extends p562sd.HicDZW implements EY5bX.AAnYcst {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public Gk.W7Cnq5 upiPluginBankLapAdapter;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public net.one97.paytm.pluginupi.selectbank.viewmodel.AAnYcst prevUiStates;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public p394mp.ItX6BnZf binding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public UpiPluginBankLAPViewModel bankViewModel;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int pz7TsV = 8;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String screenName = "";

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String flowName = "";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Zj.RFQ3AA8 {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR eLbhX59K;

        public AAnYcst(String str, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR) {
            this.aXYSYCVY = str;
            this.eLbhX59K = c1889MY3jR;
        }

        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
            String preferredPSP;
            if (!NUIvmoc.this.isAdded()) {
                NUIvmoc.this.y2LsG();
                return;
            }
            UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = NUIvmoc.this.bankViewModel;
            if (upiPluginBankLAPViewModel == null || (preferredPSP = upiPluginBankLAPViewModel.getPreferredPSP()) == null || preferredPSP.length() <= 0) {
                UjGBKKw ujGBKKwRtsRj = Zj.GU39Hcg.ivfTYNl.eszJ2B0a().rtsRj();
                Context contextRequireContext = NUIvmoc.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                if (ujGBKKwRtsRj.eImdmIyv(contextRequireContext)) {
                    NUIvmoc.xUx1Ru(NUIvmoc.this, "", this.eLbhX59K, false, this.aXYSYCVY, 4, null);
                    return;
                }
            }
            NUIvmoc nUIvmoc = NUIvmoc.this;
            String str = this.aXYSYCVY;
            NUIvmoc.xUx1Ru(nUIvmoc, str, this.eLbhX59K, false, str, 4, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ NUIvmoc this$0;

            /* JADX INFO: renamed from: net.one97.paytm.pluginupi.selectbank.view.fragment.NUIvmoc$LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1894MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ NUIvmoc njNibPNp;

                public C1894MY3jR(NUIvmoc nUIvmoc) {
                    this.njNibPNp = nUIvmoc;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(net.one97.paytm.pluginupi.selectbank.viewmodel.AAnYcst aAnYcst, Continuation continuation) {
                    this.njNibPNp.hKDYFgjB(aAnYcst);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(NUIvmoc nUIvmoc, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = nUIvmoc;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CWlPQz9u state;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = this.this$0.bankViewModel;
                    if (upiPluginBankLAPViewModel == null || (state = upiPluginBankLAPViewModel.getState()) == null) {
                        return Unit.INSTANCE;
                    }
                    C1894MY3jR c1894MY3jR = new C1894MY3jR(this.this$0);
                    this.label = 1;
                    if (state.collect(c1894MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NUIvmoc.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.lifecycle.RkdvoZ viewLifecycleOwner = NUIvmoc.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(NUIvmoc.this, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(viewLifecycleOwner, aAnYcst, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.selectbank.view.fragment.NUIvmoc$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NUIvmoc eszJ2B0a() {
            return new NUIvmoc();
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ NUIvmoc this$0;

            /* JADX INFO: renamed from: net.one97.paytm.pluginupi.selectbank.view.fragment.NUIvmoc$N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1895MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ NUIvmoc njNibPNp;

                public C1895MY3jR(NUIvmoc nUIvmoc) {
                    this.njNibPNp = nUIvmoc;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return eszJ2B0a(((Boolean) obj).booleanValue(), continuation);
                }

                public final Object eszJ2B0a(boolean z10, Continuation continuation) {
                    if (z10) {
                        Dk.AAnYcst aAnYcst = Dk.AAnYcst.eszJ2B0a;
                        Context contextRequireContext = this.njNibPNp.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        aAnYcst.zDWsfFRp(contextRequireContext, "event: showing CautionPopup");
                        this.njNibPNp.gPR8wSDL();
                        UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = this.njNibPNp.bankViewModel;
                        if (upiPluginBankLAPViewModel != null) {
                            upiPluginBankLAPViewModel.vY04b();
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(NUIvmoc nUIvmoc, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = nUIvmoc;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CWlPQz9u showCautionPopup;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = this.this$0.bankViewModel;
                    if (upiPluginBankLAPViewModel == null || (showCautionPopup = upiPluginBankLAPViewModel.getShowCautionPopup()) == null) {
                        return Unit.INSTANCE;
                    }
                    C1895MY3jR c1895MY3jR = new C1895MY3jR(this.this$0);
                    this.label = 1;
                    if (showCautionPopup.collect(c1895MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NUIvmoc.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.lifecycle.RkdvoZ viewLifecycleOwner = NUIvmoc.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(NUIvmoc.this, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(viewLifecycleOwner, aAnYcst, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ NUIvmoc this$0;

            /* JADX INFO: renamed from: net.one97.paytm.pluginupi.selectbank.view.fragment.NUIvmoc$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1896MY3jR extends RecyclerView.AXWzg4r {
                public final /* synthetic */ NUIvmoc eszJ2B0a;

                public C1896MY3jR(NUIvmoc nUIvmoc) {
                    this.eszJ2B0a = nUIvmoc;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
                public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrollStateChanged(recyclerView, i10);
                    this.eszJ2B0a.zHXKq7();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(NUIvmoc nUIvmoc, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = nUIvmoc;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                RecyclerView recyclerView;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                p394mp.ItX6BnZf itX6BnZf = this.this$0.binding;
                if (itX6BnZf != null && (recyclerView = itX6BnZf.xINpNt2d) != null) {
                    recyclerView.addOnScrollListener(new C1896MY3jR(this.this$0));
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NUIvmoc.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.lifecycle.RkdvoZ viewLifecycleOwner = NUIvmoc.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(NUIvmoc.this, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(viewLifecycleOwner, aAnYcst, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ NUIvmoc this$0;

            /* JADX INFO: renamed from: net.one97.paytm.pluginupi.selectbank.view.fragment.NUIvmoc$XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1897MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ NUIvmoc njNibPNp;

                public C1897MY3jR(NUIvmoc nUIvmoc) {
                    this.njNibPNp = nUIvmoc;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return eszJ2B0a(((Boolean) obj).booleanValue(), continuation);
                }

                public final Object eszJ2B0a(boolean z10, Continuation continuation) {
                    RecyclerView recyclerView;
                    if (z10) {
                        UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = this.njNibPNp.bankViewModel;
                        if (upiPluginBankLAPViewModel != null) {
                            upiPluginBankLAPViewModel.rOicYIrx(false);
                        }
                        p394mp.ItX6BnZf itX6BnZf = this.njNibPNp.binding;
                        if (itX6BnZf != null && (recyclerView = itX6BnZf.xINpNt2d) != null) {
                            recyclerView.scrollToPosition(0);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(NUIvmoc nUIvmoc, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = nUIvmoc;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CWlPQz9u scrollToTop;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = this.this$0.bankViewModel;
                    if (upiPluginBankLAPViewModel == null || (scrollToTop = upiPluginBankLAPViewModel.getScrollToTop()) == null) {
                        return Unit.INSTANCE;
                    }
                    C1897MY3jR c1897MY3jR = new C1897MY3jR(this.this$0);
                    this.label = 1;
                    if (scrollToTop.collect(c1897MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NUIvmoc.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.lifecycle.RkdvoZ viewLifecycleOwner = NUIvmoc.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(NUIvmoc.this, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(viewLifecycleOwner, aAnYcst, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final String bPMWP() {
        return UpiUtilsKT.eszJ2B0a.oqgjooY(getArguments(), SDKConstants.UPI_SCREEN_NAME_PG_KEY, "add_bank");
    }

    public static /* synthetic */ Gk.Lx1jI eYV4OT(NUIvmoc nUIvmoc, boolean z10, Gk.N1vNRFSd n1vNRFSd, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            arrayList = new ArrayList();
        }
        return nUIvmoc.sxFvHXY(z10, n1vNRFSd, arrayList);
    }

    public static /* synthetic */ void eeNMl(NUIvmoc nUIvmoc, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -1;
        }
        nUIvmoc.yuVF0a(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x0052  */
    public final void hKDYFgjB(net.one97.paytm.pluginupi.selectbank.viewmodel.AAnYcst uiStates) {
        if (this.binding == null) {
            return;
        }
        r3XKhbvb(uiStates.qLLw0g());
        aIDER(uiStates.oZ7qYn(), uiStates.eszJ2B0a());
        nixfT0(uiStates.eLbhX59K());
        verQq(uiStates.ivfTYNl());
        aDAs2Wj(uiStates.rjljd6i());
        oTNo2(uiStates.zPJpxWz());
        dtqdTx(uiStates.osx7Pl0E());
        net.one97.paytm.pluginupi.selectbank.viewmodel.AAnYcst aAnYcst = this.prevUiStates;
        if (aAnYcst == null) {
            zqnm7T(uiStates.dUI84());
        } else {
            if (aAnYcst == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prevUiStates");
                aAnYcst = null;
            }
            if (!Intrinsics.areEqual(aAnYcst, uiStates) || !uiStates.dUI84()) {
                zqnm7T(uiStates.dUI84());
            }
        }
        this.prevUiStates = uiStates;
        k5jtefQd(uiStates.zDWsfFRp(), uiStates.q1ORKN());
    }

    public static final Unit iQdQxA(NUIvmoc nUIvmoc, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR bank) {
        Intrinsics.checkNotNullParameter(bank, "bank");
        nUIvmoc.ii763sXT(bank);
        return Unit.INSTANCE;
    }

    private final void initView() {
        if (this.binding == null || this.bankViewModel == null) {
            return;
        }
        this.upiPluginBankLapAdapter = new Gk.W7Cnq5(null, new Function1() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.U080F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NUIvmoc.iQdQxA(this.njNibPNp, (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) obj);
            }
        }, 1, null);
        p394mp.ItX6BnZf itX6BnZf = this.binding;
        if (itX6BnZf != null) {
            RecyclerView recyclerView = itX6BnZf.xINpNt2d;
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            recyclerView.setAdapter(this.upiPluginBankLapAdapter);
        }
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new RFQ3AA8(null), 3, null);
    }

    private final void initViewModel() {
        if (this.bankViewModel == null) {
            return;
        }
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new LNd998w(null), 3, null);
        androidx.lifecycle.RkdvoZ viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner2), null, null, new N1vNRFSd(null), 3, null);
        androidx.lifecycle.RkdvoZ viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner3), null, null, new XbU7b(null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void kNsovV(Ref.ObjectRef objectRef) {
        T t10 = objectRef.element;
        Intrinsics.checkNotNull(t10, "null cannot be cast to non-null type net.one97.paytm.pluginupi.selectbank.view.fragment.UpiPluginZeroAccountCautionBottomSheet");
        ((EY5bX) t10).dismissAllowingStateLoss();
    }

    public static final Unit kizXFy(NUIvmoc nUIvmoc) {
        Qq2TyU2J.eszJ2B0a(nUIvmoc.getContext(), "upi_bank_selection_new", "ifsc_tab_clicked", "", "", "/to_bank_lap_landing_new", "");
        FragmentActivity activity = nUIvmoc.getActivity();
        if (activity != null) {
            activity.setResult(-1);
        }
        FragmentActivity activity2 = nUIvmoc.getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
        return Unit.INSTANCE;
    }

    public static final void l67YuttP(NUIvmoc nUIvmoc, BankIfscDetails bankIfscDetails, View view) {
        nUIvmoc.egPsQi(bankIfscDetails);
    }

    public static final Unit nZA6mbkU(NUIvmoc nUIvmoc, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR selectedBank) {
        Intrinsics.checkNotNullParameter(selectedBank, "selectedBank");
        nUIvmoc.ii763sXT(selectedBank);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Gk.Lx1jI ncaY0ovd(NUIvmoc nUIvmoc, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        return nUIvmoc.yhZm6(z10, z11);
    }

    private final void r3XKhbvb(boolean isLoading) {
        p394mp.ItX6BnZf itX6BnZf;
        if (this.binding == null || (itX6BnZf = this.binding) == null) {
            return;
        }
        if (!isLoading) {
            net.one97.paytm.pluginupi.common.utils.SFMiYa.eLbhX59K(itX6BnZf.zYD7SXW6.gmzPK);
            RelativeLayout root = itX6BnZf.zYD7SXW6.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(root);
            return;
        }
        RelativeLayout root2 = itX6BnZf.zYD7SXW6.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(root2);
        net.one97.paytm.pluginupi.common.utils.SFMiYa.aXYSYCVY(itX6BnZf.zYD7SXW6.gmzPK);
        Dk.AAnYcst aAnYcst = Dk.AAnYcst.eszJ2B0a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        aAnYcst.zDWsfFRp(contextRequireContext, "event: state changed to loading");
    }

    public static final Unit ujRx4Hw0(NUIvmoc nUIvmoc, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, p023ak.MY3jR it2) {
        String preferredPSP;
        String preferredPSP2;
        Intrinsics.checkNotNullParameter(it2, "it");
        String str = "";
        if (!it2.qLLw0g() && it2.dUI84().isEmpty()) {
            nUIvmoc.eLTtT("", c1889MY3jR, true, "");
        } else if (nUIvmoc.getActivity() != null && (nUIvmoc.getActivity() instanceof UpiPluginBankLAPActivity)) {
            UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = nUIvmoc.bankViewModel;
            if (upiPluginBankLAPViewModel == null || (preferredPSP2 = upiPluginBankLAPViewModel.getPreferredPSP()) == null || preferredPSP2.length() != 0) {
                UpiPluginBankLAPViewModel upiPluginBankLAPViewModel2 = nUIvmoc.bankViewModel;
                if (upiPluginBankLAPViewModel2 != null && (preferredPSP = upiPluginBankLAPViewModel2.getPreferredPSP()) != null) {
                    str = preferredPSP;
                }
                nUIvmoc.cHqesYC(str, c1889MY3jR);
            } else if (!it2.qLLw0g()) {
                Map mapOZ7qYn = Zj.LNd998w.eszJ2B0a.oZ7qYn(it2.dUI84(), "SingleBankLinking", "BankLAP");
                if (mapOZ7qYn != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : mapOZ7qYn.entrySet()) {
                        if (((Boolean) entry.getValue()).booleanValue()) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    if (linkedHashMap.isEmpty()) {
                        if (c1889MY3jR.getPspMandated() != null && CollectionsKt.contains(it2.dUI84(), c1889MY3jR.getPspMandated())) {
                            String pspMandated = c1889MY3jR.getPspMandated();
                            Intrinsics.checkNotNull(pspMandated);
                            nUIvmoc.cHqesYC(pspMandated, c1889MY3jR);
                        } else if (!it2.dUI84().isEmpty()) {
                            nUIvmoc.cHqesYC((String) it2.dUI84().get(0), c1889MY3jR);
                        }
                    } else if (c1889MY3jR.getPspMandated() == null || !linkedHashMap.containsKey(c1889MY3jR.getPspMandated())) {
                        xUx1Ru(nUIvmoc, (String) CollectionsKt.first(linkedHashMap.keySet()), c1889MY3jR, false, (String) CollectionsKt.first(linkedHashMap.keySet()), 4, null);
                    } else {
                        String pspMandated2 = c1889MY3jR.getPspMandated();
                        Intrinsics.checkNotNull(pspMandated2);
                        String pspMandated3 = c1889MY3jR.getPspMandated();
                        Intrinsics.checkNotNull(pspMandated3);
                        xUx1Ru(nUIvmoc, pspMandated2, c1889MY3jR, false, pspMandated3, 4, null);
                    }
                } else if (!it2.dUI84().isEmpty()) {
                    nUIvmoc.cHqesYC((String) it2.dUI84().get(0), c1889MY3jR);
                }
            } else if (it2.osx7Pl0E().isEmpty()) {
                Toast.makeText(nUIvmoc.requireContext(), "Something went Wrong.", 0).show();
            } else {
                Map mapOZ7qYn2 = Zj.LNd998w.eszJ2B0a.oZ7qYn(it2.osx7Pl0E(), "SingleBankLinking", "BankLAP");
                if (mapOZ7qYn2 != null) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry entry2 : mapOZ7qYn2.entrySet()) {
                        if (((Boolean) entry2.getValue()).booleanValue()) {
                            linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    if (linkedHashMap2.isEmpty()) {
                        nUIvmoc.cHqesYC((String) it2.osx7Pl0E().get(0), c1889MY3jR);
                    } else {
                        String str2 = (String) CollectionsKt.firstOrNull(linkedHashMap2.keySet());
                        if (str2 != null) {
                            xUx1Ru(nUIvmoc, "", c1889MY3jR, false, str2, 4, null);
                        } else {
                            xUx1Ru(nUIvmoc, "", c1889MY3jR, false, "", 4, null);
                        }
                    }
                } else {
                    nUIvmoc.cHqesYC((String) it2.osx7Pl0E().get(0), c1889MY3jR);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void xUx1Ru(NUIvmoc nUIvmoc, String str, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, boolean z10, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        nUIvmoc.eLTtT(str, c1889MY3jR, z10, str2);
    }

    public static final Unit xdu68(NUIvmoc nUIvmoc, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR bank) {
        Intrinsics.checkNotNullParameter(bank, "bank");
        nUIvmoc.ii763sXT(bank);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zHXKq7() {
        CWlPQz9u searchString;
        String str;
        View view = getView();
        if (view != null) {
            boolean zAXYSYCVY = net.one97.paytm.design.utils.compose.AAnYcst.aXYSYCVY(view);
            UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = this.bankViewModel;
            boolean z10 = false;
            if (upiPluginBankLAPViewModel != null && (searchString = upiPluginBankLAPViewModel.getSearchString()) != null && (str = (String) searchString.getValue()) != null && str.length() == 0) {
                z10 = true;
            }
            if (zAXYSYCVY == z10) {
                net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.myMyVU(requireActivity(), getView());
            }
        }
    }

    public final void aDAs2Wj(boolean validIfscEntered) {
        p394mp.H8UuVVi h8UuVVi;
        if (this.binding == null || !validIfscEntered) {
            return;
        }
        Dk.AAnYcst.eszJ2B0a.osx7Pl0E("incomplete_ifsc_msg");
        p394mp.ItX6BnZf itX6BnZf = this.binding;
        if (itX6BnZf == null || (h8UuVVi = itX6BnZf.vo5p9AUA) == null) {
            return;
        }
        LinearLayout root = h8UuVVi.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(root);
        wfoNLtWI();
        h8UuVVi.pz7TsV.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), p363lp.AAnYcst.color_101010));
        TextView textView = h8UuVVi.pz7TsV;
        Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        textView.setTextColor(xbU7b.eszJ2B0a(fragmentActivityRequireActivity, p363lp.MY3jR.textNeutralStrong, fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), p363lp.AAnYcst.black)));
        h8UuVVi.pz7TsV.setText(getString(p363lp.GU39Hcg.upi_enter_valid_ifsc_message));
    }

    public final void aIDER(ArrayList topBanks, ArrayList allBanks) {
        if (this.binding == null || topBanks == null || topBanks.isEmpty() || allBanks == null || allBanks.isEmpty()) {
            return;
        }
        Dk.AAnYcst aAnYcst = Dk.AAnYcst.eszJ2B0a;
        aAnYcst.osx7Pl0E("no_search");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        aAnYcst.zDWsfFRp(contextRequireContext, "event: state changed to banks || data:: totalTopBanks: " + topBanks.size() + "; totalOtherBanks: " + allBanks.size());
        p394mp.ItX6BnZf itX6BnZf = this.binding;
        if (itX6BnZf != null) {
            RecyclerView rvLap = itX6BnZf.xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(rvLap, "rvLap");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(rvLap);
        }
        ArrayList arrayList = new ArrayList();
        String string = getString(p363lp.GU39Hcg.upi_popular_banks);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Dk.MY3jR mY3jR = Dk.MY3jR.eszJ2B0a;
        arrayList.add(sxFvHXY(true, new Gk.N1vNRFSd(string, mY3jR.oZ7qYn()), topBanks));
        arrayList.add(ncaY0ovd(this, false, !mY3jR.oZ7qYn(), 1, null));
        String string2 = getString(p363lp.GU39Hcg.upi_all_other_banks);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        arrayList.add(awwDYus(string2));
        arrayList.addAll(eKMa02P(allBanks));
        Gk.W7Cnq5 w7Cnq5 = this.upiPluginBankLapAdapter;
        if (w7Cnq5 != null) {
            w7Cnq5.mTWLV(arrayList);
        }
    }

    public final Gk.Lx1jI awwDYus(String title) {
        Dk.MY3jR mY3jR = Dk.MY3jR.eszJ2B0a;
        return new Gk.Lx1jI(3, mY3jR.oZ7qYn(), new Gk.RFQ3AA8(title, UpiGTMLoader.pv6OM().i2VlO() && !mY3jR.qLLw0g(), ""));
    }

    public final void b2Rm3GCi() {
        CWlPQz9u searchString;
        Context contextRequireContext = requireContext();
        UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = this.bankViewModel;
        String str = (upiPluginBankLAPViewModel == null || (searchString = upiPluginBankLAPViewModel.getSearchString()) == null) ? null : (String) searchString.getValue();
        if (str == null) {
            str = "";
        }
        Dk.MY3jR mY3jR = Dk.MY3jR.eszJ2B0a;
        Qq2TyU2J.ivfTYNl(contextRequireContext, "upi_bank_linking_new", "no_bank_found_in_search", CollectionsKt.arrayListOf(mY3jR.zPJpxWz(), mY3jR.uTIfLNK0() ? "multi_bank_linking_flag_yes" : "multi_bank_linking_flag_no", str), "", "/lap_landing_new", "TPAP_UPI");
    }

    public final void bbm3Ae8Q(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR accountProvider) {
        String str;
        CWlPQz9u searchString;
        String str2;
        CWlPQz9u searchString2;
        Dk.MY3jR mY3jR = Dk.MY3jR.eszJ2B0a;
        String str3 = "bank_type_selected_others_via_scroll";
        String str4 = null;
        if (!mY3jR.qLLw0g()) {
            p053bk.MY3jR mY3jRD3penA = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().d3penA();
            if (mY3jRD3penA != null) {
                mY3jRD3penA.eLbhX59K();
            }
            UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = this.bankViewModel;
            if (upiPluginBankLAPViewModel != null && (searchString = upiPluginBankLAPViewModel.getSearchString()) != null) {
                str4 = (String) searchString.getValue();
            }
            if (str4 == null) {
                str4 = "";
            }
            String strZPJpxWz = mY3jR.zPJpxWz();
            str = mY3jR.uTIfLNK0() ? "multi_bank_linking_flag_yes" : "multi_bank_linking_flag_no";
            if (accountProvider.isFromSMSIfscMatched) {
                str3 = "bank_type_selected_popular_from_sms";
            } else if (accountProvider.isTopBank) {
                str3 = "bank_type_selected_popular_from_static_list";
            } else if (((Boolean) Dk.AAnYcst.eszJ2B0a.eLbhX59K().getValue()).booleanValue()) {
                str3 = "bank_type_selected_others_via_search";
            }
            String str5 = accountProvider.accountProvider;
            Qq2TyU2J.ivfTYNl(getContext(), "upi_bank_linking_new", Ac.RFQ3AA8.GTM_EVENT_ACTION_BANK_SELECTED, CollectionsKt.arrayListOf(strZPJpxWz, str, str3, str5 != null ? str5 : "", str4), "", "/lap_landing_new", "");
            return;
        }
        FragmentActivity activity = getActivity();
        if (accountProvider.isTopBank) {
            str2 = "grid";
        } else {
            str2 = ((Boolean) Dk.AAnYcst.eszJ2B0a.eLbhX59K().getValue()).booleanValue() ? "searched" : "scrolled";
        }
        String str6 = accountProvider.getDefaultIfsc() != null ? "ifsc_not_needed" : "ifsc_needed";
        String str7 = accountProvider.accountProvider;
        if (str7 == null) {
            str7 = "";
        }
        Qq2TyU2J.ivfTYNl(activity, "to_bank", Ac.RFQ3AA8.GTM_EVENT_ACTION_BANK_SELECTED, CollectionsKt.arrayListOf(str2, str6, str7), "", "/mt_p2p_bank_ifsc", "");
        UpiPluginBankLAPViewModel upiPluginBankLAPViewModel2 = this.bankViewModel;
        if (upiPluginBankLAPViewModel2 != null && (searchString2 = upiPluginBankLAPViewModel2.getSearchString()) != null) {
            str4 = (String) searchString2.getValue();
        }
        if (str4 == null) {
            str4 = "";
        }
        String strZPJpxWz2 = mY3jR.zPJpxWz();
        str = mY3jR.uTIfLNK0() ? "multi_bank_linking_flag_yes" : "multi_bank_linking_flag_no";
        if (accountProvider.isTopBank) {
            str3 = "bank_type_selected_popular";
        } else if (((Boolean) Dk.AAnYcst.eszJ2B0a.eLbhX59K().getValue()).booleanValue()) {
            str3 = "bank_type_selected_others_via_search";
        }
        String str8 = accountProvider.accountProvider;
        Qq2TyU2J.ivfTYNl(getContext(), "upi_bank_selection_new", Ac.RFQ3AA8.GTM_EVENT_ACTION_BANK_SELECTED, CollectionsKt.arrayListOf(strZPJpxWz2, str, str3, str8 != null ? str8 : "", str4), "", "/to_bank_lap_landing_new", "");
    }

    public final void cHqesYC(String psp, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR accountProvider) {
        if (Intrinsics.areEqual(Zj.LNd998w.eszJ2B0a.ivfTYNl(psp, "SingleBankLinking", "BankLAP"), Boolean.TRUE)) {
            xUx1Ru(this, psp, accountProvider, false, psp, 4, null);
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Zj.LNd998w.zDWsfFRp((PaytmActivity) activity, new AAnYcst(psp, accountProvider), false, false, bPMWP(), rVUZ0kT(), "SingleBankLinking", "SingleBankLinking", psp, null, null, 1536, null);
        }
    }

    public final void dtqdTx(net.one97.paytm.pluginupi.common.network.N1vNRFSd noIfscFoundError) {
        p394mp.H8UuVVi h8UuVVi;
        if (this.binding == null || noIfscFoundError == null) {
            return;
        }
        Dk.AAnYcst.eszJ2B0a.osx7Pl0E("wrong_ifsc");
        p394mp.ItX6BnZf itX6BnZf = this.binding;
        if (itX6BnZf == null || (h8UuVVi = itX6BnZf.vo5p9AUA) == null) {
            return;
        }
        wfoNLtWI();
        h8UuVVi.pz7TsV.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), p363lp.AAnYcst.color_fd51549));
        TextView textView = h8UuVVi.pz7TsV;
        Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        textView.setTextColor(xbU7b.eszJ2B0a(fragmentActivityRequireActivity, p363lp.MY3jR.textNegativeStrong, fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), p363lp.AAnYcst.black)));
        h8UuVVi.pz7TsV.setText(getString(p363lp.GU39Hcg.upi_no_ifsc_found_message));
    }

    public final List eKMa02P(ArrayList allBanks) {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : allBanks) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new Gk.Lx1jI(4, true, new Gk.AAnYcst((net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) obj, i10 != allBanks.size() - 1, new Function1() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.VI3TfJlk
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return NUIvmoc.nZA6mbkU(this.njNibPNp, (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) obj2);
                }
            })));
            i10 = i11;
        }
        return arrayList;
    }

    public final void eLTtT(String psp, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR accountProvider, boolean isUserRestrictedForOB, String pspToDeb) {
        Dk.MY3jR mY3jR = Dk.MY3jR.eszJ2B0a;
        if (mY3jR.eLbhX59K()) {
            UpiPluginBankLAPActivity upiPluginBankLAPActivity = (UpiPluginBankLAPActivity) getActivity();
            if (upiPluginBankLAPActivity != null) {
                upiPluginBankLAPActivity.xINpNt2d(psp, pspToDeb);
            }
            UpiPluginBankLAPActivity upiPluginBankLAPActivity2 = (UpiPluginBankLAPActivity) getActivity();
            if (upiPluginBankLAPActivity2 != null) {
                upiPluginBankLAPActivity2.njNibPNp(accountProvider, isUserRestrictedForOB);
                return;
            }
            return;
        }
        if (mY3jR.ivfTYNl() == Hj.NUIvmoc.RFQ3AA8.AUTH_UPI_ONBOARDING.getValue()) {
            UpiPluginBankLAPActivity upiPluginBankLAPActivity3 = (UpiPluginBankLAPActivity) getActivity();
            if (upiPluginBankLAPActivity3 != null) {
                upiPluginBankLAPActivity3.xINpNt2d(psp, pspToDeb);
            }
            UpiPluginBankLAPActivity upiPluginBankLAPActivity4 = (UpiPluginBankLAPActivity) getActivity();
            if (upiPluginBankLAPActivity4 != null) {
                upiPluginBankLAPActivity4.fdmP9GD(accountProvider, true, isUserRestrictedForOB);
                return;
            }
            return;
        }
        net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.f4bPf(getActivity());
        Intent intent = new Intent();
        intent.putExtra("account_provider", accountProvider);
        UpiPluginBankLAPActivity upiPluginBankLAPActivity5 = (UpiPluginBankLAPActivity) getActivity();
        if (upiPluginBankLAPActivity5 != null) {
            upiPluginBankLAPActivity5.setResult(-1, intent);
            upiPluginBankLAPActivity5.finish();
        }
    }

    public final void egPsQi(BankIfscDetails ifscDetails) {
        if (getActivity() == null || !(getActivity() instanceof UpiPluginBankLAPActivity)) {
            return;
        }
        if (Dk.MY3jR.eszJ2B0a.qLLw0g()) {
            Qq2TyU2J.ivfTYNl(getActivity(), "to_bank", "ifsc_selected", CollectionsKt.arrayListOf("", "", ifscDetails.getBankName()), "", "/mt_p2p_bank_ifsc", "");
        }
        net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.f4bPf(getActivity());
        Intent intent = new Intent();
        intent.putExtra("bank_ifsc_details", ifscDetails);
        UpiPluginBankLAPActivity upiPluginBankLAPActivity = (UpiPluginBankLAPActivity) getActivity();
        if (upiPluginBankLAPActivity != null) {
            upiPluginBankLAPActivity.setResult(-1, intent);
            upiPluginBankLAPActivity.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, net.one97.paytm.pluginupi.selectbank.view.fragment.EY5bX] */
    public final void gPR8wSDL() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? IQPti = requireActivity().getSupportFragmentManager().iQPti("UpiPluginZeroAccountCautionBottomSheet");
        objectRef.element = IQPti;
        if (IQPti != 0 && (IQPti instanceof EY5bX)) {
            try {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.VVpVRy
                        @Override // java.lang.Runnable
                        public final void run() {
                            NUIvmoc.kNsovV(objectRef);
                        }
                    });
                }
            } catch (Exception e10) {
                O0DWnU.aXYSYCVY("UPI", "Exception is " + e10.getMessage());
            }
            objectRef.element = null;
        }
        if (objectRef.element == 0) {
            ?? eY5bX = new EY5bX();
            objectRef.element = eY5bX;
            eY5bX.bPMWP(this);
            ((EY5bX) objectRef.element).cHqesYC("LAP");
            ((EY5bX) objectRef.element).show(requireActivity().getSupportFragmentManager(), "UpiPluginZeroAccountCautionBottomSheet");
        }
    }

    public final void ii763sXT(final net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR accountProvider) {
        Intrinsics.checkNotNullParameter(accountProvider, "accountProvider");
        p688wj.Bv3FS bv3FS = p688wj.Bv3FS.eszJ2B0a;
        bv3FS.ivfTYNl();
        bv3FS.aXYSYCVY();
        bbm3Ae8Q(accountProvider);
        net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.f4bPf(getActivity());
        Dk.MY3jR mY3jR = Dk.MY3jR.eszJ2B0a;
        O0DWnU.eszJ2B0a("UPI_OB", "source: " + mY3jR.ivfTYNl() + ", primaryVpa: " + mY3jR.dUI84() + ",complete flow: " + mY3jR.eLbhX59K() + ",");
        Zj.GU39Hcg.q1ORKN(Zj.GU39Hcg.ivfTYNl.eszJ2B0a(), null, this, new Function1() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.Gyx10a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NUIvmoc.ujRx4Hw0(this.njNibPNp, accountProvider, (p023ak.MY3jR) obj);
            }
        }, false, 9, null);
    }

    public final void k5jtefQd(boolean isFinishActivity, boolean isSkipPress) {
        FragmentActivity activity;
        if (isFinishActivity && (activity = getActivity()) != null) {
            Dk.AAnYcst.eszJ2B0a.zDWsfFRp(activity, "event: state changed to finishActivity");
            net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eLbhX59K(net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eszJ2B0a, false, false, 2, null);
            if (!isSkipPress) {
                activity.finish();
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("status", 2);
            activity.setResult(0, intent);
            activity.finish();
        }
    }

    @Override // net.one97.paytm.pluginupi.selectbank.view.fragment.EY5bX.AAnYcst
    public void lLajV96G(boolean isBackPressed) {
        net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eLbhX59K(net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eszJ2B0a, false, false, 2, null);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public final void nixfT0(ArrayList filteredBankList) {
        if (this.binding != null) {
            if (filteredBankList == null || filteredBankList.isEmpty()) {
                return;
            }
            Dk.AAnYcst.eszJ2B0a.osx7Pl0E("bank_result");
            p394mp.ItX6BnZf itX6BnZf = this.binding;
            if (itX6BnZf != null) {
                eeNMl(this, 0, 1, null);
                RecyclerView rvLap = itX6BnZf.xINpNt2d;
                Intrinsics.checkNotNullExpressionValue(rvLap, "rvLap");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(rvLap);
            }
            ArrayList arrayList = new ArrayList();
            String string = getString(p363lp.GU39Hcg.upi_popular_banks);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            arrayList.add(eYV4OT(this, false, new Gk.N1vNRFSd(string, Dk.MY3jR.eszJ2B0a.oZ7qYn()), null, 4, null));
            arrayList.add(ncaY0ovd(this, false, false, 2, null));
            String string2 = getString(p363lp.GU39Hcg.upi_lap_filtered_bank_title);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            arrayList.add(awwDYus(string2));
            arrayList.addAll(eKMa02P(filteredBankList));
            Gk.W7Cnq5 w7Cnq5 = this.upiPluginBankLapAdapter;
            if (w7Cnq5 != null) {
                w7Cnq5.mTWLV(arrayList);
            }
        }
    }

    public final void oTNo2(boolean isFetching) {
        p394mp.H8UuVVi h8UuVVi;
        p394mp.ItX6BnZf itX6BnZf = this.binding;
        if (itX6BnZf == null || !isFetching || itX6BnZf == null || (h8UuVVi = itX6BnZf.vo5p9AUA) == null) {
            return;
        }
        LinearLayout root = h8UuVVi.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(root);
        LinearLayout ifscFoundContainer = h8UuVVi.fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(ifscFoundContainer, "ifscFoundContainer");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(ifscFoundContainer);
        LinearLayout ifscItemRow = h8UuVVi.vskcqLTQ;
        Intrinsics.checkNotNullExpressionValue(ifscItemRow, "ifscItemRow");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(ifscItemRow);
        TextView ifscSearchHighlightText = h8UuVVi.pz7TsV;
        Intrinsics.checkNotNullExpressionValue(ifscSearchHighlightText, "ifscSearchHighlightText");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(ifscSearchHighlightText);
        h8UuVVi.dNE3s.setText(getString(p363lp.GU39Hcg.upi_bank_ifsc));
        UpiPluginShimmerFrameLayout root2 = h8UuVVi.zigsCJW.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(root2);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        p394mp.LksRT6 lksRT6;
        RelativeLayout relativeLayout;
        RecyclerView recyclerView;
        p394mp.XR9Xco xR9Xco;
        ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Ak.MY3jR.C0004MY3jR c0004MY3jR = Ak.MY3jR.eLbhX59K;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Ak.MY3jR mY3jREszJ2B0a = c0004MY3jR.eszJ2B0a(contextRequireContext);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        String localClassName = requireActivity().getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        net.one97.paytm.pluginupi.selectbank.usecase.RFQ3AA8 rfq3aa8 = new net.one97.paytm.pluginupi.selectbank.usecase.RFQ3AA8(contextRequireContext2, mY3jREszJ2B0a, localClassName);
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        String localClassName2 = requireActivity().getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName2, "getLocalClassName(...)");
        net.one97.paytm.pluginupi.selectbank.usecase.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.selectbank.usecase.N1vNRFSd(contextRequireContext3, mY3jREszJ2B0a, localClassName2);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.bankViewModel = (UpiPluginBankLAPViewModel) new KpPYc30(fragmentActivityRequireActivity, new Hk.MY3jR(rfq3aa8, n1vNRFSd, mY3jREszJ2B0a)).eszJ2B0a(UpiPluginBankLAPViewModel.class);
        p688wj.O5Z56VT6 o5z56vt6 = p688wj.O5Z56VT6.eszJ2B0a;
        Context contextRequireContext4 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
        p688wj.HicDZW hicDZW = p688wj.HicDZW.LOCAL;
        p688wj.GU39Hcg gU39Hcg = p688wj.GU39Hcg.ScreenRendered;
        p688wj.SFMiYa sFMiYa = p688wj.SFMiYa.ACCOUNT_PROVIDER;
        o5z56vt6.eLbhX59K(contextRequireContext4, hicDZW, gU39Hcg, sFMiYa.getScreenName(), p688wj.N1vNRFSd.SUCCESS, new p688wj.VVpVRy(sFMiYa, "#BankLAPCommonFragment.onCreateView"), new p688wj.JQAVH("Child fragment container"));
        View viewInflate = inflater.inflate(p363lp.XbU7b.upi_plugin_bank_lap_common_fragment, container, false);
        this.binding = p394mp.ItX6BnZf.eszJ2B0a(viewInflate);
        if (Dk.MY3jR.eszJ2B0a.uYRSwDm()) {
            p394mp.ItX6BnZf itX6BnZf = this.binding;
            if (itX6BnZf != null && (xR9Xco = itX6BnZf.gmzPK) != null && (constraintLayout = xR9Xco.gmzPK) != null) {
                Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
                FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                constraintLayout.setBackgroundColor(xbU7b.eszJ2B0a(fragmentActivityRequireActivity2, p363lp.MY3jR.surface2, fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), p363lp.AAnYcst.white)));
            }
            p394mp.ItX6BnZf itX6BnZf2 = this.binding;
            if (itX6BnZf2 != null && (recyclerView = itX6BnZf2.xINpNt2d) != null) {
                Yc.XbU7b xbU7b2 = Yc.XbU7b.eszJ2B0a;
                FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
                recyclerView.setBackgroundColor(xbU7b2.eszJ2B0a(fragmentActivityRequireActivity3, p363lp.MY3jR.surface2, fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), p363lp.AAnYcst.white)));
            }
            p394mp.ItX6BnZf itX6BnZf3 = this.binding;
            if (itX6BnZf3 != null && (lksRT6 = itX6BnZf3.zYD7SXW6) != null && (relativeLayout = lksRT6.vo5p9AUA) != null) {
                Yc.XbU7b xbU7b3 = Yc.XbU7b.eszJ2B0a;
                FragmentActivity fragmentActivityRequireActivity4 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity4, "requireActivity(...)");
                relativeLayout.setBackgroundColor(xbU7b3.eszJ2B0a(fragmentActivityRequireActivity4, p363lp.MY3jR.surface2, fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), p363lp.AAnYcst.white)));
            }
        }
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (this.binding == null || this.bankViewModel == null) {
            return;
        }
        initView();
        initViewModel();
    }

    public final Gk.Lx1jI sxFvHXY(boolean itemsVisibility, Gk.N1vNRFSd popularHeader, ArrayList topBanks) {
        return new Gk.Lx1jI(1, itemsVisibility, new Gk.LNd998w(topBanks, popularHeader, UpiGTMLoader.pv6OM().qIyFhFZs() == 0 ? 4 : UpiGTMLoader.pv6OM().qIyFhFZs(), new Function1() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.Bv3FS
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NUIvmoc.xdu68(this.njNibPNp, (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) obj);
            }
        }));
    }

    public final void verQq(final BankIfscDetails ifscDetails) {
        if (this.binding == null || ifscDetails == null) {
            return;
        }
        ifscDetails.getBankName();
        Dk.AAnYcst.eszJ2B0a.osx7Pl0E("ifsc_result");
        p394mp.ItX6BnZf itX6BnZf = this.binding;
        if (itX6BnZf != null) {
            eeNMl(this, 0, 1, null);
            RecyclerView rvLap = itX6BnZf.xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(rvLap, "rvLap");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(rvLap);
            p394mp.H8UuVVi h8UuVVi = itX6BnZf.vo5p9AUA;
            LinearLayout root = h8UuVVi.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(root);
            LinearLayout ifscFoundContainer = h8UuVVi.fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(ifscFoundContainer, "ifscFoundContainer");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(ifscFoundContainer);
            TextView ifscSearchHighlightText = h8UuVVi.pz7TsV;
            Intrinsics.checkNotNullExpressionValue(ifscSearchHighlightText, "ifscSearchHighlightText");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(ifscSearchHighlightText);
            UpiPluginShimmerFrameLayout root2 = h8UuVVi.zigsCJW.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(root2);
            LinearLayout ifscItemRow = h8UuVVi.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(ifscItemRow, "ifscItemRow");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(ifscItemRow);
            h8UuVVi.dNE3s.setText(getString(p363lp.GU39Hcg.upi_bank_ifsc));
            h8UuVVi.xINpNt2d.setText(ifscDetails.getIfscCode());
            h8UuVVi.vo5p9AUA.setText(net.one97.paytm.pluginupi.common.utils.ZKBAd.dUI84(ifscDetails.getBankName() + ", " + ifscDetails.getBranch()));
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(contextRequireContext).bJd1xA("TPAP_UPI", "/add_new_bank_account_list"), ifscDetails.getBankLogoUrl(), null, 2, null);
            int i10 = p363lp.LNd998w.ic_mt_default_bank;
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)), h8UuVVi.gmzPK, null, 2, null);
            h8UuVVi.vskcqLTQ.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.Lx1jI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NUIvmoc.l67YuttP(this.njNibPNp, ifscDetails, view);
                }
            });
        }
    }

    public final void wfoNLtWI() {
        p394mp.ItX6BnZf itX6BnZf = this.binding;
        if (itX6BnZf == null || itX6BnZf == null) {
            return;
        }
        eeNMl(this, 0, 1, null);
        RecyclerView rvLap = itX6BnZf.xINpNt2d;
        Intrinsics.checkNotNullExpressionValue(rvLap, "rvLap");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(rvLap);
        p394mp.H8UuVVi h8UuVVi = itX6BnZf.vo5p9AUA;
        LinearLayout root = h8UuVVi.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(root);
        LinearLayout ifscFoundContainer = h8UuVVi.fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(ifscFoundContainer, "ifscFoundContainer");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(ifscFoundContainer);
        UpiPluginShimmerFrameLayout root2 = h8UuVVi.zigsCJW.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(root2);
        TextView ifscSearchHighlightText = h8UuVVi.pz7TsV;
        Intrinsics.checkNotNullExpressionValue(ifscSearchHighlightText, "ifscSearchHighlightText");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(ifscSearchHighlightText);
    }

    public final void y2LsG() {
        UpiPluginBankLAPActivity upiPluginBankLAPActivity = (UpiPluginBankLAPActivity) getActivity();
        if (upiPluginBankLAPActivity != null) {
            upiPluginBankLAPActivity.setResult(0);
            upiPluginBankLAPActivity.finish();
        }
    }

    public final Gk.Lx1jI yhZm6(boolean itemsVisibility, boolean dividerVisibility) {
        boolean z10 = itemsVisibility && Dk.MY3jR.eszJ2B0a.rjljd6i();
        String string = getString(p363lp.GU39Hcg.mt_or_enter_ifsc);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new Gk.Lx1jI(2, z10, new Gk.MY3jR(string, dividerVisibility, new Function0() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NUIvmoc.kizXFy(this.njNibPNp);
            }
        }));
    }

    public final void yuVF0a(int type) {
        p394mp.ItX6BnZf itX6BnZf = this.binding;
        if (itX6BnZf != null) {
            if (type == 1) {
                RecyclerView rvLap = itX6BnZf.xINpNt2d;
                Intrinsics.checkNotNullExpressionValue(rvLap, "rvLap");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(rvLap);
                LinearLayout root = itX6BnZf.vo5p9AUA.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(root);
                return;
            }
            if (type != 2) {
                ConstraintLayout root2 = itX6BnZf.gmzPK.getRoot();
                Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(root2);
                LinearLayout root3 = itX6BnZf.vo5p9AUA.getRoot();
                Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(root3);
                return;
            }
            ConstraintLayout root4 = itX6BnZf.gmzPK.getRoot();
            Intrinsics.checkNotNullExpressionValue(root4, "getRoot(...)");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(root4);
            RecyclerView rvLap2 = itX6BnZf.xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(rvLap2, "rvLap");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(rvLap2);
            LinearLayout root5 = itX6BnZf.vo5p9AUA.getRoot();
            Intrinsics.checkNotNullExpressionValue(root5, "getRoot(...)");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(root5);
        }
    }

    public final void zqnm7T(boolean noSearchFound) {
        if (this.binding == null || !noSearchFound) {
            return;
        }
        Dk.AAnYcst.eszJ2B0a.osx7Pl0E("no_result");
        p394mp.ItX6BnZf itX6BnZf = this.binding;
        if (itX6BnZf != null) {
            b2Rm3GCi();
            yuVF0a(2);
            String string = getString(Dk.MY3jR.eszJ2B0a.q1ORKN() ? p363lp.GU39Hcg.no_ifsc_search_found_message : p363lp.GU39Hcg.no_bank_search_found_message);
            Intrinsics.checkNotNull(string);
            itX6BnZf.gmzPK.fdmP9GD.setText(getString(p363lp.GU39Hcg.no_results));
            itX6BnZf.gmzPK.xINpNt2d.setText(string);
            if (p497q7.LNd998w.e13FQ6().booleanValue()) {
                itX6BnZf.gmzPK.vo5p9AUA.setImageResource(p363lp.LNd998w.ic_lap_no_bank_found_ultra);
            } else {
                itX6BnZf.gmzPK.vo5p9AUA.setImageResource(p363lp.LNd998w.ic_lap_no_bank_found);
            }
        }
    }

    private final String rVUZ0kT() {
        return UpiUtilsKT.eszJ2B0a.oqgjooY(getArguments(), npHpAFFKC.VhDYjGnHjXdT, "bank_linking");
    }

    @Override // net.one97.paytm.pluginupi.selectbank.view.fragment.EY5bX.AAnYcst
    public void supclA() {
    }
}
