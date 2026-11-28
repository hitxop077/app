package net.one97.paytm.homepage.repository;

import android.content.Context;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytm.sprint.sdk.SprintConfig;
import java.util.HashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.VX4rr;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.homepage.helper.H8UuVVi;
import net.one97.paytm.homepage.helper.Jg4Z0Io9;
import net.one97.paytm.homepage.utils.GU39Hcg;
import net.one97.paytm.homepage.utils.Lx1jI;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.SFLifeCycleDataModel;
import net.one97.storefront.client.internal.SFContainerImpl;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.SmartArrayList;
import net.one97.storefront.view.viewmodel.HomeResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class LNd998w {
    public final SFContainer aXYSYCVY;
    public final QLaNltKD eLbhX59K;
    public final Context eszJ2B0a;
    public int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<HomeResponse, Unit> $funcToCall;
        final /* synthetic */ Ref.BooleanRef $prewarmResponseReceived;
        final /* synthetic */ Ref.ObjectRef<HomeResponse> $response;
        int label;
        final /* synthetic */ LNd998w this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Ref.BooleanRef booleanRef, LNd998w lNd998w, Ref.ObjectRef<HomeResponse> objectRef, Function1<? super HomeResponse, Unit> function1, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$prewarmResponseReceived = booleanRef;
            this.this$0 = lNd998w;
            this.$response = objectRef;
            this.$funcToCall = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$prewarmResponseReceived, this.this$0, this.$response, this.$funcToCall, continuation);
        }

        /* JADX WARN: Type inference failed for: r6v8, types: [T, net.one97.storefront.view.viewmodel.HomeResponse] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (VX4rr.aXYSYCVY(SprintConfig.DEFAULT_CACHE_TIMEOUT, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!this.$prewarmResponseReceived.element) {
                Lx1jI.ivfTYNl.ivfTYNl("fetching prewarmed data after threshold waiting... ", true);
                Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
                jg4Z0Io9.sgXstV(this.this$0).ydGaB1bU(null, false);
                this.$response.element = jg4Z0Io9.sgXstV(this.this$0).uYRSwDm(this.this$0.eszJ2B0a, this.this$0.zPJpxWz());
                this.$funcToCall.invoke(this.$response.element);
                p740yc.RFQ3AA8.aXYSYCVY().jAM6dcNA();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public LNd998w(Context context, SFContainer sfService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sfService, "sfService");
        this.eszJ2B0a = context;
        this.aXYSYCVY = sfService;
        this.eLbhX59K = YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(Q5YIo.eszJ2B0a()));
    }

    public static final void uTIfLNK0(Ref.BooleanRef booleanRef, LNd998w lNd998w, final Function1 function1, final HomeResponse homeResponse) {
        Lx1jI.MY3jR mY3jR = Lx1jI.ivfTYNl;
        mY3jR.ivfTYNl("prewarmed data received after waiting... ", true);
        mY3jR.ivfTYNl("rendering with prewarmed data", true);
        booleanRef.element = true;
        Jg4Z0Io9.eszJ2B0a.sgXstV(lNd998w).ydGaB1bU(null, false);
        GU39Hcg.aXYSYCVY(new Runnable() { // from class: net.one97.paytm.homepage.repository.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                LNd998w.uYRSwDm(function1, homeResponse);
            }
        }, true);
    }

    public static final void uYRSwDm(Function1 function1, HomeResponse homeResponse) {
        function1.invoke(homeResponse);
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [T, net.one97.storefront.view.viewmodel.HomeResponse] */
    public static final void yxejkub(Ref.ObjectRef objectRef, LNd998w lNd998w, Function1 function1) {
        Lx1jI.MY3jR mY3jR = Lx1jI.ivfTYNl;
        mY3jR.ivfTYNl("pre-warm data not found, calling cache data ", true);
        objectRef.element = Jg4Z0Io9.eszJ2B0a.sgXstV(lNd998w).uYRSwDm(lNd998w.eszJ2B0a, lNd998w.aXYSYCVY);
        mY3jR.ivfTYNl("Updating data on cache data basis ", true);
        function1.invoke(objectRef.element);
    }

    public final int dUI84() {
        return this.zDWsfFRp;
    }

    public final void ivfTYNl(SFDataObserver sfDataObserver, boolean z10) {
        Intrinsics.checkNotNullParameter(sfDataObserver, "sfDataObserver");
        this.aXYSYCVY.deAttachObserver(sfDataObserver, z10);
    }

    public final void jAM6dcNA(SFLifeCycleDataModel sfLifeCycleDataModel) {
        Intrinsics.checkNotNullParameter(sfLifeCycleDataModel, "sfLifeCycleDataModel");
        this.aXYSYCVY.setLifecycleComponents(sfLifeCycleDataModel);
    }

    public final void mTWLV(SFDataObserver sfDataObserver) {
        Intrinsics.checkNotNullParameter(sfDataObserver, "sfDataObserver");
        this.aXYSYCVY.attachObserver(sfDataObserver, false);
    }

    public void oZ7qYn() {
        SFContainer sFContainer = this.aXYSYCVY;
        HashMap map = new HashMap();
        int i10 = this.zDWsfFRp;
        if (i10 == 0 || i10 == -1) {
            map.put("Accept-Encoding", "br,gzip");
            map.put(CJRNetworkConstants.ENABLE_BOTF_KEY, "true");
        }
        SFContainer.DefaultImpls.getStoreFrontReponse$default(sFContainer, map, null, 2, null);
        Jg4Z0Io9.eszJ2B0a.fIz14cTt(this).gA0EO();
    }

    public final void osx7Pl0E(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LogUtils.d("SFHomeFragment2", "checking for refresh at " + this.zDWsfFRp);
        SFUtils sFUtils = SFUtils.INSTANCE;
        List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{tag, SFContainerImpl.REFRESH_TAG});
        SanitizedResponseModel previousSanitizeModel = this.aXYSYCVY.getPreviousSanitizeModel();
        if (sFUtils.isStorefrontRefreshNeeded(listListOf, previousSanitizeModel != null ? previousSanitizeModel.getRvWidgets() : null)) {
            LogUtils.d("SFHomeFragment2", "going to call refresh for " + this.zDWsfFRp);
            SFContainer.DefaultImpls.refreshStorefront$default(this.aXYSYCVY, new HashMap(), tag, null, null, 12, null);
            return;
        }
        int i10 = this.zDWsfFRp;
        SanitizedResponseModel previousSanitizeModel2 = this.aXYSYCVY.getPreviousSanitizeModel();
        List<View> rvWidgets = previousSanitizeModel2 != null ? previousSanitizeModel2.getRvWidgets() : null;
        SmartArrayList smartArrayList = rvWidgets instanceof SmartArrayList ? (SmartArrayList) rvWidgets : null;
        LogUtils.d("SFHomeFragment2", "refresh not needed at fragment " + i10 + " ,taglist = " + (smartArrayList != null ? smartArrayList.getRefreshTags() : null));
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, net.one97.storefront.view.viewmodel.HomeResponse] */
    public void q1ORKN(boolean z10, final Function1 funcToCall) {
        Intrinsics.checkNotNullParameter(funcToCall, "funcToCall");
        Lx1jI.MY3jR mY3jR = Lx1jI.ivfTYNl;
        mY3jR.ivfTYNl("Trying to get data from Cache on ", true);
        mY3jR.ivfTYNl("Checking pre-warm data ", true);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
        objectRef.element = jg4Z0Io9.sgXstV(this).sMxPLer(this.zDWsfFRp);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (objectRef.element != 0) {
            mY3jR.ivfTYNl("pre-warm data found", true);
            funcToCall.invoke(objectRef.element);
        } else {
            if (!z10) {
                GU39Hcg.aXYSYCVY(new Runnable() { // from class: net.one97.paytm.homepage.repository.AAnYcst
                    @Override // java.lang.Runnable
                    public final void run() {
                        LNd998w.yxejkub(objectRef, this, funcToCall);
                    }
                }, true);
                return;
            }
            mY3jR.ivfTYNl("prewarmingInProgress but preheat data is not available, waiting for prewarmed data... ", true);
            jg4Z0Io9.sgXstV(this).ydGaB1bU(new H8UuVVi() { // from class: net.one97.paytm.homepage.repository.MY3jR
                @Override // net.one97.paytm.homepage.helper.H8UuVVi
                public final void eszJ2B0a(HomeResponse homeResponse) {
                    LNd998w.uTIfLNK0(booleanRef, this, funcToCall, homeResponse);
                }
            }, true);
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eLbhX59K, null, null, new MY3jR(booleanRef, this, objectRef, funcToCall, null), 3, null);
        }
    }

    public final void qLLw0g(HomeResponse homeResponse) {
        SFContainer.DefaultImpls.getSanitizedResponse$default(this.aXYSYCVY, homeResponse, true, false, null, 8, null);
    }

    public final void rJCQt16(int i10) {
        this.zDWsfFRp = i10;
    }

    public final HomeResponse rjljd6i() {
        return this.aXYSYCVY.getPreviousHomeResponse();
    }

    public final SFContainer zPJpxWz() {
        return this.aXYSYCVY;
    }
}
