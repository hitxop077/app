package Z9;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class OkJT6HP extends SuspendLambda implements Function2 {
    public final /* synthetic */ ApplicationInfo ihueSqAL;
    public final /* synthetic */ List jy5Wq;
    public final /* synthetic */ Rule yDLVZ;
    public final /* synthetic */ Context zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OkJT6HP(ApplicationInfo applicationInfo, Context context, Rule rule, List list, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = applicationInfo;
        this.zhrt = context;
        this.yDLVZ = rule;
        this.jy5Wq = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OkJT6HP(this.ihueSqAL, this.zhrt, this.yDLVZ, this.jy5Wq, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OkJT6HP) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws PackageManager.NameNotFoundException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        ApplicationInfo applicationInfo = this.ihueSqAL;
        String str = applicationInfo.sourceDir;
        String str2 = applicationInfo.nativeLibraryDir;
        ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
        Context context = this.zhrt;
        Intrinsics.checkNotNull(str);
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, packageName, 0, false, 6, (Object) null);
        Integer numValueOf = Integer.valueOf(iIndexOf$default);
        if (iIndexOf$default == -1) {
            numValueOf = null;
        }
        String strTake = numValueOf != null ? StringsKt.take(str, context.getPackageName().length() + numValueOf.intValue()) : null;
        LogUtil.INSTANCE.getClass();
        Context context2 = this.zhrt;
        Intrinsics.checkNotNull(str2);
        String packageName2 = context2.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName2, "getPackageName(...)");
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str2, packageName2, 0, false, 6, (Object) null);
        Integer numValueOf2 = Integer.valueOf(iIndexOf$default2);
        if (iIndexOf$default2 == -1) {
            numValueOf2 = null;
        }
        String strTake2 = numValueOf2 != null ? StringsKt.take(str2, context2.getPackageName().length() + numValueOf2.intValue()) : null;
        if (strTake != null) {
            Rule rule = this.yDLVZ;
            List<String> list = this.jy5Wq;
            if (strTake2 != null) {
                if (!Intrinsics.areEqual(strTake, strTake2)) {
                    NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                    String resultInfo = strTake + "!" + strTake2 + "|" + ANa7XE.asrpyB(NVYHbAY.yDLVZ());
                    Intrinsics.checkNotNullParameter(rule, "rule");
                    Intrinsics.checkNotNullParameter(resultInfo, "resultInfo");
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new V9.LzHtV(rule, resultInfo, null), 2, null);
                }
                for (String str3 : list) {
                    boolean z10 = false;
                    if (StringsKt.contains$default((CharSequence) strTake, (CharSequence) str3, false, 2, (Object) null)) {
                        ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
                        NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                        String resultInfo2 = strTake + "#" + str3 + "|" + ANa7XE.asrpyB(NVYHbAY.yDLVZ());
                        Intrinsics.checkNotNullParameter(rule, "rule");
                        Intrinsics.checkNotNullParameter(resultInfo2, "resultInfo");
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new V9.LzHtV(rule, resultInfo2, null), 2, null);
                        z10 = false;
                    }
                    if (StringsKt.contains$default(strTake2, str3, z10, 2, (Object) null)) {
                        ANa7XE aNa7XE3 = ANa7XE.eszJ2B0a;
                        NVYHbAY nVYHbAY3 = N5ObrQe.zhrt;
                        String resultInfo3 = strTake2 + "#" + str3 + "|" + ANa7XE.asrpyB(NVYHbAY.yDLVZ());
                        Intrinsics.checkNotNullParameter(rule, "rule");
                        Intrinsics.checkNotNullParameter(resultInfo3, "resultInfo");
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new V9.LzHtV(rule, resultInfo3, null), 2, null);
                    }
                }
                return Unit.INSTANCE;
            }
        }
        return null;
    }
}
