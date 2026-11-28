package com.paytm.android.receivemoney.fragment;

import Nc.VI3TfJlk;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.core.view.RNKsLmd;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.D4KLUvX;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.YcaGN;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.receivemoney.viewmodel.VPDReceiveMoney;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.MNBnd;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.utils.SFConstants;
import p760z3.Bv3FS;
import p760z3.O5Z56VT6;
import p760z3.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 i2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001jB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000e\u0010\u0006J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0013\u0010\u0006J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0006J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0006J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\"H\u0016¢\u0006\u0004\b&\u0010$J\u000f\u0010'\u001a\u00020\u0007H\u0014¢\u0006\u0004\b'\u0010\u0006R\u0016\u0010*\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u0010-R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010H\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR(\u0010Q\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bJ\u0010K\u0012\u0004\bP\u0010\u0006\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u0016\u0010U\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010TR\u001b\u0010Z\u001a\u00020\u00038TX\u0094\u0084\u0002¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0018\u0010^\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010b\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010f\u001a\u00020c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010h\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bg\u0010\f¨\u0006k"}, d2 = {"Lcom/paytm/android/receivemoney/fragment/W7Cnq5;", "Lcom/paytm/android/pd/tomobile/fragments/RFQ3AA8;", "LF4/AAnYcst;", "Lcom/paytm/android/receivemoney/viewmodel/VPDReceiveMoney;", "LB4/AAnYcst;", "<init>", "()V", "", "k5jtefQd", "aDAs2Wj", "", "y2LsG", "()I", "wfoNLtWI", "inject", "Landroid/view/View;", SFConstants.VIEW, "initView", "(Landroid/view/View;)V", "oBgel", "onDestroy", "k1LND7E1", "state", "dtqdTx", "(LF4/AAnYcst;)V", "Lnet/one97/storefront/client/SFDataObserver;", "getDataObserver", "()Lnet/one97/storefront/client/SFDataObserver;", "Lnet/one97/storefront/client/SFRVHybridAdapter;", "getVerticalAdapter", "()Lnet/one97/storefront/client/SFRVHybridAdapter;", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "", "onBackPressSFSupported", "()Z", "isCurvyV3DesignEnabled", "isDarkModeSupported", "oXxpXY", "fdmP9GD", "Landroidx/recyclerview/widget/RecyclerView;", "rvWidgets", "Landroid/widget/ImageView;", "vskcqLTQ", "Landroid/widget/ImageView;", "backButton", "pz7TsV", "menuIcon", "Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "dNE3s", "Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "getUtility", "()Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "setUtility", "(Lcom/paytm/android/pd/common/manager/utility/MY3jR;)V", "utility", "LH3/MY3jR;", "i2VlO", "LH3/MY3jR;", "getConfigStore", "()LH3/MY3jR;", "setConfigStore", "(LH3/MY3jR;)V", "configStore", "LK3/MY3jR;", "zigsCJW", "LK3/MY3jR;", "getPrefs", "()LK3/MY3jR;", "setPrefs", "(LK3/MY3jR;)V", "prefs", "Lkotlinx/coroutines/UjGBKKw;", "ca3iT", "Lkotlinx/coroutines/UjGBKKw;", "bPMWP", "()Lkotlinx/coroutines/UjGBKKw;", "setIoDispatcher", "(Lkotlinx/coroutines/UjGBKKw;)V", "getIoDispatcher$annotations", "ioDispatcher", "LB4/MY3jR;", "bBHqyf", "LB4/MY3jR;", "receiveMoneyAdapter", "xnFvJEz", "Landroidx/lifecycle/D4KLUvX;", "rVUZ0kT", "()Lcom/paytm/android/receivemoney/viewmodel/VPDReceiveMoney;", "viewModel", "LNc/VI3TfJlk;", "cOkM2", "LNc/VI3TfJlk;", "paytmNudge", "Lcom/paytm/android/receivemoney/MY3jR;", "sRtu3PUY", "Lcom/paytm/android/receivemoney/MY3jR;", "receiveMoneyManager", "Landroidx/constraintlayout/widget/ConstraintLayout;", "ytgMq", "Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "getLayoutId", "layoutId", "lw3QOa", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class W7Cnq5 extends com.paytm.android.pd.tomobile.fragments.RFQ3AA8<F4.AAnYcst, VPDReceiveMoney> implements B4.AAnYcst {
    public static final int qLTwSRg = 8;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public B4.MY3jR receiveMoneyAdapter;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public VI3TfJlk paytmNudge;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public UjGBKKw ioDispatcher;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public com.paytm.android.pd.common.manager.utility.MY3jR utility;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public RecyclerView rvWidgets;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public H3.MY3jR configStore;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public ImageView menuIcon;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public com.paytm.android.receivemoney.MY3jR receiveMoneyManager;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public ImageView backButton;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final D4KLUvX viewModel = new D4KLUvX(Reflection.getOrCreateKotlinClass(VPDReceiveMoney.class), new Function0() { // from class: com.paytm.android.receivemoney.fragment.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return W7Cnq5.iQdQxA(this.njNibPNp);
        }
    }, new Function0() { // from class: com.paytm.android.receivemoney.fragment.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return W7Cnq5.ii763sXT(this.njNibPNp);
        }
    }, null, 8, null);

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public ConstraintLayout container;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public K3.MY3jR prefs;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SFDataObserver {
        public AAnYcst() {
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationSuccess(RequestType requestType, SanitizedResponseModel data) {
            Object objM429constructorimpl;
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            ArrayList arrayList = new ArrayList();
            com.paytm.android.receivemoney.MY3jR mY3jR = null;
            try {
                Result.Companion companion = Result.INSTANCE;
                for (View view : data.getRvWidgets()) {
                    if (Intrinsics.areEqual(view.getType(), "custom") && !O5Z56VT6.eszJ2B0a(view)) {
                        Properties properties = view.getProperties();
                        String customType = properties != null ? properties.getCustomType() : null;
                        if (Intrinsics.areEqual(customType, "user_profile_details")) {
                            arrayList.add(view);
                        } else if (Intrinsics.areEqual(customType, "user_qr_details")) {
                            arrayList.add(view);
                        }
                    }
                }
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Result.m432exceptionOrNullimpl(objM429constructorimpl);
            com.paytm.android.receivemoney.MY3jR mY3jR2 = W7Cnq5.this.receiveMoneyManager;
            if (mY3jR2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("receiveMoneyManager");
            } else {
                mY3jR = mY3jR2;
            }
            mY3jR.ivfTYNl(arrayList);
            VPDReceiveMoney vPDReceiveMoneyWPmIc = W7Cnq5.this.wPmIc();
            FragmentActivity activity = W7Cnq5.this.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            vPDReceiveMoneyWPmIc.aJzbOa5L(activity, data);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends RecyclerView.AXWzg4r {
        public LNd998w() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i10);
            VI3TfJlk vI3TfJlk = W7Cnq5.this.paytmNudge;
            if (vI3TfJlk != null) {
                VI3TfJlk.uYRSwDm(vI3TfJlk, false, 1, null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ boolean $show;
            int label;
            final /* synthetic */ W7Cnq5 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(W7Cnq5 w7Cnq5, boolean z10, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = w7Cnq5;
                this.$show = z10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$show, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                W7Cnq5 w7Cnq5 = this.this$0;
                boolean z10 = this.$show;
                try {
                    ImageView imageView = w7Cnq5.menuIcon;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("menuIcon");
                        imageView = null;
                    }
                    imageView.setVisibility(z10 ? 0 : 8);
                    Unit unit = Unit.INSTANCE;
                } catch (Exception e10) {
                    e10.getMessage();
                }
                return Unit.INSTANCE;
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
            return W7Cnq5.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zUTIfLNK0 = W7Cnq5.this.lF33E().uTIfLNK0("showReceiveMoney3Dots");
                MNBnd mNBndELbhX59K = Q5YIo.eLbhX59K();
                MY3jR mY3jR = new MY3jR(W7Cnq5.this, zUTIfLNK0, null);
                this.label = 1;
                if (kotlinx.coroutines.HicDZW.dUI84(mNBndELbhX59K, mY3jR, this) == coroutine_suspended) {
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
    public /* synthetic */ class RFQ3AA8 extends FunctionReferenceImpl implements Function0 {
        public RFQ3AA8(Object obj) {
            super(0, obj, W7Cnq5.class, "scrollToBottom", "scrollToBottom()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m346invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m346invoke() {
            ((W7Cnq5) this.receiver).aDAs2Wj();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ W7Cnq5 this$0;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst implements kotlinx.coroutines.flow.HicDZW {
                public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

                /* JADX INFO: renamed from: com.paytm.android.receivemoney.fragment.W7Cnq5$XbU7b$MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1161MY3jR implements kotlinx.coroutines.flow.JQAVH {
                    public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

                    /* JADX INFO: renamed from: com.paytm.android.receivemoney.fragment.W7Cnq5$XbU7b$MY3jR$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
                    public static final class C1162MY3jR extends ContinuationImpl {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public C1162MY3jR(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return C1161MY3jR.this.emit(null, this);
                        }
                    }

                    public C1161MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                        this.njNibPNp = jqavh;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.JQAVH
                    public final Object emit(Object obj, Continuation continuation) {
                        C1162MY3jR c1162MY3jR;
                        if (continuation instanceof C1162MY3jR) {
                            c1162MY3jR = (C1162MY3jR) continuation;
                            int i10 = c1162MY3jR.label;
                            if ((i10 & Integer.MIN_VALUE) != 0) {
                                c1162MY3jR.label = i10 - Integer.MIN_VALUE;
                            } else {
                                c1162MY3jR = new C1162MY3jR(continuation);
                            }
                        } else {
                            c1162MY3jR = new C1162MY3jR(continuation);
                        }
                        Object obj2 = c1162MY3jR.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i11 = c1162MY3jR.label;
                        if (i11 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                            Object[] array = ((D4.XbU7b) obj).osx7Pl0E().toArray(new String[0]);
                            c1162MY3jR.label = 1;
                            if (jqavh.emit(array, c1162MY3jR) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                        }
                        return Unit.INSTANCE;
                    }
                }

                public AAnYcst(kotlinx.coroutines.flow.HicDZW hicDZW) {
                    this.njNibPNp = hicDZW;
                }

                @Override // kotlinx.coroutines.flow.HicDZW
                public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
                    Object objCollect = this.njNibPNp.collect(new C1161MY3jR(jqavh), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.paytm.android.receivemoney.fragment.W7Cnq5$XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1163MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ W7Cnq5 njNibPNp;

                public C1163MY3jR(W7Cnq5 w7Cnq5) {
                    this.njNibPNp = w7Cnq5;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(String[] strArr, Continuation continuation) {
                    ArrayList arrayList = new ArrayList();
                    for (String str : strArr) {
                        if (str.length() > 0) {
                            arrayList.add(str);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(Boxing.boxInt(Color.parseColor((String) it2.next())));
                    }
                    int[] intArray = CollectionsKt.toIntArray(arrayList2);
                    ConstraintLayout constraintLayout = null;
                    if (intArray.length == 1) {
                        ConstraintLayout constraintLayout2 = this.njNibPNp.container;
                        if (constraintLayout2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("container");
                        } else {
                            constraintLayout = constraintLayout2;
                        }
                        constraintLayout.setBackgroundColor(ArraysKt.first(intArray));
                    } else if (intArray.length >= 2) {
                        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, intArray);
                        ConstraintLayout constraintLayout3 = this.njNibPNp.container;
                        if (constraintLayout3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("container");
                        } else {
                            constraintLayout = constraintLayout3;
                        }
                        constraintLayout.setBackground(gradientDrawable);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(W7Cnq5 w7Cnq5, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = w7Cnq5;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.HicDZW hicDZWRJCQt16 = Lx1jI.rJCQt16(new AAnYcst(this.this$0.wPmIc().getQrDataStateFlow()));
                    C1163MY3jR c1163MY3jR = new C1163MY3jR(this.this$0);
                    this.label = 1;
                    if (hicDZWRJCQt16.collect(c1163MY3jR, this) == coroutine_suspended) {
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
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return W7Cnq5.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                W7Cnq5 w7Cnq5 = W7Cnq5.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(w7Cnq5, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(w7Cnq5, aAnYcst, mY3jR, this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void aDAs2Wj() {
        final int iY2LsG = y2LsG();
        if (iY2LsG >= 0) {
            RecyclerView recyclerView = this.rvWidgets;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvWidgets");
                recyclerView = null;
            }
            recyclerView.postDelayed(new Runnable() { // from class: com.paytm.android.receivemoney.fragment.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    W7Cnq5.zHXKq7(this.njNibPNp, iY2LsG);
                }
            }, 150L);
        }
    }

    public static final PNhZ1c iQdQxA(W7Cnq5 w7Cnq5) {
        return w7Cnq5.requireActivity().getViewModelStore();
    }

    public static final KpPYc30.RFQ3AA8 ii763sXT(W7Cnq5 w7Cnq5) {
        return w7Cnq5.dxmdhl6();
    }

    public static final void l67YuttP(W7Cnq5 w7Cnq5, android.view.View view) {
        w7Cnq5.wPmIc().xaBTL6e();
        w7Cnq5.showMenuItems(MapsKt.hashMapOf(TuplesKt.to(SFConstants.SF_BASE_VC_TAG, "receive_money_action_sheet_tag")));
    }

    public static final HTDmd oTNo2(android.view.View view, HTDmd insets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(insets, "insets");
        int iAXYSYCVY = HTDmd.VI3TfJlk.aXYSYCVY() | HTDmd.VI3TfJlk.oZ7qYn();
        view.setPadding(view.getPaddingLeft(), insets.osx7Pl0E(iAXYSYCVY).aXYSYCVY, view.getPaddingRight(), insets.osx7Pl0E(iAXYSYCVY).zDWsfFRp);
        return insets;
    }

    public static final void verQq(W7Cnq5 w7Cnq5, android.view.View view) {
        w7Cnq5.wPmIc().kHUok5hr();
        FragmentActivity activity = w7Cnq5.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void zHXKq7(W7Cnq5 w7Cnq5, int i10) {
        android.view.View itemView;
        RecyclerView recyclerView = w7Cnq5.rvWidgets;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvWidgets");
            recyclerView = null;
        }
        RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i10);
        if (gMtmhHQFindViewHolderForAdapterPosition == null || (itemView = gMtmhHQFindViewHolderForAdapterPosition.itemView) == null) {
            RecyclerView recyclerView3 = w7Cnq5.rvWidgets;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvWidgets");
            } else {
                recyclerView2 = recyclerView3;
            }
            recyclerView2.smoothScrollToPosition(i10);
            return;
        }
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        int[] iArr = new int[2];
        itemView.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        RecyclerView recyclerView4 = w7Cnq5.rvWidgets;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvWidgets");
            recyclerView4 = null;
        }
        recyclerView4.getLocationInWindow(iArr2);
        int height = (iArr[1] + itemView.getHeight()) - iArr2[1];
        RecyclerView recyclerView5 = w7Cnq5.rvWidgets;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvWidgets");
            recyclerView5 = null;
        }
        int height2 = recyclerView5.getHeight();
        RecyclerView recyclerView6 = w7Cnq5.rvWidgets;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvWidgets");
            recyclerView6 = null;
        }
        int paddingBottom = height - (height2 - recyclerView6.getPaddingBottom());
        if (paddingBottom > 0) {
            RecyclerView recyclerView7 = w7Cnq5.rvWidgets;
            if (recyclerView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvWidgets");
            } else {
                recyclerView2 = recyclerView7;
            }
            recyclerView2.smoothScrollBy(0, paddingBottom);
        }
    }

    public final UjGBKKw bPMWP() {
        UjGBKKw ujGBKKw = this.ioDispatcher;
        if (ujGBKKw != null) {
            return ujGBKKw;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ioDispatcher");
        return null;
    }

    public void dtqdTx(F4.AAnYcst state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public SFDataObserver getDataObserver() {
        return new AAnYcst();
    }

    @Override // com.paytm.android.pd.tomobile.fragments.RFQ3AA8
    public int getLayoutId() {
        return VVpVRy.mte_fragment_receive_money;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public RecyclerView getRecyclerView() {
        RecyclerView recyclerView = this.rvWidgets;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rvWidgets");
        return null;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public SFRVHybridAdapter getVerticalAdapter() {
        B4.MY3jR mY3jR = this.receiveMoneyAdapter;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("receiveMoneyAdapter");
        return null;
    }

    @Override // com.paytm.android.pd.tomobile.fragments.RFQ3AA8
    public void initView(android.view.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(Bv3FS.container_receive_money);
        this.container = constraintLayout;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            constraintLayout = null;
        }
        B7egvu.oG3PNj(constraintLayout, new RNKsLmd() { // from class: com.paytm.android.receivemoney.fragment.RFQ3AA8
            @Override // androidx.core.view.RNKsLmd
            public final HTDmd onApplyWindowInsets(android.view.View view2, HTDmd hTDmd) {
                return W7Cnq5.oTNo2(view2, hTDmd);
            }
        });
        O3.RFQ3AA8 rfq3aa8LF33E = lF33E();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.receiveMoneyManager = rfq3aa8LF33E.eImdmIyv(fragmentActivityRequireActivity);
        this.rvWidgets = (RecyclerView) view.findViewById(Bv3FS.rv_widgets);
        this.backButton = (ImageView) view.findViewById(Bv3FS.back);
        this.menuIcon = (ImageView) view.findViewById(Bv3FS.menu);
        ImageView imageView = this.backButton;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backButton");
            imageView = null;
        }
        imageView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.paytm.android.receivemoney.fragment.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view2) {
                W7Cnq5.verQq(this.njNibPNp, view2);
            }
        });
        ImageView imageView2 = this.menuIcon;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menuIcon");
            imageView2 = null;
        }
        imageView2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.paytm.android.receivemoney.fragment.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view2) {
                W7Cnq5.l67YuttP(this.njNibPNp, view2);
            }
        });
        k5jtefQd();
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing() && isAdded()) {
            lF33E().sVizei(activity);
        }
        RecyclerView recyclerView = this.rvWidgets;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvWidgets");
            recyclerView = null;
        }
        recyclerView.addOnScrollListener(new LNd998w());
        try {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), bPMWP(), null, new N1vNRFSd(null), 2, null);
        } catch (Exception e10) {
            e10.getMessage();
        }
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new XbU7b(null), 3, null);
    }

    @Override // com.paytm.android.pd.tomobile.fragments.RFQ3AA8
    public void inject() {
        p760z3.RFQ3AA8.eszJ2B0a().rJCQt16(this);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isCurvyV3DesignEnabled() {
        return true;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isDarkModeSupported() {
        return true;
    }

    @Override // com.paytm.android.pd.tomobile.fragments.RFQ3AA8
    public void k1LND7E1() {
        wfoNLtWI();
    }

    public final void k5jtefQd() {
        O3.RFQ3AA8 rfq3aa8LF33E = lF33E();
        com.paytm.android.receivemoney.MY3jR mY3jR = this.receiveMoneyManager;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("receiveMoneyManager");
            mY3jR = null;
        }
        this.receiveMoneyAdapter = new B4.MY3jR(rfq3aa8LF33E, this, mY3jR, new RFQ3AA8(this));
        RecyclerView recyclerView = this.rvWidgets;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvWidgets");
            recyclerView = null;
        }
        recyclerView.setHasFixedSize(true);
        RecyclerView recyclerView2 = this.rvWidgets;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvWidgets");
            recyclerView2 = null;
        }
        recyclerView2.setClipChildren(false);
        RecyclerView recyclerView3 = this.rvWidgets;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvWidgets");
            recyclerView3 = null;
        }
        recyclerView3.setItemAnimator(null);
    }

    @Override // com.paytm.android.pd.tomobile.fragments.RFQ3AA8
    public void oBgel() {
        com.paytm.android.receivemoney.MY3jR mY3jR = this.receiveMoneyManager;
        if (mY3jR != null) {
            if (mY3jR == null) {
                Intrinsics.throwUninitializedPropertyAccessException("receiveMoneyManager");
                mY3jR = null;
            }
            mY3jR.zDWsfFRp(true);
        }
    }

    @Override // com.paytm.android.pd.tomobile.fragments.RFQ3AA8
    public void oXxpXY() {
        wPmIc().uGNMI();
        com.paytm.android.receivemoney.MY3jR mY3jR = this.receiveMoneyManager;
        if (mY3jR != null) {
            if (mY3jR == null) {
                Intrinsics.throwUninitializedPropertyAccessException("receiveMoneyManager");
                mY3jR = null;
            }
            mY3jR.zDWsfFRp(false);
        }
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean onBackPressSFSupported() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        FragmentActivity activity = getActivity();
        if (activity == null || !activity.isFinishing()) {
            return;
        }
        lF33E().yRhi0ouT();
    }

    @Override // com.paytm.android.pd.tomobile.fragments.RFQ3AA8
    /* JADX INFO: renamed from: rVUZ0kT, reason: merged with bridge method [inline-methods] */
    public VPDReceiveMoney wPmIc() {
        return (VPDReceiveMoney) this.viewModel.getValue();
    }

    public final void wfoNLtWI() {
        int i10;
        int dimensionPixelSize;
        Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
        boolean zBooleanValue = boolAkPTh9t.booleanValue();
        android.view.View view = getView();
        ImageView imageView = view != null ? (ImageView) view.findViewById(Bv3FS.icLogo) : null;
        ViewGroup.LayoutParams layoutParams = imageView != null ? imageView.getLayoutParams() : null;
        if (zBooleanValue) {
            i10 = p760z3.Lx1jI.ic_paytm_inverse;
            dimensionPixelSize = getResources().getDimensionPixelSize(p760z3.JQAVH.dimen_18dp);
        } else {
            i10 = p760z3.Lx1jI.ic_paytm;
            dimensionPixelSize = getResources().getDimensionPixelSize(p760z3.JQAVH.dimen_22dp);
        }
        if (layoutParams != null) {
            layoutParams.height = dimensionPixelSize;
        }
        if (layoutParams != null) {
            layoutParams.width = -2;
        }
        if (imageView != null) {
            imageView.setLayoutParams(layoutParams);
        }
        if (imageView != null) {
            imageView.setImageResource(i10);
        }
    }

    public final int y2LsG() {
        B4.MY3jR mY3jR = this.receiveMoneyAdapter;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("receiveMoneyAdapter");
            mY3jR = null;
        }
        int itemCount = mY3jR.getItemCount();
        for (int i10 = 0; i10 < itemCount; i10++) {
            B4.MY3jR mY3jR2 = this.receiveMoneyAdapter;
            if (mY3jR2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("receiveMoneyAdapter");
                mY3jR2 = null;
            }
            if (mY3jR2.sMxPLer(i10) instanceof D4.GU39Hcg) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.paytm.android.pd.tomobile.fragments.RFQ3AA8
    public /* bridge */ /* synthetic */ void zECWbFJ(B3.MY3jR mY3jR) {
        android.support.v4.media.MY3jR.eszJ2B0a(mY3jR);
        dtqdTx(null);
    }
}
