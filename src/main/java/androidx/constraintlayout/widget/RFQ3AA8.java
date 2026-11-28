package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import net.one97.storefront.utils.SFConstants;
import nxhfvpq.JQAVH;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 {
    public static final int[] oZ7qYn = {0, 4, 8};
    public static SparseIntArray rjljd6i = new SparseIntArray();
    public static SparseIntArray zPJpxWz = new SparseIntArray();
    public String aXYSYCVY;
    public boolean eszJ2B0a;
    public String eLbhX59K = "";
    public int zDWsfFRp = 0;
    public HashMap ivfTYNl = new HashMap();
    public boolean osx7Pl0E = true;
    public HashMap dUI84 = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static SparseIntArray pGHyP;
        public int[] cn2fu;
        public String e13FQ6;
        public int ivfTYNl;
        public String qCP0O;
        public int zDWsfFRp;
        public boolean eszJ2B0a = false;
        public boolean aXYSYCVY = false;
        public boolean eLbhX59K = false;
        public int osx7Pl0E = -1;
        public int dUI84 = -1;
        public float oZ7qYn = -1.0f;
        public boolean rjljd6i = true;
        public int zPJpxWz = -1;
        public int qLLw0g = -1;
        public int q1ORKN = -1;
        public int uTIfLNK0 = -1;
        public int uYRSwDm = -1;
        public int yxejkub = -1;
        public int mTWLV = -1;
        public int rJCQt16 = -1;
        public int jAM6dcNA = -1;
        public int rtsRj = -1;
        public int oyaOvpOs = -1;
        public int n84TFkA9 = -1;
        public int bsO5Vo = -1;
        public int sMxPLer = -1;
        public int c1pvtY = -1;
        public float eImdmIyv = 0.5f;
        public float mK94T = 0.5f;
        public String eTQUrp = null;
        public int nyeBEo = -1;
        public int wtGiK9b = 0;
        public float jdF33N = 0.0f;
        public int gA0EO = -1;
        public int fk0tr = -1;
        public int z3luKc = -1;
        public int egsKh = 0;
        public int ceTXybVl = 0;
        public int d3penA = 0;
        public int f4bPf = 0;
        public int myMyVU = 0;
        public int sgXstV = 0;
        public int ydGaB1bU = 0;
        public int aNB31q = Integer.MIN_VALUE;
        public int fIz14cTt = Integer.MIN_VALUE;
        public int sVizei = Integer.MIN_VALUE;
        public int m7KrVcu = Integer.MIN_VALUE;
        public int rrOpSI = Integer.MIN_VALUE;
        public int hOK23P5 = Integer.MIN_VALUE;
        public int yiLiUsMh = Integer.MIN_VALUE;
        public float gOqrBax = -1.0f;
        public float bzHsCEa = -1.0f;
        public int jNLC3lHE = 0;
        public int kOOHmYh = 0;
        public int wZvYQ = 0;
        public int akPTh9t = 0;
        public int oqgjooY = 0;
        public int htsFy = 0;
        public int dhljW = 0;
        public int pXVfQS = 0;
        public float baBvqf = 1.0f;
        public float zlPyDfl = 1.0f;
        public int oFBLnx7 = -1;
        public int gbFHS2 = 0;
        public int supclA = -1;
        public boolean ajI4U = false;
        public boolean yRhi0ouT = false;
        public boolean iQPti = true;
        public int rCZ0V = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            pGHyP = sparseIntArray;
            sparseIntArray.append(XbU7b.Layout_layout_constraintLeft_toLeftOf, 24);
            pGHyP.append(XbU7b.Layout_layout_constraintLeft_toRightOf, 25);
            pGHyP.append(XbU7b.Layout_layout_constraintRight_toLeftOf, 28);
            pGHyP.append(XbU7b.Layout_layout_constraintRight_toRightOf, 29);
            pGHyP.append(XbU7b.Layout_layout_constraintTop_toTopOf, 35);
            pGHyP.append(XbU7b.Layout_layout_constraintTop_toBottomOf, 34);
            pGHyP.append(XbU7b.Layout_layout_constraintBottom_toTopOf, 4);
            pGHyP.append(XbU7b.Layout_layout_constraintBottom_toBottomOf, 3);
            pGHyP.append(XbU7b.Layout_layout_constraintBaseline_toBaselineOf, 1);
            pGHyP.append(XbU7b.Layout_layout_editor_absoluteX, 6);
            pGHyP.append(XbU7b.Layout_layout_editor_absoluteY, 7);
            pGHyP.append(XbU7b.Layout_layout_constraintGuide_begin, 17);
            pGHyP.append(XbU7b.Layout_layout_constraintGuide_end, 18);
            pGHyP.append(XbU7b.Layout_layout_constraintGuide_percent, 19);
            pGHyP.append(XbU7b.Layout_guidelineUseRtl, 90);
            pGHyP.append(XbU7b.Layout_android_orientation, 26);
            pGHyP.append(XbU7b.Layout_layout_constraintStart_toEndOf, 31);
            pGHyP.append(XbU7b.Layout_layout_constraintStart_toStartOf, 32);
            pGHyP.append(XbU7b.Layout_layout_constraintEnd_toStartOf, 10);
            pGHyP.append(XbU7b.Layout_layout_constraintEnd_toEndOf, 9);
            pGHyP.append(XbU7b.Layout_layout_goneMarginLeft, 13);
            pGHyP.append(XbU7b.Layout_layout_goneMarginTop, 16);
            pGHyP.append(XbU7b.Layout_layout_goneMarginRight, 14);
            pGHyP.append(XbU7b.Layout_layout_goneMarginBottom, 11);
            pGHyP.append(XbU7b.Layout_layout_goneMarginStart, 15);
            pGHyP.append(XbU7b.Layout_layout_goneMarginEnd, 12);
            pGHyP.append(XbU7b.Layout_layout_constraintVertical_weight, 38);
            pGHyP.append(XbU7b.Layout_layout_constraintHorizontal_weight, 37);
            pGHyP.append(XbU7b.Layout_layout_constraintHorizontal_chainStyle, 39);
            pGHyP.append(XbU7b.Layout_layout_constraintVertical_chainStyle, 40);
            pGHyP.append(XbU7b.Layout_layout_constraintHorizontal_bias, 20);
            pGHyP.append(XbU7b.Layout_layout_constraintVertical_bias, 36);
            pGHyP.append(XbU7b.Layout_layout_constraintDimensionRatio, 5);
            pGHyP.append(XbU7b.Layout_layout_constraintLeft_creator, 91);
            pGHyP.append(XbU7b.Layout_layout_constraintTop_creator, 91);
            pGHyP.append(XbU7b.Layout_layout_constraintRight_creator, 91);
            pGHyP.append(XbU7b.Layout_layout_constraintBottom_creator, 91);
            pGHyP.append(XbU7b.Layout_layout_constraintBaseline_creator, 91);
            pGHyP.append(XbU7b.Layout_android_layout_marginLeft, 23);
            pGHyP.append(XbU7b.Layout_android_layout_marginRight, 27);
            pGHyP.append(XbU7b.Layout_android_layout_marginStart, 30);
            pGHyP.append(XbU7b.Layout_android_layout_marginEnd, 8);
            pGHyP.append(XbU7b.Layout_android_layout_marginTop, 33);
            pGHyP.append(XbU7b.Layout_android_layout_marginBottom, 2);
            pGHyP.append(XbU7b.Layout_android_layout_width, 22);
            pGHyP.append(XbU7b.Layout_android_layout_height, 21);
            pGHyP.append(XbU7b.Layout_layout_constraintWidth, 41);
            pGHyP.append(XbU7b.Layout_layout_constraintHeight, 42);
            pGHyP.append(XbU7b.Layout_layout_constrainedWidth, 41);
            pGHyP.append(XbU7b.Layout_layout_constrainedHeight, 42);
            pGHyP.append(XbU7b.Layout_layout_wrapBehaviorInParent, 76);
            pGHyP.append(XbU7b.Layout_layout_constraintCircle, 61);
            pGHyP.append(XbU7b.Layout_layout_constraintCircleRadius, 62);
            pGHyP.append(XbU7b.Layout_layout_constraintCircleAngle, 63);
            pGHyP.append(XbU7b.Layout_layout_constraintWidth_percent, 69);
            pGHyP.append(XbU7b.Layout_layout_constraintHeight_percent, 70);
            pGHyP.append(XbU7b.Layout_chainUseRtl, 71);
            pGHyP.append(XbU7b.Layout_barrierDirection, 72);
            pGHyP.append(XbU7b.Layout_barrierMargin, 73);
            pGHyP.append(XbU7b.Layout_constraint_referenced_ids, 74);
            pGHyP.append(XbU7b.Layout_barrierAllowsGoneWidgets, 75);
        }

        public void aXYSYCVY(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, XbU7b.Layout);
            this.aXYSYCVY = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = pGHyP.get(index);
                switch (i11) {
                    case 1:
                        this.jAM6dcNA = RFQ3AA8.d3penA(typedArrayObtainStyledAttributes, index, this.jAM6dcNA);
                        break;
                    case 2:
                        this.f4bPf = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4bPf);
                        break;
                    case 3:
                        this.rJCQt16 = RFQ3AA8.d3penA(typedArrayObtainStyledAttributes, index, this.rJCQt16);
                        break;
                    case 4:
                        this.mTWLV = RFQ3AA8.d3penA(typedArrayObtainStyledAttributes, index, this.mTWLV);
                        break;
                    case 5:
                        this.eTQUrp = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.gA0EO = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.gA0EO);
                        break;
                    case 7:
                        this.fk0tr = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.fk0tr);
                        break;
                    case 8:
                        this.myMyVU = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.myMyVU);
                        break;
                    case 9:
                        this.c1pvtY = RFQ3AA8.d3penA(typedArrayObtainStyledAttributes, index, this.c1pvtY);
                        break;
                    case 10:
                        this.sMxPLer = RFQ3AA8.d3penA(typedArrayObtainStyledAttributes, index, this.sMxPLer);
                        break;
                    case 11:
                        this.m7KrVcu = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.m7KrVcu);
                        break;
                    case 12:
                        this.rrOpSI = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.rrOpSI);
                        break;
                    case 13:
                        this.aNB31q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.aNB31q);
                        break;
                    case 14:
                        this.sVizei = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.sVizei);
                        break;
                    case 15:
                        this.hOK23P5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.hOK23P5);
                        break;
                    case 16:
                        this.fIz14cTt = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.fIz14cTt);
                        break;
                    case 17:
                        this.osx7Pl0E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.osx7Pl0E);
                        break;
                    case 18:
                        this.dUI84 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.dUI84);
                        break;
                    case 19:
                        this.oZ7qYn = typedArrayObtainStyledAttributes.getFloat(index, this.oZ7qYn);
                        break;
                    case 20:
                        this.eImdmIyv = typedArrayObtainStyledAttributes.getFloat(index, this.eImdmIyv);
                        break;
                    case 21:
                        this.ivfTYNl = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.ivfTYNl);
                        break;
                    case 22:
                        this.zDWsfFRp = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.zDWsfFRp);
                        break;
                    case 23:
                        this.egsKh = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.egsKh);
                        break;
                    case 24:
                        this.zPJpxWz = RFQ3AA8.d3penA(typedArrayObtainStyledAttributes, index, this.zPJpxWz);
                        break;
                    case 25:
                        this.qLLw0g = RFQ3AA8.d3penA(typedArrayObtainStyledAttributes, index, this.qLLw0g);
                        break;
                    case 26:
                        this.z3luKc = typedArrayObtainStyledAttributes.getInt(index, this.z3luKc);
                        break;
                    case 27:
                        this.ceTXybVl = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.ceTXybVl);
                        break;
                    case 28:
                        this.q1ORKN = RFQ3AA8.d3penA(typedArrayObtainStyledAttributes, index, this.q1ORKN);
                        break;
                    case 29:
                        this.uTIfLNK0 = RFQ3AA8.d3penA(typedArrayObtainStyledAttributes, index, this.uTIfLNK0);
                        break;
                    case 30:
                        this.sgXstV = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.sgXstV);
                        break;
                    case 31:
                        this.n84TFkA9 = RFQ3AA8.d3penA(typedArrayObtainStyledAttributes, index, this.n84TFkA9);
                        break;
                    case 32:
                        this.bsO5Vo = RFQ3AA8.d3penA(typedArrayObtainStyledAttributes, index, this.bsO5Vo);
                        break;
                    case 33:
                        this.d3penA = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.d3penA);
                        break;
                    case 34:
                        this.yxejkub = RFQ3AA8.d3penA(typedArrayObtainStyledAttributes, index, this.yxejkub);
                        break;
                    case 35:
                        this.uYRSwDm = RFQ3AA8.d3penA(typedArrayObtainStyledAttributes, index, this.uYRSwDm);
                        break;
                    case 36:
                        this.mK94T = typedArrayObtainStyledAttributes.getFloat(index, this.mK94T);
                        break;
                    case 37:
                        this.bzHsCEa = typedArrayObtainStyledAttributes.getFloat(index, this.bzHsCEa);
                        break;
                    case 38:
                        this.gOqrBax = typedArrayObtainStyledAttributes.getFloat(index, this.gOqrBax);
                        break;
                    case 39:
                        this.jNLC3lHE = typedArrayObtainStyledAttributes.getInt(index, this.jNLC3lHE);
                        break;
                    case 40:
                        this.kOOHmYh = typedArrayObtainStyledAttributes.getInt(index, this.kOOHmYh);
                        break;
                    case 41:
                        RFQ3AA8.f4bPf(this, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        RFQ3AA8.f4bPf(this, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i11) {
                            case 61:
                                this.nyeBEo = RFQ3AA8.d3penA(typedArrayObtainStyledAttributes, index, this.nyeBEo);
                                break;
                            case 62:
                                this.wtGiK9b = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.wtGiK9b);
                                break;
                            case 63:
                                this.jdF33N = typedArrayObtainStyledAttributes.getFloat(index, this.jdF33N);
                                break;
                            default:
                                switch (i11) {
                                    case 69:
                                        this.baBvqf = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.zlPyDfl = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        break;
                                    case 72:
                                        this.oFBLnx7 = typedArrayObtainStyledAttributes.getInt(index, this.oFBLnx7);
                                        break;
                                    case 73:
                                        this.gbFHS2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.gbFHS2);
                                        break;
                                    case 74:
                                        this.qCP0O = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.iQPti = typedArrayObtainStyledAttributes.getBoolean(index, this.iQPti);
                                        break;
                                    case 76:
                                        this.rCZ0V = typedArrayObtainStyledAttributes.getInt(index, this.rCZ0V);
                                        break;
                                    case 77:
                                        this.rtsRj = RFQ3AA8.d3penA(typedArrayObtainStyledAttributes, index, this.rtsRj);
                                        break;
                                    case 78:
                                        this.oyaOvpOs = RFQ3AA8.d3penA(typedArrayObtainStyledAttributes, index, this.oyaOvpOs);
                                        break;
                                    case 79:
                                        this.yiLiUsMh = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.yiLiUsMh);
                                        break;
                                    case 80:
                                        this.ydGaB1bU = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.ydGaB1bU);
                                        break;
                                    case 81:
                                        this.wZvYQ = typedArrayObtainStyledAttributes.getInt(index, this.wZvYQ);
                                        break;
                                    case 82:
                                        this.akPTh9t = typedArrayObtainStyledAttributes.getInt(index, this.akPTh9t);
                                        break;
                                    case 83:
                                        this.htsFy = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.htsFy);
                                        break;
                                    case 84:
                                        this.oqgjooY = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.oqgjooY);
                                        break;
                                    case 85:
                                        this.pXVfQS = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.pXVfQS);
                                        break;
                                    case 86:
                                        this.dhljW = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.dhljW);
                                        break;
                                    case 87:
                                        this.ajI4U = typedArrayObtainStyledAttributes.getBoolean(index, this.ajI4U);
                                        break;
                                    case 88:
                                        this.yRhi0ouT = typedArrayObtainStyledAttributes.getBoolean(index, this.yRhi0ouT);
                                        break;
                                    case 89:
                                        this.e13FQ6 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.rjljd6i = typedArrayObtainStyledAttributes.getBoolean(index, this.rjljd6i);
                                        break;
                                    case 91:
                                        Integer.toHexString(index);
                                        pGHyP.get(index);
                                        break;
                                    default:
                                        Integer.toHexString(index);
                                        pGHyP.get(index);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public void eszJ2B0a(AAnYcst aAnYcst) {
            this.eszJ2B0a = aAnYcst.eszJ2B0a;
            this.zDWsfFRp = aAnYcst.zDWsfFRp;
            this.aXYSYCVY = aAnYcst.aXYSYCVY;
            this.ivfTYNl = aAnYcst.ivfTYNl;
            this.osx7Pl0E = aAnYcst.osx7Pl0E;
            this.dUI84 = aAnYcst.dUI84;
            this.oZ7qYn = aAnYcst.oZ7qYn;
            this.rjljd6i = aAnYcst.rjljd6i;
            this.zPJpxWz = aAnYcst.zPJpxWz;
            this.qLLw0g = aAnYcst.qLLw0g;
            this.q1ORKN = aAnYcst.q1ORKN;
            this.uTIfLNK0 = aAnYcst.uTIfLNK0;
            this.uYRSwDm = aAnYcst.uYRSwDm;
            this.yxejkub = aAnYcst.yxejkub;
            this.mTWLV = aAnYcst.mTWLV;
            this.rJCQt16 = aAnYcst.rJCQt16;
            this.jAM6dcNA = aAnYcst.jAM6dcNA;
            this.rtsRj = aAnYcst.rtsRj;
            this.oyaOvpOs = aAnYcst.oyaOvpOs;
            this.n84TFkA9 = aAnYcst.n84TFkA9;
            this.bsO5Vo = aAnYcst.bsO5Vo;
            this.sMxPLer = aAnYcst.sMxPLer;
            this.c1pvtY = aAnYcst.c1pvtY;
            this.eImdmIyv = aAnYcst.eImdmIyv;
            this.mK94T = aAnYcst.mK94T;
            this.eTQUrp = aAnYcst.eTQUrp;
            this.nyeBEo = aAnYcst.nyeBEo;
            this.wtGiK9b = aAnYcst.wtGiK9b;
            this.jdF33N = aAnYcst.jdF33N;
            this.gA0EO = aAnYcst.gA0EO;
            this.fk0tr = aAnYcst.fk0tr;
            this.z3luKc = aAnYcst.z3luKc;
            this.egsKh = aAnYcst.egsKh;
            this.ceTXybVl = aAnYcst.ceTXybVl;
            this.d3penA = aAnYcst.d3penA;
            this.f4bPf = aAnYcst.f4bPf;
            this.myMyVU = aAnYcst.myMyVU;
            this.sgXstV = aAnYcst.sgXstV;
            this.ydGaB1bU = aAnYcst.ydGaB1bU;
            this.aNB31q = aAnYcst.aNB31q;
            this.fIz14cTt = aAnYcst.fIz14cTt;
            this.sVizei = aAnYcst.sVizei;
            this.m7KrVcu = aAnYcst.m7KrVcu;
            this.rrOpSI = aAnYcst.rrOpSI;
            this.hOK23P5 = aAnYcst.hOK23P5;
            this.yiLiUsMh = aAnYcst.yiLiUsMh;
            this.gOqrBax = aAnYcst.gOqrBax;
            this.bzHsCEa = aAnYcst.bzHsCEa;
            this.jNLC3lHE = aAnYcst.jNLC3lHE;
            this.kOOHmYh = aAnYcst.kOOHmYh;
            this.wZvYQ = aAnYcst.wZvYQ;
            this.akPTh9t = aAnYcst.akPTh9t;
            this.oqgjooY = aAnYcst.oqgjooY;
            this.htsFy = aAnYcst.htsFy;
            this.dhljW = aAnYcst.dhljW;
            this.pXVfQS = aAnYcst.pXVfQS;
            this.baBvqf = aAnYcst.baBvqf;
            this.zlPyDfl = aAnYcst.zlPyDfl;
            this.oFBLnx7 = aAnYcst.oFBLnx7;
            this.gbFHS2 = aAnYcst.gbFHS2;
            this.supclA = aAnYcst.supclA;
            this.e13FQ6 = aAnYcst.e13FQ6;
            int[] iArr = aAnYcst.cn2fu;
            if (iArr == null || aAnYcst.qCP0O != null) {
                this.cn2fu = null;
            } else {
                this.cn2fu = Arrays.copyOf(iArr, iArr.length);
            }
            this.qCP0O = aAnYcst.qCP0O;
            this.ajI4U = aAnYcst.ajI4U;
            this.yRhi0ouT = aAnYcst.yRhi0ouT;
            this.iQPti = aAnYcst.iQPti;
            this.rCZ0V = aAnYcst.rCZ0V;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public boolean eszJ2B0a = false;
        public int aXYSYCVY = 0;
        public int eLbhX59K = 0;
        public float zDWsfFRp = 1.0f;
        public float ivfTYNl = Float.NaN;

        public void aXYSYCVY(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, XbU7b.PropertySet);
            this.eszJ2B0a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == XbU7b.PropertySet_android_alpha) {
                    this.zDWsfFRp = typedArrayObtainStyledAttributes.getFloat(index, this.zDWsfFRp);
                } else if (index == XbU7b.PropertySet_android_visibility) {
                    this.aXYSYCVY = typedArrayObtainStyledAttributes.getInt(index, this.aXYSYCVY);
                    this.aXYSYCVY = RFQ3AA8.oZ7qYn[this.aXYSYCVY];
                } else if (index == XbU7b.PropertySet_visibilityMode) {
                    this.eLbhX59K = typedArrayObtainStyledAttributes.getInt(index, this.eLbhX59K);
                } else if (index == XbU7b.PropertySet_motionProgress) {
                    this.ivfTYNl = typedArrayObtainStyledAttributes.getFloat(index, this.ivfTYNl);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public void eszJ2B0a(LNd998w lNd998w) {
            this.eszJ2B0a = lNd998w.eszJ2B0a;
            this.aXYSYCVY = lNd998w.aXYSYCVY;
            this.zDWsfFRp = lNd998w.zDWsfFRp;
            this.ivfTYNl = lNd998w.ivfTYNl;
            this.eLbhX59K = lNd998w.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public String aXYSYCVY;
        public int eszJ2B0a;
        public C0574MY3jR oZ7qYn;
        public final LNd998w eLbhX59K = new LNd998w();
        public final C0575RFQ3AA8 zDWsfFRp = new C0575RFQ3AA8();
        public final AAnYcst ivfTYNl = new AAnYcst();
        public final N1vNRFSd osx7Pl0E = new N1vNRFSd();
        public HashMap dUI84 = new HashMap();

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes7.dex */
        public static class C0574MY3jR {
            public int[] eszJ2B0a = new int[10];
            public int[] aXYSYCVY = new int[10];
            public int eLbhX59K = 0;
            public int[] zDWsfFRp = new int[10];
            public float[] ivfTYNl = new float[10];
            public int osx7Pl0E = 0;
            public int[] dUI84 = new int[5];
            public String[] oZ7qYn = new String[5];
            public int rjljd6i = 0;
            public int[] zPJpxWz = new int[4];
            public boolean[] qLLw0g = new boolean[4];
            public int q1ORKN = 0;

            public void aXYSYCVY(int i10, int i11) {
                int i12 = this.eLbhX59K;
                int[] iArr = this.eszJ2B0a;
                if (i12 >= iArr.length) {
                    this.eszJ2B0a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.aXYSYCVY;
                    this.aXYSYCVY = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.eszJ2B0a;
                int i13 = this.eLbhX59K;
                iArr3[i13] = i10;
                int[] iArr4 = this.aXYSYCVY;
                this.eLbhX59K = i13 + 1;
                iArr4[i13] = i11;
            }

            public void eLbhX59K(int i10, String str) {
                int i11 = this.rjljd6i;
                int[] iArr = this.dUI84;
                if (i11 >= iArr.length) {
                    this.dUI84 = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.oZ7qYn;
                    this.oZ7qYn = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.dUI84;
                int i12 = this.rjljd6i;
                iArr2[i12] = i10;
                String[] strArr2 = this.oZ7qYn;
                this.rjljd6i = i12 + 1;
                strArr2[i12] = str;
            }

            public void eszJ2B0a(int i10, float f10) {
                int i11 = this.osx7Pl0E;
                int[] iArr = this.zDWsfFRp;
                if (i11 >= iArr.length) {
                    this.zDWsfFRp = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.ivfTYNl;
                    this.ivfTYNl = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.zDWsfFRp;
                int i12 = this.osx7Pl0E;
                iArr2[i12] = i10;
                float[] fArr2 = this.ivfTYNl;
                this.osx7Pl0E = i12 + 1;
                fArr2[i12] = f10;
            }

            public void ivfTYNl(MY3jR mY3jR) {
                for (int i10 = 0; i10 < this.eLbhX59K; i10++) {
                    RFQ3AA8.rrOpSI(mY3jR, this.eszJ2B0a[i10], this.aXYSYCVY[i10]);
                }
                for (int i11 = 0; i11 < this.osx7Pl0E; i11++) {
                    RFQ3AA8.m7KrVcu(mY3jR, this.zDWsfFRp[i11], this.ivfTYNl[i11]);
                }
                for (int i12 = 0; i12 < this.rjljd6i; i12++) {
                    RFQ3AA8.hOK23P5(mY3jR, this.dUI84[i12], this.oZ7qYn[i12]);
                }
                for (int i13 = 0; i13 < this.q1ORKN; i13++) {
                    RFQ3AA8.yiLiUsMh(mY3jR, this.zPJpxWz[i13], this.qLLw0g[i13]);
                }
            }

            public void zDWsfFRp(int i10, boolean z10) {
                int i11 = this.q1ORKN;
                int[] iArr = this.zPJpxWz;
                if (i11 >= iArr.length) {
                    this.zPJpxWz = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.qLLw0g;
                    this.qLLw0g = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.zPJpxWz;
                int i12 = this.q1ORKN;
                iArr2[i12] = i10;
                boolean[] zArr2 = this.qLLw0g;
                this.q1ORKN = i12 + 1;
                zArr2[i12] = z10;
            }
        }

        public final void dUI84(int i10, ConstraintLayout.LayoutParams layoutParams) {
            this.eszJ2B0a = i10;
            AAnYcst aAnYcst = this.ivfTYNl;
            aAnYcst.zPJpxWz = layoutParams.ivfTYNl;
            aAnYcst.qLLw0g = layoutParams.osx7Pl0E;
            aAnYcst.q1ORKN = layoutParams.dUI84;
            aAnYcst.uTIfLNK0 = layoutParams.oZ7qYn;
            aAnYcst.uYRSwDm = layoutParams.rjljd6i;
            aAnYcst.yxejkub = layoutParams.zPJpxWz;
            aAnYcst.mTWLV = layoutParams.qLLw0g;
            aAnYcst.rJCQt16 = layoutParams.q1ORKN;
            aAnYcst.jAM6dcNA = layoutParams.uTIfLNK0;
            aAnYcst.rtsRj = layoutParams.uYRSwDm;
            aAnYcst.oyaOvpOs = layoutParams.yxejkub;
            aAnYcst.n84TFkA9 = layoutParams.rtsRj;
            aAnYcst.bsO5Vo = layoutParams.oyaOvpOs;
            aAnYcst.sMxPLer = layoutParams.n84TFkA9;
            aAnYcst.c1pvtY = layoutParams.bsO5Vo;
            aAnYcst.eImdmIyv = layoutParams.z3luKc;
            aAnYcst.mK94T = layoutParams.egsKh;
            aAnYcst.eTQUrp = layoutParams.ceTXybVl;
            aAnYcst.nyeBEo = layoutParams.mTWLV;
            aAnYcst.wtGiK9b = layoutParams.rJCQt16;
            aAnYcst.jdF33N = layoutParams.jAM6dcNA;
            aAnYcst.gA0EO = layoutParams.jNLC3lHE;
            aAnYcst.fk0tr = layoutParams.kOOHmYh;
            aAnYcst.z3luKc = layoutParams.wZvYQ;
            aAnYcst.oZ7qYn = layoutParams.eLbhX59K;
            aAnYcst.osx7Pl0E = layoutParams.eszJ2B0a;
            aAnYcst.dUI84 = layoutParams.aXYSYCVY;
            aAnYcst.zDWsfFRp = ((ViewGroup.MarginLayoutParams) layoutParams).width;
            aAnYcst.ivfTYNl = ((ViewGroup.MarginLayoutParams) layoutParams).height;
            aAnYcst.egsKh = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            aAnYcst.ceTXybVl = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            aAnYcst.d3penA = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            aAnYcst.f4bPf = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            aAnYcst.ydGaB1bU = layoutParams.jdF33N;
            aAnYcst.gOqrBax = layoutParams.sgXstV;
            aAnYcst.bzHsCEa = layoutParams.myMyVU;
            aAnYcst.kOOHmYh = layoutParams.aNB31q;
            aAnYcst.jNLC3lHE = layoutParams.ydGaB1bU;
            aAnYcst.ajI4U = layoutParams.akPTh9t;
            aAnYcst.yRhi0ouT = layoutParams.oqgjooY;
            aAnYcst.wZvYQ = layoutParams.fIz14cTt;
            aAnYcst.akPTh9t = layoutParams.sVizei;
            aAnYcst.oqgjooY = layoutParams.hOK23P5;
            aAnYcst.htsFy = layoutParams.yiLiUsMh;
            aAnYcst.dhljW = layoutParams.m7KrVcu;
            aAnYcst.pXVfQS = layoutParams.rrOpSI;
            aAnYcst.baBvqf = layoutParams.gOqrBax;
            aAnYcst.zlPyDfl = layoutParams.bzHsCEa;
            aAnYcst.e13FQ6 = layoutParams.htsFy;
            aAnYcst.fIz14cTt = layoutParams.c1pvtY;
            aAnYcst.m7KrVcu = layoutParams.mK94T;
            aAnYcst.aNB31q = layoutParams.sMxPLer;
            aAnYcst.sVizei = layoutParams.eImdmIyv;
            aAnYcst.hOK23P5 = layoutParams.eTQUrp;
            aAnYcst.rrOpSI = layoutParams.nyeBEo;
            aAnYcst.yiLiUsMh = layoutParams.wtGiK9b;
            aAnYcst.rCZ0V = layoutParams.dhljW;
            aAnYcst.myMyVU = layoutParams.getMarginEnd();
            this.ivfTYNl.sgXstV = layoutParams.getMarginStart();
        }

        public void ivfTYNl(ConstraintLayout.LayoutParams layoutParams) {
            AAnYcst aAnYcst = this.ivfTYNl;
            layoutParams.ivfTYNl = aAnYcst.zPJpxWz;
            layoutParams.osx7Pl0E = aAnYcst.qLLw0g;
            layoutParams.dUI84 = aAnYcst.q1ORKN;
            layoutParams.oZ7qYn = aAnYcst.uTIfLNK0;
            layoutParams.rjljd6i = aAnYcst.uYRSwDm;
            layoutParams.zPJpxWz = aAnYcst.yxejkub;
            layoutParams.qLLw0g = aAnYcst.mTWLV;
            layoutParams.q1ORKN = aAnYcst.rJCQt16;
            layoutParams.uTIfLNK0 = aAnYcst.jAM6dcNA;
            layoutParams.uYRSwDm = aAnYcst.rtsRj;
            layoutParams.yxejkub = aAnYcst.oyaOvpOs;
            layoutParams.rtsRj = aAnYcst.n84TFkA9;
            layoutParams.oyaOvpOs = aAnYcst.bsO5Vo;
            layoutParams.n84TFkA9 = aAnYcst.sMxPLer;
            layoutParams.bsO5Vo = aAnYcst.c1pvtY;
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = aAnYcst.egsKh;
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = aAnYcst.ceTXybVl;
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = aAnYcst.d3penA;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = aAnYcst.f4bPf;
            layoutParams.eTQUrp = aAnYcst.hOK23P5;
            layoutParams.nyeBEo = aAnYcst.rrOpSI;
            layoutParams.c1pvtY = aAnYcst.fIz14cTt;
            layoutParams.mK94T = aAnYcst.m7KrVcu;
            layoutParams.z3luKc = aAnYcst.eImdmIyv;
            layoutParams.egsKh = aAnYcst.mK94T;
            layoutParams.mTWLV = aAnYcst.nyeBEo;
            layoutParams.rJCQt16 = aAnYcst.wtGiK9b;
            layoutParams.jAM6dcNA = aAnYcst.jdF33N;
            layoutParams.ceTXybVl = aAnYcst.eTQUrp;
            layoutParams.jNLC3lHE = aAnYcst.gA0EO;
            layoutParams.kOOHmYh = aAnYcst.fk0tr;
            layoutParams.sgXstV = aAnYcst.gOqrBax;
            layoutParams.myMyVU = aAnYcst.bzHsCEa;
            layoutParams.aNB31q = aAnYcst.kOOHmYh;
            layoutParams.ydGaB1bU = aAnYcst.jNLC3lHE;
            layoutParams.akPTh9t = aAnYcst.ajI4U;
            layoutParams.oqgjooY = aAnYcst.yRhi0ouT;
            layoutParams.fIz14cTt = aAnYcst.wZvYQ;
            layoutParams.sVizei = aAnYcst.akPTh9t;
            layoutParams.hOK23P5 = aAnYcst.oqgjooY;
            layoutParams.yiLiUsMh = aAnYcst.htsFy;
            layoutParams.m7KrVcu = aAnYcst.dhljW;
            layoutParams.rrOpSI = aAnYcst.pXVfQS;
            layoutParams.gOqrBax = aAnYcst.baBvqf;
            layoutParams.bzHsCEa = aAnYcst.zlPyDfl;
            layoutParams.wZvYQ = aAnYcst.z3luKc;
            layoutParams.eLbhX59K = aAnYcst.oZ7qYn;
            layoutParams.eszJ2B0a = aAnYcst.osx7Pl0E;
            layoutParams.aXYSYCVY = aAnYcst.dUI84;
            ((ViewGroup.MarginLayoutParams) layoutParams).width = aAnYcst.zDWsfFRp;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = aAnYcst.ivfTYNl;
            String str = aAnYcst.e13FQ6;
            if (str != null) {
                layoutParams.htsFy = str;
            }
            layoutParams.dhljW = aAnYcst.rCZ0V;
            layoutParams.setMarginStart(aAnYcst.sgXstV);
            layoutParams.setMarginEnd(this.ivfTYNl.myMyVU);
            layoutParams.eLbhX59K();
        }

        public final void oZ7qYn(int i10, Constraints.LayoutParams layoutParams) {
            dUI84(i10, layoutParams);
            this.eLbhX59K.zDWsfFRp = layoutParams.cNOKsX;
            N1vNRFSd n1vNRFSd = this.osx7Pl0E;
            n1vNRFSd.aXYSYCVY = layoutParams.sgCXktTD;
            n1vNRFSd.eLbhX59K = layoutParams.pv6OM;
            n1vNRFSd.zDWsfFRp = layoutParams.nZaGFW;
            n1vNRFSd.ivfTYNl = layoutParams.rE2D9ww;
            n1vNRFSd.osx7Pl0E = layoutParams.oG3PNj;
            n1vNRFSd.dUI84 = layoutParams.gGesuy64;
            n1vNRFSd.oZ7qYn = layoutParams.jwHWK;
            n1vNRFSd.zPJpxWz = layoutParams.r5PETn;
            n1vNRFSd.qLLw0g = layoutParams.pfHToxF;
            n1vNRFSd.q1ORKN = layoutParams.o2Yc6s8;
            n1vNRFSd.uYRSwDm = layoutParams.aB0u11;
            n1vNRFSd.uTIfLNK0 = layoutParams.u4hrVG5i;
        }

        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public MY3jR clone() {
            MY3jR mY3jR = new MY3jR();
            mY3jR.ivfTYNl.eszJ2B0a(this.ivfTYNl);
            mY3jR.zDWsfFRp.eszJ2B0a(this.zDWsfFRp);
            mY3jR.eLbhX59K.eszJ2B0a(this.eLbhX59K);
            mY3jR.osx7Pl0E.eszJ2B0a(this.osx7Pl0E);
            mY3jR.eszJ2B0a = this.eszJ2B0a;
            mY3jR.oZ7qYn = this.oZ7qYn;
            return mY3jR;
        }

        public final void rjljd6i(ConstraintHelper constraintHelper, int i10, Constraints.LayoutParams layoutParams) {
            oZ7qYn(i10, layoutParams);
            if (constraintHelper instanceof Barrier) {
                AAnYcst aAnYcst = this.ivfTYNl;
                aAnYcst.supclA = 1;
                Barrier barrier = (Barrier) constraintHelper;
                aAnYcst.oFBLnx7 = barrier.getType();
                this.ivfTYNl.cn2fu = barrier.getReferencedIds();
                this.ivfTYNl.gbFHS2 = barrier.getMargin();
            }
        }

        public void zDWsfFRp(MY3jR mY3jR) {
            C0574MY3jR c0574MY3jR = this.oZ7qYn;
            if (c0574MY3jR != null) {
                c0574MY3jR.ivfTYNl(mY3jR);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd {
        public static SparseIntArray yxejkub;
        public boolean eszJ2B0a = false;
        public float aXYSYCVY = 0.0f;
        public float eLbhX59K = 0.0f;
        public float zDWsfFRp = 0.0f;
        public float ivfTYNl = 1.0f;
        public float osx7Pl0E = 1.0f;
        public float dUI84 = Float.NaN;
        public float oZ7qYn = Float.NaN;
        public int rjljd6i = -1;
        public float zPJpxWz = 0.0f;
        public float qLLw0g = 0.0f;
        public float q1ORKN = 0.0f;
        public boolean uTIfLNK0 = false;
        public float uYRSwDm = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            yxejkub = sparseIntArray;
            sparseIntArray.append(XbU7b.Transform_android_rotation, 1);
            yxejkub.append(XbU7b.Transform_android_rotationX, 2);
            yxejkub.append(XbU7b.Transform_android_rotationY, 3);
            yxejkub.append(XbU7b.Transform_android_scaleX, 4);
            yxejkub.append(XbU7b.Transform_android_scaleY, 5);
            yxejkub.append(XbU7b.Transform_android_transformPivotX, 6);
            yxejkub.append(XbU7b.Transform_android_transformPivotY, 7);
            yxejkub.append(XbU7b.Transform_android_translationX, 8);
            yxejkub.append(XbU7b.Transform_android_translationY, 9);
            yxejkub.append(XbU7b.Transform_android_translationZ, 10);
            yxejkub.append(XbU7b.Transform_android_elevation, 11);
            yxejkub.append(XbU7b.Transform_transformPivotTarget, 12);
        }

        public void aXYSYCVY(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, XbU7b.Transform);
            this.eszJ2B0a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (yxejkub.get(index)) {
                    case 1:
                        this.aXYSYCVY = typedArrayObtainStyledAttributes.getFloat(index, this.aXYSYCVY);
                        break;
                    case 2:
                        this.eLbhX59K = typedArrayObtainStyledAttributes.getFloat(index, this.eLbhX59K);
                        break;
                    case 3:
                        this.zDWsfFRp = typedArrayObtainStyledAttributes.getFloat(index, this.zDWsfFRp);
                        break;
                    case 4:
                        this.ivfTYNl = typedArrayObtainStyledAttributes.getFloat(index, this.ivfTYNl);
                        break;
                    case 5:
                        this.osx7Pl0E = typedArrayObtainStyledAttributes.getFloat(index, this.osx7Pl0E);
                        break;
                    case 6:
                        this.dUI84 = typedArrayObtainStyledAttributes.getDimension(index, this.dUI84);
                        break;
                    case 7:
                        this.oZ7qYn = typedArrayObtainStyledAttributes.getDimension(index, this.oZ7qYn);
                        break;
                    case 8:
                        this.zPJpxWz = typedArrayObtainStyledAttributes.getDimension(index, this.zPJpxWz);
                        break;
                    case 9:
                        this.qLLw0g = typedArrayObtainStyledAttributes.getDimension(index, this.qLLw0g);
                        break;
                    case 10:
                        this.q1ORKN = typedArrayObtainStyledAttributes.getDimension(index, this.q1ORKN);
                        break;
                    case 11:
                        this.uTIfLNK0 = true;
                        this.uYRSwDm = typedArrayObtainStyledAttributes.getDimension(index, this.uYRSwDm);
                        break;
                    case 12:
                        this.rjljd6i = RFQ3AA8.d3penA(typedArrayObtainStyledAttributes, index, this.rjljd6i);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public void eszJ2B0a(N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a = n1vNRFSd.eszJ2B0a;
            this.aXYSYCVY = n1vNRFSd.aXYSYCVY;
            this.eLbhX59K = n1vNRFSd.eLbhX59K;
            this.zDWsfFRp = n1vNRFSd.zDWsfFRp;
            this.ivfTYNl = n1vNRFSd.ivfTYNl;
            this.osx7Pl0E = n1vNRFSd.osx7Pl0E;
            this.dUI84 = n1vNRFSd.dUI84;
            this.oZ7qYn = n1vNRFSd.oZ7qYn;
            this.rjljd6i = n1vNRFSd.rjljd6i;
            this.zPJpxWz = n1vNRFSd.zPJpxWz;
            this.qLLw0g = n1vNRFSd.qLLw0g;
            this.q1ORKN = n1vNRFSd.q1ORKN;
            this.uTIfLNK0 = n1vNRFSd.uTIfLNK0;
            this.uYRSwDm = n1vNRFSd.uYRSwDm;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C0575RFQ3AA8 {
        public static SparseIntArray yxejkub;
        public boolean eszJ2B0a = false;
        public int aXYSYCVY = -1;
        public int eLbhX59K = 0;
        public String zDWsfFRp = null;
        public int ivfTYNl = -1;
        public int osx7Pl0E = 0;
        public float dUI84 = Float.NaN;
        public int oZ7qYn = -1;
        public float rjljd6i = Float.NaN;
        public float zPJpxWz = Float.NaN;
        public int qLLw0g = -1;
        public String q1ORKN = null;
        public int uTIfLNK0 = -3;
        public int uYRSwDm = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            yxejkub = sparseIntArray;
            sparseIntArray.append(XbU7b.Motion_motionPathRotate, 1);
            yxejkub.append(XbU7b.Motion_pathMotionArc, 2);
            yxejkub.append(XbU7b.Motion_transitionEasing, 3);
            yxejkub.append(XbU7b.Motion_drawPath, 4);
            yxejkub.append(XbU7b.Motion_animateRelativeTo, 5);
            yxejkub.append(XbU7b.Motion_animateCircleAngleTo, 6);
            yxejkub.append(XbU7b.Motion_motionStagger, 7);
            yxejkub.append(XbU7b.Motion_quantizeMotionSteps, 8);
            yxejkub.append(XbU7b.Motion_quantizeMotionPhase, 9);
            yxejkub.append(XbU7b.Motion_quantizeMotionInterpolator, 10);
        }

        public void aXYSYCVY(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, XbU7b.Motion);
            this.eszJ2B0a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (yxejkub.get(index)) {
                    case 1:
                        this.rjljd6i = typedArrayObtainStyledAttributes.getFloat(index, this.rjljd6i);
                        break;
                    case 2:
                        this.ivfTYNl = typedArrayObtainStyledAttributes.getInt(index, this.ivfTYNl);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.zDWsfFRp = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.zDWsfFRp = gyka8qtx.RFQ3AA8.eLbhX59K[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.osx7Pl0E = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.aXYSYCVY = RFQ3AA8.d3penA(typedArrayObtainStyledAttributes, index, this.aXYSYCVY);
                        break;
                    case 6:
                        this.eLbhX59K = typedArrayObtainStyledAttributes.getInteger(index, this.eLbhX59K);
                        break;
                    case 7:
                        this.dUI84 = typedArrayObtainStyledAttributes.getFloat(index, this.dUI84);
                        break;
                    case 8:
                        this.qLLw0g = typedArrayObtainStyledAttributes.getInteger(index, this.qLLw0g);
                        break;
                    case 9:
                        this.zPJpxWz = typedArrayObtainStyledAttributes.getFloat(index, this.zPJpxWz);
                        break;
                    case 10:
                        int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i11 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.uYRSwDm = resourceId;
                            if (resourceId != -1) {
                                this.uTIfLNK0 = -2;
                            }
                        } else if (i11 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.q1ORKN = string;
                            if (string.indexOf("/") > 0) {
                                this.uYRSwDm = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.uTIfLNK0 = -2;
                            } else {
                                this.uTIfLNK0 = -1;
                            }
                        } else {
                            this.uTIfLNK0 = typedArrayObtainStyledAttributes.getInteger(index, this.uYRSwDm);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public void eszJ2B0a(C0575RFQ3AA8 c0575rfq3aa8) {
            this.eszJ2B0a = c0575rfq3aa8.eszJ2B0a;
            this.aXYSYCVY = c0575rfq3aa8.aXYSYCVY;
            this.zDWsfFRp = c0575rfq3aa8.zDWsfFRp;
            this.ivfTYNl = c0575rfq3aa8.ivfTYNl;
            this.osx7Pl0E = c0575rfq3aa8.osx7Pl0E;
            this.rjljd6i = c0575rfq3aa8.rjljd6i;
            this.dUI84 = c0575rfq3aa8.dUI84;
            this.oZ7qYn = c0575rfq3aa8.oZ7qYn;
        }
    }

    static {
        rjljd6i.append(XbU7b.Constraint_layout_constraintLeft_toLeftOf, 25);
        rjljd6i.append(XbU7b.Constraint_layout_constraintLeft_toRightOf, 26);
        rjljd6i.append(XbU7b.Constraint_layout_constraintRight_toLeftOf, 29);
        rjljd6i.append(XbU7b.Constraint_layout_constraintRight_toRightOf, 30);
        rjljd6i.append(XbU7b.Constraint_layout_constraintTop_toTopOf, 36);
        rjljd6i.append(XbU7b.Constraint_layout_constraintTop_toBottomOf, 35);
        rjljd6i.append(XbU7b.Constraint_layout_constraintBottom_toTopOf, 4);
        rjljd6i.append(XbU7b.Constraint_layout_constraintBottom_toBottomOf, 3);
        rjljd6i.append(XbU7b.Constraint_layout_constraintBaseline_toBaselineOf, 1);
        rjljd6i.append(XbU7b.Constraint_layout_constraintBaseline_toTopOf, 91);
        rjljd6i.append(XbU7b.Constraint_layout_constraintBaseline_toBottomOf, 92);
        rjljd6i.append(XbU7b.Constraint_layout_editor_absoluteX, 6);
        rjljd6i.append(XbU7b.Constraint_layout_editor_absoluteY, 7);
        rjljd6i.append(XbU7b.Constraint_layout_constraintGuide_begin, 17);
        rjljd6i.append(XbU7b.Constraint_layout_constraintGuide_end, 18);
        rjljd6i.append(XbU7b.Constraint_layout_constraintGuide_percent, 19);
        rjljd6i.append(XbU7b.Constraint_guidelineUseRtl, 99);
        rjljd6i.append(XbU7b.Constraint_android_orientation, 27);
        rjljd6i.append(XbU7b.Constraint_layout_constraintStart_toEndOf, 32);
        rjljd6i.append(XbU7b.Constraint_layout_constraintStart_toStartOf, 33);
        rjljd6i.append(XbU7b.Constraint_layout_constraintEnd_toStartOf, 10);
        rjljd6i.append(XbU7b.Constraint_layout_constraintEnd_toEndOf, 9);
        rjljd6i.append(XbU7b.Constraint_layout_goneMarginLeft, 13);
        rjljd6i.append(XbU7b.Constraint_layout_goneMarginTop, 16);
        rjljd6i.append(XbU7b.Constraint_layout_goneMarginRight, 14);
        rjljd6i.append(XbU7b.Constraint_layout_goneMarginBottom, 11);
        rjljd6i.append(XbU7b.Constraint_layout_goneMarginStart, 15);
        rjljd6i.append(XbU7b.Constraint_layout_goneMarginEnd, 12);
        rjljd6i.append(XbU7b.Constraint_layout_constraintVertical_weight, 40);
        rjljd6i.append(XbU7b.Constraint_layout_constraintHorizontal_weight, 39);
        rjljd6i.append(XbU7b.Constraint_layout_constraintHorizontal_chainStyle, 41);
        rjljd6i.append(XbU7b.Constraint_layout_constraintVertical_chainStyle, 42);
        rjljd6i.append(XbU7b.Constraint_layout_constraintHorizontal_bias, 20);
        rjljd6i.append(XbU7b.Constraint_layout_constraintVertical_bias, 37);
        rjljd6i.append(XbU7b.Constraint_layout_constraintDimensionRatio, 5);
        rjljd6i.append(XbU7b.Constraint_layout_constraintLeft_creator, 87);
        rjljd6i.append(XbU7b.Constraint_layout_constraintTop_creator, 87);
        rjljd6i.append(XbU7b.Constraint_layout_constraintRight_creator, 87);
        rjljd6i.append(XbU7b.Constraint_layout_constraintBottom_creator, 87);
        rjljd6i.append(XbU7b.Constraint_layout_constraintBaseline_creator, 87);
        rjljd6i.append(XbU7b.Constraint_android_layout_marginLeft, 24);
        rjljd6i.append(XbU7b.Constraint_android_layout_marginRight, 28);
        rjljd6i.append(XbU7b.Constraint_android_layout_marginStart, 31);
        rjljd6i.append(XbU7b.Constraint_android_layout_marginEnd, 8);
        rjljd6i.append(XbU7b.Constraint_android_layout_marginTop, 34);
        rjljd6i.append(XbU7b.Constraint_android_layout_marginBottom, 2);
        rjljd6i.append(XbU7b.Constraint_android_layout_width, 23);
        rjljd6i.append(XbU7b.Constraint_android_layout_height, 21);
        rjljd6i.append(XbU7b.Constraint_layout_constraintWidth, 95);
        rjljd6i.append(XbU7b.Constraint_layout_constraintHeight, 96);
        rjljd6i.append(XbU7b.Constraint_android_visibility, 22);
        rjljd6i.append(XbU7b.Constraint_android_alpha, 43);
        rjljd6i.append(XbU7b.Constraint_android_elevation, 44);
        rjljd6i.append(XbU7b.Constraint_android_rotationX, 45);
        rjljd6i.append(XbU7b.Constraint_android_rotationY, 46);
        rjljd6i.append(XbU7b.Constraint_android_rotation, 60);
        rjljd6i.append(XbU7b.Constraint_android_scaleX, 47);
        rjljd6i.append(XbU7b.Constraint_android_scaleY, 48);
        rjljd6i.append(XbU7b.Constraint_android_transformPivotX, 49);
        rjljd6i.append(XbU7b.Constraint_android_transformPivotY, 50);
        rjljd6i.append(XbU7b.Constraint_android_translationX, 51);
        rjljd6i.append(XbU7b.Constraint_android_translationY, 52);
        rjljd6i.append(XbU7b.Constraint_android_translationZ, 53);
        rjljd6i.append(XbU7b.Constraint_layout_constraintWidth_default, 54);
        rjljd6i.append(XbU7b.Constraint_layout_constraintHeight_default, 55);
        rjljd6i.append(XbU7b.Constraint_layout_constraintWidth_max, 56);
        rjljd6i.append(XbU7b.Constraint_layout_constraintHeight_max, 57);
        rjljd6i.append(XbU7b.Constraint_layout_constraintWidth_min, 58);
        rjljd6i.append(XbU7b.Constraint_layout_constraintHeight_min, 59);
        rjljd6i.append(XbU7b.Constraint_layout_constraintCircle, 61);
        rjljd6i.append(XbU7b.Constraint_layout_constraintCircleRadius, 62);
        rjljd6i.append(XbU7b.Constraint_layout_constraintCircleAngle, 63);
        rjljd6i.append(XbU7b.Constraint_animateRelativeTo, 64);
        rjljd6i.append(XbU7b.Constraint_transitionEasing, 65);
        rjljd6i.append(XbU7b.Constraint_drawPath, 66);
        rjljd6i.append(XbU7b.Constraint_transitionPathRotate, 67);
        rjljd6i.append(XbU7b.Constraint_motionStagger, 79);
        rjljd6i.append(XbU7b.Constraint_android_id, 38);
        rjljd6i.append(XbU7b.Constraint_motionProgress, 68);
        rjljd6i.append(XbU7b.Constraint_layout_constraintWidth_percent, 69);
        rjljd6i.append(XbU7b.Constraint_layout_constraintHeight_percent, 70);
        rjljd6i.append(XbU7b.Constraint_layout_wrapBehaviorInParent, 97);
        rjljd6i.append(XbU7b.Constraint_chainUseRtl, 71);
        rjljd6i.append(XbU7b.Constraint_barrierDirection, 72);
        rjljd6i.append(XbU7b.Constraint_barrierMargin, 73);
        rjljd6i.append(XbU7b.Constraint_constraint_referenced_ids, 74);
        rjljd6i.append(XbU7b.Constraint_barrierAllowsGoneWidgets, 75);
        rjljd6i.append(XbU7b.Constraint_pathMotionArc, 76);
        rjljd6i.append(XbU7b.Constraint_layout_constraintTag, 77);
        rjljd6i.append(XbU7b.Constraint_visibilityMode, 78);
        rjljd6i.append(XbU7b.Constraint_layout_constrainedWidth, 80);
        rjljd6i.append(XbU7b.Constraint_layout_constrainedHeight, 81);
        rjljd6i.append(XbU7b.Constraint_polarRelativeTo, 82);
        rjljd6i.append(XbU7b.Constraint_transformPivotTarget, 83);
        rjljd6i.append(XbU7b.Constraint_quantizeMotionSteps, 84);
        rjljd6i.append(XbU7b.Constraint_quantizeMotionPhase, 85);
        rjljd6i.append(XbU7b.Constraint_quantizeMotionInterpolator, 86);
        SparseIntArray sparseIntArray = zPJpxWz;
        int i10 = XbU7b.ConstraintOverride_layout_editor_absoluteY;
        sparseIntArray.append(i10, 6);
        zPJpxWz.append(i10, 7);
        zPJpxWz.append(XbU7b.ConstraintOverride_android_orientation, 27);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_goneMarginLeft, 13);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_goneMarginTop, 16);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_goneMarginRight, 14);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_goneMarginBottom, 11);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_goneMarginStart, 15);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_goneMarginEnd, 12);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintVertical_weight, 40);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintHorizontal_weight, 39);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintHorizontal_chainStyle, 41);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintVertical_chainStyle, 42);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintHorizontal_bias, 20);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintVertical_bias, 37);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintDimensionRatio, 5);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintLeft_creator, 87);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintTop_creator, 87);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintRight_creator, 87);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintBottom_creator, 87);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintBaseline_creator, 87);
        zPJpxWz.append(XbU7b.ConstraintOverride_android_layout_marginLeft, 24);
        zPJpxWz.append(XbU7b.ConstraintOverride_android_layout_marginRight, 28);
        zPJpxWz.append(XbU7b.ConstraintOverride_android_layout_marginStart, 31);
        zPJpxWz.append(XbU7b.ConstraintOverride_android_layout_marginEnd, 8);
        zPJpxWz.append(XbU7b.ConstraintOverride_android_layout_marginTop, 34);
        zPJpxWz.append(XbU7b.ConstraintOverride_android_layout_marginBottom, 2);
        zPJpxWz.append(XbU7b.ConstraintOverride_android_layout_width, 23);
        zPJpxWz.append(XbU7b.ConstraintOverride_android_layout_height, 21);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintWidth, 95);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintHeight, 96);
        zPJpxWz.append(XbU7b.ConstraintOverride_android_visibility, 22);
        zPJpxWz.append(XbU7b.ConstraintOverride_android_alpha, 43);
        zPJpxWz.append(XbU7b.ConstraintOverride_android_elevation, 44);
        zPJpxWz.append(XbU7b.ConstraintOverride_android_rotationX, 45);
        zPJpxWz.append(XbU7b.ConstraintOverride_android_rotationY, 46);
        zPJpxWz.append(XbU7b.ConstraintOverride_android_rotation, 60);
        zPJpxWz.append(XbU7b.ConstraintOverride_android_scaleX, 47);
        zPJpxWz.append(XbU7b.ConstraintOverride_android_scaleY, 48);
        zPJpxWz.append(XbU7b.ConstraintOverride_android_transformPivotX, 49);
        zPJpxWz.append(XbU7b.ConstraintOverride_android_transformPivotY, 50);
        zPJpxWz.append(XbU7b.ConstraintOverride_android_translationX, 51);
        zPJpxWz.append(XbU7b.ConstraintOverride_android_translationY, 52);
        zPJpxWz.append(XbU7b.ConstraintOverride_android_translationZ, 53);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintWidth_default, 54);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintHeight_default, 55);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintWidth_max, 56);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintHeight_max, 57);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintWidth_min, 58);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintHeight_min, 59);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintCircleRadius, 62);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintCircleAngle, 63);
        zPJpxWz.append(XbU7b.ConstraintOverride_animateRelativeTo, 64);
        zPJpxWz.append(XbU7b.ConstraintOverride_transitionEasing, 65);
        zPJpxWz.append(XbU7b.ConstraintOverride_drawPath, 66);
        zPJpxWz.append(XbU7b.ConstraintOverride_transitionPathRotate, 67);
        zPJpxWz.append(XbU7b.ConstraintOverride_motionStagger, 79);
        zPJpxWz.append(XbU7b.ConstraintOverride_android_id, 38);
        zPJpxWz.append(XbU7b.ConstraintOverride_motionTarget, 98);
        zPJpxWz.append(XbU7b.ConstraintOverride_motionProgress, 68);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintWidth_percent, 69);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintHeight_percent, 70);
        zPJpxWz.append(XbU7b.ConstraintOverride_chainUseRtl, 71);
        zPJpxWz.append(XbU7b.ConstraintOverride_barrierDirection, 72);
        zPJpxWz.append(XbU7b.ConstraintOverride_barrierMargin, 73);
        zPJpxWz.append(XbU7b.ConstraintOverride_constraint_referenced_ids, 74);
        zPJpxWz.append(XbU7b.ConstraintOverride_barrierAllowsGoneWidgets, 75);
        zPJpxWz.append(XbU7b.ConstraintOverride_pathMotionArc, 76);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constraintTag, 77);
        zPJpxWz.append(XbU7b.ConstraintOverride_visibilityMode, 78);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constrainedWidth, 80);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_constrainedHeight, 81);
        zPJpxWz.append(XbU7b.ConstraintOverride_polarRelativeTo, 82);
        zPJpxWz.append(XbU7b.ConstraintOverride_transformPivotTarget, 83);
        zPJpxWz.append(XbU7b.ConstraintOverride_quantizeMotionSteps, 84);
        zPJpxWz.append(XbU7b.ConstraintOverride_quantizeMotionPhase, 85);
        zPJpxWz.append(XbU7b.ConstraintOverride_quantizeMotionInterpolator, 86);
        zPJpxWz.append(XbU7b.ConstraintOverride_layout_wrapBehaviorInParent, 97);
    }

    public static void aNB31q(Context context, MY3jR mY3jR, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        MY3jR.C0574MY3jR c0574MY3jR = new MY3jR.C0574MY3jR();
        mY3jR.oZ7qYn = c0574MY3jR;
        mY3jR.zDWsfFRp.eszJ2B0a = false;
        mY3jR.ivfTYNl.aXYSYCVY = false;
        mY3jR.eLbhX59K.eszJ2B0a = false;
        mY3jR.osx7Pl0E.eszJ2B0a = false;
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            switch (zPJpxWz.get(index)) {
                case 2:
                    c0574MY3jR.aXYSYCVY(2, typedArray.getDimensionPixelSize(index, mY3jR.ivfTYNl.f4bPf));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Integer.toHexString(index);
                    rjljd6i.get(index);
                    break;
                case 5:
                    c0574MY3jR.eLbhX59K(5, typedArray.getString(index));
                    break;
                case 6:
                    c0574MY3jR.aXYSYCVY(6, typedArray.getDimensionPixelOffset(index, mY3jR.ivfTYNl.gA0EO));
                    break;
                case 7:
                    c0574MY3jR.aXYSYCVY(7, typedArray.getDimensionPixelOffset(index, mY3jR.ivfTYNl.fk0tr));
                    break;
                case 8:
                    c0574MY3jR.aXYSYCVY(8, typedArray.getDimensionPixelSize(index, mY3jR.ivfTYNl.myMyVU));
                    break;
                case 11:
                    c0574MY3jR.aXYSYCVY(11, typedArray.getDimensionPixelSize(index, mY3jR.ivfTYNl.m7KrVcu));
                    break;
                case 12:
                    c0574MY3jR.aXYSYCVY(12, typedArray.getDimensionPixelSize(index, mY3jR.ivfTYNl.rrOpSI));
                    break;
                case 13:
                    c0574MY3jR.aXYSYCVY(13, typedArray.getDimensionPixelSize(index, mY3jR.ivfTYNl.aNB31q));
                    break;
                case 14:
                    c0574MY3jR.aXYSYCVY(14, typedArray.getDimensionPixelSize(index, mY3jR.ivfTYNl.sVizei));
                    break;
                case 15:
                    c0574MY3jR.aXYSYCVY(15, typedArray.getDimensionPixelSize(index, mY3jR.ivfTYNl.hOK23P5));
                    break;
                case 16:
                    c0574MY3jR.aXYSYCVY(16, typedArray.getDimensionPixelSize(index, mY3jR.ivfTYNl.fIz14cTt));
                    break;
                case 17:
                    c0574MY3jR.aXYSYCVY(17, typedArray.getDimensionPixelOffset(index, mY3jR.ivfTYNl.osx7Pl0E));
                    break;
                case 18:
                    c0574MY3jR.aXYSYCVY(18, typedArray.getDimensionPixelOffset(index, mY3jR.ivfTYNl.dUI84));
                    break;
                case 19:
                    c0574MY3jR.eszJ2B0a(19, typedArray.getFloat(index, mY3jR.ivfTYNl.oZ7qYn));
                    break;
                case 20:
                    c0574MY3jR.eszJ2B0a(20, typedArray.getFloat(index, mY3jR.ivfTYNl.eImdmIyv));
                    break;
                case 21:
                    c0574MY3jR.aXYSYCVY(21, typedArray.getLayoutDimension(index, mY3jR.ivfTYNl.ivfTYNl));
                    break;
                case 22:
                    c0574MY3jR.aXYSYCVY(22, oZ7qYn[typedArray.getInt(index, mY3jR.eLbhX59K.aXYSYCVY)]);
                    break;
                case 23:
                    c0574MY3jR.aXYSYCVY(23, typedArray.getLayoutDimension(index, mY3jR.ivfTYNl.zDWsfFRp));
                    break;
                case 24:
                    c0574MY3jR.aXYSYCVY(24, typedArray.getDimensionPixelSize(index, mY3jR.ivfTYNl.egsKh));
                    break;
                case 27:
                    c0574MY3jR.aXYSYCVY(27, typedArray.getInt(index, mY3jR.ivfTYNl.z3luKc));
                    break;
                case 28:
                    c0574MY3jR.aXYSYCVY(28, typedArray.getDimensionPixelSize(index, mY3jR.ivfTYNl.ceTXybVl));
                    break;
                case 31:
                    c0574MY3jR.aXYSYCVY(31, typedArray.getDimensionPixelSize(index, mY3jR.ivfTYNl.sgXstV));
                    break;
                case 34:
                    c0574MY3jR.aXYSYCVY(34, typedArray.getDimensionPixelSize(index, mY3jR.ivfTYNl.d3penA));
                    break;
                case 37:
                    c0574MY3jR.eszJ2B0a(37, typedArray.getFloat(index, mY3jR.ivfTYNl.mK94T));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, mY3jR.eszJ2B0a);
                    mY3jR.eszJ2B0a = resourceId;
                    c0574MY3jR.aXYSYCVY(38, resourceId);
                    break;
                case 39:
                    c0574MY3jR.eszJ2B0a(39, typedArray.getFloat(index, mY3jR.ivfTYNl.bzHsCEa));
                    break;
                case 40:
                    c0574MY3jR.eszJ2B0a(40, typedArray.getFloat(index, mY3jR.ivfTYNl.gOqrBax));
                    break;
                case 41:
                    c0574MY3jR.aXYSYCVY(41, typedArray.getInt(index, mY3jR.ivfTYNl.jNLC3lHE));
                    break;
                case 42:
                    c0574MY3jR.aXYSYCVY(42, typedArray.getInt(index, mY3jR.ivfTYNl.kOOHmYh));
                    break;
                case 43:
                    c0574MY3jR.eszJ2B0a(43, typedArray.getFloat(index, mY3jR.eLbhX59K.zDWsfFRp));
                    break;
                case 44:
                    c0574MY3jR.zDWsfFRp(44, true);
                    c0574MY3jR.eszJ2B0a(44, typedArray.getDimension(index, mY3jR.osx7Pl0E.uYRSwDm));
                    break;
                case 45:
                    c0574MY3jR.eszJ2B0a(45, typedArray.getFloat(index, mY3jR.osx7Pl0E.eLbhX59K));
                    break;
                case 46:
                    c0574MY3jR.eszJ2B0a(46, typedArray.getFloat(index, mY3jR.osx7Pl0E.zDWsfFRp));
                    break;
                case 47:
                    c0574MY3jR.eszJ2B0a(47, typedArray.getFloat(index, mY3jR.osx7Pl0E.ivfTYNl));
                    break;
                case 48:
                    c0574MY3jR.eszJ2B0a(48, typedArray.getFloat(index, mY3jR.osx7Pl0E.osx7Pl0E));
                    break;
                case 49:
                    c0574MY3jR.eszJ2B0a(49, typedArray.getDimension(index, mY3jR.osx7Pl0E.dUI84));
                    break;
                case 50:
                    c0574MY3jR.eszJ2B0a(50, typedArray.getDimension(index, mY3jR.osx7Pl0E.oZ7qYn));
                    break;
                case 51:
                    c0574MY3jR.eszJ2B0a(51, typedArray.getDimension(index, mY3jR.osx7Pl0E.zPJpxWz));
                    break;
                case 52:
                    c0574MY3jR.eszJ2B0a(52, typedArray.getDimension(index, mY3jR.osx7Pl0E.qLLw0g));
                    break;
                case 53:
                    c0574MY3jR.eszJ2B0a(53, typedArray.getDimension(index, mY3jR.osx7Pl0E.q1ORKN));
                    break;
                case 54:
                    c0574MY3jR.aXYSYCVY(54, typedArray.getInt(index, mY3jR.ivfTYNl.wZvYQ));
                    break;
                case 55:
                    c0574MY3jR.aXYSYCVY(55, typedArray.getInt(index, mY3jR.ivfTYNl.akPTh9t));
                    break;
                case 56:
                    c0574MY3jR.aXYSYCVY(56, typedArray.getDimensionPixelSize(index, mY3jR.ivfTYNl.oqgjooY));
                    break;
                case 57:
                    c0574MY3jR.aXYSYCVY(57, typedArray.getDimensionPixelSize(index, mY3jR.ivfTYNl.htsFy));
                    break;
                case 58:
                    c0574MY3jR.aXYSYCVY(58, typedArray.getDimensionPixelSize(index, mY3jR.ivfTYNl.dhljW));
                    break;
                case 59:
                    c0574MY3jR.aXYSYCVY(59, typedArray.getDimensionPixelSize(index, mY3jR.ivfTYNl.pXVfQS));
                    break;
                case 60:
                    c0574MY3jR.eszJ2B0a(60, typedArray.getFloat(index, mY3jR.osx7Pl0E.aXYSYCVY));
                    break;
                case 62:
                    c0574MY3jR.aXYSYCVY(62, typedArray.getDimensionPixelSize(index, mY3jR.ivfTYNl.wtGiK9b));
                    break;
                case 63:
                    c0574MY3jR.eszJ2B0a(63, typedArray.getFloat(index, mY3jR.ivfTYNl.jdF33N));
                    break;
                case 64:
                    c0574MY3jR.aXYSYCVY(64, d3penA(typedArray, index, mY3jR.zDWsfFRp.aXYSYCVY));
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        c0574MY3jR.eLbhX59K(65, typedArray.getString(index));
                    } else {
                        c0574MY3jR.eLbhX59K(65, gyka8qtx.RFQ3AA8.eLbhX59K[typedArray.getInteger(index, 0)]);
                    }
                    break;
                case 66:
                    c0574MY3jR.aXYSYCVY(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    c0574MY3jR.eszJ2B0a(67, typedArray.getFloat(index, mY3jR.zDWsfFRp.rjljd6i));
                    break;
                case 68:
                    c0574MY3jR.eszJ2B0a(68, typedArray.getFloat(index, mY3jR.eLbhX59K.ivfTYNl));
                    break;
                case 69:
                    c0574MY3jR.eszJ2B0a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case 70:
                    c0574MY3jR.eszJ2B0a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case 71:
                    break;
                case 72:
                    c0574MY3jR.aXYSYCVY(72, typedArray.getInt(index, mY3jR.ivfTYNl.oFBLnx7));
                    break;
                case 73:
                    c0574MY3jR.aXYSYCVY(73, typedArray.getDimensionPixelSize(index, mY3jR.ivfTYNl.gbFHS2));
                    break;
                case 74:
                    c0574MY3jR.eLbhX59K(74, typedArray.getString(index));
                    break;
                case 75:
                    c0574MY3jR.zDWsfFRp(75, typedArray.getBoolean(index, mY3jR.ivfTYNl.iQPti));
                    break;
                case 76:
                    c0574MY3jR.aXYSYCVY(76, typedArray.getInt(index, mY3jR.zDWsfFRp.ivfTYNl));
                    break;
                case 77:
                    c0574MY3jR.eLbhX59K(77, typedArray.getString(index));
                    break;
                case 78:
                    c0574MY3jR.aXYSYCVY(78, typedArray.getInt(index, mY3jR.eLbhX59K.eLbhX59K));
                    break;
                case 79:
                    c0574MY3jR.eszJ2B0a(79, typedArray.getFloat(index, mY3jR.zDWsfFRp.dUI84));
                    break;
                case 80:
                    c0574MY3jR.zDWsfFRp(80, typedArray.getBoolean(index, mY3jR.ivfTYNl.ajI4U));
                    break;
                case 81:
                    c0574MY3jR.zDWsfFRp(81, typedArray.getBoolean(index, mY3jR.ivfTYNl.yRhi0ouT));
                    break;
                case 82:
                    c0574MY3jR.aXYSYCVY(82, typedArray.getInteger(index, mY3jR.zDWsfFRp.eLbhX59K));
                    break;
                case 83:
                    c0574MY3jR.aXYSYCVY(83, d3penA(typedArray, index, mY3jR.osx7Pl0E.rjljd6i));
                    break;
                case 84:
                    c0574MY3jR.aXYSYCVY(84, typedArray.getInteger(index, mY3jR.zDWsfFRp.qLLw0g));
                    break;
                case 85:
                    c0574MY3jR.eszJ2B0a(85, typedArray.getFloat(index, mY3jR.zDWsfFRp.zPJpxWz));
                    break;
                case 86:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        mY3jR.zDWsfFRp.uYRSwDm = typedArray.getResourceId(index, -1);
                        c0574MY3jR.aXYSYCVY(89, mY3jR.zDWsfFRp.uYRSwDm);
                        C0575RFQ3AA8 c0575rfq3aa8 = mY3jR.zDWsfFRp;
                        if (c0575rfq3aa8.uYRSwDm != -1) {
                            c0575rfq3aa8.uTIfLNK0 = -2;
                            c0574MY3jR.aXYSYCVY(88, -2);
                        }
                    } else if (i11 == 3) {
                        mY3jR.zDWsfFRp.q1ORKN = typedArray.getString(index);
                        c0574MY3jR.eLbhX59K(90, mY3jR.zDWsfFRp.q1ORKN);
                        if (mY3jR.zDWsfFRp.q1ORKN.indexOf("/") > 0) {
                            mY3jR.zDWsfFRp.uYRSwDm = typedArray.getResourceId(index, -1);
                            c0574MY3jR.aXYSYCVY(89, mY3jR.zDWsfFRp.uYRSwDm);
                            mY3jR.zDWsfFRp.uTIfLNK0 = -2;
                            c0574MY3jR.aXYSYCVY(88, -2);
                        } else {
                            mY3jR.zDWsfFRp.uTIfLNK0 = -1;
                            c0574MY3jR.aXYSYCVY(88, -1);
                        }
                    } else {
                        C0575RFQ3AA8 c0575rfq3aa9 = mY3jR.zDWsfFRp;
                        c0575rfq3aa9.uTIfLNK0 = typedArray.getInteger(index, c0575rfq3aa9.uYRSwDm);
                        c0574MY3jR.aXYSYCVY(88, mY3jR.zDWsfFRp.uTIfLNK0);
                    }
                    break;
                case 87:
                    Integer.toHexString(index);
                    rjljd6i.get(index);
                    break;
                case 93:
                    c0574MY3jR.aXYSYCVY(93, typedArray.getDimensionPixelSize(index, mY3jR.ivfTYNl.ydGaB1bU));
                    break;
                case 94:
                    c0574MY3jR.aXYSYCVY(94, typedArray.getDimensionPixelSize(index, mY3jR.ivfTYNl.yiLiUsMh));
                    break;
                case 95:
                    f4bPf(c0574MY3jR, typedArray, index, 0);
                    break;
                case 96:
                    f4bPf(c0574MY3jR, typedArray, index, 1);
                    break;
                case 97:
                    c0574MY3jR.aXYSYCVY(97, typedArray.getInt(index, mY3jR.ivfTYNl.rCZ0V));
                    break;
                case 98:
                    if (MotionLayout.cb8NZGY) {
                        int resourceId2 = typedArray.getResourceId(index, mY3jR.eszJ2B0a);
                        mY3jR.eszJ2B0a = resourceId2;
                        if (resourceId2 == -1) {
                            mY3jR.aXYSYCVY = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        mY3jR.aXYSYCVY = typedArray.getString(index);
                    } else {
                        mY3jR.eszJ2B0a = typedArray.getResourceId(index, mY3jR.eszJ2B0a);
                    }
                    break;
                case 99:
                    c0574MY3jR.zDWsfFRp(99, typedArray.getBoolean(index, mY3jR.ivfTYNl.rjljd6i));
                    break;
            }
        }
    }

    public static int d3penA(TypedArray typedArray, int i10, int i11) {
        int resourceId = typedArray.getResourceId(i10, i11);
        return resourceId == -1 ? typedArray.getInt(i10, -1) : resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:23:0x0038  */
    /* JADX WARN: Code duplicated, block: B:25:0x003d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0042  */
    /* JADX WARN: Code duplicated, block: B:29:0x0046  */
    /* JADX WARN: Code duplicated, block: B:31:0x004a  */
    /* JADX WARN: Code duplicated, block: B:33:0x004f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0054  */
    /* JADX WARN: Code duplicated, block: B:37:0x0058  */
    /* JADX WARN: Code duplicated, block: B:39:0x005c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0067  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    public static void f4bPf(Object obj, TypedArray typedArray, int i10, int i11) {
        int dimensionPixelSize;
        boolean z10;
        MY3jR.C0574MY3jR c0574MY3jR;
        AAnYcst aAnYcst;
        ConstraintLayout.LayoutParams layoutParams;
        if (obj == null) {
            return;
        }
        int i12 = typedArray.peekValue(i10).type;
        if (i12 == 3) {
            myMyVU(obj, typedArray.getString(i10), i11);
            return;
        }
        int i13 = 0;
        if (i12 != 5) {
            dimensionPixelSize = typedArray.getInt(i10, 0);
            if (dimensionPixelSize == -4) {
                z10 = true;
                i13 = -2;
            } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                z10 = false;
            }
            if (obj instanceof ConstraintLayout.LayoutParams) {
                layoutParams = (ConstraintLayout.LayoutParams) obj;
                if (i11 == 0) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).width = i13;
                    layoutParams.akPTh9t = z10;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) layoutParams).height = i13;
                    layoutParams.oqgjooY = z10;
                    return;
                }
            }
            if (obj instanceof AAnYcst) {
                aAnYcst = (AAnYcst) obj;
                if (i11 == 0) {
                    aAnYcst.zDWsfFRp = i13;
                    aAnYcst.ajI4U = z10;
                    return;
                } else {
                    aAnYcst.ivfTYNl = i13;
                    aAnYcst.yRhi0ouT = z10;
                    return;
                }
            }
            if (obj instanceof MY3jR.C0574MY3jR) {
                c0574MY3jR = (MY3jR.C0574MY3jR) obj;
                if (i11 == 0) {
                    c0574MY3jR.aXYSYCVY(23, i13);
                    c0574MY3jR.zDWsfFRp(80, z10);
                } else {
                    c0574MY3jR.aXYSYCVY(21, i13);
                    c0574MY3jR.zDWsfFRp(81, z10);
                }
            }
        }
        dimensionPixelSize = typedArray.getDimensionPixelSize(i10, 0);
        i13 = dimensionPixelSize;
        z10 = false;
        if (obj instanceof ConstraintLayout.LayoutParams) {
            layoutParams = (ConstraintLayout.LayoutParams) obj;
            if (i11 == 0) {
                ((ViewGroup.MarginLayoutParams) layoutParams).width = i13;
                layoutParams.akPTh9t = z10;
                return;
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams).height = i13;
                layoutParams.oqgjooY = z10;
                return;
            }
        }
        if (obj instanceof AAnYcst) {
            aAnYcst = (AAnYcst) obj;
            if (i11 == 0) {
                aAnYcst.zDWsfFRp = i13;
                aAnYcst.ajI4U = z10;
                return;
            } else {
                aAnYcst.ivfTYNl = i13;
                aAnYcst.yRhi0ouT = z10;
                return;
            }
        }
        if (obj instanceof MY3jR.C0574MY3jR) {
            c0574MY3jR = (MY3jR.C0574MY3jR) obj;
            if (i11 == 0) {
                c0574MY3jR.aXYSYCVY(23, i13);
                c0574MY3jR.zDWsfFRp(80, z10);
            } else {
                c0574MY3jR.aXYSYCVY(21, i13);
                c0574MY3jR.zDWsfFRp(81, z10);
            }
        }
    }

    public static void hOK23P5(MY3jR mY3jR, int i10, String str) {
        if (i10 == 5) {
            mY3jR.ivfTYNl.eTQUrp = str;
            return;
        }
        if (i10 == 65) {
            mY3jR.zDWsfFRp.zDWsfFRp = str;
            return;
        }
        if (i10 == 74) {
            AAnYcst aAnYcst = mY3jR.ivfTYNl;
            aAnYcst.qCP0O = str;
            aAnYcst.cn2fu = null;
        } else if (i10 == 77) {
            mY3jR.ivfTYNl.e13FQ6 = str;
        } else {
            if (i10 != 90) {
                return;
            }
            mY3jR.zDWsfFRp.q1ORKN = str;
        }
    }

    public static void m7KrVcu(MY3jR mY3jR, int i10, float f10) {
        if (i10 == 19) {
            mY3jR.ivfTYNl.oZ7qYn = f10;
            return;
        }
        if (i10 == 20) {
            mY3jR.ivfTYNl.eImdmIyv = f10;
            return;
        }
        if (i10 == 37) {
            mY3jR.ivfTYNl.mK94T = f10;
            return;
        }
        if (i10 == 60) {
            mY3jR.osx7Pl0E.aXYSYCVY = f10;
            return;
        }
        if (i10 == 63) {
            mY3jR.ivfTYNl.jdF33N = f10;
            return;
        }
        if (i10 == 79) {
            mY3jR.zDWsfFRp.dUI84 = f10;
            return;
        }
        if (i10 == 85) {
            mY3jR.zDWsfFRp.zPJpxWz = f10;
            return;
        }
        if (i10 == 39) {
            mY3jR.ivfTYNl.bzHsCEa = f10;
            return;
        }
        if (i10 == 40) {
            mY3jR.ivfTYNl.gOqrBax = f10;
            return;
        }
        switch (i10) {
            case 43:
                mY3jR.eLbhX59K.zDWsfFRp = f10;
                break;
            case 44:
                N1vNRFSd n1vNRFSd = mY3jR.osx7Pl0E;
                n1vNRFSd.uYRSwDm = f10;
                n1vNRFSd.uTIfLNK0 = true;
                break;
            case 45:
                mY3jR.osx7Pl0E.eLbhX59K = f10;
                break;
            case 46:
                mY3jR.osx7Pl0E.zDWsfFRp = f10;
                break;
            case 47:
                mY3jR.osx7Pl0E.ivfTYNl = f10;
                break;
            case 48:
                mY3jR.osx7Pl0E.osx7Pl0E = f10;
                break;
            case 49:
                mY3jR.osx7Pl0E.dUI84 = f10;
                break;
            case 50:
                mY3jR.osx7Pl0E.oZ7qYn = f10;
                break;
            case 51:
                mY3jR.osx7Pl0E.zPJpxWz = f10;
                break;
            case 52:
                mY3jR.osx7Pl0E.qLLw0g = f10;
                break;
            case 53:
                mY3jR.osx7Pl0E.q1ORKN = f10;
                break;
            default:
                switch (i10) {
                    case 67:
                        mY3jR.zDWsfFRp.rjljd6i = f10;
                        break;
                    case 68:
                        mY3jR.eLbhX59K.ivfTYNl = f10;
                        break;
                    case 69:
                        mY3jR.ivfTYNl.baBvqf = f10;
                        break;
                    case 70:
                        mY3jR.ivfTYNl.zlPyDfl = f10;
                        break;
                }
                break;
        }
    }

    public static void myMyVU(Object obj, String str, int i10) {
        if (str == null) {
            return;
        }
        int iIndexOf = str.indexOf(61);
        int length = str.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof ConstraintLayout.LayoutParams) {
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) obj;
                    if (i10 == 0) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) layoutParams).height = 0;
                    }
                    sgXstV(layoutParams, strTrim2);
                    return;
                }
                if (obj instanceof AAnYcst) {
                    ((AAnYcst) obj).eTQUrp = strTrim2;
                    return;
                } else {
                    if (obj instanceof MY3jR.C0574MY3jR) {
                        ((MY3jR.C0574MY3jR) obj).eLbhX59K(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f10 = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout.LayoutParams) {
                        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
                            layoutParams2.myMyVU = f10;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) layoutParams2).height = 0;
                            layoutParams2.sgXstV = f10;
                            return;
                        }
                    }
                    if (obj instanceof AAnYcst) {
                        AAnYcst aAnYcst = (AAnYcst) obj;
                        if (i10 == 0) {
                            aAnYcst.zDWsfFRp = 0;
                            aAnYcst.bzHsCEa = f10;
                            return;
                        } else {
                            aAnYcst.ivfTYNl = 0;
                            aAnYcst.gOqrBax = f10;
                            return;
                        }
                    }
                    if (obj instanceof MY3jR.C0574MY3jR) {
                        MY3jR.C0574MY3jR c0574MY3jR = (MY3jR.C0574MY3jR) obj;
                        if (i10 == 0) {
                            c0574MY3jR.aXYSYCVY(23, 0);
                            c0574MY3jR.eszJ2B0a(39, f10);
                            return;
                        } else {
                            c0574MY3jR.aXYSYCVY(21, 0);
                            c0574MY3jR.eszJ2B0a(40, f10);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout.LayoutParams) {
                        ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) layoutParams3).width = 0;
                            layoutParams3.gOqrBax = fMax;
                            layoutParams3.fIz14cTt = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) layoutParams3).height = 0;
                            layoutParams3.bzHsCEa = fMax;
                            layoutParams3.sVizei = 2;
                            return;
                        }
                    }
                    if (obj instanceof AAnYcst) {
                        AAnYcst aAnYcst2 = (AAnYcst) obj;
                        if (i10 == 0) {
                            aAnYcst2.zDWsfFRp = 0;
                            aAnYcst2.baBvqf = fMax;
                            aAnYcst2.wZvYQ = 2;
                            return;
                        } else {
                            aAnYcst2.ivfTYNl = 0;
                            aAnYcst2.zlPyDfl = fMax;
                            aAnYcst2.akPTh9t = 2;
                            return;
                        }
                    }
                    if (obj instanceof MY3jR.C0574MY3jR) {
                        MY3jR.C0574MY3jR c0574MY3jR2 = (MY3jR.C0574MY3jR) obj;
                        if (i10 == 0) {
                            c0574MY3jR2.aXYSYCVY(23, 0);
                            c0574MY3jR2.aXYSYCVY(54, 2);
                        } else {
                            c0574MY3jR2.aXYSYCVY(21, 0);
                            c0574MY3jR2.aXYSYCVY(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    public static void rrOpSI(MY3jR mY3jR, int i10, int i11) {
        if (i10 == 6) {
            mY3jR.ivfTYNl.gA0EO = i11;
            return;
        }
        if (i10 == 7) {
            mY3jR.ivfTYNl.fk0tr = i11;
            return;
        }
        if (i10 == 8) {
            mY3jR.ivfTYNl.myMyVU = i11;
            return;
        }
        if (i10 == 27) {
            mY3jR.ivfTYNl.z3luKc = i11;
            return;
        }
        if (i10 == 28) {
            mY3jR.ivfTYNl.ceTXybVl = i11;
            return;
        }
        if (i10 == 41) {
            mY3jR.ivfTYNl.jNLC3lHE = i11;
            return;
        }
        if (i10 == 42) {
            mY3jR.ivfTYNl.kOOHmYh = i11;
            return;
        }
        if (i10 == 61) {
            mY3jR.ivfTYNl.nyeBEo = i11;
            return;
        }
        if (i10 == 62) {
            mY3jR.ivfTYNl.wtGiK9b = i11;
            return;
        }
        if (i10 == 72) {
            mY3jR.ivfTYNl.oFBLnx7 = i11;
            return;
        }
        if (i10 == 73) {
            mY3jR.ivfTYNl.gbFHS2 = i11;
            return;
        }
        if (i10 == 88) {
            mY3jR.zDWsfFRp.uTIfLNK0 = i11;
            return;
        }
        if (i10 == 89) {
            mY3jR.zDWsfFRp.uYRSwDm = i11;
            return;
        }
        switch (i10) {
            case 2:
                mY3jR.ivfTYNl.f4bPf = i11;
                break;
            case 11:
                mY3jR.ivfTYNl.m7KrVcu = i11;
                break;
            case 12:
                mY3jR.ivfTYNl.rrOpSI = i11;
                break;
            case 13:
                mY3jR.ivfTYNl.aNB31q = i11;
                break;
            case 14:
                mY3jR.ivfTYNl.sVizei = i11;
                break;
            case 15:
                mY3jR.ivfTYNl.hOK23P5 = i11;
                break;
            case 16:
                mY3jR.ivfTYNl.fIz14cTt = i11;
                break;
            case 17:
                mY3jR.ivfTYNl.osx7Pl0E = i11;
                break;
            case 18:
                mY3jR.ivfTYNl.dUI84 = i11;
                break;
            case 31:
                mY3jR.ivfTYNl.sgXstV = i11;
                break;
            case 34:
                mY3jR.ivfTYNl.d3penA = i11;
                break;
            case 38:
                mY3jR.eszJ2B0a = i11;
                break;
            case 64:
                mY3jR.zDWsfFRp.aXYSYCVY = i11;
                break;
            case 66:
                mY3jR.zDWsfFRp.osx7Pl0E = i11;
                break;
            case 76:
                mY3jR.zDWsfFRp.ivfTYNl = i11;
                break;
            case 78:
                mY3jR.eLbhX59K.eLbhX59K = i11;
                break;
            case 93:
                mY3jR.ivfTYNl.ydGaB1bU = i11;
                break;
            case 94:
                mY3jR.ivfTYNl.yiLiUsMh = i11;
                break;
            case 97:
                mY3jR.ivfTYNl.rCZ0V = i11;
                break;
            default:
                switch (i10) {
                    case 21:
                        mY3jR.ivfTYNl.ivfTYNl = i11;
                        break;
                    case 22:
                        mY3jR.eLbhX59K.aXYSYCVY = i11;
                        break;
                    case 23:
                        mY3jR.ivfTYNl.zDWsfFRp = i11;
                        break;
                    case 24:
                        mY3jR.ivfTYNl.egsKh = i11;
                        break;
                    default:
                        switch (i10) {
                            case 54:
                                mY3jR.ivfTYNl.wZvYQ = i11;
                                break;
                            case 55:
                                mY3jR.ivfTYNl.akPTh9t = i11;
                                break;
                            case 56:
                                mY3jR.ivfTYNl.oqgjooY = i11;
                                break;
                            case 57:
                                mY3jR.ivfTYNl.htsFy = i11;
                                break;
                            case 58:
                                mY3jR.ivfTYNl.dhljW = i11;
                                break;
                            case 59:
                                mY3jR.ivfTYNl.pXVfQS = i11;
                                break;
                            default:
                                switch (i10) {
                                    case 82:
                                        mY3jR.zDWsfFRp.eLbhX59K = i11;
                                        break;
                                    case 83:
                                        mY3jR.osx7Pl0E.rjljd6i = i11;
                                        break;
                                    case 84:
                                        mY3jR.zDWsfFRp.qLLw0g = i11;
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    public static void sgXstV(ConstraintLayout.LayoutParams layoutParams, String str) {
        float fAbs = Float.NaN;
        int i10 = -1;
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i11 = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i10 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i10 = 1;
                }
                i11 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i11);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i11, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f10 = Float.parseFloat(strSubstring3);
                        float f11 = Float.parseFloat(strSubstring4);
                        if (f10 > 0.0f && f11 > 0.0f) {
                            fAbs = i10 == 1 ? Math.abs(f11 / f10) : Math.abs(f10 / f11);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        layoutParams.ceTXybVl = str;
        layoutParams.d3penA = fAbs;
        layoutParams.f4bPf = i10;
    }

    public static MY3jR uTIfLNK0(Context context, XmlPullParser xmlPullParser) {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        MY3jR mY3jR = new MY3jR();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSetAsAttributeSet, XbU7b.ConstraintOverride);
        aNB31q(context, mY3jR, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return mY3jR;
    }

    public static void yiLiUsMh(MY3jR mY3jR, int i10, boolean z10) {
        if (i10 == 44) {
            mY3jR.osx7Pl0E.uTIfLNK0 = z10;
            return;
        }
        if (i10 == 75) {
            mY3jR.ivfTYNl.iQPti = z10;
        } else if (i10 == 80) {
            mY3jR.ivfTYNl.ajI4U = z10;
        } else {
            if (i10 != 81) {
                return;
            }
            mY3jR.ivfTYNl.yRhi0ouT = z10;
        }
    }

    public void akPTh9t(int i10, int i11, int i12) {
        MY3jR mY3jRMK94T = mK94T(i10);
        switch (i11) {
            case 1:
                mY3jRMK94T.ivfTYNl.egsKh = i12;
                return;
            case 2:
                mY3jRMK94T.ivfTYNl.ceTXybVl = i12;
                return;
            case 3:
                mY3jRMK94T.ivfTYNl.d3penA = i12;
                return;
            case 4:
                mY3jRMK94T.ivfTYNl.f4bPf = i12;
                return;
            case 5:
                mY3jRMK94T.ivfTYNl.ydGaB1bU = i12;
                return;
            case 6:
                mY3jRMK94T.ivfTYNl.sgXstV = i12;
                return;
            case 7:
                mY3jRMK94T.ivfTYNl.myMyVU = i12;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public final String baBvqf(int i10) {
        switch (i10) {
            case 1:
                return SFConstants.LEFT;
            case 2:
                return SFConstants.RIGHT;
            case 3:
                return SFConstants.TOP;
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    public void bsO5Vo(int i10, int i11) {
        mK94T(i10).ivfTYNl.ivfTYNl = i11;
    }

    public void bzHsCEa(boolean z10) {
        this.osx7Pl0E = z10;
    }

    public final int[] c1pvtY(View view, String str) {
        int iIntValue;
        Object designInformation;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i10 = 0;
        int i11 = 0;
        while (i10 < strArrSplit.length) {
            String strTrim = strArrSplit[i10].trim();
            try {
                iIntValue = androidx.constraintlayout.widget.N1vNRFSd.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) view.getParent()).getDesignInformation(0, strTrim)) != null && (designInformation instanceof Integer)) {
                iIntValue = ((Integer) designInformation).intValue();
            }
            iArr[i11] = iIntValue;
            i10++;
            i11++;
        }
        return i11 != strArrSplit.length ? Arrays.copyOf(iArr, i11) : iArr;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void ceTXybVl(Context context, XmlPullParser xmlPullParser) {
        try {
            int eventType = xmlPullParser.getEventType();
            MY3jR mY3jREImdmIyv = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlPullParser.getName();
                } else if (eventType == 2) {
                    switch (xmlPullParser.getName()) {
                        case "Constraint":
                            mY3jREImdmIyv = eImdmIyv(context, Xml.asAttributeSet(xmlPullParser), false);
                            break;
                        case "ConstraintOverride":
                            mY3jREImdmIyv = eImdmIyv(context, Xml.asAttributeSet(xmlPullParser), true);
                            break;
                        case "Guideline":
                            mY3jREImdmIyv = eImdmIyv(context, Xml.asAttributeSet(xmlPullParser), false);
                            AAnYcst aAnYcst = mY3jREImdmIyv.ivfTYNl;
                            aAnYcst.eszJ2B0a = true;
                            aAnYcst.aXYSYCVY = true;
                            break;
                        case "Barrier":
                            mY3jREImdmIyv = eImdmIyv(context, Xml.asAttributeSet(xmlPullParser), false);
                            mY3jREImdmIyv.ivfTYNl.supclA = 1;
                            break;
                        case "PropertySet":
                            if (mY3jREImdmIyv == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            mY3jREImdmIyv.eLbhX59K.aXYSYCVY(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "Transform":
                            if (mY3jREImdmIyv == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            mY3jREImdmIyv.osx7Pl0E.aXYSYCVY(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "Layout":
                            if (mY3jREImdmIyv == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            mY3jREImdmIyv.ivfTYNl.aXYSYCVY(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "Motion":
                            if (mY3jREImdmIyv == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            mY3jREImdmIyv.zDWsfFRp.aXYSYCVY(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "CustomAttribute":
                        case "CustomMethod":
                            if (mY3jREImdmIyv == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            androidx.constraintlayout.widget.MY3jR.oZ7qYn(context, xmlPullParser, mY3jREImdmIyv.dUI84);
                            break;
                            break;
                    }
                } else if (eventType == 3) {
                    String lowerCase = xmlPullParser.getName().toLowerCase(Locale.ROOT);
                    switch (lowerCase.hashCode()) {
                        case -2075718416:
                            if (lowerCase.equals("guideline")) {
                            }
                            break;
                        case -190376483:
                            if (lowerCase.equals("constraint")) {
                            }
                            break;
                        case 426575017:
                            if (lowerCase.equals("constraintoverride")) {
                            }
                            break;
                        case 2146106725:
                            if (lowerCase.equals("constraintset")) {
                            }
                            break;
                    }
                    if (r4 == 0) {
                        return;
                    }
                    if (r4 == 1 || r4 == 2 || r4 == 3) {
                        this.dUI84.put(Integer.valueOf(mY3jREImdmIyv.eszJ2B0a), mY3jREImdmIyv);
                        mY3jREImdmIyv = null;
                    }
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    public void dUI84(ConstraintLayout constraintLayout) {
        MY3jR mY3jR;
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id2 = childAt.getId();
            if (!this.dUI84.containsKey(Integer.valueOf(id2))) {
                etmafb.MY3jR.zDWsfFRp(childAt);
            } else {
                if (this.osx7Pl0E && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (this.dUI84.containsKey(Integer.valueOf(id2)) && (mY3jR = (MY3jR) this.dUI84.get(Integer.valueOf(id2))) != null) {
                    androidx.constraintlayout.widget.MY3jR.rjljd6i(childAt, mY3jR.dUI84);
                }
            }
        }
    }

    public void dhljW(int i10, int i11) {
        mK94T(i10).ivfTYNl.kOOHmYh = i11;
    }

    public final MY3jR eImdmIyv(Context context, AttributeSet attributeSet, boolean z10) {
        MY3jR mY3jR = new MY3jR();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z10 ? XbU7b.ConstraintOverride : XbU7b.Constraint);
        ydGaB1bU(context, mY3jR, typedArrayObtainStyledAttributes, z10);
        typedArrayObtainStyledAttributes.recycle();
        return mY3jR;
    }

    public MY3jR eTQUrp(int i10) {
        if (this.dUI84.containsKey(Integer.valueOf(i10))) {
            return (MY3jR) this.dUI84.get(Integer.valueOf(i10));
        }
        return null;
    }

    public void egsKh(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    MY3jR mY3jREImdmIyv = eImdmIyv(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        mY3jREImdmIyv.ivfTYNl.eszJ2B0a = true;
                    }
                    this.dUI84.put(Integer.valueOf(mY3jREImdmIyv.eszJ2B0a), mY3jREImdmIyv);
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    public void fIz14cTt(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.osx7Pl0E && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.dUI84.containsKey(Integer.valueOf(id2))) {
                this.dUI84.put(Integer.valueOf(id2), new MY3jR());
            }
            MY3jR mY3jR = (MY3jR) this.dUI84.get(Integer.valueOf(id2));
            if (mY3jR != null) {
                if (!mY3jR.ivfTYNl.aXYSYCVY) {
                    mY3jR.dUI84(id2, layoutParams);
                    if (childAt instanceof ConstraintHelper) {
                        mY3jR.ivfTYNl.cn2fu = ((ConstraintHelper) childAt).getReferencedIds();
                        if (childAt instanceof Barrier) {
                            Barrier barrier = (Barrier) childAt;
                            mY3jR.ivfTYNl.iQPti = barrier.getAllowsGoneWidget();
                            mY3jR.ivfTYNl.oFBLnx7 = barrier.getType();
                            mY3jR.ivfTYNl.gbFHS2 = barrier.getMargin();
                        }
                    }
                    mY3jR.ivfTYNl.aXYSYCVY = true;
                }
                LNd998w lNd998w = mY3jR.eLbhX59K;
                if (!lNd998w.eszJ2B0a) {
                    lNd998w.aXYSYCVY = childAt.getVisibility();
                    mY3jR.eLbhX59K.zDWsfFRp = childAt.getAlpha();
                    mY3jR.eLbhX59K.eszJ2B0a = true;
                }
                N1vNRFSd n1vNRFSd = mY3jR.osx7Pl0E;
                if (!n1vNRFSd.eszJ2B0a) {
                    n1vNRFSd.eszJ2B0a = true;
                    n1vNRFSd.aXYSYCVY = childAt.getRotation();
                    mY3jR.osx7Pl0E.eLbhX59K = childAt.getRotationX();
                    mY3jR.osx7Pl0E.zDWsfFRp = childAt.getRotationY();
                    mY3jR.osx7Pl0E.ivfTYNl = childAt.getScaleX();
                    mY3jR.osx7Pl0E.osx7Pl0E = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (pivotX != 0.0d || pivotY != 0.0d) {
                        N1vNRFSd n1vNRFSd2 = mY3jR.osx7Pl0E;
                        n1vNRFSd2.dUI84 = pivotX;
                        n1vNRFSd2.oZ7qYn = pivotY;
                    }
                    mY3jR.osx7Pl0E.zPJpxWz = childAt.getTranslationX();
                    mY3jR.osx7Pl0E.qLLw0g = childAt.getTranslationY();
                    mY3jR.osx7Pl0E.q1ORKN = childAt.getTranslationZ();
                    N1vNRFSd n1vNRFSd3 = mY3jR.osx7Pl0E;
                    if (n1vNRFSd3.uTIfLNK0) {
                        n1vNRFSd3.uYRSwDm = childAt.getElevation();
                    }
                }
            }
        }
    }

    public int fk0tr(int i10) {
        return mK94T(i10).eLbhX59K.eLbhX59K;
    }

    public int gA0EO(int i10) {
        return mK94T(i10).eLbhX59K.aXYSYCVY;
    }

    public void gOqrBax(int i10, String str) {
        mK94T(i10).ivfTYNl.eTQUrp = str;
    }

    public void htsFy(int i10, float f10) {
        mK94T(i10).ivfTYNl.mK94T = f10;
    }

    public void jAM6dcNA(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.dUI84.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraints.getChildAt(i10);
            Constraints.LayoutParams layoutParams = (Constraints.LayoutParams) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.osx7Pl0E && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.dUI84.containsKey(Integer.valueOf(id2))) {
                this.dUI84.put(Integer.valueOf(id2), new MY3jR());
            }
            MY3jR mY3jR = (MY3jR) this.dUI84.get(Integer.valueOf(id2));
            if (mY3jR != null) {
                if (childAt instanceof ConstraintHelper) {
                    mY3jR.rjljd6i((ConstraintHelper) childAt, id2, layoutParams);
                }
                mY3jR.oZ7qYn(id2, layoutParams);
            }
        }
    }

    public void jNLC3lHE(int i10, float f10) {
        mK94T(i10).ivfTYNl.oZ7qYn = f10;
        mK94T(i10).ivfTYNl.dUI84 = -1;
        mK94T(i10).ivfTYNl.osx7Pl0E = -1;
    }

    public MY3jR jdF33N(int i10) {
        return mK94T(i10);
    }

    public void kOOHmYh(int i10, float f10) {
        mK94T(i10).ivfTYNl.eImdmIyv = f10;
    }

    public final MY3jR mK94T(int i10) {
        if (!this.dUI84.containsKey(Integer.valueOf(i10))) {
            this.dUI84.put(Integer.valueOf(i10), new MY3jR());
        }
        return (MY3jR) this.dUI84.get(Integer.valueOf(i10));
    }

    public void mTWLV(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.dUI84.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.osx7Pl0E && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.dUI84.containsKey(Integer.valueOf(id2))) {
                this.dUI84.put(Integer.valueOf(id2), new MY3jR());
            }
            MY3jR mY3jR = (MY3jR) this.dUI84.get(Integer.valueOf(id2));
            if (mY3jR != null) {
                mY3jR.dUI84 = androidx.constraintlayout.widget.MY3jR.eszJ2B0a(this.ivfTYNl, childAt);
                mY3jR.dUI84(id2, layoutParams);
                mY3jR.eLbhX59K.aXYSYCVY = childAt.getVisibility();
                mY3jR.eLbhX59K.zDWsfFRp = childAt.getAlpha();
                mY3jR.osx7Pl0E.aXYSYCVY = childAt.getRotation();
                mY3jR.osx7Pl0E.eLbhX59K = childAt.getRotationX();
                mY3jR.osx7Pl0E.zDWsfFRp = childAt.getRotationY();
                mY3jR.osx7Pl0E.ivfTYNl = childAt.getScaleX();
                mY3jR.osx7Pl0E.osx7Pl0E = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    N1vNRFSd n1vNRFSd = mY3jR.osx7Pl0E;
                    n1vNRFSd.dUI84 = pivotX;
                    n1vNRFSd.oZ7qYn = pivotY;
                }
                mY3jR.osx7Pl0E.zPJpxWz = childAt.getTranslationX();
                mY3jR.osx7Pl0E.qLLw0g = childAt.getTranslationY();
                mY3jR.osx7Pl0E.q1ORKN = childAt.getTranslationZ();
                N1vNRFSd n1vNRFSd2 = mY3jR.osx7Pl0E;
                if (n1vNRFSd2.uTIfLNK0) {
                    n1vNRFSd2.uYRSwDm = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    mY3jR.ivfTYNl.iQPti = barrier.getAllowsGoneWidget();
                    mY3jR.ivfTYNl.cn2fu = barrier.getReferencedIds();
                    mY3jR.ivfTYNl.oFBLnx7 = barrier.getType();
                    mY3jR.ivfTYNl.gbFHS2 = barrier.getMargin();
                }
            }
        }
    }

    public void n84TFkA9(int i10, int i11, int i12, float f10) {
        AAnYcst aAnYcst = mK94T(i10).ivfTYNl;
        aAnYcst.nyeBEo = i11;
        aAnYcst.wtGiK9b = i12;
        aAnYcst.jdF33N = f10;
    }

    public int nyeBEo(int i10) {
        return mK94T(i10).ivfTYNl.ivfTYNl;
    }

    public void oZ7qYn(RFQ3AA8 rfq3aa8) {
        for (MY3jR mY3jR : rfq3aa8.dUI84.values()) {
            if (mY3jR.oZ7qYn != null) {
                if (mY3jR.aXYSYCVY != null) {
                    Iterator it2 = this.dUI84.keySet().iterator();
                    while (it2.hasNext()) {
                        MY3jR mY3jRETQUrp = eTQUrp(((Integer) it2.next()).intValue());
                        String str = mY3jRETQUrp.ivfTYNl.e13FQ6;
                        if (str != null && mY3jR.aXYSYCVY.matches(str)) {
                            mY3jR.oZ7qYn.ivfTYNl(mY3jRETQUrp);
                            mY3jRETQUrp.dUI84.putAll((HashMap) mY3jR.dUI84.clone());
                        }
                    }
                } else {
                    mY3jR.oZ7qYn.ivfTYNl(eTQUrp(mY3jR.eszJ2B0a));
                }
            }
        }
    }

    public void oqgjooY(boolean z10) {
        this.eszJ2B0a = z10;
    }

    public void oyaOvpOs(int i10, int i11, int i12, int i13, int i14) {
        if (!this.dUI84.containsKey(Integer.valueOf(i10))) {
            this.dUI84.put(Integer.valueOf(i10), new MY3jR());
        }
        MY3jR mY3jR = (MY3jR) this.dUI84.get(Integer.valueOf(i10));
        if (mY3jR == null) {
            return;
        }
        switch (i11) {
            case 1:
                if (i13 == 1) {
                    AAnYcst aAnYcst = mY3jR.ivfTYNl;
                    aAnYcst.zPJpxWz = i12;
                    aAnYcst.qLLw0g = -1;
                } else {
                    if (i13 != 2) {
                        throw new IllegalArgumentException("Left to " + baBvqf(i13) + " undefined");
                    }
                    AAnYcst aAnYcst2 = mY3jR.ivfTYNl;
                    aAnYcst2.qLLw0g = i12;
                    aAnYcst2.zPJpxWz = -1;
                }
                mY3jR.ivfTYNl.egsKh = i14;
                return;
            case 2:
                if (i13 == 1) {
                    AAnYcst aAnYcst3 = mY3jR.ivfTYNl;
                    aAnYcst3.q1ORKN = i12;
                    aAnYcst3.uTIfLNK0 = -1;
                } else {
                    if (i13 != 2) {
                        throw new IllegalArgumentException("right to " + baBvqf(i13) + " undefined");
                    }
                    AAnYcst aAnYcst4 = mY3jR.ivfTYNl;
                    aAnYcst4.uTIfLNK0 = i12;
                    aAnYcst4.q1ORKN = -1;
                }
                mY3jR.ivfTYNl.ceTXybVl = i14;
                return;
            case 3:
                if (i13 == 3) {
                    AAnYcst aAnYcst5 = mY3jR.ivfTYNl;
                    aAnYcst5.uYRSwDm = i12;
                    aAnYcst5.yxejkub = -1;
                    aAnYcst5.jAM6dcNA = -1;
                    aAnYcst5.rtsRj = -1;
                    aAnYcst5.oyaOvpOs = -1;
                } else {
                    if (i13 != 4) {
                        throw new IllegalArgumentException("right to " + baBvqf(i13) + " undefined");
                    }
                    AAnYcst aAnYcst6 = mY3jR.ivfTYNl;
                    aAnYcst6.yxejkub = i12;
                    aAnYcst6.uYRSwDm = -1;
                    aAnYcst6.jAM6dcNA = -1;
                    aAnYcst6.rtsRj = -1;
                    aAnYcst6.oyaOvpOs = -1;
                }
                mY3jR.ivfTYNl.d3penA = i14;
                return;
            case 4:
                if (i13 == 4) {
                    AAnYcst aAnYcst7 = mY3jR.ivfTYNl;
                    aAnYcst7.rJCQt16 = i12;
                    aAnYcst7.mTWLV = -1;
                    aAnYcst7.jAM6dcNA = -1;
                    aAnYcst7.rtsRj = -1;
                    aAnYcst7.oyaOvpOs = -1;
                } else {
                    if (i13 != 3) {
                        throw new IllegalArgumentException("right to " + baBvqf(i13) + " undefined");
                    }
                    AAnYcst aAnYcst8 = mY3jR.ivfTYNl;
                    aAnYcst8.mTWLV = i12;
                    aAnYcst8.rJCQt16 = -1;
                    aAnYcst8.jAM6dcNA = -1;
                    aAnYcst8.rtsRj = -1;
                    aAnYcst8.oyaOvpOs = -1;
                }
                mY3jR.ivfTYNl.f4bPf = i14;
                return;
            case 5:
                if (i13 == 5) {
                    AAnYcst aAnYcst9 = mY3jR.ivfTYNl;
                    aAnYcst9.jAM6dcNA = i12;
                    aAnYcst9.rJCQt16 = -1;
                    aAnYcst9.mTWLV = -1;
                    aAnYcst9.uYRSwDm = -1;
                    aAnYcst9.yxejkub = -1;
                    return;
                }
                if (i13 == 3) {
                    AAnYcst aAnYcst10 = mY3jR.ivfTYNl;
                    aAnYcst10.rtsRj = i12;
                    aAnYcst10.rJCQt16 = -1;
                    aAnYcst10.mTWLV = -1;
                    aAnYcst10.uYRSwDm = -1;
                    aAnYcst10.yxejkub = -1;
                    return;
                }
                if (i13 != 4) {
                    throw new IllegalArgumentException("right to " + baBvqf(i13) + " undefined");
                }
                AAnYcst aAnYcst11 = mY3jR.ivfTYNl;
                aAnYcst11.oyaOvpOs = i12;
                aAnYcst11.rJCQt16 = -1;
                aAnYcst11.mTWLV = -1;
                aAnYcst11.uYRSwDm = -1;
                aAnYcst11.yxejkub = -1;
                return;
            case 6:
                if (i13 == 6) {
                    AAnYcst aAnYcst12 = mY3jR.ivfTYNl;
                    aAnYcst12.bsO5Vo = i12;
                    aAnYcst12.n84TFkA9 = -1;
                } else {
                    if (i13 != 7) {
                        throw new IllegalArgumentException("right to " + baBvqf(i13) + " undefined");
                    }
                    AAnYcst aAnYcst13 = mY3jR.ivfTYNl;
                    aAnYcst13.n84TFkA9 = i12;
                    aAnYcst13.bsO5Vo = -1;
                }
                mY3jR.ivfTYNl.sgXstV = i14;
                return;
            case 7:
                if (i13 == 7) {
                    AAnYcst aAnYcst14 = mY3jR.ivfTYNl;
                    aAnYcst14.c1pvtY = i12;
                    aAnYcst14.sMxPLer = -1;
                } else {
                    if (i13 != 6) {
                        throw new IllegalArgumentException("right to " + baBvqf(i13) + " undefined");
                    }
                    AAnYcst aAnYcst15 = mY3jR.ivfTYNl;
                    aAnYcst15.sMxPLer = i12;
                    aAnYcst15.c1pvtY = -1;
                }
                mY3jR.ivfTYNl.myMyVU = i14;
                return;
            default:
                throw new IllegalArgumentException(baBvqf(i11) + " to " + baBvqf(i13) + " unknown");
        }
    }

    public void pXVfQS(int i10, int i11) {
        mK94T(i10).eLbhX59K.aXYSYCVY = i11;
    }

    public void q1ORKN(int i10, ConstraintLayout.LayoutParams layoutParams) {
        MY3jR mY3jR;
        if (!this.dUI84.containsKey(Integer.valueOf(i10)) || (mY3jR = (MY3jR) this.dUI84.get(Integer.valueOf(i10))) == null) {
            return;
        }
        mY3jR.ivfTYNl(layoutParams);
    }

    public void qLLw0g(ConstraintLayout constraintLayout, boolean z10) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.dUI84.keySet());
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id2 = childAt.getId();
            if (!this.dUI84.containsKey(Integer.valueOf(id2))) {
                etmafb.MY3jR.zDWsfFRp(childAt);
            } else {
                if (this.osx7Pl0E && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id2 != -1 && this.dUI84.containsKey(Integer.valueOf(id2))) {
                    hashSet.remove(Integer.valueOf(id2));
                    MY3jR mY3jR = (MY3jR) this.dUI84.get(Integer.valueOf(id2));
                    if (mY3jR != null) {
                        if (childAt instanceof Barrier) {
                            mY3jR.ivfTYNl.supclA = 1;
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id2);
                            barrier.setType(mY3jR.ivfTYNl.oFBLnx7);
                            barrier.setMargin(mY3jR.ivfTYNl.gbFHS2);
                            barrier.setAllowsGoneWidget(mY3jR.ivfTYNl.iQPti);
                            AAnYcst aAnYcst = mY3jR.ivfTYNl;
                            int[] iArr = aAnYcst.cn2fu;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = aAnYcst.qCP0O;
                                if (str != null) {
                                    aAnYcst.cn2fu = c1pvtY(barrier, str);
                                    barrier.setReferencedIds(mY3jR.ivfTYNl.cn2fu);
                                }
                            }
                        }
                        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                        layoutParams.eLbhX59K();
                        mY3jR.ivfTYNl(layoutParams);
                        if (z10) {
                            androidx.constraintlayout.widget.MY3jR.rjljd6i(childAt, mY3jR.dUI84);
                        }
                        childAt.setLayoutParams(layoutParams);
                        LNd998w lNd998w = mY3jR.eLbhX59K;
                        if (lNd998w.eLbhX59K == 0) {
                            childAt.setVisibility(lNd998w.aXYSYCVY);
                        }
                        childAt.setAlpha(mY3jR.eLbhX59K.zDWsfFRp);
                        childAt.setRotation(mY3jR.osx7Pl0E.aXYSYCVY);
                        childAt.setRotationX(mY3jR.osx7Pl0E.eLbhX59K);
                        childAt.setRotationY(mY3jR.osx7Pl0E.zDWsfFRp);
                        childAt.setScaleX(mY3jR.osx7Pl0E.ivfTYNl);
                        childAt.setScaleY(mY3jR.osx7Pl0E.osx7Pl0E);
                        N1vNRFSd n1vNRFSd = mY3jR.osx7Pl0E;
                        if (n1vNRFSd.rjljd6i != -1) {
                            View viewFindViewById = ((View) childAt.getParent()).findViewById(mY3jR.osx7Pl0E.rjljd6i);
                            if (viewFindViewById != null) {
                                float top = (viewFindViewById.getTop() + viewFindViewById.getBottom()) / 2.0f;
                                float left = (viewFindViewById.getLeft() + viewFindViewById.getRight()) / 2.0f;
                                if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                    float left2 = left - childAt.getLeft();
                                    float top2 = top - childAt.getTop();
                                    childAt.setPivotX(left2);
                                    childAt.setPivotY(top2);
                                }
                            }
                        } else {
                            if (!Float.isNaN(n1vNRFSd.dUI84)) {
                                childAt.setPivotX(mY3jR.osx7Pl0E.dUI84);
                            }
                            if (!Float.isNaN(mY3jR.osx7Pl0E.oZ7qYn)) {
                                childAt.setPivotY(mY3jR.osx7Pl0E.oZ7qYn);
                            }
                        }
                        childAt.setTranslationX(mY3jR.osx7Pl0E.zPJpxWz);
                        childAt.setTranslationY(mY3jR.osx7Pl0E.qLLw0g);
                        childAt.setTranslationZ(mY3jR.osx7Pl0E.q1ORKN);
                        N1vNRFSd n1vNRFSd2 = mY3jR.osx7Pl0E;
                        if (n1vNRFSd2.uTIfLNK0) {
                            childAt.setElevation(n1vNRFSd2.uYRSwDm);
                        }
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            MY3jR mY3jR2 = (MY3jR) this.dUI84.get(num);
            if (mY3jR2 != null) {
                if (mY3jR2.ivfTYNl.supclA == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    AAnYcst aAnYcst2 = mY3jR2.ivfTYNl;
                    int[] iArr2 = aAnYcst2.cn2fu;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = aAnYcst2.qCP0O;
                        if (str2 != null) {
                            aAnYcst2.cn2fu = c1pvtY(barrier2, str2);
                            barrier2.setReferencedIds(mY3jR2.ivfTYNl.cn2fu);
                        }
                    }
                    barrier2.setType(mY3jR2.ivfTYNl.oFBLnx7);
                    barrier2.setMargin(mY3jR2.ivfTYNl.gbFHS2);
                    ConstraintLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.bsO5Vo();
                    mY3jR2.ivfTYNl(layoutParamsGenerateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, layoutParamsGenerateDefaultLayoutParams);
                }
                if (mY3jR2.ivfTYNl.eszJ2B0a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    mY3jR2.ivfTYNl(layoutParamsGenerateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, layoutParamsGenerateDefaultLayoutParams2);
                }
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = constraintLayout.getChildAt(i11);
            if (childAt2 instanceof ConstraintHelper) {
                ((ConstraintHelper) childAt2).rjljd6i(constraintLayout);
            }
        }
    }

    public void rJCQt16(RFQ3AA8 rfq3aa8) {
        this.dUI84.clear();
        for (Integer num : rfq3aa8.dUI84.keySet()) {
            MY3jR mY3jR = (MY3jR) rfq3aa8.dUI84.get(num);
            if (mY3jR != null) {
                this.dUI84.put(num, mY3jR.clone());
            }
        }
    }

    public void rjljd6i(ConstraintLayout constraintLayout) {
        qLLw0g(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public void rtsRj(int i10, int i11, int i12, int i13) {
        if (!this.dUI84.containsKey(Integer.valueOf(i10))) {
            this.dUI84.put(Integer.valueOf(i10), new MY3jR());
        }
        MY3jR mY3jR = (MY3jR) this.dUI84.get(Integer.valueOf(i10));
        if (mY3jR == null) {
            return;
        }
        switch (i11) {
            case 1:
                if (i13 == 1) {
                    AAnYcst aAnYcst = mY3jR.ivfTYNl;
                    aAnYcst.zPJpxWz = i12;
                    aAnYcst.qLLw0g = -1;
                    return;
                } else if (i13 == 2) {
                    AAnYcst aAnYcst2 = mY3jR.ivfTYNl;
                    aAnYcst2.qLLw0g = i12;
                    aAnYcst2.zPJpxWz = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + baBvqf(i13) + " undefined");
                }
            case 2:
                if (i13 == 1) {
                    AAnYcst aAnYcst3 = mY3jR.ivfTYNl;
                    aAnYcst3.q1ORKN = i12;
                    aAnYcst3.uTIfLNK0 = -1;
                    return;
                } else if (i13 == 2) {
                    AAnYcst aAnYcst4 = mY3jR.ivfTYNl;
                    aAnYcst4.uTIfLNK0 = i12;
                    aAnYcst4.q1ORKN = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + baBvqf(i13) + " undefined");
                }
            case 3:
                if (i13 == 3) {
                    AAnYcst aAnYcst5 = mY3jR.ivfTYNl;
                    aAnYcst5.uYRSwDm = i12;
                    aAnYcst5.yxejkub = -1;
                    aAnYcst5.jAM6dcNA = -1;
                    aAnYcst5.rtsRj = -1;
                    aAnYcst5.oyaOvpOs = -1;
                    return;
                }
                if (i13 != 4) {
                    throw new IllegalArgumentException("right to " + baBvqf(i13) + " undefined");
                }
                AAnYcst aAnYcst6 = mY3jR.ivfTYNl;
                aAnYcst6.yxejkub = i12;
                aAnYcst6.uYRSwDm = -1;
                aAnYcst6.jAM6dcNA = -1;
                aAnYcst6.rtsRj = -1;
                aAnYcst6.oyaOvpOs = -1;
                return;
            case 4:
                if (i13 == 4) {
                    AAnYcst aAnYcst7 = mY3jR.ivfTYNl;
                    aAnYcst7.rJCQt16 = i12;
                    aAnYcst7.mTWLV = -1;
                    aAnYcst7.jAM6dcNA = -1;
                    aAnYcst7.rtsRj = -1;
                    aAnYcst7.oyaOvpOs = -1;
                    return;
                }
                if (i13 != 3) {
                    throw new IllegalArgumentException("right to " + baBvqf(i13) + " undefined");
                }
                AAnYcst aAnYcst8 = mY3jR.ivfTYNl;
                aAnYcst8.mTWLV = i12;
                aAnYcst8.rJCQt16 = -1;
                aAnYcst8.jAM6dcNA = -1;
                aAnYcst8.rtsRj = -1;
                aAnYcst8.oyaOvpOs = -1;
                return;
            case 5:
                if (i13 == 5) {
                    AAnYcst aAnYcst9 = mY3jR.ivfTYNl;
                    aAnYcst9.jAM6dcNA = i12;
                    aAnYcst9.rJCQt16 = -1;
                    aAnYcst9.mTWLV = -1;
                    aAnYcst9.uYRSwDm = -1;
                    aAnYcst9.yxejkub = -1;
                    return;
                }
                if (i13 == 3) {
                    AAnYcst aAnYcst10 = mY3jR.ivfTYNl;
                    aAnYcst10.rtsRj = i12;
                    aAnYcst10.rJCQt16 = -1;
                    aAnYcst10.mTWLV = -1;
                    aAnYcst10.uYRSwDm = -1;
                    aAnYcst10.yxejkub = -1;
                    return;
                }
                if (i13 != 4) {
                    throw new IllegalArgumentException("right to " + baBvqf(i13) + " undefined");
                }
                AAnYcst aAnYcst11 = mY3jR.ivfTYNl;
                aAnYcst11.oyaOvpOs = i12;
                aAnYcst11.rJCQt16 = -1;
                aAnYcst11.mTWLV = -1;
                aAnYcst11.uYRSwDm = -1;
                aAnYcst11.yxejkub = -1;
                return;
            case 6:
                if (i13 == 6) {
                    AAnYcst aAnYcst12 = mY3jR.ivfTYNl;
                    aAnYcst12.bsO5Vo = i12;
                    aAnYcst12.n84TFkA9 = -1;
                    return;
                } else if (i13 == 7) {
                    AAnYcst aAnYcst13 = mY3jR.ivfTYNl;
                    aAnYcst13.n84TFkA9 = i12;
                    aAnYcst13.bsO5Vo = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + baBvqf(i13) + " undefined");
                }
            case 7:
                if (i13 == 7) {
                    AAnYcst aAnYcst14 = mY3jR.ivfTYNl;
                    aAnYcst14.c1pvtY = i12;
                    aAnYcst14.sMxPLer = -1;
                    return;
                } else if (i13 == 6) {
                    AAnYcst aAnYcst15 = mY3jR.ivfTYNl;
                    aAnYcst15.sMxPLer = i12;
                    aAnYcst15.c1pvtY = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + baBvqf(i13) + " undefined");
                }
            default:
                throw new IllegalArgumentException(baBvqf(i11) + " to " + baBvqf(i13) + " unknown");
        }
    }

    public void sMxPLer(int i10, float f10) {
        mK94T(i10).ivfTYNl.baBvqf = f10;
    }

    public void sVizei(RFQ3AA8 rfq3aa8) {
        for (Integer num : rfq3aa8.dUI84.keySet()) {
            num.intValue();
            MY3jR mY3jR = (MY3jR) rfq3aa8.dUI84.get(num);
            if (!this.dUI84.containsKey(num)) {
                this.dUI84.put(num, new MY3jR());
            }
            MY3jR mY3jR2 = (MY3jR) this.dUI84.get(num);
            if (mY3jR2 != null) {
                AAnYcst aAnYcst = mY3jR2.ivfTYNl;
                if (!aAnYcst.aXYSYCVY) {
                    aAnYcst.eszJ2B0a(mY3jR.ivfTYNl);
                }
                LNd998w lNd998w = mY3jR2.eLbhX59K;
                if (!lNd998w.eszJ2B0a) {
                    lNd998w.eszJ2B0a(mY3jR.eLbhX59K);
                }
                N1vNRFSd n1vNRFSd = mY3jR2.osx7Pl0E;
                if (!n1vNRFSd.eszJ2B0a) {
                    n1vNRFSd.eszJ2B0a(mY3jR.osx7Pl0E);
                }
                C0575RFQ3AA8 c0575rfq3aa8 = mY3jR2.zDWsfFRp;
                if (!c0575rfq3aa8.eszJ2B0a) {
                    c0575rfq3aa8.eszJ2B0a(mY3jR.zDWsfFRp);
                }
                for (String str : mY3jR.dUI84.keySet()) {
                    if (!mY3jR2.dUI84.containsKey(str)) {
                        mY3jR2.dUI84.put(str, (androidx.constraintlayout.widget.MY3jR) mY3jR.dUI84.get(str));
                    }
                }
            }
        }
    }

    public void uYRSwDm(int i10, int i11) {
        MY3jR mY3jR;
        if (!this.dUI84.containsKey(Integer.valueOf(i10)) || (mY3jR = (MY3jR) this.dUI84.get(Integer.valueOf(i10))) == null) {
            return;
        }
        switch (i11) {
            case 1:
                AAnYcst aAnYcst = mY3jR.ivfTYNl;
                aAnYcst.qLLw0g = -1;
                aAnYcst.zPJpxWz = -1;
                aAnYcst.egsKh = -1;
                aAnYcst.aNB31q = Integer.MIN_VALUE;
                return;
            case 2:
                AAnYcst aAnYcst2 = mY3jR.ivfTYNl;
                aAnYcst2.uTIfLNK0 = -1;
                aAnYcst2.q1ORKN = -1;
                aAnYcst2.ceTXybVl = -1;
                aAnYcst2.sVizei = Integer.MIN_VALUE;
                return;
            case 3:
                AAnYcst aAnYcst3 = mY3jR.ivfTYNl;
                aAnYcst3.yxejkub = -1;
                aAnYcst3.uYRSwDm = -1;
                aAnYcst3.d3penA = 0;
                aAnYcst3.fIz14cTt = Integer.MIN_VALUE;
                return;
            case 4:
                AAnYcst aAnYcst4 = mY3jR.ivfTYNl;
                aAnYcst4.mTWLV = -1;
                aAnYcst4.rJCQt16 = -1;
                aAnYcst4.f4bPf = 0;
                aAnYcst4.m7KrVcu = Integer.MIN_VALUE;
                return;
            case 5:
                AAnYcst aAnYcst5 = mY3jR.ivfTYNl;
                aAnYcst5.jAM6dcNA = -1;
                aAnYcst5.rtsRj = -1;
                aAnYcst5.oyaOvpOs = -1;
                aAnYcst5.ydGaB1bU = 0;
                aAnYcst5.yiLiUsMh = Integer.MIN_VALUE;
                return;
            case 6:
                AAnYcst aAnYcst6 = mY3jR.ivfTYNl;
                aAnYcst6.n84TFkA9 = -1;
                aAnYcst6.bsO5Vo = -1;
                aAnYcst6.sgXstV = 0;
                aAnYcst6.hOK23P5 = Integer.MIN_VALUE;
                return;
            case 7:
                AAnYcst aAnYcst7 = mY3jR.ivfTYNl;
                aAnYcst7.sMxPLer = -1;
                aAnYcst7.c1pvtY = -1;
                aAnYcst7.myMyVU = 0;
                aAnYcst7.rrOpSI = Integer.MIN_VALUE;
                return;
            case 8:
                AAnYcst aAnYcst8 = mY3jR.ivfTYNl;
                aAnYcst8.jdF33N = -1.0f;
                aAnYcst8.wtGiK9b = -1;
                aAnYcst8.nyeBEo = -1;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void wZvYQ(int i10, int i11) {
        mK94T(i10).ivfTYNl.jNLC3lHE = i11;
    }

    public int[] wtGiK9b() {
        Integer[] numArr = (Integer[]) this.dUI84.keySet().toArray(new Integer[0]);
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = numArr[i10].intValue();
        }
        return iArr;
    }

    public final void ydGaB1bU(Context context, MY3jR mY3jR, TypedArray typedArray, boolean z10) {
        if (z10) {
            aNB31q(context, mY3jR, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            if (index != XbU7b.Constraint_android_id && XbU7b.Constraint_android_layout_marginStart != index && XbU7b.Constraint_android_layout_marginEnd != index) {
                mY3jR.zDWsfFRp.eszJ2B0a = true;
                mY3jR.ivfTYNl.aXYSYCVY = true;
                mY3jR.eLbhX59K.eszJ2B0a = true;
                mY3jR.osx7Pl0E.eszJ2B0a = true;
            }
            switch (rjljd6i.get(index)) {
                case 1:
                    AAnYcst aAnYcst = mY3jR.ivfTYNl;
                    aAnYcst.jAM6dcNA = d3penA(typedArray, index, aAnYcst.jAM6dcNA);
                    break;
                case 2:
                    AAnYcst aAnYcst2 = mY3jR.ivfTYNl;
                    aAnYcst2.f4bPf = typedArray.getDimensionPixelSize(index, aAnYcst2.f4bPf);
                    break;
                case 3:
                    AAnYcst aAnYcst3 = mY3jR.ivfTYNl;
                    aAnYcst3.rJCQt16 = d3penA(typedArray, index, aAnYcst3.rJCQt16);
                    break;
                case 4:
                    AAnYcst aAnYcst4 = mY3jR.ivfTYNl;
                    aAnYcst4.mTWLV = d3penA(typedArray, index, aAnYcst4.mTWLV);
                    break;
                case 5:
                    mY3jR.ivfTYNl.eTQUrp = typedArray.getString(index);
                    break;
                case 6:
                    AAnYcst aAnYcst5 = mY3jR.ivfTYNl;
                    aAnYcst5.gA0EO = typedArray.getDimensionPixelOffset(index, aAnYcst5.gA0EO);
                    break;
                case 7:
                    AAnYcst aAnYcst6 = mY3jR.ivfTYNl;
                    aAnYcst6.fk0tr = typedArray.getDimensionPixelOffset(index, aAnYcst6.fk0tr);
                    break;
                case 8:
                    AAnYcst aAnYcst7 = mY3jR.ivfTYNl;
                    aAnYcst7.myMyVU = typedArray.getDimensionPixelSize(index, aAnYcst7.myMyVU);
                    break;
                case 9:
                    AAnYcst aAnYcst8 = mY3jR.ivfTYNl;
                    aAnYcst8.c1pvtY = d3penA(typedArray, index, aAnYcst8.c1pvtY);
                    break;
                case 10:
                    AAnYcst aAnYcst9 = mY3jR.ivfTYNl;
                    aAnYcst9.sMxPLer = d3penA(typedArray, index, aAnYcst9.sMxPLer);
                    break;
                case 11:
                    AAnYcst aAnYcst10 = mY3jR.ivfTYNl;
                    aAnYcst10.m7KrVcu = typedArray.getDimensionPixelSize(index, aAnYcst10.m7KrVcu);
                    break;
                case 12:
                    AAnYcst aAnYcst11 = mY3jR.ivfTYNl;
                    aAnYcst11.rrOpSI = typedArray.getDimensionPixelSize(index, aAnYcst11.rrOpSI);
                    break;
                case 13:
                    AAnYcst aAnYcst12 = mY3jR.ivfTYNl;
                    aAnYcst12.aNB31q = typedArray.getDimensionPixelSize(index, aAnYcst12.aNB31q);
                    break;
                case 14:
                    AAnYcst aAnYcst13 = mY3jR.ivfTYNl;
                    aAnYcst13.sVizei = typedArray.getDimensionPixelSize(index, aAnYcst13.sVizei);
                    break;
                case 15:
                    AAnYcst aAnYcst14 = mY3jR.ivfTYNl;
                    aAnYcst14.hOK23P5 = typedArray.getDimensionPixelSize(index, aAnYcst14.hOK23P5);
                    break;
                case 16:
                    AAnYcst aAnYcst15 = mY3jR.ivfTYNl;
                    aAnYcst15.fIz14cTt = typedArray.getDimensionPixelSize(index, aAnYcst15.fIz14cTt);
                    break;
                case 17:
                    AAnYcst aAnYcst16 = mY3jR.ivfTYNl;
                    aAnYcst16.osx7Pl0E = typedArray.getDimensionPixelOffset(index, aAnYcst16.osx7Pl0E);
                    break;
                case 18:
                    AAnYcst aAnYcst17 = mY3jR.ivfTYNl;
                    aAnYcst17.dUI84 = typedArray.getDimensionPixelOffset(index, aAnYcst17.dUI84);
                    break;
                case 19:
                    AAnYcst aAnYcst18 = mY3jR.ivfTYNl;
                    aAnYcst18.oZ7qYn = typedArray.getFloat(index, aAnYcst18.oZ7qYn);
                    break;
                case 20:
                    AAnYcst aAnYcst19 = mY3jR.ivfTYNl;
                    aAnYcst19.eImdmIyv = typedArray.getFloat(index, aAnYcst19.eImdmIyv);
                    break;
                case 21:
                    AAnYcst aAnYcst20 = mY3jR.ivfTYNl;
                    aAnYcst20.ivfTYNl = typedArray.getLayoutDimension(index, aAnYcst20.ivfTYNl);
                    break;
                case 22:
                    LNd998w lNd998w = mY3jR.eLbhX59K;
                    lNd998w.aXYSYCVY = typedArray.getInt(index, lNd998w.aXYSYCVY);
                    LNd998w lNd998w2 = mY3jR.eLbhX59K;
                    lNd998w2.aXYSYCVY = oZ7qYn[lNd998w2.aXYSYCVY];
                    break;
                case 23:
                    AAnYcst aAnYcst21 = mY3jR.ivfTYNl;
                    aAnYcst21.zDWsfFRp = typedArray.getLayoutDimension(index, aAnYcst21.zDWsfFRp);
                    break;
                case 24:
                    AAnYcst aAnYcst22 = mY3jR.ivfTYNl;
                    aAnYcst22.egsKh = typedArray.getDimensionPixelSize(index, aAnYcst22.egsKh);
                    break;
                case 25:
                    AAnYcst aAnYcst23 = mY3jR.ivfTYNl;
                    aAnYcst23.zPJpxWz = d3penA(typedArray, index, aAnYcst23.zPJpxWz);
                    break;
                case 26:
                    AAnYcst aAnYcst24 = mY3jR.ivfTYNl;
                    aAnYcst24.qLLw0g = d3penA(typedArray, index, aAnYcst24.qLLw0g);
                    break;
                case 27:
                    AAnYcst aAnYcst25 = mY3jR.ivfTYNl;
                    aAnYcst25.z3luKc = typedArray.getInt(index, aAnYcst25.z3luKc);
                    break;
                case 28:
                    AAnYcst aAnYcst26 = mY3jR.ivfTYNl;
                    aAnYcst26.ceTXybVl = typedArray.getDimensionPixelSize(index, aAnYcst26.ceTXybVl);
                    break;
                case 29:
                    AAnYcst aAnYcst27 = mY3jR.ivfTYNl;
                    aAnYcst27.q1ORKN = d3penA(typedArray, index, aAnYcst27.q1ORKN);
                    break;
                case 30:
                    AAnYcst aAnYcst28 = mY3jR.ivfTYNl;
                    aAnYcst28.uTIfLNK0 = d3penA(typedArray, index, aAnYcst28.uTIfLNK0);
                    break;
                case 31:
                    AAnYcst aAnYcst29 = mY3jR.ivfTYNl;
                    aAnYcst29.sgXstV = typedArray.getDimensionPixelSize(index, aAnYcst29.sgXstV);
                    break;
                case 32:
                    AAnYcst aAnYcst30 = mY3jR.ivfTYNl;
                    aAnYcst30.n84TFkA9 = d3penA(typedArray, index, aAnYcst30.n84TFkA9);
                    break;
                case 33:
                    AAnYcst aAnYcst31 = mY3jR.ivfTYNl;
                    aAnYcst31.bsO5Vo = d3penA(typedArray, index, aAnYcst31.bsO5Vo);
                    break;
                case 34:
                    AAnYcst aAnYcst32 = mY3jR.ivfTYNl;
                    aAnYcst32.d3penA = typedArray.getDimensionPixelSize(index, aAnYcst32.d3penA);
                    break;
                case 35:
                    AAnYcst aAnYcst33 = mY3jR.ivfTYNl;
                    aAnYcst33.yxejkub = d3penA(typedArray, index, aAnYcst33.yxejkub);
                    break;
                case 36:
                    AAnYcst aAnYcst34 = mY3jR.ivfTYNl;
                    aAnYcst34.uYRSwDm = d3penA(typedArray, index, aAnYcst34.uYRSwDm);
                    break;
                case 37:
                    AAnYcst aAnYcst35 = mY3jR.ivfTYNl;
                    aAnYcst35.mK94T = typedArray.getFloat(index, aAnYcst35.mK94T);
                    break;
                case 38:
                    mY3jR.eszJ2B0a = typedArray.getResourceId(index, mY3jR.eszJ2B0a);
                    break;
                case 39:
                    AAnYcst aAnYcst36 = mY3jR.ivfTYNl;
                    aAnYcst36.bzHsCEa = typedArray.getFloat(index, aAnYcst36.bzHsCEa);
                    break;
                case 40:
                    AAnYcst aAnYcst37 = mY3jR.ivfTYNl;
                    aAnYcst37.gOqrBax = typedArray.getFloat(index, aAnYcst37.gOqrBax);
                    break;
                case 41:
                    AAnYcst aAnYcst38 = mY3jR.ivfTYNl;
                    aAnYcst38.jNLC3lHE = typedArray.getInt(index, aAnYcst38.jNLC3lHE);
                    break;
                case 42:
                    AAnYcst aAnYcst39 = mY3jR.ivfTYNl;
                    aAnYcst39.kOOHmYh = typedArray.getInt(index, aAnYcst39.kOOHmYh);
                    break;
                case 43:
                    LNd998w lNd998w3 = mY3jR.eLbhX59K;
                    lNd998w3.zDWsfFRp = typedArray.getFloat(index, lNd998w3.zDWsfFRp);
                    break;
                case 44:
                    N1vNRFSd n1vNRFSd = mY3jR.osx7Pl0E;
                    n1vNRFSd.uTIfLNK0 = true;
                    n1vNRFSd.uYRSwDm = typedArray.getDimension(index, n1vNRFSd.uYRSwDm);
                    break;
                case 45:
                    N1vNRFSd n1vNRFSd2 = mY3jR.osx7Pl0E;
                    n1vNRFSd2.eLbhX59K = typedArray.getFloat(index, n1vNRFSd2.eLbhX59K);
                    break;
                case 46:
                    N1vNRFSd n1vNRFSd3 = mY3jR.osx7Pl0E;
                    n1vNRFSd3.zDWsfFRp = typedArray.getFloat(index, n1vNRFSd3.zDWsfFRp);
                    break;
                case 47:
                    N1vNRFSd n1vNRFSd4 = mY3jR.osx7Pl0E;
                    n1vNRFSd4.ivfTYNl = typedArray.getFloat(index, n1vNRFSd4.ivfTYNl);
                    break;
                case 48:
                    N1vNRFSd n1vNRFSd5 = mY3jR.osx7Pl0E;
                    n1vNRFSd5.osx7Pl0E = typedArray.getFloat(index, n1vNRFSd5.osx7Pl0E);
                    break;
                case 49:
                    N1vNRFSd n1vNRFSd6 = mY3jR.osx7Pl0E;
                    n1vNRFSd6.dUI84 = typedArray.getDimension(index, n1vNRFSd6.dUI84);
                    break;
                case 50:
                    N1vNRFSd n1vNRFSd7 = mY3jR.osx7Pl0E;
                    n1vNRFSd7.oZ7qYn = typedArray.getDimension(index, n1vNRFSd7.oZ7qYn);
                    break;
                case 51:
                    N1vNRFSd n1vNRFSd8 = mY3jR.osx7Pl0E;
                    n1vNRFSd8.zPJpxWz = typedArray.getDimension(index, n1vNRFSd8.zPJpxWz);
                    break;
                case 52:
                    N1vNRFSd n1vNRFSd9 = mY3jR.osx7Pl0E;
                    n1vNRFSd9.qLLw0g = typedArray.getDimension(index, n1vNRFSd9.qLLw0g);
                    break;
                case 53:
                    N1vNRFSd n1vNRFSd10 = mY3jR.osx7Pl0E;
                    n1vNRFSd10.q1ORKN = typedArray.getDimension(index, n1vNRFSd10.q1ORKN);
                    break;
                case 54:
                    AAnYcst aAnYcst40 = mY3jR.ivfTYNl;
                    aAnYcst40.wZvYQ = typedArray.getInt(index, aAnYcst40.wZvYQ);
                    break;
                case 55:
                    AAnYcst aAnYcst41 = mY3jR.ivfTYNl;
                    aAnYcst41.akPTh9t = typedArray.getInt(index, aAnYcst41.akPTh9t);
                    break;
                case 56:
                    AAnYcst aAnYcst42 = mY3jR.ivfTYNl;
                    aAnYcst42.oqgjooY = typedArray.getDimensionPixelSize(index, aAnYcst42.oqgjooY);
                    break;
                case 57:
                    AAnYcst aAnYcst43 = mY3jR.ivfTYNl;
                    aAnYcst43.htsFy = typedArray.getDimensionPixelSize(index, aAnYcst43.htsFy);
                    break;
                case 58:
                    AAnYcst aAnYcst44 = mY3jR.ivfTYNl;
                    aAnYcst44.dhljW = typedArray.getDimensionPixelSize(index, aAnYcst44.dhljW);
                    break;
                case 59:
                    AAnYcst aAnYcst45 = mY3jR.ivfTYNl;
                    aAnYcst45.pXVfQS = typedArray.getDimensionPixelSize(index, aAnYcst45.pXVfQS);
                    break;
                case 60:
                    N1vNRFSd n1vNRFSd11 = mY3jR.osx7Pl0E;
                    n1vNRFSd11.aXYSYCVY = typedArray.getFloat(index, n1vNRFSd11.aXYSYCVY);
                    break;
                case 61:
                    AAnYcst aAnYcst46 = mY3jR.ivfTYNl;
                    aAnYcst46.nyeBEo = d3penA(typedArray, index, aAnYcst46.nyeBEo);
                    break;
                case 62:
                    AAnYcst aAnYcst47 = mY3jR.ivfTYNl;
                    aAnYcst47.wtGiK9b = typedArray.getDimensionPixelSize(index, aAnYcst47.wtGiK9b);
                    break;
                case 63:
                    AAnYcst aAnYcst48 = mY3jR.ivfTYNl;
                    aAnYcst48.jdF33N = typedArray.getFloat(index, aAnYcst48.jdF33N);
                    break;
                case 64:
                    C0575RFQ3AA8 c0575rfq3aa8 = mY3jR.zDWsfFRp;
                    c0575rfq3aa8.aXYSYCVY = d3penA(typedArray, index, c0575rfq3aa8.aXYSYCVY);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        mY3jR.zDWsfFRp.zDWsfFRp = typedArray.getString(index);
                    } else {
                        mY3jR.zDWsfFRp.zDWsfFRp = gyka8qtx.RFQ3AA8.eLbhX59K[typedArray.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    mY3jR.zDWsfFRp.osx7Pl0E = typedArray.getInt(index, 0);
                    break;
                case 67:
                    C0575RFQ3AA8 c0575rfq3aa9 = mY3jR.zDWsfFRp;
                    c0575rfq3aa9.rjljd6i = typedArray.getFloat(index, c0575rfq3aa9.rjljd6i);
                    break;
                case 68:
                    LNd998w lNd998w4 = mY3jR.eLbhX59K;
                    lNd998w4.ivfTYNl = typedArray.getFloat(index, lNd998w4.ivfTYNl);
                    break;
                case 69:
                    mY3jR.ivfTYNl.baBvqf = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    mY3jR.ivfTYNl.zlPyDfl = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    break;
                case 72:
                    AAnYcst aAnYcst49 = mY3jR.ivfTYNl;
                    aAnYcst49.oFBLnx7 = typedArray.getInt(index, aAnYcst49.oFBLnx7);
                    break;
                case 73:
                    AAnYcst aAnYcst50 = mY3jR.ivfTYNl;
                    aAnYcst50.gbFHS2 = typedArray.getDimensionPixelSize(index, aAnYcst50.gbFHS2);
                    break;
                case 74:
                    mY3jR.ivfTYNl.qCP0O = typedArray.getString(index);
                    break;
                case 75:
                    AAnYcst aAnYcst51 = mY3jR.ivfTYNl;
                    aAnYcst51.iQPti = typedArray.getBoolean(index, aAnYcst51.iQPti);
                    break;
                case 76:
                    C0575RFQ3AA8 c0575rfq3aa10 = mY3jR.zDWsfFRp;
                    c0575rfq3aa10.ivfTYNl = typedArray.getInt(index, c0575rfq3aa10.ivfTYNl);
                    break;
                case 77:
                    mY3jR.ivfTYNl.e13FQ6 = typedArray.getString(index);
                    break;
                case 78:
                    LNd998w lNd998w5 = mY3jR.eLbhX59K;
                    lNd998w5.eLbhX59K = typedArray.getInt(index, lNd998w5.eLbhX59K);
                    break;
                case 79:
                    C0575RFQ3AA8 c0575rfq3aa11 = mY3jR.zDWsfFRp;
                    c0575rfq3aa11.dUI84 = typedArray.getFloat(index, c0575rfq3aa11.dUI84);
                    break;
                case 80:
                    AAnYcst aAnYcst52 = mY3jR.ivfTYNl;
                    aAnYcst52.ajI4U = typedArray.getBoolean(index, aAnYcst52.ajI4U);
                    break;
                case 81:
                    AAnYcst aAnYcst53 = mY3jR.ivfTYNl;
                    aAnYcst53.yRhi0ouT = typedArray.getBoolean(index, aAnYcst53.yRhi0ouT);
                    break;
                case 82:
                    C0575RFQ3AA8 c0575rfq3aa12 = mY3jR.zDWsfFRp;
                    c0575rfq3aa12.eLbhX59K = typedArray.getInteger(index, c0575rfq3aa12.eLbhX59K);
                    break;
                case 83:
                    N1vNRFSd n1vNRFSd12 = mY3jR.osx7Pl0E;
                    n1vNRFSd12.rjljd6i = d3penA(typedArray, index, n1vNRFSd12.rjljd6i);
                    break;
                case 84:
                    C0575RFQ3AA8 c0575rfq3aa13 = mY3jR.zDWsfFRp;
                    c0575rfq3aa13.qLLw0g = typedArray.getInteger(index, c0575rfq3aa13.qLLw0g);
                    break;
                case 85:
                    C0575RFQ3AA8 c0575rfq3aa14 = mY3jR.zDWsfFRp;
                    c0575rfq3aa14.zPJpxWz = typedArray.getFloat(index, c0575rfq3aa14.zPJpxWz);
                    break;
                case 86:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        mY3jR.zDWsfFRp.uYRSwDm = typedArray.getResourceId(index, -1);
                        C0575RFQ3AA8 c0575rfq3aa15 = mY3jR.zDWsfFRp;
                        if (c0575rfq3aa15.uYRSwDm != -1) {
                            c0575rfq3aa15.uTIfLNK0 = -2;
                        }
                    } else if (i11 == 3) {
                        mY3jR.zDWsfFRp.q1ORKN = typedArray.getString(index);
                        if (mY3jR.zDWsfFRp.q1ORKN.indexOf("/") > 0) {
                            mY3jR.zDWsfFRp.uYRSwDm = typedArray.getResourceId(index, -1);
                            mY3jR.zDWsfFRp.uTIfLNK0 = -2;
                        } else {
                            mY3jR.zDWsfFRp.uTIfLNK0 = -1;
                        }
                    } else {
                        C0575RFQ3AA8 c0575rfq3aa16 = mY3jR.zDWsfFRp;
                        c0575rfq3aa16.uTIfLNK0 = typedArray.getInteger(index, c0575rfq3aa16.uYRSwDm);
                    }
                    break;
                case 87:
                    Integer.toHexString(index);
                    rjljd6i.get(index);
                    break;
                case 88:
                case 89:
                case 90:
                default:
                    Integer.toHexString(index);
                    rjljd6i.get(index);
                    break;
                case 91:
                    AAnYcst aAnYcst54 = mY3jR.ivfTYNl;
                    aAnYcst54.rtsRj = d3penA(typedArray, index, aAnYcst54.rtsRj);
                    break;
                case 92:
                    AAnYcst aAnYcst55 = mY3jR.ivfTYNl;
                    aAnYcst55.oyaOvpOs = d3penA(typedArray, index, aAnYcst55.oyaOvpOs);
                    break;
                case 93:
                    AAnYcst aAnYcst56 = mY3jR.ivfTYNl;
                    aAnYcst56.ydGaB1bU = typedArray.getDimensionPixelSize(index, aAnYcst56.ydGaB1bU);
                    break;
                case 94:
                    AAnYcst aAnYcst57 = mY3jR.ivfTYNl;
                    aAnYcst57.yiLiUsMh = typedArray.getDimensionPixelSize(index, aAnYcst57.yiLiUsMh);
                    break;
                case 95:
                    f4bPf(mY3jR.ivfTYNl, typedArray, index, 0);
                    break;
                case 96:
                    f4bPf(mY3jR.ivfTYNl, typedArray, index, 1);
                    break;
                case 97:
                    AAnYcst aAnYcst58 = mY3jR.ivfTYNl;
                    aAnYcst58.rCZ0V = typedArray.getInt(index, aAnYcst58.rCZ0V);
                    break;
            }
        }
        AAnYcst aAnYcst59 = mY3jR.ivfTYNl;
        if (aAnYcst59.qCP0O != null) {
            aAnYcst59.cn2fu = null;
        }
    }

    public void yxejkub(Context context, int i10) {
        mTWLV((ConstraintLayout) LayoutInflater.from(context).inflate(i10, (ViewGroup) null));
    }

    public int z3luKc(int i10) {
        return mK94T(i10).ivfTYNl.zDWsfFRp;
    }

    public void zPJpxWz(ConstraintHelper constraintHelper, nxhfvpq.N1vNRFSd n1vNRFSd, ConstraintLayout.LayoutParams layoutParams, SparseArray sparseArray) {
        MY3jR mY3jR;
        int id2 = constraintHelper.getId();
        if (this.dUI84.containsKey(Integer.valueOf(id2)) && (mY3jR = (MY3jR) this.dUI84.get(Integer.valueOf(id2))) != null && (n1vNRFSd instanceof JQAVH)) {
            constraintHelper.yxejkub(mY3jR, (JQAVH) n1vNRFSd, layoutParams, sparseArray);
        }
    }
}
