package Z9;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class B7jyquGm {
    public static final B7jyquGm eszJ2B0a = new B7jyquGm();
    public static HashMap aXYSYCVY = new HashMap();
    public static final p349lb.MY3jR eLbhX59K = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);

    public static void dUI84(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new DztMZac(rule, null), 2, null);
    }

    public static void eLbhX59K(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new JmXmcSi(rule, null), 2, null);
    }

    public static void zDWsfFRp(Context context, Rule rule) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new Jg4Z0Io9(rule, context, null), 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object aXYSYCVY(Context context, ContinuationImpl continuationImpl) throws Throwable {
        OKFkKs oKFkKs;
        if (continuationImpl instanceof OKFkKs) {
            oKFkKs = (OKFkKs) continuationImpl;
            int i10 = oKFkKs.yDLVZ;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                oKFkKs.yDLVZ = i10 - Integer.MIN_VALUE;
            } else {
                oKFkKs = new OKFkKs(this, continuationImpl);
            }
        } else {
            oKFkKs = new OKFkKs(this, continuationImpl);
        }
        Object objAXYSYCVY = oKFkKs.ihueSqAL;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = oKFkKs.yDLVZ;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objAXYSYCVY);
            tf9n8a5.O4Wup9pT o4Wup9pT = tf9n8a5.O4Wup9pT.eszJ2B0a;
            oKFkKs.yDLVZ = 1;
            objAXYSYCVY = o4Wup9pT.aXYSYCVY(context, oKFkKs);
            if (objAXYSYCVY == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAXYSYCVY);
        }
        List list = (List) objAXYSYCVY;
        int i12 = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            int i13 = 0;
            while (it2.hasNext()) {
                ApplicationInfo applicationInfo = ((PackageInfo) it2.next()).applicationInfo;
                Intrinsics.checkNotNull(applicationInfo);
                String sourceDir = applicationInfo.sourceDir;
                Intrinsics.checkNotNullExpressionValue(sourceDir, "sourceDir");
                if (StringsKt.startsWith$default(sourceDir, "/data/app", false, 2, (Object) null) && (i13 = i13 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            i12 = i13;
        }
        return Boxing.boxInt(i12);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Iterable, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [int] */
    /* JADX WARN: Type inference failed for: r19v0, types: [Z9.B7jyquGm] */
    public final Object eszJ2B0a(Context context, String str, ContinuationImpl continuationImpl) throws Throwable {
        XR9Xco xR9Xco;
        boolean z10;
        double dDoubleValue;
        int i10;
        double dSqrt;
        int i11;
        int i12;
        String str2;
        ?? r13;
        if (continuationImpl instanceof XR9Xco) {
            xR9Xco = (XR9Xco) continuationImpl;
            int i13 = xR9Xco.jEgI;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                xR9Xco.jEgI = i13 - Integer.MIN_VALUE;
            } else {
                xR9Xco = new XR9Xco(this, continuationImpl);
            }
        } else {
            xR9Xco = new XR9Xco(this, continuationImpl);
        }
        Object obj = xR9Xco.yfQ3r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i14 = xR9Xco.jEgI;
        try {
            if (i14 == 0) {
                ResultKt.throwOnFailure(obj);
                PackageManager packageManager = context.getPackageManager();
                NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                String strPs = nativeInteractor.ps(25);
                String strPs2 = nativeInteractor.ps(26);
                ArrayList arrayList = new ArrayList();
                for (int i15 = 0; i15 < 11; i15++) {
                    for (int i16 = 0; i16 < 10; i16++) {
                        try {
                            packageManager.getPackageInfo(strPs, 4239);
                        } catch (Exception unused) {
                        }
                        try {
                            packageManager.getPackageInfo(strPs2, 4239);
                        } catch (Exception unused2) {
                        }
                    }
                    long jNanoTime = System.nanoTime();
                    for (int i17 = 0; i17 < 100; i17++) {
                        try {
                            packageManager.getPackageInfo(strPs, 4239);
                        } catch (Exception unused3) {
                        }
                    }
                    long jNanoTime2 = System.nanoTime() - jNanoTime;
                    long j10 = 1000;
                    try {
                        long j11 = jNanoTime2 / j10;
                        long jNanoTime3 = System.nanoTime();
                        z10 = false;
                        for (int i18 = 0; i18 < 100; i18++) {
                            try {
                                packageManager.getPackageInfo(strPs2, 4239);
                            } catch (Exception unused4) {
                            }
                        }
                        try {
                            arrayList.add(Boxing.boxDouble(j11 / RangesKt.coerceAtLeast((System.nanoTime() - jNanoTime3) / j10, 1L)));
                        } catch (Exception e10) {
                            e = e10;
                            LogUtil.error$default(LogUtil.INSTANCE, "TimeDetector", e.toString(), null, 4, null);
                            return Boxing.boxBoolean(z10);
                        }
                    } catch (Exception e11) {
                        e = e11;
                        z10 = false;
                        LogUtil.error$default(LogUtil.INSTANCE, "TimeDetector", e.toString(), null, 4, null);
                        return Boxing.boxBoolean(z10);
                    }
                }
                z10 = false;
                List listSorted = CollectionsKt.sorted(arrayList);
                dDoubleValue = ((Number) listSorted.get(listSorted.size() / 2)).doubleValue();
                if (arrayList.isEmpty()) {
                    i10 = 0;
                } else {
                    int size = arrayList.size();
                    int i19 = 0;
                    int i20 = 0;
                    while (i19 < size) {
                        Object obj2 = arrayList.get(i19);
                        i19++;
                        if (((Number) obj2).doubleValue() > 1.1d && (i20 = i20 + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                    i10 = i20;
                }
                double dAverageOfDouble = CollectionsKt.averageOfDouble(arrayList);
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                int size2 = arrayList.size();
                int i21 = 0;
                while (i21 < size2) {
                    Object obj3 = arrayList.get(i21);
                    i21++;
                    arrayList2.add(Boxing.boxDouble(Math.pow(((Number) obj3).doubleValue() - dAverageOfDouble, 2)));
                    dAverageOfDouble = dAverageOfDouble;
                }
                dSqrt = Math.sqrt(CollectionsKt.averageOfDouble(arrayList2)) / dAverageOfDouble;
                int i22 = (dDoubleValue <= 1.155d || i10 < 6 || dSqrt >= 0.4d) ? 0 : 1;
                int i23 = (dDoubleValue <= 1.15d || i10 < 6) ? 0 : 1;
                xR9Xco.ihueSqAL = str;
                xR9Xco.zhrt = arrayList;
                xR9Xco.yDLVZ = dDoubleValue;
                xR9Xco.xqdx76rP = i10;
                xR9Xco.jy5Wq = dSqrt;
                xR9Xco.qrcgs = i22;
                xR9Xco.g7XfShe = i23;
                xR9Xco.jEgI = 1;
                Object objIvfTYNl = ivfTYNl(context, xR9Xco);
                if (objIvfTYNl == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i11 = i23;
                i12 = i22;
                obj = objIvfTYNl;
                str2 = str;
                r13 = arrayList;
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i11 = xR9Xco.g7XfShe;
                i12 = xR9Xco.qrcgs;
                dSqrt = xR9Xco.jy5Wq;
                i10 = xR9Xco.xqdx76rP;
                dDoubleValue = xR9Xco.yDLVZ;
                ArrayList arrayList3 = xR9Xco.zhrt;
                str2 = xR9Xco.ihueSqAL;
                ResultKt.throwOnFailure(obj);
                z10 = false;
                r13 = arrayList3;
            }
            String string = StringsKt.trim((CharSequence) obj).toString();
            HashMap map = aXYSYCVY;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(r13, 10));
            int size3 = r13.size();
            for (?? r14 = z10; r14 < size3; r14++) {
                String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Boxing.boxDouble(((Number) r13.get(r14)).doubleValue())}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                arrayList4.add(str3);
                i11 = i11;
                i12 = i12;
            }
            int i24 = i11;
            int i25 = i12;
            String str4 = String.format("%.3f", Arrays.copyOf(new Object[]{Boxing.boxDouble(dDoubleValue)}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            map.put(str2, StringsKt.trimMargin$default("\n        |Ratios: " + arrayList4 + "\n        |Median: " + str4 + "\n        |Votes: " + i10 + "/11\n        |CoefficientOfVariation: " + dSqrt + "\n        |WithCoefficientDetection: " + (i25 != 0 ? true : z10) + "\n        |ExtraInfo: " + string + "\n        |DETECTED: " + (i24 != 0 ? true : z10) + "\n    ", null, 1, null));
            LogUtil logUtil = LogUtil.INSTANCE;
            aXYSYCVY.values().toString();
            logUtil.getClass();
            return Boxing.boxBoolean(i24 != 0 ? true : z10);
        } catch (Exception e12) {
            e = e12;
            z10 = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ivfTYNl(Context context, ContinuationImpl continuationImpl) throws Throwable {
        W4ATocO w4ATocO;
        String str;
        boolean z10;
        if (continuationImpl instanceof W4ATocO) {
            w4ATocO = (W4ATocO) continuationImpl;
            int i10 = w4ATocO.xqdx76rP;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w4ATocO.xqdx76rP = i10 - Integer.MIN_VALUE;
            } else {
                w4ATocO = new W4ATocO(this, continuationImpl);
            }
        } else {
            w4ATocO = new W4ATocO(this, continuationImpl);
        }
        Object obj = w4ATocO.yDLVZ;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = w4ATocO.xqdx76rP;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                String string = StringsKt.trim((CharSequence) tf9n8a5.Jg4Z0Io9.aXYSYCVY("stat -c %h /data/app", true)).toString();
                boolean zOG3PNj = Ncz6mJ.oG3PNj();
                w4ATocO.ihueSqAL = string;
                w4ATocO.zhrt = zOG3PNj;
                w4ATocO.xqdx76rP = 1;
                Object objAXYSYCVY = aXYSYCVY(context, w4ATocO);
                if (objAXYSYCVY == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = string;
                obj = objAXYSYCVY;
                z10 = zOG3PNj;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = w4ATocO.zhrt;
                str = w4ATocO.ihueSqAL;
                ResultKt.throwOnFailure(obj);
            }
            return "isQueryPermissionEnabled:" + z10 + "|" + obj + "|statApps:" + str;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "TimeDetector", e10.toString(), null, 4, null);
            return Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0084, code lost:
    
        if (r8 == r1) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object osx7Pl0E(android.content.Context r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof Z9.Xad7syi
            if (r0 == 0) goto L13
            r0 = r8
            Z9.Xad7syi r0 = (Z9.Xad7syi) r0
            int r1 = r0.xqdx76rP
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.xqdx76rP = r1
            goto L18
        L13:
            Z9.Xad7syi r0 = new Z9.Xad7syi
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.yDLVZ
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.xqdx76rP
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L47
            if (r2 == r5) goto L3f
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.throwOnFailure(r8)
            goto L87
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            android.content.Context r7 = r0.zhrt
            Z9.B7jyquGm r2 = r0.ihueSqAL
            kotlin.ResultKt.throwOnFailure(r8)
            goto L77
        L3f:
            android.content.Context r7 = r0.zhrt
            Z9.B7jyquGm r2 = r0.ihueSqAL
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5a
        L47:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.ihueSqAL = r6
            r0.zhrt = r7
            r0.xqdx76rP = r5
            java.lang.String r8 = "one"
            java.lang.Object r8 = r6.eszJ2B0a(r7, r8, r0)
            if (r8 != r1) goto L59
            goto L86
        L59:
            r2 = r6
        L5a:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L68
            r7 = 0
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            return r7
        L68:
            r0.ihueSqAL = r2
            r0.zhrt = r7
            r0.xqdx76rP = r4
            r4 = 100
            java.lang.Object r8 = kotlinx.coroutines.VX4rr.aXYSYCVY(r4, r0)
            if (r8 != r1) goto L77
            goto L86
        L77:
            r8 = 0
            r0.ihueSqAL = r8
            r0.zhrt = r8
            r0.xqdx76rP = r3
            java.lang.String r8 = "two"
            java.lang.Object r8 = r2.eszJ2B0a(r7, r8, r0)
            if (r8 != r1) goto L87
        L86:
            return r1
        L87:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r7 = r8.booleanValue()
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Z9.B7jyquGm.osx7Pl0E(android.content.Context, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
