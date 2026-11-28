package net.one97.paytm.flyout.repository;

import android.content.Context;
import android.net.Uri;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.homepage.utils.Lx1jI;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.utils.FileUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.view.viewmodel.HomeResponse;
import p502qd.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static final C1627MY3jR aXYSYCVY = new C1627MY3jR(null);
    public static final int eLbhX59K = 8;
    public static final String zDWsfFRp = MY3jR.class.getSimpleName();
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ SFContainer $sfManagerService;
        final /* synthetic */ String $url;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MY3jR this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, MY3jR mY3jR, SFContainer sFContainer, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$url = str;
            this.this$0 = mY3jR;
            this.$sfManagerService = sFContainer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$url, this.this$0, this.$sfManagerService, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0052  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            HomeResponse homeResponse;
            String strJAM6dcNA;
            HomeResponse homeResponseIvfTYNl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
            Uri uri = Uri.parse(this.$url);
            String lastPathSegment = uri != null ? uri.getLastPathSegment() : null;
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            N1vNRFSd.MY3jR mY3jR = N1vNRFSd.eszJ2B0a;
            String strRJCQt16 = n1vNRFSd.rJCQt16(lastPathSegment, mY3jR.eszJ2B0a());
            Lx1jI.MY3jR mY3jR2 = Lx1jI.ivfTYNl;
            if (mY3jR2.bsO5Vo()) {
                if (strRJCQt16 != null) {
                    homeResponseIvfTYNl = net.one97.paytm.homepage.utils.N1vNRFSd.eszJ2B0a.ivfTYNl(this.this$0.eszJ2B0a, new N1vNRFSd().oyaOvpOs(strRJCQt16));
                    if (!mY3jR2.sMxPLer(homeResponseIvfTYNl)) {
                        homeResponseIvfTYNl = null;
                    }
                } else {
                    homeResponseIvfTYNl = null;
                }
                if (homeResponseIvfTYNl != null) {
                    MY3jR mY3jR3 = this.this$0;
                    SFContainer sFContainer = this.$sfManagerService;
                    LogUtils.d(MY3jR.zDWsfFRp, "Valid Data found in file -> " + (strRJCQt16 != null ? new N1vNRFSd().oyaOvpOs(strRJCQt16) : null));
                    homeResponseIvfTYNl.setDataSource(mY3jR2.zPJpxWz());
                    mY3jR3.ivfTYNl(homeResponseIvfTYNl, sFContainer, qLaNltKD);
                    return Unit.INSTANCE;
                }
            }
            String strRJCQt17 = new N1vNRFSd().rJCQt16(lastPathSegment, mY3jR.eszJ2B0a());
            if (strRJCQt17 != null) {
                MY3jR mY3jR4 = this.this$0;
                if (Intrinsics.areEqual(strRJCQt17, "logout_flyout")) {
                    strJAM6dcNA = "json/flyout_logout_data.json";
                } else {
                    strJAM6dcNA = Intrinsics.areEqual(strRJCQt17, "logout_flyout_dark") ? "json/flyout_logout_data_dark.json" : new N1vNRFSd().jAM6dcNA(strRJCQt17);
                }
                homeResponse = (HomeResponse) FileUtils.readFromAsset(mY3jR4.eszJ2B0a, strJAM6dcNA, HomeResponse.class);
            } else {
                homeResponse = null;
            }
            if (homeResponse == null) {
                return Unit.INSTANCE;
            }
            MY3jR mY3jR5 = this.this$0;
            SFContainer sFContainer2 = this.$sfManagerService;
            LogUtils.d(MY3jR.zDWsfFRp, "Valid Data found in json -> " + (strRJCQt17 != null ? new N1vNRFSd().jAM6dcNA(strRJCQt17) : null));
            homeResponse.setDataSource(mY3jR2.rjljd6i());
            mY3jR5.ivfTYNl(homeResponse, sFContainer2, qLaNltKD);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.flyout.repository.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1627MY3jR {
        public /* synthetic */ C1627MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1627MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ HomeResponse $response;
        final /* synthetic */ String $storefrontUiType;
        final /* synthetic */ String $url;
        int label;
        final /* synthetic */ MY3jR this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, HomeResponse homeResponse, MY3jR mY3jR, String str2, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$url = str;
            this.$response = homeResponse;
            this.this$0 = mY3jR;
            this.$storefrontUiType = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$url, this.$response, this.this$0, this.$storefrontUiType, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            new N1vNRFSd().sMxPLer(this.$url, this.$response, this.this$0.eszJ2B0a, this.$storefrontUiType);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MY3jR(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    public final void ivfTYNl(HomeResponse homeResponse, SFContainer sFContainer, QLaNltKD qLaNltKD) {
        sFContainer.getSanitizedResponse(homeResponse, true, qLaNltKD);
    }

    public void osx7Pl0E(String url, HomeResponse homeResponse, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        LogUtils.d(zDWsfFRp, "Going to save last successResponse");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new RFQ3AA8(url, homeResponse, this, str, null), 3, null);
    }

    public Object zDWsfFRp(String str, SFContainer sFContainer, String str2, Continuation continuation) {
        return HicDZW.dUI84(Q5YIo.aXYSYCVY(), new AAnYcst(str, this, sFContainer, null), continuation);
    }
}
