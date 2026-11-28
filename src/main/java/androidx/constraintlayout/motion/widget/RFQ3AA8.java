package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.Xml;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.N1vNRFSd;
import androidx.constraintlayout.widget.XbU7b;
import etmafb.VVpVRy;
import etmafb.W7Cnq5;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RFQ3AA8 {
    public androidx.constraintlayout.widget.RFQ3AA8.MY3jR dUI84;
    public int eszJ2B0a;
    public int ivfTYNl;
    public W7Cnq5 osx7Pl0E;
    public String qLLw0g;
    public Context yxejkub;
    public int zPJpxWz;
    public int aXYSYCVY = -1;
    public boolean eLbhX59K = false;
    public int zDWsfFRp = 0;
    public int oZ7qYn = -1;
    public int rjljd6i = -1;
    public int q1ORKN = 0;
    public String uTIfLNK0 = null;
    public int uYRSwDm = -1;
    public int mTWLV = -1;
    public int rJCQt16 = -1;
    public int jAM6dcNA = -1;
    public int rtsRj = -1;
    public int oyaOvpOs = -1;
    public int n84TFkA9 = -1;
    public int bsO5Vo = -1;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public final int aXYSYCVY;
        public long eLbhX59K;
        public final int eszJ2B0a;
        public int ivfTYNl;
        public LNd998w oZ7qYn;
        public int osx7Pl0E;
        public float q1ORKN;
        public float qLLw0g;
        public Interpolator rjljd6i;
        public long uTIfLNK0;
        public boolean yxejkub;
        public VVpVRy zDWsfFRp;
        public gyka8qtx.LNd998w dUI84 = new gyka8qtx.LNd998w();
        public boolean zPJpxWz = false;
        public Rect uYRSwDm = new Rect();

        public AAnYcst(LNd998w lNd998w, VVpVRy vVpVRy, int i10, int i11, int i12, Interpolator interpolator, int i13, int i14) {
            this.yxejkub = false;
            this.oZ7qYn = lNd998w;
            this.zDWsfFRp = vVpVRy;
            this.ivfTYNl = i10;
            this.osx7Pl0E = i11;
            long jNanoTime = System.nanoTime();
            this.eLbhX59K = jNanoTime;
            this.uTIfLNK0 = jNanoTime;
            this.oZ7qYn.aXYSYCVY(this);
            this.rjljd6i = interpolator;
            this.eszJ2B0a = i13;
            this.aXYSYCVY = i14;
            if (i12 == 3) {
                this.yxejkub = true;
            }
            this.q1ORKN = i10 == 0 ? Float.MAX_VALUE : 1.0f / i10;
            eszJ2B0a();
        }

        public void aXYSYCVY() {
            long jNanoTime = System.nanoTime();
            long j10 = jNanoTime - this.uTIfLNK0;
            this.uTIfLNK0 = jNanoTime;
            float f10 = this.qLLw0g + (((float) (j10 * 1.0E-6d)) * this.q1ORKN);
            this.qLLw0g = f10;
            if (f10 >= 1.0f) {
                this.qLLw0g = 1.0f;
            }
            Interpolator interpolator = this.rjljd6i;
            float interpolation = interpolator == null ? this.qLLw0g : interpolator.getInterpolation(this.qLLw0g);
            VVpVRy vVpVRy = this.zDWsfFRp;
            boolean zC1pvtY = vVpVRy.c1pvtY(vVpVRy.aXYSYCVY, interpolation, jNanoTime, this.dUI84);
            if (this.qLLw0g >= 1.0f) {
                if (this.eszJ2B0a != -1) {
                    this.zDWsfFRp.bsO5Vo().setTag(this.eszJ2B0a, Long.valueOf(System.nanoTime()));
                }
                if (this.aXYSYCVY != -1) {
                    this.zDWsfFRp.bsO5Vo().setTag(this.aXYSYCVY, null);
                }
                if (!this.yxejkub) {
                    this.oZ7qYn.dUI84(this);
                }
            }
            if (this.qLLw0g < 1.0f || zC1pvtY) {
                this.oZ7qYn.ivfTYNl();
            }
        }

        public void eLbhX59K() {
            long jNanoTime = System.nanoTime();
            long j10 = jNanoTime - this.uTIfLNK0;
            this.uTIfLNK0 = jNanoTime;
            float f10 = this.qLLw0g - (((float) (j10 * 1.0E-6d)) * this.q1ORKN);
            this.qLLw0g = f10;
            if (f10 < 0.0f) {
                this.qLLw0g = 0.0f;
            }
            Interpolator interpolator = this.rjljd6i;
            float interpolation = interpolator == null ? this.qLLw0g : interpolator.getInterpolation(this.qLLw0g);
            VVpVRy vVpVRy = this.zDWsfFRp;
            boolean zC1pvtY = vVpVRy.c1pvtY(vVpVRy.aXYSYCVY, interpolation, jNanoTime, this.dUI84);
            if (this.qLLw0g <= 0.0f) {
                if (this.eszJ2B0a != -1) {
                    this.zDWsfFRp.bsO5Vo().setTag(this.eszJ2B0a, Long.valueOf(System.nanoTime()));
                }
                if (this.aXYSYCVY != -1) {
                    this.zDWsfFRp.bsO5Vo().setTag(this.aXYSYCVY, null);
                }
                this.oZ7qYn.dUI84(this);
            }
            if (this.qLLw0g > 0.0f || zC1pvtY) {
                this.oZ7qYn.ivfTYNl();
            }
        }

        public void eszJ2B0a() {
            if (this.zPJpxWz) {
                eLbhX59K();
            } else {
                aXYSYCVY();
            }
        }

        public void ivfTYNl(boolean z10) {
            int i10;
            this.zPJpxWz = z10;
            if (z10 && (i10 = this.osx7Pl0E) != -1) {
                this.q1ORKN = i10 == 0 ? Float.MAX_VALUE : 1.0f / i10;
            }
            this.oZ7qYn.ivfTYNl();
            this.uTIfLNK0 = System.nanoTime();
        }

        public void zDWsfFRp(int i10, float f10, float f11) {
            if (i10 == 1) {
                if (this.zPJpxWz) {
                    return;
                }
                ivfTYNl(true);
            } else {
                if (i10 != 2) {
                    return;
                }
                this.zDWsfFRp.bsO5Vo().getHitRect(this.uYRSwDm);
                if (this.uYRSwDm.contains((int) f10, (int) f11) || this.zPJpxWz) {
                    return;
                }
                ivfTYNl(true);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Interpolator {
        public final /* synthetic */ gyka8qtx.RFQ3AA8 eszJ2B0a;

        public MY3jR(RFQ3AA8 rfq3aa8, gyka8qtx.RFQ3AA8 rfq3aa9) {
            this.eszJ2B0a = rfq3aa9;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return (float) this.eszJ2B0a.eszJ2B0a(f10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0086  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public RFQ3AA8(Context context, XmlPullParser xmlPullParser) {
        byte b10;
        this.yxejkub = context;
        try {
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case -1962203927:
                            if (!name.equals("ConstraintOverride")) {
                                b10 = -1;
                            } else {
                                b10 = 2;
                            }
                            break;
                        case -1239391468:
                            if (!name.equals("KeyFrameSet")) {
                                b10 = -1;
                            } else {
                                b10 = 1;
                            }
                            break;
                        case 61998586:
                            if (!name.equals("ViewTransition")) {
                                b10 = -1;
                            } else {
                                b10 = 0;
                            }
                            break;
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                b10 = -1;
                            } else {
                                b10 = 4;
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                b10 = -1;
                            } else {
                                b10 = 3;
                            }
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    if (b10 == 0) {
                        qLLw0g(context, xmlPullParser);
                    } else if (b10 == 1) {
                        this.osx7Pl0E = new W7Cnq5(context, xmlPullParser);
                    } else if (b10 == 2) {
                        this.dUI84 = androidx.constraintlayout.widget.RFQ3AA8.uTIfLNK0(context, xmlPullParser);
                    } else if (b10 == 3 || b10 == 4) {
                        androidx.constraintlayout.widget.MY3jR.oZ7qYn(context, xmlPullParser, this.dUI84.dUI84);
                    } else {
                        etmafb.MY3jR.eszJ2B0a();
                        xmlPullParser.getLineNumber();
                    }
                } else if (eventType == 3 && "ViewTransition".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    public static /* synthetic */ void eszJ2B0a(RFQ3AA8 rfq3aa8, View[] viewArr) {
        if (rfq3aa8.mTWLV != -1) {
            for (View view : viewArr) {
                view.setTag(rfq3aa8.mTWLV, Long.valueOf(System.nanoTime()));
            }
        }
        if (rfq3aa8.rJCQt16 != -1) {
            for (View view2 : viewArr) {
                view2.setTag(rfq3aa8.rJCQt16, null);
            }
        }
    }

    public void aXYSYCVY(LNd998w lNd998w, MotionLayout motionLayout, View view) {
        VVpVRy vVpVRy = new VVpVRy(view);
        vVpVRy.nyeBEo(view);
        this.osx7Pl0E.eszJ2B0a(vVpVRy);
        vVpVRy.ceTXybVl(motionLayout.getWidth(), motionLayout.getHeight(), this.oZ7qYn, System.nanoTime());
        new AAnYcst(lNd998w, vVpVRy, this.oZ7qYn, this.rjljd6i, this.aXYSYCVY, osx7Pl0E(motionLayout.getContext()), this.mTWLV, this.rJCQt16);
    }

    public int dUI84() {
        return this.oyaOvpOs;
    }

    public void eLbhX59K(LNd998w lNd998w, MotionLayout motionLayout, int i10, androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8, final View... viewArr) {
        if (this.eLbhX59K) {
            return;
        }
        int i11 = this.ivfTYNl;
        if (i11 == 2) {
            aXYSYCVY(lNd998w, motionLayout, viewArr[0]);
            return;
        }
        if (i11 == 1) {
            for (int i12 : motionLayout.getConstraintSetIds()) {
                if (i12 != i10) {
                    androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8YiLiUsMh = motionLayout.yiLiUsMh(i12);
                    for (View view : viewArr) {
                        androidx.constraintlayout.widget.RFQ3AA8.MY3jR mY3jRETQUrp = rfq3aa8YiLiUsMh.eTQUrp(view.getId());
                        androidx.constraintlayout.widget.RFQ3AA8.MY3jR mY3jR = this.dUI84;
                        if (mY3jR != null) {
                            mY3jR.zDWsfFRp(mY3jRETQUrp);
                            mY3jRETQUrp.dUI84.putAll(this.dUI84.dUI84);
                        }
                    }
                }
            }
        }
        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa9 = new androidx.constraintlayout.widget.RFQ3AA8();
        rfq3aa9.rJCQt16(rfq3aa8);
        for (View view2 : viewArr) {
            androidx.constraintlayout.widget.RFQ3AA8.MY3jR mY3jRETQUrp2 = rfq3aa9.eTQUrp(view2.getId());
            androidx.constraintlayout.widget.RFQ3AA8.MY3jR mY3jR2 = this.dUI84;
            if (mY3jR2 != null) {
                mY3jR2.zDWsfFRp(mY3jRETQUrp2);
                mY3jRETQUrp2.dUI84.putAll(this.dUI84.dUI84);
            }
        }
        motionLayout.rCZ0V(i10, rfq3aa9);
        int i13 = N1vNRFSd.view_transition;
        motionLayout.rCZ0V(i13, rfq3aa8);
        motionLayout.setState(i13, -1, -1);
        androidx.constraintlayout.motion.widget.MY3jR.AAnYcst aAnYcst = new androidx.constraintlayout.motion.widget.MY3jR.AAnYcst(-1, motionLayout.njNibPNp, i13, i10);
        for (View view3 : viewArr) {
            uTIfLNK0(aAnYcst, view3);
        }
        motionLayout.setTransition(aAnYcst);
        motionLayout.supclA(new Runnable() { // from class: etmafb.VI3TfJlk
            @Override // java.lang.Runnable
            public final void run() {
                androidx.constraintlayout.motion.widget.RFQ3AA8.eszJ2B0a(this.njNibPNp, viewArr);
            }
        });
    }

    public int ivfTYNl() {
        return this.eszJ2B0a;
    }

    public int oZ7qYn() {
        return this.n84TFkA9;
    }

    public Interpolator osx7Pl0E(Context context) {
        int i10 = this.q1ORKN;
        if (i10 == -2) {
            return AnimationUtils.loadInterpolator(context, this.uYRSwDm);
        }
        if (i10 == -1) {
            return new MY3jR(this, gyka8qtx.RFQ3AA8.eLbhX59K(this.uTIfLNK0));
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

    public boolean q1ORKN(int i10) {
        int i11 = this.aXYSYCVY;
        if (i11 == 1) {
            return i10 == 0;
        }
        if (i11 == 2) {
            return i10 == 1;
        }
        return i11 == 3 && i10 == 0;
    }

    public final void qLLw0g(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), XbU7b.ViewTransition);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == XbU7b.ViewTransition_android_id) {
                this.eszJ2B0a = typedArrayObtainStyledAttributes.getResourceId(index, this.eszJ2B0a);
            } else if (index == XbU7b.ViewTransition_motionTarget) {
                if (MotionLayout.cb8NZGY) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.zPJpxWz);
                    this.zPJpxWz = resourceId;
                    if (resourceId == -1) {
                        this.qLLw0g = typedArrayObtainStyledAttributes.getString(index);
                    }
                } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                    this.qLLw0g = typedArrayObtainStyledAttributes.getString(index);
                } else {
                    this.zPJpxWz = typedArrayObtainStyledAttributes.getResourceId(index, this.zPJpxWz);
                }
            } else if (index == XbU7b.ViewTransition_onStateTransition) {
                this.aXYSYCVY = typedArrayObtainStyledAttributes.getInt(index, this.aXYSYCVY);
            } else if (index == XbU7b.ViewTransition_transitionDisable) {
                this.eLbhX59K = typedArrayObtainStyledAttributes.getBoolean(index, this.eLbhX59K);
            } else if (index == XbU7b.ViewTransition_pathMotionArc) {
                this.zDWsfFRp = typedArrayObtainStyledAttributes.getInt(index, this.zDWsfFRp);
            } else if (index == XbU7b.ViewTransition_duration) {
                this.oZ7qYn = typedArrayObtainStyledAttributes.getInt(index, this.oZ7qYn);
            } else if (index == XbU7b.ViewTransition_upDuration) {
                this.rjljd6i = typedArrayObtainStyledAttributes.getInt(index, this.rjljd6i);
            } else if (index == XbU7b.ViewTransition_viewTransitionMode) {
                this.ivfTYNl = typedArrayObtainStyledAttributes.getInt(index, this.ivfTYNl);
            } else if (index == XbU7b.ViewTransition_motionInterpolator) {
                int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i11 == 1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.uYRSwDm = resourceId2;
                    if (resourceId2 != -1) {
                        this.q1ORKN = -2;
                    }
                } else if (i11 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.uTIfLNK0 = string;
                    if (string == null || string.indexOf("/") <= 0) {
                        this.q1ORKN = -1;
                    } else {
                        this.uYRSwDm = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.q1ORKN = -2;
                    }
                } else {
                    this.q1ORKN = typedArrayObtainStyledAttributes.getInteger(index, this.q1ORKN);
                }
            } else if (index == XbU7b.ViewTransition_setsTag) {
                this.mTWLV = typedArrayObtainStyledAttributes.getResourceId(index, this.mTWLV);
            } else if (index == XbU7b.ViewTransition_clearsTag) {
                this.rJCQt16 = typedArrayObtainStyledAttributes.getResourceId(index, this.rJCQt16);
            } else if (index == XbU7b.ViewTransition_ifTagSet) {
                this.jAM6dcNA = typedArrayObtainStyledAttributes.getResourceId(index, this.jAM6dcNA);
            } else if (index == XbU7b.ViewTransition_ifTagNotSet) {
                this.rtsRj = typedArrayObtainStyledAttributes.getResourceId(index, this.rtsRj);
            } else if (index == XbU7b.ViewTransition_SharedValueId) {
                this.n84TFkA9 = typedArrayObtainStyledAttributes.getResourceId(index, this.n84TFkA9);
            } else if (index == XbU7b.ViewTransition_SharedValue) {
                this.oyaOvpOs = typedArrayObtainStyledAttributes.getInteger(index, this.oyaOvpOs);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public int rjljd6i() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "ViewTransition(" + etmafb.MY3jR.eLbhX59K(this.yxejkub, this.eszJ2B0a) + ")";
    }

    public final void uTIfLNK0(androidx.constraintlayout.motion.widget.MY3jR.AAnYcst aAnYcst, View view) {
        int i10 = this.oZ7qYn;
        if (i10 != -1) {
            aAnYcst.gA0EO(i10);
        }
        aAnYcst.egsKh(this.zDWsfFRp);
        aAnYcst.fk0tr(this.q1ORKN, this.uTIfLNK0, this.uYRSwDm);
        int id2 = view.getId();
        W7Cnq5 w7Cnq5 = this.osx7Pl0E;
        if (w7Cnq5 != null) {
            ArrayList arrayListZDWsfFRp = w7Cnq5.zDWsfFRp(-1);
            W7Cnq5 w7Cnq6 = new W7Cnq5();
            Iterator it2 = arrayListZDWsfFRp.iterator();
            while (it2.hasNext()) {
                w7Cnq6.eLbhX59K(((etmafb.LNd998w) it2.next()).clone().rjljd6i(id2));
            }
            aAnYcst.oyaOvpOs(w7Cnq6);
        }
    }

    public boolean zDWsfFRp(View view) {
        int i10 = this.jAM6dcNA;
        boolean z10 = i10 == -1 || view.getTag(i10) != null;
        int i11 = this.rtsRj;
        return z10 && (i11 == -1 || view.getTag(i11) == null);
    }

    public boolean zPJpxWz(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.zPJpxWz == -1 && this.qLLw0g == null) || !zDWsfFRp(view)) {
            return false;
        }
        if (view.getId() == this.zPJpxWz) {
            return true;
        }
        return this.qLLw0g != null && (view.getLayoutParams() instanceof ConstraintLayout.LayoutParams) && (str = ((ConstraintLayout.LayoutParams) view.getLayoutParams()).htsFy) != null && str.matches(this.qLLw0g);
    }
}
