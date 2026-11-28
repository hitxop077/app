package com.google.android.material.badge;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.material.internal.IMpOqqn;
import g13xi.Bv3FS;
import g13xi.JQAVH;
import g13xi.Lx1jI;
import g13xi.N1vNRFSd;
import g13xi.VVpVRy;
import java.util.Locale;
import qphrm.LNd998w;
import qphrm.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class BadgeState {
    public final State aXYSYCVY;
    public final float dUI84;
    public final float eLbhX59K;
    public final State eszJ2B0a;
    public final float ivfTYNl;
    public final float oZ7qYn;
    public final float osx7Pl0E;
    public int qLLw0g;
    public final int rjljd6i;
    public final float zDWsfFRp;
    public final int zPJpxWz;

    public BadgeState(Context context, int i10, int i11, int i12, State state) {
        State state2 = new State();
        this.aXYSYCVY = state2;
        state = state == null ? new State() : state;
        if (i10 != 0) {
            state.njNibPNp = i10;
        }
        TypedArray typedArrayEszJ2B0a = eszJ2B0a(context, state.njNibPNp, i11, i12);
        Resources resources = context.getResources();
        this.eLbhX59K = typedArrayEszJ2B0a.getDimensionPixelSize(VVpVRy.Badge_badgeRadius, -1);
        this.rjljd6i = context.getResources().getDimensionPixelSize(N1vNRFSd.mtrl_badge_horizontal_edge_offset);
        this.zPJpxWz = context.getResources().getDimensionPixelSize(N1vNRFSd.mtrl_badge_text_horizontal_edge_offset);
        this.zDWsfFRp = typedArrayEszJ2B0a.getDimensionPixelSize(VVpVRy.Badge_badgeWithTextRadius, -1);
        int i13 = VVpVRy.Badge_badgeWidth;
        int i14 = N1vNRFSd.m3_badge_size;
        this.ivfTYNl = typedArrayEszJ2B0a.getDimension(i13, resources.getDimension(i14));
        int i15 = VVpVRy.Badge_badgeWithTextWidth;
        int i16 = N1vNRFSd.m3_badge_with_text_size;
        this.dUI84 = typedArrayEszJ2B0a.getDimension(i15, resources.getDimension(i16));
        this.osx7Pl0E = typedArrayEszJ2B0a.getDimension(VVpVRy.Badge_badgeHeight, resources.getDimension(i14));
        this.oZ7qYn = typedArrayEszJ2B0a.getDimension(VVpVRy.Badge_badgeWithTextHeight, resources.getDimension(i16));
        boolean z10 = true;
        this.qLLw0g = typedArrayEszJ2B0a.getInt(VVpVRy.Badge_offsetAlignmentMode, 1);
        state2.dNE3s = state.dNE3s == -2 ? 255 : state.dNE3s;
        if (state.zigsCJW != -2) {
            state2.zigsCJW = state.zigsCJW;
        } else {
            int i17 = VVpVRy.Badge_number;
            if (typedArrayEszJ2B0a.hasValue(i17)) {
                state2.zigsCJW = typedArrayEszJ2B0a.getInt(i17, 0);
            } else {
                state2.zigsCJW = -1;
            }
        }
        if (state.i2VlO != null) {
            state2.i2VlO = state.i2VlO;
        } else {
            int i18 = VVpVRy.Badge_badgeText;
            if (typedArrayEszJ2B0a.hasValue(i18)) {
                state2.i2VlO = typedArrayEszJ2B0a.getString(i18);
            }
        }
        state2.cOkM2 = state.cOkM2;
        state2.sRtu3PUY = state.sRtu3PUY == null ? context.getString(Lx1jI.mtrl_badge_numberless_content_description) : state.sRtu3PUY;
        state2.ytgMq = state.ytgMq == 0 ? JQAVH.mtrl_badge_content_description : state.ytgMq;
        state2.lw3QOa = state.lw3QOa == 0 ? Lx1jI.mtrl_exceed_max_badge_number_content_description : state.lw3QOa;
        if (state.kEFka3 != null && !state.kEFka3.booleanValue()) {
            z10 = false;
        }
        state2.kEFka3 = Boolean.valueOf(z10);
        state2.ca3iT = state.ca3iT == -2 ? typedArrayEszJ2B0a.getInt(VVpVRy.Badge_maxCharacterCount, -2) : state.ca3iT;
        state2.bBHqyf = state.bBHqyf == -2 ? typedArrayEszJ2B0a.getInt(VVpVRy.Badge_maxNumber, -2) : state.bBHqyf;
        state2.xINpNt2d = Integer.valueOf(state.xINpNt2d == null ? typedArrayEszJ2B0a.getResourceId(VVpVRy.Badge_badgeShapeAppearance, Bv3FS.ShapeAppearance_M3_Sys_Shape_Corner_Full) : state.xINpNt2d.intValue());
        state2.fdmP9GD = Integer.valueOf(state.fdmP9GD == null ? typedArrayEszJ2B0a.getResourceId(VVpVRy.Badge_badgeShapeAppearanceOverlay, 0) : state.fdmP9GD.intValue());
        state2.vskcqLTQ = Integer.valueOf(state.vskcqLTQ == null ? typedArrayEszJ2B0a.getResourceId(VVpVRy.Badge_badgeWithTextShapeAppearance, Bv3FS.ShapeAppearance_M3_Sys_Shape_Corner_Full) : state.vskcqLTQ.intValue());
        state2.pz7TsV = Integer.valueOf(state.pz7TsV == null ? typedArrayEszJ2B0a.getResourceId(VVpVRy.Badge_badgeWithTextShapeAppearanceOverlay, 0) : state.pz7TsV.intValue());
        state2.vo5p9AUA = Integer.valueOf(state.vo5p9AUA == null ? egsKh(context, typedArrayEszJ2B0a, VVpVRy.Badge_backgroundColor) : state.vo5p9AUA.intValue());
        state2.zYD7SXW6 = Integer.valueOf(state.zYD7SXW6 == null ? typedArrayEszJ2B0a.getResourceId(VVpVRy.Badge_badgeTextAppearance, Bv3FS.TextAppearance_MaterialComponents_Badge) : state.zYD7SXW6.intValue());
        if (state.gmzPK != null) {
            state2.gmzPK = state.gmzPK;
        } else {
            int i19 = VVpVRy.Badge_badgeTextColor;
            if (typedArrayEszJ2B0a.hasValue(i19)) {
                state2.gmzPK = Integer.valueOf(egsKh(context, typedArrayEszJ2B0a, i19));
            } else {
                state2.gmzPK = Integer.valueOf(new LNd998w(context, state2.zYD7SXW6.intValue()).rjljd6i().getDefaultColor());
            }
        }
        state2.qLTwSRg = Integer.valueOf(state.qLTwSRg == null ? typedArrayEszJ2B0a.getInt(VVpVRy.Badge_badgeGravity, 8388661) : state.qLTwSRg.intValue());
        state2.nhkrxQ = Integer.valueOf(state.nhkrxQ == null ? typedArrayEszJ2B0a.getDimensionPixelSize(VVpVRy.Badge_badgeWidePadding, resources.getDimensionPixelSize(N1vNRFSd.mtrl_badge_long_text_horizontal_padding)) : state.nhkrxQ.intValue());
        state2.gzG2nSGx = Integer.valueOf(state.gzG2nSGx == null ? typedArrayEszJ2B0a.getDimensionPixelSize(VVpVRy.Badge_badgeVerticalPadding, resources.getDimensionPixelSize(N1vNRFSd.m3_badge_with_text_vertical_padding)) : state.gzG2nSGx.intValue());
        state2.aunfN = Integer.valueOf(state.aunfN == null ? typedArrayEszJ2B0a.getDimensionPixelOffset(VVpVRy.Badge_horizontalOffset, 0) : state.aunfN.intValue());
        state2.lxTJQA = Integer.valueOf(state.lxTJQA == null ? typedArrayEszJ2B0a.getDimensionPixelOffset(VVpVRy.Badge_verticalOffset, 0) : state.lxTJQA.intValue());
        state2.c7YX1WU9 = Integer.valueOf(state.c7YX1WU9 == null ? typedArrayEszJ2B0a.getDimensionPixelOffset(VVpVRy.Badge_horizontalOffsetWithText, state2.aunfN.intValue()) : state.c7YX1WU9.intValue());
        state2.unpHX = Integer.valueOf(state.unpHX == null ? typedArrayEszJ2B0a.getDimensionPixelOffset(VVpVRy.Badge_verticalOffsetWithText, state2.lxTJQA.intValue()) : state.unpHX.intValue());
        state2.hPPIn = Integer.valueOf(state.hPPIn == null ? typedArrayEszJ2B0a.getDimensionPixelOffset(VVpVRy.Badge_largeFontVerticalOffsetAdjustment, 0) : state.hPPIn.intValue());
        state2.jac3rpKK = Integer.valueOf(state.jac3rpKK == null ? 0 : state.jac3rpKK.intValue());
        state2.egwiL = Integer.valueOf(state.egwiL == null ? 0 : state.egwiL.intValue());
        state2.tEbMphw = Boolean.valueOf(state.tEbMphw == null ? typedArrayEszJ2B0a.getBoolean(VVpVRy.Badge_autoAdjustToWithinGrandparentBounds, false) : state.tEbMphw.booleanValue());
        typedArrayEszJ2B0a.recycle();
        if (state.xnFvJEz == null) {
            state2.xnFvJEz = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            state2.xnFvJEz = state.xnFvJEz;
        }
        this.eszJ2B0a = state;
    }

    public static int egsKh(Context context, TypedArray typedArray, int i10) {
        return RFQ3AA8.eszJ2B0a(context, typedArray, i10).getDefaultColor();
    }

    public int aXYSYCVY() {
        return this.aXYSYCVY.jac3rpKK.intValue();
    }

    public int bsO5Vo() {
        return this.aXYSYCVY.bBHqyf;
    }

    public Locale c1pvtY() {
        return this.aXYSYCVY.xnFvJEz;
    }

    public void ceTXybVl(int i10) {
        this.eszJ2B0a.dNE3s = i10;
        this.aXYSYCVY.dNE3s = i10;
    }

    public int dUI84() {
        return this.aXYSYCVY.nhkrxQ.intValue();
    }

    public State eImdmIyv() {
        return this.eszJ2B0a;
    }

    public int eLbhX59K() {
        return this.aXYSYCVY.egwiL.intValue();
    }

    public int eTQUrp() {
        return this.aXYSYCVY.zYD7SXW6.intValue();
    }

    public final TypedArray eszJ2B0a(Context context, int i10, int i11, int i12) {
        AttributeSet attributeSetQLLw0g;
        int styleAttribute;
        if (i10 != 0) {
            attributeSetQLLw0g = ojf0p.LNd998w.qLLw0g(context, i10, "badge");
            styleAttribute = attributeSetQLLw0g.getStyleAttribute();
        } else {
            attributeSetQLLw0g = null;
            styleAttribute = 0;
        }
        return IMpOqqn.rjljd6i(context, attributeSetQLLw0g, VVpVRy.Badge, i11, styleAttribute == 0 ? i12 : styleAttribute, new int[0]);
    }

    public boolean fk0tr() {
        return this.aXYSYCVY.tEbMphw.booleanValue();
    }

    public boolean gA0EO() {
        return this.aXYSYCVY.i2VlO != null;
    }

    public int ivfTYNl() {
        return this.aXYSYCVY.vo5p9AUA.intValue();
    }

    public int jAM6dcNA() {
        return this.aXYSYCVY.c7YX1WU9.intValue();
    }

    public boolean jdF33N() {
        return this.aXYSYCVY.zigsCJW != -1;
    }

    public String mK94T() {
        return this.aXYSYCVY.i2VlO;
    }

    public CharSequence mTWLV() {
        return this.aXYSYCVY.sRtu3PUY;
    }

    public int n84TFkA9() {
        return this.aXYSYCVY.ca3iT;
    }

    public int nyeBEo() {
        return this.aXYSYCVY.unpHX.intValue();
    }

    public int oZ7qYn() {
        return this.aXYSYCVY.fdmP9GD.intValue();
    }

    public int osx7Pl0E() {
        return this.aXYSYCVY.qLTwSRg.intValue();
    }

    public int oyaOvpOs() {
        return this.aXYSYCVY.hPPIn.intValue();
    }

    public int q1ORKN() {
        return this.aXYSYCVY.pz7TsV.intValue();
    }

    public int qLLw0g() {
        return this.aXYSYCVY.gzG2nSGx.intValue();
    }

    public int rJCQt16() {
        return this.aXYSYCVY.ytgMq;
    }

    public int rjljd6i() {
        return this.aXYSYCVY.xINpNt2d.intValue();
    }

    public int rtsRj() {
        return this.aXYSYCVY.aunfN.intValue();
    }

    public int sMxPLer() {
        return this.aXYSYCVY.zigsCJW;
    }

    public int uTIfLNK0() {
        return this.aXYSYCVY.vskcqLTQ.intValue();
    }

    public int uYRSwDm() {
        return this.aXYSYCVY.lw3QOa;
    }

    public int wtGiK9b() {
        return this.aXYSYCVY.lxTJQA.intValue();
    }

    public CharSequence yxejkub() {
        return this.aXYSYCVY.cOkM2;
    }

    public boolean z3luKc() {
        return this.aXYSYCVY.kEFka3.booleanValue();
    }

    public int zDWsfFRp() {
        return this.aXYSYCVY.dNE3s;
    }

    public int zPJpxWz() {
        return this.aXYSYCVY.gmzPK.intValue();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class State implements Parcelable {
        public static final Parcelable.Creator<State> CREATOR = new MY3jR();
        public Integer aunfN;
        public int bBHqyf;
        public Integer c7YX1WU9;
        public CharSequence cOkM2;
        public int ca3iT;
        public int dNE3s;
        public Integer egwiL;
        public Integer fdmP9GD;
        public Integer gmzPK;
        public Integer gzG2nSGx;
        public Integer hPPIn;
        public String i2VlO;
        public Integer jac3rpKK;
        public Boolean kEFka3;
        public int lw3QOa;
        public Integer lxTJQA;
        public Integer nhkrxQ;
        public int njNibPNp;
        public Integer pz7TsV;
        public Integer qLTwSRg;
        public CharSequence sRtu3PUY;
        public Boolean tEbMphw;
        public Integer unpHX;
        public Integer vo5p9AUA;
        public Integer vskcqLTQ;
        public Integer xINpNt2d;
        public Locale xnFvJEz;
        public int ytgMq;
        public Integer zYD7SXW6;
        public int zigsCJW;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public State[] newArray(int i10) {
                return new State[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public State createFromParcel(Parcel parcel) {
                return new State(parcel);
            }
        }

        public State() {
            this.dNE3s = 255;
            this.zigsCJW = -2;
            this.ca3iT = -2;
            this.bBHqyf = -2;
            this.kEFka3 = Boolean.TRUE;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.njNibPNp);
            parcel.writeSerializable(this.vo5p9AUA);
            parcel.writeSerializable(this.gmzPK);
            parcel.writeSerializable(this.zYD7SXW6);
            parcel.writeSerializable(this.xINpNt2d);
            parcel.writeSerializable(this.fdmP9GD);
            parcel.writeSerializable(this.vskcqLTQ);
            parcel.writeSerializable(this.pz7TsV);
            parcel.writeInt(this.dNE3s);
            parcel.writeString(this.i2VlO);
            parcel.writeInt(this.zigsCJW);
            parcel.writeInt(this.ca3iT);
            parcel.writeInt(this.bBHqyf);
            CharSequence charSequence = this.cOkM2;
            parcel.writeString(charSequence != null ? charSequence.toString() : null);
            CharSequence charSequence2 = this.sRtu3PUY;
            parcel.writeString(charSequence2 != null ? charSequence2.toString() : null);
            parcel.writeInt(this.ytgMq);
            parcel.writeSerializable(this.qLTwSRg);
            parcel.writeSerializable(this.nhkrxQ);
            parcel.writeSerializable(this.gzG2nSGx);
            parcel.writeSerializable(this.aunfN);
            parcel.writeSerializable(this.lxTJQA);
            parcel.writeSerializable(this.c7YX1WU9);
            parcel.writeSerializable(this.unpHX);
            parcel.writeSerializable(this.hPPIn);
            parcel.writeSerializable(this.jac3rpKK);
            parcel.writeSerializable(this.egwiL);
            parcel.writeSerializable(this.kEFka3);
            parcel.writeSerializable(this.xnFvJEz);
            parcel.writeSerializable(this.tEbMphw);
        }

        public State(Parcel parcel) {
            this.dNE3s = 255;
            this.zigsCJW = -2;
            this.ca3iT = -2;
            this.bBHqyf = -2;
            this.kEFka3 = Boolean.TRUE;
            this.njNibPNp = parcel.readInt();
            this.vo5p9AUA = (Integer) parcel.readSerializable();
            this.gmzPK = (Integer) parcel.readSerializable();
            this.zYD7SXW6 = (Integer) parcel.readSerializable();
            this.xINpNt2d = (Integer) parcel.readSerializable();
            this.fdmP9GD = (Integer) parcel.readSerializable();
            this.vskcqLTQ = (Integer) parcel.readSerializable();
            this.pz7TsV = (Integer) parcel.readSerializable();
            this.dNE3s = parcel.readInt();
            this.i2VlO = parcel.readString();
            this.zigsCJW = parcel.readInt();
            this.ca3iT = parcel.readInt();
            this.bBHqyf = parcel.readInt();
            this.cOkM2 = parcel.readString();
            this.sRtu3PUY = parcel.readString();
            this.ytgMq = parcel.readInt();
            this.qLTwSRg = (Integer) parcel.readSerializable();
            this.nhkrxQ = (Integer) parcel.readSerializable();
            this.gzG2nSGx = (Integer) parcel.readSerializable();
            this.aunfN = (Integer) parcel.readSerializable();
            this.lxTJQA = (Integer) parcel.readSerializable();
            this.c7YX1WU9 = (Integer) parcel.readSerializable();
            this.unpHX = (Integer) parcel.readSerializable();
            this.hPPIn = (Integer) parcel.readSerializable();
            this.jac3rpKK = (Integer) parcel.readSerializable();
            this.egwiL = (Integer) parcel.readSerializable();
            this.kEFka3 = (Boolean) parcel.readSerializable();
            this.xnFvJEz = (Locale) parcel.readSerializable();
            this.tEbMphw = (Boolean) parcel.readSerializable();
        }
    }
}
