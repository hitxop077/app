package Nb;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.shopping.CJRSavedCard;
import net.one97.paytm.gtm.GTMLoader;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class LNd998w extends BaseAdapter {
    public CJRSavedCard fdmP9GD;
    public Context gmzPK;
    public ArrayList njNibPNp;
    public LayoutInflater vo5p9AUA;
    public String xINpNt2d;
    public int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR {
        public ImageView aXYSYCVY;
        public TextView eLbhX59K;
        public RelativeLayout eszJ2B0a;
        public ImageView ivfTYNl;
        public TextView zDWsfFRp;

        public MY3jR() {
        }
    }

    public LNd998w(Context context, ArrayList arrayList, CJRSavedCard cJRSavedCard) {
        this.njNibPNp = arrayList;
        this.vo5p9AUA = LayoutInflater.from(context);
        this.gmzPK = context;
        this.zYD7SXW6 = p497q7.LNd998w.myMyVU(context);
        this.fdmP9GD = cJRSavedCard;
    }

    public void aXYSYCVY(CJRSavedCard cJRSavedCard) {
        this.fdmP9GD = cJRSavedCard;
        notifyDataSetChanged();
    }

    public CJRSavedCard eszJ2B0a() {
        return this.fdmP9GD;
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
        return ((CJRSavedCard) this.njNibPNp.get(i10)).hashCode();
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        try {
            CJRSavedCard cJRSavedCard = (CJRSavedCard) this.njNibPNp.get(i10);
            if (view == null) {
                view = this.vo5p9AUA.inflate(R.layout.paytm_automatic_saved_cards_lyt, (ViewGroup) null);
                MY3jR mY3jR = new MY3jR();
                mY3jR.aXYSYCVY = (ImageView) view.findViewById(R.id.bank_name_radio_btn);
                mY3jR.zDWsfFRp = (TextView) view.findViewById(R.id.selectbank_txt_bankname);
                mY3jR.eLbhX59K = (TextView) view.findViewById(R.id.card_number);
                mY3jR.ivfTYNl = (ImageView) view.findViewById(R.id.card_img);
                RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.card_lyt);
                mY3jR.eszJ2B0a = relativeLayout;
                int i11 = this.zYD7SXW6;
                relativeLayout.setPadding(i11, 0, i11, 0);
                Lx1jI.eeLOeo0r(this.gmzPK, mY3jR.zDWsfFRp, 0);
                Lx1jI.ziEMq(this.gmzPK, mY3jR.eLbhX59K, 0);
                ViewGroup.LayoutParams layoutParams = mY3jR.ivfTYNl.getLayoutParams();
                int iF4bPf = p497q7.LNd998w.f4bPf(this.gmzPK) / 5;
                layoutParams.width = iF4bPf * 12;
                layoutParams.height = iF4bPf * 8;
                view.setTag(mY3jR);
            }
            MY3jR mY3jR2 = (MY3jR) view.getTag();
            if (cJRSavedCard.getCardBIN() == null || cJRSavedCard.getCardLastDigit() == null || cJRSavedCard.getCardBIN().trim().length() <= 0) {
                mY3jR2.eLbhX59K.setVisibility(8);
            } else {
                mY3jR2.eLbhX59K.setVisibility(0);
                String cardBIN = cJRSavedCard.getCardBIN();
                String str = cardBIN.substring(0, 4) + " " + cardBIN.substring(4, 6);
                mY3jR2.eLbhX59K.setText(" " + str + CJRSavedCard.CARD_XXX + cJRSavedCard.getCardLastDigit());
            }
            if (cJRSavedCard.getCardID() == null || cJRSavedCard.getCardID().trim().length() <= 0) {
                mY3jR2.zDWsfFRp.setVisibility(8);
            } else {
                mY3jR2.zDWsfFRp.setVisibility(0);
                if (cJRSavedCard.getBankname() != null) {
                    mY3jR2.zDWsfFRp.setText(cJRSavedCard.getBankname());
                }
            }
            mY3jR2.ivfTYNl.getLayoutParams();
            p497q7.LNd998w.myMyVU(this.gmzPK);
            if (GTMLoader.pGHyP().wsnPLH() != null) {
                this.xINpNt2d = GTMLoader.pGHyP().wsnPLH() + "/" + cJRSavedCard.getCardType() + ".png";
                this.xINpNt2d = Lx1jI.gGesuy64(this.gmzPK, this.xINpNt2d, 9, mY3jR2.ivfTYNl.getLayoutParams().width, mY3jR2.ivfTYNl.getLayoutParams().height);
                VVpVRy.zPJpxWz(this.gmzPK).aXYSYCVY().pIeOLUO0(this.xINpNt2d).oFBLnx7(mY3jR2.ivfTYNl);
                CJRSavedCard cJRSavedCard2 = this.fdmP9GD;
                if (cJRSavedCard2 != null && cJRSavedCard.equals(cJRSavedCard2)) {
                    mY3jR2.aXYSYCVY.setImageDrawable(this.gmzPK.getResources().getDrawable(R.drawable.btn_radio_on_holo_light));
                    return view;
                }
                mY3jR2.aXYSYCVY.setImageDrawable(this.gmzPK.getResources().getDrawable(R.drawable.btn_radio_off_disabled_holo_light));
            }
            return view;
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
            return view;
        }
    }
}
