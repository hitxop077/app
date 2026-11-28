package u7rjw8k1;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class KpPYc30 {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final ThreadLocal zDWsfFRp = new ThreadLocal();
    public final LzHtV aXYSYCVY;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ROakya eszJ2B0a(TypedValue value, ROakya rOakya, ROakya expectedNavType, String str, String foundType) throws XmlPullParserException {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(expectedNavType, "expectedNavType");
            Intrinsics.checkNotNullParameter(foundType, "foundType");
            if (rOakya == null || rOakya == expectedNavType) {
                return rOakya == null ? expectedNavType : rOakya;
            }
            throw new XmlPullParserException("Type is " + str + " but found " + foundType + ": " + value.data);
        }

        public MY3jR() {
        }
    }

    public KpPYc30(Context context, LzHtV navigatorProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(navigatorProvider, "navigatorProvider");
        this.eszJ2B0a = context;
        this.aXYSYCVY = navigatorProvider;
    }

    public final Q5YIo aXYSYCVY(int i10) {
        int next;
        Resources resources = this.eszJ2B0a.getResources();
        XmlResourceParser xml = resources.getXml(i10);
        Intrinsics.checkNotNullExpressionValue(xml, "getXml(...)");
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            try {
                try {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } catch (Exception e10) {
                    throw new RuntimeException("Exception inflating " + resources.getResourceName(i10) + " line " + xml.getLineNumber(), e10);
                }
            } catch (Throwable th2) {
                xml.close();
                throw th2;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        Intrinsics.checkNotNull(resources);
        Intrinsics.checkNotNull(attributeSetAsAttributeSet);
        B7egvu b7egvuEszJ2B0a = eszJ2B0a(resources, xml, attributeSetAsAttributeSet, i10);
        if (b7egvuEszJ2B0a instanceof Q5YIo) {
            Q5YIo q5YIo = (Q5YIo) b7egvuEszJ2B0a;
            xml.close();
            return q5YIo;
        }
        throw new IllegalArgumentException(("Root element <" + name + "> did not inflate into a NavGraph").toString());
    }

    public final void dUI84(Resources resources, B7egvu b7egvu, AttributeSet attributeSet) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, mkof89x.MY3jR.NavDeepLink);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "obtainAttributes(...)");
        String string = typedArrayObtainAttributes.getString(mkof89x.MY3jR.NavDeepLink_uri);
        String string2 = typedArrayObtainAttributes.getString(mkof89x.MY3jR.NavDeepLink_action);
        String string3 = typedArrayObtainAttributes.getString(mkof89x.MY3jR.NavDeepLink_mimeType);
        if ((string == null || string.length() == 0) && ((string2 == null || string2.length() == 0) && (string3 == null || string3.length() == 0))) {
            throw new XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
        }
        ZTkvew3.MY3jR mY3jR = new ZTkvew3.MY3jR();
        if (string != null) {
            String packageName = this.eszJ2B0a.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            mY3jR.zDWsfFRp(StringsKt.replace$default(string, "${applicationId}", packageName, false, 4, (Object) null));
        }
        if (string2 != null && string2.length() != 0) {
            String packageName2 = this.eszJ2B0a.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName2, "getPackageName(...)");
            mY3jR.aXYSYCVY(StringsKt.replace$default(string2, "${applicationId}", packageName2, false, 4, (Object) null));
        }
        if (string3 != null) {
            String packageName3 = this.eszJ2B0a.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName3, "getPackageName(...)");
            mY3jR.eLbhX59K(StringsKt.replace$default(string3, "${applicationId}", packageName3, false, 4, (Object) null));
        }
        b7egvu.ivfTYNl(mY3jR.eszJ2B0a());
        Unit unit = Unit.INSTANCE;
        typedArrayObtainAttributes.recycle();
    }

    public final void eLbhX59K(Resources resources, B7egvu b7egvu, AttributeSet attributeSet, XmlResourceParser xmlResourceParser, int i10) throws XmlPullParserException, IOException {
        Pair[] pairArr;
        int depth;
        Context context = this.eszJ2B0a;
        int[] NavAction = mkof89x.MY3jR.NavAction;
        Intrinsics.checkNotNullExpressionValue(NavAction, "NavAction");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, NavAction, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(mkof89x.MY3jR.NavAction_android_id, 0);
        NUIvmoc nUIvmoc = new NUIvmoc(typedArrayObtainStyledAttributes.getResourceId(mkof89x.MY3jR.NavAction_destination, 0), null, null, 6, null);
        FtRxP0tp.MY3jR mY3jR = new FtRxP0tp.MY3jR();
        mY3jR.zDWsfFRp(typedArrayObtainStyledAttributes.getBoolean(mkof89x.MY3jR.NavAction_launchSingleTop, false));
        mY3jR.q1ORKN(typedArrayObtainStyledAttributes.getBoolean(mkof89x.MY3jR.NavAction_restoreState, false));
        mY3jR.dUI84(typedArrayObtainStyledAttributes.getResourceId(mkof89x.MY3jR.NavAction_popUpTo, -1), typedArrayObtainStyledAttributes.getBoolean(mkof89x.MY3jR.NavAction_popUpToInclusive, false), typedArrayObtainStyledAttributes.getBoolean(mkof89x.MY3jR.NavAction_popUpToSaveState, false));
        mY3jR.aXYSYCVY(typedArrayObtainStyledAttributes.getResourceId(mkof89x.MY3jR.NavAction_enterAnim, -1));
        mY3jR.eLbhX59K(typedArrayObtainStyledAttributes.getResourceId(mkof89x.MY3jR.NavAction_exitAnim, -1));
        mY3jR.ivfTYNl(typedArrayObtainStyledAttributes.getResourceId(mkof89x.MY3jR.NavAction_popEnterAnim, -1));
        mY3jR.osx7Pl0E(typedArrayObtainStyledAttributes.getResourceId(mkof89x.MY3jR.NavAction_popExitAnim, -1));
        nUIvmoc.ivfTYNl(mY3jR.eszJ2B0a());
        Map mapEmptyMap = MapsKt.emptyMap();
        if (mapEmptyMap.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapEmptyMap.size());
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                arrayList.add(TuplesKt.to((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleAXYSYCVY = p4g65ppv.LNd998w.aXYSYCVY((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY);
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && Intrinsics.areEqual("argument", xmlResourceParser.getName())) {
                ivfTYNl(resources, bundleAXYSYCVY, attributeSet, i10);
            }
        }
        if (!sw8h7mi.RFQ3AA8.bsO5Vo(sw8h7mi.RFQ3AA8.eszJ2B0a(bundleAXYSYCVY))) {
            nUIvmoc.zDWsfFRp(bundleAXYSYCVY);
        }
        b7egvu.ydGaB1bU(resourceId, nUIvmoc);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final B7egvu eszJ2B0a(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, int i10) throws XmlPullParserException, IOException {
        int depth;
        LzHtV lzHtV = this.aXYSYCVY;
        String name = xmlResourceParser.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        B7egvu b7egvuELbhX59K = lzHtV.zDWsfFRp(name).eLbhX59K();
        b7egvuELbhX59K.sgXstV(this.eszJ2B0a, attributeSet);
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2) {
                String name2 = xmlResourceParser.getName();
                if (Intrinsics.areEqual("argument", name2)) {
                    osx7Pl0E(resources, b7egvuELbhX59K, attributeSet, i10);
                } else if (Intrinsics.areEqual("deepLink", name2)) {
                    dUI84(resources, b7egvuELbhX59K, attributeSet);
                } else if (Intrinsics.areEqual("action", name2)) {
                    eLbhX59K(resources, b7egvuELbhX59K, attributeSet, xmlResourceParser, i10);
                } else {
                    Resources resources2 = resources;
                    XmlResourceParser xmlResourceParser2 = xmlResourceParser;
                    AttributeSet attributeSet2 = attributeSet;
                    int i11 = i10;
                    if (Intrinsics.areEqual("include", name2) && (b7egvuELbhX59K instanceof Q5YIo)) {
                        TypedArray typedArrayObtainAttributes = resources2.obtainAttributes(attributeSet2, IDClkQ0.NavInclude);
                        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "obtainAttributes(...)");
                        ((Q5YIo) b7egvuELbhX59K).bzHsCEa(aXYSYCVY(typedArrayObtainAttributes.getResourceId(IDClkQ0.NavInclude_graph, 0)));
                        Unit unit = Unit.INSTANCE;
                        typedArrayObtainAttributes.recycle();
                    } else if (b7egvuELbhX59K instanceof Q5YIo) {
                        ((Q5YIo) b7egvuELbhX59K).bzHsCEa(eszJ2B0a(resources2, xmlResourceParser2, attributeSet2, i11));
                    }
                    resources = resources2;
                    attributeSet = attributeSet2;
                    xmlResourceParser = xmlResourceParser2;
                    i10 = i11;
                }
            }
        }
        return b7egvuELbhX59K;
    }

    public final void ivfTYNl(Resources resources, Bundle bundle, AttributeSet attributeSet, int i10) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, mkof89x.MY3jR.NavArgument);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "obtainAttributes(...)");
        String string = typedArrayObtainAttributes.getString(mkof89x.MY3jR.NavArgument_android_name);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        Jg4Z0Io9 jg4Z0Io9ZDWsfFRp = zDWsfFRp(typedArrayObtainAttributes, resources, i10);
        if (jg4Z0Io9ZDWsfFRp.aXYSYCVY()) {
            jg4Z0Io9ZDWsfFRp.ivfTYNl(string, bundle);
        }
        Unit unit = Unit.INSTANCE;
        typedArrayObtainAttributes.recycle();
    }

    public final void osx7Pl0E(Resources resources, B7egvu b7egvu, AttributeSet attributeSet, int i10) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, mkof89x.MY3jR.NavArgument);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "obtainAttributes(...)");
        String string = typedArrayObtainAttributes.getString(mkof89x.MY3jR.NavArgument_android_name);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        b7egvu.eLbhX59K(string, zDWsfFRp(typedArrayObtainAttributes, resources, i10));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainAttributes.recycle();
    }

    public final Jg4Z0Io9 zDWsfFRp(TypedArray typedArray, Resources resources, int i10) throws XmlPullParserException {
        int iValueOf;
        Jg4Z0Io9.MY3jR mY3jR = new Jg4Z0Io9.MY3jR();
        mY3jR.eLbhX59K(typedArray.getBoolean(mkof89x.MY3jR.NavArgument_nullable, false));
        ThreadLocal threadLocal = zDWsfFRp;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        TypedValue typedValue2 = typedValue;
        String string = typedArray.getString(mkof89x.MY3jR.NavArgument_argType);
        Object objQ1ORKN = null;
        ROakya rOakyaEszJ2B0a = string != null ? ROakya.eLbhX59K.eszJ2B0a(string, resources.getResourcePackageName(i10)) : null;
        int i11 = mkof89x.MY3jR.NavArgument_android_defaultValue;
        if (typedArray.getValue(i11, typedValue2)) {
            ROakya rOakya = ROakya.ivfTYNl;
            if (rOakyaEszJ2B0a == rOakya) {
                int i12 = typedValue2.resourceId;
                if (i12 != 0) {
                    iValueOf = Integer.valueOf(i12);
                } else {
                    if (typedValue2.type != 16 || typedValue2.data != 0) {
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue2.string) + "' for " + rOakyaEszJ2B0a.aXYSYCVY() + ". Must be a reference to a resource.");
                    }
                    iValueOf = 0;
                }
            } else {
                int i13 = typedValue2.resourceId;
                if (i13 != 0) {
                    if (rOakyaEszJ2B0a != null) {
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue2.string) + "' for " + rOakyaEszJ2B0a.aXYSYCVY() + ". You must use a \"" + rOakya.aXYSYCVY() + "\" type to reference other resources.");
                    }
                    iValueOf = Integer.valueOf(i13);
                    rOakyaEszJ2B0a = rOakya;
                } else if (rOakyaEszJ2B0a == ROakya.rJCQt16) {
                    objQ1ORKN = typedArray.getString(i11);
                } else {
                    int i14 = typedValue2.type;
                    if (i14 == 3) {
                        String string2 = typedValue2.string.toString();
                        if (rOakyaEszJ2B0a == null) {
                            rOakyaEszJ2B0a = ROakya.eLbhX59K.aXYSYCVY(string2);
                        }
                        objQ1ORKN = rOakyaEszJ2B0a.q1ORKN(string2);
                    } else if (i14 == 4) {
                        rOakyaEszJ2B0a = eLbhX59K.eszJ2B0a(typedValue2, rOakyaEszJ2B0a, ROakya.qLLw0g, string, "float");
                        objQ1ORKN = Float.valueOf(typedValue2.getFloat());
                    } else if (i14 == 5) {
                        rOakyaEszJ2B0a = eLbhX59K.eszJ2B0a(typedValue2, rOakyaEszJ2B0a, ROakya.zDWsfFRp, string, "dimension");
                        objQ1ORKN = Integer.valueOf((int) typedValue2.getDimension(resources.getDisplayMetrics()));
                    } else if (i14 == 18) {
                        rOakyaEszJ2B0a = eLbhX59K.eszJ2B0a(typedValue2, rOakyaEszJ2B0a, ROakya.uYRSwDm, string, "boolean");
                        objQ1ORKN = Boolean.valueOf(typedValue2.data != 0);
                    } else {
                        if (i14 < 16 || i14 > 31) {
                            throw new XmlPullParserException("unsupported argument type " + typedValue2.type);
                        }
                        ROakya rOakya2 = ROakya.qLLw0g;
                        if (rOakyaEszJ2B0a == rOakya2) {
                            rOakyaEszJ2B0a = eLbhX59K.eszJ2B0a(typedValue2, rOakyaEszJ2B0a, rOakya2, string, "float");
                            objQ1ORKN = Float.valueOf(typedValue2.data);
                        } else {
                            rOakyaEszJ2B0a = eLbhX59K.eszJ2B0a(typedValue2, rOakyaEszJ2B0a, ROakya.zDWsfFRp, string, "integer");
                            objQ1ORKN = Integer.valueOf(typedValue2.data);
                        }
                    }
                }
            }
            objQ1ORKN = iValueOf;
        }
        if (objQ1ORKN != null) {
            mY3jR.aXYSYCVY(objQ1ORKN);
        }
        if (rOakyaEszJ2B0a != null) {
            mY3jR.zDWsfFRp(rOakyaEszJ2B0a);
        }
        return mY3jR.eszJ2B0a();
    }
}
