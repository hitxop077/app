package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.GU39Hcg;
import androidx.constraintlayout.widget.N1vNRFSd;
import androidx.constraintlayout.widget.XbU7b;
import etmafb.VVpVRy;
import etmafb.W7Cnq5;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MY3jR {
    public final MotionLayout eszJ2B0a;
    public boolean jAM6dcNA;
    public float n84TFkA9;
    public float oyaOvpOs;
    public MotionLayout.GU39Hcg rJCQt16;
    public final LNd998w rtsRj;
    public MotionEvent uYRSwDm;
    public GU39Hcg aXYSYCVY = null;
    public AAnYcst eLbhX59K = null;
    public boolean zDWsfFRp = false;
    public ArrayList ivfTYNl = new ArrayList();
    public AAnYcst osx7Pl0E = null;
    public ArrayList dUI84 = new ArrayList();
    public SparseArray oZ7qYn = new SparseArray();
    public HashMap rjljd6i = new HashMap();
    public SparseIntArray zPJpxWz = new SparseIntArray();
    public boolean qLLw0g = false;
    public int q1ORKN = 400;
    public int uTIfLNK0 = 0;
    public boolean yxejkub = false;
    public boolean mTWLV = false;

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class InterpolatorC0571MY3jR implements Interpolator {
        public final /* synthetic */ gyka8qtx.RFQ3AA8 eszJ2B0a;

        public InterpolatorC0571MY3jR(MY3jR mY3jR, gyka8qtx.RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = rfq3aa8;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return (float) this.eszJ2B0a.eszJ2B0a(f10);
        }
    }

    public MY3jR(Context context, MotionLayout motionLayout, int i10) {
        this.eszJ2B0a = motionLayout;
        this.rtsRj = new LNd998w(motionLayout);
        f4bPf(context, i10);
        SparseArray sparseArray = this.oZ7qYn;
        int i11 = N1vNRFSd.motion_base;
        sparseArray.put(i11, new androidx.constraintlayout.widget.RFQ3AA8());
        this.rjljd6i.put("motion_base", Integer.valueOf(i11));
    }

    public static String akPTh9t(String str) {
        if (str == null) {
            return "";
        }
        int iIndexOf = str.indexOf(47);
        return iIndexOf < 0 ? str : str.substring(iIndexOf + 1);
    }

    public final void aNB31q(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), XbU7b.MotionScene);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == XbU7b.MotionScene_defaultDuration) {
                int i11 = typedArrayObtainStyledAttributes.getInt(index, this.q1ORKN);
                this.q1ORKN = i11;
                if (i11 < 8) {
                    this.q1ORKN = 8;
                }
            } else if (index == XbU7b.MotionScene_layoutDuringTransition) {
                this.uTIfLNK0 = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public float bsO5Vo() {
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst == null || aAnYcst.q1ORKN == null) {
            return 0.0f;
        }
        return this.eLbhX59K.q1ORKN.oZ7qYn();
    }

    public void bzHsCEa(boolean z10) {
        this.jAM6dcNA = z10;
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst == null || aAnYcst.q1ORKN == null) {
            return;
        }
        this.eLbhX59K.q1ORKN.c1pvtY(this.jAM6dcNA);
    }

    public float c1pvtY(float f10, float f11) {
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst == null || aAnYcst.q1ORKN == null) {
            return 0.0f;
        }
        return this.eLbhX59K.q1ORKN.zPJpxWz(f10, f11);
    }

    public final boolean ceTXybVl(int i10) {
        int i11 = this.zPJpxWz.get(i10);
        int size = this.zPJpxWz.size();
        while (i11 > 0) {
            if (i11 == i10) {
                return true;
            }
            int i12 = size - 1;
            if (size < 0) {
                return true;
            }
            i11 = this.zPJpxWz.get(i11);
            size = i12;
        }
        return false;
    }

    public final boolean d3penA() {
        return this.rJCQt16 != null;
    }

    public boolean dUI84(int i10, VVpVRy vVpVRy) {
        return this.rtsRj.zDWsfFRp(i10, vVpVRy);
    }

    public final int eImdmIyv(int i10) {
        int iELbhX59K;
        GU39Hcg gU39Hcg = this.aXYSYCVY;
        return (gU39Hcg == null || (iELbhX59K = gU39Hcg.eLbhX59K(i10, -1, -1)) == -1) ? i10 : iELbhX59K;
    }

    public float eTQUrp() {
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst == null || aAnYcst.q1ORKN == null) {
            return 0.0f;
        }
        return this.eLbhX59K.q1ORKN.q1ORKN();
    }

    public List egsKh(int i10) {
        int iEImdmIyv = eImdmIyv(i10);
        ArrayList arrayList = new ArrayList();
        for (AAnYcst aAnYcst : this.ivfTYNl) {
            if (aAnYcst.zDWsfFRp == iEImdmIyv || aAnYcst.eLbhX59K == iEImdmIyv) {
                arrayList.add(aAnYcst);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x009a  */
    public final void f4bPf(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            int eventType = xml.getEventType();
            AAnYcst aAnYcst = null;
            while (true) {
                if (eventType == 1) {
                    return;
                }
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    if (this.qLLw0g) {
                        System.out.getClass();
                    }
                    switch (name) {
                        case "MotionScene":
                            aNB31q(context, xml);
                            break;
                        case "Transition":
                            ArrayList arrayList = this.ivfTYNl;
                            aAnYcst = new AAnYcst(this, context, xml);
                            arrayList.add(aAnYcst);
                            if (this.eLbhX59K == null && !aAnYcst.aXYSYCVY) {
                                this.eLbhX59K = aAnYcst;
                                if (aAnYcst.q1ORKN != null) {
                                    this.eLbhX59K.q1ORKN.c1pvtY(this.jAM6dcNA);
                                }
                            }
                            if (!aAnYcst.aXYSYCVY) {
                                break;
                            } else {
                                if (aAnYcst.eLbhX59K == -1) {
                                    this.osx7Pl0E = aAnYcst;
                                } else {
                                    this.dUI84.add(aAnYcst);
                                }
                                this.ivfTYNl.remove(aAnYcst);
                                break;
                            }
                            break;
                        case "OnSwipe":
                            if (aAnYcst == null) {
                                context.getResources().getResourceEntryName(i10);
                                xml.getLineNumber();
                            }
                            if (aAnYcst == null) {
                                break;
                            } else {
                                aAnYcst.q1ORKN = new androidx.constraintlayout.motion.widget.AAnYcst(context, this.eszJ2B0a, xml);
                                break;
                            }
                            break;
                        case "OnClick":
                            if (aAnYcst == null) {
                                break;
                            } else {
                                aAnYcst.n84TFkA9(context, xml);
                                break;
                            }
                            break;
                        case "StateSet":
                            this.aXYSYCVY = new GU39Hcg(context, xml);
                            break;
                        case "ConstraintSet":
                            myMyVU(context, xml);
                            break;
                        case "include":
                        case "Include":
                            ydGaB1bU(context, xml);
                            break;
                        case "KeyFrameSet":
                            W7Cnq5 w7Cnq5 = new W7Cnq5(context, xml);
                            if (aAnYcst == null) {
                                break;
                            } else {
                                aAnYcst.qLLw0g.add(w7Cnq5);
                                break;
                            }
                            break;
                        case "ViewTransition":
                            this.rtsRj.eszJ2B0a(new RFQ3AA8(context, xml));
                            break;
                    }
                }
                eventType = xml.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    public void fIz14cTt(float f10, float f11) {
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst == null || aAnYcst.q1ORKN == null) {
            return;
        }
        this.eLbhX59K.q1ORKN.n84TFkA9(f10, f11);
    }

    public int fk0tr() {
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst == null) {
            return -1;
        }
        return aAnYcst.zDWsfFRp;
    }

    public float gA0EO() {
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst != null) {
            return aAnYcst.rjljd6i;
        }
        return 0.0f;
    }

    public void gOqrBax(int i10) {
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst != null) {
            aAnYcst.gA0EO(i10);
        } else {
            this.q1ORKN = i10;
        }
    }

    public void hOK23P5(MotionLayout motionLayout) {
        for (int i10 = 0; i10 < this.oZ7qYn.size(); i10++) {
            int iKeyAt = this.oZ7qYn.keyAt(i10);
            if (ceTXybVl(iKeyAt)) {
                return;
            }
            rrOpSI(iKeyAt, motionLayout);
        }
    }

    public final int jAM6dcNA(Context context, String str) {
        int identifier;
        if (str.contains("/")) {
            identifier = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
            if (this.qLLw0g) {
                System.out.getClass();
            }
        } else {
            identifier = -1;
        }
        return (identifier != -1 || str.length() <= 1) ? identifier : Integer.parseInt(str.substring(1));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0039  */
    /* JADX WARN: Code duplicated, block: B:40:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0096  */
    /* JADX WARN: Code duplicated, block: B:48:0x006d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0075 A[SYNTHETIC] */
    public void jNLC3lHE(int i10, int i11) {
        int iELbhX59K;
        int iELbhX59K2;
        AAnYcst aAnYcst;
        Iterator it2;
        AAnYcst aAnYcst2;
        AAnYcst aAnYcst3;
        AAnYcst aAnYcst4;
        GU39Hcg gU39Hcg = this.aXYSYCVY;
        if (gU39Hcg != null) {
            iELbhX59K = gU39Hcg.eLbhX59K(i10, -1, -1);
            if (iELbhX59K == -1) {
                iELbhX59K = i10;
            }
            iELbhX59K2 = this.aXYSYCVY.eLbhX59K(i11, -1, -1);
            if (iELbhX59K2 == -1) {
            }
            aAnYcst = this.eLbhX59K;
            if (aAnYcst == null && aAnYcst.eLbhX59K == i11 && this.eLbhX59K.zDWsfFRp == i10) {
                return;
            }
            it2 = this.ivfTYNl.iterator();
            while (true) {
                if (it2.hasNext()) {
                    aAnYcst2 = this.osx7Pl0E;
                    for (AAnYcst aAnYcst5 : this.dUI84) {
                        if (aAnYcst5.eLbhX59K == i11) {
                            aAnYcst2 = aAnYcst5;
                        }
                    }
                    aAnYcst3 = new AAnYcst(this, aAnYcst2);
                    aAnYcst3.zDWsfFRp = iELbhX59K;
                    aAnYcst3.eLbhX59K = iELbhX59K2;
                    if (iELbhX59K != -1) {
                        this.ivfTYNl.add(aAnYcst3);
                    }
                    this.eLbhX59K = aAnYcst3;
                    return;
                }
                aAnYcst4 = (AAnYcst) it2.next();
                if ((aAnYcst4.eLbhX59K != iELbhX59K2 && aAnYcst4.zDWsfFRp == iELbhX59K) || (aAnYcst4.eLbhX59K == i11 && aAnYcst4.zDWsfFRp == i10)) {
                    break;
                }
            }
            this.eLbhX59K = aAnYcst4;
            if (aAnYcst4 != null || aAnYcst4.q1ORKN == null) {
            }
            this.eLbhX59K.q1ORKN.c1pvtY(this.jAM6dcNA);
            return;
        }
        iELbhX59K = i10;
        iELbhX59K2 = i11;
        aAnYcst = this.eLbhX59K;
        if (aAnYcst == null) {
        }
        it2 = this.ivfTYNl.iterator();
        while (true) {
            if (it2.hasNext()) {
                aAnYcst2 = this.osx7Pl0E;
                while (r3.hasNext()) {
                    if (aAnYcst5.eLbhX59K == i11) {
                        aAnYcst2 = aAnYcst5;
                    }
                }
                aAnYcst3 = new AAnYcst(this, aAnYcst2);
                aAnYcst3.zDWsfFRp = iELbhX59K;
                aAnYcst3.eLbhX59K = iELbhX59K2;
                if (iELbhX59K != -1) {
                    this.ivfTYNl.add(aAnYcst3);
                }
                this.eLbhX59K = aAnYcst3;
                return;
            }
            aAnYcst4 = (AAnYcst) it2.next();
            if (aAnYcst4.eLbhX59K != iELbhX59K2) {
            }
        }
        this.eLbhX59K = aAnYcst4;
        if (aAnYcst4 != null) {
        }
    }

    public float jdF33N() {
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst == null || aAnYcst.q1ORKN == null) {
            return 0.0f;
        }
        return this.eLbhX59K.q1ORKN.yxejkub();
    }

    public void kOOHmYh(AAnYcst aAnYcst) {
        this.eLbhX59K = aAnYcst;
        if (aAnYcst == null || aAnYcst.q1ORKN == null) {
            return;
        }
        this.eLbhX59K.q1ORKN.c1pvtY(this.jAM6dcNA);
    }

    public void m7KrVcu(MotionEvent motionEvent, int i10, MotionLayout motionLayout) {
        MotionLayout.GU39Hcg gU39Hcg;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.rJCQt16 == null) {
            this.rJCQt16 = this.eszJ2B0a.oqgjooY();
        }
        this.rJCQt16.aXYSYCVY(motionEvent);
        if (i10 != -1) {
            int action = motionEvent.getAction();
            boolean z10 = false;
            if (action == 0) {
                this.oyaOvpOs = motionEvent.getRawX();
                this.n84TFkA9 = motionEvent.getRawY();
                this.uYRSwDm = motionEvent;
                this.yxejkub = false;
                if (this.eLbhX59K.q1ORKN != null) {
                    RectF rectFOsx7Pl0E = this.eLbhX59K.q1ORKN.osx7Pl0E(this.eszJ2B0a, rectF);
                    if (rectFOsx7Pl0E != null && !rectFOsx7Pl0E.contains(this.uYRSwDm.getX(), this.uYRSwDm.getY())) {
                        this.uYRSwDm = null;
                        this.yxejkub = true;
                        return;
                    }
                    RectF rectFMTWLV = this.eLbhX59K.q1ORKN.mTWLV(this.eszJ2B0a, rectF);
                    if (rectFMTWLV == null || rectFMTWLV.contains(this.uYRSwDm.getX(), this.uYRSwDm.getY())) {
                        this.mTWLV = false;
                    } else {
                        this.mTWLV = true;
                    }
                    this.eLbhX59K.q1ORKN.sMxPLer(this.oyaOvpOs, this.n84TFkA9);
                    return;
                }
                return;
            }
            if (action == 2 && !this.yxejkub) {
                float rawY = motionEvent.getRawY() - this.n84TFkA9;
                float rawX = motionEvent.getRawX() - this.oyaOvpOs;
                if ((rawX == 0.0d && rawY == 0.0d) || (motionEvent2 = this.uYRSwDm) == null) {
                    return;
                }
                AAnYcst aAnYcstRjljd6i = rjljd6i(i10, rawX, rawY, motionEvent2);
                if (aAnYcstRjljd6i != null) {
                    motionLayout.setTransition(aAnYcstRjljd6i);
                    RectF rectFMTWLV2 = this.eLbhX59K.q1ORKN.mTWLV(this.eszJ2B0a, rectF);
                    if (rectFMTWLV2 != null && !rectFMTWLV2.contains(this.uYRSwDm.getX(), this.uYRSwDm.getY())) {
                        z10 = true;
                    }
                    this.mTWLV = z10;
                    this.eLbhX59K.q1ORKN.mK94T(this.oyaOvpOs, this.n84TFkA9);
                }
            }
        }
        if (this.yxejkub) {
            return;
        }
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst != null && aAnYcst.q1ORKN != null && !this.mTWLV) {
            this.eLbhX59K.q1ORKN.rtsRj(motionEvent, this.rJCQt16, i10, this);
        }
        this.oyaOvpOs = motionEvent.getRawX();
        this.n84TFkA9 = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (gU39Hcg = this.rJCQt16) == null) {
            return;
        }
        gU39Hcg.eszJ2B0a();
        this.rJCQt16 = null;
        int i11 = motionLayout.fdmP9GD;
        if (i11 != -1) {
            oZ7qYn(motionLayout, i11);
        }
    }

    public int mK94T() {
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst == null || aAnYcst.q1ORKN == null) {
            return 0;
        }
        return this.eLbhX59K.q1ORKN.qLLw0g();
    }

    public int mTWLV() {
        AAnYcst aAnYcst = this.eLbhX59K;
        return aAnYcst != null ? aAnYcst.oZ7qYn : this.q1ORKN;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x0089  */
    /* JADX WARN: Code duplicated, block: B:9:0x0037  */
    public final int myMyVU(Context context, XmlPullParser xmlPullParser) {
        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
        rfq3aa8.bzHsCEa(false);
        int attributeCount = xmlPullParser.getAttributeCount();
        int iJAM6dcNA = -1;
        int iJAM6dcNA2 = -1;
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = xmlPullParser.getAttributeName(i10);
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            if (this.qLLw0g) {
                System.out.getClass();
            }
            attributeName.getClass();
            switch (attributeName) {
                case "deriveConstraintsFrom":
                    iJAM6dcNA2 = jAM6dcNA(context, attributeValue);
                    break;
                case "constraintRotate":
                    try {
                        rfq3aa8.zDWsfFRp = Integer.parseInt(attributeValue);
                        break;
                    } catch (NumberFormatException unused) {
                        attributeValue.getClass();
                        switch (attributeValue) {
                            case "x_left":
                                rfq3aa8.zDWsfFRp = 4;
                                break;
                            case "left":
                                rfq3aa8.zDWsfFRp = 2;
                                break;
                            case "none":
                                rfq3aa8.zDWsfFRp = 0;
                                break;
                            case "right":
                                rfq3aa8.zDWsfFRp = 1;
                                break;
                            case "x_right":
                                rfq3aa8.zDWsfFRp = 3;
                                break;
                        }
                    }
                    break;
                case "id":
                    iJAM6dcNA = jAM6dcNA(context, attributeValue);
                    this.rjljd6i.put(akPTh9t(attributeValue), Integer.valueOf(iJAM6dcNA));
                    rfq3aa8.aXYSYCVY = etmafb.MY3jR.eLbhX59K(context, iJAM6dcNA);
                    break;
            }
        }
        if (iJAM6dcNA != -1) {
            if (this.eszJ2B0a.lxTJQA != 0) {
                rfq3aa8.oqgjooY(true);
            }
            rfq3aa8.ceTXybVl(context, xmlPullParser);
            if (iJAM6dcNA2 != -1) {
                this.zPJpxWz.put(iJAM6dcNA, iJAM6dcNA2);
            }
            this.oZ7qYn.put(iJAM6dcNA, rfq3aa8);
        }
        return iJAM6dcNA;
    }

    public float n84TFkA9() {
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst == null || aAnYcst.q1ORKN == null) {
            return 0.0f;
        }
        return this.eLbhX59K.q1ORKN.dUI84();
    }

    public float nyeBEo() {
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst == null || aAnYcst.q1ORKN == null) {
            return 0.0f;
        }
        return this.eLbhX59K.q1ORKN.uTIfLNK0();
    }

    public boolean oZ7qYn(MotionLayout motionLayout, int i10) {
        AAnYcst aAnYcst;
        if (d3penA() || this.zDWsfFRp) {
            return false;
        }
        for (AAnYcst aAnYcst2 : this.ivfTYNl) {
            if (aAnYcst2.uYRSwDm != 0 && ((aAnYcst = this.eLbhX59K) != aAnYcst2 || !aAnYcst.jdF33N(2))) {
                if (i10 == aAnYcst2.zDWsfFRp && (aAnYcst2.uYRSwDm == 4 || aAnYcst2.uYRSwDm == 2)) {
                    MotionLayout.Bv3FS bv3FS = MotionLayout.Bv3FS.FINISHED;
                    motionLayout.setState(bv3FS);
                    motionLayout.setTransition(aAnYcst2);
                    if (aAnYcst2.uYRSwDm == 4) {
                        motionLayout.gbFHS2();
                        motionLayout.setState(MotionLayout.Bv3FS.SETUP);
                        motionLayout.setState(MotionLayout.Bv3FS.MOVING);
                    } else {
                        motionLayout.setProgress(1.0f);
                        motionLayout.fIz14cTt(true);
                        motionLayout.setState(MotionLayout.Bv3FS.SETUP);
                        motionLayout.setState(MotionLayout.Bv3FS.MOVING);
                        motionLayout.setState(bv3FS);
                        motionLayout.htsFy();
                    }
                    return true;
                }
                if (i10 == aAnYcst2.eLbhX59K && (aAnYcst2.uYRSwDm == 3 || aAnYcst2.uYRSwDm == 1)) {
                    MotionLayout.Bv3FS bv3FS2 = MotionLayout.Bv3FS.FINISHED;
                    motionLayout.setState(bv3FS2);
                    motionLayout.setTransition(aAnYcst2);
                    if (aAnYcst2.uYRSwDm == 3) {
                        motionLayout.cn2fu();
                        motionLayout.setState(MotionLayout.Bv3FS.SETUP);
                        motionLayout.setState(MotionLayout.Bv3FS.MOVING);
                    } else {
                        motionLayout.setProgress(0.0f);
                        motionLayout.fIz14cTt(true);
                        motionLayout.setState(MotionLayout.Bv3FS.SETUP);
                        motionLayout.setState(MotionLayout.Bv3FS.MOVING);
                        motionLayout.setState(bv3FS2);
                        motionLayout.htsFy();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public boolean oqgjooY() {
        Iterator it2 = this.ivfTYNl.iterator();
        while (it2.hasNext()) {
            if (((AAnYcst) it2.next()).q1ORKN != null) {
                return true;
            }
        }
        AAnYcst aAnYcst = this.eLbhX59K;
        return (aAnYcst == null || aAnYcst.q1ORKN == null) ? false : true;
    }

    public void osx7Pl0E(MotionLayout motionLayout, int i10) {
        for (AAnYcst aAnYcst : this.ivfTYNl) {
            if (aAnYcst.uTIfLNK0.size() > 0) {
                Iterator it2 = aAnYcst.uTIfLNK0.iterator();
                while (it2.hasNext()) {
                    ((AAnYcst.ViewOnClickListenerC0570MY3jR) it2.next()).eLbhX59K(motionLayout);
                }
            }
        }
        for (AAnYcst aAnYcst2 : this.dUI84) {
            if (aAnYcst2.uTIfLNK0.size() > 0) {
                Iterator it3 = aAnYcst2.uTIfLNK0.iterator();
                while (it3.hasNext()) {
                    ((AAnYcst.ViewOnClickListenerC0570MY3jR) it3.next()).eLbhX59K(motionLayout);
                }
            }
        }
        for (AAnYcst aAnYcst3 : this.ivfTYNl) {
            if (aAnYcst3.uTIfLNK0.size() > 0) {
                Iterator it4 = aAnYcst3.uTIfLNK0.iterator();
                while (it4.hasNext()) {
                    ((AAnYcst.ViewOnClickListenerC0570MY3jR) it4.next()).eszJ2B0a(motionLayout, i10, aAnYcst3);
                }
            }
        }
        for (AAnYcst aAnYcst4 : this.dUI84) {
            if (aAnYcst4.uTIfLNK0.size() > 0) {
                Iterator it5 = aAnYcst4.uTIfLNK0.iterator();
                while (it5.hasNext()) {
                    ((AAnYcst.ViewOnClickListenerC0570MY3jR) it5.next()).eszJ2B0a(motionLayout, i10, aAnYcst4);
                }
            }
        }
    }

    public void oyaOvpOs(VVpVRy vVpVRy) {
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst != null) {
            Iterator it2 = aAnYcst.qLLw0g.iterator();
            while (it2.hasNext()) {
                ((W7Cnq5) it2.next()).aXYSYCVY(vVpVRy);
            }
        } else {
            AAnYcst aAnYcst2 = this.osx7Pl0E;
            if (aAnYcst2 != null) {
                Iterator it3 = aAnYcst2.qLLw0g.iterator();
                while (it3.hasNext()) {
                    ((W7Cnq5) it3.next()).aXYSYCVY(vVpVRy);
                }
            }
        }
    }

    public androidx.constraintlayout.widget.RFQ3AA8 q1ORKN(int i10) {
        return uTIfLNK0(i10, -1, -1);
    }

    public int qLLw0g() {
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst == null || aAnYcst.q1ORKN == null) {
            return 0;
        }
        return this.eLbhX59K.q1ORKN.zDWsfFRp();
    }

    public int rJCQt16() {
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst == null) {
            return -1;
        }
        return aAnYcst.eLbhX59K;
    }

    public AAnYcst rjljd6i(int i10, float f10, float f11, MotionEvent motionEvent) {
        if (i10 == -1) {
            return this.eLbhX59K;
        }
        List<AAnYcst> listEgsKh = egsKh(i10);
        RectF rectF = new RectF();
        float f12 = 0.0f;
        AAnYcst aAnYcst = null;
        for (AAnYcst aAnYcst2 : listEgsKh) {
            if (!aAnYcst2.yxejkub && aAnYcst2.q1ORKN != null) {
                aAnYcst2.q1ORKN.c1pvtY(this.jAM6dcNA);
                RectF rectFMTWLV = aAnYcst2.q1ORKN.mTWLV(this.eszJ2B0a, rectF);
                if (rectFMTWLV == null || motionEvent == null || rectFMTWLV.contains(motionEvent.getX(), motionEvent.getY())) {
                    RectF rectFOsx7Pl0E = aAnYcst2.q1ORKN.osx7Pl0E(this.eszJ2B0a, rectF);
                    if (rectFOsx7Pl0E == null || motionEvent == null || rectFOsx7Pl0E.contains(motionEvent.getX(), motionEvent.getY())) {
                        float fEszJ2B0a = aAnYcst2.q1ORKN.eszJ2B0a(f10, f11);
                        if (aAnYcst2.q1ORKN.q1ORKN && motionEvent != null) {
                            float x10 = motionEvent.getX() - aAnYcst2.q1ORKN.rjljd6i;
                            float y10 = motionEvent.getY() - aAnYcst2.q1ORKN.zPJpxWz;
                            fEszJ2B0a = ((float) (Math.atan2(f11 + y10, f10 + x10) - Math.atan2(x10, y10))) * 10.0f;
                        }
                        float f13 = fEszJ2B0a * (aAnYcst2.eLbhX59K == i10 ? -1.0f : 1.1f);
                        if (f13 > f12) {
                            aAnYcst = aAnYcst2;
                            f12 = f13;
                        }
                    }
                }
            }
        }
        return aAnYcst;
    }

    public final void rrOpSI(int i10, MotionLayout motionLayout) {
        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = (androidx.constraintlayout.widget.RFQ3AA8) this.oZ7qYn.get(i10);
        rfq3aa8.eLbhX59K = rfq3aa8.aXYSYCVY;
        int i11 = this.zPJpxWz.get(i10);
        if (i11 > 0) {
            rrOpSI(i11, motionLayout);
            androidx.constraintlayout.widget.RFQ3AA8 rfq3aa9 = (androidx.constraintlayout.widget.RFQ3AA8) this.oZ7qYn.get(i11);
            if (rfq3aa9 == null) {
                etmafb.MY3jR.eLbhX59K(this.eszJ2B0a.getContext(), i11);
                return;
            }
            rfq3aa8.eLbhX59K += "/" + rfq3aa9.eLbhX59K;
            rfq3aa8.sVizei(rfq3aa9);
        } else {
            rfq3aa8.eLbhX59K += "  layout";
            rfq3aa8.fIz14cTt(motionLayout);
        }
        rfq3aa8.oZ7qYn(rfq3aa8);
    }

    public Interpolator rtsRj() {
        int i10 = this.eLbhX59K.ivfTYNl;
        if (i10 == -2) {
            return AnimationUtils.loadInterpolator(this.eszJ2B0a.getContext(), this.eLbhX59K.dUI84);
        }
        if (i10 == -1) {
            return new InterpolatorC0571MY3jR(this, gyka8qtx.RFQ3AA8.eLbhX59K(this.eLbhX59K.osx7Pl0E));
        }
        if (i10 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i10 == 1) {
            return new AccelerateInterpolator();
        }
        if (i10 == 2) {
            return new DecelerateInterpolator();
        }
        if (i10 == 4) {
            return new BounceInterpolator();
        }
        if (i10 == 5) {
            return new OvershootInterpolator();
        }
        if (i10 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    public boolean sMxPLer() {
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst == null || aAnYcst.q1ORKN == null) {
            return false;
        }
        return this.eLbhX59K.q1ORKN.rjljd6i();
    }

    public void sVizei(float f10, float f11) {
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst == null || aAnYcst.q1ORKN == null) {
            return;
        }
        this.eLbhX59K.q1ORKN.bsO5Vo(f10, f11);
    }

    public final int sgXstV(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return myMyVU(context, xml);
                }
            }
            return -1;
        } catch (IOException e10) {
            e10.printStackTrace();
            return -1;
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    public androidx.constraintlayout.widget.RFQ3AA8 uTIfLNK0(int i10, int i11, int i12) {
        int iELbhX59K;
        if (this.qLLw0g) {
            System.out.getClass();
            PrintStream printStream = System.out;
            this.oZ7qYn.size();
            printStream.getClass();
        }
        GU39Hcg gU39Hcg = this.aXYSYCVY;
        if (gU39Hcg != null && (iELbhX59K = gU39Hcg.eLbhX59K(i10, i11, i12)) != -1) {
            i10 = iELbhX59K;
        }
        if (this.oZ7qYn.get(i10) != null) {
            return (androidx.constraintlayout.widget.RFQ3AA8) this.oZ7qYn.get(i10);
        }
        etmafb.MY3jR.eLbhX59K(this.eszJ2B0a.getContext(), i10);
        SparseArray sparseArray = this.oZ7qYn;
        return (androidx.constraintlayout.widget.RFQ3AA8) sparseArray.get(sparseArray.keyAt(0));
    }

    public int[] uYRSwDm() {
        int size = this.oZ7qYn.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = this.oZ7qYn.keyAt(i10);
        }
        return iArr;
    }

    public void wZvYQ() {
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst == null || aAnYcst.q1ORKN == null) {
            return;
        }
        this.eLbhX59K.q1ORKN.eTQUrp();
    }

    public float wtGiK9b() {
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst == null || aAnYcst.q1ORKN == null) {
            return 0.0f;
        }
        return this.eLbhX59K.q1ORKN.uYRSwDm();
    }

    public final void ydGaB1bU(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), XbU7b.include);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == XbU7b.include_constraintSet) {
                sgXstV(context, typedArrayObtainStyledAttributes.getResourceId(index, -1));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void yiLiUsMh(int i10, androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8) {
        this.oZ7qYn.put(i10, rfq3aa8);
    }

    public ArrayList yxejkub() {
        return this.ivfTYNl;
    }

    public AAnYcst z3luKc(int i10) {
        for (AAnYcst aAnYcst : this.ivfTYNl) {
            if (aAnYcst.eszJ2B0a == i10) {
                return aAnYcst;
            }
        }
        return null;
    }

    public int zPJpxWz() {
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst != null) {
            return aAnYcst.mTWLV;
        }
        return -1;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public boolean aXYSYCVY;
        public int dUI84;
        public int eLbhX59K;
        public int eszJ2B0a;
        public int ivfTYNl;
        public int jAM6dcNA;
        public int mTWLV;
        public int oZ7qYn;
        public String osx7Pl0E;
        public androidx.constraintlayout.motion.widget.AAnYcst q1ORKN;
        public ArrayList qLLw0g;
        public int rJCQt16;
        public float rjljd6i;
        public ArrayList uTIfLNK0;
        public int uYRSwDm;
        public boolean yxejkub;
        public int zDWsfFRp;
        public final MY3jR zPJpxWz;

        /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class ViewOnClickListenerC0570MY3jR implements View.OnClickListener {
            public int gmzPK;
            public final AAnYcst njNibPNp;
            public int vo5p9AUA;

            public ViewOnClickListenerC0570MY3jR(Context context, AAnYcst aAnYcst, XmlPullParser xmlPullParser) {
                this.vo5p9AUA = -1;
                this.gmzPK = 17;
                this.njNibPNp = aAnYcst;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), XbU7b.OnClick);
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                for (int i10 = 0; i10 < indexCount; i10++) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i10);
                    if (index == XbU7b.OnClick_targetId) {
                        this.vo5p9AUA = typedArrayObtainStyledAttributes.getResourceId(index, this.vo5p9AUA);
                    } else if (index == XbU7b.OnClick_clickAction) {
                        this.gmzPK = typedArrayObtainStyledAttributes.getInt(index, this.gmzPK);
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            }

            public boolean aXYSYCVY(AAnYcst aAnYcst, MotionLayout motionLayout) {
                AAnYcst aAnYcst2 = this.njNibPNp;
                if (aAnYcst2 == aAnYcst) {
                    return true;
                }
                int i10 = aAnYcst2.eLbhX59K;
                int i11 = this.njNibPNp.zDWsfFRp;
                if (i11 == -1) {
                    return motionLayout.fdmP9GD != i10;
                }
                int i12 = motionLayout.fdmP9GD;
                return i12 == i11 || i12 == i10;
            }

            public void eLbhX59K(MotionLayout motionLayout) {
                View viewFindViewById;
                int i10 = this.vo5p9AUA;
                if (i10 == -1 || (viewFindViewById = motionLayout.findViewById(i10)) == null) {
                    return;
                }
                viewFindViewById.setOnClickListener(null);
            }

            public void eszJ2B0a(MotionLayout motionLayout, int i10, AAnYcst aAnYcst) {
                int i11 = this.vo5p9AUA;
                View viewFindViewById = motionLayout;
                if (i11 != -1) {
                    viewFindViewById = motionLayout.findViewById(i11);
                }
                if (viewFindViewById == null) {
                    return;
                }
                int i12 = aAnYcst.zDWsfFRp;
                int i13 = aAnYcst.eLbhX59K;
                if (i12 == -1) {
                    viewFindViewById.setOnClickListener(this);
                    return;
                }
                int i14 = this.gmzPK;
                boolean z10 = false;
                boolean z11 = ((i14 & 1) != 0 && i10 == i12) | ((i14 & 1) != 0 && i10 == i12) | ((i14 & 256) != 0 && i10 == i12) | ((i14 & 16) != 0 && i10 == i13);
                if ((i14 & 4096) != 0 && i10 == i13) {
                    z10 = true;
                }
                if (z11 || z10) {
                    viewFindViewById.setOnClickListener(this);
                }
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MotionLayout motionLayout = this.njNibPNp.zPJpxWz.eszJ2B0a;
                if (motionLayout.akPTh9t()) {
                    if (this.njNibPNp.zDWsfFRp == -1) {
                        int currentState = motionLayout.getCurrentState();
                        if (currentState == -1) {
                            motionLayout.qCP0O(this.njNibPNp.eLbhX59K);
                            return;
                        }
                        AAnYcst aAnYcst = new AAnYcst(this.njNibPNp.zPJpxWz, this.njNibPNp);
                        aAnYcst.zDWsfFRp = currentState;
                        aAnYcst.eLbhX59K = this.njNibPNp.eLbhX59K;
                        motionLayout.setTransition(aAnYcst);
                        motionLayout.gbFHS2();
                        return;
                    }
                    AAnYcst aAnYcst2 = this.njNibPNp.zPJpxWz.eLbhX59K;
                    int i10 = this.gmzPK;
                    boolean z10 = false;
                    boolean z11 = ((i10 & 1) == 0 && (i10 & 256) == 0) ? false : true;
                    boolean z12 = ((i10 & 16) == 0 && (i10 & 4096) == 0) ? false : true;
                    if (z11 && z12) {
                        AAnYcst aAnYcst3 = this.njNibPNp.zPJpxWz.eLbhX59K;
                        AAnYcst aAnYcst4 = this.njNibPNp;
                        if (aAnYcst3 != aAnYcst4) {
                            motionLayout.setTransition(aAnYcst4);
                        }
                        if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                            z12 = false;
                            z10 = z11;
                        }
                    } else {
                        z10 = z11;
                    }
                    if (aXYSYCVY(aAnYcst2, motionLayout)) {
                        if (z10 && (this.gmzPK & 1) != 0) {
                            motionLayout.setTransition(this.njNibPNp);
                            motionLayout.gbFHS2();
                            return;
                        }
                        if (z12 && (this.gmzPK & 16) != 0) {
                            motionLayout.setTransition(this.njNibPNp);
                            motionLayout.cn2fu();
                        } else if (z10 && (this.gmzPK & 256) != 0) {
                            motionLayout.setTransition(this.njNibPNp);
                            motionLayout.setProgress(1.0f);
                        } else {
                            if (!z12 || (this.gmzPK & 4096) == 0) {
                                return;
                            }
                            motionLayout.setTransition(this.njNibPNp);
                            motionLayout.setProgress(0.0f);
                        }
                    }
                }
            }
        }

        public AAnYcst(MY3jR mY3jR, AAnYcst aAnYcst) {
            this.eszJ2B0a = -1;
            this.aXYSYCVY = false;
            this.eLbhX59K = -1;
            this.zDWsfFRp = -1;
            this.ivfTYNl = 0;
            this.osx7Pl0E = null;
            this.dUI84 = -1;
            this.oZ7qYn = 400;
            this.rjljd6i = 0.0f;
            this.qLLw0g = new ArrayList();
            this.q1ORKN = null;
            this.uTIfLNK0 = new ArrayList();
            this.uYRSwDm = 0;
            this.yxejkub = false;
            this.mTWLV = -1;
            this.rJCQt16 = 0;
            this.jAM6dcNA = 0;
            this.zPJpxWz = mY3jR;
            this.oZ7qYn = mY3jR.q1ORKN;
            if (aAnYcst != null) {
                this.mTWLV = aAnYcst.mTWLV;
                this.ivfTYNl = aAnYcst.ivfTYNl;
                this.osx7Pl0E = aAnYcst.osx7Pl0E;
                this.dUI84 = aAnYcst.dUI84;
                this.oZ7qYn = aAnYcst.oZ7qYn;
                this.qLLw0g = aAnYcst.qLLw0g;
                this.rjljd6i = aAnYcst.rjljd6i;
                this.rJCQt16 = aAnYcst.rJCQt16;
            }
        }

        public final void bsO5Vo(MY3jR mY3jR, Context context, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                if (index == XbU7b.Transition_constraintSetEnd) {
                    this.eLbhX59K = typedArray.getResourceId(index, -1);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.eLbhX59K);
                    if ("layout".equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
                        rfq3aa8.egsKh(context, this.eLbhX59K);
                        mY3jR.oZ7qYn.append(this.eLbhX59K, rfq3aa8);
                    } else if ("xml".equals(resourceTypeName)) {
                        this.eLbhX59K = mY3jR.sgXstV(context, this.eLbhX59K);
                    }
                } else if (index == XbU7b.Transition_constraintSetStart) {
                    this.zDWsfFRp = typedArray.getResourceId(index, this.zDWsfFRp);
                    String resourceTypeName2 = context.getResources().getResourceTypeName(this.zDWsfFRp);
                    if ("layout".equals(resourceTypeName2)) {
                        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa9 = new androidx.constraintlayout.widget.RFQ3AA8();
                        rfq3aa9.egsKh(context, this.zDWsfFRp);
                        mY3jR.oZ7qYn.append(this.zDWsfFRp, rfq3aa9);
                    } else if ("xml".equals(resourceTypeName2)) {
                        this.zDWsfFRp = mY3jR.sgXstV(context, this.zDWsfFRp);
                    }
                } else if (index == XbU7b.Transition_motionInterpolator) {
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        int resourceId = typedArray.getResourceId(index, -1);
                        this.dUI84 = resourceId;
                        if (resourceId != -1) {
                            this.ivfTYNl = -2;
                        }
                    } else if (i11 == 3) {
                        String string = typedArray.getString(index);
                        this.osx7Pl0E = string;
                        if (string != null) {
                            if (string.indexOf("/") > 0) {
                                this.dUI84 = typedArray.getResourceId(index, -1);
                                this.ivfTYNl = -2;
                            } else {
                                this.ivfTYNl = -1;
                            }
                        }
                    } else {
                        this.ivfTYNl = typedArray.getInteger(index, this.ivfTYNl);
                    }
                } else if (index == XbU7b.Transition_duration) {
                    int i12 = typedArray.getInt(index, this.oZ7qYn);
                    this.oZ7qYn = i12;
                    if (i12 < 8) {
                        this.oZ7qYn = 8;
                    }
                } else if (index == XbU7b.Transition_staggered) {
                    this.rjljd6i = typedArray.getFloat(index, this.rjljd6i);
                } else if (index == XbU7b.Transition_autoTransition) {
                    this.uYRSwDm = typedArray.getInteger(index, this.uYRSwDm);
                } else if (index == XbU7b.Transition_android_id) {
                    this.eszJ2B0a = typedArray.getResourceId(index, this.eszJ2B0a);
                } else if (index == XbU7b.Transition_transitionDisable) {
                    this.yxejkub = typedArray.getBoolean(index, this.yxejkub);
                } else if (index == XbU7b.Transition_pathMotionArc) {
                    this.mTWLV = typedArray.getInteger(index, -1);
                } else if (index == XbU7b.Transition_layoutDuringTransition) {
                    this.rJCQt16 = typedArray.getInteger(index, 0);
                } else if (index == XbU7b.Transition_transitionFlags) {
                    this.jAM6dcNA = typedArray.getInteger(index, 0);
                }
            }
            if (this.zDWsfFRp == -1) {
                this.aXYSYCVY = true;
            }
        }

        public int c1pvtY() {
            return this.uYRSwDm;
        }

        public int eImdmIyv() {
            return this.eLbhX59K;
        }

        public int eTQUrp() {
            return this.zDWsfFRp;
        }

        public void egsKh(int i10) {
            this.mTWLV = i10;
        }

        public void fk0tr(int i10, String str, int i11) {
            this.ivfTYNl = i10;
            this.osx7Pl0E = str;
            this.dUI84 = i11;
        }

        public void gA0EO(int i10) {
            this.oZ7qYn = Math.max(i10, 8);
        }

        public boolean jdF33N(int i10) {
            return (i10 & this.jAM6dcNA) != 0;
        }

        public int mK94T() {
            return this.rJCQt16;
        }

        public void n84TFkA9(Context context, XmlPullParser xmlPullParser) {
            this.uTIfLNK0.add(new ViewOnClickListenerC0570MY3jR(context, this, xmlPullParser));
        }

        public androidx.constraintlayout.motion.widget.AAnYcst nyeBEo() {
            return this.q1ORKN;
        }

        public void oyaOvpOs(W7Cnq5 w7Cnq5) {
            this.qLLw0g.add(w7Cnq5);
        }

        public final void sMxPLer(MY3jR mY3jR, Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, XbU7b.Transition);
            bsO5Vo(mY3jR, context, typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
        }

        public boolean wtGiK9b() {
            return !this.yxejkub;
        }

        public void z3luKc(int i10) {
            androidx.constraintlayout.motion.widget.AAnYcst aAnYcstNyeBEo = nyeBEo();
            if (aAnYcstNyeBEo != null) {
                aAnYcstNyeBEo.eImdmIyv(i10);
            }
        }

        public AAnYcst(int i10, MY3jR mY3jR, int i11, int i12) {
            this.eszJ2B0a = -1;
            this.aXYSYCVY = false;
            this.eLbhX59K = -1;
            this.zDWsfFRp = -1;
            this.ivfTYNl = 0;
            this.osx7Pl0E = null;
            this.dUI84 = -1;
            this.oZ7qYn = 400;
            this.rjljd6i = 0.0f;
            this.qLLw0g = new ArrayList();
            this.q1ORKN = null;
            this.uTIfLNK0 = new ArrayList();
            this.uYRSwDm = 0;
            this.yxejkub = false;
            this.mTWLV = -1;
            this.rJCQt16 = 0;
            this.jAM6dcNA = 0;
            this.eszJ2B0a = i10;
            this.zPJpxWz = mY3jR;
            this.zDWsfFRp = i11;
            this.eLbhX59K = i12;
            this.oZ7qYn = mY3jR.q1ORKN;
            this.rJCQt16 = mY3jR.uTIfLNK0;
        }

        public AAnYcst(MY3jR mY3jR, Context context, XmlPullParser xmlPullParser) {
            this.eszJ2B0a = -1;
            this.aXYSYCVY = false;
            this.eLbhX59K = -1;
            this.zDWsfFRp = -1;
            this.ivfTYNl = 0;
            this.osx7Pl0E = null;
            this.dUI84 = -1;
            this.oZ7qYn = 400;
            this.rjljd6i = 0.0f;
            this.qLLw0g = new ArrayList();
            this.q1ORKN = null;
            this.uTIfLNK0 = new ArrayList();
            this.uYRSwDm = 0;
            this.yxejkub = false;
            this.mTWLV = -1;
            this.rJCQt16 = 0;
            this.jAM6dcNA = 0;
            this.oZ7qYn = mY3jR.q1ORKN;
            this.rJCQt16 = mY3jR.uTIfLNK0;
            this.zPJpxWz = mY3jR;
            sMxPLer(mY3jR, context, Xml.asAttributeSet(xmlPullParser));
        }
    }
}
