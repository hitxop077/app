package net.one97.paytm.phoenix.manager;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.util.IMpOqqn;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class XbU7b {
    public static final void eLbhX59K(List list, Intent intent, ArrayList arrayList) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ResolveInfo resolveInfo = (ResolveInfo) it2.next();
            String str = resolveInfo.activityInfo.packageName;
            Intent intent2 = new Intent(intent);
            intent2.setComponent(new ComponentName(str, resolveInfo.activityInfo.name));
            intent2.setPackage(str);
            arrayList.add(intent2);
        }
    }

    public static final boolean ivfTYNl(Activity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String type = activity.getContentResolver().getType(Uri.parse(str));
        return type != null && StringsKt.startsWith$default(type, "image", false, 2, (Object) null);
    }

    public static final void zDWsfFRp(Intent intent, String[] strArr) {
        String[] strArr2 = {"video/*", "image/*", "application/*"};
        for (String str : strArr) {
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) ".", false, 2, (Object) null)) {
                IMpOqqn iMpOqqn = IMpOqqn.eszJ2B0a;
                if (!iMpOqqn.aXYSYCVY().containsKey(str)) {
                    intent.putExtra("android.intent.extra.MIME_TYPES", strArr2);
                    return;
                } else {
                    String str2 = (String) iMpOqqn.aXYSYCVY().get(str);
                    if (str2 != null) {
                        strArr[ArraysKt.indexOf(strArr, str)] = str2;
                    }
                }
            }
        }
        intent.putExtra("android.intent.extra.MIME_TYPES", strArr);
    }
}
