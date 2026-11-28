package net.one97.paytm.upi.common.util;

import Ij.UpiAvailabilityRespDetails;
import Ij.UpiMultiPspAvailabilityModel;
import Mj.UpiBankPspDetail;
import Mj.UpiCmIdDetails;
import Mj.UpiMultiPspBankAccount;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiSinglePspBankAccount;
import Mj.UpiVpaDetails;
import android.content.Context;
import android.text.TextUtils;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CWlPQz9u;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.upi.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class VI3TfJlk {
    public static final AAnYcst eLbhX59K = new AAnYcst(null);
    public static volatile VI3TfJlk zDWsfFRp;
    public net.one97.paytm.pluginupi.common.repository.N1vNRFSd aXYSYCVY;
    public Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VI3TfJlk aXYSYCVY(Context context) {
            VI3TfJlk vI3TfJlkEszJ2B0a;
            Intrinsics.checkNotNullParameter(context, "context");
            VI3TfJlk vI3TfJlk = VI3TfJlk.zDWsfFRp;
            if (vI3TfJlk != null) {
                return vI3TfJlk;
            }
            synchronized (this) {
                vI3TfJlkEszJ2B0a = VI3TfJlk.zDWsfFRp;
                if (vI3TfJlkEszJ2B0a == null) {
                    vI3TfJlkEszJ2B0a = VI3TfJlk.eLbhX59K.eszJ2B0a(context);
                    VI3TfJlk.zDWsfFRp = vI3TfJlkEszJ2B0a;
                }
            }
            return vI3TfJlkEszJ2B0a;
        }

        public final VI3TfJlk eszJ2B0a(Context context) {
            return new VI3TfJlk(context);
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ kotlinx.coroutines.channels.JmXmcSi eszJ2B0a;

        public GU39Hcg(kotlinx.coroutines.channels.JmXmcSi jmXmcSi) {
            this.eszJ2B0a = jmXmcSi;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            if (sFMiYa == null || !(sFMiYa instanceof UpiMultiPspAvailabilityModel)) {
                kotlinx.coroutines.channels.Lx1jI.rjljd6i(this.eszJ2B0a.eLbhX59K(new net.one97.paytm.pluginupi.common.network.N1vNRFSd("Profile Avail failed", new Throwable("Profile Avail failed"))));
            } else if (StringsKt.equals("success", ((UpiMultiPspAvailabilityModel) sFMiYa).getStatus(), true)) {
                kotlinx.coroutines.channels.Lx1jI.rjljd6i(this.eszJ2B0a.eLbhX59K(sFMiYa));
            } else {
                kotlinx.coroutines.channels.Lx1jI.rjljd6i(this.eszJ2B0a.eLbhX59K(new net.one97.paytm.pluginupi.common.network.N1vNRFSd("Profile Avail failed", new Throwable("Profile Avail failed"))));
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            kotlinx.coroutines.channels.Lx1jI.rjljd6i(this.eszJ2B0a.eLbhX59K(n1vNRFSd));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ MY3jR $pCallback;
        final /* synthetic */ String $screenName;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ String gmzPK;
            public final /* synthetic */ VI3TfJlk njNibPNp;
            public final /* synthetic */ MY3jR vo5p9AUA;

            public MY3jR(VI3TfJlk vI3TfJlk, MY3jR mY3jR, String str) {
                this.njNibPNp = vI3TfJlk;
                this.vo5p9AUA = mY3jR;
                this.gmzPK = str;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                if (obj instanceof net.one97.paytm.pluginupi.common.network.N1vNRFSd) {
                    net.one97.paytm.pluginupi.common.model.ZKBAd zKBAdBsO5Vo = this.njNibPNp.bsO5Vo();
                    if (zKBAdBsO5Vo != null) {
                        O0DWnU.zDWsfFRp("QRCode", "avail cache fail");
                        this.vo5p9AUA.eszJ2B0a(zKBAdBsO5Vo);
                    } else {
                        O0DWnU.zDWsfFRp("QRCode", "avail fail");
                        this.njNibPNp.eTQUrp(true);
                        this.vo5p9AUA.eszJ2B0a(this.njNibPNp.jAM6dcNA());
                    }
                } else if (obj instanceof net.one97.paytm.pluginupi.common.model.SFMiYa) {
                    Boolean boolZPJpxWz = this.njNibPNp.zPJpxWz((net.one97.paytm.pluginupi.common.model.SFMiYa) obj);
                    if (Intrinsics.areEqual(boolZPJpxWz, Boxing.boxBoolean(true))) {
                        O0DWnU.zDWsfFRp("QRCode", "upi user true");
                        this.njNibPNp.rjljd6i(this.gmzPK, this.vo5p9AUA, (UpiMultiPspAvailabilityModel) obj);
                    } else if (Intrinsics.areEqual(boolZPJpxWz, Boxing.boxBoolean(false))) {
                        O0DWnU.zDWsfFRp("QRCode", "upi user false");
                        this.vo5p9AUA.eszJ2B0a(this.njNibPNp.oyaOvpOs());
                    } else {
                        if (boolZPJpxWz != null) {
                            throw new NoWhenBranchMatchedException();
                        }
                        O0DWnU.zDWsfFRp("QRCode", "avail fail");
                        this.njNibPNp.eTQUrp(true);
                        this.vo5p9AUA.eszJ2B0a(this.njNibPNp.jAM6dcNA());
                    }
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String str, MY3jR mY3jR, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$screenName = str;
            this.$pCallback = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VI3TfJlk.this.new LNd998w(this.$screenName, this.$pCallback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.HicDZW hicDZWUYRSwDm = VI3TfJlk.this.uYRSwDm(this.$screenName);
                    MY3jR mY3jR = new MY3jR(VI3TfJlk.this, this.$pCallback, this.$screenName);
                    this.label = 1;
                    if (hicDZWUYRSwDm.collect(mY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e10) {
                O0DWnU.zDWsfFRp("QRCode", "avail exception");
                net.one97.paytm.pluginupi.common.utils.AAnYcst.aXYSYCVY(VI3TfJlk.this.rtsRj(), e10, "UpiQRCodeHelper.fetchProfileAvail", "profile_avail_collect_failed", net.one97.paytm.pluginupi.common.utils.AAnYcst.MY3jR.HIGH);
                VI3TfJlk.this.eTQUrp(true);
                this.$pCallback.eszJ2B0a(VI3TfJlk.this.jAM6dcNA());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(net.one97.paytm.pluginupi.common.model.ZKBAd zKBAd);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ String $screenName;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String str, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$screenName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = VI3TfJlk.this.new N1vNRFSd(this.$screenName, continuation);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.channels.JmXmcSi jmXmcSi = (kotlinx.coroutines.channels.JmXmcSi) this.L$0;
                net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd = VI3TfJlk.this.aXYSYCVY;
                if (n1vNRFSd == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("upiRegistrationRepository");
                    n1vNRFSd = null;
                }
                GU39Hcg gU39HcgNyeBEo = VI3TfJlk.this.nyeBEo(jmXmcSi);
                String str = this.$screenName;
                n1vNRFSd.uTIfLNK0(gU39HcgNyeBEo, str, str);
                Function0 function0 = new Function0() { // from class: net.one97.paytm.upi.common.util.Gyx10a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (kotlinx.coroutines.channels.O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ MY3jR $pCallback;
        final /* synthetic */ String $screenName;
        final /* synthetic */ UpiMultiPspAvailabilityModel $upiAvailResponse;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ UpiMultiPspAvailabilityModel gmzPK;
            public final /* synthetic */ VI3TfJlk njNibPNp;
            public final /* synthetic */ MY3jR vo5p9AUA;

            public MY3jR(VI3TfJlk vI3TfJlk, MY3jR mY3jR, UpiMultiPspAvailabilityModel upiMultiPspAvailabilityModel) {
                this.njNibPNp = vI3TfJlk;
                this.vo5p9AUA = mY3jR;
                this.gmzPK = upiMultiPspAvailabilityModel;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                UpiMultiPspAvailabilityModel upiMultiPspAvailabilityModel;
                if (obj instanceof net.one97.paytm.pluginupi.common.network.N1vNRFSd) {
                    if (this.njNibPNp.bsO5Vo() == null) {
                        this.njNibPNp.eTQUrp(true);
                        this.vo5p9AUA.eszJ2B0a(this.njNibPNp.jAM6dcNA());
                    }
                } else if (obj instanceof net.one97.paytm.pluginupi.common.model.ZKBAd) {
                    if (this.njNibPNp.sMxPLer() && (upiMultiPspAvailabilityModel = this.gmzPK) != null) {
                        net.one97.paytm.pluginupi.common.model.ZKBAd zKBAd = (net.one97.paytm.pluginupi.common.model.ZKBAd) obj;
                        UpiAvailabilityRespDetails response = upiMultiPspAvailabilityModel.getResponse();
                        zKBAd.setUpiUser(Boxing.boxBoolean(response != null ? response.isUpiUser() : false));
                        zKBAd.setRetry(Boxing.boxBoolean(this.njNibPNp.sMxPLer()));
                    }
                    this.vo5p9AUA.eszJ2B0a((net.one97.paytm.pluginupi.common.model.ZKBAd) obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, MY3jR mY3jR, UpiMultiPspAvailabilityModel upiMultiPspAvailabilityModel, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$screenName = str;
            this.$pCallback = mY3jR;
            this.$upiAvailResponse = upiMultiPspAvailabilityModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VI3TfJlk.this.new RFQ3AA8(this.$screenName, this.$pCallback, this.$upiAvailResponse, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.HicDZW hicDZWMTWLV = VI3TfJlk.this.mTWLV(this.$screenName);
                    MY3jR mY3jR = new MY3jR(VI3TfJlk.this, this.$pCallback, this.$upiAvailResponse);
                    this.label = 1;
                    if (hicDZWMTWLV.collect(mY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e10) {
                net.one97.paytm.pluginupi.common.utils.AAnYcst.aXYSYCVY(VI3TfJlk.this.rtsRj(), e10, "UpiQRCodeHelper.askProfileForQRCode", "profile_qr_generation_failed", net.one97.paytm.pluginupi.common.utils.AAnYcst.MY3jR.HIGH);
                VI3TfJlk.this.eTQUrp(true);
                this.$pCallback.eszJ2B0a(VI3TfJlk.this.jAM6dcNA());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ kotlinx.coroutines.channels.JmXmcSi aXYSYCVY;

        public W7Cnq5(kotlinx.coroutines.channels.JmXmcSi jmXmcSi) {
            this.aXYSYCVY = jmXmcSi;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            if (sFMiYa == null || !(sFMiYa instanceof UpiMultiPspProfileResponse)) {
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd("QR Data not found..", new Throwable("QR Data not found.."));
                O0DWnU.eszJ2B0a("QRCode", "[Callback] Success -> " + n1vNRFSd);
                kotlinx.coroutines.channels.Lx1jI.rjljd6i(this.aXYSYCVY.eLbhX59K(n1vNRFSd));
                return;
            }
            net.one97.paytm.pluginupi.common.model.ZKBAd zKBAdEImdmIyv = VI3TfJlk.this.eImdmIyv((UpiMultiPspProfileResponse) sFMiYa);
            if (zKBAdEImdmIyv != null) {
                kotlinx.coroutines.channels.Lx1jI.rjljd6i(this.aXYSYCVY.eLbhX59K(zKBAdEImdmIyv));
                return;
            }
            kotlinx.coroutines.channels.JmXmcSi jmXmcSi = this.aXYSYCVY;
            VI3TfJlk vI3TfJlk = VI3TfJlk.this;
            O0DWnU.eszJ2B0a("QRCode", " Callback fallback ");
            kotlinx.coroutines.channels.Lx1jI.rjljd6i(jmXmcSi.eLbhX59K(vI3TfJlk.jAM6dcNA()));
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            kotlinx.coroutines.channels.JmXmcSi jmXmcSi = this.aXYSYCVY;
            if (n1vNRFSd == null) {
                n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            }
            kotlinx.coroutines.channels.Lx1jI.rjljd6i(jmXmcSi.eLbhX59K(n1vNRFSd));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ String $screenName;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(String str, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$screenName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            XbU7b xbU7b = VI3TfJlk.this.new XbU7b(this.$screenName, continuation);
            xbU7b.L$0 = obj;
            return xbU7b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.channels.JmXmcSi jmXmcSi = (kotlinx.coroutines.channels.JmXmcSi) this.L$0;
                net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd = VI3TfJlk.this.aXYSYCVY;
                if (n1vNRFSd == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("upiRegistrationRepository");
                    n1vNRFSd = null;
                }
                W7Cnq5 w7Cnq5MK94T = VI3TfJlk.this.mK94T(jmXmcSi);
                String str = this.$screenName;
                n1vNRFSd.oZ7qYn(w7Cnq5MK94T, str, str);
                Function0 function0 = new Function0() { // from class: net.one97.paytm.upi.common.util.NUIvmoc
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (kotlinx.coroutines.channels.O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public VI3TfJlk(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.eszJ2B0a = mContext;
    }

    public final net.one97.paytm.pluginupi.common.model.ZKBAd bsO5Vo() {
        try {
            net.one97.paytm.pluginupi.common.utils.QLaNltKD.MY3jR mY3jR = net.one97.paytm.pluginupi.common.utils.QLaNltKD.eszJ2B0a;
            Context applicationContext = this.eszJ2B0a.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            String strBsO5Vo = mY3jR.aXYSYCVY(applicationContext).bsO5Vo("upi_plugin_profile_info", "", false);
            if (strBsO5Vo != null && !StringsKt.isBlank(strBsO5Vo)) {
                O0DWnU.eszJ2B0a("QRCode", "[CACHE] => " + strBsO5Vo);
                return eImdmIyv((UpiMultiPspProfileResponse) new Gson().fromJson(strBsO5Vo, UpiMultiPspProfileResponse.class));
            }
            return null;
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.AAnYcst.aXYSYCVY(this.eszJ2B0a, e10, "UpiQRCodeHelper.isCacheProfileDataExist", "gson_parse_cached_profile_failed", net.one97.paytm.pluginupi.common.utils.AAnYcst.MY3jR.HIGH);
            return null;
        }
    }

    public final boolean c1pvtY() {
        Context context = this.eszJ2B0a;
        return Vj.MY3jR.rjljd6i(context, Vj.MY3jR.aXYSYCVY(context, null)).rjljd6i();
    }

    public final net.one97.paytm.pluginupi.common.model.ZKBAd eImdmIyv(UpiMultiPspProfileResponse upiMultiPspProfileResponse) {
        UpiRespDetails upiRespDetails;
        UpiProfileDetail upiProfileDetail;
        ArrayList arrayList;
        UpiVpaDetails upiVpaDetails;
        String defaultAccRefId;
        if (upiMultiPspProfileResponse != null && (upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails()) != null && (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) != null) {
            ArrayList<UpiVpaDetails> upiVpaDetails2 = upiProfileDetail.getUpiVpaDetails();
            if (upiVpaDetails2 == null || upiVpaDetails2.isEmpty()) {
                O0DWnU.eszJ2B0a("QRCode", "[QRCodeHelper] No instrument available");
                return null;
            }
            List<UpiMultiPspBankAccount> accountListExceptCCAndCL = upiProfileDetail.getAccountListExceptCCAndCL();
            if (accountListExceptCCAndCL == null || accountListExceptCCAndCL.isEmpty()) {
                O0DWnU.eszJ2B0a("QRCode", "[QRCodeHelper] Other instrument [CC/CreditLine]");
                return q1ORKN(upiProfileDetail);
            }
            ArrayList<UpiVpaDetails> upiVpaDetails3 = upiProfileDetail.getUpiVpaDetails();
            boolean z10 = false;
            if (upiVpaDetails3 != null) {
                arrayList = new ArrayList();
                for (Object obj : upiVpaDetails3) {
                    Boolean boolIsPrimary = ((UpiVpaDetails) obj).isPrimary();
                    if (boolIsPrimary != null ? boolIsPrimary.booleanValue() : false) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            if (upiProfileDetail.getUpiVpaDetails().size() == 0) {
                return jAM6dcNA();
            }
            Integer numValueOf = arrayList != null ? Integer.valueOf(arrayList.size()) : null;
            Intrinsics.checkNotNull(numValueOf);
            if (numValueOf.intValue() > 0) {
                upiVpaDetails = (UpiVpaDetails) arrayList.get(0);
            } else {
                UpiVpaDetails upiVpaDetails4 = upiProfileDetail.getUpiVpaDetails().get(0);
                Intrinsics.checkNotNullExpressionValue(upiVpaDetails4, "get(...)");
                upiVpaDetails = upiVpaDetails4;
            }
            if (upiVpaDetails == null || (defaultAccRefId = upiVpaDetails.getDefaultAccRefId()) == null) {
                defaultAccRefId = "";
            }
            UpiSinglePspBankAccount singlePspInstrumentByAccRefId = upiProfileDetail.getSinglePspInstrumentByAccRefId(defaultAccRefId);
            ArrayList<UpiMultiPspBankAccount> upiMultiPspBankAccounts = upiProfileDetail.getUpiMultiPspBankAccounts();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : upiMultiPspBankAccounts) {
                if (Intrinsics.areEqual(((UpiMultiPspBankAccount) obj2).getMaskedAccountNumber(), singlePspInstrumentByAccRefId != null ? singlePspInstrumentByAccRefId.getMaskedAccountNumber() : null)) {
                    arrayList2.add(obj2);
                }
            }
            if (arrayList2.isEmpty()) {
                return q1ORKN(upiProfileDetail);
            }
            Map<String, UpiBankPspDetail> pspWiseLinkedDetails = ((UpiMultiPspBankAccount) arrayList2.get(0)).getPspWiseLinkedDetails();
            if (pspWiseLinkedDetails != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, UpiBankPspDetail> entry : pspWiseLinkedDetails.entrySet()) {
                    if (StringsKt.equals(entry.getValue().getMpinSet(), "Y", true)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                z10 = !linkedHashMap.isEmpty();
            }
            O0DWnU.eszJ2B0a("QRCode", "[PROFILE] => [CASA]: " + upiProfileDetail.getUpiMultiPspBankAccounts().size() + ", [PAYTM]: " + upiProfileDetail.getUpiMultiPspBankAccounts().size());
            String name = upiVpaDetails != null ? upiVpaDetails.getName() : null;
            if (name != null) {
                String maskedAccountNumber = singlePspInstrumentByAccRefId != null ? singlePspInstrumentByAccRefId.getMaskedAccountNumber() : null;
                if (maskedAccountNumber != null) {
                    try {
                        Intrinsics.checkNotNullExpressionValue(maskedAccountNumber.substring(maskedAccountNumber.length() - 4), "substring(...)");
                    } catch (Exception unused) {
                    }
                }
                Boolean bool = Boolean.TRUE;
                return new net.one97.paytm.pluginupi.common.model.ZKBAd(bool, bool, name, singlePspInstrumentByAccRefId != null ? singlePspInstrumentByAccRefId.getBank() : null, singlePspInstrumentByAccRefId != null ? singlePspInstrumentByAccRefId.getLogoUrl() : null, upiVpaDetails != null ? upiVpaDetails.getQrData() : null, maskedAccountNumber, rJCQt16(upiProfileDetail.getUpiCmIdDetails()), Boolean.valueOf(z10), Boolean.FALSE, upiVpaDetails != null ? upiVpaDetails.getDefaultAccRefId() : null);
            }
        }
        O0DWnU.eszJ2B0a("QRCode", "[QRCodeHelper] Failed for Qr Data");
        return null;
    }

    public final void eTQUrp(boolean z10) {
        net.one97.paytm.pluginupi.common.utils.VVpVRy.sVizei(this.eszJ2B0a, Boolean.valueOf(z10));
    }

    public final net.one97.paytm.pluginupi.common.model.ZKBAd jAM6dcNA() {
        return new net.one97.paytm.pluginupi.common.model.ZKBAd(null, null, null, null, null, null, null, null, null, Boolean.valueOf(sMxPLer()), null, 16, null);
    }

    public final W7Cnq5 mK94T(kotlinx.coroutines.channels.JmXmcSi jmXmcSi) {
        return new W7Cnq5(jmXmcSi);
    }

    public final kotlinx.coroutines.flow.HicDZW mTWLV(String str) {
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new XbU7b(str, null));
    }

    public final void n84TFkA9() {
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN;
        Context context = this.eszJ2B0a;
        this.aXYSYCVY = mY3jR.aXYSYCVY(context, Vj.MY3jR.aXYSYCVY(context, null));
    }

    public final GU39Hcg nyeBEo(kotlinx.coroutines.channels.JmXmcSi jmXmcSi) {
        return new GU39Hcg(jmXmcSi);
    }

    public final net.one97.paytm.pluginupi.common.model.ZKBAd oyaOvpOs() {
        return new net.one97.paytm.pluginupi.common.model.ZKBAd(Boolean.valueOf(c1pvtY()), null, null, null, null, null, null, null, null, Boolean.valueOf(sMxPLer()), null, 16, null);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    public final net.one97.paytm.pluginupi.common.model.ZKBAd q1ORKN(UpiProfileDetail instrumentDetails) {
        UpiVpaDetails upiVpaDetails;
        Object next;
        boolean z10;
        Intrinsics.checkNotNullParameter(instrumentDetails, "instrumentDetails");
        ArrayList<UpiVpaDetails> upiVpaDetails2 = instrumentDetails.getUpiVpaDetails();
        if (upiVpaDetails2 != null) {
            Iterator<T> it2 = upiVpaDetails2.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                UpiVpaDetails upiVpaDetails3 = (UpiVpaDetails) next;
                Boolean boolIsPrimary = upiVpaDetails3.isPrimary();
                if (boolIsPrimary != null ? boolIsPrimary.booleanValue() : false) {
                    String name = upiVpaDetails3.getName();
                    if (name == null || StringsKt.isBlank(name)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                } else {
                    z10 = false;
                }
            } while (!z10);
            upiVpaDetails = (UpiVpaDetails) next;
        } else {
            upiVpaDetails = null;
        }
        boolean z11 = instrumentDetails.getAccountListExceptCCAndCL().size() > 0;
        if (upiVpaDetails == null) {
            return null;
        }
        Boolean boolValueOf = Boolean.valueOf(c1pvtY());
        Boolean boolValueOf2 = Boolean.valueOf(z11);
        String name2 = upiVpaDetails.getName();
        String qrData = upiVpaDetails.getQrData();
        Boolean bool = Boolean.FALSE;
        return new net.one97.paytm.pluginupi.common.model.ZKBAd(boolValueOf, boolValueOf2, name2, null, null, qrData, null, null, bool, bool, upiVpaDetails.getDefaultAccRefId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final net.one97.paytm.pluginupi.common.model.ZKBAd qLLw0g(Context context) {
        VI3TfJlk vI3TfJlk;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            net.one97.paytm.pluginupi.common.utils.QLaNltKD.MY3jR mY3jR = net.one97.paytm.pluginupi.common.utils.QLaNltKD.eszJ2B0a;
            if (!mY3jR.eLbhX59K(context, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).qLLw0g("upi_plugin_is_upi_user", false, false)) {
                return new net.one97.paytm.pluginupi.common.model.ZKBAd(Boolean.FALSE, null, null, null, null, null, null, null, null, Boolean.valueOf(sMxPLer()), null, 16, null);
            }
            String str = "upi_plugin_profile_info";
            String strBsO5Vo = mY3jR.aXYSYCVY(context).bsO5Vo("upi_plugin_profile_info", "", false);
            try {
                if (strBsO5Vo == null || StringsKt.isBlank(strBsO5Vo)) {
                    return jAM6dcNA();
                }
                O0DWnU.eszJ2B0a("QRCode", "[CACHE] => " + strBsO5Vo);
                net.one97.paytm.pluginupi.common.model.ZKBAd zKBAdEImdmIyv = eImdmIyv((UpiMultiPspProfileResponse) new Gson().fromJson(strBsO5Vo, UpiMultiPspProfileResponse.class));
                return zKBAdEImdmIyv == null ? jAM6dcNA() : zKBAdEImdmIyv;
            } catch (Exception e10) {
                e = e10;
                vI3TfJlk = str;
                net.one97.paytm.pluginupi.common.utils.AAnYcst.aXYSYCVY(context, e, "UpiQRCodeHelper.checkLocalCacheIncaseSdkNotInit", "gson_parse_local_cache_profile_failed", net.one97.paytm.pluginupi.common.utils.AAnYcst.MY3jR.HIGH);
                return vI3TfJlk.jAM6dcNA();
            }
        } catch (Exception e11) {
            e = e11;
            vI3TfJlk = this;
        }
    }

    public final String rJCQt16(ArrayList arrayList) {
        String cmId;
        String cmId2;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            cmId = "";
            cmId2 = cmId;
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                UpiCmIdDetails upiCmIdDetails = (UpiCmIdDetails) next;
                if (StringsKt.equals(upiCmIdDetails.getStatus(), Mj.GU39Hcg.ACTIVE.getValue(), true)) {
                    if (StringsKt.equals(upiCmIdDetails.getCmIdType(), Mj.HicDZW.MOBILE.getValue(), true) && TextUtils.isEmpty(cmId) && (cmId = upiCmIdDetails.getCmId()) == null) {
                        cmId = "";
                    }
                    if (StringsKt.equals(upiCmIdDetails.getCmIdType(), Mj.HicDZW.NUMERICID.getValue(), true) && TextUtils.isEmpty(cmId2) && (cmId2 = upiCmIdDetails.getCmId()) == null) {
                        cmId2 = "";
                    }
                }
            }
        } else {
            cmId = "";
            cmId2 = cmId;
        }
        if (TextUtils.isEmpty(cmId)) {
            return !TextUtils.isEmpty(cmId2) ? cmId2 : "";
        }
        return cmId;
    }

    public final void rjljd6i(String str, MY3jR mY3jR, UpiMultiPspAvailabilityModel upiMultiPspAvailabilityModel) {
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        kotlinx.coroutines.HicDZW.eLbhX59K(YcaGN.eszJ2B0a(emptyCoroutineContext), emptyCoroutineContext, CWlPQz9u.DEFAULT, new RFQ3AA8(str, mY3jR, upiMultiPspAvailabilityModel, null));
    }

    public final Context rtsRj() {
        return this.eszJ2B0a;
    }

    public final boolean sMxPLer() {
        Boolean boolRtsRj = net.one97.paytm.pluginupi.common.utils.VVpVRy.rtsRj(this.eszJ2B0a);
        Intrinsics.checkNotNullExpressionValue(boolRtsRj, "getIsProfileAvailRetryEnable(...)");
        return boolRtsRj.booleanValue();
    }

    public final void uTIfLNK0(String str, MY3jR mY3jR) {
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        kotlinx.coroutines.HicDZW.eLbhX59K(YcaGN.eszJ2B0a(emptyCoroutineContext), emptyCoroutineContext, CWlPQz9u.DEFAULT, new LNd998w(str, mY3jR, null));
    }

    public final kotlinx.coroutines.flow.HicDZW uYRSwDm(String str) {
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new N1vNRFSd(str, null));
    }

    public final Boolean zPJpxWz(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
        UpiMultiPspAvailabilityModel upiMultiPspAvailabilityModel = (UpiMultiPspAvailabilityModel) sFMiYa;
        if (upiMultiPspAvailabilityModel == null || !StringsKt.equals("success", upiMultiPspAvailabilityModel.getStatus(), true)) {
            return null;
        }
        UpiAvailabilityRespDetails response = upiMultiPspAvailabilityModel.getResponse();
        return Boolean.valueOf(response != null ? response.isUpiUser() : false);
    }

    public final void yxejkub(String pScreenName, MY3jR pCallback) {
        Intrinsics.checkNotNullParameter(pScreenName, "pScreenName");
        Intrinsics.checkNotNullParameter(pCallback, "pCallback");
        if (!QChIE25g.zPJpxWz()) {
            O0DWnU.zDWsfFRp("QRCode", "SDK not initialized");
            pCallback.eszJ2B0a(qLLw0g(this.eszJ2B0a));
            return;
        }
        n84TFkA9();
        if (sMxPLer()) {
            O0DWnU.zDWsfFRp("QRCode", "upi avail flow");
            uTIfLNK0(pScreenName, pCallback);
        } else {
            if (c1pvtY()) {
                rjljd6i(pScreenName, pCallback, null);
                return;
            }
            O0DWnU.zDWsfFRp("QRCode", YXAkFhvmrjl.mQzM);
            eTQUrp(false);
            pCallback.eszJ2B0a(oyaOvpOs());
        }
    }
}
