package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import jprnsn9.GU39Hcg;
import jprnsn9.HicDZW;
import jprnsn9.Lx1jI;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w {
    public final androidx.emoji2.text.XbU7b aXYSYCVY;
    public androidx.emoji2.text.RFQ3AA8.N1vNRFSd eLbhX59K;
    public final androidx.emoji2.text.RFQ3AA8.JQAVH eszJ2B0a;
    public final int[] ivfTYNl;
    public final boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements RFQ3AA8 {
        public final androidx.emoji2.text.RFQ3AA8.JQAVH aXYSYCVY;
        public Lx1jI eszJ2B0a;

        public AAnYcst(Lx1jI lx1jI, androidx.emoji2.text.RFQ3AA8.JQAVH jqavh) {
            this.eszJ2B0a = lx1jI;
            this.aXYSYCVY = jqavh;
        }

        @Override // androidx.emoji2.text.LNd998w.RFQ3AA8
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Lx1jI getResult() {
            return this.eszJ2B0a;
        }

        @Override // androidx.emoji2.text.LNd998w.RFQ3AA8
        public boolean eszJ2B0a(CharSequence charSequence, int i10, int i11, HicDZW hicDZW) {
            if (hicDZW.qLLw0g()) {
                return true;
            }
            if (this.eszJ2B0a == null) {
                this.eszJ2B0a = new Lx1jI(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            this.eszJ2B0a.setSpan(this.aXYSYCVY.eszJ2B0a(hicDZW), i10, i11, 33);
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR {
        public static int aXYSYCVY(CharSequence charSequence, int i10, int i11) {
            int length = charSequence.length();
            if (i10 < 0 || length < i10 || i11 < 0) {
                return -1;
            }
            while (true) {
                boolean z10 = false;
                while (i11 != 0) {
                    if (i10 >= length) {
                        if (z10) {
                            return -1;
                        }
                        return length;
                    }
                    char cCharAt = charSequence.charAt(i10);
                    if (z10) {
                        if (!Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i11--;
                        i10++;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i11--;
                        i10++;
                    } else {
                        if (Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i10++;
                        z10 = true;
                    }
                }
                return i10;
            }
        }

        public static int eszJ2B0a(CharSequence charSequence, int i10, int i11) {
            int length = charSequence.length();
            if (i10 < 0 || length < i10 || i11 < 0) {
                return -1;
            }
            while (true) {
                boolean z10 = false;
                while (i11 != 0) {
                    i10--;
                    if (i10 < 0) {
                        return z10 ? -1 : 0;
                    }
                    char cCharAt = charSequence.charAt(i10);
                    if (z10) {
                        if (!Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        i11--;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i11--;
                    } else {
                        if (Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        z10 = true;
                    }
                }
                return i10;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        boolean eszJ2B0a(CharSequence charSequence, int i10, int i11, HicDZW hicDZW);

        Object getResult();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b {
        public final androidx.emoji2.text.XbU7b.MY3jR aXYSYCVY;
        public final boolean dUI84;
        public androidx.emoji2.text.XbU7b.MY3jR eLbhX59K;
        public int eszJ2B0a = 1;
        public int ivfTYNl;
        public final int[] oZ7qYn;
        public int osx7Pl0E;
        public androidx.emoji2.text.XbU7b.MY3jR zDWsfFRp;

        public XbU7b(androidx.emoji2.text.XbU7b.MY3jR mY3jR, boolean z10, int[] iArr) {
            this.aXYSYCVY = mY3jR;
            this.eLbhX59K = mY3jR;
            this.dUI84 = z10;
            this.oZ7qYn = iArr;
        }

        public static boolean osx7Pl0E(int i10) {
            return i10 == 65038;
        }

        public static boolean zDWsfFRp(int i10) {
            return i10 == 65039;
        }

        public HicDZW aXYSYCVY() {
            return this.eLbhX59K.aXYSYCVY();
        }

        public final int dUI84() {
            this.eszJ2B0a = 1;
            this.eLbhX59K = this.aXYSYCVY;
            this.osx7Pl0E = 0;
            return 1;
        }

        public HicDZW eLbhX59K() {
            return this.zDWsfFRp.aXYSYCVY();
        }

        public int eszJ2B0a(int i10) {
            androidx.emoji2.text.XbU7b.MY3jR mY3jREszJ2B0a = this.eLbhX59K.eszJ2B0a(i10);
            int iDUI84 = 2;
            if (this.eszJ2B0a != 2) {
                if (mY3jREszJ2B0a == null) {
                    iDUI84 = dUI84();
                } else {
                    this.eszJ2B0a = 2;
                    this.eLbhX59K = mY3jREszJ2B0a;
                    this.osx7Pl0E = 1;
                }
            } else if (mY3jREszJ2B0a != null) {
                this.eLbhX59K = mY3jREszJ2B0a;
                this.osx7Pl0E++;
            } else if (osx7Pl0E(i10)) {
                iDUI84 = dUI84();
            } else if (!zDWsfFRp(i10)) {
                if (this.eLbhX59K.aXYSYCVY() != null) {
                    iDUI84 = 3;
                    if (this.osx7Pl0E != 1 || oZ7qYn()) {
                        this.zDWsfFRp = this.eLbhX59K;
                        dUI84();
                    } else {
                        iDUI84 = dUI84();
                    }
                } else {
                    iDUI84 = dUI84();
                }
            }
            this.ivfTYNl = i10;
            return iDUI84;
        }

        public boolean ivfTYNl() {
            if (this.eszJ2B0a != 2 || this.eLbhX59K.aXYSYCVY() == null) {
                return false;
            }
            return this.osx7Pl0E > 1 || oZ7qYn();
        }

        public final boolean oZ7qYn() {
            if (this.eLbhX59K.aXYSYCVY().zPJpxWz() || zDWsfFRp(this.ivfTYNl)) {
                return true;
            }
            if (this.dUI84) {
                if (this.oZ7qYn == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.oZ7qYn, this.eLbhX59K.aXYSYCVY().aXYSYCVY(0)) < 0) {
                    return true;
                }
            }
            return false;
        }
    }

    public LNd998w(androidx.emoji2.text.XbU7b xbU7b, androidx.emoji2.text.RFQ3AA8.JQAVH jqavh, androidx.emoji2.text.RFQ3AA8.N1vNRFSd n1vNRFSd, boolean z10, int[] iArr, Set set) {
        this.eszJ2B0a = jqavh;
        this.aXYSYCVY = xbU7b;
        this.eLbhX59K = n1vNRFSd;
        this.zDWsfFRp = z10;
        this.ivfTYNl = iArr;
        rjljd6i(set);
    }

    public static boolean dUI84(int i10, int i11) {
        return i10 == -1 || i11 == -1 || i10 != i11;
    }

    public static boolean eszJ2B0a(Editable editable, KeyEvent keyEvent, boolean z10) {
        jprnsn9.N1vNRFSd[] n1vNRFSdArr;
        if (oZ7qYn(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!dUI84(selectionStart, selectionEnd) && (n1vNRFSdArr = (jprnsn9.N1vNRFSd[]) editable.getSpans(selectionStart, selectionEnd, jprnsn9.N1vNRFSd.class)) != null && n1vNRFSdArr.length > 0) {
            for (jprnsn9.N1vNRFSd n1vNRFSd : n1vNRFSdArr) {
                int spanStart = editable.getSpanStart(n1vNRFSd);
                int spanEnd = editable.getSpanEnd(n1vNRFSd);
                if ((z10 && spanStart == selectionStart) || ((!z10 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean ivfTYNl(Editable editable, int i10, KeyEvent keyEvent) {
        boolean zEszJ2B0a;
        if (i10 != 67) {
            zEszJ2B0a = i10 != 112 ? false : eszJ2B0a(editable, keyEvent, true);
        } else {
            zEszJ2B0a = eszJ2B0a(editable, keyEvent, false);
        }
        if (!zEszJ2B0a) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    public static boolean oZ7qYn(KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    public static boolean zDWsfFRp(InputConnection inputConnection, Editable editable, int i10, int i11, boolean z10) {
        int iMax;
        int iMin;
        if (editable != null && inputConnection != null && i10 >= 0 && i11 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (dUI84(selectionStart, selectionEnd)) {
                return false;
            }
            if (z10) {
                iMax = MY3jR.eszJ2B0a(editable, selectionStart, Math.max(i10, 0));
                iMin = MY3jR.aXYSYCVY(editable, selectionEnd, Math.max(i11, 0));
                if (iMax == -1 || iMin == -1) {
                    return false;
                }
            } else {
                iMax = Math.max(selectionStart - i10, 0);
                iMin = Math.min(selectionEnd + i11, editable.length());
            }
            jprnsn9.N1vNRFSd[] n1vNRFSdArr = (jprnsn9.N1vNRFSd[]) editable.getSpans(iMax, iMin, jprnsn9.N1vNRFSd.class);
            if (n1vNRFSdArr != null && n1vNRFSdArr.length > 0) {
                for (jprnsn9.N1vNRFSd n1vNRFSd : n1vNRFSdArr) {
                    int spanStart = editable.getSpanStart(n1vNRFSd);
                    int spanEnd = editable.getSpanEnd(n1vNRFSd);
                    iMax = Math.min(spanStart, iMax);
                    iMin = Math.max(spanEnd, iMin);
                }
                int iMax2 = Math.max(iMax, 0);
                int iMin2 = Math.min(iMin, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(iMax2, iMin2);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    public int aXYSYCVY(CharSequence charSequence, int i10) {
        if (i10 < 0 || i10 >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            jprnsn9.N1vNRFSd[] n1vNRFSdArr = (jprnsn9.N1vNRFSd[]) spanned.getSpans(i10, i10 + 1, jprnsn9.N1vNRFSd.class);
            if (n1vNRFSdArr.length > 0) {
                return spanned.getSpanEnd(n1vNRFSdArr[0]);
            }
        }
        return ((C0596LNd998w) qLLw0g(charSequence, Math.max(0, i10 - 16), Math.min(charSequence.length(), i10 + 16), IntCompanionObject.MAX_VALUE, true, new C0596LNd998w(i10))).eLbhX59K;
    }

    public int eLbhX59K(CharSequence charSequence, int i10) {
        if (i10 < 0 || i10 >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            jprnsn9.N1vNRFSd[] n1vNRFSdArr = (jprnsn9.N1vNRFSd[]) spanned.getSpans(i10, i10 + 1, jprnsn9.N1vNRFSd.class);
            if (n1vNRFSdArr.length > 0) {
                return spanned.getSpanStart(n1vNRFSdArr[0]);
            }
        }
        return ((C0596LNd998w) qLLw0g(charSequence, Math.max(0, i10 - 16), Math.min(charSequence.length(), i10 + 16), IntCompanionObject.MAX_VALUE, true, new C0596LNd998w(i10))).aXYSYCVY;
    }

    public final boolean osx7Pl0E(CharSequence charSequence, int i10, int i11, HicDZW hicDZW) {
        if (hicDZW.zDWsfFRp() == 0) {
            hicDZW.uTIfLNK0(this.eLbhX59K.eszJ2B0a(charSequence, i10, i11, hicDZW.oZ7qYn()));
        }
        return hicDZW.zDWsfFRp() == 2;
    }

    public final Object qLLw0g(CharSequence charSequence, int i10, int i11, int i12, boolean z10, RFQ3AA8 rfq3aa8) {
        int iCharCount;
        XbU7b xbU7b = new XbU7b(this.aXYSYCVY.osx7Pl0E(), this.zDWsfFRp, this.ivfTYNl);
        int i13 = 0;
        boolean zEszJ2B0a = true;
        int iCodePointAt = Character.codePointAt(charSequence, i10);
        loop0: while (true) {
            iCharCount = i10;
            while (true) {
                if (i10 >= i11 || i13 >= i12 || !zEszJ2B0a) {
                    break loop0;
                }
                int iEszJ2B0a = xbU7b.eszJ2B0a(iCodePointAt);
                if (iEszJ2B0a == 1) {
                    iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                    if (iCharCount < i11) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                    i10 = iCharCount;
                } else if (iEszJ2B0a == 2) {
                    i10 += Character.charCount(iCodePointAt);
                    if (i10 < i11) {
                        iCodePointAt = Character.codePointAt(charSequence, i10);
                    }
                } else if (iEszJ2B0a != 3) {
                }
            }
            if (z10 || !osx7Pl0E(charSequence, iCharCount, i10, xbU7b.eLbhX59K())) {
                zEszJ2B0a = rfq3aa8.eszJ2B0a(charSequence, iCharCount, i10, xbU7b.eLbhX59K());
                i13++;
            }
        }
        if (xbU7b.ivfTYNl() && i13 < i12 && zEszJ2B0a && (z10 || !osx7Pl0E(charSequence, iCharCount, i10, xbU7b.aXYSYCVY()))) {
            rfq3aa8.eszJ2B0a(charSequence, iCharCount, i10, xbU7b.aXYSYCVY());
        }
        return rfq3aa8.getResult();
    }

    public final void rjljd6i(Set set) {
        if (set.isEmpty()) {
            return;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            int[] iArr = (int[]) it2.next();
            String str = new String(iArr, 0, iArr.length);
            qLLw0g(str, 0, str.length(), 1, true, new N1vNRFSd(str));
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004b A[Catch: all -> 0x002a, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:69:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0057 A[Catch: all -> 0x002a, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:69:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:72:? A[SYNTHETIC] */
    public CharSequence zPJpxWz(CharSequence charSequence, int i10, int i11, int i12, boolean z10) throws Throwable {
        Lx1jI lx1jI;
        CharSequence charSequence2;
        Throwable th2;
        int i13;
        int i14;
        jprnsn9.N1vNRFSd[] n1vNRFSdArr;
        int i15;
        int spanStart;
        boolean z11 = charSequence instanceof GU39Hcg;
        if (z11) {
            ((GU39Hcg) charSequence).eszJ2B0a();
        }
        if (z11) {
            lx1jI = new Lx1jI((Spannable) charSequence);
            if (lx1jI != null) {
                for (jprnsn9.N1vNRFSd n1vNRFSd : n1vNRFSdArr) {
                    spanStart = lx1jI.getSpanStart(n1vNRFSd);
                    int spanEnd = lx1jI.getSpanEnd(n1vNRFSd);
                    if (spanStart != i11) {
                        lx1jI.removeSpan(n1vNRFSd);
                    }
                    i10 = Math.min(spanStart, i10);
                    i11 = Math.max(spanEnd, i11);
                }
            }
            i13 = i10;
            i14 = i11;
            if (i13 == i14) {
                charSequence2 = charSequence;
                if (!z11) {
                    return charSequence2;
                }
                ((GU39Hcg) charSequence2).zDWsfFRp();
            } else {
                charSequence2 = charSequence;
                if (!z11) {
                    return charSequence2;
                }
                ((GU39Hcg) charSequence2).zDWsfFRp();
            }
            return charSequence2;
        }
        try {
            if (charSequence instanceof Spannable) {
                try {
                    lx1jI = new Lx1jI((Spannable) charSequence);
                } catch (Throwable th3) {
                    th = th3;
                    charSequence2 = charSequence;
                    th2 = th;
                    if (!z11) {
                        throw th2;
                    }
                    ((GU39Hcg) charSequence2).zDWsfFRp();
                    throw th2;
                }
            } else {
                lx1jI = (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i10 + (-1), i11 + 1, jprnsn9.N1vNRFSd.class) > i11) ? null : new Lx1jI(charSequence);
            }
            if (lx1jI != null && (n1vNRFSdArr = (jprnsn9.N1vNRFSd[]) lx1jI.getSpans(i10, i11, jprnsn9.N1vNRFSd.class)) != null && n1vNRFSdArr.length > 0) {
                while (i15 < r5) {
                    spanStart = lx1jI.getSpanStart(n1vNRFSd);
                    int spanEnd2 = lx1jI.getSpanEnd(n1vNRFSd);
                    if (spanStart != i11) {
                        lx1jI.removeSpan(n1vNRFSd);
                    }
                    i10 = Math.min(spanStart, i10);
                    i11 = Math.max(spanEnd2, i11);
                }
            }
            i13 = i10;
            i14 = i11;
            if (i13 == i14 && i13 < charSequence.length()) {
                if (i12 != Integer.MAX_VALUE && lx1jI != null) {
                    i12 -= ((jprnsn9.N1vNRFSd[]) lx1jI.getSpans(0, lx1jI.length(), jprnsn9.N1vNRFSd.class)).length;
                }
                charSequence2 = charSequence;
                try {
                    Lx1jI lx1jI2 = (Lx1jI) qLLw0g(charSequence2, i13, i14, i12, z10, new AAnYcst(lx1jI, this.eszJ2B0a));
                    if (lx1jI2 == null) {
                        if (z11) {
                        }
                        return charSequence2;
                    }
                    Spannable spannableAXYSYCVY = lx1jI2.aXYSYCVY();
                    if (z11) {
                        ((GU39Hcg) charSequence2).zDWsfFRp();
                    }
                    return spannableAXYSYCVY;
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    if (!z11) {
                        throw th2;
                    }
                    ((GU39Hcg) charSequence2).zDWsfFRp();
                    throw th2;
                }
            }
            charSequence2 = charSequence;
            if (!z11) {
                return charSequence2;
            }
            ((GU39Hcg) charSequence2).zDWsfFRp();
            return charSequence2;
        } catch (Throwable th5) {
            th2 = th5;
            charSequence2 = charSequence;
        }
        if (!z11) {
            throw th2;
        }
        ((GU39Hcg) charSequence2).zDWsfFRp();
        throw th2;
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class C0596LNd998w implements RFQ3AA8 {
        public int aXYSYCVY = -1;
        public int eLbhX59K = -1;
        public final int eszJ2B0a;

        public C0596LNd998w(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // androidx.emoji2.text.LNd998w.RFQ3AA8
        public boolean eszJ2B0a(CharSequence charSequence, int i10, int i11, HicDZW hicDZW) {
            int i12 = this.eszJ2B0a;
            if (i10 > i12 || i12 >= i11) {
                return i11 <= i12;
            }
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
            return false;
        }

        @Override // androidx.emoji2.text.LNd998w.RFQ3AA8
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public C0596LNd998w getResult() {
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class N1vNRFSd implements RFQ3AA8 {
        public final String eszJ2B0a;

        public N1vNRFSd(String str) {
            this.eszJ2B0a = str;
        }

        @Override // androidx.emoji2.text.LNd998w.RFQ3AA8
        public boolean eszJ2B0a(CharSequence charSequence, int i10, int i11, HicDZW hicDZW) {
            if (!TextUtils.equals(charSequence.subSequence(i10, i11), this.eszJ2B0a)) {
                return true;
            }
            hicDZW.q1ORKN(true);
            return false;
        }

        @Override // androidx.emoji2.text.LNd998w.RFQ3AA8
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public N1vNRFSd getResult() {
            return this;
        }
    }
}
