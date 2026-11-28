package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class GU39Hcg {
    public int eszJ2B0a = -1;
    public int aXYSYCVY = -1;
    public int eLbhX59K = -1;
    public SparseArray zDWsfFRp = new SparseArray();
    public SparseArray ivfTYNl = new SparseArray();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public float aXYSYCVY;
        public float eLbhX59K;
        public float eszJ2B0a;
        public int ivfTYNl;
        public boolean osx7Pl0E;
        public float zDWsfFRp;

        public AAnYcst(Context context, XmlPullParser xmlPullParser) {
            this.eszJ2B0a = Float.NaN;
            this.aXYSYCVY = Float.NaN;
            this.eLbhX59K = Float.NaN;
            this.zDWsfFRp = Float.NaN;
            this.ivfTYNl = -1;
            this.osx7Pl0E = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), XbU7b.Variant);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == XbU7b.Variant_constraints) {
                    this.ivfTYNl = typedArrayObtainStyledAttributes.getResourceId(index, this.ivfTYNl);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.ivfTYNl);
                    context.getResources().getResourceName(this.ivfTYNl);
                    if ("layout".equals(resourceTypeName)) {
                        this.osx7Pl0E = true;
                    }
                } else if (index == XbU7b.Variant_region_heightLessThan) {
                    this.zDWsfFRp = typedArrayObtainStyledAttributes.getDimension(index, this.zDWsfFRp);
                } else if (index == XbU7b.Variant_region_heightMoreThan) {
                    this.aXYSYCVY = typedArrayObtainStyledAttributes.getDimension(index, this.aXYSYCVY);
                } else if (index == XbU7b.Variant_region_widthLessThan) {
                    this.eLbhX59K = typedArrayObtainStyledAttributes.getDimension(index, this.eLbhX59K);
                } else if (index == XbU7b.Variant_region_widthMoreThan) {
                    this.eszJ2B0a = typedArrayObtainStyledAttributes.getDimension(index, this.eszJ2B0a);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public boolean eszJ2B0a(float f10, float f11) {
            if (!Float.isNaN(this.eszJ2B0a) && f10 < this.eszJ2B0a) {
                return false;
            }
            if (!Float.isNaN(this.aXYSYCVY) && f11 < this.aXYSYCVY) {
                return false;
            }
            if (Float.isNaN(this.eLbhX59K) || f10 <= this.eLbhX59K) {
                return Float.isNaN(this.zDWsfFRp) || f11 <= this.zDWsfFRp;
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public ArrayList aXYSYCVY = new ArrayList();
        public int eLbhX59K;
        public int eszJ2B0a;
        public boolean zDWsfFRp;

        public MY3jR(Context context, XmlPullParser xmlPullParser) {
            this.eLbhX59K = -1;
            this.zDWsfFRp = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), XbU7b.State);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == XbU7b.State_android_id) {
                    this.eszJ2B0a = typedArrayObtainStyledAttributes.getResourceId(index, this.eszJ2B0a);
                } else if (index == XbU7b.State_constraints) {
                    this.eLbhX59K = typedArrayObtainStyledAttributes.getResourceId(index, this.eLbhX59K);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.eLbhX59K);
                    context.getResources().getResourceName(this.eLbhX59K);
                    if ("layout".equals(resourceTypeName)) {
                        this.zDWsfFRp = true;
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public int aXYSYCVY(float f10, float f11) {
            for (int i10 = 0; i10 < this.aXYSYCVY.size(); i10++) {
                if (((AAnYcst) this.aXYSYCVY.get(i10)).eszJ2B0a(f10, f11)) {
                    return i10;
                }
            }
            return -1;
        }

        public void eszJ2B0a(AAnYcst aAnYcst) {
            this.aXYSYCVY.add(aAnYcst);
        }
    }

    public GU39Hcg(Context context, XmlPullParser xmlPullParser) {
        aXYSYCVY(context, xmlPullParser);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x007d  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void aXYSYCVY(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), XbU7b.StateSet);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == XbU7b.StateSet_defaultState) {
                this.eszJ2B0a = typedArrayObtainStyledAttributes.getResourceId(index, this.eszJ2B0a);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        try {
            int eventType = xmlPullParser.getEventType();
            MY3jR mY3jR = null;
            while (true) {
                byte b10 = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 0) {
                    xmlPullParser.getName();
                } else if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                b10 = 2;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 1301459538:
                            if (name.equals("LayoutDescription")) {
                                b10 = 0;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 1382829617:
                            if (!name.equals("StateSet")) {
                                b10 = -1;
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b10 = 3;
                            } else {
                                b10 = -1;
                            }
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    if (b10 == 2) {
                        mY3jR = new MY3jR(context, xmlPullParser);
                        this.zDWsfFRp.put(mY3jR.eszJ2B0a, mY3jR);
                    } else if (b10 == 3) {
                        AAnYcst aAnYcst = new AAnYcst(context, xmlPullParser);
                        if (mY3jR != null) {
                            mY3jR.eszJ2B0a(aAnYcst);
                        }
                    }
                } else if (eventType == 3 && "StateSet".equals(xmlPullParser.getName())) {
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

    public int eLbhX59K(int i10, int i11, int i12) {
        return zDWsfFRp(-1, i10, i11, i12);
    }

    public int eszJ2B0a(int i10, int i11, float f10, float f11) {
        MY3jR mY3jR = (MY3jR) this.zDWsfFRp.get(i11);
        if (mY3jR == null) {
            return i11;
        }
        if (f10 != -1.0f && f11 != -1.0f) {
            AAnYcst aAnYcst = null;
            for (AAnYcst aAnYcst2 : mY3jR.aXYSYCVY) {
                if (aAnYcst2.eszJ2B0a(f10, f11)) {
                    if (i10 != aAnYcst2.ivfTYNl) {
                        aAnYcst = aAnYcst2;
                    }
                }
            }
            return aAnYcst != null ? aAnYcst.ivfTYNl : mY3jR.eLbhX59K;
        }
        if (mY3jR.eLbhX59K != i10) {
            Iterator it2 = mY3jR.aXYSYCVY.iterator();
            while (it2.hasNext()) {
                if (i10 == ((AAnYcst) it2.next()).ivfTYNl) {
                }
            }
            return mY3jR.eLbhX59K;
        }
        return i10;
    }

    public int zDWsfFRp(int i10, int i11, float f10, float f11) {
        int iAXYSYCVY;
        if (i10 != i11) {
            MY3jR mY3jR = (MY3jR) this.zDWsfFRp.get(i11);
            if (mY3jR == null) {
                return -1;
            }
            int iAXYSYCVY2 = mY3jR.aXYSYCVY(f10, f11);
            return iAXYSYCVY2 == -1 ? mY3jR.eLbhX59K : ((AAnYcst) mY3jR.aXYSYCVY.get(iAXYSYCVY2)).ivfTYNl;
        }
        MY3jR mY3jR2 = i11 == -1 ? (MY3jR) this.zDWsfFRp.valueAt(0) : (MY3jR) this.zDWsfFRp.get(this.aXYSYCVY);
        if (mY3jR2 == null) {
            return -1;
        }
        if ((this.eLbhX59K == -1 || !((AAnYcst) mY3jR2.aXYSYCVY.get(i10)).eszJ2B0a(f10, f11)) && i10 != (iAXYSYCVY = mY3jR2.aXYSYCVY(f10, f11))) {
            return iAXYSYCVY == -1 ? mY3jR2.eLbhX59K : ((AAnYcst) mY3jR2.aXYSYCVY.get(iAXYSYCVY)).ivfTYNl;
        }
        return i10;
    }
}
