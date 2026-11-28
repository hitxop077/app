package Z9;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Params;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class S9Hj6Bxi extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;
    public final /* synthetic */ Context zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S9Hj6Bxi(Rule rule, Context context, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
        this.zhrt = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new S9Hj6Bxi(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new S9Hj6Bxi(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String installerPackageName;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            new ArrayList();
            ArrayList arrayList = new ArrayList();
            List<Params> addparmsList = this.ihueSqAL.getAddparmsList();
            Intrinsics.checkNotNull(addparmsList);
            if (addparmsList.isEmpty()) {
                arrayList = new ArrayList(CollectionsKt.listOf((Object[]) new String[]{tqdchUKWAvwgVj.umNDQqXzqBFnjY, "com.google.android.feedback", "com.sec.android.app.samsungapps", "com.vivo.appstore", "com.xiaomi.mipicks", "com.coloros.oshare", "com.huawei.appmarket"}));
            } else {
                Iterator<Params> it2 = addparmsList.iterator();
                while (it2.hasNext()) {
                    String addpar1 = it2.next().getAddpar1();
                    Intrinsics.checkNotNull(addpar1);
                    arrayList.add(addpar1);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                installerPackageName = this.zhrt.getPackageManager().getInstallSourceInfo(this.zhrt.getPackageName()).getInstallingPackageName();
                String initiatingPackageName = this.zhrt.getPackageManager().getInstallSourceInfo(this.zhrt.getPackageName()).getInitiatingPackageName();
                String originatingPackageName = this.zhrt.getPackageManager().getInstallSourceInfo(this.zhrt.getPackageName()).getOriginatingPackageName();
                PackageInfo packageInfo = this.zhrt.getPackageManager().getPackageInfo(this.zhrt.getPackageName(), 0);
                long j10 = packageInfo.firstInstallTime;
                long j11 = packageInfo.lastUpdateTime;
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
                arrayList2.add(String.valueOf(initiatingPackageName));
                arrayList2.add(String.valueOf(originatingPackageName));
                arrayList2.add(simpleDateFormat.format(new Date(j10)).toString());
                arrayList2.add(simpleDateFormat.format(new Date(j11)).toString());
                arrayList2.add(arrayList.toString());
            } else {
                installerPackageName = this.zhrt.getPackageManager().getInstallerPackageName(this.zhrt.getPackageName());
                PackageInfo packageInfo2 = this.zhrt.getPackageManager().getPackageInfo(this.zhrt.getPackageName(), 0);
                long j12 = packageInfo2.firstInstallTime;
                long j13 = packageInfo2.lastUpdateTime;
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
                arrayList2.add(simpleDateFormat2.format(new Date(j12)).toString());
                arrayList2.add(simpleDateFormat2.format(new Date(j13)).toString());
                arrayList2.add(arrayList.toString());
            }
            LogUtil logUtil = LogUtil.INSTANCE;
            arrayList.toString();
            logUtil.getClass();
            if (installerPackageName != null && arrayList.contains(installerPackageName)) {
                if (i10 >= 30) {
                    String initiatingPackageName2 = this.zhrt.getPackageManager().getInstallSourceInfo(this.zhrt.getPackageName()).getInitiatingPackageName();
                    NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                    if (NVYHbAY.yDLVZ().getPackageManager().getInstallSourceInfo(this.zhrt.getPackageName()).getInitiatingPackageSigningInfo() == null && Intrinsics.areEqual(initiatingPackageName2, "com.android.shell")) {
                        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.xAepMXB(this.ihueSqAL, String.valueOf(installerPackageName + "|signatureOfInstaller is null#" + arrayList2));
                    } else {
                        Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
                    }
                } else {
                    Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
                }
            } else if (installerPackageName != null && installerPackageName.length() != 0) {
                Ncz6mJ ncz6mJ4 = Ncz6mJ.eszJ2B0a;
                if (!StringsKt.contains$default((CharSequence) installerPackageName, (CharSequence) tqdchUKWAvwgVj.umNDQqXzqBFnjY, false, 2, (Object) null)) {
                    Ncz6mJ.xAepMXB(this.ihueSqAL, String.valueOf(installerPackageName + "#" + arrayList2));
                } else {
                    Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
                }
            } else {
                Ncz6mJ ncz6mJ5 = Ncz6mJ.eszJ2B0a;
                if (installerPackageName != null) {
                    installerPackageName.length();
                }
                if (installerPackageName == null && Ncz6mJ.jAM6dcNA() != null) {
                    Ncz6mJ.xAepMXB(this.ihueSqAL, String.valueOf("ADB Or Others Source#" + arrayList2));
                } else {
                    Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
                }
            }
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            Ncz6mJ ncz6mJ6 = Ncz6mJ.eszJ2B0a;
            logUtil2.error("ScanUtils", ">>>>>>>>>>>> getTheInstallationSourceOfInstalledApps: Error: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
