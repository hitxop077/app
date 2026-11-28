package com.paytmbank.walletnew;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ZT9LCB5 extends BaseAdapter {
    public final int fdmP9GD;
    public final Context gmzPK;
    public ArrayList njNibPNp;
    public final LayoutInflater vo5p9AUA;
    public final int xINpNt2d;
    public final IWl30kg zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public ImageView aXYSYCVY;
        public TextView eszJ2B0a;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public final /* synthetic */ LU53BLP njNibPNp;

        public MY3jR(LU53BLP lu53blp) {
            this.njNibPNp = lu53blp;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ZT9LCB5.this.zYD7SXW6.eszJ2B0a(this.njNibPNp);
        }
    }

    public ZT9LCB5(Context context, ArrayList arrayList, IWl30kg iWl30kg) {
        this.njNibPNp = arrayList;
        this.vo5p9AUA = LayoutInflater.from(context);
        this.gmzPK = context;
        this.zYD7SXW6 = iWl30kg;
        int iYRR2N = p497q7.Lx1jI.yRR2N(context);
        this.xINpNt2d = iYRR2N;
        this.fdmP9GD = iYRR2N / 4;
    }

    public void eszJ2B0a(ArrayList arrayList) {
        this.njNibPNp = arrayList;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.njNibPNp.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        return this.njNibPNp.get(i10);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return ((LU53BLP) this.njNibPNp.get(i10)).hashCode();
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        LU53BLP lu53blp = (LU53BLP) this.njNibPNp.get(i10);
        if (view == null) {
            view = this.vo5p9AUA.inflate(UpCEL.wallet_pass_item_filter_type_passbook, (ViewGroup) null);
            int i11 = this.fdmP9GD;
            view.setPadding(i11, 0, i11, 0);
            AAnYcst aAnYcst = new AAnYcst();
            aAnYcst.eszJ2B0a = (TextView) view.findViewById(IN53Wicu.title);
            aAnYcst.aXYSYCVY = (ImageView) view.findViewById(IN53Wicu.remove);
            view.setTag(aAnYcst);
        }
        AAnYcst aAnYcst2 = (AAnYcst) view.getTag();
        aAnYcst2.eszJ2B0a.setText("");
        aAnYcst2.eszJ2B0a.setText(lu53blp.dUI84() + " ");
        aAnYcst2.aXYSYCVY.setOnClickListener(new MY3jR(lu53blp));
        return view;
    }
}
