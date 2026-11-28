package bcbyb2;

import android.content.Context;
import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends LuF0Mbnr {
    public final Map aXYSYCVY;
    public final Map eLbhX59K;
    public long zDWsfFRp;

    public MY3jR(RwTuuqnz rwTuuqnz) {
        super(rwTuuqnz);
        this.eLbhX59K = new androidx.collection.MY3jR();
        this.aXYSYCVY = new androidx.collection.MY3jR();
    }

    public static /* synthetic */ void eTQUrp(MY3jR mY3jR, String str, long j10) {
        mY3jR.q1ORKN();
        f5zilcb.VVpVRy.dUI84(str);
        Integer num = (Integer) mY3jR.eLbhX59K.get(str);
        if (num == null) {
            mY3jR.dUI84().gA0EO().aXYSYCVY("Call to endAdUnitExposure for unknown ad unit id", str);
            return;
        }
        ZNtCTIY zNtCTIYETQUrp = mY3jR.rJCQt16().eTQUrp(false);
        int iIntValue = num.intValue() - 1;
        if (iIntValue != 0) {
            mY3jR.eLbhX59K.put(str, Integer.valueOf(iIntValue));
            return;
        }
        mY3jR.eLbhX59K.remove(str);
        Long l10 = (Long) mY3jR.aXYSYCVY.get(str);
        if (l10 == null) {
            mY3jR.dUI84().gA0EO().eszJ2B0a("First ad unit exposure time was never set");
        } else {
            long jLongValue = j10 - l10.longValue();
            mY3jR.aXYSYCVY.remove(str);
            mY3jR.eImdmIyv(str, jLongValue, zNtCTIYETQUrp);
        }
        if (mY3jR.eLbhX59K.isEmpty()) {
            long j11 = mY3jR.zDWsfFRp;
            if (j11 == 0) {
                mY3jR.dUI84().gA0EO().eszJ2B0a("First ad exposure time was never set");
            } else {
                mY3jR.n84TFkA9(j10 - j11, zNtCTIYETQUrp);
                mY3jR.zDWsfFRp = 0L;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void mK94T(long j10) {
        Iterator it2 = this.aXYSYCVY.keySet().iterator();
        while (it2.hasNext()) {
            this.aXYSYCVY.put((String) it2.next(), Long.valueOf(j10));
        }
        if (this.aXYSYCVY.isEmpty()) {
            return;
        }
        this.zDWsfFRp = j10;
    }

    public static /* synthetic */ void sMxPLer(MY3jR mY3jR, String str, long j10) {
        mY3jR.q1ORKN();
        f5zilcb.VVpVRy.dUI84(str);
        if (mY3jR.eLbhX59K.isEmpty()) {
            mY3jR.zDWsfFRp = j10;
        }
        Integer num = (Integer) mY3jR.eLbhX59K.get(str);
        if (num != null) {
            mY3jR.eLbhX59K.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (mY3jR.eLbhX59K.size() >= 100) {
            mY3jR.dUI84().d3penA().eszJ2B0a("Too many ads visible");
        } else {
            mY3jR.eLbhX59K.put(str, 1);
            mY3jR.aXYSYCVY.put(str, Long.valueOf(j10));
        }
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ LNd998w aXYSYCVY() {
        return super.aXYSYCVY();
    }

    public final void c1pvtY(String str, long j10) {
        if (str == null || str.length() == 0) {
            dUI84().gA0EO().eszJ2B0a("Ad unit id must be a non-empty string");
        } else {
            qLLw0g().nyeBEo(new AL02fFI(this, str, j10));
        }
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ O4dWSEah dUI84() {
        return super.dUI84();
    }

    public final void eImdmIyv(String str, long j10, ZNtCTIY zNtCTIY) {
        if (zNtCTIY == null) {
            dUI84().ceTXybVl().eszJ2B0a("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j10 < 1000) {
            dUI84().ceTXybVl().aXYSYCVY("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j10));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j10);
        UmEcNy.aNB31q(zNtCTIY, bundle, true);
        mTWLV().ixFdeR("am", "_xu", bundle);
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ GU39Hcg eLbhX59K() {
        return super.eLbhX59K();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ Xz7dCg ivfTYNl() {
        return super.ivfTYNl();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ Eu8HaRy jAM6dcNA() {
        return super.jAM6dcNA();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ QFe8e mTWLV() {
        return super.mTWLV();
    }

    public final void n84TFkA9(long j10, ZNtCTIY zNtCTIY) {
        if (zNtCTIY == null) {
            dUI84().ceTXybVl().eszJ2B0a("Not logging ad exposure. No active activity");
            return;
        }
        if (j10 < 1000) {
            dUI84().ceTXybVl().aXYSYCVY("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j10));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j10);
        UmEcNy.aNB31q(zNtCTIY, bundle, true);
        mTWLV().ixFdeR("am", "_xa", bundle);
    }

    public final void nyeBEo(String str, long j10) {
        if (str == null || str.length() == 0) {
            dUI84().gA0EO().eszJ2B0a("Ad unit id must be a non-empty string");
        } else {
            qLLw0g().nyeBEo(new RkdvoZ(this, str, j10));
        }
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ UmEcNy oZ7qYn() {
        return super.oZ7qYn();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ JWMyM osx7Pl0E() {
        return super.osx7Pl0E();
    }

    public final void oyaOvpOs(long j10) {
        ZNtCTIY zNtCTIYETQUrp = rJCQt16().eTQUrp(false);
        for (String str : this.aXYSYCVY.keySet()) {
            eImdmIyv(str, j10 - ((Long) this.aXYSYCVY.get(str)).longValue(), zNtCTIYETQUrp);
        }
        if (!this.aXYSYCVY.isEmpty()) {
            n84TFkA9(j10 - this.zDWsfFRp, zNtCTIYETQUrp);
        }
        mK94T(j10);
    }

    @Override // bcbyb2.LuF0Mbnr, bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void q1ORKN() {
        super.q1ORKN();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ DbVfpSJ qLLw0g() {
        return super.qLLw0g();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ LQxb1W8 rJCQt16() {
        return super.rJCQt16();
    }

    @Override // bcbyb2.LuF0Mbnr, bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void rjljd6i() {
        super.rjljd6i();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ IeaDhWyT rtsRj() {
        return super.rtsRj();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ MY3jR uTIfLNK0() {
        return super.uTIfLNK0();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ JYfojWs uYRSwDm() {
        return super.uYRSwDm();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ Acgsei yxejkub() {
        return super.yxejkub();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ PGzD6265 zDWsfFRp() {
        return super.zDWsfFRp();
    }

    @Override // bcbyb2.LuF0Mbnr, bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void zPJpxWz() {
        super.zPJpxWz();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ an89d.XbU7b zzb() {
        return super.zzb();
    }
}
