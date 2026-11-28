package Nb;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckedTextView;
import java.util.ArrayList;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class N1vNRFSd extends BaseAdapter {
    public ArrayList gmzPK;
    public LayoutInflater njNibPNp;
    public String vo5p9AUA;
    public int xINpNt2d;
    public Context zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR {
        public CheckedTextView eszJ2B0a;

        public MY3jR() {
        }
    }

    public N1vNRFSd(Context context, String str, ArrayList arrayList, int i10) {
        this.zYD7SXW6 = context;
        this.gmzPK = arrayList;
        this.njNibPNp = (LayoutInflater) context.getSystemService("layout_inflater");
        this.vo5p9AUA = str;
        this.xINpNt2d = i10;
    }

    public void eszJ2B0a(String str) {
        this.vo5p9AUA = str;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.gmzPK.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        return this.gmzPK.get(i10);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        View viewInflate;
        MY3jR mY3jR;
        if (view == null) {
            mY3jR = new MY3jR();
            viewInflate = this.njNibPNp.inflate(R.layout.contact_all_reason_single_item, (ViewGroup) null);
            CheckedTextView checkedTextView = (CheckedTextView) viewInflate.findViewById(R.id.singleItem);
            mY3jR.eszJ2B0a = checkedTextView;
            int i11 = this.xINpNt2d;
            checkedTextView.setPadding(i11, i11, i11, i11);
            viewInflate.setTag(mY3jR);
        } else {
            viewInflate = view;
            mY3jR = (MY3jR) view.getTag();
        }
        mY3jR.eszJ2B0a.setText((CharSequence) this.gmzPK.get(i10));
        if (!((String) this.gmzPK.get(i10)).toString().equalsIgnoreCase(this.vo5p9AUA)) {
            mY3jR.eszJ2B0a.setTextColor(this.zYD7SXW6.getResources().getColor(android.R.color.black));
            mY3jR.eszJ2B0a.setCheckMarkDrawable(this.zYD7SXW6.getResources().getDrawable(android.R.color.transparent));
            return viewInflate;
        }
        mY3jR.eszJ2B0a.setTextColor(this.zYD7SXW6.getResources().getColor(R.color.paytm_blue));
        mY3jR.eszJ2B0a.setCheckMarkDrawable(this.zYD7SXW6.getResources().getDrawable(R.drawable.tick_blue));
        mY3jR.eszJ2B0a.isChecked();
        return viewInflate;
    }
}
