package net.one97.storefront.widgets.component.smarticongrid.viewmodel;

import android.widget.ImageView;
import androidx.databinding.MY3jR;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.List;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.utils.ExcludeFromJacocoGeneratedReport;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.widgets.component.smarticongrid.model.GroupGridLayoutDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SmartGridDataModel extends MY3jR {
    private List<GroupGridLayoutDataModel> finalList;
    private int position;

    @ExcludeFromJacocoGeneratedReport
    public static void setImageWithDefault(ImageView imageView, SmartGridDataModel smartGridDataModel) {
        List<GroupGridLayoutDataModel> list = smartGridDataModel.finalList;
        int i10 = smartGridDataModel.position;
        if (list == null || list.size() <= i10 || list.get(i10).getMTickerItem().getmImageUrl() == null || ImageUtility.isActivitydestroyed(imageView)) {
            imageView.setImageResource(R.drawable.picasso_default_placeholder);
        } else {
            VVpVRy.zPJpxWz(imageView.getContext()).pIeOLUO0(list.get(i10).getMTickerItem().getmImageUrl()).oFBLnx7(imageView);
        }
    }

    public int getPagerIndicatorVisibility() {
        List<GroupGridLayoutDataModel> list = this.finalList;
        return (list == null || list.size() <= 1) ? 4 : 0;
    }

    public String getTickerText() {
        List<GroupGridLayoutDataModel> list = this.finalList;
        if (list != null) {
            int size = list.size();
            int i10 = this.position;
            if (size > i10 && this.finalList.get(i10).getMTickerItem().getmName() != null) {
                return this.finalList.get(this.position).getMTickerItem().getmName();
            }
        }
        return SFArtifact.isSFListenerAvailable() ? SFArtifact.getInstance().getContext().getString(R.string.sf_get_upto_50_cashback_on_first_recharge) : "";
    }

    public String getTitle() {
        List<GroupGridLayoutDataModel> list = this.finalList;
        if (list == null) {
            return "";
        }
        int size = list.size();
        int i10 = this.position;
        return size > i10 ? this.finalList.get(i10).getMCategoryTitle() : "";
    }

    public void setPosition(int i10) {
        this.position = i10;
        notifyChange();
    }

    public void setfinalList(List<GroupGridLayoutDataModel> list) {
        this.finalList = list;
        notifyChange();
    }
}
