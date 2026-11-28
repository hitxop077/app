package tf9n8a5;

import Z9.F0vTb;
import android.content.Context;
import klo.yui.bnm.NativeInteractor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CPitRVD {
    public static volatile boolean dUI84;
    public static int ivfTYNl;
    public static volatile Context oZ7qYn;
    public static int osx7Pl0E;
    public static volatile boolean rjljd6i;
    public static kotlinx.coroutines.ZTkvew3 zDWsfFRp;
    public static final CPitRVD eszJ2B0a = new CPitRVD();
    public static volatile IDClkQ0 aXYSYCVY = IDClkQ0.NONE;
    public static final p349lb.MY3jR eLbhX59K = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object eszJ2B0a(int i10, ContinuationImpl continuationImpl) {
        CpUzy cpUzy;
        p349lb.MY3jR mY3jR;
        if (continuationImpl instanceof CpUzy) {
            cpUzy = (CpUzy) continuationImpl;
            int i11 = cpUzy.jy5Wq;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                cpUzy.jy5Wq = i11 - Integer.MIN_VALUE;
            } else {
                cpUzy = new CpUzy(continuationImpl);
            }
        } else {
            cpUzy = new CpUzy(continuationImpl);
        }
        Object obj = cpUzy.yDLVZ;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = cpUzy.jy5Wq;
        if (i12 == 0) {
            ResultKt.throwOnFailure(obj);
            p349lb.MY3jR mY3jR2 = eLbhX59K;
            cpUzy.zhrt = mY3jR2;
            cpUzy.ihueSqAL = i10;
            cpUzy.jy5Wq = 1;
            if (mY3jR2.osx7Pl0E(null, cpUzy) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mY3jR = mY3jR2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = cpUzy.ihueSqAL;
            mY3jR = cpUzy.zhrt;
            ResultKt.throwOnFailure(obj);
        }
        try {
            ivfTYNl = Math.max(ivfTYNl, i10);
            dUI84 = false;
            return Unit.INSTANCE;
        } finally {
            mY3jR.dUI84(null);
        }
    }

    public static void osx7Pl0E() {
        Context context;
        if (rjljd6i || (context = oZ7qYn) == null) {
            return;
        }
        try {
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            String absolutePath = context.getNoBackupFilesDir().getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            nativeInteractor.setConfigCacheDir(absolutePath);
            rjljd6i = true;
        } catch (Throwable th2) {
            LogUtil logUtil = LogUtil.INSTANCE;
            th2.toString();
            logUtil.getClass();
        }
    }

    public final Object aXYSYCVY(String str, F0vTb f0vTb) {
        int iOrdinal = aXYSYCVY.ordinal();
        if (iOrdinal == 0) {
            return eLbhX59K(str, f0vTb);
        }
        if (iOrdinal == 1) {
            LogUtil.INSTANCE.getClass();
            if (!dUI84) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(QChIE25g.njNibPNp, null, null, new WEiZIW(null), 3, null);
            }
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            LogUtil.INSTANCE.getClass();
        }
        return Boxing.boxBoolean(true);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a A[PHI: r4 r10
  0x006a: PHI (r4v5 int) = (r4v1 int), (r4v2 int), (r4v8 int) binds: [B:22:0x0062, B:58:0x0109, B:15:0x0037] A[DONT_GENERATE, DONT_INLINE]
  0x006a: PHI (r10v3 tf9n8a5.CPitRVD) = (r10v0 tf9n8a5.CPitRVD), (r10v1 tf9n8a5.CPitRVD), (r10v6 tf9n8a5.CPitRVD) binds: [B:22:0x0062, B:58:0x0109, B:15:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x0070  */
    /* JADX WARN: Code duplicated, block: B:28:0x007e A[PHI: r0 r4 r10
  0x007e: PHI (r0v6 java.lang.Object) = (r0v21 java.lang.Object), (r0v1 java.lang.Object) binds: [B:26:0x007a, B:21:0x005a] A[DONT_GENERATE, DONT_INLINE]
  0x007e: PHI (r4v3 int) = (r4v5 int), (r4v6 int) binds: [B:26:0x007a, B:21:0x005a] A[DONT_GENERATE, DONT_INLINE]
  0x007e: PHI (r10v2 tf9n8a5.CPitRVD) = (r10v3 tf9n8a5.CPitRVD), (r10v4 tf9n8a5.CPitRVD) binds: [B:26:0x007a, B:21:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fd A[PHI: r4 r10
  0x00fd: PHI (r4v2 int) = (r4v4 int), (r4v4 int), (r4v7 int) binds: [B:39:0x00c7, B:50:0x00ea, B:19:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x00fd: PHI (r10v1 tf9n8a5.CPitRVD) = (r10v2 tf9n8a5.CPitRVD), (r10v2 tf9n8a5.CPitRVD), (r10v5 tf9n8a5.CPitRVD) binds: [B:39:0x00c7, B:50:0x00ea, B:19:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0109 -> B:23:0x006a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object dUI84(kotlin.coroutines.jvm.internal.ContinuationImpl r19) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tf9n8a5.CPitRVD.dUI84(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0094, code lost:
    
        if (r12 == r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object eLbhX59K(java.lang.String r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof tf9n8a5.FjjWA4N
            if (r0 == 0) goto L13
            r0 = r12
            tf9n8a5.FjjWA4N r0 = (tf9n8a5.FjjWA4N) r0
            int r1 = r0.qrcgs
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.qrcgs = r1
            goto L18
        L13:
            tf9n8a5.FjjWA4N r0 = new tf9n8a5.FjjWA4N
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.jy5Wq
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.qrcgs
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L51
            if (r2 == r5) goto L47
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            tf9n8a5.CPitRVD r11 = r0.ihueSqAL
            kotlin.ResultKt.throwOnFailure(r12)
            goto L97
        L31:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L39:
            long r6 = r0.yDLVZ
            java.lang.String r11 = r0.zhrt
            tf9n8a5.CPitRVD r2 = r0.ihueSqAL
            kotlin.ResultKt.throwOnFailure(r12)
        L42:
            r9 = r12
            r12 = r11
            r11 = r2
            r2 = r9
            goto L7c
        L47:
            long r6 = r0.yDLVZ
            java.lang.String r11 = r0.zhrt
            tf9n8a5.CPitRVD r2 = r0.ihueSqAL
            kotlin.ResultKt.throwOnFailure(r12)
            goto L6d
        L51:
            kotlin.ResultKt.throwOnFailure(r12)
            long r6 = java.lang.System.currentTimeMillis()
            ai.protectt.app.security.common.helper.LogUtil r12 = p021ai.protectt.app.security.common.helper.LogUtil.INSTANCE
            r12.getClass()
            r0.ihueSqAL = r10
            r0.zhrt = r11
            r0.yDLVZ = r6
            r0.qrcgs = r5
            java.lang.Object r12 = r10.qLLw0g(r0)
            if (r12 != r1) goto L6c
            goto L96
        L6c:
            r2 = r10
        L6d:
            r0.ihueSqAL = r2
            r0.zhrt = r11
            r0.yDLVZ = r6
            r0.qrcgs = r4
            java.lang.Object r12 = r2.rjljd6i(r0)
            if (r12 != r1) goto L42
            goto L96
        L7c:
            kotlinx.coroutines.ZTkvew3 r2 = (kotlinx.coroutines.ZTkvew3) r2
            if (r2 == 0) goto L99
            tf9n8a5.ANdw3bYe r4 = new tf9n8a5.ANdw3bYe
            r8 = 0
            r4.<init>(r2, r8)
            r0.ihueSqAL = r11
            r0.zhrt = r12
            r0.yDLVZ = r6
            r0.qrcgs = r3
            r2 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r12 = kotlinx.coroutines.PxxW8Q1.ivfTYNl(r2, r4, r0)
            if (r12 != r1) goto L97
        L96:
            return r1
        L97:
            kotlin.Unit r12 = (kotlin.Unit) r12
        L99:
            r11.getClass()
            tf9n8a5.IDClkQ0 r11 = tf9n8a5.CPitRVD.aXYSYCVY
            tf9n8a5.IDClkQ0 r12 = tf9n8a5.IDClkQ0.NONE
            if (r11 == r12) goto La3
            goto La4
        La3:
            r5 = 0
        La4:
            ai.protectt.app.security.common.helper.LogUtil r11 = p021ai.protectt.app.security.common.helper.LogUtil.INSTANCE
            java.lang.System.currentTimeMillis()
            tf9n8a5.IDClkQ0 r12 = tf9n8a5.CPitRVD.aXYSYCVY
            java.util.Objects.toString(r12)
            r11.getClass()
            java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: tf9n8a5.CPitRVD.eLbhX59K(java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ivfTYNl(IDClkQ0 iDClkQ0, ContinuationImpl continuationImpl) {
        VI3TfJlk vI3TfJlk;
        p349lb.MY3jR mY3jR;
        if (continuationImpl instanceof VI3TfJlk) {
            vI3TfJlk = (VI3TfJlk) continuationImpl;
            int i10 = vI3TfJlk.xqdx76rP;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                vI3TfJlk.xqdx76rP = i10 - Integer.MIN_VALUE;
            } else {
                vI3TfJlk = new VI3TfJlk(this, continuationImpl);
            }
        } else {
            vI3TfJlk = new VI3TfJlk(this, continuationImpl);
        }
        Object obj = vI3TfJlk.yDLVZ;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = vI3TfJlk.xqdx76rP;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            mY3jR = eLbhX59K;
            vI3TfJlk.ihueSqAL = iDClkQ0;
            vI3TfJlk.zhrt = mY3jR;
            vI3TfJlk.xqdx76rP = 1;
            if (mY3jR.osx7Pl0E(null, vI3TfJlk) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p349lb.MY3jR mY3jR2 = vI3TfJlk.zhrt;
            IDClkQ0 iDClkQ1 = vI3TfJlk.ihueSqAL;
            ResultKt.throwOnFailure(obj);
            mY3jR = mY3jR2;
            iDClkQ0 = iDClkQ1;
        }
        try {
            aXYSYCVY = iDClkQ0;
            return Unit.INSTANCE;
        } finally {
            mY3jR.dUI84(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object oZ7qYn(ContinuationImpl continuationImpl) {
        Sk4GIh sk4GIh;
        p349lb.MY3jR mY3jR;
        if (continuationImpl instanceof Sk4GIh) {
            sk4GIh = (Sk4GIh) continuationImpl;
            int i10 = sk4GIh.jy5Wq;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                sk4GIh.jy5Wq = i10 - Integer.MIN_VALUE;
            } else {
                sk4GIh = new Sk4GIh(this, continuationImpl);
            }
        } else {
            sk4GIh = new Sk4GIh(this, continuationImpl);
        }
        Object obj = sk4GIh.zhrt;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = sk4GIh.jy5Wq;
        boolean z10 = true;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            p349lb.MY3jR mY3jR2 = eLbhX59K;
            sk4GIh.ihueSqAL = mY3jR2;
            sk4GIh.jy5Wq = 1;
            if (mY3jR2.osx7Pl0E(null, sk4GIh) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mY3jR = mY3jR2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR = sk4GIh.ihueSqAL;
            ResultKt.throwOnFailure(obj);
        }
        try {
            int i12 = ivfTYNl;
            if (i12 <= 0) {
                z10 = false;
            } else {
                ivfTYNl = i12 - 1;
            }
            return Boxing.boxBoolean(z10);
        } finally {
            mY3jR.dUI84(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object qLLw0g(ContinuationImpl continuationImpl) {
        SiyNFU siyNFU;
        p349lb.MY3jR mY3jR;
        int i10;
        if (continuationImpl instanceof SiyNFU) {
            siyNFU = (SiyNFU) continuationImpl;
            int i11 = siyNFU.jy5Wq;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                siyNFU.jy5Wq = i11 - Integer.MIN_VALUE;
            } else {
                siyNFU = new SiyNFU(this, continuationImpl);
            }
        } else {
            siyNFU = new SiyNFU(this, continuationImpl);
        }
        Object obj = siyNFU.zhrt;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = siyNFU.jy5Wq;
        if (i12 == 0) {
            ResultKt.throwOnFailure(obj);
            p349lb.MY3jR mY3jR2 = eLbhX59K;
            siyNFU.ihueSqAL = mY3jR2;
            siyNFU.jy5Wq = 1;
            if (mY3jR2.osx7Pl0E(null, siyNFU) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mY3jR = mY3jR2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR = siyNFU.ihueSqAL;
            ResultKt.throwOnFailure(obj);
        }
        try {
            if (ivfTYNl <= 0 && (i10 = osx7Pl0E) < 3) {
                osx7Pl0E = i10 + 1;
                ivfTYNl = 2;
                dUI84 = false;
                LogUtil.INSTANCE.getClass();
            }
            return Unit.INSTANCE;
        } finally {
            mY3jR.dUI84(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rjljd6i(ContinuationImpl continuationImpl) {
        Ncz6mJ ncz6mJ;
        p349lb.MY3jR mY3jR;
        if (continuationImpl instanceof Ncz6mJ) {
            ncz6mJ = (Ncz6mJ) continuationImpl;
            int i10 = ncz6mJ.jy5Wq;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                ncz6mJ.jy5Wq = i10 - Integer.MIN_VALUE;
            } else {
                ncz6mJ = new Ncz6mJ(this, continuationImpl);
            }
        } else {
            ncz6mJ = new Ncz6mJ(this, continuationImpl);
        }
        Object obj = ncz6mJ.zhrt;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = ncz6mJ.jy5Wq;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            mY3jR = eLbhX59K;
            ncz6mJ.ihueSqAL = mY3jR;
            ncz6mJ.jy5Wq = 1;
            if (mY3jR.osx7Pl0E(null, ncz6mJ) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p349lb.MY3jR mY3jR2 = ncz6mJ.ihueSqAL;
            ResultKt.throwOnFailure(obj);
            mY3jR = mY3jR2;
        }
        try {
            kotlinx.coroutines.ZTkvew3 zTkvew3AXYSYCVY = zDWsfFRp;
            if (zTkvew3AXYSYCVY == null || zTkvew3AXYSYCVY.yxejkub()) {
                if (aXYSYCVY != IDClkQ0.FRESH) {
                    if (ivfTYNl > 0) {
                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(QChIE25g.njNibPNp, null, null, new S9Hj6Bxi(null), 3, null);
                        zDWsfFRp = zTkvew3AXYSYCVY;
                    } else if (!dUI84) {
                        dUI84 = true;
                        LogUtil.INSTANCE.getClass();
                    }
                }
                zTkvew3AXYSYCVY = null;
            }
            return zTkvew3AXYSYCVY;
        } finally {
            mY3jR.dUI84(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zDWsfFRp(ContinuationImpl continuationImpl) {
        QeEV5ji qeEV5ji;
        p349lb.MY3jR mY3jR;
        if (continuationImpl instanceof QeEV5ji) {
            qeEV5ji = (QeEV5ji) continuationImpl;
            int i10 = qeEV5ji.jy5Wq;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                qeEV5ji.jy5Wq = i10 - Integer.MIN_VALUE;
            } else {
                qeEV5ji = new QeEV5ji(this, continuationImpl);
            }
        } else {
            qeEV5ji = new QeEV5ji(this, continuationImpl);
        }
        Object obj = qeEV5ji.zhrt;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = qeEV5ji.jy5Wq;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            p349lb.MY3jR mY3jR2 = eLbhX59K;
            qeEV5ji.ihueSqAL = mY3jR2;
            qeEV5ji.jy5Wq = 1;
            if (mY3jR2.osx7Pl0E(null, qeEV5ji) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mY3jR = mY3jR2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR = qeEV5ji.ihueSqAL;
            ResultKt.throwOnFailure(obj);
        }
        try {
            ivfTYNl = 0;
            return Unit.INSTANCE;
        } finally {
            mY3jR.dUI84(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0069  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0076, code lost:
    
        if (r8 == r1) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zPJpxWz(kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof tf9n8a5.IWF8xU2q
            if (r0 == 0) goto L13
            r0 = r8
            tf9n8a5.IWF8xU2q r0 = (tf9n8a5.IWF8xU2q) r0
            int r1 = r0.jy5Wq
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.jy5Wq = r1
            goto L18
        L13:
            tf9n8a5.IWF8xU2q r0 = new tf9n8a5.IWF8xU2q
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.zhrt
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.jy5Wq
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L42
            if (r2 == r6) goto L3c
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            kotlin.ResultKt.throwOnFailure(r8)
            goto L79
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L38:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L65
        L3c:
            tf9n8a5.CPitRVD r2 = r0.ihueSqAL
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5a
        L42:
            kotlin.ResultKt.throwOnFailure(r8)
            tf9n8a5.IDClkQ0 r8 = tf9n8a5.CPitRVD.aXYSYCVY
            tf9n8a5.IDClkQ0 r2 = tf9n8a5.IDClkQ0.FRESH
            if (r8 != r2) goto L4e
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L4e:
            r0.ihueSqAL = r7
            r0.jy5Wq = r6
            java.lang.Object r8 = r7.qLLw0g(r0)
            if (r8 != r1) goto L59
            goto L78
        L59:
            r2 = r7
        L5a:
            r0.ihueSqAL = r3
            r0.jy5Wq = r5
            java.lang.Object r8 = r2.rjljd6i(r0)
            if (r8 != r1) goto L65
            goto L78
        L65:
            kotlinx.coroutines.ZTkvew3 r8 = (kotlinx.coroutines.ZTkvew3) r8
            if (r8 == 0) goto L7b
            tf9n8a5.AjKBk r2 = new tf9n8a5.AjKBk
            r2.<init>(r8, r3)
            r0.jy5Wq = r4
            r3 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r8 = kotlinx.coroutines.PxxW8Q1.ivfTYNl(r3, r2, r0)
            if (r8 != r1) goto L79
        L78:
            return r1
        L79:
            kotlin.Unit r8 = (kotlin.Unit) r8
        L7b:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: tf9n8a5.CPitRVD.zPJpxWz(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
