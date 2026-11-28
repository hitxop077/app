package com.paytmbank.upgradeKyc.manager;

import S8.AfGFIA;
import S8.RNKsLmd;
import android.content.Context;
import android.webkit.URLUtil;
import com.android.volley.VolleyError;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.upgradeKyc.helper.UpgradeKycGTMHelper;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.CJRWWalletKYCDetailsKeys;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.ZTkvew3;
import net.one97.paytm.common.entity.auth.KYCStatusV2;
import p497q7.SFMiYa;
import p497q7.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0003\u001b\u001c\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000b\u001a\u00020\fH\u0002J\u0006\u0010\r\u001a\u00020\fJ\u0016\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nJ \u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0014J \u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\f2\u000e\u0010\u0017\u001a\n\u0018\u00010\u0018j\u0004\u0018\u0001`\u0019H\u0002J\u0006\u0010\u001a\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/paytmbank/upgradeKyc/manager/KycStatusManager;", "", "<init>", "()V", "mKycStatus", "", "mMinkycStaus", "", "mIsKycExpired", "mStatusListener", "Lcom/paytmbank/upgradeKyc/manager/KycStatusManager$KycStatusDataRecievedListener;", "KycStatusManager", "", "onLogout", "getKycStatusData", "context", "Landroid/content/Context;", "listener", "getKycStatus", "infoType", "(Landroid/content/Context;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getKycStatusAsync", "handleResponse", "response", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lcom/paytmbank/upgradeKyc/kyclibalias/KYCIJRPaytmBankDataModel;", "deleteInstance", "BankKycListener", "KycStatusDataRecievedListener", "Companion", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KycStatusManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static KycStatusManager mInstance;
    private boolean mMinkycStaus;
    private KycStatusDataRecievedListener mStatusListener;
    private int mKycStatus = -1;
    private int mIsKycExpired = -1;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/paytmbank/upgradeKyc/manager/KycStatusManager$BankKycListener;", "", "onKYCInfo", "", SFMiYa.KEY_SEATS_INFO, "", "(Ljava/lang/Integer;)V", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface BankKycListener {
        void onKYCInfo(Integer info);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/paytmbank/upgradeKyc/manager/KycStatusManager$Companion;", "", "<init>", "()V", "mInstance", "Lcom/paytmbank/upgradeKyc/manager/KycStatusManager;", "getInstance", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KycStatusManager getInstance() {
            if (KycStatusManager.mInstance == null) {
                KycStatusManager.mInstance = new KycStatusManager();
            }
            KycStatusManager kycStatusManager = KycStatusManager.mInstance;
            Intrinsics.checkNotNull(kycStatusManager);
            return kycStatusManager;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0017\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¢\u0006\u0002\u0010\tJ\u0017\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&¢\u0006\u0002\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\bH&¢\u0006\u0002\u0010\tJ\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012H&J\u0017\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\fH&¢\u0006\u0002\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/paytmbank/upgradeKyc/manager/KycStatusManager$KycStatusDataRecievedListener;", "", "onKycStatusAPIError", "", AddMoneyConstants.THIRD_PARTY_ERROR, "Lcom/android/volley/VolleyError;", "onKycStatusRecieved", CJRWWalletKYCDetailsKeys.KYC_STATUS, "", "(Ljava/lang/Integer;)V", "onMinKycStatusRecieved", SFMiYa.KEY_MIN_KYC_STATUS, "", "(Ljava/lang/Boolean;)V", "onIsExpiredStatusRecieved", "isExpired", "onExpiryDateRecieved", "kycExpiry", "", "onKycTypeRecieved", SFMiYa.KEY_KYC_TYPE, "onMinKycEligibilityReceived", "isMinKycEligibile", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface KycStatusDataRecievedListener {
        void onExpiryDateRecieved(String kycExpiry);

        void onIsExpiredStatusRecieved(Integer isExpired);

        void onKycStatusAPIError(VolleyError error);

        void onKycStatusRecieved(Integer kycStatus);

        void onKycTypeRecieved(String kycType);

        void onMinKycEligibilityReceived(Boolean isMinKycEligibile);

        void onMinKycStatusRecieved(Boolean minKycStatus);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f2158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f2159b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2161d;

        public MY3jR(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f2159b = obj;
            this.f2161d |= Integer.MIN_VALUE;
            return KycStatusManager.this.getKycStatusAsync(null, 0, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Integer] */
    public final Object getKycStatusAsync(Context context, int i10, Continuation<? super Integer> continuation) {
        MY3jR mY3jR;
        KycStatusManager kycStatusManager;
        Ref.ObjectRef objectRef;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i11 = mY3jR.f2161d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                mY3jR.f2161d = i11 - Integer.MIN_VALUE;
                kycStatusManager = this;
            } else {
                kycStatusManager = this;
                mY3jR = kycStatusManager.new MY3jR(continuation);
            }
        } else {
            kycStatusManager = this;
            mY3jR = kycStatusManager.new MY3jR(continuation);
        }
        Object obj = mY3jR.f2159b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = mY3jR.f2161d;
        if (i12 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            UpgradeKycGTMHelper.Companion companion = UpgradeKycGTMHelper.INSTANCE;
            if (companion.getInstance() != null) {
                UpgradeKycGTMHelper companion2 = companion.getInstance();
                objectRef2.element = companion2 != null ? companion2.getString("min_kyc_status_v3_url") : 0;
            }
            String strZDWsfFRp = VVpVRy.zDWsfFRp(context);
            Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            objectRef3.element = Boxing.boxInt(0);
            ZTkvew3 zTkvew3AXYSYCVY = Lx1jI.aXYSYCVY(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AAnYcst(objectRef2, strZDWsfFRp, context, kycStatusManager, i10, objectRef3, null), 3, null);
            mY3jR.f2158a = objectRef3;
            mY3jR.f2161d = 1;
            if (zTkvew3AXYSYCVY.rjljd6i(mY3jR) == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef3;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) mY3jR.f2158a;
            ResultKt.throwOnFailure(obj);
        }
        return objectRef.element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleResponse(IJRPaytmDataModel response) {
        if (response instanceof KYCStatusV2) {
            KYCStatusV2 kYCStatusV2 = (KYCStatusV2) response;
            this.mKycStatus = kYCStatusV2.getIsKycDone();
            this.mMinkycStaus = kYCStatusV2.isMinKycStatus();
            this.mIsKycExpired = kYCStatusV2.isKycExpired();
        }
    }

    public final void deleteInstance() {
        mInstance = null;
    }

    public final Object getKycStatus(Context context, int i10, Continuation<? super Integer> continuation) {
        int i11;
        int i12 = this.mKycStatus;
        if (i12 == -1 || (i11 = this.mIsKycExpired) == -1) {
            return getKycStatusAsync(context, i10, continuation);
        }
        if (i10 == 0) {
            return Boxing.boxInt(i12);
        }
        if (i10 == 1) {
            return Boxing.boxInt(this.mMinkycStaus ? 1 : 0);
        }
        if (i10 != 2) {
            return null;
        }
        return Boxing.boxInt(i11);
    }

    public final void getKycStatusData(Context context, KycStatusDataRecievedListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        KycStatusDataRecievedListener kycStatusDataRecievedListener = this.mStatusListener;
        if (kycStatusDataRecievedListener != null) {
            kycStatusDataRecievedListener.onKycStatusRecieved(null);
            KycStatusDataRecievedListener kycStatusDataRecievedListener2 = this.mStatusListener;
            if (kycStatusDataRecievedListener2 != null) {
                kycStatusDataRecievedListener2.onExpiryDateRecieved(null);
            }
            KycStatusDataRecievedListener kycStatusDataRecievedListener3 = this.mStatusListener;
            if (kycStatusDataRecievedListener3 != null) {
                kycStatusDataRecievedListener3.onIsExpiredStatusRecieved(null);
            }
            KycStatusDataRecievedListener kycStatusDataRecievedListener4 = this.mStatusListener;
            if (kycStatusDataRecievedListener4 != null) {
                kycStatusDataRecievedListener4.onKycStatusRecieved(null);
            }
            KycStatusDataRecievedListener kycStatusDataRecievedListener5 = this.mStatusListener;
            if (kycStatusDataRecievedListener5 != null) {
                kycStatusDataRecievedListener5.onMinKycStatusRecieved(null);
            }
            KycStatusDataRecievedListener kycStatusDataRecievedListener6 = this.mStatusListener;
            if (kycStatusDataRecievedListener6 != null) {
                kycStatusDataRecievedListener6.onKycTypeRecieved(null);
            }
            KycStatusDataRecievedListener kycStatusDataRecievedListener7 = this.mStatusListener;
            if (kycStatusDataRecievedListener7 != null) {
                kycStatusDataRecievedListener7.onMinKycEligibilityReceived(null);
            }
        }
    }

    public final void onLogout() {
        this.mKycStatus = -1;
        this.mIsKycExpired = -1;
        this.mMinkycStaus = false;
        deleteInstance();
    }

    private final void KycStatusManager() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Ref.ObjectRef f2152b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f2153c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Context f2154d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ KycStatusManager f2155e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f2156f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ Ref.ObjectRef f2157g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Ref.ObjectRef objectRef, String str, Context context, KycStatusManager kycStatusManager, int i10, Ref.ObjectRef objectRef2, Continuation continuation) {
            super(2, continuation);
            this.f2152b = objectRef;
            this.f2153c = str;
            this.f2154d = context;
            this.f2155e = kycStatusManager;
            this.f2156f = i10;
            this.f2157g = objectRef2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AAnYcst(this.f2152b, this.f2153c, this.f2154d, this.f2155e, this.f2156f, this.f2157g, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.String] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f2151a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (URLUtil.isValidUrl((String) this.f2152b.element) && (str = this.f2153c) != null && str.length() != 0) {
                Ref.ObjectRef objectRef = this.f2152b;
                objectRef.element = p497q7.Lx1jI.aXYSYCVY(this.f2154d, (String) objectRef.element);
                HashMap map = new HashMap();
                map.put("session_token", this.f2153c);
                map.put("channel", com.paytmbank.upgradeKyc.MY3jR.eszJ2B0a.jAM6dcNA());
                CJRCommonNetworkCallBuilder userFacing = com.paytmbank.upgradeKyc.helper.MY3jR.eszJ2B0a.eszJ2B0a().setContext(this.f2154d).setType(CJRCommonNetworkCall.MethodType.GET).setRequestHeaders(map).setModel(new KYCStatusV2()).setUrl((String) this.f2152b.element).setScreenName(KYCDataManager.class.getName()).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING);
                com.paytmbank.upgradeKyc.AAnYcst aAnYcst = com.paytmbank.upgradeKyc.AAnYcst.eszJ2B0a;
                Intrinsics.checkNotNull(userFacing, "null cannot be cast to non-null type com.paytmbank.upgradeKyc.kycwrapper.KYCCJRCommonNetworkCallBuilder");
                CJRCommonNetworkCall cJRCommonNetworkCallBuild = aAnYcst.eszJ2B0a((RNKsLmd) userFacing, new MY3jR(this.f2155e, this.f2156f, this.f2157g)).build();
                if (p497q7.Lx1jI.eGN7m5(this.f2154d)) {
                    cJRCommonNetworkCallBuild.performNetworkRequest();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements AfGFIA {
            public final /* synthetic */ int aXYSYCVY;
            public final /* synthetic */ Ref.ObjectRef eLbhX59K;
            public final /* synthetic */ KycStatusManager eszJ2B0a;

            public MY3jR(KycStatusManager kycStatusManager, int i10, Ref.ObjectRef objectRef) {
                this.eszJ2B0a = kycStatusManager;
                this.aXYSYCVY = i10;
                this.eLbhX59K = objectRef;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v10, types: [T, java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r3v3, types: [T, java.lang.Integer] */
            @Override // S8.AfGFIA
            public void eszJ2B0a(IJRPaytmDataModel iJRPaytmDataModel) {
                KycStatusManager kycStatusManager = this.eszJ2B0a;
                Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type net.one97.paytm.common.entity.auth.KYCStatusV2");
                KYCStatusV2 kYCStatusV2 = (KYCStatusV2) iJRPaytmDataModel;
                kycStatusManager.handleResponse(kYCStatusV2);
                int i10 = this.aXYSYCVY;
                if (i10 == 0) {
                    this.eLbhX59K.element = Integer.valueOf(kYCStatusV2.getIsKycDone());
                    return;
                }
                if (i10 == 1) {
                    this.eLbhX59K.element = kYCStatusV2.isMinKycStatus() ? 1 : 0;
                } else if (i10 != 2) {
                    this.eLbhX59K.element = null;
                } else {
                    this.eLbhX59K.element = Integer.valueOf(kYCStatusV2.isKycExpired());
                }
            }

            @Override // S8.AfGFIA
            public void aXYSYCVY(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            }
        }
    }
}
