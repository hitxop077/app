package gdf5s9oi;

import android.database.Cursor;
import android.widget.Filter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AAnYcst extends Filter {
    public MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        Cursor aXYSYCVY();

        CharSequence eLbhX59K(Cursor cursor);

        void eszJ2B0a(Cursor cursor);

        Cursor zDWsfFRp(CharSequence charSequence);
    }

    public AAnYcst(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.eszJ2B0a.eLbhX59K((Cursor) obj);
    }

    @Override // android.widget.Filter
    public Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor cursorZDWsfFRp = this.eszJ2B0a.zDWsfFRp(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorZDWsfFRp != null) {
            filterResults.count = cursorZDWsfFRp.getCount();
            filterResults.values = cursorZDWsfFRp;
            return filterResults;
        }
        filterResults.count = 0;
        filterResults.values = null;
        return filterResults;
    }

    @Override // android.widget.Filter
    public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Cursor cursorAXYSYCVY = this.eszJ2B0a.aXYSYCVY();
        Object obj = filterResults.values;
        if (obj == null || obj == cursorAXYSYCVY) {
            return;
        }
        this.eszJ2B0a.eszJ2B0a((Cursor) obj);
    }
}
