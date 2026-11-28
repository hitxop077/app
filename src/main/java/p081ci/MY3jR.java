package p081ci;

import Hg.HicDZW;
import Hg.Instrument;
import Hg.LogoOrder;
import Hg.PassbookTransactionHistoryResponse;
import Hg.SecondPartyInfo;
import Hg.SourceDetails;
import android.content.Context;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import net.one97.paytm.passbook.AAnYcst;
import net.one97.paytm.passbook.Gyx10a;
import net.one97.paytm.passbook.caching.db.uthListing.ROakya;
import net.one97.paytm.passbook.ptl.utility.ppsevent.PPSUtility;
import net.one97.paytm.passbook.utility.GTMLoader;
import p141ei.LNd998w;
import p141ei.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public static final String aXYSYCVY(boolean z10, String str) {
        String strMaskSensitiveInfo;
        return (!z10 || (strMaskSensitiveInfo = AAnYcst.aXYSYCVY().maskSensitiveInfo(str)) == null) ? str : strMaskSensitiveInfo;
    }

    public final PassbookTransactionHistoryResponse eszJ2B0a(ROakya rOakya, Context context) {
        SourceDetails sourceDetails;
        CharSequence charSequence;
        String string;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        if (rOakya == null) {
            return null;
        }
        try {
            boolean zRFPiQv6 = GTMLoader.eszJ2B0a.rFPiQv6();
            PassbookTransactionHistoryResponse passbookTransactionHistoryResponse = new PassbookTransactionHistoryResponse(false, null, null, null, null, null, null, Long.valueOf(rOakya.d3penA()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, -129, 65535, null);
            Integer numMyMyVU = rOakya.myMyVU();
            passbookTransactionHistoryResponse.setDetailNarration((numMyMyVU != null && numMyMyVU.intValue() == RFQ3AA8.DEBIT.getValue()) ? context.getString(Gyx10a.passbook_money_paid_upi_lite) : (numMyMyVU != null && numMyMyVU.intValue() == RFQ3AA8.CREDIT.getValue()) ? context.getString(Gyx10a.passbook_money_received_upi_lite) : "");
            passbookTransactionHistoryResponse.setAmountLabel(context.getString(Gyx10a.amount));
            Double dEszJ2B0a = rOakya.eszJ2B0a();
            passbookTransactionHistoryResponse.setAmount(String.valueOf(dEszJ2B0a != null ? dEszJ2B0a.doubleValue() : 0.0d));
            passbookTransactionHistoryResponse.setTxnIndicator(String.valueOf(rOakya.myMyVU()));
            SecondPartyInfo secondPartyInfo = (SecondPartyInfo) new Gson().fromJson(rOakya.eTQUrp(), SecondPartyInfo.class);
            if (secondPartyInfo != null) {
                String name = secondPartyInfo.getName();
                String string2 = context.getString(Gyx10a.passbook_first_instrument_narration);
                String vpa = secondPartyInfo.getVpa();
                if (vpa == null || vpa.length() == 0) {
                    str = null;
                } else {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String string3 = context.getString(Gyx10a.passbook_upi_id);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    String str2 = String.format(string3, Arrays.copyOf(new Object[]{aXYSYCVY(zRFPiQv6, secondPartyInfo.getVpa())}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    str = str2;
                }
                passbookTransactionHistoryResponse.setFirstInstrument(CollectionsKt.arrayListOf(new Instrument(string2, name, null, null, secondPartyInfo.getLogoUrl(), null, str, null, null, null, null, null, null, null, null, null, null, null, 262060, null)));
            }
            HicDZW hicDZW = (HicDZW) new Gson().fromJson(rOakya.rjljd6i(), HicDZW.class);
            String name2 = hicDZW != null ? hicDZW.getName() : null;
            String string4 = context.getString(Gyx10a.passbook_second_instrument_narration);
            String strZ3luKc = rOakya.z3luKc();
            if (rOakya.qLLw0g() != null) {
                Integer numQLLw0g = rOakya.qLLw0g();
                sourceDetails = new SourceDetails(null, CollectionsKt.arrayListOf(new LogoOrder("DRAWABLE_ID", (numQLLw0g == null || (string = numQLLw0g.toString()) == null) ? "" : string, false, false, null, 28, null)), 1, null);
            } else {
                sourceDetails = null;
            }
            passbookTransactionHistoryResponse.setSecondInstrument(CollectionsKt.arrayListOf(new Instrument(string4, name2, null, null, null, null, strZ3luKc, null, null, null, null, null, null, null, sourceDetails, null, null, null, 245692, null)));
            net.one97.paytm.passbook.utility.AAnYcst aAnYcst = net.one97.paytm.passbook.utility.AAnYcst.eszJ2B0a;
            Double dEszJ2B0a2 = rOakya.eszJ2B0a();
            passbookTransactionHistoryResponse.setAmountInWords(aAnYcst.eLbhX59K(String.valueOf(dEszJ2B0a2 != null ? dEszJ2B0a2.doubleValue() : 0.0d)));
            Integer numGA0EO = rOakya.gA0EO();
            passbookTransactionHistoryResponse.setStatus((numGA0EO != null && numGA0EO.intValue() == LNd998w.SUCCESS.getValue()) ? "SUCCESS" : (numGA0EO != null && numGA0EO.intValue() == LNd998w.FAILED.getValue()) ? "Failure" : "PENDING");
            passbookTransactionHistoryResponse.setNotes(rOakya.mTWLV());
            String strRJCQt16 = rOakya.rJCQt16();
            if (strRJCQt16 != null && strRJCQt16.length() != 0) {
                try {
                    ArrayList<String> arrayList = new ArrayList<>();
                    Map mapAXYSYCVY = PPSUtility.eszJ2B0a.aXYSYCVY(rOakya.rJCQt16());
                    if (mapAXYSYCVY != null) {
                        for (Map.Entry entry : mapAXYSYCVY.entrySet()) {
                            CharSequence charSequence2 = (CharSequence) entry.getKey();
                            if (charSequence2 != null && charSequence2.length() != 0 && (charSequence = (CharSequence) entry.getValue()) != null && charSequence.length() != 0) {
                                arrayList.add(entry.getKey() + ": " + aXYSYCVY(zRFPiQv6, (String) entry.getValue()));
                            }
                        }
                    }
                    passbookTransactionHistoryResponse.setReferenceIds(arrayList);
                    return passbookTransactionHistoryResponse;
                } catch (Exception e10) {
                    Ac.HicDZW.zDWsfFRp(e10);
                }
            }
            return passbookTransactionHistoryResponse;
        } catch (Exception e11) {
            Ac.HicDZW.zDWsfFRp(e11);
            return null;
        }
    }
}
