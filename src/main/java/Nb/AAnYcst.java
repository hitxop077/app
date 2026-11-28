package Nb;

import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.flightticket.CJROffersDetails;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AAnYcst extends BaseAdapter {
    public CJROffersDetails gmzPK;
    public LayoutInflater njNibPNp;
    public Activity vo5p9AUA;
    public String zYD7SXW6 = "";
    public ArrayList xINpNt2d = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public ProgressBar aXYSYCVY;
        public ImageView eszJ2B0a;
    }

    public AAnYcst(Activity activity, CJROffersDetails cJROffersDetails) {
        this.vo5p9AUA = activity;
        this.gmzPK = cJROffersDetails;
        this.njNibPNp = LayoutInflater.from(activity);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        CJROffersDetails cJROffersDetails = this.gmzPK;
        if (cJROffersDetails == null || cJROffersDetails.getmOfferItems() == null) {
            return 0;
        }
        return this.gmzPK.getmOfferItems().size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        return this.gmzPK.getmOfferItems().get(i10);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return this.gmzPK.getmOfferItems().get(i10).hashCode();
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.njNibPNp.inflate(R.layout.carousel_horizontal_list_item, (ViewGroup) null);
            MY3jR mY3jR = new MY3jR();
            mY3jR.eszJ2B0a = (ImageView) view.findViewById(R.id.item_image);
            mY3jR.aXYSYCVY = (ProgressBar) view.findViewById(R.id.image_progress_bar);
            view.setTag(mY3jR);
        }
        MY3jR mY3jR2 = (MY3jR) view.getTag();
        String str = this.gmzPK.getmOfferItems().get(i10).getmImageUrl();
        this.vo5p9AUA.getResources().getDimension(R.dimen.carousel_horizontal_list_width);
        this.vo5p9AUA.getResources().getDimension(R.dimen.carousel_horizontal_list_height);
        if (str != null) {
            mY3jR2.aXYSYCVY.setVisibility(0);
            VVpVRy.zPJpxWz(this.vo5p9AUA).pIeOLUO0(str).ivfTYNl(B7.AAnYcst.NONE).r5PETn(mY3jR2.aXYSYCVY).oFBLnx7(mY3jR2.eszJ2B0a);
        } else {
            mY3jR2.aXYSYCVY.setVisibility(8);
        }
        CJROffersDetails cJROffersDetails = this.gmzPK;
        if (cJROffersDetails != null && cJROffersDetails.getmOfferItems() != null && i10 < this.gmzPK.getmOfferItems().size()) {
            String itemID = this.gmzPK.getmOfferItems().get(i10).getItemID();
            ArrayList arrayList = this.xINpNt2d;
            if (arrayList != null && itemID != null && !arrayList.contains(itemID) && !TextUtils.isEmpty(this.zYD7SXW6)) {
                this.xINpNt2d.add(itemID);
                net.one97.paytm.gtm.LNd998w.vtWRdB6(this.gmzPK.getmOfferItems().get(i10), this.vo5p9AUA, i10, this.zYD7SXW6);
            }
        }
        return view;
    }
}
