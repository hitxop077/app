package zu;

import Z9.Ncz6mJ;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.RefreshToken;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import tf9n8a5.KPH7ZX6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class B7jyquGm extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ BgOcqi yDLVZ;
    public final /* synthetic */ RefreshToken zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B7jyquGm(RefreshToken refreshToken, BgOcqi bgOcqi, Continuation continuation) {
        super(2, continuation);
        this.zhrt = refreshToken;
        this.yDLVZ = bgOcqi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new B7jyquGm(this.zhrt, this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new B7jyquGm(this.zhrt, this.yDLVZ, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                String str = N5ObrQe.ocNj + "|Token-R" + Ncz6mJ.aNB31q();
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                N5ObrQe.ocNj = str;
                LogUtil logUtil = LogUtil.INSTANCE;
                RefreshToken refreshToken = this.zhrt;
                Intrinsics.checkNotNull(refreshToken);
                refreshToken.getStatus();
                logUtil.getClass();
                String token = this.zhrt.getToken();
                if (token != null) {
                    kotlinx.coroutines.flow.AliKj1I aliKj1I = N5ObrQe.zp0Hv;
                    this.ihueSqAL = 1;
                    if (aliKj1I.emit(token, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                LogUtil logUtil2 = LogUtil.INSTANCE;
                this.zhrt.getToken();
                logUtil2.getClass();
                NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                nativeInteractor.setGetNetworkAddress(this.zhrt.getNetworkAddress());
                nativeInteractor.setGetServerTrust(this.zhrt.getTrust());
                String trust = this.zhrt.getTrust();
                Intrinsics.checkNotNullParameter(trust, "trust");
                vu.U080F.uTIfLNK0(trust, "app_protectt_server_trust");
                String token2 = this.zhrt.getToken();
                String str2 = (String) KPH7ZX6.zDWsfFRp.getValue();
                Intrinsics.checkNotNull(token2);
                vu.U080F.uTIfLNK0(token2, str2);
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                N5ObrQe.m4aa5ctU = this.zhrt.getServerCurrentTimestamp();
                this.yDLVZ.eszJ2B0a();
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!CPitRVD.zDWsfFRp) {
                CPitRVD.zDWsfFRp = true;
                CPitRVD.zPJpxWz(true);
            }
            LogUtil logUtil3 = LogUtil.INSTANCE;
            this.zhrt.getToken();
            logUtil3.getClass();
            NativeInteractor nativeInteractor2 = NativeInteractor.INSTANCE;
            nativeInteractor2.setGetNetworkAddress(this.zhrt.getNetworkAddress());
            nativeInteractor2.setGetServerTrust(this.zhrt.getTrust());
            String trust2 = this.zhrt.getTrust();
            Intrinsics.checkNotNullParameter(trust2, "trust");
            vu.U080F.uTIfLNK0(trust2, "app_protectt_server_trust");
            String token3 = this.zhrt.getToken();
            String str3 = (String) KPH7ZX6.zDWsfFRp.getValue();
            Intrinsics.checkNotNull(token3);
            vu.U080F.uTIfLNK0(token3, str3);
            NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
            N5ObrQe.m4aa5ctU = this.zhrt.getServerCurrentTimestamp();
            this.yDLVZ.eszJ2B0a();
        } catch (Exception e10) {
            this.yDLVZ.aXYSYCVY(503, "fromToken:-" + e10);
            CPitRVD.zPJpxWz(false);
            LogUtil.INSTANCE.error("NetworkCallSingleton", "JWTTest Listener" + e10, e10);
        } catch (UnsatisfiedLinkError e11) {
            LogUtil logUtil4 = LogUtil.INSTANCE;
            e11.toString();
            logUtil4.getClass();
            CPitRVD.zPJpxWz(false);
        }
        return Unit.INSTANCE;
    }
}
