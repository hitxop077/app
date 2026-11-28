package p470pb;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.parser.RFQ3AA8;
import ku.XbU7b;
import p440ob.CadWAic;
import p440ob.IGmZk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LksRT6 implements QLaNltKD, RFQ3AA8 {
    public Integer aXYSYCVY;
    public Integer eLbhX59K;
    public Boolean eszJ2B0a;
    public Integer zDWsfFRp;

    public LksRT6(Boolean bool, Integer num, Integer num2, Integer num3) {
        this.eszJ2B0a = bool;
        this.aXYSYCVY = num;
        this.eLbhX59K = num2;
        this.zDWsfFRp = num3;
    }

    @Override // kotlinx.datetime.internal.format.parser.RFQ3AA8
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public LksRT6 copy() {
        return new LksRT6(eszJ2B0a(), rtsRj(), oyaOvpOs(), q1ORKN());
    }

    @Override // p470pb.QLaNltKD
    public void bsO5Vo(Integer num) {
        this.zDWsfFRp = num;
    }

    public final IGmZk eLbhX59K() {
        int i10 = Intrinsics.areEqual(eszJ2B0a(), Boolean.TRUE) ? -1 : 1;
        Integer numRtsRj = rtsRj();
        Integer numValueOf = numRtsRj != null ? Integer.valueOf(numRtsRj.intValue() * i10) : null;
        Integer numOyaOvpOs = oyaOvpOs();
        Integer numValueOf2 = numOyaOvpOs != null ? Integer.valueOf(numOyaOvpOs.intValue() * i10) : null;
        Integer numQ1ORKN = q1ORKN();
        return CadWAic.eszJ2B0a(numValueOf, numValueOf2, numQ1ORKN != null ? Integer.valueOf(numQ1ORKN.intValue() * i10) : null);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LksRT6)) {
            return false;
        }
        LksRT6 lksRT6 = (LksRT6) obj;
        return Intrinsics.areEqual(eszJ2B0a(), lksRT6.eszJ2B0a()) && Intrinsics.areEqual(rtsRj(), lksRT6.rtsRj()) && Intrinsics.areEqual(oyaOvpOs(), lksRT6.oyaOvpOs()) && Intrinsics.areEqual(q1ORKN(), lksRT6.q1ORKN());
    }

    @Override // p470pb.QLaNltKD
    public Boolean eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        Boolean boolEszJ2B0a = eszJ2B0a();
        int iHashCode = boolEszJ2B0a != null ? boolEszJ2B0a.hashCode() : 0;
        Integer numRtsRj = rtsRj();
        int iHashCode2 = iHashCode + (numRtsRj != null ? numRtsRj.hashCode() : 0);
        Integer numOyaOvpOs = oyaOvpOs();
        int iHashCode3 = iHashCode2 + (numOyaOvpOs != null ? numOyaOvpOs.hashCode() : 0);
        Integer numQ1ORKN = q1ORKN();
        return iHashCode3 + (numQ1ORKN != null ? numQ1ORKN.hashCode() : 0);
    }

    @Override // p470pb.QLaNltKD
    public void ivfTYNl(Boolean bool) {
        this.eszJ2B0a = bool;
    }

    @Override // p470pb.QLaNltKD
    public void oZ7qYn(Integer num) {
        this.aXYSYCVY = num;
    }

    @Override // p470pb.QLaNltKD
    public void osx7Pl0E(Integer num) {
        this.eLbhX59K = num;
    }

    @Override // p470pb.QLaNltKD
    public Integer oyaOvpOs() {
        return this.eLbhX59K;
    }

    @Override // p470pb.QLaNltKD
    public Integer q1ORKN() {
        return this.zDWsfFRp;
    }

    @Override // p470pb.QLaNltKD
    public Integer rtsRj() {
        return this.aXYSYCVY;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        Boolean boolEszJ2B0a = eszJ2B0a();
        if (boolEszJ2B0a != null) {
            str = boolEszJ2B0a.booleanValue() ? Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER : XbU7b.ANY_NON_NULL_MARKER;
        } else {
            str = " ";
        }
        sb2.append(str);
        Object objRtsRj = rtsRj();
        if (objRtsRj == null) {
            objRtsRj = "??";
        }
        sb2.append(objRtsRj);
        sb2.append(':');
        Object objOyaOvpOs = oyaOvpOs();
        if (objOyaOvpOs == null) {
            objOyaOvpOs = "??";
        }
        sb2.append(objOyaOvpOs);
        sb2.append(':');
        Integer numQ1ORKN = q1ORKN();
        sb2.append(numQ1ORKN != null ? numQ1ORKN : "??");
        return sb2.toString();
    }

    public /* synthetic */ LksRT6(Boolean bool, Integer num, Integer num2, Integer num3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : num2, (i10 & 8) != 0 ? null : num3);
    }
}
