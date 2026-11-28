package net.one97.paytm.vipcashback.utils;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.ScratchCardImagesList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class GMtmhHQ {
    public static final GMtmhHQ eszJ2B0a = new GMtmhHQ();
    public static kotlinx.coroutines.UjGBKKw aXYSYCVY = kotlinx.coroutines.Q5YIo.aXYSYCVY();
    public static final int eLbhX59K = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ boolean $isV4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(boolean z10, Activity activity, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$isV4 = z10;
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$isV4, this.$activity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            GMtmhHQ.eszJ2B0a.zDWsfFRp(this.$activity, this.$isV4 ? CommonMethods.eszJ2B0a.oFBLnx7() : CommonMethods.eszJ2B0a.zlPyDfl());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static /* synthetic */ void eLbhX59K(GMtmhHQ gMtmhHQ, Activity activity, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        gMtmhHQ.aXYSYCVY(activity, z10);
    }

    public final void aXYSYCVY(Activity activity, boolean z10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(aXYSYCVY), null, null, new MY3jR(z10, activity, null), 3, null);
    }

    public final void ivfTYNl(Activity activity, ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (str != null && str.length() > 0) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(activity), str, null, 2, null).gbFHS2(null, new AAnYcst(str));
            }
        }
    }

    public final void zDWsfFRp(Activity activity, ScratchCardImagesList scratchCardImagesList) {
        try {
            ivfTYNl(activity, scratchCardImagesList.getScratchCardList());
            ivfTYNl(activity, CollectionsKt.arrayListOf(scratchCardImagesList.getPostTxnDeal(), scratchCardImagesList.getGoldCard(), scratchCardImagesList.getDealCard(), scratchCardImagesList.getLockedCard(), scratchCardImagesList.getLuckyDrawCard(), scratchCardImagesList.getLuckyDrawTop(), scratchCardImagesList.getCollectibleBg(), scratchCardImagesList.getBonusRewardCard(), scratchCardImagesList.getSc_coins_img(), scratchCardImagesList.getSc_cashback_img(), scratchCardImagesList.getLockedLuckyMegaReward(), scratchCardImagesList.getLockedLuckyWithoutMegaReward(), scratchCardImagesList.getUnScratchLuckyMegaReward(), scratchCardImagesList.getUnScratchLuckyWithoutMegaReward()));
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements B7.RFQ3AA8 {
        public final /* synthetic */ String eszJ2B0a;

        public AAnYcst(String str) {
            this.eszJ2B0a = str;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            if (lNd998w != null) {
                lNd998w.name();
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }
    }
}
