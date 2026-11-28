package com.google.android.gms.cast.framework.media;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import uted8rvi.SFMiYa;
import uted8rvi.U080F;
import uted8rvi.XbU7b;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class NotificationOptions extends AbstractSafeParcelable {
    public final int aunfN;
    public final int bBHqyf;
    public final int c7YX1WU9;
    public final int cOkM2;
    public final int ca3iT;
    public final int dNE3s;
    public final int egwiL;
    public final int fdmP9GD;
    public final long gmzPK;
    public final int gzG2nSGx;
    public final int hPPIn;
    public final int i2VlO;
    public final int jac3rpKK;
    public final int kEFka3;
    public final int lw3QOa;
    public final int lxTJQA;
    public final int nhkrxQ;
    public final List njNibPNp;
    public final int pz7TsV;
    public final int qLTwSRg;
    public final int sRtu3PUY;
    public final int tEbMphw;
    public final U080F tsE7SX;
    public final int unpHX;
    public final int[] vo5p9AUA;
    public final int vskcqLTQ;
    public final int vzUOf;
    public final int xINpNt2d;
    public final int xnFvJEz;
    public final int ytgMq;
    public final String zYD7SXW6;
    public final int zigsCJW;
    public static final List rNBr2J6 = Arrays.asList(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK, MediaIntentReceiver.ACTION_STOP_CASTING);
    public static final int[] gWHlGdCk = {0, 1};
    public static final Parcelable.Creator<NotificationOptions> CREATOR = new XbU7b();

    public NotificationOptions(List list, int[] iArr, long j10, String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28, int i29, int i30, int i31, int i32, int i33, int i34, int i35, int i36, IBinder iBinder) {
        this.njNibPNp = new ArrayList(list);
        this.vo5p9AUA = Arrays.copyOf(iArr, iArr.length);
        this.gmzPK = j10;
        this.zYD7SXW6 = str;
        this.xINpNt2d = i10;
        this.fdmP9GD = i11;
        this.vskcqLTQ = i12;
        this.pz7TsV = i13;
        this.dNE3s = i14;
        this.i2VlO = i15;
        this.zigsCJW = i16;
        this.ca3iT = i17;
        this.bBHqyf = i18;
        this.xnFvJEz = i19;
        this.cOkM2 = i20;
        this.sRtu3PUY = i21;
        this.ytgMq = i22;
        this.lw3QOa = i23;
        this.qLTwSRg = i24;
        this.kEFka3 = i25;
        this.nhkrxQ = i26;
        this.gzG2nSGx = i27;
        this.aunfN = i28;
        this.lxTJQA = i29;
        this.c7YX1WU9 = i30;
        this.unpHX = i31;
        this.jac3rpKK = i32;
        this.egwiL = i33;
        this.hPPIn = i34;
        this.tEbMphw = i35;
        this.vzUOf = i36;
        if (iBinder == null) {
            this.tsE7SX = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.INotificationActionsProvider");
            this.tsE7SX = iInterfaceQueryLocalInterface instanceof U080F ? (U080F) iInterfaceQueryLocalInterface : new SFMiYa(iBinder);
        }
    }

    public int aB0u11() {
        return this.zigsCJW;
    }

    public final int ahGz5t() {
        return this.aunfN;
    }

    public int b1ka9() {
        return this.fdmP9GD;
    }

    public final int bxY7oY() {
        return this.hPPIn;
    }

    public int c8t6q() {
        return this.i2VlO;
    }

    public final int cC1u7() {
        return this.egwiL;
    }

    public int egsKh() {
        return this.ytgMq;
    }

    public final int ewis9() {
        return this.vzUOf;
    }

    public int fIz14cTt() {
        return this.ca3iT;
    }

    public int hLnhOuCL() {
        return this.cOkM2;
    }

    public int kD6QDVn() {
        return this.sRtu3PUY;
    }

    public final int l7N8t() {
        return this.jac3rpKK;
    }

    public int m9CVKvQy() {
        return this.xnFvJEz;
    }

    public String mVdmkF() {
        return this.zYD7SXW6;
    }

    public final int mVyDwN() {
        return this.nhkrxQ;
    }

    public long mam7B() {
        return this.gmzPK;
    }

    public int mtvoSHYx() {
        return this.pz7TsV;
    }

    public final int p9kPGd() {
        return this.lw3QOa;
    }

    public int q1ORKN() {
        return this.qLTwSRg;
    }

    public final int qIyFhFZs() {
        return this.gzG2nSGx;
    }

    public List qLLw0g() {
        return this.njNibPNp;
    }

    public int rJf1uA1G() {
        return this.xINpNt2d;
    }

    public final int sgsBv() {
        return this.unpHX;
    }

    public final int sisiEl() {
        return this.lxTJQA;
    }

    public int sjlceay() {
        return this.dNE3s;
    }

    public int smw6jwGK() {
        return this.kEFka3;
    }

    public final int um2Aw() {
        return this.c7YX1WU9;
    }

    public int vY04b() {
        return this.vskcqLTQ;
    }

    public final int vvJ24K() {
        return this.tEbMphw;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.nyeBEo(parcel, 2, qLLw0g(), false);
        AAnYcst.mTWLV(parcel, 3, yxejkub(), false);
        AAnYcst.oyaOvpOs(parcel, 4, mam7B());
        AAnYcst.mK94T(parcel, 5, mVdmkF(), false);
        AAnYcst.yxejkub(parcel, 6, rJf1uA1G());
        AAnYcst.yxejkub(parcel, 7, b1ka9());
        AAnYcst.yxejkub(parcel, 8, vY04b());
        AAnYcst.yxejkub(parcel, 9, mtvoSHYx());
        AAnYcst.yxejkub(parcel, 10, sjlceay());
        AAnYcst.yxejkub(parcel, 11, c8t6q());
        AAnYcst.yxejkub(parcel, 12, aB0u11());
        AAnYcst.yxejkub(parcel, 13, fIz14cTt());
        AAnYcst.yxejkub(parcel, 14, zlPyDfl());
        AAnYcst.yxejkub(parcel, 15, m9CVKvQy());
        AAnYcst.yxejkub(parcel, 16, hLnhOuCL());
        AAnYcst.yxejkub(parcel, 17, kD6QDVn());
        AAnYcst.yxejkub(parcel, 18, egsKh());
        AAnYcst.yxejkub(parcel, 19, this.lw3QOa);
        AAnYcst.yxejkub(parcel, 20, q1ORKN());
        AAnYcst.yxejkub(parcel, 21, smw6jwGK());
        AAnYcst.yxejkub(parcel, 22, this.nhkrxQ);
        AAnYcst.yxejkub(parcel, 23, this.gzG2nSGx);
        AAnYcst.yxejkub(parcel, 24, this.aunfN);
        AAnYcst.yxejkub(parcel, 25, this.lxTJQA);
        AAnYcst.yxejkub(parcel, 26, this.c7YX1WU9);
        AAnYcst.yxejkub(parcel, 27, this.unpHX);
        AAnYcst.yxejkub(parcel, 28, this.jac3rpKK);
        AAnYcst.yxejkub(parcel, 29, this.egwiL);
        AAnYcst.yxejkub(parcel, 30, this.hPPIn);
        AAnYcst.yxejkub(parcel, 31, this.tEbMphw);
        AAnYcst.yxejkub(parcel, 32, this.vzUOf);
        U080F u080f = this.tsE7SX;
        AAnYcst.uYRSwDm(parcel, 33, u080f == null ? null : u080f.asBinder(), false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public int[] yxejkub() {
        int[] iArr = this.vo5p9AUA;
        return Arrays.copyOf(iArr, iArr.length);
    }

    public final U080F ziEMq() {
        return this.tsE7SX;
    }

    public int zlPyDfl() {
        return this.bBHqyf;
    }
}
