package com.google.android.exoplayer2.ui;

import android.text.Html;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.SparseArray;
import com.google.common.collect.QeEV5ji;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Jg4Z0Io9 {
    public static final Pattern eszJ2B0a = Pattern.compile("(&#13;)?&#10;");

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public final Map aXYSYCVY;
        public final String eszJ2B0a;

        public AAnYcst(String str, Map map) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public final List eszJ2B0a = new ArrayList();
        public final List aXYSYCVY = new ArrayList();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public static final Comparator ivfTYNl = new Comparator() { // from class: com.google.android.exoplayer2.ui.XR9Xco
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Jg4Z0Io9.RFQ3AA8.eszJ2B0a((Jg4Z0Io9.RFQ3AA8) obj, (Jg4Z0Io9.RFQ3AA8) obj2);
            }
        };
        public static final Comparator osx7Pl0E = new Comparator() { // from class: com.google.android.exoplayer2.ui.H8UuVVi
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Jg4Z0Io9.RFQ3AA8.aXYSYCVY((Jg4Z0Io9.RFQ3AA8) obj, (Jg4Z0Io9.RFQ3AA8) obj2);
            }
        };
        public final int aXYSYCVY;
        public final String eLbhX59K;
        public final int eszJ2B0a;
        public final String zDWsfFRp;

        public static /* synthetic */ int aXYSYCVY(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
            int iCompare = Integer.compare(rfq3aa9.eszJ2B0a, rfq3aa8.eszJ2B0a);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = rfq3aa9.eLbhX59K.compareTo(rfq3aa8.eLbhX59K);
            return iCompareTo != 0 ? iCompareTo : rfq3aa9.zDWsfFRp.compareTo(rfq3aa8.zDWsfFRp);
        }

        public static /* synthetic */ int eszJ2B0a(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
            int iCompare = Integer.compare(rfq3aa9.aXYSYCVY, rfq3aa8.aXYSYCVY);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = rfq3aa8.eLbhX59K.compareTo(rfq3aa9.eLbhX59K);
            return iCompareTo != 0 ? iCompareTo : rfq3aa8.zDWsfFRp.compareTo(rfq3aa9.zDWsfFRp);
        }

        public RFQ3AA8(int i10, int i11, String str, String str2) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = str;
            this.zDWsfFRp = str2;
        }
    }

    public static String aXYSYCVY(CharSequence charSequence) {
        return eszJ2B0a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }

    public static String dUI84(int i10) {
        return i10 != 2 ? "over right" : "under left";
    }

    public static SparseArray eLbhX59K(Spanned spanned, float f10) {
        SparseArray sparseArray = new SparseArray();
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            String strIvfTYNl = ivfTYNl(obj, f10);
            String strZDWsfFRp = zDWsfFRp(obj);
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (strIvfTYNl != null) {
                t3jmd7k.MY3jR.ivfTYNl(strZDWsfFRp);
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(spanStart, spanEnd, strIvfTYNl, strZDWsfFRp);
                osx7Pl0E(sparseArray, spanStart).eszJ2B0a.add(rfq3aa8);
                osx7Pl0E(sparseArray, spanEnd).aXYSYCVY.add(rfq3aa8);
            }
        }
        return sparseArray;
    }

    public static AAnYcst eszJ2B0a(CharSequence charSequence, float f10) {
        if (charSequence == null) {
            return new AAnYcst("", QeEV5ji.of());
        }
        if (!(charSequence instanceof Spanned)) {
            return new AAnYcst(aXYSYCVY(charSequence), QeEV5ji.of());
        }
        Spanned spanned = (Spanned) charSequence;
        HashSet hashSet = new HashSet();
        int i10 = 0;
        for (BackgroundColorSpan backgroundColorSpan : (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class)) {
            hashSet.add(Integer.valueOf(backgroundColorSpan.getBackgroundColor()));
        }
        HashMap map = new HashMap();
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Integer) it2.next()).intValue();
            StringBuilder sb2 = new StringBuilder(14);
            sb2.append("bg_");
            sb2.append(iIntValue);
            map.put(W7Cnq5.eszJ2B0a(sb2.toString()), t3jmd7k.YcaGN.mK94T("background-color:%s;", W7Cnq5.aXYSYCVY(iIntValue)));
        }
        SparseArray sparseArrayELbhX59K = eLbhX59K(spanned, f10);
        StringBuilder sb3 = new StringBuilder(spanned.length());
        int i11 = 0;
        while (i10 < sparseArrayELbhX59K.size()) {
            int iKeyAt = sparseArrayELbhX59K.keyAt(i10);
            sb3.append(aXYSYCVY(spanned.subSequence(i11, iKeyAt)));
            LNd998w lNd998w = (LNd998w) sparseArrayELbhX59K.get(iKeyAt);
            Collections.sort(lNd998w.aXYSYCVY, RFQ3AA8.osx7Pl0E);
            Iterator it3 = lNd998w.aXYSYCVY.iterator();
            while (it3.hasNext()) {
                sb3.append(((RFQ3AA8) it3.next()).zDWsfFRp);
            }
            Collections.sort(lNd998w.eszJ2B0a, RFQ3AA8.ivfTYNl);
            Iterator it4 = lNd998w.eszJ2B0a.iterator();
            while (it4.hasNext()) {
                sb3.append(((RFQ3AA8) it4.next()).eLbhX59K);
            }
            i10++;
            i11 = iKeyAt;
        }
        sb3.append(aXYSYCVY(spanned.subSequence(i11, spanned.length())));
        return new AAnYcst(sb3.toString(), map);
    }

    public static String ivfTYNl(Object obj, float f10) {
        if (obj instanceof StrikethroughSpan) {
            return "<span style='text-decoration:line-through;'>";
        }
        if (obj instanceof ForegroundColorSpan) {
            return t3jmd7k.YcaGN.mK94T("<span style='color:%s;'>", W7Cnq5.aXYSYCVY(((ForegroundColorSpan) obj).getForegroundColor()));
        }
        if (obj instanceof BackgroundColorSpan) {
            return t3jmd7k.YcaGN.mK94T("<span class='bg_%s'>", Integer.valueOf(((BackgroundColorSpan) obj).getBackgroundColor()));
        }
        if (obj instanceof u3cm2auv.MY3jR) {
            return "<span style='text-combine-upright:all;'>";
        }
        if (obj instanceof AbsoluteSizeSpan) {
            AbsoluteSizeSpan absoluteSizeSpan = (AbsoluteSizeSpan) obj;
            return t3jmd7k.YcaGN.mK94T("<span style='font-size:%.2fpx;'>", Float.valueOf(absoluteSizeSpan.getDip() ? absoluteSizeSpan.getSize() : absoluteSizeSpan.getSize() / f10));
        }
        if (obj instanceof RelativeSizeSpan) {
            return t3jmd7k.YcaGN.mK94T("<span style='font-size:%.2f%%;'>", Float.valueOf(((RelativeSizeSpan) obj).getSizeChange() * 100.0f));
        }
        if (obj instanceof TypefaceSpan) {
            String family = ((TypefaceSpan) obj).getFamily();
            if (family != null) {
                return t3jmd7k.YcaGN.mK94T("<span style='font-family:\"%s\";'>", family);
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "<b>";
            }
            if (style == 2) {
                return "<i>";
            }
            if (style != 3) {
                return null;
            }
            return "<b><i>";
        }
        if (!(obj instanceof u3cm2auv.RFQ3AA8)) {
            if (obj instanceof UnderlineSpan) {
                return "<u>";
            }
            if (!(obj instanceof u3cm2auv.N1vNRFSd)) {
                return null;
            }
            u3cm2auv.N1vNRFSd n1vNRFSd = (u3cm2auv.N1vNRFSd) obj;
            return t3jmd7k.YcaGN.mK94T("<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", oZ7qYn(n1vNRFSd.eszJ2B0a, n1vNRFSd.aXYSYCVY), dUI84(n1vNRFSd.eLbhX59K));
        }
        int i10 = ((u3cm2auv.RFQ3AA8) obj).aXYSYCVY;
        if (i10 == -1) {
            return "<ruby style='ruby-position:unset;'>";
        }
        if (i10 == 1) {
            return "<ruby style='ruby-position:over;'>";
        }
        if (i10 != 2) {
            return null;
        }
        return "<ruby style='ruby-position:under;'>";
    }

    public static String oZ7qYn(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        if (i11 == 1) {
            sb2.append("filled ");
        } else if (i11 == 2) {
            sb2.append("open ");
        }
        if (i10 == 0) {
            sb2.append("none");
        } else if (i10 == 1) {
            sb2.append(p497q7.SFMiYa.KEY_CIRCLE);
        } else if (i10 == 2) {
            sb2.append("dot");
        } else if (i10 != 3) {
            sb2.append("unset");
        } else {
            sb2.append("sesame");
        }
        return sb2.toString();
    }

    public static LNd998w osx7Pl0E(SparseArray sparseArray, int i10) {
        LNd998w lNd998w = (LNd998w) sparseArray.get(i10);
        if (lNd998w != null) {
            return lNd998w;
        }
        LNd998w lNd998w2 = new LNd998w();
        sparseArray.put(i10, lNd998w2);
        return lNd998w2;
    }

    public static String zDWsfFRp(Object obj) {
        if ((obj instanceof StrikethroughSpan) || (obj instanceof ForegroundColorSpan) || (obj instanceof BackgroundColorSpan) || (obj instanceof u3cm2auv.MY3jR) || (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan) || (obj instanceof u3cm2auv.N1vNRFSd)) {
            return "</span>";
        }
        if (obj instanceof TypefaceSpan) {
            if (((TypefaceSpan) obj).getFamily() != null) {
                return "</span>";
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "</b>";
            }
            if (style == 2) {
                return "</i>";
            }
            if (style == 3) {
                return "</i></b>";
            }
        } else {
            if (obj instanceof u3cm2auv.RFQ3AA8) {
                String strAXYSYCVY = aXYSYCVY(((u3cm2auv.RFQ3AA8) obj).eszJ2B0a);
                StringBuilder sb2 = new StringBuilder(String.valueOf(strAXYSYCVY).length() + 16);
                sb2.append("<rt>");
                sb2.append(strAXYSYCVY);
                sb2.append("</rt></ruby>");
                return sb2.toString();
            }
            if (obj instanceof UnderlineSpan) {
                return "</u>";
            }
        }
        return null;
    }
}
