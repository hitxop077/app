package p696wr;

import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.UByte;
import p211gr.AliKj1I;
import p211gr.Jg4Z0Io9;
import p211gr.SFMiYa;
import p637ur.AAnYcst;
import p637ur.RFQ3AA8;
import p667vr.LNd998w;
import p667vr.N1vNRFSd;
import wt.AXWzg4r;
import wt.HicDZW;
import wt.MY3jR;
import xt.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class RNKsLmd {
    public Set dUI84;
    public Set oZ7qYn;
    public Set q1ORKN;
    public Set qLLw0g;
    public Set rjljd6i;
    public Set zPJpxWz;
    public Set eszJ2B0a = new HashSet();
    public Set aXYSYCVY = new HashSet();
    public Set eLbhX59K = new HashSet();
    public Set zDWsfFRp = new HashSet();
    public Set ivfTYNl = new HashSet();
    public Set osx7Pl0E = new HashSet();

    public static byte[] hOK23P5(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr3[i10] = (byte) (bArr[i10] | bArr2[i10]);
        }
        return bArr3;
    }

    public static byte[] m7KrVcu(byte[] bArr, byte[] bArr2) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if ((bArr[i10] & UByte.MAX_VALUE) < (65535 & bArr2[i10])) {
                return bArr;
            }
        }
        return bArr2;
    }

    public static boolean oFBLnx7(AliKj1I aliKj1I, AliKj1I aliKj1I2) {
        if (aliKj1I2.size() < 1 || aliKj1I2.size() > aliKj1I.size()) {
            return false;
        }
        AAnYcst aAnYcstDUI84 = AAnYcst.dUI84(aliKj1I2.ceTXybVl(0));
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i10 >= aliKj1I.size()) {
                i10 = i11;
                break;
            }
            if (LNd998w.yxejkub(aAnYcstDUI84, AAnYcst.dUI84(aliKj1I.ceTXybVl(i10)))) {
                break;
            }
            i11 = i10;
            i10++;
        }
        if (aliKj1I2.size() > aliKj1I.size() - i10) {
            return false;
        }
        for (int i12 = 0; i12 < aliKj1I2.size(); i12++) {
            AAnYcst aAnYcstDUI85 = AAnYcst.dUI84(aliKj1I2.ceTXybVl(i12));
            AAnYcst aAnYcstDUI86 = AAnYcst.dUI84(aliKj1I.ceTXybVl(i10 + i12));
            if (aAnYcstDUI85.size() != aAnYcstDUI86.size() || !aAnYcstDUI85.ivfTYNl().ivfTYNl().mTWLV(aAnYcstDUI86.ivfTYNl().ivfTYNl())) {
                return false;
            }
            if (aAnYcstDUI85.size() == 1 && aAnYcstDUI85.ivfTYNl().ivfTYNl().mTWLV(N1vNRFSd.z3luKc)) {
                if (!aAnYcstDUI86.ivfTYNl().dUI84().toString().startsWith(aAnYcstDUI85.ivfTYNl().dUI84().toString())) {
                    return false;
                }
            } else if (!LNd998w.yxejkub(aAnYcstDUI85, aAnYcstDUI86)) {
                return false;
            }
        }
        return true;
    }

    public static int oyaOvpOs(byte[] bArr, byte[] bArr2) {
        if (MY3jR.eLbhX59K(bArr, bArr2)) {
            return 0;
        }
        return MY3jR.eLbhX59K(sVizei(bArr, bArr2), bArr) ? 1 : -1;
    }

    public static String sMxPLer(String str) {
        String strSubstring = str.substring(str.indexOf(58) + 1);
        if (strSubstring.indexOf("//") != -1) {
            strSubstring = strSubstring.substring(strSubstring.indexOf("//") + 2);
        }
        if (strSubstring.lastIndexOf(58) != -1) {
            strSubstring = strSubstring.substring(0, strSubstring.lastIndexOf(58));
        }
        String strSubstring2 = strSubstring.substring(strSubstring.indexOf(58) + 1);
        String strSubstring3 = strSubstring2.substring(strSubstring2.indexOf(64) + 1);
        return strSubstring3.indexOf(47) != -1 ? strSubstring3.substring(0, strSubstring3.indexOf(47)) : strSubstring3;
    }

    public static byte[] sVizei(byte[] bArr, byte[] bArr2) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if ((bArr[i10] & UByte.MAX_VALUE) > (65535 & bArr2[i10])) {
                return bArr;
            }
        }
        return bArr2;
    }

    public final boolean aNB31q(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        if (length != bArr2.length / 2) {
            return false;
        }
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr2, length, bArr3, 0, length);
        byte[] bArr4 = new byte[length];
        byte[] bArr5 = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            bArr4[i10] = (byte) (bArr2[i10] & bArr3[i10]);
            bArr5[i10] = (byte) (bArr[i10] & bArr3[i10]);
        }
        return MY3jR.eLbhX59K(bArr4, bArr5);
    }

    public final void aXYSYCVY(StringBuilder sb2, String str) {
        sb2.append(str);
        sb2.append(AXWzg4r.zDWsfFRp());
    }

    public final Set akPTh9t(Set set, String str) {
        if (set.isEmpty()) {
            if (str == null) {
                return set;
            }
            set.add(str);
            return set;
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            oqgjooY((String) it2.next(), str, hashSet);
        }
        return hashSet;
    }

    public final Set baBvqf(Set set, String str) {
        if (set.isEmpty()) {
            if (str == null) {
                return set;
            }
            set.add(str);
            return set;
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            zlPyDfl((String) it2.next(), str, hashSet);
        }
        return hashSet;
    }

    public final boolean bsO5Vo(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return ((obj instanceof byte[]) && (obj2 instanceof byte[])) ? MY3jR.eLbhX59K((byte[]) obj, (byte[]) obj2) : obj.equals(obj2);
    }

    public final String bzHsCEa(Set set) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            if (sb2.length() > 1) {
                sb2.append(",");
            }
            sb2.append(gOqrBax((byte[]) it2.next()));
        }
        sb2.append("]");
        return sb2.toString();
    }

    public final byte[][] c1pvtY(byte[] bArr, byte[] bArr2) {
        int length = bArr.length / 2;
        byte[] bArr3 = new byte[length];
        byte[] bArr4 = new byte[length];
        System.arraycopy(bArr, 0, bArr3, 0, length);
        System.arraycopy(bArr, length, bArr4, 0, length);
        byte[] bArr5 = new byte[length];
        byte[] bArr6 = new byte[length];
        System.arraycopy(bArr2, 0, bArr5, 0, length);
        System.arraycopy(bArr2, length, bArr6, 0, length);
        return new byte[][]{bArr3, bArr4, bArr5, bArr6};
    }

    public final void ceTXybVl(AfGFIA afGFIA, AfGFIA afGFIA2, Set set) {
        if (afGFIA.equals(afGFIA2)) {
            set.add(afGFIA);
        }
    }

    public void d3penA(RkdvoZ rkdvoZ) {
        f4bPf(new RkdvoZ[]{rkdvoZ});
    }

    public final void dUI84(Set set, String str) throws ZKBAd {
        if (set.isEmpty()) {
            return;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            if (n84TFkA9(str, (String) it2.next())) {
                throw new ZKBAd("Email address is from an excluded subtree.");
            }
        }
    }

    public final Set dhljW(byte[] bArr, byte[] bArr2) {
        HashSet hashSet = new HashSet();
        boolean zELbhX59K = MY3jR.eLbhX59K(bArr, bArr2);
        hashSet.add(bArr);
        if (zELbhX59K) {
            return hashSet;
        }
        hashSet.add(bArr2);
        return hashSet;
    }

    public final String eImdmIyv(H8UuVVi h8UuVVi) {
        return SFMiYa.fk0tr(h8UuVVi.dUI84()).getString();
    }

    public void eLbhX59K(H8UuVVi h8UuVVi) {
        int iQLLw0g = h8UuVVi.qLLw0g();
        if (iQLLw0g == 0) {
            rjljd6i(this.osx7Pl0E, AfGFIA.zDWsfFRp(h8UuVVi.dUI84()));
            return;
        }
        if (iQLLw0g == 1) {
            dUI84(this.eLbhX59K, eImdmIyv(h8UuVVi));
            return;
        }
        if (iQLLw0g == 2) {
            osx7Pl0E(this.aXYSYCVY, eImdmIyv(h8UuVVi));
            return;
        }
        if (iQLLw0g == 4) {
            ivfTYNl(RFQ3AA8.ivfTYNl(h8UuVVi.dUI84()));
        } else if (iQLLw0g == 6) {
            zPJpxWz(this.zDWsfFRp, eImdmIyv(h8UuVVi));
        } else {
            if (iQLLw0g != 7) {
                return;
            }
            oZ7qYn(this.ivfTYNl, Jg4Z0Io9.fk0tr(h8UuVVi.dUI84()).egsKh());
        }
    }

    public final Set eTQUrp(Set set, Set set2) {
        HashSet hashSet = new HashSet();
        Iterator it2 = set2.iterator();
        while (it2.hasNext()) {
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(((RkdvoZ) it2.next()).zDWsfFRp().dUI84().toASN1Primitive());
            if (set != null) {
                Iterator it3 = set.iterator();
                while (it3.hasNext()) {
                    AliKj1I aliKj1I = (AliKj1I) it3.next();
                    if (oFBLnx7(aliKj1IEgsKh, aliKj1I)) {
                        hashSet.add(aliKj1IEgsKh);
                    } else if (oFBLnx7(aliKj1I, aliKj1IEgsKh)) {
                        hashSet.add(aliKj1I);
                    }
                }
            } else if (aliKj1IEgsKh != null) {
                hashSet.add(aliKj1IEgsKh);
            }
        }
        return hashSet;
    }

    public final Set egsKh(Set set, Set set2) {
        HashSet hashSet = new HashSet();
        Iterator it2 = set2.iterator();
        while (it2.hasNext()) {
            AfGFIA afGFIAZDWsfFRp = AfGFIA.zDWsfFRp(((RkdvoZ) it2.next()).zDWsfFRp().dUI84());
            if (set != null) {
                Iterator it3 = set.iterator();
                while (it3.hasNext()) {
                    ceTXybVl(afGFIAZDWsfFRp, AfGFIA.zDWsfFRp(it3.next()), hashSet);
                }
            } else if (afGFIAZDWsfFRp != null) {
                hashSet.add(afGFIAZDWsfFRp);
            }
        }
        return hashSet;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RNKsLmd)) {
            return false;
        }
        RNKsLmd rNKsLmd = (RNKsLmd) obj;
        return rtsRj(rNKsLmd.eszJ2B0a, this.eszJ2B0a) && rtsRj(rNKsLmd.aXYSYCVY, this.aXYSYCVY) && rtsRj(rNKsLmd.eLbhX59K, this.eLbhX59K) && rtsRj(rNKsLmd.ivfTYNl, this.ivfTYNl) && rtsRj(rNKsLmd.zDWsfFRp, this.zDWsfFRp) && rtsRj(rNKsLmd.osx7Pl0E, this.osx7Pl0E) && rtsRj(rNKsLmd.dUI84, this.dUI84) && rtsRj(rNKsLmd.oZ7qYn, this.oZ7qYn) && rtsRj(rNKsLmd.rjljd6i, this.rjljd6i) && rtsRj(rNKsLmd.qLLw0g, this.qLLw0g) && rtsRj(rNKsLmd.zPJpxWz, this.zPJpxWz) && rtsRj(rNKsLmd.q1ORKN, this.q1ORKN);
    }

    public void eszJ2B0a(RkdvoZ rkdvoZ) {
        H8UuVVi h8UuVViZDWsfFRp = rkdvoZ.zDWsfFRp();
        int iQLLw0g = h8UuVViZDWsfFRp.qLLw0g();
        if (iQLLw0g == 0) {
            this.osx7Pl0E = pXVfQS(this.osx7Pl0E, AfGFIA.zDWsfFRp(h8UuVViZDWsfFRp.dUI84()));
            return;
        }
        if (iQLLw0g == 1) {
            this.eLbhX59K = akPTh9t(this.eLbhX59K, eImdmIyv(h8UuVViZDWsfFRp));
            return;
        }
        if (iQLLw0g == 2) {
            this.aXYSYCVY = wZvYQ(this.aXYSYCVY, eImdmIyv(h8UuVViZDWsfFRp));
            return;
        }
        if (iQLLw0g == 4) {
            this.eszJ2B0a = kOOHmYh(this.eszJ2B0a, (AliKj1I) h8UuVViZDWsfFRp.dUI84().toASN1Primitive());
            return;
        }
        if (iQLLw0g == 6) {
            this.zDWsfFRp = baBvqf(this.zDWsfFRp, eImdmIyv(h8UuVViZDWsfFRp));
        } else {
            if (iQLLw0g == 7) {
                this.ivfTYNl = htsFy(this.ivfTYNl, Jg4Z0Io9.fk0tr(h8UuVViZDWsfFRp.dUI84()).egsKh());
                return;
            }
            throw new IllegalStateException("Unknown tag encountered: " + h8UuVViZDWsfFRp.qLLw0g());
        }
    }

    public void f4bPf(RkdvoZ[] rkdvoZArr) {
        HashMap map = new HashMap();
        for (int i10 = 0; i10 != rkdvoZArr.length; i10++) {
            RkdvoZ rkdvoZ = rkdvoZArr[i10];
            Integer numIvfTYNl = HicDZW.ivfTYNl(rkdvoZ.zDWsfFRp().qLLw0g());
            if (map.get(numIvfTYNl) == null) {
                map.put(numIvfTYNl, new HashSet());
            }
            ((Set) map.get(numIvfTYNl)).add(rkdvoZ);
        }
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if (iIntValue == 0) {
                this.q1ORKN = egsKh(this.q1ORKN, (Set) entry.getValue());
            } else if (iIntValue == 1) {
                this.rjljd6i = wtGiK9b(this.rjljd6i, (Set) entry.getValue());
            } else if (iIntValue == 2) {
                this.oZ7qYn = nyeBEo(this.oZ7qYn, (Set) entry.getValue());
            } else if (iIntValue == 4) {
                this.dUI84 = eTQUrp(this.dUI84, (Set) entry.getValue());
            } else if (iIntValue == 6) {
                this.zPJpxWz = myMyVU(this.zPJpxWz, (Set) entry.getValue());
            } else {
                if (iIntValue != 7) {
                    throw new IllegalStateException("Unknown tag encountered: " + iIntValue);
                }
                this.qLLw0g = fk0tr(this.qLLw0g, (Set) entry.getValue());
            }
        }
    }

    public final boolean fIz14cTt(String str, String str2) {
        String strSMxPLer = sMxPLer(str);
        if (str2.startsWith(".")) {
            return gbFHS2(strSMxPLer, str2);
        }
        return strSMxPLer.equalsIgnoreCase(str2);
    }

    public final Set fk0tr(Set set, Set set2) {
        HashSet hashSet = new HashSet();
        Iterator it2 = set2.iterator();
        while (it2.hasNext()) {
            byte[] bArrEgsKh = Jg4Z0Io9.fk0tr(((RkdvoZ) it2.next()).zDWsfFRp().dUI84()).egsKh();
            if (set != null) {
                Iterator it3 = set.iterator();
                while (it3.hasNext()) {
                    hashSet.addAll(z3luKc((byte[]) it3.next(), bArrEgsKh));
                }
            } else if (bArrEgsKh != null) {
                hashSet.add(bArrEgsKh);
            }
        }
        return hashSet;
    }

    public void gA0EO(int i10) {
        if (i10 == 0) {
            this.q1ORKN = new HashSet();
            return;
        }
        if (i10 == 1) {
            this.rjljd6i = new HashSet();
            return;
        }
        if (i10 == 2) {
            this.oZ7qYn = new HashSet();
            return;
        }
        if (i10 == 4) {
            this.dUI84 = new HashSet();
            return;
        }
        if (i10 == 6) {
            this.zPJpxWz = new HashSet();
        } else {
            if (i10 == 7) {
                this.qLLw0g = new HashSet();
                return;
            }
            throw new IllegalStateException("Unknown tag encountered: " + i10);
        }
    }

    public final String gOqrBax(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < bArr.length / 2; i10++) {
            if (sb2.length() > 0) {
                sb2.append(".");
            }
            sb2.append(Integer.toString(bArr[i10] & UByte.MAX_VALUE));
        }
        sb2.append("/");
        boolean z10 = true;
        for (int length = bArr.length / 2; length < bArr.length; length++) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(".");
            }
            sb2.append(Integer.toString(bArr[length] & UByte.MAX_VALUE));
        }
        return sb2.toString();
    }

    public final boolean gbFHS2(String str, String str2) {
        if (str2.startsWith(".")) {
            str2 = str2.substring(1);
        }
        String[] strArrOsx7Pl0E = AXWzg4r.osx7Pl0E(str2, '.');
        String[] strArrOsx7Pl0E2 = AXWzg4r.osx7Pl0E(str, '.');
        if (strArrOsx7Pl0E2.length <= strArrOsx7Pl0E.length) {
            return false;
        }
        int length = strArrOsx7Pl0E2.length - strArrOsx7Pl0E.length;
        for (int i10 = -1; i10 < strArrOsx7Pl0E.length; i10++) {
            if (i10 == -1) {
                if (strArrOsx7Pl0E2[i10 + length].equals("")) {
                    return false;
                }
            } else if (!strArrOsx7Pl0E[i10].equalsIgnoreCase(strArrOsx7Pl0E2[i10 + length])) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return mK94T(this.eszJ2B0a) + mK94T(this.aXYSYCVY) + mK94T(this.eLbhX59K) + mK94T(this.ivfTYNl) + mK94T(this.zDWsfFRp) + mK94T(this.osx7Pl0E) + mK94T(this.dUI84) + mK94T(this.oZ7qYn) + mK94T(this.rjljd6i) + mK94T(this.qLLw0g) + mK94T(this.zPJpxWz) + mK94T(this.q1ORKN);
    }

    public final Set htsFy(Set set, byte[] bArr) {
        if (set.isEmpty()) {
            if (bArr == null) {
                return set;
            }
            set.add(bArr);
            return set;
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            hashSet.addAll(dhljW((byte[]) it2.next(), bArr));
        }
        return hashSet;
    }

    public void ivfTYNl(RFQ3AA8 rfq3aa8) {
        zDWsfFRp(this.eszJ2B0a, AliKj1I.egsKh(rfq3aa8));
    }

    public final void jAM6dcNA(Set set, String str) throws ZKBAd {
        if (set == null) {
            return;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            if (fIz14cTt(str, (String) it2.next())) {
                return;
            }
        }
        if (str.length() != 0 || set.size() != 0) {
            throw new ZKBAd("URI is not from a permitted subtree.");
        }
    }

    public final String jNLC3lHE(Set set) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            if (sb2.length() > 1) {
                sb2.append(",");
            }
            AfGFIA afGFIAZDWsfFRp = AfGFIA.zDWsfFRp(it2.next());
            sb2.append(afGFIAZDWsfFRp.ivfTYNl().d3penA());
            sb2.append(p497q7.SFMiYa.COLON);
            try {
                sb2.append(XbU7b.osx7Pl0E(afGFIAZDWsfFRp.dUI84().toASN1Primitive().getEncoded()));
            } catch (IOException e10) {
                sb2.append(e10.toString());
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public final void jdF33N(String str, String str2, Set set) {
        if (str.indexOf(64) != -1) {
            String strSubstring = str.substring(str.indexOf(64) + 1);
            if (str2.indexOf(64) != -1) {
                if (str.equalsIgnoreCase(str2)) {
                    set.add(str);
                    return;
                }
                return;
            } else if (str2.startsWith(".")) {
                if (gbFHS2(strSubstring, str2)) {
                    set.add(str);
                    return;
                }
                return;
            } else {
                if (strSubstring.equalsIgnoreCase(str2)) {
                    set.add(str);
                    return;
                }
                return;
            }
        }
        if (!str.startsWith(".")) {
            if (str2.indexOf(64) != -1) {
                if (str2.substring(str2.indexOf(64) + 1).equalsIgnoreCase(str)) {
                    set.add(str2);
                    return;
                }
                return;
            } else if (str2.startsWith(".")) {
                if (gbFHS2(str, str2)) {
                    set.add(str);
                    return;
                }
                return;
            } else {
                if (str.equalsIgnoreCase(str2)) {
                    set.add(str);
                    return;
                }
                return;
            }
        }
        if (str2.indexOf(64) != -1) {
            if (gbFHS2(str2.substring(str.indexOf(64) + 1), str)) {
                set.add(str2);
            }
        } else if (!str2.startsWith(".")) {
            if (gbFHS2(str2, str)) {
                set.add(str2);
            }
        } else if (gbFHS2(str, str2) || str.equalsIgnoreCase(str2)) {
            set.add(str);
        } else if (gbFHS2(str2, str)) {
            set.add(str2);
        }
    }

    public final Set kOOHmYh(Set set, AliKj1I aliKj1I) {
        if (set.isEmpty()) {
            if (aliKj1I == null) {
                return set;
            }
            set.add(aliKj1I);
            return set;
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(it2.next());
            if (oFBLnx7(aliKj1I, aliKj1IEgsKh)) {
                hashSet.add(aliKj1IEgsKh);
            } else {
                if (!oFBLnx7(aliKj1IEgsKh, aliKj1I)) {
                    hashSet.add(aliKj1IEgsKh);
                }
                hashSet.add(aliKj1I);
            }
        }
        return hashSet;
    }

    public final int mK94T(Collection collection) {
        int iZ3luKc = 0;
        if (collection == null) {
            return 0;
        }
        for (Object obj : collection) {
            iZ3luKc += obj instanceof byte[] ? MY3jR.z3luKc((byte[]) obj) : obj.hashCode();
        }
        return iZ3luKc;
    }

    public final void mTWLV(Set set, byte[] bArr) throws ZKBAd {
        if (set == null) {
            return;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            if (aNB31q(bArr, (byte[]) it2.next())) {
                return;
            }
        }
        if (bArr.length != 0 || set.size() != 0) {
            throw new ZKBAd("IP is not from a permitted subtree.");
        }
    }

    public final Set myMyVU(Set set, Set set2) {
        HashSet hashSet = new HashSet();
        Iterator it2 = set2.iterator();
        while (it2.hasNext()) {
            String strEImdmIyv = eImdmIyv(((RkdvoZ) it2.next()).zDWsfFRp());
            if (set != null) {
                Iterator it3 = set.iterator();
                while (it3.hasNext()) {
                    sgXstV((String) it3.next(), strEImdmIyv, hashSet);
                }
            } else if (strEImdmIyv != null) {
                hashSet.add(strEImdmIyv);
            }
        }
        return hashSet;
    }

    public final boolean n84TFkA9(String str, String str2) {
        String strSubstring = str.substring(str.indexOf(64) + 1);
        if (str2.indexOf(64) != -1) {
            if (str.equalsIgnoreCase(str2) || strSubstring.equalsIgnoreCase(str2.substring(1))) {
                return true;
            }
        } else if (str2.charAt(0) != '.') {
            if (strSubstring.equalsIgnoreCase(str2)) {
                return true;
            }
        } else if (gbFHS2(strSubstring, str2)) {
            return true;
        }
        return false;
    }

    public final Set nyeBEo(Set set, Set set2) {
        HashSet hashSet = new HashSet();
        Iterator it2 = set2.iterator();
        while (it2.hasNext()) {
            String strEImdmIyv = eImdmIyv(((RkdvoZ) it2.next()).zDWsfFRp());
            if (set != null) {
                Iterator it3 = set.iterator();
                while (it3.hasNext()) {
                    String str = (String) it3.next();
                    if (gbFHS2(str, strEImdmIyv)) {
                        hashSet.add(str);
                    } else if (gbFHS2(strEImdmIyv, str)) {
                        hashSet.add(strEImdmIyv);
                    }
                }
            } else if (strEImdmIyv != null) {
                hashSet.add(strEImdmIyv);
            }
        }
        return hashSet;
    }

    public final void oZ7qYn(Set set, byte[] bArr) throws ZKBAd {
        if (set.isEmpty()) {
            return;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            if (aNB31q(bArr, (byte[]) it2.next())) {
                throw new ZKBAd("IP is from an excluded subtree.");
            }
        }
    }

    public final void oqgjooY(String str, String str2, Set set) {
        if (str.indexOf(64) != -1) {
            String strSubstring = str.substring(str.indexOf(64) + 1);
            if (str2.indexOf(64) != -1) {
                boolean zEqualsIgnoreCase = str.equalsIgnoreCase(str2);
                set.add(str);
                if (zEqualsIgnoreCase) {
                    return;
                }
                set.add(str2);
                return;
            }
            if (str2.startsWith(".")) {
                if (gbFHS2(strSubstring, str2)) {
                    set.add(str2);
                    return;
                }
            } else if (strSubstring.equalsIgnoreCase(str2)) {
                set.add(str2);
                return;
            }
        } else {
            if (str.startsWith(".")) {
                if (str2.indexOf(64) != -1) {
                    boolean zGbFHS2 = gbFHS2(str2.substring(str.indexOf(64) + 1), str);
                    set.add(str);
                    if (zGbFHS2) {
                        return;
                    }
                    set.add(str2);
                    return;
                }
                if (!str2.startsWith(".")) {
                    boolean zGbFHS3 = gbFHS2(str2, str);
                    set.add(str);
                    if (zGbFHS3) {
                        return;
                    }
                    set.add(str2);
                    return;
                }
                if (gbFHS2(str, str2) || str.equalsIgnoreCase(str2)) {
                    set.add(str2);
                    return;
                }
                boolean zGbFHS4 = gbFHS2(str2, str);
                set.add(str);
                if (zGbFHS4) {
                    return;
                }
                set.add(str2);
                return;
            }
            if (str2.indexOf(64) != -1) {
                boolean zEqualsIgnoreCase2 = str2.substring(str.indexOf(64) + 1).equalsIgnoreCase(str);
                set.add(str);
                if (zEqualsIgnoreCase2) {
                    return;
                }
                set.add(str2);
                return;
            }
            if (!str2.startsWith(".")) {
                boolean zEqualsIgnoreCase3 = str.equalsIgnoreCase(str2);
                set.add(str);
                if (zEqualsIgnoreCase3) {
                    return;
                }
                set.add(str2);
                return;
            }
            if (gbFHS2(str, str2)) {
                set.add(str2);
                return;
            }
        }
        set.add(str);
        set.add(str2);
    }

    public final void osx7Pl0E(Set set, String str) throws ZKBAd {
        if (set.isEmpty()) {
            return;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            if (gbFHS2(str, str2) || str.equalsIgnoreCase(str2)) {
                throw new ZKBAd("DNS is from an excluded subtree.");
            }
        }
    }

    public final Set pXVfQS(Set set, AfGFIA afGFIA) {
        HashSet hashSet = set != null ? new HashSet(set) : new HashSet();
        hashSet.add(afGFIA);
        return hashSet;
    }

    public final void q1ORKN(Set set, AliKj1I aliKj1I) throws ZKBAd {
        if (set == null) {
            return;
        }
        if (set.isEmpty() && aliKj1I.size() == 0) {
            return;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            if (oFBLnx7(aliKj1I, (AliKj1I) it2.next())) {
                return;
            }
        }
        throw new ZKBAd("Subject distinguished name is not from a permitted subtree");
    }

    public void qLLw0g(H8UuVVi h8UuVVi) {
        int iQLLw0g = h8UuVVi.qLLw0g();
        if (iQLLw0g == 0) {
            rJCQt16(this.q1ORKN, AfGFIA.zDWsfFRp(h8UuVVi.dUI84()));
            return;
        }
        if (iQLLw0g == 1) {
            yxejkub(this.rjljd6i, eImdmIyv(h8UuVVi));
            return;
        }
        if (iQLLw0g == 2) {
            uYRSwDm(this.oZ7qYn, eImdmIyv(h8UuVVi));
            return;
        }
        if (iQLLw0g == 4) {
            uTIfLNK0(RFQ3AA8.ivfTYNl(h8UuVVi.dUI84()));
        } else if (iQLLw0g == 6) {
            jAM6dcNA(this.zPJpxWz, eImdmIyv(h8UuVVi));
        } else {
            if (iQLLw0g != 7) {
                return;
            }
            mTWLV(this.qLLw0g, Jg4Z0Io9.fk0tr(h8UuVVi.dUI84()).egsKh());
        }
    }

    public final void rJCQt16(Set set, AfGFIA afGFIA) throws ZKBAd {
        if (set == null) {
            return;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            if (yiLiUsMh(afGFIA, AfGFIA.zDWsfFRp(it2.next()))) {
                return;
            }
        }
        throw new ZKBAd("Subject OtherName is not from a permitted subtree.");
    }

    public final void rjljd6i(Set set, AfGFIA afGFIA) throws ZKBAd {
        if (set.isEmpty()) {
            return;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            if (yiLiUsMh(afGFIA, AfGFIA.zDWsfFRp(it2.next()))) {
                throw new ZKBAd("OtherName is from an excluded subtree.");
            }
        }
    }

    public final byte[][] rrOpSI(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        int length = bArr.length;
        byte[] bArr5 = new byte[length];
        byte[] bArr6 = new byte[length];
        byte[] bArr7 = new byte[length];
        byte[] bArr8 = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            bArr5[i10] = (byte) (bArr[i10] & bArr2[i10]);
            byte b10 = bArr[i10];
            byte b11 = bArr2[i10];
            bArr6[i10] = (byte) ((b10 & b11) | (~b11));
            bArr7[i10] = (byte) (bArr3[i10] & bArr4[i10]);
            byte b12 = bArr3[i10];
            byte b13 = bArr4[i10];
            bArr8[i10] = (byte) ((b12 & b13) | (~b13));
        }
        return new byte[][]{bArr5, bArr6, bArr7, bArr8};
    }

    public final boolean rtsRj(Collection collection, Collection collection2) {
        if (collection == collection2) {
            return true;
        }
        if (collection == null || collection2 == null || collection.size() != collection2.size()) {
            return false;
        }
        for (Object obj : collection) {
            Iterator it2 = collection2.iterator();
            while (it2.hasNext()) {
                if (bsO5Vo(obj, it2.next())) {
                }
            }
            return false;
        }
        return true;
    }

    public final void sgXstV(String str, String str2, Set set) {
        if (str.indexOf(64) != -1) {
            String strSubstring = str.substring(str.indexOf(64) + 1);
            if (str2.indexOf(64) != -1) {
                if (str.equalsIgnoreCase(str2)) {
                    set.add(str);
                    return;
                }
                return;
            } else if (str2.startsWith(".")) {
                if (gbFHS2(strSubstring, str2)) {
                    set.add(str);
                    return;
                }
                return;
            } else {
                if (strSubstring.equalsIgnoreCase(str2)) {
                    set.add(str);
                    return;
                }
                return;
            }
        }
        if (!str.startsWith(".")) {
            if (str2.indexOf(64) != -1) {
                if (str2.substring(str2.indexOf(64) + 1).equalsIgnoreCase(str)) {
                    set.add(str2);
                    return;
                }
                return;
            } else if (str2.startsWith(".")) {
                if (gbFHS2(str, str2)) {
                    set.add(str);
                    return;
                }
                return;
            } else {
                if (str.equalsIgnoreCase(str2)) {
                    set.add(str);
                    return;
                }
                return;
            }
        }
        if (str2.indexOf(64) != -1) {
            if (gbFHS2(str2.substring(str.indexOf(64) + 1), str)) {
                set.add(str2);
            }
        } else if (!str2.startsWith(".")) {
            if (gbFHS2(str2, str)) {
                set.add(str2);
            }
        } else if (gbFHS2(str, str2) || str.equalsIgnoreCase(str2)) {
            set.add(str);
        } else if (gbFHS2(str2, str)) {
            set.add(str2);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        aXYSYCVY(sb2, "permitted:");
        if (this.dUI84 != null) {
            aXYSYCVY(sb2, "DN:");
            aXYSYCVY(sb2, this.dUI84.toString());
        }
        if (this.oZ7qYn != null) {
            aXYSYCVY(sb2, "DNS:");
            aXYSYCVY(sb2, this.oZ7qYn.toString());
        }
        if (this.rjljd6i != null) {
            aXYSYCVY(sb2, "Email:");
            aXYSYCVY(sb2, this.rjljd6i.toString());
        }
        if (this.zPJpxWz != null) {
            aXYSYCVY(sb2, "URI:");
            aXYSYCVY(sb2, this.zPJpxWz.toString());
        }
        if (this.qLLw0g != null) {
            aXYSYCVY(sb2, "IP:");
            aXYSYCVY(sb2, bzHsCEa(this.qLLw0g));
        }
        if (this.q1ORKN != null) {
            aXYSYCVY(sb2, "OtherName:");
            aXYSYCVY(sb2, jNLC3lHE(this.q1ORKN));
        }
        aXYSYCVY(sb2, "excluded:");
        if (!this.eszJ2B0a.isEmpty()) {
            aXYSYCVY(sb2, "DN:");
            aXYSYCVY(sb2, this.eszJ2B0a.toString());
        }
        if (!this.aXYSYCVY.isEmpty()) {
            aXYSYCVY(sb2, "DNS:");
            aXYSYCVY(sb2, this.aXYSYCVY.toString());
        }
        if (!this.eLbhX59K.isEmpty()) {
            aXYSYCVY(sb2, "Email:");
            aXYSYCVY(sb2, this.eLbhX59K.toString());
        }
        if (!this.zDWsfFRp.isEmpty()) {
            aXYSYCVY(sb2, "URI:");
            aXYSYCVY(sb2, this.zDWsfFRp.toString());
        }
        if (!this.ivfTYNl.isEmpty()) {
            aXYSYCVY(sb2, "IP:");
            aXYSYCVY(sb2, bzHsCEa(this.ivfTYNl));
        }
        if (!this.osx7Pl0E.isEmpty()) {
            aXYSYCVY(sb2, "OtherName:");
            aXYSYCVY(sb2, jNLC3lHE(this.osx7Pl0E));
        }
        return sb2.toString();
    }

    public void uTIfLNK0(RFQ3AA8 rfq3aa8) {
        q1ORKN(this.dUI84, AliKj1I.egsKh(rfq3aa8.toASN1Primitive()));
    }

    public final void uYRSwDm(Set set, String str) throws ZKBAd {
        if (set == null) {
            return;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            if (gbFHS2(str, str2) || str.equalsIgnoreCase(str2)) {
                return;
            }
        }
        if (str.length() != 0 || set.size() != 0) {
            throw new ZKBAd("DNS is not from a permitted subtree.");
        }
    }

    public final Set wZvYQ(Set set, String str) {
        if (set.isEmpty()) {
            if (str == null) {
                return set;
            }
            set.add(str);
            return set;
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            if (!gbFHS2(str2, str)) {
                boolean zGbFHS2 = gbFHS2(str, str2);
                hashSet.add(str2);
                if (zGbFHS2) {
                }
            }
            hashSet.add(str);
        }
        return hashSet;
    }

    public final Set wtGiK9b(Set set, Set set2) {
        HashSet hashSet = new HashSet();
        Iterator it2 = set2.iterator();
        while (it2.hasNext()) {
            String strEImdmIyv = eImdmIyv(((RkdvoZ) it2.next()).zDWsfFRp());
            if (set != null) {
                Iterator it3 = set.iterator();
                while (it3.hasNext()) {
                    jdF33N(strEImdmIyv, (String) it3.next(), hashSet);
                }
            } else if (strEImdmIyv != null) {
                hashSet.add(strEImdmIyv);
            }
        }
        return hashSet;
    }

    public final byte[] ydGaB1bU(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        byte[] bArr3 = new byte[length * 2];
        System.arraycopy(bArr, 0, bArr3, 0, length);
        System.arraycopy(bArr2, 0, bArr3, length, length);
        return bArr3;
    }

    public final boolean yiLiUsMh(AfGFIA afGFIA, AfGFIA afGFIA2) {
        return afGFIA2.equals(afGFIA);
    }

    public final void yxejkub(Set set, String str) throws ZKBAd {
        if (set == null) {
            return;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            if (n84TFkA9(str, (String) it2.next())) {
                return;
            }
        }
        if (str.length() != 0 || set.size() != 0) {
            throw new ZKBAd("Subject email address is not from a permitted subtree.");
        }
    }

    public final Set z3luKc(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return Collections.EMPTY_SET;
        }
        byte[][] bArrC1pvtY = c1pvtY(bArr, bArr2);
        byte[] bArr3 = bArrC1pvtY[0];
        byte[] bArr4 = bArrC1pvtY[1];
        byte[] bArr5 = bArrC1pvtY[2];
        byte[] bArr6 = bArrC1pvtY[3];
        byte[][] bArrRrOpSI = rrOpSI(bArr3, bArr4, bArr5, bArr6);
        return oyaOvpOs(sVizei(bArrRrOpSI[0], bArrRrOpSI[2]), m7KrVcu(bArrRrOpSI[1], bArrRrOpSI[3])) == 1 ? Collections.EMPTY_SET : Collections.singleton(ydGaB1bU(hOK23P5(bArrRrOpSI[0], bArrRrOpSI[2]), hOK23P5(bArr4, bArr6)));
    }

    public final void zDWsfFRp(Set set, AliKj1I aliKj1I) throws ZKBAd {
        if (set.isEmpty()) {
            return;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            if (oFBLnx7(aliKj1I, (AliKj1I) it2.next())) {
                throw new ZKBAd("Subject distinguished name is from an excluded subtree");
            }
        }
    }

    public final void zPJpxWz(Set set, String str) throws ZKBAd {
        if (set.isEmpty()) {
            return;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            if (fIz14cTt(str, (String) it2.next())) {
                throw new ZKBAd("URI is from an excluded subtree.");
            }
        }
    }

    public final void zlPyDfl(String str, String str2, Set set) {
        if (str.indexOf(64) != -1) {
            String strSubstring = str.substring(str.indexOf(64) + 1);
            if (str2.indexOf(64) != -1) {
                boolean zEqualsIgnoreCase = str.equalsIgnoreCase(str2);
                set.add(str);
                if (zEqualsIgnoreCase) {
                    return;
                }
                set.add(str2);
                return;
            }
            if (str2.startsWith(".")) {
                if (gbFHS2(strSubstring, str2)) {
                    set.add(str2);
                    return;
                }
            } else if (strSubstring.equalsIgnoreCase(str2)) {
                set.add(str2);
                return;
            }
        } else {
            if (str.startsWith(".")) {
                if (str2.indexOf(64) != -1) {
                    boolean zGbFHS2 = gbFHS2(str2.substring(str.indexOf(64) + 1), str);
                    set.add(str);
                    if (zGbFHS2) {
                        return;
                    }
                    set.add(str2);
                    return;
                }
                if (!str2.startsWith(".")) {
                    boolean zGbFHS3 = gbFHS2(str2, str);
                    set.add(str);
                    if (zGbFHS3) {
                        return;
                    }
                    set.add(str2);
                    return;
                }
                if (gbFHS2(str, str2) || str.equalsIgnoreCase(str2)) {
                    set.add(str2);
                    return;
                }
                boolean zGbFHS4 = gbFHS2(str2, str);
                set.add(str);
                if (zGbFHS4) {
                    return;
                }
                set.add(str2);
                return;
            }
            if (str2.indexOf(64) != -1) {
                boolean zEqualsIgnoreCase2 = str2.substring(str.indexOf(64) + 1).equalsIgnoreCase(str);
                set.add(str);
                if (zEqualsIgnoreCase2) {
                    return;
                }
                set.add(str2);
                return;
            }
            if (!str2.startsWith(".")) {
                boolean zEqualsIgnoreCase3 = str.equalsIgnoreCase(str2);
                set.add(str);
                if (zEqualsIgnoreCase3) {
                    return;
                }
                set.add(str2);
                return;
            }
            if (gbFHS2(str, str2)) {
                set.add(str2);
                return;
            }
        }
        set.add(str);
        set.add(str2);
    }
}
