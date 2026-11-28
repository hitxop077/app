package androidx.appcompat.widget;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.B7egvu;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VVpVRy {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static boolean aXYSYCVY(DragEvent dragEvent, View view, Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            B7egvu.baBvqf(view, new androidx.core.view.LNd998w.MY3jR(dragEvent.getClipData(), 3).eszJ2B0a());
            return true;
        }

        public static boolean eszJ2B0a(DragEvent dragEvent, TextView textView, Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
            textView.beginBatchEdit();
            try {
                Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
                B7egvu.baBvqf(textView, new androidx.core.view.LNd998w.MY3jR(dragEvent.getClipData(), 3).eszJ2B0a());
                return true;
            } finally {
                textView.endBatchEdit();
            }
        }
    }

    public static boolean aXYSYCVY(TextView textView, int i10) {
        if (Build.VERSION.SDK_INT >= 31 || B7egvu.wtGiK9b(textView) == null || !(i10 == 16908322 || i10 == 16908337)) {
            return false;
        }
        ClipboardManager clipboardManager = (ClipboardManager) textView.getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            B7egvu.baBvqf(textView, new androidx.core.view.LNd998w.MY3jR(primaryClip, 1).eLbhX59K(i10 != 16908322 ? 1 : 0).eszJ2B0a());
        }
        return true;
    }

    public static Activity eLbhX59K(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    public static boolean eszJ2B0a(View view, DragEvent dragEvent) {
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && B7egvu.wtGiK9b(view) != null) {
            Activity activityELbhX59K = eLbhX59K(view);
            if (activityELbhX59K == null) {
                Objects.toString(view);
                return false;
            }
            if (dragEvent.getAction() == 1) {
                return !(view instanceof TextView);
            }
            if (dragEvent.getAction() == 3) {
                return view instanceof TextView ? MY3jR.eszJ2B0a(dragEvent, (TextView) view, activityELbhX59K) : MY3jR.aXYSYCVY(dragEvent, view, activityELbhX59K);
            }
        }
        return false;
    }
}
