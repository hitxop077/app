package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AAnYcst {
    public RFQ3AA8 aXYSYCVY;
    public final ConstraintLayout eszJ2B0a;
    public int eLbhX59K = -1;
    public int zDWsfFRp = -1;
    public SparseArray ivfTYNl = new SparseArray();
    public SparseArray osx7Pl0E = new SparseArray();

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C0572AAnYcst {
        public float aXYSYCVY;
        public float eLbhX59K;
        public float eszJ2B0a;
        public int ivfTYNl;
        public RFQ3AA8 osx7Pl0E;
        public float zDWsfFRp;

        public C0572AAnYcst(Context context, XmlPullParser xmlPullParser) {
            this.eszJ2B0a = Float.NaN;
            this.aXYSYCVY = Float.NaN;
            this.eLbhX59K = Float.NaN;
            this.zDWsfFRp = Float.NaN;
            this.ivfTYNl = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), XbU7b.Variant);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == XbU7b.Variant_constraints) {
                    this.ivfTYNl = typedArrayObtainStyledAttributes.getResourceId(index, this.ivfTYNl);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.ivfTYNl);
                    context.getResources().getResourceName(this.ivfTYNl);
                    if ("layout".equals(resourceTypeName)) {
                        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
                        this.osx7Pl0E = rfq3aa8;
                        rfq3aa8.yxejkub(context, this.ivfTYNl);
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
        public RFQ3AA8 zDWsfFRp;

        public MY3jR(Context context, XmlPullParser xmlPullParser) {
            this.eLbhX59K = -1;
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
                        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
                        this.zDWsfFRp = rfq3aa8;
                        rfq3aa8.yxejkub(context, this.eLbhX59K);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public int aXYSYCVY(float f10, float f11) {
            for (int i10 = 0; i10 < this.aXYSYCVY.size(); i10++) {
                if (((C0572AAnYcst) this.aXYSYCVY.get(i10)).eszJ2B0a(f10, f11)) {
                    return i10;
                }
            }
            return -1;
        }

        public void eszJ2B0a(C0572AAnYcst c0572AAnYcst) {
            this.aXYSYCVY.add(c0572AAnYcst);
        }
    }

    public AAnYcst(Context context, ConstraintLayout constraintLayout, int i10) {
        this.eszJ2B0a = constraintLayout;
        eszJ2B0a(context, i10);
    }

    public final void aXYSYCVY(Context context, XmlPullParser xmlPullParser) {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = xmlPullParser.getAttributeName(i10);
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1 && attributeValue.length() > 1) {
                    identifier = Integer.parseInt(attributeValue.substring(1));
                }
                rfq3aa8.ceTXybVl(context, xmlPullParser);
                this.osx7Pl0E.put(identifier, rfq3aa8);
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void eszJ2B0a(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            int eventType = xml.getEventType();
            MY3jR mY3jR = null;
            while (true) {
                byte b10 = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (!name.equals("ConstraintSet")) {
                                b10 = -1;
                            } else {
                                b10 = 4;
                            }
                            break;
                        case 80204913:
                            if (!name.equals("State")) {
                                b10 = -1;
                            } else {
                                b10 = 2;
                            }
                            break;
                        case 1382829617:
                            if (!name.equals("StateSet")) {
                                b10 = -1;
                            }
                            break;
                        case 1657696882:
                            if (!name.equals("layoutDescription")) {
                                b10 = -1;
                            } else {
                                b10 = 0;
                            }
                            break;
                        case 1901439077:
                            if (!name.equals("Variant")) {
                                b10 = -1;
                            } else {
                                b10 = 3;
                            }
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    if (b10 == 2) {
                        mY3jR = new MY3jR(context, xml);
                        this.ivfTYNl.put(mY3jR.eszJ2B0a, mY3jR);
                    } else if (b10 == 3) {
                        C0572AAnYcst c0572AAnYcst = new C0572AAnYcst(context, xml);
                        if (mY3jR != null) {
                            mY3jR.eszJ2B0a(c0572AAnYcst);
                        }
                    } else if (b10 == 4) {
                        aXYSYCVY(context, xml);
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

    public void zDWsfFRp(int i10, float f10, float f11) {
        int iAXYSYCVY;
        int i11 = this.eLbhX59K;
        if (i11 != i10) {
            this.eLbhX59K = i10;
            MY3jR mY3jR = (MY3jR) this.ivfTYNl.get(i10);
            int iAXYSYCVY2 = mY3jR.aXYSYCVY(f10, f11);
            RFQ3AA8 rfq3aa8 = iAXYSYCVY2 == -1 ? mY3jR.zDWsfFRp : ((C0572AAnYcst) mY3jR.aXYSYCVY.get(iAXYSYCVY2)).osx7Pl0E;
            if (iAXYSYCVY2 != -1) {
                int i12 = ((C0572AAnYcst) mY3jR.aXYSYCVY.get(iAXYSYCVY2)).ivfTYNl;
            }
            if (rfq3aa8 == null) {
                return;
            }
            this.zDWsfFRp = iAXYSYCVY2;
            rfq3aa8.rjljd6i(this.eszJ2B0a);
            return;
        }
        MY3jR mY3jR2 = i10 == -1 ? (MY3jR) this.ivfTYNl.valueAt(0) : (MY3jR) this.ivfTYNl.get(i11);
        int i13 = this.zDWsfFRp;
        if ((i13 == -1 || !((C0572AAnYcst) mY3jR2.aXYSYCVY.get(i13)).eszJ2B0a(f10, f11)) && this.zDWsfFRp != (iAXYSYCVY = mY3jR2.aXYSYCVY(f10, f11))) {
            RFQ3AA8 rfq3aa9 = iAXYSYCVY == -1 ? this.aXYSYCVY : ((C0572AAnYcst) mY3jR2.aXYSYCVY.get(iAXYSYCVY)).osx7Pl0E;
            if (iAXYSYCVY != -1) {
                int i14 = ((C0572AAnYcst) mY3jR2.aXYSYCVY.get(iAXYSYCVY)).ivfTYNl;
            }
            if (rfq3aa9 == null) {
                return;
            }
            this.zDWsfFRp = iAXYSYCVY;
            rfq3aa9.rjljd6i(this.eszJ2B0a);
        }
    }

    public void eLbhX59K(LNd998w lNd998w) {
    }
}
