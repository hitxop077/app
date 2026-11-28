package yu;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import tf9n8a5.O4Wup9pT;
import tf9n8a5.PxxW8Q1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class XbU7b extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Context zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XbU7b(Context context, Continuation continuation) {
        super(2, continuation);
        this.zhrt = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new XbU7b(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new XbU7b(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                String str = MY3jR.eszJ2B0a;
                Context context = this.zhrt;
                this.ihueSqAL = 1;
                obj = MY3jR.eszJ2B0a(context, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            int i11 = 0;
            GU39Hcg gU39Hcg = null;
            for (PackageInfo packageInfo : (List) obj) {
                Object obj2 = PxxW8Q1.eszJ2B0a;
                Context context2 = this.zhrt;
                String str2 = (String) MY3jR.qLLw0g.getValue();
                String packageName = packageInfo.packageName;
                Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                if (!Intrinsics.areEqual(PxxW8Q1.eszJ2B0a(context2, str2, packageName, packageInfo.lastUpdateTime), "clean")) {
                    Context context3 = this.zhrt;
                    String packageName2 = packageInfo.packageName;
                    Intrinsics.checkNotNullExpressionValue(packageName2, "packageName");
                    PackageManager packageManager = context3.getPackageManager();
                    try {
                        Intrinsics.checkNotNull(packageManager);
                        String strDUI84 = MY3jR.dUI84(packageManager, packageName2);
                        if (strDUI84 == null) {
                            strDUI84 = MY3jR.eLbhX59K(packageManager, packageName2);
                        }
                        if (strDUI84 != null) {
                            String strZDWsfFRp = O4Wup9pT.zDWsfFRp(context3, packageName2, null, null);
                            if (strZDWsfFRp == null) {
                                strZDWsfFRp = packageName2;
                            }
                            gU39Hcg = new GU39Hcg(packageName2, strZDWsfFRp, strDUI84);
                        } else {
                            gU39Hcg = null;
                        }
                    } catch (Exception e10) {
                        LogUtil.error$default(LogUtil.INSTANCE, "KMDClass", e10.toString(), null, 4, null);
                    }
                    if (gU39Hcg != null) {
                        break;
                    }
                    Object obj3 = PxxW8Q1.eszJ2B0a;
                    Context context4 = this.zhrt;
                    String str3 = (String) MY3jR.qLLw0g.getValue();
                    String packageName3 = packageInfo.packageName;
                    Intrinsics.checkNotNullExpressionValue(packageName3, "packageName");
                    PxxW8Q1.zDWsfFRp(context4, str3, packageName3, packageInfo.lastUpdateTime, "clean");
                    i11++;
                    if (i11 % 100 == 0) {
                        PxxW8Q1.ivfTYNl(this.zhrt);
                    }
                }
            }
            Object obj4 = PxxW8Q1.eszJ2B0a;
            PxxW8Q1.ivfTYNl(this.zhrt);
            return gU39Hcg;
        } catch (Exception e11) {
            LogUtil logUtil = LogUtil.INSTANCE;
            String str4 = MY3jR.eszJ2B0a;
            LogUtil.error$default(logUtil, "KMDClass", e11.toString(), null, 4, null);
            return null;
        }
    }
}
