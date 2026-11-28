package sa7qfgf;

import com.paytm.sprint.sdk.debug.DataTraceBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.text.Typography;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AAnYcst {
    public JmXmcSi aXYSYCVY;
    public boolean eLbhX59K;
    public XbU7b eszJ2B0a;

    /* JADX INFO: renamed from: sa7qfgf.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C2232AAnYcst {
        public final RFQ3AA8 aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;

        public C2232AAnYcst(String str, RFQ3AA8 rfq3aa8, String str2) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = rfq3aa8;
            this.eLbhX59K = str2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class AXWzg4r {
        public String aXYSYCVY;
        public N1vNRFSd eszJ2B0a;
        public List eLbhX59K = null;
        public List zDWsfFRp = null;

        public AXWzg4r(N1vNRFSd n1vNRFSd, String str) {
            this.eszJ2B0a = null;
            this.aXYSYCVY = null;
            this.eszJ2B0a = n1vNRFSd == null ? N1vNRFSd.DESCENDANT : n1vNRFSd;
            this.aXYSYCVY = str;
        }

        public void aXYSYCVY(W7Cnq5 w7Cnq5) {
            if (this.zDWsfFRp == null) {
                this.zDWsfFRp = new ArrayList();
            }
            this.zDWsfFRp.add(w7Cnq5);
        }

        public void eszJ2B0a(String str, RFQ3AA8 rfq3aa8, String str2) {
            if (this.eLbhX59K == null) {
                this.eLbhX59K = new ArrayList();
            }
            this.eLbhX59K.add(new C2232AAnYcst(str, rfq3aa8, str2));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            N1vNRFSd n1vNRFSd = this.eszJ2B0a;
            if (n1vNRFSd == N1vNRFSd.CHILD) {
                sb2.append("> ");
            } else if (n1vNRFSd == N1vNRFSd.FOLLOWS) {
                sb2.append("+ ");
            }
            String str = this.aXYSYCVY;
            if (str == null) {
                str = ku.XbU7b.ANY_MARKER;
            }
            sb2.append(str);
            List<C2232AAnYcst> list = this.eLbhX59K;
            if (list != null) {
                for (C2232AAnYcst c2232AAnYcst : list) {
                    sb2.append('[');
                    sb2.append(c2232AAnYcst.eszJ2B0a);
                    int i10 = MY3jR.eszJ2B0a[c2232AAnYcst.aXYSYCVY.ordinal()];
                    if (i10 == 1) {
                        sb2.append('=');
                        sb2.append(c2232AAnYcst.eLbhX59K);
                    } else if (i10 == 2) {
                        sb2.append("~=");
                        sb2.append(c2232AAnYcst.eLbhX59K);
                    } else if (i10 == 3) {
                        sb2.append("|=");
                        sb2.append(c2232AAnYcst.eLbhX59K);
                    }
                    sb2.append(']');
                }
            }
            List<W7Cnq5> list2 = this.zDWsfFRp;
            if (list2 != null) {
                for (W7Cnq5 w7Cnq5 : list2) {
                    sb2.append(':');
                    sb2.append(w7Cnq5);
                }
            }
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Bv3FS implements W7Cnq5 {
        public String eszJ2B0a;

        public Bv3FS(String str) {
            this.eszJ2B0a = str;
        }

        @Override // sa7qfgf.AAnYcst.W7Cnq5
        public boolean eszJ2B0a(Gyx10a gyx10a, sa7qfgf.GU39Hcg.UjGBKKw ujGBKKw) {
            return false;
        }

        public String toString() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class GU39Hcg implements W7Cnq5 {
        public int aXYSYCVY;
        public boolean eLbhX59K;
        public int eszJ2B0a;
        public String ivfTYNl;
        public boolean zDWsfFRp;

        public GU39Hcg(int i10, int i11, boolean z10, boolean z11, String str) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = z10;
            this.zDWsfFRp = z11;
            this.ivfTYNl = str;
        }

        @Override // sa7qfgf.AAnYcst.W7Cnq5
        public boolean eszJ2B0a(Gyx10a gyx10a, sa7qfgf.GU39Hcg.UjGBKKw ujGBKKw) {
            int i10;
            int i11;
            String strUYRSwDm = (this.zDWsfFRp && this.ivfTYNl == null) ? ujGBKKw.uYRSwDm() : this.ivfTYNl;
            sa7qfgf.GU39Hcg.RNKsLmd rNKsLmd = ujGBKKw.aXYSYCVY;
            if (rNKsLmd != null) {
                Iterator it2 = rNKsLmd.getChildren().iterator();
                i10 = 0;
                i11 = 0;
                while (it2.hasNext()) {
                    sa7qfgf.GU39Hcg.UjGBKKw ujGBKKw2 = (sa7qfgf.GU39Hcg.UjGBKKw) ((sa7qfgf.GU39Hcg.UvR31Td) it2.next());
                    if (ujGBKKw2 == ujGBKKw) {
                        i10 = i11;
                    }
                    if (strUYRSwDm == null || ujGBKKw2.uYRSwDm().equals(strUYRSwDm)) {
                        i11++;
                    }
                }
            } else {
                i10 = 0;
                i11 = 1;
            }
            int i12 = this.eLbhX59K ? i10 + 1 : i11 - i10;
            int i13 = this.eszJ2B0a;
            if (i13 == 0) {
                return i12 == this.aXYSYCVY;
            }
            int i14 = this.aXYSYCVY;
            return (i12 - i14) % i13 == 0 && (Integer.signum(i12 - i14) == 0 || Integer.signum(i12 - this.aXYSYCVY) == Integer.signum(this.eszJ2B0a));
        }

        public String toString() {
            String str = this.eLbhX59K ? "" : "last-";
            return this.zDWsfFRp ? String.format("nth-%schild(%dn%+d of type <%s>)", str, Integer.valueOf(this.eszJ2B0a), Integer.valueOf(this.aXYSYCVY), this.ivfTYNl) : String.format("nth-%schild(%dn%+d)", str, Integer.valueOf(this.eszJ2B0a), Integer.valueOf(this.aXYSYCVY));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Gyx10a {
        public sa7qfgf.GU39Hcg.UjGBKKw eszJ2B0a;

        public String toString() {
            sa7qfgf.GU39Hcg.UjGBKKw ujGBKKw = this.eszJ2B0a;
            return ujGBKKw != null ? String.format("<%s id=\"%s\">", ujGBKKw.uYRSwDm(), this.eszJ2B0a.eLbhX59K) : "";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW implements W7Cnq5 {
        public HicDZW() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // sa7qfgf.AAnYcst.W7Cnq5
        public boolean eszJ2B0a(Gyx10a gyx10a, sa7qfgf.GU39Hcg.UjGBKKw ujGBKKw) {
            return !(ujGBKKw instanceof sa7qfgf.GU39Hcg.RNKsLmd) || ((sa7qfgf.GU39Hcg.RNKsLmd) ujGBKKw).getChildren().size() == 0;
        }

        public String toString() {
            return DataTraceBuffer.STATUS_EMPTY;
        }

        public /* synthetic */ HicDZW(MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum JQAVH {
        target,
        root,
        nth_child,
        nth_last_child,
        nth_of_type,
        nth_last_of_type,
        first_child,
        last_child,
        first_of_type,
        last_of_type,
        only_child,
        only_of_type,
        empty,
        not,
        lang,
        link,
        visited,
        hover,
        active,
        focus,
        enabled,
        disabled,
        checked,
        indeterminate,
        UNSUPPORTED;

        private static final Map<String, JQAVH> cache = new HashMap();

        static {
            for (JQAVH jqavh : values()) {
                if (jqavh != UNSUPPORTED) {
                    cache.put(jqavh.name().replace('_', '-'), jqavh);
                }
            }
        }

        public static JQAVH fromString(String str) {
            JQAVH jqavh = cache.get(str);
            return jqavh != null ? jqavh : UNSUPPORTED;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum JmXmcSi {
        Document,
        RenderOptions
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends sa7qfgf.Bv3FS.HicDZW {

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR {
            public int aXYSYCVY;
            public int eszJ2B0a;

            public MY3jR(int i10, int i11) {
                this.eszJ2B0a = i10;
                this.aXYSYCVY = i11;
            }
        }

        public LNd998w(String str) {
            super(str.replaceAll("(?s)/\\*.*?\\*/", ""));
        }

        public final void aNB31q(O5Z56VT6 o5z56vt6, AXWzg4r aXWzg4r) throws sa7qfgf.MY3jR {
            W7Cnq5 w7Cnq5;
            W7Cnq5 gU39Hcg;
            W7Cnq5 w7Cnq6;
            String strEgsKh = egsKh();
            if (strEgsKh == null) {
                throw new sa7qfgf.MY3jR("Invalid pseudo class");
            }
            JQAVH jqavhFromString = JQAVH.fromString(strEgsKh);
            MY3jR mY3jR = null;
            switch (MY3jR.aXYSYCVY[jqavhFromString.ordinal()]) {
                case 1:
                    W7Cnq5 gU39Hcg2 = new GU39Hcg(0, 1, true, false, null);
                    o5z56vt6.aXYSYCVY();
                    w7Cnq6 = gU39Hcg2;
                    w7Cnq5 = w7Cnq6;
                    aXWzg4r.aXYSYCVY(w7Cnq5);
                    return;
                case 2:
                    W7Cnq5 gU39Hcg3 = new GU39Hcg(0, 1, false, false, null);
                    o5z56vt6.aXYSYCVY();
                    w7Cnq5 = gU39Hcg3;
                    aXWzg4r.aXYSYCVY(w7Cnq5);
                    return;
                case 3:
                    W7Cnq5 vVpVRy = new VVpVRy(false, null);
                    o5z56vt6.aXYSYCVY();
                    w7Cnq5 = vVpVRy;
                    aXWzg4r.aXYSYCVY(w7Cnq5);
                    return;
                case 4:
                    gU39Hcg = new GU39Hcg(0, 1, true, true, aXWzg4r.aXYSYCVY);
                    o5z56vt6.aXYSYCVY();
                    w7Cnq5 = gU39Hcg;
                    aXWzg4r.aXYSYCVY(w7Cnq5);
                    return;
                case 5:
                    W7Cnq5 gU39Hcg4 = new GU39Hcg(0, 1, false, true, aXWzg4r.aXYSYCVY);
                    o5z56vt6.aXYSYCVY();
                    w7Cnq5 = gU39Hcg4;
                    aXWzg4r.aXYSYCVY(w7Cnq5);
                    return;
                case 6:
                    W7Cnq5 vVpVRy2 = new VVpVRy(true, aXWzg4r.aXYSYCVY);
                    o5z56vt6.aXYSYCVY();
                    w7Cnq5 = vVpVRy2;
                    aXWzg4r.aXYSYCVY(w7Cnq5);
                    return;
                case 7:
                    W7Cnq5 sFMiYa = new SFMiYa(mY3jR);
                    o5z56vt6.aXYSYCVY();
                    w7Cnq5 = sFMiYa;
                    aXWzg4r.aXYSYCVY(w7Cnq5);
                    return;
                case 8:
                    W7Cnq5 hicDZW = new HicDZW(mY3jR);
                    o5z56vt6.aXYSYCVY();
                    w7Cnq5 = hicDZW;
                    aXWzg4r.aXYSYCVY(w7Cnq5);
                    return;
                case 9:
                case 10:
                case 11:
                case 12:
                    boolean z10 = jqavhFromString == JQAVH.nth_child || jqavhFromString == JQAVH.nth_of_type;
                    boolean z11 = jqavhFromString == JQAVH.nth_of_type || jqavhFromString == JQAVH.nth_last_of_type;
                    MY3jR mY3jRJdF33N = jdF33N();
                    if (mY3jRJdF33N == null) {
                        throw new sa7qfgf.MY3jR("Invalid or missing parameter section for pseudo class: " + strEgsKh);
                    }
                    gU39Hcg = new GU39Hcg(mY3jRJdF33N.eszJ2B0a, mY3jRJdF33N.aXYSYCVY, z10, z11, aXWzg4r.aXYSYCVY);
                    o5z56vt6.aXYSYCVY();
                    w7Cnq5 = gU39Hcg;
                    aXWzg4r.aXYSYCVY(w7Cnq5);
                    return;
                case 13:
                    List listF4bPf = f4bPf();
                    if (listF4bPf == null) {
                        throw new sa7qfgf.MY3jR("Invalid or missing parameter section for pseudo class: " + strEgsKh);
                    }
                    Lx1jI lx1jI = new Lx1jI(listF4bPf);
                    o5z56vt6.aXYSYCVY = lx1jI.aXYSYCVY();
                    w7Cnq6 = lx1jI;
                    w7Cnq5 = w7Cnq6;
                    aXWzg4r.aXYSYCVY(w7Cnq5);
                    return;
                case 14:
                    W7Cnq5 u080f = new U080F(mY3jR);
                    o5z56vt6.aXYSYCVY();
                    w7Cnq5 = u080f;
                    aXWzg4r.aXYSYCVY(w7Cnq5);
                    return;
                case 15:
                    z3luKc();
                    W7Cnq5 bv3FS = new Bv3FS(strEgsKh);
                    o5z56vt6.aXYSYCVY();
                    w7Cnq5 = bv3FS;
                    aXWzg4r.aXYSYCVY(w7Cnq5);
                    return;
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                    W7Cnq5 bv3FS2 = new Bv3FS(strEgsKh);
                    o5z56vt6.aXYSYCVY();
                    w7Cnq5 = bv3FS2;
                    aXWzg4r.aXYSYCVY(w7Cnq5);
                    return;
                default:
                    throw new sa7qfgf.MY3jR("Unsupported pseudo class: " + strEgsKh);
            }
        }

        public String ceTXybVl() {
            char cCharAt;
            int iWtGiK9b;
            StringBuilder sb2 = new StringBuilder();
            while (!oZ7qYn() && (cCharAt = this.eszJ2B0a.charAt(this.aXYSYCVY)) != '\'' && cCharAt != '\"' && cCharAt != '(' && cCharAt != ')' && !qLLw0g(cCharAt) && !Character.isISOControl((int) cCharAt)) {
                this.aXYSYCVY++;
                if (cCharAt == '\\') {
                    if (!oZ7qYn()) {
                        String str = this.eszJ2B0a;
                        int i10 = this.aXYSYCVY;
                        this.aXYSYCVY = i10 + 1;
                        cCharAt = str.charAt(i10);
                        if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\f') {
                            int iWtGiK9b2 = wtGiK9b(cCharAt);
                            if (iWtGiK9b2 != -1) {
                                for (int i11 = 1; i11 <= 5 && !oZ7qYn() && (iWtGiK9b = wtGiK9b(this.eszJ2B0a.charAt(this.aXYSYCVY))) != -1; i11++) {
                                    this.aXYSYCVY++;
                                    iWtGiK9b2 = (iWtGiK9b2 * 16) + iWtGiK9b;
                                }
                                sb2.append((char) iWtGiK9b2);
                            }
                        }
                    }
                }
                sb2.append(cCharAt);
            }
            if (sb2.length() == 0) {
                return null;
            }
            return sb2.toString();
        }

        public String d3penA() {
            if (oZ7qYn()) {
                return null;
            }
            int i10 = this.aXYSYCVY;
            int iCharAt = this.eszJ2B0a.charAt(i10);
            int i11 = i10;
            while (iCharAt != -1 && iCharAt != 59 && iCharAt != 125 && iCharAt != 33 && !zPJpxWz(iCharAt)) {
                if (!qLLw0g(iCharAt)) {
                    i11 = this.aXYSYCVY + 1;
                }
                iCharAt = eszJ2B0a();
            }
            if (this.aXYSYCVY > i10) {
                return this.eszJ2B0a.substring(i10, i11);
            }
            this.aXYSYCVY = i10;
            return null;
        }

        public String egsKh() {
            int iFIz14cTt = fIz14cTt();
            int i10 = this.aXYSYCVY;
            if (iFIz14cTt == i10) {
                return null;
            }
            String strSubstring = this.eszJ2B0a.substring(i10, iFIz14cTt);
            this.aXYSYCVY = iFIz14cTt;
            return strSubstring;
        }

        public final List f4bPf() {
            List list;
            List list2;
            if (oZ7qYn()) {
                return null;
            }
            int i10 = this.aXYSYCVY;
            if (!osx7Pl0E('(')) {
                return null;
            }
            eTQUrp();
            List listMyMyVU = myMyVU();
            if (listMyMyVU == null) {
                this.aXYSYCVY = i10;
                return null;
            }
            if (!osx7Pl0E(')')) {
                this.aXYSYCVY = i10;
                return null;
            }
            Iterator it2 = listMyMyVU.iterator();
            while (it2.hasNext() && (list = ((O5Z56VT6) it2.next()).eszJ2B0a) != null) {
                Iterator it3 = list.iterator();
                while (it3.hasNext() && (list2 = ((AXWzg4r) it3.next()).zDWsfFRp) != null) {
                    Iterator it4 = list2.iterator();
                    while (it4.hasNext()) {
                        if (((W7Cnq5) it4.next()) instanceof Lx1jI) {
                            return null;
                        }
                    }
                }
            }
            return listMyMyVU;
        }

        public final int fIz14cTt() {
            int i10;
            if (oZ7qYn()) {
                return this.aXYSYCVY;
            }
            int i11 = this.aXYSYCVY;
            int iCharAt = this.eszJ2B0a.charAt(i11);
            if (iCharAt == 45) {
                iCharAt = eszJ2B0a();
            }
            if ((iCharAt < 65 || iCharAt > 90) && ((iCharAt < 97 || iCharAt > 122) && iCharAt != 95)) {
                i10 = i11;
            } else {
                int iEszJ2B0a = eszJ2B0a();
                while (true) {
                    if ((iEszJ2B0a < 65 || iEszJ2B0a > 90) && ((iEszJ2B0a < 97 || iEszJ2B0a > 122) && !((iEszJ2B0a >= 48 && iEszJ2B0a <= 57) || iEszJ2B0a == 45 || iEszJ2B0a == 95))) {
                        break;
                    }
                    iEszJ2B0a = eszJ2B0a();
                }
                i10 = this.aXYSYCVY;
            }
            this.aXYSYCVY = i11;
            return i10;
        }

        public String fk0tr() {
            int iWtGiK9b;
            if (oZ7qYn()) {
                return null;
            }
            char cCharAt = this.eszJ2B0a.charAt(this.aXYSYCVY);
            if (cCharAt != '\'' && cCharAt != '\"') {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            this.aXYSYCVY++;
            int iIntValue = q1ORKN().intValue();
            while (iIntValue != -1 && iIntValue != cCharAt) {
                if (iIntValue == 92) {
                    iIntValue = q1ORKN().intValue();
                    if (iIntValue != -1) {
                        if (iIntValue == 10 || iIntValue == 13 || iIntValue == 12) {
                            iIntValue = q1ORKN().intValue();
                        } else {
                            int iWtGiK9b2 = wtGiK9b(iIntValue);
                            if (iWtGiK9b2 != -1) {
                                for (int i10 = 1; i10 <= 5 && (iWtGiK9b = wtGiK9b((iIntValue = q1ORKN().intValue()))) != -1; i10++) {
                                    iWtGiK9b2 = (iWtGiK9b2 * 16) + iWtGiK9b;
                                }
                                sb2.append((char) iWtGiK9b2);
                            }
                        }
                    }
                }
                sb2.append((char) iIntValue);
                iIntValue = q1ORKN().intValue();
            }
            return sb2.toString();
        }

        public final String gA0EO() {
            if (oZ7qYn()) {
                return null;
            }
            String strRJCQt16 = rJCQt16();
            return strRJCQt16 != null ? strRJCQt16 : egsKh();
        }

        public final MY3jR jdF33N() {
            sa7qfgf.RFQ3AA8 rfq3aa8ELbhX59K;
            MY3jR mY3jR;
            if (oZ7qYn()) {
                return null;
            }
            int i10 = this.aXYSYCVY;
            if (!osx7Pl0E('(')) {
                return null;
            }
            eTQUrp();
            int i11 = 1;
            if (dUI84("odd")) {
                mY3jR = new MY3jR(2, 1);
            } else {
                if (dUI84("even")) {
                    mY3jR = new MY3jR(2, 0);
                } else {
                    int i12 = (!osx7Pl0E('+') && osx7Pl0E('-')) ? -1 : 1;
                    sa7qfgf.RFQ3AA8 rfq3aa8ELbhX59K2 = sa7qfgf.RFQ3AA8.eLbhX59K(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, false);
                    if (rfq3aa8ELbhX59K2 != null) {
                        this.aXYSYCVY = rfq3aa8ELbhX59K2.eszJ2B0a();
                    }
                    if (osx7Pl0E('n') || osx7Pl0E('N')) {
                        if (rfq3aa8ELbhX59K2 == null) {
                            rfq3aa8ELbhX59K2 = new sa7qfgf.RFQ3AA8(1L, this.aXYSYCVY);
                        }
                        eTQUrp();
                        boolean zOsx7Pl0E = osx7Pl0E('+');
                        if (!zOsx7Pl0E && (zOsx7Pl0E = osx7Pl0E('-'))) {
                            i11 = -1;
                        }
                        if (zOsx7Pl0E) {
                            eTQUrp();
                            rfq3aa8ELbhX59K = sa7qfgf.RFQ3AA8.eLbhX59K(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, false);
                            if (rfq3aa8ELbhX59K == null) {
                                this.aXYSYCVY = i10;
                                return null;
                            }
                            this.aXYSYCVY = rfq3aa8ELbhX59K.eszJ2B0a();
                            int i13 = i11;
                            i11 = i12;
                            i12 = i13;
                        } else {
                            int i14 = i11;
                            i11 = i12;
                            i12 = i14;
                            rfq3aa8ELbhX59K = null;
                        }
                    } else {
                        rfq3aa8ELbhX59K = rfq3aa8ELbhX59K2;
                        rfq3aa8ELbhX59K2 = null;
                    }
                    mY3jR = new MY3jR(rfq3aa8ELbhX59K2 == null ? 0 : i11 * rfq3aa8ELbhX59K2.zDWsfFRp(), rfq3aa8ELbhX59K != null ? i12 * rfq3aa8ELbhX59K.zDWsfFRp() : 0);
                }
            }
            eTQUrp();
            if (osx7Pl0E(')')) {
                return mY3jR;
            }
            this.aXYSYCVY = i10;
            return null;
        }

        public final List myMyVU() {
            MY3jR mY3jR = null;
            if (oZ7qYn()) {
                return null;
            }
            ArrayList arrayList = new ArrayList(1);
            O5Z56VT6 o5z56vt6 = new O5Z56VT6(mY3jR);
            while (!oZ7qYn() && sgXstV(o5z56vt6)) {
                if (mK94T()) {
                    arrayList.add(o5z56vt6);
                    o5z56vt6 = new O5Z56VT6(mY3jR);
                }
            }
            if (!o5z56vt6.osx7Pl0E()) {
                arrayList.add(o5z56vt6);
            }
            return arrayList;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002d  */
        public boolean sgXstV(O5Z56VT6 o5z56vt6) throws sa7qfgf.MY3jR {
            N1vNRFSd n1vNRFSd;
            AXWzg4r aXWzg4r;
            RFQ3AA8 rfq3aa8;
            String strGA0EO;
            if (oZ7qYn()) {
                return false;
            }
            int i10 = this.aXYSYCVY;
            if (o5z56vt6.osx7Pl0E()) {
                n1vNRFSd = null;
            } else if (osx7Pl0E(Typography.greater)) {
                n1vNRFSd = N1vNRFSd.CHILD;
                eTQUrp();
            } else if (osx7Pl0E('+')) {
                n1vNRFSd = N1vNRFSd.FOLLOWS;
                eTQUrp();
            } else {
                n1vNRFSd = null;
            }
            if (osx7Pl0E('*')) {
                aXWzg4r = new AXWzg4r(n1vNRFSd, null);
            } else {
                String strEgsKh = egsKh();
                if (strEgsKh != null) {
                    AXWzg4r aXWzg4r2 = new AXWzg4r(n1vNRFSd, strEgsKh);
                    o5z56vt6.eLbhX59K();
                    aXWzg4r = aXWzg4r2;
                } else {
                    aXWzg4r = null;
                }
            }
            while (!oZ7qYn()) {
                if (!osx7Pl0E('.')) {
                    if (!osx7Pl0E('#')) {
                        if (!osx7Pl0E('[')) {
                            if (!osx7Pl0E(':')) {
                                break;
                            }
                            if (aXWzg4r == null) {
                                aXWzg4r = new AXWzg4r(n1vNRFSd, null);
                            }
                            aNB31q(o5z56vt6, aXWzg4r);
                        } else {
                            if (aXWzg4r == null) {
                                aXWzg4r = new AXWzg4r(n1vNRFSd, null);
                            }
                            eTQUrp();
                            String strEgsKh2 = egsKh();
                            if (strEgsKh2 == null) {
                                throw new sa7qfgf.MY3jR("Invalid attribute simpleSelectors");
                            }
                            eTQUrp();
                            if (osx7Pl0E('=')) {
                                rfq3aa8 = RFQ3AA8.EQUALS;
                            } else if (dUI84("~=")) {
                                rfq3aa8 = RFQ3AA8.INCLUDES;
                            } else {
                                rfq3aa8 = dUI84("|=") ? RFQ3AA8.DASHMATCH : null;
                            }
                            if (rfq3aa8 != null) {
                                eTQUrp();
                                strGA0EO = gA0EO();
                                if (strGA0EO == null) {
                                    throw new sa7qfgf.MY3jR("Invalid attribute simpleSelectors");
                                }
                                eTQUrp();
                            } else {
                                strGA0EO = null;
                            }
                            if (!osx7Pl0E(']')) {
                                throw new sa7qfgf.MY3jR("Invalid attribute simpleSelectors");
                            }
                            if (rfq3aa8 == null) {
                                rfq3aa8 = RFQ3AA8.EXISTS;
                            }
                            aXWzg4r.eszJ2B0a(strEgsKh2, rfq3aa8, strGA0EO);
                            o5z56vt6.aXYSYCVY();
                        }
                    } else {
                        if (aXWzg4r == null) {
                            aXWzg4r = new AXWzg4r(n1vNRFSd, null);
                        }
                        String strEgsKh3 = egsKh();
                        if (strEgsKh3 == null) {
                            throw new sa7qfgf.MY3jR("Invalid \"#id\" simpleSelectors");
                        }
                        aXWzg4r.eszJ2B0a("id", RFQ3AA8.EQUALS, strEgsKh3);
                        o5z56vt6.zDWsfFRp();
                    }
                } else {
                    if (aXWzg4r == null) {
                        aXWzg4r = new AXWzg4r(n1vNRFSd, null);
                    }
                    String strEgsKh4 = egsKh();
                    if (strEgsKh4 == null) {
                        throw new sa7qfgf.MY3jR("Invalid \".class\" simpleSelectors");
                    }
                    aXWzg4r.eszJ2B0a(Item.KEY_CLASS, RFQ3AA8.EQUALS, strEgsKh4);
                    o5z56vt6.aXYSYCVY();
                }
            }
            if (aXWzg4r != null) {
                o5z56vt6.eszJ2B0a(aXWzg4r);
                return true;
            }
            this.aXYSYCVY = i10;
            return false;
        }

        public final int wtGiK9b(int i10) {
            if (i10 >= 48 && i10 <= 57) {
                return i10 - 48;
            }
            if (i10 >= 65 && i10 <= 70) {
                return i10 - 55;
            }
            if (i10 < 97 || i10 > 102) {
                return -1;
            }
            return i10 - 87;
        }

        public String ydGaB1bU() {
            if (oZ7qYn()) {
                return null;
            }
            int i10 = this.aXYSYCVY;
            if (!dUI84("url(")) {
                return null;
            }
            eTQUrp();
            String strFk0tr = fk0tr();
            if (strFk0tr == null) {
                strFk0tr = ceTXybVl();
            }
            if (strFk0tr == null) {
                this.aXYSYCVY = i10;
                return null;
            }
            eTQUrp();
            if (oZ7qYn() || dUI84(")")) {
                return strFk0tr;
            }
            this.aXYSYCVY = i10;
            return null;
        }

        public final List z3luKc() {
            if (oZ7qYn()) {
                return null;
            }
            int i10 = this.aXYSYCVY;
            if (!osx7Pl0E('(')) {
                return null;
            }
            eTQUrp();
            ArrayList arrayList = null;
            do {
                String strEgsKh = egsKh();
                if (strEgsKh == null) {
                    this.aXYSYCVY = i10;
                    return null;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(strEgsKh);
                eTQUrp();
            } while (mK94T());
            if (osx7Pl0E(')')) {
                return arrayList;
            }
            this.aXYSYCVY = i10;
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Lx1jI implements W7Cnq5 {
        public List eszJ2B0a;

        public Lx1jI(List list) {
            this.eszJ2B0a = list;
        }

        public int aXYSYCVY() {
            Iterator it2 = this.eszJ2B0a.iterator();
            int i10 = Integer.MIN_VALUE;
            while (it2.hasNext()) {
                int i11 = ((O5Z56VT6) it2.next()).aXYSYCVY;
                if (i11 > i10) {
                    i10 = i11;
                }
            }
            return i10;
        }

        @Override // sa7qfgf.AAnYcst.W7Cnq5
        public boolean eszJ2B0a(Gyx10a gyx10a, sa7qfgf.GU39Hcg.UjGBKKw ujGBKKw) {
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                if (AAnYcst.q1ORKN(gyx10a, (O5Z56VT6) it2.next(), ujGBKKw)) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return "not(" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[JQAVH.values().length];
            aXYSYCVY = iArr;
            try {
                iArr[JQAVH.first_child.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                aXYSYCVY[JQAVH.last_child.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                aXYSYCVY[JQAVH.only_child.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                aXYSYCVY[JQAVH.first_of_type.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                aXYSYCVY[JQAVH.last_of_type.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                aXYSYCVY[JQAVH.only_of_type.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                aXYSYCVY[JQAVH.root.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                aXYSYCVY[JQAVH.empty.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                aXYSYCVY[JQAVH.nth_child.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                aXYSYCVY[JQAVH.nth_last_child.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                aXYSYCVY[JQAVH.nth_of_type.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                aXYSYCVY[JQAVH.nth_last_of_type.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                aXYSYCVY[JQAVH.not.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                aXYSYCVY[JQAVH.target.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                aXYSYCVY[JQAVH.lang.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                aXYSYCVY[JQAVH.link.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                aXYSYCVY[JQAVH.visited.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                aXYSYCVY[JQAVH.hover.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                aXYSYCVY[JQAVH.active.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                aXYSYCVY[JQAVH.focus.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                aXYSYCVY[JQAVH.enabled.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                aXYSYCVY[JQAVH.disabled.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                aXYSYCVY[JQAVH.checked.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                aXYSYCVY[JQAVH.indeterminate.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            int[] iArr2 = new int[RFQ3AA8.values().length];
            eszJ2B0a = iArr2;
            try {
                iArr2[RFQ3AA8.EQUALS.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                eszJ2B0a[RFQ3AA8.INCLUDES.ordinal()] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                eszJ2B0a[RFQ3AA8.DASHMATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum N1vNRFSd {
        DESCENDANT,
        CHILD,
        FOLLOWS
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class NUIvmoc {
        public List eszJ2B0a = null;

        public void aXYSYCVY(NUIvmoc nUIvmoc) {
            if (nUIvmoc.eszJ2B0a == null) {
                return;
            }
            if (this.eszJ2B0a == null) {
                this.eszJ2B0a = new ArrayList(nUIvmoc.eszJ2B0a.size());
            }
            Iterator it2 = nUIvmoc.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                eszJ2B0a((VI3TfJlk) it2.next());
            }
        }

        public List eLbhX59K() {
            return this.eszJ2B0a;
        }

        public void eszJ2B0a(VI3TfJlk vI3TfJlk) {
            if (this.eszJ2B0a == null) {
                this.eszJ2B0a = new ArrayList();
            }
            for (int i10 = 0; i10 < this.eszJ2B0a.size(); i10++) {
                if (((VI3TfJlk) this.eszJ2B0a.get(i10)).eszJ2B0a.aXYSYCVY > vI3TfJlk.eszJ2B0a.aXYSYCVY) {
                    this.eszJ2B0a.add(i10, vI3TfJlk);
                    return;
                }
            }
            this.eszJ2B0a.add(vI3TfJlk);
        }

        public void ivfTYNl(JmXmcSi jmXmcSi) {
            List list = this.eszJ2B0a;
            if (list == null) {
                return;
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((VI3TfJlk) it2.next()).eLbhX59K == jmXmcSi) {
                    it2.remove();
                }
            }
        }

        public int osx7Pl0E() {
            List list = this.eszJ2B0a;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public String toString() {
            if (this.eszJ2B0a == null) {
                return "";
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                sb2.append(((VI3TfJlk) it2.next()).toString());
                sb2.append('\n');
            }
            return sb2.toString();
        }

        public boolean zDWsfFRp() {
            List list = this.eszJ2B0a;
            return list == null || list.isEmpty();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        EXISTS,
        EQUALS,
        INCLUDES,
        DASHMATCH
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SFMiYa implements W7Cnq5 {
        public SFMiYa() {
        }

        @Override // sa7qfgf.AAnYcst.W7Cnq5
        public boolean eszJ2B0a(Gyx10a gyx10a, sa7qfgf.GU39Hcg.UjGBKKw ujGBKKw) {
            return ujGBKKw.aXYSYCVY == null;
        }

        public String toString() {
            return "root";
        }

        public /* synthetic */ SFMiYa(MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class U080F implements W7Cnq5 {
        public U080F() {
        }

        @Override // sa7qfgf.AAnYcst.W7Cnq5
        public boolean eszJ2B0a(Gyx10a gyx10a, sa7qfgf.GU39Hcg.UjGBKKw ujGBKKw) {
            return gyx10a != null && ujGBKKw == gyx10a.eszJ2B0a;
        }

        public String toString() {
            return "target";
        }

        public /* synthetic */ U080F(MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class VI3TfJlk {
        public sa7qfgf.GU39Hcg.GMtmhHQ aXYSYCVY;
        public JmXmcSi eLbhX59K;
        public O5Z56VT6 eszJ2B0a;

        public VI3TfJlk(O5Z56VT6 o5z56vt6, sa7qfgf.GU39Hcg.GMtmhHQ gMtmhHQ, JmXmcSi jmXmcSi) {
            this.eszJ2B0a = o5z56vt6;
            this.aXYSYCVY = gMtmhHQ;
            this.eLbhX59K = jmXmcSi;
        }

        public String toString() {
            return String.valueOf(this.eszJ2B0a) + " {...} (src=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class VVpVRy implements W7Cnq5 {
        public String aXYSYCVY;
        public boolean eszJ2B0a;

        public VVpVRy(boolean z10, String str) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = str;
        }

        @Override // sa7qfgf.AAnYcst.W7Cnq5
        public boolean eszJ2B0a(Gyx10a gyx10a, sa7qfgf.GU39Hcg.UjGBKKw ujGBKKw) {
            int i10;
            String strUYRSwDm = (this.eszJ2B0a && this.aXYSYCVY == null) ? ujGBKKw.uYRSwDm() : this.aXYSYCVY;
            sa7qfgf.GU39Hcg.RNKsLmd rNKsLmd = ujGBKKw.aXYSYCVY;
            if (rNKsLmd != null) {
                Iterator it2 = rNKsLmd.getChildren().iterator();
                i10 = 0;
                while (it2.hasNext()) {
                    sa7qfgf.GU39Hcg.UjGBKKw ujGBKKw2 = (sa7qfgf.GU39Hcg.UjGBKKw) ((sa7qfgf.GU39Hcg.UvR31Td) it2.next());
                    if (strUYRSwDm == null || ujGBKKw2.uYRSwDm().equals(strUYRSwDm)) {
                        i10++;
                    }
                }
            } else {
                i10 = 1;
            }
            return i10 == 1;
        }

        public String toString() {
            return this.eszJ2B0a ? String.format("only-of-type <%s>", this.aXYSYCVY) : String.format("only-child", new Object[0]);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface W7Cnq5 {
        boolean eszJ2B0a(Gyx10a gyx10a, sa7qfgf.GU39Hcg.UjGBKKw ujGBKKw);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum XbU7b {
        all,
        aural,
        braille,
        embossed,
        handheld,
        print,
        projection,
        screen,
        speech,
        tty,
        tv
    }

    public AAnYcst(JmXmcSi jmXmcSi) {
        this(XbU7b.screen, jmXmcSi);
    }

    public static boolean aXYSYCVY(String str, XbU7b xbU7b) {
        LNd998w lNd998w = new LNd998w(str);
        lNd998w.eTQUrp();
        return eLbhX59K(oZ7qYn(lNd998w), xbU7b);
    }

    public static boolean eLbhX59K(List list, XbU7b xbU7b) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            XbU7b xbU7b2 = (XbU7b) it2.next();
            if (xbU7b2 == XbU7b.all || xbU7b2 == xbU7b) {
                return true;
            }
        }
        return false;
    }

    public static int eszJ2B0a(List list, int i10, sa7qfgf.GU39Hcg.UjGBKKw ujGBKKw) {
        int i11 = 0;
        if (i10 < 0) {
            return 0;
        }
        Object obj = list.get(i10);
        sa7qfgf.GU39Hcg.RNKsLmd rNKsLmd = ujGBKKw.aXYSYCVY;
        if (obj != rNKsLmd) {
            return -1;
        }
        Iterator it2 = rNKsLmd.getChildren().iterator();
        while (it2.hasNext()) {
            if (((sa7qfgf.GU39Hcg.UvR31Td) it2.next()) == ujGBKKw) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    public static void mTWLV(String str, Object... objArr) {
        String.format(str, objArr);
    }

    public static List oZ7qYn(LNd998w lNd998w) {
        String strSMxPLer;
        ArrayList arrayList = new ArrayList();
        while (!lNd998w.oZ7qYn() && (strSMxPLer = lNd998w.sMxPLer()) != null) {
            try {
                arrayList.add(XbU7b.valueOf(strSMxPLer));
            } catch (IllegalArgumentException unused) {
            }
            if (!lNd998w.mK94T()) {
                break;
            }
        }
        return arrayList;
    }

    public static List osx7Pl0E(String str) {
        LNd998w lNd998w = new LNd998w(str);
        ArrayList arrayList = null;
        while (!lNd998w.oZ7qYn()) {
            String strJAM6dcNA = lNd998w.jAM6dcNA();
            if (strJAM6dcNA != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(strJAM6dcNA);
                lNd998w.eTQUrp();
            }
        }
        return arrayList;
    }

    public static boolean q1ORKN(Gyx10a gyx10a, O5Z56VT6 o5z56vt6, sa7qfgf.GU39Hcg.UjGBKKw ujGBKKw) {
        ArrayList arrayList = new ArrayList();
        for (Object obj = ujGBKKw.aXYSYCVY; obj != null; obj = ((sa7qfgf.GU39Hcg.UvR31Td) obj).aXYSYCVY) {
            arrayList.add(0, obj);
        }
        int size = arrayList.size() - 1;
        return o5z56vt6.dUI84() == 1 ? uYRSwDm(gyx10a, o5z56vt6.ivfTYNl(0), arrayList, size, ujGBKKw) : qLLw0g(gyx10a, o5z56vt6, o5z56vt6.dUI84() - 1, arrayList, size, ujGBKKw);
    }

    public static boolean qLLw0g(Gyx10a gyx10a, O5Z56VT6 o5z56vt6, int i10, List list, int i11, sa7qfgf.GU39Hcg.UjGBKKw ujGBKKw) {
        AXWzg4r aXWzg4rIvfTYNl = o5z56vt6.ivfTYNl(i10);
        if (!uYRSwDm(gyx10a, aXWzg4rIvfTYNl, list, i11, ujGBKKw)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = aXWzg4rIvfTYNl.eszJ2B0a;
        if (n1vNRFSd == N1vNRFSd.DESCENDANT) {
            if (i10 == 0) {
                return true;
            }
            while (i11 >= 0) {
                if (uTIfLNK0(gyx10a, o5z56vt6, i10 - 1, list, i11)) {
                    return true;
                }
                i11--;
            }
            return false;
        }
        if (n1vNRFSd == N1vNRFSd.CHILD) {
            return uTIfLNK0(gyx10a, o5z56vt6, i10 - 1, list, i11);
        }
        int iEszJ2B0a = eszJ2B0a(list, i11, ujGBKKw);
        if (iEszJ2B0a <= 0) {
            return false;
        }
        return qLLw0g(gyx10a, o5z56vt6, i10 - 1, list, i11, (sa7qfgf.GU39Hcg.UjGBKKw) ujGBKKw.aXYSYCVY.getChildren().get(iEszJ2B0a - 1));
    }

    public static boolean uTIfLNK0(Gyx10a gyx10a, O5Z56VT6 o5z56vt6, int i10, List list, int i11) {
        AXWzg4r aXWzg4rIvfTYNl = o5z56vt6.ivfTYNl(i10);
        sa7qfgf.GU39Hcg.UjGBKKw ujGBKKw = (sa7qfgf.GU39Hcg.UjGBKKw) list.get(i11);
        if (!uYRSwDm(gyx10a, aXWzg4rIvfTYNl, list, i11, ujGBKKw)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = aXWzg4rIvfTYNl.eszJ2B0a;
        if (n1vNRFSd == N1vNRFSd.DESCENDANT) {
            if (i10 == 0) {
                return true;
            }
            while (i11 > 0) {
                i11--;
                if (uTIfLNK0(gyx10a, o5z56vt6, i10 - 1, list, i11)) {
                    return true;
                }
            }
            return false;
        }
        if (n1vNRFSd == N1vNRFSd.CHILD) {
            return uTIfLNK0(gyx10a, o5z56vt6, i10 - 1, list, i11 - 1);
        }
        int iEszJ2B0a = eszJ2B0a(list, i11, ujGBKKw);
        if (iEszJ2B0a <= 0) {
            return false;
        }
        return qLLw0g(gyx10a, o5z56vt6, i10 - 1, list, i11, (sa7qfgf.GU39Hcg.UjGBKKw) ujGBKKw.aXYSYCVY.getChildren().get(iEszJ2B0a - 1));
    }

    public static boolean uYRSwDm(Gyx10a gyx10a, AXWzg4r aXWzg4r, List list, int i10, sa7qfgf.GU39Hcg.UjGBKKw ujGBKKw) {
        List list2;
        String str = aXWzg4r.aXYSYCVY;
        if (str != null && !str.equals(ujGBKKw.uYRSwDm().toLowerCase(Locale.US))) {
            return false;
        }
        List<C2232AAnYcst> list3 = aXWzg4r.eLbhX59K;
        if (list3 != null) {
            for (C2232AAnYcst c2232AAnYcst : list3) {
                String str2 = c2232AAnYcst.eszJ2B0a;
                str2.getClass();
                if (str2.equals("id")) {
                    if (!c2232AAnYcst.eLbhX59K.equals(ujGBKKw.eLbhX59K)) {
                        return false;
                    }
                } else if (!str2.equals(Item.KEY_CLASS) || (list2 = ujGBKKw.dUI84) == null || !list2.contains(c2232AAnYcst.eLbhX59K)) {
                    return false;
                }
            }
        }
        List list4 = aXWzg4r.zDWsfFRp;
        if (list4 == null) {
            return true;
        }
        Iterator it2 = list4.iterator();
        while (it2.hasNext()) {
            if (!((W7Cnq5) it2.next()).eszJ2B0a(gyx10a, ujGBKKw)) {
                return false;
            }
        }
        return true;
    }

    public final sa7qfgf.GU39Hcg.GMtmhHQ dUI84(LNd998w lNd998w) throws sa7qfgf.MY3jR {
        sa7qfgf.GU39Hcg.GMtmhHQ gMtmhHQ = new sa7qfgf.GU39Hcg.GMtmhHQ();
        do {
            String strEgsKh = lNd998w.egsKh();
            lNd998w.eTQUrp();
            if (!lNd998w.osx7Pl0E(':')) {
                throw new sa7qfgf.MY3jR("Expected ':'");
            }
            lNd998w.eTQUrp();
            String strD3penA = lNd998w.d3penA();
            if (strD3penA == null) {
                throw new sa7qfgf.MY3jR("Expected property value");
            }
            lNd998w.eTQUrp();
            if (lNd998w.osx7Pl0E('!')) {
                lNd998w.eTQUrp();
                if (!lNd998w.dUI84("important")) {
                    throw new sa7qfgf.MY3jR("Malformed rule set: found unexpected '!'");
                }
                lNd998w.eTQUrp();
            }
            lNd998w.osx7Pl0E(';');
            sa7qfgf.Bv3FS.sxIF4R1(gMtmhHQ, strEgsKh, strD3penA);
            lNd998w.eTQUrp();
            if (lNd998w.oZ7qYn()) {
                break;
            }
        } while (!lNd998w.osx7Pl0E('}'));
        return gMtmhHQ;
    }

    public final void ivfTYNl(NUIvmoc nUIvmoc, LNd998w lNd998w) throws sa7qfgf.MY3jR {
        String strEgsKh = lNd998w.egsKh();
        lNd998w.eTQUrp();
        if (strEgsKh == null) {
            throw new sa7qfgf.MY3jR("Invalid '@' rule");
        }
        if (!this.eLbhX59K && strEgsKh.equals("media")) {
            List listOZ7qYn = oZ7qYn(lNd998w);
            if (!lNd998w.osx7Pl0E('{')) {
                throw new sa7qfgf.MY3jR("Invalid @media rule: missing rule set");
            }
            lNd998w.eTQUrp();
            if (eLbhX59K(listOZ7qYn, this.eszJ2B0a)) {
                this.eLbhX59K = true;
                nUIvmoc.aXYSYCVY(zPJpxWz(lNd998w));
                this.eLbhX59K = false;
            } else {
                zPJpxWz(lNd998w);
            }
            if (!lNd998w.oZ7qYn() && !lNd998w.osx7Pl0E('}')) {
                throw new sa7qfgf.MY3jR("Invalid @media rule: expected '}' at end of rule set");
            }
        } else if (this.eLbhX59K || !strEgsKh.equals("import")) {
            mTWLV("Ignoring @%s rule", strEgsKh);
            yxejkub(lNd998w);
        } else {
            String strYdGaB1bU = lNd998w.ydGaB1bU();
            if (strYdGaB1bU == null) {
                strYdGaB1bU = lNd998w.fk0tr();
            }
            if (strYdGaB1bU == null) {
                throw new sa7qfgf.MY3jR("Invalid @import rule: expected string or url()");
            }
            lNd998w.eTQUrp();
            oZ7qYn(lNd998w);
            if (!lNd998w.oZ7qYn() && !lNd998w.osx7Pl0E(';')) {
                throw new sa7qfgf.MY3jR("Invalid @media rule: expected '}' at end of rule set");
            }
            sa7qfgf.GU39Hcg.qLLw0g();
        }
        lNd998w.eTQUrp();
    }

    public final boolean rjljd6i(NUIvmoc nUIvmoc, LNd998w lNd998w) throws sa7qfgf.MY3jR {
        List listMyMyVU = lNd998w.myMyVU();
        if (listMyMyVU == null || listMyMyVU.isEmpty()) {
            return false;
        }
        if (!lNd998w.osx7Pl0E('{')) {
            throw new sa7qfgf.MY3jR("Malformed rule block: expected '{'");
        }
        lNd998w.eTQUrp();
        sa7qfgf.GU39Hcg.GMtmhHQ gMtmhHQDUI84 = dUI84(lNd998w);
        lNd998w.eTQUrp();
        Iterator it2 = listMyMyVU.iterator();
        while (it2.hasNext()) {
            nUIvmoc.eszJ2B0a(new VI3TfJlk((O5Z56VT6) it2.next(), gMtmhHQDUI84, this.aXYSYCVY));
        }
        return true;
    }

    public final void yxejkub(LNd998w lNd998w) {
        int i10 = 0;
        while (!lNd998w.oZ7qYn()) {
            int iIntValue = lNd998w.q1ORKN().intValue();
            if (iIntValue == 59 && i10 == 0) {
                return;
            }
            if (iIntValue == 123) {
                i10++;
            } else if (iIntValue == 125 && i10 > 0 && (i10 = i10 - 1) == 0) {
                return;
            }
        }
    }

    public NUIvmoc zDWsfFRp(String str) {
        LNd998w lNd998w = new LNd998w(str);
        lNd998w.eTQUrp();
        return zPJpxWz(lNd998w);
    }

    public final NUIvmoc zPJpxWz(LNd998w lNd998w) {
        NUIvmoc nUIvmoc = new NUIvmoc();
        while (!lNd998w.oZ7qYn()) {
            try {
                if (!lNd998w.dUI84("<!--") && !lNd998w.dUI84("-->")) {
                    if (!lNd998w.osx7Pl0E('@')) {
                        if (!rjljd6i(nUIvmoc, lNd998w)) {
                            break;
                        }
                    } else {
                        ivfTYNl(nUIvmoc, lNd998w);
                    }
                }
            } catch (sa7qfgf.MY3jR e10) {
                e10.getMessage();
            }
        }
        return nUIvmoc;
    }

    public AAnYcst(XbU7b xbU7b, JmXmcSi jmXmcSi) {
        this.eLbhX59K = false;
        this.eszJ2B0a = xbU7b;
        this.aXYSYCVY = jmXmcSi;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class O5Z56VT6 {
        public int aXYSYCVY;
        public List eszJ2B0a;

        public O5Z56VT6() {
            this.eszJ2B0a = null;
            this.aXYSYCVY = 0;
        }

        public void aXYSYCVY() {
            this.aXYSYCVY += 1000;
        }

        public int dUI84() {
            List list = this.eszJ2B0a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public void eLbhX59K() {
            this.aXYSYCVY++;
        }

        public void eszJ2B0a(AXWzg4r aXWzg4r) {
            if (this.eszJ2B0a == null) {
                this.eszJ2B0a = new ArrayList();
            }
            this.eszJ2B0a.add(aXWzg4r);
        }

        public AXWzg4r ivfTYNl(int i10) {
            return (AXWzg4r) this.eszJ2B0a.get(i10);
        }

        public boolean osx7Pl0E() {
            List list = this.eszJ2B0a;
            return list == null || list.isEmpty();
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                sb2.append((AXWzg4r) it2.next());
                sb2.append(' ');
            }
            sb2.append('[');
            sb2.append(this.aXYSYCVY);
            sb2.append(']');
            return sb2.toString();
        }

        public void zDWsfFRp() {
            this.aXYSYCVY += 1000000;
        }

        public /* synthetic */ O5Z56VT6(MY3jR mY3jR) {
            this();
        }
    }
}
