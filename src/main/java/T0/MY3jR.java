package T0;

import S0.SFMiYa;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.AdapterView;
import com.google.zxing.client.android.book.SearchBookContentsActivity;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR implements AdapterView.OnItemClickListener {
    public final SearchBookContentsActivity njNibPNp;
    public final List vo5p9AUA;

    public MY3jR(SearchBookContentsActivity searchBookContentsActivity, List list) {
        this.njNibPNp = searchBookContentsActivity;
        this.vo5p9AUA = list;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        int i11;
        if (i10 >= 1 && (i11 = i10 - 1) < this.vo5p9AUA.size()) {
            String strEszJ2B0a = ((LNd998w) this.vo5p9AUA.get(i11)).eszJ2B0a();
            String strELbhX59K = LNd998w.eLbhX59K();
            if (!SFMiYa.dUI84(this.njNibPNp.q1ORKN()) || strEszJ2B0a.isEmpty()) {
                return;
            }
            String strQ1ORKN = this.njNibPNp.q1ORKN();
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://books.google." + SFMiYa.aXYSYCVY(this.njNibPNp) + "/books?id=" + strQ1ORKN.substring(strQ1ORKN.indexOf(61) + 1) + "&pg=" + strEszJ2B0a + "&vq=" + strELbhX59K));
            intent.addFlags(524288);
            this.njNibPNp.startActivity(intent);
        }
    }
}
