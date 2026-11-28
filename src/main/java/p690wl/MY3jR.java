package p690wl;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import net.one97.paytm.R;
import net.one97.paytm.utils.GJpNs6;
import p562sd.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class MY3jR extends W7Cnq5 implements GJpNs6.AAnYcst, View.OnClickListener {
    public p631ul.MY3jR fdmP9GD;
    public p661vl.MY3jR gmzPK;
    public ArrayList njNibPNp;
    public int vo5p9AUA;
    public String vskcqLTQ;
    public Context xINpNt2d;
    public View zYD7SXW6;

    private void initAdapter() {
        RecyclerView recyclerView = (RecyclerView) this.zYD7SXW6.findViewById(R.id.date_recycler);
        recyclerView.addOnItemTouchListener(new GJpNs6(this.xINpNt2d, recyclerView, this));
        p631ul.MY3jR mY3jR = new p631ul.MY3jR(this.xINpNt2d, this.njNibPNp, this.vo5p9AUA);
        this.fdmP9GD = mY3jR;
        mY3jR.q1ORKN(this.vskcqLTQ);
        int i10 = this.vo5p9AUA;
        if (i10 == 0 || i10 == 2) {
            GridLayoutManager gridLayoutManager = new GridLayoutManager(this.xINpNt2d, 7);
            recyclerView.setHasFixedSize(true);
            recyclerView.setLayoutManager(gridLayoutManager);
            recyclerView.setAdapter(this.fdmP9GD);
            return;
        }
        GridLayoutManager gridLayoutManager2 = new GridLayoutManager(this.xINpNt2d, 4);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(gridLayoutManager2);
        recyclerView.setAdapter(this.fdmP9GD);
    }

    public static MY3jR lF33E(p661vl.MY3jR mY3jR, ArrayList arrayList, int i10, String str) {
        MY3jR mY3jR2 = new MY3jR();
        mY3jR2.gmzPK = mY3jR;
        Bundle bundle = new Bundle();
        bundle.putSerializable("items", arrayList);
        bundle.putInt("picker_type", i10);
        bundle.putString("selected_item", str);
        mY3jR2.setArguments(bundle);
        return mY3jR2;
    }

    private void setValues() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.vo5p9AUA = arguments.getInt("picker_type");
            this.njNibPNp = (ArrayList) arguments.getSerializable("items");
            this.vskcqLTQ = arguments.getString("selected_item");
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.xINpNt2d = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.zYD7SXW6 = layoutInflater.inflate(R.layout.remind_bottom_container_lyt, (ViewGroup) null);
        setValues();
        wPmIc();
        initAdapter();
        this.zYD7SXW6.findViewById(R.id.close).setOnClickListener(this);
        return this.zYD7SXW6;
    }

    @Override // net.one97.paytm.utils.GJpNs6.AAnYcst
    public void onItemClick(View view, int i10) {
        this.gmzPK.eszJ2B0a(this.fdmP9GD.rjljd6i(i10));
        dismiss();
    }

    public final void wPmIc() {
        Context context;
        int i10;
        Context context2;
        int i11;
        TextView textView = (TextView) this.zYD7SXW6.findViewById(R.id.remind_txt_title);
        int i12 = this.vo5p9AUA;
        if (i12 == 0 || i12 == 2) {
            context = this.xINpNt2d;
            i10 = R.string.reminder_msg_monthy;
        } else {
            context = this.xINpNt2d;
            i10 = R.string.reminder_msg_weekly;
        }
        textView.setText(context.getString(i10));
        TextView textView2 = (TextView) this.zYD7SXW6.findViewById(R.id.txt_select_title);
        if (this.vo5p9AUA == 0) {
            context2 = this.xINpNt2d;
            i11 = R.string.select_a_date;
        } else {
            context2 = this.xINpNt2d;
            i11 = R.string.select_a_day;
        }
        textView2.setText(context2.getString(i11));
    }

    @Override // net.one97.paytm.utils.GJpNs6.AAnYcst
    public void zmu1x(View view, int i10) {
    }
}
