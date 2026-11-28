package p631ul;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.quick_pay.ReminderItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class MY3jR extends RecyclerView.GU39Hcg {
    public int gmzPK;
    public List njNibPNp;
    public Context vo5p9AUA;

    /* JADX INFO: renamed from: ul.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C2286MY3jR extends RecyclerView.GMtmhHQ {
        public TextView njNibPNp;
        public LinearLayout vo5p9AUA;

        public C2286MY3jR(View view) {
            super(view);
            this.njNibPNp = (TextView) view.findViewById(R.id.txt_day_date);
            this.vo5p9AUA = (LinearLayout) view.findViewById(R.id.lyt_day_date_container);
        }
    }

    public MY3jR(Context context, List list, int i10) {
        this.njNibPNp = list;
        this.vo5p9AUA = context;
        this.gmzPK = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    public void q1ORKN(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (ReminderItem reminderItem : this.njNibPNp) {
            if (reminderItem.getItem().equalsIgnoreCase(str)) {
                reminderItem.setSelected(true);
                notifyItemChanged(0);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public C2286MY3jR onCreateViewHolder(ViewGroup viewGroup, int i10) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        int i11 = this.gmzPK;
        return new C2286MY3jR(layoutInflaterFrom.inflate((i11 == 0 || i11 == 2) ? R.layout.row_select_date_bottom_lyt : R.layout.row_select_day_lyt, (ViewGroup) null));
    }

    public String rjljd6i(int i10) {
        return ((ReminderItem) this.njNibPNp.get(i10)).getItem();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C2286MY3jR c2286MY3jR, int i10) {
        Resources resources;
        int i11;
        Resources resources2;
        int i12;
        ReminderItem reminderItem = (ReminderItem) this.njNibPNp.get(i10);
        c2286MY3jR.njNibPNp.setText(reminderItem.getDisplay());
        LinearLayout linearLayout = c2286MY3jR.vo5p9AUA;
        if (reminderItem.isSelected) {
            resources = this.vo5p9AUA.getResources();
            i11 = R.drawable.monthly_bg_drawable;
        } else {
            int i13 = this.gmzPK;
            if (i13 == 0 || i13 == 2) {
                resources = this.vo5p9AUA.getResources();
                i11 = R.drawable.blank_bg_drawable;
            } else {
                resources = this.vo5p9AUA.getResources();
                i11 = R.drawable.weekly_bg_drawable;
            }
        }
        linearLayout.setBackground(resources.getDrawable(i11));
        TextView textView = c2286MY3jR.njNibPNp;
        if (reminderItem.isSelected) {
            resources2 = this.vo5p9AUA.getResources();
            i12 = R.color.white;
        } else {
            int i14 = this.gmzPK;
            if (i14 == 0 || i14 == 2) {
                resources2 = this.vo5p9AUA.getResources();
                i12 = R.color.color_222222;
            } else {
                resources2 = this.vo5p9AUA.getResources();
                i12 = R.color.color_00b9f5;
            }
        }
        textView.setTextColor(resources2.getColor(i12));
    }
}
