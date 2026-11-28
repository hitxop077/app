package Ac;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Bv3FS {
    public static final Bv3FS eszJ2B0a = new Bv3FS();

    public static final void ivfTYNl(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public static final Unit zDWsfFRp(Function1 function1, String str) {
        if (str != null) {
            function1.invoke(str);
        }
        return Unit.INSTANCE;
    }

    public final void dUI84(Context context, String str, HashMap map, String str2) {
        Bundle bundle;
        if (context == null || str == null) {
            return;
        }
        try {
            if (!StringsKt.isBlank(str) && Intrinsics.areEqual("release", str2)) {
                if (map == null || map.isEmpty()) {
                    bundle = null;
                } else {
                    bundle = new Bundle();
                    for (Object obj : map.entrySet()) {
                        Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                        Map.Entry entry = (Map.Entry) obj;
                        Object key = entry.getKey();
                        Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
                        Object value = entry.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
                        bundle.putString((String) key, (String) value);
                    }
                }
                FirebaseAnalytics.getInstance(context).aXYSYCVY(str, bundle);
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void eLbhX59K(Context context, final Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (context != null) {
            Task taskEszJ2B0a = FirebaseAnalytics.getInstance(context).eszJ2B0a();
            Intrinsics.checkNotNullExpressionValue(taskEszJ2B0a, "getAppInstanceId(...)");
            final Function1 function1 = new Function1() { // from class: Ac.JQAVH
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Bv3FS.zDWsfFRp(callback, (String) obj);
                }
            };
            taskEszJ2B0a.oZ7qYn(new OnSuccessListener() { // from class: Ac.Lx1jI
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    Bv3FS.ivfTYNl(function1, obj);
                }
            });
        }
    }

    public final void osx7Pl0E(Context context, String name, String value) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        FirebaseAnalytics.getInstance(context).eLbhX59K(name, value);
    }
}
