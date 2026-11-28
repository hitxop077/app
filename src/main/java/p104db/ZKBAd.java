package p104db;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import p021ai.protectt.app.security.shouldnotobfuscated.dto.BlackListAppInfo;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import pu.MY3jR;
import tf9n8a5.CWlPQz9u;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ZKBAd extends SuspendLambda implements Function2 {
    public final /* synthetic */ List ihueSqAL;
    public final /* synthetic */ Rule jy5Wq;
    public final /* synthetic */ ArrayList yDLVZ;
    public final /* synthetic */ ItX6BnZf zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZKBAd(List list, ItX6BnZf itX6BnZf, ArrayList arrayList, Rule rule, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = list;
        this.zhrt = itX6BnZf;
        this.yDLVZ = arrayList;
        this.jy5Wq = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ZKBAd(this.ihueSqAL, this.zhrt, this.yDLVZ, this.jy5Wq, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ZKBAd) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String appHashTwo;
        String appHashThree;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            for (PackageInfo packageInfo : this.ihueSqAL) {
                ItX6BnZf itX6BnZf = this.zhrt;
                ItX6BnZf itX6BnZf2 = ItX6BnZf.zDWsfFRp;
                itX6BnZf.getClass();
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                Intrinsics.checkNotNull(applicationInfo);
                if ((applicationInfo.flags & 1) == 0) {
                    String packageName = packageInfo.packageName;
                    Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                    this.zhrt.eLbhX59K.getClass();
                    BlackListAppInfo blackListAppInfoEszJ2B0a = MY3jR.eszJ2B0a(packageName);
                    if (blackListAppInfoEszJ2B0a != null) {
                        String appHashOne = blackListAppInfoEszJ2B0a.getAppHashOne();
                        if (appHashOne == null || appHashOne.length() == 0 || (appHashTwo = blackListAppInfoEszJ2B0a.getAppHashTwo()) == null || appHashTwo.length() == 0 || (appHashThree = blackListAppInfoEszJ2B0a.getAppHashThree()) == null || appHashThree.length() == 0 || !Intrinsics.areEqual(packageInfo.versionName, blackListAppInfoEszJ2B0a.getAppVersion())) {
                            ApplicationInfo applicationInfo2 = packageInfo.applicationInfo;
                            File file = new File(applicationInfo2 != null ? applicationInfo2.sourceDir : null);
                            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                            Map mapAXYSYCVY = CWlPQz9u.aXYSYCVY(file, CollectionsKt.listOf((Object[]) new String[]{nativeInteractor.getHashOne(), nativeInteractor.getHashTwo(), nativeInteractor.getHashThree()}));
                            String str = (String) mapAXYSYCVY.get(nativeInteractor.getHashOne());
                            String str2 = (String) mapAXYSYCVY.get(nativeInteractor.getHashTwo());
                            String str3 = (String) mapAXYSYCVY.get(nativeInteractor.getHashThree());
                            this.zhrt.getClass();
                            Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new VVpVRy(packageInfo, str, str2, str3, null), 2, null);
                            ItX6BnZf itX6BnZf3 = this.zhrt;
                            ArrayList arrayList = this.yDLVZ;
                            itX6BnZf3.getClass();
                            String strELbhX59K = ItX6BnZf.eLbhX59K(arrayList, str, str2, str3);
                            if (strELbhX59K.length() > 0) {
                                this.zhrt.aXYSYCVY(packageInfo.packageName + "|" + packageInfo.versionName + "(" + strELbhX59K + ")");
                                ItX6BnZf itX6BnZf4 = this.zhrt;
                                Rule rule = this.jy5Wq;
                                String packageName2 = packageInfo.packageName;
                                Intrinsics.checkNotNullExpressionValue(packageName2, "packageName");
                                itX6BnZf4.osx7Pl0E(rule, packageName2, "HashValue empty add");
                            }
                        } else {
                            ItX6BnZf itX6BnZf5 = this.zhrt;
                            ArrayList arrayList2 = this.yDLVZ;
                            String appHashOne2 = blackListAppInfoEszJ2B0a.getAppHashOne();
                            String appHashTwo2 = blackListAppInfoEszJ2B0a.getAppHashTwo();
                            String appHashThree2 = blackListAppInfoEszJ2B0a.getAppHashThree();
                            itX6BnZf5.getClass();
                            String strELbhX59K2 = ItX6BnZf.eLbhX59K(arrayList2, appHashOne2, appHashTwo2, appHashThree2);
                            if (strELbhX59K2.length() > 0) {
                                this.zhrt.aXYSYCVY(packageInfo.packageName + "|" + packageInfo.versionName + "(" + strELbhX59K2 + ")");
                                ItX6BnZf itX6BnZf6 = this.zhrt;
                                Rule rule2 = this.jy5Wq;
                                String packageName3 = packageInfo.packageName;
                                Intrinsics.checkNotNullExpressionValue(packageName3, "packageName");
                                itX6BnZf6.osx7Pl0E(rule2, packageName3, "HashValue already exit");
                            }
                        }
                    } else {
                        ApplicationInfo applicationInfo3 = packageInfo.applicationInfo;
                        File file2 = new File(applicationInfo3 != null ? applicationInfo3.sourceDir : null);
                        NativeInteractor nativeInteractor2 = NativeInteractor.INSTANCE;
                        Map mapAXYSYCVY2 = CWlPQz9u.aXYSYCVY(file2, CollectionsKt.listOf((Object[]) new String[]{nativeInteractor2.getHashOne(), nativeInteractor2.getHashTwo(), nativeInteractor2.getHashThree()}));
                        String str4 = (String) mapAXYSYCVY2.get(nativeInteractor2.getHashOne());
                        String str5 = (String) mapAXYSYCVY2.get(nativeInteractor2.getHashTwo());
                        String str6 = (String) mapAXYSYCVY2.get(nativeInteractor2.getHashThree());
                        this.zhrt.getClass();
                        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new VVpVRy(packageInfo, str4, str5, str6, null), 2, null);
                        ItX6BnZf itX6BnZf7 = this.zhrt;
                        ArrayList arrayList3 = this.yDLVZ;
                        itX6BnZf7.getClass();
                        String strELbhX59K3 = ItX6BnZf.eLbhX59K(arrayList3, str4, str5, str6);
                        if (strELbhX59K3.length() > 0) {
                            this.zhrt.aXYSYCVY(packageInfo.packageName + "|" + packageInfo.versionName + "(" + strELbhX59K3 + ")");
                            ItX6BnZf itX6BnZf8 = this.zhrt;
                            Rule rule3 = this.jy5Wq;
                            String packageName4 = packageInfo.packageName;
                            Intrinsics.checkNotNullExpressionValue(packageName4, "packageName");
                            itX6BnZf8.osx7Pl0E(rule3, packageName4, "HashValue new insert ");
                        }
                    }
                }
            }
            LogUtil logUtil = LogUtil.INSTANCE;
            ItX6BnZf itX6BnZf9 = ItX6BnZf.zDWsfFRp;
            logUtil.getClass();
            ItX6BnZf.ivfTYNl = false;
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            ItX6BnZf itX6BnZf10 = this.zhrt;
            ItX6BnZf itX6BnZf11 = ItX6BnZf.zDWsfFRp;
            itX6BnZf10.getClass();
            LogUtil.error$default(logUtil2, "AppBlockListing", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
