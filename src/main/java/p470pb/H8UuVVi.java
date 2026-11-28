package p470pb;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.datetime.internal.format.parser.RFQ3AA8;
import p440ob.PNhZ1c;
import p500qb.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class H8UuVVi implements QChIE25g, RFQ3AA8 {
    public Integer aXYSYCVY;
    public W7Cnq5 eLbhX59K;
    public Integer eszJ2B0a;
    public Integer ivfTYNl;
    public Integer osx7Pl0E;
    public Integer zDWsfFRp;

    public H8UuVVi(Integer num, Integer num2, W7Cnq5 w7Cnq5, Integer num3, Integer num4, Integer num5) {
        this.eszJ2B0a = num;
        this.aXYSYCVY = num2;
        this.eLbhX59K = w7Cnq5;
        this.zDWsfFRp = num3;
        this.ivfTYNl = num4;
        this.osx7Pl0E = num5;
    }

    @Override // p470pb.QChIE25g
    public Integer aXYSYCVY() {
        return this.osx7Pl0E;
    }

    @Override // p470pb.QChIE25g
    public void dUI84(Integer num) {
        this.ivfTYNl = num;
    }

    @Override // p470pb.QChIE25g
    public Integer eImdmIyv() {
        return this.zDWsfFRp;
    }

    @Override // p470pb.QChIE25g
    public Integer eLbhX59K() {
        return this.aXYSYCVY;
    }

    @Override // p470pb.QChIE25g
    public MY3jR eTQUrp() {
        return QChIE25g.MY3jR.eszJ2B0a(this);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof H8UuVVi)) {
            return false;
        }
        H8UuVVi h8UuVVi = (H8UuVVi) obj;
        return Intrinsics.areEqual(jAM6dcNA(), h8UuVVi.jAM6dcNA()) && Intrinsics.areEqual(eLbhX59K(), h8UuVVi.eLbhX59K()) && rjljd6i() == h8UuVVi.rjljd6i() && Intrinsics.areEqual(eImdmIyv(), h8UuVVi.eImdmIyv()) && Intrinsics.areEqual(n84TFkA9(), h8UuVVi.n84TFkA9()) && Intrinsics.areEqual(aXYSYCVY(), h8UuVVi.aXYSYCVY());
    }

    @Override // kotlinx.datetime.internal.format.parser.RFQ3AA8
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public H8UuVVi copy() {
        return new H8UuVVi(jAM6dcNA(), eLbhX59K(), rjljd6i(), eImdmIyv(), n84TFkA9(), aXYSYCVY());
    }

    public int hashCode() {
        Integer numJAM6dcNA = jAM6dcNA();
        int iIntValue = (numJAM6dcNA != null ? numJAM6dcNA.intValue() : 0) * 31;
        Integer numELbhX59K = eLbhX59K();
        int iIntValue2 = iIntValue + ((numELbhX59K != null ? numELbhX59K.intValue() : 0) * 31);
        W7Cnq5 w7Cnq5Rjljd6i = rjljd6i();
        int iHashCode = iIntValue2 + ((w7Cnq5Rjljd6i != null ? w7Cnq5Rjljd6i.hashCode() : 0) * 31);
        Integer numEImdmIyv = eImdmIyv();
        int iIntValue3 = iHashCode + ((numEImdmIyv != null ? numEImdmIyv.intValue() : 0) * 31);
        Integer numN84TFkA9 = n84TFkA9();
        int iIntValue4 = iIntValue3 + ((numN84TFkA9 != null ? numN84TFkA9.intValue() : 0) * 31);
        Integer numAXYSYCVY = aXYSYCVY();
        return iIntValue4 + (numAXYSYCVY != null ? numAXYSYCVY.intValue() : 0);
    }

    @Override // p470pb.QChIE25g
    public Integer jAM6dcNA() {
        return this.eszJ2B0a;
    }

    @Override // p470pb.QChIE25g
    public void jdF33N(Integer num) {
        this.eszJ2B0a = num;
    }

    @Override // p470pb.QChIE25g
    public void mK94T(Integer num) {
        this.zDWsfFRp = num;
    }

    @Override // p470pb.QChIE25g
    public Integer n84TFkA9() {
        return this.ivfTYNl;
    }

    @Override // p470pb.QChIE25g
    public void qLLw0g(Integer num) {
        this.osx7Pl0E = num;
    }

    @Override // p470pb.QChIE25g
    public W7Cnq5 rjljd6i() {
        return this.eLbhX59K;
    }

    @Override // p470pb.QChIE25g
    public void sMxPLer(MY3jR mY3jR) {
        QChIE25g.MY3jR.aXYSYCVY(this, mY3jR);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004f  */
    public String toString() {
        String strPadStart;
        StringBuilder sb2 = new StringBuilder();
        Object objJAM6dcNA = jAM6dcNA();
        if (objJAM6dcNA == null) {
            objJAM6dcNA = "??";
        }
        sb2.append(objJAM6dcNA);
        sb2.append(':');
        Object objEImdmIyv = eImdmIyv();
        if (objEImdmIyv == null) {
            objEImdmIyv = "??";
        }
        sb2.append(objEImdmIyv);
        sb2.append(':');
        Integer numN84TFkA9 = n84TFkA9();
        sb2.append(numN84TFkA9 != null ? numN84TFkA9 : "??");
        sb2.append('.');
        Integer numAXYSYCVY = aXYSYCVY();
        if (numAXYSYCVY != null) {
            String strValueOf = String.valueOf(numAXYSYCVY.intValue());
            strPadStart = StringsKt.padStart(strValueOf, 9 - strValueOf.length(), '0');
            if (strPadStart == null) {
                strPadStart = "???";
            }
        } else {
            strPadStart = "???";
        }
        sb2.append(strPadStart);
        return sb2.toString();
    }

    @Override // p470pb.QChIE25g
    public void yxejkub(W7Cnq5 w7Cnq5) {
        this.eLbhX59K = w7Cnq5;
    }

    public final PNhZ1c zDWsfFRp() {
        int iIntValue;
        int iIntValue2;
        Integer numJAM6dcNA = jAM6dcNA();
        if (numJAM6dcNA != null) {
            iIntValue = numJAM6dcNA.intValue();
            Integer numELbhX59K = eLbhX59K();
            if (numELbhX59K != null && ((iIntValue + 11) % 12) + 1 != (iIntValue2 = numELbhX59K.intValue())) {
                throw new IllegalArgumentException(("Inconsistent hour and hour-of-am-pm: hour is " + iIntValue + ", but hour-of-am-pm is " + iIntValue2).toString());
            }
            W7Cnq5 w7Cnq5Rjljd6i = rjljd6i();
            if (w7Cnq5Rjljd6i != null) {
                if ((w7Cnq5Rjljd6i == W7Cnq5.PM) != (iIntValue >= 12)) {
                    throw new IllegalArgumentException(("Inconsistent hour and the AM/PM marker: hour is " + iIntValue + ", but the AM/PM marker is " + w7Cnq5Rjljd6i).toString());
                }
            }
        } else {
            Integer numELbhX59K2 = eLbhX59K();
            Integer numValueOf = null;
            if (numELbhX59K2 != null) {
                int iIntValue3 = numELbhX59K2.intValue();
                W7Cnq5 w7Cnq5Rjljd6i2 = rjljd6i();
                if (w7Cnq5Rjljd6i2 != null) {
                    if (iIntValue3 == 12) {
                        iIntValue3 = 0;
                    }
                    numValueOf = Integer.valueOf(iIntValue3 + (w7Cnq5Rjljd6i2 != W7Cnq5.PM ? 0 : 12));
                }
            }
            if (numValueOf == null) {
                throw new p440ob.RFQ3AA8("Incomplete time: missing hour");
            }
            iIntValue = numValueOf.intValue();
        }
        int iIntValue4 = ((Number) IMpOqqn.zDWsfFRp(eImdmIyv(), "minute")).intValue();
        Integer numN84TFkA9 = n84TFkA9();
        int iIntValue5 = numN84TFkA9 != null ? numN84TFkA9.intValue() : 0;
        Integer numAXYSYCVY = aXYSYCVY();
        return new PNhZ1c(iIntValue, iIntValue4, iIntValue5, numAXYSYCVY != null ? numAXYSYCVY.intValue() : 0);
    }

    @Override // p470pb.QChIE25g
    public void zPJpxWz(Integer num) {
        this.aXYSYCVY = num;
    }

    public /* synthetic */ H8UuVVi(Integer num, Integer num2, W7Cnq5 w7Cnq5, Integer num3, Integer num4, Integer num5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : w7Cnq5, (i10 & 8) != 0 ? null : num3, (i10 & 16) != 0 ? null : num4, (i10 & 32) != 0 ? null : num5);
    }
}
