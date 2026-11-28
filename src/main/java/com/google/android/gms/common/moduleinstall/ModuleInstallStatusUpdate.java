package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.VVpVRy;
import xfksue.HicDZW;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ModuleInstallStatusUpdate extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ModuleInstallStatusUpdate> CREATOR = new HicDZW();
    public final MY3jR fdmP9GD;
    public final Long gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public final int xINpNt2d;
    public final Long zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final long aXYSYCVY;
        public final long eszJ2B0a;

        public MY3jR(long j10, long j11) {
            VVpVRy.mTWLV(j11);
            this.eszJ2B0a = j10;
            this.aXYSYCVY = j11;
        }
    }

    public ModuleInstallStatusUpdate(int i10, int i11, Long l10, Long l11, int i12) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = l10;
        this.zYD7SXW6 = l11;
        this.xINpNt2d = i12;
        this.fdmP9GD = (l10 == null || l11 == null || l11.longValue() == 0) ? null : new MY3jR(l10.longValue(), l11.longValue());
    }

    public int q1ORKN() {
        return this.vo5p9AUA;
    }

    public int qLLw0g() {
        return this.xINpNt2d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, yxejkub());
        AAnYcst.yxejkub(parcel, 2, q1ORKN());
        AAnYcst.bsO5Vo(parcel, 3, this.gmzPK, false);
        AAnYcst.bsO5Vo(parcel, 4, this.zYD7SXW6, false);
        AAnYcst.yxejkub(parcel, 5, qLLw0g());
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public int yxejkub() {
        return this.njNibPNp;
    }
}
