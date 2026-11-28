package p563se;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import p549s.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class Lx1jI extends LayoutInflater {
    public static final String[] ivfTYNl;
    public static final Boolean zDWsfFRp;
    public Field aXYSYCVY;
    public AXWzg4r eLbhX59K;
    public boolean eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class RFQ3AA8 implements LayoutInflater.Factory {
        public LayoutInflater.Factory njNibPNp;

        public RFQ3AA8(LayoutInflater.Factory factory) {
            this.njNibPNp = factory;
        }

        @Override // android.view.LayoutInflater.Factory
        public View onCreateView(String str, Context context, AttributeSet attributeSet) {
            return Lx1jI.this.eLbhX59K(this.njNibPNp.onCreateView(str, context, attributeSet), attributeSet);
        }
    }

    static {
        zDWsfFRp = Boolean.valueOf(Build.VERSION.SDK_INT > 28);
        ivfTYNl = new String[]{"android.widget.", "androidx.appcompat.widget.", "android.webkit.", "android.app."};
    }

    public Lx1jI(LayoutInflater layoutInflater, Context context, AXWzg4r aXWzg4r, boolean z10) {
        super(layoutInflater, context);
        this.eszJ2B0a = false;
        this.aXYSYCVY = null;
        this.eLbhX59K = aXWzg4r;
        if (z10) {
            return;
        }
        ivfTYNl();
    }

    @Override // android.view.LayoutInflater
    public LayoutInflater cloneInContext(Context context) {
        return new Lx1jI(this, context, this.eLbhX59K, true);
    }

    public final View eLbhX59K(View view, AttributeSet attributeSet) {
        return this.eLbhX59K.aXYSYCVY(view, attributeSet);
    }

    @Override // android.view.LayoutInflater
    public View inflate(XmlPullParser xmlPullParser, ViewGroup viewGroup, boolean z10) {
        osx7Pl0E();
        return super.inflate(xmlPullParser, viewGroup, z10);
    }

    public final void ivfTYNl() {
        if (getFactory2() != null) {
            setFactory2(getFactory2());
        }
        if (getFactory() != null) {
            setFactory(getFactory());
        }
    }

    @Override // android.view.LayoutInflater
    public View onCreateView(String str, AttributeSet attributeSet) {
        for (String str2 : ivfTYNl) {
            try {
                View viewCreateView = createView(str, str2, attributeSet);
                if (viewCreateView != null) {
                    return eLbhX59K(viewCreateView, attributeSet);
                }
                continue;
            } catch (ClassNotFoundException unused) {
            }
        }
        return super.onCreateView(str, attributeSet);
    }

    public final void osx7Pl0E() {
        if (this.eszJ2B0a) {
            return;
        }
        if (!(getContext() instanceof LayoutInflater.Factory2)) {
            this.eszJ2B0a = true;
            return;
        }
        Method methodAXYSYCVY = XbU7b.aXYSYCVY(LayoutInflater.class, "setPrivateFactory");
        if (methodAXYSYCVY != null) {
            XbU7b.zDWsfFRp(this, methodAXYSYCVY, new MY3jR((LayoutInflater.Factory2) getContext()));
        }
        this.eszJ2B0a = true;
    }

    @Override // android.view.LayoutInflater
    public void setFactory(LayoutInflater.Factory factory) {
        if (factory instanceof RFQ3AA8) {
            super.setFactory(factory);
        } else {
            super.setFactory(new RFQ3AA8(factory));
        }
    }

    @Override // android.view.LayoutInflater
    public void setFactory2(LayoutInflater.Factory2 factory2) {
        if (factory2 instanceof AAnYcst) {
            super.setFactory2(factory2);
        } else {
            super.setFactory2(new AAnYcst(factory2));
        }
    }

    public final View zDWsfFRp(View view, View view2, String str, Context context, AttributeSet attributeSet) {
        if (view2 == null && str.indexOf(46) > -1) {
            if (!zDWsfFRp.booleanValue()) {
                if (this.aXYSYCVY == null) {
                    this.aXYSYCVY = XbU7b.eszJ2B0a(LayoutInflater.class, "mConstructorArgs");
                    GU39Hcg gU39HcgAXYSYCVY = GU39Hcg.aXYSYCVY();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Restring Layout Inflater : mConstructorArgs is null :  ");
                    sb2.append(this.aXYSYCVY == null);
                    gU39HcgAXYSYCVY.zDWsfFRp(sb2.toString());
                }
                Object[] objArr = (Object[]) XbU7b.eLbhX59K(this.aXYSYCVY, this);
                GU39Hcg gU39HcgAXYSYCVY2 = GU39Hcg.aXYSYCVY();
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Restring Layout Inflater : mConstructorArgsArr is null :  ");
                sb3.append(objArr == null);
                gU39HcgAXYSYCVY2.zDWsfFRp(sb3.toString());
                Object obj = objArr[0];
                GU39Hcg.aXYSYCVY().zDWsfFRp("Restring Layout Inflater :  mConstructorArgsArr array size is : " + objArr.length);
                objArr[0] = context;
                XbU7b.ivfTYNl(this.aXYSYCVY, this, objArr);
                try {
                    try {
                        View viewCreateView = createView(str, null, attributeSet);
                        objArr[0] = obj;
                        XbU7b.ivfTYNl(this.aXYSYCVY, this, objArr);
                        return viewCreateView;
                    } catch (ClassNotFoundException unused) {
                        objArr[0] = obj;
                        XbU7b.ivfTYNl(this.aXYSYCVY, this, objArr);
                        return view2;
                    } catch (NullPointerException e10) {
                        GU39Hcg.aXYSYCVY().ivfTYNl(e10);
                        objArr[0] = obj;
                        XbU7b.ivfTYNl(this.aXYSYCVY, this, objArr);
                        return view2;
                    }
                } catch (Throwable th2) {
                    objArr[0] = obj;
                    XbU7b.ivfTYNl(this.aXYSYCVY, this, objArr);
                    throw th2;
                }
            }
            try {
                return cloneInContext(context).createView(str, null, attributeSet);
            } catch (ClassNotFoundException unused2) {
            }
        }
        return view2;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements LayoutInflater.Factory2 {
        public LayoutInflater.Factory2 njNibPNp;

        public AAnYcst(LayoutInflater.Factory2 factory2) {
            this.njNibPNp = factory2;
        }

        @Override // android.view.LayoutInflater.Factory2
        public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
            return Lx1jI.this.eLbhX59K(this.njNibPNp.onCreateView(view, str, context, attributeSet), attributeSet);
        }

        @Override // android.view.LayoutInflater.Factory
        public View onCreateView(String str, Context context, AttributeSet attributeSet) {
            return Lx1jI.this.eLbhX59K(this.njNibPNp.onCreateView(str, context, attributeSet), attributeSet);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements LayoutInflater.Factory2 {
        public LayoutInflater.Factory2 njNibPNp;

        public MY3jR(LayoutInflater.Factory2 factory2) {
            this.njNibPNp = factory2;
        }

        @Override // android.view.LayoutInflater.Factory2
        public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
            return Lx1jI.this.eLbhX59K(Lx1jI.this.zDWsfFRp(view, this.njNibPNp.onCreateView(view, str, context, attributeSet), str, context, attributeSet), attributeSet);
        }

        @Override // android.view.LayoutInflater.Factory
        public View onCreateView(String str, Context context, AttributeSet attributeSet) {
            return Lx1jI.this.eLbhX59K(Lx1jI.this.zDWsfFRp(null, this.njNibPNp.onCreateView(str, context, attributeSet), str, context, attributeSet), attributeSet);
        }
    }
}
