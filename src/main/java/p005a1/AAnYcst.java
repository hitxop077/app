package p005a1;

import S0.AXWzg4r;
import S0.O5Z56VT6;
import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst extends BaseAdapter {
    public final Context njNibPNp;
    public final Cursor vo5p9AUA;

    public AAnYcst(Context context, Cursor cursor) {
        this.njNibPNp = context;
        this.vo5p9AUA = cursor;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.vo5p9AUA.getCount();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (!(view instanceof LinearLayout)) {
            view = LayoutInflater.from(this.njNibPNp).inflate(AXWzg4r.bookmark_picker_list_item, viewGroup, false);
        }
        if (!this.vo5p9AUA.isClosed()) {
            this.vo5p9AUA.moveToPosition(i10);
            ((TextView) view.findViewById(O5Z56VT6.bookmark_title)).setText(this.vo5p9AUA.getString(0));
            ((TextView) view.findViewById(O5Z56VT6.bookmark_url)).setText(this.vo5p9AUA.getString(1));
        }
        return view;
    }
}
