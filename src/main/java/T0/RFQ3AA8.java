package T0;

import S0.AXWzg4r;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import com.google.zxing.client.android.book.SearchBookContentsListItem;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 extends ArrayAdapter {
    public RFQ3AA8(Context context, List list) {
        super(context, AXWzg4r.search_book_contents_list_item, 0, list);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        View view2;
        SearchBookContentsListItem searchBookContentsListItem;
        if (view != null) {
            boolean z10 = view instanceof SearchBookContentsListItem;
            view2 = view;
            if (z10) {
                searchBookContentsListItem = (SearchBookContentsListItem) view;
            }
            return view2;
        }
        searchBookContentsListItem = (SearchBookContentsListItem) LayoutInflater.from(getContext()).inflate(AXWzg4r.search_book_contents_list_item, viewGroup, false);
        searchBookContentsListItem.set((LNd998w) getItem(i10));
        view2 = searchBookContentsListItem;
        return view2;
    }
}
