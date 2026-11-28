package a3ews;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import ce98vs.W7Cnq5;
import ce98vs.XbU7b;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;
import t3jmd7k.AXWzg4r;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends XbU7b {
    public final ArrayList mTWLV;
    public final StringBuilder yxejkub;
    public static final Pattern rJCQt16 = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");
    public static final Pattern jAM6dcNA = Pattern.compile("\\{\\\\.*?\\}");

    public MY3jR() {
        super("SubripDecoder");
        this.yxejkub = new StringBuilder();
        this.mTWLV = new ArrayList();
    }

    public static long jdF33N(Matcher matcher, int i10) {
        String strGroup = matcher.group(i10 + 1);
        long j10 = (strGroup != null ? Long.parseLong(strGroup) * BonusExtensionDefaults.MILLIS_PER_HOUR : 0L) + (Long.parseLong((String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(i10 + 2))) * 60000) + (Long.parseLong((String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(i10 + 3))) * 1000);
        String strGroup2 = matcher.group(i10 + 4);
        if (strGroup2 != null) {
            j10 += Long.parseLong(strGroup2);
        }
        return j10 * 1000;
    }

    public static float wtGiK9b(int i10) {
        if (i10 == 0) {
            return 0.08f;
        }
        if (i10 == 1) {
            return 0.5f;
        }
        if (i10 == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
    }

    public final String gA0EO(String str, ArrayList arrayList) {
        String strTrim = str.trim();
        StringBuilder sb2 = new StringBuilder(strTrim);
        Matcher matcher = jAM6dcNA.matcher(strTrim);
        int i10 = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int iStart = matcher.start() - i10;
            int length = strGroup.length();
            sb2.replace(iStart, iStart + length, "");
            i10 += length;
        }
        return sb2.toString();
    }

    @Override // ce98vs.XbU7b
    public W7Cnq5 mK94T(byte[] bArr, int i10, boolean z10) {
        String str;
        ArrayList arrayList = new ArrayList();
        AXWzg4r aXWzg4r = new AXWzg4r();
        ZKBAd zKBAd = new ZKBAd(bArr, i10);
        while (true) {
            String strMTWLV = zKBAd.mTWLV();
            int i11 = 0;
            if (strMTWLV == null) {
                break;
            }
            if (strMTWLV.length() != 0) {
                try {
                    Integer.parseInt(strMTWLV);
                    String strMTWLV2 = zKBAd.mTWLV();
                    if (strMTWLV2 == null) {
                        O5Z56VT6.rjljd6i("SubripDecoder", "Unexpected end");
                        break;
                    }
                    Matcher matcher = rJCQt16.matcher(strMTWLV2);
                    if (matcher.matches()) {
                        aXWzg4r.eszJ2B0a(jdF33N(matcher, 1));
                        aXWzg4r.eszJ2B0a(jdF33N(matcher, 6));
                        this.yxejkub.setLength(0);
                        this.mTWLV.clear();
                        for (String strMTWLV3 = zKBAd.mTWLV(); !TextUtils.isEmpty(strMTWLV3); strMTWLV3 = zKBAd.mTWLV()) {
                            if (this.yxejkub.length() > 0) {
                                this.yxejkub.append("<br>");
                            }
                            this.yxejkub.append(gA0EO(strMTWLV3, this.mTWLV));
                        }
                        Spanned spannedFromHtml = Html.fromHtml(this.yxejkub.toString());
                        while (true) {
                            if (i11 >= this.mTWLV.size()) {
                                str = null;
                                break;
                            }
                            str = (String) this.mTWLV.get(i11);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            }
                            i11++;
                        }
                        arrayList.add(nyeBEo(spannedFromHtml, str));
                        arrayList.add(ce98vs.AAnYcst.lw3QOa);
                    } else {
                        O5Z56VT6.rjljd6i("SubripDecoder", strMTWLV2.length() != 0 ? "Skipping invalid timing: ".concat(strMTWLV2) : new String("Skipping invalid timing: "));
                    }
                } catch (NumberFormatException unused) {
                    O5Z56VT6.rjljd6i("SubripDecoder", strMTWLV.length() != 0 ? "Skipping invalid index: ".concat(strMTWLV) : new String("Skipping invalid index: "));
                }
            }
        }
        return new AAnYcst((ce98vs.AAnYcst[]) arrayList.toArray(new ce98vs.AAnYcst[0]), aXWzg4r.zDWsfFRp());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x007b  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e6  */
    public final ce98vs.AAnYcst nyeBEo(Spanned spanned, String str) {
        byte b10;
        byte b11;
        ce98vs.AAnYcst.C0786AAnYcst c0786AAnYcstYxejkub = new ce98vs.AAnYcst.C0786AAnYcst().yxejkub(spanned);
        if (str == null) {
            return c0786AAnYcstYxejkub.eszJ2B0a();
        }
        switch (str) {
            case "{\an1}":
                b10 = 0;
                break;
            case "{\an2}":
                b10 = 6;
                break;
            case "{\an3}":
                b10 = 3;
                break;
            case "{\an4}":
                b10 = 1;
                break;
            case "{\an5}":
                b10 = 7;
                break;
            case "{\an6}":
                b10 = 4;
                break;
            case "{\an7}":
                b10 = 2;
                break;
            case "{\an8}":
                b10 = 8;
                break;
            case "{\an9}":
                b10 = 5;
                break;
            default:
                b10 = -1;
                break;
        }
        if (b10 == 0 || b10 == 1 || b10 == 2) {
            c0786AAnYcstYxejkub.q1ORKN(0);
        } else if (b10 == 3 || b10 == 4 || b10 == 5) {
            c0786AAnYcstYxejkub.q1ORKN(2);
        } else {
            c0786AAnYcstYxejkub.q1ORKN(1);
        }
        switch (str) {
            case "{\an1}":
                b11 = 0;
                break;
            case "{\an2}":
                b11 = 1;
                break;
            case "{\an3}":
                b11 = 2;
                break;
            case "{\an4}":
                b11 = 6;
                break;
            case "{\an5}":
                b11 = 7;
                break;
            case "{\an6}":
                b11 = 8;
                break;
            case "{\an7}":
                b11 = 3;
                break;
            case "{\an8}":
                b11 = 4;
                break;
            case "{\an9}":
                b11 = 5;
                break;
            default:
                b11 = -1;
                break;
        }
        if (b11 == 0 || b11 == 1 || b11 == 2) {
            c0786AAnYcstYxejkub.rjljd6i(2);
        } else if (b11 == 3 || b11 == 4 || b11 == 5) {
            c0786AAnYcstYxejkub.rjljd6i(0);
        } else {
            c0786AAnYcstYxejkub.rjljd6i(1);
        }
        return c0786AAnYcstYxejkub.qLLw0g(wtGiK9b(c0786AAnYcstYxejkub.zDWsfFRp())).oZ7qYn(wtGiK9b(c0786AAnYcstYxejkub.eLbhX59K()), 0).eszJ2B0a();
    }
}
