package net.one97.paytm.quickpay.adapter;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.paytm.utility.imagelib.VVpVRy;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.regex.Pattern;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.common.entity.wallet.RecentScan;
import net.one97.paytm.common.entity.wallet.RecentSendMoney;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class MY3jR extends BaseAdapter implements Filterable {
    public LayoutInflater gmzPK;
    public ArrayList vo5p9AUA;
    public Context xINpNt2d;
    public AAnYcst zYD7SXW6;
    public ArrayList njNibPNp = new ArrayList();
    public ArrayList fdmP9GD = new C1948MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends Filter {
        public AAnYcst() {
        }

        @Override // android.widget.Filter
        public Filter.FilterResults performFiltering(CharSequence charSequence) {
            Filter.FilterResults filterResults = new Filter.FilterResults();
            if (charSequence == null || charSequence.length() == 0) {
                filterResults.values = MY3jR.this.njNibPNp;
                filterResults.count = MY3jR.this.njNibPNp.size();
                return filterResults;
            }
            ArrayList arrayList = new ArrayList();
            for (IJRDataModel iJRDataModel : MY3jR.this.njNibPNp) {
                if (iJRDataModel instanceof RecentSendMoney) {
                    String phoneNumber = ((RecentSendMoney) iJRDataModel).getPhoneNumber();
                    if (!TextUtils.isEmpty(phoneNumber) && phoneNumber.trim().contains(charSequence.toString().trim())) {
                        arrayList.add(iJRDataModel);
                    }
                } else if (iJRDataModel instanceof RecentScan) {
                    CJRQRScanResultModel cJRQRScanResultModel = new CJRQRScanResultModel();
                    try {
                        cJRQRScanResultModel.parseData(new JSONObject(((RecentScan) iJRDataModel).getScanResult()), MY3jR.this.xINpNt2d);
                    } catch (JSONException e10) {
                        e10.getMessage();
                    }
                    String mobileNo = cJRQRScanResultModel.getMobileNo();
                    if (!TextUtils.isEmpty(mobileNo) && mobileNo.trim().contains(charSequence.toString().trim())) {
                        arrayList.add(iJRDataModel);
                    }
                }
            }
            filterResults.values = arrayList;
            filterResults.count = arrayList.size();
            return filterResults;
        }

        @Override // android.widget.Filter
        public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            MY3jR.this.vo5p9AUA = (ArrayList) filterResults.values;
            MY3jR.this.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.quickpay.adapter.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1948MY3jR extends ArrayList {
        public C1948MY3jR() {
            add("#2cce86");
            add("#6c7cff");
            add("#ffa400");
            add("#b069ec");
            add("#40cdd8");
            add("#fd5c7f");
            add("#f2c110");
            add("#f36bb4");
            add("#3ab6f4");
            add("#a6b7be");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 {
        public RelativeLayout aXYSYCVY;
        public TextView dUI84;
        public RelativeLayout eLbhX59K;
        public RelativeLayout eszJ2B0a;
        public TextView ivfTYNl;
        public TextView oZ7qYn;
        public TextView osx7Pl0E;
        public ImageView q1ORKN;
        public RelativeLayout qLLw0g;
        public ImageView rjljd6i;
        public TextView zDWsfFRp;
        public ImageView zPJpxWz;

        public RFQ3AA8() {
        }
    }

    public MY3jR(Context context, ArrayList arrayList) {
        this.njNibPNp.addAll(arrayList);
        this.gmzPK = LayoutInflater.from(context);
        this.xINpNt2d = context;
        if (this.njNibPNp != null) {
            ArrayList arrayList2 = new ArrayList();
            this.vo5p9AUA = arrayList2;
            arrayList2.addAll(this.njNibPNp);
        }
    }

    public static String ivfTYNl(Long l10) {
        Date date = new Date(l10.longValue());
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        Calendar calendar3 = Calendar.getInstance();
        calendar2.add(6, -1);
        if (calendar3.get(1) == calendar.get(1) && calendar3.get(6) == calendar.get(6)) {
            return new SimpleDateFormat("hh:mm a").format(date);
        }
        if (calendar2.get(1) != calendar.get(1) || calendar2.get(6) != calendar.get(6)) {
            return new SimpleDateFormat("dd/MM/yy").format(date);
        }
        new SimpleDateFormat("hh:mm a");
        return "YESTERDAY";
    }

    public static boolean zDWsfFRp(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String strReplaceAll = str.replaceAll("[\\D]", "");
        if (strReplaceAll.length() > 10 && (strReplaceAll.startsWith("0") || strReplaceAll.startsWith("91"))) {
            strReplaceAll = strReplaceAll.substring(strReplaceAll.length() - 10).trim();
        }
        return Pattern.compile("^([6,7,8,9]{1}+[0-9]{9})$").matcher(strReplaceAll).find();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public IJRDataModel getItem(int i10) {
        return (IJRDataModel) this.vo5p9AUA.get(i10);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList = this.vo5p9AUA;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.zYD7SXW6 == null) {
            this.zYD7SXW6 = new AAnYcst();
        }
        return this.zYD7SXW6;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        IJRDataModel item = getItem(i10);
        if (view == null) {
            view = this.gmzPK.inflate(R.layout.p2p_vertical_recent_contact_row, viewGroup, false);
            view.setTag(oZ7qYn(view));
        }
        rjljd6i((RFQ3AA8) view.getTag(), item, i10);
        return view;
    }

    public final RFQ3AA8 oZ7qYn(View view) {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        rfq3aa8.eszJ2B0a = (RelativeLayout) view.findViewById(R.id.rl_main_row);
        rfq3aa8.aXYSYCVY = (RelativeLayout) view.findViewById(R.id.p2p_profile_RL);
        rfq3aa8.eLbhX59K = (RelativeLayout) view.findViewById(R.id.p2m_profile_rl);
        rfq3aa8.qLLw0g = (RelativeLayout) view.findViewById(R.id.layer_contact_list_logo_rl);
        rfq3aa8.zDWsfFRp = (TextView) view.findViewById(R.id.layer_contact_list_initials);
        rfq3aa8.ivfTYNl = (TextView) view.findViewById(R.id.layer_contact_name);
        rfq3aa8.osx7Pl0E = (TextView) view.findViewById(R.id.layer_contact_number);
        rfq3aa8.dUI84 = (TextView) view.findViewById(R.id.layer_amount_timestamp);
        rfq3aa8.rjljd6i = (ImageView) view.findViewById(R.id.layer_contact_list_img);
        rfq3aa8.zPJpxWz = (ImageView) view.findViewById(R.id.p2p_profile_iv);
        rfq3aa8.q1ORKN = (ImageView) view.findViewById(R.id.p2m_profile_iv);
        rfq3aa8.oZ7qYn = (TextView) view.findViewById(R.id.p2m_image_name_tv);
        return rfq3aa8;
    }

    public String osx7Pl0E(String str) {
        String strValueOf;
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.trim().split(" ");
            int length = strArrSplit.length;
            if (length == 1 && !TextUtils.isEmpty(strArrSplit[0])) {
                return String.valueOf(strArrSplit[0].charAt(0)).matches("\\d+") ? "" : String.valueOf(strArrSplit[0].charAt(0));
            }
            if (length >= 2) {
                if (TextUtils.isEmpty(strArrSplit[0])) {
                    strValueOf = "";
                } else {
                    strValueOf = String.valueOf(strArrSplit[0].charAt(0));
                    if (strValueOf.matches("\\d+")) {
                        return "";
                    }
                }
                if (TextUtils.isEmpty(strArrSplit[1])) {
                    return strValueOf;
                }
                String strValueOf2 = String.valueOf(strArrSplit[1].charAt(0));
                if (strValueOf2.matches("\\d+")) {
                    return "";
                }
                return strValueOf + strValueOf2;
            }
        }
        return "";
    }

    public final void rjljd6i(RFQ3AA8 rfq3aa8, IJRDataModel iJRDataModel, int i10) {
        String phoneNumber;
        long timestamp;
        String imageurl;
        String name;
        String amount;
        rfq3aa8.zDWsfFRp.setBackgroundColor(Color.parseColor((String) this.fdmP9GD.get(i10 % 10)));
        boolean z10 = true;
        if (iJRDataModel instanceof RecentSendMoney) {
            RecentSendMoney recentSendMoney = (RecentSendMoney) iJRDataModel;
            imageurl = recentSendMoney.getImageurl();
            phoneNumber = recentSendMoney.getPhoneNumber();
            name = recentSendMoney.getName();
            amount = recentSendMoney.getAmount();
            timestamp = recentSendMoney.getTimestamp();
        } else {
            phoneNumber = null;
            if (iJRDataModel instanceof RecentScan) {
                CJRQRScanResultModel cJRQRScanResultModel = new CJRQRScanResultModel();
                try {
                    cJRQRScanResultModel.parseData(new JSONObject(((RecentScan) iJRDataModel).getScanResult()), this.xINpNt2d);
                } catch (JSONException e10) {
                    e10.getMessage();
                }
                String logoURL = cJRQRScanResultModel.getLogoURL();
                String mobileNo = cJRQRScanResultModel.getMobileNo();
                name = SFMiYa.QR_KEY_CODE_REQUEST_MONEY.equals(cJRQRScanResultModel.getRequestType()) ? cJRQRScanResultModel.getName() : cJRQRScanResultModel.getMerchantName();
                imageurl = logoURL;
                timestamp = 0;
                amount = null;
                phoneNumber = mobileNo;
                z10 = false;
            } else {
                timestamp = 0;
                imageurl = null;
                name = null;
                amount = null;
            }
        }
        String strOsx7Pl0E = osx7Pl0E(name);
        rfq3aa8.osx7Pl0E.setText(phoneNumber);
        String str = "";
        if (z10) {
            rfq3aa8.aXYSYCVY.setVisibility(0);
            rfq3aa8.eLbhX59K.setVisibility(8);
            if (TextUtils.isEmpty(imageurl)) {
                rfq3aa8.zPJpxWz.setVisibility(8);
                rfq3aa8.qLLw0g.setVisibility(0);
                if (TextUtils.isEmpty(strOsx7Pl0E)) {
                    rfq3aa8.zDWsfFRp.setText("");
                    rfq3aa8.rjljd6i.setVisibility(0);
                } else {
                    rfq3aa8.zDWsfFRp.setText(strOsx7Pl0E);
                    rfq3aa8.rjljd6i.setVisibility(8);
                }
            } else {
                rfq3aa8.zPJpxWz.setVisibility(0);
                rfq3aa8.qLLw0g.setVisibility(8);
                VVpVRy.zPJpxWz(this.xINpNt2d).pIeOLUO0(imageurl).aB0u11(this.xINpNt2d.getResources().getDrawable(2131234667)).zPJpxWz(2131234667).oFBLnx7(rfq3aa8.zPJpxWz);
            }
        } else {
            rfq3aa8.aXYSYCVY.setVisibility(8);
            rfq3aa8.eLbhX59K.setVisibility(0);
            if (TextUtils.isEmpty(imageurl)) {
                rfq3aa8.q1ORKN.setVisibility(8);
                TextView textView = rfq3aa8.oZ7qYn;
                if (strOsx7Pl0E == null) {
                    strOsx7Pl0E = "";
                }
                textView.setText(strOsx7Pl0E);
            } else {
                rfq3aa8.q1ORKN.setVisibility(0);
                VVpVRy.zPJpxWz(this.xINpNt2d).pIeOLUO0(imageurl).oFBLnx7(rfq3aa8.q1ORKN);
            }
        }
        if (TextUtils.isEmpty(name)) {
            rfq3aa8.ivfTYNl.setText(phoneNumber);
        } else {
            rfq3aa8.ivfTYNl.setText(name);
            phoneNumber = name;
        }
        if (TextUtils.isEmpty(phoneNumber) || !zDWsfFRp(phoneNumber)) {
            rfq3aa8.osx7Pl0E.setVisibility(0);
        } else {
            rfq3aa8.osx7Pl0E.setVisibility(4);
        }
        if (!TextUtils.isEmpty(amount) && timestamp != 0) {
            str = "Paid " + this.xINpNt2d.getResources().getString(R.string.rs_symbol) + amount + ", " + ivfTYNl(Long.valueOf(timestamp));
        }
        if (TextUtils.isEmpty(str)) {
            rfq3aa8.dUI84.setVisibility(8);
        } else {
            rfq3aa8.dUI84.setVisibility(0);
            rfq3aa8.dUI84.setText(str);
        }
    }

    public void zPJpxWz(ArrayList arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        this.njNibPNp.clear();
        this.njNibPNp.addAll(arrayList);
        this.vo5p9AUA.clear();
        this.vo5p9AUA.addAll(arrayList);
        notifyDataSetChanged();
    }
}
