package bcbyb2;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Pair;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class BCEZ1ax extends GJMKnq {
    public final PmBelf dUI84;
    public final PmBelf ivfTYNl;
    public final PmBelf oZ7qYn;
    public final PmBelf osx7Pl0E;
    public final PmBelf rjljd6i;
    public final Map zDWsfFRp;
    public final PmBelf zPJpxWz;

    public BCEZ1ax(YTT5ppK yTT5ppK) {
        super(yTT5ppK);
        this.zDWsfFRp = new HashMap();
        JWMyM jWMyMOsx7Pl0E = osx7Pl0E();
        Objects.requireNonNull(jWMyMOsx7Pl0E);
        this.ivfTYNl = new PmBelf(jWMyMOsx7Pl0E, "last_delete_stale", 0L);
        JWMyM jWMyMOsx7Pl0E2 = osx7Pl0E();
        Objects.requireNonNull(jWMyMOsx7Pl0E2);
        this.osx7Pl0E = new PmBelf(jWMyMOsx7Pl0E2, "last_delete_stale_batch", 0L);
        JWMyM jWMyMOsx7Pl0E3 = osx7Pl0E();
        Objects.requireNonNull(jWMyMOsx7Pl0E3);
        this.dUI84 = new PmBelf(jWMyMOsx7Pl0E3, "backoff", 0L);
        JWMyM jWMyMOsx7Pl0E4 = osx7Pl0E();
        Objects.requireNonNull(jWMyMOsx7Pl0E4);
        this.oZ7qYn = new PmBelf(jWMyMOsx7Pl0E4, "last_upload", 0L);
        JWMyM jWMyMOsx7Pl0E5 = osx7Pl0E();
        Objects.requireNonNull(jWMyMOsx7Pl0E5);
        this.rjljd6i = new PmBelf(jWMyMOsx7Pl0E5, "last_upload_attempt", 0L);
        JWMyM jWMyMOsx7Pl0E6 = osx7Pl0E();
        Objects.requireNonNull(jWMyMOsx7Pl0E6);
        this.zPJpxWz = new PmBelf(jWMyMOsx7Pl0E6, "midnight_offset", 0L);
    }

    private final Pair sMxPLer(String str) {
        AEY8zQq aEY8zQq;
        AdvertisingIdClient.MY3jR mY3jREszJ2B0a;
        q1ORKN();
        long jEszJ2B0a = zzb().eszJ2B0a();
        AEY8zQq aEY8zQq2 = (AEY8zQq) this.zDWsfFRp.get(str);
        if (aEY8zQq2 != null && jEszJ2B0a < aEY8zQq2.eLbhX59K) {
            return new Pair(aEY8zQq2.eszJ2B0a, Boolean.valueOf(aEY8zQq2.aXYSYCVY));
        }
        AdvertisingIdClient.aXYSYCVY(true);
        long jWtGiK9b = eLbhX59K().wtGiK9b(str) + jEszJ2B0a;
        try {
            try {
                mY3jREszJ2B0a = AdvertisingIdClient.eszJ2B0a(zza());
            } catch (PackageManager.NameNotFoundException unused) {
                if (aEY8zQq2 != null && jEszJ2B0a < aEY8zQq2.eLbhX59K + eLbhX59K().eTQUrp(str, Qq2TyU2J.eLbhX59K)) {
                    return new Pair(aEY8zQq2.eszJ2B0a, Boolean.valueOf(aEY8zQq2.aXYSYCVY));
                }
                mY3jREszJ2B0a = null;
            }
            if (mY3jREszJ2B0a == null) {
                return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
            }
            String strEszJ2B0a = mY3jREszJ2B0a.eszJ2B0a();
            aEY8zQq = strEszJ2B0a != null ? new AEY8zQq(strEszJ2B0a, mY3jREszJ2B0a.aXYSYCVY(), jWtGiK9b) : new AEY8zQq("", mY3jREszJ2B0a.aXYSYCVY(), jWtGiK9b);
            this.zDWsfFRp.put(str, aEY8zQq);
            AdvertisingIdClient.aXYSYCVY(false);
            return new Pair(aEY8zQq.eszJ2B0a, Boolean.valueOf(aEY8zQq.aXYSYCVY));
        } catch (Exception e10) {
            dUI84().jdF33N().aXYSYCVY("Unable to get advertising id", e10);
            aEY8zQq = new AEY8zQq("", false, jWtGiK9b);
        }
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ LNd998w aXYSYCVY() {
        return super.aXYSYCVY();
    }

    @Override // bcbyb2.GJMKnq
    public final boolean bsO5Vo() {
        return false;
    }

    public final Pair c1pvtY(String str, MoZI6DVe moZI6DVe) {
        return moZI6DVe.eTQUrp() ? sMxPLer(str) : new Pair("", Boolean.FALSE);
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ O4dWSEah dUI84() {
        return super.dUI84();
    }

    public final String eImdmIyv(String str, boolean z10) {
        q1ORKN();
        String str2 = z10 ? (String) sMxPLer(str).first : "00000000-0000-0000-0000-000000000000";
        MessageDigest messageDigestHFmLjv = UmEcNy.hFmLjv();
        if (messageDigestHFmLjv == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestHFmLjv.digest(str2.getBytes())));
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ GU39Hcg eLbhX59K() {
        return super.eLbhX59K();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ Xz7dCg ivfTYNl() {
        return super.ivfTYNl();
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ EAJDrZif jAM6dcNA() {
        return super.jAM6dcNA();
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ BUkEd mTWLV() {
        return super.mTWLV();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ UmEcNy oZ7qYn() {
        return super.oZ7qYn();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ JWMyM osx7Pl0E() {
        return super.osx7Pl0E();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void q1ORKN() {
        super.q1ORKN();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ DbVfpSJ qLLw0g() {
        return super.qLLw0g();
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ BCEZ1ax rJCQt16() {
        return super.rJCQt16();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void rjljd6i() {
        super.rjljd6i();
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ A7mylo uTIfLNK0() {
        return super.uTIfLNK0();
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ ZM7caB uYRSwDm() {
        return super.uYRSwDm();
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ Bv3FS yxejkub() {
        return super.yxejkub();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ PGzD6265 zDWsfFRp() {
        return super.zDWsfFRp();
    }

    @Override // bcbyb2.KOcix7AQ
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
