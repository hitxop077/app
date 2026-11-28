package Z9;

import android.os.Build;
import com.google.gson.Gson;
import java.util.ArrayList;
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
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Params;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class FKpFo extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FKpFo(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FKpFo(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new FKpFo(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i10;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            new ArrayList();
            List<Params> addparmsList = this.ihueSqAL.getAddparmsList();
            Intrinsics.checkNotNull(addparmsList);
            LogUtil logUtil = LogUtil.INSTANCE;
            new Gson().toJson(addparmsList);
            logUtil.getClass();
            if (addparmsList.isEmpty()) {
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                Rule rule = this.ihueSqAL;
                Intrinsics.checkNotNullParameter(rule, "rule");
                Intrinsics.checkNotNullParameter("OS LIST Empty", "reason");
                Response response = new Response(Integer.valueOf(rule.getRuleid()), "ERROR", rule.getTitle(), "OS LIST Empty");
                N5ObrQe n5ObrQe = N5ObrQe.jEgI;
                if (n5ObrQe != null) {
                    n5ObrQe.qrcgs(response);
                }
            } else {
                int i11 = 0;
                for (Params params : addparmsList) {
                    String addpar1 = params.getAddpar1();
                    Intrinsics.checkNotNull(addpar1);
                    if (StringsKt.contains$default((CharSequence) addpar1, (CharSequence) ".", false, 2, (Object) null)) {
                        String addpar2 = params.getAddpar1();
                        Intrinsics.checkNotNull(addpar2);
                        i11 = Integer.parseInt((String) StringsKt.split$default((CharSequence) addpar2, new String[]{"."}, false, 0, 6, (Object) null).get(0));
                    } else {
                        String addpar3 = params.getAddpar1();
                        Intrinsics.checkNotNull(addpar3);
                        i11 = Integer.parseInt(addpar3);
                    }
                    LogUtil logUtil2 = LogUtil.INSTANCE;
                    Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                    logUtil2.getClass();
                }
                String RELEASE = Build.VERSION.RELEASE;
                Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
                if (StringsKt.contains$default((CharSequence) RELEASE, (CharSequence) ".", false, 2, (Object) null)) {
                    Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
                    i10 = Integer.parseInt((String) StringsKt.split$default((CharSequence) RELEASE, new String[]{"."}, false, 0, 6, (Object) null).get(0));
                    LogUtil logUtil3 = LogUtil.INSTANCE;
                    Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                    logUtil3.getClass();
                } else {
                    Intrinsics.checkNotNull(RELEASE);
                    i10 = Integer.parseInt(RELEASE);
                    LogUtil logUtil4 = LogUtil.INSTANCE;
                    Ncz6mJ ncz6mJ4 = Ncz6mJ.eszJ2B0a;
                    logUtil4.getClass();
                }
                if (i11 >= i10) {
                    LogUtil.INSTANCE.getClass();
                    Ncz6mJ.xAepMXB(this.ihueSqAL, tf9n8a5.KPH7ZX6.aXYSYCVY);
                } else {
                    Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
                    LogUtil.INSTANCE.getClass();
                }
            }
        } catch (Exception e10) {
            LogUtil logUtil5 = LogUtil.INSTANCE;
            Ncz6mJ ncz6mJ5 = Ncz6mJ.eszJ2B0a;
            logUtil5.error("ScanUtils", e10.toString(), e10);
        }
        return Unit.INSTANCE;
    }
}
