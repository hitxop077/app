package plmyuea;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayDeque;
import java.util.Map;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class XbU7b {
    public static String aXYSYCVY(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    public static void eLbhX59K(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length < 0 || spannableStringBuilder.charAt(length) == '\n') {
            return;
        }
        spannableStringBuilder.append('\n');
    }

    public static void eszJ2B0a(Spannable spannable, int i10, int i11, W7Cnq5 w7Cnq5, LNd998w lNd998w, Map map, int i12) {
        LNd998w lNd998wIvfTYNl;
        W7Cnq5 w7Cnq5Osx7Pl0E;
        int i13;
        if (w7Cnq5.q1ORKN() != -1) {
            spannable.setSpan(new StyleSpan(w7Cnq5.q1ORKN()), i10, i11, 33);
        }
        if (w7Cnq5.rtsRj()) {
            spannable.setSpan(new StrikethroughSpan(), i10, i11, 33);
        }
        if (w7Cnq5.oyaOvpOs()) {
            spannable.setSpan(new UnderlineSpan(), i10, i11, 33);
        }
        if (w7Cnq5.rJCQt16()) {
            u3cm2auv.LNd998w.eszJ2B0a(spannable, new ForegroundColorSpan(w7Cnq5.eLbhX59K()), i10, i11, 33);
        }
        if (w7Cnq5.mTWLV()) {
            u3cm2auv.LNd998w.eszJ2B0a(spannable, new BackgroundColorSpan(w7Cnq5.aXYSYCVY()), i10, i11, 33);
        }
        if (w7Cnq5.zDWsfFRp() != null) {
            u3cm2auv.LNd998w.eszJ2B0a(spannable, new TypefaceSpan(w7Cnq5.zDWsfFRp()), i10, i11, 33);
        }
        if (w7Cnq5.yxejkub() != null) {
            AAnYcst aAnYcst = (AAnYcst) t3jmd7k.MY3jR.ivfTYNl(w7Cnq5.yxejkub());
            int i14 = aAnYcst.eszJ2B0a;
            if (i14 == -1) {
                i14 = (i12 == 2 || i12 == 1) ? 3 : 1;
                i13 = 1;
            } else {
                i13 = aAnYcst.aXYSYCVY;
            }
            int i15 = aAnYcst.eLbhX59K;
            if (i15 == -2) {
                i15 = 1;
            }
            u3cm2auv.LNd998w.eszJ2B0a(spannable, new u3cm2auv.N1vNRFSd(i14, i13, i15), i10, i11, 33);
        }
        int iZPJpxWz = w7Cnq5.zPJpxWz();
        if (iZPJpxWz == 2) {
            LNd998w lNd998wZDWsfFRp = zDWsfFRp(lNd998w, map);
            if (lNd998wZDWsfFRp != null && (lNd998wIvfTYNl = ivfTYNl(lNd998wZDWsfFRp, map)) != null) {
                if (lNd998wIvfTYNl.dUI84() != 1 || lNd998wIvfTYNl.osx7Pl0E(0).aXYSYCVY == null) {
                    O5Z56VT6.osx7Pl0E("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                } else {
                    String str = (String) YcaGN.zPJpxWz(lNd998wIvfTYNl.osx7Pl0E(0).aXYSYCVY);
                    W7Cnq5 w7Cnq5Osx7Pl0E2 = osx7Pl0E(lNd998wIvfTYNl.osx7Pl0E, lNd998wIvfTYNl.q1ORKN(), map);
                    int iRjljd6i = w7Cnq5Osx7Pl0E2 != null ? w7Cnq5Osx7Pl0E2.rjljd6i() : -1;
                    if (iRjljd6i == -1 && (w7Cnq5Osx7Pl0E = osx7Pl0E(lNd998wZDWsfFRp.osx7Pl0E, lNd998wZDWsfFRp.q1ORKN(), map)) != null) {
                        iRjljd6i = w7Cnq5Osx7Pl0E.rjljd6i();
                    }
                    spannable.setSpan(new u3cm2auv.RFQ3AA8(str, iRjljd6i), i10, i11, 33);
                }
            }
        } else if (iZPJpxWz == 3 || iZPJpxWz == 4) {
            spannable.setSpan(new MY3jR(), i10, i11, 33);
        }
        if (w7Cnq5.uYRSwDm()) {
            u3cm2auv.LNd998w.eszJ2B0a(spannable, new u3cm2auv.MY3jR(), i10, i11, 33);
        }
        int iOsx7Pl0E = w7Cnq5.osx7Pl0E();
        if (iOsx7Pl0E == 1) {
            u3cm2auv.LNd998w.eszJ2B0a(spannable, new AbsoluteSizeSpan((int) w7Cnq5.ivfTYNl(), true), i10, i11, 33);
        } else if (iOsx7Pl0E == 2) {
            u3cm2auv.LNd998w.eszJ2B0a(spannable, new RelativeSizeSpan(w7Cnq5.ivfTYNl()), i10, i11, 33);
        } else {
            if (iOsx7Pl0E != 3) {
                return;
            }
            u3cm2auv.LNd998w.eszJ2B0a(spannable, new RelativeSizeSpan(w7Cnq5.ivfTYNl() / 100.0f), i10, i11, 33);
        }
    }

    public static LNd998w ivfTYNl(LNd998w lNd998w, Map map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(lNd998w);
        while (!arrayDeque.isEmpty()) {
            LNd998w lNd998w2 = (LNd998w) arrayDeque.pop();
            W7Cnq5 w7Cnq5Osx7Pl0E = osx7Pl0E(lNd998w2.osx7Pl0E, lNd998w2.q1ORKN(), map);
            if (w7Cnq5Osx7Pl0E != null && w7Cnq5Osx7Pl0E.zPJpxWz() == 3) {
                return lNd998w2;
            }
            for (int iDUI84 = lNd998w2.dUI84() - 1; iDUI84 >= 0; iDUI84--) {
                arrayDeque.push(lNd998w2.osx7Pl0E(iDUI84));
            }
        }
        return null;
    }

    public static W7Cnq5 osx7Pl0E(W7Cnq5 w7Cnq5, String[] strArr, Map map) {
        int i10 = 0;
        if (w7Cnq5 == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (W7Cnq5) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                W7Cnq5 w7Cnq6 = new W7Cnq5();
                int length = strArr.length;
                while (i10 < length) {
                    w7Cnq6.eszJ2B0a((W7Cnq5) map.get(strArr[i10]));
                    i10++;
                }
                return w7Cnq6;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                return w7Cnq5.eszJ2B0a((W7Cnq5) map.get(strArr[0]));
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i10 < length2) {
                    w7Cnq5.eszJ2B0a((W7Cnq5) map.get(strArr[i10]));
                    i10++;
                }
            }
        }
        return w7Cnq5;
    }

    public static LNd998w zDWsfFRp(LNd998w lNd998w, Map map) {
        while (lNd998w != null) {
            W7Cnq5 w7Cnq5Osx7Pl0E = osx7Pl0E(lNd998w.osx7Pl0E, lNd998w.q1ORKN(), map);
            if (w7Cnq5Osx7Pl0E != null && w7Cnq5Osx7Pl0E.zPJpxWz() == 1) {
                return lNd998w;
            }
            lNd998w = lNd998w.zPJpxWz;
        }
        return null;
    }
}
