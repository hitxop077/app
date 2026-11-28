package p749ym;

import androidx.recyclerview.widget.JQAVH;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p778zm.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class I1KGSb0S extends JQAVH.AAnYcst {
    public List aXYSYCVY;
    public List eszJ2B0a;

    public I1KGSb0S(List list, List list2) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = list2;
    }

    @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
    public boolean areContentsTheSame(int i10, int i11) {
        AAnYcst aAnYcst;
        AAnYcst aAnYcst2;
        AAnYcst aAnYcst3;
        AAnYcst aAnYcst4;
        AAnYcst aAnYcst5;
        AAnYcst aAnYcst6;
        AAnYcst aAnYcst7;
        AAnYcst aAnYcst8;
        AAnYcst aAnYcst9;
        AAnYcst aAnYcst10;
        AAnYcst aAnYcst11;
        AAnYcst aAnYcst12;
        AAnYcst aAnYcst13;
        AAnYcst aAnYcst14;
        List list = this.aXYSYCVY;
        if (list == null && this.eszJ2B0a == null) {
            return true;
        }
        if (list != null && this.eszJ2B0a != null) {
            Boolean boolValueOf = null;
            String mCardID = (list == null || (aAnYcst14 = (AAnYcst) list.get(i10)) == null) ? null : aAnYcst14.getMCardID();
            List list2 = this.eszJ2B0a;
            if (Intrinsics.areEqual(mCardID, (list2 == null || (aAnYcst13 = (AAnYcst) list2.get(i11)) == null) ? null : aAnYcst13.getMCardID())) {
                List list3 = this.aXYSYCVY;
                Boolean boolValueOf2 = (list3 == null || (aAnYcst12 = (AAnYcst) list3.get(i10)) == null) ? null : Boolean.valueOf(aAnYcst12.getIsProgress());
                List list4 = this.eszJ2B0a;
                if (Intrinsics.areEqual(boolValueOf2, (list4 == null || (aAnYcst11 = (AAnYcst) list4.get(i11)) == null) ? null : Boolean.valueOf(aAnYcst11.getIsProgress()))) {
                    List list5 = this.aXYSYCVY;
                    Boolean boolValueOf3 = (list5 == null || (aAnYcst10 = (AAnYcst) list5.get(i10)) == null) ? null : Boolean.valueOf(aAnYcst10.getIsCardCoft());
                    List list6 = this.eszJ2B0a;
                    if (Intrinsics.areEqual(boolValueOf3, (list6 == null || (aAnYcst9 = (AAnYcst) list6.get(i11)) == null) ? null : Boolean.valueOf(aAnYcst9.getIsCardCoft()))) {
                        List list7 = this.aXYSYCVY;
                        Boolean boolValueOf4 = (list7 == null || (aAnYcst8 = (AAnYcst) list7.get(i10)) == null) ? null : Boolean.valueOf(aAnYcst8.getIsEligibleForCoft());
                        List list8 = this.eszJ2B0a;
                        if (Intrinsics.areEqual(boolValueOf4, (list8 == null || (aAnYcst7 = (AAnYcst) list8.get(i11)) == null) ? null : Boolean.valueOf(aAnYcst7.getIsEligibleForCoft()))) {
                            List list9 = this.aXYSYCVY;
                            String tokenStatus = (list9 == null || (aAnYcst6 = (AAnYcst) list9.get(i10)) == null) ? null : aAnYcst6.getTokenStatus();
                            List list10 = this.eszJ2B0a;
                            if (Intrinsics.areEqual(tokenStatus, (list10 == null || (aAnYcst5 = (AAnYcst) list10.get(i11)) == null) ? null : aAnYcst5.getTokenStatus())) {
                                List list11 = this.aXYSYCVY;
                                String mBankname = (list11 == null || (aAnYcst4 = (AAnYcst) list11.get(i10)) == null) ? null : aAnYcst4.getMBankname();
                                List list12 = this.eszJ2B0a;
                                if (Intrinsics.areEqual(mBankname, (list12 == null || (aAnYcst3 = (AAnYcst) list12.get(i11)) == null) ? null : aAnYcst3.getMBankname())) {
                                    List list13 = this.aXYSYCVY;
                                    Boolean boolValueOf5 = (list13 == null || (aAnYcst2 = (AAnYcst) list13.get(i10)) == null) ? null : Boolean.valueOf(aAnYcst2.getIsDisable());
                                    List list14 = this.eszJ2B0a;
                                    if (list14 != null && (aAnYcst = (AAnYcst) list14.get(i11)) != null) {
                                        boolValueOf = Boolean.valueOf(aAnYcst.getIsDisable());
                                    }
                                    if (Intrinsics.areEqual(boolValueOf5, boolValueOf)) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
    public boolean areItemsTheSame(int i10, int i11) {
        AAnYcst aAnYcst;
        AAnYcst aAnYcst2;
        List list = this.aXYSYCVY;
        if (list == null && this.eszJ2B0a == null) {
            return true;
        }
        if (list == null || this.eszJ2B0a == null) {
            return false;
        }
        String mCardID = null;
        String mCardID2 = (list == null || (aAnYcst2 = (AAnYcst) list.get(i10)) == null) ? null : aAnYcst2.getMCardID();
        List list2 = this.eszJ2B0a;
        if (list2 != null && (aAnYcst = (AAnYcst) list2.get(i11)) != null) {
            mCardID = aAnYcst.getMCardID();
        }
        return Intrinsics.areEqual(mCardID2, mCardID);
    }

    @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
    public int getNewListSize() {
        List list = this.eszJ2B0a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
    public int getOldListSize() {
        List list = this.aXYSYCVY;
        if (list != null) {
            return list.size();
        }
        return 0;
    }
}
