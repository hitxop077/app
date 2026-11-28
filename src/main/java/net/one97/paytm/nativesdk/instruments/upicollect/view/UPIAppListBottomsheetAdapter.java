package net.one97.paytm.nativesdk.instruments.upicollect.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.List;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.instruments.upicollect.models.UpiOptionsModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class UPIAppListBottomsheetAdapter extends RecyclerView.GU39Hcg {
    private final HashMap<String, String> altAppsName;
    private List<UpiOptionsModel> appList;
    private Context context;
    private boolean itemClickDisable;
    private OnClickUpiApp onClickUpiApp;
    private int selectedPosition = -1;

    /* JADX INFO: compiled from: Obfuscated */
    public interface OnClickUpiApp {
        void onClick(UpiOptionsModel upiOptionsModel);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class UpiAppItemHolder extends RecyclerView.GMtmhHQ {
        private ImageView appIcon;
        private ImageView ivSelected;
        private ConstraintLayout rootLayout;
        private TextView tvAppName;

        public UpiAppItemHolder(View view) {
            super(view);
            this.appIcon = (ImageView) view.findViewById(R.id.iv_appIcon);
            this.rootLayout = (ConstraintLayout) view.findViewById(R.id.bank_logo_layout);
            this.tvAppName = (TextView) view.findViewById(R.id.tv_appName);
            this.ivSelected = (ImageView) view.findViewById(R.id.iv_selected_bank_icon);
        }
    }

    public UPIAppListBottomsheetAdapter(List<UpiOptionsModel> list, HashMap<String, String> map, OnClickUpiApp onClickUpiApp) {
        this.appList = list;
        this.onClickUpiApp = onClickUpiApp;
        this.altAppsName = map;
    }

    private String getAppName(String str) {
        if (str == null) {
            return "";
        }
        HashMap<String, String> map = this.altAppsName;
        return (map == null || map.get(str) == null) ? str : this.altAppsName.get(str);
    }

    public void clearSelected() {
        this.selectedPosition = -1;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.appList.size();
    }

    public int getSelectedPosition() {
        return this.selectedPosition;
    }

    public void selectFirstItem() {
        List<UpiOptionsModel> list = this.appList;
        if (list == null || list.size() < 1) {
            return;
        }
        this.onClickUpiApp.onClick(this.appList.get(0));
    }

    public void setItemClickDisable(boolean z10) {
        this.itemClickDisable = z10;
    }

    public void setSelectedPosition(int i10) {
        this.selectedPosition = i10;
        if (PaymentModeUtils.isUpiIntentEnabled()) {
            this.onClickUpiApp.onClick(this.appList.get(i10));
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(UpiAppItemHolder upiAppItemHolder, final int i10) {
        upiAppItemHolder.ivSelected.setVisibility(8);
        if (i10 == this.selectedPosition) {
            upiAppItemHolder.ivSelected.setVisibility(0);
            upiAppItemHolder.appIcon.getBackground().setLevel(1);
        } else {
            upiAppItemHolder.appIcon.getBackground().setLevel(2);
        }
        upiAppItemHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.upicollect.view.UPIAppListBottomsheetAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UPIAppListBottomsheetAdapter.this.setSelectedPosition(i10);
            }
        });
        upiAppItemHolder.appIcon.setImageDrawable(this.appList.get(i10).getDrawable());
        upiAppItemHolder.tvAppName.setText(getAppName(this.appList.get(i10).getAppName()));
        upiAppItemHolder.tvAppName.setContentDescription(this.context.getString(R.string.pg_upi_app, getAppName(this.appList.get(i10).getAppName())));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public UpiAppItemHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        this.context = viewGroup.getContext();
        UpiAppItemHolder upiAppItemHolder = new UpiAppItemHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_upi_app, viewGroup, false));
        upiAppItemHolder.rootLayout.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        return upiAppItemHolder;
    }
}
