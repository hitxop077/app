package p470pb;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.parser.RFQ3AA8;
import p500qb.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Lx1jI implements GU39Hcg, QChIE25g, QLaNltKD, RFQ3AA8 {
    public final H8UuVVi aXYSYCVY;
    public final LksRT6 eLbhX59K;
    public final Jg4Z0Io9 eszJ2B0a;
    public String zDWsfFRp;

    public Lx1jI(Jg4Z0Io9 date, H8UuVVi time, LksRT6 offset, String str) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(offset, "offset");
        this.eszJ2B0a = date;
        this.aXYSYCVY = time;
        this.eLbhX59K = offset;
        this.zDWsfFRp = str;
    }

    @Override // p470pb.QChIE25g
    public Integer aXYSYCVY() {
        return this.aXYSYCVY.aXYSYCVY();
    }

    @Override // p470pb.QLaNltKD
    public void bsO5Vo(Integer num) {
        this.eLbhX59K.bsO5Vo(num);
    }

    @Override // p470pb.GU39Hcg
    public void c1pvtY(Integer num) {
        this.eszJ2B0a.c1pvtY(num);
    }

    public final String ceTXybVl() {
        return this.zDWsfFRp;
    }

    public final void d3penA(String str) {
        this.zDWsfFRp = str;
    }

    @Override // p470pb.QChIE25g
    public void dUI84(Integer num) {
        this.aXYSYCVY.dUI84(num);
    }

    @Override // p470pb.QChIE25g
    public Integer eImdmIyv() {
        return this.aXYSYCVY.eImdmIyv();
    }

    @Override // p470pb.QChIE25g
    public Integer eLbhX59K() {
        return this.aXYSYCVY.eLbhX59K();
    }

    @Override // p470pb.QChIE25g
    public MY3jR eTQUrp() {
        return this.aXYSYCVY.eTQUrp();
    }

    public final H8UuVVi egsKh() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Lx1jI)) {
            return false;
        }
        Lx1jI lx1jI = (Lx1jI) obj;
        return Intrinsics.areEqual(lx1jI.eszJ2B0a, this.eszJ2B0a) && Intrinsics.areEqual(lx1jI.aXYSYCVY, this.aXYSYCVY) && Intrinsics.areEqual(lx1jI.eLbhX59K, this.eLbhX59K) && Intrinsics.areEqual(lx1jI.zDWsfFRp, this.zDWsfFRp);
    }

    @Override // p470pb.QLaNltKD
    public Boolean eszJ2B0a() {
        return this.eLbhX59K.eszJ2B0a();
    }

    public final Jg4Z0Io9 fk0tr() {
        return this.eszJ2B0a;
    }

    @Override // kotlinx.datetime.internal.format.parser.RFQ3AA8
    /* JADX INFO: renamed from: gA0EO, reason: merged with bridge method [inline-methods] */
    public Lx1jI copy() {
        return new Lx1jI(this.eszJ2B0a.copy(), this.aXYSYCVY.copy(), this.eLbhX59K.copy(), this.zDWsfFRp);
    }

    public int hashCode() {
        int iHashCode = (this.eszJ2B0a.hashCode() ^ this.aXYSYCVY.hashCode()) ^ this.eLbhX59K.hashCode();
        String str = this.zDWsfFRp;
        return iHashCode ^ (str != null ? str.hashCode() : 0);
    }

    @Override // p470pb.QLaNltKD
    public void ivfTYNl(Boolean bool) {
        this.eLbhX59K.ivfTYNl(bool);
    }

    @Override // p470pb.QChIE25g
    public Integer jAM6dcNA() {
        return this.aXYSYCVY.jAM6dcNA();
    }

    @Override // p470pb.QChIE25g
    public void jdF33N(Integer num) {
        this.aXYSYCVY.jdF33N(num);
    }

    @Override // p470pb.QChIE25g
    public void mK94T(Integer num) {
        this.aXYSYCVY.mK94T(num);
    }

    @Override // p470pb.GU39Hcg
    public Integer mTWLV() {
        return this.eszJ2B0a.mTWLV();
    }

    @Override // p470pb.QChIE25g
    public Integer n84TFkA9() {
        return this.aXYSYCVY.n84TFkA9();
    }

    @Override // p470pb.GU39Hcg
    public void nyeBEo(Integer num) {
        this.eszJ2B0a.nyeBEo(num);
    }

    @Override // p470pb.QLaNltKD
    public void oZ7qYn(Integer num) {
        this.eLbhX59K.oZ7qYn(num);
    }

    @Override // p470pb.QLaNltKD
    public void osx7Pl0E(Integer num) {
        this.eLbhX59K.osx7Pl0E(num);
    }

    @Override // p470pb.QLaNltKD
    public Integer oyaOvpOs() {
        return this.eLbhX59K.oyaOvpOs();
    }

    @Override // p470pb.QLaNltKD
    public Integer q1ORKN() {
        return this.eLbhX59K.q1ORKN();
    }

    @Override // p470pb.QChIE25g
    public void qLLw0g(Integer num) {
        this.aXYSYCVY.qLLw0g(num);
    }

    @Override // p470pb.GU39Hcg
    public void rJCQt16(Integer num) {
        this.eszJ2B0a.rJCQt16(num);
    }

    @Override // p470pb.QChIE25g
    public W7Cnq5 rjljd6i() {
        return this.aXYSYCVY.rjljd6i();
    }

    @Override // p470pb.QLaNltKD
    public Integer rtsRj() {
        return this.eLbhX59K.rtsRj();
    }

    @Override // p470pb.QChIE25g
    public void sMxPLer(MY3jR mY3jR) {
        this.aXYSYCVY.sMxPLer(mY3jR);
    }

    @Override // p470pb.GU39Hcg
    public Integer uTIfLNK0() {
        return this.eszJ2B0a.uTIfLNK0();
    }

    @Override // p470pb.GU39Hcg
    public void uYRSwDm(Integer num) {
        this.eszJ2B0a.uYRSwDm(num);
    }

    @Override // p470pb.GU39Hcg
    public Integer wtGiK9b() {
        return this.eszJ2B0a.wtGiK9b();
    }

    @Override // p470pb.QChIE25g
    public void yxejkub(W7Cnq5 w7Cnq5) {
        this.aXYSYCVY.yxejkub(w7Cnq5);
    }

    public final LksRT6 z3luKc() {
        return this.eLbhX59K;
    }

    @Override // p470pb.GU39Hcg
    public Integer zDWsfFRp() {
        return this.eszJ2B0a.zDWsfFRp();
    }

    @Override // p470pb.QChIE25g
    public void zPJpxWz(Integer num) {
        this.aXYSYCVY.zPJpxWz(num);
    }

    public /* synthetic */ Lx1jI(Jg4Z0Io9 jg4Z0Io9, H8UuVVi h8UuVVi, LksRT6 lksRT6, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new Jg4Z0Io9(null, null, null, null, 15, null) : jg4Z0Io9, (i10 & 2) != 0 ? new H8UuVVi(null, null, null, null, null, null, 63, null) : h8UuVVi, (i10 & 4) != 0 ? new LksRT6(null, null, null, null, 15, null) : lksRT6, (i10 & 8) != 0 ? null : str);
    }
}
