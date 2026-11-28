package net.one97.paytm.v2.features.cashbacklanding.model;

import Tp.N1vNRFSd;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.CampaignData;
import net.one97.paytm.common.entity.vipcashback.ScratchCard;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RFQ3AA8 {
    public static final MY3jR ceTXybVl = new MY3jR(null);
    public static final int d3penA = 8;
    public String aXYSYCVY;
    public CampaignData.TagViewLayoutModel bsO5Vo;
    public String c1pvtY;
    public String dUI84;
    public net.one97.paytm.v2.features.cashbacklanding.model.MY3jR eImdmIyv;
    public String eLbhX59K;
    public String eTQUrp;
    public boolean egsKh;
    public String eszJ2B0a;
    public String fk0tr;
    public String gA0EO;
    public boolean ivfTYNl;
    public String jAM6dcNA;
    public String jdF33N;
    public String mK94T;
    public String mTWLV;
    public String n84TFkA9;
    public String nyeBEo;
    public boolean oZ7qYn;
    public int osx7Pl0E;
    public ScratchCard oyaOvpOs;
    public String q1ORKN;
    public boolean qLLw0g;
    public String rJCQt16;
    public boolean rjljd6i;
    public String rtsRj;
    public CampaignData.TagItemLayoutModel sMxPLer;
    public String uTIfLNK0;
    public Long uYRSwDm;
    public String wtGiK9b;
    public String yxejkub;
    public boolean z3luKc;
    public String zDWsfFRp;
    public boolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ RFQ3AA8(String str, String str2, String str3, String str4, int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? 0 : i10, (i11 & 32) != 0 ? false : z10);
    }

    public final void aNB31q(boolean z10) {
        this.qLLw0g = z10;
    }

    public final String aXYSYCVY() {
        return this.c1pvtY;
    }

    public final void akPTh9t(String str) {
        this.jdF33N = str;
    }

    public final String bsO5Vo() {
        return this.jAM6dcNA;
    }

    public final void bzHsCEa(CampaignData.TagItemLayoutModel tagItemLayoutModel) {
        this.sMxPLer = tagItemLayoutModel;
    }

    public final boolean c1pvtY() {
        return this.ivfTYNl;
    }

    public final void ceTXybVl(String str) {
        this.uTIfLNK0 = str;
    }

    public final void d3penA(String str) {
        this.mK94T = str;
    }

    public final String dUI84() {
        return this.yxejkub;
    }

    public final void eImdmIyv(boolean z10) {
        this.z3luKc = z10;
    }

    public final net.one97.paytm.v2.features.cashbacklanding.model.MY3jR eLbhX59K() {
        return this.eImdmIyv;
    }

    public final void eTQUrp(String str) {
        this.c1pvtY = str;
    }

    public final void egsKh(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    long jIvfTYNl = ZQB7k.eszJ2B0a.ivfTYNl();
                    Intrinsics.checkNotNull(str);
                    this.rjljd6i = Long.parseLong(str) - jIvfTYNl < ((long) 86400000);
                    this.zPJpxWz = Long.parseLong(str) - jIvfTYNl < ((long) (N1vNRFSd.eszJ2B0a.g6RGH0() * 3600000));
                    return;
                }
            } catch (NumberFormatException unused) {
                return;
            }
        }
        this.zPJpxWz = false;
        this.rjljd6i = false;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RFQ3AA8)) {
            return super.equals(obj);
        }
        String str = ((RFQ3AA8) obj).dUI84;
        if (str != null) {
            return str.equals(this.dUI84);
        }
        return false;
    }

    public final boolean eszJ2B0a() {
        return this.z3luKc;
    }

    public final void f4bPf(String str) {
        this.n84TFkA9 = str;
    }

    public final void fIz14cTt(String str) {
        this.rtsRj = str;
    }

    public final void fk0tr(String str) {
        this.wtGiK9b = str;
    }

    public final void gA0EO(String str) {
        this.nyeBEo = str;
    }

    public final void gOqrBax(String str) {
        this.fk0tr = str;
    }

    public final void hOK23P5(Long l10) {
        this.uYRSwDm = l10;
    }

    public final String ivfTYNl() {
        return this.nyeBEo;
    }

    public final String jAM6dcNA() {
        return this.eLbhX59K;
    }

    public final void jNLC3lHE(CampaignData.TagViewLayoutModel tagViewLayoutModel) {
        this.bsO5Vo = tagViewLayoutModel;
    }

    public final void jdF33N(String str) {
        this.mTWLV = str;
    }

    public final void kOOHmYh(String str) {
        this.gA0EO = str;
    }

    public final void m7KrVcu(String str) {
        this.q1ORKN = str;
    }

    public final void mK94T(String str) {
        this.rJCQt16 = str;
    }

    public final String mTWLV() {
        return this.zDWsfFRp;
    }

    public final void myMyVU(String str) {
        this.dUI84 = str;
    }

    public final String n84TFkA9() {
        return this.jdF33N;
    }

    public final void nyeBEo(net.one97.paytm.v2.features.cashbacklanding.model.MY3jR mY3jR) {
        this.eImdmIyv = mY3jR;
    }

    public final String oZ7qYn() {
        return this.mK94T;
    }

    public final void oqgjooY(String str) {
        this.jAM6dcNA = str;
    }

    public final String osx7Pl0E() {
        return this.wtGiK9b;
    }

    public final ScratchCard oyaOvpOs() {
        return this.oyaOvpOs;
    }

    public final String q1ORKN() {
        return this.rtsRj;
    }

    public final String qLLw0g() {
        return this.eszJ2B0a;
    }

    public final CampaignData.TagItemLayoutModel rJCQt16() {
        return this.sMxPLer;
    }

    public final String rjljd6i() {
        return this.dUI84;
    }

    public final void rrOpSI(String str) {
        this.eTQUrp = str;
    }

    public final String rtsRj() {
        return this.gA0EO;
    }

    public final boolean sMxPLer() {
        return this.qLLw0g;
    }

    public final void sVizei(boolean z10) {
        this.oZ7qYn = z10;
    }

    public final void sgXstV(String str) {
        this.aXYSYCVY = str;
    }

    public final String uTIfLNK0() {
        return this.eTQUrp;
    }

    public final Long uYRSwDm() {
        return this.uYRSwDm;
    }

    public final void wZvYQ(ScratchCard scratchCard) {
        this.oyaOvpOs = scratchCard;
    }

    public final void wtGiK9b(int i10) {
        this.osx7Pl0E = i10;
    }

    public final void ydGaB1bU(String str) {
        this.eszJ2B0a = str;
    }

    public final void yiLiUsMh(boolean z10) {
        this.egsKh = z10;
    }

    public final boolean yxejkub() {
        return this.egsKh;
    }

    public final void z3luKc(String str) {
        this.yxejkub = str;
    }

    public final int zDWsfFRp() {
        return this.osx7Pl0E;
    }

    public final String zPJpxWz() {
        return this.aXYSYCVY;
    }

    public RFQ3AA8(String str, String str2, String str3, String str4, int i10, boolean z10) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = str4;
        this.ivfTYNl = z10;
        this.osx7Pl0E = i10;
    }

    public /* synthetic */ RFQ3AA8(String str, String str2, String str3, String str4, String str5, int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : str5, (i11 & 32) != 0 ? 0 : i10, (i11 & 64) != 0 ? false : z10);
    }

    public RFQ3AA8(String id2, String str, String str2, String str3, String str4, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = str4;
        this.ivfTYNl = z10;
        this.osx7Pl0E = i10;
        this.dUI84 = id2;
    }
}
