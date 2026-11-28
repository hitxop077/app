package Bu;

import V9.CuakH3s9;
import V9.ZIAa4n;
import Z9.ANa7XE;
import Z9.LoLNhIF;
import Z9.Ncz6mJ;
import android.content.Context;
import com.android.volley.RequestQueue;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.HashMap;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.S104V;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import tf9n8a5.AL02fFI;
import tf9n8a5.I8loLBkM;
import tf9n8a5.IGmZk;
import tf9n8a5.TEyEX;
import zu.CPitRVD;
import zu.MkXy0K3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class UvR31Td extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ N5ObrQe yDLVZ;
    public /* synthetic */ Object zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UvR31Td(N5ObrQe n5ObrQe, Continuation continuation) {
        super(2, continuation);
        this.yDLVZ = n5ObrQe;
    }

    public static final void ihueSqAL(N5ObrQe n5ObrQe) {
        vu.U080F.ivfTYNl(n5ObrQe.ihueSqAL);
        LogUtil logUtil = LogUtil.INSTANCE;
        Objects.toString(N5ObrQe.fih7CMk);
        logUtil.getClass();
        if (!N5ObrQe.ewJcJR || N5ObrQe.fih7CMk == null) {
            return;
        }
        Context context = n5ObrQe.ihueSqAL;
        Intrinsics.checkNotNullParameter(context, "application");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            CPitRVD.aXYSYCVY = CPitRVD.jAM6dcNA(context);
        } catch (IOException e10) {
            LogUtil.INSTANCE.error("NetworkCallSingleton", e10.toString(), e10);
        } catch (KeyManagementException e11) {
            LogUtil.INSTANCE.error("NetworkCallSingleton", e11.toString(), e11);
        } catch (KeyStoreException e12) {
            LogUtil.INSTANCE.error("NetworkCallSingleton", e12.toString(), e12);
        } catch (NoSuchAlgorithmException e13) {
            LogUtil.INSTANCE.error("NetworkCallSingleton", e13.toString(), e13);
        } catch (CertificateException e14) {
            LogUtil.INSTANCE.error("NetworkCallSingleton", e14.toString(), e14);
        }
        if (CPitRVD.aXYSYCVY != null) {
            zu.Jg4Z0Io9 jg4Z0Io9 = zu.Jg4Z0Io9.eszJ2B0a;
            RequestQueue requestQueue = CPitRVD.aXYSYCVY;
            Intrinsics.checkNotNull(requestQueue);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(requestQueue, "requestQueue");
            zu.Jg4Z0Io9.eLbhX59K = context;
            requestQueue.getCache().clear();
            zu.Jg4Z0Io9.aXYSYCVY = requestQueue;
        } else {
            LogUtil.INSTANCE.getClass();
        }
        Intrinsics.checkNotNullParameter(context, "context");
        MkXy0K3.eLbhX59K = new MkXy0K3(context);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        UvR31Td uvR31Td = new UvR31Td(this.yDLVZ, continuation);
        uvR31Td.zhrt = obj;
        return uvR31Td;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        UvR31Td uvR31Td = new UvR31Td(this.yDLVZ, (Continuation) obj2);
        uvR31Td.zhrt = (kotlinx.coroutines.QLaNltKD) obj;
        return uvR31Td.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.Lx1jI.zDWsfFRp((kotlinx.coroutines.QLaNltKD) this.zhrt, null, null, new Bv3FS(this.yDLVZ, null), 3, null);
                int i11 = RFQ3AA8.eszJ2B0a;
                LogUtil logUtil = LogUtil.INSTANCE;
                N5ObrQe n5ObrQe = this.yDLVZ;
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                n5ObrQe.getClass();
                NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                logUtil.getClass();
                if (!N5ObrQe.moak7X0) {
                    N5ObrQe.moak7X0 = true;
                    this.yDLVZ.getClass();
                    NVYHbAY nVYHbAY3 = N5ObrQe.zhrt;
                    Context context = this.yDLVZ.ihueSqAL;
                    Intrinsics.checkNotNullParameter(context, "<set-?>");
                    N5ObrQe.lDX89 = context;
                    HashMap map = vu.MY3jR.eszJ2B0a;
                    Context context2 = this.yDLVZ.ihueSqAL;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    vu.XbU7b.zDWsfFRp(context2);
                    vu.O5Z56VT6.ivfTYNl(this.yDLVZ.ihueSqAL);
                    tf9n8a5.CPitRVD cPitRVD = tf9n8a5.CPitRVD.eszJ2B0a;
                    Context application = this.yDLVZ.ihueSqAL;
                    Intrinsics.checkNotNullParameter(application, "application");
                    tf9n8a5.CPitRVD.oZ7qYn = application.getApplicationContext();
                    tf9n8a5.QChIE25g qChIE25g = tf9n8a5.QChIE25g.njNibPNp;
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(qChIE25g, null, null, new AL02fFI(null), 3, null);
                    TEyEX tEyEX = TEyEX.eszJ2B0a;
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(qChIE25g, null, null, new IGmZk(null), 3, null);
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new N1vNRFSd(this.yDLVZ, null), 2, null);
                    V9.Lx1jI lx1jI = ZIAa4n.aXYSYCVY;
                    if (ZIAa4n.eLbhX59K == null) {
                        kotlinx.coroutines.QLaNltKD appScope = kotlinx.coroutines.YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(Q5YIo.aXYSYCVY()));
                        Intrinsics.checkNotNullParameter(appScope, "appScope");
                        ZIAa4n zIAa4n = ZIAa4n.eLbhX59K;
                        if (zIAa4n == null) {
                            synchronized (lx1jI) {
                                zIAa4n = ZIAa4n.eLbhX59K;
                                if (zIAa4n == null) {
                                    zIAa4n = new ZIAa4n(appScope);
                                    ZIAa4n.eLbhX59K = zIAa4n;
                                }
                            }
                        }
                        this.ihueSqAL = 1;
                        Object objELbhX59K = zIAa4n.eszJ2B0a.eLbhX59K(this);
                        if (objELbhX59K != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            objELbhX59K = Unit.INSTANCE;
                        }
                        if (objELbhX59K == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                this.yDLVZ.jy5Wq();
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int i12 = RFQ3AA8.eszJ2B0a;
            U9.RFQ3AA8.eszJ2B0a();
            N5ObrQe n5ObrQe2 = this.yDLVZ;
            n5ObrQe2.getClass();
            OhhnIqrf ohhnIqrf = OhhnIqrf.njNibPNp;
            kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf, Q5YIo.aXYSYCVY(), null, new XR9Xco(n5ObrQe2, null), 2, null);
            String strBzHsCEa = Ncz6mJ.bzHsCEa();
            Intrinsics.checkNotNull(strBzHsCEa);
            vu.U080F.uTIfLNK0(strBzHsCEa, "app_protectt_uniqueMobileSessionID");
            if (N5ObrQe.ewJcJR && N5ObrQe.fih7CMk != null) {
                HashMap map2 = vu.MY3jR.eszJ2B0a;
            }
            final N5ObrQe n5ObrQe3 = this.yDLVZ;
            Runnable runnable = new Runnable() { // from class: Bu.QChIE25g
                @Override // java.lang.Runnable
                public final void run() {
                    UvR31Td.ihueSqAL(n5ObrQe3);
                }
            };
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            if (N5ObrQe.t2Bo != 4001) {
                new CuakH3s9();
            }
            kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf, Q5YIo.aXYSYCVY(), null, new VVpVRy(this.yDLVZ, null), 2, null);
            this.yDLVZ.ihueSqAL(true, runnable);
            kotlinx.coroutines.Lx1jI.zDWsfFRp(ANa7XE.jdF33N, null, null, new LoLNhIF(null), 3, null);
            String string = vu.U080F.aXYSYCVY("", "app_protectt_d_id").toString();
            if (string == null || string.length() == 0) {
                String did = ANa7XE.iQJlO(NVYHbAY.yDLVZ());
                Intrinsics.checkNotNullParameter(did, "did");
                vu.U080F.uTIfLNK0(did, "app_protectt_d_id");
            }
            LogUtil logUtil2 = LogUtil.INSTANCE;
            this.yDLVZ.getClass();
            Objects.toString(N5ObrQe.fih7CMk);
            logUtil2.getClass();
            if (N5ObrQe.ewJcJR) {
                if (N5ObrQe.fih7CMk != null) {
                    HashMap map3 = vu.MY3jR.eszJ2B0a;
                }
                if (N5ObrQe.fih7CMk != null) {
                    Context mAppContext = NVYHbAY.yDLVZ();
                    Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
                    HashMap map4 = vu.MY3jR.eszJ2B0a;
                }
            }
            kotlinx.coroutines.QLaNltKD qLaNltKD = tf9n8a5.O5Z56VT6.eszJ2B0a;
            tf9n8a5.O5Z56VT6.osx7Pl0E(new I8loLBkM(this.yDLVZ));
            this.yDLVZ.jy5Wq();
        } catch (Exception e10) {
            LogUtil logUtil3 = LogUtil.INSTANCE;
            N5ObrQe n5ObrQe4 = this.yDLVZ;
            NVYHbAY nVYHbAY4 = N5ObrQe.zhrt;
            n5ObrQe4.getClass();
            logUtil3.error("AppProtecttInteractor", ">>>>>>>>>>>> init Error: " + e10, e10);
            this.yDLVZ.getClass();
            N5ObrQe.moak7X0 = false;
            N5ObrQe n5ObrQe5 = this.yDLVZ;
            n5ObrQe5.getClass();
            kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new UvR31Td(n5ObrQe5, null), 2, null);
        }
        return Unit.INSTANCE;
    }
}
