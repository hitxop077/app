package bcbyb2;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.Sl9a6Nc;
import java.util.HashMap;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class EAJDrZif extends W9gcuLk {
    public EAJDrZif(YTT5ppK yTT5ppK) {
        super(yTT5ppK);
    }

    private final String n84TFkA9(String str) {
        String strFIz14cTt = mTWLV().fIz14cTt(str);
        if (TextUtils.isEmpty(strFIz14cTt)) {
            return (String) Qq2TyU2J.jAM6dcNA.eszJ2B0a(null);
        }
        Uri uri = Uri.parse((String) Qq2TyU2J.jAM6dcNA.eszJ2B0a(null));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.authority(strFIz14cTt + "." + uri.getAuthority());
        return builderBuildUpon.build().toString();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ LNd998w aXYSYCVY() {
        return super.aXYSYCVY();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ O4dWSEah dUI84() {
        return super.dUI84();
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

    public final String oyaOvpOs(WNxFDvX wNxFDvX) {
        Uri.Builder builder = new Uri.Builder();
        String strRJCQt16 = wNxFDvX.rJCQt16();
        if (TextUtils.isEmpty(strRJCQt16)) {
            strRJCQt16 = wNxFDvX.zPJpxWz();
        }
        builder.scheme((String) Qq2TyU2J.osx7Pl0E.eszJ2B0a(null)).encodedAuthority((String) Qq2TyU2J.dUI84.eszJ2B0a(null)).path("config/app/" + strRJCQt16).appendQueryParameter(PayUtility.PLATFORM, "android").appendQueryParameter("gmp_version", "102001").appendQueryParameter("runtime_version", "0");
        return builder.build().toString();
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

    public final LY3N1znH rtsRj(String str) {
        WNxFDvX wNxFDvXO2Yc6s8;
        if (Sl9a6Nc.eszJ2B0a() && eLbhX59K().jAM6dcNA(Qq2TyU2J.cNOKsX)) {
            oZ7qYn();
            if (UmEcNy.gGesuy64(str)) {
                dUI84().ceTXybVl().eszJ2B0a("sgtm feature flag enabled.");
                WNxFDvX wNxFDvXO2Yc6s9 = yxejkub().o2Yc6s8(str);
                if (wNxFDvXO2Yc6s9 == null) {
                    return new LY3N1znH(n84TFkA9(str), HIlq5.GOOGLE_ANALYTICS);
                }
                String strUTIfLNK0 = wNxFDvXO2Yc6s9.uTIfLNK0();
                com.google.android.gms.internal.measurement.XyHtCm xyHtCmD3penA = mTWLV().d3penA(str);
                if (xyHtCmD3penA == null || (wNxFDvXO2Yc6s8 = yxejkub().o2Yc6s8(str)) == null || ((!xyHtCmD3penA.kOOHmYh() || xyHtCmD3penA.ydGaB1bU().zPJpxWz() != 100) && !oZ7qYn().nZaGFW(str, wNxFDvXO2Yc6s8.bsO5Vo()) && (TextUtils.isEmpty(strUTIfLNK0) || strUTIfLNK0.hashCode() % 100 >= xyHtCmD3penA.ydGaB1bU().zPJpxWz()))) {
                    return new LY3N1znH(n84TFkA9(str), HIlq5.GOOGLE_ANALYTICS);
                }
                LY3N1znH lY3N1znH = null;
                if (wNxFDvXO2Yc6s9.wtGiK9b()) {
                    dUI84().ceTXybVl().eszJ2B0a("sgtm upload enabled in manifest.");
                    com.google.android.gms.internal.measurement.XyHtCm xyHtCmD3penA2 = mTWLV().d3penA(wNxFDvXO2Yc6s9.q1ORKN());
                    if (xyHtCmD3penA2 != null && xyHtCmD3penA2.kOOHmYh()) {
                        String strZ3luKc = xyHtCmD3penA2.ydGaB1bU().z3luKc();
                        if (!TextUtils.isEmpty(strZ3luKc)) {
                            String strFk0tr = xyHtCmD3penA2.ydGaB1bU().fk0tr();
                            dUI84().ceTXybVl().eLbhX59K("sgtm configured with upload_url, server_info", strZ3luKc, TextUtils.isEmpty(strFk0tr) ? "Y" : "N");
                            if (TextUtils.isEmpty(strFk0tr)) {
                                lY3N1znH = new LY3N1znH(strZ3luKc, HIlq5.SGTM);
                            } else {
                                HashMap map = new HashMap();
                                map.put("x-sgtm-server-info", strFk0tr);
                                if (!TextUtils.isEmpty(wNxFDvXO2Yc6s9.bsO5Vo())) {
                                    map.put("x-gtm-server-preview", wNxFDvXO2Yc6s9.bsO5Vo());
                                }
                                lY3N1znH = new LY3N1znH(strZ3luKc, map, HIlq5.SGTM);
                            }
                        }
                    }
                }
                if (lY3N1znH != null) {
                    return lY3N1znH;
                }
            }
        }
        return new LY3N1znH(n84TFkA9(str), HIlq5.GOOGLE_ANALYTICS);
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
