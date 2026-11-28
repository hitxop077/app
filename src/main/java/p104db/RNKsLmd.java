package p104db;

import Z9.ANa7XE;
import Z9.Ncz6mJ;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import p497q7.SFMiYa;
import pu.MY3jR;
import tf9n8a5.O4Wup9pT;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RNKsLmd extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Rule jy5Wq;
    public final /* synthetic */ ArrayList xqdx76rP;
    public final /* synthetic */ ArrayList yDLVZ;
    public final /* synthetic */ ItX6BnZf zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RNKsLmd(ItX6BnZf itX6BnZf, ArrayList arrayList, Rule rule, ArrayList arrayList2, Continuation continuation) {
        super(2, continuation);
        this.zhrt = itX6BnZf;
        this.yDLVZ = arrayList;
        this.jy5Wq = rule;
        this.xqdx76rP = arrayList2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RNKsLmd(this.zhrt, this.yDLVZ, this.jy5Wq, this.xqdx76rP, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RNKsLmd) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0080 A[Catch: Exception -> 0x00b7, TryCatch #0 {Exception -> 0x00b7, blocks: (B:12:0x0036, B:27:0x006a, B:28:0x007a, B:30:0x0080, B:33:0x0096, B:35:0x00a3, B:37:0x00a9, B:39:0x00b1, B:42:0x00ba, B:44:0x00d6, B:45:0x00fb, B:47:0x00ff, B:49:0x0105, B:50:0x011f, B:52:0x0127, B:53:0x0141, B:55:0x0147, B:57:0x014d, B:59:0x0155, B:60:0x0158, B:61:0x0160, B:66:0x018f, B:68:0x0193, B:62:0x0171, B:64:0x0177, B:65:0x0182, B:26:0x005c, B:14:0x003e, B:16:0x0046, B:18:0x004a, B:20:0x004e, B:24:0x0056), top: B:73:0x0036, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a3 A[Catch: Exception -> 0x00b7, TryCatch #0 {Exception -> 0x00b7, blocks: (B:12:0x0036, B:27:0x006a, B:28:0x007a, B:30:0x0080, B:33:0x0096, B:35:0x00a3, B:37:0x00a9, B:39:0x00b1, B:42:0x00ba, B:44:0x00d6, B:45:0x00fb, B:47:0x00ff, B:49:0x0105, B:50:0x011f, B:52:0x0127, B:53:0x0141, B:55:0x0147, B:57:0x014d, B:59:0x0155, B:60:0x0158, B:61:0x0160, B:66:0x018f, B:68:0x0193, B:62:0x0171, B:64:0x0177, B:65:0x0182, B:26:0x005c, B:14:0x003e, B:16:0x0046, B:18:0x004a, B:20:0x004e, B:24:0x0056), top: B:73:0x0036, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d6 A[Catch: Exception -> 0x00b7, TryCatch #0 {Exception -> 0x00b7, blocks: (B:12:0x0036, B:27:0x006a, B:28:0x007a, B:30:0x0080, B:33:0x0096, B:35:0x00a3, B:37:0x00a9, B:39:0x00b1, B:42:0x00ba, B:44:0x00d6, B:45:0x00fb, B:47:0x00ff, B:49:0x0105, B:50:0x011f, B:52:0x0127, B:53:0x0141, B:55:0x0147, B:57:0x014d, B:59:0x0155, B:60:0x0158, B:61:0x0160, B:66:0x018f, B:68:0x0193, B:62:0x0171, B:64:0x0177, B:65:0x0182, B:26:0x005c, B:14:0x003e, B:16:0x0046, B:18:0x004a, B:20:0x004e, B:24:0x0056), top: B:73:0x0036, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0147 A[Catch: Exception -> 0x00b7, TryCatch #0 {Exception -> 0x00b7, blocks: (B:12:0x0036, B:27:0x006a, B:28:0x007a, B:30:0x0080, B:33:0x0096, B:35:0x00a3, B:37:0x00a9, B:39:0x00b1, B:42:0x00ba, B:44:0x00d6, B:45:0x00fb, B:47:0x00ff, B:49:0x0105, B:50:0x011f, B:52:0x0127, B:53:0x0141, B:55:0x0147, B:57:0x014d, B:59:0x0155, B:60:0x0158, B:61:0x0160, B:66:0x018f, B:68:0x0193, B:62:0x0171, B:64:0x0177, B:65:0x0182, B:26:0x005c, B:14:0x003e, B:16:0x0046, B:18:0x004a, B:20:0x004e, B:24:0x0056), top: B:73:0x0036, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x014d A[Catch: Exception -> 0x00b7, TryCatch #0 {Exception -> 0x00b7, blocks: (B:12:0x0036, B:27:0x006a, B:28:0x007a, B:30:0x0080, B:33:0x0096, B:35:0x00a3, B:37:0x00a9, B:39:0x00b1, B:42:0x00ba, B:44:0x00d6, B:45:0x00fb, B:47:0x00ff, B:49:0x0105, B:50:0x011f, B:52:0x0127, B:53:0x0141, B:55:0x0147, B:57:0x014d, B:59:0x0155, B:60:0x0158, B:61:0x0160, B:66:0x018f, B:68:0x0193, B:62:0x0171, B:64:0x0177, B:65:0x0182, B:26:0x005c, B:14:0x003e, B:16:0x0046, B:18:0x004a, B:20:0x004e, B:24:0x0056), top: B:73:0x0036, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0155 A[Catch: Exception -> 0x00b7, TryCatch #0 {Exception -> 0x00b7, blocks: (B:12:0x0036, B:27:0x006a, B:28:0x007a, B:30:0x0080, B:33:0x0096, B:35:0x00a3, B:37:0x00a9, B:39:0x00b1, B:42:0x00ba, B:44:0x00d6, B:45:0x00fb, B:47:0x00ff, B:49:0x0105, B:50:0x011f, B:52:0x0127, B:53:0x0141, B:55:0x0147, B:57:0x014d, B:59:0x0155, B:60:0x0158, B:61:0x0160, B:66:0x018f, B:68:0x0193, B:62:0x0171, B:64:0x0177, B:65:0x0182, B:26:0x005c, B:14:0x003e, B:16:0x0046, B:18:0x004a, B:20:0x004e, B:24:0x0056), top: B:73:0x0036, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0171 A[Catch: Exception -> 0x00b7, TryCatch #0 {Exception -> 0x00b7, blocks: (B:12:0x0036, B:27:0x006a, B:28:0x007a, B:30:0x0080, B:33:0x0096, B:35:0x00a3, B:37:0x00a9, B:39:0x00b1, B:42:0x00ba, B:44:0x00d6, B:45:0x00fb, B:47:0x00ff, B:49:0x0105, B:50:0x011f, B:52:0x0127, B:53:0x0141, B:55:0x0147, B:57:0x014d, B:59:0x0155, B:60:0x0158, B:61:0x0160, B:66:0x018f, B:68:0x0193, B:62:0x0171, B:64:0x0177, B:65:0x0182, B:26:0x005c, B:14:0x003e, B:16:0x0046, B:18:0x004a, B:20:0x004e, B:24:0x0056), top: B:73:0x0036, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0177 A[Catch: Exception -> 0x00b7, TryCatch #0 {Exception -> 0x00b7, blocks: (B:12:0x0036, B:27:0x006a, B:28:0x007a, B:30:0x0080, B:33:0x0096, B:35:0x00a3, B:37:0x00a9, B:39:0x00b1, B:42:0x00ba, B:44:0x00d6, B:45:0x00fb, B:47:0x00ff, B:49:0x0105, B:50:0x011f, B:52:0x0127, B:53:0x0141, B:55:0x0147, B:57:0x014d, B:59:0x0155, B:60:0x0158, B:61:0x0160, B:66:0x018f, B:68:0x0193, B:62:0x0171, B:64:0x0177, B:65:0x0182, B:26:0x005c, B:14:0x003e, B:16:0x0046, B:18:0x004a, B:20:0x004e, B:24:0x0056), top: B:73:0x0036, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0193 A[Catch: Exception -> 0x00b7, TRY_LEAVE, TryCatch #0 {Exception -> 0x00b7, blocks: (B:12:0x0036, B:27:0x006a, B:28:0x007a, B:30:0x0080, B:33:0x0096, B:35:0x00a3, B:37:0x00a9, B:39:0x00b1, B:42:0x00ba, B:44:0x00d6, B:45:0x00fb, B:47:0x00ff, B:49:0x0105, B:50:0x011f, B:52:0x0127, B:53:0x0141, B:55:0x0147, B:57:0x014d, B:59:0x0155, B:60:0x0158, B:61:0x0160, B:66:0x018f, B:68:0x0193, B:62:0x0171, B:64:0x0177, B:65:0x0182, B:26:0x005c, B:14:0x003e, B:16:0x0046, B:18:0x004a, B:20:0x004e, B:24:0x0056), top: B:73:0x0036, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x011f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x007a A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x00d6, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objAXYSYCVY;
        List list;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ApplicationInfo applicationInfo;
        ArrayList arrayList4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            O4Wup9pT o4Wup9pT = O4Wup9pT.eszJ2B0a;
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Context contextYDLVZ = NVYHbAY.yDLVZ();
            this.ihueSqAL = 1;
            objAXYSYCVY = o4Wup9pT.aXYSYCVY(contextYDLVZ, this);
            if (objAXYSYCVY == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objAXYSYCVY = obj;
        }
        List<PackageInfo> list2 = (List) objAXYSYCVY;
        try {
            MY3jR mY3jR = this.zhrt.eLbhX59K;
            mY3jR.getClass();
            try {
                if (mY3jR.aXYSYCVY.isEmpty() && N5ObrQe.ewJcJR) {
                    List listAXYSYCVY = N5ObrQe.fih7CMk != null ? vu.MY3jR.aXYSYCVY() : null;
                    Intrinsics.checkNotNull(listAXYSYCVY);
                    mY3jR.aXYSYCVY = listAXYSYCVY;
                    list = mY3jR.aXYSYCVY;
                    arrayList = new ArrayList();
                    arrayList2 = new ArrayList();
                    for (PackageInfo packageInfo : list2) {
                        this.zhrt.getClass();
                        applicationInfo = packageInfo.applicationInfo;
                        Intrinsics.checkNotNull(applicationInfo);
                        if ((applicationInfo.flags & 1) != 0) {
                            arrayList4 = this.yDLVZ;
                            Intrinsics.checkNotNull(arrayList4);
                            if (arrayList4.contains(packageInfo.packageName)) {
                                if (ANa7XE.hOK23P5()) {
                                    arrayList2.add(packageInfo.packageName);
                                }
                                if (!arrayList.contains(packageInfo.packageName + "|" + packageInfo.versionName)) {
                                    arrayList.add(packageInfo.packageName + "|" + packageInfo.versionName);
                                    ItX6BnZf itX6BnZf = this.zhrt;
                                    Rule rule = this.jy5Wq;
                                    String packageName = packageInfo.packageName;
                                    Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                                    itX6BnZf.osx7Pl0E(rule, packageName, "packageName");
                                }
                            }
                            if (!N5ObrQe.ewJcJR) {
                                if (list.isEmpty()) {
                                    ItX6BnZf itX6BnZf2 = this.zhrt;
                                    itX6BnZf2.getClass();
                                    Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new MY3jR(packageInfo, itX6BnZf2, null), 2, null);
                                } else if (!list.contains(packageInfo.packageName)) {
                                    ItX6BnZf itX6BnZf3 = this.zhrt;
                                    itX6BnZf3.getClass();
                                    Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new MY3jR(packageInfo, itX6BnZf3, null), 2, null);
                                }
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        if (ANa7XE.hOK23P5()) {
                            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                            Ncz6mJ.rtsRj(this.jy5Wq.getRuleid());
                        }
                        Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(this.jy5Wq.getRuleid(), this.jy5Wq);
                    } else {
                        if (ANa7XE.hOK23P5()) {
                            arrayList3 = N5ObrQe.tyOfme;
                            if (!arrayList3.isEmpty()) {
                                arrayList3.clear();
                            }
                            arrayList3.addAll(arrayList2);
                            Ncz6mJ.aB0u11(SFMiYa.REQUEST_CODE_PROMO_ADD_MONEY, arrayList3);
                        }
                        ItX6BnZf itX6BnZf4 = this.zhrt;
                        Rule rule2 = this.jy5Wq;
                        String string = arrayList.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        itX6BnZf4.zPJpxWz(rule2, string);
                    }
                    if (N5ObrQe.ewJcJR) {
                        this.zhrt.dUI84(this.jy5Wq, this.xqdx76rP, list2);
                    }
                } else {
                    list = mY3jR.aXYSYCVY;
                    arrayList = new ArrayList();
                    arrayList2 = new ArrayList();
                    while (r9.hasNext()) {
                        this.zhrt.getClass();
                        applicationInfo = packageInfo.applicationInfo;
                        Intrinsics.checkNotNull(applicationInfo);
                        if ((applicationInfo.flags & 1) != 0) {
                            arrayList4 = this.yDLVZ;
                            Intrinsics.checkNotNull(arrayList4);
                            if (arrayList4.contains(packageInfo.packageName)) {
                                if (ANa7XE.hOK23P5() && !arrayList2.contains(packageInfo.packageName)) {
                                    arrayList2.add(packageInfo.packageName);
                                }
                                if (!arrayList.contains(packageInfo.packageName + "|" + packageInfo.versionName)) {
                                    arrayList.add(packageInfo.packageName + "|" + packageInfo.versionName);
                                    ItX6BnZf itX6BnZf5 = this.zhrt;
                                    Rule rule3 = this.jy5Wq;
                                    String packageName2 = packageInfo.packageName;
                                    Intrinsics.checkNotNullExpressionValue(packageName2, "packageName");
                                    itX6BnZf5.osx7Pl0E(rule3, packageName2, "packageName");
                                }
                            }
                            if (!N5ObrQe.ewJcJR) {
                                if (list.isEmpty()) {
                                    ItX6BnZf itX6BnZf6 = this.zhrt;
                                    itX6BnZf6.getClass();
                                    Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new MY3jR(packageInfo, itX6BnZf6, null), 2, null);
                                } else if (!list.contains(packageInfo.packageName)) {
                                    ItX6BnZf itX6BnZf7 = this.zhrt;
                                    itX6BnZf7.getClass();
                                    Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new MY3jR(packageInfo, itX6BnZf7, null), 2, null);
                                }
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        if (ANa7XE.hOK23P5()) {
                            arrayList3 = N5ObrQe.tyOfme;
                            if (!arrayList3.isEmpty()) {
                                arrayList3.clear();
                            }
                            arrayList3.addAll(arrayList2);
                            Ncz6mJ.aB0u11(SFMiYa.REQUEST_CODE_PROMO_ADD_MONEY, arrayList3);
                        }
                        ItX6BnZf itX6BnZf8 = this.zhrt;
                        Rule rule4 = this.jy5Wq;
                        String string2 = arrayList.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        itX6BnZf8.zPJpxWz(rule4, string2);
                    } else {
                        if (ANa7XE.hOK23P5()) {
                            Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                            Ncz6mJ.rtsRj(this.jy5Wq.getRuleid());
                        }
                        Ncz6mJ ncz6mJ4 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(this.jy5Wq.getRuleid(), this.jy5Wq);
                    }
                    if (N5ObrQe.ewJcJR) {
                        this.zhrt.dUI84(this.jy5Wq, this.xqdx76rP, list2);
                    }
                }
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, "SharePrefSingleton", e10.toString(), null, 4, null);
            }
        } catch (Exception e11) {
            LogUtil logUtil = LogUtil.INSTANCE;
            ItX6BnZf itX6BnZf9 = this.zhrt;
            ItX6BnZf itX6BnZf10 = ItX6BnZf.zDWsfFRp;
            itX6BnZf9.getClass();
            logUtil.error("AppBlockListing", e11.toString(), e11);
        }
        return Unit.INSTANCE;
    }
}
