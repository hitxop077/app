package tf9n8a5;

import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.attestation.AttestationHelper;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AttestationResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class TEyEX {
    public static kotlinx.coroutines.ZTkvew3 eLbhX59K;
    public static int zDWsfFRp;
    public static final TEyEX eszJ2B0a = new TEyEX();
    public static final p349lb.MY3jR aXYSYCVY = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);

    public static void osx7Pl0E() {
        try {
            String details = N5ObrQe.lQFGBD;
            if (vu.U080F.aXYSYCVY("", "app_protectt_Device_Info_v2").toString().length() != 0 || details.length() <= 0) {
                return;
            }
            Intrinsics.checkNotNullParameter(details, "details");
            vu.U080F.uTIfLNK0(details, "app_protectt_Device_Info_v2");
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("AG", "devDetails sync failed: " + e10, e10);
        }
    }

    public static String zDWsfFRp() {
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        AttestationResponse attestationResponse = N5ObrQe.wcGR8U;
        if (attestationResponse == null) {
            return "ready=false status=none";
        }
        return "ready=true status=" + attestationResponse.getAtteatationStatus();
    }

    public final Object aXYSYCVY(String str, ContinuationImpl continuationImpl) {
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        if (N5ObrQe.wcGR8U == null) {
            return ivfTYNl(str, continuationImpl);
        }
        osx7Pl0E();
        LogUtil logUtil = LogUtil.INSTANCE;
        zDWsfFRp();
        logUtil.getClass();
        return Boxing.boxBoolean(true);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0058 A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:17:0x0045, B:19:0x0049, B:21:0x004f, B:26:0x0058, B:28:0x005d, B:29:0x0064), top: B:34:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x005d A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:17:0x0045, B:19:0x0049, B:21:0x004f, B:26:0x0058, B:28:0x005d, B:29:0x0064), top: B:34:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0064 A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #0 {all -> 0x0056, blocks: (B:17:0x0045, B:19:0x0049, B:21:0x004f, B:26:0x0058, B:28:0x005d, B:29:0x0064), top: B:34:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eLbhX59K(ContinuationImpl continuationImpl) {
        LNd998w lNd998w;
        p349lb.MY3jR mY3jR;
        int i10;
        if (continuationImpl instanceof LNd998w) {
            lNd998w = (LNd998w) continuationImpl;
            int i11 = lNd998w.jy5Wq;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                lNd998w.jy5Wq = i11 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(this, continuationImpl);
            }
        } else {
            lNd998w = new LNd998w(this, continuationImpl);
        }
        Object obj = lNd998w.zhrt;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = lNd998w.jy5Wq;
        if (i12 == 0) {
            ResultKt.throwOnFailure(obj);
            mY3jR = aXYSYCVY;
            lNd998w.ihueSqAL = mY3jR;
            lNd998w.jy5Wq = 1;
            if (mY3jR.osx7Pl0E(null, lNd998w) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p349lb.MY3jR mY3jR2 = lNd998w.ihueSqAL;
            ResultKt.throwOnFailure(obj);
            mY3jR = mY3jR2;
        }
        try {
            kotlinx.coroutines.ZTkvew3 zTkvew3AXYSYCVY = eLbhX59K;
            if (zTkvew3AXYSYCVY == null) {
                i10 = zDWsfFRp;
                if (i10 >= 2) {
                    LogUtil.INSTANCE.getClass();
                    zTkvew3AXYSYCVY = null;
                } else {
                    int i13 = i10 + 1;
                    zDWsfFRp = i13;
                    zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(QChIE25g.njNibPNp, null, null, new XHtY1tQ(i13, null), 3, null);
                    eLbhX59K = zTkvew3AXYSYCVY;
                }
            } else if (zTkvew3AXYSYCVY.yxejkub()) {
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                if (N5ObrQe.wcGR8U == null) {
                    i10 = zDWsfFRp;
                    if (i10 >= 2) {
                        LogUtil.INSTANCE.getClass();
                        zTkvew3AXYSYCVY = null;
                    } else {
                        int i14 = i10 + 1;
                        zDWsfFRp = i14;
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(QChIE25g.njNibPNp, null, null, new XHtY1tQ(i14, null), 3, null);
                        eLbhX59K = zTkvew3AXYSYCVY;
                    }
                }
            }
            return zTkvew3AXYSYCVY;
        } finally {
            mY3jR.dUI84(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eszJ2B0a(int i10, ContinuationImpl continuationImpl) {
        IvVqPzQ ivVqPzQ;
        Object obj;
        TEyEX tEyEX;
        if (continuationImpl instanceof IvVqPzQ) {
            ivVqPzQ = (IvVqPzQ) continuationImpl;
            int i11 = ivVqPzQ.qrcgs;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                ivVqPzQ.qrcgs = i11 - Integer.MIN_VALUE;
            } else {
                ivVqPzQ = new IvVqPzQ(this, continuationImpl);
            }
        } else {
            ivVqPzQ = new IvVqPzQ(this, continuationImpl);
        }
        Object obj2 = ivVqPzQ.jy5Wq;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = ivVqPzQ.qrcgs;
        try {
            if (i12 == 0) {
                ResultKt.throwOnFailure(obj2);
                long jCurrentTimeMillis = System.currentTimeMillis();
                LogUtil logUtil = LogUtil.INSTANCE;
                logUtil.getClass();
                try {
                    AttestationHelper.Companion companion = AttestationHelper.INSTANCE;
                    companion.initialize();
                    AttestationHelper companion2 = companion.getInstance();
                    if (companion2 == null) {
                        LogUtil.error$default(logUtil, "AG", "run#" + i10 + " aborted: helper unavailable", null, 4, null);
                    } else {
                        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                        if (N5ObrQe.wcGR8U == null) {
                            ivVqPzQ.ihueSqAL = this;
                            ivVqPzQ.zhrt = i10;
                            ivVqPzQ.yDLVZ = jCurrentTimeMillis;
                            ivVqPzQ.qrcgs = 1;
                            if (companion2.performAttestation(ivVqPzQ) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            osx7Pl0E();
                        }
                    }
                    tEyEX = this;
                } catch (Throwable th2) {
                    obj = th2;
                    tEyEX = this;
                    LogUtil.error$default(LogUtil.INSTANCE, "AG", "run#" + i10 + " failed: " + obj, null, 4, null);
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = ivVqPzQ.zhrt;
                tEyEX = ivVqPzQ.ihueSqAL;
                try {
                    ResultKt.throwOnFailure(obj2);
                } catch (Throwable th3) {
                    obj = th3;
                    LogUtil.error$default(LogUtil.INSTANCE, "AG", "run#" + i10 + " failed: " + obj, null, 4, null);
                }
            }
            LogUtil logUtil2 = LogUtil.INSTANCE;
            System.currentTimeMillis();
            tEyEX.getClass();
            NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
            NVYHbAY nVYHbAY3 = N5ObrQe.zhrt;
            logUtil2.getClass();
            return Unit.INSTANCE;
        } catch (CancellationException e10) {
            throw e10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0089  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007a, code lost:
    
        if (r12 == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ivfTYNl(java.lang.String r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof tf9n8a5.AWBQ0Hz
            if (r0 == 0) goto L13
            r0 = r12
            tf9n8a5.AWBQ0Hz r0 = (tf9n8a5.AWBQ0Hz) r0
            int r1 = r0.qrcgs
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.qrcgs = r1
            goto L18
        L13:
            tf9n8a5.AWBQ0Hz r0 = new tf9n8a5.AWBQ0Hz
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.jy5Wq
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.qrcgs
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            tf9n8a5.TEyEX r11 = r0.ihueSqAL
            kotlin.ResultKt.throwOnFailure(r12)
            goto L7d
        L2e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L36:
            long r5 = r0.yDLVZ
            java.lang.String r11 = r0.zhrt
            tf9n8a5.TEyEX r2 = r0.ihueSqAL
            kotlin.ResultKt.throwOnFailure(r12)
            r9 = r12
            r12 = r11
            r11 = r2
            r2 = r9
            goto L62
        L44:
            kotlin.ResultKt.throwOnFailure(r12)
            long r5 = java.lang.System.currentTimeMillis()
            ai.protectt.app.security.common.helper.LogUtil r12 = p021ai.protectt.app.security.common.helper.LogUtil.INSTANCE
            r12.getClass()
            r0.ihueSqAL = r10
            r0.zhrt = r11
            r0.yDLVZ = r5
            r0.qrcgs = r4
            java.lang.Object r12 = r10.eLbhX59K(r0)
            if (r12 != r1) goto L5f
            goto L7c
        L5f:
            r2 = r12
            r12 = r11
            r11 = r10
        L62:
            kotlinx.coroutines.ZTkvew3 r2 = (kotlinx.coroutines.ZTkvew3) r2
            if (r2 == 0) goto L7f
            tf9n8a5.UjGBKKw r7 = new tf9n8a5.UjGBKKw
            r8 = 0
            r7.<init>(r2, r8)
            r0.ihueSqAL = r11
            r0.zhrt = r12
            r0.yDLVZ = r5
            r0.qrcgs = r3
            r2 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r12 = kotlinx.coroutines.PxxW8Q1.ivfTYNl(r2, r7, r0)
            if (r12 != r1) goto L7d
        L7c:
            return r1
        L7d:
            kotlin.Unit r12 = (kotlin.Unit) r12
        L7f:
            r11.getClass()
            ai.protectt.app.security.main.NVYHbAY r11 = p021ai.protectt.app.security.main.N5ObrQe.zhrt
            ai.protectt.app.security.shouldnotobfuscated.dto.AttestationResponse r11 = p021ai.protectt.app.security.main.N5ObrQe.wcGR8U
            if (r11 == 0) goto L89
            goto L8a
        L89:
            r4 = 0
        L8a:
            ai.protectt.app.security.common.helper.LogUtil r11 = p021ai.protectt.app.security.common.helper.LogUtil.INSTANCE
            java.lang.System.currentTimeMillis()
            zDWsfFRp()
            r11.getClass()
            java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: tf9n8a5.TEyEX.ivfTYNl(java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
