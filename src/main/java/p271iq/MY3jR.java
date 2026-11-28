package p271iq;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;
import java.util.ArrayList;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class MY3jR extends BaseAdapter implements Filterable {
    public ArrayList gmzPK;
    public LayoutInflater njNibPNp;
    public ArrayList vo5p9AUA;
    public C1458MY3jR zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst {
        public TextView eszJ2B0a;

        public AAnYcst() {
        }
    }

    /* JADX INFO: renamed from: iq.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1458MY3jR extends Filter {
        @Override // android.widget.Filter
        public Filter.FilterResults performFiltering(CharSequence charSequence) {
            Filter.FilterResults filterResults = new Filter.FilterResults();
            if (charSequence == null || charSequence.length() == 0) {
                filterResults.values = MY3jR.this.vo5p9AUA;
                filterResults.count = MY3jR.this.vo5p9AUA.size();
                return filterResults;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : MY3jR.this.vo5p9AUA) {
                if (!TextUtils.isEmpty(str) && str.toUpperCase().trim().contains(charSequence.toString().toUpperCase().trim())) {
                    arrayList.add(str);
                }
            }
            filterResults.values = arrayList;
            filterResults.count = arrayList.size();
            return filterResults;
        }

        @Override // android.widget.Filter
        public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            MY3jR.this.gmzPK = (ArrayList) filterResults.values;
            MY3jR.this.notifyDataSetChanged();
        }

        public C1458MY3jR() {
        }
    }

    public MY3jR(Context context, ArrayList arrayList) {
        this.njNibPNp = (LayoutInflater) context.getSystemService("layout_inflater");
        this.vo5p9AUA = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.gmzPK = arrayList2;
        ArrayList arrayList3 = this.vo5p9AUA;
        if (arrayList3 != null) {
            arrayList2.addAll(arrayList3);
        }
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public String getItem(int i10) {
        return (String) this.gmzPK.get(i10);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList = this.gmzPK;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.zYD7SXW6 == null) {
            this.zYD7SXW6 = new C1458MY3jR();
        }
        return this.zYD7SXW6;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        AAnYcst aAnYcstZDWsfFRp;
        if (view == null) {
            view = this.njNibPNp.inflate(R.layout.lyt_bank_list_item, (ViewGroup) null);
            aAnYcstZDWsfFRp = zDWsfFRp(view);
            view.setTag(aAnYcstZDWsfFRp);
        } else {
            aAnYcstZDWsfFRp = (AAnYcst) view.getTag();
        }
        ivfTYNl(aAnYcstZDWsfFRp, i10);
        return view;
    }

    public final void ivfTYNl(AAnYcst aAnYcst, int i10) {
        String item = getItem(i10);
        if (TextUtils.isEmpty(item)) {
            aAnYcst.eszJ2B0a.setText("");
        } else {
            aAnYcst.eszJ2B0a.setText(item);
        }
    }

    public final AAnYcst zDWsfFRp(View view) {
        AAnYcst aAnYcst = new AAnYcst();
        aAnYcst.eszJ2B0a = (TextView) view.findViewById(R.id.txt_name);
        return aAnYcst;
    }
}
