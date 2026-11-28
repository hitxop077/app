package C8;

import android.content.Context;
import android.view.ActionMode;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatEditText;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AAnYcst {
    public static final void aXYSYCVY(AppCompatEditText appCompatEditText) {
        Intrinsics.checkNotNullParameter(appCompatEditText, "<this>");
        appCompatEditText.setLongClickable(false);
        appCompatEditText.setTextIsSelectable(false);
        appCompatEditText.setCustomSelectionActionModeCallback(new MY3jR());
        appCompatEditText.setCustomInsertionActionModeCallback(new ActionModeCallbackC0015AAnYcst());
    }

    public static final void dUI84(androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8, View view, View parentView) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        rfq3aa8.rtsRj(view.getId(), 3, parentView.getId(), 3);
        rfq3aa8.rtsRj(view.getId(), 6, parentView.getId(), 6);
        rfq3aa8.rtsRj(view.getId(), 7, parentView.getId(), 7);
        rfq3aa8.rtsRj(view.getId(), 4, parentView.getId(), 4);
    }

    public static final void eLbhX59K(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setBackgroundResource(p498q8.XbU7b.bg_rect_light_blue_8dp);
        view.setEnabled(true);
    }

    public static final void eszJ2B0a(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setBackgroundResource(p498q8.XbU7b.bg_rect_light_blue_8dp_disable);
        view.setEnabled(false);
    }

    public static final void ivfTYNl(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final void oZ7qYn(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(0);
    }

    public static final View osx7Pl0E(ViewGroup viewGroup, int i10, Context context) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(i10, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public static final String rjljd6i(Date date, String format, Locale locale) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(locale, "locale");
        String str = new SimpleDateFormat(format, locale).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final String zDWsfFRp() {
        Date time = Calendar.getInstance().getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return zPJpxWz(time, "yyyy/MM/dd HH:mm:ss", null, 2, null);
    }

    public static /* synthetic */ String zPJpxWz(Date date, String str, Locale locale, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            locale = Locale.getDefault();
        }
        return rjljd6i(date, str, locale);
    }

    /* JADX INFO: renamed from: C8.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class ActionModeCallbackC0015AAnYcst implements ActionMode.Callback {
        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            Intrinsics.checkNotNullParameter(menu, "menu");
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            Intrinsics.checkNotNullParameter(menu, "menu");
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements ActionMode.Callback {
        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            Intrinsics.checkNotNullParameter(menu, "menu");
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            Intrinsics.checkNotNullParameter(menu, "menu");
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
        }
    }
}
