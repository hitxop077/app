package com.paytmbank.bankmt;

import android.content.Context;
import android.widget.Toast;
import com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface;
import com.paytmbank.bankmt.moneytransfer.ppsNew.MTCommManager;
import com.paytmbank.ppssdk.model.BankPPPSMetaInfo;
import com.paytmbank.ppssdk.model.BankPPSCTA;
import com.paytmbank.ppssdk.model.BankPPSTimeline;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTATheme;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTAType;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTimeLineNodeStatus;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p346l8.IjfY.LwAUqfUpxBRxY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class NUIvmoc {
    public static final BankPPSCTA aXYSYCVY(Cta cta) {
        BankPPSCTATheme type;
        String label;
        if (cta == null || (type = cta.getType()) == null || (label = cta.getLabel()) == null) {
            return null;
        }
        return new BankPPSCTA("0", label, BankPPSCTAType.DEFAULT, cta.getDeeplink(), type, "");
    }

    public static final ArrayList dUI84(List list, BankPPSTxnStatus status) {
        String value;
        List ctas;
        Label subTitle;
        Label title;
        Label title2;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(status, "status");
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Instruction instruction = (Instruction) obj;
            BankPPSTimeLineNodeStatus bankPPSTimeLineNodeStatus = BankPPSTimeLineNodeStatus.SUCCESS;
            BankPPSTxnStatus bankPPSTxnStatus = BankPPSTxnStatus.FAILURE;
            if ((status != bankPPSTxnStatus && status != BankPPSTxnStatus.PENDING && status != BankPPSTxnStatus.DEEMED) || i10 != 0) {
                if (status != bankPPSTxnStatus || i10 <= 0) {
                    BankPPSTxnStatus bankPPSTxnStatus2 = BankPPSTxnStatus.PENDING;
                    if ((status == bankPPSTxnStatus2 || status == BankPPSTxnStatus.DEEMED) && i10 == 1) {
                        bankPPSTimeLineNodeStatus = BankPPSTimeLineNodeStatus.PENDING;
                    } else if ((status == bankPPSTxnStatus2 || status == BankPPSTxnStatus.DEEMED) && i10 > 1) {
                        bankPPSTimeLineNodeStatus = BankPPSTimeLineNodeStatus.FUTURE;
                    }
                } else {
                    bankPPSTimeLineNodeStatus = BankPPSTimeLineNodeStatus.FAILED;
                }
            }
            BankPPSTimeLineNodeStatus bankPPSTimeLineNodeStatus2 = bankPPSTimeLineNodeStatus;
            if (instruction == null || (title2 = instruction.getTitle()) == null || (value = title2.getValue()) == null) {
                value = "";
            }
            String str = value;
            ArrayList arrayListQLLw0g = null;
            String image = (instruction == null || (title = instruction.getTitle()) == null) ? null : title.getImage();
            String value2 = (instruction == null || (subTitle = instruction.getSubTitle()) == null) ? null : subTitle.getValue();
            if (instruction != null && (ctas = instruction.getCtas()) != null) {
                arrayListQLLw0g = qLLw0g(ctas);
            }
            arrayList.add(new BankPPSTimeline(image, str, value2, arrayListQLLw0g, bankPPSTimeLineNodeStatus2));
            i10 = i11;
        }
        return arrayList;
    }

    public static final BankPPSCTA eLbhX59K(List list) {
        BankPPSCTATheme type;
        String label;
        Cta cta = list != null ? (Cta) list.get(0) : null;
        if (cta == null || (type = cta.getType()) == null || (label = cta.getLabel()) == null) {
            return null;
        }
        return new BankPPSCTA(LwAUqfUpxBRxY.wLtwFKgJThCBvu, label, BankPPSCTAType.DEFAULT, cta.getDeeplink(), type, "");
    }

    public static final BankMTInterface eszJ2B0a() {
        return MTCommManager.getMTCommunicator();
    }

    public static final String ivfTYNl(BankMTInterface bankMTInterface, String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(bankMTInterface, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String stringFromGTM = bankMTInterface.getStringFromGTM(key);
        return (stringFromGTM == null || stringFromGTM.length() == 0) ? defaultValue : stringFromGTM;
    }

    public static final String mTWLV(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String str2 = "th";
        try {
            int i10 = Integer.parseInt(str);
            int i11 = i10 % 10;
            int i12 = i10 % 100;
            if (i11 == 1 && i12 != 11) {
                str2 = "st";
            }
            if (i11 == 2 && i12 != 12) {
                str2 = "nd";
            }
            if (i11 == 3 && i12 != 13) {
                str2 = "rd";
            }
        } catch (Exception e10) {
            if (e10.getMessage() == null) {
                e10.getLocalizedMessage();
            }
        }
        return str + str2;
    }

    public static final void oZ7qYn(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (str != null) {
            Toast.makeText(context, str, 0).show();
        }
    }

    public static final String osx7Pl0E(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        int length = (str.length() - 1) - StringsKt.indexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null);
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < length && i10 < 2; i10++) {
            sb2.append("0");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String q1ORKN(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        List<String> listSplit = new Regex(" ").split(str, 0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            String str2 = (String) obj2;
            sb2.append(Character.toUpperCase(str2.charAt(0)));
            String strSubstring = str2.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            sb2.append(lowerCase);
            sb2.append(" ");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.trim((CharSequence) string).toString();
    }

    public static final ArrayList qLLw0g(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            int i10 = 0;
            for (Object obj : list) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Cta cta = (Cta) obj;
                String label = cta.getLabel();
                if (label != null) {
                    BankPPSCTATheme type = cta.getType();
                    BankPPSCTA bankPPSCTA = type != null ? new BankPPSCTA(String.valueOf(i10), label, BankPPSCTAType.DEFAULT, cta.getDeeplink(), type, "") : null;
                    if (bankPPSCTA != null) {
                        arrayList.add(bankPPSCTA);
                    }
                }
                i10 = i11;
            }
        }
        return arrayList;
    }

    public static final long rjljd6i(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            return Long.parseLong(str);
        } catch (Exception e10) {
            if (e10.getMessage() == null) {
                e10.getLocalizedMessage();
            }
            return jCurrentTimeMillis;
        }
    }

    public static final ArrayList uTIfLNK0(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Message message = (Message) it2.next();
                Label title = message.getTitle();
                BankPPSCTA bankPPSCTAELbhX59K = null;
                String value = title != null ? title.getValue() : null;
                List ctas = message.getCtas();
                if (ctas != null) {
                    bankPPSCTAELbhX59K = eLbhX59K(ctas);
                }
                arrayList.add(new BankPPPSMetaInfo(value, bankPPSCTAELbhX59K));
            }
        }
        return arrayList;
    }

    public static final double uYRSwDm(String str) {
        Double doubleOrNull;
        if (str == null || (doubleOrNull = StringsKt.toDoubleOrNull(str)) == null) {
            return 0.0d;
        }
        return doubleOrNull.doubleValue();
    }

    public static final ArrayList yxejkub(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(new BankPPPSMetaInfo("", aXYSYCVY((Cta) it2.next())));
            }
        }
        return arrayList;
    }

    public static final String zDWsfFRp(long j10) {
        double dCurrentTimeMillis = (System.currentTimeMillis() - j10) / ((double) 1000);
        if (dCurrentTimeMillis >= 0.0d && dCurrentTimeMillis < 2.0d) {
            return "0-2";
        }
        if (dCurrentTimeMillis >= 2.0d && dCurrentTimeMillis < 4.0d) {
            return "2-4";
        }
        if (dCurrentTimeMillis >= 4.0d && dCurrentTimeMillis < 6.0d) {
            return "4-6";
        }
        if (dCurrentTimeMillis < 6.0d || dCurrentTimeMillis >= 8.0d) {
            return (dCurrentTimeMillis < 8.0d || dCurrentTimeMillis >= 10.0d) ? "10+" : "8-10";
        }
        return "6-8";
    }

    public static final Context zPJpxWz() {
        BankMTInterface mTCommunicator = MTCommManager.getMTCommunicator();
        if (mTCommunicator != null) {
            return mTCommunicator.getContext();
        }
        return null;
    }
}
