package Z9;

import android.provider.Settings;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Triple;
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
public final class FkAZ9SA extends SuspendLambda implements Function2 {
    public final /* synthetic */ String ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FkAZ9SA(Rule rule, String str, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = str;
        this.zhrt = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FkAZ9SA(this.zhrt, this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = this.ihueSqAL;
        return new FkAZ9SA(this.zhrt, str, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            boolean zSgXstV = Ncz6mJ.sgXstV();
            if (zSgXstV) {
                return Unit.INSTANCE;
            }
            Triple triplePwNLHN6 = Ncz6mJ.pwNLHN6();
            String str = (String) triplePwNLHN6.component1();
            String str2 = (String) triplePwNLHN6.component2();
            String str3 = (String) triplePwNLHN6.component3();
            if (str == null) {
                return Unit.INSTANCE;
            }
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            boolean z10 = false;
            boolean z11 = Settings.Global.getInt(NVYHbAY.yDLVZ().getContentResolver(), "adb_enabled", 0) == 1;
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            boolean zContains$default = StringsKt.contains$default((CharSequence) str, (CharSequence) nativeInteractor.ps(38), false, 2, (Object) null);
            boolean z12 = str2 != null && StringsKt.contains$default((CharSequence) str2, (CharSequence) nativeInteractor.ps(39), false, 2, (Object) null);
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            String strBYzRfh = ANa7XE.bYzRfh(nativeInteractor.ps(30));
            boolean z13 = strBYzRfh.length() > 0 && strBYzRfh.length() >= 4;
            boolean z14 = Intrinsics.areEqual(this.ihueSqAL, "Receiver") && zContains$default && z12 && z11;
            if (Ncz6mJ.kOOHmYh(NVYHbAY.yDLVZ()) && zContains$default && z13) {
                z10 = true;
            }
            LogUtil.INSTANCE.getClass();
            if (z14 || z10) {
                String resultInfo = "initSvcAdbd:-" + str + "|usbConfig:-" + str2 + "|tcpPort:-" + str3 + "|devOptionEnabled:-" + zSgXstV + "|isADBEnable:" + z11 + "|from:-" + this.ihueSqAL;
                Rule rule = this.zhrt;
                Intrinsics.checkNotNullParameter(rule, "rule");
                Intrinsics.checkNotNullParameter(resultInfo, "resultInfo");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new V9.LzHtV(rule, resultInfo, null), 2, null);
            }
            return Unit.INSTANCE;
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
            LogUtil.error$default(logUtil, "ScanCore", e10.toString(), null, 4, null);
        }
    }
}
