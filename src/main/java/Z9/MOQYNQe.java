package Z9;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.provider.Settings;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MOQYNQe extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;
    public final /* synthetic */ String zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MOQYNQe(Rule rule, String str, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
        this.zhrt = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MOQYNQe(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new MOQYNQe(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:25:0x00db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x00dd A[Catch: Exception -> 0x001d, TryCatch #1 {Exception -> 0x001d, blocks: (B:3:0x000a, B:5:0x0010, B:8:0x0021, B:12:0x0050, B:13:0x0058, B:19:0x006f, B:21:0x009e, B:24:0x00bc, B:26:0x00dd, B:28:0x00e7, B:29:0x0108), top: B:37:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0108 A[Catch: Exception -> 0x001d, TRY_LEAVE, TryCatch #1 {Exception -> 0x001d, blocks: (B:3:0x000a, B:5:0x0010, B:8:0x0021, B:12:0x0050, B:13:0x0058, B:19:0x006f, B:21:0x009e, B:24:0x00bc, B:26:0x00dd, B:28:0x00e7, B:29:0x0108), top: B:37:0x000a }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z10;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            boolean zSgXstV = Ncz6mJ.sgXstV();
            if (zSgXstV) {
                Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
            } else {
                Intent intent = new Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS");
                Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity);
                ComponentName componentNameResolveActivity = intent.resolveActivity(currentActivity.getPackageManager());
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                boolean z11 = Settings.Global.getInt(NVYHbAY.yDLVZ().getContentResolver(), "adb_wifi_enabled", 1) > 0;
                boolean zKOOHmYh = Ncz6mJ.kOOHmYh(NVYHbAY.yDLVZ());
                try {
                    z10 = Settings.Global.getInt(NVYHbAY.yDLVZ().getContentResolver(), "adb_enabled") == 1;
                } catch (Settings.SettingNotFoundException unused) {
                }
                if (componentNameResolveActivity != null) {
                    String string = componentNameResolveActivity.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    String lowerCase = string.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    Locale locale2 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                    String lowerCase2 = "DashboardActivity".toLowerCase(locale2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) lowerCase2, false, 2, (Object) null)) {
                        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.xAepMXB(this.ihueSqAL, componentNameResolveActivity + "|" + zSgXstV);
                    } else if (!zKOOHmYh && z11) {
                        LogUtil.INSTANCE.getClass();
                        Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.xAepMXB(this.ihueSqAL, zKOOHmYh + "|" + z11);
                    } else if (z10 || !Intrinsics.areEqual(this.zhrt, "Receiver")) {
                        Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
                    } else {
                        LogUtil.INSTANCE.getClass();
                        Ncz6mJ ncz6mJ4 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.xAepMXB(this.ihueSqAL, z10 + "|" + this.zhrt);
                    }
                } else if (!zKOOHmYh) {
                    if (z10) {
                        Ncz6mJ ncz6mJ5 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
                    } else {
                        Ncz6mJ ncz6mJ6 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
                    }
                } else if (z10) {
                    Ncz6mJ ncz6mJ7 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
                } else {
                    Ncz6mJ ncz6mJ8 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
                }
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            LogUtil.error$default(logUtil, "ScanCore", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
