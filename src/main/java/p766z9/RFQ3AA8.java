package p766z9;

import android.view.ContextThemeWrapper;
import android.widget.TextView;
import com.squareup.timessquare.v4.CalendarCellView;
import p679w9.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class RFQ3AA8 implements AAnYcst {
    @Override // p766z9.AAnYcst
    public void eszJ2B0a(CalendarCellView calendarCellView) {
        TextView textView = new TextView(new ContextThemeWrapper(calendarCellView.getContext(), Bv3FS.CalendarCell_CalendarDate));
        textView.setDuplicateParentStateEnabled(true);
        calendarCellView.addView(textView);
        calendarCellView.setDayOfMonthTextView(textView);
    }
}
