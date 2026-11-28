package Yc;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.text.Spannable;
import android.text.Spanned;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class LNd998w {
    public static final Spannable aXYSYCVY(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if ((charSequence instanceof Spanned) && (charSequence instanceof Spannable)) {
            return (Spannable) charSequence;
        }
        return null;
    }

    public static final Activity eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        throw new IllegalStateException("Unable to retrieve Activity from the current context");
    }
}
