package net.one97.paytm.vipcashback.helper;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.VaiTyLF;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Function;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.vipcashback.CashbackAdsScratchCardStatus;
import net.one97.paytm.common.entity.vipcashback.CashbackPreferenceUtility;
import net.one97.paytm.common.entity.vipcashback.PostTxnScratchCardWrapper;
import net.one97.paytm.common.entity.vipcashback.ScratchCard;
import net.one97.paytm.common.entity.vipcashback.ScratchCardData;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.CashbackOfferViewModel;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.DealOfferViewModel;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.SFVerticalDataModel;
import net.one97.storefront.modal.SFVerticalErrorModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class H8UuVVi {
    public PostTxnCashbackViewModel dUI84;
    public AppCompatActivity ivfTYNl;
    public p411nc.LNd998w oZ7qYn;
    public String osx7Pl0E;
    public boolean rjljd6i;
    public final /* synthetic */ JourneyWidgetImpl eszJ2B0a = new JourneyWidgetImpl();
    public final /* synthetic */ net.one97.paytm.vipcashback.helper.MY3jR aXYSYCVY = new net.one97.paytm.vipcashback.helper.MY3jR();
    public final /* synthetic */ CuakH3s9 eLbhX59K = new CuakH3s9();
    public final String zDWsfFRp = H8UuVVi.class.getSimpleName();
    public final String zPJpxWz = "scratch_card_count";
    public final String qLLw0g = "has_next";
    public String q1ORKN = "bulk_offer_flow";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends com.paytm.eventflux.sdk.GU39Hcg {
        public final String eszJ2B0a;

        public AAnYcst(String scratchcardSize) {
            Intrinsics.checkNotNullParameter(scratchcardSize, "scratchcardSize");
            this.eszJ2B0a = scratchcardSize;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "ScratchcardPair(scratchcardSize=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ IVerticalCallbackListener<List<Item>> $iVerticalCallbackListener;
        final /* synthetic */ SFVerticalDataModel $sfVerticalDataModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(SFVerticalDataModel sFVerticalDataModel, IVerticalCallbackListener<List<Item>> iVerticalCallbackListener, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$sfVerticalDataModel = sFVerticalDataModel;
            this.$iVerticalCallbackListener = iVerticalCallbackListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$sfVerticalDataModel, this.$iVerticalCallbackListener, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                GU39Hcg gU39Hcg = new GU39Hcg(this.$sfVerticalDataModel, this.$iVerticalCallbackListener);
                this.label = 1;
                if (gU39Hcg.osx7Pl0E(this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends com.paytm.eventflux.sdk.GU39Hcg {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final String eszJ2B0a;
        public final String zDWsfFRp;

        public MY3jR(String str, int i10, int i11, String str2) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
            this.zDWsfFRp = str2;
        }

        public final int aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final String eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.aXYSYCVY == mY3jR.aXYSYCVY && this.eLbhX59K == mY3jR.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K)) * 31;
            String str2 = this.zDWsfFRp;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "ActiveOffersWidget(activeOffersTitle=" + this.eszJ2B0a + ", inProgressCount=" + this.aXYSYCVY + ", totalCount=" + this.eLbhX59K + ", nextMessage=" + this.zDWsfFRp + ")";
        }

        public final int zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ IVerticalCallbackListener<List<Item>> $iVerticalCallbackListener;
        final /* synthetic */ SFVerticalDataModel $sfVerticalDataModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(SFVerticalDataModel sFVerticalDataModel, IVerticalCallbackListener<List<Item>> iVerticalCallbackListener, Context context, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$sfVerticalDataModel = sFVerticalDataModel;
            this.$iVerticalCallbackListener = iVerticalCallbackListener;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return H8UuVVi.this.new N1vNRFSd(this.$sfVerticalDataModel, this.$iVerticalCallbackListener, this.$context, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
        
            if (r6.oZ7qYn(r5) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
        
            if (r6.wtGiK9b(r1, r3, r4, r5) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L17:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L4b
            L1b:
                kotlin.ResultKt.throwOnFailure(r6)
                net.one97.paytm.vipcashback.helper.H8UuVVi r6 = net.one97.paytm.vipcashback.helper.H8UuVVi.this
                net.one97.storefront.modal.SFVerticalDataModel r1 = r5.$sfVerticalDataModel
                boolean r6 = r6.nyeBEo(r1)
                if (r6 == 0) goto L3a
                net.one97.paytm.vipcashback.helper.RFQ3AA8 r6 = new net.one97.paytm.vipcashback.helper.RFQ3AA8
                net.one97.storefront.modal.SFVerticalDataModel r1 = r5.$sfVerticalDataModel
                net.one97.storefront.listeners.IVerticalCallbackListener<java.util.List<net.one97.storefront.modal.sfcommon.Item>> r2 = r5.$iVerticalCallbackListener
                r6.<init>(r1, r2)
                r5.label = r3
                java.lang.Object r6 = r6.oZ7qYn(r5)
                if (r6 != r0) goto L4b
                goto L4a
            L3a:
                net.one97.paytm.vipcashback.helper.H8UuVVi r6 = net.one97.paytm.vipcashback.helper.H8UuVVi.this
                net.one97.storefront.listeners.IVerticalCallbackListener<java.util.List<net.one97.storefront.modal.sfcommon.Item>> r1 = r5.$iVerticalCallbackListener
                android.content.Context r3 = r5.$context
                net.one97.storefront.modal.SFVerticalDataModel r4 = r5.$sfVerticalDataModel
                r5.label = r2
                java.lang.Object r6 = r6.wtGiK9b(r1, r3, r4, r5)
                if (r6 != r0) goto L4b
            L4a:
                return r0
            L4b:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.vipcashback.helper.H8UuVVi.N1vNRFSd.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $activityContext;
        final /* synthetic */ IVerticalCallbackListener<List<Item>> $iVerticalCallbackListener;
        final /* synthetic */ View $view;
        final /* synthetic */ String $viewTag;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, View view, IVerticalCallbackListener<List<Item>> iVerticalCallbackListener, Context context, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$viewTag = str;
            this.$view = view;
            this.$iVerticalCallbackListener = iVerticalCallbackListener;
            this.$activityContext = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return H8UuVVi.this.new RFQ3AA8(this.$viewTag, this.$view, this.$iVerticalCallbackListener, this.$activityContext, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                H8UuVVi h8UuVVi = H8UuVVi.this;
                String str = this.$viewTag;
                View view = this.$view;
                IVerticalCallbackListener<List<Item>> iVerticalCallbackListener = this.$iVerticalCallbackListener;
                Context context = this.$activityContext;
                this.label = 1;
                if (h8UuVVi.jAM6dcNA(str, view, iVerticalCallbackListener, context, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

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

        public W7Cnq5(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, unxpZGuGQEiNMG.ivFNlcWbjj);
            this.njNibPNp = function1;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ IVerticalCallbackListener<List<Item>> $iVerticalCallbackListener;
        final /* synthetic */ SFVerticalDataModel $sfVerticalDataModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(IVerticalCallbackListener<List<Item>> iVerticalCallbackListener, Context context, SFVerticalDataModel sFVerticalDataModel, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$iVerticalCallbackListener = iVerticalCallbackListener;
            this.$context = context;
            this.$sfVerticalDataModel = sFVerticalDataModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return H8UuVVi.this.new XbU7b(this.$iVerticalCallbackListener, this.$context, this.$sfVerticalDataModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                H8UuVVi h8UuVVi = H8UuVVi.this;
                IVerticalCallbackListener<List<Item>> iVerticalCallbackListener = this.$iVerticalCallbackListener;
                Context context = this.$context;
                SFVerticalDataModel sFVerticalDataModel = this.$sfVerticalDataModel;
                this.label = 1;
                if (h8UuVVi.egsKh(iVerticalCallbackListener, context, sFVerticalDataModel, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void aNB31q(H8UuVVi h8UuVVi, ArrayList arrayList) {
        Window window;
        if (arrayList == null || arrayList.isEmpty()) {
            AppCompatActivity appCompatActivity = h8UuVVi.ivfTYNl;
            android.view.View decorView = null;
            C6.AAnYcst launchPref = appCompatActivity != null ? CashbackPreferenceUtility.INSTANCE.getLaunchPref(appCompatActivity) : null;
            if (!(launchPref != null ? launchPref.qLLw0g("ads_reserved_card_status", false, false) : false)) {
                p411nc.LNd998w lNd998w = h8UuVVi.oZ7qYn;
                if (lNd998w == null || !(lNd998w instanceof p411nc.HicDZW)) {
                    return;
                }
                Intrinsics.checkNotNull(lNd998w, "null cannot be cast to non-null type net.one97.paytm.cashback.posttxn.CashbackH5AnimationListner");
                ((p411nc.HicDZW) lNd998w).eszJ2B0a("Cashback", false);
                return;
            }
            ScratchCardData scratchCardData = new ScratchCardData();
            scratchCardData.isScratchCard = true;
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            scratchCardData.scratch_card_image = companion.akPTh9t(String.valueOf(Random.INSTANCE.nextInt()), companion.zlPyDfl());
            arrayList.add(scratchCardData);
            AppCompatActivity appCompatActivity2 = h8UuVVi.ivfTYNl;
            if (appCompatActivity2 != null && (window = appCompatActivity2.getWindow()) != null) {
                decorView = window.getDecorView();
            }
            Intrinsics.checkNotNull(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) decorView;
            AppCompatActivity appCompatActivity3 = h8UuVVi.ivfTYNl;
            if (appCompatActivity3 != null) {
                companion.pv6OM(appCompatActivity3, "animation_played", "/post-transaction_screen", "scratch_card_animation_played", CollectionsKt.arrayListOf("dummy_animation"));
            }
            AppCompatActivity appCompatActivity4 = h8UuVVi.ivfTYNl;
            Intrinsics.checkNotNull(appCompatActivity4);
            new EY5bX(viewGroup, appCompatActivity4, h8UuVVi.oZ7qYn).sgXstV(arrayList);
            AppCompatActivity appCompatActivity5 = h8UuVVi.ivfTYNl;
            if (appCompatActivity5 != null) {
                companion.pv6OM(appCompatActivity5, "scratch_card_animation", "/post-transaction_screen", "sc_dummy_animation", CollectionsKt.arrayListOf("ads_animation_played"));
            }
        }
    }

    public static final Unit bsO5Vo(Context context) {
        if (context != null) {
            CommonMethods.eszJ2B0a.pv6OM(context, "ads_api", "/home-page", "ads_api_triggered", CollectionsKt.arrayListOf("no_response"));
        }
        return Unit.INSTANCE;
    }

    public static final void eImdmIyv(IVerticalCallbackListener iVerticalCallbackListener, Item item, H8UuVVi h8UuVVi, Context context, net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa8) {
        String strAXYSYCVY = rfq3aa8 != null ? rfq3aa8.aXYSYCVY() : null;
        if (strAXYSYCVY == null || strAXYSYCVY.length() == 0) {
            iVerticalCallbackListener.onError(new SFVerticalErrorModel("No active offers available: campaign ID is null or empty", null, null, null, 14, null));
            return;
        }
        MY3jR mY3jRHtsFy = rfq3aa8 != null ? h8UuVVi.htsFy(rfq3aa8, context) : null;
        Map mapSgXstV = Tp.N1vNRFSd.eszJ2B0a.sgXstV();
        item.setmId((String) mapSgXstV.get("active_offer_item_id"));
        item.setmName(mY3jRHtsFy != null ? mY3jRHtsFy.eszJ2B0a() : null);
        item.setItemSubtitle(mY3jRHtsFy != null ? mY3jRHtsFy.eLbhX59K() : null);
        item.setmImageUrl((String) mapSgXstV.get("active_offer_back_arrow_url"));
        item.setmMinQuantity(mY3jRHtsFy != null ? mY3jRHtsFy.aXYSYCVY() : 0);
        item.setmMaxQuantity(mY3jRHtsFy != null ? mY3jRHtsFy.zDWsfFRp() : 0);
        item.setUrl("paytmmp://cash_wallet?featuretype=vip&screen=topoffer&campaignid=" + (rfq3aa8 != null ? rfq3aa8.aXYSYCVY() : null));
        item.getmImageUrl();
        item.getmId();
        item.getUrl();
        Unit unit = Unit.INSTANCE;
        iVerticalCallbackListener.onSuccess(CollectionsKt.arrayListOf(item));
    }

    public static final void fIz14cTt(H8UuVVi h8UuVVi, CJRCommonNetworkCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        AppCompatActivity appCompatActivity = h8UuVVi.ivfTYNl;
        if (appCompatActivity != null) {
            CommonMethods.eszJ2B0a.pwNLHN6(appCompatActivity, call, false);
        }
    }

    public static final Unit m7KrVcu(H8UuVVi h8UuVVi, boolean z10) {
        p411nc.LNd998w lNd998w = h8UuVVi.oZ7qYn;
        if (lNd998w != null && (lNd998w instanceof p411nc.HicDZW)) {
            Intrinsics.checkNotNull(lNd998w, "null cannot be cast to non-null type net.one97.paytm.cashback.posttxn.CashbackH5AnimationListner");
            ((p411nc.HicDZW) lNd998w).eszJ2B0a("Cashback", z10);
        }
        return Unit.INSTANCE;
    }

    public static final void mK94T(H8UuVVi h8UuVVi, IVerticalCallbackListener iVerticalCallbackListener, int i10) {
        if (i10 == 102) {
            String str = h8UuVVi.zDWsfFRp;
            iVerticalCallbackListener.onError(new SFVerticalErrorModel("Error: active offers API failed — server returned error", null, null, null, 14, null));
        } else {
            if (i10 != 104) {
                return;
            }
            String str2 = h8UuVVi.zDWsfFRp;
            iVerticalCallbackListener.onError(new SFVerticalErrorModel("Network Error: unable to fetch active offers — no network connectivity", null, null, null, 14, null));
        }
    }

    public static final void mTWLV(H8UuVVi h8UuVVi, IVerticalCallbackListener iVerticalCallbackListener, Context context, Pair it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Context applicationContext = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getApplicationContext();
        if (applicationContext != null) {
            C6.AAnYcst pref = CashbackPreferenceUtility.INSTANCE.getPref(applicationContext);
            pref.eTQUrp(h8UuVVi.zPJpxWz, ((Number) it2.getFirst()).intValue(), false);
            pref.eImdmIyv(h8UuVVi.qLLw0g, ((Boolean) it2.getSecond()).booleanValue(), false);
            h8UuVVi.sMxPLer(applicationContext);
            if (iVerticalCallbackListener != null) {
                h8UuVVi.gOqrBax(iVerticalCallbackListener, applicationContext, context);
            }
        }
    }

    public static final Unit n84TFkA9(C6.AAnYcst aAnYcst, Context context, CashbackAdsScratchCardStatus response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.getGratify() == null || !Intrinsics.areEqual(response.getGratify(), Boolean.TRUE)) {
            if (aAnYcst != null) {
                aAnYcst.oZ7qYn("ads_reserved_card_status", false);
            }
            if (aAnYcst != null) {
                aAnYcst.oZ7qYn("ads_reserved_card_timestamp", false);
            }
        } else {
            if (aAnYcst != null) {
                Boolean gratify = response.getGratify();
                Intrinsics.checkNotNull(gratify);
                aAnYcst.eImdmIyv("ads_reserved_card_status", gratify.booleanValue(), false);
            }
            if (aAnYcst != null) {
                Long createdAt = response.getCreatedAt();
                aAnYcst.nyeBEo("ads_reserved_card_timestamp", createdAt != null ? createdAt.longValue() : 0L, false);
            }
        }
        if (context != null) {
            CommonMethods.eszJ2B0a.pv6OM(context, "ads_api", "/home-page", "ads_api_triggered", CollectionsKt.arrayListOf(String.valueOf(response.getGratify())));
        }
        return Unit.INSTANCE;
    }

    public static final void rJCQt16(H8UuVVi h8UuVVi, IVerticalCallbackListener iVerticalCallbackListener, int i10) {
        if (i10 == 102) {
            String str = h8UuVVi.zDWsfFRp;
            if (iVerticalCallbackListener != null) {
                iVerticalCallbackListener.onError(new SFVerticalErrorModel("Error: scratch card list API failed — server returned error", null, null, null, 14, null));
                return;
            }
            return;
        }
        if (i10 != 104) {
            return;
        }
        String str2 = h8UuVVi.zDWsfFRp;
        if (iVerticalCallbackListener != null) {
            iVerticalCallbackListener.onError(new SFVerticalErrorModel("Network Error: unable to fetch scratch cards — no network connectivity", null, null, null, 14, null));
        }
    }

    public static final void rrOpSI(H8UuVVi h8UuVVi, ArrayList arrayList) {
        Window window;
        AppCompatActivity appCompatActivity;
        String string;
        p411nc.LNd998w lNd998w = h8UuVVi.oZ7qYn;
        if (lNd998w != null && (lNd998w instanceof p411nc.N1vNRFSd)) {
            Iterator it2 = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            String str = "";
            String string2 = str;
            long j10 = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                ScratchCardData scratchCardData = (ScratchCardData) next;
                String str2 = scratchCardData.loyaltyTier;
                if (str2 != null && str2.length() != 0) {
                    String str3 = scratchCardData.mCashBackAmount;
                    j10 += str3 != null ? Long.parseLong(str3) : 0L;
                    str = scratchCardData.loyaltyTier;
                    if (str == null) {
                        str = "";
                    }
                    if (j10 > 1) {
                        AppCompatActivity appCompatActivity2 = h8UuVVi.ivfTYNl;
                        if (appCompatActivity2 == null || (string2 = appCompatActivity2.getString(Mp.HicDZW.cashback_points_bank)) == null) {
                            string2 = "Cashback points";
                        }
                    } else {
                        AppCompatActivity appCompatActivity3 = h8UuVVi.ivfTYNl;
                        if (appCompatActivity3 == null || (string2 = appCompatActivity3.getString(Mp.HicDZW.cashback_point_bank)) == null) {
                            string2 = "Cashback point";
                        }
                    }
                }
            }
            if (j10 > 0) {
                p411nc.LNd998w lNd998w2 = h8UuVVi.oZ7qYn;
                Intrinsics.checkNotNull(lNd998w2, "null cannot be cast to non-null type net.one97.paytm.cashback.posttxn.CashbackAnimationListnerV3");
                p411nc.N1vNRFSd n1vNRFSd = (p411nc.N1vNRFSd) lNd998w2;
                Pair pair = TuplesKt.to("totalLoyaltyPoint", String.valueOf(j10));
                Pair pair2 = TuplesKt.to("tiered", str);
                String strEszJ2B0a = p682wc.LNd998w.eszJ2B0a(j10);
                AppCompatActivity appCompatActivity4 = h8UuVVi.ivfTYNl;
                if (appCompatActivity4 == null || (string = appCompatActivity4.getString(Mp.HicDZW.cashback_loyalty_point_earned)) == null) {
                    string = "earned";
                }
                n1vNRFSd.eLbhX59K(MapsKt.hashMapOf(pair, pair2, TuplesKt.to("message", strEszJ2B0a + " " + string2 + " " + string)));
            }
        }
        AppCompatActivity appCompatActivity5 = h8UuVVi.ivfTYNl;
        android.view.View decorView = null;
        C6.AAnYcst launchPref = appCompatActivity5 != null ? CashbackPreferenceUtility.INSTANCE.getLaunchPref(appCompatActivity5) : null;
        if ((launchPref != null ? launchPref.qLLw0g("ads_reserved_card_status", false, false) : false) && (appCompatActivity = h8UuVVi.ivfTYNl) != null) {
            CommonMethods.eszJ2B0a.pv6OM(appCompatActivity, "scratch_card_animation", "/post-transaction_screen", "sc_dummy_animation", CollectionsKt.arrayListOf("ads_animation_not_played"));
        }
        AppCompatActivity appCompatActivity6 = h8UuVVi.ivfTYNl;
        if (appCompatActivity6 != null && (window = appCompatActivity6.getWindow()) != null) {
            decorView = window.getDecorView();
        }
        Intrinsics.checkNotNull(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) decorView;
        AppCompatActivity appCompatActivity7 = h8UuVVi.ivfTYNl;
        if (appCompatActivity7 != null) {
            CommonMethods.eszJ2B0a.pv6OM(appCompatActivity7, "animation_played", "/post-transaction_screen", "scratch_card_animation_played", CollectionsKt.arrayListOf(p497q7.SFMiYa.PUSH_RECHARGE_PROMO));
        }
        AppCompatActivity appCompatActivity8 = h8UuVVi.ivfTYNl;
        Intrinsics.checkNotNull(appCompatActivity8);
        new EY5bX(viewGroup, appCompatActivity8, h8UuVVi.oZ7qYn).sgXstV(arrayList);
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        CommonUtility.eszJ2B0a.pv6OM(true);
    }

    public static final void sVizei(H8UuVVi h8UuVVi, NetworkCustomError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        AppCompatActivity appCompatActivity = h8UuVVi.ivfTYNl;
        if (appCompatActivity != null) {
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            Intrinsics.checkNotNull(appCompatActivity);
            CommonMethods.Companion.e13FQ6(companion, error, appCompatActivity, Boolean.FALSE, null, 8, null);
        }
    }

    public static final void wZvYQ(H8UuVVi h8UuVVi, Integer num) {
        Intrinsics.checkNotNull(num);
        h8UuVVi.uYRSwDm(num.intValue());
    }

    public static final void ydGaB1bU(H8UuVVi h8UuVVi, PostTxnScratchCardWrapper postTxnScratchCardWrapper) {
        Window window;
        if (!postTxnScratchCardWrapper.isStageComplete()) {
            p411nc.LNd998w lNd998w = h8UuVVi.oZ7qYn;
            if (lNd998w == null || !(lNd998w instanceof p411nc.HicDZW)) {
                return;
            }
            Intrinsics.checkNotNull(lNd998w, "null cannot be cast to non-null type net.one97.paytm.cashback.posttxn.CashbackH5AnimationListner");
            ((p411nc.HicDZW) lNd998w).eszJ2B0a("Cashback", false);
            return;
        }
        if (h8UuVVi.rjljd6i) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(String.valueOf(postTxnScratchCardWrapper.getVipCashBackOfferV4().getInfo().getCampaign().getId()));
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(h8UuVVi.ivfTYNl, "/app_open", "scratch_card_loaded", arrayList, null, "/homepage", "cashback");
            List<ScratchCard> scratchCards = postTxnScratchCardWrapper.getScratchCards();
            if ((scratchCards != null ? scratchCards.size() : 0) > 0) {
                h8UuVVi.uYRSwDm(postTxnScratchCardWrapper.getScratchCards().size());
            }
        }
        AppCompatActivity appCompatActivity = h8UuVVi.ivfTYNl;
        android.view.View decorView = (appCompatActivity == null || (window = appCompatActivity.getWindow()) == null) ? null : window.getDecorView();
        Intrinsics.checkNotNull(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        AppCompatActivity appCompatActivity2 = h8UuVVi.ivfTYNl;
        Intrinsics.checkNotNull(appCompatActivity2);
        EY5bX eY5bX = new EY5bX((ViewGroup) decorView, appCompatActivity2, h8UuVVi.oZ7qYn);
        p411nc.Jg4Z0Io9 vipCashBackOfferV4 = postTxnScratchCardWrapper.getVipCashBackOfferV4();
        List<ScratchCard> scratchCards2 = postTxnScratchCardWrapper.getScratchCards();
        eY5bX.ydGaB1bU(vipCashBackOfferV4, scratchCards2 != null ? new ArrayList(scratchCards2) : null);
    }

    public final void akPTh9t(AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "appCompatActivity");
        this.ivfTYNl = appCompatActivity;
        ssvz6b3.MY3jR.eszJ2B0a(appCompatActivity);
        ssvz6b3.MY3jR.aXYSYCVY(appCompatActivity);
    }

    public final void bzHsCEa() {
        androidx.lifecycle.ZKBAd zKBAdMO2eijT;
        androidx.lifecycle.ZKBAd zKBAdKHUok5hr;
        androidx.lifecycle.ZKBAd zKBAdI8UtiT;
        AppCompatActivity appCompatActivity = this.ivfTYNl;
        if (appCompatActivity != null) {
            PostTxnCashbackViewModel postTxnCashbackViewModel = this.dUI84;
            if (postTxnCashbackViewModel != null && (zKBAdI8UtiT = postTxnCashbackViewModel.i8UtiT()) != null) {
                zKBAdI8UtiT.removeObservers(appCompatActivity);
            }
            PostTxnCashbackViewModel postTxnCashbackViewModel2 = this.dUI84;
            if (postTxnCashbackViewModel2 != null && (zKBAdKHUok5hr = postTxnCashbackViewModel2.kHUok5hr()) != null) {
                zKBAdKHUok5hr.removeObservers(appCompatActivity);
            }
            PostTxnCashbackViewModel postTxnCashbackViewModel3 = this.dUI84;
            if (postTxnCashbackViewModel3 != null && (zKBAdMO2eijT = postTxnCashbackViewModel3.mO2eijT()) != null) {
                zKBAdMO2eijT.removeObservers(appCompatActivity);
            }
        }
        this.ivfTYNl = null;
    }

    public final ArrayList c1pvtY(VaiTyLF context, final IVerticalCallbackListener iVerticalCallbackListener, final Context context2, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iVerticalCallbackListener, "iVerticalCallbackListener");
        Context applicationContext = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Objects.toString(context);
        Objects.toString(iVerticalCallbackListener);
        final Item item = new Item();
        try {
            p605tp.AAnYcst aAnYcstAXYSYCVY = p605tp.XbU7b.eszJ2B0a().ivfTYNl(new p635up.XbU7b()).eszJ2B0a(new p752yp.MY3jR(context)).zDWsfFRp(new p752yp.JQAVH(applicationContext)).eLbhX59K(new p635up.MY3jR(Zp.RFQ3AA8.AAnYcst.eszJ2B0a.rjljd6i())).aXYSYCVY();
            CashbackOfferViewModel cashbackOfferViewModelOsx7Pl0E = aAnYcstAXYSYCVY.osx7Pl0E();
            if (cashbackOfferViewModelOsx7Pl0E != null) {
                aAnYcstAXYSYCVY.zDWsfFRp(cashbackOfferViewModelOsx7Pl0E);
            }
            if (str == null) {
                str = "";
            }
            cashbackOfferViewModelOsx7Pl0E.vZ7b2(str);
            cashbackOfferViewModelOsx7Pl0E.ajI4U("");
            androidx.lifecycle.RNKsLmd rNKsLmd = new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.helper.XR9Xco
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    H8UuVVi.eImdmIyv(iVerticalCallbackListener, item, this, context2, (net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8) obj);
                }
            };
            cashbackOfferViewModelOsx7Pl0E.i8UtiT();
            androidx.lifecycle.AfGFIA activeOfferObj = cashbackOfferViewModelOsx7Pl0E.getActiveOfferObj();
            if (activeOfferObj != null) {
                activeOfferObj.observeForever(rNKsLmd);
            }
            androidx.lifecycle.RNKsLmd rNKsLmd2 = new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.helper.Bv3FS
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    H8UuVVi.mK94T(this.njNibPNp, iVerticalCallbackListener, ((Integer) obj).intValue());
                }
            };
            cashbackOfferViewModelOsx7Pl0E.vY04b();
            cashbackOfferViewModelOsx7Pl0E.getActiveOfferErrorObj().observeForever(rNKsLmd2);
        } catch (Exception e10) {
            String TAG = this.zDWsfFRp;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a(TAG, "getFirstActiveOfferListData: unexpected exception while fetching active offers", e10);
        }
        return CollectionsKt.arrayListOf(item);
    }

    public final void ceTXybVl(IVerticalCallbackListener iVerticalCallbackListener, Context context, SFVerticalDataModel sfVerticalDataModel) {
        kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a;
        Intrinsics.checkNotNullParameter(iVerticalCallbackListener, "iVerticalCallbackListener");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sfVerticalDataModel, "sfVerticalDataModel");
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (fragmentActivity == null || (qLaNltKDEszJ2B0a = androidx.lifecycle.IMpOqqn.eszJ2B0a(fragmentActivity)) == null) {
            qLaNltKDEszJ2B0a = kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eszJ2B0a());
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKDEszJ2B0a, null, null, new XbU7b(iVerticalCallbackListener, context, sfVerticalDataModel, null), 3, null);
    }

    public final AAnYcst d3penA(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AAnYcst(yiLiUsMh(context));
    }

    public final void eTQUrp(IVerticalCallbackListener iVerticalCallbackListener, Context context, SFVerticalDataModel sfVerticalDataModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sfVerticalDataModel, "sfVerticalDataModel");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new LNd998w(sfVerticalDataModel, iVerticalCallbackListener, null), 3, null);
    }

    public Object egsKh(IVerticalCallbackListener iVerticalCallbackListener, Context context, SFVerticalDataModel sFVerticalDataModel, Continuation continuation) {
        return this.eLbhX59K.egsKh(iVerticalCallbackListener, context, sFVerticalDataModel, continuation);
    }

    public final String f4bPf(p411nc.O5Z56VT6 initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        ArrayList arrayList = new ArrayList();
        String strMTWLV = initializer.mTWLV();
        if (strMTWLV != null && strMTWLV.length() != 0) {
            arrayList.add(strMTWLV);
        }
        String strRJCQt16 = initializer.rJCQt16();
        if (strRJCQt16 != null && strRJCQt16.length() != 0) {
            arrayList.add(strRJCQt16);
        }
        String strRtsRj = initializer.rtsRj();
        if (strRtsRj != null && strRtsRj.length() != 0) {
            arrayList.add(strRtsRj);
        }
        String strUTIfLNK0 = initializer.uTIfLNK0();
        if (strUTIfLNK0 != null && strUTIfLNK0.length() != 0) {
            arrayList.add(strUTIfLNK0);
        }
        return CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null);
    }

    public final void fk0tr(AppCompatActivity appCompatActivity, p411nc.LNd998w lNd998w, String data) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "appCompatActivity");
        Intrinsics.checkNotNullParameter(data, "data");
        if (StringsKt.contains$default((CharSequence) data, (CharSequence) "APP_OPEN", false, 2, (Object) null)) {
            this.rjljd6i = true;
        }
        this.oZ7qYn = lNd998w;
        this.ivfTYNl = appCompatActivity;
        sgXstV();
        PostTxnCashbackViewModel postTxnCashbackViewModel = this.dUI84;
        if (postTxnCashbackViewModel != null) {
            postTxnCashbackViewModel.znIff(data);
        }
    }

    public final String gA0EO(p411nc.O5Z56VT6 initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        String strF4bPf = f4bPf(initializer);
        Boolean boolQ1ORKN = initializer.q1ORKN();
        Boolean bool = Boolean.TRUE;
        String str = "?filter=" + (Intrinsics.areEqual(boolQ1ORKN, bool) ? "BANK_OFFER,SUPERCASH" : "SUPERCASH");
        String strUTIfLNK0 = initializer.uTIfLNK0();
        if (strUTIfLNK0 != null && strUTIfLNK0.length() != 0) {
            str = ((Object) str) + "&paytm_order_id=" + strUTIfLNK0;
        }
        if (strF4bPf != null && strF4bPf.length() != 0 && !p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL.equals(strF4bPf)) {
            str = ((Object) str) + "&txn_id=" + strF4bPf;
        }
        if (Intrinsics.areEqual(initializer.q1ORKN(), bool)) {
            String strUYRSwDm = initializer.uYRSwDm();
            if (strUYRSwDm != null && strUYRSwDm.length() != 0) {
                str = ((Object) str) + "&pg_mid=" + strUYRSwDm;
            }
            String strYxejkub = initializer.yxejkub();
            if (strYxejkub != null && strYxejkub.length() != 0) {
                str = ((Object) str) + "&pg_order_id=" + strYxejkub;
            }
        }
        String str2 = ((Object) str) + "&vertical_name=" + initializer.jAM6dcNA();
        return str2 == null ? "" : str2;
    }

    public final ArrayList gOqrBax(IVerticalCallbackListener iVerticalCallbackListener, Context context, Context context2) {
        Intrinsics.checkNotNullParameter(iVerticalCallbackListener, "iVerticalCallbackListener");
        Intrinsics.checkNotNullParameter(context, "context");
        AAnYcst aAnYcstD3penA = d3penA(context);
        Map mapSgXstV = Tp.N1vNRFSd.eszJ2B0a.sgXstV();
        int iSMxPLer = sMxPLer(context);
        if (!(context2 instanceof Activity)) {
            context2 = context;
        }
        Resources resources = context2.getResources();
        Item item = new Item();
        item.setmId((String) mapSgXstV.get("scratch_card_item_id"));
        item.setmTitle(aAnYcstD3penA.eszJ2B0a());
        if (iSMxPLer > 0) {
            item.setmName(resources.getString(iSMxPLer == 1 ? Mp.HicDZW.cashback_scratch_card : Mp.HicDZW.cashback_scratch_cards));
            item.setItemSubtitle(resources.getString(Mp.HicDZW.cashback_scratch));
            item.setUrl((String) mapSgXstV.get("scratch_card_deeplink_url"));
        } else {
            item.setmName(resources.getString(Mp.HicDZW.cashback_scratch_cards));
            item.setItemSubtitle(resources.getString(Mp.HicDZW.cashback_earn_scratch_card));
            item.setUrl((String) mapSgXstV.get("earn_scratch_card_deeplink_url"));
        }
        item.setmImageUrl((String) mapSgXstV.get("scratch_card_image_url"));
        item.getmId();
        item.getUrl();
        item.getmImageUrl();
        item.getmName();
        item.getItemSubtitle();
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(item);
        iVerticalCallbackListener.onSuccess(arrayListArrayListOf);
        C6.AAnYcst pref = CashbackPreferenceUtility.INSTANCE.getPref(context);
        if (C6.AAnYcst.q1ORKN(pref, "IS_FIRST_TIME_LAUNCH", true, false, 4, null) && iSMxPLer > 0) {
            pref.eImdmIyv("IS_FIRST_TIME_LAUNCH", false, false);
            net.one97.paytm.vipcashback.helper.LNd998w.njNibPNp.eszJ2B0a(EventType.CASHBACK, new p289jd.MY3jR(jd.AAnYcst.MY3jR.aXYSYCVY, null, null, null, 14, null));
        }
        return arrayListArrayListOf;
    }

    public final boolean hOK23P5(Integer num, Integer num2) {
        Tp.N1vNRFSd n1vNRFSd = Tp.N1vNRFSd.eszJ2B0a;
        List listZPJpxWz = n1vNRFSd.zPJpxWz();
        if (num == null && num2 != null && num2.intValue() != 0) {
            p514qp.MY3jR mY3jREszJ2B0a = p514qp.MY3jR.Companion.eszJ2B0a(num2.intValue());
            num = mY3jREszJ2B0a != null ? Integer.valueOf(mY3jREszJ2B0a.getId()) : 0;
        }
        this.osx7Pl0E = num != null ? num.toString() : null;
        return CollectionsKt.contains(listZPJpxWz, num) && n1vNRFSd.iqeJCB();
    }

    public final MY3jR htsFy(net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 activeOffer, Context context) {
        net.one97.paytm.v2.features.cashbacklanding.model.MY3jR mY3jRELbhX59K;
        p411nc.MY3jR newOfferData;
        String offerTextOverride;
        p411nc.Jg4Z0Io9 activeOfferData;
        Resources resources;
        net.one97.paytm.v2.features.cashbacklanding.model.MY3jR mY3jRELbhX59K2;
        p411nc.Jg4Z0Io9 activeOfferData2;
        p411nc.NUIvmoc info;
        p411nc.MY3jR campaign;
        p411nc.Jg4Z0Io9 activeOfferData3;
        Intrinsics.checkNotNullParameter(activeOffer, "activeOffer");
        net.one97.paytm.v2.features.cashbacklanding.model.MY3jR mY3jRELbhX59K3 = activeOffer.eLbhX59K();
        int totalTxnCount = (mY3jRELbhX59K3 == null || (activeOfferData3 = mY3jRELbhX59K3.getActiveOfferData()) == null) ? 1 : activeOfferData3.getTotalTxnCount();
        int iZDWsfFRp = activeOffer.zDWsfFRp();
        Zp.RFQ3AA8.MY3jR.C0264MY3jR c0264MY3jR = Zp.RFQ3AA8.MY3jR.eszJ2B0a;
        String str = "";
        if (iZDWsfFRp != c0264MY3jR.eszJ2B0a() ? !(iZDWsfFRp != c0264MY3jR.dUI84() || (mY3jRELbhX59K = activeOffer.eLbhX59K()) == null || (newOfferData = mY3jRELbhX59K.getNewOfferData()) == null || (offerTextOverride = newOfferData.getOfferTextOverride()) == null) : !((mY3jRELbhX59K2 = activeOffer.eLbhX59K()) == null || (activeOfferData2 = mY3jRELbhX59K2.getActiveOfferData()) == null || (info = activeOfferData2.getInfo()) == null || (campaign = info.getCampaign()) == null || (offerTextOverride = campaign.getOfferTextOverride()) == null)) {
            str = offerTextOverride;
        }
        Spanned spannedFromHtml = Html.fromHtml((context == null || (resources = context.getResources()) == null) ? null : resources.getString(Mp.HicDZW.cashback_next_step1));
        net.one97.paytm.v2.features.cashbacklanding.model.MY3jR mY3jRELbhX59K4 = activeOffer.eLbhX59K();
        String str2 = ((Object) spannedFromHtml) + (mY3jRELbhX59K4 != null ? mY3jRELbhX59K4.getMessage() : null);
        net.one97.paytm.v2.features.cashbacklanding.model.MY3jR mY3jRELbhX59K5 = activeOffer.eLbhX59K();
        MY3jR mY3jR = new MY3jR(str, (mY3jRELbhX59K5 == null || (activeOfferData = mY3jRELbhX59K5.getActiveOfferData()) == null) ? 0 : activeOfferData.getSuccessTxnCount(), totalTxnCount, str2);
        mY3jR.toString();
        return mY3jR;
    }

    public Object jAM6dcNA(String str, View view, IVerticalCallbackListener iVerticalCallbackListener, Context context, Continuation continuation) {
        return this.aXYSYCVY.dUI84(str, view, iVerticalCallbackListener, context, continuation);
    }

    public final void jNLC3lHE(p411nc.O5Z56VT6 initializer, p411nc.LNd998w lNd998w) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        kOOHmYh(initializer, lNd998w);
    }

    public final void jdF33N(IVerticalCallbackListener iVerticalCallbackListener, Context context, SFVerticalDataModel sfVerticalDataModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sfVerticalDataModel, "sfVerticalDataModel");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new N1vNRFSd(sfVerticalDataModel, iVerticalCallbackListener, context, null), 3, null);
    }

    public final void kOOHmYh(p411nc.O5Z56VT6 initializer, p411nc.LNd998w lNd998w) {
        PostTxnCashbackViewModel postTxnCashbackViewModel;
        androidx.lifecycle.AfGFIA scratchCardListEvent;
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        CommonUtility.eszJ2B0a.pIeOLUO0(true);
        net.one97.paytm.vipcashback.kmp.gmvstreak.W7Cnq5.eszJ2B0a.aXYSYCVY(true);
        this.oZ7qYn = lNd998w;
        sgXstV();
        String strF4bPf = f4bPf(initializer);
        if (TextUtils.isEmpty(strF4bPf) || p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL.equals(strF4bPf) || "NULL".equals(strF4bPf)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("Transaction Id is null case found");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add("getPgTxnId " + initializer.mTWLV());
            arrayList2.add("getUPIId " + initializer.rJCQt16());
            arrayList2.add("getWalletId " + initializer.rtsRj());
            arrayList2.add("getOrderId " + initializer.uTIfLNK0());
            HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            if (hicDZWELbhX59K != null) {
                AppCompatActivity appCompatActivity = this.ivfTYNl;
                hicDZWELbhX59K.sendCashbackHawkEyeEvent(arrayList, appCompatActivity != null ? appCompatActivity.getClass().getName() : "", CollectionsKt.joinToString$default(arrayList2, ",", null, null, 0, null, null, 62, null), this.ivfTYNl, "cashback", SDKConstants.EventType.LocalError);
            }
        } else {
            PostTxnCashbackViewModel postTxnCashbackViewModel2 = this.dUI84;
            if (postTxnCashbackViewModel2 != null) {
                postTxnCashbackViewModel2.rGuJugJ(gA0EO(initializer));
            }
        }
        AppCompatActivity appCompatActivity2 = this.ivfTYNl;
        if (appCompatActivity2 == null || (postTxnCashbackViewModel = this.dUI84) == null || (scratchCardListEvent = postTxnCashbackViewModel.getScratchCardListEvent()) == null) {
            return;
        }
        scratchCardListEvent.observe(appCompatActivity2, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.helper.Lx1jI
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                H8UuVVi.wZvYQ(this.njNibPNp, (Integer) obj);
            }
        });
    }

    public final PostTxnCashbackViewModel myMyVU() {
        xp.XbU7b.MY3jR mY3jREszJ2B0a = p723xp.XbU7b.eszJ2B0a();
        AppCompatActivity appCompatActivity = this.ivfTYNl;
        Intrinsics.checkNotNull(appCompatActivity);
        xp.XbU7b.MY3jR mY3jRAXYSYCVY = mY3jREszJ2B0a.aXYSYCVY(new p752yp.JQAVH(appCompatActivity));
        AppCompatActivity appCompatActivity2 = this.ivfTYNl;
        Intrinsics.checkNotNull(appCompatActivity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        p723xp.HicDZW hicDZWEszJ2B0a = mY3jRAXYSYCVY.eLbhX59K(new p752yp.H8UuVVi(appCompatActivity2)).eszJ2B0a();
        PostTxnCashbackViewModel postTxnCashbackViewModelAXYSYCVY = hicDZWEszJ2B0a.aXYSYCVY();
        hicDZWEszJ2B0a.eszJ2B0a(postTxnCashbackViewModelAXYSYCVY);
        return postTxnCashbackViewModelAXYSYCVY;
    }

    public final boolean nyeBEo(SFVerticalDataModel sfVerticalDataModel) {
        Intrinsics.checkNotNullParameter(sfVerticalDataModel, "sfVerticalDataModel");
        SFJsonObject verticalProperties = sfVerticalDataModel.getVerticalProperties();
        if (verticalProperties != null) {
            return verticalProperties.getBooleanWithDefValue(this.q1ORKN, false);
        }
        return false;
    }

    public final void oqgjooY(VaiTyLF viewModelStore, Context context) {
        Intrinsics.checkNotNullParameter(viewModelStore, "viewModelStore");
        xp.LNd998w.MY3jR mY3jREszJ2B0a = p723xp.LNd998w.eszJ2B0a();
        Intrinsics.checkNotNull(context);
        p723xp.GU39Hcg gU39HcgEszJ2B0a = mY3jREszJ2B0a.aXYSYCVY(new p752yp.JQAVH(context)).eLbhX59K(new p752yp.SFMiYa(viewModelStore)).eszJ2B0a();
        PostTxnCashbackViewModel postTxnCashbackViewModelAXYSYCVY = gU39HcgEszJ2B0a.aXYSYCVY();
        gU39HcgEszJ2B0a.eszJ2B0a(postTxnCashbackViewModelAXYSYCVY);
        C6.AAnYcst launchPref = CashbackPreferenceUtility.INSTANCE.getLaunchPref(context);
        long jRtsRj = (launchPref != null ? launchPref.rtsRj("ads_reserved_card_timestamp", 0L, false) : 0L) * ((long) 1000);
        boolean zQLLw0g = launchPref != null ? launchPref.qLLw0g("ads_reserved_card_status", false, false) : false;
        if (!zQLLw0g) {
            oyaOvpOs(launchPref, postTxnCashbackViewModelAXYSYCVY, context);
        } else {
            if (!zQLLw0g || p497q7.ZQB7k.eszJ2B0a.ivfTYNl() - jRtsRj <= Tp.N1vNRFSd.eszJ2B0a.bsO5Vo() * 3600000) {
                return;
            }
            oyaOvpOs(launchPref, postTxnCashbackViewModelAXYSYCVY, context);
        }
    }

    public final void oyaOvpOs(final C6.AAnYcst aAnYcst, PostTxnCashbackViewModel localPostTxnCashbackVieModel, final Context activityContext) {
        Intrinsics.checkNotNullParameter(localPostTxnCashbackVieModel, "localPostTxnCashbackVieModel");
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        localPostTxnCashbackVieModel.p5ixf7A(new Function1() { // from class: net.one97.paytm.vipcashback.helper.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return H8UuVVi.n84TFkA9(aAnYcst, activityContext, (CashbackAdsScratchCardStatus) obj);
            }
        }, new Function0() { // from class: net.one97.paytm.vipcashback.helper.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return H8UuVVi.bsO5Vo(activityContext);
            }
        });
    }

    public final void rtsRj(View view, String str, IVerticalCallbackListener iVerticalCallbackListener, Context context) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new RFQ3AA8(str, view, iVerticalCallbackListener, context, null), 3, null);
    }

    public final int sMxPLer(Context context) {
        if (context != null) {
            return C6.AAnYcst.jAM6dcNA(CashbackPreferenceUtility.INSTANCE.getPref(context), this.zPJpxWz, -1, false, 4, null);
        }
        return -1;
    }

    public final void sgXstV() {
        androidx.lifecycle.ZKBAd zKBAdVY04b;
        androidx.lifecycle.ZKBAd zKBAdMO2eijT;
        androidx.lifecycle.AfGFIA reservedAdsCardObserver;
        androidx.lifecycle.AfGFIA afGFIA;
        if (this.ivfTYNl != null) {
            PostTxnCashbackViewModel postTxnCashbackViewModelMyMyVU = myMyVU();
            this.dUI84 = postTxnCashbackViewModelMyMyVU;
            Intrinsics.checkNotNull(postTxnCashbackViewModelMyMyVU);
            postTxnCashbackViewModelMyMyVU.i8UtiT().observeForever(new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.helper.U080F
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    H8UuVVi.ydGaB1bU(this.njNibPNp, (PostTxnScratchCardWrapper) obj);
                }
            });
            PostTxnCashbackViewModel postTxnCashbackViewModel = this.dUI84;
            if (postTxnCashbackViewModel != null && (afGFIA = postTxnCashbackViewModel.get_openScratchCardV6()) != null) {
                AppCompatActivity appCompatActivity = this.ivfTYNl;
                Intrinsics.checkNotNull(appCompatActivity);
                afGFIA.observe(appCompatActivity, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.helper.VI3TfJlk
                    @Override // androidx.lifecycle.RNKsLmd
                    public final void onChanged(Object obj) {
                        H8UuVVi.rrOpSI(this.njNibPNp, (ArrayList) obj);
                    }
                });
            }
            PostTxnCashbackViewModel postTxnCashbackViewModel2 = this.dUI84;
            if (postTxnCashbackViewModel2 != null && (reservedAdsCardObserver = postTxnCashbackViewModel2.getReservedAdsCardObserver()) != null) {
                AppCompatActivity appCompatActivity2 = this.ivfTYNl;
                Intrinsics.checkNotNull(appCompatActivity2);
                reservedAdsCardObserver.observe(appCompatActivity2, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.helper.Gyx10a
                    @Override // androidx.lifecycle.RNKsLmd
                    public final void onChanged(Object obj) {
                        H8UuVVi.aNB31q(this.njNibPNp, (ArrayList) obj);
                    }
                });
            }
            PostTxnCashbackViewModel postTxnCashbackViewModel3 = this.dUI84;
            Intrinsics.checkNotNull(postTxnCashbackViewModel3);
            androidx.lifecycle.ZKBAd zKBAdKHUok5hr = postTxnCashbackViewModel3.kHUok5hr();
            AppCompatActivity appCompatActivity3 = this.ivfTYNl;
            Intrinsics.checkNotNull(appCompatActivity3);
            zKBAdKHUok5hr.observe(appCompatActivity3, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.helper.NUIvmoc
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    H8UuVVi.fIz14cTt(this.njNibPNp, (CJRCommonNetworkCall) obj);
                }
            });
            PostTxnCashbackViewModel postTxnCashbackViewModel4 = this.dUI84;
            if (postTxnCashbackViewModel4 != null && (zKBAdMO2eijT = postTxnCashbackViewModel4.mO2eijT()) != null) {
                AppCompatActivity appCompatActivity4 = this.ivfTYNl;
                Intrinsics.checkNotNull(appCompatActivity4);
                zKBAdMO2eijT.observe(appCompatActivity4, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.helper.O5Z56VT6
                    @Override // androidx.lifecycle.RNKsLmd
                    public final void onChanged(Object obj) {
                        H8UuVVi.sVizei(this.njNibPNp, (NetworkCustomError) obj);
                    }
                });
            }
            PostTxnCashbackViewModel postTxnCashbackViewModel5 = this.dUI84;
            if (postTxnCashbackViewModel5 == null || (zKBAdVY04b = postTxnCashbackViewModel5.vY04b()) == null) {
                return;
            }
            zKBAdVY04b.observeForever(new W7Cnq5(new Function1() { // from class: net.one97.paytm.vipcashback.helper.AXWzg4r
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return H8UuVVi.m7KrVcu(this.njNibPNp, ((Boolean) obj).booleanValue());
                }
            }));
        }
    }

    public final void uYRSwDm(int i10) {
        CashbackPreferenceUtility.Companion companion = CashbackPreferenceUtility.INSTANCE;
        Context applicationContext = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C6.AAnYcst pref = companion.getPref(applicationContext);
        int iJAM6dcNA = C6.AAnYcst.jAM6dcNA(pref, this.zPJpxWz, -1, false, 4, null);
        if (iJAM6dcNA == -1) {
            pref.eTQUrp(this.zPJpxWz, i10, false);
        } else {
            iJAM6dcNA += i10;
            pref.eTQUrp(this.zPJpxWz, iJAM6dcNA, false);
        }
        if (iJAM6dcNA > 20) {
            pref.eImdmIyv(this.qLLw0g, true, false);
        }
        if (i10 > 0) {
            net.one97.paytm.vipcashback.helper.LNd998w lNd998w = net.one97.paytm.vipcashback.helper.LNd998w.njNibPNp;
            lNd998w.eszJ2B0a(EventType.CASHBACK, new p289jd.MY3jR(jd.AAnYcst.MY3jR.aXYSYCVY, null, null, null, 14, null));
            lNd998w.eLbhX59K();
        }
    }

    public Object wtGiK9b(IVerticalCallbackListener iVerticalCallbackListener, Context context, SFVerticalDataModel sFVerticalDataModel, Continuation continuation) {
        return this.eszJ2B0a.zPJpxWz(iVerticalCallbackListener, context, sFVerticalDataModel, continuation);
    }

    public final String yiLiUsMh(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C6.AAnYcst pref = CashbackPreferenceUtility.INSTANCE.getPref(context);
        int iSMxPLer = sMxPLer(context);
        boolean zQ1ORKN = C6.AAnYcst.q1ORKN(pref, this.qLLw0g, false, false, 4, null);
        if (iSMxPLer >= 20) {
            return "20+";
        }
        if (!zQ1ORKN) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(iSMxPLer);
            return sb2.toString();
        }
        return iSMxPLer + ku.XbU7b.ANY_NON_NULL_MARKER;
    }

    public final int yxejkub(VaiTyLF vaiTyLF, final IVerticalCallbackListener iVerticalCallbackListener, final Context context) {
        Context applicationContext = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        int iSMxPLer = sMxPLer(applicationContext);
        try {
            if (iSMxPLer == -1) {
                Objects.toString(applicationContext);
                tp.XbU7b.MY3jR mY3jRZDWsfFRp = p605tp.XbU7b.eszJ2B0a().ivfTYNl(new p635up.XbU7b()).eszJ2B0a(new p752yp.MY3jR(vaiTyLF)).zDWsfFRp(new p752yp.JQAVH(applicationContext));
                Zp.RFQ3AA8.AAnYcst.MY3jR mY3jR = Zp.RFQ3AA8.AAnYcst.eszJ2B0a;
                p605tp.AAnYcst aAnYcstAXYSYCVY = mY3jRZDWsfFRp.eLbhX59K(new p635up.MY3jR(mY3jR.rjljd6i())).aXYSYCVY();
                DealOfferViewModel dealOfferViewModelIvfTYNl = aAnYcstAXYSYCVY.ivfTYNl();
                if (dealOfferViewModelIvfTYNl != null) {
                    aAnYcstAXYSYCVY.eLbhX59K(dealOfferViewModelIvfTYNl);
                }
                int iRjljd6i = mY3jR.rjljd6i();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(iRjljd6i);
                dealOfferViewModelIvfTYNl.ajI4U(sb2.toString());
                androidx.lifecycle.RNKsLmd rNKsLmd = new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.helper.JmXmcSi
                    @Override // androidx.lifecycle.RNKsLmd
                    public final void onChanged(Object obj) {
                        H8UuVVi.mTWLV(this.njNibPNp, iVerticalCallbackListener, context, (Pair) obj);
                    }
                };
                dealOfferViewModelIvfTYNl.nTsRtF9();
                androidx.lifecycle.AfGFIA scratchCardListEvent = dealOfferViewModelIvfTYNl.getScratchCardListEvent();
                if (scratchCardListEvent != null) {
                    scratchCardListEvent.observeForever(rNKsLmd);
                }
                androidx.lifecycle.RNKsLmd rNKsLmd2 = new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.helper.Jg4Z0Io9
                    @Override // androidx.lifecycle.RNKsLmd
                    public final void onChanged(Object obj) {
                        H8UuVVi.rJCQt16(this.njNibPNp, iVerticalCallbackListener, ((Integer) obj).intValue());
                    }
                };
                dealOfferViewModelIvfTYNl.lJEvO();
                androidx.lifecycle.AfGFIA scratchCardListErrorEvent = dealOfferViewModelIvfTYNl.getScratchCardListErrorEvent();
                if (scratchCardListErrorEvent != null) {
                    scratchCardListErrorEvent.observeForever(rNKsLmd2);
                    return iSMxPLer;
                }
            } else {
                Context applicationContext2 = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getApplicationContext();
                if (iVerticalCallbackListener != null) {
                    Intrinsics.checkNotNull(applicationContext2);
                    gOqrBax(iVerticalCallbackListener, applicationContext2, context);
                    return iSMxPLer;
                }
            }
        } catch (Exception e10) {
            String TAG = this.zDWsfFRp;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a(TAG, "getScratchCardCount: unexpected exception while fetching scratch card count", e10);
        }
        return iSMxPLer;
    }

    public final int z3luKc(VaiTyLF context, IVerticalCallbackListener iVerticalCallbackListener, Context context2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iVerticalCallbackListener, "iVerticalCallbackListener");
        return yxejkub(context, iVerticalCallbackListener, context2);
    }
}
