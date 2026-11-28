package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.identity.ClientIdentity;
import com.google.android.gms.internal.identity.ZQB7k;
import f5zilcb.Lx1jI;
import g2e9ul.AXWzg4r;
import g2e9ul.H8UuVVi;
import g2e9ul.UvR31Td;
import g2e9ul.VVpVRy;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.LongCompanionObject;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LocationRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new VVpVRy();
    public final WorkSource bBHqyf;
    public final boolean ca3iT;
    public long dNE3s;
    public int fdmP9GD;
    public long gmzPK;
    public final int i2VlO;
    public int njNibPNp;
    public boolean pz7TsV;
    public long vo5p9AUA;
    public float vskcqLTQ;
    public long xINpNt2d;
    public final ClientIdentity xnFvJEz;
    public long zYD7SXW6;
    public final int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class MY3jR {
        public long aXYSYCVY;
        public float dUI84;
        public long eLbhX59K;
        public int eszJ2B0a;
        public long ivfTYNl;
        public boolean oZ7qYn;
        public int osx7Pl0E;
        public boolean q1ORKN;
        public int qLLw0g;
        public long rjljd6i;
        public WorkSource uTIfLNK0;
        public ClientIdentity uYRSwDm;
        public long zDWsfFRp;
        public int zPJpxWz;

        public MY3jR(int i10, long j10) {
            this(j10);
            zPJpxWz(i10);
        }

        public MY3jR aXYSYCVY(long j10) {
            f5zilcb.VVpVRy.aXYSYCVY(j10 > 0, "durationMillis must be greater than 0");
            this.ivfTYNl = j10;
            return this;
        }

        public MY3jR dUI84(int i10) {
            f5zilcb.VVpVRy.aXYSYCVY(i10 > 0, "maxUpdates must be greater than 0");
            this.osx7Pl0E = i10;
            return this;
        }

        public MY3jR eLbhX59K(int i10) {
            UvR31Td.eszJ2B0a(i10);
            this.zPJpxWz = i10;
            return this;
        }

        public LocationRequest eszJ2B0a() {
            int i10 = this.eszJ2B0a;
            long j10 = this.aXYSYCVY;
            long jMin = this.eLbhX59K;
            if (jMin == -1) {
                jMin = j10;
            } else if (i10 != 105) {
                jMin = Math.min(jMin, j10);
            }
            long jMax = Math.max(this.zDWsfFRp, this.aXYSYCVY);
            long j11 = this.ivfTYNl;
            int i11 = this.osx7Pl0E;
            float f10 = this.dUI84;
            boolean z10 = this.oZ7qYn;
            long j12 = this.rjljd6i;
            if (j12 == -1) {
                j12 = this.aXYSYCVY;
            }
            return new LocationRequest(i10, j10, jMin, jMax, LongCompanionObject.MAX_VALUE, j11, i11, f10, z10, j12, this.zPJpxWz, this.qLLw0g, this.q1ORKN, new WorkSource(this.uTIfLNK0), this.uYRSwDm);
        }

        public MY3jR ivfTYNl(long j10) {
            boolean z10 = true;
            if (j10 != -1 && j10 < 0) {
                z10 = false;
            }
            f5zilcb.VVpVRy.aXYSYCVY(z10, "maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE");
            this.rjljd6i = j10;
            return this;
        }

        public MY3jR oZ7qYn(float f10) {
            f5zilcb.VVpVRy.aXYSYCVY(f10 >= 0.0f, "minUpdateDistanceMeters must be greater than or equal to 0");
            this.dUI84 = f10;
            return this;
        }

        public MY3jR osx7Pl0E(long j10) {
            f5zilcb.VVpVRy.aXYSYCVY(j10 >= 0, "maxUpdateDelayMillis must be greater than or equal to 0");
            this.zDWsfFRp = j10;
            return this;
        }

        public final MY3jR q1ORKN(int i10) {
            H8UuVVi.eszJ2B0a(i10);
            this.qLLw0g = i10;
            return this;
        }

        public MY3jR qLLw0g(boolean z10) {
            this.oZ7qYn = z10;
            return this;
        }

        public final MY3jR uTIfLNK0(boolean z10) {
            this.q1ORKN = z10;
            return this;
        }

        public final MY3jR uYRSwDm(WorkSource workSource) {
            this.uTIfLNK0 = workSource;
            return this;
        }

        public MY3jR zDWsfFRp(long j10) {
            f5zilcb.VVpVRy.aXYSYCVY(j10 >= 0, "intervalMillis must be greater than or equal to 0");
            this.aXYSYCVY = j10;
            return this;
        }

        public MY3jR zPJpxWz(int i10) {
            AXWzg4r.eszJ2B0a(i10);
            this.eszJ2B0a = i10;
            return this;
        }

        public MY3jR rjljd6i(long j10) {
            boolean z10 = true;
            if (j10 != -1 && j10 < 0) {
                z10 = false;
            }
            f5zilcb.VVpVRy.aXYSYCVY(z10, jGfEYZZVjlBl.YMmRUZUjNCDEIID);
            this.eLbhX59K = j10;
            return this;
        }

        public MY3jR(long j10) {
            this.eszJ2B0a = 102;
            this.eLbhX59K = -1L;
            this.zDWsfFRp = 0L;
            this.ivfTYNl = LongCompanionObject.MAX_VALUE;
            this.osx7Pl0E = IntCompanionObject.MAX_VALUE;
            this.dUI84 = 0.0f;
            this.oZ7qYn = true;
            this.rjljd6i = -1L;
            this.zPJpxWz = 0;
            this.qLLw0g = 0;
            this.q1ORKN = false;
            this.uTIfLNK0 = null;
            this.uYRSwDm = null;
            zDWsfFRp(j10);
        }

        public MY3jR(LocationRequest locationRequest) {
            this(locationRequest.hLnhOuCL(), locationRequest.egsKh());
            rjljd6i(locationRequest.mtvoSHYx());
            osx7Pl0E(locationRequest.zlPyDfl());
            aXYSYCVY(locationRequest.q1ORKN());
            dUI84(locationRequest.aB0u11());
            oZ7qYn(locationRequest.vY04b());
            qLLw0g(locationRequest.sjlceay());
            ivfTYNl(locationRequest.fIz14cTt());
            eLbhX59K(locationRequest.yxejkub());
            int iSmw6jwGK = locationRequest.smw6jwGK();
            H8UuVVi.eszJ2B0a(iSmw6jwGK);
            this.qLLw0g = iSmw6jwGK;
            this.q1ORKN = locationRequest.mVdmkF();
            this.uTIfLNK0 = locationRequest.ewis9();
            ClientIdentity clientIdentitySgsBv = locationRequest.sgsBv();
            boolean z10 = true;
            if (clientIdentitySgsBv != null && clientIdentitySgsBv.zza()) {
                z10 = false;
            }
            f5zilcb.VVpVRy.eszJ2B0a(z10);
            this.uYRSwDm = clientIdentitySgsBv;
        }
    }

    @Deprecated
    public LocationRequest() {
        this(102, BonusExtensionDefaults.MILLIS_PER_HOUR, 600000L, 0L, LongCompanionObject.MAX_VALUE, LongCompanionObject.MAX_VALUE, IntCompanionObject.MAX_VALUE, 0.0f, true, BonusExtensionDefaults.MILLIS_PER_HOUR, 0, 0, false, new WorkSource(), null);
    }

    public static String l7N8t(long j10) {
        return j10 == LongCompanionObject.MAX_VALUE ? "∞" : ZQB7k.aXYSYCVY(j10);
    }

    public static LocationRequest qLLw0g() {
        return new LocationRequest(102, BonusExtensionDefaults.MILLIS_PER_HOUR, 600000L, 0L, LongCompanionObject.MAX_VALUE, LongCompanionObject.MAX_VALUE, IntCompanionObject.MAX_VALUE, 0.0f, true, BonusExtensionDefaults.MILLIS_PER_HOUR, 0, 0, false, new WorkSource(), null);
    }

    public int aB0u11() {
        return this.fdmP9GD;
    }

    public LocationRequest b1ka9(float f10) {
        if (f10 >= 0.0f) {
            this.vskcqLTQ = f10;
            return this;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(f10).length() + 22);
        sb2.append("invalid displacement: ");
        sb2.append(f10);
        throw new IllegalArgumentException(sb2.toString());
    }

    public LocationRequest c8t6q(long j10) {
        f5zilcb.VVpVRy.eLbhX59K(j10 >= 0, "illegal fastest interval: %d", Long.valueOf(j10));
        this.gmzPK = j10;
        return this;
    }

    public long egsKh() {
        return this.vo5p9AUA;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationRequest) {
            LocationRequest locationRequest = (LocationRequest) obj;
            if (this.njNibPNp == locationRequest.njNibPNp && ((m9CVKvQy() || this.vo5p9AUA == locationRequest.vo5p9AUA) && this.gmzPK == locationRequest.gmzPK && kD6QDVn() == locationRequest.kD6QDVn() && ((!kD6QDVn() || this.zYD7SXW6 == locationRequest.zYD7SXW6) && this.xINpNt2d == locationRequest.xINpNt2d && this.fdmP9GD == locationRequest.fdmP9GD && this.vskcqLTQ == locationRequest.vskcqLTQ && this.pz7TsV == locationRequest.pz7TsV && this.i2VlO == locationRequest.i2VlO && this.zigsCJW == locationRequest.zigsCJW && this.ca3iT == locationRequest.ca3iT && this.bBHqyf.equals(locationRequest.bBHqyf) && Lx1jI.eszJ2B0a(this.xnFvJEz, locationRequest.xnFvJEz)))) {
                return true;
            }
        }
        return false;
    }

    public final WorkSource ewis9() {
        return this.bBHqyf;
    }

    public long fIz14cTt() {
        return this.dNE3s;
    }

    public int hLnhOuCL() {
        return this.njNibPNp;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Integer.valueOf(this.njNibPNp), Long.valueOf(this.vo5p9AUA), Long.valueOf(this.gmzPK), this.bBHqyf);
    }

    public boolean kD6QDVn() {
        long j10 = this.zYD7SXW6;
        return j10 > 0 && (j10 >> 1) >= this.vo5p9AUA;
    }

    public boolean m9CVKvQy() {
        return this.njNibPNp == 105;
    }

    public final boolean mVdmkF() {
        return this.ca3iT;
    }

    public LocationRequest mam7B(long j10) {
        f5zilcb.VVpVRy.aXYSYCVY(j10 >= 0, "intervalMillis must be greater than or equal to 0");
        long j11 = this.gmzPK;
        long j12 = this.vo5p9AUA;
        if (j11 == j12 / 6) {
            this.gmzPK = j10 / 6;
        }
        if (this.dNE3s == j12) {
            this.dNE3s = j10;
        }
        this.vo5p9AUA = j10;
        return this;
    }

    public long mtvoSHYx() {
        return this.gmzPK;
    }

    public long q1ORKN() {
        return this.xINpNt2d;
    }

    public LocationRequest rJf1uA1G(int i10) {
        AXWzg4r.eszJ2B0a(i10);
        this.njNibPNp = i10;
        return this;
    }

    public final ClientIdentity sgsBv() {
        return this.xnFvJEz;
    }

    public boolean sjlceay() {
        return this.pz7TsV;
    }

    public final int smw6jwGK() {
        return this.zigsCJW;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Request[");
        if (m9CVKvQy()) {
            sb2.append(AXWzg4r.aXYSYCVY(this.njNibPNp));
            if (this.zYD7SXW6 > 0) {
                sb2.append("/");
                ZQB7k.eLbhX59K(this.zYD7SXW6, sb2);
            }
        } else {
            sb2.append("@");
            if (kD6QDVn()) {
                ZQB7k.eLbhX59K(this.vo5p9AUA, sb2);
                sb2.append("/");
                ZQB7k.eLbhX59K(this.zYD7SXW6, sb2);
            } else {
                ZQB7k.eLbhX59K(this.vo5p9AUA, sb2);
            }
            sb2.append(" ");
            sb2.append(AXWzg4r.aXYSYCVY(this.njNibPNp));
        }
        if (m9CVKvQy() || this.gmzPK != this.vo5p9AUA) {
            sb2.append(", minUpdateInterval=");
            sb2.append(l7N8t(this.gmzPK));
        }
        if (this.vskcqLTQ > 0.0d) {
            sb2.append(", minUpdateDistance=");
            sb2.append(this.vskcqLTQ);
        }
        if (!m9CVKvQy() ? this.dNE3s != this.vo5p9AUA : this.dNE3s != LongCompanionObject.MAX_VALUE) {
            sb2.append(", maxUpdateAge=");
            sb2.append(l7N8t(this.dNE3s));
        }
        if (this.xINpNt2d != LongCompanionObject.MAX_VALUE) {
            sb2.append(", duration=");
            ZQB7k.eLbhX59K(this.xINpNt2d, sb2);
        }
        if (this.fdmP9GD != Integer.MAX_VALUE) {
            sb2.append(", maxUpdates=");
            sb2.append(this.fdmP9GD);
        }
        if (this.zigsCJW != 0) {
            sb2.append(", ");
            sb2.append(H8UuVVi.aXYSYCVY(this.zigsCJW));
        }
        if (this.i2VlO != 0) {
            sb2.append(", ");
            sb2.append(UvR31Td.aXYSYCVY(this.i2VlO));
        }
        if (this.pz7TsV) {
            sb2.append(", waitForAccurateLocation");
        }
        if (this.ca3iT) {
            sb2.append(", bypass");
        }
        if (!an89d.AXWzg4r.zDWsfFRp(this.bBHqyf)) {
            sb2.append(", ");
            sb2.append(this.bBHqyf);
        }
        if (this.xnFvJEz != null) {
            sb2.append(", impersonation=");
            sb2.append(this.xnFvJEz);
        }
        sb2.append(']');
        return sb2.toString();
    }

    public float vY04b() {
        return this.vskcqLTQ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, hLnhOuCL());
        AAnYcst.oyaOvpOs(parcel, 2, egsKh());
        AAnYcst.oyaOvpOs(parcel, 3, mtvoSHYx());
        AAnYcst.yxejkub(parcel, 6, aB0u11());
        AAnYcst.qLLw0g(parcel, 7, vY04b());
        AAnYcst.oyaOvpOs(parcel, 8, zlPyDfl());
        AAnYcst.eLbhX59K(parcel, 9, sjlceay());
        AAnYcst.oyaOvpOs(parcel, 10, q1ORKN());
        AAnYcst.oyaOvpOs(parcel, 11, fIz14cTt());
        AAnYcst.yxejkub(parcel, 12, yxejkub());
        AAnYcst.yxejkub(parcel, 13, this.zigsCJW);
        AAnYcst.eLbhX59K(parcel, 15, this.ca3iT);
        AAnYcst.c1pvtY(parcel, 16, this.bBHqyf, i10, false);
        AAnYcst.c1pvtY(parcel, 17, this.xnFvJEz, i10, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public int yxejkub() {
        return this.i2VlO;
    }

    public long zlPyDfl() {
        return this.zYD7SXW6;
    }

    public LocationRequest(int i10, long j10, long j11, long j12, long j13, long j14, int i11, float f10, boolean z10, long j15, int i12, int i13, boolean z11, WorkSource workSource, ClientIdentity clientIdentity) {
        this.njNibPNp = i10;
        if (i10 == 105) {
            this.vo5p9AUA = LongCompanionObject.MAX_VALUE;
        } else {
            this.vo5p9AUA = j10;
        }
        this.gmzPK = j11;
        this.zYD7SXW6 = j12;
        this.xINpNt2d = j13 == LongCompanionObject.MAX_VALUE ? j14 : Math.min(Math.max(1L, j13 - SystemClock.elapsedRealtime()), j14);
        this.fdmP9GD = i11;
        this.vskcqLTQ = f10;
        this.pz7TsV = z10;
        this.dNE3s = j15 != -1 ? j15 : j10;
        this.i2VlO = i12;
        this.zigsCJW = i13;
        this.ca3iT = z11;
        this.bBHqyf = workSource;
        this.xnFvJEz = clientIdentity;
    }
}
