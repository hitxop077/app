package net.one97.paytm.quickpay.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.utility.RoboTextView;
import java.util.ArrayList;
import java.util.Iterator;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.beneficiaryModels.BeneficiaryEntity;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class RFQ3AA8 extends BaseAdapter implements Filterable {
    public ArrayList vo5p9AUA;
    public MY3jR xINpNt2d;
    public LayoutInflater zYD7SXW6;
    public ArrayList njNibPNp = new ArrayList();
    public ArrayList gmzPK = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst {
        public RoboTextView aXYSYCVY;
        public RoboTextView eLbhX59K;
        public RoboTextView eszJ2B0a;

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Filter {
        public MY3jR() {
        }

        @Override // android.widget.Filter
        public Filter.FilterResults performFiltering(CharSequence charSequence) {
            Filter.FilterResults filterResults = new Filter.FilterResults();
            if (charSequence == null || charSequence.length() == 0) {
                filterResults.values = RFQ3AA8.this.njNibPNp;
                filterResults.count = RFQ3AA8.this.njNibPNp.size();
                return filterResults;
            }
            ArrayList arrayList = new ArrayList();
            for (IJRPaytmDataModel iJRPaytmDataModel : RFQ3AA8.this.njNibPNp) {
                if (iJRPaytmDataModel instanceof BeneficiaryEntity) {
                    BeneficiaryEntity.InstrumentPreferences instrumentPreferences = ((BeneficiaryEntity) iJRPaytmDataModel).instrumentPreferences;
                    BeneficiaryEntity.OtherBank otherBank = instrumentPreferences.otherBank;
                    if (otherBank == null) {
                        BeneficiaryEntity.UPI upi = instrumentPreferences.upi;
                        if (upi != null && upi.accounts.get(0).accountDetail.vpa.trim().toLowerCase().startsWith(charSequence.toString().trim().toLowerCase())) {
                            arrayList.add(iJRPaytmDataModel);
                        }
                    } else if (otherBank.accounts.get(0).accountDetail.accountNumber.trim().startsWith(charSequence.toString().trim())) {
                        arrayList.add(iJRPaytmDataModel);
                    }
                }
            }
            filterResults.values = arrayList;
            filterResults.count = arrayList.size();
            return filterResults;
        }

        @Override // android.widget.Filter
        public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            RFQ3AA8.this.vo5p9AUA = (ArrayList) filterResults.values;
            RFQ3AA8.this.notifyDataSetChanged();
        }
    }

    public RFQ3AA8(Context context, ArrayList arrayList) {
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            IJRPaytmDataModel iJRPaytmDataModel = (IJRPaytmDataModel) it2.next();
            if (iJRPaytmDataModel instanceof BeneficiaryEntity) {
                this.njNibPNp.add(iJRPaytmDataModel);
            }
        }
        this.zYD7SXW6 = LayoutInflater.from(context);
        if (this.njNibPNp != null) {
            ArrayList arrayList2 = new ArrayList();
            this.vo5p9AUA = arrayList2;
            arrayList2.addAll(this.njNibPNp);
        }
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public IJRPaytmDataModel getItem(int i10) {
        return (IJRPaytmDataModel) this.vo5p9AUA.get(i10);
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
        if (this.xINpNt2d == null) {
            this.xINpNt2d = new MY3jR();
        }
        return this.xINpNt2d;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        IJRPaytmDataModel item = getItem(i10);
        if (view == null) {
            view = this.zYD7SXW6.inflate(R.layout.lyt_p2b_benefciary_list_item, viewGroup, false);
            view.setTag(zDWsfFRp(view));
        }
        ivfTYNl((AAnYcst) view.getTag(), item);
        return view;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0057  */
    public final void ivfTYNl(AAnYcst aAnYcst, IJRPaytmDataModel iJRPaytmDataModel) {
        String str;
        String str2;
        String str3 = "";
        if (iJRPaytmDataModel instanceof BeneficiaryEntity) {
            BeneficiaryEntity.InstrumentPreferences instrumentPreferences = ((BeneficiaryEntity) iJRPaytmDataModel).instrumentPreferences;
            BeneficiaryEntity.OtherBank otherBank = instrumentPreferences.otherBank;
            if (otherBank != null) {
                str3 = otherBank.accounts.get(0).accountDetail.accountHolderName;
                String str4 = otherBank.accounts.get(0).accountDetail.bankName;
                String str5 = otherBank.accounts.get(0).accountDetail.accountNumber;
                str2 = str4;
                str = str5;
            } else {
                BeneficiaryEntity.UPI upi = instrumentPreferences.upi;
                if (upi != null) {
                    String str6 = upi.accounts.get(0).accountDetail.accountHolderName;
                    str = upi.accounts.get(0).accountDetail.vpa;
                    str3 = str6;
                    str2 = "";
                } else {
                    str = "";
                    str2 = str;
                }
            }
        } else {
            str = "";
            str2 = str;
        }
        aAnYcst.eszJ2B0a.setText(str3);
        if (VVpVRy.dUI84(str)) {
            aAnYcst.aXYSYCVY.setText(str);
        } else {
            aAnYcst.aXYSYCVY.setText(VVpVRy.eTQUrp(str, 4));
        }
        if (TextUtils.isEmpty(str2)) {
            aAnYcst.eLbhX59K.setVisibility(8);
        } else {
            aAnYcst.eLbhX59K.setVisibility(0);
            aAnYcst.eLbhX59K.setText(str2);
        }
    }

    public void osx7Pl0E(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            IJRPaytmDataModel iJRPaytmDataModel = (IJRPaytmDataModel) it2.next();
            if (iJRPaytmDataModel instanceof BeneficiaryEntity) {
                BeneficiaryEntity beneficiaryEntity = (BeneficiaryEntity) iJRPaytmDataModel;
                BeneficiaryEntity.OtherBank otherBank = beneficiaryEntity.instrumentPreferences.otherBank;
                if (otherBank != null && !TextUtils.isEmpty(otherBank.accounts.get(0).accountDetail.accountNumber) && !this.gmzPK.contains(beneficiaryEntity.instrumentPreferences.otherBank.accounts.get(0).accountDetail.accountNumber)) {
                    this.gmzPK.add(beneficiaryEntity.instrumentPreferences.otherBank.accounts.get(0).accountDetail.accountNumber);
                    arrayList2.add(iJRPaytmDataModel);
                }
            }
        }
        this.njNibPNp.addAll(arrayList2);
        this.vo5p9AUA.addAll(arrayList2);
        notifyDataSetChanged();
    }

    public final AAnYcst zDWsfFRp(View view) {
        AAnYcst aAnYcst = new AAnYcst();
        aAnYcst.eszJ2B0a = (RoboTextView) view.findViewById(R.id.txt_account_name);
        aAnYcst.aXYSYCVY = (RoboTextView) view.findViewById(R.id.txt_account_number);
        aAnYcst.eLbhX59K = (RoboTextView) view.findViewById(R.id.txt_bank_name);
        return aAnYcst;
    }
}
