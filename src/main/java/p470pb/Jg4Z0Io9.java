package p470pb;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.parser.RFQ3AA8;
import p440ob.GU39Hcg;
import p440ob.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Jg4Z0Io9 implements GU39Hcg, RFQ3AA8 {
    public Integer aXYSYCVY;
    public Integer eLbhX59K;
    public Integer eszJ2B0a;
    public Integer zDWsfFRp;

    public Jg4Z0Io9(Integer num, Integer num2, Integer num3, Integer num4) {
        this.eszJ2B0a = num;
        this.aXYSYCVY = num2;
        this.eLbhX59K = num3;
        this.zDWsfFRp = num4;
    }

    public final UvR31Td aXYSYCVY() {
        int iIntValue;
        UvR31Td uvR31Td = new UvR31Td(((Number) IMpOqqn.zDWsfFRp(uTIfLNK0(), "year")).intValue(), ((Number) IMpOqqn.zDWsfFRp(mTWLV(), "monthNumber")).intValue(), ((Number) IMpOqqn.zDWsfFRp(wtGiK9b(), "dayOfMonth")).intValue());
        Integer numZDWsfFRp = zDWsfFRp();
        if (numZDWsfFRp == null || (iIntValue = numZDWsfFRp.intValue()) == GU39Hcg.aXYSYCVY(uvR31Td.osx7Pl0E())) {
            return uvR31Td;
        }
        throw new p440ob.RFQ3AA8("Can not create a LocalDate from the given input: the day of week is " + GU39Hcg.eszJ2B0a(iIntValue) + " but the date is " + uvR31Td + ", which is a " + uvR31Td.osx7Pl0E());
    }

    @Override // p470pb.GU39Hcg
    public void c1pvtY(Integer num) {
        this.aXYSYCVY = num;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Jg4Z0Io9)) {
            return false;
        }
        Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) obj;
        return Intrinsics.areEqual(uTIfLNK0(), jg4Z0Io9.uTIfLNK0()) && Intrinsics.areEqual(mTWLV(), jg4Z0Io9.mTWLV()) && Intrinsics.areEqual(wtGiK9b(), jg4Z0Io9.wtGiK9b()) && Intrinsics.areEqual(zDWsfFRp(), jg4Z0Io9.zDWsfFRp());
    }

    @Override // kotlinx.datetime.internal.format.parser.RFQ3AA8
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public Jg4Z0Io9 copy() {
        return new Jg4Z0Io9(uTIfLNK0(), mTWLV(), wtGiK9b(), zDWsfFRp());
    }

    public int hashCode() {
        Integer numUTIfLNK0 = uTIfLNK0();
        int iHashCode = (numUTIfLNK0 != null ? numUTIfLNK0.hashCode() : 0) * 31;
        Integer numMTWLV = mTWLV();
        int iHashCode2 = iHashCode + ((numMTWLV != null ? numMTWLV.hashCode() : 0) * 31);
        Integer numWtGiK9b = wtGiK9b();
        int iHashCode3 = iHashCode2 + ((numWtGiK9b != null ? numWtGiK9b.hashCode() : 0) * 31);
        Integer numZDWsfFRp = zDWsfFRp();
        return iHashCode3 + ((numZDWsfFRp != null ? numZDWsfFRp.hashCode() : 0) * 31);
    }

    @Override // p470pb.GU39Hcg
    public Integer mTWLV() {
        return this.aXYSYCVY;
    }

    @Override // p470pb.GU39Hcg
    public void nyeBEo(Integer num) {
        this.eszJ2B0a = num;
    }

    @Override // p470pb.GU39Hcg
    public void rJCQt16(Integer num) {
        this.zDWsfFRp = num;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        Object objUTIfLNK0 = uTIfLNK0();
        if (objUTIfLNK0 == null) {
            objUTIfLNK0 = "??";
        }
        sb2.append(objUTIfLNK0);
        sb2.append('-');
        Object objMTWLV = mTWLV();
        if (objMTWLV == null) {
            objMTWLV = "??";
        }
        sb2.append(objMTWLV);
        sb2.append('-');
        Object objWtGiK9b = wtGiK9b();
        if (objWtGiK9b == null) {
            objWtGiK9b = "??";
        }
        sb2.append(objWtGiK9b);
        sb2.append(" (day of week is ");
        Integer numZDWsfFRp = zDWsfFRp();
        sb2.append(numZDWsfFRp != null ? numZDWsfFRp : "??");
        sb2.append(')');
        return sb2.toString();
    }

    @Override // p470pb.GU39Hcg
    public Integer uTIfLNK0() {
        return this.eszJ2B0a;
    }

    @Override // p470pb.GU39Hcg
    public void uYRSwDm(Integer num) {
        this.eLbhX59K = num;
    }

    @Override // p470pb.GU39Hcg
    public Integer wtGiK9b() {
        return this.eLbhX59K;
    }

    @Override // p470pb.GU39Hcg
    public Integer zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public /* synthetic */ Jg4Z0Io9(Integer num, Integer num2, Integer num3, Integer num4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : num3, (i10 & 8) != 0 ? null : num4);
    }
}
