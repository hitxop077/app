package M8;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class CWlPQz9u extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B7egvu f269a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CWlPQz9u(B7egvu b7egvu, Continuation continuation) {
        super(2, continuation);
        this.f269a = b7egvu;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CWlPQz9u(this.f269a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new CWlPQz9u(this.f269a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Intent intent;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        B7egvu b7egvu = this.f269a;
        int i10 = B7egvu.dNE3s;
        ArrayList arrayList = new ArrayList();
        try {
            FragmentActivity activity = b7egvu.getActivity();
            if (activity != null && (intent = (Intent) b7egvu.pz7TsV.getValue()) != null) {
                List<ResolveInfo> listQueryIntentActivities = activity.getApplicationContext().getPackageManager().queryIntentActivities(intent, 0);
                Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
                for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                    Context context = activity.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getApplicationContext(...)");
                    Intrinsics.checkNotNull(resolveInfo);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(resolveInfo, "resolveInfo");
                    String string = resolveInfo.loadLabel(context.getPackageManager()).toString();
                    String packageName = resolveInfo.activityInfo.packageName;
                    Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                    arrayList.add(new WywG0aI(string, packageName, activityInfo.name, activityInfo.loadIcon(context.getPackageManager())));
                }
            }
        } catch (Exception e10) {
            BankPpsExtensions.INSTANCE.printStackTraceIfDebug(e10);
        }
        b7egvu.xINpNt2d = arrayList;
        this.f269a.fdmP9GD.clear();
        ArrayList arrayList2 = this.f269a.xINpNt2d;
        ArrayList arrayList3 = null;
        if (arrayList2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originalAppsList");
            arrayList2 = null;
        }
        if (arrayList2.size() <= 7) {
            B7egvu b7egvu2 = this.f269a;
            ArrayList arrayList4 = b7egvu2.fdmP9GD;
            ArrayList arrayList5 = b7egvu2.xINpNt2d;
            if (arrayList5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("originalAppsList");
            } else {
                arrayList3 = arrayList5;
            }
            return Boxing.boxBoolean(arrayList4.addAll(arrayList3));
        }
        B7egvu b7egvu3 = this.f269a;
        ArrayList arrayList6 = b7egvu3.fdmP9GD;
        ArrayList arrayList7 = b7egvu3.xINpNt2d;
        if (arrayList7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originalAppsList");
            arrayList7 = null;
        }
        arrayList6.addAll(arrayList7.subList(0, 7));
        Context context2 = this.f269a.getContext();
        if (context2 == null) {
            return null;
        }
        B7egvu b7egvu4 = this.f269a;
        String string2 = context2.getString(DfHk7.bank_pps_more_label);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return Boxing.boxBoolean(b7egvu4.fdmP9GD.add(new WywG0aI(string2, "MORE", "", epklhjf.MY3jR.aXYSYCVY(context2, S9Hj6Bxi.bank_pps_ic_pps_more))));
    }
}
