package nozcevf;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.widget.RkdvoZ;
import androidx.appcompat.widget.UvR31Td;
import androidx.core.view.PGzD6265;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import phbrmr.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class W7Cnq5 extends MenuInflater {
    public static final Class[] ivfTYNl;
    public static final Class[] osx7Pl0E;
    public final Object[] aXYSYCVY;
    public Context eLbhX59K;
    public final Object[] eszJ2B0a;
    public Object zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class AAnYcst {
        public int aXYSYCVY;
        public int bsO5Vo;
        public String c1pvtY;
        public boolean dUI84;
        public String eImdmIyv;
        public int eLbhX59K;
        public androidx.core.view.AAnYcst eTQUrp;
        public Menu eszJ2B0a;
        public int ivfTYNl;
        public int jAM6dcNA;
        public String mK94T;
        public char mTWLV;
        public boolean n84TFkA9;
        public CharSequence nyeBEo;
        public boolean oZ7qYn;
        public boolean osx7Pl0E;
        public boolean oyaOvpOs;
        public CharSequence q1ORKN;
        public CharSequence qLLw0g;
        public int rJCQt16;
        public int rjljd6i;
        public boolean rtsRj;
        public int sMxPLer;
        public int uTIfLNK0;
        public char uYRSwDm;
        public CharSequence wtGiK9b;
        public int yxejkub;
        public int zDWsfFRp;
        public int zPJpxWz;
        public ColorStateList jdF33N = null;
        public PorterDuff.Mode gA0EO = null;

        public AAnYcst(Menu menu) {
            this.eszJ2B0a = menu;
            oZ7qYn();
        }

        public SubMenu aXYSYCVY() {
            this.oZ7qYn = true;
            SubMenu subMenuAddSubMenu = this.eszJ2B0a.addSubMenu(this.aXYSYCVY, this.rjljd6i, this.zPJpxWz, this.qLLw0g);
            rjljd6i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public void dUI84(AttributeSet attributeSet) {
            UvR31Td uvR31TdN84TFkA9 = UvR31Td.n84TFkA9(W7Cnq5.this.eLbhX59K, attributeSet, JQAVH.MenuItem);
            this.rjljd6i = uvR31TdN84TFkA9.uYRSwDm(JQAVH.MenuItem_android_id, 0);
            this.zPJpxWz = (uvR31TdN84TFkA9.qLLw0g(JQAVH.MenuItem_android_menuCategory, this.eLbhX59K) & (-65536)) | (uvR31TdN84TFkA9.qLLw0g(JQAVH.MenuItem_android_orderInCategory, this.zDWsfFRp) & 65535);
            this.qLLw0g = uvR31TdN84TFkA9.mTWLV(JQAVH.MenuItem_android_title);
            this.q1ORKN = uvR31TdN84TFkA9.mTWLV(JQAVH.MenuItem_android_titleCondensed);
            this.uTIfLNK0 = uvR31TdN84TFkA9.uYRSwDm(JQAVH.MenuItem_android_icon, 0);
            this.uYRSwDm = eLbhX59K(uvR31TdN84TFkA9.yxejkub(JQAVH.MenuItem_android_alphabeticShortcut));
            this.yxejkub = uvR31TdN84TFkA9.qLLw0g(JQAVH.MenuItem_alphabeticModifiers, 4096);
            this.mTWLV = eLbhX59K(uvR31TdN84TFkA9.yxejkub(JQAVH.MenuItem_android_numericShortcut));
            this.rJCQt16 = uvR31TdN84TFkA9.qLLw0g(JQAVH.MenuItem_numericModifiers, 4096);
            int i10 = JQAVH.MenuItem_android_checkable;
            if (uvR31TdN84TFkA9.rtsRj(i10)) {
                this.jAM6dcNA = uvR31TdN84TFkA9.eszJ2B0a(i10, false) ? 1 : 0;
            } else {
                this.jAM6dcNA = this.ivfTYNl;
            }
            this.rtsRj = uvR31TdN84TFkA9.eszJ2B0a(JQAVH.MenuItem_android_checked, false);
            this.oyaOvpOs = uvR31TdN84TFkA9.eszJ2B0a(JQAVH.MenuItem_android_visible, this.osx7Pl0E);
            this.n84TFkA9 = uvR31TdN84TFkA9.eszJ2B0a(JQAVH.MenuItem_android_enabled, this.dUI84);
            this.bsO5Vo = uvR31TdN84TFkA9.qLLw0g(JQAVH.MenuItem_showAsAction, -1);
            this.mK94T = uvR31TdN84TFkA9.yxejkub(JQAVH.MenuItem_android_onClick);
            this.sMxPLer = uvR31TdN84TFkA9.uYRSwDm(JQAVH.MenuItem_actionLayout, 0);
            this.c1pvtY = uvR31TdN84TFkA9.yxejkub(JQAVH.MenuItem_actionViewClass);
            String strYxejkub = uvR31TdN84TFkA9.yxejkub(JQAVH.MenuItem_actionProviderClass);
            this.eImdmIyv = strYxejkub;
            if (strYxejkub != null && this.sMxPLer == 0 && this.c1pvtY == null) {
                this.eTQUrp = (androidx.core.view.AAnYcst) ivfTYNl(strYxejkub, W7Cnq5.osx7Pl0E, W7Cnq5.this.aXYSYCVY);
            } else {
                this.eTQUrp = null;
            }
            this.nyeBEo = uvR31TdN84TFkA9.mTWLV(JQAVH.MenuItem_contentDescription);
            this.wtGiK9b = uvR31TdN84TFkA9.mTWLV(JQAVH.MenuItem_tooltipText);
            int i11 = JQAVH.MenuItem_iconTintMode;
            if (uvR31TdN84TFkA9.rtsRj(i11)) {
                this.gA0EO = RkdvoZ.ivfTYNl(uvR31TdN84TFkA9.qLLw0g(i11, -1), this.gA0EO);
            } else {
                this.gA0EO = null;
            }
            int i12 = JQAVH.MenuItem_iconTint;
            if (uvR31TdN84TFkA9.rtsRj(i12)) {
                this.jdF33N = uvR31TdN84TFkA9.eLbhX59K(i12);
            } else {
                this.jdF33N = null;
            }
            uvR31TdN84TFkA9.c1pvtY();
            this.oZ7qYn = false;
        }

        public final char eLbhX59K(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        public void eszJ2B0a() {
            this.oZ7qYn = true;
            rjljd6i(this.eszJ2B0a.add(this.aXYSYCVY, this.rjljd6i, this.zPJpxWz, this.qLLw0g));
        }

        public final Object ivfTYNl(String str, Class[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, W7Cnq5.this.eLbhX59K.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (Exception unused) {
                return null;
            }
        }

        public void oZ7qYn() {
            this.aXYSYCVY = 0;
            this.eLbhX59K = 0;
            this.zDWsfFRp = 0;
            this.ivfTYNl = 0;
            this.osx7Pl0E = true;
            this.dUI84 = true;
        }

        public void osx7Pl0E(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = W7Cnq5.this.eLbhX59K.obtainStyledAttributes(attributeSet, JQAVH.MenuGroup);
            this.aXYSYCVY = typedArrayObtainStyledAttributes.getResourceId(JQAVH.MenuGroup_android_id, 0);
            this.eLbhX59K = typedArrayObtainStyledAttributes.getInt(JQAVH.MenuGroup_android_menuCategory, 0);
            this.zDWsfFRp = typedArrayObtainStyledAttributes.getInt(JQAVH.MenuGroup_android_orderInCategory, 0);
            this.ivfTYNl = typedArrayObtainStyledAttributes.getInt(JQAVH.MenuGroup_android_checkableBehavior, 0);
            this.osx7Pl0E = typedArrayObtainStyledAttributes.getBoolean(JQAVH.MenuGroup_android_visible, true);
            this.dUI84 = typedArrayObtainStyledAttributes.getBoolean(JQAVH.MenuGroup_android_enabled, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        public final void rjljd6i(MenuItem menuItem) {
            boolean z10 = false;
            menuItem.setChecked(this.rtsRj).setVisible(this.oyaOvpOs).setEnabled(this.n84TFkA9).setCheckable(this.jAM6dcNA >= 1).setTitleCondensed(this.q1ORKN).setIcon(this.uTIfLNK0);
            int i10 = this.bsO5Vo;
            if (i10 >= 0) {
                menuItem.setShowAsAction(i10);
            }
            if (this.mK94T != null) {
                if (W7Cnq5.this.eLbhX59K.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new MY3jR(W7Cnq5.this.aXYSYCVY(), this.mK94T));
            }
            if (this.jAM6dcNA >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.W7Cnq5) {
                    ((androidx.appcompat.view.menu.W7Cnq5) menuItem).oyaOvpOs(true);
                } else if (menuItem instanceof w21gkqr.RFQ3AA8) {
                    ((w21gkqr.RFQ3AA8) menuItem).oZ7qYn(true);
                }
            }
            String str = this.c1pvtY;
            if (str != null) {
                menuItem.setActionView((View) ivfTYNl(str, W7Cnq5.ivfTYNl, W7Cnq5.this.eszJ2B0a));
                z10 = true;
            }
            int i11 = this.sMxPLer;
            if (i11 > 0 && !z10) {
                menuItem.setActionView(i11);
            }
            androidx.core.view.AAnYcst aAnYcst = this.eTQUrp;
            if (aAnYcst != null) {
                PGzD6265.eLbhX59K(menuItem, aAnYcst);
            }
            PGzD6265.ivfTYNl(menuItem, this.nyeBEo);
            PGzD6265.rjljd6i(menuItem, this.wtGiK9b);
            PGzD6265.zDWsfFRp(menuItem, this.uYRSwDm, this.yxejkub);
            PGzD6265.oZ7qYn(menuItem, this.mTWLV, this.rJCQt16);
            PorterDuff.Mode mode = this.gA0EO;
            if (mode != null) {
                PGzD6265.dUI84(menuItem, mode);
            }
            ColorStateList colorStateList = this.jdF33N;
            if (colorStateList != null) {
                PGzD6265.osx7Pl0E(menuItem, colorStateList);
            }
        }

        public boolean zDWsfFRp() {
            return this.oZ7qYn;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MY3jR implements MenuItem.OnMenuItemClickListener {
        public static final Class[] eLbhX59K = {MenuItem.class};
        public Method aXYSYCVY;
        public Object eszJ2B0a;

        public MY3jR(Object obj, String str) {
            this.eszJ2B0a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.aXYSYCVY = cls.getMethod(str, eLbhX59K);
            } catch (Exception e10) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.aXYSYCVY.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.aXYSYCVY.invoke(this.eszJ2B0a, menuItem)).booleanValue();
                }
                this.aXYSYCVY.invoke(this.eszJ2B0a, menuItem);
                return true;
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    static {
        Class[] clsArr = {Context.class};
        ivfTYNl = clsArr;
        osx7Pl0E = clsArr;
    }

    public W7Cnq5(Context context) {
        super(context);
        this.eLbhX59K = context;
        Object[] objArr = {context};
        this.eszJ2B0a = objArr;
        this.aXYSYCVY = objArr;
    }

    public Object aXYSYCVY() {
        if (this.zDWsfFRp == null) {
            this.zDWsfFRp = eszJ2B0a(this.eLbhX59K);
        }
        return this.zDWsfFRp;
    }

    public final void eLbhX59K(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        AAnYcst aAnYcst = new AAnYcst(menu);
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                }
                throw new RuntimeException("Expecting menu, got " + name);
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z10 = false;
        boolean z11 = false;
        String str = null;
        while (!z10) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z11 && name2.equals(str)) {
                        z11 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        aAnYcst.oZ7qYn();
                    } else if (name2.equals(TooltipItemAddressModel.TYPE_ITEM)) {
                        if (!aAnYcst.zDWsfFRp()) {
                            androidx.core.view.AAnYcst aAnYcst2 = aAnYcst.eTQUrp;
                            if (aAnYcst2 == null || !aAnYcst2.aXYSYCVY()) {
                                aAnYcst.eszJ2B0a();
                            } else {
                                aAnYcst.aXYSYCVY();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z10 = true;
                    }
                }
            } else if (!z11) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    aAnYcst.osx7Pl0E(attributeSet);
                } else if (name3.equals(TooltipItemAddressModel.TYPE_ITEM)) {
                    aAnYcst.dUI84(attributeSet);
                } else if (name3.equals("menu")) {
                    eLbhX59K(xmlPullParser, attributeSet, aAnYcst.aXYSYCVY());
                } else {
                    str = name3;
                    z11 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    public final Object eszJ2B0a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? eszJ2B0a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i10, Menu menu) {
        if (!(menu instanceof tpy3g80.MY3jR)) {
            super.inflate(i10, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z10 = false;
        try {
            try {
                layout = this.eLbhX59K.getResources().getLayout(i10);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof androidx.appcompat.view.menu.N1vNRFSd) {
                    androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd = (androidx.appcompat.view.menu.N1vNRFSd) menu;
                    if (n1vNRFSd.egsKh()) {
                        n1vNRFSd.gbFHS2();
                        z10 = true;
                    }
                }
                eLbhX59K(layout, attributeSetAsAttributeSet, menu);
                if (z10) {
                    ((androidx.appcompat.view.menu.N1vNRFSd) menu).oFBLnx7();
                }
                if (layout != null) {
                    layout.close();
                }
            } catch (IOException e10) {
                throw new InflateException("Error inflating menu XML", e10);
            } catch (XmlPullParserException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } catch (Throwable th2) {
            if (z10) {
                ((androidx.appcompat.view.menu.N1vNRFSd) menu).oFBLnx7();
            }
            if (layout != null) {
                layout.close();
            }
            throw th2;
        }
    }
}
