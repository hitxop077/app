package net.one97.paytm.profilecard.viewmodel;

import android.content.Context;
import androidx.lifecycle.AfGFIA;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.profilecard.entity.GU39Hcg;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.SFVerticalErrorModel;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static MY3jR q1ORKN;
    public AfGFIA aXYSYCVY;
    public boolean dUI84;
    public net.one97.paytm.profilecard.entity.LNd998w eLbhX59K;
    public final Context eszJ2B0a;
    public String ivfTYNl;
    public boolean oZ7qYn;
    public String osx7Pl0E;
    public boolean rjljd6i;
    public String zDWsfFRp;
    public static final C1944MY3jR zPJpxWz = new C1944MY3jR(null);
    public static final int qLLw0g = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[net.one97.paytm.profilecard.entity.XbU7b.values().length];
            try {
                iArr[net.one97.paytm.profilecard.entity.XbU7b.MT_PROFILE_CARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class LNd998w implements p472pd.MY3jR {
        public final /* synthetic */ Context aXYSYCVY;

        public LNd998w(Context context) {
            this.aXYSYCVY = context;
        }

        @Override // p472pd.MY3jR
        public void eszJ2B0a(GU39Hcg userMTData) {
            Intrinsics.checkNotNullParameter(userMTData, "userMTData");
            MY3jR.this.eLbhX59K.nyeBEo(userMTData.osx7Pl0E());
            MY3jR.this.eLbhX59K.jAM6dcNA(userMTData.aXYSYCVY());
            MY3jR.this.eLbhX59K.n84TFkA9(userMTData.eLbhX59K());
            MY3jR.this.eLbhX59K.mK94T(userMTData.zDWsfFRp());
            MY3jR.this.eLbhX59K.rJCQt16(userMTData.eszJ2B0a());
            if (StringsKt.isBlank(userMTData.ivfTYNl())) {
                MY3jR.this.eLbhX59K.wtGiK9b(p497q7.LNd998w.fk0tr(this.aXYSYCVY));
                MY3jR.this.eLbhX59K.rtsRj(false);
            } else {
                MY3jR.this.eLbhX59K.wtGiK9b(userMTData.ivfTYNl());
                MY3jR.this.eLbhX59K.rtsRj(true);
            }
            if (userMTData.oZ7qYn()) {
                p740yc.RFQ3AA8.aXYSYCVY().sendCustomGTMEvents(this.aXYSYCVY, MY3jR.this.osx7Pl0E, "showqr_internet_yes_MT_retry", "", null, MY3jR.this.zDWsfFRp, MY3jR.this.ivfTYNl);
                MY3jR.this.eLbhX59K.c1pvtY(net.one97.paytm.profilecard.entity.RFQ3AA8.DEFAULT);
            } else if (userMTData.rjljd6i()) {
                if (userMTData.dUI84()) {
                    MY3jR.this.eLbhX59K.c1pvtY(net.one97.paytm.profilecard.entity.RFQ3AA8.SHOW_QR);
                } else {
                    MY3jR.this.eLbhX59K.c1pvtY(net.one97.paytm.profilecard.entity.RFQ3AA8.LINK_BANK);
                }
            } else if (userMTData.zPJpxWz()) {
                MY3jR.this.eLbhX59K.c1pvtY(net.one97.paytm.profilecard.entity.RFQ3AA8.ACTIVATE_ACCOUNT);
            } else {
                MY3jR.this.eLbhX59K.c1pvtY(net.one97.paytm.profilecard.entity.RFQ3AA8.LINK_BANK);
            }
            MY3jR.this.oZ7qYn = true;
            MY3jR.this.jdF33N();
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.profilecard.viewmodel.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1944MY3jR {
        public /* synthetic */ C1944MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a(Context app2) {
            Intrinsics.checkNotNullParameter(app2, "app");
            MY3jR.q1ORKN = MY3jR.q1ORKN != null ? MY3jR.q1ORKN : new MY3jR(app2);
            MY3jR mY3jR = MY3jR.q1ORKN;
            if (mY3jR != null) {
                return mY3jR;
            }
            throw new IllegalStateException("ProfileCardSingleton not initialized");
        }

        public C1944MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ String $storefrontUiType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String str, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$storefrontUiType = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new N1vNRFSd(this.$storefrontUiType, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MY3jR mY3jR = MY3jR.this;
                Context applicationContext = mY3jR.rtsRj().getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                mY3jR.jAM6dcNA(applicationContext, net.one97.paytm.profilecard.entity.XbU7b.MT_PROFILE_CARD, this.$storefrontUiType);
                MY3jR mY3jR2 = MY3jR.this;
                this.label = 1;
                if (mY3jR2.rJCQt16(this) == coroutine_suspended) {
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
    /* JADX INFO: loaded from: classes3.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.profilecard.viewmodel.MY3jR$RFQ3AA8$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1945MY3jR implements IVerticalCallbackListener {
            public final /* synthetic */ MY3jR eszJ2B0a;

            public C1945MY3jR(MY3jR mY3jR) {
                this.eszJ2B0a = mY3jR;
            }

            @Override // net.one97.storefront.listeners.IVerticalCallbackListener
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Pair data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.eszJ2B0a.eLbhX59K.bsO5Vo((String) data.getSecond());
                this.eszJ2B0a.eLbhX59K.sMxPLer(((Number) data.getFirst()).intValue());
                this.eszJ2B0a.rjljd6i = true;
                this.eszJ2B0a.jdF33N();
            }

            @Override // net.one97.storefront.listeners.IVerticalCallbackListener
            public void onError(SFVerticalErrorModel errorModel) {
                Intrinsics.checkNotNullParameter(errorModel, "errorModel");
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p740yc.RFQ3AA8.aXYSYCVY().eImdmIyv(new C1945MY3jR(MY3jR.this));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (MY3jR.this.oZ7qYn && MY3jR.this.rjljd6i) {
                    MY3jR.this.aXYSYCVY.postValue(MY3jR.this.eLbhX59K);
                    MY3jR.this.rjljd6i = false;
                }
                if (MY3jR.this.eLbhX59K.dUI84() == yc.AAnYcst.W7Cnq5.ACCOUNT_PHONE_NUMBER.getValue() && MY3jR.this.dUI84) {
                    MY3jR.this.dUI84 = false;
                    MY3jR.this.rjljd6i = false;
                    MY3jR mY3jR = MY3jR.this;
                    this.label = 1;
                    if (mY3jR.rJCQt16(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    public MY3jR(Context app2) {
        Intrinsics.checkNotNullParameter(app2, "app");
        this.eszJ2B0a = app2;
        this.aXYSYCVY = new AfGFIA();
        this.eLbhX59K = new net.one97.paytm.profilecard.entity.LNd998w(null, null, null, null, null, null, null, 0, null, false, null, null, 4095, null);
        this.zDWsfFRp = "";
        this.ivfTYNl = "";
        this.osx7Pl0E = "";
        this.dUI84 = true;
    }

    public static /* synthetic */ void eImdmIyv(MY3jR mY3jR, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        mY3jR.c1pvtY(str);
    }

    public static /* synthetic */ void n84TFkA9(MY3jR mY3jR, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        mY3jR.oyaOvpOs(z10, str);
    }

    public final AfGFIA bsO5Vo() {
        return this.aXYSYCVY;
    }

    public final void c1pvtY(String str) {
        String strZDWsfFRp = this.eLbhX59K.zDWsfFRp();
        List listUYRSwDm = this.eLbhX59K.uYRSwDm();
        net.one97.paytm.profilecard.entity.LNd998w lNd998w = new net.one97.paytm.profilecard.entity.LNd998w(null, null, null, null, null, null, null, 0, null, false, null, null, 4095, null);
        this.eLbhX59K = lNd998w;
        lNd998w.gA0EO(listUYRSwDm);
        this.eLbhX59K.oyaOvpOs(strZDWsfFRp);
        this.oZ7qYn = false;
        this.rjljd6i = false;
        n84TFkA9(this, false, str, 1, null);
    }

    public final void eTQUrp(String str) {
        if (str != null) {
            this.eLbhX59K.oyaOvpOs(str);
        }
    }

    public final void jAM6dcNA(Context context, net.one97.paytm.profilecard.entity.XbU7b profileDataProvider, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(profileDataProvider, "profileDataProvider");
        if (AAnYcst.eszJ2B0a[profileDataProvider.ordinal()] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        p740yc.RFQ3AA8.eLbhX59K().qLLw0g(context, new LNd998w(context), net.one97.paytm.profilecard.entity.XbU7b.MT_PROFILE_CARD, str, false);
    }

    public final void jdF33N() {
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new XbU7b(null), 3, null);
    }

    public final void mK94T(String screenName, String eventCategory) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        this.zDWsfFRp = screenName;
        this.osx7Pl0E = eventCategory;
    }

    public final void mTWLV() {
        String strOsx7Pl0E = this.eLbhX59K.osx7Pl0E();
        int iDUI84 = this.eLbhX59K.dUI84();
        net.one97.paytm.profilecard.entity.LNd998w lNd998w = new net.one97.paytm.profilecard.entity.LNd998w(null, null, null, null, null, null, null, 0, null, false, null, null, 4095, null);
        this.eLbhX59K = lNd998w;
        lNd998w.bsO5Vo(strOsx7Pl0E);
        this.eLbhX59K.sMxPLer(iDUI84);
        q1ORKN = null;
    }

    public final void nyeBEo(List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.eLbhX59K.gA0EO(items);
    }

    public final void oyaOvpOs(boolean z10, String str) {
        this.oZ7qYn = false;
        this.rjljd6i = false;
        this.eLbhX59K.eImdmIyv(z10);
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(Q5YIo.eszJ2B0a())), null, null, new N1vNRFSd(str, null), 3, null);
    }

    public final Object rJCQt16(Continuation continuation) {
        Object objDUI84 = HicDZW.dUI84(Q5YIo.aXYSYCVY(), new RFQ3AA8(null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final Context rtsRj() {
        return this.eszJ2B0a;
    }

    public final net.one97.paytm.profilecard.entity.LNd998w sMxPLer() {
        return this.eLbhX59K;
    }

    public final void wtGiK9b(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.eLbhX59K.fk0tr(view);
    }
}
