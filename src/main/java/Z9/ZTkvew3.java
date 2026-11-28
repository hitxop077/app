package Z9;

import android.content.Context;
import android.content.pm.PackageInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Params;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ZTkvew3 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;
    public final /* synthetic */ Context zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZTkvew3(Rule rule, Context context, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
        this.zhrt = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ZTkvew3(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new ZTkvew3(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            new ArrayList();
            List<Params> addparmsList = this.ihueSqAL.getAddparmsList();
            Intrinsics.checkNotNull(addparmsList);
            String strValueOf = "";
            if (addparmsList.isEmpty()) {
                Rule rule = this.ihueSqAL;
                Intrinsics.checkNotNullParameter(rule, "rule");
                Intrinsics.checkNotNullParameter("APP VERSION EMPTY", "reason");
                Response response = new Response(Integer.valueOf(rule.getRuleid()), "ERROR", rule.getTitle(), "APP VERSION EMPTY");
                N5ObrQe n5ObrQe = N5ObrQe.jEgI;
                if (n5ObrQe != null) {
                    n5ObrQe.qrcgs(response);
                }
            } else {
                Iterator<Params> it2 = addparmsList.iterator();
                while (it2.hasNext()) {
                    strValueOf = String.valueOf(it2.next().getAddpar1());
                }
                PackageInfo packageInfo = this.zhrt.getPackageManager().getPackageInfo(this.zhrt.getPackageName(), 1);
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                String str = packageInfo.versionName;
                Intrinsics.checkNotNull(str);
                if (Ncz6mJ.d3penA(str, strValueOf)) {
                    Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
                    LogUtil.INSTANCE.getClass();
                } else {
                    LogUtil.INSTANCE.getClass();
                    Rule rule2 = this.ihueSqAL;
                    String str2 = packageInfo.versionName;
                    Intrinsics.checkNotNull(str2);
                    Ncz6mJ.xAepMXB(rule2, str2);
                }
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
            logUtil.error("ScanUtils", ">>>>>>>>>>>> isThisLowVersionApplication: Error: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
